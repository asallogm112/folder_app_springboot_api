from openjdk:8

add ./target/app-1.jar  asa.jar

entrypoint java -jar asa.jar
  
