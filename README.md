# 网上图书商城系统 (Online Book Mall System)

## 📖 项目简介
本项目是一个基于 **Java Web (JSP + Servlet + JDBC)** 开发的在线图书商城管理系统，包含完整的 MVC (Model-View-Controller) 架构。
主要实现用户注册登录、图书前台展示、购物车功能以及订单管理等核心业务。代码结构清晰、逻辑明确，非常适合作为**期末大作业**或**Java Web 入门学习**的参考项目。

## 🚀 技术栈
* **前端**: JSP, HTML, CSS
* **后端**: Java, Servlet API
* **数据库**: MySQL 8.x (通过原生的 `mysql-connector-j-8.2.0.jar` 驱动连接)
* **开发模式**: MVC (实体层 Bean、数据持久层 Dao、业务逻辑层 Biz、控制层 Servlet)
* **服务器**: Apache Tomcat 8 / 9+

## 🎯 功能模块
1. **用户模块**: 
   - 用户注册 (`register.jsp` / `RegistServlet.java`)
   - 用户登录与鉴权 (`login.jsp` / `LoginServlet.java`)
   - 用户注销退出 (`LoginOutServlet.java`)
2. **图书展示模块**: 
   - 首页图文列表展示商品信息 (`index.jsp`)
3. **购物车模块**: 
   - 添加书籍到购物车、管理购物车物品详情 (`shopping.jsp` / `ShoppingServlet.java`)
4. **订单管理模块**: 
   - 结算并生成用户订单历史记录 (`orderlist.jsp` / `BoughtServlet.java`)

## 📂 项目结构
```text
BookTest2/
├── src/                # 后端 Java 源代码
│   ├── Bean/           # 实体类 (Book, Item, OrderInfo, UserInfo)
│   ├── Dao/            # 数据库访问层封装接口与实现 (BaseDao, BookDao 等)
│   ├── Biz/            # 业务逻辑服务层 (处理具体的系统规则)
│   └── servlet/        # 控制层实现 (路由处理请求和响应)
├── web/                # 前端 Web 资源文件
│   ├── WEB-INF/        # 配置文件 web.xml 及依赖包 lib
│   ├── css/            # 样式文件 (style.css)
│   ├── images/         # 页面公共静态图片与图书封面 
│   └── *.jsp           # 页面视图层文件 (例如: index.jsp, login.jsp 等)
```

## 🛠️ 环境要求与部署步骤
1. **获取源码项目**: 
   将项目克隆或下载到本地，建议直接使用 **IntelliJ IDEA** 打开。
2. **导入项目并配置依赖**: 
   如果使用 IDEA，请将其作为 `Java Web`（原生非 Maven/Gradle 架构）项目导入，并确保 `web/WEB-INF/lib` 下的依赖包（尤其是 MySQL 驱动和 Servlet API）已正确配置为项目依赖。
3. **数据库配置**:
   * 安装 **MySQL 数据库**（建议 MySQL 5.7 或 8.x）。
   * 创建本地数据库，库名为 `librarytest`（可通过修改配置指定别的名字）。
   * 打开 `src/Dao/BaseDao.java` 文件，将第 21 行附近的数据库连接 `url`、`用户名`、`密码` 信息修改为本地真实环境信息：
     ```java
     String url = "jdbc:mysql://localhost:3306/librarytest";
     connection = DriverManager.getConnection(url,"root","admin"); // ← 这里修改 root / admin
     ```
   * 导入并执行本项目根目录下提供的 `librarytest.sql` 脚本，此脚本将为你自动建立完整的系统数据表（含部分前台图片演示数据）。
4. **服务器配置与运行**:
   * 在 IDEA 运行配置中新建 Local Tomcat Server，然后通过 `Deployment` 选项卡引入该项目的 Artifacts（通常为 `BookTest2:war exploded`）。
   * 启动 Tomcat。
   * 打开浏览器访问系统，默认入口页面为自带的 `http://localhost:8080/项目名/index.jsp`。

## ⚠️ 风险与注意事项
 **SQL 注入与异常处理**: 这是基础的学习型项目，未严格使用最新的持久层框架（如 MyBatis 或 JPA），生产环境部署建议进行二次加固。
