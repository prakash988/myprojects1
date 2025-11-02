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
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalTypeCarUtilizationType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.finance.BCcFinancialApprovalTypeCarUtilizationTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiMarketMandantDependentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalTypeEO}
 * </p>
 * <p>
 * Description: Financial Approval Type EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 23.05.2022 3:54
 */
@Entity
@Table(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_ENTITY.SEQUENCE_NAME)
})
public class BCcFinancialApprovalTypeEO extends BCcCommonPersistentEO implements BCiMarketMandantDependentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_ENTITY.FINANCIAL_APPROVAL_TYPE_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_ENTITY.FINANCIAL_APPROVAL_TYPE_ID_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_ENTITY.FINANCIAL_APPROVAL_TYPE_ID_NULLABLE, unique = true)
	private BCcDataId financialApprovalTypeId;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_ENTITY.MARKET_MANDANT_ID_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	private BCcMarketMandantEO marketMandant;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_ENTITY.FINANCIAL_APPROVAL_TYPE_CODE_NULLABLE)
	@Size(max = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_ENTITY.FINANCIAL_APPROVAL_TYPE_CODE_LENGTH)
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_ENTITY.FINANCIAL_APPROVAL_TYPE_CODE_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_ENTITY.FINANCIAL_APPROVAL_TYPE_CODE_NULLABLE, length = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_ENTITY.FINANCIAL_APPROVAL_TYPE_CODE_LENGTH)
	private String financialApprovalTypeCode;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_ENTITY.FINANCIAL_APPROVAL_TYPE_NAME_NULLABLE)
	@Size(max = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_ENTITY.FINANCIAL_APPROVAL_TYPE_NAME_LENGTH)
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_ENTITY.FINANCIAL_APPROVAL_TYPE_NAME_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_ENTITY.FINANCIAL_APPROVAL_TYPE_ID_NULLABLE, length = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_ENTITY.FINANCIAL_APPROVAL_TYPE_NAME_LENGTH)
	private String financialApprovalTypeName;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_ENTITY.CAR_UTILIZATION_TYPE_NULLABLE)
	@Type(type = BCcFinancialApprovalTypeCarUtilizationTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_ENTITY.CAR_UTILIZATION_TYPE_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_ENTITY.CAR_UTILIZATION_TYPE_NULLABLE)
	private BCnFinancialApprovalTypeCarUtilizationType carUtilizationType;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_ENTITY.CREATED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_ENTITY.CREATED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_ENTITY.CREATED_BY_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_ENTITY.CREATED_BY_NULLABLE)
	private BCcUserEO createdBy;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_ENTITY.CREATED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_ENTITY.CREATED_AT_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_ENTITY.CREATED_AT_NULLABLE)
	private Date createdAt;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_ENTITY.CHANGED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_ENTITY.CHANGED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_ENTITY.CHANGED_BY_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_ENTITY.CHANGED_BY_NULLABLE)
	private BCcUserEO changedBy;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_ENTITY.CHANGED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_ENTITY.CHANGED_AT_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_ENTITY.CHANGED_AT_NULLABLE)
	private Date changedAt;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_ENTITY.CURRENT_FINANCIAL_APPROVAL_TYPE_VERSION_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_ENTITY.CURRENT_FINANCIAL_APPROVAL_TYPE_VERSION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_ENTITY.CURRENT_FINANCIAL_APPROVAL_TYPE_VERSION_ID_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_TYPE_ENTITY.CURRENT_FINANCIAL_APPROVAL_TYPE_VERSION_ID_NULLABLE)
	private BCcFinancialApprovalTypeVersionEO currentFinancialApprovalTypeVersion;

	@OneToMany(mappedBy = BCcgEntityMetadata.FINANCIAL_APPROVAL_TYPE_VERSION_EO.FINANCIAL_APPROVAL_TYPE, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcFinancialApprovalTypeVersionEO> financialApprovalTypeVersionCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.FINANCIAL_APPROVAL_TYPE_VERSION_EO.FINANCIAL_APPROVAL_TYPE, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcFinancialApprovalTypeCustomerCategoryEO> financialApprovalTypeCustomerCategoryCollection = new ArrayList<>();

	/**
	 * Constructs {@link BCcFinancialApprovalTypeEO}
	 */
	public BCcFinancialApprovalTypeEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getFinancialApprovalTypeId();
	}

	/**
	 * Gets financial approval type id.
	 *
	 * @return the financialApprovalTypeId
	 */
	public BCcDataId getFinancialApprovalTypeId() {
		return financialApprovalTypeId;
	}

	/**
	 * Gets market mandant.
	 *
	 * @return the market mandant
	 */
	public BCcMarketMandantEO getMarketMandant() {
		return marketMandant;
	}

	/**
	 * Sets market mandant.
	 *
	 * @param aMarketMandant the market mandant
	 */
	public void setMarketMandant(BCcMarketMandantEO aMarketMandant) {
		marketMandant = aMarketMandant;
	}

	/**
	 * Gets financial approval type code.
	 *
	 * @return the financial approval type code
	 */
	public String getFinancialApprovalTypeCode() {
		return financialApprovalTypeCode;
	}

	/**
	 * Sets financial approval type code.
	 *
	 * @param aFinancialApprovalTypeCode the financial approval type code
	 */
	public void setFinancialApprovalTypeCode(String aFinancialApprovalTypeCode) {
		financialApprovalTypeCode = aFinancialApprovalTypeCode;
	}

	/**
	 * @return the financialApprovalTypeName
	 */
	public String getFinancialApprovalTypeName() {
		return financialApprovalTypeName;
	}

	/**
	 * @param aFinancialApprovalTypeName the financialApprovalTypeName
	 */
	public void setFinancialApprovalTypeName(String aFinancialApprovalTypeName) {
		financialApprovalTypeName = aFinancialApprovalTypeName;
	}

	/**
	 * Gets car utilization type.
	 *
	 * @return the car utilization type
	 */
	public BCnFinancialApprovalTypeCarUtilizationType getCarUtilizationType() {
		return carUtilizationType;
	}

	/**
	 * Sets car utilization type.
	 *
	 * @param aCarUtilizationType the car utilization type
	 */
	public void setCarUtilizationType(BCnFinancialApprovalTypeCarUtilizationType aCarUtilizationType) {
		carUtilizationType = aCarUtilizationType;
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
	 * Gets current financial approval type version.
	 *
	 * @return the current financial approval type version
	 */
	public BCcFinancialApprovalTypeVersionEO getCurrentFinancialApprovalTypeVersion() {
		return currentFinancialApprovalTypeVersion;
	}

	/**
	 * Sets current financial approval type version.
	 *
	 * @param aCurrentFinancialApprovalTypeVersion the current financial approval type version
	 */
	public void setCurrentFinancialApprovalTypeVersion(BCcFinancialApprovalTypeVersionEO aCurrentFinancialApprovalTypeVersion) {
		currentFinancialApprovalTypeVersion = aCurrentFinancialApprovalTypeVersion;
	}

	/**
	 * @return version
	 */
	public Collection<BCcFinancialApprovalTypeVersionEO> getFinancialApprovalTypeVersionCollection() {
		return financialApprovalTypeVersionCollection;
	}

	/**
	 * @return categories
	 */
	public Collection<BCcFinancialApprovalTypeCustomerCategoryEO> getFinancialApprovalTypeCustomerCategoryCollection() {
		return financialApprovalTypeCustomerCategoryCollection;
	}
}
