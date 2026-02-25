# 📝 Vue3 TodoList + Spring Boot 后端

完整的待办事项应用，前端使用 Vue 3，后端使用 Spring Boot 3。

---

## 📁 项目结构

```
workspace/
├── TodoList.vue              # Vue3 单文件组件（对接后端版）
├── todo-test.html            # 独立测试页面（localStorage 版）
├── todo-backend-test.html    # 独立测试页面（后端 API 版）
├── README.md                 # 本文件
└── todo-backend/             # Spring Boot 后端项目
    ├── pom.xml               # Maven 配置
    └── src/main/
        ├── java/com/example/todo/
        │   ├── TodoBackendApplication.java    # 主入口
        │   ├── config/WebConfig.java          # 跨域配置
        │   ├── controller/TodoController.java # REST 控制器
        │   ├── dto/TodoDTO.java               # 数据传输对象
        │   ├── entity/Todo.java               # 实体类
        │   ├── exception/                     # 异常处理
        │   ├── repository/TodoRepository.java # 数据访问层
        │   └── service/TodoService.java       # 业务逻辑层
        └── resources/
            └── application.properties         # 应用配置
```

---

## 🚀 快速启动

### 1️⃣ 启动后端（Spring Boot）

```bash
# 进入后端项目目录
cd todo-backend

# 方式 A：使用 Maven（需要安装 Maven）
mvn spring-boot:run

# 方式 B：使用 Maven Wrapper（如果有）
./mvnw spring-boot:run

# 方式 C：打包后运行
mvn clean package
java -jar target/todo-backend-1.0.0.jar
```

**启动成功后会看到：**
```
✅ Todo Backend 启动成功！
📍 API 地址：http://localhost:8080/api/todos
📍 H2 控制台：http://localhost:8080/h2-console
```

### 2️⃣ 打开前端页面

直接用浏览器打开以下任一文件：

- **`todo-backend-test.html`** - 独立 HTML 页面（推荐，对接后端）
- **`TodoList.vue`** - Vue 组件（需要在 Vue 项目中使用）

---

## 🧪 测试 API

### 使用 curl 测试

```bash
# 获取所有待办
curl http://localhost:8080/api/todos

# 创建待办
curl -X POST http://localhost:8080/api/todos \
  -H "Content-Type: application/json" \
  -d '{"text":"学习 Spring Boot","completed":false}'

# 更新待办
curl -X PUT http://localhost:8080/api/todos/1 \
  -H "Content-Type: application/json" \
  -d '{"text":"学习 Spring Boot","completed":true}'

# 删除待办
curl -X DELETE http://localhost:8080/api/todos/1
```

### 使用 Postman

导入以下集合测试：

1. 打开 Postman
2. 创建新集合 "Todo API"
3. 添加 4 个请求（GET/POST/PUT/DELETE）
4. Base URL: `http://localhost:8080/api/todos`

---

## 🗄️ 数据库

**H2 内存数据库配置：**

- **URL**: `jdbc:h2:mem:tododb`
- **用户名**: `sa`
- **密码**: （空）

**访问 H2 控制台：**
1. 浏览器打开：http://localhost:8080/h2-console
2. 使用上述配置登录
3. 可以查看 `todos` 表数据

**改为 MySQL 配置（可选）：**

修改 `application.properties`：
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/tododb?useSSL=false&serverTimezone=UTC
spring.datasource.username=root
spring.datasource.password=yourpassword
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver
spring.jpa.database-platform=org.hibernate.dialect.MySQLDialect
```

---

## 📡 API 文档

### GET /api/todos
获取所有待办事项

**响应示例：**
```json
[
  {
    "id": 1,
    "text": "学习 Vue3",
    "completed": false,
    "createdAt": "2026-02-25T15:30:00",
    "updatedAt": "2026-02-25T15:30:00"
  }
]
```

### POST /api/todos
创建新待办

**请求体：**
```json
{
  "text": "新待办事项",
  "completed": false
}
```

### PUT /api/todos/{id}
更新待办

**请求体：**
```json
{
  "text": "更新后的内容",
  "completed": true
}
```

### DELETE /api/todos/{id}
删除待办

**响应：** 200 OK

---

## 🔧 环境要求

| 工具 | 版本 | 说明 |
|------|------|------|
| Java | 17+ | Spring Boot 3 要求 |
| Maven | 3.6+ | 构建工具 |
| Node.js | 18+ | （可选）如果用 Vue CLI |
| 浏览器 | 现代浏览器 | Chrome/Edge/Firefox |

---

## 🎯 功能清单

### 前端功能
- ✅ 添加待办事项
- ✅ 显示待办列表
- ✅ 标记完成/未完成
- ✅ 删除待办事项
- ✅ 双击编辑待办
- ✅ 显示剩余待办数量
- ✅ 加载状态提示
- ✅ 错误处理和重试
- ✅ 响应式设计

### 后端功能
- ✅ RESTful API
- ✅ Spring Data JPA
- ✅ H2 内存数据库
- ✅ 全局异常处理
- ✅ 数据验证（Jakarta Validation）
- ✅ 跨域配置（CORS）
- ✅ Lombok 简化代码
- ✅ 分层架构（Controller/Service/Repository）

---

## 🐛 常见问题

### 1. 后端启动失败

**错误：** `Port 8080 was already in use`

**解决：** 修改 `application.properties`
```properties
server.port=8081
```

### 2. 前端无法连接后端

**检查：**
1. 后端是否启动成功
2. 访问 http://localhost:8080/api/todos 是否能返回 JSON
3. 浏览器控制台是否有 CORS 错误

### 3. Maven 依赖下载慢

**解决：** 配置阿里云镜像
修改 `~/.m2/settings.xml`：
```xml
<mirror>
  <id>aliyun</id>
  <mirrorOf>central</mirrorOf>
  <name>Aliyun Maven</name>
  <url>https://maven.aliyun.com/repository/public</url>
</mirror>
```

---

## 📚 扩展建议

### 功能扩展
- [ ] 用户登录/注册
- [ ] 待办分类/标签
- [ ] 待办优先级
- [ ] 截止日期提醒
- [ ] 搜索/筛选
- [ ] 拖拽排序
- [ ] 批量操作

### 技术升级
- [ ] MySQL/PostgreSQL 数据库
- [ ] Redis 缓存
- [ ] JWT 认证
- [ ] Swagger API 文档
- [ ] Docker 容器化
- [ ] 单元测试
- [ ] 前端 Vue Router + Pinia

---

## 📝 开发日志

- **2026-02-25**: 初始版本完成
  - 前端：Vue3 + Composition API
  - 后端：Spring Boot 3.2 + H2
  - 功能：CRUD + 编辑 + 持久化

---

## 🎉 完成！

现在你有一个完整的全栈待办应用了！

**下一步：**
1. 试试添加几个待办事项
2. 刷新页面，数据依然存在（后端数据库）
3. 打开 H2 控制台查看数据库
4. 根据需要扩展功能

有问题随时问我！😊
