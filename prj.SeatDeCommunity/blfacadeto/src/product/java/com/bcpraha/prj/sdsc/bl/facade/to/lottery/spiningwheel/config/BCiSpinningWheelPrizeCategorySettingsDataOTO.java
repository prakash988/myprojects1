package com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.config;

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
 * Title: {@link BCiSpinningWheelPrizeCategorySettingsDataOTO}
 * </p>
 * <p>
 * Description: Spinning wheel prize category settings data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 17.07.2024 11:25
 */
@PlTO
public interface BCiSpinningWheelPrizeCategorySettingsDataOTO extends BCiOutputDataObject, BCiVersionable {

	/**
	 * @return prize category id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_LOTTERY_PRIZE_CATEGORY_ENTITY.LOTTERY_PRIZE_CATEGORY_ID_NULLABLE)
	BCcDataId getSpinningWheelPrizeCategoryId();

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
	BCiSpinningWheelImageFieldKeyValueOTO getPrizeImage();

	/* Prize overview */

	/**
	 * @return prize category image
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_LOTTERY_PRIZE_CATEGORY_ENTITY.WON_PRIZE_CATEGORY_IMAGE_ID_NULLABLE)
	BCiSpinningWheelImageFieldKeyValueOTO getWonPrizeCategoryImage();


	/* Activity permissions */

	/**
	 * Indicates whether "spinning wheel prize category settings data" can be modified or not
	 *
	 * @return permission level for the "spinning wheel prize category settings data" modification
	 */
	BCnPermissionLevel getSpinningWheelPrizeCategorySettingsDataModificationPermissionLevel();
}
