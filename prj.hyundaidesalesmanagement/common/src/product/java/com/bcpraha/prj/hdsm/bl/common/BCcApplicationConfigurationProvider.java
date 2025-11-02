package com.bcpraha.prj.hdsm.bl.common;

import java.io.Serializable;
import java.util.Date;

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
	 * @param aDevelopMode true if the development mode is active
	 */
	public void setDevelopMode(Boolean aDevelopMode) {
		// Wiring the ApplicationContext into a static method
		BCsApplicationConfiguration.setDevelopMode(aDevelopMode);
	}

	/**
	 * @param aTestEnvironment true if the test environment is active
	 */
	public void setTestEnvironment(Boolean aTestEnvironment) {
		// Wiring the ApplicationContext into a static method
		BCsApplicationConfiguration.setTestEnvironment(aTestEnvironment);
	}

	/**
	 * @param aDebugSource indicates whether source is presented in the debug view
	 */
	public void setDebugSource(Boolean aDebugSource) {
		// Wiring the ApplicationContext into a static method
		BCsApplicationConfiguration.setDebugSource(aDebugSource);
	}

	/**
	 * @param aMergeSource indicates whether source is presented as merged
	 */
	public void setMergeSource(Boolean aMergeSource) {
		// Wiring the ApplicationContext into a static method
		BCsApplicationConfiguration.setMergeSource(aMergeSource);
	}

	/**
	 * @param aDefaultUserName the defaultUserName to set
	 */
	public void setDefaultUserName(String aDefaultUserName) {
		BCsApplicationConfiguration.setDefaultUserName(aDefaultUserName);
	}

	/**
	 * @param aDefaultUserPswd the defaultUserPswd to set
	 */
	public void setDefaultUserPswd(String aDefaultUserPswd) {
		BCsApplicationConfiguration.setDefaultUserPswd(aDefaultUserPswd);
	}


	/**
	 * @param aApplicationVersion version of the application (A.B.X.Y)
	 */
	public void setApplicationVersion(String aApplicationVersion) {
		BCsApplicationConfiguration.setApplicationVersion(aApplicationVersion);
	}

	/**
	 * @param aBuildVersion build version (e.g. 2.0.8-SNAPSHOT 19)
	 */
	public void setBuildVersion(String aBuildVersion) {
		BCsApplicationConfiguration.setBuildVersion(aBuildVersion);
	}

	/**
	 * @param aBuildDate date of the build
	 */
	public void setBuildDate(Date aBuildDate) {
		BCsApplicationConfiguration.setBuildDate(aBuildDate);
	}


	/**
	 * The generated serial version UID
	 */
	private static final long serialVersionUID = 4194053429387529872L;

}
