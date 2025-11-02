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
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerPaymentTermState;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.customer.BCcCustomerPaymentTermStateEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCustomerPaymentTermForGridEO}
 * </p>
 * <p>
 * Description: Customer payment term for grid EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 21.03.2023 9:09
 */
@Entity
@Table(name = BCcgMetadata.V_CUSTOMER_PAYMENT_TERM_FOR_GRID_ENTITY.ENTITY_NAME)
public class BCcCustomerPaymentTermForGridEO extends BCcCommonEO {

	@Id
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_ENTITY.CUSTOMER_PAYMENT_TERM_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_CUSTOMER_PAYMENT_TERM_FOR_GRID_ENTITY.CUSTOMER_PAYMENT_TERM_ID_FIELD_NAME, unique = true)
	private BCcDataId customerPaymentTermId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_CUSTOMER_PAYMENT_TERM_FOR_GRID_ENTITY.CUSTOMER_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId customerId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_PAYMENT_TERM_LEAD_TIME_TYPE_ENTITY.PAYMENT_TERM_LEAD_TIME_TYPE_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_CUSTOMER_PAYMENT_TERM_FOR_GRID_ENTITY.PAYMENT_TERM_LEAD_TIME_TYPE_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId paymentTermLeadTimeTypeId;

	@Column(name = BCcgMetadata.V_CUSTOMER_PAYMENT_TERM_FOR_GRID_ENTITY.PAYMENT_TERM_LEAD_TIME_TYPE_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String paymentTermLeadTimeTypeName;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DRE_RESOURCE_KEY_ENTITY.RESOURCE_KEY_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_CUSTOMER_PAYMENT_TERM_FOR_GRID_ENTITY.PAYMENT_TERM_LEAD_TIME_TYPE_RESOURCE_KEY_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId paymentTermLeadTimeTypeResourceKeyId;

	@Column(name = BCcgMetadata.V_CUSTOMER_PAYMENT_TERM_FOR_GRID_ENTITY.IS_DEFAULT_FIELD_NAME, insertable = false, updatable = false)
	private boolean isDefault;

	@Column(name = BCcgMetadata.V_CUSTOMER_PAYMENT_TERM_FOR_GRID_ENTITY.LEAD_TIME_IN_DAYS_FIELD_NAME, insertable = false, updatable = false)
	private Integer leadTimeInDays;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_CUSTOMER_PAYMENT_TERM_FOR_GRID_ENTITY.VALID_SINCE_FIELD_NAME, insertable = false, updatable = false)
	private Date validSince;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_CUSTOMER_PAYMENT_TERM_FOR_GRID_ENTITY.VALID_UNTIL_FIELD_NAME, insertable = false, updatable = false)
	private Date validUntil;

	@Column(name = BCcgMetadata.V_CUSTOMER_PAYMENT_TERM_FOR_GRID_ENTITY.CUSTOMER_NATIONAL_IDENT_FIELD_NAME, insertable = false, updatable = false)
	private String customerNationalIdent;

	@Column(name = BCcgMetadata.V_CUSTOMER_PAYMENT_TERM_FOR_GRID_ENTITY.CUSTOMER_VAT_IDENT_FIELD_NAME, insertable = false, updatable = false)
	private String customerVatIdent;

	@Type(type = BCcCustomerPaymentTermStateEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_CUSTOMER_PAYMENT_TERM_FOR_GRID_ENTITY.STATE_FIELD_NAME, insertable = false, updatable = false)
	private BCnCustomerPaymentTermState state;

	@Column(name = BCcgMetadata.V_CUSTOMER_PAYMENT_TERM_FOR_GRID_ENTITY.CREATED_BY_USER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String createdByUserName;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_CUSTOMER_PAYMENT_TERM_FOR_GRID_ENTITY.CREATED_AT_FIELD_NAME, insertable = false, updatable = false)
	private Date createdAt;

	@Column(name = BCcgMetadata.V_CUSTOMER_PAYMENT_TERM_FOR_GRID_ENTITY.CHANGED_BY_USER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String changedByUserName;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_CUSTOMER_PAYMENT_TERM_FOR_GRID_ENTITY.CHANGED_AT_FIELD_NAME, insertable = false, updatable = false)
	private Date changedAt;

	/**
	 * Constructs {@link BCcCustomerPaymentTermForGridEO}
	 */
	public BCcCustomerPaymentTermForGridEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getCustomerPaymentTermId();
	}

	/**
	 * @return the customerPaymentTermId
	 */
	public BCcDataId getCustomerPaymentTermId() {
		return customerPaymentTermId;
	}

	/**
	 * @return the customerId
	 */
	public BCcDataId getCustomerId() {
		return customerId;
	}

	/**
	 * @return payment term lead time type id
	 */
	public BCcDataId getPaymentTermLeadTimeTypeId() {
		return paymentTermLeadTimeTypeId;
	}

	/**
	 * @return the paymentTermLeadTimeTypeName
	 */
	public String getPaymentTermLeadTimeTypeName() {
		return paymentTermLeadTimeTypeName;
	}

	/**
	 * @return payment term lead time type resource key id
	 */
	public BCcDataId getPaymentTermLeadTimeTypeResourceKeyId() {
		return paymentTermLeadTimeTypeResourceKeyId;
	}

	/**
	 * @return is default
	 */
	public boolean isDefault() {
		return isDefault;
	}

	/**
	 * @return the leadTimeInDays
	 */
	public Integer getLeadTimeInDays() {
		return leadTimeInDays;
	}

	/**
	 * @return the validSince
	 */
	public Date getValidSince() {
		return validSince;
	}

	/**
	 * @return the validUntil
	 */
	public Date getValidUntil() {
		return validUntil;
	}

	/**
	 * @return national ident
	 */
	public String getCustomerNationalIdent() {
		return customerNationalIdent;
	}

	/**
	 * @return vat ident
	 */
	public String getCustomerVatIdent() {
		return customerVatIdent;
	}

	/**
	 * @return the state
	 */
	public BCnCustomerPaymentTermState getState() {
		return state;
	}

	/**
	 * @return the createdByUserName
	 */
	public String getCreatedByUserName() {
		return createdByUserName;
	}

	/**
	 * @return the createdAt
	 */
	public Date getCreatedAt() {
		return createdAt;
	}

	/**
	 * @return the changedByUserName
	 */
	public String getChangedByUserName() {
		return changedByUserName;
	}

	/**
	 * @return the changedAt
	 */
	public Date getChangedAt() {
		return changedAt;
	}
}
