package com.bcpraha.prj.sdbp.bl.core.system;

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
 * @version $Rev$
 * @date 22. 12. 2016 14:18:47
 */
public class BCcApplicationLinkConfiguration {

	// -----STATIC-----

	private static String loginUrl = null;
	private static String bp1Url = null;

	/**
	 * @return the applicationUrl
	 */
	public static String getLoginUrl() {
		return loginUrl;
	}

	/**
	 * @return bp1 url
	 */
	public static String getBp1Url() {
		return bp1Url;
	}

	// -----NON STATIC-----

	/**
	 * @param aLoginUrl the loginUrl to set
	 */
	public void setLoginUrl(String aLoginUrl) {
		loginUrl = aLoginUrl;
	}

	/**
	 * @param aBp1Url url
	 */
	public void setBp1Url(String aBp1Url) {
		bp1Url = aBp1Url;
	}
}
