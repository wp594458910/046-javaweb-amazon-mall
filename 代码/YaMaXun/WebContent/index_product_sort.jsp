<%@ page language="java" import="java.util.*" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<div class="p_category">
	<h2>商品分类</h2>
	<c:forEach items="${categoryInfo}" var="c">
		<dl>
			<dt>
				<a href="javascript:void(0)">${c[1]}</a>
			</dt>
			<dd>
				<c:forEach items="${categoryInfo2}" var="c2">
					<c:if test="${c[0]==c2[2]}">
						<a href="${pageContext.request.contextPath}/main.do?packageName=Product&&methodName=getAllCategory&&cateId=${c2[0]}">
							<c:choose>
								<c:when test="${cateId==c2[0]}">
									<span style="color: #e58567">${c2[1]}</span>
								</c:when>
								<c:otherwise>
									<span>${c2[1]}</span>
								</c:otherwise>
							</c:choose>
						</a> 
					</c:if>
				</c:forEach>
			</dd>
		</dl>
	</c:forEach>


</div>

