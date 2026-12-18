
def call() {
    echo 'Building Maven application...'

    dir('maven-demo') {
        sh 'mvn package -DskipTests'
    }

    echo 'Maven build completed!'
}


