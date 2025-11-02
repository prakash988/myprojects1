package com.bcpraha.prj.psafs.bl.facade.to.admin.carsegment;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarUtilizationType;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;

/**
 * <p>
 * Title: {@link BCiCarSegmentConfigurationItemOTO}
 * </p>
 * <p>
 * Description: Car s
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
@PlTO(idProperty = "carSegmentConfigurationId")
@BlTO
public interface BCiCarSegmentConfigurationItemOTO extends BCiOutputDataObject, BCiVersionable {

	/**
	 * Gets car segment configuration id.
	 *
	 * @return the car segment configuration id
	 */
	BCcDataId getCarSegmentConfigurationId();

	/**
	 * Gets car segment id.
	 *
	 * @return the car segment id
	 */
	BCcDataId getCarSegmentId();

	/**
	 * Gets car segment code.
	 *
	 * @return the car segment code
	 */
	String getCarSegmentCode();

	/**
	 * Gets car segment name.
	 *
	 * @return the car segment name
	 */
	String getCarSegmentName();

	/**
	 * @return car utilization type
	 */
	BCnCarUtilizationType getCarUtilizationType();

	/**
	 * Gets year.
	 *
	 * @return the year
	 */
	Integer getYear();

	/**
	 * Gets market car segment description
	 *
	 * @return market car segment description
	 */
	String getMarketCarSegmentDescription();

	/**
	 * Gets Market Car Models
	 *
	 * @return market car models
	 */
	String getMarketCarModels();

	/**
	 * Gets sort order.
	 *
	 * @return the sort order
	 */
	Integer getSortOrder();

	/**
	 * Gets car segment configuration deletion permission level.
	 *
	 * @return the car segment configuration deletion permission level
	 */
	BCnPermissionLevel getCarSegmentConfigurationDeletionPermissionLevel();

}
