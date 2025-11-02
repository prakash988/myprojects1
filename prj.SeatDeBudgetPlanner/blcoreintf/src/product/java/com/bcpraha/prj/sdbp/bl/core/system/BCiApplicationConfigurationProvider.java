package com.bcpraha.prj.sdbp.bl.core.system;

import java.util.Locale;

import com.bcpraha.prj.sdbp.bl.common.system.BCnMandant;

/**
 * <p>
 * Title: {@link BCiApplicationConfigurationProvider}
 * </p>
 * <p>
 * Description: Application configuration provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 29.03.2022 23:17
 */
public interface BCiApplicationConfigurationProvider {

	/**
	 * Gets the default mandant.
	 *
	 * @return the default mandant
	 */
	BCnMandant getDefaultMandant();

	/**
	 * Gets the default locale
	 *
	 * @return the derfault locale
	 */
	Locale getDefaultLocale();

	/**
	 * @return indicates the "develop" mode
	 */
	boolean isDevelopMode();

	/**
	 * @return the log file directory
	 */
	String getLogFileDirectory();

}
