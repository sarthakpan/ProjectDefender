#!/bin/bash
newip=$(curl -s ifconfig.me)

#Spring Boot Ip update
sed -ri 's/(\b[0-9]{1,3}\.){3}[0-9]{1,3}\b'/$newip/ ProjectDefenderAPI/src/main/resources/application.properties
sed -ri 's/(\b[0-9]{1,3}\.){3}[0-9]{1,3}\b'/$newip/ ProjectDefenderAPI/src/main/java/first/controller/DataController.java
sed -ri 's/(\b[0-9]{1,3}\.){3}[0-9]{1,3}\b'/$newip/ ProjectDefenderAPI/src/main/java/first/controller/BackendController.java

#Angular Ip Update
sed -ri 's/(\b[0-9]{1,3}\.){3}[0-9]{1,3}\b'/$newip/ Angular/src/app/Services