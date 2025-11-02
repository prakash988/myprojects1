package com.bcpraha.prj.psafs.dal.eo.finance;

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
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalTypeState;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.finance.BCcFinancialApprovalTypeStateEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalTypeVersionEO}
 * </p>
 * <p>
 * Description: Financial Approval Type Version EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 20.06.2022 14:11
 */
@Entity
@Table(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_VERSION_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_VERSION_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_VERSION_ENTITY.SEQUENCE_NAME)
})
public class BCcFinancialApprovalTypeVersionEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_VERSION_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_VERSION_ENTITY.FINANCIAL_APPROVAL_TYPE_VERSION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_VERSION_ENTITY.FINANCIAL_APPROVAL_TYPE_VERSION_ID_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_VERSION_ENTITY.FINANCIAL_APPROVAL_TYPE_VERSION_ID_NULLABLE, unique = true)
	private BCcDataId financialApprovalTypeVersionId;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_VERSION_ENTITY.FINANCIAL_APPROVAL_TYPE_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_VERSION_ENTITY.FINANCIAL_APPROVAL_TYPE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_VERSION_ENTITY.FINANCIAL_APPROVAL_TYPE_ID_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_VERSION_ENTITY.FINANCIAL_APPROVAL_TYPE_ID_NULLABLE)
	private BCcFinancialApprovalTypeEO financialApprovalType;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_VERSION_ENTITY.ORIGINAL_FINANCIAL_APPROVAL_TYPE_VERSION_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_VERSION_ENTITY.ORIGINAL_FINANCIAL_APPROVAL_TYPE_VERSION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_VERSION_ENTITY.ORIGINAL_FINANCIAL_APPROVAL_TYPE_VERSION_ID_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_VERSION_ENTITY.ORIGINAL_FINANCIAL_APPROVAL_TYPE_VERSION_ID_NULLABLE)
	private BCcFinancialApprovalTypeVersionEO originalFinancialApprovalTypeVersion;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_VERSION_ENTITY.FINANCIAL_APPROVAL_TYPE_STATE_NULLABLE)
	@Type(type = BCcFinancialApprovalTypeStateEnumUserType.PATH)
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_VERSION_ENTITY.FINANCIAL_APPROVAL_TYPE_STATE_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_VERSION_ENTITY.FINANCIAL_APPROVAL_TYPE_STATE_NULLABLE)
	private BCnFinancialApprovalTypeState financialApprovalTypeState;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_VERSION_ENTITY.CREATED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_VERSION_ENTITY.CREATED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_VERSION_ENTITY.CREATED_BY_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_VERSION_ENTITY.CREATED_BY_NULLABLE)
	private BCcUserEO createdBy;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_VERSION_ENTITY.CREATED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_VERSION_ENTITY.CREATED_AT_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_VERSION_ENTITY.CREATED_AT_NULLABLE)
	private Date createdAt;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_VERSION_ENTITY.CHANGED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_VERSION_ENTITY.CHANGED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_VERSION_ENTITY.CHANGED_BY_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_VERSION_ENTITY.CHANGED_BY_NULLABLE)
	private BCcUserEO changedBy;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_VERSION_ENTITY.CHANGED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_VERSION_ENTITY.CHANGED_AT_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_VERSION_ENTITY.CHANGED_AT_NULLABLE)
	private Date changedAt;

	@OneToMany(mappedBy = BCcgEntityMetadata.FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_EO.FINANCIAL_APPROVAL_TYPE_VERSION, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	@OrderBy(BCcgEntityMetadata.FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_EO.SORT_ORDER)
	private final Collection<BCcFinancialApprovalTypeAuthorizationEO> financialApprovalTypeAuthorizationCollection = new ArrayList<>();

	/**
	 * Constructs {@link BCcFinancialApprovalTypeVersionEO}
	 */
	public BCcFinancialApprovalTypeVersionEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getFinancialApprovalTypeVersionId();
	}

	/**
	 * @return the financialApprovalTypeVersionId
	 */
	public BCcDataId getFinancialApprovalTypeVersionId() {
		return financialApprovalTypeVersionId;
	}

	/**
	 * @return the financialApprovalType
	 */
	public BCcFinancialApprovalTypeEO getFinancialApprovalType() {
		return financialApprovalType;
	}

	/**
	 * @param aFinancialApprovalType the financialApprovalType
	 */
	public void setFinancialApprovalType(BCcFinancialApprovalTypeEO aFinancialApprovalType) {
		financialApprovalType = aFinancialApprovalType;
	}

	/**
	 * Gets original financial approval type version.
	 *
	 * @return the original financial approval type version
	 */
	public BCcFinancialApprovalTypeVersionEO getOriginalFinancialApprovalTypeVersion() {
		return originalFinancialApprovalTypeVersion;
	}

	/**
	 * Sets original financial approval type version.
	 *
	 * @param aOriginalFinancialApprovalTypeVersion the a original financial approval type version
	 */
	public void setOriginalFinancialApprovalTypeVersion(BCcFinancialApprovalTypeVersionEO aOriginalFinancialApprovalTypeVersion) {
		originalFinancialApprovalTypeVersion = aOriginalFinancialApprovalTypeVersion;
	}

	/**
	 * @return the financialApprovalTypeState
	 */
	public BCnFinancialApprovalTypeState getFinancialApprovalTypeState() {
		return financialApprovalTypeState;
	}

	/**
	 * @param aFinancialApprovalTypeState the financialApprovalTypeState
	 */
	public void setFinancialApprovalTypeState(BCnFinancialApprovalTypeState aFinancialApprovalTypeState) {
		financialApprovalTypeState = aFinancialApprovalTypeState;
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
	 * @return financial approval type authorization collection
	 */
	public Collection<BCcFinancialApprovalTypeAuthorizationEO> getFinancialApprovalTypeAuthorizationCollection() {
		return financialApprovalTypeAuthorizationCollection;
	}
}
