
pipeline {

    agent any

    tools {
        jdk 'Java 21'
        maven 'Maven3'
    }

    triggers {
        githubPush()
    }

    environment {
    APP_NAME = 'java21-maven-webhook-ci'
    JAVA_HOME = '/actual/path/detected/in/step-2'
    PATH = "${JAVA_HOME}/bin:${env.PATH}"
}

    stages {

        stage('Checkout') {
            steps {
                echo 'Checking out source code from GitHub'
                checkout scm
            }
        }

        stage('Java Version') {
            steps {
                sh '''
                    java -version
                    mvn -version
                '''
            }
        }

        stage('Clean') {
            steps {
                sh 'mvn clean'
            }
        }

        stage('Compile') {
            steps {
                sh 'mvn compile'
            }
        }

        stage('Unit Tests') {
            steps {
                sh 'mvn test'
            }
        }

        stage('Build Package') {
            steps {
                sh 'mvn package'
            }
        }

        stage('Archive Artifacts') {
            steps {
                archiveArtifacts artifacts: 'target/*.jar',
                    fingerprint: true
            }
        }
    }

    post {
        always {
            junit allowEmptyResults: true,
                  testResults: 'target/surefire-reports/*.xml'
        }

        success {
            echo 'Java 21 Maven CI Pipeline completed successfully!'
        }

        failure {
            echo 'CI Pipeline failed. Check Jenkins console output.'
        }
    }
}



