// 文件路径：src/com/secondhand/servlet/admin/AdminDashboardServlet.java
package com.secondhand.servlet.admin;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.secondhand.dao.GoodsDao;
import com.secondhand.dao.UserDao;

/**
 * 后台仪表盘：统计用户数、商品数、成交数
 */
@WebServlet("/admin/dashboard")
public class AdminDashboardServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private UserDao userDao = new UserDao();
    private GoodsDao goodsDao = new GoodsDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setAttribute("userCount", Integer.valueOf(userDao.countNormalUsers()));
        request.setAttribute("goodsCount", Integer.valueOf(goodsDao.countAllGoods()));
        request.setAttribute("dealCount", Integer.valueOf(goodsDao.countDealGoods()));
        request.getRequestDispatcher("/admin/dashboard.jsp").forward(request, response);
    }
}
