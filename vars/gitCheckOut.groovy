// vars/gitCheckout.groovy
def call(Map config = [:]) {
    String repo   = config.repo ?: error('gitCheckout: repo is required')
    String branch = config.branch ?: 'main'
    String creds  = config.credentialsId ?: ''
    String dir    = config.dir ?: ''

    def doCheckout = {
        checkout([
            $class: 'GitSCM',
            branches: [[name: "*/${branch}"]],
            userRemoteConfigs: [[
                url: repo,
                credentialsId: creds
            ]]
        ])
    }

    echo "Checking out ${repo} @ ${branch}"

    if (dir) {
        dir(dir) { doCheckout() }
    } else {
        doCheckout()
    }
}