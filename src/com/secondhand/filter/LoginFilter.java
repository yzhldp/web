// 文件路径：src/com/secondhand/filter/LoginFilter.java
package com.secondhand.filter;

import java.io.IOException;

import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

/**
 * 前台登录过滤器
 * 未登录用户只能访问首页、商品详情、登录、注册和静态资源
 */
public class LoginFilter implements Filter {

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse resp = (HttpServletResponse) response;

        // 得到去掉项目名之后的访问路径
        String path = req.getRequestURI().substring(req.getContextPath().length());

        // 白名单：不需要登录就能访问
        if (isWhiteList(path)) {
            chain.doFilter(request, response);
            return;
        }

        HttpSession session = req.getSession();
        Object user = session.getAttribute("user");
        if (user == null) {
            resp.sendRedirect(req.getContextPath() + "/login.jsp");
            return;
        }
        chain.doFilter(request, response);
    }

    /**
     * 判断是否为白名单地址
     */
    private boolean isWhiteList(String path) {
        if (path == null || path.equals("") || path.equals("/")) {
            return true;
        }
        if (path.startsWith("/static/") || path.startsWith("/admin/")) {
            return true;
        }
        if (path.equals("/index") || path.equals("/index.jsp")
                || path.equals("/goodsDetail")
                || path.equals("/login") || path.equals("/login.jsp")
                || path.equals("/register") || path.equals("/register.jsp")
                || path.equals("/logout")
                || path.equals("/favicon.ico")) {
            return true;
        }
        return false;
    }

    @Override
    public void destroy() {
    }
}
