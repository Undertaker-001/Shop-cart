# Giai đoạn 1: dùng Maven + JDK 17 để build ra file .war
FROM maven:3.9-eclipse-temurin-17 AS build
WORKDIR /app
COPY pom.xml .
COPY src ./src
RUN mvn -B clean package -DskipTests

# Giai đoạn 2: chạy file .war trên Tomcat 10.1
FROM tomcat:10.1-jdk17-temurin
# Xoá các app mặc định của Tomcat
RUN rm -rf /usr/local/tomcat/webapps/*
# Đổi tên war thành ROOT.war để app chạy ở đường dẫn gốc "/"
COPY --from=build /app/target/*.war /usr/local/tomcat/webapps/ROOT.war

# Render truyền cổng qua biến PORT; sửa server.xml theo cổng đó rồi chạy Tomcat
ENV PORT=8080
EXPOSE 8080
CMD ["sh", "-c", "sed -i \"s/port=\\\"8080\\\"/port=\\\"${PORT}\\\"/\" /usr/local/tomcat/conf/server.xml && catalina.sh run"]