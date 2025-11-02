package com.bcpraha.prj.psafs.pl.interceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.handler.HandlerInterceptorAdapter;

import com.bcpraha.prj.psafs.bl.common.BCsCommonConsts;
import com.bcpraha.common.spring.web.session.BCiClientSession;

/**
 * <p>
 * Title: {@link BCcRefreshInterceptor}
 * </p>
 * <p>
 * Description: Refresh interceptor
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 23.09.2020 10:48
 */
public class BCcRefreshInterceptor extends HandlerInterceptorAdapter {

	@Autowired
	private BCiClientSession clientSession;

	@Override
	public void postHandle(
			HttpServletRequest aRequest, HttpServletResponse aResponse, Object aHandler, ModelAndView aModelAndView) throws Exception {

		Boolean isRefreshNeeded = (Boolean) this.clientSession.removeAttributeFromFlashMap(BCsCommonConsts.IS_REFRESH_NEEDED_PARAM_NAME);
		if (isRefreshNeeded != null && isRefreshNeeded) {
			aModelAndView.addObject(BCsCommonConsts.IS_REFRESH_NEEDED_PARAM_NAME, true);
		}

		super.postHandle(aRequest, aResponse, aHandler, aModelAndView);
	}
}
