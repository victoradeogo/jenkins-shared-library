
def call(String imageName, String imageTag, String credentialsId) {

    withCredentials([usernamePassword(
        credentialsId: credentialsId,
        usernameVariable: 'DOCKER_USER',
        passwordVariable: 'DOCKER_PASS'
    )]) {

        withEnv([
            "IMAGE_NAME=${imageName}",
            "IMAGE_TAG=${imageTag}"
        ]) {

            sh '''
                set +x

                trap 'docker logout >/dev/null 2>&1 || true' EXIT

                echo "$DOCKER_PASS" | docker login \
                    --username "$DOCKER_USER" \
                    --password-stdin

                docker push "$IMAGE_NAME:$IMAGE_TAG"
            '''
        }
    }
}
