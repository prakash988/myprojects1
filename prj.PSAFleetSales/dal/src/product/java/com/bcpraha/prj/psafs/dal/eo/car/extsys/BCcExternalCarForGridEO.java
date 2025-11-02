package com.bcpraha.prj.psafs.dal.eo.car.extsys;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarBonusApplicationState;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.car.BCcCarBonusApplicationStateEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiMandantDependentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>Title: {@link BCcExternalCarForGridEO}</p>
 * <p>Description: The external car for grid EO</p>
 * <p>Copyright: Copyright (c) 2019 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 573 $
 * @date 25.4.2019 23:19:58
 */

@Entity
@Table(name = BCcgMetadata.V_EXTERNAL_CAR_FOR_GRID_ENTITY.ENTITY_NAME)
public class BCcExternalCarForGridEO extends BCcCommonEO implements BCiMandantDependentEO {

	@Id
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.EXTERNAL_CAR_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_EXTERNAL_CAR_FOR_GRID_ENTITY.EXTERNAL_CAR_ID_FIELD_NAME)
	private BCcDataId externalCarId;

	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = BCcgMetadata.V_EXTERNAL_CAR_FOR_GRID_ENTITY.MANDANT_ID_FIELD_NAME, nullable = false, insertable = false, updatable = false)
	private BCcMandantEO mandant;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.CAR_BONUS_APPLICATION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_EXTERNAL_CAR_FOR_GRID_ENTITY.CAR_BONUS_APPLICATION_ID_FIELD_NAME)
	private BCcDataId carBonusApplicationId;

	@Column(name = BCcgMetadata.V_EXTERNAL_CAR_FOR_GRID_ENTITY.APPLICATION_NUMBER_FIELD_NAME, insertable = false, updatable = false)
	private String applicationNumber;

	@Type(type = BCcCarBonusApplicationStateEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_EXTERNAL_CAR_FOR_GRID_ENTITY.APPLICATION_STATE_FIELD_NAME, insertable = false, updatable = false)
	private BCnCarBonusApplicationState applicationState;

	@Column(name = BCcgMetadata.V_EXTERNAL_CAR_FOR_GRID_ENTITY.ORDER_NUMBER_FIELD_NAME, insertable = false, updatable = false)
	private String orderNumber;

	@Column(name = BCcgMetadata.V_EXTERNAL_CAR_FOR_GRID_ENTITY.CONTRACT_TYPE_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String customerContractTypeName;

	@Column(name = BCcgMetadata.V_EXTERNAL_CAR_FOR_GRID_ENTITY.BUSINESS_CUSTOMER_NUMBER_FIELD_NAME, insertable = false, updatable = false)
	private String businessCustomerNumber;

	@Column(name = BCcgMetadata.V_EXTERNAL_CAR_FOR_GRID_ENTITY.CUSTOMER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String customerName;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_EXTERNAL_CAR_FOR_GRID_ENTITY.ORDER_DATE_FIELD_NAME, insertable = false, updatable = false)
	private Date orderDate;

	@Column(name = BCcgMetadata.V_EXTERNAL_CAR_FOR_GRID_ENTITY.PRODUCTION_ORDER_NUMBER_FIELD_NAME, insertable = false, updatable = false)
	private String productionOrderNumber;

	@Column(name = BCcgMetadata.V_EXTERNAL_CAR_FOR_GRID_ENTITY.SALES_CONTRACT_NUMBER_FIELD_NAME, insertable = false, updatable = false)
	private String salesContractNumber;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_EXTERNAL_CAR_FOR_GRID_ENTITY.SALES_CONTRACT_DATE_FIELD_NAME, insertable = false, updatable = false)
	private Date salesContractDate;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_EXTERNAL_CAR_FOR_GRID_ENTITY.REGISTRATION_DATE_FIELD_NAME, insertable = false, updatable = false)
	private Date registrationDate;

	@Column(name = BCcgMetadata.V_EXTERNAL_CAR_FOR_GRID_ENTITY.VIN_FIELD_NAME, insertable = false, updatable = false)
	private String vin;

	@Column(name = BCcgMetadata.V_EXTERNAL_CAR_FOR_GRID_ENTITY.CAR_LINE_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String carLineCode;

	@Column(name = BCcgMetadata.V_EXTERNAL_CAR_FOR_GRID_ENTITY.CAR_LINE_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String carLineName;

	@Column(name = BCcgMetadata.V_EXTERNAL_CAR_FOR_GRID_ENTITY.CAR_BODY_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String carBodyCode;

	@Column(name = BCcgMetadata.V_EXTERNAL_CAR_FOR_GRID_ENTITY.CAR_DESIGN_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String carDesignCode;

	@Column(name = BCcgMetadata.V_EXTERNAL_CAR_FOR_GRID_ENTITY.CAR_ENGINE_TYPE_FIELD_NAME, insertable = false, updatable = false)
	private String carEngineType;

	@Column(name = BCcgMetadata.V_EXTERNAL_CAR_FOR_GRID_ENTITY.CAR_GEAR_TYPE_FIELD_NAME, insertable = false, updatable = false)
	private String carGearType;

	@Column(name = BCcgMetadata.V_EXTERNAL_CAR_FOR_GRID_ENTITY.CAR_COUNTRY_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String carCountryCode;

	@Column(name = BCcgMetadata.V_EXTERNAL_CAR_FOR_GRID_ENTITY.CAR_CUSTOMER_SEGMENT_FIELD_NAME, insertable = false, updatable = false)
	private String carCustomerSegment;

	@Column(name = BCcgMetadata.V_EXTERNAL_CAR_FOR_GRID_ENTITY.CAR_MODEL_YEAR_FIELD_NAME, insertable = false, updatable = false)
	private String carModelYear;

	@Column(name = BCcgMetadata.V_EXTERNAL_CAR_FOR_GRID_ENTITY.CAR_MODEL_YEAR_VERSION_FIELD_NAME, insertable = false, updatable = false)
	private String carModelYearVersion;

	@Column(name = BCcgMetadata.V_EXTERNAL_CAR_FOR_GRID_ENTITY.CAR_MODEL_VERSION_FIELD_NAME, insertable = false, updatable = false)
	private String carModelVersion;

	@Column(name = BCcgMetadata.V_EXTERNAL_CAR_FOR_GRID_ENTITY.CAR_EXTERNAL_EQUIPMENT_FIELD_NAME, insertable = false, updatable = false)
	private String carExternalEquipment;

	@Column(name = BCcgMetadata.V_EXTERNAL_CAR_FOR_GRID_ENTITY.CAR_EXTERNAL_EQUIPMENT_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String carExternalEquipmentName;

	@Column(name = BCcgMetadata.V_EXTERNAL_CAR_FOR_GRID_ENTITY.CAR_EXTERNAL_COLOUR_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String carExternalColourCode;

	@Column(name = BCcgMetadata.V_EXTERNAL_CAR_FOR_GRID_ENTITY.CAR_EXTERNAL_COLOUR_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String carExternalColourName;

	@Column(name = BCcgMetadata.V_EXTERNAL_CAR_FOR_GRID_ENTITY.CAR_INTERNAL_EQUIPMENT_FIELD_NAME, insertable = false, updatable = false)
	private String carInternalEquipment;

	@Column(name = BCcgMetadata.V_EXTERNAL_CAR_FOR_GRID_ENTITY.CAR_INTERNAL_EQUIPMENT_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String carInternalEquipmentName;

	@Column(name = BCcgMetadata.V_EXTERNAL_CAR_FOR_GRID_ENTITY.CAR_INTERNAL_COLOUR_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String carInternalColourCode;

	@Column(name = BCcgMetadata.V_EXTERNAL_CAR_FOR_GRID_ENTITY.CAR_INTERNAL_COLOUR_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String carInternalColourName;

	@Column(name = BCcgMetadata.V_EXTERNAL_CAR_FOR_GRID_ENTITY.CAR_FUEL_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String carFuelCode;

	@Column(name = BCcgMetadata.V_EXTERNAL_CAR_FOR_GRID_ENTITY.CAR_TAX_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String carTaxCode;

	@Column(name = BCcgMetadata.V_EXTERNAL_CAR_FOR_GRID_ENTITY.CAR_UTILIZATION_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String carUtilizationCode;

	@Column(name = BCcgMetadata.V_EXTERNAL_CAR_FOR_GRID_ENTITY.LCDV_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String lcdvCode;

	@Column(name = BCcgMetadata.V_EXTERNAL_CAR_FOR_GRID_ENTITY.CAR_LICENCE_PLATE_FIELD_NAME, insertable = false, updatable = false)
	private String carLicencePlate;

	@Column(name = BCcgMetadata.V_EXTERNAL_CAR_FOR_GRID_ENTITY.CUSTOMER_CONTRACT_USAGE_TYPE_FIELD_NAME, insertable = false, updatable = false)
	private String customerContractUsageType;

	@Column(name = BCcgMetadata.V_EXTERNAL_CAR_FOR_GRID_ENTITY.CUSTOMER_CAR_TYPE_FIELD_NAME, insertable = false, updatable = false)
	private String customerCareType;

	@Column(name = BCcgMetadata.V_EXTERNAL_CAR_FOR_GRID_ENTITY.CUSTOMER_SALUTATION_TYPE_FIELD_NAME, insertable = false, updatable = false)
	private String customerSalutationType;

	@Column(name = BCcgMetadata.V_EXTERNAL_CAR_FOR_GRID_ENTITY.CUSTOMER_NAME_1_FIELD_NAME, insertable = false, updatable = false)
	private String customerName1;

	@Column(name = BCcgMetadata.V_EXTERNAL_CAR_FOR_GRID_ENTITY.CUSTOMER_NAME_2_FIELD_NAME, insertable = false, updatable = false)
	private String customerName2;

	@Column(name = BCcgMetadata.V_EXTERNAL_CAR_FOR_GRID_ENTITY.CUSTOMER_STREET_AND_NUMBER_FIELD_NAME, insertable = false, updatable = false)
	private String customerStreetAndNumber;

	@Column(name = BCcgMetadata.V_EXTERNAL_CAR_FOR_GRID_ENTITY.CUSTOMER_STREET_AND_NUMBER_2_FIELD_NAME, insertable = false, updatable = false)
	private String customerStreetAndNumber2;

	@Column(name = BCcgMetadata.V_EXTERNAL_CAR_FOR_GRID_ENTITY.CUSTOMER_CITY_FIELD_NAME, insertable = false, updatable = false)
	private String customerCity;

	@Column(name = BCcgMetadata.V_EXTERNAL_CAR_FOR_GRID_ENTITY.CUSTOMER_ZIP_FIELD_NAME, insertable = false, updatable = false)
	private String customerZip;

	@Column(name = BCcgMetadata.V_EXTERNAL_CAR_FOR_GRID_ENTITY.CUSTOMER_REGION_FIELD_NAME, insertable = false, updatable = false)
	private String customerRegion;

	@Column(name = BCcgMetadata.V_EXTERNAL_CAR_FOR_GRID_ENTITY.CUSTOMER_COUNTRY_FIELD_NAME, insertable = false, updatable = false)
	private String customerCountry;

	@Column(name = BCcgMetadata.V_EXTERNAL_CAR_FOR_GRID_ENTITY.CUSTOMER_PHONE_FIELD_NAME, insertable = false, updatable = false)
	private String customerPhone;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_EXTERNAL_CAR_FOR_GRID_ENTITY.CUSTOMER_BIRTHDAY_FIELD_NAME, insertable = false, updatable = false)
	private Date customerBirthday;

	@Column(name = BCcgMetadata.V_EXTERNAL_CAR_FOR_GRID_ENTITY.DEALER_NUMBER_FIELD_NAME, insertable = false, updatable = false)
	private String dealerNumber;

	@Column(name = BCcgMetadata.V_EXTERNAL_CAR_FOR_GRID_ENTITY.DEALER_SUBSIDIARY_NUMBER_FIELD_NAME, insertable = false, updatable = false)
	private String dealerSubsidiaryNumber;

	@Column(name = BCcgMetadata.V_EXTERNAL_CAR_FOR_GRID_ENTITY.SALESMAN_NUMBER_FIELD_NAME, insertable = false, updatable = false)
	private String salesmanNumber;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_EXTERNAL_CAR_FOR_GRID_ENTITY.EXPORT_DATE_FIELD_NAME, insertable = false, updatable = false)
	private Date exportDate;

	/**
	 * Constructs {@link BCcExternalCarForGridEO}
	 */
	public BCcExternalCarForGridEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getExternalCarId();
	}

	/**
	 * @return the externalCarId
	 */
	public BCcDataId getExternalCarId() {
		return externalCarId;
	}

	@Override
	public BCcMandantEO getMandant() {
		return mandant;
	}

	@Override
	public BCcDataId getMandantId() {
		if (mandant == null) {
			return null;
		}
		else {
			return mandant.getMandantId();
		}
	}

	/**
	 * @return the carBonusApplicationId
	 */
	public BCcDataId getCarBonusApplicationId() {
		return carBonusApplicationId;
	}

	/**
	 * @return the applicationNumber
	 */
	public String getApplicationNumber() {
		return applicationNumber;
	}

	/**
	 * @return the applicationState
	 */
	public BCnCarBonusApplicationState getApplicationState() {
		return applicationState;
	}

	/**
	 * @return the customerContractTypeName
	 */
	public String getCustomerContractTypeName() {
		return customerContractTypeName;
	}

	/**
	 * @return the businessCustomerNumber
	 */
	public String getBusinessCustomerNumber() {
		return businessCustomerNumber;
	}

	/**
	 * @return the customerName
	 */
	public String getCustomerName() {
		return customerName;
	}

	/**
	 * @return the orderNumber
	 */
	public String getOrderNumber() {
		return orderNumber;
	}

	/**
	 * @return the orderDate
	 */
	public Date getOrderDate() {
		return orderDate;
	}

	/**
	 * @return the productionOrderNumber
	 */
	public String getProductionOrderNumber() {
		return productionOrderNumber;
	}

	/**
	 * @return the salesContractNumber
	 */
	public String getSalesContractNumber() {
		return salesContractNumber;
	}

	/**
	 * @return the salesContractDate
	 */
	public Date getSalesContractDate() {
		return salesContractDate;
	}

	/**
	 * @return the registrationDate
	 */
	public Date getRegistrationDate() {
		return registrationDate;
	}

	/**
	 * @return the vin
	 */
	public String getVin() {
		return vin;
	}

	/**
	 * @return the carLineCode
	 */
	public String getCarLineCode() {
		return carLineCode;
	}

	/**
	 * @return the carLineName
	 */
	public String getCarLineName() {
		return carLineName;
	}

	/**
	 * @return the carBodyCode
	 */
	public String getCarBodyCode() {
		return carBodyCode;
	}

	/**
	 * @return the carDesignCode
	 */
	public String getCarDesignCode() {
		return carDesignCode;
	}

	/**
	 * @return the carEngineType
	 */
	public String getCarEngineType() {
		return carEngineType;
	}

	/**
	 * @return the carGearType
	 */
	public String getCarGearType() {
		return carGearType;
	}

	/**
	 * @return the carCountryCode
	 */
	public String getCarCountryCode() {
		return carCountryCode;
	}

	/**
	 * @return the carCustomerSegment
	 */
	public String getCarCustomerSegment() {
		return carCustomerSegment;
	}

	/**
	 * @return the carModelYear
	 */
	public String getCarModelYear() {
		return carModelYear;
	}

	/**
	 * @return the carModelYearVersion
	 */
	public String getCarModelYearVersion() {
		return carModelYearVersion;
	}

	/**
	 * @return the carModelVersion
	 */
	public String getCarModelVersion() {
		return carModelVersion;
	}

	/**
	 * @return the carExternalEquipment
	 */
	public String getCarExternalEquipment() {
		return carExternalEquipment;
	}

	/**
	 * @return the carExternalEquipmentName
	 */
	public String getCarExternalEquipmentName() {
		return carExternalEquipmentName;
	}

	/**
	 * @return the carExternalColourCode
	 */
	public String getCarExternalColourCode() {
		return carExternalColourCode;
	}

	/**
	 * @return the carExternalColourName
	 */
	public String getCarExternalColourName() {
		return carExternalColourName;
	}

	/**
	 * @return the carInternalEquipment
	 */
	public String getCarInternalEquipment() {
		return carInternalEquipment;
	}

	/**
	 * @return the carInternalEquipmentName
	 */
	public String getCarInternalEquipmentName() {
		return carInternalEquipmentName;
	}

	/**
	 * @return the carInternalColourCode
	 */
	public String getCarInternalColourCode() {
		return carInternalColourCode;
	}

	/**
	 * @return the carInternalColourName
	 */
	public String getCarInternalColourName() {
		return carInternalColourName;
	}

	/**
	 * @return the car fuel code
	 */
	public String getCarFuelCode() {
		return carFuelCode;
	}

	/**
	 * @return the car tax code
	 */
	public String getCarTaxCode() {
		return carTaxCode;
	}

	/**
	 * @return the car utilization code
	 */
	public String getCarUtilizationCode() {
		return carUtilizationCode;
	}

	/**
	 * @return the lcdvCode
	 */
	public String getLcdvCode() {
		return lcdvCode;
	}

	/**
	 * @return the carLicencePlate
	 */
	public String getCarLicencePlate() {
		return carLicencePlate;
	}

	/**
	 * @return the customerContractUsageType
	 */
	public String getCustomerContractUsageType() {
		return customerContractUsageType;
	}

	/**
	 * @return the customerCareType
	 */
	public String getCustomerCareType() {
		return customerCareType;
	}

	/**
	 * @return the customerSalutationType
	 */
	public String getCustomerSalutationType() {
		return customerSalutationType;
	}

	/**
	 * @return the customerName1
	 */
	public String getCustomerName1() {
		return customerName1;
	}

	/**
	 * @return the customerName2
	 */
	public String getCustomerName2() {
		return customerName2;
	}

	/**
	 * @return the customerStreetAndNumber
	 */
	public String getCustomerStreetAndNumber() {
		return customerStreetAndNumber;
	}

	/**
	 * @return the customerStreetAndNumber2
	 */
	public String getCustomerStreetAndNumber2() {
		return customerStreetAndNumber2;
	}

	/**
	 * @return the customerCity
	 */
	public String getCustomerCity() {
		return customerCity;
	}

	/**
	 * @return the customerZip
	 */
	public String getCustomerZip() {
		return customerZip;
	}

	/**
	 * @return the customerRegion
	 */
	public String getCustomerRegion() {
		return customerRegion;
	}

	/**
	 * @return the customerCountry
	 */
	public String getCustomerCountry() {
		return customerCountry;
	}

	/**
	 * @return the customerPhone
	 */
	public String getCustomerPhone() {
		return customerPhone;
	}

	/**
	 * @return the customerBirthday
	 */
	public Date getCustomerBirthday() {
		return customerBirthday;
	}

	/**
	 * @return the dealerNumber
	 */
	public String getDealerNumber() {
		return dealerNumber;
	}

	/**
	 * @return the dealerSubsidiaryNumber
	 */
	public String getDealerSubsidiaryNumber() {
		return dealerSubsidiaryNumber;
	}

	/**
	 * @return the salesmanNumber
	 */
	public String getSalesmanNumber() {
		return salesmanNumber;
	}

	/**
	 * @return the exportDate
	 */
	public Date getExportDate() {
		return exportDate;
	}
}
