import utils.docker.Constant;
def call(){
    sh"""
    whoami
    curl ifconfig.me
    echo "Welcome to Shared Library "
    echo ${Constant.EMAIL_MESSAGE}
    """
}