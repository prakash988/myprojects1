package com.bcpraha.prj.sdbp.pl.interceptor;

import java.time.Duration;
import java.time.Instant;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.handler.HandlerInterceptorAdapter;

import com.bcpraha.prj.sdbp.bl.common.BCsCommonConsts;
import com.bcpraha.prj.sdbp.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdbp.pl.session.BCiClientSession;

/**
 * <p>
 * Title: {@link BCcSessionExpirationInterceptor}
 * </p>
 * <p>
 * Description: Session expiration interceptor
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 19.11.2018 13:07
 */
public class BCcSessionExpirationInterceptor extends HandlerInterceptorAdapter {

	private static final int TIMEOUT_OFFSET = 20;

	private static final String TIMESTAMP_PARAM_NAME = "timeoutTimestamp";
	private static final String TIMEOUT_INTERVAL_PARAM_NAME = "timeoutInterval";

	@Autowired
	private BCiClientSession clientSession;

	@Override
	public void postHandle(HttpServletRequest aRequest, HttpServletResponse aResponse, Object aHandler, ModelAndView aModelAndView) {

		Long duration = resolveRefreshTokenExpirationInterval();
		if (duration == null) {
			duration = BCsCommonUtils.coalesce(aRequest.getSession().getMaxInactiveInterval(), 0).longValue();
		}

		if (duration > 0) {
			aModelAndView.getModelMap().put(TIMEOUT_INTERVAL_PARAM_NAME, duration - TIMEOUT_OFFSET);
			aModelAndView.getModelMap().put(TIMESTAMP_PARAM_NAME, System.currentTimeMillis());
		}
	}

	private Long resolveRefreshTokenExpirationInterval() {
		Map<String, Object> flashMapAttributes = clientSession.getFlashMapAttributes();

		if (flashMapAttributes == null) {
			return null;
		}

		Instant refreshTokenExpiresAt = (Instant) flashMapAttributes.get(BCsCommonConsts.REFRESH_TOKEN_EXPIRES_AT_PARAM_NAME);
		if (refreshTokenExpiresAt == null) {
			return null;
		}

		Duration duration = Duration.between(Instant.now(), refreshTokenExpiresAt);
		return duration.toSeconds();

	}

}
