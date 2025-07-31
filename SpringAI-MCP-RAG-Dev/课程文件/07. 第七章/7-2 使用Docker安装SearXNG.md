# 使用Docker安装SearXNG

```
docker pull searxng/searxng:latest
```

```
docker run -p 6080:8080 `
         --name searxng `
         -d --restart=always `
         -v "D:\docker-SearXNG:/etc/searxng" `
         -e "BASE_URL=http://localhost:$PORT/" `
         -e "INSTANCE_NAME=siven-instance" `
         searxng/searxng
```

访问地址：
http://127.0.0.1:6080

api地址：
http://localhost:6080/search?q=风间影月&format=json

添加json等格式：
找到配置文件：D:\docker-SearXNG/settings.yml
修改以下部分：
search:
formats:
- html
- json  # 确保包含 json
- rss
- atom

enable_api: true  # 启用 API 访问

```
docker run -p 6080:8080 `
  --name searxng `
  -d --restart=always `
  -v "D:\docker-SearXNG:/etc/searxng" `
  -v "D:\docker-SearXNG\settings.yml:/etc/searxng/settings.yml" `   //将位于 D:\docker-SearXNG\settings.yml 的配置文件挂载到容器中。
  -e "BASE_URL=http://localhost:@PORT/" `
  -e "INSTANCE_NAME=siven-instance" `
  searxng/searxng

```
