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
	 * @param aCustomerPortalEnabled customer portal enabled
	 */
	public void setCustomerPortalEnabled(Boolean aCustomerPortalEnabled) {
		BCsApplicationConfiguration.setCustomerPortalEnabled(aCustomerPortalEnabled);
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
	 * The generated serial version UID
	 */
	private static final long serialVersionUID = 4194053429387529872L;

	/**
	 * @param aExtJs6Peugeot application version
	 */
	public void setExtJs6Peugeot(Boolean aExtJs6Peugeot) {
		BCsApplicationConfiguration.setExtJs6Peugeot(aExtJs6Peugeot);
	}

	/**
	 * @param aExtJs6Citroen application version
	 */
	public void setExtJs6Citroen(Boolean aExtJs6Citroen) {
		BCsApplicationConfiguration.setExtJs6Citroen(aExtJs6Citroen);
	}

	/**
	 * @param aExtJs6Ds application version
	 */
	public void setExtJs6Ds(Boolean aExtJs6Ds) {
		BCsApplicationConfiguration.setExtJs6Ds(aExtJs6Ds);
	}
}
