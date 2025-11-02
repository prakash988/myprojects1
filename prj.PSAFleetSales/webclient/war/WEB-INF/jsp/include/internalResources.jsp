<%@ include file="/WEB-INF/jsp/include/pageHeader.jsp"%>

<!-- CONSTANTS -->

<script type="text/javascript">
Ext.ns('BC.Global');
BC.Global.imgRootPath = "${pageContext.request.contextPath}/static/src/product/psafs/theme/psafs-${mandant_context}-theme/resources/images/";
BC.Global.docRootPath = "${pageContext.request.contextPath}/static/run/product/{scope}resources/doc/";
BC.Global.pdfRootPath = "${pageContext.request.contextPath}/static/src/product/psasfs/data/pdf/";
BC.Global.extUxImgRootPath = "${pageContext.request.contextPath}/static/src/product/psafs/theme/psafs-${mandant_context}-theme/resources/images/";
</script>

<script type="text/javascript">
	<core:out escapeXml="false" value="BC.isDevelopMode = ${isDevelopMode};" />
</script>

<!-- USER DATA -->

<script type="text/javascript">
	<core:out escapeXml="false" value="BC.User = ${userInfo};" />
	<core:out escapeXml="false" value="BC.startTabs = \"${startTabs}\";" />
	<core:out escapeXml="false" value="BC.tabsInitParams = \"${tabsInitParams}\";" />
	<core:out escapeXml="false" value="BC.versionInfo = ${versionInfo};" />
	<core:out escapeXml="false" value="BC.userContext = \"${userContext}\";" />
	<core:out escapeXml="false" value="BC.isExternalData = \"${isExternalData}\";" />
	
	BC.Locale = {};
	<core:out escapeXml="false" value="BC.Locale.language = \"${locale.language}\";" />
	<core:out escapeXml="false" value="BC.Locale.country = \"${locale.country}\";" />
	
</script>

<!-- SOURCE CODE MODE -->

<core:choose>
	<core:when test="${useMergedResources}">
		<script type="text/javascript"
			src="<core:url value='/static/run/product/bcpsafs-all${debugSuffix}.js'/>"></script>
	</core:when>
	<core:otherwise>
		<%@ include
			file="/WEB-INF/jsp/include/jspgen/internalGenResources.jsp"%>
	</core:otherwise>
</core:choose>
