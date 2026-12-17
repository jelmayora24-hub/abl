pipeline {
    agent any

    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Build Produk') {
            steps {
                dir('Produk') {
                    sh 'chmod +x mvnw && ./mvnw clean package -DskipTests'
                }
            }
        }

        stage('Test') {
            steps {
                echo 'Menjalankan pengecekan build produk...'
                sh 'ls -lh Produk/target/*.jar'
            }
        }

        stage('Deploy') {
            steps {
                echo 'Build berhasil! Aplikasi Produk siap dijalankan.'
            }
        }
    }
}
