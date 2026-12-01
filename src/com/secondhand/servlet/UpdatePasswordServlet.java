// 文件路径：src/com/secondhand/servlet/UpdatePasswordServlet.java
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
 * 修改密码
 */
@WebServlet("/updatePassword")
public class UpdatePasswordServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private UserDao userDao = new UserDao();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        User loginUser = (User) request.getSession().getAttribute("user");
        if (loginUser == null) {
            response.sendRedirect(request.getContextPath() + "/login.jsp");
            return;
        }

        String oldPassword = request.getParameter("oldPassword");
        String newPassword = request.getParameter("newPassword");
        String confirmPassword = request.getParameter("confirmPassword");

        oldPassword = oldPassword == null ? "" : oldPassword;
        newPassword = newPassword == null ? "" : newPassword;
        confirmPassword = confirmPassword == null ? "" : confirmPassword;

        String message = null;
        boolean success = false;

        if (oldPassword.isEmpty() || newPassword.isEmpty() || confirmPassword.isEmpty()) {
            message = "原密码和新密码都不能为空";
        } else if (newPassword.length() < 6 || newPassword.length() > 20) {
            message = "新密码长度必须为 6 到 20 个字符";
        } else if (!newPassword.equals(confirmPassword)) {
            message = "两次输入的新密码不一致";
        } else {
            User user = userDao.findById(loginUser.getId().intValue());
            if (user == null || !user.getPassword().equals(MD5Util.md5(oldPassword))) {
                message = "原密码不正确";
            } else if (user.getPassword().equals(MD5Util.md5(newPassword))) {
                message = "新密码不能和原密码相同";
            } else {
                userDao.updatePassword(user.getId().intValue(), MD5Util.md5(newPassword));
                message = "密码修改成功";
                success = true;
            }
        }

        request.setAttribute("user", userDao.findById(loginUser.getId().intValue()));
        if (success) {
            request.setAttribute("msg", message);
        } else {
            request.setAttribute("error", message);
        }
        request.getRequestDispatcher("/profile.jsp").forward(request, response);
    }
}
