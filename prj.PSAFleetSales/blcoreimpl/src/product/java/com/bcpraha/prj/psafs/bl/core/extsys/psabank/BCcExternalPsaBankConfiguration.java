package com.bcpraha.prj.psafs.bl.core.extsys.psabank;

/**
 * <p>
 * Title: {@link BCcExternalPsaBankConfiguration}
 * </p>
 * <p>
 * Description: External PSA bank provider configuration
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 3/21/2019 9:35 AM
 */
public class BCcExternalPsaBankConfiguration {

	// -----STATIC-----

	private static String sourcePath = null;
	private static String filePattern = null;
	private static String archivePath = null;
	private static String encoding = null;
	private static int sheetIndex = 0;
	private static String ccEmailAddresses = null;

	/**
	 * @return peugeot source path
	 */
	public static String getSourcePath() {
		return sourcePath;
	}

	/**
	 * @return the file pattern
	 */
	public static String getFilePattern() {
		return filePattern;
	}

	/**
	 * @return the archive path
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
	 * @return sheet index
	 */
	public static int getSheetIndex() {
		return sheetIndex;
	}

	/**
	 * @return cc email addresses
	 */
	public static String getCcEmailAddresses() {
		return ccEmailAddresses;
	}

	// -----NON STATIC-----

	/**
	 * @param aSourcePath path to set
	 */
	public void setSourcePath(String aSourcePath) {
		sourcePath = aSourcePath;
	}

	/**
	 * @param aFilePattern pattern to set
	 */
	public void setFilePattern(String aFilePattern) {
		filePattern = aFilePattern;
	}

	/**
	 * @param aArchivePath path to set
	 */
	public void setArchivePath(String aArchivePath) {
		archivePath = aArchivePath;
	}

	/**
	 * @param aEncoding the encoding string
	 */
	public void setEncoding(String aEncoding) {
		encoding = aEncoding;
	}

	/**
	 * @param aSheetIndex sheet index
	 */
	public void setSheetIndex(int aSheetIndex) {
		sheetIndex = aSheetIndex;
	}

	/**
	 * @param aCcEmailAddresses cc email addresses
	 */
	public void setCcEmailAddresses(String aCcEmailAddresses) {
		ccEmailAddresses = aCcEmailAddresses;
	}
}
