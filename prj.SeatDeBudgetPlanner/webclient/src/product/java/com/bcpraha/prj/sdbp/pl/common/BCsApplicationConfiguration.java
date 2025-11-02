package com.bcpraha.prj.sdbp.pl.common;

import java.io.Serializable;
import java.util.Locale;

import com.bcpraha.common.spring.common.context.BCsApplicationContext;
import com.bcpraha.prj.sdbp.bl.facade.to.session.BCnTheme;
import com.bcpraha.prj.sdbp.pl.to.system.BCcgdSystemInfoOTO;
import com.bcpraha.prj.sdbp.pl.to.system.BCigdSystemInfoOTO;

/**
 * <p>
 * Title: {@link BCsApplicationConfiguration}
 * </p>
 * <p>
 * Description: Application configuration properties. Analogy to the {@link BCsApplicationContext}.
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

	/**
	 * Development mode
	 */
	private static Boolean developMode;

	private static String buildType;

	private static BCnTheme theme;

	private static String defaultUserName;

	private static String defaultUserPswd;

	private static String defaultMandant;

	private static Locale defaultLocale;

	private static BCigdSystemInfoOTO versionInfo;

	private static String applicationId;

	/**
	 * Method accessible from the whole application
	 *
	 * @return true if the development mode is active
	 */
	public static Boolean isDevelopMode() {
		return developMode;
	}

	/**
	 * Injected from the class "ApplicationConfigurationProvider" which is automatically loaded during
	 * Spring initialization.
	 *
	 * @param aDevelopMode true if the development mode is active
	 */
	public static void setDevelopMode(Boolean aDevelopMode) {
		developMode = aDevelopMode;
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
	 * @return the buildType
	 */
	public static String getBuildType() {
		return buildType;
	}

	/**
	 * @return theme
	 */
	public static BCnTheme getTheme() {
		return theme;
	}

	/**
	 * @param aBuildType - default aBuildType ['development', 'production', 'testing']
	 */
	public static void setBuildType(String aBuildType) {
		BCsApplicationConfiguration.buildType = aBuildType;
	}

	/**
	 * @param aTheme - default app theme
	 */
	public static void setTheme(BCnTheme aTheme) {
		BCsApplicationConfiguration.theme = aTheme;
	}

	/**
	 * @return the defaultUserName
	 */
	public static String getDefaultUserName() {
		return defaultUserName;
	}

	/**
	 * @param aDefaultUserName the defaultUserName to set
	 */
	public static void setDefaultUserName(String aDefaultUserName) {
		defaultUserName = aDefaultUserName;
	}

	/**
	 * @return the defaultUserPswd
	 */
	public static String getDefaultUserPswd() {
		return defaultUserPswd;
	}

	/**
	 * @param aDefaultUserPswd the defaultUserPswd to set
	 */
	public static void setDefaultUserPswd(String aDefaultUserPswd) {
		defaultUserPswd = aDefaultUserPswd;
	}

	/**
	 * @return the defaultMandant
	 */
	public static String getDefaultMandant() {
		return defaultMandant;
	}

	/**
	 * @param aDefaultMandant [SEAT, AUDI]
	 */
	public static void setDefaultMandant(String aDefaultMandant) {
		defaultMandant = aDefaultMandant;
	}

	/**
	 * @return default locale
	 */
	public static Locale getDefaultLocale() {
		return defaultLocale;
	}

	/**
	 * @param aDefaultLocale default locale
	 */
	public static void setDefaultLocale(Locale aDefaultLocale) {
		defaultLocale = aDefaultLocale;
	}

	/**
	 * @return the application id
	 */
	public static String getApplicationId() {
		return applicationId;
	}

	/**
	 * @param aApplicationId the application id
	 */
	public static void setApplicationId(String aApplicationId) {
		applicationId = aApplicationId;
	}

	/**
	 * The generated serial version UID
	 */
	private static final long serialVersionUID = 2408295378302868408L;
}
