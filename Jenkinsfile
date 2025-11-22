pipeline {
    agent any

    tools {
        maven 'Maven 3.8.6'
        jdk 'JDK 11'
    }

    parameters {
        choice(name: 'BROWSER', choices: ['chrome', 'firefox'], description: 'Select browser')
        choice(name: 'ENVIRONMENT', choices: ['QA', 'Staging', 'Production'], description: 'Select environment')
    }

    stages {
        stage('Checkout') {
            steps {
                echo 'Checking out code from repository...'
                checkout scm
            }
        }

        stage('Build') {
            steps {
                echo 'Building the project...'
                sh 'mvn clean compile'
            }
        }

        stage('Run Tests') {
            steps {
                echo "Running tests on ${params.BROWSER} browser in ${params.ENVIRONMENT} environment"
                sh 'mvn test -Dbrowser=${BROWSER}'
            }
        }

        stage('Generate Reports') {
            steps {
                echo 'Generating test reports...'
                sh 'mvn surefire-report:report'
            }
        }
    }

    post {
        always {
            echo 'Archiving test results and reports...'

            // Publish TestNG Results
            publishHTML([
                allowMissing: false,
                alwaysLinkToLastBuild: true,
                keepAll: true,
                reportDir: 'test-output/ExtentReports',
                reportFiles: 'Test-Report*.html',
                reportName: 'Extent Report'
            ])

            // Archive artifacts
            archiveArtifacts artifacts: 'test-output/**/*', allowEmptyArchive: true

            // Publish JUnit test results
            junit testResults: 'target/surefire-reports/*.xml', allowEmptyResults: true
        }

        success {
            echo '✅ Tests passed successfully!'
            emailext(
                subject: "✅ Build Successful: ${env.JOB_NAME} - ${env.BUILD_NUMBER}",
                body: """
                    Build was successful!

                    Job: ${env.JOB_NAME}
                    Build Number: ${env.BUILD_NUMBER}
                    Browser: ${params.BROWSER}
                    Environment: ${params.ENVIRONMENT}

                    Check console output at: ${env.BUILD_URL}
                """,
                to: 'your-email@example.com'
            )
        }

        failure {
            echo '❌ Tests failed!'
            emailext(
                subject: "❌ Build Failed: ${env.JOB_NAME} - ${env.BUILD_NUMBER}",
                body: """
                    Build failed!

                    Job: ${env.JOB_NAME}
                    Build Number: ${env.BUILD_NUMBER}
                    Browser: ${params.BROWSER}
                    Environment: ${params.ENVIRONMENT}

                    Check console output at: ${env.BUILD_URL}
                    Screenshots are available in the artifacts.
                """,
                to: 'your-email@example.com',
                attachmentsPattern: 'test-output/Screenshots/*.png'
            )
        }

        unstable {
            echo '⚠️ Build is unstable'
        }
    }
}