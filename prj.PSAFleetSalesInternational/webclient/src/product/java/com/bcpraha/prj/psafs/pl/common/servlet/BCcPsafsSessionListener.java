package com.bcpraha.prj.psafs.pl.common.servlet;

import javax.servlet.http.HttpSessionEvent;
import javax.servlet.http.HttpSessionListener;

import com.bcpraha.prj.psafs.pl.common.BCsApplicationConfiguration;

/**
 * <p>
 * Title: {@link BCcPsafsSessionListener}
 * </p>
 * <p>
 * Description: Session listener
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 31.10.2020 12:29
 */
public class BCcPsafsSessionListener implements HttpSessionListener {

	@Override
	public void sessionCreated(HttpSessionEvent aSessionEvent) {
		Integer maxSessionInactiveInterval = BCsApplicationConfiguration.getMaxSessionInactiveInterval();
		if (maxSessionInactiveInterval != null) {
			aSessionEvent.getSession().setMaxInactiveInterval(maxSessionInactiveInterval);
		}
	}

	@Override
	public void sessionDestroyed(HttpSessionEvent aSessionEvent) {
	}
}
