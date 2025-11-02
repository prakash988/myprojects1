package com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config;

import javax.validation.constraints.Min;
import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdsc.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiSlotMachinePrizeCategoryITO}
 * </p>
 * <p>
 * Description: Slot machine prize category ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 03.10.2017 10:52
 */
@PlTO
public interface BCiSlotMachinePrizeCategoryITO extends BCiInputDataObject {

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
	BCcDataId getSlotMachineImageId();

	/**
	 * @return prize total count
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_LOTTERY_PRIZE_CATEGORY_ENTITY.PRIZE_TOTAL_COUNT_NULLABLE)
	Integer getPrizeTotalCount();

	/**
	 * @return business salesman prize total count
	 */
	@Nullable(BCcgTOConstraintMetadata.DSC_LOTTERY_PRIZE_CATEGORY_ENTITY.BUSINESS_SALESMAN_PRIZE_COUNT_NULLABLE)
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

}
