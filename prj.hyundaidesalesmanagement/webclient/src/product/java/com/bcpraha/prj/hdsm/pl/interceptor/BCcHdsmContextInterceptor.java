package com.bcpraha.prj.hdsm.pl.interceptor;

import java.util.Locale;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.handler.HandlerInterceptorAdapter;

import com.bcpraha.common.util.mdc.BCsMDC;
import com.bcpraha.prj.hdsm.bl.facade.session.BCiSessionFacade;

/**
 * <p>
 * Title: {@link BCcHdsmContextInterceptor}
 * </p>
 * <p>
 * Description: Interceptor for initializing HDSM objects to thread local structure.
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
public class BCcHdsmContextInterceptor extends HandlerInterceptorAdapter {

	@Autowired
	private BCiSessionFacade sessionFacade;

	public static final String BENUTZER_CONTEXT_PARAM_NAME = "benutzerContext";
	public static final String LOCALE_PARAM_NAME = "locale";

	@Override
	public boolean preHandle(HttpServletRequest aRequest, HttpServletResponse aResponse, Object aHandler) throws Exception {

		String benutzerContext = aRequest.getParameter(BENUTZER_CONTEXT_PARAM_NAME);

		sessionFacade.updateSession(benutzerContext);
		sessionFacade.updateBenutzerActivity();

		return super.preHandle(aRequest, aResponse, aHandler);
	}

	@Override
	public void postHandle(HttpServletRequest aRequest, HttpServletResponse aResponse, Object aHandler, ModelAndView aModelAndView) {

		Locale locale = LocaleContextHolder.getLocale();
		String variant = locale.getVariant();

		if (StringUtils.isNotEmpty(variant)) {
			aModelAndView.getModelMap().put(BENUTZER_CONTEXT_PARAM_NAME, variant);
		}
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
