<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%-- 文件路径：WebContent/goods_add.jsp 发布商品页 --%>
<%
    // 直接访问时没有分类数据，跳转到 GoodsAddServlet
    if (request.getAttribute("categories") == null) {
        response.sendRedirect(request.getContextPath() + "/goodsAdd");
        return;
    }
%>
<%@ include file="common/header.jsp" %>

<div class="row">
    <div class="col-md-8 col-md-offset-2">
        <div class="panel panel-default">
            <div class="panel-heading">
                <h4>发布商品</h4>
            </div>
            <div class="panel-body">
                <c:if test="${not empty error}">
                    <div class="alert alert-danger">${error}</div>
                </c:if>
                <form action="${ctx}/goodsAdd" method="post" enctype="multipart/form-data">
                    <div class="form-group">
                        <label for="title">商品标题 <span class="text-danger">*</span></label>
                        <input type="text" class="form-control" id="title" name="title"
                               value="<c:out value='${param.title}'/>" maxlength="100" placeholder="请输入商品标题">
                    </div>
                    <div class="row">
                        <div class="col-sm-6">
                            <div class="form-group">
                                <label for="categoryId">商品分类 <span class="text-danger">*</span></label>
                                <select class="form-control" id="categoryId" name="categoryId">
                                    <option value="">请选择分类</option>
                                    <c:forEach items="${categories}" var="category">
                                        <option value="${category.id}"
                                                ${param.categoryId == category.id ? 'selected' : ''}>
                                            <c:out value="${category.name}"/>
                                        </option>
                                    </c:forEach>
                                </select>
                            </div>
                        </div>
                        <div class="col-sm-6">
                            <div class="form-group">
                                <label for="price">价格（元） <span class="text-danger">*</span></label>
                                <input type="number" step="0.01" min="0" class="form-control" id="price"
                                       name="price" value="<c:out value='${param.price}'/>" placeholder="0.00">
                            </div>
                        </div>
                    </div>
                    <div class="form-group">
                        <label for="cover">封面图片 <span class="text-danger">*</span></label>
                        <input type="file" id="cover" name="cover" accept=".jpg,.jpeg,.png,.gif">
                        <p class="help-block">支持 jpg、jpeg、png、gif 格式，文件不超过 5MB</p>
                    </div>
                    <div class="form-group">
                        <label for="content">商品描述</label>
                        <textarea class="form-control" id="content" name="content" rows="6"
                                  placeholder="介绍一下商品的成色、使用情况等"><c:out value="${param.content}"/></textarea>
                    </div>
                    <button type="submit" class="btn btn-primary">发布商品</button>
                    <a href="${ctx}/myGoods" class="btn btn-default">返回我的商品</a>
                </form>
            </div>
        </div>
    </div>
</div>

<%@ include file="common/footer.jsp" %>
