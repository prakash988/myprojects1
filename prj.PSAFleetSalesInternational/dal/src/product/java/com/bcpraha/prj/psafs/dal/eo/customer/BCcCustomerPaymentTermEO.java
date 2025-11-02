package com.bcpraha.prj.psafs.dal.eo.customer;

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
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.validation.constraints.Size;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerPaymentTermState;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.customer.BCcCustomerPaymentTermStateEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCalculatedCarModelAttributeConditionsEO;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcPaymentTermLeadTimeEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcPaymentTermLeadTimeTypeEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiMarketDependentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCustomerPaymentTermEO}
 * </p>
 * <p>
 * Description: Customer payment term EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 16.03.2023 13:01
 */
@Entity
@Table(name = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_ENTITY.SEQUENCE_NAME)
})
public class BCcCustomerPaymentTermEO extends BCcCommonPersistentEO implements BCiMarketDependentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_ENTITY.CUSTOMER_PAYMENT_TERM_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_ENTITY.CUSTOMER_PAYMENT_TERM_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_ENTITY.CUSTOMER_PAYMENT_TERM_ID_NULLABLE, unique = true)
	private BCcDataId customerPaymentTermId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_ENTITY.CUSTOMER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_ENTITY.CUSTOMER_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_ENTITY.CUSTOMER_ID_NULLABLE)
	private BCcCustomerEO customer;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_ENTITY.PAYMENT_TERM_LEAD_TIME_TYPE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_ENTITY.PAYMENT_TERM_LEAD_TIME_TYPE_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_ENTITY.PAYMENT_TERM_LEAD_TIME_TYPE_ID_NULLABLE)
	private BCcPaymentTermLeadTimeTypeEO paymentTermLeadTimeType;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_ENTITY.PAYMENT_TERM_LEAD_TIME_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_ENTITY.PAYMENT_TERM_LEAD_TIME_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_ENTITY.PAYMENT_TERM_LEAD_TIME_ID_NULLABLE)
	private BCcPaymentTermLeadTimeEO paymentTermLeadTime;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_ENTITY.VALID_SINCE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_ENTITY.VALID_SINCE_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_ENTITY.VALID_SINCE_NULLABLE)
	private Date validSince;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_ENTITY.VALID_UNTIL_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_ENTITY.VALID_UNTIL_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_ENTITY.VALID_UNTIL_NULLABLE)
	private Date validUntil;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_ENTITY.CUSTOMER_NATIONAL_IDENT_NULLABLE)
	@Size(max = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_ENTITY.CUSTOMER_NATIONAL_IDENT_LENGTH)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_ENTITY.CUSTOMER_NATIONAL_IDENT_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_NATIONAL_IDENT_NULLABLE, length = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_NATIONAL_IDENT_LENGTH)
	private String customerNationalIdent;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_ENTITY.CUSTOMER_VAT_IDENT_NULLABLE)
	@Size(max = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_ENTITY.CUSTOMER_VAT_IDENT_LENGTH)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_ENTITY.CUSTOMER_VAT_IDENT_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_ENTITY.CUSTOMER_VAT_IDENT_NULLABLE, length = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_ENTITY.CUSTOMER_VAT_IDENT_LENGTH)
	private String customerVatIdent;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_ENTITY.STATE_NULLABLE)
	@Type(type = BCcCustomerPaymentTermStateEnumUserType.PATH)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_ENTITY.STATE_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_ENTITY.STATE_NULLABLE, length = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_ENTITY.STATE_LENGTH)
	private BCnCustomerPaymentTermState state;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_ENTITY.CREATED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_ENTITY.CREATED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_ENTITY.CREATED_BY_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_ENTITY.CREATED_BY_NULLABLE)
	private BCcUserEO createdBy;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_ENTITY.CREATED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_ENTITY.CREATED_AT_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_ENTITY.CREATED_AT_NULLABLE)
	private Date createdAt;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_ENTITY.CHANGED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_ENTITY.CHANGED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_ENTITY.CHANGED_BY_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_ENTITY.CHANGED_BY_NULLABLE)
	private BCcUserEO changedBy;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_ENTITY.CHANGED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_ENTITY.CHANGED_AT_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_ENTITY.CHANGED_AT_NULLABLE)
	private Date changedAt;

	@OneToOne(mappedBy = BCcgEntityMetadata.CUSTOMER_PAYMENT_TERM_APPROVAL_ITEM_EO.CUSTOMER_PAYMENT_TERM, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private BCcCustomerPaymentTermApprovalItemEO customerPaymentTermApprovalItem;

	/**
	 * Constructs {@link BCcCustomerPaymentTermEO}
	 */
	public BCcCustomerPaymentTermEO() {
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

	@Override
	public BCcMarketEO getMarket() {
		return getCustomer().getMarket();
	}

	@Override
	public BCcDataId getMarketId() {
		return getMarket().getMarketId();
	}

	/**
	 * @return the customer
	 */
	public BCcCustomerEO getCustomer() {
		return customer;
	}

	/**
	 * @param aCustomer the customer
	 */
	public void setCustomer(BCcCustomerEO aCustomer) {
		customer = aCustomer;
	}

	/**
	 * @return the paymentTermLeadTimeType
	 */
	public BCcPaymentTermLeadTimeTypeEO getPaymentTermLeadTimeType() {
		return paymentTermLeadTimeType;
	}

	/**
	 * @param aPaymentTermLeadTimeType the paymentTermLeadTimeType
	 */
	public void setPaymentTermLeadTimeType(BCcPaymentTermLeadTimeTypeEO aPaymentTermLeadTimeType) {
		paymentTermLeadTimeType = aPaymentTermLeadTimeType;
	}

	/**
	 * @return the paymentTermLeadTime
	 */
	public BCcPaymentTermLeadTimeEO getPaymentTermLeadTime() {
		return paymentTermLeadTime;
	}

	/**
	 * @param aPaymentTermLeadTime the paymentTermLeadTime
	 */
	public void setPaymentTermLeadTime(BCcPaymentTermLeadTimeEO aPaymentTermLeadTime) {
		paymentTermLeadTime = aPaymentTermLeadTime;
	}

	/**
	 * @return the validSince
	 */
	public Date getValidSince() {
		return validSince;
	}

	/**
	 * @param aValidSince the validSince
	 */
	public void setValidSince(Date aValidSince) {
		validSince = aValidSince;
	}

	/**
	 * @return the validUntil
	 */
	public Date getValidUntil() {
		return validUntil;
	}

	/**
	 * @param aValidUntil the validUntil
	 */
	public void setValidUntil(Date aValidUntil) {
		validUntil = aValidUntil;
	}

	/**
	 * @return the customerNationalIdent
	 */
	public String getCustomerNationalIdent() {
		return customerNationalIdent;
	}

	/**
	 * @param aCustomerNationalIdent the customerNationalIdent
	 */
	public void setCustomerNationalIdent(String aCustomerNationalIdent) {
		customerNationalIdent = aCustomerNationalIdent;
	}

	/**
	 * @return customer vat ident
	 */
	public String getCustomerVatIdent() {
		return customerVatIdent;
	}

	/**
	 * @param aCustomerVatIdent customer vat ident
	 */
	public void setCustomerVatIdent(String aCustomerVatIdent) {
		customerVatIdent = aCustomerVatIdent;
	}

	/**
	 * @return the state
	 */
	public BCnCustomerPaymentTermState getState() {
		return state;
	}

	/**
	 * @param aState the state
	 */
	public void setState(BCnCustomerPaymentTermState aState) {
		state = aState;
	}

	/**
	 * @return the createdBy
	 */
	public BCcUserEO getCreatedBy() {
		return createdBy;
	}

	/**
	 * @param aCreatedBy the createdBy
	 */
	public void setCreatedBy(BCcUserEO aCreatedBy) {
		createdBy = aCreatedBy;
	}

	/**
	 * @return the createdAt
	 */
	public Date getCreatedAt() {
		return createdAt;
	}

	/**
	 * @param aCreatedAt the createdAt
	 */
	public void setCreatedAt(Date aCreatedAt) {
		createdAt = aCreatedAt;
	}

	/**
	 * @return the changedBy
	 */
	public BCcUserEO getChangedBy() {
		return changedBy;
	}

	/**
	 * @param aChangedBy the changedBy
	 */
	public void setChangedBy(BCcUserEO aChangedBy) {
		changedBy = aChangedBy;
	}

	/**
	 * @return the changedAt
	 */
	public Date getChangedAt() {
		return changedAt;
	}

	/**
	 * @param aChangedAt the changedAt
	 */
	public void setChangedAt(Date aChangedAt) {
		changedAt = aChangedAt;
	}

	/**
	 * @return customer payment term approval item
	 */
	public BCcCustomerPaymentTermApprovalItemEO getCustomerPaymentTermApprovalItem() {
		return customerPaymentTermApprovalItem;
	}

	/**
	 * @param aCustomerPaymentTermApprovalItem customer payment term approval item
	 */
	public void setCustomerPaymentTermApprovalItem(BCcCustomerPaymentTermApprovalItemEO aCustomerPaymentTermApprovalItem) {
		customerPaymentTermApprovalItem = aCustomerPaymentTermApprovalItem;
	}
}
