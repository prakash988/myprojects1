package com.bcpraha.prj.psafs.dal.eo.customer;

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
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerBuyPhaseState;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerContractState;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerRelationType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.customer.BCcCustomerBuyPhaseStateEnumUserType;
import com.bcpraha.prj.psafs.dal.common.customer.BCcCustomerContractStateEnumUserType;
import com.bcpraha.prj.psafs.dal.common.customer.BCcCustomerRelationTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.common.customer.BCcCustomerTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCustomerPerformanceForGridEO}
 * </p>
 * <p>
 * Description: Customer performance for grid
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 23. 11. 2016 14:20:09
 * @version $Rev$
 */
@Entity
@Table(name = BCcgMetadata.V_CUSTOMER_PERFORMANCE_FOR_GRID_ENTITY.ENTITY_NAME)
public class BCcCustomerPerformanceForGridEO extends BCcCommonEO {

	@Id
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_CUSTOMER_PERFORMANCE_FOR_GRID_ENTITY.CUSTOMER_ID_FIELD_NAME, unique = true)
	private BCcDataId customerId;

	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = BCcgMetadata.V_CUSTOMER_PERFORMANCE_FOR_GRID_ENTITY.CUSTOMER_ID_FIELD_NAME, nullable = false, insertable = false, updatable = false)
	private BCcCustomerEO customer;

	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = BCcgMetadata.V_CUSTOMER_PERFORMANCE_FOR_GRID_ENTITY.DEALER_ID_FIELD_NAME, nullable = false, insertable = false, updatable = false)
	private BCcDealerEO dealer;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_DEALER_ENTITY.DEALER_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_CUSTOMER_PERFORMANCE_FOR_GRID_ENTITY.DEALER_ID_FIELD_NAME, nullable = false, insertable = false, updatable = false)
	private BCcDataId dealerId;

	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = BCcgMetadata.V_CUSTOMER_PERFORMANCE_FOR_GRID_ENTITY.MANDANT_ID_FIELD_NAME, nullable = false, insertable = false, updatable = false)
	private BCcMandantEO mandant;

	@Column(name = BCcgMetadata.V_CUSTOMER_PERFORMANCE_FOR_GRID_ENTITY.BUSINESS_CUSTOMER_NUMBER_FIELD_NAME, insertable = false, updatable = false)
	private String businessCustomerNumber;

	@Column(name = BCcgMetadata.V_CUSTOMER_PERFORMANCE_FOR_GRID_ENTITY.CUSTOMER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String customerName;

	@Column(name = BCcgMetadata.V_CUSTOMER_PERFORMANCE_FOR_GRID_ENTITY.STREET_FIELD_NAME, insertable = false, updatable = false)
	private String street;

	@Column(name = BCcgMetadata.V_CUSTOMER_PERFORMANCE_FOR_GRID_ENTITY.STREET_NUMBER_FIELD_NAME, insertable = false, updatable = false)
	private String streetNumber;

	@Column(name = BCcgMetadata.V_CUSTOMER_PERFORMANCE_FOR_GRID_ENTITY.CITY_FIELD_NAME, insertable = false, updatable = false)
	private String city;

	@Column(name = BCcgMetadata.V_CUSTOMER_PERFORMANCE_FOR_GRID_ENTITY.ZIP_FIELD_NAME, insertable = false, updatable = false)
	private String zip;

	@Column(name = BCcgMetadata.V_CUSTOMER_PERFORMANCE_FOR_GRID_ENTITY.DEALER_NUMBER_FIELD_NAME, insertable = false, updatable = false)
	private String dealerNumber;

	@Column(name = BCcgMetadata.V_CUSTOMER_PERFORMANCE_FOR_GRID_ENTITY.DEALER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String dealerName;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_DEALER_ENTITY.DEALER_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_CUSTOMER_PERFORMANCE_FOR_GRID_ENTITY.BROKER_FOR_DEALER_ID_FIELD_NAME, nullable = false, insertable = false, updatable = false)
	private BCcDataId brokerForDealerId;

	@Column(name = BCcgMetadata.V_CUSTOMER_PERFORMANCE_FOR_GRID_ENTITY.IS_LOCAL_DEALER_FIELD_NAME, insertable = false, updatable = false)
	private boolean isLocalDealer;

	@Column(name = BCcgMetadata.V_CUSTOMER_PERFORMANCE_FOR_GRID_ENTITY.RESPONSIBLE_SALES_AREA_KAM_USER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String responsibleSalesAreaKamUserName;

	@Column(name = BCcgMetadata.V_CUSTOMER_PERFORMANCE_FOR_GRID_ENTITY.KAM_SALES_AREA_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String kamSalesAreaName;

	@Column(name = BCcgMetadata.V_CUSTOMER_PERFORMANCE_FOR_GRID_ENTITY.SALES_AREA_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String salesAreaName;

	@Column(name = BCcgMetadata.V_CUSTOMER_PERFORMANCE_FOR_GRID_ENTITY.IS_NEW_CUSTOMER_FIELD_NAME, insertable = false, updatable = false)
	private boolean isNewCustomer;

	@Type(type = BCcCustomerTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_CUSTOMER_PERFORMANCE_FOR_GRID_ENTITY.CUSTOMER_TYPE_FIELD_NAME, insertable = false, updatable = false)
	private BCnCustomerType customerType;

	@Type(type = BCcCustomerBuyPhaseStateEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_CUSTOMER_PERFORMANCE_FOR_GRID_ENTITY.CUSTOMER_BUY_PHASE_STATE_FIELD_NAME, insertable = false, updatable = false)
	private BCnCustomerBuyPhaseState customerBuyPhaseState;

	@Column(name = BCcgMetadata.V_CUSTOMER_PERFORMANCE_FOR_GRID_ENTITY.IS_DIRECT_CUSTOMER_CARE_FIELD_NAME, insertable = false, updatable = false)
	private boolean isDirectCustomerCare;

	@Column(name = BCcgMetadata.V_CUSTOMER_PERFORMANCE_FOR_GRID_ENTITY.CUSTOMER_CLASSIFICATION_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String customerClassificationName;

	@Type(type = BCcCustomerRelationTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_CUSTOMER_PERFORMANCE_FOR_GRID_ENTITY.CUSTOMER_RELATION_TYPE_FIELD_NAME, insertable = false, updatable = false)
	private BCnCustomerRelationType customerRelationType;

	@Column(name = BCcgMetadata.V_CUSTOMER_PERFORMANCE_FOR_GRID_ENTITY.CONTRACT_TYPE_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String contractTypeName;

	@Column(name = BCcgMetadata.V_CUSTOMER_PERFORMANCE_FOR_GRID_ENTITY.CONTRACT_USAGE_TYPE_FIELD_NAME, insertable = false, updatable = false)
	private String contractUsageType;

	@Type(type = BCcCustomerContractStateEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_CUSTOMER_PERFORMANCE_FOR_GRID_ENTITY.CONTRACT_STATE_FIELD_NAME, insertable = false, updatable = false)
	private BCnCustomerContractState contractState;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_CUSTOMER_PERFORMANCE_FOR_GRID_ENTITY.CONTRACT_VALID_UNTIL_FIELD_NAME, insertable = false, updatable = false)
	private Date contractValidUntil;

	@Column(name = BCcgMetadata.V_CUSTOMER_PERFORMANCE_FOR_GRID_ENTITY.PREVIOUS_YEAR_FIRST_REGISTRATION_DATE_BASED_APPLICATIONS_FIELD_NAME, insertable = false, updatable = false)
	private Integer previousYearFirstRegistrationDateBasedApplications;

	@Column(name = BCcgMetadata.V_CUSTOMER_PERFORMANCE_FOR_GRID_ENTITY.PREVIOUS_YEAR_SALES_CONTRACT_DATE_BASED_APPLICATIONS_FIELD_NAME, insertable = false, updatable = false)
	private Integer previousYearSalesContractDateBasedApplications;

	@Column(name = BCcgMetadata.V_CUSTOMER_PERFORMANCE_FOR_GRID_ENTITY.CURRENT_QUARTER_SALES_TARGET_FIELD_NAME, insertable = false, updatable = false)
	private Integer currentQuarterSalesTarget;

	@Column(name = BCcgMetadata.V_CUSTOMER_PERFORMANCE_FOR_GRID_ENTITY.CURRENT_QUARTER_FIRST_REGISTRATION_DATE_BASED_APPLICATIONS_FIELD_NAME, insertable = false, updatable = false)
	private Integer currentQuarterFirstRegistrationDateBasedApplications;

	@Column(name = BCcgMetadata.V_CUSTOMER_PERFORMANCE_FOR_GRID_ENTITY.CURRENT_QUARTER_SALES_CONTRACT_DATE_BASED_APPLICATIONS_FIELD_NAME, insertable = false, updatable = false)
	private Integer currentQuarterSalesContractDateBasedApplications;

	@Column(name = BCcgMetadata.V_CUSTOMER_PERFORMANCE_FOR_GRID_ENTITY.CURRENT_QUARTER_FIRST_REGISTRATION_DATE_BASED_PERCENTAGE_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal currentQuarterFirstRegistrationDateBasedPercentage;

	@Column(name = BCcgMetadata.V_CUSTOMER_PERFORMANCE_FOR_GRID_ENTITY.CURRENT_QUARTER_SALES_CONTRACT_DATE_BASED_PERCENTAGE_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal currentQuarterSalesContractDateBasedPercentage;

	@Column(name = BCcgMetadata.V_CUSTOMER_PERFORMANCE_FOR_GRID_ENTITY.CURRENT_YEAR_SALES_TARGET_FIELD_NAME, insertable = false, updatable = false)
	private Integer currentYearSalesTarget;

	@Column(name = BCcgMetadata.V_CUSTOMER_PERFORMANCE_FOR_GRID_ENTITY.CURRENT_YEAR_FIRST_REGISTRATION_DATE_BASED_APPLICATIONS_FIELD_NAME, insertable = false, updatable = false)
	private Integer currentYearFirstRegistrationDateBasedApplications;

	@Column(name = BCcgMetadata.V_CUSTOMER_PERFORMANCE_FOR_GRID_ENTITY.CURRENT_YEAR_SALES_CONTRACT_DATE_BASED_APPLICATIONS_FIELD_NAME, insertable = false, updatable = false)
	private Integer currentYearSalesContractDateBasedApplications;

	@Column(name = BCcgMetadata.V_CUSTOMER_PERFORMANCE_FOR_GRID_ENTITY.CURRENT_YEAR_FIRST_REGISTRATION_DATE_BASED_PERCENTAGE_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal currentYearFirstRegistrationDateBasedPercentage;

	@Column(name = BCcgMetadata.V_CUSTOMER_PERFORMANCE_FOR_GRID_ENTITY.CURRENT_YEAR_SALES_CONTRACT_DATE_BASED_PERCENTAGE_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal currentYearSalesContractDateBasedPercentage;

	@Column(name = BCcgMetadata.V_CUSTOMER_PERFORMANCE_FOR_GRID_ENTITY.NEXT_YEAR_SALES_TARGET_FIELD_NAME, insertable = false, updatable = false)
	private Integer nextYearSalesTarget;

	@Override
	protected Object getBusinessKey() {
		return getCustomerId();
	}

	/**
	 * @return the customerId
	 */
	public BCcDataId getCustomerId() {
		return customerId;
	}

	/**
	 * @return the customer
	 */
	public BCcCustomerEO getCustomer() {
		return customer;
	}

	/**
	 * @return the dealer
	 */
	public BCcDealerEO getDealer() {
		return dealer;
	}

	/**
	 * @return the dealerId
	 */
	public BCcDataId getDealerId() {
		return dealerId;
	}

	/**
	 * @return the mandant
	 */
	public BCcMandantEO getMandant() {
		return mandant;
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
	 * @return the street
	 */
	public String getStreet() {
		return street;
	}

	/**
	 * @return the streetNumber
	 */
	public String getStreetNumber() {
		return streetNumber;
	}

	/**
	 * @return the city
	 */
	public String getCity() {
		return city;
	}

	/**
	 * @return the zip
	 */
	public String getZip() {
		return zip;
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
	 * @return the brokerForDealerId
	 */
	public BCcDataId getBrokerForDealerId() {
		return brokerForDealerId;
	}

	/**
	 * @return the isLocalDealer
	 */
	public boolean isLocalDealer() {
		return isLocalDealer;
	}

	/**
	 * @return the responsibleSalesAreaKamUserName
	 */
	public String getResponsibleSalesAreaKamUserName() {
		return responsibleSalesAreaKamUserName;
	}

	/**
	 * @return the kamSalesAreaName
	 */
	public String getKamSalesAreaName() {
		return kamSalesAreaName;
	}

	/**
	 * @return the salesAreaName
	 */
	public String getSalesAreaName() {
		return salesAreaName;
	}

	/**
	 * @return the isNewCustomer
	 */
	public boolean isNewCustomer() {
		return isNewCustomer;
	}

	/**
	 * @return the customerType
	 */
	public BCnCustomerType getCustomerType() {
		return customerType;
	}

	/**
	 * @return the customerBuyPhaseState
	 */
	public BCnCustomerBuyPhaseState getCustomerBuyPhaseState() {
		return customerBuyPhaseState;
	}

	/**
	 * @return the isDirectCustomerCare
	 */
	public boolean isDirectCustomerCare() {
		return isDirectCustomerCare;
	}

	/**
	 * @return the customerClassificationName
	 */
	public String getCustomerClassificationName() {
		return customerClassificationName;
	}

	/**
	 * @return the customerRelationType
	 */
	public BCnCustomerRelationType getCustomerRelationType() {
		return customerRelationType;
	}

	/**
	 * @return the contractTypeName
	 */
	public String getContractTypeName() {
		return contractTypeName;
	}

	/**
	 * @return the contractUsageType
	 */
	public String getContractUsageType() {
		return contractUsageType;
	}

	/**
	 * @return the contractState
	 */
	public BCnCustomerContractState getContractState() {
		return contractState;
	}

	/**
	 * @return the contractValidUntil
	 */
	public Date getContractValidUntil() {
		return contractValidUntil;
	}

	/**
	 * @return the previousYearFirstRegistrationDateBasedApplications
	 */
	public Integer getPreviousYearFirstRegistrationDateBasedApplications() {
		return previousYearFirstRegistrationDateBasedApplications;
	}

	/**
	 * @return the previousYearSalesContractDateBasedApplications
	 */
	public Integer getPreviousYearSalesContractDateBasedApplications() {
		return previousYearSalesContractDateBasedApplications;
	}

	/**
	 * @return the currentQuarterSalesTarget
	 */
	public Integer getCurrentQuarterSalesTarget() {
		return currentQuarterSalesTarget;
	}

	/**
	 * @return the currentQuarterFirstRegistrationDateBasedApplications
	 */
	public Integer getCurrentQuarterFirstRegistrationDateBasedApplications() {
		return currentQuarterFirstRegistrationDateBasedApplications;
	}

	/**
	 * @return the currentQuarterSalesContractDateBasedApplications
	 */
	public Integer getCurrentQuarterSalesContractDateBasedApplications() {
		return currentQuarterSalesContractDateBasedApplications;
	}

	/**
	 * @return the currentQuarterFirstRegistrationDateBasedPercentage
	 */
	public BigDecimal getCurrentQuarterFirstRegistrationDateBasedPercentage() {
		return currentQuarterFirstRegistrationDateBasedPercentage;
	}

	/**
	 * @return the currentQuarterSalesContractDateBasedPercentage
	 */
	public BigDecimal getCurrentQuarterSalesContractDateBasedPercentage() {
		return currentQuarterSalesContractDateBasedPercentage;
	}

	/**
	 * @return the currentYearSalesTarget
	 */
	public Integer getCurrentYearSalesTarget() {
		return currentYearSalesTarget;
	}

	/**
	 * @return the currentYearFirstRegistrationDateBasedApplications
	 */
	public Integer getCurrentYearFirstRegistrationDateBasedApplications() {
		return currentYearFirstRegistrationDateBasedApplications;
	}

	/**
	 * @return the currentYearSalesContractDateBasedApplications
	 */
	public Integer getCurrentYearSalesContractDateBasedApplications() {
		return currentYearSalesContractDateBasedApplications;
	}

	/**
	 * @return the currentYearFirstRegistrationDateBasedPercentage
	 */
	public BigDecimal getCurrentYearFirstRegistrationDateBasedPercentage() {
		return currentYearFirstRegistrationDateBasedPercentage;
	}

	/**
	 * @return the currentYearSalesContractDateBasedPercentage
	 */
	public BigDecimal getCurrentYearSalesContractDateBasedPercentage() {
		return currentYearSalesContractDateBasedPercentage;
	}

	/**
	 * @return the nextYearSalesTarget
	 */
	public Integer getNextYearSalesTarget() {
		return nextYearSalesTarget;
	}

}
