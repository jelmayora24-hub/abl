pipeline {
    agent any

    stages {
        stage('Checkout') {
            steps {
                git branch: 'main', url: 'https://github.com/jelmayora24-hub/ABL_2411081012.git'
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
