# Spring Boot Todo Backend - 使用挂载的 JAR
FROM eclipse-temurin:17-jdk-alpine

# 设置工作目录
WORKDIR /app

# JAR 文件通过 volume 挂载
# COPY 不需要

# 暴露端口
EXPOSE 8080

# 健康检查
HEALTHCHECK --interval=30s --timeout=10s --start-period=40s --retries=3 \
  CMD wget -q --spider http://localhost:8080/actuator/health || exit 1

# 启动应用
ENTRYPOINT ["java", "-jar", "app.jar"]
