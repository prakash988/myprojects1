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

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalAuthorizationRuleState;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalFinancingType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.finance.BCcFinancialApprovalAuthorizationRuleStateEnumUserType;
import com.bcpraha.prj.psafs.dal.common.finance.BCcFinancialApprovalFinancingTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalAuthorizationRuleVersionEO}
 * </p>
 * <p>
 * Description: Financial Approval Authorization Rule Version EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 21.06.2022 7:45
 */
@Entity
@Table(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_VERSION_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_VERSION_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_VERSION_ENTITY.SEQUENCE_NAME)
})
public class BCcFinancialApprovalAuthorizationRuleVersionEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_VERSION_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_VERSION_ENTITY.FINANCIAL_APPROVAL_AUTHORIZATION_RULE_VERSION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_VERSION_ENTITY.FINANCIAL_APPROVAL_AUTHORIZATION_RULE_VERSION_ID_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_VERSION_ENTITY.FINANCIAL_APPROVAL_AUTHORIZATION_RULE_VERSION_ID_NULLABLE, unique = true)
	private BCcDataId financialApprovalAuthorizationRuleVersionId;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_VERSION_ENTITY.FINANCIAL_APPROVAL_AUTHORIZATION_RULE_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_VERSION_ENTITY.FINANCIAL_APPROVAL_AUTHORIZATION_RULE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_VERSION_ENTITY.FINANCIAL_APPROVAL_AUTHORIZATION_RULE_ID_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_VERSION_ENTITY.FINANCIAL_APPROVAL_AUTHORIZATION_RULE_ID_NULLABLE)
	private BCcFinancialApprovalAuthorizationRuleEO financialApprovalAuthorizationRule;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_VERSION_ENTITY.AUTHORIZATION_RULE_STATE_NULLABLE)
	@Type(type = BCcFinancialApprovalAuthorizationRuleStateEnumUserType.PATH)
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_VERSION_ENTITY.AUTHORIZATION_RULE_STATE_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_VERSION_ENTITY.AUTHORIZATION_RULE_STATE_NULLABLE)
	private BCnFinancialApprovalAuthorizationRuleState authorizationRuleState;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_VERSION_ENTITY.FINANCING_TYPE_NULLABLE)
	@Type(type = BCcFinancialApprovalFinancingTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_VERSION_ENTITY.FINANCING_TYPE_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_VERSION_ENTITY.FINANCING_TYPE_NULLABLE)
	private BCnFinancialApprovalFinancingType financingType;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_VERSION_ENTITY.DESCRIPTION_NULLABLE)
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_VERSION_ENTITY.DESCRIPTION_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_VERSION_ENTITY.DESCRIPTION_NULLABLE)
	private String description;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_VERSION_ENTITY.CREATED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_VERSION_ENTITY.CREATED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_VERSION_ENTITY.CREATED_BY_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_VERSION_ENTITY.CREATED_BY_NULLABLE)
	private BCcUserEO createdBy;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_VERSION_ENTITY.CREATED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_VERSION_ENTITY.CREATED_AT_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_VERSION_ENTITY.CREATED_AT_NULLABLE)
	private Date createdAt;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_VERSION_ENTITY.CHANGED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_VERSION_ENTITY.CHANGED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_VERSION_ENTITY.CHANGED_BY_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_VERSION_ENTITY.CHANGED_BY_NULLABLE)
	private BCcUserEO changedBy;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_VERSION_ENTITY.CHANGED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_VERSION_ENTITY.CHANGED_AT_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_VERSION_ENTITY.CHANGED_AT_NULLABLE)
	private Date changedAt;

	@OneToMany(mappedBy = BCcgEntityMetadata.FINANCIAL_APPROVAL_AUTHORIZATION_RULE_RESTRICTION_EO.FINANCIAL_APPROVAL_AUTHORIZATION_RULE_VERSION, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcFinancialApprovalAuthorizationRuleRestrictionEO> financialApprovalAuthorizationRuleRestrictionCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.FINANCIAL_APPROVAL_AUTHORIZATION_RULE_MARKET_RESTRICTION_EO.FINANCIAL_APPROVAL_AUTHORIZATION_RULE_VERSION, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcFinancialApprovalAuthorizationRuleMarketRestrictionEO> financialApprovalAuthorizationRuleMarketRestrictionCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.FINANCIAL_APPROVAL_AUTHORIZATION_RULE_MANDANT_RESTRICTION_EO.FINANCIAL_APPROVAL_AUTHORIZATION_RULE_VERSION, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcFinancialApprovalAuthorizationRuleMandantRestrictionEO> financialApprovalAuthorizationRuleMandantRestrictionCollection = new ArrayList<>();

	@Override
	protected Object getBusinessKey() {
		return getFinancialApprovalAuthorizationRuleVersionId();
	}

	/**
	 * Gets financial approval authorization rule version id.
	 *
	 * @return the financial approval authorization rule version id
	 */
	public BCcDataId getFinancialApprovalAuthorizationRuleVersionId() {
		return financialApprovalAuthorizationRuleVersionId;
	}

	/**
	 * Gets financial approval authorization rule.
	 *
	 * @return the financial approval authorization rule
	 */
	public BCcFinancialApprovalAuthorizationRuleEO getFinancialApprovalAuthorizationRule() {
		return financialApprovalAuthorizationRule;
	}

	/**
	 * Sets financial approval authorization rule.
	 *
	 * @param aFinancialApprovalAuthorizationRule the financial approval authorization rule
	 */
	public void setFinancialApprovalAuthorizationRule(BCcFinancialApprovalAuthorizationRuleEO aFinancialApprovalAuthorizationRule) {
		financialApprovalAuthorizationRule = aFinancialApprovalAuthorizationRule;
	}

	/**
	 * @return the authorizationRuleState
	 */
	public BCnFinancialApprovalAuthorizationRuleState getAuthorizationRuleState() {
		return authorizationRuleState;
	}

	/**
	 * @param aAuthorizationRuleState the authorizationRuleState
	 */
	public void setAuthorizationRuleState(BCnFinancialApprovalAuthorizationRuleState aAuthorizationRuleState) {
		authorizationRuleState = aAuthorizationRuleState;
	}

	/**
	 * @return the financingType
	 */
	public BCnFinancialApprovalFinancingType getFinancingType() {
		return financingType;
	}

	/**
	 * @param aFinancingType the financingType
	 */
	public void setFinancingType(BCnFinancialApprovalFinancingType aFinancingType) {
		financingType = aFinancingType;
	}

	/**
	 * @return the description
	 */
	public String getDescription() {
		return description;
	}

	/**
	 * @param aDescription the description
	 */
	public void setDescription(String aDescription) {
		description = aDescription;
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
	 * @return financial approval authorization rule restriction
	 */
	public Collection<BCcFinancialApprovalAuthorizationRuleRestrictionEO> getFinancialApprovalAuthorizationRuleRestrictionCollection() {
		return financialApprovalAuthorizationRuleRestrictionCollection;
	}

	/**
	 * @return financial approval authorization rule market restriction collection
	 */
	public Collection<BCcFinancialApprovalAuthorizationRuleMarketRestrictionEO> getFinancialApprovalAuthorizationRuleMarketRestrictionCollection() {
		return financialApprovalAuthorizationRuleMarketRestrictionCollection;
	}

	/**
	 * @return financial approval authorization rule mandant restriction collection
	 */
	public Collection<BCcFinancialApprovalAuthorizationRuleMandantRestrictionEO> getFinancialApprovalAuthorizationRuleMandantRestrictionCollection() {
		return financialApprovalAuthorizationRuleMandantRestrictionCollection;
	}
}
