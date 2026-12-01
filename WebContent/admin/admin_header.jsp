<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%-- 文件路径：WebContent/admin/admin_header.jsp 后台公共头部 --%>
<c:set var="ctx" value="${pageContext.request.contextPath}"/>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>管理后台 - 校园二手交易平台</title>
    <link rel="stylesheet" href="${ctx}/static/lib/bootstrap.min.css">
    <link rel="stylesheet" href="${ctx}/static/css/style.css">
    <script src="${ctx}/static/lib/jquery.min.js"></script>
    <script src="${ctx}/static/lib/bootstrap.min.js"></script>
</head>
<body class="admin-body">
<div class="admin-sidebar">
    <div class="admin-logo">
        <a href="${ctx}/admin/dashboard">二手交易后台</a>
    </div>
    <ul class="admin-menu">
        <li><a href="${ctx}/admin/dashboard">仪表盘</a></li>
        <li><a href="${ctx}/admin/user">用户管理</a></li>
        <li><a href="${ctx}/admin/category">分类管理</a></li>
        <li><a href="${ctx}/admin/goods">商品管理</a></li>
        <li><a href="${ctx}/admin/message">留言管理</a></li>
    </ul>
</div>
<div class="admin-main">
    <div class="admin-topbar">
        <span class="admin-welcome">欢迎你，<c:out value="${sessionScope.admin.nickname}"/></span>
        <a class="btn btn-default btn-sm" href="${ctx}/index" target="_blank">前台首页</a>
        <a class="btn btn-default btn-sm" href="${ctx}/admin/adminLogout">退出登录</a>
    </div>
    <div class="admin-content">
