package com.bcpraha.prj.psafs.bl.core.extsys.dialog;

import java.util.Locale;

/**
 * <p>
 * Title: {@link BCcExternalDialogConfiguration}
 * </p>
 * <p>
 * Description: BCcExternalDialogConfiguration
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 12.01.2023 15:42
 */
public class BCcExternalDialogConfiguration {

	// -----STATIC-----

	private static String outputPath = null;
	private static String tempDirectoryPath = null;
	private static String archiveDirectoryPath = null;
	private static String localeCode = null;
	private static String encoding = null;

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
	 * @return value of the localeCode
	 */
	public static String getLocaleCode() {
		return localeCode;
	}

	/**
	 * @param aLocaleCode localeCode
	 */
	public void setLocaleCode(String aLocaleCode) {
		localeCode = aLocaleCode;
	}

	/**
	 * @return locale
	 */
	public static Locale getLocale() {
		return Locale.forLanguageTag(getLocaleCode());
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

	/**
	 * @return encoding
	 */
	public static String getEncoding() {
		return encoding;
	}

	/**
	 * @param aEncoding encoding
	 */
	public void setEncoding(String aEncoding) {
		encoding = aEncoding;
	}
}
