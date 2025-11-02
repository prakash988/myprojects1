<%@ page language="java" contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8" %>

<%@ include file="/WEB-INF/jsp/include/pageHeader.jsp" %>

<!DOCTYPE HTML>

<html>

<head>
    <!-- This block will be refactored into an include jsp file -->
    <meta http-equiv="Content-type" content="text/html;charset=utf-8"/>
    <meta http-equiv="Cache-Control" content="no-cache"/>
    <meta http-equiv="Cache-Control" content="no-store"/>
    <meta http-equiv="Pragma" content="no-cache"/>
    <meta http-equiv="Expires" content="0"/>
    <meta http-equiv="X-UA-Compatible" content="IE=edge">

    <meta charset="UTF-8">
    <meta name="viewport"
          content="width=device-width, initial-scale=1, maximum-scale=1, user-scalable=no">

    <title>Fleet Sales</title>
    <script async defer src="https://maps.googleapis.com/maps/api/js?key=AIzaSyCn5VTJRRz7j9eOreNEZwKFGzztCGtnuYc&language=${locale.language}&region=${locale.country}" type="text/javascript"></script>
    <script type="text/javascript">
		var BC = BC || {};

		BC.Locale = { language: '${locale.language}', country: '${locale.country}', variant: '${userContext}' };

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

		BC.User = BC.User || {};
    </script>


    <%
        /** Sencha build profile*/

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
    %>

    <%--
    <script type="text/javascript">
		var Ext = Ext || {};

		BC.buildType = '<%= buildType%>';
		BC.buildProfile = '<%= buildProfile%>';

		if (console) {
			console.log('Sencha beforeLoad - build  : ' + BC.buildType);
			console.log('Sencha beforeLoad - profile: ' + BC.buildProfile);
		}

		Ext.beforeLoad = function () {
			if (BC.buildType === "development") {
				Ext.manifest = 'static/src/extJs6/' + BC.buildProfile;
			} else {
				Ext.manifest = 'static/run/' + BC.buildType + '/' + BC.buildProfile;
			}
		};
    </script>
    --%>


    <%@ include file="/WEB-INF/jsp/include/jspgen/version.jsp" %>

    <core:choose>
        <core:when test="${useMergedResources}">
            <script id="microloader"
                    data-app="3d250b25-90e4-4f9f-9a22-12fcef5411ce"
                    type="text/javascript"
                    src="static/run/<%= buildType%>/${buildProfile}/microloader.js"></script>

        </core:when>
        <core:otherwise>
            <!-- The line below must be kept intact for Sencha Cmd to build the application -->
            <script id="microloader"
                    data-app="3d250b25-90e4-4f9f-9a22-12fcef5411ce"
                    type="text/javascript" src="static/src/bootstrap.js">
            </script>
        </core:otherwise>
    </core:choose>

</head>
<body>
<div id="loading">
    <core:if test="${mandant_context != null}">
        <div id="loading-indicator" style="position: absolute !important; top: 40%; left: 40%; margin: 0px !important;">
            <img src="<core:url value='/static/run/${buildType}/${buildProfile}/resources/images/${mandant_context}_large_logo.jpg'/>"/>
            <div>
                <div>
                    <img src="<core:url value='/static/run/${buildType}/${buildProfile}/resources/images/app_loader.gif'/>"/>
                </div>
            </div>
        </div>
    </core:if>

    <core:if test="${mandant_context == null}">
        <div id="loading-indicator" style="position: absolute !important; top: -40%; left: 40%; margin: 0px !important;">
            <img src="<core:url value='/static/run/${buildType}/${buildProfile}/resources/images/mandants_logo.png'/>"
            />
            <div>
                <div>
                    <img src="<core:url value='/static/run/${buildType}/${buildProfile}/resources/images/app_loader.gif'/>"/>
                </div>
            </div>
        </div>
    </core:if>
</div>
</body>
</html>