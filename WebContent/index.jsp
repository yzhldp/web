<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%-- 文件路径：WebContent/index.jsp 首页商品列表 --%>
<%
    // 直接访问 index.jsp 时没有数据，先跳转到 IndexServlet 加载
    if (request.getAttribute("goodsList") == null) {
        response.sendRedirect(request.getContextPath() + "/index");
        return;
    }
%>
<%@ include file="common/header.jsp" %>

<div class="page-header">
    <h3>校园二手交易平台 <small>让闲置物品流动起来</small></h3>
</div>

<div class="row search-row">
    <div class="col-md-7">
        <ul class="nav nav-pills">
            <li class="${empty param.categoryId || param.categoryId == '0' ? 'active' : ''}">
                <a href="${ctx}/index">全部</a>
            </li>
            <c:forEach items="${categories}" var="category">
                <li class="${param.categoryId == category.id ? 'active' : ''}">
                    <a href="${ctx}/index?categoryId=${category.id}"><c:out value="${category.name}"/></a>
                </li>
            </c:forEach>
        </ul>
    </div>
    <div class="col-md-5">
        <form class="form-inline pull-right" action="${ctx}/index" method="get">
            <c:if test="${not empty param.categoryId}">
                <input type="hidden" name="categoryId" value="${param.categoryId}">
            </c:if>
            <div class="form-group">
                <input type="text" class="form-control" name="keyword" value="${param.keyword}"
                       placeholder="输入商品标题搜索" maxlength="100">
            </div>
            <button type="submit" class="btn btn-primary">搜索</button>
        </form>
    </div>
</div>

<div class="row">
    <c:forEach items="${goodsList}" var="goods">
        <div class="col-sm-6 col-md-4">
            <div class="thumbnail goods-card">
                <a href="${ctx}/goodsDetail?id=${goods.id}">
                    <c:choose>
                        <c:when test="${not empty goods.cover}">
                            <img src="${ctx}/${goods.cover}" alt="商品封面">
                        </c:when>
                        <c:otherwise>
                            <div class="no-img">暂无图片</div>
                        </c:otherwise>
                    </c:choose>
                </a>
                <div class="caption">
                    <h4 class="goods-title">
                        <a href="${ctx}/goodsDetail?id=${goods.id}"><c:out value="${goods.title}"/></a>
                    </h4>
                    <p class="goods-price">￥<fmt:formatNumber value="${goods.price}" pattern="0.00"/></p>
                    <p class="text-muted small">
                        <span class="label label-info"><c:out value="${goods.categoryName}"/></span>
                        <c:out value="${goods.nickname}"/>
                        <span class="pull-right"><fmt:formatDate value="${goods.createTime}" pattern="MM-dd"/></span>
                    </p>
                </div>
            </div>
        </div>
    </c:forEach>
</div>

<c:if test="${empty goodsList}">
    <div class="text-center text-muted empty-tip">暂无商品</div>
</c:if>

<%@ include file="common/footer.jsp" %>
