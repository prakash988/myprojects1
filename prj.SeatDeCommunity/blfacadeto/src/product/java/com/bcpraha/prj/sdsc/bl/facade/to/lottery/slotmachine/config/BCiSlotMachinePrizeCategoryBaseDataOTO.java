package com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config;

import javax.validation.constraints.Min;
import javax.validation.constraints.Size;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.sdsc.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiSlotMachinePrizeCategoryBaseDataOTO}
 * </p>
 * <p>
 * Description: Slot machine prize category base data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 18.09.2017 14:48
 */
@PlTO
public interface BCiSlotMachinePrizeCategoryBaseDataOTO extends BCiOutputDataObject, BCiVersionable {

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

	/**
	 * @return description
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_LOTTERY_PRIZE_CATEGORY_ENTITY.PRIZE_CATEGORY_DESCRIPTION_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DSC_LOTTERY_PRIZE_CATEGORY_ENTITY.PRIZE_CATEGORY_DESCRIPTION_LENGTH)
	String getPrizeCategoryDescription();

	/**
	 * @return is extra draw prize category
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_LOTTERY_PRIZE_CATEGORY_ENTITY.IS_EXTRA_DRAW_PRIZE_NULLABLE)
	boolean isExtraDraw();

	/**
	 * @return is first win
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_LOTTERY_PRIZE_CATEGORY_ENTITY.IS_FIRST_WIN_NULLABLE)
	boolean isFirstWin();

	/**
	 * @return slot machine image
	 */
	BCiKeyValueOTO<BCcDataId, String> getSlotMachineImage();

	/**
	 * @return prize total count
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_LOTTERY_PRIZE_CATEGORY_ENTITY.PRIZE_TOTAL_COUNT_NULLABLE)
	Integer getPrizeTotalCount();

	/**
	 * @return business salesman prize total count
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_LOTTERY_PRIZE_CATEGORY_ENTITY.BUSINESS_SALESMAN_PRIZE_COUNT_NULLABLE)
	@Min(value = 0)
	Integer getBusinessSalesmanPrizeTotalCount();

	/**
	 * @return the number of minimal coins for win
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_LOTTERY_PRIZE_CATEGORY_ENTITY.MINIMAL_COINS_FOR_WIN_NULLABLE)
	@Min(value = 0)
	Integer getMinimalCoinsForWin();

	/**
	 * @return the number of minimal no winning draws
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_LOTTERY_PRIZE_CATEGORY_ENTITY.MINIMAL_NO_WINNING_DRAWS_NULLABLE)
	@Min(value = 0)
	Integer getMinimalNoWinningDraws();

	/* Activity permissions */

	/**
	 * Indicates whether "slot machine prize category" can be modified or not
	 *
	 * @return permission level for the "slot machine prize category" modification
	 */
	BCnPermissionLevel getSlotMachinePrizeCategoryBaseDataModificationPermissionLevel();

	/**
	 * @return permission level for the "slot machine prize category" is extra draw modification
	 */
	BCnPermissionLevel getSlotMachinePrizeCategoryIsExtraDrawModificationPermissionLevel();
}
