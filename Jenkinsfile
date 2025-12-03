pipeline {
  agent any
  environment {
    GRID_COMPOSE_DIR = "docker"
  }
  stages {
    stage('Checkout') {
      steps {
        checkout scm
      }
    }
    stage('Start Selenium Grid') {
      steps {
        dir(env.GRID_COMPOSE_DIR) {
          sh 'docker-compose up -d'
        }
        // Wait for Grid to be ready (basic check)
        sh 'sleep 10'
        sh 'curl -sSf http://localhost:4444/status || true'
      }
    }
    stage('Run Tests') {
      steps {
        sh 'mvn clean test -Dgrid.url=http://localhost:4444/wd/hub'
      }
      post {
        always {
          junit 'target/surefire-reports/*.xml'
          sh 'echo "---- Test output printed above ----"'
        }
      }
    }
  }
  post {
    always {
      dir(env.GRID_COMPOSE_DIR) {
        sh 'docker-compose down -v'
      }
    }
  }
}
git credentialsId: 'shweta7725277@gmail.com', url: 'https://github.com/shwetas5/devops-assignment-new.git'