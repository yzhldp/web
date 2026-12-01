<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%-- 文件路径：WebContent/admin/index.jsp 后台首页 --%>
<%@ include file="admin_header.jsp" %>

<div class="page-header">
    <h3>欢迎使用校园二手交易平台管理后台</h3>
</div>
<div class="panel panel-default">
    <div class="panel-body">
        <p>请从左侧菜单选择要管理的模块：</p>
        <ul class="admin-index-list">
            <li><a href="${ctx}/admin/dashboard">仪表盘</a>：查看用户数、商品数、成交数统计</li>
            <li><a href="${ctx}/admin/user">用户管理</a>：查看和删除普通用户</li>
            <li><a href="${ctx}/admin/category">分类管理</a>：添加、修改、删除商品分类</li>
            <li><a href="${ctx}/admin/goods">商品管理</a>：查看和删除商品</li>
            <li><a href="${ctx}/admin/message">留言管理</a>：查看和删除商品留言</li>
        </ul>
    </div>
</div>

<%@ include file="admin_footer.jsp" %>
