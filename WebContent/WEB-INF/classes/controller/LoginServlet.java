package controller;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;

public class LoginServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // 获取用户输入
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        
        // 简单的登录验证（实际应用中应该从数据库验证）
        if ("admin".equals(username) && "123456".equals(password)) {
            // 登录成功，跳转到成功页面
            request.getRequestDispatcher("login_success.jsp").forward(request, response);
        } else {
            // 登录失败，跳转到失败页面
            request.getRequestDispatcher("login_error.jsp").forward(request, response);
        }
    }
    
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // GET请求也转发到登录页面
        request.getRequestDispatcher("login.jsp").forward(request, response);
    }
}