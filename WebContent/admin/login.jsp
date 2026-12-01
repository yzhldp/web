<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%-- 文件路径：WebContent/admin/login.jsp 后台登录页 --%>
<c:set var="ctx" value="${pageContext.request.contextPath}"/>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>后台登录 - 校园二手交易平台</title>
    <link rel="stylesheet" href="${ctx}/static/lib/bootstrap.min.css">
    <link rel="stylesheet" href="${ctx}/static/css/style.css">
</head>
<body class="admin-login-body">
<div class="admin-login-box">
    <h3 class="text-center">后台管理登录</h3>
    <hr>
    <c:if test="${not empty error}">
        <div class="alert alert-danger">${error}</div>
    </c:if>
    <form action="${ctx}/admin/adminLogin" method="post">
        <div class="form-group">
            <label for="username">管理员账号</label>
            <input type="text" class="form-control" id="username" name="username"
                   value="<c:out value='${param.username}'/>" maxlength="20" placeholder="请输入管理员账号">
        </div>
        <div class="form-group">
            <label for="password">密码</label>
            <input type="password" class="form-control" id="password" name="password"
                   maxlength="20" placeholder="请输入密码">
        </div>
        <button type="submit" class="btn btn-primary btn-block">登 录</button>
    </form>
    <p class="text-center link-tip">
        <a href="${ctx}/index">返回前台首页</a>
    </p>
</div>
</body>
</html>
