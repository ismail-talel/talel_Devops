pipeline {
    agent any

    stages {
        stage('Checkout') {
            steps {
                git branch: 'main',
                    url: 'https://github.com/ismail-talel/talel_Devops.git'
            }
        }

        stage('Compile') {
            steps {
                dir('backend/backend') {
                    sh 'mvn compile'
                }
            }
        }
    }
}
