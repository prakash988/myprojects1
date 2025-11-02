package com.bcpraha.prj.psafs.bl.core.extsys.dialog;

import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;

/**
 * <p>
 * Title: {@link BCcExternalDialogConfiguration}
 * </p>
 * <p>
 * Description: External DIALOG configuration implementation
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jan.milota
 * @version $Rev$
 * @date 13. 2. 2014 13:19:24
 */
public class BCcExternalDialogConfiguration {

	/**
	 * Constructs {@link BCcExternalDialogConfiguration}
	 */
	public BCcExternalDialogConfiguration() {
	}

	// -----STATIC-----

	private static String peugeotSourcePath = null;
	private static String citroenSourcePath = null;
	private static String dsSourcePath = null;

	private static String peugeotFilePattern = null;
	private static String citroenFilePattern = null;
	private static String dsFilePattern = null;

	private static String peugeotArchivePath = null;
	private static String citroenArchivePath = null;
	private static String dsArchivePath = null;

	private static boolean peugeotDuplicateSimilarLcdv = false;
	private static boolean citroenDuplicateSimilarLcdv = false;
	private static boolean dsDuplicateSimilarLcdv = false;

	private static String encoding = null;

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
	 * @return encoding
	 */
	public static String getEncoding() {
		return encoding;
	}

	/**
	 * @param aMandant mandant to get the source path for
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
	 * @return the peugeotFilePattern
	 */
	public static String getPeugeotFilePattern() {
		return peugeotFilePattern;
	}

	/**
	 * @return the citroenFilePattern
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
	 * @param aMandant mandant to get the file pattern for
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
	 * @return the peugeotArchivePath
	 */
	public static String getPeugeotArchivePath() {
		return peugeotArchivePath;
	}

	/**
	 * @return the citroenArchivePath
	 */
	public static String getCitroenArchivePath() {
		return citroenArchivePath;
	}

	/**
	 * Gets dsArchivePath
	 *
	 * @return dsArchivePath
	 */
	public static String getDsArchivePath() {
		return dsArchivePath;
	}

	/**
	 * @param aMandant mandant to get the file pattern for
	 * @return the archive path
	 */
	public static String getArchivePathFor(BCnMandant aMandant) {

		if (BCnMandant.CITROEN.equals(aMandant)) {
			return getCitroenArchivePath();
		}
		else if (BCnMandant.PEUGEOT.equals(aMandant)) {
			return getPeugeotArchivePath();
		}
		else if (BCnMandant.DS.equals(aMandant)) {
			return getDsArchivePath();
		}
		else {
			throw new IllegalStateException("Unknown mandant " + aMandant);
		}
	}

	/**
	 * @return the peugeotDuplicateSimilarLcdv
	 */
	public static boolean isPeugeotDuplicateSimilarLcdv() {
		return peugeotDuplicateSimilarLcdv;
	}

	/**
	 * @return the citroenDuplicateSimilarLcdv
	 */
	public static boolean isCitroenDuplicateSimilarLcdv() {
		return citroenDuplicateSimilarLcdv;
	}

	/**
	 * @return the dsDuplicateSimilarLcdv
	 */
	public static boolean isDsDuplicateSimilarLcdv() {
		return dsDuplicateSimilarLcdv;
	}

	/**
	 * @param aMandant the mandant
	 * @return the duplicate similar LCDV
	 */
	public static boolean isDuplicateSimilarLcdvFor(BCnMandant aMandant) {

		if (BCnMandant.CITROEN.equals(aMandant)) {
			return isCitroenDuplicateSimilarLcdv();
		}
		else if (BCnMandant.PEUGEOT.equals(aMandant)) {
			return isPeugeotDuplicateSimilarLcdv();
		}
		else if (BCnMandant.DS.equals(aMandant)) {
			return isDsDuplicateSimilarLcdv();
		}
		else {
			throw new IllegalStateException("Unknown mandant " + aMandant);
		}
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
	 * @param aPeugeotFilePattern the peugeotFilePattern to set
	 */
	public void setPeugeotFilePattern(String aPeugeotFilePattern) {
		peugeotFilePattern = aPeugeotFilePattern;
	}

	/**
	 * @param aCitroenFilePattern the citroenFilePattern to set
	 */
	public void setCitroenFilePattern(String aCitroenFilePattern) {
		citroenFilePattern = aCitroenFilePattern;
	}

	/**
	 * Sets dsFilePattern
	 *
	 * @param aDsFilePattern dsFilePattern
	 */
	public void setDsFilePattern(String aDsFilePattern) {
		dsFilePattern = aDsFilePattern;
	}

	/**
	 * @param aPeugeotArchivePath the peugeotArchivePath to set
	 */
	public void setPeugeotArchivePath(String aPeugeotArchivePath) {
		peugeotArchivePath = aPeugeotArchivePath;
	}

	/**
	 * @param aCitroenArchivePath the citroenArchivePath to set
	 */
	public void setCitroenArchivePath(String aCitroenArchivePath) {
		citroenArchivePath = aCitroenArchivePath;
	}

	/**
	 * Sets dsArchivePath
	 *
	 * @param aDsArchivePath dsArchivePath
	 */
	public void setDsArchivePath(String aDsArchivePath) {
		dsArchivePath = aDsArchivePath;
	}

	/**
	 * @param aPeugeotDuplicateSimilarLcdv the peugeotDuplicateSimilarLcdv
	 */
	public void setPeugeotDuplicateSimilarLcdv(boolean aPeugeotDuplicateSimilarLcdv) {
		peugeotDuplicateSimilarLcdv = aPeugeotDuplicateSimilarLcdv;
	}

	/**
	 * @param aCitroenDuplicateSimilarLcdv the citroenDuplicateSimilarLcdv
	 */
	public void setCitroenDuplicateSimilarLcdv(boolean aCitroenDuplicateSimilarLcdv) {
		citroenDuplicateSimilarLcdv = aCitroenDuplicateSimilarLcdv;
	}

	/**
	 * @param aDsDuplicateSimilarLcdv the dsDuplicateSimilarLcdv
	 */
	public void setDsDuplicateSimilarLcdv(boolean aDsDuplicateSimilarLcdv) {
		dsDuplicateSimilarLcdv = aDsDuplicateSimilarLcdv;
	}

	/**
	 * @param aEncoding the encoding string
	 */
	public void setEncoding(String aEncoding) {
		encoding = aEncoding;
	}
}
