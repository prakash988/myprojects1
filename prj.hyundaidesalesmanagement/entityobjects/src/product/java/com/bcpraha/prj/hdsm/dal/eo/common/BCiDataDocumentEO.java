package com.bcpraha.prj.hdsm.dal.eo.common;

import com.bcpraha.prj.hdsm.dal.eo.document.BCcDokumentEO;

/**
 * <p>
 * Title: {@link BCiDataDocumentEO}
 * </p>
 * <p>
 * Description: Data document EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @date 7.10.2013 21:10:13
 * @version $Rev: 2386 $
 */
public interface BCiDataDocumentEO extends BCiSortableEO {

	/**
	 * @return the dataDocumentId
	 */
	Long getDataDocumentId();

	/**
	 * @return the document
	 */
	BCcDokumentEO getDocument();

	/**
	 * @return the keyword
	 */
	String getKeyword();

	/**
	 * @return the description
	 */
	String getDescription();

	/**
	 * @return Time stamp of the last change
	 */
	Long getChangeTimestamp();

}
