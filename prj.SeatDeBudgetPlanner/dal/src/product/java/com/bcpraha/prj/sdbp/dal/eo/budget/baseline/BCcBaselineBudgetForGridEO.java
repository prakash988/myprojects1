package com.bcpraha.prj.sdbp.dal.eo.budget.baseline;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.sdbp.bl.common.car.BCnCarBrand;
import com.bcpraha.prj.sdbp.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdbp.dal.common.car.BCcCarBrandEnumUserType;
import com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcBaselineBudgetForGridEO}
 * </p>
 * <p>
 * Description: Baseline budget for Grid EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 24.01.2021 19:25
 */
@Entity
@Table(name = BCcgMetadata.V_BASELINE_BUDGET_FOR_GRID_ENTITY.ENTITY_NAME)
public class BCcBaselineBudgetForGridEO extends BCcCommonEO {

	@Id
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DBU_BASELINE_BUDGET_ENTITY.BASELINE_BUDGET_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_BASELINE_BUDGET_FOR_GRID_ENTITY.BASELINE_BUDGET_ID_FIELD_NAME)
	private BCcDataId baselineBudgetId;

	@Column(name = BCcgMetadata.V_BASELINE_BUDGET_FOR_GRID_ENTITY.YEAR_FIELD_NAME, insertable = false, updatable = false)
	private Integer year;

	@Type(type = BCcCarBrandEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_BASELINE_BUDGET_FOR_GRID_ENTITY.CAR_BRAND_FIELD_NAME)
	private BCnCarBrand carBrand;

	@Column(name = BCcgMetadata.V_BASELINE_BUDGET_FOR_GRID_ENTITY.BASELINE_BUDGET_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String baselineBudgetName;

	@Column(name = BCcgMetadata.V_BASELINE_BUDGET_FOR_GRID_ENTITY.VERSION_NUMBER_FIELD_NAME, insertable = false, updatable = false)
	private Integer versionNumber;

	@Column(name = BCcgMetadata.V_BASELINE_BUDGET_FOR_GRID_ENTITY.DESCRIPTION_FIELD_NAME, insertable = false, updatable = false)
	private String description;

	@Column(name = BCcgMetadata.V_BASELINE_BUDGET_FOR_GRID_ENTITY.CREATED_BY_USER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String createdByUserName;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_BASELINE_BUDGET_FOR_GRID_ENTITY.CREATED_AT_FIELD_NAME, insertable = false, updatable = false)
	private Date createdAt;

	@Column(name = BCcgMetadata.V_BASELINE_BUDGET_FOR_GRID_ENTITY.CHANGED_BY_USER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String changedByUserName;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_BASELINE_BUDGET_FOR_GRID_ENTITY.CHANGED_AT_FIELD_NAME, insertable = false, updatable = false)
	private Date changedAt;

	@Override
	protected Object getBusinessKey() {
		return getBaselineBudgetId();
	}

	/**
	 * @return the baseline budget id
	 */
	public BCcDataId getBaselineBudgetId() {
		return baselineBudgetId;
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
	 * @return the forecast
	 */
	public String getBaselineBudgetName() {
		return baselineBudgetName;
	}

	/**
	 * @return the versionNumber
	 */
	public Integer getVersionNumber() {
		return versionNumber;
	}

	/**
	 * @return the description
	 */
	public String getDescription() {
		return description;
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
