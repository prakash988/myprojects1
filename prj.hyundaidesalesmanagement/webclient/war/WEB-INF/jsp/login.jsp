<%--
  User: juraj.mosko
  Date: 21.03.2019
  Time: 10:32
--%>
<%@ include file="/WEB-INF/jsp/include/pageHeader.jsp"%>

<!DOCTYPE html PUBLIC "-//W3C//DTD XHTML 1.0 Transitional//EN"
"http://www.w3.org/TR/xhtml1/DTD/xhtml1-transitional.dtd">

<html>
<head>
	<%@ include file="/WEB-INF/jsp/include/headContent.jsp"%>

	<style type="text/css">
		#div-center {
			margin: 0 auto;
			width: 400px;
			border: 1px solid #666;
			text-align: center;
			background-color: #f6f6f6;
		}

		.login-div {
			margin: 5px;
			font-weight: bold;
		}
	</style>
	<script type="text/javascript">
		function doLogin() {
			window.location = "home.view?MERGE=${useMergedResources}&DEBUG=${useDebugSources}&UserId=" + document.getElementById('sessionCombo').value;
		}
	</script>
</head>
<body id="exception">
<div id="div-center">
	<img
			src='<core:url value="/static/run/production/classic/resources/images/login-sign.png"/>'
			alt='Anmeldung' />
	<div class="login-div">
		<select id="sessionCombo">
			<core:forEach items="${sessionIds}" var="sessionId">
				<option value="<core:out value="${sessionId.id}" />">
					<core:out value="${sessionId.text}" /> - <core:out value="${sessionId.id}" />
				</option>
			</core:forEach>
		</select>
	</div>
	<div class="login-div">
		<button type="button" title="Melden Sie sich an" onclick="doLogin()">Anmelden</button>
	</div>
</div>
</body>
</html>