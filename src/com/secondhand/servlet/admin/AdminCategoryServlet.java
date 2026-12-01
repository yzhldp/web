// 文件路径：src/com/secondhand/servlet/admin/AdminCategoryServlet.java
package com.secondhand.servlet.admin;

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

/**
 * 后台分类管理
 */
@WebServlet("/admin/category")
public class AdminCategoryServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private CategoryDao categoryDao = new CategoryDao();
    private GoodsDao goodsDao = new GoodsDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<Category> categories = categoryDao.findAll();
        request.setAttribute("categories", categories);

        // 如果带了 editId，说明用户点了“修改”，把要修改的分类查出来回显
        String editIdStr = request.getParameter("editId");
        if (editIdStr != null && !editIdStr.trim().isEmpty()) {
            try {
                int editId = Integer.parseInt(editIdStr.trim());
                Category editCategory = categoryDao.findById(editId);
                request.setAttribute("editCategory", editCategory);
            } catch (NumberFormatException e) {
                // 参数不对就不回显
            }
        }
        request.getRequestDispatcher("/admin/category.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");
        action = action == null ? "" : action;

        if ("add".equals(action) || "update".equals(action)) {
            String name = request.getParameter("name");
            String sortStr = request.getParameter("sort");
            name = name == null ? "" : name.trim();

            if (name.isEmpty()) {
                response.sendRedirect(request.getContextPath() + "/admin/category?msg=3");
                return;
            }

            int sort = 0;
            if (sortStr != null && !sortStr.trim().isEmpty()) {
                try {
                    sort = Integer.parseInt(sortStr.trim());
                } catch (NumberFormatException e) {
                    sort = 0;
                }
            }

            Category category = new Category();
            category.setName(name);
            category.setSort(Integer.valueOf(sort));

            if ("add".equals(action)) {
                categoryDao.insert(category);
            } else {
                try {
                    category.setId(Integer.valueOf(Integer.parseInt(request.getParameter("id"))));
                } catch (Exception e) {
                    response.sendRedirect(request.getContextPath() + "/admin/category?msg=3");
                    return;
                }
                categoryDao.update(category);
            }
            response.sendRedirect(request.getContextPath() + "/admin/category?msg=1");
            return;
        }

        if ("delete".equals(action)) {
            int id = 0;
            try {
                id = Integer.parseInt(request.getParameter("id"));
            } catch (Exception e) {
                response.sendRedirect(request.getContextPath() + "/admin/category");
                return;
            }

            // 分类下还有商品时不允许删除
            if (goodsDao.countByCategory(id) > 0) {
                response.sendRedirect(request.getContextPath() + "/admin/category?msg=2");
            } else {
                categoryDao.deleteById(id);
                response.sendRedirect(request.getContextPath() + "/admin/category?msg=1");
            }
            return;
        }

        response.sendRedirect(request.getContextPath() + "/admin/category");
    }
}
