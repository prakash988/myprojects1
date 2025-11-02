package com.bcpraha.prj.psafs.bl.core.extsys.sso;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;

/**
 * <p>
 * Title: {@link BCcExternalPsaSsoConfiguration}
 * </p>
 * <p>
 * Description: External PSA SSO configuration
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
 * @date 12. 12. 2013 10:47:31
 */
public class BCcExternalPsaSsoConfiguration {

	// -----STATIC-----

	private static String peugeotSourcePath = null;
	private static String citroenSourcePath = null;
	private static String dsSourcePath = null;

	private static String peugeotFilePattern = null;
	private static String citroenFilePattern = null;
	private static String dsFilePattern = null;

	private static String archivePath = null;
	private static String encoding = null;
	private static int sheetIndex = 0;

	private static String ccEmailAddresses = null;
	private static Set<String> permanentSsoUserIdentSet = Collections.emptySet();

	/**
	 * @return peugeot source path
	 */
	public static String getPeugeotSourcePath() {
		return peugeotSourcePath;
	}

	/**
	 * @return citroen source path
	 */
	public static String getCitroenSourcePath() {
		return citroenSourcePath;
	}

	/**
	 * @return dsSourcePath
	 */
	public static String getDsSourcePath() {
		return dsSourcePath;
	}

	/**
	 * @param aMandant mandant to get SP for
	 * @return the source path
	 */
	public static String getSourcePathFor(BCnMandant aMandant) {

		if (BCnMandant.CITROEN.equals(aMandant)) {
			return getCitroenSourcePath();
		}
		else if (BCnMandant.PEUGEOT.equals(aMandant)) {
			return getPeugeotSourcePath();
		}
		else if (BCnMandant.DS.equals(aMandant)) {
			return getDsSourcePath();
		}
		else {
			throw new IllegalArgumentException("Unsupported mandant " + aMandant);
		}
	}

	/**
	 * @return peugeotFilePattern
	 */
	public static String getPeugeotFilePattern() {
		return peugeotFilePattern;
	}

	/**
	 * @return citroenFilePattern
	 */
	public static String getCitroenFilePattern() {
		return citroenFilePattern;
	}

	/**
	 * @return dsFilePattern
	 */
	public static String getDsFilePattern() {
		return dsFilePattern;
	}

	/**
	 * @param aMandant mandant to get SP for
	 * @return the file pattern
	 */
	public static String getFilePatternFor(BCnMandant aMandant) {

		if (BCnMandant.CITROEN.equals(aMandant)) {
			return getCitroenFilePattern();
		}
		else if (BCnMandant.PEUGEOT.equals(aMandant)) {
			return getPeugeotFilePattern();
		}
		else if (BCnMandant.DS.equals(aMandant)) {
			return getDsFilePattern();
		}
		else {
			throw new IllegalArgumentException("Unsupported mandant " + aMandant);
		}
	}

	/**
	 * @return archivePath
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
	 * @return copy email addresses
	 */
	public static String getCcEmailAddresses() {
		return ccEmailAddresses;
	}

	/**
	 * @return permanent user ident set
	 */
	public static Set<String> getPermanentSsoUserIdentSet() {
		return permanentSsoUserIdentSet;
	}

	// -----NON STATIC-----

	/**
	 * @param aPeugeotSourcePath path to set
	 */
	public void setPeugeotSourcePath(String aPeugeotSourcePath) {
		peugeotSourcePath = aPeugeotSourcePath;
	}

	/**
	 * @param aCitroenSourcePath path to set
	 */
	public void setCitroenSourcePath(String aCitroenSourcePath) {
		citroenSourcePath = aCitroenSourcePath;
	}

	/**
	 * @param aDsSourcePath dsSourcePath
	 */
	public void setDsSourcePath(String aDsSourcePath) {
		dsSourcePath = aDsSourcePath;
	}

	/**
	 * @param aPeugeotFilePattern peugeotFilePattern
	 */
	public void setPeugeotFilePattern(String aPeugeotFilePattern) {
		peugeotFilePattern = aPeugeotFilePattern;
	}

	/**
	 * @param aCitroenFilePattern citroenFilePattern
	 */
	public void setCitroenFilePattern(String aCitroenFilePattern) {
		citroenFilePattern = aCitroenFilePattern;
	}

	/**
	 * @param aDsFilePattern dsFilePattern
	 */
	public void setDsFilePattern(String aDsFilePattern) {
		dsFilePattern = aDsFilePattern;
	}

	/**
	 * @param aArchivePath archivePath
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
	 * @param aCcEmailAddresses copy email addresses
	 */
	public void setCcEmailAddresses(String aCcEmailAddresses) {
		ccEmailAddresses = aCcEmailAddresses;
	}

	/**
	 * @param aPermanentUsers permanent users
	 */
	public void setPermanentUsers(String aPermanentUsers) {
		String[] array = aPermanentUsers.split(",");
		permanentSsoUserIdentSet = new HashSet<>(Arrays.asList(array));
	}
}
