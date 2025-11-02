<%@ page language="java" contentType="text/html; charset=UTF-8"
		 pageEncoding="UTF-8" %>

<%@ include file="/WEB-INF/jsp/include/pageHeader.jsp" %>

<!DOCTYPE HTML>

<html>

<head>
	<!-- This block will be refactored into an include jsp file -->
	<meta http-equiv="Content-type" content="text/html;charset=utf-8"/>
	<meta http-equiv="X-UA-Compatible" content="IE=edge">

	<meta charset="UTF-8">
	<meta name="viewport"
		  content="width=device-width, initial-scale=1, maximum-scale=1, user-scalable=no">

	<title>Hyundai DE Sales Management </title>
	<script type="text/javascript">
		var BC = {};

		BC.Locale = { language: '${locale.language}', country: '${locale.country}', variant: '${benutzerContext}' };

		<core:if test="${customerPortal != null}">
		BC.customerPortal = '${customerPortal}';
		</core:if>

		<core:if test="${loginDefaultUserName != null}" >
		BC.loginDefaultUserName = '${loginDefaultUserName}';
		</core:if>

		<core:if test="${loginDefaultUserPswd != null}" >
		BC.loginDefaultUserPswd = '${loginDefaultUserPswd}';
		</core:if>

		BC.benutzerContext = BC.Locale.variant;
		BC.isTestEnvironment = ${isTestEnvironment};
		BC.VersionInfo = ${versionInfo};
		<core:if test="${benutzerHasMultipleRollen}" >
		BC.benutzerHasMultipleRollen = ${benutzerHasMultipleRollen};
		</core:if>
		<core:if test="${userRoles != null}" >
		BC.roleData = ${userRoles};
		</core:if>
		<core:if test="${benutzerInfo != null}" >
		BC.Benutzer = ${benutzerInfo};
		</core:if>

		BC.Benutzer = BC.Benutzer || {};
	</script>


	<%
		/** Sencha build profile*/

		String buildProfile = "classic";  // The name of Sencha build profile
		String buildType = "development"; // The buildType ["development", "testing", "production"]

		if ("true".equals(request.getAttribute("useMergedResources"))) {
			if ("true".equals(request.getAttribute("useDebugSources"))) {
				buildType = "testing";
			}
			else {
				buildType = "production";
			}
		}

		request.setAttribute("buildType", buildType);
		request.setAttribute("buildProfile", buildProfile);
	%>

	<core:choose>
		<core:when test="${useMergedResources}">
			<script id="microloader"
					data-app="3d250b25-90e4-4f9f-9a22-12fcef5411ce"
					type="text/javascript"
					src="static/run/<%= buildType%>/<%= buildProfile%>/microloader.js"></script>

		</core:when>
		<core:otherwise>
			<!-- The line below must be kept intact for Sencha Cmd to build the application -->
			<script id="microloader"
					data-app="3d250b25-90e4-4f9f-9a22-12fcef5411ce"
					type="text/javascript" src="static/src/bootstrap.js">
			</script>
		</core:otherwise>
	</core:choose>

	<link rel="shortcut icon" href="<core:url value='/static/run/${buildType}/${buildProfile}/resources/images/favicon.ico'/>"/>
</head>
<body>
<div id="loading">
	<div id="loading-indicator" style="position: absolute !important; top: 40%; left: 40%; margin: 0px !important;">
		<img src="<core:url value='/static/run/${buildType}/${buildProfile}/resources/images/component/main/Hyundai_Logo_Vertical_FullColour_CMYK.png'/>"/>
		<div>
			<div style="padding-left: 13%;padding-top: 20px;">
				<img src="<core:url value='/static/run/${buildType}/${buildProfile}/resources/images/app_loader.gif'/>"/>
			</div>
		</div>
	</div>
</div>
</body>
</html>