// 文件路径：src/com/secondhand/servlet/GoodsStatusServlet.java
package com.secondhand.servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.secondhand.dao.GoodsDao;
import com.secondhand.entity.User;

/**
 * 修改自己商品的状态：上架、下架、标记已成交
 */
@WebServlet("/goodsStatus")
public class GoodsStatusServlet extends HttpServlet {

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
        int status = -1;
        try {
            id = Integer.parseInt(request.getParameter("id"));
            status = Integer.parseInt(request.getParameter("status"));
        } catch (Exception e) {
            response.sendRedirect(request.getContextPath() + "/myGoods");
            return;
        }

        // 只允许三种状态
        if (status == 0 || status == 1 || status == 2) {
            goodsDao.updateStatus(id, status, loginUser.getId().intValue());
        }
        response.sendRedirect(request.getContextPath() + "/myGoods");
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.sendRedirect(request.getContextPath() + "/myGoods");
    }
}
