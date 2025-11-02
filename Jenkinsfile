pipeline {
  agent any
  stages {
    stage('Build') {
      steps {
        dir('backend') {
          sh 'mvn -q -DskipTests package'
        }
      }
    }
    stage('Docker Build') {
      steps {
        sh 'docker build -t smmas-backend:latest backend'
      }
    }
  }
}
