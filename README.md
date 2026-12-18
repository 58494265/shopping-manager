# 仿天猫购物商城

> Spring Boot + Vue 前后端分离的电商系统（毕业设计），包含**用户端 / 商家端 / 管理员端**三端，完整实现商品浏览、购物车、下单、支付、评价与个性化推荐流程。

## 功能概览

- **用户端**：注册登录、首页推荐、分类/搜索、商品详情、收藏、购物车、地址管理、下单、支付宝沙箱支付、订单状态查看、确认收货、评价
- **商家端**：店铺信息、商品上架/下架/库存管理、订单发货、评论回复
- **管理员端**：用户管理、商家审核/禁用、商品分类管理、公告管理、订单与评论管理
- **推荐模块**：基于用户的协同过滤（UserCF），用皮尔逊相关系数计算用户相似度

## 技术栈

| 层 | 技术 |
|---|---|
| 后端 | Java 8、Spring Boot 2.5.9、Spring MVC、MyBatis 2.2.1、PageHelper 1.4.6、JWT(java-jwt 4.3.0)、Hutool |
| 数据库 | MySQL 8 |
| 前端 | Vue 2.6、Element UI 2.15、Axios、wangEditor 4 |
| 支付 | 支付宝沙箱（alipay-sdk-java） |
| 构建 | Maven、Vue CLI |

## 推荐算法

```
数据来源：收藏(+1)、购物车(+2)、已完成订单(+3)、评论(+2)，基础分 1
关系数据：线程池 + CountDownLatch 遍历「用户 × 商品」，生成 RelateDTO(userId, goodsId, index)
相似度：  CoreMath.relateDist() 皮尔逊相关系数 → computeNeighbor() 按相似度排序
推荐：    UserCF.recommend() 取最近邻用户看过的商品 - 当前用户看过的，Top 10；不足用随机商品补齐
接口：    GET /goods/recommend
```

## 项目结构

```
shopping-manager/
├── shopping_manager.sql          # 数据库脚本（11 张表）
├── springboot/                   # 后端 Spring Boot 工程（端口 9090）
│   └── src/main/
│       ├── java/com/example/
│       │   ├── controller/       # 13 个 Controller，91 个接口
│       │   ├── service/          # 业务逻辑（GoodsService.recommend 等）
│       │   ├── mapper/           # MyBatis Mapper
│       │   ├── entity/           # 实体类（RelateDTO 等）
│       │   ├── utils/            # UserCF / CoreMath / TokenUtils
│       │   └── common/           # JWT 拦截器、跨域、统一返回、异常处理
│       └── resources/
│           ├── application.yml   # 数据库 / 端口配置
│           └── mapper/*.xml      # MyBatis SQL
└── vue/                          # 前端 Vue 工程（端口 8080）
    └── src/
        ├── views/front/          # 用户端页面
        ├── views/manager/        # 商家端 / 管理端页面
        ├── router/               # 路由
        └── utils/request.js      # Axios 封装（自动带 token）
```

## 快速开始

### 1. 准备数据库

```sql
-- 新建数据库 shopping_manager，导入根目录下的 shopping_manager.sql
CREATE DATABASE shopping_manager DEFAULT CHARSET utf8mb4;
-- 然后用 Navicat / 命令行导入 shopping_manager.sql
```

### 2. 启动后端（需 JDK 8）

```bash
cd springboot
# 修改 src/main/resources/application.yml 中的数据库账号密码
mvn spring-boot:run
# 启动后地址：http://localhost:9090
```

### 3. 启动前端（Node 16+）

```bash
cd vue
npm install
npm run serve
# 启动后地址：http://localhost:8080
```

### 测试账号

| 角色 | 用户名 | 密码 |
|---|---|---|
| 管理员 | admin | 123456 |
| 商家 | computer | 123456 |
| 用户 | zhangsan | 123456 |

### 支付宝沙箱

支付宝配置在 `springboot/src/main/java/com/example/common/config/AlipayConfig.java`。沙箱密钥有有效期，若支付页打不开，请换成自己申请的沙箱应用信息即可。

> 说明：项目中 `files/` 目录为演示图片（约 245MB），未纳入 Git 仓库；如需要，可自行把商品图/头像放回该目录。

## 已实现 / 待改进

已实现：三端完整业务闭环、JWT 鉴权、分页、统一返回与异常处理、协同过滤推荐。

可改进：
- 推荐目前是在线全量计算，可改为离线预计算 + 缓存（如 Redis）
- 密码目前明文存储，可改为 BCrypt 加盐哈希
- JWT 建议使用服务端随机密钥而不是用户密码
- 下单可加库存扣减、幂等与分布式锁
- 缺少单元测试，目前为 Postman + 界面功能测试
