package com.bcpraha.prj.psafs.bl.core.extsys.pv;

/**
 * <p>
 * Title: {@link BCcExternalPvConfiguration}
 * </p>
 * <p>
 * Description: External PV configuration implementation
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author d.priyanka
 * @date 22-11-2023 08:30
 */
public class BCcExternalPvConfiguration {

	/**
	 * Constructs {@link BCcExternalPvConfiguration}
	 */
	public BCcExternalPvConfiguration() {
	}

	// -----STATIC-----

	private static String peugeotSourcePath = null;
	private static String peugeotFilePattern = null;
	private static String peugeotArchivePath = null;
	private static String peugeotOutputPath = null;
	private static boolean peugeotDuplicateSimilarLcdv = false;
	private static String encoding = null;
	/**
	 * @return the peugeotSourcePath
	 */
	public static String getPeugeotSourcePath() {
		return peugeotSourcePath;
	}

	/**
	 * @param aPeugeotSourcePath the peugeotSourcePath
	 */
	public  void setPeugeotSourcePath(String aPeugeotSourcePath) {
		peugeotSourcePath = aPeugeotSourcePath;
	}

	/**
	 * @return the peugeotFilePattern
	 */
	public static String getPeugeotFilePattern() {
		return peugeotFilePattern;
	}

	/**
	 * @param aPeugeotFilePattern the peugeotFilePattern
	 */
	public  void setPeugeotFilePattern(String aPeugeotFilePattern) {
		peugeotFilePattern = aPeugeotFilePattern;
	}

	/**
	 * @return the peugeotArchivePath
	 */
	public static String getPeugeotArchivePath() {
		return peugeotArchivePath;
	}

	/**
	 * @param aPeugeotArchivePath the peugeotArchivePath
	 */
	public  void setPeugeotArchivePath(String aPeugeotArchivePath) {
		peugeotArchivePath = aPeugeotArchivePath;
	}

	/**
	 * @return the peugeotOutputPath
	 */
	public static String getPeugeotOutputPath() {
		return peugeotOutputPath;
	}

	/**
	 * @param aPeugeotOutputPath the peugeotOutputPath
	 */
	public  void setPeugeotOutputPath(String aPeugeotOutputPath) {
		peugeotOutputPath = aPeugeotOutputPath;
	}

	/**
	 * @return the peugeotDuplicateSimilarLcdv
	 */
	public  boolean isPeugeotDuplicateSimilarLcdv() {
		return peugeotDuplicateSimilarLcdv;
	}

	/**
	 * @param aPeugeotDuplicateSimilarLcdv the peugeotDuplicateSimilarLcdv
	 */
	public  void setPeugeotDuplicateSimilarLcdv(boolean aPeugeotDuplicateSimilarLcdv) {
		peugeotDuplicateSimilarLcdv = aPeugeotDuplicateSimilarLcdv;
	}

	/**
	 * @return the encoding
	 */
	public static String getEncoding() {
		return encoding;
	}

	/**
	 * @param aEncoding the encoding
	 */
	public  void setEncoding(String aEncoding) {
		encoding = aEncoding;
	}


}
