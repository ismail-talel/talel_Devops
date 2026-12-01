pipeline {
    agent any

    environment {
        REGISTRY      = 'localhost:5000'          // ou docker.io/ton_user
        IMAGE_NAME    = 'backend-app'
        IMAGE_LOCAL   = "${IMAGE_NAME}:latest"
        IMAGE_REMOTE  = "${REGISTRY}/${IMAGE_NAME}:latest"
        NETWORK       = 'app-network'
        DB_NAME       = 'backenddb'
        DB_ROOT_PWD   = 'root'
    }

    stages {
        stage('Checkout') {
            steps {
                git branch: 'main', url: 'https://github.com/ismail-talel/talel_Devops.git'
            }
        }

        stage('Build & Test Maven') {
            steps {
                sh 'mvn clean package'
            }
        }

        stage('Docker Build') {
            steps {
                sh "docker build -t ${IMAGE_LOCAL} ."
                sh "docker tag ${IMAGE_LOCAL} ${IMAGE_REMOTE}"
            }
        }

        stage('Docker Push') {
            steps {
                withCredentials([usernamePassword(credentialsId: 'registry-credentials',
                                                  usernameVariable: 'REG_USER',
                                                  passwordVariable: 'REG_PASS')]) {
                    sh '''
                        echo "$REG_PASS" | docker login ${REGISTRY} -u "$REG_USER" --password-stdin
                        docker push ${IMAGE_REMOTE}
                        docker logout ${REGISTRY}
                    '''
                }
            }
        }

        stage('Déploiement MySQL') {
            steps {
                sh '''
                    docker network create ${NETWORK} || true
                    docker rm -f mysql || true
                    docker run -d --name mysql --network ${NETWORK} \
                        -e MYSQL_ROOT_PASSWORD=${DB_ROOT_PWD} \
                        -e MYSQL_DATABASE=${DB_NAME} \
                        -p 3306:3306 mysql:8
                    echo "Attente du démarrage de MySQL..."
                    sleep 30
                '''
            }
        }

        stage('Déploiement backend-app') {
            steps {
                sh '''
                    docker stop backend-app || true
                    docker rm backend-app || true
                    docker pull ${IMAGE_REMOTE}
                    docker run -d --name backend-app --network ${NETWORK} -p 8080:8080 \
                        -e SPRING_DATASOURCE_URL="jdbc:mysql://mysql:3306/${DB_NAME}?createDatabaseIfNotExist=true&useSSL=false&allowPublicKeyRetrieval=true" \
                        -e SPRING_DATASOURCE_USERNAME=root \
                        -e SPRING_DATASOURCE_PASSWORD=${DB_ROOT_PWD} \
                        ${IMAGE_REMOTE}
                '''
            }
        }

        stage('Vérification') {
            steps {
                sh '''
                    sleep 20
                    docker ps
                    docker logs backend-app
                '''
            }
        }
    }

    post {
        success { echo 'Pipeline CD terminé avec succès' }
        failure { echo 'Échec du pipeline'; sh 'docker logs backend-app || true' }
    }
}
