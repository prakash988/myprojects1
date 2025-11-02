package com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdsc.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.sdsc.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiSlotMachinePrizeOverviewDefinitionDataITO}
 * </p>
 * <p>
 * Description: Slot machine prize overview definition data ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 27.09.2017 14:14
 */
@PlTO
public interface BCiSlotMachinePrizeOverviewDefinitionDataITO extends BCiInputDataObject, BCiVersionable {
	/**
	 * @return slot machine period id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_LOTTERY_PERIOD_ENTITY.LOTTERY_PERIOD_ID_NULLABLE)
	BCcDataId getSlotMachinePeriodId();

	/**
	 * @return active image
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_SM_PRIZE_OVERVIEW_ENTITY.BACKGROUND_IMAGE_ID_NULLABLE)
	BCcDataId getCurrentPrizeOverviewBackgroundImageId();

	/**
	 * @return is won prize overview active
	 */
	boolean isWonPrizeOverviewActive();

	/**
	 * @return active image
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_SM_PRIZE_OVERVIEW_ENTITY.BACKGROUND_IMAGE_ID_NULLABLE)
	BCcDataId getWonPrizeOverviewBackgroundImageId();

}
