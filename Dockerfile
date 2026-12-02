FROM amazoncorretto:21-alpine

ENV TZ=Asia/Kolkata

RUN apk add --no-cache tzdata
RUN ln -fs /usr/share/zoneinfo/$TZ /etc/localtime

RUN mkdir -p /opt/ETMCS-DIR/config
RUN apk add ttf-dejavu

ARG JAR_FILE=target/*.jar


COPY ${JAR_FILE} api-tars.jar

ENTRYPOINT ["java","-jar","/api-tars.jar"]

