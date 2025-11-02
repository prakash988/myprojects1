package com.bcpraha.prj.psafs.bl.common.to.car;

import java.math.BigDecimal;
import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarBonusApplicationState;

/**
 * <p>
 * Title: {@link BCiCarBonusApplicationItemOTO}
 * </p>
 * <p>
 * Description: Car bonus application item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 17. 3. 2014 9:51:22
 */
@PlTO(idProperty = "carBonusApplicationId")
@BlTO
public interface BCiCarBonusApplicationItemOTO extends BCiOutputDataObject {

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
	 * @return the responsible sales area KAM user name
	 */
	String getResponsibleSalesAreaKamUserName();

	/**
	 * @return the responsibleSalesAreaB2bUserName
	 */
	String getResponsibleSalesAreaB2bUserName();

	/**
	 * @return the total vehicle count
	 */
	Integer getTotalVehicleCount();

	/**
	 * @return the estimated total vehicle count
	 */
	Integer getEstimatedTotalVehicleCount();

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
	 * @return the applicationState
	 */
	BCnCarBonusApplicationState getApplicationState();

	/**
	 * @return application state changed by user name
	 */
	String getApplicationStateChangedByUserName();

	/**
	 * @return application state changed at
	 */
	Date getApplicationStateChangedAt();

	/**
	 * @return the applicationFaults
	 */
	String getApplicationFaults();

	/**
	 * @return the chargedBack
	 */
	boolean isChargedBack();

	/**
	 * @return application exported at
	 */
	Date getApplicationExportedAt();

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
	 * @return the salesContractDate
	 */
	Date getSalesContractDate();

	/**
	 * @return the salesContractDate
	 */
	Date getCurrentSalesContractDate();

	/**
	 * @return the orderNumber
	 */
	String getOrderNumber();

	/**
	 * @return the car model name
	 */
	String getCarModelName();

	/**
	 * @return the discount
	 */
	BigDecimal getDiscount();

	/**
	 * @return the bonus
	 */
	BigDecimal getBonus();

	/**
	 * @return the employeeCertificateNumber
	 */
	String getEmployeeCertificateNumber();

	/**
	 * @return the bankProductNumber
	 */
	String getBankProductNumber();

	/**
	 * @return financing provider name
	 */
	String getFinancingProviderName();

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
	 * @return the externalCarVersion
	 */
	String getExternalCarVersion();

	/**
	 * @return car fuel code
	 */
	String getExternalCarFuelCode();

	/**
	 * @return the externalCustomerContractUsageType
	 */
	String getExternalCustomerContractUsageType();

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
