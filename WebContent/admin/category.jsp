<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%-- 文件路径：WebContent/admin/category.jsp 分类管理 --%>
<%
    // 直接访问时没有数据，跳转到分类管理 Servlet
    if (request.getAttribute("categories") == null) {
        response.sendRedirect(request.getContextPath() + "/admin/category");
        return;
    }
%>
<%@ include file="admin_header.jsp" %>

<div class="page-header">
    <h3>分类管理</h3>
</div>

<c:if test="${param.msg == '1'}">
    <div class="alert alert-success">操作成功</div>
</c:if>
<c:if test="${param.msg == '2'}">
    <div class="alert alert-danger">该分类下还有商品，不能删除</div>
</c:if>
<c:if test="${param.msg == '3'}">
    <div class="alert alert-danger">分类名称不能为空</div>
</c:if>

<div class="panel panel-default">
    <div class="panel-heading">
        ${empty editCategory ? '添加分类' : '修改分类'}
    </div>
    <div class="panel-body">
        <form class="form-inline" action="${ctx}/admin/category" method="post">
            <input type="hidden" name="action" value="${empty editCategory ? 'add' : 'update'}">
            <c:if test="${not empty editCategory}">
                <input type="hidden" name="id" value="${editCategory.id}">
            </c:if>
            <div class="form-group">
                <label for="name">分类名称</label>
                <input type="text" class="form-control" id="name" name="name" maxlength="50"
                       value="<c:out value='${editCategory.name}'/>" placeholder="请输入分类名称">
            </div>
            <div class="form-group">
                <label for="sort">排序号</label>
                <input type="number" class="form-control" id="sort" name="sort"
                       value="${empty editCategory ? 0 : editCategory.sort}">
            </div>
            <button type="submit" class="btn btn-primary">${empty editCategory ? '添加' : '保存修改'}</button>
            <c:if test="${not empty editCategory}">
                <a href="${ctx}/admin/category" class="btn btn-default">取消修改</a>
            </c:if>
        </form>
    </div>
</div>

<div class="table-responsive">
    <table class="table table-bordered table-hover">
        <thead>
        <tr>
            <th>编号</th>
            <th>分类名称</th>
            <th>排序号</th>
            <th width="160">操作</th>
        </tr>
        </thead>
        <tbody>
        <c:forEach items="${categories}" var="category">
            <tr>
                <td>${category.id}</td>
                <td><c:out value="${category.name}"/></td>
                <td>${category.sort}</td>
                <td>
                    <a href="${ctx}/admin/category?editId=${category.id}" class="btn btn-default btn-xs">修改</a>
                    <form class="inline-form" action="${ctx}/admin/category" method="post"
                          onsubmit="return confirm('确定删除该分类吗？');">
                        <input type="hidden" name="action" value="delete">
                        <input type="hidden" name="id" value="${category.id}">
                        <button type="submit" class="btn btn-danger btn-xs">删除</button>
                    </form>
                </td>
            </tr>
        </c:forEach>
        </tbody>
    </table>
</div>

<%@ include file="admin_footer.jsp" %>
