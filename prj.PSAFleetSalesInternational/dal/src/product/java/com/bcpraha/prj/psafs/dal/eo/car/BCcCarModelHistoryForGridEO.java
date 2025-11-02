package com.bcpraha.prj.psafs.dal.eo.car;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>Title: {@link BCcCarModelHistoryForGridEO}</p>
 * <p>Description: The car model history for grid EO</p>
 * <p>Copyright: Copyright (c) 2021 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 573 $
 * @date 23.5.2021 15:53:58
 */

@Entity
@Table(name = BCcgMetadata.V_CAR_MODEL_HISTORY_FOR_GRID_ENTITY.ENTITY_NAME)
public class BCcCarModelHistoryForGridEO extends BCcCommonEO {

	@Id
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LCA_CAR_MODEL_HISTORY_ENTITY.CAR_MODEL_HISTORY_ID_FIELD_NAME))
	@Column(name = BCcgMetadata.V_CAR_MODEL_HISTORY_FOR_GRID_ENTITY.CAR_MODEL_HISTORY_ID_FIELD_NAME, unique = true)
	private BCcDataId carModelHistoryId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LCA_CAR_MODEL_ENTITY.CAR_MODEL_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_CAR_MODEL_HISTORY_FOR_GRID_ENTITY.CAR_MODEL_ID_FIELD_NAME, unique = true)
	private BCcDataId carModelId;

	@Column(name = BCcgMetadata.V_CAR_MODEL_HISTORY_FOR_GRID_ENTITY.CAR_MODEL_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String carModelName;

	@Column(name = BCcgMetadata.V_CAR_MODEL_HISTORY_FOR_GRID_ENTITY.CAR_MODEL_DESCRIPTION_FIELD_NAME, insertable = false, updatable = false)
	private String carModelDescription;

	@Column(name = BCcgMetadata.V_CAR_MODEL_HISTORY_FOR_GRID_ENTITY.CAR_LINE_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String carLineCode;

	@Column(name = BCcgMetadata.V_CAR_MODEL_HISTORY_FOR_GRID_ENTITY.CAR_LINE_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String carLineName;

	@Column(name = BCcgMetadata.V_CAR_MODEL_HISTORY_FOR_GRID_ENTITY.BODY_CONDITION_FIELD_NAME, insertable = false, updatable = false)
	private String carBodyCondition;

	@Column(name = BCcgMetadata.V_CAR_MODEL_HISTORY_FOR_GRID_ENTITY.IS_BODY_CONDITION_INCLUDED_FIELD_NAME, insertable = false, updatable = false)
	private boolean isCarBodyConditionIncluded;

	@Column(name = BCcgMetadata.V_CAR_MODEL_HISTORY_FOR_GRID_ENTITY.DESIGN_CONDITION_FIELD_NAME, insertable = false, updatable = false)
	private String carDesignCondition;

	@Column(name = BCcgMetadata.V_CAR_MODEL_HISTORY_FOR_GRID_ENTITY.IS_DESIGN_CONDITION_INCLUDED_FIELD_NAME, insertable = false, updatable = false)
	private boolean isCarDesignConditionIncluded;

	@Column(name = BCcgMetadata.V_CAR_MODEL_HISTORY_FOR_GRID_ENTITY.ENGINE_CONDITION_FIELD_NAME, insertable = false, updatable = false)
	private String carEngineCondition;

	@Column(name = BCcgMetadata.V_CAR_MODEL_HISTORY_FOR_GRID_ENTITY.IS_ENGINE_CONDITION_INCLUDED_FIELD_NAME, insertable = false, updatable = false)
	private boolean isCarEngineConditionIncluded;

	@Column(name = BCcgMetadata.V_CAR_MODEL_HISTORY_FOR_GRID_ENTITY.GEAR_BOX_CONDITION_FIELD_NAME, insertable = false, updatable = false)
	private String carGearBoxCondition;

	@Column(name = BCcgMetadata.V_CAR_MODEL_HISTORY_FOR_GRID_ENTITY.IS_GEAR_BOX_CONDITION_INCLUDED_FIELD_NAME, insertable = false, updatable = false)
	private boolean isCarGearBoxConditionIncluded;

	@Column(name = BCcgMetadata.V_CAR_MODEL_HISTORY_FOR_GRID_ENTITY.COUNTRY_CONDITION_FIELD_NAME, insertable = false, updatable = false)
	private String countryCondition;

	@Column(name = BCcgMetadata.V_CAR_MODEL_HISTORY_FOR_GRID_ENTITY.IS_COUNTRY_CONDITION_INCLUDED_FIELD_NAME, insertable = false, updatable = false)
	private boolean isCountryConditionIncluded;

	@Column(name = BCcgMetadata.V_CAR_MODEL_HISTORY_FOR_GRID_ENTITY.CUSTOMER_SEGMENT_CONDITION_FIELD_NAME, insertable = false, updatable = false)
	private String customerSegmentCondition;

	@Column(name = BCcgMetadata.V_CAR_MODEL_HISTORY_FOR_GRID_ENTITY.IS_CUSTOMER_SEGMENT_CONDITION_INCLUDED_FIELD_NAME, insertable = false, updatable = false)
	private boolean isCustomerSegmentConditionIncluded;

	@Column(name = BCcgMetadata.V_CAR_MODEL_HISTORY_FOR_GRID_ENTITY.MODEL_YEAR_CONDITION_FIELD_NAME, insertable = false, updatable = false)
	private String carModelYearCondition;

	@Column(name = BCcgMetadata.V_CAR_MODEL_HISTORY_FOR_GRID_ENTITY.IS_MODEL_YEAR_CONDITION_INCLUDED_FIELD_NAME, insertable = false, updatable = false)
	private boolean isCarModelYearConditionIncluded;

	@Column(name = BCcgMetadata.V_CAR_MODEL_HISTORY_FOR_GRID_ENTITY.FUEL_TYPE_CONDITION_FIELD_NAME, insertable = false, updatable = false)
	private String carFuelTypeCondition;

	@Column(name = BCcgMetadata.V_CAR_MODEL_HISTORY_FOR_GRID_ENTITY.IS_FUEL_TYPE_CONDITION_INCLUDED_FIELD_NAME, insertable = false, updatable = false)
	private boolean isCarFuelTypeConditionIncluded;

	@Column(name = BCcgMetadata.V_CAR_MODEL_HISTORY_FOR_GRID_ENTITY.UTILIZATION_TYPE_CONDITION_FIELD_NAME, insertable = false, updatable = false)
	private String carUtilizationTypeCondition;

	@Column(name = BCcgMetadata.V_CAR_MODEL_HISTORY_FOR_GRID_ENTITY.IS_UTILIZATION_TYPE_CONDITION_INCLUDED_FIELD_NAME, insertable = false, updatable = false)
	private boolean isCarUtilizationTypeConditionIncluded;

	@Column(name = BCcgMetadata.V_CAR_MODEL_HISTORY_FOR_GRID_ENTITY.COMMERCIAL_CAR_MODEL_CONDITION_FIELD_NAME, insertable = false, updatable = false)
	private String commercialCarModelCondition;

	@Column(name = BCcgMetadata.V_CAR_MODEL_HISTORY_FOR_GRID_ENTITY.IS_COMMERCIAL_CAR_MODEL_CONDITION_INCLUDED_FIELD_NAME, insertable = false, updatable = false)
	private boolean isCommercialCarModelConditionIncluded;

	@Column(name = BCcgMetadata.V_CAR_MODEL_HISTORY_FOR_GRID_ENTITY.COMMERCIAL_CAR_MODEL_VERSION_CONDITION_FIELD_NAME, insertable = false, updatable = false)
	private String commercialCarModelVersionCondition;

	@Column(name = BCcgMetadata.V_CAR_MODEL_HISTORY_FOR_GRID_ENTITY.IS_COMMERCIAL_CAR_MODEL_VERSION_CONDITION_INCLUDED_FIELD_NAME, insertable = false, updatable = false)
	private boolean isCommercialCarModelVersionConditionIncluded;

	@Column(name = BCcgMetadata.V_CAR_MODEL_HISTORY_FOR_GRID_ENTITY.LOGISTIC_CAR_MODEL_VERSION_CONDITION_FIELD_NAME, insertable = false, updatable = false)
	private String logisticCarModelVersionCondition;

	@Column(name = BCcgMetadata.V_CAR_MODEL_HISTORY_FOR_GRID_ENTITY.IS_LOGISTIC_CAR_MODEL_VERSION_CONDITION_INCLUDED_FIELD_NAME, insertable = false, updatable = false)
	private boolean isLogisticCarModelVersionConditionIncluded;

	@Column(name = BCcgMetadata.V_CAR_MODEL_HISTORY_FOR_GRID_ENTITY.SERIE_CONDITION_FIELD_NAME, insertable = false, updatable = false)
	private String carSerieCondition;

	@Column(name = BCcgMetadata.V_CAR_MODEL_HISTORY_FOR_GRID_ENTITY.IS_SERIE_CONDITION_INCLUDED_FIELD_NAME, insertable = false, updatable = false)
	private boolean isCarSerieConditionIncluded;

	@Column(name = BCcgMetadata.V_CAR_MODEL_HISTORY_FOR_GRID_ENTITY.SPECIAL_SERIE_CONDITION_FIELD_NAME, insertable = false, updatable = false)
	private String carSpecialSerieCondition;

	@Column(name = BCcgMetadata.V_CAR_MODEL_HISTORY_FOR_GRID_ENTITY.IS_SPECIAL_SERIE_CONDITION_INCLUDED_FIELD_NAME, insertable = false, updatable = false)
	private boolean isCarSpecialSerieConditionIncluded;

	@Column(name = BCcgMetadata.V_CAR_MODEL_HISTORY_FOR_GRID_ENTITY.CHANGED_BY_USER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String changedByUserName;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_CAR_MODEL_HISTORY_FOR_GRID_ENTITY.CHANGED_AT_FIELD_NAME, insertable = false, updatable = false)
	private Date changedAt;

	/**
	 * Constructs {@link BCcCarModelHistoryForGridEO}
	 */
	public BCcCarModelHistoryForGridEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getCarModelHistoryId();
	}

	/**
	 * @return the carModelHistoryId
	 */
	public BCcDataId getCarModelHistoryId() {
		return carModelHistoryId;
	}

	/**
	 * @return the carModelId
	 */
	public BCcDataId getCarModelId() {
		return carModelId;
	}

	/**
	 * @return the carModelName
	 */
	public String getCarModelName() {
		return carModelName;
	}

	/**
	 * @return the carModelDescription
	 */
	public String getCarModelDescription() {
		return carModelDescription;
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
	 * @return the carBodyConditionIncluded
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
	 * @return the carDesignConditionIncluded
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
	 * @return the carEngineConditionIncluded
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
	 * @return the carGearBoxConditionIncluded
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
	 * @return the countryConditionIncluded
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
	 * @return the customerSegmentConditionIncluded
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
	 * @return the carModelYearConditionIncluded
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
	 * @return the carFuelTypeConditionIncluded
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
	 * @return the carUtilizationTypeConditionIncluded
	 */
	public boolean isCarUtilizationTypeConditionIncluded() {
		return isCarUtilizationTypeConditionIncluded;
	}

	/**
	 * Gets commercial car model condition.
	 *
	 * @return the commercial car model condition
	 */
	public String getCommercialCarModelCondition() {
		return commercialCarModelCondition;
	}

	/**
	 * Is commercial car model condition included boolean.
	 *
	 * @return the boolean
	 */
	public boolean isCommercialCarModelConditionIncluded() {
		return isCommercialCarModelConditionIncluded;
	}

	/**
	 * Gets commercial car model version condition.
	 *
	 * @return the commercial car model version condition
	 */
	public String getCommercialCarModelVersionCondition() {
		return commercialCarModelVersionCondition;
	}

	/**
	 * Is commercial car model version condition included boolean.
	 *
	 * @return the boolean
	 */
	public boolean isCommercialCarModelVersionConditionIncluded() {
		return isCommercialCarModelVersionConditionIncluded;
	}

	/**
	 * Gets logistic car model version condition.
	 *
	 * @return the logistic car model version condition
	 */
	public String getLogisticCarModelVersionCondition() {
		return logisticCarModelVersionCondition;
	}

	/**
	 * Is logistic car model version condition included boolean.
	 *
	 * @return the boolean
	 */
	public boolean isLogisticCarModelVersionConditionIncluded() {
		return isLogisticCarModelVersionConditionIncluded;
	}

	/**
	 * Gets car serie condition.
	 *
	 * @return the car serie condition
	 */
	public String getCarSerieCondition() {
		return carSerieCondition;
	}

	/**
	 * Is car serie condition included boolean.
	 *
	 * @return the boolean
	 */
	public boolean isCarSerieConditionIncluded() {
		return isCarSerieConditionIncluded;
	}

	/**
	 * Gets car special serie condition.
	 *
	 * @return the car special serie condition
	 */
	public String getCarSpecialSerieCondition() {
		return carSpecialSerieCondition;
	}

	/**
	 * Is car special serie condition included boolean.
	 *
	 * @return the boolean
	 */
	public boolean isCarSpecialSerieConditionIncluded() {
		return isCarSpecialSerieConditionIncluded;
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
