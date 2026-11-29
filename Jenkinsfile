
pipeline {
    agent any

    stages {

        stage('Checkout') {
            steps {
                echo 'Recuperation du projet depuis GitHub'
                checkout scm
            }
        }

        stage('Build') {
            steps {
                echo 'Compilation du projet avec Maven'
                sh 'chmod +x mvnw'
                sh './mvnw clean compile'
            }
        }

        stage('Test') {
            steps {
                echo 'Execution des tests unitaires'
                sh './mvnw test'
            }
        }

        stage('Docker Build') {
            steps {
                echo 'Construction de l image Docker'
                sh 'docker build -t taskmanager:1.0 .'
            }
        }
    }

    post {
        success {
            echo 'Pipeline termine avec succes !'
        }

        failure {
            echo 'Echec du pipeline. Consultez les logs.'
        }
    }
}
