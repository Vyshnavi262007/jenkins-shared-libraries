def call(String project, String ImageTag, String dockerhubuser){
  withCredential(usernamePassword(credentialsId:'dockerHubCred',passwordVariable: 'dockerHubPass', usernameVariable: 'dockerHubUser')]){
    sh "docker login -u ${dockerhubuser} -p ${dockerhubpass}"
  }
  sh "docker push ${dockerhubuser}/${Project}:${ImageTag}"
}
