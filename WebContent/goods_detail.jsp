<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%-- 文件路径：WebContent/goods_detail.jsp 商品详情页 --%>
<%
    // 直接访问时没有数据，回到首页
    if (request.getAttribute("goods") == null) {
        response.sendRedirect(request.getContextPath() + "/index");
        return;
    }
%>
<%@ include file="common/header.jsp" %>

<div class="row goods-detail">
    <div class="col-md-5">
        <c:choose>
            <c:when test="${not empty goods.cover}">
                <img class="detail-cover" src="${ctx}/${goods.cover}" alt="商品封面">
            </c:when>
            <c:otherwise>
                <div class="no-img detail-cover">暂无图片</div>
            </c:otherwise>
        </c:choose>
    </div>
    <div class="col-md-7">
        <h3><c:out value="${goods.title}"/></h3>
        <p class="goods-price big">￥<fmt:formatNumber value="${goods.price}" pattern="0.00"/></p>
        <p>
            <span class="label label-info"><c:out value="${goods.categoryName}"/></span>
            <c:choose>
                <c:when test="${goods.status == 0}"><span class="label label-success">上架中</span></c:when>
                <c:when test="${goods.status == 1}"><span class="label label-default">已成交</span></c:when>
                <c:otherwise><span class="label label-warning">已下架</span></c:otherwise>
            </c:choose>
        </p>
        <p class="text-muted">
            发布者：<c:out value="${goods.nickname}"/>　
            发布时间：<fmt:formatDate value="${goods.createTime}" pattern="yyyy-MM-dd HH:mm"/>
        </p>
        <hr>
        <p class="goods-content"><c:out value="${goods.content}"/></p>
        <hr>
        <c:choose>
            <c:when test="${not empty sessionScope.user}">
                <form action="${ctx}/favorite" method="post" class="form-inline">
                    <input type="hidden" name="goodsId" value="${goods.id}">
                    <button type="submit" class="btn ${favorited ? 'btn-warning' : 'btn-default'}">
                        ${favorited ? '取消收藏' : '收藏商品'}
                    </button>
                </form>
            </c:when>
            <c:otherwise>
                <a href="${ctx}/login.jsp" class="btn btn-default">登录后可收藏和留言</a>
            </c:otherwise>
        </c:choose>
    </div>
</div>

<div class="message-section">
    <h4>商品留言</h4>

    <c:choose>
        <c:when test="${not empty sessionScope.user}">
            <form action="${ctx}/message" method="post">
                <input type="hidden" name="goodsId" value="${goods.id}">
                <textarea name="content" class="form-control" rows="3" maxlength="500"
                          placeholder="对这件商品说点什么..."></textarea>
                <button type="submit" class="btn btn-primary btn-sm message-btn">发布留言</button>
            </form>
        </c:when>
        <c:otherwise>
            <p class="text-muted"><a href="${ctx}/login.jsp">登录</a> 后可以留言</p>
        </c:otherwise>
    </c:choose>

    <hr>
    <c:forEach items="${messages}" var="msg">
        <div class="message-item">
            <div class="message-head">
                <c:choose>
                    <c:when test="${not empty msg.avatar}">
                        <img class="avatar" src="${ctx}/${msg.avatar}" alt="头像">
                    </c:when>
                    <c:otherwise>
                        <span class="avatar-placeholder">用</span>
                    </c:otherwise>
                </c:choose>
                <strong><c:out value="${msg.nickname}"/></strong>
                <span class="text-muted small pull-right">
                    <fmt:formatDate value="${msg.createTime}" pattern="yyyy-MM-dd HH:mm"/>
                </span>
            </div>
            <div class="message-content"><c:out value="${msg.content}"/></div>
        </div>
    </c:forEach>
    <c:if test="${empty messages}">
        <p class="text-muted">暂无留言</p>
    </c:if>
</div>

<%@ include file="common/footer.jsp" %>
