package com.bcpraha.prj.psafs.dal.eo.finance;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalRequestForGridEO}
 * </p>
 * <p>
 * Description: financial approval request for grid
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 23.05.2022 11:54
 */
@Entity
@Table(name = BCcgMetadata.V_FINANCIAL_APPROVAL_REQUEST_FOR_GRID_ENTITY.ENTITY_NAME)
public class BCcFinancialApprovalRequestForGridEO extends BCcCommonEO {

	@Id
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DFA_FINANCIAL_APPROVAL_REQUEST_ENTITY.FINANCIAL_APPROVAL_REQUEST_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_FINANCIAL_APPROVAL_REQUEST_FOR_GRID_ENTITY.FINANCIAL_APPROVAL_REQUEST_ID_FIELD_NAME, unique = true)
	private BCcDataId financialApprovalRequestId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.FINANCIAL_APPROVAL_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_FINANCIAL_APPROVAL_REQUEST_FOR_GRID_ENTITY.FINANCIAL_APPROVAL_ID_FIELD_NAME, nullable = false, insertable = false, updatable = false)
	private BCcDataId financialApprovalId;

	@Column(name = BCcgMetadata.V_FINANCIAL_APPROVAL_REQUEST_FOR_GRID_ENTITY.REQUEST_TYPE_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String requestTypeName;

	@Column(name = BCcgMetadata.V_FINANCIAL_APPROVAL_REQUEST_FOR_GRID_ENTITY.SUBJECT_FIELD_NAME, insertable = false, updatable = false)
	private String subject;

	@Column(name = BCcgMetadata.V_FINANCIAL_APPROVAL_REQUEST_FOR_GRID_ENTITY.FINANCIAL_APPROVAL_AUTHORIZATION_GROUPS_FIELD_NAME, insertable = false, updatable = false)
	private String financialApprovalAuthorizationGroups;

	@Column(name = BCcgMetadata.V_FINANCIAL_APPROVAL_REQUEST_FOR_GRID_ENTITY.CREATED_BY_USER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String createdByUserName;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_FINANCIAL_APPROVAL_REQUEST_FOR_GRID_ENTITY.CREATED_AT_FIELD_NAME, insertable = false, updatable = false)
	private Date createdAt;

	@Column(name = BCcgMetadata.V_FINANCIAL_APPROVAL_REQUEST_FOR_GRID_ENTITY.CHANGED_BY_USER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String changedByUserName;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_FINANCIAL_APPROVAL_REQUEST_FOR_GRID_ENTITY.CHANGED_AT_FIELD_NAME, insertable = false, updatable = false)
	private Date changedAt;

	/**
	 * Constructs {@link BCcFinancialApprovalRequestForGridEO}
	 */
	public BCcFinancialApprovalRequestForGridEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getFinancialApprovalRequestId();
	}

	/**
	 * @return identifier of the financial approval request
	 */
	public BCcDataId getFinancialApprovalRequestId() {
		return financialApprovalRequestId;
	}

	/**
	 * @return identifier of the financial approval
	 */
	public BCcDataId getFinancialApprovalId() {
		return financialApprovalId;
	}

	/**
	 * @return request type name
	 */
	public String getRequestTypeName() {
		return requestTypeName;
	}

	/**
	 * @return subject
	 */
	public String getSubject() {
		return subject;
	}

	/**
	 * @return the financialApprovalAuthorizationGroups
	 */
	public String getFinancialApprovalAuthorizationGroups() {
		return financialApprovalAuthorizationGroups;
	}

	/**
	 * @return created by user name
	 */
	public String getCreatedByUserName() {
		return createdByUserName;
	}

	/**
	 * @return created at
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
