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
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalAuthorizationLevel;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalAuthorizationState;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalAuthorizationType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.finance.BCcFinancialApprovalAuthorizationLevelEnumUserType;
import com.bcpraha.prj.psafs.dal.common.finance.BCcFinancialApprovalAuthorizationStateEnumUserType;
import com.bcpraha.prj.psafs.dal.common.finance.BCcFinancialApprovalAuthorizationTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalAuthorizationForGridEO}
 * </p>
 * <p>
 * Description: Financial Approval Authorization For Grid EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 10.06.2022 7:36
 */
@Entity
@Table(name = BCcgMetadata.V_FINANCIAL_APPROVAL_AUTHORIZATION_FOR_GRID_ENTITY.ENTITY_NAME)
public class BCcFinancialApprovalAuthorizationForGridEO extends BCcCommonEO {

	@Id
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_ENTITY.FINANCIAL_APPROVAL_AUTHORIZATION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_FINANCIAL_APPROVAL_AUTHORIZATION_FOR_GRID_ENTITY.FINANCIAL_APPROVAL_AUTHORIZATION_ID_FIELD_NAME, unique = true)
	private BCcDataId financialApprovalAuthorizationId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.FINANCIAL_APPROVAL_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_FINANCIAL_APPROVAL_AUTHORIZATION_FOR_GRID_ENTITY.FINANCIAL_APPROVAL_ID_FIELD_NAME, nullable = false, insertable = false, updatable = false)
	private BCcDataId financialApprovalId;

	@Column(name = BCcgMetadata.V_FINANCIAL_APPROVAL_AUTHORIZATION_FOR_GRID_ENTITY.FINANCIAL_APPROVAL_AUTHORIZATION_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String financialApprovalAuthorizationCode;

	@Column(name = BCcgMetadata.V_FINANCIAL_APPROVAL_AUTHORIZATION_FOR_GRID_ENTITY.RANKING_FIELD_NAME, insertable = false, updatable = false)
	private Integer ranking;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LFA_FINANCIAL_APPROVAL_AUTHORIZATION_GROUP_ENTITY.FINANCIAL_APPROVAL_AUTHORIZATION_GROUP_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_FINANCIAL_APPROVAL_AUTHORIZATION_FOR_GRID_ENTITY.FINANCIAL_APPROVAL_AUTHORIZATION_GROUP_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId financialApprovalAuthorizationGroupId;

	@Column(name = BCcgMetadata.V_FINANCIAL_APPROVAL_AUTHORIZATION_FOR_GRID_ENTITY.AUTHORIZATION_GROUP_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String authorizationGroupName;

	@Type(type = BCcFinancialApprovalAuthorizationLevelEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_FINANCIAL_APPROVAL_AUTHORIZATION_FOR_GRID_ENTITY.AUTHORIZATION_LEVEL_FIELD_NAME, insertable = false, updatable = false)
	private BCnFinancialApprovalAuthorizationLevel authorizationLevel;

	@Type(type = BCcFinancialApprovalAuthorizationTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_FINANCIAL_APPROVAL_AUTHORIZATION_FOR_GRID_ENTITY.AUTHORIZATION_TYPE_FIELD_NAME, insertable = false, updatable = false)
	private BCnFinancialApprovalAuthorizationType authorizationType;

	@Type(type = BCcFinancialApprovalAuthorizationStateEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_FINANCIAL_APPROVAL_AUTHORIZATION_FOR_GRID_ENTITY.AUTHORIZATION_STATE_FIELD_NAME, insertable = false, updatable = false)
	private BCnFinancialApprovalAuthorizationState authorizationState;

	@Column(name = BCcgMetadata.V_FINANCIAL_APPROVAL_AUTHORIZATION_FOR_GRID_ENTITY.CHANGED_BY_USER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String changedByUserName;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_FINANCIAL_APPROVAL_AUTHORIZATION_FOR_GRID_ENTITY.CHANGED_AT_FIELD_NAME, insertable = false, updatable = false)
	private Date changedAt;

	@Column(name = BCcgMetadata.V_FINANCIAL_APPROVAL_AUTHORIZATION_FOR_GRID_ENTITY.COMMENT_FIELD_NAME, insertable = false, updatable = false)
	private String comment;

	@Column(name = BCcgMetadata.V_FINANCIAL_APPROVAL_AUTHORIZATION_FOR_GRID_ENTITY.SORT_ORDER_FIELD_NAME, insertable = false, updatable = false)
	private Integer sortOrder;

	@Override
	protected Object getBusinessKey() {
		return getFinancialApprovalAuthorizationId();
	}

	/**
	 * Gets financial approval authorization id.
	 *
	 * @return the financial approval authorization id
	 */
	public BCcDataId getFinancialApprovalAuthorizationId() {
		return financialApprovalAuthorizationId;
	}

	/**
	 * Gets financial approval id.
	 *
	 * @return the financial approval id
	 */
	public BCcDataId getFinancialApprovalId() {
		return financialApprovalId;
	}

	/**
	 * @return the financialApprovalAuthorizationCode
	 */
	public String getFinancialApprovalAuthorizationCode() {
		return financialApprovalAuthorizationCode;
	}

	/**
	 * Gets ranking.
	 *
	 * @return the ranking
	 */
	public Integer getRanking() {
		return ranking;
	}

	/**
	 * @return the financialApprovalAuthorizationGroupId
	 */
	public BCcDataId getFinancialApprovalAuthorizationGroupId() {
		return financialApprovalAuthorizationGroupId;
	}

	/**
	 * Gets authorization group name.
	 *
	 * @return the authorization group name
	 */
	public String getAuthorizationGroupName() {
		return authorizationGroupName;
	}

	/**
	 * Gets authorization level.
	 *
	 * @return the authorization level
	 */
	public BCnFinancialApprovalAuthorizationLevel getAuthorizationLevel() {
		return authorizationLevel;
	}

	/**
	 * Gets authorization type.
	 *
	 * @return the authorization type
	 */
	public BCnFinancialApprovalAuthorizationType getAuthorizationType() {
		return authorizationType;
	}

	/**
	 * Gets authorization state.
	 *
	 * @return the authorization state
	 */
	public BCnFinancialApprovalAuthorizationState getAuthorizationState() {
		return authorizationState;
	}

	/**
	 * Gets changed by user name.
	 *
	 * @return the changed by user name
	 */
	public String getChangedByUserName() {
		return changedByUserName;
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
	 * Gets comment.
	 *
	 * @return the comment
	 */
	public String getComment() {
		return comment;
	}

	/**
	 * Gets sort order.
	 *
	 * @return the sort order
	 */
	public Integer getSortOrder() {
		return sortOrder;
	}
}
