// 文件路径：src/com/secondhand/servlet/admin/AdminGoodsServlet.java
package com.secondhand.servlet.admin;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.secondhand.dao.GoodsDao;
import com.secondhand.entity.Goods;

/**
 * 后台商品管理
 */
@WebServlet("/admin/goods")
public class AdminGoodsServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private GoodsDao goodsDao = new GoodsDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String keyword = request.getParameter("keyword");
        keyword = keyword == null ? "" : keyword.trim();

        List<Goods> goodsList = goodsDao.adminList(keyword);
        request.setAttribute("goodsList", goodsList);
        request.getRequestDispatcher("/admin/goods.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");
        if ("delete".equals(action)) {
            try {
                int id = Integer.parseInt(request.getParameter("id"));
                goodsDao.deleteById(id);
            } catch (Exception e) {
                // 参数不对就不处理
            }
        }
        response.sendRedirect(request.getContextPath() + "/admin/goods");
    }
}
