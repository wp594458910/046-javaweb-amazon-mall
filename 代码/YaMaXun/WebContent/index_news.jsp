<%@ page language="java" import="java.util.*" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<style type="text/css">
.news-list ul li {
	
}
</style>
<div class="newsList">
	<h2>新闻动态</h2>
	<ul>
		<c:forEach items="${news}" var="n" end="10">
			<li>
				<a href="${pageContext.request.contextPath}/main.do?nid=${n[0]}&&packageName=News&&methodName=readNews">
					${n[1]}&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
				</a>
			</li>
		</c:forEach>
	</ul>
</div>
