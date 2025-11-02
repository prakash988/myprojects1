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
import javax.persistence.OrderBy;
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
 * Title: {@link BCcPaymentTermApprovalTypeVersionEO}
 * </p>
 * <p>
 * Description: Payment term approval type version EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 06.04.2023 13:03
 */
@Entity
@Table(name = BCcgMetadata.DSY_PAYMENT_TERM_APPROVAL_TYPE_VERSION_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DSY_PAYMENT_TERM_APPROVAL_TYPE_VERSION_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DSY_PAYMENT_TERM_APPROVAL_TYPE_VERSION_ENTITY.SEQUENCE_NAME)
})
public class BCcPaymentTermApprovalTypeVersionEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DSY_PAYMENT_TERM_APPROVAL_TYPE_VERSION_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_PAYMENT_TERM_APPROVAL_TYPE_VERSION_ENTITY.PAYMENT_TERM_APPROVAL_TYPE_VERSION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DSY_PAYMENT_TERM_APPROVAL_TYPE_VERSION_ENTITY.PAYMENT_TERM_APPROVAL_TYPE_VERSION_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_PAYMENT_TERM_APPROVAL_TYPE_VERSION_ENTITY.PAYMENT_TERM_APPROVAL_TYPE_VERSION_ID_NULLABLE, unique = true)
	private BCcDataId paymentTermApprovalTypeVersionId;

	@Nullable(BCcgMetadata.DSY_PAYMENT_TERM_APPROVAL_TYPE_VERSION_ENTITY.PAYMENT_TERM_APPROVAL_TYPE_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSY_PAYMENT_TERM_APPROVAL_TYPE_VERSION_ENTITY.PAYMENT_TERM_APPROVAL_TYPE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSY_PAYMENT_TERM_APPROVAL_TYPE_VERSION_ENTITY.PAYMENT_TERM_APPROVAL_TYPE_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_PAYMENT_TERM_APPROVAL_TYPE_VERSION_ENTITY.PAYMENT_TERM_APPROVAL_TYPE_ID_NULLABLE)
	private BCcPaymentTermApprovalTypeEO paymentTermApprovalType;

	@Nullable(BCcgMetadata.DSY_PAYMENT_TERM_APPROVAL_TYPE_VERSION_ENTITY.CREATED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSY_PAYMENT_TERM_APPROVAL_TYPE_VERSION_ENTITY.CREATED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSY_PAYMENT_TERM_APPROVAL_TYPE_VERSION_ENTITY.CREATED_BY_FIELD_NAME, nullable = BCcgMetadata.DSY_PAYMENT_TERM_APPROVAL_TYPE_VERSION_ENTITY.CREATED_BY_NULLABLE)
	private BCcUserEO createdBy;

	@Nullable(BCcgMetadata.DSY_PAYMENT_TERM_APPROVAL_TYPE_VERSION_ENTITY.CREATED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DSY_PAYMENT_TERM_APPROVAL_TYPE_VERSION_ENTITY.CREATED_AT_FIELD_NAME, nullable = BCcgMetadata.DSY_PAYMENT_TERM_APPROVAL_TYPE_VERSION_ENTITY.CREATED_AT_NULLABLE)
	private Date createdAt;

	@Nullable(BCcgMetadata.DSY_PAYMENT_TERM_APPROVAL_TYPE_VERSION_ENTITY.CHANGED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSY_PAYMENT_TERM_APPROVAL_TYPE_VERSION_ENTITY.CHANGED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSY_PAYMENT_TERM_APPROVAL_TYPE_VERSION_ENTITY.CHANGED_BY_FIELD_NAME, nullable = BCcgMetadata.DSY_PAYMENT_TERM_APPROVAL_TYPE_VERSION_ENTITY.CHANGED_BY_NULLABLE)
	private BCcUserEO changedBy;

	/* HPTASK simon.kohout 06.04.2023 13:07 typo */
	@Nullable(BCcgMetadata.DSY_PAYMENT_TERM_APPROVAL_TYPE_VERSION_ENTITY.CHNAGED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DSY_PAYMENT_TERM_APPROVAL_TYPE_VERSION_ENTITY.CHNAGED_AT_FIELD_NAME, nullable = BCcgMetadata.DSY_PAYMENT_TERM_APPROVAL_TYPE_VERSION_ENTITY.CHNAGED_AT_NULLABLE)
	private Date changedAt;

	@OneToMany(mappedBy = BCcgEntityMetadata.PAYMENT_TERM_APPROVAL_TYPE_AUTHORIZATION_EO.PAYMENT_TERM_APPROVAL_TYPE_VERSION, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	@OrderBy(BCcgEntityMetadata.PAYMENT_TERM_APPROVAL_TYPE_AUTHORIZATION_EO.SORT_ORDER)
	private final Collection<BCcPaymentTermApprovalTypeAuthorizationEO> paymentTermApprovalTypeAuthorizationCollection = new ArrayList<>();

	/**
	 * {@link BCcPaymentTermApprovalTypeVersionEO}
	 */
	public BCcPaymentTermApprovalTypeVersionEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getPaymentTermApprovalTypeVersionId();
	}

	/**
	 * Gets payment term approval type version id.
	 *
	 * @return the payment term approval type version id
	 */
	public BCcDataId getPaymentTermApprovalTypeVersionId() {
		return paymentTermApprovalTypeVersionId;
	}

	/**
	 * Gets payment term approval type.
	 *
	 * @return the payment term approval type
	 */
	public BCcPaymentTermApprovalTypeEO getPaymentTermApprovalType() {
		return paymentTermApprovalType;
	}

	/**
	 * Sets payment term approval type.
	 *
	 * @param aPaymentTermApprovalType the payment term approval type
	 */
	public void setPaymentTermApprovalType(BCcPaymentTermApprovalTypeEO aPaymentTermApprovalType) {
		paymentTermApprovalType = aPaymentTermApprovalType;
	}

	/**
	 * @return created by
	 */
	public BCcUserEO getCreatedBy() {
		return createdBy;
	}

	/**
	 * @param aCreatedBy created by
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
	 * Gets payment term approval type authorization collection.
	 *
	 * @return the payment term approval type authorization collection
	 */
	public Collection<BCcPaymentTermApprovalTypeAuthorizationEO> getPaymentTermApprovalTypeAuthorizationCollection() {
		return paymentTermApprovalTypeAuthorizationCollection;
	}
}
