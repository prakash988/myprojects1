package com.bcpraha.prj.sdsc.pl.common;

import java.io.Serializable;

import com.bcpraha.common.spring.common.context.BCsApplicationContext;
import com.bcpraha.prj.sdsc.bl.common.view.BCnLayoutType;
import com.bcpraha.prj.sdsc.pl.to.system.BCcgdSystemInfoOTO;
import com.bcpraha.prj.sdsc.pl.to.system.BCigdSystemInfoOTO;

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
 * @date 15.2.2013 12:48:22
 * @version $Rev: 518 $
 */
public class BCsApplicationConfiguration implements Serializable {

	/**
	 * Development mode
	 */
	private static Boolean developMode;

	private static Boolean debugSource;

	private static Boolean mergeSource;

	private static String defaultUserName;

	private static String defaultUserPswd;

	private static String buildProfile;

	private static BCnLayoutType minimalLayoutType;

	private static BCigdSystemInfoOTO versionInfo;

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
	 * @return the buildProfile
	 */
	public static String getBuildProfile() {
		return buildProfile;
	}

	/**
	 * @param aBuildProfile "classic" or "modern"
	 */
	public static void setBuildProfile(String aBuildProfile) {
		buildProfile = aBuildProfile;
	}

	/**
	 * @return the minimalLayoutType
	 */
	public static BCnLayoutType getMinimalLayoutType() {
		return minimalLayoutType;
	}

	/**
	 * @param aMinimalLayoutType the minimal layout type
	 */
	public static void setMinimalLayoutType(BCnLayoutType aMinimalLayoutType) {
		minimalLayoutType = aMinimalLayoutType;
	}

	/**
	 * The generated serial version UID
	 */
	private static final long serialVersionUID = 2408295378302868408L;
}
