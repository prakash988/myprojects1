package com.bcpraha.prj.psafs.bl.core.extsys.geos;

/**
 * <p>
 * Title: {@link BCcExternalGeosConfiguration}
 * </p>
 * <p>
 * Description: External Geos configuration
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 13.07.2018 8:50
 */
public class BCcExternalGeosConfiguration {

	/* Common */
	private static String inputPath = null;
	private static String filePrefix = null;
	private static boolean useTempDir = false;
	private static boolean removeProcessedFiled = false;
	private static String archiveDirectoryPath = null;
	private static String headerCode = null;
	private static String encoding = null;

	/**
	 * Gets peugeotInputPath
	 *
	 * @return value of peugeotInputPath
	 */
	public static String getInputPath() {
		return inputPath;
	}

	/**
	 * Sets peugeotInputPath
	 *
	 * @param aPeugeotInputPath peugeotInputPath
	 */
	public void setInputPath(String aPeugeotInputPath) {
		inputPath = aPeugeotInputPath;
	}

	/**
	 * Gets peugeotFilePrefix
	 *
	 * @return value of peugeotFilePrefix
	 */
	public static String getFilePrefix() {
		return filePrefix;
	}

	/**
	 * Sets peugeotFilePrefix
	 *
	 * @param aPeugeotFilePrefix peugeotFilePrefix
	 */
	public void setFilePrefix(String aPeugeotFilePrefix) {
		filePrefix = aPeugeotFilePrefix;
	}

	/**
	 * @return the useTempDir
	 */
	public static boolean isUseTempDir() {
		return useTempDir;
	}

	/**
	 * @param aUseTempDir the useTempDir
	 */
	public void setUseTempDir(boolean aUseTempDir) {
		useTempDir = aUseTempDir;
	}

	/**
	 * @return the removeProcessedFiled
	 */
	public static boolean isRemoveProcessedFiled() {
		return removeProcessedFiled;
	}

	/**
	 * @param aRemoveProcessedFiled the removeProcessedFiled
	 */
	public void setRemoveProcessedFiled(boolean aRemoveProcessedFiled) {
		removeProcessedFiled = aRemoveProcessedFiled;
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

	/**
	 * Gets encoding
	 *
	 * @return value of encoding
	 */
	public static String getEncoding() {
		return encoding;
	}

	/**
	 * Sets encoding
	 *
	 * @param aEncoding encoding
	 */
	public void setEncoding(String aEncoding) {
		encoding = aEncoding;
	}

	/**
	 * @return header
	 */
	public static String getHeaderCode() {
		return headerCode;
	}

	/**
	 * @param aHeaderCode header code
	 */
	public void setHeaderCode(String aHeaderCode) {
		headerCode = aHeaderCode;
	}

}
