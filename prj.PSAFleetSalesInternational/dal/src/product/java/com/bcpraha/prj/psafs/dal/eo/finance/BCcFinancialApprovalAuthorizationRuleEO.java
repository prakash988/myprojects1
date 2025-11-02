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
import javax.validation.constraints.Size;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalAuthorizationLevel;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalAuthorizationRuleType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.finance.BCcFinancialApprovalAuthorizationLevelEnumUserType;
import com.bcpraha.prj.psafs.dal.common.finance.BCcFinancialApprovalAuthorizationRuleTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalAuthorizationRuleEO}
 * </p>
 * <p>
 * Description: Financial Approval Authorization Rule EO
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
@Table(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_ENTITY.SEQUENCE_NAME)
})
public class BCcFinancialApprovalAuthorizationRuleEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_ENTITY.FINANCIAL_APPROVAL_AUTHORIZATION_RULE_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_ENTITY.FINANCIAL_APPROVAL_AUTHORIZATION_RULE_ID_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_ENTITY.FINANCIAL_APPROVAL_AUTHORIZATION_RULE_ID_NULLABLE, unique = true)
	private BCcDataId financialApprovalAuthorizationRuleId;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_ENTITY.FINANCIAL_APPROVAL_CUSTOMER_CATEGORY_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_ENTITY.FINANCIAL_APPROVAL_CUSTOMER_CATEGORY_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_ENTITY.FINANCIAL_APPROVAL_CUSTOMER_CATEGORY_ID_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_ENTITY.FINANCIAL_APPROVAL_CUSTOMER_CATEGORY_ID_NULLABLE)
	private BCcFinancialApprovalCustomerCategoryEO financialApprovalCustomerCategory;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_ENTITY.AUTHORIZATION_RULE_TYPE_NULLABLE)
	@Type(type = BCcFinancialApprovalAuthorizationRuleTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_ENTITY.AUTHORIZATION_RULE_TYPE_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_ENTITY.AUTHORIZATION_RULE_TYPE_NULLABLE)
	private BCnFinancialApprovalAuthorizationRuleType authorizationRuleType;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_ENTITY.AUTHORIZATION_RULE_NAME_NULLABLE)
	@Size(max = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_ENTITY.AUTHORIZATION_RULE_NAME_LENGTH)
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_ENTITY.AUTHORIZATION_RULE_NAME_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_ENTITY.AUTHORIZATION_RULE_NAME_NULLABLE, length = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_ENTITY.AUTHORIZATION_RULE_NAME_LENGTH)
	private String authorizationRuleName;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_ENTITY.AUTHORIZATION_LEVEL_NULLABLE)
	@Type(type = BCcFinancialApprovalAuthorizationLevelEnumUserType.PATH)
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_ENTITY.AUTHORIZATION_LEVEL_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_ENTITY.AUTHORIZATION_LEVEL_NULLABLE)
	private BCnFinancialApprovalAuthorizationLevel authorizationLevel;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_ENTITY.CREATED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_ENTITY.CREATED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_ENTITY.CREATED_BY_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_ENTITY.CREATED_BY_NULLABLE)
	private BCcUserEO createdBy;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_ENTITY.CREATED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_ENTITY.CREATED_AT_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_ENTITY.CREATED_AT_NULLABLE)
	private Date createdAt;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_ENTITY.CHANGED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_ENTITY.CHANGED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_ENTITY.CHANGED_BY_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_ENTITY.CHANGED_BY_NULLABLE)
	private BCcUserEO changedBy;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_ENTITY.CHANGED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_ENTITY.CHANGED_AT_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_ENTITY.CHANGED_AT_NULLABLE)
	private Date changedAt;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_ENTITY.CURRENT_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_VERSION_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_ENTITY.CURRENT_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_VERSION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_ENTITY.CURRENT_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_VERSION_ID_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_ENTITY.CURRENT_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_VERSION_ID_NULLABLE)
	private BCcFinancialApprovalAuthorizationRuleVersionEO currentFinancialApprovalAuthorizationRuleVersion;

	@OneToMany(mappedBy = BCcgEntityMetadata.FINANCIAL_APPROVAL_AUTHORIZATION_RULE_VERSION_EO.FINANCIAL_APPROVAL_AUTHORIZATION_RULE, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcFinancialApprovalAuthorizationRuleVersionEO> financialApprovalAuthorizationRuleVersionCollection = new ArrayList<>();

	@Override
	protected Object getBusinessKey() {
		return getFinancialApprovalAuthorizationRuleId();
	}

	/**
	 * Gets financial approval authorization rule id.
	 *
	 * @return the financial approval authorization rule id
	 */
	public BCcDataId getFinancialApprovalAuthorizationRuleId() {
		return financialApprovalAuthorizationRuleId;
	}

	/**
	 * @return the financialApprovalCustomerCategory
	 */
	public BCcFinancialApprovalCustomerCategoryEO getFinancialApprovalCustomerCategory() {
		return financialApprovalCustomerCategory;
	}

	/**
	 * @param aFinancialApprovalCustomerCategory the financialApprovalCustomerCategory
	 */
	public void setFinancialApprovalCustomerCategory(BCcFinancialApprovalCustomerCategoryEO aFinancialApprovalCustomerCategory) {
		financialApprovalCustomerCategory = aFinancialApprovalCustomerCategory;
	}

	/**
	 * Gets authorization rule type.
	 *
	 * @return the authorization rule type
	 */
	public BCnFinancialApprovalAuthorizationRuleType getAuthorizationRuleType() {
		return authorizationRuleType;
	}

	/**
	 * Sets authorization rule type.
	 *
	 * @param aFinancialApprovalRuleType the authorization rule type
	 */
	public void setAuthorizationRuleType(BCnFinancialApprovalAuthorizationRuleType aFinancialApprovalRuleType) {
		authorizationRuleType = aFinancialApprovalRuleType;
	}

	/**
	 * Gets authorization rule name.
	 *
	 * @return the authorization rule name
	 */
	public String getAuthorizationRuleName() {
		return authorizationRuleName;
	}

	/**
	 * Sets authorization rule name.
	 *
	 * @param aAuthorizationRuleName the authorization rule name
	 */
	public void setAuthorizationRuleName(String aAuthorizationRuleName) {
		authorizationRuleName = aAuthorizationRuleName;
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
	 * Gets current financial approval authorization rule version.
	 *
	 * @return the current financial approval authorization rule version
	 */
	public BCcFinancialApprovalAuthorizationRuleVersionEO getCurrentFinancialApprovalAuthorizationRuleVersion() {
		return currentFinancialApprovalAuthorizationRuleVersion;
	}

	/**
	 * Sets current financial approval authorization rule version.
	 *
	 * @param aCurrentFinancialApprovalAuthorizationRuleVersion the current financial approval authorization rule version
	 */
	public void setCurrentFinancialApprovalAuthorizationRuleVersion(BCcFinancialApprovalAuthorizationRuleVersionEO aCurrentFinancialApprovalAuthorizationRuleVersion) {
		currentFinancialApprovalAuthorizationRuleVersion = aCurrentFinancialApprovalAuthorizationRuleVersion;
	}

	/**
	 * @return financial approval authorization rule version collection
	 */
	public Collection<BCcFinancialApprovalAuthorizationRuleVersionEO> getFinancialApprovalAuthorizationRuleVersionCollection() {
		return financialApprovalAuthorizationRuleVersionCollection;
	}
}
