# Docker安装MySQL9

### 下载MySQL9
```
docker pull mysql:9.3.0
```
下载完毕，检查镜像：
```
docker images
```

### 运行MySQL9

创建目录
```
mkdir "D:\DockerContainers\mysql9.3.0\log"
mkdir "D:\DockerContainers\mysql9.3.0\data"
mkdir "D:\DockerContainers\mysql9.3.0\conf"
mkdir "D:\DockerContainers\mysql9.3.0\mysql-files"
```

使用如下命令来启动mysql容器：
```
（将容器内3306映射到主机3308）
docker run -p 3308:3306 --name mysql9 ^
-v D:\DockerContainers\mysql9.3.0\log:/var/log/mysql ^
-v D:\DockerContainers\mysql9.3.0\data:/var/lib/mysql ^
-v D:\DockerContainers\mysql9.3.0\conf:/etc/mysql/conf.d ^
-v D:\DockerContainers\mysql9.3.0\mysql-files:/var/lib/mysql-files ^
-e MYSQL_ROOT_PASSWORD=123456 ^
-d mysql:9.3.0 ^
--character-set-server=utf8mb4 --collation-server=utf8mb4_unicode_ci
```

其他命令：
```
docker start mysql
docker stop mysql
docker restart mysql
```