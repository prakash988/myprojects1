package com.bcpraha.prj.sdsc.pl.common;

import java.io.Serializable;

import com.bcpraha.prj.sdsc.bl.common.view.BCnLayoutType;
import com.bcpraha.prj.sdsc.pl.to.system.BCcgdSystemInfoOTO;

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
 * @date 15.2.2013 12:51:08
 * @version $Rev: 518 $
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
	 * @param aVersionInfo version info
	 */
	public void setVersionInfo(BCcgdSystemInfoOTO aVersionInfo) {
		BCsApplicationConfiguration.setVersionInfo(aVersionInfo);
	}

	/**
	 * @param aBuildProfile the build profile
	 */
	public void setBuildProfile(String aBuildProfile) {
		BCsApplicationConfiguration.setBuildProfile(aBuildProfile);
	}

	/**
	 * @param aMinimalLayoutType defalut is "EXTRA_LARGE"
	 */
	public void setMinimalLayoutType(String aMinimalLayoutType) {
		BCnLayoutType layoutType = BCnLayoutType.valueOf(aMinimalLayoutType);
		if (layoutType == null) {
			layoutType = BCnLayoutType.EXTRA_LARGE;
		}

		BCsApplicationConfiguration.setMinimalLayoutType(layoutType);
	}

	/**
	 * The generated serial version UID
	 */
	private static final long serialVersionUID = 4194053429387529872L;

}
