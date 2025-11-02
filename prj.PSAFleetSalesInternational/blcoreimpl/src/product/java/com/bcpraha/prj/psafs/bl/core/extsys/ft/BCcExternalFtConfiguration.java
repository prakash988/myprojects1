package com.bcpraha.prj.psafs.bl.core.extsys.ft;

/**
 * <p>
 * Title: {@link BCcExternalFtConfiguration}
 * </p>
 * <p>
 * Description: External FT configuration
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 09.11.2022 15:18
 */
public class BCcExternalFtConfiguration {

	// -----STATIC-----

	private static String outputPath = null;
	private static String tempDirectoryPath = null;
	private static String archiveDirectoryPath = null;

	/**
	 * @return the outputPath
	 */
	public static String getOutputPath() {
		return outputPath;
	}

	/**
	 * @return the tempDirectoryPath
	 */
	public static String getTempDirectoryPath() {
		return tempDirectoryPath;
	}

	/**
	 * @return the archiveDirectoryPath
	 */
	public static String getArchiveDirectoryPath() {
		return archiveDirectoryPath;
	}

	/**
	 * @param aOutputPath the outputPath
	 */
	public void setOutputPath(String aOutputPath) {
		outputPath = aOutputPath;
	}

	/**
	 * @param aTempDirectoryPath the tempDirectoryPath
	 */
	public void setTempDirectoryPath(String aTempDirectoryPath) {
		tempDirectoryPath = aTempDirectoryPath;
	}

	/**
	 * @param aArchiveDirectoryPath the archiveDirectoryPath
	 */
	public void setArchiveDirectoryPath(String aArchiveDirectoryPath) {
		archiveDirectoryPath = aArchiveDirectoryPath;
	}

}
