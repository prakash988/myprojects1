package com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnLotteryRestrictionMode;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnLotteryRestrictionType;
import com.bcpraha.prj.sdsc.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiSlotMachineRestrictionITO}
 * </p>
 * <p>
 * Description: Slot machine restriction ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 01.11.2017 15:03
 */
@PlTO
public interface BCiSlotMachineRestrictionITO extends BCiInputDataObject {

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
	 * @return salesman id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_LOTTERY_RESTRICTION_ENTITY.SALESMAN_ID_NULLABLE)
	BCcDataId getSalesmanId();

	/**
	 * @return slot machine period id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_LOTTERY_RESTRICTION_ENTITY.LOTTERY_PERIOD_ID_NULLABLE)
	BCcDataId getSlotMachinePeriodId();

	/**
	 * @return prize category id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_LOTTERY_RESTRICTION_ENTITY.LOTTERY_PRIZE_CATEGORY_ID_NULLABLE)
	BCcDataId getPrizeCategoryId();

}
