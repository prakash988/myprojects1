package com.bcpraha.prj.psafs.bl.common.to.car;

import java.math.BigDecimal;
import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarBonusApplicationState;

/**
 * <p>
 * Title: {@link BCiCarBonusApplicationExternalCarItemOTO}
 * </p>
 * <p>
 * Description: Car bonus application external car item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 18. 12. 2017 9:58:22
 */
@BlTO
public interface BCiCarBonusApplicationExternalCarItemOTO extends BCiOutputDataObject {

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
	 * @return the responsibleSalesAreaUserName (KAM)
	 */
	String getResponsibleSalesAreaKamUserName();

	/**
	 * @return the applicationNumber
	 */
	String getApplicationNumber();

	/**
	 * @return the applicationState
	 */
	BCnCarBonusApplicationState getApplicationState();

	/**
	 * @return the applicationCreatedAt
	 */
	Date getApplicationCreatedAt();

	/**
	 * @return the applicationCreatedByUserName
	 */
	String getApplicationCreatedByUserName();

	/**
	 * @return the applicationCreatedByUserIdent
	 */
	String getApplicationCreatedByUserIdent();

	/**
	 * @return the applicationCreatedByDealerNumber
	 */
	String getApplicationCreatedByDealerNumber();

	/**
	 * @return the applicationCreatedByDealerSalesArea
	 */
	String getApplicationCreatedByDealerSalesArea();

	/**
	 * @return the customerContractTypeName
	 */
	String getCustomerContractTypeName();

	/**
	 * @return the salesContractDate
	 */
	Date getSalesContractDate();

	/**
	 * @return the shortVin
	 */
	String getShortVin();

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

	/* External car data */

	/**
	 * @return the externalOrderNumber
	 */
	String getExternalOrderNumber();

	/**
	 * @return the externalOrderDate
	 */
	Date getExternalOrderDate();

	/**
	 * @return the externalProductionOrderNumber
	 */
	String getExternalProductionOrderNumber();

	/**
	 * @return the externalSalesContractNumber
	 */
	String getExternalSalesContractNumber();

	/**
	 * @return the externalSalesContractDate
	 */
	Date getExternalSalesContractDate();

	/**
	 * @return the externalRegistrationDate
	 */
	Date getExternalRegistrationDate();

	/**
	 * @return the externalVin
	 */
	String getExternalVin();

	/**
	 * @return the externalCarLineCode
	 */
	String getExternalCarLineCode();

	/**
	 * @return the externalCarLineName
	 */
	String getExternalCarLineName();

	/**
	 * @return the externalCarBodyCode
	 */
	String getExternalCarBodyCode();

	/**
	 * @return the externalCarDesignCode
	 */
	String getExternalCarDesignCode();

	/**
	 * @return the externalCarEngineType
	 */
	String getExternalCarEngineType();

	/**
	 * @return the externalCarGearType
	 */
	String getExternalCarGearType();

	/**
	 * @return the externalCarCountryCode
	 */
	String getExternalCarCountryCode();

	/**
	 * @return the externalCarCustomerSegment
	 */
	String getExternalCarCustomerSegment();

	/**
	 * @return the externalCarModelYear
	 */
	String getExternalCarModelYear();

	/**
	 * @return the externalCarModelYearVersion
	 */
	String getExternalCarModelYearVersion();

	/**
	 * @return the externalCarModelVersion
	 */
	String getExternalCarModelVersion();

	/**
	 * @return the externalCarExternalEquipment
	 */
	String getExternalCarExternalEquipment();

	/**
	 * @return the externalCarExternalEquipmentName
	 */
	String getExternalCarExternalEquipmentName();

	/**
	 * @return the externalCarExternalColourCode
	 */
	String getExternalCarExternalColourCode();

	/**
	 * @return the externalCarExternalColourName
	 */
	String getExternalCarExternalColourName();

	/**
	 * @return the externalCarInternalEquipment
	 */
	String getExternalCarInternalEquipment();

	/**
	 * @return the externalCarInternalEquipmentName
	 */
	String getExternalCarInternalEquipmentName();

	/**
	 * @return the externalCarInternalColourCode
	 */
	String getExternalCarInternalColourCode();

	/**
	 * @return the externalCarInternalColourName
	 */
	String getExternalCarInternalColourName();

	/**
	 * @return the externalCarLicencePlate
	 */
	String getExternalCarLicencePlate();

	/**
	 * @return external car fuel code
	 */
	String getExternalCarFuelCode();

	/**
	 * @return the externalCustomerContractUsageType
	 */
	String getExternalCustomerContractUsageType();

	/**
	 * @return the externalCustomerCareType
	 */
	String getExternalCustomerCareType();

	/**
	 * @return the externalCustomerSalutationType
	 */
	String getExternalCustomerSalutationType();

	/**
	 * @return the externalCustomerName1
	 */
	String getExternalCustomerName1();

	/**
	 * @return the externalCustomerName2
	 */
	String getExternalCustomerName2();

	/**
	 * @return the externalStreetAndNumber
	 */
	String getExternalStreetAndNumber();

	/**
	 * @return the externalStreetAndNumber2
	 */
	String getExternalStreetAndNumber2();

	/**
	 * @return the externalCity
	 */
	String getExternalCity();

	/**
	 * @return the externalZip
	 */
	String getExternalZip();

	/**
	 * @return the externalRegion
	 */
	String getExternalRegion();

	/**
	 * @return the externalCountry
	 */
	String getExternalCountry();

	/**
	 * @return the externalPhone
	 */
	String getExternalPhone();

	/**
	 * @return the externalBirthday
	 */
	Date getExternalBirthday();

	/**
	 * @return the externalDealerNumber
	 */
	String getExternalDealerNumber();

	/**
	 * @return the externalDealerSubsidiaryNumber
	 */
	String getExternalDealerSubsidiaryNumber();

	/**
	 * @return the externalSalesmanNumber
	 */
	String getExternalSalesmanNumber();

}
