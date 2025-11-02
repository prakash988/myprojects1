package com.bcpraha.prj.psafs.bl.facade.to.admin.carbrand;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;

/**
 * <p>
 * Title: {@link BCiCarBrandConfigurationItemOTO}
 * </p>
 * <p>
 * Description: Car brand configuration item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 02.02.2021 11:35
 */
@PlTO(idProperty = "carBrandConfigurationId")
@BlTO
public interface BCiCarBrandConfigurationItemOTO extends BCiOutputDataObject, BCiVersionable {

	/**
	 * Gets car brand configuration id.
	 *
	 * @return the car brand configuration id
	 */
	BCcDataId getCarBrandConfigurationId();

	/**
	 * Gets car brand id.
	 *
	 * @return the car brand id
	 */
	BCcDataId getCarBrandId();

	/**
	 * Gets car brand code.
	 *
	 * @return the car brand code
	 */
	String getCarBrandCode();

	/**
	 * Gets car brand name.
	 *
	 * @return the car brand name
	 */
	String getCarBrandName();

	/**
	 * Gets market name.
	 *
	 * @return the market name
	 */
	String getMarketName();

	/**
	 * Gets year.
	 *
	 * @return the year
	 */
	Integer getYear();

	/**
	 * Gets sort order.
	 *
	 * @return the sort order
	 */
	Integer getSortOrder();

	/**
	 *
	 * @return External CarPool Car Brand Code
	 */
	String getExternalCarPoolCarBrandCode();

	/**
	 * Gets car brand configuration deletion permission level.
	 *
	 * @return the car brand configuration deletion permission level
	 */
	BCnPermissionLevel getCarBrandConfigurationDeletionPermissionLevel();

	/**
	 * Gets external car brand data viewing permission level
	 *
	 * @return external car brand data viewing permission level
	 */
	BCnPermissionLevel getExternalCarBrandDataViewingPermissionLevel();


}
