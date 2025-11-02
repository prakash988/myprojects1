package com.bcpraha.prj.psafs.bl.core.extsys.essor;

import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;

/**
 * <p>
 * Title: {@link BCcExternalEssorConfiguration}
 * </p>
 * <p>
 * Description: External ESSOR configuration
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
public class BCcExternalEssorConfiguration {

	// -----STATIC-----

	private static String peugeotSourcePath = null;
	private static String citroenSourcePath = null;
	private static String dsSourcePath = null;

	private static String peugeotFilePattern = null;
	private static String citroenFilePattern = null;
	private static String dsFilePattern = null;

	private static String archivePath = null;
	private static String encoding = null;
	private static String leadBytes = null;

	private static String delimiter = null;
	private static String lineBreak = null;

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
	 * Gets dsSourcePath
	 *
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
	 * Gets peugeotFilePattern
	 *
	 * @return peugeotFilePattern
	 */
	public static String getPeugeotFilePattern() {
		return peugeotFilePattern;
	}

	/**
	 * Gets citroenFilePattern
	 *
	 * @return citroenFilePattern
	 */
	public static String getCitroenFilePattern() {
		return citroenFilePattern;
	}

	/**
	 * Gets dsFilePattern
	 *
	 * @return dsFilePattern
	 */
	public static String getDsFilePattern() {
		return dsFilePattern;
	}

	/**
	 * Gets archivePath
	 *
	 * @return archivePath
	 */
	public static String getArchivePath() {
		return archivePath;
	}

	/**
	 * @param aMandant mandant to get file pattern for
	 * @return teh file pattern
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
	 * @return encoding
	 */
	public static String getEncoding() {
		return encoding;
	}

	/**
	 * @return lead bytes string
	 */
	public static String getLeadBytes() {
		return leadBytes;
	}

	/**
	 * @return lead bytes (array of 3 bytes)
	 */
	public static byte[] getLeadBytesArray() {

		String[] lbs = leadBytes.split(",", 3);
		byte[] bytes = new byte[3];
		for (int i = 0; i < 3; i++) {
			bytes[i] = (byte) Integer.parseInt(lbs[i], 16);
		}

		return bytes;
	}

	/**
	 * @return delimiter
	 */
	public static String getDelimiter() {
		return delimiter;
	}

	/**
	 * @return line break
	 */
	public static String getLineBreak() {
		return lineBreak;
	}

	/**
	 * @return copy email addresses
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
	 * Sets dsSourcePath
	 *
	 * @param aDsSourcePath dsSourcePath
	 */
	public void setDsSourcePath(String aDsSourcePath) {
		dsSourcePath = aDsSourcePath;
	}

	/**
	 * @param aPeugeotFilePattern pattern to set
	 */
	public void setPeugeotFilePattern(String aPeugeotFilePattern) {
		peugeotFilePattern = aPeugeotFilePattern;
	}

	/**
	 * @param aCitroenFilePattern pattern to set
	 */
	public void setCitroenFilePattern(String aCitroenFilePattern) {
		citroenFilePattern = aCitroenFilePattern;
	}

	/**
	 * @param aDsFilePattern pattern to set
	 */
	public void setDsFilePattern(String aDsFilePattern) {
		dsFilePattern = aDsFilePattern;
	}

	/**
	 * Sets archive path
	 *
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
	 * @param aLeadBytes the lead bytes string
	 */
	public void setLeadBytes(String aLeadBytes) {
		leadBytes = aLeadBytes;
	}

	/**
	 * @param aDelimiter the delimiter
	 */
	public void setDelimiter(String aDelimiter) {
		delimiter = aDelimiter;
	}

	/**
	 * @param aLineBreak the line break
	 */
	public void setLineBreak(String aLineBreak) {
		lineBreak = aLineBreak;
	}

	/**
	 * @param aCcEmailAddresses copy email addresses
	 */
	public void setCcEmailAddresses(String aCcEmailAddresses) {
		ccEmailAddresses = aCcEmailAddresses;
	}
}
