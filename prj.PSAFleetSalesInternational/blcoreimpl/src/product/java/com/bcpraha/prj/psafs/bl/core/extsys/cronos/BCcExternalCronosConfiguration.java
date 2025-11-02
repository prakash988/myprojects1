package com.bcpraha.prj.psafs.bl.core.extsys.cronos;

/**
 * <p>
 * Title: {@link BCcExternalCronosConfiguration}
 * </p>
 * <p>
 * Description: The Arcad configuration
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jan.milota
 * @version $Rev$
 * @date 3. 12. 2013 11:48:37
 */
public class BCcExternalCronosConfiguration {

	// -----STATIC-----

	private static String inputPath = null;
	private static String filePattern = null;

	private static boolean useTempDir = false;
	private static boolean removeProcessedFile = false;
	private static String archivePath = null;
	private static String headerCode = null;
	private static String encoding = null;

	/**
	 * @return peugeot input path
	 */
	public static String getInputPath() {
		return inputPath;
	}

	/**
	 * @return peugeot file pattern
	 */
	public static String getFilePattern() {
		return filePattern;
	}

	/**
	 * @return the useTempDir
	 */
	public static boolean isUseTempDir() {
		return useTempDir;
	}

	/**
	 * @return the removeProcessedFile
	 */
	public static boolean isRemoveProcessedFile() {
		return removeProcessedFile;
	}

	/**
	 * @return archive path
	 */
	public static String getArchivePath() {
		return archivePath;
	}

	/**
	 * @return encoding
	 */
	public static String getEncoding() {
		return encoding;
	}

	/**
	 * @return header
	 */
	public static String getHeaderCode() {
		return headerCode;
	}

	// -----NON STATIC-----

	/**
	 * @param aInputPath path to set
	 */
	public void setInputPath(String aInputPath) {
		inputPath = aInputPath;
	}

	/**
	 * @param aFilePattern the FilePattern
	 */
	public void setFilePattern(String aFilePattern) {
		filePattern = aFilePattern;
	}

	/**
	 * @param aUseTempDir the useTempDir
	 */
	public void setUseTempDir(boolean aUseTempDir) {
		useTempDir = aUseTempDir;
	}

	/**
	 * @param aRemoveProcessedFile the removeProcessedFile
	 */
	public void setRemoveProcessedFile(boolean aRemoveProcessedFile) {
		removeProcessedFile = aRemoveProcessedFile;
	}

	/**
	 * @param aArchivePath the archivePath
	 */
	public void setArchivePath(String aArchivePath) {
		archivePath = aArchivePath;
	}

	/**
	 * @param aEncoding the encoding
	 */
	public void setEncoding(String aEncoding) {
		encoding = aEncoding;
	}

	/**
	 * @param aHeaderCode header code
	 */
	public void setHeaderCode(String aHeaderCode) {
		headerCode = aHeaderCode;
	}
}
