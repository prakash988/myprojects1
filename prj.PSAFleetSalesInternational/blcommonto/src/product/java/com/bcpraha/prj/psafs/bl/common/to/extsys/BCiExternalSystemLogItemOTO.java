package com.bcpraha.prj.psafs.bl.common.to.extsys;

import java.util.Date;
import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemOperationType;

/**
 * <p>Title: {@link BCiExternalSystemLogItemOTO}</p>
 * <p>Description: External system log item OTO</p>
 * <p>Copyright: Copyright (c) 2014 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 30. 3. 2014 21:36:26
 */
@PlTO
@BlTO
public interface BCiExternalSystemLogItemOTO extends BCiOutputDataObject {

	/**
	 * Gets external system log id.
	 *
	 * @return the externalSystemLogId
	 */
	BCcDataId getExternalSystemLogId();

	/**
	 * @return market names
	 */
	String getMarketNames();

	/**
	 * @return mandants
	 */
	String getMandants();

	/**
	 * Gets external system id.
	 *
	 * @return the externalSystemId
	 */
	BCcDataId getExternalSystemId();

	/**
	 * Gets external system code (represents type).
	 *
	 * @return the external system code (type)
	 */
	String getExternalSystemCode();

	/**
	 * Gets operation type.
	 *
	 * @return the operationType
	 */
	BCnExternalSystemOperationType getOperationType();

	/**
	 * Gets started at.
	 *
	 * @return started at
	 */
	Date getStartedAt();

	/**
	 * Gets performed by user name.
	 *
	 * @return the performedByUserName
	 */
	String getPerformedByUserName();

	/**
	 * Gets performed at.
	 *
	 * @return the performedAt
	 */
	Date getPerformedAt();

	/**
	 * Gets processed record count.
	 *
	 * @return the processedRecordCount
	 */
	Integer getProcessedRecordCount();

	/**
	 * Gets document id.
	 *
	 * @return the documentId
	 */
	BCcDataId getDocumentId();

	/**
	 * @return subitem list
	 */
	List<BCiExternalSystemLogSubItemOTO> getSubItemList();

}
