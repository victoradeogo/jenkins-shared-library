def call(String projectDirectory, String imageName, String imageTag) {
    echo "Building Docker image: ${imageName}:${imageTag}"
   dir(projectDirectory){
    sh """
        docker build -t ${imageName}:${imageTag} .
    """

    echo 'Docker image build completed!'
}
}
