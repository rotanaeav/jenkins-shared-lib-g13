import utils.scanner.ProjectTypeScanner

def call() {
    def scanner = new ProjectTypeScanner(this)
    return scanner.scan()
}