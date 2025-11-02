package com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config;

import javax.validation.Valid;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.sdsc.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiSlotMachinePrizeOverviewDefinitionDataOTO}
 * </p>
 * <p>
 * Description: Slot machine prize overview definition OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 22.09.2017 10:29
 */
@PlTO
public interface BCiSlotMachinePrizeOverviewDefinitionDataOTO extends BCiOutputDataObject, BCiVersionable {

	/**
	 * @return slot machine period id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_LOTTERY_PERIOD_ENTITY.LOTTERY_PERIOD_ID_NULLABLE)
	BCcDataId getSlotMachinePeriodId();

	/**
	 * @return active image
	 */
	@Valid
	@Nullable(value = false)
	BCiSlotMachineImageFieldKeyValueOTO getCurrentPrizeOverviewBackgroundImage();

	/**
	 * @return is won prize overview active
	 */
	boolean isWonPrizeOverviewActive();

	/**
	 * isWonPrizeOverviewActive==true -&gt; nullable=false
	 *
	 * @return active image
	 */
	@Valid
	@Nullable(value = true)
	BCiSlotMachineImageFieldKeyValueOTO getWonPrizeOverviewBackgroundImage();

		/* Activity permissions */

	/**
	 * Indicates whether "slot machine prize overview definition" can be modified or not
	 *
	 * @return permission level for the "slot machine prize overview definition modification
	 */
	BCnPermissionLevel getSlotMachinePrizeOverviewDefinitionDataModificationPermissionLevel();

}
