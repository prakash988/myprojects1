package com.bcpraha.prj.hdsm.common.to.common;

import com.bcpraha.common.common.datamng.BCiSmartDataObject;
import com.bcpraha.prj.hdsm.bl.common.common.BCnAdminInternAllClassification;

/**
 * <p>
 * Title: {@link BCiCommonSimpleCommentInfoTO}
 * </p>
 * <p>
 * Description: Common values for comments
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth.valappil
 * @date 06-06-2023 12:10
 */
public interface BCiCommonSimpleCommentInfoTO <Doc extends BCiCommonLongAndStringTO> extends BCiSmartDataObject {

	/**
	 * @return the unique identifier of the comment
	 */
	Long getIdBemerkung();

	/**
	 * @return the comment
	 */
	String getBemerkung();

	/**
	 * @return the visibility (I/V/A)
	 */
	BCnAdminInternAllClassification getWerKannSehen();

	/**
	 * @return attached document
	 */
	Doc getDocument();

}
