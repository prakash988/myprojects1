package com.bcpraha.prj.psafs.dal.eo.car;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeState;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.car.BCcCarModelAttributeStateEnumUserType;
import com.bcpraha.prj.psafs.dal.common.car.BCcCarModelTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiMandantDependentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>Title: {@link BCcCarModelForGridEO}</p>
 * <p>Description: The car model for grid EO</p>
 * <p>Copyright: Copyright (c) 2018 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 573 $
 * @date 30.5.2018 17:59:58
 */

@Entity
@Table(name = BCcgMetadata.V_CAR_MODEL_FOR_GRID_ENTITY.ENTITY_NAME)
public class BCcCarModelForGridEO extends BCcCommonEO implements BCiMandantDependentEO {

	@Id
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LCA_CAR_MODEL_ENTITY.CAR_MODEL_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_CAR_MODEL_FOR_GRID_ENTITY.CAR_MODEL_ID_FIELD_NAME, unique = true)
	private BCcDataId carModelId;

	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = BCcgMetadata.V_CAR_MODEL_FOR_GRID_ENTITY.MANDANT_ID_FIELD_NAME, nullable = false, insertable = false, updatable = false)
	private BCcMandantEO mandant;

	@Column(name = BCcgMetadata.V_CAR_MODEL_FOR_GRID_ENTITY.YEAR_FIELD_NAME, insertable = false, updatable = false)
	private Integer year;

	@Column(name = BCcgMetadata.V_CAR_MODEL_FOR_GRID_ENTITY.CAR_MODEL_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String carModelCode;

	@Column(name = BCcgMetadata.V_CAR_MODEL_FOR_GRID_ENTITY.CAR_MODEL_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String carModelName;

	@Column(name = BCcgMetadata.V_CAR_MODEL_FOR_GRID_ENTITY.CAR_MODEL_DESCRIPTION_FIELD_NAME, insertable = false, updatable = false)
	private String carModelDescription;

	@Type(type = BCcCarModelTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_CAR_MODEL_FOR_GRID_ENTITY.CAR_MODEL_TYPE_FIELD_NAME, insertable = false, updatable = false)
	private BCnCarModelType carModelType;

	@Column(name = BCcgMetadata.V_CAR_MODEL_FOR_GRID_ENTITY.ACTIVE_FIELD_NAME, insertable = false, updatable = false)
	private boolean active;

	@Column(name = BCcgMetadata.V_CAR_MODEL_FOR_GRID_ENTITY.IS_USED_FIELD_NAME, insertable = false, updatable = false)
	private boolean isUsed;

	@Column(name = BCcgMetadata.V_CAR_MODEL_FOR_GRID_ENTITY.CAR_LINE_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String carLineCode;

	@Column(name = BCcgMetadata.V_CAR_MODEL_FOR_GRID_ENTITY.CAR_LINE_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String carLineName;

	@Column(name = BCcgMetadata.V_CAR_MODEL_FOR_GRID_ENTITY.BODY_CONDITION_FIELD_NAME, insertable = false, updatable = false)
	private String carBodyCondition;

	@Column(name = BCcgMetadata.V_CAR_MODEL_FOR_GRID_ENTITY.IS_BODY_CONDITION_INCLUDED_FIELD_NAME, insertable = false, updatable = false)
	private boolean isCarBodyConditionIncluded;

	@Column(name = BCcgMetadata.V_CAR_MODEL_FOR_GRID_ENTITY.DESIGN_CONDITION_FIELD_NAME, insertable = false, updatable = false)
	private String carDesignCondition;

	@Column(name = BCcgMetadata.V_CAR_MODEL_FOR_GRID_ENTITY.IS_DESIGN_CONDITION_INCLUDED_FIELD_NAME, insertable = false, updatable = false)
	private boolean isCarDesignConditionIncluded;

	@Column(name = BCcgMetadata.V_CAR_MODEL_FOR_GRID_ENTITY.ENGINE_CONDITION_FIELD_NAME, insertable = false, updatable = false)
	private String carEngineCondition;

	@Column(name = BCcgMetadata.V_CAR_MODEL_FOR_GRID_ENTITY.IS_ENGINE_CONDITION_INCLUDED_FIELD_NAME, insertable = false, updatable = false)
	private boolean isCarEngineConditionIncluded;

	@Column(name = BCcgMetadata.V_CAR_MODEL_FOR_GRID_ENTITY.GEAR_BOX_CONDITION_FIELD_NAME, insertable = false, updatable = false)
	private String carGearBoxCondition;

	@Column(name = BCcgMetadata.V_CAR_MODEL_FOR_GRID_ENTITY.IS_GEAR_BOX_CONDITION_INCLUDED_FIELD_NAME, insertable = false, updatable = false)
	private boolean isCarGearBoxConditionIncluded;

	@Column(name = BCcgMetadata.V_CAR_MODEL_FOR_GRID_ENTITY.COUNTRY_CONDITION_FIELD_NAME, insertable = false, updatable = false)
	private String countryCondition;

	@Column(name = BCcgMetadata.V_CAR_MODEL_FOR_GRID_ENTITY.IS_COUNTRY_CONDITION_INCLUDED_FIELD_NAME, insertable = false, updatable = false)
	private boolean isCountryConditionIncluded;

	@Column(name = BCcgMetadata.V_CAR_MODEL_FOR_GRID_ENTITY.CUSTOMER_SEGMENT_CONDITION_FIELD_NAME, insertable = false, updatable = false)
	private String customerSegmentCondition;

	@Column(name = BCcgMetadata.V_CAR_MODEL_FOR_GRID_ENTITY.IS_CUSTOMER_SEGMENT_CONDITION_INCLUDED_FIELD_NAME, insertable = false, updatable = false)
	private boolean isCustomerSegmentConditionIncluded;

	@Column(name = BCcgMetadata.V_CAR_MODEL_FOR_GRID_ENTITY.MODEL_YEAR_CONDITION_FIELD_NAME, insertable = false, updatable = false)
	private String carModelYearCondition;

	@Column(name = BCcgMetadata.V_CAR_MODEL_FOR_GRID_ENTITY.IS_MODEL_YEAR_CONDITION_INCLUDED_FIELD_NAME, insertable = false, updatable = false)
	private boolean isCarModelYearConditionIncluded;

	@Column(name = BCcgMetadata.V_CAR_MODEL_FOR_GRID_ENTITY.FUEL_TYPE_CONDITION_FIELD_NAME, insertable = false, updatable = false)
	private String carFuelTypeCondition;

	@Column(name = BCcgMetadata.V_CAR_MODEL_FOR_GRID_ENTITY.IS_FUEL_TYPE_CONDITION_INCLUDED_FIELD_NAME, insertable = false, updatable = false)
	private boolean isCarFuelTypeConditionIncluded;

	@Column(name = BCcgMetadata.V_CAR_MODEL_FOR_GRID_ENTITY.UTILIZATION_TYPE_CONDITION_FIELD_NAME, insertable = false, updatable = false)
	private String carUtilizationTypeCondition;

	@Column(name = BCcgMetadata.V_CAR_MODEL_FOR_GRID_ENTITY.IS_UTILIZATION_TYPE_CONDITION_INCLUDED_FIELD_NAME, insertable = false, updatable = false)
	private boolean isCarUtilizationTypeConditionIncluded;

	@Column(name = BCcgMetadata.V_CAR_MODEL_FOR_GRID_ENTITY.IS_SPECIFIC_CAR_MODEL_FIELD_NAME, insertable = false, updatable = false)
	private boolean isSpecificCarModel;

	@Type(type = BCcCarModelAttributeStateEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_CAR_MODEL_FOR_GRID_ENTITY.STATE_FIELD_NAME, insertable = false, updatable = false)
	private BCnCarModelAttributeState state;

	@Column(name = BCcgMetadata.V_CAR_MODEL_FOR_GRID_ENTITY.IS_SIGNIFICANT_FIELD_NAME, insertable = false, updatable = false)
	private Boolean significant;

	@Column(name = BCcgMetadata.V_CAR_MODEL_FOR_GRID_ENTITY.LCDV_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String lcdvCode;

	@Column(name = BCcgMetadata.V_CAR_MODEL_FOR_GRID_ENTITY.CREATED_BY_USER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String createdByUserName;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_CAR_MODEL_FOR_GRID_ENTITY.CREATED_AT_FIELD_NAME, insertable = false, updatable = false)
	private Date createdAt;

	@Column(name = BCcgMetadata.V_CAR_MODEL_FOR_GRID_ENTITY.CHANGED_BY_USER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String changedByUserName;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_CAR_MODEL_FOR_GRID_ENTITY.CHANGED_AT_FIELD_NAME, insertable = false, updatable = false)
	private Date changedAt;

	/**
	 * Constructs {@link BCcCarModelForGridEO}
	 */
	public BCcCarModelForGridEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getCarModelId();
	}

	/**
	 * @return the carModelId
	 */
	public BCcDataId getCarModelId() {
		return carModelId;
	}

	@Override
	public BCcMandantEO getMandant() {
		return mandant;
	}

	@Override
	public BCcDataId getMandantId() {
		if (mandant == null) {
			return null;
		}
		else {
			return mandant.getMandantId();
		}
	}

	/**
	 * @return the year
	 */
	public Integer getYear() {
		return year;
	}

	/**
	 * @return the car model set code
	 */
	public String getCarModelCode() {
		return carModelCode;
	}

	/**
	 * @return the car model set name
	 */
	public String getCarModelName() {
		return carModelName;
	}

	/**
	 * @return the car model set description
	 */
	public String getCarModelDescription() {
		return carModelDescription;
	}

	/**
	 * @return the car model type
	 */
	public BCnCarModelType getCarModelType() {
		return carModelType;
	}

	/**
	 * @return the isActive flag
	 */
	public boolean isActive() {
		return active;
	}

	/**
	 * @return the isUsed flag
	 */
	public boolean isUsed() {
		return isUsed;
	}

	/**
	 * @return the carLineCode
	 */
	public String getCarLineCode() {
		return carLineCode;
	}

	/**
	 * @return the carLineName
	 */
	public String getCarLineName() {
		return carLineName;
	}

	/**
	 * @return the carBodyCondition
	 */
	public String getCarBodyCondition() {
		return carBodyCondition;
	}

	/**
	 * @return the carBodyConditionIncluded flag
	 */
	public boolean isCarBodyConditionIncluded() {
		return isCarBodyConditionIncluded;
	}

	/**
	 * @return the carDesignCondition
	 */
	public String getCarDesignCondition() {
		return carDesignCondition;
	}

	/**
	 * @return the carDesignConditionIncluded flag
	 */
	public boolean isCarDesignConditionIncluded() {
		return isCarDesignConditionIncluded;
	}

	/**
	 * @return the carEngineCondition
	 */
	public String getCarEngineCondition() {
		return carEngineCondition;
	}

	/**
	 * @return the carEngineConditionIncluded flag
	 */
	public boolean isCarEngineConditionIncluded() {
		return isCarEngineConditionIncluded;
	}

	/**
	 * @return the carGearBoxCondition
	 */
	public String getCarGearBoxCondition() {
		return carGearBoxCondition;
	}

	/**
	 * @return the carGearBoxConditionIncluded flag
	 */
	public boolean isCarGearBoxConditionIncluded() {
		return isCarGearBoxConditionIncluded;
	}

	/**
	 * @return the countryCondition
	 */
	public String getCountryCondition() {
		return countryCondition;
	}

	/**
	 * @return the countryConditionIncluded flag
	 */
	public boolean isCountryConditionIncluded() {
		return isCountryConditionIncluded;
	}

	/**
	 * @return the customerSegmentCondition
	 */
	public String getCustomerSegmentCondition() {
		return customerSegmentCondition;
	}

	/**
	 * @return the customerSegmentConditionIncluded flag
	 */
	public boolean isCustomerSegmentConditionIncluded() {
		return isCustomerSegmentConditionIncluded;
	}

	/**
	 * @return the carModelYearCondition
	 */
	public String getCarModelYearCondition() {
		return carModelYearCondition;
	}

	/**
	 * @return the carModelYearConditionIncluded flag
	 */
	public boolean isCarModelYearConditionIncluded() {
		return isCarModelYearConditionIncluded;
	}

	/**
	 * @return the carFuelTypeCondition
	 */
	public String getCarFuelTypeCondition() {
		return carFuelTypeCondition;
	}

	/**
	 * @return the carFuelTypeConditionIncluded flag
	 */
	public boolean isCarFuelTypeConditionIncluded() {
		return isCarFuelTypeConditionIncluded;
	}

	/**
	 * @return the carUtilizationTypeCondition
	 */
	public String getCarUtilizationTypeCondition() {
		return carUtilizationTypeCondition;
	}

	/**
	 * @return the carUtilizationTypeConditionIncluded flag
	 */
	public boolean isCarUtilizationTypeConditionIncluded() {
		return isCarUtilizationTypeConditionIncluded;
	}

	/**
	 * @return the specific car model flag
	 */
	public boolean isSpecificCarModel() {
		return isSpecificCarModel;
	}

	/**
	 * Gets state
	 *
	 * @return state
	 */
	public BCnCarModelAttributeState getState() {
		return state;
	}

	/**
	 * Gets significant
	 *
	 * @return significant
	 */
	public Boolean getSignificant() {
		return significant;
	}

	/**
	 * @return the LCDV code
	 */
	public String getLcdvCode() {
		return lcdvCode;
	}

	/**
	 * @return the createdByUserName
	 */
	public String getCreatedByUserName() {
		return createdByUserName;
	}

	/**
	 * @return the createAt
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
