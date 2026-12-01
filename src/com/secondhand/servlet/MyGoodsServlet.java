// 文件路径：src/com/secondhand/servlet/MyGoodsServlet.java
package com.secondhand.servlet;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.secondhand.dao.GoodsDao;
import com.secondhand.entity.Goods;
import com.secondhand.entity.User;

/**
 * 我发布的商品列表
 */
@WebServlet("/myGoods")
public class MyGoodsServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private GoodsDao goodsDao = new GoodsDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        User loginUser = (User) request.getSession().getAttribute("user");
        if (loginUser == null) {
            response.sendRedirect(request.getContextPath() + "/login.jsp");
            return;
        }

        List<Goods> goodsList = goodsDao.findByUserId(loginUser.getId().intValue());
        request.setAttribute("goodsList", goodsList);
        request.getRequestDispatcher("/my_goods.jsp").forward(request, response);
    }
}
