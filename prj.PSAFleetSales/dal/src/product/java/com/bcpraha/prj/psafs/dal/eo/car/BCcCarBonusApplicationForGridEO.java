package com.bcpraha.prj.psafs.dal.eo.car;

import java.math.BigDecimal;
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
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiMandantDependentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>Title: {@link BCcCarBonusApplicationForGridEO}</p>
 * <p>Description: Car bonus application for grid EO</p>
 * <p>Copyright: Copyright (c) 2014 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 573 $
 * @date 14.3.2013 15:45:58
 */

@Entity
@Table(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_FOR_GRID_ENTITY.ENTITY_NAME)
public class BCcCarBonusApplicationForGridEO extends BCcCommonEO implements BCiMandantDependentEO {

	@Id
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.CAR_BONUS_APPLICATION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_FOR_GRID_ENTITY.CAR_BONUS_APPLICATION_ID_FIELD_NAME, unique = true)
	private BCcDataId carBonusApplicationId;

	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_FOR_GRID_ENTITY.CUSTOMER_ID_FIELD_NAME, nullable = false, insertable = false, updatable = false)
	private BCcCustomerEO customer;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_FOR_GRID_ENTITY.CUSTOMER_ID_FIELD_NAME)
	private BCcDataId customerId;

	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_FOR_GRID_ENTITY.DEALER_ID_FIELD_NAME, nullable = false, insertable = false, updatable = false)
	private BCcDealerEO dealer;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_DEALER_ENTITY.DEALER_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_FOR_GRID_ENTITY.DEALER_ID_FIELD_NAME, nullable = false, insertable = false, updatable = false)
	private BCcDataId dealerId;

	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_FOR_GRID_ENTITY.MANDANT_ID_FIELD_NAME, nullable = false, insertable = false, updatable = false)
	private BCcMandantEO mandant;

	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_FOR_GRID_ENTITY.BUSINESS_CUSTOMER_NUMBER_FIELD_NAME, insertable = false, updatable = false)
	private String businessCustomerNumber;

	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_FOR_GRID_ENTITY.CUSTOMER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String customerName;

	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_FOR_GRID_ENTITY.RESPONSIBLE_SALES_AREA_KAM_USER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String responsibleSalesAreaKamUserName;

	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_FOR_GRID_ENTITY.RESPONSIBLE_SALES_AREA_B2B_USER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String responsibleSalesAreaB2bUserName;

	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_FOR_GRID_ENTITY.TOTAL_VEHICLE_COUNT_FIELD_NAME, insertable = false, updatable = false)
	private Integer totalVehicleCount;

	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_FOR_GRID_ENTITY.ESTIMATED_TOTAL_VEHICLE_COUNT_FIELD_NAME, insertable = false, updatable = false)
	private Integer estimatedTotalVehicleCount;

	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_FOR_GRID_ENTITY.DEALER_NUMBER_FIELD_NAME, insertable = false, updatable = false)
	private String dealerNumber;

	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_FOR_GRID_ENTITY.DEALER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String dealerName;

	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_FOR_GRID_ENTITY.APPLICATION_NUMBER_FIELD_NAME, insertable = false, updatable = false)
	private String applicationNumber;

	@Type(type = BCcCarBonusApplicationStateEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_FOR_GRID_ENTITY.APPLICATION_STATE_FIELD_NAME, insertable = false, updatable = false)
	private BCnCarBonusApplicationState applicationState;

	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_FOR_GRID_ENTITY.APPLICATION_STATE_CHANGED_BY_USER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String applicationStateChangedByUserName;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_FOR_GRID_ENTITY.APPLICATION_STATE_CHANGED_AT_FIELD_NAME, insertable = false, updatable = false)
	private Date applicationStateChangedAt;

	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_FOR_GRID_ENTITY.APPLICATION_FAULTS_FIELD_NAME, insertable = false, updatable = false)
	private String applicationFaults;

	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_FOR_GRID_ENTITY.IS_CHARGED_BACK_FIELD_NAME, insertable = false, updatable = false)
	private boolean isChargedBack;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_FOR_GRID_ENTITY.APPLICATION_EXPORTED_AT_FIELD_NAME, insertable = false, updatable = false)
	private Date applicationExportedAt;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_FOR_GRID_ENTITY.APPLICATION_CREATED_AT_FIELD_NAME, insertable = false, updatable = false)
	private Date applicationCreatedAt;

	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_FOR_GRID_ENTITY.APPLICATION_CREATED_BY_USER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String applicationCreatedByUserName;

	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_FOR_GRID_ENTITY.APPLICATION_CREATED_BY_USER_IDENT_FIELD_NAME, insertable = false, updatable = false)
	private String applicationCreatedByUserIdent;

	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_FOR_GRID_ENTITY.APPLICATION_CREATED_BY_DEALER_NUMBER_FIELD_NAME, insertable = false, updatable = false)
	private String applicationCreatedByDealerNumber;

	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_FOR_GRID_ENTITY.APPLICATION_CREATED_BY_SALES_AREA_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String applicationCreatedBySalesAreaName;

	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_FOR_GRID_ENTITY.CONTRACT_TYPE_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String customerContractTypeName;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_FOR_GRID_ENTITY.SALES_CONTRACT_DATE_FIELD_NAME, insertable = false, updatable = false)
	private Date salesContractDate;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_FOR_GRID_ENTITY.CURRENT_SALES_CONTRACT_DATE_FIELD_NAME, insertable = false, updatable = false)
	private Date currentSalesContractDate;

	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_FOR_GRID_ENTITY.SHORT_VIN_FIELD_NAME, insertable = false, updatable = false)
	private String shortVin;

	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_FOR_GRID_ENTITY.ORDER_NUMBER_FIELD_NAME, insertable = false, updatable = false)
	private String orderNumber;

	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_FOR_GRID_ENTITY.CAR_MODEL_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String carModelName;

	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_FOR_GRID_ENTITY.DISCOUNT_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal discount;

	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_FOR_GRID_ENTITY.BONUS_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal bonus;

	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_FOR_GRID_ENTITY.EMPLOYEE_CERTIFICATE_NUMBER_FIELD_NAME, insertable = false, updatable = false)
	private String employeeCertificateNumber;

	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_FOR_GRID_ENTITY.BANK_PRODUCT_NUMBER_FIELD_NAME, insertable = false, updatable = false)
	private String bankProductNumber;

	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_FOR_GRID_ENTITY.FINANCING_PROVIDER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String financingProviderName;

	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_FOR_GRID_ENTITY.AMOUNT_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal amount;

	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_FOR_GRID_ENTITY.PAYMENT_NUMBER_FIELD_NAME, insertable = false, updatable = false)
	private String paymentNumber;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_FOR_GRID_ENTITY.PAYMENT_DATE_FIELD_NAME, insertable = false, updatable = false)
	private Date paymentDate;

	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_FOR_GRID_ENTITY.IS_MORE_PAYMENTS_FIELD_NAME, insertable = false, updatable = false)
	private boolean isMorePayments;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.EXTERNAL_CAR_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_FOR_GRID_ENTITY.EXTERNAL_CAR_ID_FIELD_NAME)
	private BCcDataId externalCarId;

	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_FOR_GRID_ENTITY.EXTERNAL_ORDER_NUMBER_FIELD_NAME, insertable = false, updatable = false)
	private String externalOrderNumber;

	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_FOR_GRID_ENTITY.EXTERNAL_PRODUCTION_ORDER_NUMBER_FIELD_NAME, insertable = false, updatable = false)
	private String externalProductionOrderNumber;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_FOR_GRID_ENTITY.EXTERNAL_ORDER_DATE_FIELD_NAME, insertable = false, updatable = false)
	private Date externalOrderDate;

	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_FOR_GRID_ENTITY.EXTERNAL_SALES_CONTRACT_NUMBER_FIELD_NAME, insertable = false, updatable = false)
	private String externalSalesContractNumber;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_FOR_GRID_ENTITY.EXTERNAL_SALES_CONTRACT_DATE_FIELD_NAME, insertable = false, updatable = false)
	private Date externalSalesContractDate;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_FOR_GRID_ENTITY.EXTERNAL_REGISTRATION_DATE_FIELD_NAME, insertable = false, updatable = false)
	private Date externalRegistrationDate;

	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_FOR_GRID_ENTITY.EXTERNAL_VIN_FIELD_NAME, insertable = false, updatable = false)
	private String externalVin;

	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_FOR_GRID_ENTITY.EXTERNAL_CAR_LINE_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String externalCarLineCode;

	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_FOR_GRID_ENTITY.EXTERNAL_CAR_LINE_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String externalCarLineName;

	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_FOR_GRID_ENTITY.EXTERNAL_CAR_BODY_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String externalCarBodyCode;

	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_FOR_GRID_ENTITY.EXTERNAL_CAR_DESIGN_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String externalCarDesignCode;

	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_FOR_GRID_ENTITY.EXTERNAL_CAR_ENGINE_TYPE_FIELD_NAME, insertable = false, updatable = false)
	private String externalCarEngineType;

	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_FOR_GRID_ENTITY.EXTERNAL_CAR_GEAR_TYPE_FIELD_NAME, insertable = false, updatable = false)
	private String externalCarGearType;

	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_FOR_GRID_ENTITY.EXTERNAL_CAR_COUNTRY_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String externalCarCountryCode;

	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_FOR_GRID_ENTITY.EXTERNAL_CAR_CUSTOMER_SEGMENT_FIELD_NAME, insertable = false, updatable = false)
	private String externalCarCustomerSegment;

	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_FOR_GRID_ENTITY.EXTERNAL_CAR_MODEL_YEAR_FIELD_NAME, insertable = false, updatable = false)
	private String externalCarModelYear;

	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_FOR_GRID_ENTITY.EXTERNAL_CAR_MODEL_YEAR_VERSION_FIELD_NAME, insertable = false, updatable = false)
	private String externalCarModelYearVersion;

	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_FOR_GRID_ENTITY.EXTERNAL_CAR_MODEL_VERSION_FIELD_NAME, insertable = false, updatable = false)
	private String externalCarModelVersion;

	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_FOR_GRID_ENTITY.EXTERNAL_CAR_EXTERNAL_EQUIPMENT_FIELD_NAME, insertable = false, updatable = false)
	private String externalCarExternalEquipment;

	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_FOR_GRID_ENTITY.EXTERNAL_CAR_EXTERNAL_EQUIPMENT_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String externalCarExternalEquipmentName;

	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_FOR_GRID_ENTITY.EXTERNAL_CAR_EXTERNAL_COLOUR_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String externalCarExternalColourCode;

	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_FOR_GRID_ENTITY.EXTERNAL_CAR_EXTERNAL_COLOUR_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String externalCarExternalColourName;

	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_FOR_GRID_ENTITY.EXTERNAL_CAR_INTERNAL_EQUIPMENT_FIELD_NAME, insertable = false, updatable = false)
	private String externalCarInternalEquipment;

	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_FOR_GRID_ENTITY.EXTERNAL_CAR_INTERNAL_EQUIPMENT_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String externalCarInternalEquipmentName;

	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_FOR_GRID_ENTITY.EXTERNAL_CAR_INTERNAL_COLOUR_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String externalCarInternalColourCode;

	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_FOR_GRID_ENTITY.EXTERNAL_CAR_INTERNAL_COLOUR_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String externalCarInternalColourName;

	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_FOR_GRID_ENTITY.EXTERNAL_CAR_VERSION_FIELD_NAME, insertable = false, updatable = false)
	private String externalCarVersion;

	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_FOR_GRID_ENTITY.EXTERNAL_CAR_LICENCE_PLATE_FIELD_NAME, insertable = false, updatable = false)
	private String externalCarLicencePlate;

	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_FOR_GRID_ENTITY.EXTERNAL_CAR_FUEL_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String externalCarFuelCode;

	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_FOR_GRID_ENTITY.EXTERNAL_CUSTOMER_CONTRACT_USAGE_TYPE_FIELD_NAME, insertable = false, updatable = false)
	private String externalCustomerContractUsageType;

	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_FOR_GRID_ENTITY.EXTERNAL_CUSTOMER_CAR_TYPE_FIELD_NAME, insertable = false, updatable = false)
	private String externalCustomerCareType;

	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_FOR_GRID_ENTITY.EXTERNAL_CUSTOMER_SALUTATION_TYPE_FIELD_NAME, insertable = false, updatable = false)
	private String externalCustomerSalutationType;

	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_FOR_GRID_ENTITY.EXTERNAL_CUSTOMER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String externalCustomerName;

	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_FOR_GRID_ENTITY.EXTERNAL_CUSTOMER_NAME_1_FIELD_NAME, insertable = false, updatable = false)
	private String externalCustomerName1;

	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_FOR_GRID_ENTITY.EXTERNAL_CUSTOMER_NAME_2_FIELD_NAME, insertable = false, updatable = false)
	private String externalCustomerName2;

	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_FOR_GRID_ENTITY.EXTERNAL_CUSTOMER_STREET_AND_NUMBER_FIELD_NAME, insertable = false, updatable = false)
	private String externalCustomerStreetAndNumber;

	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_FOR_GRID_ENTITY.EXTERNAL_CUSTOMER_STREET_AND_NUMBER_2_FIELD_NAME, insertable = false, updatable = false)
	private String externalCustomerStreetAndNumber2;

	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_FOR_GRID_ENTITY.EXTERNAL_CUSTOMER_CITY_FIELD_NAME, insertable = false, updatable = false)
	private String externalCustomerCity;

	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_FOR_GRID_ENTITY.EXTERNAL_CUSTOMER_ZIP_FIELD_NAME, insertable = false, updatable = false)
	private String externalCustomerZip;

	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_FOR_GRID_ENTITY.EXTERNAL_CUSTOMER_REGION_FIELD_NAME, insertable = false, updatable = false)
	private String externalCustomerRegion;

	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_FOR_GRID_ENTITY.EXTERNAL_CUSTOMER_COUNTRY_FIELD_NAME, insertable = false, updatable = false)
	private String externalCustomerCountry;

	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_FOR_GRID_ENTITY.EXTERNAL_CUSTOMER_PHONE_FIELD_NAME, insertable = false, updatable = false)
	private String externalCustomerPhone;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_FOR_GRID_ENTITY.EXTERNAL_CUSTOMER_BIRTHDAY_FIELD_NAME, insertable = false, updatable = false)
	private Date externalCustomerBirthday;

	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_FOR_GRID_ENTITY.EXTERNAL_DEALER_NUMBER_FIELD_NAME, insertable = false, updatable = false)
	private String externalDealerNumber;

	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_FOR_GRID_ENTITY.EXTERNAL_DEALER_SUBSIDIARY_NUMBER_FIELD_NAME, insertable = false, updatable = false)
	private String externalDealerSubsidiaryNumber;

	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_FOR_GRID_ENTITY.EXTERNAL_SALESMAN_NUMBER_FIELD_NAME, insertable = false, updatable = false)
	private String externalSalesmanNumber;

	/**
	 * Constructs {@link BCcCarBonusApplicationForGridEO}
	 */
	public BCcCarBonusApplicationForGridEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getCarBonusApplicationId();
	}

	/**
	 * @return the carBonusApplicationId
	 */
	public BCcDataId getCarBonusApplicationId() {
		return carBonusApplicationId;
	}

	/**
	 * @return the customer
	 */
	public BCcCustomerEO getCustomer() {
		return customer;
	}

	/**
	 * @return the customerId
	 */
	public BCcDataId getCustomerId() {
		return customerId;
	}

	/**
	 * @return the dealer
	 */
	public BCcDealerEO getDealer() {
		return dealer;
	}

	/**
	 * @return identifier of the dealer
	 */
	public BCcDataId getDealerId() {
		return dealerId;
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
	 * @return the responsible sales area KAM user name
	 */
	public String getResponsibleSalesAreaKamUserName() {
		return responsibleSalesAreaKamUserName;
	}

	/**
	 * @return the responsibleSalesAreaB2bUserName
	 */
	public String getResponsibleSalesAreaB2bUserName() {
		return responsibleSalesAreaB2bUserName;
	}

	/**
	 * @return the total vehicle count
	 */
	public Integer getTotalVehicleCount() {
		return totalVehicleCount;
	}

	/**
	 * @return the estimated total vehicle count
	 */
	public Integer getEstimatedTotalVehicleCount() {
		return estimatedTotalVehicleCount;
	}

	/**
	 * @return the dealerNumber
	 */
	public String getDealerNumber() {
		return dealerNumber;
	}

	/**
	 * @return the dealerName
	 */
	public String getDealerName() {
		return dealerName;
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
	 * @return application state changed by user name
	 */
	public String getApplicationStateChangedByUserName() {
		return applicationStateChangedByUserName;
	}

	/**
	 * @return application state changed at
	 */
	public Date getApplicationStateChangedAt() {
		return applicationStateChangedAt;
	}

	/**
	 * @return the applicationFaults
	 */
	public String getApplicationFaults() {
		return applicationFaults;
	}

	/**
	 * @return the chargedBack
	 */
	public boolean isChargedBack() {
		return isChargedBack;
	}

	/**
	 * @return application exported at
	 */
	public Date getApplicationExportedAt() {
		return applicationExportedAt;
	}

	/**
	 * @return the applicationCreatedAt
	 */
	public Date getApplicationCreatedAt() {
		return applicationCreatedAt;
	}

	/**
	 * @return the applicationCreatedByUserName
	 */
	public String getApplicationCreatedByUserName() {
		return applicationCreatedByUserName;
	}

	/**
	 * @return the applicationCreatedByUserIdent
	 */
	public String getApplicationCreatedByUserIdent() {
		return applicationCreatedByUserIdent;
	}

	/**
	 * @return the applicationCreatedByDealerNumber
	 */
	public String getApplicationCreatedByDealerNumber() {
		return applicationCreatedByDealerNumber;
	}

	/**
	 * @return the applicationCreatedBySalesAreaName
	 */
	public String getApplicationCreatedBySalesAreaName() {
		return applicationCreatedBySalesAreaName;
	}

	/**
	 * @return the customerContractTypeName
	 */
	public String getCustomerContractTypeName() {
		return customerContractTypeName;
	}

	/**
	 * @return the salesContractDate
	 */
	public Date getSalesContractDate() {
		return salesContractDate;
	}

	/**
	 * @return the currentSalesContractDate
	 */
	public Date getCurrentSalesContractDate() {
		return currentSalesContractDate;
	}

	/**
	 * @return the shortVin
	 */
	public String getShortVin() {
		return shortVin;
	}

	/**
	 * @return the orderNumber
	 */
	public String getOrderNumber() {
		return orderNumber;
	}

	/**
	 * @return the carModelName
	 */
	public String getCarModelName() {
		return carModelName;
	}

	/**
	 * @return the discount
	 */
	public BigDecimal getDiscount() {
		return discount;
	}

	/**
	 * @return the bonus
	 */
	public BigDecimal getBonus() {
		return bonus;
	}

	/**
	 * @return the employeeCertificateNumber
	 */
	public String getEmployeeCertificateNumber() {
		return employeeCertificateNumber;
	}

	/**
	 * @return the bankProductNumber
	 */
	public String getBankProductNumber() {
		return bankProductNumber;
	}

	/**
	 * @return the financingProviderName
	 */
	public String getFinancingProviderName() {
		return financingProviderName;
	}

	/**
	 * @return the amount
	 */
	public BigDecimal getAmount() {
		return amount;
	}

	/**
	 * @return the paymentNumber
	 */
	public String getPaymentNumber() {
		return paymentNumber;
	}

	/**
	 * @return the paymentDate
	 */
	public Date getPaymentDate() {
		return paymentDate;
	}

	/**
	 * @return the isMorePayments
	 */
	public boolean isMorePayments() {
		return isMorePayments;
	}

	/**
	 * @return the externalVin
	 */
	public String getExternalVin() {
		return externalVin;
	}

	/**
	 * @return the externalCarLicencePlate
	 */
	public String getExternalCarLicencePlate() {
		return externalCarLicencePlate;
	}

	/**
	 * @return the externalSalesContractDate
	 */
	public Date getExternalSalesContractDate() {
		return externalSalesContractDate;
	}

	/**
	 * @return the externalSalesContractNumber
	 */
	public String getExternalSalesContractNumber() {
		return externalSalesContractNumber;
	}

	/**
	 * @return the externalRegistrationDate
	 */
	public Date getExternalRegistrationDate() {
		return externalRegistrationDate;
	}

	/**
	 * @return the externalCustomerName
	 */
	public String getExternalCustomerName() {
		return externalCustomerName;
	}

	/**
	 * @return the externalCarLineName
	 */
	public String getExternalCarLineName() {
		return externalCarLineName;
	}

	/**
	 * @return the externalCarVersion
	 */
	public String getExternalCarVersion() {
		return externalCarVersion;
	}

	/**
	 * @return the externalCarId
	 */
	public BCcDataId getExternalCarId() {
		return externalCarId;
	}

	/**
	 * @return the externalOrderNumber
	 */
	public String getExternalOrderNumber() {
		return externalOrderNumber;
	}

	/**
	 * @return the externalProductionOrderNumber
	 */
	public String getExternalProductionOrderNumber() {
		return externalProductionOrderNumber;
	}

	/**
	 * @return the externalOrderDate
	 */
	public Date getExternalOrderDate() {
		return externalOrderDate;
	}

	/**
	 * @return the externalCarLineCode
	 */
	public String getExternalCarLineCode() {
		return externalCarLineCode;
	}

	/**
	 * @return the externalCarBodyCode
	 */
	public String getExternalCarBodyCode() {
		return externalCarBodyCode;
	}

	/**
	 * @return the externalCarDesignCode
	 */
	public String getExternalCarDesignCode() {
		return externalCarDesignCode;
	}

	/**
	 * @return the externalCarEngineType
	 */
	public String getExternalCarEngineType() {
		return externalCarEngineType;
	}

	/**
	 * @return the externalCarGearType
	 */
	public String getExternalCarGearType() {
		return externalCarGearType;
	}

	/**
	 * @return the externalCarCountryCode
	 */
	public String getExternalCarCountryCode() {
		return externalCarCountryCode;
	}

	/**
	 * @return the externalCarCustomerSegment
	 */
	public String getExternalCarCustomerSegment() {
		return externalCarCustomerSegment;
	}

	/**
	 * @return the externalCarModelYear
	 */
	public String getExternalCarModelYear() {
		return externalCarModelYear;
	}

	/**
	 * @return the externalCarModelYearVersion
	 */
	public String getExternalCarModelYearVersion() {
		return externalCarModelYearVersion;
	}

	/**
	 * @return the externalCarModelVersion
	 */
	public String getExternalCarModelVersion() {
		return externalCarModelVersion;
	}

	/**
	 * @return the externalCarExternalEquipment
	 */
	public String getExternalCarExternalEquipment() {
		return externalCarExternalEquipment;
	}

	/**
	 * @return the externalCarExternalEquipmentName
	 */
	public String getExternalCarExternalEquipmentName() {
		return externalCarExternalEquipmentName;
	}

	/**
	 * @return the externalCarExternalColourCode
	 */
	public String getExternalCarExternalColourCode() {
		return externalCarExternalColourCode;
	}

	/**
	 * @return the externalCarExternalColourName
	 */
	public String getExternalCarExternalColourName() {
		return externalCarExternalColourName;
	}

	/**
	 * @return the externalCarInternalEquipment
	 */
	public String getExternalCarInternalEquipment() {
		return externalCarInternalEquipment;
	}

	/**
	 * @return the externalCarInternalEquipmentName
	 */
	public String getExternalCarInternalEquipmentName() {
		return externalCarInternalEquipmentName;
	}

	/**
	 * @return the externalCarInternalColourCode
	 */
	public String getExternalCarInternalColourCode() {
		return externalCarInternalColourCode;
	}

	/**
	 * @return the externalCarInternalColourName
	 */
	public String getExternalCarInternalColourName() {
		return externalCarInternalColourName;
	}

	/**
	 * @return the externalCarFuelCode
	 */
	public String getExternalCarFuelCode() {
		return externalCarFuelCode;
	}

	/**
	 * @return the externalCustomerCareType
	 */
	public String getExternalCustomerCareType() {
		return externalCustomerCareType;
	}

	/**
	 * @return the externalCustomerContractUsageType
	 */
	public String getExternalCustomerContractUsageType() {
		return externalCustomerContractUsageType;
	}

	/**
	 * @return the externalCustomerSalutationType
	 */
	public String getExternalCustomerSalutationType() {
		return externalCustomerSalutationType;
	}

	/**
	 * @return the externalCustomerName1
	 */
	public String getExternalCustomerName1() {
		return externalCustomerName1;
	}

	/**
	 * @return the externalCustomerName2
	 */
	public String getExternalCustomerName2() {
		return externalCustomerName2;
	}

	/**
	 * @return the externalCustomerStreetAndNumber
	 */
	public String getExternalCustomerStreetAndNumber() {
		return externalCustomerStreetAndNumber;
	}

	/**
	 * @return the externalCustomerStreetAndNumber2
	 */
	public String getExternalCustomerStreetAndNumber2() {
		return externalCustomerStreetAndNumber2;
	}

	/**
	 * @return the externalCustomerCity
	 */
	public String getExternalCustomerCity() {
		return externalCustomerCity;
	}

	/**
	 * @return the externalCustomerZip
	 */
	public String getExternalCustomerZip() {
		return externalCustomerZip;
	}

	/**
	 * @return the externalCustomerRegion
	 */
	public String getExternalCustomerRegion() {
		return externalCustomerRegion;
	}

	/**
	 * @return the externalCustomerCountry
	 */
	public String getExternalCustomerCountry() {
		return externalCustomerCountry;
	}

	/**
	 * @return the externalCustomerPhone
	 */
	public String getExternalCustomerPhone() {
		return externalCustomerPhone;
	}

	/**
	 * @return the externalCustomerBirthday
	 */
	public Date getExternalCustomerBirthday() {
		return externalCustomerBirthday;
	}

	/**
	 * @return the externalDealerNumber
	 */
	public String getExternalDealerNumber() {
		return externalDealerNumber;
	}

	/**
	 * @return the externalDealerSubsidiaryNumber
	 */
	public String getExternalDealerSubsidiaryNumber() {
		return externalDealerSubsidiaryNumber;
	}

	/**
	 * @return the externalSalesmanNumber
	 */
	public String getExternalSalesmanNumber() {
		return externalSalesmanNumber;
	}
}
