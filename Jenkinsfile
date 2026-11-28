pipeline {
    agent any

    environment {
        PROJECT_DIR = 'backend/backend'
        SONAR_KEY   = 'talel_Devops'
    }

    stages {

        stage('Checkout') {
            steps {
                git branch: 'main',
                    url: 'https://github.com/ismail-talel/talel_Devops.git'
            }
        }

        stage('Compile') {
            steps {
                dir("${PROJECT_DIR}") {
                    sh 'mvn compile'
                }
            }
        }

        stage('SonarQube Analysis') {
            steps {
                dir("${PROJECT_DIR}") {
                    withSonarQubeEnv('SonarQube') {
                        sh "mvn clean verify sonar:sonar -Dsonar.projectKey=${SONAR_KEY} -DskipTests"
                    }
                }
            }
        }

        stage('Quality Gate') {
            steps {
                timeout(time: 5, unit: 'MINUTES') {
                    waitForQualityGate abortPipeline: true
                }
            }
        }
    }

    post {
        success {
            echo 'Pipeline terminé avec succès.'
        }
        failure {
            echo 'Le pipeline a échoué : consultez la Console Output.'
        }
    }
}
