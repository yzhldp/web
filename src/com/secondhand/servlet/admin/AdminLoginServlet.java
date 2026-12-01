// 文件路径：src/com/secondhand/servlet/admin/AdminLoginServlet.java
package com.secondhand.servlet.admin;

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
 * 后台管理员登录
 */
@WebServlet("/admin/adminLogin")
public class AdminLoginServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private UserDao userDao = new UserDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.sendRedirect(request.getContextPath() + "/admin/login.jsp");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String username = request.getParameter("username");
        String password = request.getParameter("password");

        username = username == null ? "" : username.trim();
        password = password == null ? "" : password;

        String error = null;
        User admin = null;

        if (username.isEmpty() || password.isEmpty()) {
            error = "用户名和密码不能为空";
        } else {
            admin = userDao.findByUsername(username);
            if (admin == null || admin.getRole() == null || admin.getRole().intValue() != 1) {
                error = "该账号不是管理员账号";
            } else if (!admin.getPassword().equals(MD5Util.md5(password))) {
                error = "用户名或密码错误";
            }
        }

        if (error != null) {
            request.setAttribute("error", error);
            request.getRequestDispatcher("/admin/login.jsp").forward(request, response);
            return;
        }

        // 管理员信息存入 Session，属性名固定为 admin
        HttpSession session = request.getSession();
        session.setAttribute("admin", admin);
        response.sendRedirect(request.getContextPath() + "/admin/dashboard");
    }
}
