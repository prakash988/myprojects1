package com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;

/**
 * <p>
 * Title: {@link BCiPotentialVolumePlanOverviewOTO}
 * </p>
 * <p>
 * Description: Potential volume plan overview OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 26.10.2021 13:57
 */
@PlTO
public interface BCiPotentialVolumePlanOverviewOTO extends BCiOutputDataObject {

	/**
	 * @return car count
	 */
	Integer getTransshipPointDelayedArrivalCarCount();

	/**
	 * @return car count
	 */
	Integer getTransshipPointDelayedDepartureCarCount();

	/**
	 * @return car count
	 */
	Integer getStockDelayedArrivalCarCount();

	/**
	 * @return car count
	 */
	Integer getCustomerDelayedDeliveryCarCount();

	/**
	 * @return permission level for accessing planning parameter management
	 */
	BCnPermissionLevel getViewVolumePlanningDataPermissionLevel();

	/**
	 * @return view car list permission level
	 */
	BCnPermissionLevel getViewCarListPermissionLevel();

}
