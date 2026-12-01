// 文件路径：src/com/secondhand/servlet/GoodsDetailServlet.java
package com.secondhand.servlet;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.secondhand.dao.FavoriteDao;
import com.secondhand.dao.GoodsDao;
import com.secondhand.dao.MessageDao;
import com.secondhand.entity.Goods;
import com.secondhand.entity.Message;
import com.secondhand.entity.User;

/**
 * 商品详情页
 */
@WebServlet("/goodsDetail")
public class GoodsDetailServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private GoodsDao goodsDao = new GoodsDao();
    private MessageDao messageDao = new MessageDao();
    private FavoriteDao favoriteDao = new FavoriteDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int id = 0;
        String idStr = request.getParameter("id");
        if (idStr != null && !idStr.trim().isEmpty()) {
            try {
                id = Integer.parseInt(idStr.trim());
            } catch (NumberFormatException e) {
                id = 0;
            }
        }

        Goods goods = goodsDao.findById(id);
        if (goods == null) {
            response.sendRedirect(request.getContextPath() + "/index");
            return;
        }

        List<Message> messages = messageDao.findByGoodsId(id);

        // 判断当前登录用户是否已经收藏该商品
        boolean favorited = false;
        User loginUser = (User) request.getSession().getAttribute("user");
        if (loginUser != null) {
            favorited = favoriteDao.exists(loginUser.getId().intValue(), id);
        }

        request.setAttribute("goods", goods);
        request.setAttribute("messages", messages);
        request.setAttribute("favorited", Boolean.valueOf(favorited));
        request.getRequestDispatcher("/goods_detail.jsp").forward(request, response);
    }
}
