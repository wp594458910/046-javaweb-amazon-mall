<%@ page language="java" import="java.util.*" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>


<div class="hot_sale">
	<h2>热卖推荐</h2>
	<ul>
		<c:if test="${products.size()>5}">
			<c:forEach items="${products}" var="p" begin="0" end="5">
				<li>
					<dl>
						<dt>
							<a href="${pageContext.request.contextPath}/main.do?pId=${p[0]}&&packageName=Product&&methodName=viewP" target="_self">
								<img src="${p[7]}" />
							</a>
						</dt>
						<dd class="p_name">
							<a href="${pageContext.request.contextPath}/main.do?pId=${p[0]}&&packageName=Product&&methodName=viewP" target="_self">${p[1]}</a>
						</dd>
						<dd class="price">￥${p[3]}</dd>
					</dl>
				</li>
			</c:forEach>
		</c:if>
		<c:if test="${products.size()<6}">
			<c:forEach items="${products}" var="p">
				<li>
					<dl>
						<dt>
							<a href="${pageContext.request.contextPath}/main.do?pId=${p[0]}&&packageName=Product&&methodName=viewP" target="_self">
								<img src="${p[7]}" />
							</a>
						</dt>
						<dd class="p_name">
							<a href="${pageContext.request.contextPath}/main.do?pId=${p[0]}&&packageName=Product&&methodName=viewP" target="_self">${p[1]}</a>
						</dd>
						<dd class="price">￥${p[3]}</dd>
					</dl>
				</li>
			</c:forEach>
		</c:if>
	</ul>
</div>
