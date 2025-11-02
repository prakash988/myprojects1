<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="core" uri="http://java.sun.com/jsp/jstl/core"%>

<%@ include file="/WEB-INF/jsp/include/settings.jsp"%>

<html>
<head>
<%@ include file="/WEB-INF/jsp/include/headContent.jsp"%>

<link rel="stylesheet" type="text/css"
	href="<core:url value='/static/src/product/psafs/theme/psafs-common-theme/resources/psafs-common-theme-all.css'/>" />

</head>

<script type="text/javascript">
	<core:out escapeXml="false" value="var loginMsg = \"${loginMsg}\";" />
	<core:out escapeXml="false" value="var loginDefaultUserName = \"${loginDefaultUserName}\";" />
	<core:out escapeXml="false" value="var loginDefaultUserPswd = \"${loginDefaultUserPswd}\";" />
	<core:out escapeXml="false" value="var loginMandant = \"${loginMandant}\";" />
</script>

<body style="overflow: hidden;">

	<div id="loading-mask-mandants" class="loading-mask"></div>
	<div id="loading-mandants" class="loading">
		<div class="loading-indicator">
			<img class="brand-image" style="margin-left: 11px;"
				src="<core:url value='/static/src/product/psafs/theme/psafs-common-theme/resources/images/psafs/common/mandants_logo.png'/>"
				width="400" height="50" /> <br />
			<div class="loading-msg">
				<div class="loading-image">
					<img
						src="<core:url value='/static/src/product/psafs/theme/psafs-common-theme/resources/images/psafs/common/app_loader.gif'/>" />
				</div>
			</div>
		</div>
	</div>

	<%@ include file="/WEB-INF/jsp/include/externalResources.jsp"%>
	<script type="text/javascript"
		src="<core:url value='/static/src/product/psafs/js/i18n/psafs-lang-de.js'/>"></script>
	<script type="text/javascript"
		src="<core:url value='/static/src/product/psafs/js/i18n/psafs-lang-de_DE_P.js'/>"></script>
	<script type="text/javascript"
		src="<core:url value='/static/src/product/psafs/js/i18n/psafs-lang-de_DE_C.js'/>"></script>
	<script type="text/javascript"
		src="<core:url value='/static/src/product/psafs/js/common/util/LoginUtils.js'/>"></script>
	<core:choose>
		<core:when test="${useMergedResources}">
			<script type="text/javascript"
				src="<core:url value='/static/run/product/psafs/psafs-login.js'/>"></script>
		</core:when>
		<core:otherwise>
			<script type="text/javascript"
				src="<core:url value='/static/src/product/psafs/js/common/login/LoginUser.js'/>"></script>
		</core:otherwise>
	</core:choose>

	<core:choose>
		<core:when test="${customerPortal}">
			<script type="text/javascript">
				Ext.onReady(PSAFS.common.login.LoginUser.openCustomerAuthorizationDialog);
			</script>
		</core:when>
		<core:otherwise>
			<script type="text/javascript">
				Ext.onReady(PSAFS.common.login.LoginUser.openAuthorizationDialog);
			</script>
		</core:otherwise>
	</core:choose>

</body>
</html>