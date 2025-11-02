package com.bcpraha.prj.psafs.dal.eo.finance;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalRequestAuthorizationGroupEO}
 * </p>
 * <p>
 * Description: financial approval request authorization group
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 23.05.2022 15:01
 */
@Entity
@Table(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_REQUEST_AUTHORIZATION_GROUP_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_REQUEST_AUTHORIZATION_GROUP_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DFA_FINANCIAL_APPROVAL_REQUEST_AUTHORIZATION_GROUP_ENTITY.SEQUENCE_NAME)
})
public class BCcFinancialApprovalRequestAuthorizationGroupEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DFA_FINANCIAL_APPROVAL_REQUEST_AUTHORIZATION_GROUP_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DFA_FINANCIAL_APPROVAL_REQUEST_AUTHORIZATION_GROUP_ENTITY.FINANCIAL_APPROVAL_REQUEST_AUTHORIZATION_GROUP_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_REQUEST_AUTHORIZATION_GROUP_ENTITY.FINANCIAL_APPROVAL_REQUEST_AUTHORIZATION_GROUP_ID_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_REQUEST_AUTHORIZATION_GROUP_ENTITY.FINANCIAL_APPROVAL_REQUEST_AUTHORIZATION_GROUP_ID_NULLABLE, unique = true)
	private BCcDataId financialApprovalRequestAuthorizationGroupId;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_REQUEST_AUTHORIZATION_GROUP_ENTITY.FINANCIAL_APPROVAL_REQUEST_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DFA_FINANCIAL_APPROVAL_REQUEST_AUTHORIZATION_GROUP_ENTITY.FINANCIAL_APPROVAL_REQUEST_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_REQUEST_AUTHORIZATION_GROUP_ENTITY.FINANCIAL_APPROVAL_REQUEST_ID_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_REQUEST_AUTHORIZATION_GROUP_ENTITY.FINANCIAL_APPROVAL_REQUEST_ID_NULLABLE)
	private BCcFinancialApprovalRequestEO financialApprovalRequest;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_REQUEST_AUTHORIZATION_GROUP_ENTITY.FINANCIAL_APPROVAL_AUTHORIZATION_GROUP_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DFA_FINANCIAL_APPROVAL_REQUEST_AUTHORIZATION_GROUP_ENTITY.FINANCIAL_APPROVAL_AUTHORIZATION_GROUP_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_REQUEST_AUTHORIZATION_GROUP_ENTITY.FINANCIAL_APPROVAL_AUTHORIZATION_GROUP_ID_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_REQUEST_AUTHORIZATION_GROUP_ENTITY.FINANCIAL_APPROVAL_AUTHORIZATION_GROUP_ID_NULLABLE)
	private BCcFinancialApprovalAuthorizationGroupEO financialApprovalAuthorizationGroup;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_REQUEST_AUTHORIZATION_GROUP_ENTITY.IS_CREATOR_NULLABLE)
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_REQUEST_AUTHORIZATION_GROUP_ENTITY.IS_CREATOR_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_REQUEST_AUTHORIZATION_GROUP_ENTITY.IS_CREATOR_NULLABLE)
	private boolean isCreator;

	/**
	 * Constructs {@link BCcFinancialApprovalRequestAuthorizationGroupEO}
	 */
	public BCcFinancialApprovalRequestAuthorizationGroupEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getFinancialApprovalRequestAuthorizationGroupId();
	}

	/**
	 * @return financial approval request authorization group id
	 */
	public BCcDataId getFinancialApprovalRequestAuthorizationGroupId() {
		return financialApprovalRequestAuthorizationGroupId;
	}

	/**
	 * @return financial approval request
	 */
	public BCcFinancialApprovalRequestEO getFinancialApprovalRequest() {
		return financialApprovalRequest;
	}

	/**
	 * @param aFinancialApprovalRequest financial approval request
	 */
	public void setFinancialApprovalRequest(BCcFinancialApprovalRequestEO aFinancialApprovalRequest) {
		financialApprovalRequest = aFinancialApprovalRequest;
	}

	/**
	 * @return financial approval authorization group
	 */
	public BCcFinancialApprovalAuthorizationGroupEO getFinancialApprovalAuthorizationGroup() {
		return financialApprovalAuthorizationGroup;
	}

	/**
	 * @param aFinancialApprovalAuthorizationGroup financial approval authorization group
	 */
	public void setFinancialApprovalAuthorizationGroup(BCcFinancialApprovalAuthorizationGroupEO aFinancialApprovalAuthorizationGroup) {
		financialApprovalAuthorizationGroup = aFinancialApprovalAuthorizationGroup;
	}

	/**
	 * @return is creator
	 */
	public boolean isCreator() {
		return isCreator;
	}

	/**
	 * @param aCreator is creator
	 */
	public void setCreator(boolean aCreator) {
		isCreator = aCreator;
	}
}
