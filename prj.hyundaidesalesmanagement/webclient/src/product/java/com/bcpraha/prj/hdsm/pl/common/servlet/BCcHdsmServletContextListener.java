package com.bcpraha.prj.hdsm.pl.common.servlet;

import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;

import com.bcpraha.common.util.datamng.BCsJdbcUtils;
import com.bcpraha.prj.hdsm.bl.common.BCsSystemPropertyHelper;

/**
 * <p>
 * Title: {@link BCcHdsmServletContextListener}
 * </p>
 * <p>
 * Description: Servlet listener to set global system properties.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2011 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.zakutny
 * @version $Rev: 1528 $
 * @date 4.1.2011 13:55:18
 */
public class BCcHdsmServletContextListener implements ServletContextListener {

	@Override
	public void contextInitialized(ServletContextEvent aSce) {
		BCsSystemPropertyHelper.setSystemProperties();
	}

	@Override
	public void contextDestroyed(ServletContextEvent aSce) {
		BCsJdbcUtils.deregisterJdbcDrivers();
	}
}
