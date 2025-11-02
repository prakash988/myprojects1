package com.bcpraha.prj.sdbp.bl.common.to.admin.car;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdbp.bl.common.car.BCnCarBrand;

/**
 * <p>
 * Title: {@link BCiCarModelItemOTO}
 * </p>
 * <p>
 * Description: Car model item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 07.07.2023 16:21
 */
@BlTO
@PlTO(idProperty = "carModelId")
public interface BCiCarModelItemOTO extends BCiOutputDataObject {

	/**
	 * @return car model id
	 */
	BCcDataId getCarModelId();

	/**
	 * @return carModelCode
	 */
	String getCarModelCode();

	/**
	 * @return carModelSetName
	 */
	String getCarModelName();

	/**
	 * @return car brand
	 */
	BCnCarBrand getCarBrand();

	/**
	 * @return the activity flag
	 */
	boolean isActive();

	/**
	 * @return is used flag
	 */
	boolean isUsed();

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
