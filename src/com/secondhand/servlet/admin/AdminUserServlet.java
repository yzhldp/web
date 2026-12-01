// 文件路径：src/com/secondhand/servlet/admin/AdminUserServlet.java
package com.secondhand.servlet.admin;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.secondhand.dao.UserDao;
import com.secondhand.entity.User;

/**
 * 后台用户管理
 */
@WebServlet("/admin/user")
public class AdminUserServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private UserDao userDao = new UserDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<User> users = userDao.findAll();
        request.setAttribute("users", users);
        request.getRequestDispatcher("/admin/user.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int id = 0;
        try {
            id = Integer.parseInt(request.getParameter("id"));
        } catch (Exception e) {
            response.sendRedirect(request.getContextPath() + "/admin/user");
            return;
        }

        User user = userDao.findById(id);
        // 只允许删除普通用户，不能删除管理员
        if (user != null && user.getRole() != null && user.getRole().intValue() == 0) {
            userDao.deleteById(id);
        }
        response.sendRedirect(request.getContextPath() + "/admin/user");
    }
}
