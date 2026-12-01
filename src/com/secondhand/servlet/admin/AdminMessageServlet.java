// 文件路径：src/com/secondhand/servlet/admin/AdminMessageServlet.java
package com.secondhand.servlet.admin;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.secondhand.dao.MessageDao;
import com.secondhand.entity.Message;

/**
 * 后台留言管理
 */
@WebServlet("/admin/message")
public class AdminMessageServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private MessageDao messageDao = new MessageDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<Message> messages = messageDao.findAll();
        request.setAttribute("messages", messages);
        request.getRequestDispatcher("/admin/message.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");
        if ("delete".equals(action)) {
            try {
                int id = Integer.parseInt(request.getParameter("id"));
                messageDao.deleteById(id);
            } catch (Exception e) {
                // 参数不对就不处理
            }
        }
        response.sendRedirect(request.getContextPath() + "/admin/message");
    }
}
