<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%-- 文件路径：WebContent/register.jsp 用户注册页 --%>
<%@ include file="common/header.jsp" %>

<div class="row">
    <div class="col-md-5 col-md-offset-3 col-sm-8 col-sm-offset-2">
        <div class="panel panel-default login-panel">
            <div class="panel-heading text-center">
                <h4>用户注册</h4>
            </div>
            <div class="panel-body">
                <c:if test="${not empty error}">
                    <div class="alert alert-danger">${error}</div>
                </c:if>
                <form action="${ctx}/register" method="post">
                    <div class="form-group">
                        <label for="username">用户名 <span class="text-danger">*</span></label>
                        <input type="text" class="form-control" id="username" name="username"
                               value="<c:out value='${param.username}'/>" placeholder="3-20 个字符" maxlength="20">
                    </div>
                    <div class="form-group">
                        <label for="password">密码 <span class="text-danger">*</span></label>
                        <input type="password" class="form-control" id="password" name="password"
                               placeholder="6-20 个字符" maxlength="20">
                    </div>
                    <div class="form-group">
                        <label for="nickname">昵称</label>
                        <input type="text" class="form-control" id="nickname" name="nickname"
                               value="<c:out value='${param.nickname}'/>" placeholder="不填则默认使用用户名" maxlength="50">
                    </div>
                    <div class="form-group">
                        <label for="phone">手机号</label>
                        <input type="text" class="form-control" id="phone" name="phone"
                               value="<c:out value='${param.phone}'/>" placeholder="选填" maxlength="20">
                    </div>
                    <button type="submit" class="btn btn-success btn-block">注 册</button>
                </form>
                <p class="text-center link-tip">已有账号？<a href="${ctx}/login.jsp">去登录</a></p>
            </div>
        </div>
    </div>
</div>

<%@ include file="common/footer.jsp" %>
