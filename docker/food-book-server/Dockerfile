# 创建镜像
FROM openjdk:8u342-jre

# 设置工作目录
WORKDIR /app

# 拷贝 jar 包
COPY target/food-book-server-1.0.0.jar app.jar

# 创建日志目录
RUN mkdir -p /app/logs

# 暴露端口
EXPOSE 8080

# 健康检查
#HEALTHCHECK --interval=30s --timeout=3s --start-period=60s --retries=3 \
#  CMD wget --no-verbose --tries=1 --spider http://localhost:8080/actuator/health || exit 1

# 启动程序
ENTRYPOINT ["sh", "-c", "java $JAVA_OPTS -jar app.jar"]
