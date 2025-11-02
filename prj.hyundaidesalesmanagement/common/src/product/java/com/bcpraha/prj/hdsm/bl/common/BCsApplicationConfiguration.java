package com.bcpraha.prj.hdsm.bl.common;

import java.io.Serializable;
import java.util.Date;

import com.bcpraha.common.spring.common.context.BCsApplicationContext;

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
	 * Development mode (set to true only in BCPRAHA)
	 */
	private static Boolean developMode;

	private static Boolean testEnvironment;

	private static Boolean debugSource;

	private static Boolean mergeSource;

	private static String defaultUserName;

	private static String defaultUserPswd;

	private static String applicationVersion;

	private static String buildVersion;

	private static Date buildDate;

	/**
	 * URL of the application - we don't read it from the httpRequest (e.g. it is possible in
	 * interceptor) because we need to ensure that the URL is in the correct form that the Hyundai's SSO
	 * server accepts in redirect.
	 */
	private static String serverUrl;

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
	 * Method accessible from the whole application
	 *
	 * @return true if the application is running in the test environment, <code>false</code> only on
	 * 		the productive server
	 */
	public static Boolean isTestEnvironment() {

		return testEnvironment;
	}

	/**
	 * Injected from the class "ApplicationConfigurationProvider" which is automatically loaded during
	 * Spring initialization.
	 *
	 * @param aTestEnvironment true if the application is running in the test environment (false only
	 * 		on the productive server)
	 */
	public static void setTestEnvironment(Boolean aTestEnvironment) {

		BCsApplicationConfiguration.testEnvironment = aTestEnvironment;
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
	 * @return version of the application (A.B.X.Y)
	 */
	public static String getApplicationVersion() {
		return applicationVersion;
	}

	/**
	 * @param aApplicationVersion version of the application (A.B.X.Y)
	 */
	public static void setApplicationVersion(String aApplicationVersion) {
		applicationVersion = aApplicationVersion;
	}

	/**
	 * @return build version (e.g. 2.0.8-SNAPSHOT 19)
	 */
	public static String getBuildVersion() {
		return buildVersion;
	}

	/**
	 * @param aBuildVersion build version (e.g. 2.0.8-SNAPSHOT 19)
	 */
	public static void setBuildVersion(String aBuildVersion) {
		buildVersion = aBuildVersion;
	}

	/**
	 * @return date of the build
	 */
	public static Date getBuildDate() {
		return buildDate;
	}

	/**
	 * @param aBuildDate date of the build
	 */
	public static void setBuildDate(Date aBuildDate) {
		buildDate = aBuildDate;
	}

	/**
	 * @return URL of the application - we don't read it from the httpRequest (e.g. it is possible in
	 * 		interceptor) because we need to ensure that the URL is in the correct form that the
	 * 		Hyundai's SSO server accepts in redirect.
	 */
	public static String getServerUrl() {
		return serverUrl;
	}

	/**
	 * @param aServerUrl URL of the application - we don't read it from the httpRequest (e.g. it is
	 * 		possible in interceptor) because we need to ensure that the URL is in the correct form
	 * 		that the Hyundai's SSO server accepts in redirect.
	 */
	public static void setServerUrl(String aServerUrl) {
		BCsApplicationConfiguration.serverUrl = aServerUrl;
	}

	/**
	 * The generated serial version UID
	 */
	private static final long serialVersionUID = 2408295378302868408L;

}
