pipeline {
    agent any

    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Build') {
            steps {
                echo 'Compiling Java application'
                bat 'javac AppTest.java'
            }
        }

        stage('Test') {
            steps {
                echo 'Executing automated tests'
                bat 'java AppTest'
            }
        }

        stage('Run Application') {
            steps {
                echo 'Running Java application'
                bat 'java AppTest'
            }
        }
    }

    post {
        success {
            echo 'CI Pipeline completed successfully'
        }
        failure {
            echo 'CI Pipeline failed'
        }
    }
}
