# 用户管理系统

一个基于 Spring Boot + Vue 3 的现代化用户管理系统，支持用户管理、菜单管理等功能，完全容器化部署。

## 🛠 技术栈

### 后端
- **框架**: Spring Boot 2.7.18
- **ORM**: MyBatis Plus 3.5.5
- **数据库**: MySQL 8.0
- **认证**: JWT (JSON Web Token)
- **构建工具**: Maven 3.9
- **运行环境**: Java 17

### 前端
- **框架**: Vue 3.4
- **UI 组件库**: Element Plus 2.5
- **状态管理**: Pinia 2.1
- **路由**: Vue Router 4.2
- **HTTP 客户端**: Axios 1.6
- **构建工具**: Vite 5.0
- **生产服务器**: Nginx (Alpine)

### 数据库
- **MySQL**: 8.0
- **字符集**: UTF-8MB4
- **时区**: Asia/Shanghai

## ✨ 功能特性

- ✅ **用户认证**: 基于 JWT 的登录认证系统
- ✅ **用户管理**: 完整的用户 CRUD 操作，支持搜索和分页
- ✅ **菜单管理**: 层级菜单管理，支持动态路由
- ✅ **权限控制**: 基于角色的访问控制
- ✅ **响应式设计**: 支持桌面端和移动端
- ✅ **现代 UI**: 使用 Element Plus 打造美观的用户界面
- ✅ **完全容器化**: 100% Docker 化，一键启动

## 🚀 启动指南

### 前置要求

- Docker Desktop 已安装并运行
- 确保端口 3000、8080、3307 未被占用

### 一键启动

```bash
# 克隆项目后，在项目根目录执行
docker compose up --build
```

### 启动过程

1. **数据库初始化** (约 30 秒)
   - 创建 MySQL 容器
   - 自动执行初始化脚本
   - 创建表结构并填充种子数据

2. **后端构建** (约 3-5 分钟，首次构建)
   - 下载 Maven 依赖
   - 编译 Spring Boot 项目
   - 打包成 JAR 文件
   - 启动后端服务

3. **前端构建** (约 2-3 分钟，首次构建)
   - 安装 npm 依赖
   - 构建 Vue 项目
   - 配置 Nginx 服务器
   - 启动前端服务

### 访问地址

启动完成后，通过浏览器访问：

- **前端应用**: http://localhost:3000
- **后端 API**: http://localhost:8080/api
- **数据库**: localhost:3307

## 🔐 测试账号

系统预置了以下测试账号：

| 用户名 | 密码 | 角色 | 说明 |
|--------|------|------|------|
| admin | admin123 | 超级管理员 | 拥有所有权限 |
| user1 | admin123 | 普通用户 | 基础权限 |
| user2 | admin123 | 普通用户 | 基础权限 |

## 🚀 快速启动

1.  **环境要求**：安装有 Docker 和 Docker Compose。
2.  **启动命令**：在项目根目录下执行：
    ```bash
    docker-compose up -d
    ```
