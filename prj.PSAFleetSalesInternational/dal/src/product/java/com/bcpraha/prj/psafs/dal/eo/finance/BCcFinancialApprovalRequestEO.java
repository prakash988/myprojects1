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
import javax.persistence.Table;
import javax.validation.constraints.Size;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalRequestEO}
 * </p>
 * <p>
 * Description: financial approval request
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 23.05.2022 14:31
 */
@Entity
@Table(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_REQUEST_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_REQUEST_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DFA_FINANCIAL_APPROVAL_REQUEST_ENTITY.SEQUENCE_NAME)
})
public class BCcFinancialApprovalRequestEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DFA_FINANCIAL_APPROVAL_REQUEST_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DFA_FINANCIAL_APPROVAL_REQUEST_ENTITY.FINANCIAL_APPROVAL_REQUEST_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_REQUEST_ENTITY.FINANCIAL_APPROVAL_REQUEST_ID_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_REQUEST_ENTITY.FINANCIAL_APPROVAL_REQUEST_ID_NULLABLE, unique = true)
	private BCcDataId financialApprovalRequestId;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_REQUEST_ENTITY.FINANCIAL_APPROVAL_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DFA_FINANCIAL_APPROVAL_REQUEST_ENTITY.FINANCIAL_APPROVAL_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_REQUEST_ENTITY.FINANCIAL_APPROVAL_ID_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_REQUEST_ENTITY.FINANCIAL_APPROVAL_ID_NULLABLE)
	private BCcFinancialApprovalEO financialApproval;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_REQUEST_ENTITY.FINANCIAL_APPROVAL_REQUEST_TYPE_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DFA_FINANCIAL_APPROVAL_REQUEST_ENTITY.FINANCIAL_APPROVAL_REQUEST_TYPE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_REQUEST_ENTITY.FINANCIAL_APPROVAL_REQUEST_TYPE_ID_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_REQUEST_ENTITY.FINANCIAL_APPROVAL_REQUEST_TYPE_ID_NULLABLE)
	private BCcFinancialApprovalRequestTypeEO financialApprovalRequestType;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_REQUEST_ENTITY.SUBJECT_NULLABLE)
	@Size(max = BCcgMetadata.DFA_FINANCIAL_APPROVAL_REQUEST_ENTITY.SUBJECT_LENGTH)
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_REQUEST_ENTITY.SUBJECT_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_REQUEST_ENTITY.SUBJECT_NULLABLE, length = BCcgMetadata.DFA_FINANCIAL_APPROVAL_REQUEST_ENTITY.SUBJECT_LENGTH)
	private String subject;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_REQUEST_ENTITY.CREATED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DFA_FINANCIAL_APPROVAL_REQUEST_ENTITY.CREATED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_REQUEST_ENTITY.CREATED_BY_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_REQUEST_ENTITY.CREATED_BY_NULLABLE)
	private BCcUserEO createdBy;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_REQUEST_ENTITY.CREATED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_REQUEST_ENTITY.CREATED_AT_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_REQUEST_ENTITY.CREATED_AT_NULLABLE)
	private Date createdAt;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_REQUEST_ENTITY.CHANGED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DFA_FINANCIAL_APPROVAL_REQUEST_ENTITY.CHANGED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_REQUEST_ENTITY.CHANGED_BY_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_REQUEST_ENTITY.CHANGED_BY_NULLABLE)
	private BCcUserEO changedBy;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_REQUEST_ENTITY.CHANGED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_REQUEST_ENTITY.CHANGED_AT_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_REQUEST_ENTITY.CHANGED_AT_NULLABLE)
	private Date changedAt;

	@OneToMany(mappedBy = BCcgEntityMetadata.FINANCIAL_APPROVAL_REQUEST_AUTHORIZATION_GROUP_EO.FINANCIAL_APPROVAL_REQUEST, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcFinancialApprovalRequestAuthorizationGroupEO> financialApprovalRequestAuthorizationGroupCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.FINANCIAL_APPROVAL_REQUEST_MESSAGE_EO.FINANCIAL_APPROVAL_REQUEST, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcFinancialApprovalRequestMessageEO> financialApprovalRequestMessageCollection = new ArrayList<>();

	/**
	 * Constructs {@link BCcFinancialApprovalRequestEO}
	 */
	public BCcFinancialApprovalRequestEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getFinancialApprovalRequestId();
	}

	/**
	 * @return financial approval request id
	 */
	public BCcDataId getFinancialApprovalRequestId() {
		return financialApprovalRequestId;
	}

	/**
	 * @return financial approval
	 */
	public BCcFinancialApprovalEO getFinancialApproval() {
		return financialApproval;
	}

	/**
	 * @param aFinancialApproval financial approval
	 */
	public void setFinancialApproval(BCcFinancialApprovalEO aFinancialApproval) {
		financialApproval = aFinancialApproval;
	}

	/**
	 * @return financial approval request type
	 */
	public BCcFinancialApprovalRequestTypeEO getFinancialApprovalRequestType() {
		return financialApprovalRequestType;
	}

	/**
	 * @param aFinancialApprovalRequestType financial approval request type
	 */
	public void setFinancialApprovalRequestType(BCcFinancialApprovalRequestTypeEO aFinancialApprovalRequestType) {
		financialApprovalRequestType = aFinancialApprovalRequestType;
	}

	/**
	 * @return subject
	 */
	public String getSubject() {
		return subject;
	}

	/**
	 * @param aSubject subject
	 */
	public void setSubject(String aSubject) {
		subject = aSubject;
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
	 * @return created at
	 */
	public Date getCreatedAt() {
		return createdAt;
	}

	/**
	 * @param aCreatedAt created at
	 */
	public void setCreatedAt(Date aCreatedAt) {
		createdAt = aCreatedAt;
	}

	/**
	 * @return changed by
	 */
	public BCcUserEO getChangedBy() {
		return changedBy;
	}

	/**
	 * @param aChangedBy changed by
	 */
	public void setChangedBy(BCcUserEO aChangedBy) {
		changedBy = aChangedBy;
	}

	/**
	 * @return changed at
	 */
	public Date getChangedAt() {
		return changedAt;
	}

	/**
	 * @param aChangedAt changed at
	 */
	public void setChangedAt(Date aChangedAt) {
		changedAt = aChangedAt;
	}

	/**
	 * @return financialApprovalRequestAuthorizationGroupCollection
	 */
	public Collection<BCcFinancialApprovalRequestAuthorizationGroupEO> getFinancialApprovalRequestAuthorizationGroupCollection() {
		return financialApprovalRequestAuthorizationGroupCollection;
	}

	/**
	 * @return financialApprovalRequestMessageCollection
	 */
	public Collection<BCcFinancialApprovalRequestMessageEO> getFinancialApprovalRequestMessageCollection() {
		return financialApprovalRequestMessageCollection;
	}
}
