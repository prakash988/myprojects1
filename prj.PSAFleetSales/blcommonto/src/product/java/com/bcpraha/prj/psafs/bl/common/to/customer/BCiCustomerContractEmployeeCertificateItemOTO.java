package com.bcpraha.prj.psafs.bl.common.to.customer;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;

/**
 * <p>
 * Title: {@link BCiCustomerContractEmployeeCertificateItemOTO}
 * </p>
 * <p>
 * Description: Customer contract employee certificate item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2015 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @date 3.12.2015 16:14:04
 * @version $Rev: 496 $
 */
@PlTO(idProperty = "customerContractEmployeeCertificateId")
@BlTO
public interface BCiCustomerContractEmployeeCertificateItemOTO extends BCiOutputDataObject {

	/**
	 * @return the customerContractEmployeeCertificateId
	 */
	BCcDataId getCustomerContractEmployeeCertificateId();

	/**
	 * @return the customerContractId
	 */
	BCcDataId getCustomerContractId();

	/**
	 * @return the customerId
	 */
	BCcDataId getCustomerId();

	/**
	 * @return the certificateNumber
	 */
	String getCertificateNumber();

	/**
	 * @return the validUntil
	 */
	Date getValidUntil();

	/**
	 * @return the employeeName
	 */
	String getEmployeeName();

	/**
	 * @return the street
	 */
	String getStreet();

	/**
	 * @return the street number
	 */
	String getStreetNumber();

	/**
	 * @return the city
	 */
	String getCity();

	/**
	 * @return the zip
	 */
	String getZip();

	/**
	 * @return the generatedByUserName
	 */
	String getGeneratedByUserName();

	/**
	 * @return the generatedAt
	 */
	Date getGeneratedAt();

	/**
	 * @return the isUsed
	 */
	Boolean getIsUsed();

	/* Action securities */

	/**
	 * @return the permission level for customer contract employee certificate is used flag
	 *         modification
	 */
	BCnPermissionLevel getCustomerContractEmployeeCertificateIsUsedFlagModificationPermissionLevel();

}
