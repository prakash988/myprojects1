<%@ include file="/WEB-INF/jsp/include/pageHeader.jsp"%>

<!DOCTYPE html PUBLIC "-//W3C//DTD XHTML 1.0 Transitional//EN"
                      "http://www.w3.org/TR/xhtml1/DTD/xhtml1-transitional.dtd">

<%@ include file="/WEB-INF/jsp/include/settings.jsp"%>

<html>
	<head>
		<%@ include file="/WEB-INF/jsp/include/headContent.jsp"%>
		
		<style type="text/css">
		    #div-center {
		    	margin: 0px auto;
		    	width: 400px;
		    	border: 1px solid #666;
		    	text-align: center;
		    	background-color: #f6f6f6;
		    }
		    #msg-title {
		    	margin-top: 5px;
		    	font-weight: bold;
		    }
		    #msg-detail {
		    	text-align: left;
		    }
	    </style>
	</head>
	<body id="exception">
		<div id="div-center">
			<img src='<core:url value="/static/src/product/psafs/theme/psafs-common-theme/resources/images/warning-sign.gif"/>' alt='Warnung!' />
			<div id="msg-title">Systemmeldung [<span>${responseLogNumber}</span>]</div>
			<div id="msg-detail">
				<ul>
					<core:forEach items="${msg}" var="m">
						<li><span>${m}</span></li>
					</core:forEach>
				</ul>
			</div>
    	</div>
   	</body>
</html>