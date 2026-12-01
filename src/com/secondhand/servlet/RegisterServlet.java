// 文件路径：src/com/secondhand/servlet/RegisterServlet.java
package com.secondhand.servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.secondhand.dao.UserDao;
import com.secondhand.entity.User;
import com.secondhand.util.MD5Util;

/**
 * 用户注册
 */
@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private UserDao userDao = new UserDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("/register.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String nickname = request.getParameter("nickname");
        String phone = request.getParameter("phone");

        username = username == null ? "" : username.trim();
        password = password == null ? "" : password;
        nickname = nickname == null ? "" : nickname.trim();
        phone = phone == null ? "" : phone.trim();

        String error = null;
        if (username.isEmpty()) {
            error = "用户名不能为空";
        } else if (username.length() < 3 || username.length() > 20) {
            error = "用户名长度必须为 3 到 20 个字符";
        } else if (password.length() < 6 || password.length() > 20) {
            error = "密码长度必须为 6 到 20 个字符";
        } else if (phone.length() > 20) {
            error = "手机号不能超过 20 个字符";
        } else if (userDao.findByUsername(username) != null) {
            error = "该用户名已被注册";
        }

        if (error != null) {
            request.setAttribute("error", error);
            request.getRequestDispatcher("/register.jsp").forward(request, response);
            return;
        }

        // 昵称没填时默认使用用户名
        if (nickname.isEmpty()) {
            nickname = username;
        }

        User user = new User();
        user.setUsername(username);
        user.setPassword(MD5Util.md5(password));
        user.setNickname(nickname);
        user.setPhone(phone);
        user.setRole(Integer.valueOf(0));
        userDao.insert(user);

        response.sendRedirect(request.getContextPath() + "/login.jsp");
    }
}
