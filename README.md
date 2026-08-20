# 046-Javaweb亚马逊商城

## 1. 项目简介

面向网上商城用户的 Java Web 系统，围绕用户注册登录、商品分类与详情浏览、购物车、订单提交、新闻公告和商品评论形成完整购物流程。 项目适合作为 Java Web、软件工程或数据库相关课程设计与毕业设计的学习参考。

> 关注微信小程序：南音源码库，获取更多免费源码资源

![南音源码库小程序二维码](./南音源码库小程序二维码.jpg)

运行教程入口见 [需要运行教程请看这里！.txt](./需要运行教程请看这里！.txt)。

### 1.1 主要角色与功能

| 角色 | 主要功能 |
| --- | --- |
| 商城用户 | 注册登录、浏览和查询商品、管理购物车、提交订单、查看新闻与商品评价 |

### 1.2 技术栈

| 层次 | 技术 |
| --- | --- |
| 后端 | Java、Servlet |
| 页面 | JSP、JavaScript |
| 数据库 | MySQL、JDBC |

### 1.3 项目目录

```text
.
├─ 代码/
│  └─ YaMaXun/        # Java Web 项目源码与配置
├─ 数据库/                         # MySQL 初始化脚本
├─ 南音源码库小程序二维码.jpg
└─ 需要运行教程请看这里！.txt
```

## 2. 环境要求

- JDK 8
- Apache Tomcat 8
- MySQL

## 3. 本地部署

### 3.1 初始化数据库

数据库脚本包含 `DROP TABLE`，导入时会重建同名表，请勿对已有同名业务库直接执行。

```sql
CREATE DATABASE IF NOT EXISTS `amazon`
  DEFAULT CHARACTER SET utf8mb4;
```

Linux/macOS 命令行示例：

```bash
mysql -u root -p "amazon" < "数据库/amazon.sql"
```

Windows CMD 示例：

```bat
mysql -u root -p "amazon" < "数据库\amazon.sql"
```

### 3.2 配置并启动项目

1. 在 Eclipse 或 IntelliJ IDEA 中导入 `代码/YaMaXun`；该目录是项目源码根目录。
2. 将项目运行时设置为 `JDK 8`，配置 `Apache Tomcat 8`，并将 Web 资源目录加入部署结构。
3. 编辑 `代码/YaMaXun/src/com/yamxun/utils/DBUtil.java`，按本机环境设置 MySQL 地址、用户名和密码。
4. 将项目部署到 Tomcat 并启动，默认上下文建议使用 `YaMaXun`。

浏览器访问 `http://localhost:8080/YaMaXun/`。


## 4. 服务器构建与部署

### 4.1 导出并部署 WAR 包

项目未提供可直接生成 Web 应用的完整命令行构建配置，请通过 IDE 的 Web Artifact/WAR 导出功能生成 `YaMaXun.war`，再复制到 Tomcat 的 `webapps` 目录并启动 Tomcat。

部署后的访问地址为 `http://服务器地址:8080/YaMaXun/`。
