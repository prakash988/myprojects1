package com.bcpraha.prj.psafs.dal.eo.customer;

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
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerCareType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerRelationType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.customer.BCcCustomerBuyPhaseStateEnumUserType;
import com.bcpraha.prj.psafs.dal.common.customer.BCcCustomerCareTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.common.customer.BCcCustomerRelationTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.common.customer.BCcCustomerTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCustomerForGridEO}
 * </p>
 * <p>
 * Description: Customer for grid EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev$
 * @date 3.2.2013 20:08:58
 */
@Entity
@Table(name = BCcgMetadata.V_CUSTOMER_FOR_GRID_ENTITY.ENTITY_NAME)
public class BCcCustomerForGridEO extends BCcCommonEO {

	@Id
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_CUSTOMER_FOR_GRID_ENTITY.CUSTOMER_ID_FIELD_NAME, unique = true)
	private BCcDataId customerId;

	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = BCcgMetadata.V_CUSTOMER_FOR_GRID_ENTITY.CUSTOMER_ID_FIELD_NAME, nullable = false, insertable = false, updatable = false)
	private BCcCustomerEO customer;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_MARKET_ENTITY.MARKET_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_CUSTOMER_FOR_GRID_ENTITY.MARKET_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId marketId;

	@Column(name = BCcgMetadata.V_CUSTOMER_FOR_GRID_ENTITY.MARKET_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String marketName;

	@Column(name = BCcgMetadata.V_CUSTOMER_FOR_GRID_ENTITY.CUSTOMER_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String customerCode;

	@Column(name = BCcgMetadata.V_CUSTOMER_FOR_GRID_ENTITY.CUSTOMER_NATIONAL_IDENT_FIELD_NAME, insertable = false, updatable = false)
	private String customerNationalIdent;

	@Column(name = BCcgMetadata.V_CUSTOMER_FOR_GRID_ENTITY.CUSTOMER_VAT_IDENT_FIELD_NAME, insertable = false, updatable = false)
	private String customerVatIdent;

	@Column(name = BCcgMetadata.V_CUSTOMER_FOR_GRID_ENTITY.CUSTOMER_LEGAL_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String customerLegalName;

	@Column(name = BCcgMetadata.V_CUSTOMER_FOR_GRID_ENTITY.DUNS_NUMBER_FIELD_NAME, insertable = false, updatable = false)
	private String dunsNumber;

	@Column(name = BCcgMetadata.V_CUSTOMER_FOR_GRID_ENTITY.CUSTOMER_RRDI_NUMBERS_FIELD_NAME, insertable = false, updatable = false)
	private String customerRrdiNumbers;

	@Column(name = BCcgMetadata.V_CUSTOMER_FOR_GRID_ENTITY.STREET_FIELD_NAME, insertable = false, updatable = false)
	private String street;

	@Column(name = BCcgMetadata.V_CUSTOMER_FOR_GRID_ENTITY.STREET_NUMBER_FIELD_NAME, insertable = false, updatable = false)
	private String streetNumber;

	@Column(name = BCcgMetadata.V_CUSTOMER_FOR_GRID_ENTITY.CITY_FIELD_NAME, insertable = false, updatable = false)
	private String city;

	@Column(name = BCcgMetadata.V_CUSTOMER_FOR_GRID_ENTITY.ZIP_FIELD_NAME, insertable = false, updatable = false)
	private String zip;

	@Type(type = BCcCustomerCareTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_CUSTOMER_FOR_GRID_ENTITY.CUSTOMER_CARE_TYPE_FIELD_NAME, insertable = false, updatable = false)
	private BCnCustomerCareType customerCareType;

	@Column(name = BCcgMetadata.V_CUSTOMER_FOR_GRID_ENTITY.RESPONSIBLE_KAM_USER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String responsibleKamUserName;

	@Column(name = BCcgMetadata.V_CUSTOMER_FOR_GRID_ENTITY.KAM_DISTRICT_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String kamDistrictNameName;

	@Type(type = BCcCustomerTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_CUSTOMER_FOR_GRID_ENTITY.CUSTOMER_TYPE_FIELD_NAME, insertable = false, updatable = false)
	private BCnCustomerType customerType;

	@Column(name = BCcgMetadata.V_CUSTOMER_FOR_GRID_ENTITY.IS_LEASER_FIELD_NAME, insertable = false, updatable = false)
	private boolean isLeaser;

	@Column(name = BCcgMetadata.V_CUSTOMER_FOR_GRID_ENTITY.CUSTOMER_BUSINESS_TYPE_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String customerBusinessTypeName;

	@Type(type = BCcCustomerBuyPhaseStateEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_CUSTOMER_FOR_GRID_ENTITY.CUSTOMER_BUY_PHASE_STATE_FIELD_NAME, insertable = false, updatable = false)
	private BCnCustomerBuyPhaseState customerBuyPhaseState;

	@Column(name = BCcgMetadata.V_CUSTOMER_FOR_GRID_ENTITY.IS_DIRECT_CUSTOMER_CARE_FIELD_NAME, insertable = false, updatable = false)
	private boolean isDirectCustomerCare;

	@Column(name = BCcgMetadata.V_CUSTOMER_FOR_GRID_ENTITY.CUSTOMER_CLASSIFICATION_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String customerClassificationName;

	@Type(type = BCcCustomerRelationTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_CUSTOMER_FOR_GRID_ENTITY.CUSTOMER_RELATION_TYPE_FIELD_NAME, insertable = false, updatable = false)
	private BCnCustomerRelationType customerRelationType;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_CUSTOMER_FOR_GRID_ENTITY.MASTER_CUSTOMER_ID_FIELD_NAME, unique = true)
	private BCcDataId masterCustomerId;

	@Column(name = BCcgMetadata.V_CUSTOMER_FOR_GRID_ENTITY.MASTER_CUSTOMER_LEGAL_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String masterCustomerLegalName;

	@Column(name = BCcgMetadata.V_CUSTOMER_FOR_GRID_ENTITY.MASTER_CUSTOMER_RRDI_NUMBERS_FIELD_NAME, insertable = false, updatable = false)
	private String masterCustomerRrdiNumbers;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_PAYMENT_TERM_LEAD_TIME_TYPE_ENTITY.PAYMENT_TERM_LEAD_TIME_TYPE_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_CUSTOMER_FOR_GRID_ENTITY.PAYMENT_TERM_LEAD_TIME_TYPE_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId paymentTermLeadTimeTypeId;

	@Column(name = BCcgMetadata.V_CUSTOMER_FOR_GRID_ENTITY.PAYMENT_TERM_LEAD_TIME_TYPE_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String paymentTermLeadTimeTypeName;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DRE_RESOURCE_KEY_ENTITY.RESOURCE_KEY_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_CUSTOMER_FOR_GRID_ENTITY.PAYMENT_TERM_LEAD_TIME_TYPE_RESOURCE_KEY_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId paymentTermLeadTimeTypeResourceKeyId;

	@Column(name = BCcgMetadata.V_CUSTOMER_FOR_GRID_ENTITY.PAYMENT_TERM_LEAD_TIME_IN_DAYS_FIELD_NAME, insertable = false, updatable = false)
	private Integer paymentTermLeadTimeInDays;

	@Column(name = BCcgMetadata.V_CUSTOMER_FOR_GRID_ENTITY.TOTAL_ANNUAL_DEMAND_FIELD_NAME, insertable = false, updatable = false)
	private Integer totalAnnualDemand;

	@Column(name = BCcgMetadata.V_CUSTOMER_FOR_GRID_ENTITY.PEUGEOT_ANNUAL_DEMAND_FIELD_NAME, insertable = false, updatable = false)
	private Integer peugeotAnnualDemand;

	@Column(name = BCcgMetadata.V_CUSTOMER_FOR_GRID_ENTITY.CITROEN_ANNUAL_DEMAND_FIELD_NAME, insertable = false, updatable = false)
	private Integer citroenAnnualDemand;

	@Column(name = BCcgMetadata.V_CUSTOMER_FOR_GRID_ENTITY.DS_ANNUAL_DEMAND_FIELD_NAME, insertable = false, updatable = false)
	private Integer dsAnnualDemand;

	@Column(name = BCcgMetadata.V_CUSTOMER_FOR_GRID_ENTITY.OPEL_ANNUAL_DEMAND_FIELD_NAME, insertable = false, updatable = false)
	private Integer opelAnnualDemand;

	@Column(name = BCcgMetadata.V_CUSTOMER_FOR_GRID_ENTITY.CAR_COUNT_FIELD_NAME, insertable = false, updatable = false)
	private Integer carCount;

	@Column(name = BCcgMetadata.V_CUSTOMER_FOR_GRID_ENTITY.PEUGEOT_PROTOCOL_REMAINING_DAYS_FIELD_NAME, insertable = false, updatable = false)
	private Integer peugeotProtocolRemainingDays;

	@Column(name = BCcgMetadata.V_CUSTOMER_FOR_GRID_ENTITY.CITROEN_PROTOCOL_REMAINING_DAYS_FIELD_NAME, insertable = false, updatable = false)
	private Integer citroenProtocolRemainingDays;

	@Column(name = BCcgMetadata.V_CUSTOMER_FOR_GRID_ENTITY.DS_PROTOCOL_REMAINING_DAYS_FIELD_NAME, insertable = false, updatable = false)
	private Integer dsProtocolRemainingDays;

	@Column(name = BCcgMetadata.V_CUSTOMER_FOR_GRID_ENTITY.OPEL_PROTOCOL_REMAINING_DAYS_FIELD_NAME, insertable = false, updatable = false)
	private Integer opelProtocolRemainingDays;

	@Column(name = BCcgMetadata.V_CUSTOMER_FOR_GRID_ENTITY.VAUXHALL_PROTOCOL_REMAINING_DAYS_FIELD_NAME, insertable = false, updatable = false)
	private Integer vauxhallProtocolRemainingDays;

	@Column(name = BCcgMetadata.V_CUSTOMER_FOR_GRID_ENTITY.CREATED_BY_USER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String createdByUserName;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_CUSTOMER_FOR_GRID_ENTITY.CREATED_AT_FIELD_NAME, insertable = false, updatable = false)
	private Date createdAt;

	@Column(name = BCcgMetadata.V_CUSTOMER_FOR_GRID_ENTITY.CHANGED_BY_USER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String changedByUserName;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_CUSTOMER_FOR_GRID_ENTITY.CHANGED_AT_FIELD_NAME, insertable = false, updatable = false)
	private Date changedAt;

	/**
	 * Constructs {@link BCcCustomerForGridEO}
	 */
	public BCcCustomerForGridEO() {
		super();
	}

	/**
	 * {@inheritDoc}
	 *
	 * @see com.bcpraha.common.hibernate.eo.BCcAbstractCommonEO#getBusinessKey()
	 */
	@Override
	protected Object getBusinessKey() {
		return getCustomerId();
	}

	/**
	 * Gets customer id.
	 *
	 * @return the customerId
	 */
	public BCcDataId getCustomerId() {
		return customerId;
	}

	/**
	 * Gets customer.
	 *
	 * @return the customer
	 */
	public BCcCustomerEO getCustomer() {
		return customer;
	}

	/**
	 * Gets market id.
	 *
	 * @return the marketId
	 */
	public BCcDataId getMarketId() {
		return marketId;
	}

	/**
	 * Gets market name.
	 *
	 * @return the marketName
	 */
	public String getMarketName() {
		return marketName;
	}

	/**
	 * Gets customer code.
	 *
	 * @return the customerCode
	 */
	public String getCustomerCode() {
		return customerCode;
	}

	/**
	 * Gets customer national ident.
	 *
	 * @return the customerNationalIdent
	 */
	public String getCustomerNationalIdent() {
		return customerNationalIdent;
	}

	/**
	 * Gets customer vat ident.
	 *
	 * @return the customer vat ident
	 */
	public String getCustomerVatIdent() {
		return customerVatIdent;
	}

	/**
	 * Gets customer legal name.
	 *
	 * @return the customerLegalName
	 */
	public String getCustomerLegalName() {
		return customerLegalName;
	}

	/**
	 * Gets duns number.
	 *
	 * @return duns number
	 */
	public String getDunsNumber() {
		return dunsNumber;
	}

	/**
	 * @return the customerRrdiNumbers
	 */
	public String getCustomerRrdiNumbers() {
		return customerRrdiNumbers;
	}

	/**
	 * Gets street.
	 *
	 * @return the street
	 */
	public String getStreet() {
		return street;
	}

	/**
	 * Gets street number.
	 *
	 * @return the streetNumber
	 */
	public String getStreetNumber() {
		return streetNumber;
	}

	/**
	 * Gets city.
	 *
	 * @return the city
	 */
	public String getCity() {
		return city;
	}

	/**
	 * Gets zip.
	 *
	 * @return the zip
	 */
	public String getZip() {
		return zip;
	}

	/**
	 * Gets customer care type.
	 *
	 * @return the customerCareType
	 */
	public BCnCustomerCareType getCustomerCareType() {
		return customerCareType;
	}

	/**
	 * Gets responsible kam user name.
	 *
	 * @return the responsibleKamUserName
	 */
	public String getResponsibleKamUserName() {
		return responsibleKamUserName;
	}

	/**
	 * Gets kam district name name.
	 *
	 * @return the kamDistrictNameName
	 */
	public String getKamDistrictNameName() {
		return kamDistrictNameName;
	}

	/**
	 * Gets customer type.
	 *
	 * @return the customerType
	 */
	public BCnCustomerType getCustomerType() {
		return customerType;
	}

	/**
	 * Is leaser boolean.
	 *
	 * @return the leaser
	 */
	public boolean isLeaser() {
		return isLeaser;
	}

	/**
	 * Gets customer business type name.
	 *
	 * @return the customerBusinessTypeName
	 */
	public String getCustomerBusinessTypeName() {
		return customerBusinessTypeName;
	}

	/**
	 * Gets customer buy phase state.
	 *
	 * @return the customerBuyPhaseState
	 */
	public BCnCustomerBuyPhaseState getCustomerBuyPhaseState() {
		return customerBuyPhaseState;
	}

	/**
	 * Is direct customer care boolean.
	 *
	 * @return the isDirectCustomerCare
	 */
	public boolean isDirectCustomerCare() {
		return isDirectCustomerCare;
	}

	/**
	 * Gets customer classification name.
	 *
	 * @return the customerClassificationName
	 */
	public String getCustomerClassificationName() {
		return customerClassificationName;
	}

	/**
	 * Gets customer relation type.
	 *
	 * @return the customerRelationType
	 */
	public BCnCustomerRelationType getCustomerRelationType() {
		return customerRelationType;
	}

	/**
	 * Gets master customer id.
	 *
	 * @return the masterCustomerId
	 */
	public BCcDataId getMasterCustomerId() {
		return masterCustomerId;
	}

	/**
	 * Gets master customer legal name.
	 *
	 * @return the masterCustomerLegalName
	 */
	public String getMasterCustomerLegalName() {
		return masterCustomerLegalName;
	}

	/**
	 * @return the masterCustomerRrdiNumbers
	 */
	public String getMasterCustomerRrdiNumbers() {
		return masterCustomerRrdiNumbers;
	}

	/**
	 * Gets payment term lead time type id.
	 *
	 * @return payment term lead time type
	 */
	public BCcDataId getPaymentTermLeadTimeTypeId() {
		return paymentTermLeadTimeTypeId;
	}

	/**
	 * Gets payment term lead time type name.
	 *
	 * @return the payment term lead time type name
	 */
	public String getPaymentTermLeadTimeTypeName() {
		return paymentTermLeadTimeTypeName;
	}

	/**
	 * Gets payment term lead time type resource key id.
	 *
	 * @return the payment term lead time type resource key id
	 */
	public BCcDataId getPaymentTermLeadTimeTypeResourceKeyId() {
		return paymentTermLeadTimeTypeResourceKeyId;
	}

	/**
	 * Gets payment term lead time in days.
	 *
	 * @return payment term lead time in days
	 */
	public Integer getPaymentTermLeadTimeInDays() {
		return paymentTermLeadTimeInDays;
	}

	/**
	 * Gets total annual demand.
	 *
	 * @return the vehicleAnnualDemand
	 */
	public Integer getTotalAnnualDemand() {
		return totalAnnualDemand;
	}

	/**
	 * Gets peugeot annual demand.
	 *
	 * @return the peugeotAnnualDemand
	 */
	public Integer getPeugeotAnnualDemand() {
		return peugeotAnnualDemand;
	}

	/**
	 * Gets citroen annual demand.
	 *
	 * @return the citroenAnnualDemand
	 */
	public Integer getCitroenAnnualDemand() {
		return citroenAnnualDemand;
	}

	/**
	 * Gets ds annual demand.
	 *
	 * @return the dsAnnualDemand
	 */
	public Integer getDsAnnualDemand() {
		return dsAnnualDemand;
	}

	/**
	 * Gets opel annual demand.
	 *
	 * @return the opelAnnualDemand
	 */
	public Integer getOpelAnnualDemand() {
		return opelAnnualDemand;
	}

	/**
	 * Gets car count.
	 *
	 * @return the carCount
	 */
	public Integer getCarCount() {
		return carCount;
	}

	/**
	 * Gets peugeot protocol remaining days.
	 *
	 * @return the peugeotProtocolRemainingDays
	 */
	public Integer getPeugeotProtocolRemainingDays() {
		return peugeotProtocolRemainingDays;
	}

	/**
	 * Gets citroen protocol remaining days.
	 *
	 * @return the citroenProtocolRemainingDays
	 */
	public Integer getCitroenProtocolRemainingDays() {
		return citroenProtocolRemainingDays;
	}

	/**
	 * Gets ds protocol remaining days.
	 *
	 * @return the dsProtocolRemainingDays
	 */
	public Integer getDsProtocolRemainingDays() {
		return dsProtocolRemainingDays;
	}

	/**
	 * Gets opel protocol remaining days.
	 *
	 * @return the opelProtocolRemainingDays
	 */
	public Integer getOpelProtocolRemainingDays() {
		return opelProtocolRemainingDays;
	}

	/**
	 * Gets vauxhall protocol remaining days.
	 *
	 * @return the vauxhallProtocolRemainingDays
	 */
	public Integer getVauxhallProtocolRemainingDays() {
		return vauxhallProtocolRemainingDays;
	}

	/**
	 * Gets created by user name.
	 *
	 * @return the createdByUserName
	 */
	public String getCreatedByUserName() {
		return createdByUserName;
	}

	/**
	 * Gets created at.
	 *
	 * @return the createdAt
	 */
	public Date getCreatedAt() {
		return createdAt;
	}

	/**
	 * Gets changed by user name.
	 *
	 * @return the changedByUserName
	 */
	public String getChangedByUserName() {
		return changedByUserName;
	}

	/**
	 * Gets changed at.
	 *
	 * @return the changedAt
	 */
	public Date getChangedAt() {
		return changedAt;
	}
}
