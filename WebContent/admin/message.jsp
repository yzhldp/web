<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%-- 文件路径：WebContent/admin/message.jsp 留言管理 --%>
<%
    // 直接访问时没有数据，跳转到留言管理 Servlet
    if (request.getAttribute("messages") == null) {
        response.sendRedirect(request.getContextPath() + "/admin/message");
        return;
    }
%>
<%@ include file="admin_header.jsp" %>

<div class="page-header">
    <h3>留言管理</h3>
</div>

<div class="table-responsive">
    <table class="table table-bordered table-hover">
        <thead>
        <tr>
            <th>编号</th>
            <th>所属商品</th>
            <th>留言人</th>
            <th>留言内容</th>
            <th>留言时间</th>
            <th width="100">操作</th>
        </tr>
        </thead>
        <tbody>
        <c:forEach items="${messages}" var="message">
            <tr>
                <td>${message.id}</td>
                <td>
                    <a href="${ctx}/goodsDetail?id=${message.goodsId}" target="_blank">
                        <c:out value="${message.goodsTitle}"/>
                    </a>
                </td>
                <td><c:out value="${message.nickname}"/></td>
                <td class="message-content"><c:out value="${message.content}"/></td>
                <td><fmt:formatDate value="${message.createTime}" pattern="yyyy-MM-dd HH:mm"/></td>
                <td>
                    <form action="${ctx}/admin/message" method="post"
                          onsubmit="return confirm('确定删除该留言吗？');">
                        <input type="hidden" name="action" value="delete">
                        <input type="hidden" name="id" value="${message.id}">
                        <button type="submit" class="btn btn-danger btn-xs">删除</button>
                    </form>
                </td>
            </tr>
        </c:forEach>
        </tbody>
    </table>
</div>

<c:if test="${empty messages}">
    <div class="text-center text-muted empty-tip">暂无留言</div>
</c:if>

<%@ include file="admin_footer.jsp" %>
