package com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config;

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
 * Title: {@link BCiSlotMachinePrizeCategoryDetailOTO}
 * </p>
 * <p>
 * Description: Slot machine prize category detail OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 18.09.2017 14:47
 */
@PlTO
public interface BCiSlotMachinePrizeCategoryDetailOTO extends BCiOutputDataObject, BCiVersionable {

	/**
	 * @return prize category id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_LOTTERY_PRIZE_CATEGORY_ENTITY.LOTTERY_PRIZE_CATEGORY_ID_NULLABLE)
	BCcDataId getSlotMachinePrizeCategoryId();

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
	BCnPermissionLevel getSlotMachinePrizeCategoryDeletionPermissionLevel();

	/* View/Tab permissions */

	/**
	 * @return permission level for accessing prize category base data
	 */
	BCnPermissionLevel getViewSlotMachinePrizeCategoryBaseDataPermissionLevel();

	/**
	 * @return permission level for accessing prize category settings data
	 */
	BCnPermissionLevel getViewSlotMachinePrizeCategorySettingsDataPermissionLevel();

	/**
	 * @return permission level for accessing prize category monetary data
	 */
	BCnPermissionLevel getViewSlotMachinePrizeCategoryMonetaryDataPermissionLevel();

	/**
	 * @return permission level for accessing prize parameter list
	 */
	BCnPermissionLevel getViewSlotMachinePrizeParameterListPermissionLevel();

}
