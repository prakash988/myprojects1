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
import com.bcpraha.prj.psafs.bl.common.car.BCnCarBonusApplicationAdvertisingSubsidyState;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.car.BCcCarBonusApplicationAdvertisingSubsidyStateEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiMandantDependentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>Title: {@link BCcCarBonusApplicationAdvertisingSubsidyForGridEO}</p>
 * <p>Description: Car bonus application for grid EO</p>
 * <p>Copyright: Copyright (c) 2014 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 573 $
 * @date 14.3.2013 15:45:58
 */

@Entity
@Table(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_FOR_GRID_ENTITY.ENTITY_NAME)
public class BCcCarBonusApplicationAdvertisingSubsidyForGridEO extends BCcCommonEO implements BCiMandantDependentEO {

	@Id
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.CAR_BONUS_APPLICATION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_FOR_GRID_ENTITY.CAR_BONUS_APPLICATION_ID_FIELD_NAME, unique = true)
	private BCcDataId carBonusApplicationId;

	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_FOR_GRID_ENTITY.CUSTOMER_ID_FIELD_NAME, nullable = false, insertable = false, updatable = false)
	private BCcCustomerEO customer;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_FOR_GRID_ENTITY.CUSTOMER_ID_FIELD_NAME)
	private BCcDataId customerId;

	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_FOR_GRID_ENTITY.DEALER_ID_FIELD_NAME, nullable = false, insertable = false, updatable = false)
	private BCcDealerEO dealer;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_DEALER_ENTITY.DEALER_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_FOR_GRID_ENTITY.DEALER_ID_FIELD_NAME, nullable = false, insertable = false, updatable = false)
	private BCcDataId dealerId;

	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_FOR_GRID_ENTITY.MANDANT_ID_FIELD_NAME, nullable = false, insertable = false, updatable = false)
	private BCcMandantEO mandant;

	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_FOR_GRID_ENTITY.BUSINESS_CUSTOMER_NUMBER_FIELD_NAME, insertable = false, updatable = false)
	private String businessCustomerNumber;

	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_FOR_GRID_ENTITY.CUSTOMER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String customerName;

	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_FOR_GRID_ENTITY.DEALER_NUMBER_FIELD_NAME, insertable = false, updatable = false)
	private String dealerNumber;

	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_FOR_GRID_ENTITY.DEALER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String dealerName;

	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_FOR_GRID_ENTITY.DEALER_NUMBER_FOR_CUSTOMER_FIELD_NAME, insertable = false, updatable = false)
	private String dealerNumberForCustomer;

	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_FOR_GRID_ENTITY.APPLICATION_NUMBER_FIELD_NAME, insertable = false, updatable = false)
	private String applicationNumber;

	@Type(type = BCcCarBonusApplicationAdvertisingSubsidyStateEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_FOR_GRID_ENTITY.APPLICATION_ADVERTISING_SUBSIDY_STATE_FIELD_NAME, insertable = false, updatable = false)
	private BCnCarBonusApplicationAdvertisingSubsidyState applicationAdvertisingSubsidyState;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_FOR_GRID_ENTITY.APPLICATION_CREATED_AT_FIELD_NAME, insertable = false, updatable = false)
	private Date applicationCreatedAt;

	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_FOR_GRID_ENTITY.APPLICATION_CREATED_BY_USER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String applicationCreatedByUserName;

	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_FOR_GRID_ENTITY.CONTRACT_TYPE_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String customerContractTypeName;

	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_FOR_GRID_ENTITY.DISCOUNT_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal discount;

	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_FOR_GRID_ENTITY.BONUS_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal bonus;

	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_FOR_GRID_ENTITY.AMOUNT_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal amount;

	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_FOR_GRID_ENTITY.PAYMENT_NUMBER_FIELD_NAME, insertable = false, updatable = false)
	private String paymentNumber;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_FOR_GRID_ENTITY.PAYMENT_DATE_FIELD_NAME, insertable = false, updatable = false)
	private Date paymentDate;

	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_FOR_GRID_ENTITY.IS_MORE_PAYMENTS_FIELD_NAME, insertable = false, updatable = false)
	private boolean isMorePayments;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.EXTERNAL_CAR_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_FOR_GRID_ENTITY.EXTERNAL_CAR_ID_FIELD_NAME)
	private BCcDataId externalCarId;

	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_FOR_GRID_ENTITY.EXTERNAL_SALES_CONTRACT_NUMBER_FIELD_NAME, insertable = false, updatable = false)
	private String externalSalesContractNumber;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_FOR_GRID_ENTITY.EXTERNAL_SALES_CONTRACT_DATE_FIELD_NAME, insertable = false, updatable = false)
	private Date externalSalesContractDate;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_FOR_GRID_ENTITY.EXTERNAL_REGISTRATION_DATE_FIELD_NAME, insertable = false, updatable = false)
	private Date externalRegistrationDate;

	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_FOR_GRID_ENTITY.EXTERNAL_VIN_FIELD_NAME, insertable = false, updatable = false)
	private String externalVin;

	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_FOR_GRID_ENTITY.EXTERNAL_CAR_LINE_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String externalCarLineCode;

	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_FOR_GRID_ENTITY.EXTERNAL_CAR_LINE_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String externalCarLineName;

	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_FOR_GRID_ENTITY.EXTERNAL_CAR_BODY_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String externalCarBodyCode;

	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_FOR_GRID_ENTITY.EXTERNAL_CAR_DESIGN_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String externalCarDesignCode;

	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_FOR_GRID_ENTITY.EXTERNAL_CAR_ENGINE_TYPE_FIELD_NAME, insertable = false, updatable = false)
	private String externalCarEngineType;

	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_FOR_GRID_ENTITY.EXTERNAL_CAR_GEAR_TYPE_FIELD_NAME, insertable = false, updatable = false)
	private String externalCarGearType;

	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_FOR_GRID_ENTITY.EXTERNAL_CAR_COUNTRY_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String externalCarCountryCode;

	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_FOR_GRID_ENTITY.EXTERNAL_CAR_CUSTOMER_SEGMENT_FIELD_NAME, insertable = false, updatable = false)
	private String externalCarCustomerSegment;

	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_FOR_GRID_ENTITY.EXTERNAL_CAR_MODEL_YEAR_FIELD_NAME, insertable = false, updatable = false)
	private String externalCarModelYear;

	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_FOR_GRID_ENTITY.EXTERNAL_CAR_MODEL_YEAR_VERSION_FIELD_NAME, insertable = false, updatable = false)
	private String externalCarModelYearVersion;

	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_FOR_GRID_ENTITY.EXTERNAL_CAR_MODEL_VERSION_FIELD_NAME, insertable = false, updatable = false)
	private String externalCarModelVersion;

	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_FOR_GRID_ENTITY.EXTERNAL_CAR_EXTERNAL_EQUIPMENT_FIELD_NAME, insertable = false, updatable = false)
	private String externalCarExternalEquipment;

	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_FOR_GRID_ENTITY.EXTERNAL_CAR_EXTERNAL_EQUIPMENT_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String externalCarExternalEquipmentName;

	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_FOR_GRID_ENTITY.EXTERNAL_CAR_EXTERNAL_COLOUR_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String externalCarExternalColourCode;

	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_FOR_GRID_ENTITY.EXTERNAL_CAR_EXTERNAL_COLOUR_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String externalCarExternalColourName;

	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_FOR_GRID_ENTITY.EXTERNAL_CAR_INTERNAL_EQUIPMENT_FIELD_NAME, insertable = false, updatable = false)
	private String externalCarInternalEquipment;

	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_FOR_GRID_ENTITY.EXTERNAL_CAR_INTERNAL_EQUIPMENT_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String externalCarInternalEquipmentName;

	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_FOR_GRID_ENTITY.EXTERNAL_CAR_INTERNAL_COLOUR_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String externalCarInternalColourCode;

	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_FOR_GRID_ENTITY.EXTERNAL_CAR_INTERNAL_COLOUR_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String externalCarInternalColourName;

	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_FOR_GRID_ENTITY.EXTERNAL_CAR_VERSION_FIELD_NAME, insertable = false, updatable = false)
	private String externalCarVersion;

	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_FOR_GRID_ENTITY.EXTERNAL_CAR_LICENCE_PLATE_FIELD_NAME, insertable = false, updatable = false)
	private String externalCarLicencePlate;

	@Column(name = BCcgMetadata.V_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_FOR_GRID_ENTITY.EXTERNAL_CUSTOMER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String externalCustomerName;

	/**
	 * Constructs {@link BCcCarBonusApplicationAdvertisingSubsidyForGridEO}
	 */
	public BCcCarBonusApplicationAdvertisingSubsidyForGridEO() {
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
	 * @return the dealerNumberForCustomer
	 */
	public String getDealerNumberForCustomer() {
		return dealerNumberForCustomer;
	}

	/**
	 * @return the applicationNumber
	 */
	public String getApplicationNumber() {
		return applicationNumber;
	}

	/**
	 * @return the applicationAdvertisingSubsidyState
	 */
	public BCnCarBonusApplicationAdvertisingSubsidyState getApplicationAdvertisingSubsidyState() {
		return applicationAdvertisingSubsidyState;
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
	 * @return the customerContractTypeName
	 */
	public String getCustomerContractTypeName() {
		return customerContractTypeName;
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

}
