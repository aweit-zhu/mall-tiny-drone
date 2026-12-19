# 該映象需要依賴的基礎映象
FROM adoptopenjdk/openjdk8
# 將當前目錄下的jar包複製到docker容器的/目錄下
ADD mall-tiny-drone-1.0-SNAPSHOT.jar /app.jar
# 宣告服務執行在8080埠
EXPOSE 8088
# 指定docker容器啟動時執行jar包
ENTRYPOINT ["java", "-jar","/app.jar"]
# 指定維護者的名字
MAINTAINER aweit
