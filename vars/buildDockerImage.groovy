def call(String projectDirectory, String imageName, String imageTag) {
    echo "Building Docker image: ${imageName}:${imageTag}"

    dir(projectDirectory) {
        sh '''
            echo "=== Current directory ==="
            pwd

            echo "=== Directory contents ==="
            ls -la

            echo "=== Searching for Dockerfile ==="
            find .. -maxdepth 3 -iname Dockerfile -print
        '''

        sh """
            docker build -t ${imageName}:${imageTag} .
        """
    }

    echo 'Docker image build completed!'
}
