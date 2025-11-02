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
 * Title: {@link BCcFinancialApprovalAuthorizationRuleRelationEO}
 * </p>
 * <p>
 * Description: Financial Approval Authorization Rule Relation EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 20.07.2022 21:50
 */
@Entity
@Table(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_RELATION_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_RELATION_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_RELATION_ENTITY.SEQUENCE_NAME)
})
public class BCcFinancialApprovalAuthorizationRuleRelationEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_RELATION_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_RELATION_ENTITY.FINANCIAL_APPROVAL_AUTHORIZATION_RULE_RELATION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_RELATION_ENTITY.FINANCIAL_APPROVAL_AUTHORIZATION_RULE_RELATION_ID_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_RELATION_ENTITY.FINANCIAL_APPROVAL_AUTHORIZATION_RULE_RELATION_ID_NULLABLE, unique = true)
	private BCcDataId financialApprovalAuthorizationRuleRelationId;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_RELATION_ENTITY.FINANCIAL_APPROVAL_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_RELATION_ENTITY.FINANCIAL_APPROVAL_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_RELATION_ENTITY.FINANCIAL_APPROVAL_ID_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_RELATION_ENTITY.FINANCIAL_APPROVAL_ID_NULLABLE)
	private BCcFinancialApprovalEO financialApproval;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_RELATION_ENTITY.FINANCIAL_APPROVAL_AUTHORIZATION_RULE_VERSION_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_RELATION_ENTITY.FINANCIAL_APPROVAL_AUTHORIZATION_RULE_VERSION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_RELATION_ENTITY.FINANCIAL_APPROVAL_AUTHORIZATION_RULE_VERSION_ID_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_RELATION_ENTITY.FINANCIAL_APPROVAL_AUTHORIZATION_RULE_VERSION_ID_NULLABLE)
	private BCcFinancialApprovalAuthorizationRuleVersionEO financialApprovalAuthorizationRuleVersion;

	@Override
	protected Object getBusinessKey() {
		return getFinancialApprovalAuthorizationRuleRelationId();
	}

	/**
	 * Gets financial approval authorization rule id.
	 *
	 * @return the financial approval authorization rule id
	 */
	public BCcDataId getFinancialApprovalAuthorizationRuleRelationId() {
		return financialApprovalAuthorizationRuleRelationId;
	}

	/**
	 * @return the financialApproval
	 */
	public BCcFinancialApprovalEO getFinancialApproval() {
		return financialApproval;
	}

	/**
	 * @param aFinancialApproval the financialApproval
	 */
	public void setFinancialApproval(BCcFinancialApprovalEO aFinancialApproval) {
		financialApproval = aFinancialApproval;
	}

	/**
	 * @return the financialApprovalAuthorizationRuleVersion
	 */
	public BCcFinancialApprovalAuthorizationRuleVersionEO getFinancialApprovalAuthorizationRuleVersion() {
		return financialApprovalAuthorizationRuleVersion;
	}

	/**
	 * @param aFinancialApprovalAuthorizationRuleVersion the financialApprovalAuthorizationRuleVersion
	 */
	public void setFinancialApprovalAuthorizationRuleVersion(BCcFinancialApprovalAuthorizationRuleVersionEO aFinancialApprovalAuthorizationRuleVersion) {
		financialApprovalAuthorizationRuleVersion = aFinancialApprovalAuthorizationRuleVersion;
	}

}
