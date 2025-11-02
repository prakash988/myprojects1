package com.bcpraha.prj.psafs.dal.eo.car;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.validation.constraints.Size;

import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCalculatedCarModelAttributeConditionsEO}
 * </p>
 * <p>
 * Description: The calculated car model attribute conditions EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 133 $
 * @date 2.2.2021 16:40:58
 */

@Entity
@Table(name = BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.ENTITY_NAME)
public class BCcCalculatedCarModelAttributeConditionsEO extends BCcCommonPersistentEO {

	@Id
	@Nullable(BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.CAR_MODEL_ID_NULLABLE)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.CAR_MODEL_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.CAR_MODEL_ID_FIELD_NAME, nullable = BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.CAR_MODEL_ID_NULLABLE, unique = true)
	private BCcDataId carModelId;

	@Nullable(BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.CAR_MODEL_ID_NULLABLE)
	@OneToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.CAR_MODEL_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.CAR_MODEL_ID_FIELD_NAME, nullable = BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.CAR_MODEL_ID_NULLABLE, insertable = false, updatable = false)
	private BCcCarModelEO carModel;

	@Nullable(BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.CAR_LINE_CODE_NULLABLE)
	@Size(max = BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.CAR_LINE_CODE_LENGTH)
	@Column(name = BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.CAR_LINE_CODE_FIELD_NAME, nullable = BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.CAR_LINE_CODE_NULLABLE, length = BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.CAR_LINE_CODE_LENGTH)
	private String carLineCode;

	@Nullable(BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.CAR_LINE_NAME_NULLABLE)
	@Size(max = BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.CAR_LINE_NAME_LENGTH)
	@Column(name = BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.CAR_LINE_NAME_FIELD_NAME, nullable = BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.CAR_LINE_NAME_NULLABLE, length = BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.CAR_LINE_NAME_LENGTH)
	private String carLineName;

	@Nullable(BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.BODY_CONDITION_NULLABLE)
	@Size(max = BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.BODY_CONDITION_LENGTH)
	@Column(name = BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.BODY_CONDITION_FIELD_NAME, nullable = BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.BODY_CONDITION_NULLABLE, length = BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.BODY_CONDITION_LENGTH)
	private String bodyCondition;

	@Nullable(BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.IS_BODY_CONDITION_INCLUDED_NULLABLE)
	@Column(name = BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.IS_BODY_CONDITION_INCLUDED_FIELD_NAME, nullable = BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.IS_BODY_CONDITION_INCLUDED_NULLABLE)
	private boolean isBodyConditionIncluded;

	@Nullable(BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.DESIGN_CONDITION_NULLABLE)
	@Size(max = BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.DESIGN_CONDITION_LENGTH)
	@Column(name = BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.DESIGN_CONDITION_FIELD_NAME, nullable = BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.DESIGN_CONDITION_NULLABLE, length = BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.DESIGN_CONDITION_LENGTH)
	private String designCondition;

	@Nullable(BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.IS_DESIGN_CONDITION_INCLUDED_NULLABLE)
	@Column(name = BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.IS_DESIGN_CONDITION_INCLUDED_FIELD_NAME, nullable = BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.IS_DESIGN_CONDITION_INCLUDED_NULLABLE)
	private boolean isDesignConditionIncluded;

	@Nullable(BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.ENGINE_CONDITION_NULLABLE)
	@Size(max = BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.ENGINE_CONDITION_LENGTH)
	@Column(name = BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.ENGINE_CONDITION_FIELD_NAME, nullable = BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.ENGINE_CONDITION_NULLABLE, length = BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.ENGINE_CONDITION_LENGTH)
	private String engineCondition;

	@Nullable(BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.IS_ENGINE_CONDITION_INCLUDED_NULLABLE)
	@Column(name = BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.IS_ENGINE_CONDITION_INCLUDED_FIELD_NAME, nullable = BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.IS_ENGINE_CONDITION_INCLUDED_NULLABLE)
	private boolean isEngineConditionIncluded;

	@Nullable(BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.GEAR_BOX_CONDITION_NULLABLE)
	@Size(max = BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.GEAR_BOX_CONDITION_LENGTH)
	@Column(name = BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.GEAR_BOX_CONDITION_FIELD_NAME, nullable = BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.GEAR_BOX_CONDITION_NULLABLE, length = BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.GEAR_BOX_CONDITION_LENGTH)
	private String gearBoxCondition;

	@Nullable(BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.IS_GEAR_BOX_CONDITION_INCLUDED_NULLABLE)
	@Column(name = BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.IS_GEAR_BOX_CONDITION_INCLUDED_FIELD_NAME, nullable = BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.IS_GEAR_BOX_CONDITION_INCLUDED_NULLABLE)
	private boolean isGearBoxConditionIncluded;

	@Nullable(BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.COUNTRY_CONDITION_NULLABLE)
	@Size(max = BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.COUNTRY_CONDITION_LENGTH)
	@Column(name = BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.COUNTRY_CONDITION_FIELD_NAME, nullable = BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.COUNTRY_CONDITION_NULLABLE, length = BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.COUNTRY_CONDITION_LENGTH)
	private String countryCondition;

	@Nullable(BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.IS_COUNTRY_CONDITION_INCLUDED_NULLABLE)
	@Column(name = BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.IS_COUNTRY_CONDITION_INCLUDED_FIELD_NAME, nullable = BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.IS_COUNTRY_CONDITION_INCLUDED_NULLABLE)
	private boolean isCountryConditionIncluded;

	@Nullable(BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.CUSTOMER_SEGMENT_CONDITION_NULLABLE)
	@Size(max = BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.CUSTOMER_SEGMENT_CONDITION_LENGTH)
	@Column(name = BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.CUSTOMER_SEGMENT_CONDITION_FIELD_NAME, nullable = BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.CUSTOMER_SEGMENT_CONDITION_NULLABLE, length = BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.CUSTOMER_SEGMENT_CONDITION_LENGTH)
	private String customerSegmentCondition;

	@Nullable(BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.IS_CUSTOMER_SEGMENT_CONDITION_INCLUDED_NULLABLE)
	@Column(name = BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.IS_CUSTOMER_SEGMENT_CONDITION_INCLUDED_FIELD_NAME, nullable = BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.IS_CUSTOMER_SEGMENT_CONDITION_INCLUDED_NULLABLE)
	private boolean isCustomerSegmentConditionIncluded;

	@Nullable(BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.MODEL_YEAR_CONDITION_NULLABLE)
	@Size(max = BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.MODEL_YEAR_CONDITION_LENGTH)
	@Column(name = BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.MODEL_YEAR_CONDITION_FIELD_NAME, nullable = BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.MODEL_YEAR_CONDITION_NULLABLE, length = BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.MODEL_YEAR_CONDITION_LENGTH)
	private String modelYearCondition;

	@Nullable(BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.IS_MODEL_YEAR_CONDITION_INCLUDED_NULLABLE)
	@Column(name = BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.IS_MODEL_YEAR_CONDITION_INCLUDED_FIELD_NAME, nullable = BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.IS_MODEL_YEAR_CONDITION_INCLUDED_NULLABLE)
	private boolean isModelYearConditionIncluded;

	@Nullable(BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.FUEL_TYPE_CONDITION_NULLABLE)
	@Size(max = BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.FUEL_TYPE_CONDITION_LENGTH)
	@Column(name = BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.FUEL_TYPE_CONDITION_FIELD_NAME, nullable = BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.FUEL_TYPE_CONDITION_NULLABLE, length = BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.FUEL_TYPE_CONDITION_LENGTH)
	private String fuelTypeCondition;

	@Nullable(BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.IS_FUEL_TYPE_CONDITION_INCLUDED_NULLABLE)
	@Column(name = BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.IS_FUEL_TYPE_CONDITION_INCLUDED_FIELD_NAME, nullable = BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.IS_FUEL_TYPE_CONDITION_INCLUDED_NULLABLE)
	private boolean isFuelTypeConditionIncluded;

	@Nullable(BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.UTILIZATION_TYPE_CONDITION_NULLABLE)
	@Size(max = BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.UTILIZATION_TYPE_CONDITION_LENGTH)
	@Column(name = BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.UTILIZATION_TYPE_CONDITION_FIELD_NAME, nullable = BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.UTILIZATION_TYPE_CONDITION_NULLABLE, length = BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.UTILIZATION_TYPE_CONDITION_LENGTH)
	private String utilizationTypeCondition;

	@Nullable(BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.IS_UTILIZATION_TYPE_CONDITION_INCLUDED_NULLABLE)
	@Column(name = BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.IS_UTILIZATION_TYPE_CONDITION_INCLUDED_FIELD_NAME, nullable = BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.IS_UTILIZATION_TYPE_CONDITION_INCLUDED_NULLABLE)
	private boolean isUtilizationTypeConditionIncluded;

	@Nullable(BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.COMMERCIAL_CAR_MODEL_CONDITION_NULLABLE)
	@Size(max = BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.COMMERCIAL_CAR_MODEL_CONDITION_LENGTH)
	@Column(name = BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.COMMERCIAL_CAR_MODEL_CONDITION_FIELD_NAME, nullable = BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.COMMERCIAL_CAR_MODEL_CONDITION_NULLABLE, length = BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.COMMERCIAL_CAR_MODEL_CONDITION_LENGTH)
	private String commercialCarModelCondition;

	@Nullable(BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.IS_COMMERCIAL_CAR_MODEL_CONDITION_INCLUDED_NULLABLE)
	@Column(name = BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.IS_COMMERCIAL_CAR_MODEL_CONDITION_INCLUDED_FIELD_NAME, nullable = BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.IS_COMMERCIAL_CAR_MODEL_CONDITION_INCLUDED_NULLABLE)
	private boolean isCommercialCarModelConditionIncluded;

	@Nullable(BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.COMMERCIAL_CAR_MODEL_VERSION_CONDITION_NULLABLE)
	@Size(max = BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.COMMERCIAL_CAR_MODEL_VERSION_CONDITION_LENGTH)
	@Column(name = BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.COMMERCIAL_CAR_MODEL_VERSION_CONDITION_FIELD_NAME, nullable = BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.COMMERCIAL_CAR_MODEL_VERSION_CONDITION_NULLABLE, length = BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.COMMERCIAL_CAR_MODEL_VERSION_CONDITION_LENGTH)
	private String commercialCarModelVersionCondition;

	@Nullable(BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.IS_COMMERCIAL_CAR_MODEL_VERSION_CONDITION_INCLUDED_NULLABLE)
	@Column(name = BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.IS_COMMERCIAL_CAR_MODEL_VERSION_CONDITION_INCLUDED_FIELD_NAME, nullable = BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.IS_COMMERCIAL_CAR_MODEL_VERSION_CONDITION_INCLUDED_NULLABLE)
	private boolean isCommercialCarModelVersionConditionIncluded;

	@Nullable(BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.LOGISTIC_CAR_MODEL_VERSION_CONDITION_NULLABLE)
	@Size(max = BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.LOGISTIC_CAR_MODEL_VERSION_CONDITION_LENGTH)
	@Column(name = BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.LOGISTIC_CAR_MODEL_VERSION_CONDITION_FIELD_NAME, nullable = BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.LOGISTIC_CAR_MODEL_VERSION_CONDITION_NULLABLE, length = BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.LOGISTIC_CAR_MODEL_VERSION_CONDITION_LENGTH)
	private String logisticCarModelVersionCondition;

	@Nullable(BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.IS_LOGISTIC_CAR_MODEL_VERSION_CONDITION_INCLUDED_NULLABLE)
	@Column(name = BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.IS_LOGISTIC_CAR_MODEL_VERSION_CONDITION_INCLUDED_FIELD_NAME, nullable = BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.IS_LOGISTIC_CAR_MODEL_VERSION_CONDITION_INCLUDED_NULLABLE)
	private boolean isLogisticCarModelVersionConditionIncluded;

	@Nullable(BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.SERIE_CONDITION_NULLABLE)
	@Size(max = BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.SERIE_CONDITION_LENGTH)
	@Column(name = BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.SERIE_CONDITION_FIELD_NAME, nullable = BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.SERIE_CONDITION_NULLABLE, length = BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.SERIE_CONDITION_LENGTH)
	private String serieCondition;

	@Nullable(BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.IS_SERIE_CONDITION_INCLUDED_NULLABLE)
	@Column(name = BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.IS_SERIE_CONDITION_INCLUDED_FIELD_NAME, nullable = BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.IS_SERIE_CONDITION_INCLUDED_NULLABLE)
	private boolean isSerieConditionIncluded;

	@Nullable(BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.SPECIAL_SERIE_CONDITION_NULLABLE)
	@Size(max = BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.SPECIAL_SERIE_CONDITION_LENGTH)
	@Column(name = BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.SPECIAL_SERIE_CONDITION_FIELD_NAME, nullable = BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.SPECIAL_SERIE_CONDITION_NULLABLE, length = BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.SPECIAL_SERIE_CONDITION_LENGTH)
	private String specialSerieCondition;

	@Nullable(BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.IS_SPECIAL_SERIE_CONDITION_INCLUDED_NULLABLE)
	@Column(name = BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.IS_SPECIAL_SERIE_CONDITION_INCLUDED_FIELD_NAME, nullable = BCcgMetadata.LCA_CALCULATED_CAR_MODEL_ATTRIBUTE_CONDITIONS_ENTITY.IS_SPECIAL_SERIE_CONDITION_INCLUDED_NULLABLE)
	private boolean isSpecialSerieConditionIncluded;

	/**
	 * Constructs {@link BCcCalculatedCarModelAttributeConditionsEO}
	 */
	public BCcCalculatedCarModelAttributeConditionsEO() {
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

	/**
	 * @return the carModel
	 */
	public BCcCarModelEO getCarModel() {
		return carModel;
	}

	/**
	 * @param aCarModel the carModel
	 */
	public void setCarModel(BCcCarModelEO aCarModel) {
		carModel = aCarModel;
		carModelId = aCarModel == null ? null : aCarModel.getCarModelId();
	}

	/**
	 * @return the carLineCode
	 */
	public String getCarLineCode() {
		return carLineCode;
	}

	/**
	 * @param aCarLineCode the carLineCode
	 */
	public void setCarLineCode(String aCarLineCode) {
		carLineCode = aCarLineCode;
	}

	/**
	 * @return the carLineName
	 */
	public String getCarLineName() {
		return carLineName;
	}

	/**
	 * @param aCarLineName the carLineName
	 */
	public void setCarLineName(String aCarLineName) {
		carLineName = aCarLineName;
	}

	/**
	 * @return the bodyCondition
	 */
	public String getBodyCondition() {
		return bodyCondition;
	}

	/**
	 * @param aBodyCondition the bodyCondition
	 */
	public void setBodyCondition(String aBodyCondition) {
		bodyCondition = aBodyCondition;
	}

	/**
	 * @return the bodyConditionIncluded
	 */
	public boolean isBodyConditionIncluded() {
		return isBodyConditionIncluded;
	}

	/**
	 * @param aBodyConditionIncluded the bodyConditionIncluded
	 */
	public void setBodyConditionIncluded(boolean aBodyConditionIncluded) {
		isBodyConditionIncluded = aBodyConditionIncluded;
	}

	/**
	 * @return the designCondition
	 */
	public String getDesignCondition() {
		return designCondition;
	}

	/**
	 * @param aDesignCondition the designCondition
	 */
	public void setDesignCondition(String aDesignCondition) {
		designCondition = aDesignCondition;
	}

	/**
	 * @return the designConditionIncluded
	 */
	public boolean isDesignConditionIncluded() {
		return isDesignConditionIncluded;
	}

	/**
	 * @param aDesignConditionIncluded the designConditionIncluded
	 */
	public void setDesignConditionIncluded(boolean aDesignConditionIncluded) {
		isDesignConditionIncluded = aDesignConditionIncluded;
	}

	/**
	 * @return the engineCondition
	 */
	public String getEngineCondition() {
		return engineCondition;
	}

	/**
	 * @param aEngineCondition the engineCondition
	 */
	public void setEngineCondition(String aEngineCondition) {
		engineCondition = aEngineCondition;
	}

	/**
	 * @return the engineConditionIncluded
	 */
	public boolean isEngineConditionIncluded() {
		return isEngineConditionIncluded;
	}

	/**
	 * @param aEngineConditionIncluded the engineConditionIncluded
	 */
	public void setEngineConditionIncluded(boolean aEngineConditionIncluded) {
		isEngineConditionIncluded = aEngineConditionIncluded;
	}

	/**
	 * @return the gearBoxCondition
	 */
	public String getGearBoxCondition() {
		return gearBoxCondition;
	}

	/**
	 * @param aGearBoxCondition the gearBoxCondition
	 */
	public void setGearBoxCondition(String aGearBoxCondition) {
		gearBoxCondition = aGearBoxCondition;
	}

	/**
	 * @return the gearBoxConditionIncluded
	 */
	public boolean isGearBoxConditionIncluded() {
		return isGearBoxConditionIncluded;
	}

	/**
	 * @param aGearBoxConditionIncluded the gearBoxConditionIncluded
	 */
	public void setGearBoxConditionIncluded(boolean aGearBoxConditionIncluded) {
		isGearBoxConditionIncluded = aGearBoxConditionIncluded;
	}

	/**
	 * @return the countryCondition
	 */
	public String getCountryCondition() {
		return countryCondition;
	}

	/**
	 * @param aCountryCondition the countryCondition
	 */
	public void setCountryCondition(String aCountryCondition) {
		countryCondition = aCountryCondition;
	}

	/**
	 * @return the countryConditionIncluded
	 */
	public boolean isCountryConditionIncluded() {
		return isCountryConditionIncluded;
	}

	/**
	 * @param aCountryConditionIncluded the countryConditionIncluded
	 */
	public void setCountryConditionIncluded(boolean aCountryConditionIncluded) {
		isCountryConditionIncluded = aCountryConditionIncluded;
	}

	/**
	 * @return the customerSegmentCondition
	 */
	public String getCustomerSegmentCondition() {
		return customerSegmentCondition;
	}

	/**
	 * @param aCustomerSegmentCondition the customerSegmentCondition
	 */
	public void setCustomerSegmentCondition(String aCustomerSegmentCondition) {
		customerSegmentCondition = aCustomerSegmentCondition;
	}

	/**
	 * @return the customerSegmentConditionIncluded
	 */
	public boolean isCustomerSegmentConditionIncluded() {
		return isCustomerSegmentConditionIncluded;
	}

	/**
	 * @param aCustomerSegmentConditionIncluded the customerSegmentConditionIncluded
	 */
	public void setCustomerSegmentConditionIncluded(boolean aCustomerSegmentConditionIncluded) {
		isCustomerSegmentConditionIncluded = aCustomerSegmentConditionIncluded;
	}

	/**
	 * @return the modelYearCondition
	 */
	public String getModelYearCondition() {
		return modelYearCondition;
	}

	/**
	 * @param aModelYearCondition the modelYearCondition
	 */
	public void setModelYearCondition(String aModelYearCondition) {
		modelYearCondition = aModelYearCondition;
	}

	/**
	 * @return the modelYearConditionIncluded
	 */
	public boolean isModelYearConditionIncluded() {
		return isModelYearConditionIncluded;
	}

	/**
	 * @param aModelYearConditionIncluded the modelYearConditionIncluded
	 */
	public void setModelYearConditionIncluded(boolean aModelYearConditionIncluded) {
		isModelYearConditionIncluded = aModelYearConditionIncluded;
	}

	/**
	 * @return the fuelTypeCondition
	 */
	public String getFuelTypeCondition() {
		return fuelTypeCondition;
	}

	/**
	 * @param aFuelTypeCondition the fuelTypeCondition
	 */
	public void setFuelTypeCondition(String aFuelTypeCondition) {
		fuelTypeCondition = aFuelTypeCondition;
	}

	/**
	 * @return the fuelTypeConditionIncluded
	 */
	public boolean isFuelTypeConditionIncluded() {
		return isFuelTypeConditionIncluded;
	}

	/**
	 * @param aFuelTypeConditionIncluded the fuelTypeConditionIncluded
	 */
	public void setFuelTypeConditionIncluded(boolean aFuelTypeConditionIncluded) {
		isFuelTypeConditionIncluded = aFuelTypeConditionIncluded;
	}

	/**
	 * @return the utilizationTypeCondition
	 */
	public String getUtilizationTypeCondition() {
		return utilizationTypeCondition;
	}

	/**
	 * @param aUtilizationTypeCondition the utilizationTypeCondition
	 */
	public void setUtilizationTypeCondition(String aUtilizationTypeCondition) {
		utilizationTypeCondition = aUtilizationTypeCondition;
	}

	/**
	 * @return the utilizationTypeConditionIncluded
	 */
	public boolean isUtilizationTypeConditionIncluded() {
		return isUtilizationTypeConditionIncluded;
	}

	/**
	 * @param aUtilizationTypeConditionIncluded the utilizationTypeConditionIncluded
	 */
	public void setUtilizationTypeConditionIncluded(boolean aUtilizationTypeConditionIncluded) {
		isUtilizationTypeConditionIncluded = aUtilizationTypeConditionIncluded;
	}

	/**
	 * @return the commercialCarModelCondition
	 */
	public String getCommercialCarModelCondition() {
		return commercialCarModelCondition;
	}

	/**
	 * @param aCommercialCarModelCondition the commercialCarModelCondition
	 */
	public void setCommercialCarModelCondition(String aCommercialCarModelCondition) {
		commercialCarModelCondition = aCommercialCarModelCondition;
	}

	/**
	 * @return the commercialCarModelConditionIncluded
	 */
	public boolean isCommercialCarModelConditionIncluded() {
		return isCommercialCarModelConditionIncluded;
	}

	/**
	 * @param aCommercialCarModelConditionIncluded the commercialCarModelConditionIncluded
	 */
	public void setCommercialCarModelConditionIncluded(boolean aCommercialCarModelConditionIncluded) {
		isCommercialCarModelConditionIncluded = aCommercialCarModelConditionIncluded;
	}

	/**
	 * @return the commercialCarModelVersionCondition
	 */
	public String getCommercialCarModelVersionCondition() {
		return commercialCarModelVersionCondition;
	}

	/**
	 * @param aCommercialCarModelVersionCondition the commercialCarModelVersionCondition
	 */
	public void setCommercialCarModelVersionCondition(String aCommercialCarModelVersionCondition) {
		commercialCarModelVersionCondition = aCommercialCarModelVersionCondition;
	}

	/**
	 * @return the commercialCarModelVersionConditionIncluded
	 */
	public boolean isCommercialCarModelVersionConditionIncluded() {
		return isCommercialCarModelVersionConditionIncluded;
	}

	/**
	 * @param aCommercialCarModelVersionConditionIncluded the commercialCarModelVersionConditionIncluded
	 */
	public void setCommercialCarModelVersionConditionIncluded(boolean aCommercialCarModelVersionConditionIncluded) {
		isCommercialCarModelVersionConditionIncluded = aCommercialCarModelVersionConditionIncluded;
	}

	/**
	 * @return the logisticCarModelVersionCondition
	 */
	public String getLogisticCarModelVersionCondition() {
		return logisticCarModelVersionCondition;
	}

	/**
	 * @param aLogisticCarModelVersionCondition the logisticCarModelVersionCondition
	 */
	public void setLogisticCarModelVersionCondition(String aLogisticCarModelVersionCondition) {
		logisticCarModelVersionCondition = aLogisticCarModelVersionCondition;
	}

	/**
	 * @return the logisticCarModelVersionConditionIncluded
	 */
	public boolean isLogisticCarModelVersionConditionIncluded() {
		return isLogisticCarModelVersionConditionIncluded;
	}

	/**
	 * @param aLogisticCarModelVersionConditionIncluded the logisticCarModelVersionConditionIncluded
	 */
	public void setLogisticCarModelVersionConditionIncluded(boolean aLogisticCarModelVersionConditionIncluded) {
		isLogisticCarModelVersionConditionIncluded = aLogisticCarModelVersionConditionIncluded;
	}

	/**
	 * @return the serieCondition
	 */
	public String getSerieCondition() {
		return serieCondition;
	}

	/**
	 * @param aSerieCondition the serieCondition
	 */
	public void setSerieCondition(String aSerieCondition) {
		serieCondition = aSerieCondition;
	}

	/**
	 * @return the serieConditionIncluded
	 */
	public boolean isSerieConditionIncluded() {
		return isSerieConditionIncluded;
	}

	/**
	 * @param aSerieConditionIncluded the serieConditionIncluded
	 */
	public void setSerieConditionIncluded(boolean aSerieConditionIncluded) {
		isSerieConditionIncluded = aSerieConditionIncluded;
	}

	/**
	 * @return the specialSerieCondition
	 */
	public String getSpecialSerieCondition() {
		return specialSerieCondition;
	}

	/**
	 * @param aSpecialSerieCondition the specialSerieCondition
	 */
	public void setSpecialSerieCondition(String aSpecialSerieCondition) {
		specialSerieCondition = aSpecialSerieCondition;
	}

	/**
	 * @return the specialSerieConditionIncluded
	 */
	public boolean isSpecialSerieConditionIncluded() {
		return isSpecialSerieConditionIncluded;
	}

	/**
	 * @param aSpecialSerieConditionIncluded the specialSerieConditionIncluded
	 */
	public void setSpecialSerieConditionIncluded(boolean aSpecialSerieConditionIncluded) {
		isSpecialSerieConditionIncluded = aSpecialSerieConditionIncluded;
	}
}