3.  **访问系统**：
    - 前端地址：[http://localhost:3000](http://localhost:3000)
    - 后端地址：[http://localhost:8080/api](http://localhost:8080/api)

## 📁 项目结构


```
627/
├── backend/                    # Spring Boot 后端
│   ├── src/
│   │   └── main/
│   │       ├── java/com/usermanagement/
│   │       │   ├── controller/      # 控制器层
│   │       │   ├── service/         # 服务层
│   │       │   ├── mapper/          # 数据访问层
│   │       │   ├── entity/          # 实体类
│   │       │   ├── dto/             # 数据传输对象
│   │       │   ├── common/          # 通用类
│   │       │   ├── config/          # 配置类
│   │       │   └── util/            # 工具类
│   │       └── resources/
│   │           └── application.yml  # 应用配置
│   ├── init.sql                # 数据库初始化脚本
│   ├── pom.xml                 # Maven 配置
│   └── Dockerfile              # 后端镜像构建文件
│
├── frontend/                   # Vue 3 前端
│   ├── src/
│   │   ├── api/               # API 接口
│   │   ├── layout/            # 布局组件
│   │   ├── router/            # 路由配置
│   │   ├── stores/            # Pinia 状态管理
│   │   ├── utils/             # 工具函数
│   │   ├── views/             # 页面组件
│   │   ├── App.vue            # 根组件
│   │   └── main.js            # 入口文件
│   ├── index.html             # HTML 模板
│   ├── package.json           # npm 配置
│   ├── vite.config.js         # Vite 配置
│   ├── nginx.conf             # Nginx 配置
│   └── Dockerfile             # 前端镜像构建文件
│
├── docker-compose.yml          # Docker Compose 编排文件
└── README.md                   # 项目文档
```

## 🔧 开发指南

### 本地开发（不使用 Docker）

#### 后端开发

```bash
cd backend

# 确保本地 MySQL 运行在 3306 端口
# 创建数据库并执行 init.sql

# 启动后端
mvn spring-boot:run
```

#### 前端开发

```bash
cd frontend

# 安装依赖
npm install

# 启动开发服务器
npm run dev

# 访问 http://localhost:5173
```

### 停止服务

```bash
# 停止所有容器
docker compose down

# 停止并删除数据卷（清空数据库）
docker compose down -v
```

### 查看日志

```bash
# 查看所有服务日志
docker compose logs

# 查看特定服务日志
docker compose logs backend
docker compose logs frontend
docker compose logs db

# 实时查看日志
docker compose logs -f
```

## 🎨 界面预览

- **登录页面**: 现代化的渐变背景 + 玻璃态设计
- **仪表盘**: 数据统计卡片 + 快速操作入口
- **用户管理**: 完整的 CRUD 操作 + 搜索分页
- **菜单管理**: 层级菜单管理 + 图标支持

## 🐳 Docker 配置说明

### 镜像源

- **Docker 镜像**: 使用官方 Docker Hub 镜像
- **npm 依赖**: 使用淘宝镜像源加速下载

### 容器网络

- 所有容器在同一网络 `app-network` 中
- 前端通过服务名 `backend` 访问后端
- 后端通过服务名 `db` 访问数据库

### 数据持久化

- MySQL 数据存储在 Docker Volume `mysql_data` 中
- 即使容器删除，数据仍然保留

## 📝 API 文档

### 认证接口

- `POST /api/auth/login` - 用户登录
- `POST /api/auth/logout` - 用户登出

### 用户管理接口

- `GET /api/users` - 获取用户列表（分页）
- `GET /api/users/{id}` - 获取用户详情
- `POST /api/users` - 创建用户
- `PUT /api/users/{id}` - 更新用户
- `DELETE /api/users/{id}` - 删除用户

### 菜单管理接口

- `GET /api/menus/tree` - 获取菜单树
- `GET /api/menus` - 获取菜单列表（分页）
- `GET /api/menus/{id}` - 获取菜单详情
- `POST /api/menus` - 创建菜单
- `PUT /api/menus/{id}` - 更新菜单
- `DELETE /api/menus/{id}` - 删除菜单

## 🔒 安全特性

- ✅ 密码使用 BCrypt 加密存储
- ✅ JWT Token 认证机制
- ✅ 前端路由守卫保护
- ✅ API 请求拦截器自动添加 Token
- ✅ 全局异常处理
- ✅ 输入参数校验

## 🚧 常见问题

### 1. 端口被占用

如果端口被占用，可以修改 `docker-compose.yml` 中的端口映射：

```yaml
ports:
  - "3001:80"    # 前端改为 3001
  - "8081:8080"  # 后端改为 8081
  - "3308:3306"  # 数据库改为 3308
```

### 2. 构建失败

- 确保 Docker Desktop 正常运行
- 检查网络连接
- 尝试清理 Docker 缓存：`docker system prune -a`

### 3. 数据库连接失败

- 等待数据库完全启动（约 30 秒）
- 查看数据库日志：`docker compose logs db`
- 确认健康检查通过

### 4. 前端无法访问后端

- 检查 Nginx 配置中的代理设置
- 确认后端服务已启动
- 查看浏览器控制台错误信息

## 📄 许可证

MIT License

## 👨‍💻 作者

User Management System Team

---

**享受使用！如有问题，请查看日志或提交 Issue。**
