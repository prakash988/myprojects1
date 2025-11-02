package com.bcpraha.prj.psafs.pl.common;

import java.io.Serializable;
import java.util.TimeZone;

import org.apache.commons.lang3.LocaleUtils;

import com.bcpraha.prj.psafs.pl.to.system.BCcgdSystemInfoOTO;

/**
 * <p>
 * Title: {@link BCcApplicationConfigurationProvider}
 * </p>
 * <p>
 * Description: This class provides an application-wide access to the Application Configuration.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2011 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.zakutny
 * @version $Rev: 518 $
 * @date 15.2.2013 12:51:08
 */
public class BCcApplicationConfigurationProvider implements Serializable {

	/**
	 * @param aLocale locale
	 */
	public void setLocale(String aLocale) {
		BCsApplicationConfiguration.setLocale(LocaleUtils.toLocale(aLocale));
	}

	/**
	 * @param aTimezone timezone
	 */
	public void setTimeZone(String aTimezone) {
		BCsApplicationConfiguration.setTimeZone(TimeZone.getTimeZone(aTimezone));
	}

	/**
	 * @param aDevelopMode true if the development mode is active
	 */
	public void setDevelopMode(Boolean aDevelopMode) {
		// Wiring the ApplicationContext into a static method
		BCsApplicationConfiguration.setDevelopMode(aDevelopMode);
	}

	/**
	 * @param aBuildType - default buildType ['development', 'production', 'testing']
	 */
	public void setBuildType(String aBuildType) {
		BCsApplicationConfiguration.setBuildType(aBuildType);
	}

	/**
	 * @param aBuildProfile - default ExtJs buildProfile  (see app.json "profiles")
	 */
	public void setBuildProfile(String aBuildProfile) {
		BCsApplicationConfiguration.setBuildProfile(aBuildProfile);
	}

	/**
	 * @param aCustomerPortalEnabled customer portal enabled
	 */
	public void setCustomerPortalEnabled(Boolean aCustomerPortalEnabled) {
		BCsApplicationConfiguration.setCustomerPortalEnabled(aCustomerPortalEnabled);
	}

	/**
	 * @param aVersionInfo version info
	 */
	public void setVersionInfo(BCcgdSystemInfoOTO aVersionInfo) {
		BCsApplicationConfiguration.setVersionInfo(aVersionInfo);
	}

	/**
	 * @param aMaxSessionInactiveInterval the maxSessionInactiveInterval
	 */
	public void setMaxSessionInactiveInterval(Integer aMaxSessionInactiveInterval) {
		BCsApplicationConfiguration.setMaxSessionInactiveInterval(aMaxSessionInactiveInterval);
	}

	/**
	 * The generated serial version UID
	 */
	private static final long serialVersionUID = 4194053429387529872L;

}
