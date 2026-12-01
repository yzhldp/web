// 文件路径：src/com/secondhand/servlet/UpdateProfileServlet.java
package com.secondhand.servlet;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.Part;

import com.secondhand.dao.UserDao;
import com.secondhand.entity.User;

/**
 * 修改个人资料，支持上传头像
 */
@WebServlet("/updateProfile")
@MultipartConfig(maxFileSize = 2 * 1024 * 1024, maxRequestSize = 10 * 1024 * 1024)
public class UpdateProfileServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private UserDao userDao = new UserDao();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        User loginUser = (User) request.getSession().getAttribute("user");
        if (loginUser == null) {
            response.sendRedirect(request.getContextPath() + "/login.jsp");
            return;
        }

        String nickname = request.getParameter("nickname");
        String phone = request.getParameter("phone");
        nickname = nickname == null ? "" : nickname.trim();
        phone = phone == null ? "" : phone.trim();

        if (nickname.isEmpty()) {
            request.setAttribute("error", "昵称不能为空");
            request.setAttribute("user", userDao.findById(loginUser.getId().intValue()));
            request.getRequestDispatcher("/profile.jsp").forward(request, response);
            return;
        }
        if (phone.length() > 20) {
            request.setAttribute("error", "手机号不能超过 20 个字符");
            request.setAttribute("user", userDao.findById(loginUser.getId().intValue()));
            request.getRequestDispatcher("/profile.jsp").forward(request, response);
            return;
        }

        // 原来的头像路径
        String avatar = loginUser.getAvatar();

        // 如果选择了新的头像文件，就保存到 static/upload 目录
        Part avatarPart = request.getPart("avatar");
        if (avatarPart != null && avatarPart.getSize() > 0) {
            String submitted = avatarPart.getSubmittedFileName();
            String suffix = getSuffix(submitted);
            if (!isImageSuffix(suffix)) {
                request.setAttribute("error", "头像只支持 jpg、jpeg、png、gif 格式");
                request.setAttribute("user", userDao.findById(loginUser.getId().intValue()));
                request.getRequestDispatcher("/profile.jsp").forward(request, response);
                return;
            }

            String fileName = "avatar_" + loginUser.getId() + "_" + System.currentTimeMillis() + suffix;
            String uploadDir = getServletContext().getRealPath("/static/upload");
            File dir = new File(uploadDir);
            if (!dir.exists()) {
                dir.mkdirs();
            }
            File dest = new File(dir, fileName);
            InputStream in = avatarPart.getInputStream();
            FileOutputStream out = new FileOutputStream(dest);
            byte[] buffer = new byte[4096];
            int len;
            while ((len = in.read(buffer)) != -1) {
                out.write(buffer, 0, len);
            }
            in.close();
            out.close();

            avatar = "static/upload/" + fileName;
        }

        User updateUser = new User();
        updateUser.setId(loginUser.getId());
        updateUser.setNickname(nickname);
        updateUser.setPhone(phone);
        updateUser.setAvatar(avatar);
        userDao.updateProfile(updateUser);

        // 更新 Session 中的用户信息
        User freshUser = userDao.findById(loginUser.getId().intValue());
        request.getSession().setAttribute("user", freshUser);

        response.sendRedirect(request.getContextPath() + "/profile");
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
