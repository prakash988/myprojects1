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
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiMarketDependentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalAuthorizationRuleMarketRestrictionEO}
 * </p>
 * <p>
 * Description: Financial Approval Authorization Rule Market Restriction EO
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
@Table(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_MARKET_RESTRICTION_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_MARKET_RESTRICTION_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_MARKET_RESTRICTION_ENTITY.SEQUENCE_NAME)
})
public class BCcFinancialApprovalAuthorizationRuleMarketRestrictionEO extends BCcCommonPersistentEO implements BCiMarketDependentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_MARKET_RESTRICTION_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_MARKET_RESTRICTION_ENTITY.FINANCIAL_APPROVAL_AUTHORIZATION_RULE_MARKET_RESTRICTION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_MARKET_RESTRICTION_ENTITY.FINANCIAL_APPROVAL_AUTHORIZATION_RULE_MARKET_RESTRICTION_ID_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_MARKET_RESTRICTION_ENTITY.FINANCIAL_APPROVAL_AUTHORIZATION_RULE_MARKET_RESTRICTION_ID_NULLABLE, unique = true)
	private BCcDataId financialApprovalAuthorizationRuleMarketRestrictionId;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_MARKET_RESTRICTION_ENTITY.FINANCIAL_APPROVAL_AUTHORIZATION_RULE_VERSION_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_MARKET_RESTRICTION_ENTITY.FINANCIAL_APPROVAL_AUTHORIZATION_RULE_VERSION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_MARKET_RESTRICTION_ENTITY.FINANCIAL_APPROVAL_AUTHORIZATION_RULE_VERSION_ID_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_MARKET_RESTRICTION_ENTITY.FINANCIAL_APPROVAL_AUTHORIZATION_RULE_VERSION_ID_NULLABLE)
	private BCcFinancialApprovalAuthorizationRuleVersionEO financialApprovalAuthorizationRuleVersion;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_MARKET_RESTRICTION_ENTITY.MARKET_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_MARKET_RESTRICTION_ENTITY.MARKET_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_MARKET_RESTRICTION_ENTITY.MARKET_ID_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_MARKET_RESTRICTION_ENTITY.MARKET_ID_NULLABLE)
	private BCcMarketEO market;

	@Override
	protected Object getBusinessKey() {
		return getFinancialApprovalAuthorizationRuleMarketRestrictionId();
	}

	/**
	 * Gets financial approval authorization rule market restriction id.
	 *
	 * @return the financial approval authorization rule market restriction id
	 */
	public BCcDataId getFinancialApprovalAuthorizationRuleMarketRestrictionId() {
		return financialApprovalAuthorizationRuleMarketRestrictionId;
	}

	/**
	 * Gets financial approval authorization rule version.
	 *
	 * @return the financial approval authorization rule version
	 */
	public BCcFinancialApprovalAuthorizationRuleVersionEO getFinancialApprovalAuthorizationRuleVersion() {
		return financialApprovalAuthorizationRuleVersion;
	}

	/**
	 * Sets financial approval authorization rule version.
	 *
	 * @param aFinancialApprovalAuthorizationRuleVersion the financial approval authorization rule version
	 */
	public void setFinancialApprovalAuthorizationRuleVersion(BCcFinancialApprovalAuthorizationRuleVersionEO aFinancialApprovalAuthorizationRuleVersion) {
		financialApprovalAuthorizationRuleVersion = aFinancialApprovalAuthorizationRuleVersion;
	}

	/**
	 * Gets market.
	 *
	 * @return the market
	 */
	public BCcMarketEO getMarket() {
		return market;
	}

	/**
	 * Sets market.
	 *
	 * @param aMarket the market
	 */
	public void setMarket(BCcMarketEO aMarket) {
		market = aMarket;
	}
}
