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

    <title>${mandant} Budgetplaner 2.0</title>

    <script type="text/javascript">
		var BC = BC || {};
		var EXT = EXT || {};

		BC.Locale = { language: '${locale.language}', country: '${locale.country}', variant: '${userContext}' };
		EXT.Locale = BC.Locale;
		<core:if test="${formattingLocale != null}" >
		EXT.FormattingLocale = { language: '${formattingLocale.language}', country: '${formattingLocale.country}', variant: null };
		</core:if>
		BC.userContext = BC.Locale.variant;
		BC.isDevelopMode = ${isDevelopMode};
		BC.VersionInfo = ${versionInfo};

		BC.csrf = {
			csrf_token: '${_csrf.token}',
			csrf_param_name: '${_csrf.parameterName}'
		}

		<core:if test="${needsLogin}" >
		BC.needsLogin = ${needsLogin};
		</core:if>

		<core:if test="${logRequests}" >
		BC.logRequests = ${logRequests};
		</core:if>

		<core:if test="${startTabs != null}" >
		BC.startTabs = ${startTabs};
		</core:if>

        BC.mandant =  "${mandant}"

		<core:if test="${theme != null}" >
		BC.theme = "${theme}";
		</core:if>



		BC.buildType = '${buildType}';
		BC.buildProfile = '${buildProfile}';

		if (console) {
			console.log('Sencha beforeLoad - build  : ' + BC.buildType);
			console.log('Sencha beforeLoad - theme  : ' + BC.theme);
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
            src="system/readExternalizedLangFile.downmedia?bundle=SDBP&buildType=${buildType}&buildProfile=${buildProfile}&localeTag=${localeTag}"></script>


    <core:choose>
        <core:when test="${buildType == 'development'}">
            <script id="microloader"
                    data-app="23d93938-9527-4836-ac24-0881157b6412"
                    type="text/javascript" src="static/src/bootstrap.js">
            </script>
        </core:when>
        <core:otherwise>
            <script id="microloader"
                    data-app="23d93938-9527-4836-ac24-0881157b6412"
                    type="text/javascript"
                    src="static/run/${buildType}/${buildProfile}/microloader.js">
            </script>
        </core:otherwise>
    </core:choose>

    <%-- core:choose>
        <core:when test="${useMergedResources}">
            <core:choose>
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
            </core:choose>
        </core:when>
        <core:otherwise>
            <script id="microloader"
                    data-app="23d93938-9527-4836-ac24-0881157b6412"
                    type="text/javascript" src="static/src/bootstrap.js"></script>
        </core:otherwise>
    </core:choose --%>
</head>
<body>
<div id="loading">
    <div>
        <div class="app-loading-logo"></div>
        <div class="app-loader"></div>
    </div>
</div>
</body>
</html>
