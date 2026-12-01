<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%-- 文件路径：WebContent/common/header.jsp 前台公共头部 --%>
<c:set var="ctx" value="${pageContext.request.contextPath}"/>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>校园二手交易平台</title>
    <link rel="stylesheet" href="${ctx}/static/lib/bootstrap.min.css">
    <link rel="stylesheet" href="${ctx}/static/css/style.css">
    <script src="${ctx}/static/lib/jquery.min.js"></script>
    <script src="${ctx}/static/lib/bootstrap.min.js"></script>
</head>
<body>
<nav class="navbar navbar-inverse navbar-static-top">
    <div class="container">
        <div class="navbar-header">
            <button type="button" class="navbar-toggle collapsed" data-toggle="collapse" data-target="#navbar-menu">
                <span class="sr-only">切换菜单</span>
                <span class="icon-bar"></span>
                <span class="icon-bar"></span>
                <span class="icon-bar"></span>
            </button>
            <a class="navbar-brand" href="${ctx}/index">校园二手交易平台</a>
        </div>
        <div class="collapse navbar-collapse" id="navbar-menu">
            <ul class="nav navbar-nav">
                <li><a href="${ctx}/index">首页</a></li>
                <c:if test="${not empty sessionScope.user}">
                    <li><a href="${ctx}/goodsAdd">发布商品</a></li>
                    <li><a href="${ctx}/myGoods">我的商品</a></li>
                    <li><a href="${ctx}/favorite">我的收藏</a></li>
                </c:if>
            </ul>
            <ul class="nav navbar-nav navbar-right">
                <c:choose>
                    <c:when test="${not empty sessionScope.user}">
                        <li><a href="${ctx}/profile">你好，<c:out value="${sessionScope.user.nickname}"/></a></li>
                        <li><a href="${ctx}/logout">退出登录</a></li>
                    </c:when>
                    <c:otherwise>
                        <li><a href="${ctx}/login.jsp">登录</a></li>
                        <li><a href="${ctx}/register.jsp">注册</a></li>
                    </c:otherwise>
                </c:choose>
            </ul>
        </div>
    </div>
</nav>
<div class="container main-container">
