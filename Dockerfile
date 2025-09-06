FROM eclipse-temurin:17
COPY target/secdevops.jar secdevops.jar
CMD ["java","-jar","secdevops.jar"] 