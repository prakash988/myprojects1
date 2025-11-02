package com.bcpraha.prj.psafs.dal.eo.customer;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerPaymentTermApprovalState;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerRelationType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.customer.BCcCustomerPaymentTermApprovalStateEnumUserType;
import com.bcpraha.prj.psafs.dal.common.customer.BCcCustomerRelationTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCustomerPaymentTermApprovalItemForGridEO}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 20.04.2023 13:33
 */
@Entity
@Table(name = BCcgMetadata.V_CUSTOMER_PAYMENT_TERM_APPROVAL_ITEM_FOR_GRID_ENTITY.ENTITY_NAME)
public class BCcCustomerPaymentTermApprovalItemForGridEO extends BCcCommonEO {

	@Id
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_APPROVAL_ITEM_ENTITY.CUSTOMER_PAYMENT_TERM_APPROVAL_ITEM_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_CUSTOMER_PAYMENT_TERM_APPROVAL_ITEM_FOR_GRID_ENTITY.CUSTOMER_PAYMENT_TERM_APPROVAL_ITEM_ID_FIELD_NAME, unique = true)
	private BCcDataId customerPaymentTermApprovalItemId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_APPROVAL_ENTITY.CUSTOMER_PAYMENT_TERM_APPROVAL_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_CUSTOMER_PAYMENT_TERM_APPROVAL_ITEM_FOR_GRID_ENTITY.CUSTOMER_PAYMENT_TERM_APPROVAL_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId customerPaymentTermApprovalId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_CUSTOMER_PAYMENT_TERM_APPROVAL_ITEM_FOR_GRID_ENTITY.CUSTOMER_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId customerId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_MARKET_ENTITY.MARKET_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_CUSTOMER_PAYMENT_TERM_APPROVAL_ITEM_FOR_GRID_ENTITY.MARKET_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId marketId;

	@Column(name = BCcgMetadata.V_CUSTOMER_PAYMENT_TERM_APPROVAL_ITEM_FOR_GRID_ENTITY.MARKET_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String marketName;

	@Column(name = BCcgMetadata.V_CUSTOMER_PAYMENT_TERM_APPROVAL_ITEM_FOR_GRID_ENTITY.CUSTOMER_PAYMENT_TERM_APPROVAL_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String customerPaymentTermApprovalCode;

	@Column(name = BCcgMetadata.V_CUSTOMER_PAYMENT_TERM_APPROVAL_ITEM_FOR_GRID_ENTITY.CUSTOMER_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String customerCode;

	@Column(name = BCcgMetadata.V_CUSTOMER_PAYMENT_TERM_APPROVAL_ITEM_FOR_GRID_ENTITY.CUSTOMER_NATIONAL_IDENT_FIELD_NAME, insertable = false, updatable = false)
	private String customerNationalIdent;

	@Column(name = BCcgMetadata.V_CUSTOMER_PAYMENT_TERM_APPROVAL_ITEM_FOR_GRID_ENTITY.CUSTOMER_VAT_IDENT_FIELD_NAME, insertable = false, updatable = false)
	private String customerVatIdent;

	@Column(name = BCcgMetadata.V_CUSTOMER_PAYMENT_TERM_APPROVAL_ITEM_FOR_GRID_ENTITY.CUSTOMER_LEGAL_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String customerLegalName;

	@Column(name = BCcgMetadata.V_CUSTOMER_PAYMENT_TERM_APPROVAL_ITEM_FOR_GRID_ENTITY.CITY_FIELD_NAME, insertable = false, updatable = false)
	private String city;

	@Column(name = BCcgMetadata.V_CUSTOMER_PAYMENT_TERM_APPROVAL_ITEM_FOR_GRID_ENTITY.ZIP_FIELD_NAME, insertable = false, updatable = false)
	private String zip;

	@Type(type = BCcCustomerRelationTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_CUSTOMER_PAYMENT_TERM_APPROVAL_ITEM_FOR_GRID_ENTITY.CUSTOMER_RELATION_TYPE_FIELD_NAME, insertable = false, updatable = false)
	private BCnCustomerRelationType customerRelationType;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_CUSTOMER_PAYMENT_TERM_APPROVAL_ITEM_FOR_GRID_ENTITY.MASTER_CUSTOMER_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId masterCustomerId;

	@Column(name = BCcgMetadata.V_CUSTOMER_PAYMENT_TERM_APPROVAL_ITEM_FOR_GRID_ENTITY.MASTER_CUSTOMER_NATIONAL_IDENT_FIELD_NAME, insertable = false, updatable = false)
	private String masterCustomerNationalIdent;

	@Column(name = BCcgMetadata.V_CUSTOMER_PAYMENT_TERM_APPROVAL_ITEM_FOR_GRID_ENTITY.PAYMENT_TERM_LEAD_TIME_TYPE_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String paymentTermLeadTimeTypeName;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DRE_RESOURCE_KEY_ENTITY.RESOURCE_KEY_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_CUSTOMER_PAYMENT_TERM_APPROVAL_ITEM_FOR_GRID_ENTITY.PAYMENT_TERM_LEAD_TIME_TYPE_RESOURCE_KEY_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId paymentTermLeadTimeTypeResourceKeyId;

	@Column(name = BCcgMetadata.V_CUSTOMER_PAYMENT_TERM_APPROVAL_ITEM_FOR_GRID_ENTITY.LEAD_TIME_IN_DAYS_FIELD_NAME, insertable = false, updatable = false)
	private Integer leadTimeInDays;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_CUSTOMER_PAYMENT_TERM_APPROVAL_ITEM_FOR_GRID_ENTITY.VALID_SINCE_FIELD_NAME, insertable = false, updatable = false)
	private Date validSince;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_CUSTOMER_PAYMENT_TERM_APPROVAL_ITEM_FOR_GRID_ENTITY.VALID_UNTIL_FIELD_NAME, insertable = false, updatable = false)
	private Date validUntil;

	@Type(type = BCcCustomerPaymentTermApprovalStateEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_CUSTOMER_PAYMENT_TERM_APPROVAL_ITEM_FOR_GRID_ENTITY.STATE_FIELD_NAME, insertable = false, updatable = false)
	private BCnCustomerPaymentTermApprovalState customerPaymentTermApprovalState;

	@Override
	protected Object getBusinessKey() {
		return getCustomerPaymentTermApprovalItemId();
	}

	/**
	 * Gets customer payment term approval item id.
	 *
	 * @return the customer payment term approval item id
	 */
	public BCcDataId getCustomerPaymentTermApprovalItemId() {
		return customerPaymentTermApprovalItemId;
	}

	/**
	 * Gets customer payment term approval id.
	 *
	 * @return the customer payment term approval id
	 */
	public BCcDataId getCustomerPaymentTermApprovalId() {
		return customerPaymentTermApprovalId;
	}

	/**
	 * Gets customer id.
	 *
	 * @return the customer id
	 */
	public BCcDataId getCustomerId() {
		return customerId;
	}

	/**
	 * Gets market id.
	 *
	 * @return the market id
	 */
	public BCcDataId getMarketId() {
		return marketId;
	}

	/**
	 * Gets market name.
	 *
	 * @return the market name
	 */
	public String getMarketName() {
		return marketName;
	}

	/**
	 * Gets customer payment term approval code.
	 *
	 * @return the customer payment term approval code
	 */
	public String getCustomerPaymentTermApprovalCode() {
		return customerPaymentTermApprovalCode;
	}

	/**
	 * Gets customer code.
	 *
	 * @return the customer code
	 */
	public String getCustomerCode() {
		return customerCode;
	}

	/**
	 * Gets customer national ident.
	 *
	 * @return the customer national ident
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
	 * @return the customer legal name
	 */
	public String getCustomerLegalName() {
		return customerLegalName;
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
	 * Gets customer relation type.
	 *
	 * @return the customer relation type
	 */
	public BCnCustomerRelationType getCustomerRelationType() {
		return customerRelationType;
	}

	/**
	 * Gets master customer id.
	 *
	 * @return the master customer id
	 */
	public BCcDataId getMasterCustomerId() {
		return masterCustomerId;
	}

	/**
	 * Gets master customer national ident.
	 *
	 * @return the master customer national ident
	 */
	public String getMasterCustomerNationalIdent() {
		return masterCustomerNationalIdent;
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
	 * Gets lead time in days.
	 *
	 * @return the lead time in days
	 */
	public Integer getLeadTimeInDays() {
		return leadTimeInDays;
	}

	/**
	 * Gets valid since.
	 *
	 * @return the valid since
	 */
	public Date getValidSince() {
		return validSince;
	}

	/**
	 * Gets valid until.
	 *
	 * @return the valid until
	 */
	public Date getValidUntil() {
		return validUntil;
	}

	/**
	 * Gets customer payment term approval state.
	 *
	 * @return the customer payment term approval state
	 */
	public BCnCustomerPaymentTermApprovalState getCustomerPaymentTermApprovalState() {
		return customerPaymentTermApprovalState;
	}
}
