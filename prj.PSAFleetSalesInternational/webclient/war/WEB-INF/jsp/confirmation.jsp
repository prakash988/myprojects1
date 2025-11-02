<%@ include file="/WEB-INF/jsp/include/pageHeader.jsp"%>

<!DOCTYPE html PUBLIC "-//W3C//DTD XHTML 1.0 Transitional//EN"
                      "http://www.w3.org/TR/xhtml1/DTD/xhtml1-transitional.dtd">

<%@ include file="/WEB-INF/jsp/include/settings.jsp"%>

<html>
<head>
<title>Fleet Sales</title>
<%@ include file="/WEB-INF/jsp/include/headContent.jsp"%>


<link rel="stylesheet" type="text/css"
	href="<core:url value='/static/src/product/psafs/theme/psafs-${mandant_context}-theme/resources/psafs-${mandant_context}-theme-all-debug.css'/>" />
<link rel="stylesheet" type="text/css"
	href="<core:url value='/static/run/product/ext/ux/resources/css/ux-all.css'/>" />

<link rel="stylesheet" type="text/css"
	href="<core:url value='/static/run/product/ext/scheduler/resources/css/sch-all.css'/>" />

</head>
<body>
	<div id="loading-mask"></div>
	<div id="loading" class="loading-app" style="width: 220px;">
		<div id="loading-indicator">
			<img id="brand-image"
				src="<core:url value='/static/src/product/psafs/theme/psafs-${mandant_context}-theme/resources/images/psafs/${mandant_context}/large_logo.jpg'/>"
				width="220" />
			<div id="loading-msg">
				<div id="loading-image">
					<img
						src="<core:url value='/static/src/product/psafs/theme/psafs-${mandant_context}-theme/resources/images/psafs/${mandant_context}/app_loader.gif'/>" />
				</div>
			</div>
		</div>
	</div>

	<%@ include file="/WEB-INF/jsp/include/jspgen/version.jsp"%>
	<%@ include file="/WEB-INF/jsp/include/externalResources.jsp"%>
	<%@ include file="/WEB-INF/jsp/include/internalResources.jsp"%>

	<!-- APP INIT -->

	<script type="text/javascript">
		<core:out escapeXml="false" value="PSAFS.confirmation.isDenial = ${isDenial};" />
		<core:out escapeXml="false" value="PSAFS.confirmation.isInvalid = ${isInvalid};" />
		Ext.onReady(PSAFS.confirmation.app.init, PSAFS.confirmation.app);
	</script>

</body>
</html>
