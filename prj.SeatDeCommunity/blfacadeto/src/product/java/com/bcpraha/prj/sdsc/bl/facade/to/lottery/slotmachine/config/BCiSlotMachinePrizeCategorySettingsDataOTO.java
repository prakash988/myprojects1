package com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config;

import javax.validation.Valid;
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
 * Title: {@link BCiSlotMachinePrizeCategorySettingsDataOTO}
 * </p>
 * <p>
 * Description: Slot machine prize category settings data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 18.09.2017 17:04
 */
@PlTO
public interface BCiSlotMachinePrizeCategorySettingsDataOTO extends BCiOutputDataObject, BCiVersionable {

	/**
	 * @return prize category id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_LOTTERY_PRIZE_CATEGORY_ENTITY.LOTTERY_PRIZE_CATEGORY_ID_NULLABLE)
	BCcDataId getSlotMachinePrizeCategoryId();

	/* Winning dialog */

	/**
	 * @return the prize winner title
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_LOTTERY_PRIZE_CATEGORY_ENTITY.PRIZE_WINNER_TITLE_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DSC_LOTTERY_PRIZE_CATEGORY_ENTITY.PRIZE_WINNER_TITLE_LENGTH)
	String getPrizeWinnerTitle();

	/**
	 * @return the prize winner description
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_LOTTERY_PRIZE_CATEGORY_ENTITY.PRIZE_WINNER_DESCRIPTION_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DSC_LOTTERY_PRIZE_CATEGORY_ENTITY.PRIZE_WINNER_DESCRIPTION_LENGTH)
	String getPrizeWinnerDescription();

	/**
	 * @return prize category image
	 */
	@Valid
	@Nullable(value = BCcgTOConstraintMetadata.DSC_LOTTERY_PRIZE_ENTITY.PRIZE_IMAGE_ID_NULLABLE)
	BCiSlotMachineImageFieldKeyValueOTO getPrizeImage();

	/* Prize overview */

	/**
	 * @return the X position of the prize category image in the overview
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_LOTTERY_PRIZE_CATEGORY_ENTITY.PRIZE_CATEGORY_IMAGE_X_NULLABLE)
	Integer getX();

	/**
	 * @return the Y position of the prize category image in the overview
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_LOTTERY_PRIZE_CATEGORY_ENTITY.PRIZE_CATEGORY_IMAGE_Y_NULLABLE)
	Integer getY();

	/**
	 * @return prize category image
	 */
	@Valid
	@Nullable(value = BCcgTOConstraintMetadata.DSC_LOTTERY_PRIZE_CATEGORY_ENTITY.PRIZE_CATEGORY_IMAGE_ID_NULLABLE)
	BCiSlotMachineImageFieldKeyValueOTO getPrizeCategoryImage();

	/**
	 * @return prize category image
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_LOTTERY_PRIZE_CATEGORY_ENTITY.WON_PRIZE_CATEGORY_IMAGE_ID_NULLABLE)
	BCiSlotMachineImageFieldKeyValueOTO getWonPrizeCategoryImage();


		/* Activity permissions */

	/**
	 * Indicates whether "slot machine prize category settings data" can be modified or not
	 *
	 * @return permission level for the "slot machine prize category settings data" modification
	 */
	BCnPermissionLevel getSlotMachinePrizeCategorySettingsDataModificationPermissionLevel();

}
