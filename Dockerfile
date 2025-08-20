FROM openjdk:21-jdk
ADD target/docker-student-api.jar docker-student-api.jar
ENTRYPOINT ["java","-jar","/docker-student-api.jar"]