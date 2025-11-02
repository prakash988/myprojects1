package com.bcpraha.prj.psafs.bl.core.extsys.arcad;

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

	private static String actorDataSourcePath = null;
	private static String assigmentDataSourcePath = null;
	private static String webDacDataSourcePath = null;

	private static String actorFilePattern = null;
	private static String assignmentFilePattern = null;
	private static String webDacFilePattern = null;

	private static boolean useTempDir = false;
	private static boolean removeProcessedFile = false;
	private static String archivePath = null;
	private static String encoding = null;

	/**
	 * @return peugeot source path
	 */
	public static String getActorDataSourcePath() {
		return actorDataSourcePath;
	}

	/**
	 * @return citroen source path
	 */
	public static String getAssigmentDataSourcePath() {
		return assigmentDataSourcePath;
	}

	/**
	 * @return webDac data source path
	 */
	public static String getWebDacDataSourcePath() {
		return webDacDataSourcePath;
	}

	/**
	 * @return peugeot file pattern
	 */
	public static String getActorFilePattern() {
		return actorFilePattern;
	}

	/**
	 * @return citroen file pattern
	 */
	public static String getAssignmentFilePattern() {
		return assignmentFilePattern;
	}

	/**
	 * @return webDac file pattern
	 */
	public static String getWebDacFilePattern() {
		return webDacFilePattern;
	}

	/**
	 * @return the useTempDir
	 */
	public static boolean isUseTempDir() {
		return useTempDir;
	}

	/**
	 * @return the removeProcessedFile
	 */
	public static boolean isRemoveProcessedFile() {
		return removeProcessedFile;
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

	// -----NON STATIC-----

	/**
	 * @param aActorDataSourcePath path to set
	 */
	public void setActorDataSourcePath(String aActorDataSourcePath) {
		actorDataSourcePath = aActorDataSourcePath;
	}

	/**
	 * @param aAssigmentDataSourcePath the assigmentDataSourcePath
	 */
	public void setAssigmentDataSourcePath(String aAssigmentDataSourcePath) {
		assigmentDataSourcePath = aAssigmentDataSourcePath;
	}

	/**
	 * @param aWebDacDataSourcePath the webDacDataSourcePath
	 */
	public void setWebDacDataSourcePath(String aWebDacDataSourcePath) {
		webDacDataSourcePath = aWebDacDataSourcePath;
	}

	/**
	 * @param aActorFilePattern the actorFilePattern
	 */
	public void setActorFilePattern(String aActorFilePattern) {
		actorFilePattern = aActorFilePattern;
	}

	/**
	 * @param aAssignmentFilePattern the assignmentFilePattern
	 */
	public void setAssignmentFilePattern(String aAssignmentFilePattern) {
		assignmentFilePattern = aAssignmentFilePattern;
	}

	/**
	 * @param aWebDacFilePattern the webDacFilePattern
	 */
	public void setWebDacFilePattern(String aWebDacFilePattern) {
		webDacFilePattern = aWebDacFilePattern;
	}

	/**
	 * @param aUseTempDir the useTempDir
	 */
	public void setUseTempDir(boolean aUseTempDir) {
		useTempDir = aUseTempDir;
	}

	/**
	 * @param aRemoveProcessedFile the removeProcessedFile
	 */
	public void setRemoveProcessedFile(boolean aRemoveProcessedFile) {
		removeProcessedFile = aRemoveProcessedFile;
	}

	/**
	 * @param aArchivePath the archivePath
	 */
	public void setArchivePath(String aArchivePath) {
		archivePath = aArchivePath;
	}

	/**
	 * @param aEncoding the encoding
	 */
	public void setEncoding(String aEncoding) {
		encoding = aEncoding;
	}
}
