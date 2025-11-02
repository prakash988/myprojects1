package com.bcpraha.prj.psafs.bl.core.extsys.profleets;

/**
 * <p>
 * Title: {@link BCcExternalProfleetsConfiguration}
 * </p>
 * <p>
 * Description: External profleets configuration
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 15.05.2018 11:41
 */
public class BCcExternalProfleetsConfiguration {

	// -----STATIC-----

	private static String outputPath = null;
	private static String archiveDirectoryPath = null;

	/**
	 * @return value of the peugeotOutputPath
	 */
	public static String getOutputPath() {
		return outputPath;
	}

	/**
	 * @param aOutputPath outputPath
	 */
	public void setOutputPath(String aOutputPath) {
		outputPath = aOutputPath;
	}

	/**
	 * Gets archiveDirectoryPath
	 *
	 * @return value of archiveDirectoryPath
	 */
	public static String getArchiveDirectoryPath() {
		return archiveDirectoryPath;
	}

	/**
	 * Sets archiveDirectoryPath
	 *
	 * @param aArchiveDirectoryPath archiveDirectoryPath
	 */
	public void setArchiveDirectoryPath(String aArchiveDirectoryPath) {
		archiveDirectoryPath = aArchiveDirectoryPath;
	}

}
