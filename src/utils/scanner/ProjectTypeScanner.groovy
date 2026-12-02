package utils.scanner

class ProjectTypeScanner implements Serializable {

    def steps

    ProjectTypeScanner(steps) {
        this.steps = steps
    }

    def scan() {
        if (steps.fileExists('package.json')) {
            return 'React / Node.js'
        }

        if (steps.fileExists('pom.xml')) {
            return 'Spring / Maven'
        }

        if (steps.fileExists('build.gradle') ||
            steps.fileExists('build.gradle.kts')) {
            return 'Spring / Gradle'
        }

        return 'Unknown project'
    }
}