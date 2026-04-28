FROM openjdk:17-jdk-slim
COPY target/*.jar app.jar
ENTRYPOINT ["java","-jar","/app.jar"]

   # Основные команды Docker (выучи их для защиты):
   # docker build -t beauty-app собрать образ приложения.
   # docker run -p 8080:8080 beauty-app запустить прил в контейнере
   # docker ps посмотреть запущенные контейнеры
   # docker images список всех собранных образов