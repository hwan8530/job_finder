FROM eclipse-temurin:21-jre-alpine
WORKDIR /app

# 실행 가능한 jar 파일만 복사
COPY jobfinder-app/build/libs/*-SNAPSHOT.jar app.jar

ENV TZ=Asia/Seoul
ENTRYPOINT ["java", "-jar", "app.jar"]