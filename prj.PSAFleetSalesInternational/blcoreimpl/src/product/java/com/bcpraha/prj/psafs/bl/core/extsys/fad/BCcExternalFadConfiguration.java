package com.bcpraha.prj.psafs.bl.core.extsys.fad;

/**
 * <p>
 * Title: {@link BCcExternalFadConfiguration}
 * </p>
 * <p>
 * Description: External Pad Configuration
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 27.02.2023 15:12
 */
public class BCcExternalFadConfiguration {

	// -----STATIC-----

	private static String opportunityIdentifiedDealsheetsInputPath = null;
	private static String referenceIdentifiedDealsheetsInputPath = null;
	private static boolean deleteImportedFiles = false;
	private static String outputPath = null;
	private static String tempDirectoryPath = null;
	private static String archiveDirectoryPath = null;
	private static String fileNamePattern = null;
	private static String zipFileNamePattern = null;

	/**
	 * @return the opportunityIdentifiedDealsheetsInputPath
	 */
	public static String getOpportunityIdentifiedDealsheetsInputPath() {
		return opportunityIdentifiedDealsheetsInputPath;
	}

	/**
	 * @return the referenceIdentifiedDealsheetsInputPath
	 */
	public static String getReferenceIdentifiedDealsheetsInputPath() {
		return referenceIdentifiedDealsheetsInputPath;
	}

	/**
	 * @return delete imported files
	 */
	public static boolean isDeleteImportedFiles() {
		return deleteImportedFiles;
	}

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
	 * @param aOpportunityIdentifiedDealsheetsInputPath the opportunityIdentifiedDealsheetsInputPath
	 */
	public void setOpportunityIdentifiedDealsheetsInputPath(String aOpportunityIdentifiedDealsheetsInputPath) {
		opportunityIdentifiedDealsheetsInputPath = aOpportunityIdentifiedDealsheetsInputPath;
	}

	/**
	 * @param aReferenceIdentifiedDealsheetsInputPath the referenceIdentifiedDealsheetsInputPath
	 */
	public void setReferenceIdentifiedDealsheetsInputPath(String aReferenceIdentifiedDealsheetsInputPath) {
		referenceIdentifiedDealsheetsInputPath = aReferenceIdentifiedDealsheetsInputPath;
	}

	/**
	 * @param aDeleteImportedFiles delete imported files
	 */
	public void setDeleteImportedFiles(boolean aDeleteImportedFiles) {
		deleteImportedFiles = aDeleteImportedFiles;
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
	 * @param aFileNamePattern the file name pattern
	 */
	public void setFileNamePattern(String aFileNamePattern) {
		fileNamePattern = aFileNamePattern;
	}

	/**
	 * @return file name pattern
	 */
	public static String getFileNamePattern() {
		return fileNamePattern;
	}

	/**
	 * @return zip file name pattern
	 */
	public static String getZipFileNamePattern() {
		return zipFileNamePattern;
	}

	/**
	 * @param aZipFileNamePattern zip file name pattern
	 */
	public void setZipFileNamePattern(String aZipFileNamePattern) {
		zipFileNamePattern = aZipFileNamePattern;
	}
}
