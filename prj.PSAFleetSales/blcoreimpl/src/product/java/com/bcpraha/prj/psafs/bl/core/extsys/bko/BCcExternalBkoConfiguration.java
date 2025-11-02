package com.bcpraha.prj.psafs.bl.core.extsys.bko;

import com.healthmarketscience.jackcess.Database.FileFormat;

/**
 * <p>
 * Title: {@link BCcExternalBkoConfiguration}
 * </p>
 * <p>
 * Description: External BKO configuration implementation
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author jan.milota
 * @date 12. 2. 2014 12:28:55
 * @version $Rev$
 */
public class BCcExternalBkoConfiguration {

	// -----STATIC-----

	private static String templateName = null;
	private static String fileFormatString = null;
	private static FileFormat fileFormat = null;
	private static Integer dataChunkSize = null;

	/**
	 * @return ...
	 */
	public static String getTemplateName() {
		return templateName;
	}

	/**
	 * @return MS Access DB file format string
	 */
	public static String getFileFormatString() {
		return fileFormatString;
	}

	/**
	 * @return MS Access DB file format
	 */
	public static FileFormat getFileFormat() {

		if (fileFormat == null) {
			fileFormat = FileFormat.valueOf(fileFormatString);
		}
		return fileFormat;
	}

	/**
	 * @return data chunk size
	 */
	public static Integer getDataChunkSize() {
		return dataChunkSize;
	}

	// -----NON STATIC-----

	/**
	 * @param aTemplateName ...
	 */
	public void setTemplateName(String aTemplateName) {
		templateName = aTemplateName;
	}

	/**
	 * @param aFileFormatString MS Access DB file format
	 */
	public void setFileFormatString(String aFileFormatString) {
		fileFormatString = aFileFormatString;
	}

	/**
	 * @param aDataChunkSize data chunk size
	 */
	public void setDataChunkSize(Integer aDataChunkSize) {
		dataChunkSize = aDataChunkSize;
	}
}
