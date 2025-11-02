<%@ page language="java" contentType="text/html; charset=UTF-8"
		 pageEncoding="UTF-8" %>
<%@ include file="/WEB-INF/jsp/include/pageHeader.jsp" %>

<!DOCTYPE html>

<html>
<head>
	<%@ include file="/WEB-INF/jsp/include/headContent.jsp" %>

	<style type="text/css">
		#div-center {
			margin: 0px auto;
			width: 400px;
			border: 1px solid #666;
			text-align: center;
			background-color: #f6f6f6;
		}

		#msg-title {
			margin-top: 5px;
			font-weight: bold;
		}

		#msg-detail {
			text-align: left;
		}
	</style>
</head>
<body id="exception">
<div id="div-center">
	<img
			src='<core:url value="/static/run/production/classic/resources/images/warning-sign.gif"/>'
			alt='Warnung!'/>
	<div id="msg-title">
		Systemmeldung
		<core:if test="${responseLogNumber != null}">[${responseLogNumber}]</core:if>
	</div>
	<div id="msg-detail">
		<ul>
			<core:forEach items="${msg}" var="m">
				<li><span>${m}</span></li>
			</core:forEach>
		</ul>
	</div>
</div>
</body>
</html>