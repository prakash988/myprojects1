package com.bcpraha.prj.psafs.bl.common.to.car;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarBonusApplicationState;

/**
 * <p>
 * Title: {@link BCiExternalCarItemOTO}
 * </p>
 * <p>
 * Description: External car item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 4/25/2019 6:33 AM
 */
@PlTO(idProperty = "externalCarId")
@BlTO
public interface BCiExternalCarItemOTO extends BCiOutputDataObject {

	/**
	 * @return the ExternalCarId
	 */
	BCcDataId getExternalCarId();

	/**
	 * @return the CarBonusApplicationId
	 */
	BCcDataId getCarBonusApplicationId();

	/**
	 * @return the ApplicationNumber
	 */
	String getApplicationNumber();

	/**
	 * @return the ApplicationState
	 */
	BCnCarBonusApplicationState getApplicationState();

	/**
	 * @return the customer contract typ name
	 */
	String getCustomerContractTypeName();

	/**
	 * @return the business customer number
	 */
	String getBusinessCustomerNumber();

	/**
	 * @return the customer name
	 */
	String getCustomerName();

	/**
	 * @return the OrderNumber
	 */
	String getOrderNumber();

	/**
	 * @return the OrderDate
	 */
	Date getOrderDate();

	/**
	 * @return the ProductionOrderNumber
	 */
	String getProductionOrderNumber();

	/**
	 * @return the SalesContractNumber
	 */
	String getSalesContractNumber();

	/**
	 * @return the SalesContractDate
	 */
	Date getSalesContractDate();

	/**
	 * @return the RegistrationDate
	 */
	Date getRegistrationDate();

	/**
	 * @return the Vin
	 */
	String getVin();

	/**
	 * @return the CarLineCode
	 */
	String getCarLineCode();

	/**
	 * @return the CarLineName
	 */
	String getCarLineName();

	/**
	 * @return the CarBodyCode
	 */
	String getCarBodyCode();

	/**
	 * @return the CarDesignCode
	 */
	String getCarDesignCode();

	/**
	 * @return the CarEngineType
	 */
	String getCarEngineType();

	/**
	 * @return the CarGearType
	 */
	String getCarGearType();

	/**
	 * @return the CarCountryCode
	 */
	String getCarCountryCode();

	/**
	 * @return the CarCustomerSegment
	 */
	String getCarCustomerSegment();

	/**
	 * @return the CarModelYear
	 */
	String getCarModelYear();

	/**
	 * @return the CarModelYearVersion
	 */
	String getCarModelYearVersion();

	/**
	 * @return the CarModelVersion
	 */
	String getCarModelVersion();

	/**
	 * @return the CarExternalEquipment
	 */
	String getCarExternalEquipment();

	/**
	 * @return the CarExternalEquipmentName
	 */
	String getCarExternalEquipmentName();

	/**
	 * @return the CarExternalColourCode
	 */
	String getCarExternalColourCode();

	/**
	 * @return the CarExternalColourName
	 */
	String getCarExternalColourName();

	/**
	 * @return the CarInternalEquipment
	 */
	String getCarInternalEquipment();

	/**
	 * @return the CarInternalEquipmentName
	 */
	String getCarInternalEquipmentName();

	/**
	 * @return the CarInternalColourCode
	 */
	String getCarInternalColourCode();

	/**
	 * @return the CarInternalColourName
	 */
	String getCarInternalColourName();

	/**
	 * @return the CarFuelCode
	 */
	String getCarFuelCode();

	/**
	 * @return the CarTaxCode
	 */
	String getCarTaxCode();

	/**
	 * @return the car utilization code
	 */
	String getCarUtilizationCode();

	/**
	 * @return the LcdvCode
	 */
	String getLcdvCode();

	/**
	 * @return the CarLicencePlate
	 */
	String getCarLicencePlate();

	/**
	 * @return the CustomerContractUsageType
	 */
	String getCustomerContractUsageType();

	/**
	 * @return the CustomerCareType
	 */
	String getCustomerCareType();

	/**
	 * @return the CustomerSalutationType
	 */
	String getCustomerSalutationType();

	/**
	 * @return the CustomerName1
	 */
	String getCustomerName1();

	/**
	 * @return the CustomerName2
	 */
	String getCustomerName2();

	/**
	 * @return the CustomerStreetAndNumber
	 */
	String getCustomerStreetAndNumber();

	/**
	 * @return the CustomerStreetAndNumber2
	 */
	String getCustomerStreetAndNumber2();

	/**
	 * @return the CustomerCity
	 */
	String getCustomerCity();

	/**
	 * @return the CustomerZip
	 */
	String getCustomerZip();

	/**
	 * @return the CustomerRegion
	 */
	String getCustomerRegion();

	/**
	 * @return the CustomerCountry
	 */
	String getCustomerCountry();

	/**
	 * @return the CustomerPhone
	 */
	String getCustomerPhone();

	/**
	 * @return the CustomerBirthday
	 */
	Date getCustomerBirthday();

	/**
	 * @return the DealerNumber
	 */
	String getDealerNumber();

	/**
	 * @return the DealerSubsidiaryNumber
	 */
	String getDealerSubsidiaryNumber();

	/**
	 * @return the SalesmanNumber
	 */
	String getSalesmanNumber();

	/**
	 * @return the ExportDate
	 */
	Date getExportDate();
}
