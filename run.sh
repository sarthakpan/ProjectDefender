#!/bin/bash
newip=$(curl -s ifconfig.me)

#Spring Boot Ip update
sed -ri 's/(\b[0-9]{1,3}\.){3}[0-9]{1,3}\b'/$newip/ ProjectDefenderAPI/src/main/java/first/controller/DataController.java
sed -ri 's/(\b[0-9]{1,3}\.){3}[0-9]{1,3}\b'/$newip/ ProjectDefenderAPI/src/main/java/first/controller/BackendController.java

#Angular Ip Update
sed -ri 's/(\b[0-9]{1,3}\.){3}[0-9]{1,3}\b'/$newip/ Angular/src/app/Services/api.services.ts

cd ProjectDefenderAPI/
#mvn spring-boot:start > log.txt

cd ../Angular/
#ng serve --host=0.0.0.0 >log.txt &

cd ..
echo "Press Ctrl+C to exit"

control_c() {
	cd ProjectDefenderAPI/
	mvn spring-boot:stop
	cd ..
    kill -9 `pgrep -f ng\ serve`
    exit
}

#trap control_c SIGINT

#while true
#do
#    sleep 10
#done


echo $newip":4200"
