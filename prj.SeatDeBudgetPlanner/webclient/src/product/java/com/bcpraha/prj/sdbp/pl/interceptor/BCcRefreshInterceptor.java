package com.bcpraha.prj.sdbp.pl.interceptor;

import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.handler.HandlerInterceptorAdapter;

import com.bcpraha.prj.sdbp.bl.common.BCsCommonConsts;
import com.bcpraha.prj.sdbp.pl.session.BCiClientSession;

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
 * @date 21.03.2022 10:48
 */
public class BCcRefreshInterceptor extends HandlerInterceptorAdapter {

	@Autowired
	private BCiClientSession clientSession;

	@Override
	public void postHandle(
			HttpServletRequest aRequest, HttpServletResponse aResponse, Object aHandler, ModelAndView aModelAndView) throws Exception {

		Map<String, Object> flashMapAttributes = clientSession.getFlashMapAttributes();
		boolean isRefreshNeeded = false;
		if (flashMapAttributes != null) {
			isRefreshNeeded = (boolean) flashMapAttributes.get(BCsCommonConsts.IS_REFRESH_NEEDED_PARAM_NAME);
		}
		if (isRefreshNeeded) {
			aModelAndView.addObject(BCsCommonConsts.IS_REFRESH_NEEDED_PARAM_NAME, true);
		}
		clientSession.removeAttributeFromFlashMap(BCsCommonConsts.IS_REFRESH_NEEDED_PARAM_NAME);

		super.postHandle(aRequest, aResponse, aHandler, aModelAndView);
	}
}
