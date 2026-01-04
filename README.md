# 基于AI辅助开发的图书馆管理系统

## 1. 项目简介
本项目是《软件工程学》课程作业，使用 AI 工具（ChatGPT/Copilot）辅助开发。系统基于 B/S 架构，实现了图书的入库、查询、借阅和归还等核心功能。

* **开发者**:魏沪涛
* **学号**: 2306110060
* **班级**:软工2302

## 2. 技术栈 (依赖清单)
### 后端
* **语言**: Java 17+
* **框架**: Spring Boot 3.0 (集成 Spring Web, Spring Data JPA)
* **数据库**: MySQL 5.5 / 8.0 (兼容旧版本驱动)
* **工具**: Maven, Lombok

### 前端
* **框架**: Vue.js 3 (CDN引入)
* **UI组件库**: Element Plus (CDN引入)
* **环境**: 纯 HTML/JS，无需 Node.js 环境，浏览器直接运行。

## 3. 快速运行指南

### 步骤一：数据库准备
1. 找到项目目录下的 `database/schema.sql` 文件。
2. 在 MySQL 中执行该脚本，将创建 `library_db` 数据库及 `book` 表，并初始化测试数据。

### 步骤二：启动后端
1. 使用 IntelliJ IDEA 打开 `backend` 文件夹。
2. 修改 `src/main/resources/application.properties` 中的数据库密码为你本地的密码。
3. 运行 `LibrarySystemApplication` 主类。
4. 确认控制台输出 `Tomcat started on port 8080`。

### 步骤三：启动前端
1. 进入 `frontend` 文件夹。
2. 双击 `index.html` 在浏览器中打开。
3. 即可开始进行图书查询与借阅操作。

## 4. AI 辅助开发说明
本项目在需求分析、数据库设计、核心代码编写（CRUD）及前端页面构建过程中均使用了 AI 工具辅助，详细记录请参考作业报告文档。