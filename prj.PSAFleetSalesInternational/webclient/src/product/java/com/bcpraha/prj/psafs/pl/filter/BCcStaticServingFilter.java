package com.bcpraha.prj.psafs.pl.filter;

import java.io.IOException;

import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.lang3.StringUtils;

import com.bcpraha.prj.psafs.bl.common.BCsCommonConsts;

/**
 * <p>
 * Title: {@link BCcStaticServingFilter}
 * </p>
 * <p>
 * Description: TODO add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2015 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jan.milota
 * @version $Rev$
 * @date Jul 2, 2015 10:27:56 AM
 */
public class BCcStaticServingFilter implements Filter {

	@Override
	public void destroy() {
	}

	@Override
	public void doFilter(ServletRequest aRequest, ServletResponse aResponse, FilterChain aChain) throws IOException, ServletException {

		HttpServletRequest req = (HttpServletRequest) aRequest;
		String path = req.getRequestURI().substring(req.getContextPath().length());
		String suffix = "";
		int semicoilonIdx = path.lastIndexOf(";");

		if (semicoilonIdx > 0) {
			suffix = path.substring(semicoilonIdx);
			path = path.substring(0, semicoilonIdx);
		}

		if (StringUtils.equals(path, "/")) {
			aRequest.getRequestDispatcher("/pages/home.view" + suffix).forward(aRequest, aResponse);
		}
		else if (path.equals("/c1st")) {
			aRequest.getRequestDispatcher("/pages/c1st.view" + suffix).forward(aRequest, aResponse);
		}
		else if (path.equals("/mobile")) {
			aRequest.getRequestDispatcher("/pages/" + BCsCommonConsts.MOBILE_HOME_VIEW_REQUEST_MAPPING + ".view" + suffix)
					.forward(aRequest, aResponse);
		}
		else if (path.startsWith("/static") || path.equals("/isalive.html")) {
			// Goes to default servlet.
			aChain.doFilter(aRequest, aResponse);
		}
		else if (path.endsWith(".json") || path.endsWith(".view") || path.endsWith(".downmedia")
				|| path.endsWith(".upmedia")) {
			// Suffix of the request URI checked against white-list - prepend proper prefix and forward
			aRequest.getRequestDispatcher("/pages" + path + suffix).forward(aRequest, aResponse);
		}
		else {
			((HttpServletResponse) aResponse).sendError(404);
		}
	}

	@Override
	public void init(FilterConfig aArg0) {
	}

}
