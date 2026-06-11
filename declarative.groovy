pipeline {
    agent any

    stages {
        stage('Pull') {
            steps {
               git 'https://github.com/atharvsalunke2005-cell/insta-app.git'
            }
        }
        stage('Build') {
            steps {
                echo 'Building..'
            }
        }
        stage('Test') {
            steps {
                echo 'Testing..'
            }
        }
        stage('Deploy') {
            steps {
                echo 'Deploying....'
            }
        }
    }
}