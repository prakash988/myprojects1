package com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config;

import java.util.Date;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiSlotMachinePreviewDataOTO}
 * </p>
 * <p>
 * Description: Slot machine preview data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 30.10.2017 10:25
 */
@PlTO
public interface BCiSlotMachinePreviewDataOTO extends BCiOutputDataObject {

	/**
	 * @return slot machine period id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_SLOT_MACHINE_PREVIEW_ENTITY.LOTTERY_PERIOD_ID_NULLABLE)
	BCcDataId getSlotMachinePeriodId();

	/**
	 * @return slot machine image
	 */
	BCiKeyValueOTO<BCcDataId, String> getSlotMachineImage();

	/**
	 * @return preview date
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_SLOT_MACHINE_PREVIEW_ENTITY.SLOT_MACHINE_PREVIEW_ID_NULLABLE)
	Date getPreviewDate();

	/* Activity permissions */

	/**
	 * Indicates whether the slot machine preview can be modified or not
	 *
	 * @return permission level for the slot machine preview modification
	 */
	BCnPermissionLevel getSlotMachinePreviewModificationPermissionLevel();
}
