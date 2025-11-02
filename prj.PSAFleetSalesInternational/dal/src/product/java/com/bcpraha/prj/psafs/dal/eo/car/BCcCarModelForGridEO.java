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
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeState;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelDefinitionType;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelType;
import com.bcpraha.prj.psafs.bl.common.system.BCnDataOriginType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.car.BCcCarModelAttributeStateEnumUserType;
import com.bcpraha.prj.psafs.dal.common.car.BCcCarModelDefinitionTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.common.car.BCcCarModelTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.common.system.BCcDataOriginTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.common.system.BCcMandantEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>Title: {@link BCcCarModelForGridEO}</p>
 * <p>Description: The car model for grid EO</p>
 * <p>Copyright: Copyright (c) 2018 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @version $Rev : 573 $
 * @date 30.5.2018 17:59:58
 */
@Entity
@Table(name = BCcgMetadata.V_CAR_MODEL_FOR_GRID_ENTITY.ENTITY_NAME)
public class BCcCarModelForGridEO extends BCcCommonEO {

	@Id
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LCA_CAR_MODEL_ENTITY.CAR_MODEL_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_CAR_MODEL_FOR_GRID_ENTITY.CAR_MODEL_ID_FIELD_NAME, unique = true)
	private BCcDataId carModelId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_MARKET_ENTITY.MARKET_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_CAR_MODEL_FOR_GRID_ENTITY.MARKET_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId marketId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_MANDANT_ENTITY.MANDANT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_CAR_MODEL_FOR_GRID_ENTITY.MANDANT_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId mandantId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_MARKET_MANDANT_ENTITY.MARKET_MANDANT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_CAR_MODEL_FOR_GRID_ENTITY.MARKET_MANDANT_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId marketMandantId;

	@Column(name = BCcgMetadata.V_CAR_MODEL_FOR_GRID_ENTITY.MARKET_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String marketName;

	@Type(type = BCcMandantEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_CAR_MODEL_FOR_GRID_ENTITY.MANDANT_CODE_FIELD_NAME, nullable = false, insertable = false, updatable = false)
	private BCnMandant mandant;

	@Type(type = BCcDataOriginTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_CAR_MODEL_FOR_GRID_ENTITY.ORIGIN_TYPE_FIELD_NAME, nullable = false, insertable = false, updatable = false)
	private BCnDataOriginType originType;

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

	@Type(type = BCcCarModelDefinitionTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_CAR_MODEL_FOR_GRID_ENTITY.CAR_MODEL_DEFINITION_TYPE_FIELD_NAME, insertable = false, updatable = false)
	private BCnCarModelDefinitionType carModelDefinitionType;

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

	@Column(name = BCcgMetadata.V_CAR_MODEL_FOR_GRID_ENTITY.COMMERCIAL_CAR_MODEL_CONDITION_FIELD_NAME, insertable = false, updatable = false)
	private String commercialCarModelCondition;

	@Column(name = BCcgMetadata.V_CAR_MODEL_FOR_GRID_ENTITY.IS_COMMERCIAL_CAR_MODEL_CONDITION_INCLUDED_FIELD_NAME, insertable = false, updatable = false)
	private boolean isCommercialCarModelConditionIncluded;

	@Column(name = BCcgMetadata.V_CAR_MODEL_FOR_GRID_ENTITY.COMMERCIAL_CAR_MODEL_VERSION_CONDITION_FIELD_NAME, insertable = false, updatable = false)
	private String commercialCarModelVersionCondition;

	@Column(name = BCcgMetadata.V_CAR_MODEL_FOR_GRID_ENTITY.IS_COMMERCIAL_CAR_MODEL_VERSION_CONDITION_INCLUDED_FIELD_NAME, insertable = false, updatable = false)
	private boolean isCommercialCarModelVersionConditionIncluded;

	@Column(name = BCcgMetadata.V_CAR_MODEL_FOR_GRID_ENTITY.LOGISTIC_CAR_MODEL_VERSION_CONDITION_FIELD_NAME, insertable = false, updatable = false)
	private String logisticCarModelVersionCondition;

	@Column(name = BCcgMetadata.V_CAR_MODEL_FOR_GRID_ENTITY.IS_LOGISTIC_CAR_MODEL_VERSION_CONDITION_INCLUDED_FIELD_NAME, insertable = false, updatable = false)
	private boolean isLogisticCarModelVersionConditionIncluded;

	@Column(name = BCcgMetadata.V_CAR_MODEL_FOR_GRID_ENTITY.SERIE_CONDITION_FIELD_NAME, insertable = false, updatable = false)
	private String carSerieCondition;

	@Column(name = BCcgMetadata.V_CAR_MODEL_FOR_GRID_ENTITY.IS_SERIE_CONDITION_INCLUDED_FIELD_NAME, insertable = false, updatable = false)
	private boolean isCarSerieConditionIncluded;

	@Column(name = BCcgMetadata.V_CAR_MODEL_FOR_GRID_ENTITY.SPECIAL_SERIE_CONDITION_FIELD_NAME, insertable = false, updatable = false)
	private String carSpecialSerieCondition;

	@Column(name = BCcgMetadata.V_CAR_MODEL_FOR_GRID_ENTITY.IS_SPECIAL_SERIE_CONDITION_INCLUDED_FIELD_NAME, insertable = false, updatable = false)
	private boolean isCarSpecialSerieConditionIncluded;

	@Column(name = BCcgMetadata.V_CAR_MODEL_FOR_GRID_ENTITY.IS_SPECIFIC_CAR_MODEL_FIELD_NAME, insertable = false, updatable = false)
	private boolean isSpecificCarModel;

	@Type(type = BCcCarModelAttributeStateEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_CAR_MODEL_FOR_GRID_ENTITY.STATE_FIELD_NAME, insertable = false, updatable = false)
	private BCnCarModelAttributeState state;

	@Column(name = BCcgMetadata.V_CAR_MODEL_FOR_GRID_ENTITY.IS_SIGNIFICANT_FIELD_NAME, insertable = false, updatable = false)
	private Boolean significant;

	@Column(name = BCcgMetadata.V_CAR_MODEL_FOR_GRID_ENTITY.CAR_MODEL_VERSION_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String carModelVersionCode;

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
	 * Gets car model id.
	 *
	 * @return the car model id
	 */
	public BCcDataId getCarModelId() {
		return carModelId;
	}

	/**
	 * Gets market id.
	 *
	 * @return the market id
	 */
	public BCcDataId getMarketId() {
		return marketId;
	}

	/**
	 * Gets mandant id.
	 *
	 * @return the mandant id
	 */
	public BCcDataId getMandantId() {
		return mandantId;
	}

	/**
	 * Gets market mandant id.
	 *
	 * @return the market mandant id
	 */
	public BCcDataId getMarketMandantId() {
		return marketMandantId;
	}

	/**
	 * Gets market name.
	 *
	 * @return the market name
	 */
	public String getMarketName() {
		return marketName;
	}

	/**
	 * Gets mandant.
	 *
	 * @return the mandant
	 */
	public BCnMandant getMandant() {
		return mandant;
	}

	/**
	 * Gets origin type.
	 *
	 * @return the origin type
	 */
	public BCnDataOriginType getOriginType() {
		return originType;
	}

	/**
	 * Gets year.
	 *
	 * @return the year
	 */
	public Integer getYear() {
		return year;
	}

	/**
	 * Gets car model code.
	 *
	 * @return the car model code
	 */
	public String getCarModelCode() {
		return carModelCode;
	}

	/**
	 * Gets car model name.
	 *
	 * @return the car model name
	 */
	public String getCarModelName() {
		return carModelName;
	}

	/**
	 * Gets car model description.
	 *
	 * @return the car model description
	 */
	public String getCarModelDescription() {
		return carModelDescription;
	}

	/**
	 * Gets car model type.
	 *
	 * @return the car model type
	 */
	public BCnCarModelType getCarModelType() {
		return carModelType;
	}

	/**
	 * Gets car model definition type.
	 *
	 * @return the car model definition type
	 */
	public BCnCarModelDefinitionType getCarModelDefinitionType() {
		return carModelDefinitionType;
	}

	/**
	 * Is active boolean.
	 *
	 * @return the boolean
	 */
	public boolean isActive() {
		return active;
	}

	/**
	 * Is used boolean.
	 *
	 * @return the boolean
	 */
	public boolean isUsed() {
		return isUsed;
	}

	/**
	 * Gets car line code.
	 *
	 * @return the car line code
	 */
	public String getCarLineCode() {
		return carLineCode;
	}

	/**
	 * Gets car line name.
	 *
	 * @return the car line name
	 */
	public String getCarLineName() {
		return carLineName;
	}

	/**
	 * Gets car body condition.
	 *
	 * @return the car body condition
	 */
	public String getCarBodyCondition() {
		return carBodyCondition;
	}

	/**
	 * Is car body condition included boolean.
	 *
	 * @return the boolean
	 */
	public boolean isCarBodyConditionIncluded() {
		return isCarBodyConditionIncluded;
	}

	/**
	 * Gets car design condition.
	 *
	 * @return the car design condition
	 */
	public String getCarDesignCondition() {
		return carDesignCondition;
	}

	/**
	 * Is car design condition included boolean.
	 *
	 * @return the boolean
	 */
	public boolean isCarDesignConditionIncluded() {
		return isCarDesignConditionIncluded;
	}

	/**
	 * Gets car engine condition.
	 *
	 * @return the car engine condition
	 */
	public String getCarEngineCondition() {
		return carEngineCondition;
	}

	/**
	 * Is car engine condition included boolean.
	 *
	 * @return the boolean
	 */
	public boolean isCarEngineConditionIncluded() {
		return isCarEngineConditionIncluded;
	}

	/**
	 * Gets car gear box condition.
	 *
	 * @return the car gear box condition
	 */
	public String getCarGearBoxCondition() {
		return carGearBoxCondition;
	}

	/**
	 * Is car gear box condition included boolean.
	 *
	 * @return the boolean
	 */
	public boolean isCarGearBoxConditionIncluded() {
		return isCarGearBoxConditionIncluded;
	}

	/**
	 * Gets country condition.
	 *
	 * @return the country condition
	 */
	public String getCountryCondition() {
		return countryCondition;
	}

	/**
	 * Is country condition included boolean.
	 *
	 * @return the boolean
	 */
	public boolean isCountryConditionIncluded() {
		return isCountryConditionIncluded;
	}

	/**
	 * Gets customer segment condition.
	 *
	 * @return the customer segment condition
	 */
	public String getCustomerSegmentCondition() {
		return customerSegmentCondition;
	}

	/**
	 * Is customer segment condition included boolean.
	 *
	 * @return the boolean
	 */
	public boolean isCustomerSegmentConditionIncluded() {
		return isCustomerSegmentConditionIncluded;
	}

	/**
	 * Gets car model year condition.
	 *
	 * @return the car model year condition
	 */
	public String getCarModelYearCondition() {
		return carModelYearCondition;
	}

	/**
	 * Is car model year condition included boolean.
	 *
	 * @return the boolean
	 */
	public boolean isCarModelYearConditionIncluded() {
		return isCarModelYearConditionIncluded;
	}

	/**
	 * Gets car fuel type condition.
	 *
	 * @return the car fuel type condition
	 */
	public String getCarFuelTypeCondition() {
		return carFuelTypeCondition;
	}

	/**
	 * Is car fuel type condition included boolean.
	 *
	 * @return the boolean
	 */
	public boolean isCarFuelTypeConditionIncluded() {
		return isCarFuelTypeConditionIncluded;
	}

	/**
	 * Gets car utilization type condition.
	 *
	 * @return the car utilization type condition
	 */
	public String getCarUtilizationTypeCondition() {
		return carUtilizationTypeCondition;
	}

	/**
	 * Is car utilization type condition included boolean.
	 *
	 * @return the boolean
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
	 * Is specific car model boolean.
	 *
	 * @return the boolean
	 */
	public boolean isSpecificCarModel() {
		return isSpecificCarModel;
	}

	/**
	 * Gets state.
	 *
	 * @return the state
	 */
	public BCnCarModelAttributeState getState() {
		return state;
	}

	/**
	 * Gets significant.
	 *
	 * @return the significant
	 */
	public Boolean getSignificant() {
		return significant;
	}

	/**
	 * Gets lcdv code.
	 *
	 * @return the lcdv code
	 */
	public String getCarModelVersionCode() {
		return carModelVersionCode;
	}

	/**
	 * Gets created by user name.
	 *
	 * @return the created by user name
	 */
	public String getCreatedByUserName() {
		return createdByUserName;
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
	 * Gets changed by user name.
	 *
	 * @return the changed by user name
	 */
	public String getChangedByUserName() {
		return changedByUserName;
	}

	/**
	 * Gets changed at.
	 *
	 * @return the changed at
	 */
	public Date getChangedAt() {
		return changedAt;
	}
}
