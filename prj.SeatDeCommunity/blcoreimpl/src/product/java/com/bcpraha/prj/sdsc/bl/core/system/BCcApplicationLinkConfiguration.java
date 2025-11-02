package com.bcpraha.prj.sdsc.bl.core.system;

/**
 * <p>
 * Title: {@link BCcApplicationLinkConfiguration}
 * </p>
 * <p>
 * Description: Application link configuration
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 22. 12. 2016 14:18:47
 * @version $Rev$
 */
public class BCcApplicationLinkConfiguration {

	// -----STATIC-----

	private static String applicationUrl = null;

	/**
	 * @return the applicationUrl
	 */
	public static String getApplicationUrl() {
		return applicationUrl;
	}

	// -----NON STATIC-----

	/**
	 * @param aApplicationUrl the applicationUrl to set
	 */
	public void setApplicationUrl(String aApplicationUrl) {
		applicationUrl = aApplicationUrl;
	}

}
