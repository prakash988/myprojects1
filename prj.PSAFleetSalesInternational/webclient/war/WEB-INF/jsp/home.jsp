<%@ page language="java" contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8" %>

<%@ include file="/WEB-INF/jsp/include/pageHeader.jsp" %>

<!DOCTYPE HTML>

<html>

<head>

    <%@ include file="/WEB-INF/jsp/include/headContent.jsp" %>

    <meta charset="UTF-8">
    <meta name="viewport"
          content="width=device-width, initial-scale=1, maximum-scale=1, user-scalable=no">

    <title>Fleet Sales</title>
    <script async defer
            src="https://maps.googleapis.com/maps/api/js?key=AIzaSyCn5VTJRRz7j9eOreNEZwKFGzztCGtnuYc&language=${locale.language}&region=${locale.country}"
            type="text/javascript"></script>
    <script type="text/javascript">
		var BC = BC || {};
		var EXT = EXT || {};

		BC.Locale = { language: '${locale.language}', country: '${locale.country}', variant: '${userContext}' };
		EXT.Locale = BC.Locale;
		<core:if test="${formattingLocale != null}" >
		EXT.FormattingLocale = { language: '${formattingLocale.language}', country: '${formattingLocale.country}', variant: null };
		</core:if>

		var xer = 'fgy';

		BC.csrf = {
			csrf_token: '${_csrf.token}',
			csrf_param_name: '${_csrf.parameterName}'
		}


		<core:if test="${needsLogin}" >
		BC.needsLogin = ${needsLogin};
		</core:if>

		<core:if test="${customerPortal != null}">
		BC.customerPortal = '${customerPortal}';
		</core:if>

		<core:if test="${loginMandant != null}">
		BC.loginMandant = '${loginMandant}';
		</core:if>

		<core:if test="${loginDefaultUserName != null}" >
		BC.loginDefaultUserName = '${loginDefaultUserName}';
		</core:if>

		<core:if test="${loginDefaultUserPswd != null}" >
		BC.loginDefaultUserPswd = '${loginDefaultUserPswd}';
		</core:if>

		<core:if test="${isExternalData != null}" >
		BC.isExternalData = ${isExternalData};
		</core:if>

		BC.userContext = BC.Locale.variant;
		BC.VersionInfo = ${versionInfo};
		<core:if test="${userRoles != null}" >
		BC.roleData = ${userRoles};
		</core:if>
		<core:if test="${userInfo != null}" >
		BC.User = ${userInfo};
		if (BC.User) {
			BC.User.mandantContext = BC.Locale.variant;
		}
		</core:if>
		<core:if test="${startTabs != null}" >
		BC.startTabs = ${startTabs};
		</core:if>

		BC.buildType = '${buildType}';
		BC.buildProfile = '${buildProfile}';

		if (console) {
			console.log('Sencha beforeLoad - build  : ' + BC.buildType);
			console.log('Sencha beforeLoad - profile: ' + BC.buildProfile);
		}

		var Ext = Ext || {};

		Ext.beforeLoad = function () {
			if (BC.buildType === "development") {
				Ext.manifest = 'static/src/' + BC.buildProfile;
			} else {
				Ext.manifest = 'static/run/' + BC.buildType + '/' + BC.buildProfile;
			}
		};

		BC.User = BC.User || {};
    </script>

    <script type="text/javascript"
            src="system/readExternalizedLangFile.downmedia?bundle=EXT&buildType=${buildType}&buildProfile=${buildProfile}&localeTag=${localeTag}"></script>
    <script type="text/javascript"
            src="system/readExternalizedLangFile.downmedia?bundle=BC&buildType=${buildType}&buildProfile=${buildProfile}&localeTag=${localeTag}"></script>
    <script type="text/javascript"
            src="system/readExternalizedLangFile.downmedia?bundle=PSAFS&buildType=${buildType}&buildProfile=${buildProfile}&localeTag=${localeTag}"></script>


    <core:choose>
        <core:when test="${buildType == 'development'}">
            <script id="microloader"
                    data-app="3d845853-b302-48ec-a32a-420be1fc528b"
                    type="text/javascript" src="static/src/bootstrap.js">
            </script>
        </core:when>
        <core:otherwise>
            <script id="microloader"
                    data-app="3d845853-b302-48ec-a32a-420be1fc528b"
                    type="text/javascript"
                    src="static/run/${buildType}/${buildProfile}/microloader.js">
            </script>
        </core:otherwise>
    </core:choose>

</head>
<body>

<div id="loading">
    <div id="loading-indicator" style="position: absolute !important; top: 40%; left: 40%; margin: 0px !important;">
        <core:choose>
            <core:when test="${mandant_context == 'psa'}">
                <img src="<core:url value='/static/run/${buildType}/${buildProfile}/resources/images/${mandant_context}_large_logo.svg'/>"/>
            </core:when>
            <core:when test="${mandant_context == 'peugeot'}">
                <img src="<core:url value='/static/run/${buildType}/${buildProfile}/resources/images/${mandant_context}_large_logo.svg'/>"/>
            </core:when>
            <core:otherwise>
                <img src="<core:url value='/static/run/${buildType}/${buildProfile}/resources/images/${mandant_context}_large_logo.jpg'/>"/>
            </core:otherwise>
        </core:choose>


        <div>
            <div>
                <img src="<core:url value='/static/run/${buildType}/${buildProfile}/resources/images/app_loader.gif'/>"/>
            </div>
        </div>
    </div>
</div>
</body>
</html>