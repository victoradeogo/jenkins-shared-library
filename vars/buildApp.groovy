def call(String projectDirectory) {
    echo "Building project in ${projectDirectory}"

    dir(projectDirectory) {
        sh 'mvn package -DskipTests'
    }

    echo 'Maven build completed!'
}


