
def call() {
    echo 'Building Maven application...'

    dir('maven-demo') {
        sh 'mvn clean package -DskipTests'
    }

    echo 'Maven build completed!'
}
