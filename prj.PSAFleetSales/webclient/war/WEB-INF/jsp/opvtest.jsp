<%@ include file="/WEB-INF/jsp/include/pageHeader.jsp"%>

<!DOCTYPE html PUBLIC "-//W3C//DTD XHTML 1.0 Transitional//EN"
                      "http://www.w3.org/TR/xhtml1/DTD/xhtml1-transitional.dtd">

<%@ include file="/WEB-INF/jsp/include/settings.jsp"%>

<html>
<head>
<title>Fleet Sales</title>
<%@ include file="/WEB-INF/jsp/include/headContent.jsp"%>


<link rel="stylesheet" type="text/css"
	href="<core:url value='/static/src/product/psafs/theme/psafs-common-theme/resources/psafs-common-theme-all-debug.css'/>" />
<link rel="stylesheet" type="text/css"
	href="<core:url value='/static/run/product/ext/ux/resources/css/ux-all.css'/>" />

<link rel="stylesheet" type="text/css"
	href="<core:url value='/static/run/product/ext/scheduler/resources/css/sch-all.css'/>" />
</head>
<body>
	<%@ include file="/WEB-INF/jsp/include/jspgen/version.jsp"%>
	<%@ include file="/WEB-INF/jsp/include/externalResources.jsp"%>
	<%@ include file="/WEB-INF/jsp/include/internalResources.jsp"%>
	
	<script type="text/javascript" src="<core:url value='/static/src/product/psafs/js/opv/OpvTest.js'/>"></script>
	
	<!-- APP INIT -->
	
	<div id="opvtestPeugeotFormId" > </div>
<div id="opvtestCitroenFormId" > </div> 

<script type="text/javascript">

	Ext.onReady(function(){
		PSAFS.opv.OpvTest.createTestForm();
	});
</script>

</body>
</html>
