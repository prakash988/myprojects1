package com.bcpraha.prj.psafs.pl.interceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.handler.HandlerInterceptorAdapter;

import com.bcpraha.common.util.mdc.BCsMDC;
import com.bcpraha.prj.psafs.bl.common.context.BCsLocaleContextHolder;
import com.bcpraha.prj.psafs.bl.facade.session.BCiSessionFacade;

/**
 * <p>
 * Title: {@link BCcPsafsContextInterceptor}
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
public class BCcPsafsContextInterceptor extends HandlerInterceptorAdapter {

	@Autowired
	private BCiSessionFacade sessionFacade;

	public static final String MANDANT_CONTEXT_PARAM_NAME = "mandantContext";
	public static final String USER_CONTEXT_PARAM_NAME = "userContext";
	public static final String LOCALE_PARAM_NAME = "locale";
	public static final String APP_LOCALE_PARAM_NAME = "appLocale";

	@Override
	public boolean preHandle(HttpServletRequest aRequest, HttpServletResponse aResponse, Object aHandler) throws Exception {

//		String userContext = aRequest.getParameter(MANDANT_CONTEXT_PARAM_NAME);
//		if (userContext == null) {
//			userContext = aRequest.getParameter(USER_CONTEXT_PARAM_NAME);
//		}

		/* HPTASK simon.kohout 14.10.2020 23:29 we have to unify the PL/BL user contexts.. */
		sessionFacade.changeUserContext(null);

		return super.preHandle(aRequest, aResponse, aHandler);
	}

	@Override
	public void postHandle(HttpServletRequest aRequest, HttpServletResponse aResponse, Object aHandler, ModelAndView aModelAndView) {

//		Locale locale = BCsLocaleContextHolder.getLocale();
//		String variant = locale.getVariant();
//		aModelAndView.getModelMap().put(MANDANT_CONTEXT_PARAM_NAME, BCnMandant.PEUGEOT.getItemCode());
//		aModelAndView.getModelMap().put(USER_CONTEXT_PARAM_NAME, BCnMandant.PEUGEOT.getItemCode());
//
//		if (StringUtils.isNotEmpty(variant)) {
//			/* HPTASK simon.kohout 24.08.2020 17:00 variant is no longer used as user context - it should be marketId... */
//			aModelAndView.getModelMap().put(MANDANT_CONTEXT_PARAM_NAME, variant);
//			aModelAndView.getModelMap().put(USER_CONTEXT_PARAM_NAME, variant);
//		}
	}

	@Override
	public void afterCompletion(HttpServletRequest aRequest, HttpServletResponse aResponse, Object aHandler, Exception aException)
			throws Exception {
		BCsMDC.clear(false);
		BCsLocaleContextHolder.resetLocaleContext();
		super.afterCompletion(aRequest, aResponse, aHandler, aException);
	}

}
