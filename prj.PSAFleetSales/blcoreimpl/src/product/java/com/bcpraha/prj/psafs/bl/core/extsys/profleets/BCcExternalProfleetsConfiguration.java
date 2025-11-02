package com.bcpraha.prj.psafs.bl.core.extsys.profleets;

import java.util.Locale;

import org.apache.commons.lang3.StringUtils;

import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;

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

	private static String peugeotOutputPath = null;
	private static String citroenOutputPath = null;
	private static String dsOutputPath = null;
	private static String tempDirectoryPath = null;
	private static String archiveDirectoryPath = null;
	private static String localeCode = null;
	private static Character decimalSeparator = null;
	private static String encoding = null;

	private static String sftpHost = null;
	private static String sftpUserName = null;
	private static String sftpPassword = null;
	private static String sftpDir = null;

	/**
	 * @return is profleet export enabled
	 */
	public static boolean isProfleetDataExportEnabled() {
		return StringUtils.isNotEmpty(tempDirectoryPath);
	}

	/**
	 * @return value of the peugeotOutputPath
	 */
	public static String getPeugeotOutputPath() {
		return peugeotOutputPath;
	}

	/**
	 * @param aPeugeotOutputPath peugeotOutputPath
	 */
	public void setPeugeotOutputPath(String aPeugeotOutputPath) {
		peugeotOutputPath = aPeugeotOutputPath;
	}

	/**
	 * @return value of the citroenOutputPath
	 */
	public static String getCitroenOutputPath() {
		return citroenOutputPath;
	}

	/**
	 * @param aCitroenOutputPath citroenOutputPath
	 */
	public void setCitroenOutputPath(String aCitroenOutputPath) {
		citroenOutputPath = aCitroenOutputPath;
	}

	/**
	 * Gets dsOutputPath
	 *
	 * @return dsOutputPath
	 */
	public static String getDsOutputPath() {
		return dsOutputPath;
	}

	/**
	 * Sets dsOutputPath
	 *
	 * @param aDsOutputPath dsOutputPath
	 */
	public void setDsOutputPath(String aDsOutputPath) {
		dsOutputPath = aDsOutputPath;
	}

	/**
	 * @param aMandant mandant to get the output path for
	 * @return the output path
	 */
	public static String getOutputPathFor(BCnMandant aMandant) {

		if (BCnMandant.CITROEN.equals(aMandant)) {
			return getCitroenOutputPath();
		}
		else if (BCnMandant.PEUGEOT.equals(aMandant)) {
			return getPeugeotOutputPath();
		}
		else if (BCnMandant.DS.equals(aMandant)) {
			return getDsOutputPath();
		}
		else {
			throw new IllegalArgumentException("Unsupported mandant " + aMandant);
		}
	}

	/**
	 * @return value of the tempDirectoryPath
	 */
	public static String getTempDirectoryPath() {
		return tempDirectoryPath;
	}

	/**
	 * @param aTempDirectoryPath tempDirectoryPath
	 */
	public void setTempDirectoryPath(String aTempDirectoryPath) {
		tempDirectoryPath = aTempDirectoryPath;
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
	 * Gets decimalSeparator
	 *
	 * @return value of decimalSeparator
	 */
	public static Character getDecimalSeparator() {
		return decimalSeparator;
	}

	/**
	 * Sets decimalSeparator
	 *
	 * @param aDecimalSeparator decimalSeparator
	 */
	public void setDecimalSeparator(Character aDecimalSeparator) {
		decimalSeparator = aDecimalSeparator;
	}

	/**
	 * @return value of the encoding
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

	/**
	 * @return is sftp enabled
	 */
	public static boolean isSftpExportEnabled() {
		return StringUtils.isNotEmpty(sftpHost);
	}

	/**
	 * Gets sftpHost
	 *
	 * @return value of sftpHost
	 */
	public static String getSftpHost() {
		return sftpHost;
	}

	/**
	 * Sets sftpHost
	 *
	 * @param aSftpHost sftpHost
	 */
	public void setSftpHost(String aSftpHost) {
		sftpHost = aSftpHost;
	}

	/**
	 * Gets sftpUserName
	 *
	 * @return value of sftpUserName
	 */
	public static String getSftpUserName() {
		return sftpUserName;
	}

	/**
	 * Sets sftpUserName
	 *
	 * @param aSftpUserName sftpUserName
	 */
	public void setSftpUserName(String aSftpUserName) {
		sftpUserName = aSftpUserName;
	}

	/**
	 * Gets sftpPassword
	 *
	 * @return value of sftpPassword
	 */
	public static String getSftpPassword() {
		return sftpPassword;
	}

	/**
	 * Sets sftpPassword
	 *
	 * @param aSftpPassword sftpPassword
	 */
	public void setSftpPassword(String aSftpPassword) {
		sftpPassword = aSftpPassword;
	}

	/**
	 * Gets sftpDir
	 *
	 * @return value of sftpDir
	 */
	public static String getSftpDir() {
		return sftpDir;
	}

	/**
	 * Sets sftpDir
	 *
	 * @param aSftpDir sftpDir
	 */
	public void setSftpDir(String aSftpDir) {
		sftpDir = aSftpDir;
	}
}
