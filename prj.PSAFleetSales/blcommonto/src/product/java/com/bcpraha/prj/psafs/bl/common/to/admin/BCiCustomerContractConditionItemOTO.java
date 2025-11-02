package com.bcpraha.prj.psafs.bl.common.to.admin;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiCustomerContractConditionItemOTO}
 * </p>
 * <p>
 * Description: customer contract condition item
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 8/13/2019 1:34 PM
 */
@PlTO(idProperty = "customerContractConditionId")
@BlTO
public interface BCiCustomerContractConditionItemOTO extends BCiOutputDataObject {

	/**
	 * @return the customerContractConditionId
	 */
	BCcDataId getCustomerContractConditionId();

	/**
	 * @return the name of the customer contract type
	 */
	String getCustomerContractTypeName();

	/**
	 * @return the car model set code
	 */
	String getCarModelSetCode();

	/**
	 * @return the name of the car model set
	 */
	String getCarModelSetName();

	/**
	 * @return is active
	 */
	boolean isActive();

	/**
	 * @return the valid since
	 */
	Date getValidSince();

	/**
	 * @return the valid until
	 */
	Date getValidUntil();

	/**
	 * @return the car model count
	 */
	Integer getCarModelCount();

	/**
	 * @return the created at
	 */
	Date getCreatedAt();

	/**
	 * @return the created by user name
	 */
	String getCreatedByUserName();

	/**
	 * @return teh document name
	 */
	String getDocumentName();

	/**
	 * @return the document id
	 */
	BCcDataId getDocumentId();

	/**
	 * @return the customer contract count
	 */
	Integer getCustomerContractCount();

	/**
	 * @return the car bonus application count
	 */
	Integer getCarBonusApplicationCount();

}
