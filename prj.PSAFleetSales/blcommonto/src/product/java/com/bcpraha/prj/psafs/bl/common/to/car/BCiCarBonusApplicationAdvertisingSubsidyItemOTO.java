package com.bcpraha.prj.psafs.bl.common.to.car;

import java.math.BigDecimal;
import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarBonusApplicationAdvertisingSubsidyState;

/**
 * <p>
 * Title: {@link BCiCarBonusApplicationAdvertisingSubsidyItemOTO}
 * </p>
 * <p>
 * Description: Car bonus application advertising subsidy item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 22. 3. 2019 8:42:22
 */
@PlTO(idProperty = "carBonusApplicationId")
@BlTO
public interface BCiCarBonusApplicationAdvertisingSubsidyItemOTO extends BCiOutputDataObject {

	/**
	 * @return the carBonusApplicationId
	 */
	BCcDataId getCarBonusApplicationId();

	/**
	 * @return the customerId
	 */
	BCcDataId getCustomerId();

	/**
	 * @return the business customer number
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
	 * @return the applicationNumber
	 */
	String getApplicationNumber();

	/**
	 * @return the dealerNumberForCustomer
	 */
	String getDealerNumberForCustomer();

	/**
	 * @return the applicationState
	 */
	BCnCarBonusApplicationAdvertisingSubsidyState getApplicationAdvertisingSubsidyState();

	/**
	 * @return the applicationCreatedAt
	 */
	Date getApplicationCreatedAt();

	/**
	 * @return the applicationCreatedByUserName
	 */
	String getApplicationCreatedByUserName();

	/**
	 * @return the customerContractTypeName
	 */
	String getCustomerContractTypeName();

	/**
	 * @return the discount
	 */
	BigDecimal getDiscount();

	/**
	 * @return the bonus
	 */
	BigDecimal getBonus();

	/**
	 * @return the externalVin
	 */
	String getExternalVin();

	/**
	 * @return the externalLicencePlate
	 */
	String getExternalLicencePlate();

	/**
	 * @return the externalSalesContractDate
	 */
	Date getExternalSalesContractDate();

	/**
	 * @return the externalSalesContractNumber
	 */
	String getExternalSalesContractNumber();

	/**
	 * @return the externalRegistrationDate
	 */
	Date getExternalRegistrationDate();

	/**
	 * @return the externalCustomerName
	 */
	String getExternalCustomerName();

	/**
	 * @return the externalCarLineName
	 */
	String getExternalCarLineName();

	/**
	 * @return the amount
	 */
	BigDecimal getAmount();

	/**
	 * @return the paymentNumber
	 */
	String getPaymentNumber();

	/**
	 * @return the paymentDate
	 */
	Date getPaymentDate();

	/**
	 * @return the isMorePayments
	 */
	boolean isMorePayments();

}
