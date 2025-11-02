package com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config;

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
 * Title: {@link BCiSlotMachineOverviewDefinitionDataOTO}
 * </p>
 * <p>
 * Description: Slot machine overview definition data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 18.09.2017 14:41
 */
@PlTO
public interface BCiSlotMachineOverviewDefinitionDataOTO extends BCiOutputDataObject, BCiVersionable {

	/**
	 * @return slot machine period id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_LOTTERY_PERIOD_ENTITY.LOTTERY_PERIOD_ID_NULLABLE)
	BCcDataId getSlotMachinePeriodId();

	/**
	 * @return title
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_SLOT_MACHINE_OVERVIEW_ENTITY.TITLE_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DSC_SLOT_MACHINE_OVERVIEW_ENTITY.TITLE_LENGTH)
	String getTitle();

	/**
	 * @return active image
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_SLOT_MACHINE_OVERVIEW_ENTITY.BACKGROUND_IMAGE_ID_NULLABLE)
	BCiSlotMachineImageFieldKeyValueOTO getBackgroundImage();

	/**
	 * @return is puzzle active
	 */
	boolean isPuzzleActive();

	/**
	 * @return puzzle definition
	 */
	@Valid
	BCiSlotMachineOverviewPuzzleDefinitionOTO getPuzzleDefinition1();

	/**
	 * @return puzzle definition
	 */
	@Valid
	BCiSlotMachineOverviewPuzzleDefinitionOTO getPuzzleDefinition2();

	/**
	 * @return puzzle definition
	 */
	@Valid
	BCiSlotMachineOverviewPuzzleDefinitionOTO getPuzzleDefinition3();

	/**
	 * @return puzzle definition
	 */
	@Valid
	BCiSlotMachineOverviewPuzzleDefinitionOTO getPuzzleDefinition4();

	/**
	 * @return puzzle definition
	 */
	@Valid
	BCiSlotMachineOverviewPuzzleDefinitionOTO getPuzzleDefinition5();

	/**
	 * @return puzzle definition
	 */
	@Valid
	BCiSlotMachineOverviewPuzzleDefinitionOTO getPuzzleDefinition6();

	/* Activity permissions */

	/**
	 * Indicates whether "slot machine overview definition" can be modified or not
	 *
	 * @return permission level for the "slot machine overview definition modification
	 */
	BCnPermissionLevel getSlotMachineOverviewDefinitionDataModificationPermissionLevel();

}
