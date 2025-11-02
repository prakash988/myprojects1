package com.bcpraha.prj.psafs.pl.common;

import java.io.Serializable;
import java.util.Locale;
import java.util.TimeZone;

import org.apache.commons.lang3.BooleanUtils;

import com.bcpraha.common.spring.common.context.BCsApplicationContext;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.pl.to.system.BCcgdSystemInfoOTO;
import com.bcpraha.prj.psafs.pl.to.system.BCigdSystemInfoOTO;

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

	private static Locale locale;

	private static TimeZone timeZone;

	private static Boolean developMode;

	private static Boolean debugSource;

	private static Boolean mergeSource;

	private static String defaultUserName;

	private static String defaultUserPswd;

	private static Boolean customerPortalEnabled;

	private static BCigdSystemInfoOTO versionInfo;

	private static Boolean extJs6Peugeot;

	private static Boolean extJs6Citroen;

	private static Boolean extJs6Ds;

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
	 * Indicates whether sources are presented in debug view
	 *
	 * @return <code>true</code> if sources are presented in debug view
	 */
	public static Boolean isDebugSource() {
		return debugSource;
	}

	/**
	 * @param aDebugSource the debugSource to set
	 */
	public static void setDebugSource(Boolean aDebugSource) {
		debugSource = aDebugSource;
	}

	/**
	 * Indicates whether sources are presented in merged view
	 *
	 * @return <code>true</code> if sources are presented in merged view
	 */
	public static Boolean isMergeSource() {
		return mergeSource;
	}

	/**
	 * @param aMergeSource the debugSource to set
	 */
	public static void setMergeSource(Boolean aMergeSource) {
		mergeSource = aMergeSource;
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
	 * The generated serial version UID
	 */
	private static final long serialVersionUID = 2408295378302868408L;

	/**
	 * @return value of extJs6
	 */
	public static Boolean getExtJs6Peugeot() {
		return extJs6Peugeot;
	}

	/**
	 * @param aExtJs6Peugeot the extJs6 value to set
	 */
	public static void setExtJs6Peugeot(Boolean aExtJs6Peugeot) {
		extJs6Peugeot = aExtJs6Peugeot;
	}

	/**
	 * @return value of extJs6Citroen
	 */
	public static Boolean getExtJs6Citroen() {
		return extJs6Citroen;
	}

	/**
	 * @param aExtJs6Citroen the extJs6 value to set
	 */
	public static void setExtJs6Citroen(Boolean aExtJs6Citroen) {
		extJs6Citroen = aExtJs6Citroen;
	}

	/**
	 * @return value of extJs6Ds
	 */
	public static Boolean getExtJs6Ds() {
		return extJs6Ds;
	}

	/**
	 * @param aExtJs6Ds the extJs6 value to set
	 */
	public static void setExtJs6Ds(Boolean aExtJs6Ds) {
		extJs6Ds = aExtJs6Ds;
	}

	/**
	 * @param aSelectedMandant selectedMandant while login
	 * @return true/false
	 */
	public static String isExtJs6(BCnMandant aSelectedMandant) {

		Boolean isExtJs6 = true;

		if (aSelectedMandant == BCnMandant.PEUGEOT) {
			isExtJs6 = BCsApplicationConfiguration.getExtJs6Peugeot();
		}

		if (aSelectedMandant == BCnMandant.CITROEN) {
			isExtJs6 = BCsApplicationConfiguration.getExtJs6Citroen();
		}

		if (aSelectedMandant == BCnMandant.DS) {
			isExtJs6 = BCsApplicationConfiguration.getExtJs6Ds();
		}

		return BooleanUtils.toStringTrueFalse(isExtJs6);
	}

}
