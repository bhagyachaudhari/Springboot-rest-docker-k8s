Build & Run locally (Maven)

Build the JAR:
mvn clean package -DskipTests

Run locally:
java -jar target/Springboot-rest-docker-k8s-0.0.1-SNAPSHOT.jar
# then visit http://localhost:8080/api/hello

Build Docker image

# build
docker build -t yourdockerhubusername/Springboot-rest-docker-k8s:0.0.1-SNAPSHOT .
# run locally
docker run -p 8080:8080 yourdockerhubusername/Springboot-rest-docker-k8s:0.0.1-SNAPSHOT

Push to Docker Hub (or any registry):

docker login
docker push yourdockerhubusername/Springboot-rest-docker-k8s:0.0.1-SNAPSHOT

Deploy to Kubernetes
kubectl apply -f k8s/deployment.yaml
kubectl apply -f k8s/service.yaml

Get pods / service:
kubectl get pods -l app=Springboot-rest-docker-k8s
kubectl get svc Springboot-rest-docker-k8s-service



Quick commands summary

# build jar
mvn clean package -DskipTests
# build image
docker build -t <user>/Springboot-rest-docker-k8s:0.0.1-SNAPSHOT .
# push
docker push <user>/Springboot-rest-docker-k8s:0.0.1-SNAPSHOT
# deploy
kubectl apply -f k8s/deployment.yaml
kubectl apply -f k8s/service.yaml





