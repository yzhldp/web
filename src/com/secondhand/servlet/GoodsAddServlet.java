// 文件路径：src/com/secondhand/servlet/GoodsAddServlet.java
package com.secondhand.servlet;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;

import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.Part;

import com.secondhand.dao.CategoryDao;
import com.secondhand.dao.GoodsDao;
import com.secondhand.entity.Category;
import com.secondhand.entity.Goods;
import com.secondhand.entity.User;

/**
 * 发布商品，支持上传封面图
 */
@WebServlet("/goodsAdd")
@MultipartConfig(maxFileSize = 5 * 1024 * 1024, maxRequestSize = 20 * 1024 * 1024)
public class GoodsAddServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private GoodsDao goodsDao = new GoodsDao();
    private CategoryDao categoryDao = new CategoryDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setAttribute("categories", categoryDao.findAll());
        request.getRequestDispatcher("/goods_add.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        User loginUser = (User) request.getSession().getAttribute("user");
        if (loginUser == null) {
            response.sendRedirect(request.getContextPath() + "/login.jsp");
            return;
        }

        String title = request.getParameter("title");
        String priceStr = request.getParameter("price");
        String categoryIdStr = request.getParameter("categoryId");
        String content = request.getParameter("content");

        title = title == null ? "" : title.trim();
        priceStr = priceStr == null ? "" : priceStr.trim();
        categoryIdStr = categoryIdStr == null ? "" : categoryIdStr.trim();
        content = content == null ? "" : content.trim();

        String error = null;
        BigDecimal price = null;
        int categoryId = 0;

        if (title.isEmpty()) {
            error = "商品标题不能为空";
        } else if (title.length() > 100) {
            error = "商品标题不能超过 100 个字符";
        }

        if (error == null) {
            try {
                price = new BigDecimal(priceStr);
                if (price.compareTo(BigDecimal.ZERO) < 0) {
                    error = "价格不能小于 0";
                }
            } catch (NumberFormatException e) {
                error = "价格格式不正确";
            }
        }

        if (error == null) {
            try {
                categoryId = Integer.parseInt(categoryIdStr);
            } catch (NumberFormatException e) {
                categoryId = 0;
            }
            Category category = categoryDao.findById(categoryId);
            if (category == null) {
                error = "请选择商品分类";
            }
        }

        // 检查封面图
        Part coverPart = request.getPart("cover");
        String suffix = "";
        if (error == null) {
            if (coverPart == null || coverPart.getSize() == 0) {
                error = "请上传商品封面图";
            } else {
                suffix = getSuffix(coverPart.getSubmittedFileName());
                if (!isImageSuffix(suffix)) {
                    error = "封面图只支持 jpg、jpeg、png、gif 格式";
                }
            }
        }

        if (error != null) {
            request.setAttribute("error", error);
            request.setAttribute("categories", categoryDao.findAll());
            request.getRequestDispatcher("/goods_add.jsp").forward(request, response);
            return;
        }

        // 保存封面图
        String fileName = "goods_" + loginUser.getId() + "_" + System.currentTimeMillis() + suffix;
        String uploadDir = getServletContext().getRealPath("/static/upload");
        File dir = new File(uploadDir);
        if (!dir.exists()) {
            dir.mkdirs();
        }
        File dest = new File(dir, fileName);
        InputStream in = coverPart.getInputStream();
        FileOutputStream out = new FileOutputStream(dest);
        byte[] buffer = new byte[4096];
        int len;
        while ((len = in.read(buffer)) != -1) {
            out.write(buffer, 0, len);
        }
        in.close();
        out.close();

        Goods goods = new Goods();
        goods.setUserId(loginUser.getId());
        goods.setCategoryId(Integer.valueOf(categoryId));
        goods.setTitle(title);
        goods.setPrice(price);
        goods.setCover("static/upload/" + fileName);
        goods.setContent(content);
        goods.setStatus(Integer.valueOf(0));
        goodsDao.insert(goods);

        response.sendRedirect(request.getContextPath() + "/myGoods");
    }

    /**
     * 取文件后缀名（包含点号，统一转小写）
     */
    private String getSuffix(String fileName) {
        if (fileName == null) {
            return "";
        }
        int dot = fileName.lastIndexOf('.');
        if (dot < 0) {
            return "";
        }
        return fileName.substring(dot).toLowerCase();
    }

    /**
     * 判断是否为允许的图片后缀
     */
    private boolean isImageSuffix(String suffix) {
        return ".jpg".equals(suffix) || ".jpeg".equals(suffix)
                || ".png".equals(suffix) || ".gif".equals(suffix);
    }
}
