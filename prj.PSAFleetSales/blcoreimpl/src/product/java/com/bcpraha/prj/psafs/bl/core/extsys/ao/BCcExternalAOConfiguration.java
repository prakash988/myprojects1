package com.bcpraha.prj.psafs.bl.core.extsys.ao;

import java.util.Collections;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.apache.commons.lang3.StringUtils;

import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemFilterType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;

/**
 * <p>
 * Title: {@link BCcExternalAOConfiguration}
 * </p>
 * <p>
 * Description: External AO configuration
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
public class BCcExternalAOConfiguration {

	/* Common */
	private static String peugeotInputPath = null;
	private static String citroenInputPath = null;
	private static String dsInputPath = null;
	private static String peugeotFilePrefix = null;
	private static String citroenFilePrefix = null;
	private static String dsFilePrefix = null;
	private static String archiveDirectoryPath = null;
	private static String localeCode = null;
	private static String encoding = null;

	/* Data filter */
	private static BCnExternalSystemFilterType peugeotCarLinePrefixFilterType = null;
	private static String peugeotCarLinePrefixes = null;
	private static BCnExternalSystemFilterType citroenCarLinePrefixFilterType = null;
	private static String citroenCarLinePrefixes = null;
	private static BCnExternalSystemFilterType dsCarLinePrefixFilterType = null;
	private static String dsCarLinePrefixes = null;

	/* SFTP */
	private static String sftpHost = null;
	private static String sftpUserName = null;
	private static String sftpPassword = null;
	private static String sftpPeugeotPath = null;
	private static String sftpCitroenPath = null;
	private static String sftpDsPath = null;

	/**
	 * Gets peugeotInputPath
	 *
	 * @return value of peugeotInputPath
	 */
	public static String getPeugeotInputPath() {
		return peugeotInputPath;
	}

	/**
	 * Sets peugeotInputPath
	 *
	 * @param aPeugeotInputPath peugeotInputPath
	 */
	public void setPeugeotInputPath(String aPeugeotInputPath) {
		peugeotInputPath = aPeugeotInputPath;
	}

	/**
	 * Gets citroenInputPath
	 *
	 * @return value of citroenInputPath
	 */
	public static String getCitroenInputPath() {
		return citroenInputPath;
	}

	/**
	 * Sets citroenInputPath
	 *
	 * @param aCitroenInputPath citroenInputPath
	 */
	public void setCitroenInputPath(String aCitroenInputPath) {
		citroenInputPath = aCitroenInputPath;
	}

	/**
	 * Gets dsInputPath
	 *
	 * @return dsInputPath
	 */
	public static String getDsInputPath() {
		return dsInputPath;
	}

	/**
	 * Sets dsInputPath
	 *
	 * @param aDsInputPath dsInputPath
	 */
	public void setDsInputPath(String aDsInputPath) {
		dsInputPath = aDsInputPath;
	}

	/**
	 * Ges input path
	 *
	 * @param aMandant mandant
	 * @return input path for mandant
	 */
	public static String getInputPathForMandant(BCnMandant aMandant) {

		if (BCnMandant.PEUGEOT.equals(aMandant)) {
			return getPeugeotInputPath();
		}
		if (BCnMandant.CITROEN.equals(aMandant)) {
			return getCitroenInputPath();
		}
		if (BCnMandant.DS.equals(aMandant)) {
			return getDsInputPath();
		}
		else {
			throw new IllegalArgumentException("Unsupported mandant " + aMandant);
		}

	}

	/**
	 * Gets peugeotFilePrefix
	 *
	 * @return value of peugeotFilePrefix
	 */
	public static String getPeugeotFilePrefix() {
		return peugeotFilePrefix;
	}

	/**
	 * Sets peugeotFilePrefix
	 *
	 * @param aPeugeotFilePrefix peugeotFilePrefix
	 */
	public void setPeugeotFilePrefix(String aPeugeotFilePrefix) {
		peugeotFilePrefix = aPeugeotFilePrefix;
	}

	/**
	 * Gets citroenFilePrefix
	 *
	 * @return value of citroenFilePrefix
	 */
	public static String getCitroenFilePrefix() {
		return citroenFilePrefix;
	}

	/**
	 * Sets citroenFilePrefix
	 *
	 * @param aCitroenFilePrefix citroenFilePrefix
	 */
	public void setCitroenFilePrefix(String aCitroenFilePrefix) {
		citroenFilePrefix = aCitroenFilePrefix;
	}

	/**
	 * Gets dsFilePrefix
	 *
	 * @return dsFilePrefix
	 */
	public static String getDsFilePrefix() {
		return dsFilePrefix;
	}

	/**
	 * Sets dsFilePrefix
	 *
	 * @param aDsFilePrefix dsFilePrefix
	 */
	public void setDsFilePrefix(String aDsFilePrefix) {
		dsFilePrefix = aDsFilePrefix;
	}

	/**
	 * Ges file prefix
	 *
	 * @param aMandant mandant
	 * @return input path for mandant
	 */
	public static String getFilePrefixForMandant(BCnMandant aMandant) {

		if (BCnMandant.PEUGEOT.equals(aMandant)) {
			return getPeugeotFilePrefix();
		}
		if (BCnMandant.CITROEN.equals(aMandant)) {
			return getCitroenFilePrefix();
		}
		if (BCnMandant.DS.equals(aMandant)) {
			return getDsFilePrefix();
		}
		else {
			throw new IllegalArgumentException("Unsupported mandant " + aMandant);
		}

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
	 * Gets localeCode
	 *
	 * @return value of localeCode
	 */
	public static String getLocaleCode() {
		return localeCode;
	}

	/**
	 * Sets localeCode
	 *
	 * @param aLocaleCode localeCode
	 */
	public void setLocaleCode(String aLocaleCode) {
		localeCode = aLocaleCode;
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

	/* Filter */

	/**
	 * Gets peugeotCarLinePrefixFilterType
	 *
	 * @return peugeotCarLinePrefixFilterType
	 */
	public static BCnExternalSystemFilterType getPeugeotCarLinePrefixFilterType() {
		return peugeotCarLinePrefixFilterType;
	}

	/**
	 * Sets peugeotCarLinePrefixFilterType
	 *
	 * @param aPeugeotCarLinePrefixFilterType peugeotCarLinePrefixFilterType
	 */
	public void setPeugeotCarLinePrefixFilterType(BCnExternalSystemFilterType aPeugeotCarLinePrefixFilterType) {
		peugeotCarLinePrefixFilterType = aPeugeotCarLinePrefixFilterType;
	}

	/**
	 * Sets peugeotCarLinePrefixes
	 *
	 * @param aPeugeotCarLinePrefixes peugeotCarLinePrefixes
	 */
	public void setPeugeotCarLinePrefixes(String aPeugeotCarLinePrefixes) {
		peugeotCarLinePrefixes = aPeugeotCarLinePrefixes;
	}

	/**
	 * Sets citroenCarLinePrefixFilterType
	 *
	 * @param aCitroenCarLinePrefixFilterType citroenCarLinePrefixFilterType
	 */
	public void setCitroenCarLinePrefixFilterType(BCnExternalSystemFilterType aCitroenCarLinePrefixFilterType) {
		citroenCarLinePrefixFilterType = aCitroenCarLinePrefixFilterType;
	}

	/**
	 * Gets citroenCarLinePrefixFilterType
	 *
	 * @return citroenCarLinePrefixFilterType
	 */
	public static BCnExternalSystemFilterType getCitroenCarLinePrefixFilterType() {
		return citroenCarLinePrefixFilterType;
	}

	/**
	 * Sets citroenCarLinePrefixes
	 *
	 * @param aCitroenCarLinePrefixes citroenCarLinePrefixes
	 */
	public void setCitroenCarLinePrefixes(String aCitroenCarLinePrefixes) {
		citroenCarLinePrefixes = aCitroenCarLinePrefixes;
	}

	/**
	 * Sets dsCarLinePrefixFilterType
	 *
	 * @param aDsCarLinePrefixFilterType dsCarLinePrefixFilterType
	 */
	public void setDsCarLinePrefixFilterType(BCnExternalSystemFilterType aDsCarLinePrefixFilterType) {
		dsCarLinePrefixFilterType = aDsCarLinePrefixFilterType;
	}

	/**
	 * Gets dsCarLinePrefixFilterType
	 *
	 * @return dsCarLinePrefixFilterType
	 */
	public static BCnExternalSystemFilterType getDsCarLinePrefixFilterType() {
		return dsCarLinePrefixFilterType;
	}

	/**
	 * Sets dsCarLinePrefixes
	 *
	 * @param aDsCarLinePrefixes dsCarLinePrefixes
	 */
	public void setDsCarLinePrefixes(String aDsCarLinePrefixes) {
		dsCarLinePrefixes = aDsCarLinePrefixes;
	}

	/**
	 * Ges file prefix
	 *
	 * @param aMandant mandant
	 * @return input path for mandant
	 */
	public static BCnExternalSystemFilterType getCarLinePrefixFilterTypeForMandant(BCnMandant aMandant) {

		if (BCnMandant.PEUGEOT.equals(aMandant)) {
			return getPeugeotCarLinePrefixFilterType();
		}
		if (BCnMandant.CITROEN.equals(aMandant)) {
			return getCitroenCarLinePrefixFilterType();
		}
		if (BCnMandant.DS.equals(aMandant)) {
			return getDsCarLinePrefixFilterType();
		}
		else {
			throw new IllegalArgumentException("Unsupported mandant " + aMandant);
		}

	}

	/**
	 * Gets the car line prefixes for particular mandant
	 *
	 * @param aMandant the mandant
	 * @return the car line prefixes
	 */
	public static Set<String> getCarLinePrefixSetForMandant(BCnMandant aMandant) {

		if (BCnMandant.PEUGEOT.equals(aMandant)) {
			return createCarLinePrefixSet(peugeotCarLinePrefixes);
		}
		if (BCnMandant.CITROEN.equals(aMandant)) {
			return createCarLinePrefixSet(citroenCarLinePrefixes);
		}
		if (BCnMandant.DS.equals(aMandant)) {
			return createCarLinePrefixSet(dsCarLinePrefixes);
		}
		else {
			throw new IllegalArgumentException("Unsupported mandant " + aMandant);
		}

	}

	/* SFTP */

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
	 * @return is sftp enabled
	 */
	public static boolean isSftpEnabled() {
		return StringUtils.isNotEmpty(sftpHost);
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
	 * Gets sftpCitroenPath
	 *
	 * @return value of sftpCitroenPath
	 */
	public static String getSftpCitroenPath() {
		return sftpCitroenPath;
	}

	/**
	 * Sets sftpCitroenPath
	 *
	 * @param aSftpCitroenPath sftpCitroenPath
	 */
	public void setSftpCitroenPath(String aSftpCitroenPath) {
		sftpCitroenPath = aSftpCitroenPath;
	}

	/**
	 * Gets sftpPeugeotPath
	 *
	 * @return value of sftpPeugeotPath
	 */
	public static String getSftpPeugeotPath() {
		return sftpPeugeotPath;
	}

	/**
	 * Sets sftpPeugeotPath
	 *
	 * @param aSftpPeugeotPath sftpPeugeotPath
	 */
	public void setSftpPeugeotPath(String aSftpPeugeotPath) {
		sftpPeugeotPath = aSftpPeugeotPath;
	}

	/**
	 * Gets sftpDsPath
	 *
	 * @return sftpDsPath
	 */
	public static String getSftpDsPath() {
		return sftpDsPath;
	}

	/**
	 * Sets sftpDsPath
	 *
	 * @param aSftpDsPath sftpDsPath
	 */
	public void setSftpDsPath(String aSftpDsPath) {
		sftpDsPath = aSftpDsPath;
	}

	/**
	 * Gets sftp path for mandant
	 *
	 * @param aMandant the mandant
	 * @return sftp path for mandant
	 */
	public static String getSftpPathForMandant(BCnMandant aMandant) {
		if (BCnMandant.PEUGEOT.equals(aMandant)) {
			return getSftpPeugeotPath();
		}
		if (BCnMandant.CITROEN.equals(aMandant)) {
			return getSftpCitroenPath();
		}
		if (BCnMandant.DS.equals(aMandant)) {
			return getSftpDsPath();
		}
		else {
			throw new IllegalArgumentException("Unsupported mandant " + aMandant);
		}
	}

	/* Support */

	private static Set<String> createCarLinePrefixSet(String aCarLinePrefixes) {
		if (StringUtils.isEmpty(aCarLinePrefixes)) {
			return Collections.emptySet();
		}
		else {
			return Stream.of(StringUtils.split(aCarLinePrefixes, ",")).collect(Collectors.toUnmodifiableSet());
		}
	}
}
