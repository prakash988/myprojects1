package com.bcpraha.prj.psafs.dal.eo.finance;

import java.math.BigDecimal;
import java.util.Objects;
import java.util.stream.Stream;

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
import com.bcpraha.common.common.datamng.annotation.Numeric;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalAuthorizationRuleOperator;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalAuthorizationRuleRestrictionType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.finance.BCcFinancialApprovalAuthorizationRuleOperatorEnumUserType;
import com.bcpraha.prj.psafs.dal.common.finance.BCcFinancialApprovalAuthorizationRuleRestrictionTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalAuthorizationRuleRestrictionEO}
 * </p>
 * <p>
 * Description: Financial approval authorization rule restriction EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 28.06.2022 9:52
 */
@Entity
@Table(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_RESTRICTION_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_RESTRICTION_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_RESTRICTION_ENTITY.SEQUENCE_NAME)
})
public class BCcFinancialApprovalAuthorizationRuleRestrictionEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_RESTRICTION_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_RESTRICTION_ENTITY.FINANCIAL_APPROVAL_AUTHORIZATION_RULE_RESTRICTION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_RESTRICTION_ENTITY.FINANCIAL_APPROVAL_AUTHORIZATION_RULE_RESTRICTION_ID_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_RESTRICTION_ENTITY.FINANCIAL_APPROVAL_AUTHORIZATION_RULE_RESTRICTION_ID_NULLABLE, unique = true)
	private BCcDataId financialApprovalAuthorizationRuleRestrictionId;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_RESTRICTION_ENTITY.FINANCIAL_APPROVAL_AUTHORIZATION_RULE_VERSION_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_RESTRICTION_ENTITY.FINANCIAL_APPROVAL_AUTHORIZATION_RULE_VERSION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_RESTRICTION_ENTITY.FINANCIAL_APPROVAL_AUTHORIZATION_RULE_VERSION_ID_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_RESTRICTION_ENTITY.FINANCIAL_APPROVAL_AUTHORIZATION_RULE_VERSION_ID_NULLABLE)
	private BCcFinancialApprovalAuthorizationRuleVersionEO financialApprovalAuthorizationRuleVersion;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_RESTRICTION_ENTITY.FINANCIAL_APPROVAL_AUTHORIZATION_RULE_MANDANT_RESTRICTION_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_RESTRICTION_ENTITY.FINANCIAL_APPROVAL_AUTHORIZATION_RULE_MANDANT_RESTRICTION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_RESTRICTION_ENTITY.FINANCIAL_APPROVAL_AUTHORIZATION_RULE_MANDANT_RESTRICTION_ID_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_RESTRICTION_ENTITY.FINANCIAL_APPROVAL_AUTHORIZATION_RULE_MANDANT_RESTRICTION_ID_NULLABLE)
	private BCcFinancialApprovalAuthorizationRuleMandantRestrictionEO financialApprovalAuthorizationRuleMandantRestriction;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_RESTRICTION_ENTITY.RESTRICTION_TYPE_NULLABLE)
	@Type(type = BCcFinancialApprovalAuthorizationRuleRestrictionTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_RESTRICTION_ENTITY.RESTRICTION_TYPE_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_RESTRICTION_ENTITY.RESTRICTION_TYPE_NULLABLE)
	private BCnFinancialApprovalAuthorizationRuleRestrictionType restrictionType;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_RESTRICTION_ENTITY.OPERATOR_NULLABLE)
	@Type(type = BCcFinancialApprovalAuthorizationRuleOperatorEnumUserType.PATH)
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_RESTRICTION_ENTITY.OPERATOR_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_RESTRICTION_ENTITY.OPERATOR_NULLABLE)
	private BCnFinancialApprovalAuthorizationRuleOperator operator;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_RESTRICTION_ENTITY.INTEGER_VALUE_NULLABLE)
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_RESTRICTION_ENTITY.INTEGER_VALUE_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_RESTRICTION_ENTITY.INTEGER_VALUE_NULLABLE)
	private Integer integerValue;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_RESTRICTION_ENTITY.DECIMAL_VALUE_NULLABLE)
	@Numeric(precision = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_RESTRICTION_ENTITY.DECIMAL_VALUE_PRECISION, scale = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_RESTRICTION_ENTITY.DECIMAL_VALUE_SCALE)
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_RESTRICTION_ENTITY.DECIMAL_VALUE_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_RESTRICTION_ENTITY.DECIMAL_VALUE_NULLABLE)
	private BigDecimal decimalValue;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_RESTRICTION_ENTITY.STRING_VALUE_NULLABLE)
	@Size(max = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_RESTRICTION_ENTITY.STRING_VALUE_LENGTH)
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_RESTRICTION_ENTITY.STRING_VALUE_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_RESTRICTION_ENTITY.STRING_VALUE_NULLABLE, length = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_RESTRICTION_ENTITY.STRING_VALUE_LENGTH)
	private String stringValue;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_RESTRICTION_ENTITY.LOGICAL_VALUE_NULLABLE)
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_RESTRICTION_ENTITY.LOGICAL_VALUE_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_RESTRICTION_ENTITY.LOGICAL_VALUE_NULLABLE)
	private Boolean logicalValue;

	/**
	 * {@link BCcFinancialApprovalAuthorizationRuleRestrictionEO}
	 */
	public BCcFinancialApprovalAuthorizationRuleRestrictionEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getFinancialApprovalAuthorizationRuleRestrictionId();
	}

	/**
	 * Gets financial approval authorization rule restriction id.
	 *
	 * @return the financial approval authorization rule restriction id
	 */
	public BCcDataId getFinancialApprovalAuthorizationRuleRestrictionId() {
		return financialApprovalAuthorizationRuleRestrictionId;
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
	 * Gets financial approval authorization rule mandant restriction.
	 *
	 * @return the financial approval authorization rule mandant restriction
	 */
	public BCcFinancialApprovalAuthorizationRuleMandantRestrictionEO getFinancialApprovalAuthorizationRuleMandantRestriction() {
		return financialApprovalAuthorizationRuleMandantRestriction;
	}

	/**
	 * Sets financial approval authorization rule mandant restriction.
	 *
	 * @param aFinancialApprovalAuthorizationRuleMandantRestriction the financial approval authorization rule mandant restriction
	 */
	public void setFinancialApprovalAuthorizationRuleMandantRestriction(BCcFinancialApprovalAuthorizationRuleMandantRestrictionEO aFinancialApprovalAuthorizationRuleMandantRestriction) {
		financialApprovalAuthorizationRuleMandantRestriction = aFinancialApprovalAuthorizationRuleMandantRestriction;
	}

	/**
	 * Gets restriction type.
	 *
	 * @return the restriction type
	 */
	public BCnFinancialApprovalAuthorizationRuleRestrictionType getRestrictionType() {
		return restrictionType;
	}

	/**
	 * Sets restriction type.
	 *
	 * @param aRestrictionType the restriction type
	 */
	public void setRestrictionType(BCnFinancialApprovalAuthorizationRuleRestrictionType aRestrictionType) {
		restrictionType = aRestrictionType;
	}

	/**
	 * Gets operator.
	 *
	 * @return the operator
	 */
	public BCnFinancialApprovalAuthorizationRuleOperator getOperator() {
		return operator;
	}

	/**
	 * Sets operator.
	 *
	 * @param aOperator the operator
	 */
	public void setOperator(BCnFinancialApprovalAuthorizationRuleOperator aOperator) {
		operator = aOperator;
	}

	/**
	 * Gets integer value.
	 *
	 * @return the integer value
	 */
	public Integer getIntegerValue() {
		return integerValue;
	}

	/**
	 * Sets integer value.
	 *
	 * @param aIntegerValue the integer value
	 */
	public void setIntegerValue(Integer aIntegerValue) {
		integerValue = aIntegerValue;
	}

	/**
	 * Gets decimal value.
	 *
	 * @return the decimal value
	 */
	public BigDecimal getDecimalValue() {
		return decimalValue;
	}

	/**
	 * Sets decimal value.
	 *
	 * @param aDecimalValue the decimal value
	 */
	public void setDecimalValue(BigDecimal aDecimalValue) {
		decimalValue = aDecimalValue;
	}

	/**
	 * Gets string value.
	 *
	 * @return the string value
	 */
	public String getStringValue() {
		return stringValue;
	}

	/**
	 * Sets string value.
	 *
	 * @param aStringValue the string value
	 */
	public void setStringValue(String aStringValue) {
		stringValue = aStringValue;
	}

	/**
	 * Gets logical value.
	 *
	 * @return the logical value
	 */
	public Boolean getLogicalValue() {
		return logicalValue;
	}

	/**
	 * Sets logical value.
	 *
	 * @param aLogicalValue the logical value
	 */
	public void setLogicalValue(Boolean aLogicalValue) {
		logicalValue = aLogicalValue;
	}

	/**
	 * @return effective value
	 */
	public Comparable<?> getEffectiveValue() {
		Comparable<?> value = Stream.of(
						getIntegerValue(),
						getDecimalValue(),
						getStringValue(),
						getLogicalValue())
				.filter(Objects::nonNull).findFirst()
				.orElse(null);
		return value;
	}
}
