package com.bcpraha.prj.psafs.dal.eo.car;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.OrderBy;
import javax.persistence.Table;
import javax.validation.constraints.Size;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarBonusApplicationBuyBackType;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarBonusApplicationFinancingType;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarBonusApplicationState;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.car.BCcCarBonusApplicationBuyBackTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.common.car.BCcCarBonusApplicationFinancingTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.common.car.BCcCarBonusApplicationStateEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarEO;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractCarModelBonusEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcFinancingProviderEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcFinancingTypeEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiMandantDependentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCarBonusApplicationEO}
 * </p>
 * <p>
 * Description: Car bonus application EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 133 $
 * @date 27.2.2014 19:29:58
 */

@Entity
@Table(name = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME_PARAM, value = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.SEQUENCE_NAME)
})
public class BCcCarBonusApplicationEO extends BCcCommonPersistentEO implements BCiMandantDependentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.TABLE, generator = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.CAR_BONUS_APPLICATION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.CAR_BONUS_APPLICATION_ID_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.CAR_BONUS_APPLICATION_ID_NULLABLE, unique = true)
	private BCcDataId carBonusApplicationId;

	@Nullable(BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.CAR_BONUS_APPLICATION_NUMBER_NULLABLE)
	@Size(max = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.CAR_BONUS_APPLICATION_NUMBER_LENGTH)
	@Column(name = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.CAR_BONUS_APPLICATION_NUMBER_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.CAR_BONUS_APPLICATION_NUMBER_NULLABLE, length = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.CAR_BONUS_APPLICATION_NUMBER_LENGTH)
	private String carBonusApplicationNumber;

	@Nullable(BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.APPLICATION_STATE_NULLABLE)
	@Type(type = BCcCarBonusApplicationStateEnumUserType.PATH)
	@Column(name = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.APPLICATION_STATE_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.APPLICATION_STATE_NULLABLE)
	private BCnCarBonusApplicationState carBonusApplicationState;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.APPLICATION_STATE_CHANGED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.APPLICATION_STATE_CHANGED_BY_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.APPLICATION_STATE_CHANGED_BY_NULLABLE)
	private BCcUserEO carBonusApplicationStateChangedBy;

	@Nullable(BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.APPLICATION_STATE_CHANGED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.APPLICATION_STATE_CHANGED_AT_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.APPLICATION_STATE_CHANGED_AT_NULLABLE)
	private Date carBonusApplicationStateChangedAt;

	@Nullable(BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.IS_CHARGED_BACK_NULLABLE)
	@Column(name = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.IS_CHARGED_BACK_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.IS_CHARGED_BACK_NULLABLE)
	private boolean isChargedBack;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.MANDANT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.MANDANT_ID_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.MANDANT_ID_NULLABLE)
	private BCcMandantEO mandant;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.CUSTOMER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.CUSTOMER_ID_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.CUSTOMER_ID_NULLABLE)
	private BCcCustomerEO customer;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.DEALER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.DEALER_ID_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.DEALER_ID_NULLABLE)
	private BCcDealerEO dealer;

	@Nullable(BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.SALES_CONTRACT_DATE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.SALES_CONTRACT_DATE_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.SALES_CONTRACT_DATE_NULLABLE)
	private Date salesContractDate;

	@Nullable(BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.ORDER_NUMBER_NULLABLE)
	@Size(max = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.ORDER_NUMBER_LENGTH)
	@Column(name = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.ORDER_NUMBER_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.ORDER_NUMBER_NULLABLE, length = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.ORDER_NUMBER_LENGTH)
	private String orderNumber;

	@Nullable(BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.ORDER_NUMBER_INDEX_NULLABLE)
	@Column(name = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.ORDER_NUMBER_INDEX_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.ORDER_NUMBER_INDEX_NULLABLE)
	private Integer orderNumberIndex;

	@Nullable(BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.LCDV_CODE_NULLABLE)
	@Size(max = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.LCDV_CODE_LENGTH)
	@Column(name = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.LCDV_CODE_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.LCDV_CODE_NULLABLE, length = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.LCDV_CODE_LENGTH)
	private String lcdvCode;

	@Nullable(BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.CUSTOMER_CONTRACT_USAGE_TYPE_NULLABLE)
	@Size(max = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.CUSTOMER_CONTRACT_USAGE_TYPE_LENGTH)
	@Column(name = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.CUSTOMER_CONTRACT_USAGE_TYPE_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.CUSTOMER_CONTRACT_USAGE_TYPE_NULLABLE, length = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.CUSTOMER_CONTRACT_USAGE_TYPE_LENGTH)
	private String customerContractUsageType;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.EXTERNAL_CAR_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.EXTERNAL_CAR_ID_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.EXTERNAL_CAR_ID_NULLABLE)
	private BCcExternalCarEO externalCar;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.CONTRACT_CAR_MODEL_BONUS_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.CONTRACT_CAR_MODEL_BONUS_ID_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.CONTRACT_CAR_MODEL_BONUS_ID_NULLABLE)
	private BCcCustomerContractCarModelBonusEO customerContractCarModelBonus;

	@Nullable(BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.DISCOUNT_NULLABLE)
	@Column(name = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.DISCOUNT_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.DISCOUNT_NULLABLE)
	private BigDecimal discount;

	@Nullable(BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.BONUS_NULLABLE)
	@Column(name = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.BONUS_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.BONUS_NULLABLE)
	private BigDecimal bonus;

	@Nullable(BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.FINANCING_TYPE_NULLABLE)
	@Type(type = BCcCarBonusApplicationFinancingTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.FINANCING_TYPE_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.FINANCING_TYPE_NULLABLE, length = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.FINANCING_TYPE_LENGTH)
	private BCnCarBonusApplicationFinancingType carBonusApplicationFinancingType;

	@Nullable(BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.BANK_PRODUCT_NUMBER_NULLABLE)
	@Size(max = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.BANK_PRODUCT_NUMBER_LENGTH)
	@Column(name = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.BANK_PRODUCT_NUMBER_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.BANK_PRODUCT_NUMBER_NULLABLE, length = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.BANK_PRODUCT_NUMBER_LENGTH)
	private String bankProductNumber;

	@Nullable(BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.ORIGINAL_BANK_PRODUCT_NUMBER_NULLABLE)
	@Size(max = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.ORIGINAL_BANK_PRODUCT_NUMBER_LENGTH)
	@Column(name = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.ORIGINAL_BANK_PRODUCT_NUMBER_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.ORIGINAL_BANK_PRODUCT_NUMBER_NULLABLE, length = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.ORIGINAL_BANK_PRODUCT_NUMBER_LENGTH)
	private String originalBankProductNumber;

	@Nullable(BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.FINANCING_PROVIDER_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.FINANCING_PROVIDER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.FINANCING_PROVIDER_ID_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.FINANCING_PROVIDER_ID_NULLABLE)
	private BCcFinancingProviderEO financingProvider;

	@Nullable(BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.EMPLOYEE_CERTIFICATE_NUMBER_NULLABLE)
	@Size(max = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.EMPLOYEE_CERTIFICATE_NUMBER_LENGTH)
	@Column(name = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.EMPLOYEE_CERTIFICATE_NUMBER_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.EMPLOYEE_CERTIFICATE_NUMBER_NULLABLE, length = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.EMPLOYEE_CERTIFICATE_NUMBER_LENGTH)
	private String employeeCertificateNumber;

	@Nullable(BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.FINANCING_TYPE_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.FINANCING_TYPE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.FINANCING_TYPE_ID_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.FINANCING_TYPE_ID_NULLABLE)
	private BCcFinancingTypeEO financingType;

	@Nullable(BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.FINANCING_CONTRACT_END_DATE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.FINANCING_CONTRACT_END_DATE_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.FINANCING_CONTRACT_END_DATE_NULLABLE)
	private Date financingContractEndDate;

	@Nullable(BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.BUY_BACK_TYPE_NULLABLE)
	@Type(type = BCcCarBonusApplicationBuyBackTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.BUY_BACK_TYPE_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.BUY_BACK_TYPE_NULLABLE)
	private BCnCarBonusApplicationBuyBackType buyBackType;

	@Nullable(BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.OTHER_BUY_BACK_PARTY_NULLABLE)
	@Size(max = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.OTHER_BUY_BACK_PARTY_LENGTH)
	@Column(name = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.OTHER_BUY_BACK_PARTY_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.OTHER_BUY_BACK_PARTY_NULLABLE, length = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.OTHER_BUY_BACK_PARTY_LENGTH)
	private String otherBuyBackParty;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.CAR_BONUS_APPLICATION_EXPORT_LOG_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.CAR_BONUS_APPLICATION_EXPORT_LOG_ID_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.CAR_BONUS_APPLICATION_EXPORT_LOG_ID_NULLABLE)
	private BCcExternalSystemLogEO carBonusApplicationExportLog;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.SPECIAL_BONUS_EXPORT_LOG_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.SPECIAL_BONUS_EXPORT_LOG_ID_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.SPECIAL_BONUS_EXPORT_LOG_ID_NULLABLE)
	private BCcExternalSystemLogEO specialBonusExportLog;

	@Nullable(BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.ADVERTISING_SUBSIDY_EXPORT_REQUIRED_NULLABLE)
	@Column(name = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.ADVERTISING_SUBSIDY_EXPORT_REQUIRED_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.ADVERTISING_SUBSIDY_EXPORT_REQUIRED_NULLABLE)
	private boolean advertisingSubsidyExportRequired;

	@Nullable(BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.DELETED_NULLABLE)
	@Column(name = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.DELETED_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.DELETED_NULLABLE)
	private boolean deleted;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.DELETED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.DELETED_BY_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.DELETED_BY_NULLABLE)
	private BCcUserEO deletedBy;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.DELETED_AT_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_BONUS_APPLICATION_ENTITY.DELETED_AT_NULLABLE)
	private Date deletedAt;

	@OneToMany(mappedBy = BCcgEntityMetadata.CAR_BONUS_APPLICATION_BANK_PRODUCT_EO.CAR_BONUS_APPLICATION, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcCarBonusApplicationBankProductEO> carBonusApplicationBankProductCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.CAR_BONUS_APPLICATION_FAULT_EO.CAR_BONUS_APPLICATION, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcCarBonusApplicationFaultEO> carBonusApplicationFaultCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.CAR_BONUS_APPLICATION_PAYMENT_EO.CAR_BONUS_APPLICATION, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	@OrderBy(BCcgEntityMetadata.CAR_BONUS_APPLICATION_PAYMENT_EO.PAYMENT_DATE)
	private final Collection<BCcCarBonusApplicationPaymentEO> carBonusApplicationPaymentCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_EXPORT_EO.CAR_BONUS_APPLICATION, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	@OrderBy(BCcgEntityMetadata.CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_EXPORT_EO.CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_EXPORT_ID)
	private final Collection<BCcCarBonusApplicationAdvertisingSubsidyExportEO> carBonusApplicationAdvertisingSubsidyExportCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.CAR_BONUS_APPLICATION_SPECIAL_BONUS_EO.CAR_BONUS_APPLICATION, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	@OrderBy(BCcgEntityMetadata.CAR_BONUS_APPLICATION_SPECIAL_BONUS_EO.CAR_BONUS_APPLICATION_SPECIAL_BONUS_ID)
	private final Collection<BCcCarBonusApplicationSpecialBonusEO> carBonusApplicationSpecialBonusCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.CAR_BONUS_APPLICATION_LOG_EO.CAR_BONUS_APPLICATION, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	@OrderBy(BCcgEntityMetadata.CAR_BONUS_APPLICATION_LOG_EO.REFERENCE_DATE)
	private final Collection<BCcCarBonusApplicationLogEO> carBonusApplicationLogCollection = new ArrayList<>();

	/**
	 * Constructs {@link BCcCarBonusApplicationEO}
	 */
	public BCcCarBonusApplicationEO() {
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

	@Override
	public BCcMandantEO getMandant() {
		return mandant;
	}

	@Override
	public BCcDataId getMandantId() {
		return mandant == null ? null : mandant.getMandantId();
	}

	/**
	 * @return the carBonusApplicationNumber
	 */
	public String getCarBonusApplicationNumber() {
		return carBonusApplicationNumber;
	}

	/**
	 * @param aCarBonusApplicationNumber the carBonusApplicationNumber to set
	 */
	public void setCarBonusApplicationNumber(String aCarBonusApplicationNumber) {
		carBonusApplicationNumber = aCarBonusApplicationNumber;
	}

	/**
	 * @return the applicationState
	 */
	public BCnCarBonusApplicationState getCarBonusApplicationState() {
		return carBonusApplicationState;
	}

	/**
	 * @param aCarBonusApplicationApplicationState the applicationState to set
	 */
	public void setCarBonusApplicationState(BCnCarBonusApplicationState aCarBonusApplicationApplicationState) {
		carBonusApplicationState = aCarBonusApplicationApplicationState;
	}

	/**
	 * @return car bonus application state changed by
	 */
	public BCcUserEO getCarBonusApplicationStateChangedBy() {
		return carBonusApplicationStateChangedBy;
	}

	/**
	 * @param aCarBonusApplicationStateChangedBy car bonus application state changed by
	 */
	public void setCarBonusApplicationStateChangedBy(BCcUserEO aCarBonusApplicationStateChangedBy) {
		carBonusApplicationStateChangedBy = aCarBonusApplicationStateChangedBy;
	}

	/**
	 * @return car bonus application state changed at
	 */
	public Date getCarBonusApplicationStateChangedAt() {
		return carBonusApplicationStateChangedAt;
	}

	/**
	 * @param aCarBonusApplicationStateChangedAt car bonus application state changed at
	 */
	public void setCarBonusApplicationStateChangedAt(Date aCarBonusApplicationStateChangedAt) {
		carBonusApplicationStateChangedAt = aCarBonusApplicationStateChangedAt;
	}

	/**
	 * @return charged back
	 */
	public boolean isChargedBack() {
		return isChargedBack;
	}

	/**
	 * @param aChargedBack charged back
	 */
	public void setChargedBack(boolean aChargedBack) {
		isChargedBack = aChargedBack;
	}

	/**
	 * @return the customer
	 */
	public BCcCustomerEO getCustomer() {
		return customer;
	}

	/**
	 * @param aCustomer the customer to set
	 */
	public void setCustomer(BCcCustomerEO aCustomer) {
		customer = aCustomer;
		if (customer == null) {
			mandant = null;
		}
		else {
			mandant = customer.getMandant();
		}
	}

	/**
	 * @return the dealer
	 */
	public BCcDealerEO getDealer() {
		return dealer;
	}

	/**
	 * @param aDealer the dealer to set
	 */
	public void setDealer(BCcDealerEO aDealer) {
		dealer = aDealer;
	}

	/**
	 * @return the salesContractDate
	 */
	public Date getSalesContractDate() {
		return salesContractDate;
	}

	/**
	 * @param aSalesContractDate the salesContractDate to set
	 */
	public void setSalesContractDate(Date aSalesContractDate) {
		salesContractDate = aSalesContractDate;
	}

	/**
	 * @return the orderNumber
	 */
	public String getOrderNumber() {
		return orderNumber;
	}

	/**
	 * @param aOrderNumber the orderNumber to set
	 */
	public void setOrderNumber(String aOrderNumber) {
		orderNumber = aOrderNumber;
	}

	/**
	 * @return the orderNumberIndex
	 */
	public Integer getOrderNumberIndex() {
		return orderNumberIndex;
	}

	/**
	 * @param aOrderNumberIndex the orderNumberIndex
	 */
	public void setOrderNumberIndex(Integer aOrderNumberIndex) {
		orderNumberIndex = aOrderNumberIndex;
	}

	/**
	 * @return the lcdvCode
	 */
	public String getLcdvCode() {
		return lcdvCode;
	}

	/**
	 * @param aLcdvCode the lcdvCode
	 */
	public void setLcdvCode(String aLcdvCode) {
		lcdvCode = aLcdvCode;
	}

	/**
	 * Gets customerContractUsageType
	 *
	 * @return customerContractUsageType
	 */
	public String getCustomerContractUsageType() {
		return customerContractUsageType;
	}

	/**
	 * Sets customerContractUsageType
	 *
	 * @param aCustomerContractUsageType customerContractUsageType
	 */
	public void setCustomerContractUsageType(String aCustomerContractUsageType) {
		customerContractUsageType = aCustomerContractUsageType;
	}

	/**
	 * @return the externalCar
	 */
	public BCcExternalCarEO getExternalCar() {
		return externalCar;
	}

	/**
	 * @param aExternalCar the externalCar to set
	 */
	public void setExternalCar(BCcExternalCarEO aExternalCar) {
		externalCar = aExternalCar;
	}

	/**
	 * @return the customerContractCarModelBonus
	 */
	public BCcCustomerContractCarModelBonusEO getCustomerContractCarModelBonus() {
		return customerContractCarModelBonus;
	}

	/**
	 * @param aCustomerContractCarModelBonus the customerContractCarModelBonus to set
	 */
	public void setCustomerContractCarModelBonus(BCcCustomerContractCarModelBonusEO aCustomerContractCarModelBonus) {
		customerContractCarModelBonus = aCustomerContractCarModelBonus;
	}

	/**
	 * @return the discount
	 */
	public BigDecimal getDiscount() {
		return discount;
	}

	/**
	 * @param aDiscount the discount to set
	 */
	public void setDiscount(BigDecimal aDiscount) {
		discount = aDiscount;
	}

	/**
	 * @return the bonus
	 */
	public BigDecimal getBonus() {
		return bonus;
	}

	/**
	 * @param aBonus the bonus to set
	 */
	public void setBonus(BigDecimal aBonus) {
		bonus = aBonus;
	}

	/**
	 * @return the carBonusApplicationFinancingType
	 */
	public BCnCarBonusApplicationFinancingType getCarBonusApplicationFinancingType() {
		return carBonusApplicationFinancingType;
	}

	/**
	 * @param aCarBonusApplicationFinancingType the carBonusApplicationFinancingType
	 */
	public void setCarBonusApplicationFinancingType(BCnCarBonusApplicationFinancingType aCarBonusApplicationFinancingType) {
		carBonusApplicationFinancingType = aCarBonusApplicationFinancingType;
	}

	/**
	 * @return the bankProductNumber
	 */
	public String getBankProductNumber() {
		return bankProductNumber;
	}

	/**
	 * @param aBankProductNumber the bankProductNumber
	 */
	public void setBankProductNumber(String aBankProductNumber) {
		bankProductNumber = aBankProductNumber;
	}

	/**
	 * @return the originalBankProductNumber
	 */
	public String getOriginalBankProductNumber() {
		return originalBankProductNumber;
	}

	/**
	 * @param aOriginalBankProductNumber the originalBankProductNumber
	 */
	public void setOriginalBankProductNumber(String aOriginalBankProductNumber) {
		originalBankProductNumber = aOriginalBankProductNumber;
	}

	/**
	 * @return the financingProvider
	 */
	public BCcFinancingProviderEO getFinancingProvider() {
		return financingProvider;
	}

	/**
	 * @param aFinancingProvider the financingProvider
	 */
	public void setFinancingProvider(BCcFinancingProviderEO aFinancingProvider) {
		financingProvider = aFinancingProvider;
	}

	/**
	 * @return the employeeCertificateNumber
	 */
	public String getEmployeeCertificateNumber() {
		return employeeCertificateNumber;
	}

	/**
	 * @param aEmployeeCertificateNumber the employeeCertificateNumber to set
	 */
	public void setEmployeeCertificateNumber(String aEmployeeCertificateNumber) {
		employeeCertificateNumber = aEmployeeCertificateNumber;
	}

	/**
	 * @return the financingType
	 */
	public BCcFinancingTypeEO getFinancingType() {
		return financingType;
	}

	/**
	 * @param aFinancingType the financingType to set
	 */
	public void setFinancingType(BCcFinancingTypeEO aFinancingType) {
		financingType = aFinancingType;
	}

	/**
	 * @return the financingContractEndDate
	 */
	public Date getFinancingContractEndDate() {
		return financingContractEndDate;
	}

	/**
	 * @param aFinancingContractEndDate the financingContractEndDate to set
	 */
	public void setFinancingContractEndDate(Date aFinancingContractEndDate) {
		financingContractEndDate = aFinancingContractEndDate;
	}

	/**
	 * @return the buyBackType
	 */
	public BCnCarBonusApplicationBuyBackType getBuyBackType() {
		return buyBackType;
	}

	/**
	 * @param aBuyBackType the buyBackType to set
	 */
	public void setBuyBackType(BCnCarBonusApplicationBuyBackType aBuyBackType) {
		buyBackType = aBuyBackType;
	}

	/**
	 * @return the otherBuyBackParty
	 */
	public String getOtherBuyBackParty() {
		return otherBuyBackParty;
	}

	/**
	 * @param aOtherBuyBackParty the otherBuyBackParty to set
	 */
	public void setOtherBuyBackParty(String aOtherBuyBackParty) {
		otherBuyBackParty = aOtherBuyBackParty;
	}

	/**
	 * @return the carBonusApplicationExportLog
	 */
	public BCcExternalSystemLogEO getCarBonusApplicationExportLog() {
		return carBonusApplicationExportLog;
	}

	/**
	 * @param aCarBonusApplicationExportLog the carBonusApplicationExportLog to set
	 */
	public void setCarBonusApplicationExportLog(BCcExternalSystemLogEO aCarBonusApplicationExportLog) {
		carBonusApplicationExportLog = aCarBonusApplicationExportLog;
	}

	/**
	 * @return the specialBonusExportLog
	 */
	public BCcExternalSystemLogEO getSpecialBonusExportLog() {
		return specialBonusExportLog;
	}

	/**
	 * @param aSpecialBonusExportLog the specialBonusExportLog to set
	 */
	public void setSpecialBonusExportLog(BCcExternalSystemLogEO aSpecialBonusExportLog) {
		specialBonusExportLog = aSpecialBonusExportLog;
	}

	/**
	 * @return the advertisingSubsidyExportRequired
	 */
	public boolean isAdvertisingSubsidyExportRequired() {
		return advertisingSubsidyExportRequired;
	}

	/**
	 * @param aAdvertisingSubsidyExportRequired the advertisingSubsidyExportRequired to set
	 */
	public void setAdvertisingSubsidyExportRequired(boolean aAdvertisingSubsidyExportRequired) {
		advertisingSubsidyExportRequired = aAdvertisingSubsidyExportRequired;
	}

	/**
	 * @return the deleted
	 */
	public boolean isDeleted() {
		return deleted;
	}

	/**
	 * @param aDeleted the deleted to set
	 */
	public void setDeleted(boolean aDeleted) {
		deleted = aDeleted;
	}

	/**
	 * @return the deletedBy
	 */
	public BCcUserEO getDeletedBy() {
		return deletedBy;
	}

	/**
	 * @param aDeletedBy the deletedBy to set
	 */
	public void setDeletedBy(BCcUserEO aDeletedBy) {
		deletedBy = aDeletedBy;
	}

	/**
	 * @return the deletedAt
	 */
	public Date getDeletedAt() {
		return deletedAt;
	}

	/**
	 * @param aDeletedAt the deletedAt to set
	 */
	public void setDeletedAt(Date aDeletedAt) {
		deletedAt = aDeletedAt;
	}

	/**
	 * @return the carBonusApplicationBankProductCollection
	 */
	public Collection<BCcCarBonusApplicationBankProductEO> getCarBonusApplicationBankProductCollection() {
		return carBonusApplicationBankProductCollection;
	}

	/**
	 * @return the carBonusApplicationFaultCollection
	 */
	public Collection<BCcCarBonusApplicationFaultEO> getCarBonusApplicationFaultCollection() {
		return carBonusApplicationFaultCollection;
	}

	/**
	 * @return the carBonusApplicationPaymentCollection
	 */
	public Collection<BCcCarBonusApplicationPaymentEO> getCarBonusApplicationPaymentCollection() {
		return carBonusApplicationPaymentCollection;
	}

	/**
	 * @return the carBonusApplicationAdvertisingSubsidyExportCollection
	 */
	public Collection<BCcCarBonusApplicationAdvertisingSubsidyExportEO> getCarBonusApplicationAdvertisingSubsidyExportCollection() {
		return carBonusApplicationAdvertisingSubsidyExportCollection;
	}

	/**
	 * @return the carBonusApplicationSpecialBonusCollection
	 */
	public Collection<BCcCarBonusApplicationSpecialBonusEO> getCarBonusApplicationSpecialBonusCollection() {
		return carBonusApplicationSpecialBonusCollection;
	}

	/**
	 * @return the carBonusApplicationLogCollection
	 */
	public Collection<BCcCarBonusApplicationLogEO> getCarBonusApplicationLogCollection() {
		return carBonusApplicationLogCollection;
	}

}
