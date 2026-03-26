# 用户登录程序V3 - MVC架构

## 项目结构

```
jwm/
├── WebContent/
│   ├── login.jsp          # 登录页面（视图层）
│   ├── login_success.jsp  # 登录成功页面（视图层）
│   ├── login_error.jsp    # 登录失败页面（视图层）
│   └── WEB-INF/
│       ├── web.xml        # Web配置文件
│       ├── classes/       # 编译后的Java类
│       │   └── controller/
│       │       └── LoginServlet.java  # 登录控制器（控制层）
│       └── lib/           # 依赖库
```

## MVC架构说明

- **模型层（Model）**：本示例中简化处理，直接在Servlet中进行验证逻辑
- **视图层（View）**：
  - login.jsp - 登录表单页面
  - login_success.jsp - 登录成功页面
  - login_error.jsp - 登录失败页面
- **控制层（Controller）**：
  - LoginServlet.java - 处理登录请求，进行验证并跳转视图

## 部署方法

1. **将项目复制到Tomcat的webapps目录**
2. **启动Tomcat服务器**
3. **访问URL**：`http://localhost:8080/jwm`

## 测试账号

- 用户名：admin
- 密码：123456

## 功能流程

1. 用户访问登录页面，输入用户名和密码
2. 点击登录按钮，表单提交到LoginServlet
3. LoginServlet验证用户名和密码
4. 验证成功：跳转到login_success.jsp
5. 验证失败：跳转到login_error.jsp

## 技术特点

- 使用Servlet作为控制器，符合MVC架构
- 采用JSP作为视图层
- 简单的表单验证逻辑
- 清晰的目录结构
- 响应式登录页面设计