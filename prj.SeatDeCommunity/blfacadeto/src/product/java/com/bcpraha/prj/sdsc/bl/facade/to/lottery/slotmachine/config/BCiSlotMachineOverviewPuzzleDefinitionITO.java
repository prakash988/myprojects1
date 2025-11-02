package com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config;

import java.util.Date;

import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdsc.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiSlotMachineOverviewPuzzleDefinitionITO}
 * </p>
 * <p>
 * Description: Slot machine overview puzzle definition ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 26.09.2017 11:25
 */
@PlTO
public interface BCiSlotMachineOverviewPuzzleDefinitionITO extends BCiInputDataObject {

	/**
	 * @return title
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_SLOT_MACHINE_PUZZLE_ENTITY.TITLE_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DSC_SLOT_MACHINE_PUZZLE_ENTITY.TITLE_LENGTH)
	String getTitle();

	/**
	 * @return default image
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_SLOT_MACHINE_PUZZLE_ENTITY.DEFAULT_IMAGE_ID_NULLABLE)
	BCcDataId getDefaultImageId();

	/**
	 * @return active image
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_SLOT_MACHINE_PUZZLE_ENTITY.ACTIVE_IMAGE_ID_NULLABLE)
	BCcDataId getActiveImageId();

	/**
	 * @return active since
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_SLOT_MACHINE_PUZZLE_ENTITY.ACTIVE_SINCE_NULLABLE)
	Date getActiveSince();
}
