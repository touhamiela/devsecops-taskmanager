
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
                echo 'Execution des tests unitaires avec MySQL'
                withEnv([
                    'DB_URL=jdbc:mysql://10.0.2.2:3306/taskmanager_db?createDatabaseIfNotExist=true&useSSL=false&serverTimezone=UTC',
                    'DB_USERNAME=root',
                    'DB_PASSWORD='
                ]) {
                    sh './mvnw test'
                }
            }
        }

        stage('SonarQube Analysis') {
            steps {
                echo 'Analyse de la qualite du code avec SonarQube'
                withCredentials([string(credentialsId: 'sonarqube-token', variable: 'SONAR_TOKEN')]) {
                    sh '''
                        ./mvnw org.sonarsource.scanner.maven:sonar-maven-plugin:3.11.0.3922:sonar \
                        -Dsonar.projectKey=TaskManager \
                        -Dsonar.host.url=http://localhost:9000 \
                        -Dsonar.token=$SONAR_TOKEN
                    '''
                }
            }
        }

                stage('OWASP Dependency-Check') {
            steps {
                echo 'Analyse des dependances avec OWASP Dependency-Check'
                sh '''
                    ./mvnw org.owasp:dependency-check-maven:12.2.2:check \
                    -DautoUpdate=false \
                    -Dformat=HTML \
                    -DfailBuildOnCVSS=7
                '''
            }
            post {
                always {
                    archiveArtifacts artifacts: 'target/dependency-check-report.html',
                                     allowEmptyArchive: true
                }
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

