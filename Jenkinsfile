pipeline {
    agent any

    tools {
        jdk 'JAVA_HOME'
        maven 'M2_HOME'
    }

    // Declenchement automatique : webhook GitHub (githubPush) + verification toutes les 2 minutes (pollSCM)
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

        stage('GIT') {
            steps {
                echo 'Recuperation du code source depuis GitHub...'
                checkout scm
            }
        }

        stage('Build') {
            steps {
                echo 'Compilation du projet Spring Boot...'
                sh 'mvn clean compile'
            }
        }

        stage('Tests') {
            steps {
                echo 'Execution des tests unitaires (+ rapport de couverture JaCoCo)...'
                sh 'mvn test'
            }
            post {
                always {
                    junit allowEmptyResults: true, testResults: '**/target/surefire-reports/*.xml'
                }
            }
        }

        stage('SonarQube') {
            steps {
                echo 'Analyse de la qualite du code avec SonarQube...'
                withSonarQubeEnv('SonarQube') {
                    sh 'mvn org.sonarsource.scanner.maven:sonar-maven-plugin:5.0.0.4389:sonar'
                }
            }
        }

        stage('Quality Gate') {
            steps {
                echo 'Attente du resultat du Quality Gate...'
                timeout(time: 10, unit: 'MINUTES') {
                    waitForQualityGate abortPipeline: true
                }
            }
        }

        stage('Package') {
            steps {
                echo 'Construction du livrable (jar)...'
                sh 'mvn package -DskipTests'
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
            echo 'Pipeline termine avec succes : Quality Gate OK et image disponible sur Docker Hub.'
        }
        failure {
            echo 'Le pipeline a echoue : voir les logs ci-dessus.'
        }
    }
}
