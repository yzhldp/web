// 文件路径：src/com/secondhand/servlet/LoginServlet.java
package com.secondhand.servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.secondhand.dao.UserDao;
import com.secondhand.entity.User;
import com.secondhand.util.MD5Util;

/**
 * 前台用户登录
 */
@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private UserDao userDao = new UserDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("/login.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String username = request.getParameter("username");
        String password = request.getParameter("password");

        username = username == null ? "" : username.trim();
        password = password == null ? "" : password;

        String error = null;
        if (username.isEmpty() || password.isEmpty()) {
            error = "用户名和密码不能为空";
        }

        User user = null;
        if (error == null) {
            user = userDao.findByUsername(username);
            if (user == null || !user.getPassword().equals(MD5Util.md5(password))) {
                error = "用户名或密码错误";
            } else if (user.getRole() != null && user.getRole().intValue() == 1) {
                error = "管理员请从后台登录";
            }
        }

        if (error != null) {
            request.setAttribute("error", error);
            request.getRequestDispatcher("/login.jsp").forward(request, response);
            return;
        }

        // 登录成功后把用户信息保存到 Session
        HttpSession session = request.getSession();
        session.setAttribute("user", user);
        response.sendRedirect(request.getContextPath() + "/index");
    }
}
