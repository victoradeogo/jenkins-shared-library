def call(String imageName, String imageTag) {

    echo "Running Docker container: ${imageName}:${imageTag}"

    sh """
        docker run --rm ${imageName}:${imageTag}
    """

    echo 'Docker container execution completed successfully!'
}
