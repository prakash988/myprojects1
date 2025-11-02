package com.bcpraha.prj.psafs.bl.core.system;

/**
 * <p>
 * Title: {@link BCcApplicationLinkConfiguration}
 * </p>
 * <p>
 * Description: Application link configuration
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 09.09.2022 12:30
 */
public class BCcApplicationLinkConfiguration {

	// -----STATIC-----

	private static String applicationUrl = null;
	private static boolean applicationLinkEncodingEnabled = false;

	/**
	 * @return application url
	 */
	public static String getApplicationUrl() {
		return applicationUrl;
	}

	/**
	 * @param aApplicationUrl application url
	 */
	public void setApplicationUrl(String aApplicationUrl) {
		applicationUrl = aApplicationUrl;
	}

	/**
	 * @return encode application links
	 */
	public static boolean isApplicationLinkEncodingEnabled() {
		return applicationLinkEncodingEnabled;
	}

	/**
	 * @param aApplicationLinkEncodingEnabled encode application links
	 */
	public void setApplicationLinkEncodingEnabled(boolean aApplicationLinkEncodingEnabled) {
		applicationLinkEncodingEnabled = aApplicationLinkEncodingEnabled;
	}
}
