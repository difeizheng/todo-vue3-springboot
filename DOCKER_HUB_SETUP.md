# 🐳 Docker Hub 自动推送配置指南

## 📋 前提条件

1. **Docker Hub 账户** - 如果没有，访问 https://hub.docker.com 注册
2. **GitHub 仓库** - 代码已推送到 GitHub
3. **网络连接** - 能访问 GitHub 和 Docker Hub

---

## 🔧 配置步骤

### 步骤 1：创建 Docker Hub 仓库

1. 登录 https://hub.docker.com
2. 点击 **"Create Repository"**
3. 填写信息：
   - **Name**: `todo-backend`
   - **Description**: `Vue3 TodoList Spring Boot Backend`
   - **Visibility**: Public（公开）或 Private（私有）
4. 点击 **"Create"**

---

### 步骤 2：配置 GitHub Secrets

1. 打开你的 GitHub 仓库：https://github.com/difeizheng/todo-vue3-springboot
2. 进入 **Settings** → **Secrets and variables** → **Actions**
3. 点击 **"New repository secret"**
4. 添加以下密钥：

| Name | Value | 说明 |
|------|-------|------|
| `DOCKER_USERNAME` | 你的 Docker Hub 用户名 | 例如：difei |
| `DOCKER_PASSWORD` | Docker Hub Access Token | 见下方获取方法 |

---

### 🔑 获取 Docker Hub Access Token

**不要使用登录密码！** 使用 Access Token 更安全：

1. 登录 Docker Hub
2. 点击右上角头像 → **"Account Settings"**
3. 左侧菜单 **"Security"**
4. 点击 **"New Access Token"**
5. 填写：
   - **Access Token Description**: `GitHub Actions CI`
   - **Expiration**: 选择过期时间（建议 90 天）
   - **Read, Write & Delete** 权限
6. 点击 **"Generate"**
7. **复制 Token**（只显示一次，妥善保存！）
8. 粘贴到 GitHub Secrets 的 `DOCKER_PASSWORD`

---

### 步骤 3：更新 GitHub Actions Workflow

编辑 `.github/workflows/ci.yml`，修改 Docker 用户名：

```yaml
- name: Login to Docker Hub
  uses: docker/login-action@v3
  with:
    username: ${{ secrets.DOCKER_USERNAME }}  # 你的 Docker Hub 用户名
    password: ${{ secrets.DOCKER_PASSWORD }}

- name: Build and push
  uses: docker/build-push-action@v5
  with:
    context: ./todo-backend
    push: true
    tags: ${{ secrets.DOCKER_USERNAME }}/todo-backend:latest
          ${{ secrets.DOCKER_USERNAME }}/todo-backend:${{ github.sha }}
```

---

### 步骤 4：推送代码到 GitHub

```bash
cd D:\openclaw\workspace
git push origin master
```

---

### 步骤 5：触发自动构建

推送代码后，GitHub Actions 会自动触发：

1. 访问仓库的 **"Actions"** 标签页
2. 查看工作流运行状态
3. 等待构建完成（约 5-10 分钟）
4. 成功后，Docker 镜像会推送到你的 Docker Hub 仓库

---

## ✅ 验证

### 检查 Docker Hub

1. 访问 https://hub.docker.com/r/你的用户名/todo-backend
2. 应该看到 `latest` 标签的镜像
3. 查看镜像大小和推送时间

### 本地拉取测试

```bash
# 拉取镜像
docker pull 你的用户名/todo-backend:latest

# 运行测试
docker run -p 8080:8080 你的用户名/todo-backend:latest

# 访问 API
curl http://localhost:8080/api/todos
```

---

## 🔄 自动触发条件

配置完成后，以下操作会自动触发构建：

| 事件 | 触发 | 动作 |
|------|------|------|
| **Push to master** | ✅ 是 | 构建 + 推送镜像 |
| **Pull Request** | ✅ 是 | 构建 + 测试（不推送） |
| **手动触发** | ✅ 是 | 在 Actions 页面点击 "Run workflow" |

---

