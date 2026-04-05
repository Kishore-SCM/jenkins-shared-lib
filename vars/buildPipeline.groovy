def call(Map config) {
    pipeline {
        agent any

        stages {
            stage('Checkout') {
                steps {
                    git config.repo
                }
            }

            stage('Build') {
                steps {
                    echo "Building ${config.appName}"
                }
            }

            stage('Test') {
                steps {
                    echo "Running tests for ${config.appName}"
                }
            }

            stage('Docker Build') {
                steps {
                    echo "Building Docker image for ${config.appName}"
                }
            }

            stage('Deploy') {
                steps {
                    echo "Deploying ${config.appName}"
                }
            }
        }
    }
}
