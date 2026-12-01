<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%-- 文件路径：WebContent/login.jsp 用户登录页 --%>
<%@ include file="common/header.jsp" %>

<div class="row">
    <div class="col-md-4 col-md-offset-4 col-sm-6 col-sm-offset-3">
        <div class="panel panel-default login-panel">
            <div class="panel-heading text-center">
                <h4>用户登录</h4>
            </div>
            <div class="panel-body">
                <c:if test="${not empty error}">
                    <div class="alert alert-danger">${error}</div>
                </c:if>
                <form action="${ctx}/login" method="post">
                    <div class="form-group">
                        <label for="username">用户名</label>
                        <input type="text" class="form-control" id="username" name="username"
                               value="<c:out value='${param.username}'/>" placeholder="请输入用户名" maxlength="20">
                    </div>
                    <div class="form-group">
                        <label for="password">密码</label>
                        <input type="password" class="form-control" id="password" name="password"
                               placeholder="请输入密码" maxlength="20">
                    </div>
                    <button type="submit" class="btn btn-primary btn-block">登 录</button>
                </form>
                <p class="text-center link-tip">还没有账号？<a href="${ctx}/register.jsp">立即注册</a></p>
                <p class="text-center link-tip"><a href="${ctx}/admin/login.jsp">管理员登录入口</a></p>
            </div>
        </div>
    </div>
</div>

<%@ include file="common/footer.jsp" %>
