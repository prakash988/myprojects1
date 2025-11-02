package com.bcpraha.prj.psafs.bl.common.to.extsys;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemDataExportType;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemOperationType;

/**
 * <p>Title: {@link BCiExternalSystemLogItemOTO}</p>
 * <p>Description: External system log item OTO</p>
 * <p>Copyright: Copyright (c) 2014 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author roman.kunovsky
 * @date 30. 3. 2014 21:36:26
 * @version $Rev$
 *
 */
@PlTO
@BlTO
public interface BCiExternalSystemLogItemOTO extends BCiOutputDataObject {

	/**
	 * @return the externalSystemLogId
	 */
	BCcDataId getExternalSystemLogId();

	/**
	 * @return the externalSystemId
	 */
	BCcDataId getExternalSystemId();

	/**
	 * @return the operationType
	 */
	BCnExternalSystemOperationType getOperationType();

	/**
	 * @return the performedByUserName
	 */
	String getPerformedByUserName();

	/**
	 * @return the performedAt
	 */
	Date getPerformedAt();

	/**
	 * @return the dataExportType
	 */
	BCnExternalSystemDataExportType getDataExportType();

	/**
	 * @return the processedRecordCount
	 */
	Integer getProcessedRecordCount();

	/**
	 * @return the documentId
	 */
	BCcDataId getDocumentId();
	
}
