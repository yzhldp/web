// 文件路径：src/com/secondhand/servlet/IndexServlet.java
package com.secondhand.servlet;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.secondhand.dao.CategoryDao;
import com.secondhand.dao.GoodsDao;
import com.secondhand.entity.Category;
import com.secondhand.entity.Goods;

/**
 * 首页商品列表
 * 支持按分类筛选和按标题关键词搜索
 */
@WebServlet("/index")
public class IndexServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private GoodsDao goodsDao = new GoodsDao();
    private CategoryDao categoryDao = new CategoryDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int categoryId = 0;
        String categoryIdStr = request.getParameter("categoryId");
        if (categoryIdStr != null && !categoryIdStr.trim().isEmpty()) {
            try {
                categoryId = Integer.parseInt(categoryIdStr.trim());
            } catch (NumberFormatException e) {
                categoryId = 0;
            }
        }

        String keyword = request.getParameter("keyword");
        keyword = keyword == null ? "" : keyword.trim();

        List<Goods> goodsList = goodsDao.findList(categoryId, keyword);
        List<Category> categories = categoryDao.findAll();

        request.setAttribute("goodsList", goodsList);
        request.setAttribute("categories", categories);
        request.getRequestDispatcher("/index.jsp").forward(request, response);
    }
}
