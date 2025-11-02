package com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnLotteryRestrictionMode;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnLotteryRestrictionType;
import com.bcpraha.prj.sdsc.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.sdsc.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiSlotMachineRestrictionDetailOTO}
 * </p>
 * <p>
 * Description: Slot machine restriction detail
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 01.11.2017 14:52
 */
@PlTO
public interface BCiSlotMachineRestrictionDetailOTO extends BCiVersionable, BCiOutputDataObject {

	/**
	 * @return slot machine restriction id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_LOTTERY_RESTRICTION_ENTITY.LOTTERY_RESTRICTION_ID_NULLABLE)
	BCcDataId getSlotMachineRestrictionId();

	/**
	 * @return restriction type
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_LOTTERY_RESTRICTION_ENTITY.RESTRICTION_TYPE_NULLABLE)
	BCnLotteryRestrictionType getRestrictionType();

	/**
	 * @return restriction mode
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_LOTTERY_RESTRICTION_ENTITY.RESTRICTION_MODE_NULLABLE)
	BCnLotteryRestrictionMode getRestrictionMode();

	/**
	 * @return salesman
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_LOTTERY_RESTRICTION_ENTITY.SALESMAN_ID_NULLABLE)
	BCiKeyValueOTO<BCcDataId, String> getSalesman();

	/**
	 * @return slot machine period
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_LOTTERY_RESTRICTION_ENTITY.LOTTERY_PERIOD_ID_NULLABLE)
	BCiKeyValueOTO<BCcDataId, String> getSlotMachinePeriod();

	/**
	 * @return prize category
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_LOTTERY_RESTRICTION_ENTITY.LOTTERY_PRIZE_CATEGORY_ID_NULLABLE)
	BCiKeyValueOTO<BCcDataId, String> getPrizeCategory();

	/* Activity permissions */

	/**
	 * Indicates whether "slot machine restriction" can be modified or not
	 *
	 * @return permission level for the "slot machine restriction" modified
	 */
	BCnPermissionLevel getSlotMachineRestrictionModificationPermissionLevel();

	/**
	 * Indicates whether "slot machine restriction" can be deleted or not
	 *
	 * @return permission level for the "slot machine restriction" deletion
	 */
	BCnPermissionLevel getSlotMachineRestrictionDeletionPermissionLevel();

}
