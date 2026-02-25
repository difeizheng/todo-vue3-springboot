# 🐳 Docker 部署指南

## 项目结构

```
workspace/
├── docker-compose.yml            # Docker 编排配置
├── DOCKER.md                     # 本文档
├── todo-frontend/                # 前端项目
│   ├── TodoList.vue
│   ├── todo-backend-test.html
│   ├── todo-test.html
│   └── nginx.conf
└── todo-backend/                 # 后端 Spring Boot 项目
```

---

## 🚀 快速启动

### 启动所有服务

```bash
cd D:\openclaw\workspace

# 启动（第一次构建需要 5-10 分钟）
docker-compose up -d --build

# 查看状态
docker-compose ps

# 查看日志
docker-compose logs -f

# 停止
docker-compose down
```

**访问地址：**
- 前端：http://localhost:8080
- 后端 API：http://localhost:8081/api/todos
- H2 控制台：http://localhost:8081/h2-console

---

## 📦 Docker 命令速查

### 容器管理

```bash
# 查看所有容器
docker ps -a

# 启动/停止/重启
docker start todo-backend
docker stop todo-backend
docker restart todo-backend

# 查看日志
docker logs todo-backend
docker logs -f todo-backend
docker logs --tail 100 todo-backend

# 进入容器
docker exec -it todo-backend sh
docker exec -it todo-frontend sh

# 删除容器
docker rm todo-backend
docker rm -f todo-backend
```

### 镜像管理

```bash
# 查看镜像
docker images

# 删除镜像
docker rmi eclipse-temurin:17-jdk-alpine

# 清理未使用镜像
docker image prune
```

### 网络管理

```bash
# 查看网络
docker network ls

# 查看网络详情
docker network inspect workspace_todo-network
```

### 卷管理

```bash
# 查看卷
docker volume ls

# 删除卷
docker volume rm <volume-name>
```

---

## 🔍 故障排查

### 1. 端口被占用

**错误：** `Bind for 0.0.0.0:8080 failed: port is already allocated`

**解决：**
```bash
# 查找占用端口的进程
netstat -ano | findstr :8080

# 或修改 docker-compose.yml 端口
ports:
  - "8082:80"  # 改用 8082
```

### 2. Docker Desktop 未启动

**错误：** `Cannot connect to the Docker daemon`

**解决：**
1. 启动 Docker Desktop
2. 等待托盘图标变绿
3. 验证：`docker version`

### 3. 后端构建失败

**查看日志：**
```bash
docker logs todo-backend
```

**常见原因：**
- Maven 依赖下载失败 → 检查网络
- 端口冲突 → 修改配置
- 内存不足 → 增加 Docker 资源

### 4. 前端无法访问后端

**检查网络：**
```bash
docker network inspect workspace_todo-network
```

**确认容器在同一网络：**
```bash
docker inspect todo-backend --format='{{.NetworkSettings.Networks}}'
docker inspect todo-frontend --format='{{.NetworkSettings.Networks}}'
```

---

## 📊 监控

### 资源使用

```bash
# 实时查看容器资源
docker stats

# 查看容器进程
docker top todo-backend
```

### 健康检查

```bash
# 检查后端健康
curl http://localhost:8081/actuator/health

# 检查前端
curl http://localhost:8080
```

---

## 🧹 清理

### 安全清理

```bash
# 停止并删除容器
docker-compose down

# 删除未使用镜像
docker image prune

# 删除未使用卷
docker volume prune
```

### 彻底清理

```bash
# 删除所有容器、镜像、卷、网络
docker system prune -a --volumes

# ⚠️ 警告：这会删除所有 Docker 数据！
```

---

## 🔧 OpenClaw Docker Skill

使用 Docker skill 管理容器：

```bash
# 查看运行中的容器
docker ps

# 查看后端日志
docker logs todo-backend

# 重启后端
docker restart todo-backend

# 进入后端容器
docker exec -it todo-backend sh

# 查看资源使用
docker stats

# 清理未使用的资源
docker system prune
```

---

祝你部署顺利！🐳
