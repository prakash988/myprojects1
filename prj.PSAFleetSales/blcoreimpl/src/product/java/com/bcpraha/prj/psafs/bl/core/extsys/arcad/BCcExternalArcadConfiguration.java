package com.bcpraha.prj.psafs.bl.core.extsys.arcad;

import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;

/**
 * <p>
 * Title: {@link BCcExternalArcadConfiguration}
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
public class BCcExternalArcadConfiguration {

	// -----STATIC-----

	private static String peugeotSourcePath = null;
	private static String citroenSourcePath = null;
	private static String dsSourcePath = null;

	private static String peugeotFilePattern = null;
	private static String citroenFilePattern = null;
	private static String dsFilePattern = null;

	private static String archivePath = null;
	private static String encoding = null;
	private static String ccEmailAddresses = null;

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
	 * @return peugeot file pattern
	 */
	public static String getPeugeotFilePattern() {
		return peugeotFilePattern;
	}

	/**
	 * @return citroen file pattern
	 */
	public static String getCitroenFilePattern() {
		return citroenFilePattern;
	}

	/**
	 * @return ds file pattern
	 */
	public static String getDsFilePattern() {
		return dsFilePattern;
	}

	/**
	 * @param aMandant mandant to get file pattern for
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
	 * @return cc email address
	 */
	public static String getCcEmailAddresses() {
		return ccEmailAddresses;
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
	 * @param aPeugeotFilePattern peugeot pattern
	 */
	public void setPeugeotFilePattern(String aPeugeotFilePattern) {
		peugeotFilePattern = aPeugeotFilePattern;
	}

	/**
	 * @param aCitroenFilePattern citroen file pattern
	 */
	public void setCitroenFilePattern(String aCitroenFilePattern) {
		citroenFilePattern = aCitroenFilePattern;
	}

	/**
	 * @param aDsFilePattern ds file pattern
	 */
	public void setDsFilePattern(String aDsFilePattern) {
		dsFilePattern = aDsFilePattern;
	}

	/**
	 * @param aArchivePath archive path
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
	 * @param aCcEmailAddresses cc email address
	 */
	public void setCcEmailAddresses(String aCcEmailAddresses) {
		ccEmailAddresses = aCcEmailAddresses;
	}
}
