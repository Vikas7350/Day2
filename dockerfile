FROM eclipse-temurin:21-jdk
WORKDIR /app
COPY day4.java .
RUN javac day4.java
CMD ["java", "day4"]
