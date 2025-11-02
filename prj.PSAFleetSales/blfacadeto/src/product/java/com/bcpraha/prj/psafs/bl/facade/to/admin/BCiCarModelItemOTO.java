package com.bcpraha.prj.psafs.bl.facade.to.admin;

import java.util.Date;

import javax.validation.Valid;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeState;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelType;

/**
 * <p>
 * Title: {@link BCiCarModelItemOTO}
 * </p>
 * <p>
 * Description: The car model item OTO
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

@PlTO(idProperty = "carModelId")
@BlTO
public interface BCiCarModelItemOTO extends BCiOutputDataObject {

	/**
	 * @return the carModelId
	 */
	BCcDataId getCarModelId();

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
	@Valid
	BCiCarModelAttributeCellValueOTO getCarBodyCondition();

	/**
	 * @return carDesignCondition
	 */
	@Valid
	BCiCarModelAttributeCellValueOTO getCarDesignCondition();

	/**
	 * @return carEngineCondition
	 */
	@Valid
	BCiCarModelAttributeCellValueOTO getCarEngineCondition();

	/**
	 * @return carGearBoxCondition
	 */
	@Valid
	BCiCarModelAttributeCellValueOTO getCarGearBoxCondition();

	/**
	 * @return countryCondition
	 */
	@Valid
	BCiCarModelAttributeCellValueOTO getCountryCondition();

	/**
	 * @return customerSegmentCondition
	 */
	@Valid
	BCiCarModelAttributeCellValueOTO getCustomerSegmentCondition();

	/**
	 * @return carModelYearCondition
	 */
	@Valid
	BCiCarModelAttributeCellValueOTO getCarModelYearCondition();

	/**
	 * @return carFuelTypeCondition
	 */
	@Valid
	BCiCarModelAttributeCellValueOTO getCarFuelTypeCondition();

	/**
	 * @return carUtilizationCondition
	 */
	@Valid
	BCiCarModelAttributeCellValueOTO getCarUtilizationCondition();

	/**
	 * @return the LCDV code
	 */
	String getLcdvCode();

	/**
	 * @return if true show lcdv code otherwise the affected lcdv codes can be obtain only by report file
	 */
	boolean isLcdvCodeVisible();

	/**
	 * @return createdByUserName
	 */
	String getCreatedByUserName();

	/**
	 * @return createdAt
	 */
	Date getCreatedAt();

	/**
	 * @return car model type
	 */
	BCnCarModelType getCarModelType();

	/**
	 * @return changedByUserName
	 */
	String getChangedByUserName();

	/**
	 * @return changedAt
	 */
	Date getChangedAt();
}
