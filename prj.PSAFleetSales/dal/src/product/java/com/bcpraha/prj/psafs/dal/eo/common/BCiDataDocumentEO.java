package com.bcpraha.prj.psafs.dal.eo.common;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.dal.eo.resource.BCcDocumentEO;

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
 * @version $Rev$
 */
public interface BCiDataDocumentEO extends BCiSortableEO {

	/**
	 * @return the dataDocumentId
	 */
	BCcDataId getDataDocumentId();

	/**
	 * @return the document
	 */
	BCcDocumentEO getDocument();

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
