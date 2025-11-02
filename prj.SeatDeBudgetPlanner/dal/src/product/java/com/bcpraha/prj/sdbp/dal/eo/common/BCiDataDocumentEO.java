package com.bcpraha.prj.sdbp.dal.eo.common;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdbp.dal.eo.resource.BCcDocumentEO;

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
 * @version $Rev: 375 $
 */
public interface BCiDataDocumentEO {

	/**
	 * @return the dataDocumentId
	 */
	BCcDataId getDataDocumentId();

	/**
	 * @return the document
	 */
	BCcDocumentEO getDocument();

	/**
	 * @return the description
	 */
	String getDescription();

	/**
	 * @return Time stamp of the last change
	 */
	Long getChangeTimestamp();

}
