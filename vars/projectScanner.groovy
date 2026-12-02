import utils.scanner.ProjectTypeScanner

def call() {
    def scanner = new ProjectTypeScanner(this)
    def result = scanner.scan()

    echo "The project is: ${result}"
}