# jenkins-shared-library
Reusable Jenkins Pipeline Shared Library

# Jenkins Shared Library

A reusable Jenkins Pipeline Shared Library for automating Maven builds, Docker image creation, container execution, and publishing images to Docker Hub.

## Repository Structure

```text
jenkins-shared-library/
├── vars/
│   ├── buildApp.groovy
│   ├── buildDockerImage.groovy
│   ├── pushDockerImage.groovy
│   └── runDockerContainer.groovy
└── README.md
```

## Available Pipeline Steps

### 1. buildApp

Builds and packages a Maven application.

**Usage:**

```groovy
buildApp('maven-demo')
```

**Parameter:**
- `projectDirectory`: Maven project directory.

### 2. buildDockerImage

Builds a Docker image from the project's Dockerfile.

**Usage:**

```groovy
buildDockerImage(
    'maven-demo',
    'victor160/maven-demo',
    '1.0-SNAPSHOT'
)
```

**Parameters:**
- `projectDirectory`: Directory containing the Dockerfile.
- `imageName`: Docker image name.
- `imageTag`: Docker image tag.

### 3. pushDockerImage

Authenticates with Docker Hub using Jenkins credentials and pushes the image.

**Usage:**

```groovy
pushDockerImage(
    'victor160/maven-demo',
    '1.0-SNAPSHOT',
    'dockerhub-practice'
)
```

**Parameters:**
- `imageName`: Docker image name.
- `imageTag`: Docker image tag.
- `credentialsId`: Jenkins credential ID for Docker Hub authentication.

### 4. runDockerContainer

Runs the Docker container and removes it after execution.

**Usage:**

```groovy
runDockerContainer(
    'victor160/maven-demo',
    '1.0-SNAPSHOT'
)
```

**Parameters:**
- `imageName`: Docker image name.
- `imageTag`: Docker image tag.

## Jenkins Configuration

Configure the library under:

**Manage Jenkins → System → Global Pipeline Libraries**

Example configuration:

- Name: `jenkins-shared-library`
- Default version: `v1.0.0`
- Retrieval method: Modern SCM
- SCM: Git
- Repository URL: `https://github.com/victoradeogo/jenkins-shared-library.git`

## Using the Library in a Jenkinsfile

Load the library explicitly:

```groovy
@Library('jenkins-shared-library') _

pipeline {
    agent any

    stages {
        stage('Build Application') {
            steps {
                buildApp('maven-demo')
            }
        }
    }
}
```

A specific library version can also be selected:

```groovy
@Library('jenkins-shared-library@v1.1.0') _
```

## Important Notes

- Store reusable pipeline functions in the `vars/` directory.
- Jenkins credentials should be managed through Jenkins Credentials, not hardcoded in scripts.
- Use version tags to control which Shared Library version production pipelines consume.
- Test library changes before promoting a new version.

## Author

Victor Adeogo


