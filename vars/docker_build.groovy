def call(String ProjectName, String ImageTag, String DockerHubUser){
  sf "docker build -t ${DockerHubUser}/${ProjectName}:${ImageTag} ."
}
