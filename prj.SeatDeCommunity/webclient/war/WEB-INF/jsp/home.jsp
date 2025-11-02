<%@ page language="java" contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8" %>

<%@ include file="include/pageHeader.jsp" %>

<!DOCTYPE HTML>

<html>

<head>

    <%@ include file="include/headContent.jsp" %>

    <meta charset="UTF-8">
    <meta name="viewport"
          content="width=device-width, initial-scale=1, maximum-scale=1, user-scalable=no">

    <title>SEAT Community</title>

    <script type="text/javascript">
		var BC = BC || {};
		var EXT = EXT || {};
		BC.Locale = { language: '${locale.language}', country: '${locale.country}', variant: '${locale.variant}' };
		EXT.Locale = BC.Locale;
		BC.userContext = '${userContext}';
		BC.applicationModule = '${applicationModule}';
		BC.department = '${department}'
		BC.VersionInfo = ${versionInfo};
		<core:if test="${needsLogin}" >
		BC.needsLogin = ${needsLogin};
		</core:if>
		BC.minimalLayoutTypeCode = "${minimalLayoutTypeCode}";
    </script>

    <script type="text/javascript">
		var Ext = Ext || {};

		BC.buildType = '${buildType}';
		BC.buildProfile = '${buildProfile}';

		if (console) {
			console.log('Sencha beforeLoad - build  : ' + BC.buildType);
			console.log('Sencha beforeLoad - profile: ' + BC.buildProfile);
		}

		Ext.beforeLoad = function () {
			if (BC.buildType === "development") {
				Ext.manifest = 'static/src/' + BC.buildProfile;
			} else {
				Ext.manifest = 'static/run/' + BC.buildType + '/' + BC.buildProfile;
			}
		};
    </script>

    <core:choose>
        <core:when test="${useMergedResources}">
            <script id="microloader"
                    data-app="23d93938-9527-4836-ac24-0881157b6412"
                    type="text/javascript"
                    src="static/run/${buildType}/${buildProfile}/microloader.js"></script>
            <%-- core:choose>
                <core:when test="${useDebugSources}">
                    <script id="microloader"
                        data-app="23d93938-9527-4836-ac24-0881157b6412"
                        type="text/javascript"
                        src="static/run/testing/classic/microloader.js"></script>
                </core:when>
                <core:otherwise>
                    <script id="microloader"
                        data-app="23d93938-9527-4836-ac24-0881157b6412"
                        type="text/javascript"
                        src="static/run/production/classic/microloader.js"></script>
                </core:otherwise>
            </core:choose --%>
        </core:when>
        <core:otherwise>
            <script id="microloader"
                    data-app="23d93938-9527-4836-ac24-0881157b6412"
                    type="text/javascript" src="static/src/bootstrap.js"></script>
        </core:otherwise>
    </core:choose>

</head>
<body>
<div id="loading">
    <div>
        <div class="seat-logo"></div>
        <div class="loader"></div>
    </div>
</div>
</body>
</html>
