FROM eclipse-temurin:17
COPY target/jenkinsweb.jar jenkinsweb.jar
CMD [ "java","-jar","jenkinsweb.jar" ]