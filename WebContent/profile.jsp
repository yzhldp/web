<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%-- 文件路径：WebContent/profile.jsp 个人中心 --%>
<%
    // 直接访问时没有数据，跳转到 ProfileServlet
    if (request.getAttribute("user") == null) {
        response.sendRedirect(request.getContextPath() + "/profile");
        return;
    }
%>
<%@ include file="common/header.jsp" %>

<div class="page-header">
    <h3>个人中心</h3>
</div>

<c:if test="${not empty error}">
    <div class="alert alert-danger">${error}</div>
</c:if>
<c:if test="${not empty msg}">
    <div class="alert alert-success">${msg}</div>
</c:if>

<div class="row">
    <div class="col-md-4">
        <div class="panel panel-default">
            <div class="panel-heading">基本信息</div>
            <div class="panel-body text-center">
                <c:choose>
                    <c:when test="${not empty user.avatar}">
                        <img class="big-avatar" src="${ctx}/${user.avatar}" alt="头像">
                    </c:when>
                    <c:otherwise>
                        <div class="big-avatar avatar-placeholder">用</div>
                    </c:otherwise>
                </c:choose>
                <h4><c:out value="${user.nickname}"/></h4>
                <p class="text-muted">
                    账号：<c:out value="${user.username}"/><br>
                    角色：${user.role == 0 ? '普通用户' : '管理员'}<br>
                    注册时间：<fmt:formatDate value="${user.createTime}" pattern="yyyy-MM-dd HH:mm"/>
                </p>
            </div>
        </div>
    </div>

    <div class="col-md-8">
        <div class="panel panel-default">
            <div class="panel-heading">修改资料</div>
            <div class="panel-body">
                <form action="${ctx}/updateProfile" method="post" enctype="multipart/form-data">
                    <div class="form-group">
                        <label for="nickname">昵称</label>
                        <input type="text" class="form-control" id="nickname" name="nickname"
                               value="<c:out value='${user.nickname}'/>" maxlength="50">
                    </div>
                    <div class="form-group">
                        <label for="phone">手机号</label>
                        <input type="text" class="form-control" id="phone" name="phone"
                               value="<c:out value='${user.phone}'/>" maxlength="20">
                    </div>
                    <div class="form-group">
                        <label for="avatar">更换头像</label>
                        <input type="file" id="avatar" name="avatar" accept=".jpg,.jpeg,.png,.gif">
                        <p class="help-block">支持 jpg、jpeg、png、gif 格式，文件不超过 2MB</p>
                    </div>
                    <button type="submit" class="btn btn-primary">保存资料</button>
                </form>
            </div>
        </div>

        <div class="panel panel-default">
            <div class="panel-heading">修改密码</div>
            <div class="panel-body">
                <form action="${ctx}/updatePassword" method="post">
                    <div class="form-group">
                        <label for="oldPassword">原密码</label>
                        <input type="password" class="form-control" id="oldPassword" name="oldPassword" maxlength="20">
                    </div>
                    <div class="form-group">
                        <label for="newPassword">新密码</label>
                        <input type="password" class="form-control" id="newPassword" name="newPassword"
                               placeholder="6-20 个字符" maxlength="20">
                    </div>
                    <div class="form-group">
                        <label for="confirmPassword">确认新密码</label>
                        <input type="password" class="form-control" id="confirmPassword"
                               name="confirmPassword" maxlength="20">
                    </div>
                    <button type="submit" class="btn btn-warning">修改密码</button>
                </form>
            </div>
        </div>
    </div>
</div>

<%@ include file="common/footer.jsp" %>
