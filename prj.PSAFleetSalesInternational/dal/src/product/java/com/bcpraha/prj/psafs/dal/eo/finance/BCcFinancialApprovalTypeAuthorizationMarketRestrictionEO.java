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
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalTypeAuthorizationMarketRestrictionEO}
 * </p>
 * <p>
 * Description: Financial Approval Type Authorization Market Restriction EO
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
@Table(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_MARKET_RESTRICTION_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_MARKET_RESTRICTION_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_MARKET_RESTRICTION_ENTITY.SEQUENCE_NAME)
})
public class BCcFinancialApprovalTypeAuthorizationMarketRestrictionEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_MARKET_RESTRICTION_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_MARKET_RESTRICTION_ENTITY.FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_MARKET_RESTRICTION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_MARKET_RESTRICTION_ENTITY.FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_MARKET_RESTRICTION_ID_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_MARKET_RESTRICTION_ENTITY.FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_MARKET_RESTRICTION_ID_NULLABLE, unique = true)
	private BCcDataId financialApprovalTypeAuthorizationMarketRestrictionId;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_MARKET_RESTRICTION_ENTITY.FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_MARKET_RESTRICTION_ENTITY.FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_MARKET_RESTRICTION_ENTITY.FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_ID_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_MARKET_RESTRICTION_ENTITY.FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_ID_NULLABLE)
	private BCcFinancialApprovalTypeAuthorizationEO financialApprovalTypeAuthorization;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_MARKET_RESTRICTION_ENTITY.FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_TRN_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_MARKET_RESTRICTION_ENTITY.FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_TRN_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_MARKET_RESTRICTION_ENTITY.FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_TRN_ID_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_MARKET_RESTRICTION_ENTITY.FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_TRN_ID_NULLABLE)
	private BCcFinancialApprovalTypeAuthorizationTransactionEO financialApprovalTypeAuthorizationTransaction;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_MARKET_RESTRICTION_ENTITY.MARKET_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_MARKET_RESTRICTION_ENTITY.MARKET_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_MARKET_RESTRICTION_ENTITY.MARKET_ID_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_MARKET_RESTRICTION_ENTITY.MARKET_ID_NULLABLE)
	private BCcMarketEO market;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_MARKET_RESTRICTION_ENTITY.INCLUDED_NULLABLE)
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_MARKET_RESTRICTION_ENTITY.INCLUDED_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_MARKET_RESTRICTION_ENTITY.INCLUDED_NULLABLE)
	private boolean included;

	@Override
	protected Object getBusinessKey() {
		return getFinancialApprovalTypeAuthorizationMarketRestrictionId();
	}

	/**
	 * Gets financial approval type authorization market restriction id.
	 *
	 * @return the financial approval type authorization market restriction id
	 */
	public BCcDataId getFinancialApprovalTypeAuthorizationMarketRestrictionId() {
		return financialApprovalTypeAuthorizationMarketRestrictionId;
	}

	/**
	 * Gets financial approval type authorization.
	 *
	 * @return the financial approval type authorization
	 */
	public BCcFinancialApprovalTypeAuthorizationEO getFinancialApprovalTypeAuthorization() {
		return financialApprovalTypeAuthorization;
	}

	/**
	 * Sets financial approval type authorization.
	 *
	 * @param aFinancialApprovalTypeAuthorization the financial approval type authorization
	 */
	public void setFinancialApprovalTypeAuthorization(BCcFinancialApprovalTypeAuthorizationEO aFinancialApprovalTypeAuthorization) {
		financialApprovalTypeAuthorization = aFinancialApprovalTypeAuthorization;
	}

	/**
	 * Gets financial approval type authorization transaction.
	 *
	 * @return the financial approval type authorization transaction
	 */
	public BCcFinancialApprovalTypeAuthorizationTransactionEO getFinancialApprovalTypeAuthorizationTransaction() {
		return financialApprovalTypeAuthorizationTransaction;
	}

	/**
	 * Sets financial approval type authorization transaction.
	 *
	 * @param aFinancialApprovalTypeAuthorizationTransaction the financial approval type authorization transaction
	 */
	public void setFinancialApprovalTypeAuthorizationTransaction(BCcFinancialApprovalTypeAuthorizationTransactionEO aFinancialApprovalTypeAuthorizationTransaction) {
		financialApprovalTypeAuthorizationTransaction = aFinancialApprovalTypeAuthorizationTransaction;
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

	/**
	 * Gets included.
	 *
	 * @return the included
	 */
	public boolean isIncluded() {
		return included;
	}

	/**
	 * Sets included.
	 *
	 * @param aIncluded the included
	 */
	public void setIncluded(boolean aIncluded) {
		included = aIncluded;
	}
}
