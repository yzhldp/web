<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%-- 文件路径：WebContent/admin/goods.jsp 商品管理 --%>
<%
    // 直接访问时没有数据，跳转到商品管理 Servlet
    if (request.getAttribute("goodsList") == null) {
        response.sendRedirect(request.getContextPath() + "/admin/goods");
        return;
    }
%>
<%@ include file="admin_header.jsp" %>

<div class="page-header clearfix">
    <h3 class="pull-left">商品管理</h3>
    <form class="form-inline pull-right" action="${ctx}/admin/goods" method="get">
        <div class="form-group">
            <input type="text" class="form-control" name="keyword" value="${param.keyword}"
                   placeholder="按商品标题搜索" maxlength="100">
        </div>
        <button type="submit" class="btn btn-primary">搜索</button>
    </form>
</div>

<div class="table-responsive">
    <table class="table table-bordered table-hover">
        <thead>
        <tr>
            <th>编号</th>
            <th>封面</th>
            <th>标题</th>
            <th>分类</th>
            <th>价格</th>
            <th>发布者</th>
            <th>状态</th>
            <th>发布时间</th>
            <th width="100">操作</th>
        </tr>
        </thead>
        <tbody>
        <c:forEach items="${goodsList}" var="goods">
            <tr>
                <td>${goods.id}</td>
                <td>
                    <c:choose>
                        <c:when test="${not empty goods.cover}">
                            <img class="table-cover" src="${ctx}/${goods.cover}" alt="封面">
                        </c:when>
                        <c:otherwise>
                            <span class="text-muted">无</span>
                        </c:otherwise>
                    </c:choose>
                </td>
                <td><a href="${ctx}/goodsDetail?id=${goods.id}" target="_blank"><c:out value="${goods.title}"/></a></td>
                <td><c:out value="${goods.categoryName}"/></td>
                <td>￥<fmt:formatNumber value="${goods.price}" pattern="0.00"/></td>
                <td><c:out value="${goods.nickname}"/></td>
                <td>
                    <c:choose>
                        <c:when test="${goods.status == 0}"><span class="label label-success">上架中</span></c:when>
                        <c:when test="${goods.status == 1}"><span class="label label-default">已成交</span></c:when>
                        <c:otherwise><span class="label label-warning">已下架</span></c:otherwise>
                    </c:choose>
                </td>
                <td><fmt:formatDate value="${goods.createTime}" pattern="yyyy-MM-dd HH:mm"/></td>
                <td>
                    <form action="${ctx}/admin/goods" method="post"
                          onsubmit="return confirm('确定删除该商品吗？相关留言和收藏也会一起删除。');">
                        <input type="hidden" name="action" value="delete">
                        <input type="hidden" name="id" value="${goods.id}">
                        <button type="submit" class="btn btn-danger btn-xs">删除</button>
                    </form>
                </td>
            </tr>
        </c:forEach>
        </tbody>
    </table>
</div>

<c:if test="${empty goodsList}">
    <div class="text-center text-muted empty-tip">暂无商品</div>
</c:if>

<%@ include file="admin_footer.jsp" %>
