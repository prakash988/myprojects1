package com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.config;

import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.sdsc.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiSpinningWheelPrizeCategoryDetailOTO}
 * </p>
 * <p>
 * Description: Spinning wheel prize category detail OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 17.07.2024 11:08
 */
@PlTO
public interface BCiSpinningWheelPrizeCategoryDetailOTO extends BCiOutputDataObject, BCiVersionable {

	/**
	 * @return prize category id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_LOTTERY_PRIZE_CATEGORY_ENTITY.LOTTERY_PRIZE_CATEGORY_ID_NULLABLE)
	BCcDataId getSpinningWheelPrizeCategoryId();

	/**
	 * @return prize category name
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_LOTTERY_PRIZE_CATEGORY_ENTITY.PRIZE_CATEGORY_NAME_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DSC_LOTTERY_PRIZE_CATEGORY_ENTITY.PRIZE_CATEGORY_NAME_LENGTH)
	String getPrizeCategoryName();

	/* Activity permissions */

	/**
	 * Indicates whether "prize category" can be deleted or not
	 *
	 * @return permission level for the "prize category" deletion
	 */
	BCnPermissionLevel getSpinningWheelPrizeCategoryDeletionPermissionLevel();

	/* View/Tab permissions */

	/**
	 * @return permission level for accessing prize category base data
	 */
	BCnPermissionLevel getViewSpinningWheelPrizeCategoryBaseDataPermissionLevel();

	/**
	 * @return permission level for accessing prize category settings data
	 */
	BCnPermissionLevel getViewSpinningWheelPrizeCategorySettingsDataPermissionLevel();

	/**
	 * @return permission level for accessing prize category monetary data
	 */
	BCnPermissionLevel getViewSpinningWheelPrizeCategoryMonetaryDataPermissionLevel();

	/**
	 * @return permission level for accessing prize parameter list
	 */
	BCnPermissionLevel getViewSpinningWheelPrizeParameterListPermissionLevel();
}
