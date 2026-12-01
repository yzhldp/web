<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%-- 文件路径：WebContent/my_favorite.jsp 我的收藏 --%>
<%
    // 直接访问时没有数据，跳转到 FavoriteServlet
    if (request.getAttribute("favorites") == null) {
        response.sendRedirect(request.getContextPath() + "/favorite");
        return;
    }
%>
<%@ include file="common/header.jsp" %>

<div class="page-header">
    <h3>我的收藏</h3>
</div>

<div class="table-responsive">
    <table class="table table-bordered table-hover">
        <thead>
        <tr>
            <th>封面</th>
            <th>商品标题</th>
            <th>价格</th>
            <th>状态</th>
            <th>收藏时间</th>
            <th width="120">操作</th>
        </tr>
        </thead>
        <tbody>
        <c:forEach items="${favorites}" var="favorite">
            <tr>
                <td>
                    <c:choose>
                        <c:when test="${not empty favorite.goodsCover}">
                            <img class="table-cover" src="${ctx}/${favorite.goodsCover}" alt="封面">
                        </c:when>
                        <c:otherwise>
                            <span class="text-muted">无</span>
                        </c:otherwise>
                    </c:choose>
                </td>
                <td>
                    <a href="${ctx}/goodsDetail?id=${favorite.goodsId}">
                        <c:out value="${favorite.goodsTitle}"/>
                    </a>
                </td>
                <td>￥<fmt:formatNumber value="${favorite.goodsPrice}" pattern="0.00"/></td>
                <td>
                    <c:choose>
                        <c:when test="${favorite.goodsStatus == 0}"><span class="label label-success">上架中</span></c:when>
                        <c:when test="${favorite.goodsStatus == 1}"><span class="label label-default">已成交</span></c:when>
                        <c:otherwise><span class="label label-warning">已下架</span></c:otherwise>
                    </c:choose>
                </td>
                <td><fmt:formatDate value="${favorite.createTime}" pattern="yyyy-MM-dd HH:mm"/></td>
                <td>
                    <form action="${ctx}/favorite" method="post">
                        <input type="hidden" name="goodsId" value="${favorite.goodsId}">
                        <input type="hidden" name="back" value="list">
                        <button type="submit" class="btn btn-default btn-xs">取消收藏</button>
                    </form>
                </td>
            </tr>
        </c:forEach>
        </tbody>
    </table>
</div>

<c:if test="${empty favorites}">
    <div class="text-center text-muted empty-tip">还没有收藏任何商品，<a href="${ctx}/index">去逛逛</a></div>
</c:if>

<%@ include file="common/footer.jsp" %>
