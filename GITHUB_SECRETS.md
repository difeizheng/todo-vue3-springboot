# 🔐 GitHub Secrets 配置清单

## 必需配置

访问：https://github.com/difeizheng/todo-vue3-springboot/settings/secrets/actions

### Docker Hub 认证

| Secret Name | Value | 获取方式 |
|-------------|-------|----------|
| `DOCKER_USERNAME` | 你的 Docker Hub 用户名 | https://hub.docker.com → 右上角头像 |
| `DOCKER_PASSWORD` | Docker Hub Access Token | Account Settings → Security → New Access Token |

---

## 📝 配置步骤

### 1. 添加 DOCKER_USERNAME

1. 点击 **"New repository secret"**
2. Name: `DOCKER_USERNAME`
3. Value: 你的 Docker Hub 用户名（例如：difei）
4. 点击 **"Add secret"**

### 2. 添加 DOCKER_PASSWORD

1. **获取 Access Token**：
   - 登录 https://hub.docker.com
   - 点击右上角头像 → **"Account Settings"**
   - 左侧菜单 **"Security"**
   - 点击 **"New Access Token"**
   - Description: `GitHub Actions CI`
   - Expiration: `90 days`
   - Read, Write & Delete 权限
   - 点击 **"Generate"**
   - **复制 Token**（只显示一次！）

2. **添加到 GitHub**：
   - Name: `DOCKER_PASSWORD`
   - Value: 刚才复制的 Token
   - 点击 **"Add secret"**

---

## ✅ 验证配置

添加完成后，Secrets 列表应该显示：

```
DOCKER_USERNAME    Added on [date]
DOCKER_PASSWORD    Added on [date]
```

---

## 🚀 测试自动推送

1. 推送代码到 master：
   ```bash
   git push origin master
   ```

2. 查看 Actions：
   - 访问 https://github.com/difeizheng/todo-vue3-springboot/actions
   - 应该看到 "Build and Push Docker Image" 工作流正在运行

3. 等待完成（约 5-10 分钟）

4. 验证 Docker Hub：
   - 访问 https://hub.docker.com/r/你的用户名/todo-backend
   - 应该看到 `latest` 标签的镜像

---

## 🔒 安全提示

- ✅ **不要**在代码中硬编码密码
- ✅ **不要**分享 Access Token
- ✅ **定期更新** Token（建议 90 天）
- ✅ **限制权限** - 只给必要的权限

---

## 📊 监控

### GitHub Actions 日志
- 访问仓库 **Actions** 标签页
- 点击具体的工作流运行
- 查看 "Build and push" 步骤的日志

### Docker Hub 活动
- 访问 Docker Hub 仓库
- 查看 **"Tags"** 标签页
- 确认镜像已推送成功

---

## 🛠️ 故障排查

### 构建失败：unauthorized

```
Error: unauthorized: authentication required
```

**解决**：
1. 检查 Secrets 是否正确配置
2. 确认 Access Token 未过期
3. 验证 Token 权限包含 Write

### 推送失败：denied

```
Error: denied: requested access to the resource is denied
```

**解决**：
1. 确认 Docker Hub 仓库已创建
2. 检查用户名是否匹配
3. 确认仓库名称正确（todo-backend）

---

配置完成后，每次推送代码都会自动构建并推送 Docker 镜像！🎉
