package com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdsc.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.sdsc.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiChangedSlotMachineRestrictionITO}
 * </p>
 * <p>
 * Description: Changed slot machine restriction ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 01.11.2017 15:06
 */
@PlTO
public interface BCiChangedSlotMachineRestrictionITO extends BCiSlotMachineRestrictionITO, BCiVersionable {

	/**
	 * @return slot machine restriction id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_LOTTERY_RESTRICTION_ENTITY.LOTTERY_RESTRICTION_ID_NULLABLE)
	BCcDataId getSlotMachineRestrictionId();

}
