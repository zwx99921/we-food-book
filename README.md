# FoodBook - 美食记录分享平台

> FoodBook 项目后端服务，提供美食分享、用户管理等 API 接口

## 运行截图

|      端      | 效果图                                 |
|:-----------:|:------------------------------------|
|     管理端     | ![管理端](png/admin.png)               |
|   用户端（PC）   | ![用户端PC](png/client-pc.png)         |
| 用户端（Mobile） | ![用户端Mobile](png/client-mobile.png) |

## 相关仓库

| 模块    | 仓库地址                                              | 访问端口                    |
|:------|:--------------------------------------------------|:------------------------|
| 后端服务  | https://github.com/zwx99921/we-food-book          | `http://localhost:8080` |
| 用户端前端 | https://github.com/zwx99921/we-food-book-front-ui | `http://localhost:9527` |
| 管理后台  | https://github.com/zwx99921/we-food-book-admin-ui | `http://localhost:9528` |

## 技术栈

|       技术        |   版本    |   用途   |
|:---------------:|:-------:|:------:|
|   Spring Boot   | 2.7.18  |  基础框架  |
| Spring Security |    -    |  认证授权  |
|  MyBatis-Plus   | 3.5.3.1 |  ORM   |
|      MySQL      |  8.0+   |  数据库   |
|      Redis      |    -    | 缓存、验证码 |
|       JWT       |  0.9.1  |  登录令牌  |
|     Knife4j     |  3.0.3  | API 文档 |
|      Druid      | 1.2.20  |  连接池   |
|    MapStruct    |  1.5.5  |  对象转换  |

## 快速开始

### 环境要求

- JDK 8+
- Maven 3.6+
- MySQL 8.0+
- Redis

### 1. 克隆项目

```bash
git clone https://github.com/zwx99921/food-book.git
cd food-book

```

### 2. 配置数据库

**创建数据库**

```sql
CREATE
DATABASE food_book DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

```

**修改配置文件**

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/food_book
    username: root
    password: 你的密码
  redis:
    host: localhost
    port: 6379

```

### 3. 启动项目

```bash
# 进入 server 模块
cd food-book-server

# 编译安装
mvn clean install

# 启动
mvn spring-boot:run

```

> 或者直接在 IDE 中运行 FoodBookServerApplication

### 4. 验证启动

|    用途    | 	地址                            |
|:--------:|:-------------------------------|
|  后端服务	   | http://localhost:8080          |
| API 文档	  | http://localhost:8080/doc.html |
| Druid 监控 | 	http://localhost:8080/druid   |

> Druid 默认账号密码可在配置中修改

## 项目结构

```text
food-book-server/
├── src/main/java/com/we/foodbook/
│   ├── controller/      # 控制器层
│   ├── service/         # 业务逻辑层
│   ├── mapper/          # 数据访问层（MyBatis-Plus）
│   ├── model/           # 实体类
│   │   ├── dto/         # 请求入参实体
│   │   ├── po/          # 数据库返回实体
│   │   └── vo/          # 控制层返回实体
│   ├── mapstruct/       # 对象转换
│   ├── config/          # 配置类
│   ├── security/        # Spring Security + JWT
│   ├── exception/       # 异常定义
│   ├── handler/         # 处理器（全局异常、字段填充等）
│   ├── utils/           # 工具类
│   └── common/          # 通用类（Result、常量等）
└── src/main/resources/  # 配置文件、mapper.xml

```

## 主要功能

### 用户模块

- 用户注册/登录（JWT）
- 验证码
- 个人主页管理
- 粉丝/关注

### 内容模块

- 美食帖子管理（发布、编辑、删除）

- 话题圈管理（发布、编辑、删除）

- 帖子列表/详情查询

- 点赞/评论/收藏

### 食谱模块

- 食材信息管理（发布、编辑、删除）

- 周食谱管理（发布、编辑、删除）

## 工具模块

- API 文档（Knife4j）

- Druid 数据库监控平台

## 配置说明

```yaml
# JWT
jwt:
  secret: your-secret-key
  expiration: 604800  # 7天

# MyBatis-Plus
mybatis-plus:
  mapper-locations: classpath*:mapper/**/*.xml
  global-config:
    db-config:
      id-type: auto  # 自增ID

```





