package com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.config;

import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdsc.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.sdsc.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiSpinningWheelPrizeCategorySettingsDataITO}
 * </p>
 * <p>
 * Description: Spinning wheel prize category settings data ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 17.07.2024 11:27
 */
@PlTO
public interface BCiSpinningWheelPrizeCategorySettingsDataITO extends BCiInputDataObject, BCiVersionable {

	/**
	 * @return prize category id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_LOTTERY_PRIZE_CATEGORY_ENTITY.LOTTERY_PRIZE_CATEGORY_ID_NULLABLE)
	BCcDataId getSpinningWheelPrizeCategoryId();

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
	@Nullable(value = BCcgTOConstraintMetadata.DSC_LOTTERY_PRIZE_ENTITY.PRIZE_IMAGE_ID_NULLABLE)
	BCcDataId getPrizeImageId();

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
	@Nullable(value = BCcgTOConstraintMetadata.DSC_LOTTERY_PRIZE_CATEGORY_ENTITY.PRIZE_CATEGORY_IMAGE_ID_NULLABLE)
	BCcDataId getPrizeCategoryImageId();

	/**
	 * @return prize category image
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_LOTTERY_PRIZE_CATEGORY_ENTITY.WON_PRIZE_CATEGORY_IMAGE_ID_NULLABLE)
	BCcDataId getWonPrizeCategoryImageId();
}
