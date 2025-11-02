package com.bcpraha.prj.psafs.pl.common;

import java.io.Serializable;
import java.util.Locale;
import java.util.TimeZone;

import com.bcpraha.prj.psafs.pl.to.system.BCcgdSystemInfoOTO;
import com.bcpraha.prj.psafs.pl.to.system.BCigdSystemInfoOTO;

/**
 * <p>
 * Title: {@link BCsApplicationConfiguration}
 * </p>
 * <p>
 * Description: Application configuration properties.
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
 * @date 15.2.2013 12:48:22
 */
public class BCsApplicationConfiguration implements Serializable {

	private static Locale locale;

	private static TimeZone timeZone;

	private static Boolean developMode;

	private static String buildType;

	private static String buildProfile;

	private static Boolean customerPortalEnabled;

	private static BCigdSystemInfoOTO versionInfo;

	private static Integer maxSessionInactiveInterval;

	/**
	 * @return the locale
	 */
	public static Locale getLocale() {
		return locale;
	}

	/**
	 * @param aLocale the locale
	 */
	public static void setLocale(Locale aLocale) {
		locale = aLocale;
	}

	/**
	 * @return the timeZone
	 */
	public static TimeZone getTimeZone() {
		return timeZone;
	}

	/**
	 * @param aTimeZone the timeZone
	 */
	public static void setTimeZone(TimeZone aTimeZone) {
		timeZone = aTimeZone;
	}

	/**
	 * Method accessible from the whole application
	 *
	 * @return true if the development mode is active
	 */
	public static Boolean isDevelopMode() {
		return developMode;
	}

	/**
	 * Injected from the class "ApplicationConfigurationProvider" which is automatically loaded during Spring initialization.
	 *
	 * @param aDevelopMode true if the development mode is active
	 */
	public static void setDevelopMode(Boolean aDevelopMode) {
		developMode = aDevelopMode;
	}

	/**
	 * @return the buildType
	 */
	public static String getBuildType() {
		return buildType;
	}

	/**
	 * @return buildProfile
	 */
	public static String getBuildProfile() {
		return buildProfile;
	}

	/**
	 * @param aBuildType - default aBuildType ['development', 'production', 'testing']
	 */
	public static void setBuildType(String aBuildType) {
		BCsApplicationConfiguration.buildType = aBuildType;
	}

	/**
	 * @param aBuildProfile - default ExtJs aBuildProfile  (see app.json "profiles")
	 */
	public static void setBuildProfile(String aBuildProfile) {
		BCsApplicationConfiguration.buildProfile = aBuildProfile;
	}

	/**
	 * @return the versionInfo
	 */
	public static BCigdSystemInfoOTO getVersionInfo() {
		return versionInfo;
	}

	/**
	 * @param aVersionInfo the versionInfo to set
	 */
	public static void setVersionInfo(BCcgdSystemInfoOTO aVersionInfo) {
		versionInfo = aVersionInfo;
	}

	/**
	 * @return value of customerPortalEnabled
	 */
	public static Boolean isCustomerPortalEnabled() {
		return customerPortalEnabled;
	}

	/**
	 * @param aCustomerPortalEnabled customerPortalEnabled
	 */
	public static void setCustomerPortalEnabled(Boolean aCustomerPortalEnabled) {
		customerPortalEnabled = aCustomerPortalEnabled;
	}

	/**
	 * @return the maxSessionInactiveInterval
	 */
	public static Integer getMaxSessionInactiveInterval() {
		return maxSessionInactiveInterval;
	}

	/**
	 * @param aMaxSessionInactiveInterval the maxSessionInactiveInterval
	 */
	public static void setMaxSessionInactiveInterval(Integer aMaxSessionInactiveInterval) {
		maxSessionInactiveInterval = aMaxSessionInactiveInterval;
	}

	/**
	 * The generated serial version UID
	 */
	private static final long serialVersionUID = 2408295378302868408L;

}
