
#steps

部署流程
cvm 1:   42.192.126.232 (10.0.4.9) ,  cvm2 : 1.15.178.239 ()


docker run \
  --volume=/var/lib/drone:/data \
  --volume=/home/drone/src:/drone/src \
  --env=DRONE_GITHUB_CLIENT_ID=6312c9a62bffcc317872 \
  --env=DRONE_GITHUB_CLIENT_SECRET=b2f53d2ae802f3413c0cfcff2ede367d8c0087bf \
  --env=DRONE_RPC_SECRET=bea26a2221fd8090ea38720fc445eca6 \
  --env=DRONE_SERVER_HOST=124.71.159.95 \
  --env=DRONE_SERVER_PROTO=http \
  --env=DRONE_USER_CREATE=username:asallo,admin:true \
  --publish=80:80 \
  --publish=443:443 \
  --restart=always \
  --detach=true \
  --name=drone \
  drone/drone:1


docker run -d \
  -v /var/run/docker.sock:/var/run/docker.sock \
  -e DRONE_RPC_PROTO=http \
  -e DRONE_RPC_HOST=124.71.159.95 \
  -e DRONE_RPC_SECRET=bea26a2221fd8090ea38720fc445eca6 \
  -e DRONE_RUNNER_CAPACITY=2 \
  -e DRONE_RUNNER_NAME=${HOSTNAME} \
  -p 3000:3000 \
  --restart always \
  --name runner \
  drone/drone-runner-docker:1 \n

==============================================================================================================================

kind: pipeline
type: docker
name: pipeline_1409

steps:
- name: mvn package
  image: maven
  volumes:
  - name: mvn_settings
    path: /root/.m2/ 
  commands:  
  - mvn clean package -DskipTests=true

- name: scp files
  image: appleboy/drone-scp
  settings:
    host: 124.71.159.95
    username: root
    password: asa112llo.l
      
    port: 22
    target: ~/
    source: ./target/app-1.0.jar 
    
- name: ssh_cmd
  image: appleboy/drone-ssh
  settings:
    host: 124.71.159.95
    username: root
    password: asa112llo.l 
    
    port: 22
    script:
      - echo ------ ssh begin --------
      - docker rm -f app_web
      - docker rmi -f app_web
      - cd ~/target
      - docker build -t app_web -f ~/dockerfile_web .
      - docker run -itd --name=app_web -p 80:80  app_web
      - docker logs app_web
   
- name: notice
  image: clem109/drone-wechat
  settings:
    corpid: wwa5227aa993f17c36
    corp_secret: TL0OS_OoNpXVAO4hUk8iYadb8vOLIe-H_Iqkfy1Lb8Y
    agent_id: 1000002
    title: ${DRONE_REPO_NAME}
    description: "${DRONE_BUILD_NUMBER} : ${DRONE_BUILD_STATUS} .  see here : ${DRONE_BUILD_LINK} "
    btn_txt: anniuss
    msg_url: ${DRONE_BUILD_LINK}
    
volumes:
- name: mvn_settings
  host: 
    path: /root/



<settings xmlns="http://maven.apache.org/SETTINGS/1.1.0" xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
  xsi:schemaLocation="http://maven.apache.org/SETTINGS/1.1.0 http://maven.apache.org/xsd/settings-1.1.0.xsd">

    <mirrors>
        <mirror>
            <id>aliyunmaven</id>
            <mirrorOf>*</mirrorOf>
            <name>阿里云公共仓库</name>
        <url>https://maven.aliyun.com/repository/public</url>
        </mirror>
    </mirrors> 
</settings>



es:
sysctl -w vm.max_map_count=262144
docker run -p 9200:9200 -p 9300:9300   -e "discovery.type=single-node" -itd --name es  docker.elastic.co/elasticsearch/elasticsearch:7.5.2

curl -XDELETE '42.192.126.232:9200/index_shop'
