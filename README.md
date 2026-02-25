# 📝 Vue3 TodoList - Spring Boot 全栈待办应用

一个基于 **Vue 3** 和 **Spring Boot** 的全栈待办事项管理应用，支持 Docker 容器化部署。

![Vue.js](https://img.shields.io/badge/Vue-3.5-4FC08D?logo=vue.js)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2-6DB33F?logo=spring-boot)
![Docker](https://img.shields.io/badge/Docker-✓-2496ED?logo=docker)
![License](https://img.shields.io/badge/License-MIT-green)

---

## ✨ 功能特性

- ✅ **添加待办** - 输入内容后按回车或点击按钮
- ✅ **编辑待办** - 双击文字进入编辑模式
- ✅ **标记完成** - 点击复选框切换状态
- ✅ **删除待办** - 一键删除
- ✅ **实时统计** - 显示剩余数量和总数
- ✅ **响应式设计** - 适配手机和电脑

---

## 🚀 快速开始

```bash
# 1. 克隆项目
git clone https://github.com/difeizheng/todo-vue3-springboot.git
cd todo-vue3-springboot

# 2. 编译后端
cd todo-backend
mvn clean package -DskipTests
cd ..

# 3. 启动服务
docker-compose up -d

# 4. 访问应用
# 前端：http://localhost/
# 后端 API：http://localhost:8081/api/todos
```

---

## 📡 API 文档

| 方法 | 路径 | 描述 |
|------|------|------|
| `GET` | `/api/todos` | 获取所有待办 |
| `POST` | `/api/todos` | 创建待办 |
| `PUT` | `/api/todos/{id}` | 更新待办 |
| `DELETE` | `/api/todos/{id}` | 删除待办 |

---

## 🐳 Docker 管理

```bash
# 查看状态
docker-compose ps

# 查看日志
docker-compose logs -f

# 重启服务
docker-compose restart

# 停止服务
docker-compose down
```

---

## 📄 许可证

MIT License - 查看 [LICENSE](LICENSE) 文件

---

**如果这个项目对你有帮助，请给一个 ⭐ Star！**