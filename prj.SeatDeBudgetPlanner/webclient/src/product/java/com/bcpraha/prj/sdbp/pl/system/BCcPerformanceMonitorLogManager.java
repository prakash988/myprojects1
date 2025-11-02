package com.bcpraha.prj.sdbp.pl.system;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

/**
 * <p>
 * Title: {@link BCcPerformanceMonitorLogManager}
 * </p>
 * <p>
 * Description: Performance monitor PL logger
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 12. 1. 2017 11:20:38
 * @version $Rev$
 */
@Component
public class BCcPerformanceMonitorLogManager {

	private final Logger plLog = LoggerFactory.getLogger("PERFORMANCE_MONITOR_PL_LOGGER");
	private final Logger blLog = LoggerFactory.getLogger("PERFORMANCE_MONITOR_BL_LOGGER");

	/**
	 * @return is pl logging enabled
	 */
	public boolean isPlLoggingEnabled() {
		return plLog.isDebugEnabled();
	}

	/**
	 * @return is bl logging enabled
	 */
	public boolean isBlLoggingEnabled() {
		return blLog.isDebugEnabled();
	}

	/**
	 * @return the plLog
	 */
	public Logger getPlLog() {
		return plLog;
	}

	/**
	 * @return the blLog
	 */
	public Logger getBlLog() {
		return blLog;
	}

}
