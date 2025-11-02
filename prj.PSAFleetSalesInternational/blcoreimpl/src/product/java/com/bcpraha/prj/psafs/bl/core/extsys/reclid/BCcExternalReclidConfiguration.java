package com.bcpraha.prj.psafs.bl.core.extsys.reclid;

import java.util.Locale;

/**
 * <p>
 * Title: {@link BCcExternalReclidConfiguration}
 * </p>
 * <p>
 * Description: External reclid configuration
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 24.10.2020 14:09
 */
public class BCcExternalReclidConfiguration {

	// -----STATIC-----

	private static String outputPath = null;
	private static String tempDirectoryPath = null;
	private static String archiveDirectoryPath = null;
	private static String localeCode = null;
	private static Character decimalSeparator = null;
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
	 * @return the decimalSeparator
	 */
	public static Character getDecimalSeparator() {
		return decimalSeparator;
	}

	/**
	 * @return the encoding
	 */
	public static String getEncoding() {
		return encoding;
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
	 * @param aDecimalSeparator the decimalSeparator
	 */
	public void setDecimalSeparator(Character aDecimalSeparator) {
		decimalSeparator = aDecimalSeparator;
	}

	/**
	 * @param aEncoding the encoding
	 */
	public void setEncoding(String aEncoding) {
		encoding = aEncoding;
	}
}
