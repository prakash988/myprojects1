package com.bcpraha.prj.psafs.bl.core.extsys.contrib;

/**
 * <p>
 * Title: {@link BCcExternalContribConfiguration}
 * </p>
 * <p>
 * Description: External Contrib configuration
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 16/07/2021 17:12
 */
public class BCcExternalContribConfiguration {

	/* Common */
	private static String contribUrl = null;

	/**
	 * Gets contribUrl
	 *
	 * @return the contribUrl
	 */
	public static String getContribUrl() {
		return contribUrl;
	}

	/**
	 * Sets contribUrl
	 *
	 * @param aContribUrl the contribUrl
	 */
	public void setContribUrl(String aContribUrl) {
		contribUrl = aContribUrl;
	}

}
