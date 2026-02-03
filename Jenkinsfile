pipeline {
    agent any

    stages {

        stage('Build Docker image') {
            steps {
                sh 'docker build -t reqres-tests .'
            }
        }

        stage('Run tests') {
            steps {
                sh 'docker run --rm reqres-tests'
            }
        }
    }

    post {
        success {
            sh '''
            curl -s -X POST https://api.telegram.org/bot8551654425:AAGHwOsmt866mawkzSM6DrDAFFmDmJMDxzM/sendMessage \
            -d chat_id=616525469 \
            -d text="автотесты успешно прошли"
            '''
        }

        failure {
            sh '''
            curl -s -X POST https://api.telegram.org/bot8551654425:AAGHwOsmt866mawkzSM6DrDAFFmDmJMDxzM/sendMessage \
            -d chat_id=616525469 \
            -d text="автотесты упали"
            '''
        }
    }
}
