package com.bcpraha.prj.sdbp.bl.common.resource;

/**
 * <p>
 * Title: {@link BCiVirusScannerProvider}
 * </p>
 * <p>
 * Description: Virus scanner provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 31.05.2022 11:54
 */
public interface BCiVirusScannerProvider {

	/**
	 * Scans the data
	 *
	 * @param aBinaryData data
	 * @return result
	 */
	BCiVirusScannerResult scanData(byte[] aBinaryData);

	interface BCiVirusScannerResult {

		/**
		 * @return result type
		 */
		BCnVirusScanResultType getResultType();

		/**
		 * Gets the current version of the scan database with which
		 * the scan has been executed
		 *
		 * @return current version of the virus database with which the scan has been executed.
		 */
		String getVirusScanVersion();

	}

}
