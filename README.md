## 简介

TANSCI 基于 SpringBoot + Vue3.2 + Element Plus 的后台管理系统

基础模块：菜单管理、角色管理、组织管理、用户管理、字典管理、日志管理（操作日志、异常日志）

🏠 **宿舍报修系统**（课程设计）— 在 TANSCI 基础上二次开发，新增宿舍信息管理和报修工单两个业务模块。

此项目分为微服务版和单体版：

微服务版：
- Gitee: [https://gitee.com/typ1805/tansci-cloud](https://gitee.com/typ1805/tansci-cloud)
- GitHub：[https://github.com/typ1805/tansci-cloud](https://github.com/typ1805/tansci-cloud)

 [演示地址](http://tansci.top:18002/)

## 架构

### 技术栈

#### 1、环境要求

| 名称 | 版本号 | 描述 |
| ---- | ---- | ---- |
| JDK | 1.8+ | 强制要求 |
| mysql | 5.7+ | 数据库 |
| node | 14.16+ | 前端环境要求 |
| npm | 6.14+ | 前端框架包管理 |
| Nginx | 1.16+ | 请求转发、反向代理 |
| Maven | 3.8+ | 项目构建，管理 |
| Git | 2.14+ | 项目版本管理 |

#### 2、后端技术

| 名称 | 版本号 | 描述 |
| ---- | ---- | ---- |
| SpringBoot | 2.6.1 | 整体架构基础 |
| Mybatis Plus | 3.4.3.1 | 数据层 |
| Druid | 1.2.6 | 连接池 |
| Spring Security | -- | 权限认证 |
| Fastjson | 1.2.75 | -- |
| JJWT | 0.9.0 | 安全认证 |
| knife4j | 3.0.3 | API 文档 |
| Lombok | -- | -- |

#### 3、前端技术

| 名称 | 版本号 | 描述 |
| ---- | ---- | ---- |
| vue | 3.2.16 | 整体架构基础 |
| element-plus | 1.2.0-beta.6 | UI |
| vue-router | 4.0.12 | 路由 |
| vuex | 4.0.2 | 状态管理模式 |
| vue3-echarts | 1.0.3 | echarts图表 |
| axios | 0.24.0 | 基于promise的HTTP库 |
| nprogress | 0.2.0 | -- |
| less | 4.1.2 | -- |

### 项目结构

<pre>
├─docs                         # 文档相关
├─sql                          # 数据库SQL脚本
├─src                          # 后端项目目录
│  ├─main
│  │  ├─java
│  │  │  └─com
│  │  │      └─tansci
│  │  │          ├─common       # 公共包
│  │  │          ├─config       # 配置
│  │  │          ├─controller   # controller 层
│  │  │          ├─domain       # 映射实体
│  │  │          │  ├─dto       # DTO 实体
│  │  │          │  └─vo        # VO 实体
│  │  │          ├─mapper       # mapper 层
│  │  │          ├─security     # 安全认证相关
│  │  │          ├─service      # service 层
│  │  │          │  └─impl
│  │  │          └─utils        # 工具包
│  │  └─resources
│  │      └─mapper              # mapper XML 映射
│  └─test                       # 测试
└─tansci-view                   # 前端项目目录
    ├─public
    └─src
        ├─api                   # 服务AIP配置
        ├─assets                # 静态资源（包含 公共样式、图片）
        │  ├─css                
        │  └─image
        ├─components            # 公共组件
        ├─layout                # 整体布局
        ├─router                # 路由
        ├─store                 # axios 封装
        ├─utils                 # 工具包
        └─views                 # 功能模块
            └─system            # 基础功能模块
</pre>

## 集成功能

| 模块 | 功能 | 进度 | 描述 |
| ---- | ---- | ---- | ---- |
| 基础模块 | 菜单管理<br>角色管理<br>组织管理<br>用户管理<br>字典管理<br>日志管理（操作日志、异常日志） | 已完成 | 基础功能模块 |
| 消息通知 | 短信通知<br>邮件通知 | 已完成 | 多种消息通知 |
| 定时任务 | ... | 已完成 | 动态配置定时任务 |
| 三方登录 | ... | 已完成 | 微信授权登录 |
| 支付 | 微信、支付宝 | 开发中 | 接口开发完成 |

## 详细文档

执行SQL初始化数据，测试用户：`admin / admin123`

[项目详细文档](docs/doc.md)

## 开发者联系

1、QQ：742354529

2、QQ群：747200630

3、微信群：加扣扣或关注公众号进

4、个人主站：[https://typ1805.gitee.io](https://typ1805.gitee.io)

5、个人公众号：

![欢迎关注](docs/images/gzh.jpg)

## 项目预览

![登录](docs/images/login.png)

![首页](docs/images/home.png)

![菜单](docs/images/menu.png)

![字典管理](docs/images/dic.png)

![日志](docs/images/log.png)

![日志详情](docs/images/log-details.png)

---

## 宿舍报修系统（课程设计）

### 业务模块

| 模块 | 功能 | 说明 |
| ---- | ---- | ---- |
| 宿舍信息管理 | 新增/修改/删除/分页查询 | 管理员管理宿舍楼号、楼层、房号、类型、容量等 |
| 报修单管理 | 全部报修单/状态处理/删除 | 管理员查看所有报修，处理状态流转 |
| 我要报修 | 学生提交报修单 | 选择宿舍、填写标题描述、提交报修 |
| 我的报修 | 学生查看/编辑/取消报修 | 查看自己的报修记录及处理结果 |

### 角色权限

| 角色 | 可访问菜单 |
| ---- | ---- |
| 超级管理员 (admin) | 全部菜单（系统管理 + 宿舍管理 + 报修管理 + 我要报修 + 我的报修） |
| 管理员 | 系统管理 + 宿舍信息管理 + 报修单管理 |
| 普通用户/学生 | 我要报修 + 我的报修 |

### 快速启动

#### 1. 创建数据库

```sql
-- 创建数据库
CREATE DATABASE IF NOT EXISTS `tansci` DEFAULT CHARACTER SET utf8 COLLATE utf8_general_ci;
```

#### 2. 导入 SQL

```bash
# 1. 先导入基础系统表
mysql -u root -p tansci < docs/sql/tansci.sql

# 2. 再导入业务表（宿舍 + 报修 + 菜单）
mysql -u root -p tansci < docs/sql/tansci_dormitory_repair.sql
```

#### 3. 修改数据库配置

编辑 `src/main/resources/application-dev.yml`，修改数据库连接信息：
```yaml
spring:
  datasource:
    url: jdbc:mysql://127.0.0.1:3306/tansci?useUnicode=true&characterEncoding=utf-8&useSSL=false
    username: root
    password: 你的数据库密码
```

#### 4. 启动后端

```bash
# 使用 Maven 打包
mvn clean package -Dmaven.test.skip=true

# 启动
java -jar target/tansci.jar

# 或直接在 IDEA 中运行 TansciApplication.java
# 后端默认端口：8005，API 前缀：/tansci/
# API 文档：http://localhost:8005/tansci/doc.html
```

#### 5. 启动前端

```bash
cd tansci-view

# 安装依赖
npm install

# 启动开发服务器
npm run dev

# 前端默认地址：http://localhost:3000
# Vite 已配置代理 /tansci → http://127.0.0.1:8005
```

#### 6. 访问系统

| 账号 | 密码 | 角色 |
| ---- | ---- | ---- |
| admin | admin123 | 超级管理员（全部权限） |
| tanyp | admin123 | 管理员（系统管理 + 宿舍管理 + 报修管理） |
| fangzq | admin123 | 普通用户（我要报修 + 我的报修） |
