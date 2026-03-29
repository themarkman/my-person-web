# 个人文档网站

一个简洁大气的个人文档管理网站，支持Markdown编辑、文档管理、留言评论等功能。

## 技术栈

- **后端**: JDK 21 + Spring Boot 3.2.x
- **前端**: Vue 3 + Element Plus + ByteMD Markdown编辑器
- **数据库**: MySQL 8.x
- **部署**: Docker + Docker Compose

## 功能特性

✅ 文档管理：支持Markdown格式的文档创建、编辑、浏览、删除
✅ 编辑器：支持完整Markdown语法（标题、列表、粗体、斜体、代码块、表格、链接等）
✅ 链接功能：支持粘贴外部链接，点击直接跳转
✅ 留言功能：访客可以在文档下方发表评论
✅ 响应式设计：适配PC端访问
✅ 界面简洁美观，操作流畅

## 快速启动

### 环境要求
- Docker 20.10+
- Docker Compose v2+

### 一键启动
1. 克隆或下载本项目到本地
2. 进入项目根目录：
```bash
cd my-person-web
```
3. 执行启动命令：
```bash
docker-compose up -d
```
4. 等待服务启动完成（首次启动需要下载依赖和构建镜像，可能需要3-5分钟）

### 访问地址
- 前端页面: http://localhost
- 后端接口文档: http://localhost:8080/api/swagger-ui.html
- MySQL数据库: 端口3306，用户名root，密码root123456，库名doc_site

## 项目结构
```
my-person-web/
├── backend/                 # 后端Spring Boot项目
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/docsite/backend/
│   │   │   │   ├── controller/    # 控制器层
│   │   │   │   ├── entity/        # 实体类
│   │   │   │   ├── repository/    # 数据访问层
│   │   │   │   ├── service/       # 业务逻辑层
│   │   │   │   ├── config/        # 配置类
│   │   │   │   └── BackendApplication.java
│   │   │   └── resources/
│   │   │       └── application.yml
│   ├── Dockerfile
│   └── pom.xml
├── frontend/                # 前端Vue项目
│   ├── src/
│   │   ├── views/           # 页面组件
│   │   ├── components/      # 通用组件
│   │   ├── router/          # 路由配置
│   │   ├── api/             # API接口
│   │   ├── App.vue
│   │   └── main.js
│   ├── Dockerfile
│   ├── nginx.conf
│   ├── vite.config.js
│   └── package.json
├── docker-compose.yml
└── README.md
```

## 常用命令
```bash
# 启动服务
docker-compose up -d

# 停止服务
docker-compose down

# 查看日志
docker-compose logs -f

# 重启服务
docker-compose restart

# 重新构建镜像（代码变更后使用）
docker-compose up -d --build
```

## 开发说明
### 后端开发
- JDK版本要求 21+
- Maven版本 3.9+
- 后端默认端口8080

### 前端开发
- Node版本 20+
- 前端默认端口3000
- 启动命令：npm run dev

## 注意事项
1. 首次启动时，MySQL需要初始化，后端会等待MySQL健康检查通过后才会启动
2. 数据持久化：MySQL数据存储在docker volume中，不会因为容器删除而丢失
3. 如果端口冲突，可以修改docker-compose.yml中的端口映射配置
