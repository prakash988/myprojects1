package com.bcpraha.prj.psafs.bl.facade.to.bonus.configuration;

import java.math.BigDecimal;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelType;

/**
 * <p>
 * Title: {@link BCiBonusCarModelItemOTO}
 * </p>
 * <p>
 * Description: Bonus car model item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 5.8.2021 21:10
 */
@BlTO
@PlTO(idProperty = "carModelId")
public interface BCiBonusCarModelItemOTO extends BCiOutputDataObject {

	/**
	 * @return the identifier of the car model
	 */
	BCcDataId getCarModelId();

	/**
	 * @return the car model code
	 */
	String getCarModelCode();

	/**
	 * @return car model name
	 */
	String getCarModelName();

	/**
	 * @return car line name
	 */
	String getCarLineName();

	/**
	 * @return car model type
	 */
	BCnCarModelType getCarModelType();

	/**
	 * @return the target volume
	 */
	Integer getTargetVolume();

	/**
	 * @return the current volume
	 */
	Integer getCurrentVolume();

	/**
	 * @return the current paid volume
	 */
	Integer getCurrentPaidVolume();

	/**
	 * @return the price per car
	 */
	BigDecimal getPricePerCar();

	/**
	 * @return the map with bonus values for the particular bonus level
	 */
	Map<String, BigDecimal> getBonusValueMap();

	/**
	 * @return the permission level for removing the car model from the list
	 */
	BCnPermissionLevel getBonusCarModelRemovalPermissionLevel();

}
