package com.bcpraha.prj.psafs.dal.eo.system;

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
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcPaymentTermApprovalTypeEO}
 * </p>
 * <p>
 * Description: Payment term approval type EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 06.04.2023 12:59
 */
@Entity
@Table(name = BCcgMetadata.DSY_PAYMENT_TERM_APPROVAL_TYPE_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DSY_PAYMENT_TERM_APPROVAL_TYPE_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DSY_PAYMENT_TERM_APPROVAL_TYPE_ENTITY.SEQUENCE_NAME)
})
public class BCcPaymentTermApprovalTypeEO extends BCcCommonPersistentEO implements BCiMarketDependentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DSY_PAYMENT_TERM_APPROVAL_TYPE_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_PAYMENT_TERM_APPROVAL_TYPE_ENTITY.PAYMENT_TERM_APPROVAL_TYPE_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DSY_PAYMENT_TERM_APPROVAL_TYPE_ENTITY.PAYMENT_TERM_APPROVAL_TYPE_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_PAYMENT_TERM_APPROVAL_TYPE_ENTITY.PAYMENT_TERM_APPROVAL_TYPE_ID_NULLABLE, unique = true)
	private BCcDataId paymentTermApprovalTypeId;

	@Nullable(BCcgMetadata.DSY_PAYMENT_TERM_APPROVAL_TYPE_ENTITY.MARKET_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSY_PAYMENT_TERM_APPROVAL_TYPE_ENTITY.MARKET_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSY_PAYMENT_TERM_APPROVAL_TYPE_ENTITY.MARKET_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_PAYMENT_TERM_APPROVAL_TYPE_ENTITY.MARKET_ID_NULLABLE)
	private BCcMarketEO market;

	@Nullable(BCcgMetadata.DSY_PAYMENT_TERM_APPROVAL_TYPE_ENTITY.CREATED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSY_PAYMENT_TERM_APPROVAL_TYPE_ENTITY.CREATED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSY_PAYMENT_TERM_APPROVAL_TYPE_ENTITY.CREATED_BY_FIELD_NAME, nullable = BCcgMetadata.DSY_PAYMENT_TERM_APPROVAL_TYPE_ENTITY.CREATED_BY_NULLABLE)
	private BCcUserEO createdBy;

	@Nullable(BCcgMetadata.DSY_PAYMENT_TERM_APPROVAL_TYPE_ENTITY.CREATED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DSY_PAYMENT_TERM_APPROVAL_TYPE_ENTITY.CREATED_AT_FIELD_NAME, nullable = BCcgMetadata.DSY_PAYMENT_TERM_APPROVAL_TYPE_ENTITY.CREATED_AT_NULLABLE)
	private Date createdAt;

	@Nullable(BCcgMetadata.DSY_PAYMENT_TERM_APPROVAL_TYPE_ENTITY.CHANGED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSY_PAYMENT_TERM_APPROVAL_TYPE_ENTITY.CHANGED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSY_PAYMENT_TERM_APPROVAL_TYPE_ENTITY.CHANGED_BY_FIELD_NAME, nullable = BCcgMetadata.DSY_PAYMENT_TERM_APPROVAL_TYPE_ENTITY.CHANGED_BY_NULLABLE)
	private BCcUserEO changedBy;

	@Nullable(BCcgMetadata.DSY_PAYMENT_TERM_APPROVAL_TYPE_ENTITY.CHANGED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DSY_PAYMENT_TERM_APPROVAL_TYPE_ENTITY.CHANGED_AT_FIELD_NAME, nullable = BCcgMetadata.DSY_PAYMENT_TERM_APPROVAL_TYPE_ENTITY.CHANGED_AT_NULLABLE)
	private Date changedAt;

	@Nullable(BCcgMetadata.DSY_PAYMENT_TERM_APPROVAL_TYPE_ENTITY.CURRENT_PAYMENT_TERM_APPROVAL_TYPE_VERSION_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSY_PAYMENT_TERM_APPROVAL_TYPE_ENTITY.CURRENT_PAYMENT_TERM_APPROVAL_TYPE_VERSION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSY_PAYMENT_TERM_APPROVAL_TYPE_ENTITY.CURRENT_PAYMENT_TERM_APPROVAL_TYPE_VERSION_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_PAYMENT_TERM_APPROVAL_TYPE_ENTITY.CURRENT_PAYMENT_TERM_APPROVAL_TYPE_VERSION_ID_NULLABLE)
	private BCcPaymentTermApprovalTypeVersionEO currentPaymentTermApprovalTypeVersion;

	@OneToMany(mappedBy = BCcgEntityMetadata.PAYMENT_TERM_APPROVAL_TYPE_VERSION_EO.PAYMENT_TERM_APPROVAL_TYPE, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcPaymentTermApprovalTypeVersionEO> paymentTermApprovalTypeVersionCollection = new ArrayList<>();

	/**
	 * {@link BCcPaymentTermApprovalTypeEO}
	 */
	public BCcPaymentTermApprovalTypeEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getPaymentTermApprovalTypeId();
	}

	/**
	 * Gets payment term approval type id.
	 *
	 * @return the payment term approval type id
	 */
	public BCcDataId getPaymentTermApprovalTypeId() {
		return paymentTermApprovalTypeId;
	}

	@Override
	public BCcMarketEO getMarket() {
		return market;
	}

	/**
	 * Sets market.
	 *
	 * @param aMarket the market
	 */
	public void setMarket(BCcMarketEO aMarket) {
		market = aMarket;
	}

	/**
	 * Gets created by.
	 *
	 * @return the created by
	 */
	public BCcUserEO getCreatedBy() {
		return createdBy;
	}

	/**
	 * Sets created by.
	 *
	 * @param aCreatedBy the created by
	 */
	public void setCreatedBy(BCcUserEO aCreatedBy) {
		createdBy = aCreatedBy;
	}

	/**
	 * Gets created at.
	 *
	 * @return the created at
	 */
	public Date getCreatedAt() {
		return createdAt;
	}

	/**
	 * Sets created at.
	 *
	 * @param aCreatedAt the created at
	 */
	public void setCreatedAt(Date aCreatedAt) {
		createdAt = aCreatedAt;
	}

	/**
	 * Gets changed by.
	 *
	 * @return the changed by
	 */
	public BCcUserEO getChangedBy() {
		return changedBy;
	}

	/**
	 * Sets changed by.
	 *
	 * @param aChangedBy the changed by
	 */
	public void setChangedBy(BCcUserEO aChangedBy) {
		changedBy = aChangedBy;
	}

	/**
	 * Gets changed at.
	 *
	 * @return the changed at
	 */
	public Date getChangedAt() {
		return changedAt;
	}

	/**
	 * Sets changed at.
	 *
	 * @param aChangedAt the changed at
	 */
	public void setChangedAt(Date aChangedAt) {
		changedAt = aChangedAt;
	}

	/**
	 * Gets current payment term approval type version.
	 *
	 * @return the current payment term approval type version
	 */
	public BCcPaymentTermApprovalTypeVersionEO getCurrentPaymentTermApprovalTypeVersion() {
		return currentPaymentTermApprovalTypeVersion;
	}

	/**
	 * Sets current payment term approval type version.
	 *
	 * @param aCurrentPaymentTermApprovalTypeVersion the current payment term approval type version
	 */
	public void setCurrentPaymentTermApprovalTypeVersion(BCcPaymentTermApprovalTypeVersionEO aCurrentPaymentTermApprovalTypeVersion) {
		currentPaymentTermApprovalTypeVersion = aCurrentPaymentTermApprovalTypeVersion;
	}

	/**
	 * Gets payment term approval type version collection.
	 *
	 * @return the payment term approval type version collection
	 */
	public Collection<BCcPaymentTermApprovalTypeVersionEO> getPaymentTermApprovalTypeVersionCollection() {
		return paymentTermApprovalTypeVersionCollection;
	}
}
