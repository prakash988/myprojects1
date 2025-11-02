package com.bcpraha.prj.psafs.bl.common.to.customer;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerContractExtensionType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerContractState;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;

/**
 * <p>
 * Title: {@link BCiCustomerContractItemOTO}
 * </p>
 * <p>
 * Description: Customer contract item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @date 13.2.2013 14:24:04
 * @version $Rev: 496 $
 */
@BlTO
@PlTO(idProperty = "customerContractId")
public interface BCiCustomerContractItemOTO extends BCiOutputDataObject {

	/**
	 * @return the customerContractId
	 */
	BCcDataId getCustomerContractId();
	
	/**
	 * @return the customerId
	 */
	BCcDataId getCustomerId();

	
	/**
	 * @return the businessCustomerNumber
	 */
	String getBusinessCustomerNumber();

	/**
	 * @return the customerName
	 */
	String getCustomerName();

	/**
	 * @return the dealerNumber
	 */
	String getDealerNumber();

	/**
	 * @return the dealerName
	 */
	String getDealerName();

	/**
	 * @return the responsibleSalesAreaUserName (KAM)
	 */
	String getResponsibleSalesAreaKamUserName();

	/**
	 * @return the responsibleSalesAreaUserName (B2B)
	 */
	String getResponsibleSalesAreaB2bUserName();

	/**
	 * @return the kamSalesAreaName
	 */
	String getKamSalesAreaName();
	
	/**
	 * @return the salesAreaName
	 */
	String getSalesAreaName();

	/**
	 * @return the contractTypeName
	 */
	String getContractTypeName();

	/**
	 * @return the contractState
	 */
	BCnCustomerContractState getContractState();

	/**
	 * @return the contractStateChangedByUserName
	 */
	String getContractStateChangedByUserName();

	/**
	 * @return the contractStateChangedAt
	 */
	Date getContractStateChangedAt();

	/**
	 * @return the validSince
	 */
	Date getValidSince();

	/**
	 * @return the validUntil
	 */
	Date getValidUntil();

	/**
	 * @return the contractExtensionType
	 */
	BCnCustomerContractExtensionType getContractExtensionType();

	/**
	 * @return the responsibleUserRole
	 */
	BCnUserRole getResponsibleUserRole();

	/**
	 * @return the carCount
	 */
	Integer getCarCount();
	
}
