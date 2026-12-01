// 文件路径：src/com/secondhand/servlet/GoodsDeleteServlet.java
package com.secondhand.servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.secondhand.dao.GoodsDao;
import com.secondhand.entity.Goods;
import com.secondhand.entity.User;

/**
 * 删除自己发布的商品
 */
@WebServlet("/goodsDelete")
public class GoodsDeleteServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private GoodsDao goodsDao = new GoodsDao();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        User loginUser = (User) request.getSession().getAttribute("user");
        if (loginUser == null) {
            response.sendRedirect(request.getContextPath() + "/login.jsp");
            return;
        }

        int id = 0;
        try {
            id = Integer.parseInt(request.getParameter("id"));
        } catch (Exception e) {
            response.sendRedirect(request.getContextPath() + "/myGoods");
            return;
        }

        Goods goods = goodsDao.findById(id);
        // 只能删除自己发布的商品
        if (goods != null && goods.getUserId().intValue() == loginUser.getId().intValue()) {
            goodsDao.deleteById(id);
        }
        response.sendRedirect(request.getContextPath() + "/myGoods");
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.sendRedirect(request.getContextPath() + "/myGoods");
    }
}
