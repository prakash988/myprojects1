package com.bcpraha.prj.psafs.bl.facade.to.admin.carsegment;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;

/**
 * <p>
 * Title: {@link BCiCarSegmentConfigurationBrowseViewOTO}
 * </p>
 * <p>
 * Description: Car segment configuration browse view OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 02.02.2021 11:51
 */
@PlTO
public interface BCiCarSegmentConfigurationBrowseViewOTO extends BCiBaseDataListOTO<BCiCarSegmentConfigurationItemOTO> {

	/**
	 * @return year
	 */
	Integer getYear();

	/**
	 * Gets car segment creation permission level.
	 *
	 * @return the car segment creation permission level
	 */
	BCnPermissionLevel getCarSegmentCreationPermissionLevel();

	/**
	 * Gets car segment configuration creation permission level.
	 *
	 * @return the car segment configuration creation permission level
	 */
	BCnPermissionLevel getCarSegmentConfigurationCreationPermissionLevel();

	/**
	 * Gets car segment configuration modification permission level.
	 *
	 * @return the car segment configuration modification permission level
	 */
	BCnPermissionLevel getCarSegmentConfigurationModificationPermissionLevel();

	/**
	 * Gets car segment configuration copying permission level.
	 *
	 * @return the car segment configuration copying permission level
	 */
	BCnPermissionLevel getCarSegmentConfigurationCopyingPermissionLevel();

}
