<%@ page language="java" import="java.util.*" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE>
<html xmlns="http://www.w3.org/1999/xhtml">
<head>
<meta http-equiv="Content-Type" content="text/html; charset=utf-8" />
<title>亚马逊- 购物车</title>
<link href="${pageContext.request.contextPath}/css/index.css" rel="stylesheet" type="text/css" />
<link href="${pageContext.request.contextPath}/css/adv.css" rel="stylesheet" type="text/css" />
<link href="${pageContext.request.contextPath}/css/style.css" rel="stylesheet" type="text/css" />
<script src="${pageContext.request.contextPath}/scripts/jquery-2.1.0.js" type="text/javascript"></script>
<script src="${pageContext.request.contextPath}/scripts/adv.js" type="text/javascript"></script>
<script type="text/javascript" src="${pageContext.request.contextPath}/scripts/function.js"></script>
<script type="text/javascript" src="${pageContext.request.contextPath}/scripts/index.js"></script>
<script type="text/javascript" src="scripts/shopping.js"></script>
</head>
<body>
<%@ include file="index_top.jsp"  %>

<div id="position" class="wrap">
	您现在的位置：<a href="${pageContext.request.contextPath}/main.do?packageName=Product&&methodName=getAllCategory">亚马逊</a> &gt; 购物车
</div>
<div class="wrap">
	<div id="shopping">
		<form action="" method="post">
			<table>
				<tr>
					<th>商品名称</th>
					<th>商品价格</th>
					<th>购买数量</th>
					<th>操作</th>
				</tr>
				<!-- 根据用户购物车生成列表 -->
				<c:forEach items="${carts}" var="shopping">
					<tr id="product_id_1">
						<td class="thumb">
							<img style="width: 100px; height: 100px;" src="${shopping[6]}" />
							<a href="${pageContext.request.contextPath}/main.do?pId=${shopping[1]}&&packageName=Product&&methodName=viewP">
								${shopping[4]}
							</a>
						</td>
						<td class="price" id="price_id_1">
							￥<span id="span_1">${shopping[5]}</span>
							<input type="hidden" id="subPrice" value="${shopping[5]*shopping[2]}" name="sumPrice"/>
							<input type="hidden"  value="${shopping[1]}" name="pId"/>
							<input type="hidden"  value="${shopping[7]}" name="hpStock" id="hpStock${shopping[1]}"/>
							
						</td>
						<td class="number">
							<%-- <input type="button" id="minus"value=" - " width="3px" onclick=" reduce(${shopping[0]})" name="minusButton"> --%>
							<input id="${shopping[0]}" type="text" name="number" value="${shopping[2]}" maxlength="5" size="1"  style="text-align:center; vertical-align:middle" onblur="checkStock(${shopping[0]})"/>
							<%-- <input type="button" id="add" value=" + " width="2px" onclick=" increase(${shopping[0]})" name="addButton"> --%>		
						</td>
						<td class="delete"><a href="${pageContext.request.contextPath}/main.do?cId=${shopping[0]}&&packageName=Product&&methodName=deleteCard">删除</a></td>
					</tr>
				</c:forEach>
			</table>
			<div class="button"><input type="button" value="" onclick="javascript:alert('此功能正在开发中...')"/></div>
		</form>
	</div>
</div>
<div id="footer">
	Copyright &copy; 2016  All Rights Reserved.
</div>
</body>
</html>