## 🏷️ 镜像标签策略

当前配置会推送两个标签：

1. **`latest`** - 最新构建
2. **`{github.sha}`** - Git commit SHA（便于回滚）

例如：
```bash
docker pull difei/todo-backend:latest
docker pull difei/todo-backend:10a0a99f8b2c3d4e5f6a7b8c9d0e1f2a3b4c5d6
```

---

## 🛡️ 安全建议

### 1. 使用私有仓库（可选）

如果不想公开镜像：
- Docker Hub 仓库设为 Private
- GitHub 仓库设为 Private

### 2. 定期更新 Token

- Access Token 设置 90 天过期
- 过期前在 Docker Hub 重新生成
- 更新 GitHub Secrets

### 3. 限制推送权限

在 Docker Hub 的 Access Token 配置中：
- 只给必要的权限（Read + Write）
- 不要给 Delete 权限（除非需要）

---

## 📊 监控和日志

### GitHub Actions 日志

1. 访问仓库 **Actions** 标签页
2. 点击具体的工作流运行
3. 查看每一步的详细日志

### Docker Hub 活动

1. 访问 Docker Hub 仓库页面
2. 查看 **"Tags"** 标签页
3. 查看推送历史和镜像大小

---

## 🚨 常见问题

### Q1: 构建失败 "unauthorized: authentication required"

**解决**：
- 检查 GitHub Secrets 是否正确配置
- 确认 Docker Hub Access Token 未过期
- 验证 Token 权限包含 Write

### Q2: 镜像推送失败 "denied: requested access to the resource is denied"

**解决**：
- 确认 Docker Hub 仓库名称正确
- 检查用户名是否匹配
- 确认仓库存在且你有写入权限

### Q3: 构建超时 "Error: Build timed out"

**解决**：
- GitHub Actions 免费用户限时 6 小时
- 优化 Dockerfile 减少构建时间
- 使用 Docker 层缓存

---

## 📝 完整配置示例

### ci.yml 完整配置

```yaml
name: Build and Push Docker Image

on:
  push:
    branches: [ master ]
  pull_request:
    branches: [ master ]
  workflow_dispatch:  # 允许手动触发

jobs:
  build:
    runs-on: ubuntu-latest
    
    steps:
    - uses: actions/checkout@v4
    
    - name: Set up JDK 17
      uses: actions/setup-java@v4
      with:
        java-version: '17'
        distribution: 'temurin'
        cache: maven
    
    - name: Build with Maven
      run: mvn clean package -DskipTests
      working-directory: ./todo-backend
    
    - name: Test with Maven
      run: mvn test
      working-directory: ./todo-backend

  docker:
    needs: build
    runs-on: ubuntu-latest
    if: github.event_name == 'push' && github.ref == 'refs/heads/master'
    
    steps:
    - uses: actions/checkout@v4
    
    - name: Set up Docker Buildx
      uses: docker/setup-buildx-action@v3
    
    - name: Login to Docker Hub
      uses: docker/login-action@v3
      with:
        username: ${{ secrets.DOCKER_USERNAME }}
        password: ${{ secrets.DOCKER_PASSWORD }}
    
    - name: Build and push
      uses: docker/build-push-action@v5
      with:
        context: ./todo-backend
        push: true
        tags: |
          ${{ secrets.DOCKER_USERNAME }}/todo-backend:latest
          ${{ secrets.DOCKER_USERNAME }}/todo-backend:${{ github.sha }}
        cache-from: type=registry,ref=${{ secrets.DOCKER_USERNAME }}/todo-backend:buildcache
        cache-to: type=inline
```

---

## 🎉 完成！

配置完成后，每次推送代码到 master 分支，都会自动：

1. ✅ 编译 Java 代码
2. ✅ 运行测试
3. ✅ 构建 Docker 镜像
4. ✅ 推送到 Docker Hub

**镜像地址**: `docker.io/你的用户名/todo-backend:latest`

**使用镜像**:
```bash
docker run -p 8081:8080 你的用户名/todo-backend:latest
```

---

有问题随时问我！😊
