<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%-- 文件路径：WebContent/my_goods.jsp 我发布的商品 --%>
<%
    // 直接访问时没有数据，跳转到 MyGoodsServlet
    if (request.getAttribute("goodsList") == null) {
        response.sendRedirect(request.getContextPath() + "/myGoods");
        return;
    }
%>
<%@ include file="common/header.jsp" %>

<div class="page-header clearfix">
    <h3 class="pull-left">我的商品</h3>
    <a href="${ctx}/goodsAdd" class="btn btn-primary pull-right">发布新商品</a>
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
            <th>状态</th>
            <th>发布时间</th>
            <th width="230">操作</th>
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
                <td><a href="${ctx}/goodsDetail?id=${goods.id}"><c:out value="${goods.title}"/></a></td>
                <td><c:out value="${goods.categoryName}"/></td>
                <td>￥<fmt:formatNumber value="${goods.price}" pattern="0.00"/></td>
                <td>
                    <c:choose>
                        <c:when test="${goods.status == 0}"><span class="label label-success">上架中</span></c:when>
                        <c:when test="${goods.status == 1}"><span class="label label-default">已成交</span></c:when>
                        <c:otherwise><span class="label label-warning">已下架</span></c:otherwise>
                    </c:choose>
                </td>
                <td><fmt:formatDate value="${goods.createTime}" pattern="yyyy-MM-dd HH:mm"/></td>
                <td>
                    <c:if test="${goods.status == 0}">
                        <form class="inline-form" action="${ctx}/goodsStatus" method="post">
                            <input type="hidden" name="id" value="${goods.id}">
                            <input type="hidden" name="status" value="2">
                            <button type="submit" class="btn btn-default btn-xs">下架</button>
                        </form>
                        <form class="inline-form" action="${ctx}/goodsStatus" method="post"
                              onsubmit="return confirm('确定把这件商品标记为已成交吗？');">
                            <input type="hidden" name="id" value="${goods.id}">
                            <input type="hidden" name="status" value="1">
                            <button type="submit" class="btn btn-success btn-xs">标记已成交</button>
                        </form>
                    </c:if>
                    <c:if test="${goods.status == 2}">
                        <form class="inline-form" action="${ctx}/goodsStatus" method="post">
                            <input type="hidden" name="id" value="${goods.id}">
                            <input type="hidden" name="status" value="0">
                            <button type="submit" class="btn btn-primary btn-xs">上架</button>
                        </form>
                    </c:if>
                    <form class="inline-form" action="${ctx}/goodsDelete" method="post"
                          onsubmit="return confirm('确定删除这件商品吗？删除后不可恢复。');">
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
    <div class="text-center text-muted empty-tip">你还没有发布过商品，<a href="${ctx}/goodsAdd">去发布</a></div>
</c:if>

<%@ include file="common/footer.jsp" %>
