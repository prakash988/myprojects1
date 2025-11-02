package com.bcpraha.prj.psafs.bl.common.to.admin;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeState;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelType;
import com.bcpraha.prj.psafs.bl.common.system.BCnDataOriginType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;

/**
 * <p>
 * Title: {@link BCiCarModelFlatItemOTO}
 * </p>
 * <p>
 * Description: The car model flat item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 3088 $
 * @date 30.5.2018 19:56:31
 */

@BlTO
public interface BCiCarModelFlatItemOTO extends BCiOutputDataObject {

	/**
	 * @return the carModelId
	 */
	BCcDataId getCarModelId();

	/**
	 * @return market name
	 */
	String getMarketName();

	/**
	 * @return mandant
	 */
	BCnMandant getMandant();

	/**
	 * @return origin type
	 */
	BCnDataOriginType getOriginType();

	/**
	 * @return the year
	 */
	Integer getYear();

	/**
	 * @return carModelCode
	 */
	String getCarModelCode();

	/**
	 * @return carModelSetName
	 */
	String getCarModelName();

	/**
	 * @return carModelDescription
	 */
	String getCarModelDescription();

	/**
	 * @return the car model type
	 */
	BCnCarModelType getCarModelType();

	/**
	 * @return active
	 */
	boolean getIsActive();

	/**
	 * @return used
	 */
	boolean getIsUsed();

	/**
	 * @return is significant
	 */
	Boolean getSignificant();

	/**
	 * @return state
	 */
	BCnCarModelAttributeState getState();

	/**
	 * @return carLineCode
	 */
	String getCarLineCode();

	/**
	 * @return carLineName
	 */
	String getCarLineName();

	/**
	 * @return carBodyCondition
	 */
	String getCarBodyCondition();

	/**
	 * @return the carBodyConditionIncluded flag
	 */
	boolean isCarBodyConditionIncluded();

	/**
	 * @return carDesignCondition
	 */
	String getCarDesignCondition();

	/**
	 * @return the carDesignConditionIncluded flag
	 */
	boolean isCarDesignConditionIncluded();

	/**
	 * @return carEngineCondition
	 */
	String getCarEngineCondition();

	/**
	 * @return the carEngineConditionIncluded flag
	 */
	boolean isCarEngineConditionIncluded();

	/**
	 * @return carGearBoxCondition
	 */
	String getCarGearBoxCondition();

	/**
	 * @return the carGearBoxConditionIncluded flag
	 */
	boolean isCarGearBoxConditionIncluded();

	/**
	 * @return countryCondition
	 */
	String getCountryCondition();

	/**
	 * @return the countryConditionIncluded flag
	 */
	boolean isCountryConditionIncluded();

	/**
	 * @return customerSegmentCondition
	 */
	String getCustomerSegmentCondition();

	/**
	 * @return the customerSegmentConditionIncluded flag
	 */
	boolean isCustomerSegmentConditionIncluded();

	/**
	 * @return carModelYearCondition
	 */
	String getCarModelYearCondition();

	/**
	 * @return the carModelYearConditionIncluded flag
	 */
	boolean isCarModelYearConditionIncluded();

	/**
	 * @return carFuelTypeCondition
	 */
	String getCarFuelTypeCondition();

	/**
	 * @return the carFuelTypeConditionIncluded flag
	 */
	boolean isCarFuelTypeConditionIncluded();

	/**
	 * @return carUtilizationCondition
	 */
	String getCarUtilizationCondition();

	/**
	 * @return the carUtilizationTypeConditionIncluded flag
	 */
	boolean isCarUtilizationTypeConditionIncluded();

	/**
	 * @return commercialCarModelCondition
	 */
	String getCommercialCarModelCondition();

	/**
	 * @return the commercialCarModelConditionIncluded flag
	 */
	boolean isCommercialCarModelConditionIncluded();

	/**
	 * @return commercialCarModelVersionCondition
	 */
	String getCommercialCarModelVersionCondition();

	/**
	 * @return the commercialCarModelVersionConditionIncluded flag
	 */
	boolean isCommercialCarModelVersionConditionIncluded();

	/**
	 * @return logisticCarModelVersionCondition
	 */
	String getLogisticCarModelVersionCondition();

	/**
	 * @return the logisticCarModelVersionConditionIncluded flag
	 */
	boolean isLogisticCarModelVersionConditionIncluded();

	/**
	 * @return carSerieCondition
	 */
	String getCarSerieCondition();

	/**
	 * @return the carSerieConditionIncluded flag
	 */
	boolean isCarSerieConditionIncluded();

	/**
	 * @return carSpecialCondition
	 */
	String getCarSpecialSerieCondition();

	/**
	 * @return the carSpecialConditionIncluded flag
	 */
	boolean isCarSpecialSerieConditionIncluded();

	/**
	 * @return the LCDV code
	 */
	String getCarModelVersionCode();

	/**
	 * @return the specific car model flag
	 */
	boolean isSpecificCarModel();

	/**
	 * @return createdByUserName
	 */
	String getCreatedByUserName();

	/**
	 * @return createdAt
	 */
	Date getCreatedAt();

	/**
	 * @return changedByUserName
	 */
	String getChangedByUserName();

	/**
	 * @return changedAt
	 */
	Date getChangedAt();
}
