package com.bcpraha.prj.psafs.dal.eo.finance;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalAuthorizationRuleState;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalAuthorizationRuleType;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalFinancingType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.finance.BCcFinancialApprovalAuthorizationRuleStateEnumUserType;
import com.bcpraha.prj.psafs.dal.common.finance.BCcFinancialApprovalAuthorizationRuleTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.common.finance.BCcFinancialApprovalFinancingTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalAuthorizationRuleForGridEO}
 * </p>
 * <p>
 * Description: Financial Approval Authorization Rule For Grid EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 01.07.2022 8:37
 */
@Entity
@Table(name = BCcgMetadata.V_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_FOR_GRID_ENTITY.ENTITY_NAME)
public class BCcFinancialApprovalAuthorizationRuleForGridEO extends BCcCommonEO {

	@Id
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_ENTITY.FINANCIAL_APPROVAL_AUTHORIZATION_RULE_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_FOR_GRID_ENTITY.FINANCIAL_APPROVAL_AUTHORIZATION_RULE_ID_FIELD_NAME, unique = true)
	private BCcDataId financialApprovalAuthorizationRuleId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_VERSION_ENTITY.FINANCIAL_APPROVAL_AUTHORIZATION_RULE_VERSION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_FOR_GRID_ENTITY.CURRENT_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_VERSION_ID_FIELD_NAME)
	private BCcDataId currentFinancialApprovalAuthorizationRuleVersionId;

	@Column(name = BCcgMetadata.V_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_FOR_GRID_ENTITY.AUTHORIZATION_RULE_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String authorizationRuleName;

	@Type(type = BCcFinancialApprovalAuthorizationRuleTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_FOR_GRID_ENTITY.AUTHORIZATION_RULE_TYPE_FIELD_NAME, insertable = false, updatable = false)
	private BCnFinancialApprovalAuthorizationRuleType authorizationRuleType;

	@Type(type = BCcFinancialApprovalAuthorizationRuleStateEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_FOR_GRID_ENTITY.AUTHORIZATION_RULE_STATE_FIELD_NAME, insertable = false, updatable = false)
	private BCnFinancialApprovalAuthorizationRuleState authorizationRuleState;

	@Column(name = BCcgMetadata.V_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_FOR_GRID_ENTITY.CUSTOMER_CATEGORY_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String customerCategoryName;

	@Type(type = BCcFinancialApprovalFinancingTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_FOR_GRID_ENTITY.FINANCING_TYPE_FIELD_NAME, insertable = false, updatable = false)
	private BCnFinancialApprovalFinancingType financingType;

	@Column(name = BCcgMetadata.V_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_FOR_GRID_ENTITY.MARKET_CODES_FIELD_NAME, insertable = false, updatable = false)
	private String marketCodes;

	@Column(name = BCcgMetadata.V_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_FOR_GRID_ENTITY.DESCRIPTION_FIELD_NAME, insertable = false, updatable = false)
	private String description;

	@Override
	protected Object getBusinessKey() {
		return getFinancialApprovalAuthorizationRuleId();
	}

	/**
	 * @return identifier of the financial approval authorization rule
	 */
	public BCcDataId getFinancialApprovalAuthorizationRuleId() {
		return financialApprovalAuthorizationRuleId;
	}

	/**
	 * @return the currentFinancialApprovalAuthorizationRuleVersionId
	 */
	public BCcDataId getCurrentFinancialApprovalAuthorizationRuleVersionId() {
		return currentFinancialApprovalAuthorizationRuleVersionId;
	}

	/**
	 * @return authorization rule name
	 */
	public String getAuthorizationRuleName() {
		return authorizationRuleName;
	}

	/**
	 * @return authorization rule type
	 */
	public BCnFinancialApprovalAuthorizationRuleType getAuthorizationRuleType() {
		return authorizationRuleType;
	}

	/**
	 * @return the authorizationRuleState
	 */
	public BCnFinancialApprovalAuthorizationRuleState getAuthorizationRuleState() {
		return authorizationRuleState;
	}

	/**
	 * @return the customer category name
	 */
	public String getCustomerCategoryName() {
		return customerCategoryName;
	}

	/**
	 * @return the financingType
	 */
	public BCnFinancialApprovalFinancingType getFinancingType() {
		return financingType;
	}

	/**
	 * @return market codes
	 */
	public String getMarketCodes() {
		return marketCodes;
	}

	/**
	 * @return description
	 */
	public String getDescription() {
		return description;
	}
}
