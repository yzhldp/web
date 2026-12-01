// 文件路径：src/com/secondhand/servlet/FavoriteServlet.java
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
import com.secondhand.entity.Favorite;
import com.secondhand.entity.Goods;
import com.secondhand.entity.User;

/**
 * 收藏功能
 * GET：显示我的收藏列表
 * POST：收藏或取消收藏
 */
@WebServlet("/favorite")
public class FavoriteServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private FavoriteDao favoriteDao = new FavoriteDao();
    private GoodsDao goodsDao = new GoodsDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        User loginUser = (User) request.getSession().getAttribute("user");
        if (loginUser == null) {
            response.sendRedirect(request.getContextPath() + "/login.jsp");
            return;
        }

        List<Favorite> favorites = favoriteDao.findByUserId(loginUser.getId().intValue());
        request.setAttribute("favorites", favorites);
        request.getRequestDispatcher("/my_favorite.jsp").forward(request, response);
    }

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

        Goods goods = goodsDao.findById(goodsId);
        if (goods == null) {
            response.sendRedirect(request.getContextPath() + "/index");
            return;
        }

        int userId = loginUser.getId().intValue();
        // 已收藏就取消，未收藏就添加
        if (favoriteDao.exists(userId, goodsId)) {
            favoriteDao.delete(userId, goodsId);
        } else {
            favoriteDao.insert(userId, goodsId);
        }

        // 从“我的收藏”页面取消收藏时，回到收藏列表
        String back = request.getParameter("back");
        if ("list".equals(back)) {
            response.sendRedirect(request.getContextPath() + "/favorite");
        } else {
            response.sendRedirect(request.getContextPath() + "/goodsDetail?id=" + goodsId);
        }
    }
}
