pipeline {

    agent any

    tools {

        maven 'Maven'
        jdk 'JDK'
    }

    stages {

        stage('Checkout Code') {

            steps {

                git 'https://github.com/HirdyanshB/SDET-CapstoneProject-NopCommerce.git'
            }
        }

        stage('Build Project') {

            steps {

                bat 'mvn clean compile'
            }
        }

        stage('Run Tests') {

            steps {

                bat 'mvn test'
            }
        }

        stage('Generate Reports') {

            steps {

                publishHTML([
                    allowMissing: false,
                    alwaysLinkToLastBuild: true,
                    keepAll: true,
                    reportDir: 'target',
                    reportFiles: 'cucumber-report.html',
                    reportName: 'Cucumber Report'
                ])
            }
        }
    }
}