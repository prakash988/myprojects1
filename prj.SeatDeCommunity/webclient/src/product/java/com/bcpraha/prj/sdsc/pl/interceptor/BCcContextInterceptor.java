package com.bcpraha.prj.sdsc.pl.interceptor;

import java.util.Locale;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.handler.HandlerInterceptorAdapter;

import com.bcpraha.common.util.mdc.BCsMDC;
import com.bcpraha.prj.sdsc.bl.facade.session.BCiSessionFacade;

/**
 * <p>
 * Title: {@link BCcContextInterceptor}
 * </p>
 * <p>
 * Description: Interceptor for initializing PSAFS objects to thread local structure.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.zakutny
 * @version $Rev: 297 $
 * @date 21.1.2013 22:37:53
 */
public class BCcContextInterceptor extends HandlerInterceptorAdapter {

	@Autowired
	private BCiSessionFacade sessionFacade;

	public static final String USER_CONTEXT_PARAM_NAME = "userContext";
	public static final String LOCALE_PARAM_NAME = "locale";

	@Override
	public boolean preHandle(HttpServletRequest aRequest, HttpServletResponse aResponse, Object aHandler) throws Exception {

		String userContext = aRequest.getParameter(USER_CONTEXT_PARAM_NAME);

		sessionFacade.changeUserContext(userContext);

		return super.preHandle(aRequest, aResponse, aHandler);
	}

	@Override
	public void postHandle(HttpServletRequest aRequest, HttpServletResponse aResponse, Object aHandler, ModelAndView aModelAndView) {
		String userContext = sessionFacade.getUserContext();

		Locale locale = LocaleContextHolder.getLocale();
		aModelAndView.getModelMap().put(USER_CONTEXT_PARAM_NAME, userContext);
		aModelAndView.getModelMap().put(LOCALE_PARAM_NAME, locale);
	}

	@Override
	public void afterCompletion(HttpServletRequest aRequest, HttpServletResponse aResponse, Object aHandler, Exception aException)
			throws Exception {
		BCsMDC.clear(false);
		LocaleContextHolder.resetLocaleContext();
		super.afterCompletion(aRequest, aResponse, aHandler, aException);
	}

}
