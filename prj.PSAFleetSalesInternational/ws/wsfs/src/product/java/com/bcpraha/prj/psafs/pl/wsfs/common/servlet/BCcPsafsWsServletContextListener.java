package com.bcpraha.prj.psafs.pl.wsfs.common.servlet;

import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;

import com.bcpraha.common.util.datamng.BCsJdbcUtils;
import com.bcpraha.prj.psafs.bl.common.BCsSystemPropertyHelper;

/**
 * <p>
 * Title: {@link BCcPsafsWsServletContextListener}
 * </p>
 * <p>
 * Description: Servlet listener to set global system properties.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.zakutny
 * @date 4.1.2011 13:55:18
 * @version $Rev: 1528 $
 */
public class BCcPsafsWsServletContextListener implements ServletContextListener {

	@Override
	public void contextInitialized(ServletContextEvent aSce) {
		BCsSystemPropertyHelper.setSystemProperties();
	}

	@Override
	public void contextDestroyed(ServletContextEvent aSce) {
		BCsJdbcUtils.deregisterJdbcDrivers();
	}
}
