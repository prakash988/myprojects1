package com.bcpraha.prj.sdbp.dal.eo.planning.monetary;

import java.math.BigDecimal;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.sdbp.bl.common.common.BCnTrafficLight;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnDataSourceType;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionCarBrand;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionSalesType;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionVersionState;
import com.bcpraha.prj.sdbp.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdbp.dal.common.common.BCcTrafficLightEnumUserType;
import com.bcpraha.prj.sdbp.dal.common.planning.BCcDataSourceTypeEnumUserType;
import com.bcpraha.prj.sdbp.dal.common.planning.monetary.BCcPromoteActionCarBrandEnumUserType;
import com.bcpraha.prj.sdbp.dal.common.planning.monetary.BCcPromoteActionSalesTypeEnumUserType;
import com.bcpraha.prj.sdbp.dal.common.planning.monetary.BCcPromoteActionVersionStateEnumUserType;
import com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcPromoteActionForGridEO}
 * </p>
 * <p>
 * Description: Promote Action for Grid EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 29.07.2019 8:47
 */
@Entity
@Table(name = BCcgMetadata.V_PROMOTE_ACTION_FOR_GRID_ENTITY.ENTITY_NAME)
public class BCcPromoteActionForGridEO extends BCcCommonEO {

	@Id
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPA_PROMOTE_ACTION_ENTITY.PROMOTE_ACTION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PROMOTE_ACTION_FOR_GRID_ENTITY.PROMOTE_ACTION_ID_FIELD_NAME)
	private BCcDataId promoteActionId;

	@Column(name = BCcgMetadata.V_PROMOTE_ACTION_FOR_GRID_ENTITY.PROMOTE_ACTION_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String promoteActionCode;

	@Column(name = BCcgMetadata.V_PROMOTE_ACTION_FOR_GRID_ENTITY.PROMOTE_ACTION_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String promoteActionName;

	@Column(name = BCcgMetadata.V_PROMOTE_ACTION_FOR_GRID_ENTITY.YEAR_FIELD_NAME, insertable = false, updatable = false)
	private Integer year;

	@Type(type = BCcPromoteActionCarBrandEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_PROMOTE_ACTION_FOR_GRID_ENTITY.PROMOTE_ACTION_CAR_BRAND_FIELD_NAME)
	private BCnPromoteActionCarBrand promoteActionCarBrand;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LPA_PROMOTE_ACTION_TYPE_ENTITY.PROMOTE_ACTION_TYPE_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PROMOTE_ACTION_FOR_GRID_ENTITY.PROMOTE_ACTION_TYPE_ID_FIELD_NAME)
	private BCcDataId promoteActionTypeId;

	@Column(name = BCcgMetadata.V_PROMOTE_ACTION_FOR_GRID_ENTITY.PA_TYPE_GROUP_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String promoteActionTypeGroupName;

	@Column(name = BCcgMetadata.V_PROMOTE_ACTION_FOR_GRID_ENTITY.PROMOTE_ACTION_TYPE_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String promoteActionTypeName;

	@Type(type = BCcDataSourceTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_PROMOTE_ACTION_FOR_GRID_ENTITY.DATA_SOURCE_TYPE_FIELD_NAME, insertable = false, updatable = false)
	private BCnDataSourceType dataSourceType;

	@Type(type = BCcPromoteActionSalesTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_PROMOTE_ACTION_FOR_GRID_ENTITY.SALES_TYPE_FIELD_NAME, insertable = false, updatable = false)
	private BCnPromoteActionSalesType salesType;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPA_PROMOTE_ACTION_VERSION_ENTITY.PROMOTE_ACTION_VERSION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PROMOTE_ACTION_FOR_GRID_ENTITY.CURRENT_PA_VERSION_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId currentPromoteActionVersionId;

	@Column(name = BCcgMetadata.V_PROMOTE_ACTION_FOR_GRID_ENTITY.VERSION_NUMBER_FIELD_NAME, insertable = false, updatable = false)
	private Integer versionNumber;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_PROMOTE_ACTION_FOR_GRID_ENTITY.VALID_SINCE_FIELD_NAME, insertable = false, updatable = false)
	private Date validSince;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_PROMOTE_ACTION_FOR_GRID_ENTITY.VALID_UNTIL_FIELD_NAME, insertable = false, updatable = false)
	private Date validUntil;

	@Type(type = BCcPromoteActionVersionStateEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_PROMOTE_ACTION_FOR_GRID_ENTITY.PROMOTE_ACTION_VERSION_STATE_FIELD_NAME, insertable = false, updatable = false)
	private BCnPromoteActionVersionState promoteActionVersionState;

	@Column(name = BCcgMetadata.V_PROMOTE_ACTION_FOR_GRID_ENTITY.PUBLISHED_VERSION_NUMBER_FIELD_NAME, insertable = false, updatable = false)
	private Integer publishedVersionNumber;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_PROMOTE_ACTION_FOR_GRID_ENTITY.PUBLISHED_AT_FIELD_NAME, insertable = false, updatable = false)
	private Date publishedAt;

	@Column(name = BCcgMetadata.V_PROMOTE_ACTION_FOR_GRID_ENTITY.CC_STRUCTURE_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String customerCategoryStructureName;

	@Column(name = BCcgMetadata.V_PROMOTE_ACTION_FOR_GRID_ENTITY.CAR_MODEL_CODES_FIELD_NAME, insertable = false, updatable = false)
	private String carModelCodes;

	@Column(name = BCcgMetadata.V_PROMOTE_ACTION_FOR_GRID_ENTITY.CUSTOMER_CATEGORY_CODES_FIELD_NAME, insertable = false, updatable = false)
	private String customerCategoryCodes;

	@Column(name = BCcgMetadata.V_PROMOTE_ACTION_FOR_GRID_ENTITY.EXTERNAL_ACTION_NAMES_FIELD_NAME, insertable = false, updatable = false)
	private String externalActionNames;

	@Column(name = BCcgMetadata.V_PROMOTE_ACTION_FOR_GRID_ENTITY.PLANNED_AMOUNT_FIELD_NAME, insertable = false, updatable = false)
	private Integer plannedAmount;

	@Column(name = BCcgMetadata.V_PROMOTE_ACTION_FOR_GRID_ENTITY.ACTUAL_AMOUNT_FIELD_NAME, insertable = false, updatable = false)
	private Integer actualAmount;

	@Column(name = BCcgMetadata.V_PROMOTE_ACTION_FOR_GRID_ENTITY.PLANNED_BUDGET_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal plannedBudget;

	@Column(name = BCcgMetadata.V_PROMOTE_ACTION_FOR_GRID_ENTITY.ACTUAL_BUDGET_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal actualBudget;

	@Column(name = BCcgMetadata.V_PROMOTE_ACTION_FOR_GRID_ENTITY.PROGNOSIS_PLANNED_CAR_COUNT_FIELD_NAME, insertable = false, updatable = false)
	private Integer forecastWithPrognosisPlannedCarCount;

	@Column(name = BCcgMetadata.V_PROMOTE_ACTION_FOR_GRID_ENTITY.PROGNOSIS_ACTUAL_CAR_COUNT_FIELD_NAME, insertable = false, updatable = false)
	private Integer forecastWithPrognosisActualCarCount;

	@Column(name = BCcgMetadata.V_PROMOTE_ACTION_FOR_GRID_ENTITY.PROGNOSIS_CAR_EXPLOITATION_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal forecastWithPrognosisCarExploitation;

	@Column(name = BCcgMetadata.V_PROMOTE_ACTION_FOR_GRID_ENTITY.PROGNOSIS_DELTA_ACTUAL_CAR_CNT_FIELD_NAME, insertable = false, updatable = false)
	private Integer forecastWithPrognosisDeltaActualCarCount;

	@Type(type = BCcTrafficLightEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_PROMOTE_ACTION_FOR_GRID_ENTITY.PROGNOSIS_CAR_TRAFFIC_LIGHT_FIELD_NAME, insertable = false, updatable = false)
	private BCnTrafficLight forecastWithPrognosisCarTrafficLight;

	@Column(name = BCcgMetadata.V_PROMOTE_ACTION_FOR_GRID_ENTITY.PROGNOSIS_PLANNED_BUDGET_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal forecastWithPrognosisPlannedBudget;

	@Column(name = BCcgMetadata.V_PROMOTE_ACTION_FOR_GRID_ENTITY.PROGNOSIS_ACTUAL_AMOUNT_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal forecastWithPrognosisActualAmount;

	@Column(name = BCcgMetadata.V_PROMOTE_ACTION_FOR_GRID_ENTITY.PROGNOSIS_AMOUNT_EXPLOITATION_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal forecastWithPrognosisAmountExploitation;

	@Column(name = BCcgMetadata.V_PROMOTE_ACTION_FOR_GRID_ENTITY.PROGNOSIS_DELTA_ACTUAL_AMOUNT_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal forecastWithPrognosisDeltaActualAmount;

	@Type(type = BCcTrafficLightEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_PROMOTE_ACTION_FOR_GRID_ENTITY.PROGNOSIS_AMOUNT_TRAFFIC_LIGHT_FIELD_NAME, insertable = false, updatable = false)
	private BCnTrafficLight forecastWithPrognosisAmountTrafficLight;

	@Column(name = BCcgMetadata.V_PROMOTE_ACTION_FOR_GRID_ENTITY.CREATED_BY_USER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String createdByUserName;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_PROMOTE_ACTION_FOR_GRID_ENTITY.CREATED_AT_FIELD_NAME, insertable = false, updatable = false)
	private Date createdAt;

	@Column(name = BCcgMetadata.V_PROMOTE_ACTION_FOR_GRID_ENTITY.CHANGED_BY_USER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String changedByUserName;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_PROMOTE_ACTION_FOR_GRID_ENTITY.CHANGED_AT_FIELD_NAME, insertable = false, updatable = false)
	private Date changedAt;

	@Override
	protected Object getBusinessKey() {
		return getPromoteActionId();
	}

	/**
	 * @return the promoteActionId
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
	 * @return the promoteActionName
	 */
	public String getPromoteActionName() {
		return promoteActionName;
	}

	/**
	 * @return the year
	 */
	public Integer getYear() {
		return year;
	}

	/**
	 * @return the promoteActionCarBrand
	 */
	public BCnPromoteActionCarBrand getPromoteActionCarBrand() {
		return promoteActionCarBrand;
	}

	/**
	 * @return the promoteActionTypeId
	 */
	public BCcDataId getPromoteActionTypeId() {
		return promoteActionTypeId;
	}

	/**
	 * @return the promoteActionTypeGroupName
	 */
	public String getPromoteActionTypeGroupName() {
		return promoteActionTypeGroupName;
	}

	/**
	 * @return the promoteActionTypeName
	 */
	public String getPromoteActionTypeName() {
		return promoteActionTypeName;
	}

	/**
	 * @return the dataSourceType
	 */
	public BCnDataSourceType getDataSourceType() {
		return dataSourceType;
	}

	/**
	 * @return the salesType
	 */
	public BCnPromoteActionSalesType getSalesType() {
		return salesType;
	}

	/**
	 * @return the currentPromoteActionVersionId
	 */
	public BCcDataId getCurrentPromoteActionVersionId() {
		return currentPromoteActionVersionId;
	}

	/**
	 * @return the versionNumber
	 */
	public Integer getVersionNumber() {
		return versionNumber;
	}

	/**
	 * @return the validSince
	 */
	public Date getValidSince() {
		return validSince;
	}

	/**
	 * @return the validUntil
	 */
	public Date getValidUntil() {
		return validUntil;
	}

	/**
	 * @return the promoteActionVersionState
	 */
	public BCnPromoteActionVersionState getPromoteActionVersionState() {
		return promoteActionVersionState;
	}

	/**
	 * @return the publishedVersionNumber
	 */
	public Integer getPublishedVersionNumber() {
		return publishedVersionNumber;
	}

	/**
	 * @return the publishedAt
	 */
	public Date getPublishedAt() {
		return publishedAt;
	}

	/**
	 * @return the customerCategoryStructureName
	 */
	public String getCustomerCategoryStructureName() {
		return customerCategoryStructureName;
	}

	/**
	 * @return the carModelCodes
	 */
	public String getCarModelCodes() {
		return carModelCodes;
	}

	/**
	 * @return the customerCategoryCodes
	 */
	public String getCustomerCategoryCodes() {
		return customerCategoryCodes;
	}

	/**
	 * @return the externalActionNames
	 */
	public String getExternalActionNames() {
		return externalActionNames;
	}

	/**
	 * @return the plannedAmount
	 */
	public Integer getPlannedAmount() {
		return plannedAmount;
	}

	/**
	 * @return the actualAmount
	 */
	public Integer getActualAmount() {
		return actualAmount;
	}

	/**
	 * @return the plannedBudget
	 */
	public BigDecimal getPlannedBudget() {
		return plannedBudget;
	}

	/**
	 * @return the actualBudget
	 */
	public BigDecimal getActualBudget() {
		return actualBudget;
	}

	/**
	 * @return the forecastWithPrognosisPlannedCarCount
	 */
	public Integer getForecastWithPrognosisPlannedCarCount() {
		return forecastWithPrognosisPlannedCarCount;
	}

	/**
	 * @return the forecastWithPrognosisActualCarCount
	 */
	public Integer getForecastWithPrognosisActualCarCount() {
		return forecastWithPrognosisActualCarCount;
	}

	/**
	 * @return the forecastWithPrognosisCarExploitation
	 */
	public BigDecimal getForecastWithPrognosisCarExploitation() {
		return forecastWithPrognosisCarExploitation;
	}

	/**
	 * @return the forecastWithPrognosisDeltaActualCarCount
	 */
	public Integer getForecastWithPrognosisDeltaActualCarCount() {
		return forecastWithPrognosisDeltaActualCarCount;
	}

	/**
	 * @return the forecastWithPrognosisCarTrafficLight
	 */
	public BCnTrafficLight getForecastWithPrognosisCarTrafficLight() {
		return forecastWithPrognosisCarTrafficLight;
	}

	/**
	 * @return the forecastWithPrognosisPlannedBudget
	 */
	public BigDecimal getForecastWithPrognosisPlannedBudget() {
		return forecastWithPrognosisPlannedBudget;
	}

	/**
	 * @return the forecastWithPrognosisActualAmount
	 */
	public BigDecimal getForecastWithPrognosisActualAmount() {
		return forecastWithPrognosisActualAmount;
	}

	/**
	 * @return the forecastWithPrognosisAmountExploitation
	 */
	public BigDecimal getForecastWithPrognosisAmountExploitation() {
		return forecastWithPrognosisAmountExploitation;
	}

	/**
	 * @return the forecastWithPrognosisDeltaActualAmount
	 */
	public BigDecimal getForecastWithPrognosisDeltaActualAmount() {
		return forecastWithPrognosisDeltaActualAmount;
	}

	/**
	 * @return the forecastWithPrognosisAmountTrafficLight
	 */
	public BCnTrafficLight getForecastWithPrognosisAmountTrafficLight() {
		return forecastWithPrognosisAmountTrafficLight;
	}

	/**
	 * @return the createdByUserName
	 */
	public String getCreatedByUserName() {
		return createdByUserName;
	}

	/**
	 * @return the createdAt
	 */
	public Date getCreatedAt() {
		return createdAt;
	}

	/**
	 * @return the changedByUserName
	 */
	public String getChangedByUserName() {
		return changedByUserName;
	}

	/**
	 * @return the changedAt
	 */
	public Date getChangedAt() {
		return changedAt;
	}
}
