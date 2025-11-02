package com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config;

import java.util.Date;

import javax.validation.Valid;
import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdsc.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiSlotMachineOverviewPuzzleDefinitionOTO}
 * </p>
 * <p>
 * Description: Slot machine overview puzzle definition
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 18.09.2017 16:21
 */
@PlTO
public interface BCiSlotMachineOverviewPuzzleDefinitionOTO extends BCiOutputDataObject {

	/**
	 * @return title
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_SLOT_MACHINE_PUZZLE_ENTITY.TITLE_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DSC_SLOT_MACHINE_PUZZLE_ENTITY.TITLE_LENGTH)
	String getTitle();

	/**
	 * @return default image
	 */
	@Valid
	@Nullable(value = BCcgTOConstraintMetadata.DSC_SLOT_MACHINE_PUZZLE_ENTITY.DEFAULT_IMAGE_ID_NULLABLE)
	BCiSlotMachineImageFieldKeyValueOTO getDefaultImage();

	/**
	 * @return active image
	 */
	@Valid
	@Nullable(value = BCcgTOConstraintMetadata.DSC_SLOT_MACHINE_PUZZLE_ENTITY.ACTIVE_IMAGE_ID_NULLABLE)
	BCiSlotMachineImageFieldKeyValueOTO getActiveImage();

	/**
	 * @return active since
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_SLOT_MACHINE_PUZZLE_ENTITY.ACTIVE_SINCE_NULLABLE)
	Date getActiveSince();

}
