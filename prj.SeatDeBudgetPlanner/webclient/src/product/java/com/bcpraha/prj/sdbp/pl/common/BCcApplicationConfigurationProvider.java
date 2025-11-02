package com.bcpraha.prj.sdbp.pl.common;

import java.io.Serializable;
import java.util.Locale;

import com.bcpraha.prj.sdbp.bl.facade.to.session.BCnTheme;
import com.bcpraha.prj.sdbp.pl.to.system.BCcgdSystemInfoOTO;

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
	 * @param aBuildType - default buildType ['development', 'production', 'testing']
	 */
	public void setBuildType(String aBuildType) {
		BCsApplicationConfiguration.setBuildType(aBuildType);
	}

	/**
	 * @param aTheme - app theme
	 */
	public void setTheme(BCnTheme aTheme) {
		BCsApplicationConfiguration.setTheme(aTheme);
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
	 * @param aDefaultMandant the defaultMandant to set
	 */
	public void setDefaultMandant(String aDefaultMandant) {
		BCsApplicationConfiguration.setDefaultMandant(aDefaultMandant);
	}

	/**
	 * @param aLocale locale
	 */
	public void setDefaultLocale(Locale aLocale) {
		BCsApplicationConfiguration.setDefaultLocale(aLocale);
	}

	/**
	 * @param aVersionInfo version info
	 */
	public void setVersionInfo(BCcgdSystemInfoOTO aVersionInfo) {
		BCsApplicationConfiguration.setVersionInfo(aVersionInfo);
	}

	/**
	 * @param aApplicationId the application id
	 */
	public void setApplicationId(String aApplicationId) {
		BCsApplicationConfiguration.setApplicationId(aApplicationId);
	}

	/**
	 * The generated serial version UID
	 */
	private static final long serialVersionUID = 4194053429387529872L;

}
