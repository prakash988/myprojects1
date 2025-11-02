package com.bcpraha.prj.psafs.dal.eo.finance;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.validation.constraints.Size;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalAuthorizationState;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalAuthorizationType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.finance.BCcFinancialApprovalAuthorizationStateEnumUserType;
import com.bcpraha.prj.psafs.dal.common.finance.BCcFinancialApprovalAuthorizationTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalAuthorizationEO}
 * </p>
 * <p>
 * Description: Financial Approval Authorization EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 10.06.2022 7:35
 */
@Entity
@Table(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_ENTITY.SEQUENCE_NAME)
})
public class BCcFinancialApprovalAuthorizationEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_ENTITY.FINANCIAL_APPROVAL_AUTHORIZATION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_ENTITY.FINANCIAL_APPROVAL_AUTHORIZATION_ID_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_ENTITY.FINANCIAL_APPROVAL_AUTHORIZATION_ID_NULLABLE, unique = true)
	private BCcDataId financialApprovalAuthorizationId;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_ENTITY.FINANCIAL_APPROVAL_AUTHORIZATION_RANKING_GROUP_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_ENTITY.FINANCIAL_APPROVAL_AUTHORIZATION_RANKING_GROUP_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_ENTITY.FINANCIAL_APPROVAL_AUTHORIZATION_RANKING_GROUP_ID_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_ENTITY.FINANCIAL_APPROVAL_AUTHORIZATION_RANKING_GROUP_ID_NULLABLE)
	private BCcFinancialApprovalAuthorizationRankingGroupEO financialApprovalAuthorizationRankingGroup;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_ENTITY.FINANCIAL_APPROVAL_AUTHORIZATION_GROUP_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_ENTITY.FINANCIAL_APPROVAL_AUTHORIZATION_GROUP_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_ENTITY.FINANCIAL_APPROVAL_AUTHORIZATION_GROUP_ID_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_ENTITY.FINANCIAL_APPROVAL_AUTHORIZATION_GROUP_ID_NULLABLE)
	private BCcFinancialApprovalAuthorizationGroupEO financialApprovalAuthorizationGroup;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_ENTITY.FINANCIAL_APPROVAL_AUTHORIZATION_CODE_NULLABLE)
	@Size(max = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_ENTITY.FINANCIAL_APPROVAL_AUTHORIZATION_CODE_LENGTH)
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_ENTITY.FINANCIAL_APPROVAL_AUTHORIZATION_CODE_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_ENTITY.FINANCIAL_APPROVAL_AUTHORIZATION_CODE_NULLABLE, length = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_ENTITY.FINANCIAL_APPROVAL_AUTHORIZATION_CODE_LENGTH)
	private String financialApprovalAuthorizationCode;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_ENTITY.AUTHORIZATION_TYPE_NULLABLE)
	@Type(type = BCcFinancialApprovalAuthorizationTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_ENTITY.AUTHORIZATION_TYPE_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_ENTITY.AUTHORIZATION_TYPE_NULLABLE)
	private BCnFinancialApprovalAuthorizationType authorizationType;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_ENTITY.AUTHORIZATION_STATE_NULLABLE)
	@Type(type = BCcFinancialApprovalAuthorizationStateEnumUserType.PATH)
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_ENTITY.AUTHORIZATION_STATE_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_ENTITY.AUTHORIZATION_STATE_NULLABLE)
	private BCnFinancialApprovalAuthorizationState authorizationState;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_ENTITY.CHANGED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_ENTITY.CHANGED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_ENTITY.CHANGED_BY_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_ENTITY.CHANGED_BY_NULLABLE)
	private BCcUserEO changedBy;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_ENTITY.CHANGED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_ENTITY.CHANGED_AT_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_ENTITY.CHANGED_AT_NULLABLE)
	private Date changedAt;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_ENTITY.COMMENT_NULLABLE)
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_ENTITY.COMMENT_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_ENTITY.COMMENT_NULLABLE)
	private String comment;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_ENTITY.SORT_ORDER_NULLABLE)
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_ENTITY.SORT_ORDER_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_ENTITY.SORT_ORDER_NULLABLE)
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
	 * Gets financial approval authorization ranking group.
	 *
	 * @return the financial approval authorization ranking group
	 */
	public BCcFinancialApprovalAuthorizationRankingGroupEO getFinancialApprovalAuthorizationRankingGroup() {
		return financialApprovalAuthorizationRankingGroup;
	}

	/**
	 * Sets financial approval authorization ranking group.
	 *
	 * @param aFinancialApprovalAuthorizationRankingGroup the financial approval authorization ranking group
	 */
	public void setFinancialApprovalAuthorizationRankingGroup(BCcFinancialApprovalAuthorizationRankingGroupEO aFinancialApprovalAuthorizationRankingGroup) {
		financialApprovalAuthorizationRankingGroup = aFinancialApprovalAuthorizationRankingGroup;
	}

	/**
	 * Gets financial approval authorization group.
	 *
	 * @return the financial approval authorization group
	 */
	public BCcFinancialApprovalAuthorizationGroupEO getFinancialApprovalAuthorizationGroup() {
		return financialApprovalAuthorizationGroup;
	}

	/**
	 * Sets financial approval authorization group.
	 *
	 * @param aFinancialApprovalAuthorizationGroup the financial approval authorization group
	 */
	public void setFinancialApprovalAuthorizationGroup(BCcFinancialApprovalAuthorizationGroupEO aFinancialApprovalAuthorizationGroup) {
		financialApprovalAuthorizationGroup = aFinancialApprovalAuthorizationGroup;
	}

	/**
	 * @return the financialApprovalAuthorizationCode
	 */
	public String getFinancialApprovalAuthorizationCode() {
		return financialApprovalAuthorizationCode;
	}

	/**
	 * @param aFinancialApprovalAuthorizationCode the financialApprovalAuthorizationCode
	 */
	public void setFinancialApprovalAuthorizationCode(String aFinancialApprovalAuthorizationCode) {
		financialApprovalAuthorizationCode = aFinancialApprovalAuthorizationCode;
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
	 * Sets authorization type.
	 *
	 * @param aAuthorizationType the authorization type
	 */
	public void setAuthorizationType(BCnFinancialApprovalAuthorizationType aAuthorizationType) {
		authorizationType = aAuthorizationType;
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
	 * Sets authorization state.
	 *
	 * @param aAuthorizationState the authorization state
	 */
	public void setAuthorizationState(BCnFinancialApprovalAuthorizationState aAuthorizationState) {
		authorizationState = aAuthorizationState;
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
	 * Gets comment.
	 *
	 * @return the comment
	 */
	public String getComment() {
		return comment;
	}

	/**
	 * Sets comment.
	 *
	 * @param aComment the comment
	 */
	public void setComment(String aComment) {
		comment = aComment;
	}

	/**
	 * Gets sort order.
	 *
	 * @return the sort order
	 */
	public Integer getSortOrder() {
		return sortOrder;
	}

	/**
	 * Sets sort order.
	 *
	 * @param aSortOrder the sort order
	 */
	public void setSortOrder(Integer aSortOrder) {
		sortOrder = aSortOrder;
	}
}
