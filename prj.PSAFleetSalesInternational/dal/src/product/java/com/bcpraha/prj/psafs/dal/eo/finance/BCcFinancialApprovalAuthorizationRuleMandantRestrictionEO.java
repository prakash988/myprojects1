package com.bcpraha.prj.psafs.dal.eo.finance;

import java.util.ArrayList;
import java.util.Collection;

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
import com.bcpraha.prj.psafs.bl.common.car.BCnCarUtilizationType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.car.BCcCarUtilizationTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalAuthorizationRuleMandantRestrictionEO}
 * </p>
 * <p>
 * Description: Financial Approval Authorization Rule Mandant Restriction EO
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
@Table(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_MANDANT_RESTRICT_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_MANDANT_RESTRICT_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_MANDANT_RESTRICT_ENTITY.SEQUENCE_NAME)
})
public class BCcFinancialApprovalAuthorizationRuleMandantRestrictionEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_MANDANT_RESTRICT_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_MANDANT_RESTRICT_ENTITY.FINANCIAL_APPROVAL_AUTHORIZATION_RULE_MANDANT_RESTRICTION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_MANDANT_RESTRICT_ENTITY.FINANCIAL_APPROVAL_AUTHORIZATION_RULE_MANDANT_RESTRICTION_ID_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_MANDANT_RESTRICT_ENTITY.FINANCIAL_APPROVAL_AUTHORIZATION_RULE_MANDANT_RESTRICTION_ID_NULLABLE, unique = true)
	private BCcDataId financialApprovalAuthorizationRuleMandantRestrictionId;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_MANDANT_RESTRICT_ENTITY.FINANCIAL_APPROVAL_AUTHORIZATION_RULE_VERSION_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_MANDANT_RESTRICT_ENTITY.FINANCIAL_APPROVAL_AUTHORIZATION_RULE_VERSION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_MANDANT_RESTRICT_ENTITY.FINANCIAL_APPROVAL_AUTHORIZATION_RULE_VERSION_ID_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_MANDANT_RESTRICT_ENTITY.FINANCIAL_APPROVAL_AUTHORIZATION_RULE_VERSION_ID_NULLABLE)
	private BCcFinancialApprovalAuthorizationRuleVersionEO financialApprovalAuthorizationRuleVersion;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_MANDANT_RESTRICT_ENTITY.MANDANT_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_MANDANT_RESTRICT_ENTITY.MANDANT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_MANDANT_RESTRICT_ENTITY.MANDANT_ID_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_MANDANT_RESTRICT_ENTITY.MANDANT_ID_NULLABLE)
	private BCcMandantEO mandant;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_MANDANT_RESTRICT_ENTITY.CAR_UTILIZATION_TYPE_NULLABLE)
	@Type(type = BCcCarUtilizationTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_MANDANT_RESTRICT_ENTITY.CAR_UTILIZATION_TYPE_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_MANDANT_RESTRICT_ENTITY.CAR_UTILIZATION_TYPE_NULLABLE)
	private BCnCarUtilizationType carUtilizationType;

	@OneToMany(mappedBy = BCcgEntityMetadata.FINANCIAL_APPROVAL_AUTHORIZATION_RULE_RESTRICTION_EO.FINANCIAL_APPROVAL_AUTHORIZATION_RULE_MANDANT_RESTRICTION, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcFinancialApprovalAuthorizationRuleRestrictionEO> financialApprovalAuthorizationRuleRestrictionCollection = new ArrayList<>();

	@Override
	protected Object getBusinessKey() {
		return getFinancialApprovalAuthorizationRuleMandantRestrictionId();
	}

	/**
	 * Gets financial approval authorization rule mandant restriction id.
	 *
	 * @return the financial approval authorization rule mandant restriction id
	 */
	public BCcDataId getFinancialApprovalAuthorizationRuleMandantRestrictionId() {
		return financialApprovalAuthorizationRuleMandantRestrictionId;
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
	 * Gets mandant.
	 *
	 * @return the mandant
	 */
	public BCcMandantEO getMandant() {
		return mandant;
	}

	/**
	 * Sets mandant.
	 *
	 * @param aMandant the mandant
	 */
	public void setMandant(BCcMandantEO aMandant) {
		mandant = aMandant;
	}

	/**
	 * Gets car utilization type.
	 *
	 * @return the car utilization type
	 */
	public BCnCarUtilizationType getCarUtilizationType() {
		return carUtilizationType;
	}

	/**
	 * Sets car utilization type.
	 *
	 * @param aCarUtilizationType the car utilization type
	 */
	public void setCarUtilizationType(BCnCarUtilizationType aCarUtilizationType) {
		carUtilizationType = aCarUtilizationType;
	}

	/**
	 * Gets financial approval authorization rule restriction collection.
	 *
	 * @return financial approval authorization rule restriction EO
	 */
	public Collection<BCcFinancialApprovalAuthorizationRuleRestrictionEO> getFinancialApprovalAuthorizationRuleRestrictionCollection() {
		return financialApprovalAuthorizationRuleRestrictionCollection;
	}

}
