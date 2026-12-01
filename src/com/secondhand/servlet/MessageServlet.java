// 文件路径：src/com/secondhand/servlet/MessageServlet.java
package com.secondhand.servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.secondhand.dao.GoodsDao;
import com.secondhand.dao.MessageDao;
import com.secondhand.entity.Goods;
import com.secondhand.entity.Message;
import com.secondhand.entity.User;

/**
 * 商品留言
 */
@WebServlet("/message")
public class MessageServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private MessageDao messageDao = new MessageDao();
    private GoodsDao goodsDao = new GoodsDao();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        User loginUser = (User) request.getSession().getAttribute("user");
        if (loginUser == null) {
            response.sendRedirect(request.getContextPath() + "/login.jsp");
            return;
        }

        int goodsId = 0;
        try {
            goodsId = Integer.parseInt(request.getParameter("goodsId"));
        } catch (Exception e) {
            response.sendRedirect(request.getContextPath() + "/index");
            return;
        }

        String content = request.getParameter("content");
        content = content == null ? "" : content.trim();

        Goods goods = goodsDao.findById(goodsId);
        if (goods == null) {
            response.sendRedirect(request.getContextPath() + "/index");
            return;
        }

        if (!content.isEmpty() && content.length() <= 500) {
            Message message = new Message();
            message.setGoodsId(Integer.valueOf(goodsId));
            message.setUserId(loginUser.getId());
            message.setContent(content);
            messageDao.insert(message);
        }

        response.sendRedirect(request.getContextPath() + "/goodsDetail?id=" + goodsId);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.sendRedirect(request.getContextPath() + "/index");
    }
}
