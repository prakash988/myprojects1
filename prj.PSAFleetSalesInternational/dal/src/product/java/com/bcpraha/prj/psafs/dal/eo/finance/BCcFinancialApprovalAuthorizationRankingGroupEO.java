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
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalAuthorizationLevel;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalAuthorizationState;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.finance.BCcFinancialApprovalAuthorizationLevelEnumUserType;
import com.bcpraha.prj.psafs.dal.common.finance.BCcFinancialApprovalAuthorizationStateEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalAuthorizationRankingGroupEO}
 * </p>
 * <p>
 * Description: Financial Approval Authorization Ranking Group EO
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
@Table(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RANKING_GROUP_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RANKING_GROUP_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RANKING_GROUP_ENTITY.SEQUENCE_NAME)
})
public class BCcFinancialApprovalAuthorizationRankingGroupEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RANKING_GROUP_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RANKING_GROUP_ENTITY.FINANCIAL_APPROVAL_AUTHORIZATION_RANKING_GROUP_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RANKING_GROUP_ENTITY.FINANCIAL_APPROVAL_AUTHORIZATION_RANKING_GROUP_ID_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RANKING_GROUP_ENTITY.FINANCIAL_APPROVAL_AUTHORIZATION_RANKING_GROUP_ID_NULLABLE, unique = true)
	private BCcDataId financialApprovalAuthorizationRankingGroupId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RANKING_GROUP_ENTITY.FINANCIAL_APPROVAL_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RANKING_GROUP_ENTITY.FINANCIAL_APPROVAL_ID_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RANKING_GROUP_ENTITY.FINANCIAL_APPROVAL_ID_NULLABLE)
	private BCcFinancialApprovalEO financialApproval;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RANKING_GROUP_ENTITY.RANKING_NULLABLE)
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RANKING_GROUP_ENTITY.RANKING_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RANKING_GROUP_ENTITY.RANKING_NULLABLE)
	private Integer ranking;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RANKING_GROUP_ENTITY.AUTHORIZATION_LEVEL_NULLABLE)
	@Type(type = BCcFinancialApprovalAuthorizationLevelEnumUserType.PATH)
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RANKING_GROUP_ENTITY.AUTHORIZATION_LEVEL_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RANKING_GROUP_ENTITY.AUTHORIZATION_LEVEL_NULLABLE)
	private BCnFinancialApprovalAuthorizationLevel authorizationLevel;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RANKING_GROUP_ENTITY.AUTHORIZATION_STATE_NULLABLE)
	@Type(type = BCcFinancialApprovalAuthorizationStateEnumUserType.PATH)
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RANKING_GROUP_ENTITY.AUTHORIZATION_STATE_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RANKING_GROUP_ENTITY.AUTHORIZATION_STATE_NULLABLE)
	private BCnFinancialApprovalAuthorizationState authorizationState;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RANKING_GROUP_ENTITY.VALIDATION_STARTED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RANKING_GROUP_ENTITY.VALIDATION_STARTED_AT_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RANKING_GROUP_ENTITY.VALIDATION_STARTED_AT_NULLABLE)
	private Date validationStartedAt;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RANKING_GROUP_ENTITY.VALIDATION_FINISHED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RANKING_GROUP_ENTITY.VALIDATION_FINISHED_AT_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RANKING_GROUP_ENTITY.VALIDATION_FINISHED_AT_NULLABLE)
	private Date validationFinishedAt;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RANKING_GROUP_ENTITY.NOTIFICATION_SENT_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RANKING_GROUP_ENTITY.NOTIFICATION_SENT_AT_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RANKING_GROUP_ENTITY.NOTIFICATION_SENT_AT_NULLABLE)
	private Date notificationSentAt;

	@OneToMany(mappedBy = BCcgEntityMetadata.FINANCIAL_APPROVAL_AUTHORIZATION_EO.FINANCIAL_APPROVAL_AUTHORIZATION_RANKING_GROUP, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	@OrderBy(BCcgEntityMetadata.FINANCIAL_APPROVAL_AUTHORIZATION_EO.SORT_ORDER)
	private final Collection<BCcFinancialApprovalAuthorizationEO> financialApprovalAuthorizationCollection = new ArrayList<>();

	@Override
	protected Object getBusinessKey() {
		return getFinancialApprovalAuthorizationRankingGroupId();
	}

	/**
	 * Gets financial approval authorization ranking group id.
	 *
	 * @return the financial approval authorization ranking group id
	 */
	public BCcDataId getFinancialApprovalAuthorizationRankingGroupId() {
		return financialApprovalAuthorizationRankingGroupId;
	}

	/**
	 * Gets financial approval.
	 *
	 * @return the financial approval
	 */
	public BCcFinancialApprovalEO getFinancialApproval() {
		return financialApproval;
	}

	/**
	 * Sets financial approval.
	 *
	 * @param aFinancialApproval the financial approval
	 */
	public void setFinancialApproval(BCcFinancialApprovalEO aFinancialApproval) {
		financialApproval = aFinancialApproval;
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
	 * Sets ranking.
	 *
	 * @param aRanking the ranking
	 */
	public void setRanking(Integer aRanking) {
		ranking = aRanking;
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
	 * Sets authorization level.
	 *
	 * @param aAuthorizationLevel the authorization level
	 */
	public void setAuthorizationLevel(BCnFinancialApprovalAuthorizationLevel aAuthorizationLevel) {
		authorizationLevel = aAuthorizationLevel;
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
	 * Gets validation started at.
	 *
	 * @return the validation started at
	 */
	public Date getValidationStartedAt() {
		return validationStartedAt;
	}

	/**
	 * Sets validation started at.
	 *
	 * @param aValidationStartedAt the validation started at
	 */
	public void setValidationStartedAt(Date aValidationStartedAt) {
		validationStartedAt = aValidationStartedAt;
	}

	/**
	 * Gets validation finished at.
	 *
	 * @return the validation finished at
	 */
	public Date getValidationFinishedAt() {
		return validationFinishedAt;
	}

	/**
	 * Sets validation finished at.
	 *
	 * @param aValidationFinishedAt the validation finished at
	 */
	public void setValidationFinishedAt(Date aValidationFinishedAt) {
		validationFinishedAt = aValidationFinishedAt;
	}

	/**
	 * @return the notificationSentAt
	 */
	public Date getNotificationSentAt() {
		return notificationSentAt;
	}

	/**
	 * @param aNotificationSentAt the notificationSentAt
	 */
	public void setNotificationSentAt(Date aNotificationSentAt) {
		notificationSentAt = aNotificationSentAt;
	}

	/**
	 * Gets financial approval authorization collection.
	 *
	 * @return the financial approval authorization collection
	 */
	public Collection<BCcFinancialApprovalAuthorizationEO> getFinancialApprovalAuthorizationCollection() {
		return financialApprovalAuthorizationCollection;
	}
}
