package com.bcpraha.prj.sdbp.bl.core.system;

import java.util.Locale;

import com.bcpraha.prj.sdbp.bl.common.system.BCnMandant;

/**
 * <p>
 * Title: {@link BCcApplicationConfigurationProvider}
 * </p>
 * <p>
 * Description: The application configuration provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 29.03.2022 23:20
 */
public class BCcApplicationConfigurationProvider implements BCiApplicationConfigurationProvider {

	private BCnMandant defaultMandant;
	private Locale defaultLocale;
	private boolean isDevelopMode;
	private String logFileDirectory;

	@Override
	public BCnMandant getDefaultMandant() {
		return defaultMandant;
	}

	/**
	 * Sets the default mandant
	 *
	 * @param aDefaultMandant the default mandant
	 */
	public void setDefaultMandant(BCnMandant aDefaultMandant) {
		defaultMandant = aDefaultMandant;
	}

	@Override
	public Locale getDefaultLocale() {
		return defaultLocale;
	}

	/**
	 * @param aDefaultLocale default locale
	 */
	public void setDefaultLocale(Locale aDefaultLocale) {
		defaultLocale = aDefaultLocale;
	}

	@Override
	public boolean isDevelopMode() {
		return isDevelopMode;
	}

	/**
	 * Sets the develop mode flag
	 *
	 * @param aIsDevelopMode the develop mode flag
	 */
	public void setDevelopMode(boolean aIsDevelopMode) {
		isDevelopMode = aIsDevelopMode;
	}

	@Override
	public String getLogFileDirectory() {
		return logFileDirectory;
	}

	/**
	 * Sets the log file directory
	 *
	 * @param aLogFileDirectory the log file directory
	 */
	public void setLogFileDirectory(String aLogFileDirectory) {
		logFileDirectory = aLogFileDirectory;
	}

}
