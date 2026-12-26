pipeline {
    agent any

    environment {
        APP_NAME = 'produk-service'
        IMAGE_NAME = 'produk-service-local'
        HOST_PORT = '8081'
        CONTAINER_PORT = '8081'
        MAVEN_REPO = 'C:\\Users\\acer\\.m2\\repository'
    }

    stages {
        stage('1. Checkout Code') {
            steps {
                echo 'Mengambil kode terbaru dari GitHub...'
                checkout scm
            }
        }

        stage('2. Compile') {
            steps {
                echo 'Melakukan compile source code Produk...'
                dir('Produk') {
                    bat "mvnw.cmd clean compile -Dmaven.repo.local=\"${MAVEN_REPO}\""
                }
            }
        }

        stage('3. Test') {
            steps {
                echo 'Menjalankan unit test Produk...'
                dir('Produk') {
                    bat "mvnw.cmd test -Dmaven.repo.local=\"${MAVEN_REPO}\""
                }
            }
        }

        stage('4. Package JAR') {
            steps {
                echo 'Membuat file JAR Produk...'
                dir('Produk') {
                    bat "mvnw.cmd package -DskipTests -Dmaven.repo.local=\"${MAVEN_REPO}\""
                }
            }
        }

        stage('5. Build Docker Image') {
            steps {
                echo 'Membuat Docker Image produk-service...'
                dir('Produk') {
                    bat "docker build -t ${IMAGE_NAME}:${BUILD_NUMBER} -t ${IMAGE_NAME}:latest ."
                }
            }
        }

        stage('6. Deploy ke Docker Desktop') {
            steps {
                echo 'Menjalankan container produk-service di Docker Desktop...'
                bat "docker stop ${APP_NAME} || exit 0"
                bat "docker rm ${APP_NAME} || exit 0"
                bat "docker run -d --name ${APP_NAME} -p ${HOST_PORT}:${CONTAINER_PORT} ${IMAGE_NAME}:latest"
            }
        }
    }

    post {
        success {
            echo "Sukses! Service produk berjalan di http://localhost:${HOST_PORT}"
        }
        failure {
            echo "Build gagal. Periksa log pada stage yang berwarna merah."
        }
    }
}
