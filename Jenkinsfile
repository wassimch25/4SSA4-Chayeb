pipeline {
    agent any

    tools {
        jdk 'JAVA_HOME'
        maven 'M2_HOME'
    }

    // Declenchement automatique : Jenkins verifie le repo GitHub toutes les 2 minutes
    // et lance le pipeline des qu'un nouveau push est detecte.
    triggers {
        pollSCM('H/2 * * * *')
        githubPush()
    }

    environment {
        // Format impose : nomprenom_classe_nomProjet (Docker Hub exige des minuscules)
        registry           = "wassimchaieb2004/chayebwassim-4ssa4-tpdependencyinjection"
        registryCredential = 'dockerHub'
        dockerImage        = ''
    }

    stages {

        stage('Checkout') {
            steps {
                echo 'Recuperation du code source depuis GitHub...'
                checkout scm
            }
        }

        stage('Build') {
            steps {
                echo 'Compilation et construction du projet Spring Boot...'
                sh 'mvn clean package -DskipTests'
            }
        }

        stage('Tests') {
            steps {
                echo 'Execution des tests unitaires...'
                sh 'mvn test'
            }
            post {
                always {
                    junit allowEmptyResults: true, testResults: '**/target/surefire-reports/*.xml'
                }
            }
        }

        stage('Docker Build') {
            steps {
                echo 'Construction de l image Docker...'
                script {
                    dockerImage = docker.build("${registry}:${BUILD_NUMBER}")
                }
            }
        }

        stage('Docker Push') {
            steps {
                echo 'Publication de l image sur Docker Hub...'
                script {
                    docker.withRegistry('', registryCredential) {
                        dockerImage.push()
                        dockerImage.push('latest')
                    }
                }
            }
        }
    }

    post {
        always {
            sh "docker rmi ${registry}:${BUILD_NUMBER} ${registry}:latest || true"
        }
        success {
            echo 'Pipeline termine avec succes : image disponible sur Docker Hub.'
        }
        failure {
            echo 'Le pipeline a echoue : voir les logs ci-dessus.'
        }
    }
}
