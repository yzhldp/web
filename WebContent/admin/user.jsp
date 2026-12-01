<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%-- 文件路径：WebContent/admin/user.jsp 用户管理 --%>
<%
    // 直接访问时没有数据，跳转到用户管理 Servlet
    if (request.getAttribute("users") == null) {
        response.sendRedirect(request.getContextPath() + "/admin/user");
        return;
    }
%>
<%@ include file="admin_header.jsp" %>

<div class="page-header">
    <h3>用户管理</h3>
</div>

<div class="table-responsive">
    <table class="table table-bordered table-hover">
        <thead>
        <tr>
            <th>编号</th>
            <th>用户名</th>
            <th>昵称</th>
            <th>手机号</th>
            <th>角色</th>
            <th>注册时间</th>
            <th width="100">操作</th>
        </tr>
        </thead>
        <tbody>
        <c:forEach items="${users}" var="user">
            <tr>
                <td>${user.id}</td>
                <td><c:out value="${user.username}"/></td>
                <td><c:out value="${user.nickname}"/></td>
                <td><c:out value="${user.phone}"/></td>
                <td>
                    <c:choose>
                        <c:when test="${user.role == 1}"><span class="label label-danger">管理员</span></c:when>
                        <c:otherwise><span class="label label-info">普通用户</span></c:otherwise>
                    </c:choose>
                </td>
                <td><fmt:formatDate value="${user.createTime}" pattern="yyyy-MM-dd HH:mm"/></td>
                <td>
                    <c:if test="${user.role == 0}">
                        <form action="${ctx}/admin/user" method="post"
                              onsubmit="return confirm('确定删除该用户吗？该用户发布的商品、收藏和留言也会一起删除。');">
                            <input type="hidden" name="id" value="${user.id}">
                            <button type="submit" class="btn btn-danger btn-xs">删除</button>
                        </form>
                    </c:if>
                </td>
            </tr>
        </c:forEach>
        </tbody>
    </table>
</div>

<c:if test="${empty users}">
    <div class="text-center text-muted empty-tip">暂无用户</div>
</c:if>

<%@ include file="admin_footer.jsp" %>
