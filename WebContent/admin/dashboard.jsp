<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%-- 文件路径：WebContent/admin/dashboard.jsp 后台仪表盘 --%>
<%
    // 直接访问时没有统计数据，跳转到后台仪表盘 Servlet
    if (request.getAttribute("userCount") == null) {
        response.sendRedirect(request.getContextPath() + "/admin/dashboard");
        return;
    }
%>
<%@ include file="admin_header.jsp" %>

<div class="page-header">
    <h3>数据统计</h3>
</div>

<div class="row">
    <div class="col-sm-4">
        <div class="panel panel-primary stat-card">
            <div class="panel-body text-center">
                <p class="stat-title">用户数</p>
                <p class="stat-number">${userCount}</p>
            </div>
        </div>
    </div>
    <div class="col-sm-4">
        <div class="panel panel-success stat-card">
            <div class="panel-body text-center">
                <p class="stat-title">商品数</p>
                <p class="stat-number">${goodsCount}</p>
            </div>
        </div>
    </div>
    <div class="col-sm-4">
        <div class="panel panel-warning stat-card">
            <div class="panel-body text-center">
                <p class="stat-title">成交数</p>
                <p class="stat-number">${dealCount}</p>
            </div>
        </div>
    </div>
</div>

<div class="panel panel-default">
    <div class="panel-heading">数据统计图</div>
    <div class="panel-body">
        <div id="statChart"></div>
    </div>
</div>

<script src="${ctx}/static/lib/echarts.min.js"></script>
<script type="text/javascript">
    // 用 ECharts 画一个柱状图展示三个统计数字
    var chart = echarts.init(document.getElementById('statChart'));
    chart.setOption({
        tooltip: {},
        grid: {left: '8%', right: '5%', bottom: '10%', top: '12%'},
        xAxis: {
            type: 'category',
            data: ['用户数', '商品数', '成交数']
        },
        yAxis: {
            type: 'value',
            minInterval: 1
        },
        series: [{
            name: '数量',
            type: 'bar',
            barWidth: '40%',
            itemStyle: {color: '#337ab7'},
            data: [${userCount}, ${goodsCount}, ${dealCount}]
        }]
    });
</script>

<%@ include file="admin_footer.jsp" %>
