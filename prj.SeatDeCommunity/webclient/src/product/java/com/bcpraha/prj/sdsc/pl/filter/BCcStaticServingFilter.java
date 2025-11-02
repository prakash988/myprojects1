package com.bcpraha.prj.sdsc.pl.filter;

import java.io.IOException;

import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * <p>
 * Title: {@link BCcStaticServingFilter}
 * </p>
 * <p>
 * Description: The static serving filter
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
		int semicolonIdx = path.lastIndexOf(";");

		if (semicolonIdx > 0) {
			suffix = path.substring(semicolonIdx);
			path = path.substring(0, semicolonIdx);
		}

		/* temp redirect - old competition url */
		if (path.startsWith("/salesman/home.view")) {
			path = "/";
		}

		if (path.startsWith("/static")) {
			// Goes to default servlet.
			aChain.doFilter(aRequest, aResponse);
		}
		else if (path.endsWith(".json") || path.endsWith(".downmedia") || path.endsWith(".upmedia") || path.matches("^\\/(?:[a-z]+\\/)?$")) {
			// Suffix of the request URI checked against white-list - prepend proper prefix and forward
			aRequest.getRequestDispatcher("/api" + path + suffix).forward(aRequest, aResponse);
		}
		else {
			((HttpServletResponse) aResponse).sendError(404);
		}
	}

	@Override
	public void init(FilterConfig aArg0) {
	}

}
