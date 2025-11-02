package com.bcpraha.prj.sdbp.dal.eo.budget.analysis;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.sdbp.bl.common.budget.BCnBudgetAnalysisType;
import com.bcpraha.prj.sdbp.bl.common.budget.BCnBudgetAnalysisVisibilityType;
import com.bcpraha.prj.sdbp.bl.common.car.BCnCarBrand;
import com.bcpraha.prj.sdbp.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdbp.dal.common.budget.BCcBudgetAnalysisTypeEnumUserType;
import com.bcpraha.prj.sdbp.dal.common.budget.BCcBudgetAnalysisVisibilityTypeEnumUserType;
import com.bcpraha.prj.sdbp.dal.common.car.BCcCarBrandEnumUserType;
import com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcBudgetAnalysisForGridEO}
 * </p>
 * <p>
 * Description: Budget analysis for Grid EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 29.03.2021 08:35
 */
@Entity
@Table(name = BCcgMetadata.V_BUDGET_ANALYSIS_FOR_GRID_ENTITY.ENTITY_NAME)
public class BCcBudgetAnalysisForGridEO extends BCcCommonEO {

	@Id
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DBU_BUDGET_ANALYSIS_ENTITY.BUDGET_ANALYSIS_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_BUDGET_ANALYSIS_FOR_GRID_ENTITY.BUDGET_ANALYSIS_ID_FIELD_NAME)
	private BCcDataId budgetAnalysisId;

	@Column(name = BCcgMetadata.V_BUDGET_ANALYSIS_FOR_GRID_ENTITY.YEAR_FIELD_NAME, insertable = false, updatable = false)
	private Integer year;

	@Type(type = BCcCarBrandEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_BUDGET_ANALYSIS_FOR_GRID_ENTITY.CAR_BRAND_FIELD_NAME)
	private BCnCarBrand carBrand;

	@Type(type = BCcBudgetAnalysisTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_BUDGET_ANALYSIS_FOR_GRID_ENTITY.BUDGET_ANALYSIS_TYPE_FIELD_NAME)
	private BCnBudgetAnalysisType budgetAnalysisType;

	@Column(name = BCcgMetadata.V_BUDGET_ANALYSIS_FOR_GRID_ENTITY.BUDGET_ANALYSIS_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String budgetAnalysisName;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_BUDGET_ANALYSIS_FOR_GRID_ENTITY.VALID_SINCE_FIELD_NAME, insertable = false, updatable = false)
	private Date validSince;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_BUDGET_ANALYSIS_FOR_GRID_ENTITY.VALID_UNTIL_FIELD_NAME, insertable = false, updatable = false)
	private Date validUntil;

	@Type(type = BCcBudgetAnalysisVisibilityTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_BUDGET_ANALYSIS_FOR_GRID_ENTITY.VISIBILITY_TYPE_FIELD_NAME, insertable = false, updatable = false)
	private BCnBudgetAnalysisVisibilityType visibilityType;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_USER_ENTITY.USER_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_BUDGET_ANALYSIS_FOR_GRID_ENTITY.CREATED_BY_USER_ID_FIELD_NAME)
	private BCcDataId createdByUserId;

	@Column(name = BCcgMetadata.V_BUDGET_ANALYSIS_FOR_GRID_ENTITY.CREATED_BY_USER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String createdByUserName;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_BUDGET_ANALYSIS_FOR_GRID_ENTITY.CREATED_AT_FIELD_NAME, insertable = false, updatable = false)
	private Date createdAt;

	@Column(name = BCcgMetadata.V_BUDGET_ANALYSIS_FOR_GRID_ENTITY.CHANGED_BY_USER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String changedByUserName;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_BUDGET_ANALYSIS_FOR_GRID_ENTITY.CHANGED_AT_FIELD_NAME, insertable = false, updatable = false)
	private Date changedAt;

	@Override
	protected Object getBusinessKey() {
		return getBudgetAnalysisId();
	}

	/**
	 * @return the baseline budget id
	 */
	public BCcDataId getBudgetAnalysisId() {
		return budgetAnalysisId;
	}

	/**
	 * @return the year
	 */
	public Integer getYear() {
		return year;
	}

	/**
	 * @return the carBrand
	 */
	public BCnCarBrand getCarBrand() {
		return carBrand;
	}

	/**
	 * @return budget analysis type
	 */
	public BCnBudgetAnalysisType getBudgetAnalysisType() {
		return budgetAnalysisType;
	}

	/**
	 * @return the forecast
	 */
	public String getBudgetAnalysisName() {
		return budgetAnalysisName;
	}

	/**
	 * @return the valid since
	 */
	public Date getValidSince() {
		return validSince;
	}

	/**
	 * @return the valid until
	 */
	public Date getValidUntil() {
		return validUntil;
	}

	/**
	 * @return the visibility type
	 */
	public BCnBudgetAnalysisVisibilityType getVisibilityType() {
		return visibilityType;
	}

	/**
	 * @return the createdByUserId
	 */
	public BCcDataId getCreatedByUserId() {
		return createdByUserId;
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
