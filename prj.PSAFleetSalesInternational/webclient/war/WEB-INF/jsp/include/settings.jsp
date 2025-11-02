<%@ include file="/WEB-INF/jsp/include/pageHeader.jsp"%>

<core:choose>
	<core:when test="${useDebugSources}">
		<core:set var="debugSuffix" value="-debug" />
	</core:when>
	<core:otherwise>
		<core:set var="debugSuffix" value="" />
	</core:otherwise>
</core:choose>

<core:choose>
	<core:when test="${useMergedResources}">
		<core:set var="src" value="run" />
	</core:when>
	<core:otherwise>
		<core:set var="src" value="src" />
	</core:otherwise>
</core:choose>