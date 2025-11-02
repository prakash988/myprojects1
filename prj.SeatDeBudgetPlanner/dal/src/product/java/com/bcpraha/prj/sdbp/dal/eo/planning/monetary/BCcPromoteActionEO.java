package com.bcpraha.prj.sdbp.dal.eo.planning.monetary;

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
import com.bcpraha.prj.sdbp.bl.common.planning.BCnDataSourceType;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionCarBrand;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionSalesType;
import com.bcpraha.prj.sdbp.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdbp.dal.common.planning.BCcDataSourceTypeEnumUserType;
import com.bcpraha.prj.sdbp.dal.common.planning.monetary.BCcPromoteActionCarBrandEnumUserType;
import com.bcpraha.prj.sdbp.dal.common.planning.monetary.BCcPromoteActionSalesTypeEnumUserType;
import com.bcpraha.prj.sdbp.dal.eo.budget.baseline.BCcBaselineBudgetEO;
import com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcPlanningYearEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.extsys.BCcExternalBankActionEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.extsys.BCcExternalIncentiveActionEO;
import com.bcpraha.prj.sdbp.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcPromoteActionEO}
 * </p>
 * <p>
 * Description: Promote action EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 26.07.2019 8:48
 */
@Entity
@Table(name = BCcgMetadata.DPA_PROMOTE_ACTION_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPA_PROMOTE_ACTION_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPA_PROMOTE_ACTION_ENTITY.SEQUENCE_NAME)
})
public class BCcPromoteActionEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPA_PROMOTE_ACTION_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPA_PROMOTE_ACTION_ENTITY.PROMOTE_ACTION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPA_PROMOTE_ACTION_ENTITY.PROMOTE_ACTION_ID_FIELD_NAME, nullable = BCcgMetadata.DPA_PROMOTE_ACTION_ENTITY.PROMOTE_ACTION_ID_NULLABLE, unique = true)
	private BCcDataId promoteActionId;

	@Nullable(BCcgMetadata.DPA_PROMOTE_ACTION_ENTITY.PROMOTE_ACTION_CODE_NULLABLE)
	@Size(max = BCcgMetadata.DPA_PROMOTE_ACTION_ENTITY.PROMOTE_ACTION_CODE_LENGTH)
	@Column(name = BCcgMetadata.DPA_PROMOTE_ACTION_ENTITY.PROMOTE_ACTION_CODE_FIELD_NAME, nullable = BCcgMetadata.DPA_PROMOTE_ACTION_ENTITY.PROMOTE_ACTION_CODE_NULLABLE, length = BCcgMetadata.DPA_PROMOTE_ACTION_ENTITY.PROMOTE_ACTION_CODE_LENGTH)
	private String promoteActionCode;

	@Nullable(BCcgMetadata.DPA_PROMOTE_ACTION_ENTITY.PROMOTE_ACTION_NAME_NULLABLE)
	@Size(max = BCcgMetadata.DPA_PROMOTE_ACTION_ENTITY.PROMOTE_ACTION_NAME_LENGTH)
	@Column(name = BCcgMetadata.DPA_PROMOTE_ACTION_ENTITY.PROMOTE_ACTION_NAME_FIELD_NAME, nullable = BCcgMetadata.DPA_PROMOTE_ACTION_ENTITY.PROMOTE_ACTION_NAME_NULLABLE, length = BCcgMetadata.DPA_PROMOTE_ACTION_ENTITY.PROMOTE_ACTION_NAME_LENGTH)
	private String promoteActionName;

	@Nullable(BCcgMetadata.DPA_PROMOTE_ACTION_ENTITY.PLANNING_YEAR_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPA_PROMOTE_ACTION_ENTITY.PLANNING_YEAR_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPA_PROMOTE_ACTION_ENTITY.PLANNING_YEAR_ID_FIELD_NAME, nullable = BCcgMetadata.DPA_PROMOTE_ACTION_ENTITY.PLANNING_YEAR_ID_NULLABLE)
	private BCcPlanningYearEO planningYear;

	@Nullable(BCcgMetadata.DPA_PROMOTE_ACTION_ENTITY.PROMOTE_ACTION_CAR_BRAND_NULLABLE)
	@Type(type = BCcPromoteActionCarBrandEnumUserType.PATH)
	@Column(name = BCcgMetadata.DPA_PROMOTE_ACTION_ENTITY.PROMOTE_ACTION_CAR_BRAND_FIELD_NAME, nullable = BCcgMetadata.DPA_PROMOTE_ACTION_ENTITY.PROMOTE_ACTION_CAR_BRAND_NULLABLE, length = BCcgMetadata.DPA_PROMOTE_ACTION_ENTITY.PROMOTE_ACTION_CAR_BRAND_LENGTH)
	private BCnPromoteActionCarBrand promoteActionCarBrand;

	@Nullable(BCcgMetadata.DPA_PROMOTE_ACTION_ENTITY.PROMOTE_ACTION_TYPE_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPA_PROMOTE_ACTION_ENTITY.PROMOTE_ACTION_TYPE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPA_PROMOTE_ACTION_ENTITY.PROMOTE_ACTION_TYPE_ID_FIELD_NAME, nullable = BCcgMetadata.DPA_PROMOTE_ACTION_ENTITY.PROMOTE_ACTION_TYPE_ID_NULLABLE)
	private BCcPromoteActionTypeEO promoteActionType;

	@Nullable(BCcgMetadata.DPA_PROMOTE_ACTION_ENTITY.DATA_SOURCE_TYPE_NULLABLE)
	@Type(type = BCcDataSourceTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DPA_PROMOTE_ACTION_ENTITY.DATA_SOURCE_TYPE_FIELD_NAME, nullable = BCcgMetadata.DPA_PROMOTE_ACTION_ENTITY.DATA_SOURCE_TYPE_NULLABLE, length = BCcgMetadata.DPA_PROMOTE_ACTION_ENTITY.DATA_SOURCE_TYPE_LENGTH)
	private BCnDataSourceType dataSourceType;

	@Nullable(BCcgMetadata.DPA_PROMOTE_ACTION_ENTITY.SALES_TYPE_NULLABLE)
	@Type(type = BCcPromoteActionSalesTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DPA_PROMOTE_ACTION_ENTITY.SALES_TYPE_FIELD_NAME, nullable = BCcgMetadata.DPA_PROMOTE_ACTION_ENTITY.SALES_TYPE_NULLABLE, length = BCcgMetadata.DPA_PROMOTE_ACTION_ENTITY.SALES_TYPE_LENGTH)
	private BCnPromoteActionSalesType salesType;

	@Nullable(BCcgMetadata.DPA_PROMOTE_ACTION_ENTITY.BASELINE_BUDGET_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPA_PROMOTE_ACTION_ENTITY.BASELINE_BUDGET_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPA_PROMOTE_ACTION_ENTITY.BASELINE_BUDGET_ID_FIELD_NAME, nullable = BCcgMetadata.DPA_PROMOTE_ACTION_ENTITY.BASELINE_BUDGET_ID_NULLABLE)
	private BCcBaselineBudgetEO baselineBudget;

	@Nullable(BCcgMetadata.DPA_PROMOTE_ACTION_ENTITY.CREATED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPA_PROMOTE_ACTION_ENTITY.CREATED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPA_PROMOTE_ACTION_ENTITY.CREATED_BY_FIELD_NAME, nullable = BCcgMetadata.DPA_PROMOTE_ACTION_ENTITY.CREATED_BY_NULLABLE)
	private BCcUserEO createdBy;

	@Nullable(BCcgMetadata.DPA_PROMOTE_ACTION_ENTITY.CREATED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPA_PROMOTE_ACTION_ENTITY.CREATED_AT_FIELD_NAME, nullable = BCcgMetadata.DPA_PROMOTE_ACTION_ENTITY.CREATED_AT_NULLABLE)
	private Date createdAt;

	@Nullable(BCcgMetadata.DPA_PROMOTE_ACTION_ENTITY.CHANGED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPA_PROMOTE_ACTION_ENTITY.CHANGED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPA_PROMOTE_ACTION_ENTITY.CHANGED_BY_FIELD_NAME, nullable = BCcgMetadata.DPA_PROMOTE_ACTION_ENTITY.CHANGED_BY_NULLABLE)
	private BCcUserEO changedBy;

	@Nullable(BCcgMetadata.DPA_PROMOTE_ACTION_ENTITY.CHANGED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPA_PROMOTE_ACTION_ENTITY.CHANGED_AT_FIELD_NAME, nullable = BCcgMetadata.DPA_PROMOTE_ACTION_ENTITY.CHANGED_AT_NULLABLE)
	private Date changedAt;

	@Nullable(BCcgMetadata.DPA_PROMOTE_ACTION_ENTITY.CURRENT_PA_VERSION_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPA_PROMOTE_ACTION_ENTITY.CURRENT_PA_VERSION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPA_PROMOTE_ACTION_ENTITY.CURRENT_PA_VERSION_ID_FIELD_NAME, nullable = BCcgMetadata.DPA_PROMOTE_ACTION_ENTITY.CURRENT_PA_VERSION_ID_NULLABLE)
	private BCcPromoteActionVersionEO currentPromoteActionVersion;

	@Nullable(BCcgMetadata.DPA_PROMOTE_ACTION_ENTITY.EXTERNAL_DATA_UPDATED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPA_PROMOTE_ACTION_ENTITY.EXTERNAL_DATA_UPDATED_AT_FIELD_NAME, nullable = BCcgMetadata.DPA_PROMOTE_ACTION_ENTITY.EXTERNAL_DATA_UPDATED_AT_NULLABLE)
	private Date externalDataUpdatedAt;

	@OneToMany(mappedBy = BCcgEntityMetadata.PROMOTE_ACTION_VERSION_EO.PROMOTE_ACTION, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcPromoteActionVersionEO> promoteActionVersionCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.EXTERNAL_INCENTIVE_ACTION_EO.PROMOTE_ACTION, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcExternalIncentiveActionEO> externalIncentiveActionCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.EXTERNAL_BANK_ACTION_EO.PROMOTE_ACTION, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcExternalBankActionEO> externalBankActionCollection = new ArrayList<>();

	/**
	 * Constructs {@link BCcPromoteActionEO}
	 */
	public BCcPromoteActionEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getPromoteActionId();
	}

	/**
	 * Gets promoteActionId
	 *
	 * @return promoteActionId
	 */
	public BCcDataId getPromoteActionId() {
		return promoteActionId;
	}

	/**
	 * @return the promoteActionCode
	 */
	public String getPromoteActionCode() {
		return promoteActionCode;
	}

	/**
	 * @param aPromoteActionCode the promoteActionCode
	 */
	public void setPromoteActionCode(String aPromoteActionCode) {
		promoteActionCode = aPromoteActionCode;
	}

	/**
	 * @return the promoteActionName
	 */
	public String getPromoteActionName() {
		return promoteActionName;
	}

	/**
	 * @param aPromoteActionName the promoteActionName
	 */
	public void setPromoteActionName(String aPromoteActionName) {
		promoteActionName = aPromoteActionName;
	}

	/**
	 * @return the planningYear
	 */
	public BCcPlanningYearEO getPlanningYear() {
		return planningYear;
	}

	/**
	 * @param aPlanningYear the planningYear
	 */
	public void setPlanningYear(BCcPlanningYearEO aPlanningYear) {
		planningYear = aPlanningYear;
	}

	/**
	 * @return the promoteActionCarBrand
	 */
	public BCnPromoteActionCarBrand getPromoteActionCarBrand() {
		return promoteActionCarBrand;
	}

	/**
	 * @param aPromoteActionCarBrand the promoteActionCarBrand
	 */
	public void setPromoteActionCarBrand(BCnPromoteActionCarBrand aPromoteActionCarBrand) {
		promoteActionCarBrand = aPromoteActionCarBrand;
	}

	/**
	 * @return the promoteActionType
	 */
	public BCcPromoteActionTypeEO getPromoteActionType() {
		return promoteActionType;
	}

	/**
	 * @param aPromoteActionType the promoteActionType
	 */
	public void setPromoteActionType(BCcPromoteActionTypeEO aPromoteActionType) {
		promoteActionType = aPromoteActionType;
	}

	/**
	 * @return the dataSourceType
	 */
	public BCnDataSourceType getDataSourceType() {
		return dataSourceType;
	}

	/**
	 * @param aDataSourceType the dataSourceType
	 */
	public void setDataSourceType(BCnDataSourceType aDataSourceType) {
		dataSourceType = aDataSourceType;
	}

	/**
	 * @return the salesType
	 */
	public BCnPromoteActionSalesType getSalesType() {
		return salesType;
	}

	/**
	 * @param aSalesType the salesType
	 */
	public void setSalesType(BCnPromoteActionSalesType aSalesType) {
		salesType = aSalesType;
	}

	/**
	 * @return baseline budget
	 */
	public BCcBaselineBudgetEO getBaselineBudget() {
		return baselineBudget;
	}

	/**
	 * @param aBaselineBudget baseline budget
	 */
	public void setBaselineBudget(BCcBaselineBudgetEO aBaselineBudget) {
		baselineBudget = aBaselineBudget;
	}

	/**
	 * @return the createdBy
	 */
	public BCcUserEO getCreatedBy() {
		return createdBy;
	}

	/**
	 * @param aCreatedBy the createdBy
	 */
	public void setCreatedBy(BCcUserEO aCreatedBy) {
		createdBy = aCreatedBy;
	}

	/**
	 * @return the createdAt
	 */
	public Date getCreatedAt() {
		return createdAt;
	}

	/**
	 * @param aCreatedAt the createdAt
	 */
	public void setCreatedAt(Date aCreatedAt) {
		createdAt = aCreatedAt;
	}

	/**
	 * @return the changedBy
	 */
	public BCcUserEO getChangedBy() {
		return changedBy;
	}

	/**
	 * @param aChangedBy the changedBy
	 */
	public void setChangedBy(BCcUserEO aChangedBy) {
		changedBy = aChangedBy;
	}

	/**
	 * @return the changedAt
	 */
	public Date getChangedAt() {
		return changedAt;
	}

	/**
	 * @param aChangedAt the changedAt
	 */
	public void setChangedAt(Date aChangedAt) {
		changedAt = aChangedAt;
	}

	/**
	 * @return the currentPromoteActionVersion
	 */
	public BCcPromoteActionVersionEO getCurrentPromoteActionVersion() {
		return currentPromoteActionVersion;
	}

	/**
	 * @param aCurrentPromoteActionVersion the currentPromoteActionVersion
	 */
	public void setCurrentPromoteActionVersion(BCcPromoteActionVersionEO aCurrentPromoteActionVersion) {
		currentPromoteActionVersion = aCurrentPromoteActionVersion;
	}

	/**
	 * @return the externalDataUpdatedAt
	 */
	public Date getExternalDataUpdatedAt() {
		return externalDataUpdatedAt;
	}

	/**
	 * @param aExternalDataUpdatedAt the externalDataUpdatedAt
	 */
	public void setExternalDataUpdatedAt(Date aExternalDataUpdatedAt) {
		externalDataUpdatedAt = aExternalDataUpdatedAt;
	}

	/**
	 * @return the promoteActionVersionCollection
	 */
	public Collection<BCcPromoteActionVersionEO> getPromoteActionVersionCollection() {
		return promoteActionVersionCollection;
	}

	/**
	 * @return the externalIncentiveActionCollection
	 */
	public Collection<BCcExternalIncentiveActionEO> getExternalIncentiveActionCollection() {
		return externalIncentiveActionCollection;
	}

	/**
	 * @return the externalBankActionCollection
	 */
	public Collection<BCcExternalBankActionEO> getExternalBankActionCollection() {
		return externalBankActionCollection;
	}
}
