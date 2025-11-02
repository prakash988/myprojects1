package com.bcpraha.prj.psafs.bl.common.to.extsys;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;

/**
 * <p>
 * Title: {@link BCiExternalSystemLogSubItemOTO}
 * </p>
 * <p>
 * Description: External system log sub item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 19.03.2021 13:20
 */
@PlTO(idProperty = "externalSystemLogItemId")
@BlTO
public interface BCiExternalSystemLogSubItemOTO extends BCiOutputDataObject {

	/**
	 * Gets external system log item id.
	 *
	 * @return the external system log item id
	 */
	BCcDataId getExternalSystemLogItemId();

	/**
	 * Gets market name.
	 *
	 * @return the market name
	 */
	String getMarketName();

	/**
	 * Gets mandant.
	 *
	 * @return the mandant
	 */
	BCnMandant getMandant();

	/**
	 * Gets context code.
	 *
	 * @return the context code
	 */
	String getContextCode();

	/**
	 * Gets processed record count.
	 *
	 * @return the processed record count
	 */
	Integer getProcessedRecordCount();

	/**
	 * Gets inserted record count.
	 *
	 * @return the inserted record count
	 */
	Integer getInsertedRecordCount();

	/**
	 * Gets updated record count.
	 *
	 * @return the updated record count
	 */
	Integer getUpdatedRecordCount();

	/**
	 * Gets deleted record count.
	 *
	 * @return the deleted record count
	 */
	Integer getDeletedRecordCount();

	/**
	 * Gets failed record count.
	 *
	 * @return the failed record count
	 */
	Integer getFailedRecordCount();

	/**
	 * @return the has operation result flag
	 */
	Boolean getHasOperationResult();

}
