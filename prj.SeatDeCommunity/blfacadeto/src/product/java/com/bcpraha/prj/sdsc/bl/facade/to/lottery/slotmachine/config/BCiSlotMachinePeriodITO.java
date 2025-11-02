package com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config;

import java.util.Date;

import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnSlotMachineMode;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnSlotMachineTheme;
import com.bcpraha.prj.sdsc.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiSlotMachinePeriodITO}
 * </p>
 * <p>
 * Description: Slot machine period ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 21.09.2017 9:52
 */
@PlTO
public interface BCiSlotMachinePeriodITO extends BCiInputDataObject {

	/**
	 * @return period name
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_LOTTERY_PERIOD_ENTITY.LOTTERY_PERIOD_NAME_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DSC_LOTTERY_PERIOD_ENTITY.LOTTERY_PERIOD_NAME_LENGTH)
	String getPeriodName();

	/**
	 * @return the start date of the lottery period
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_LOTTERY_PERIOD_ENTITY.VALID_SINCE_NULLABLE)
	Date getValidSince();

	/**
	 * @return the end date of the lottery period
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_LOTTERY_PERIOD_ENTITY.VALID_UNTIL_NULLABLE)
	Date getValidUntil();

	/**
	 * @return title
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_SLOT_MACHINE_INFO_ENTITY.TITLE_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DSC_SLOT_MACHINE_INFO_ENTITY.TITLE_LENGTH)
	String getTitle();

	/**
	 * @return top line
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_SLOT_MACHINE_INFO_ENTITY.TOP_LINE_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DSC_SLOT_MACHINE_INFO_ENTITY.TOP_LINE_LENGTH)
	String getTopLine();

	/**
	 * @return description
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_SLOT_MACHINE_INFO_ENTITY.DESCRIPTION_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DSC_SLOT_MACHINE_INFO_ENTITY.DESCRIPTION_LENGTH)
	String getDescription();

	/**
	 * @return slot machine mode
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_SLOT_MACHINE_PERIOD_ENTITY.SLOT_MACHINE_MODE_NULLABLE)
	BCnSlotMachineMode getSlotMachineMode();

	/**
	 * @return slot machine theme
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_SLOT_MACHINE_PERIOD_ENTITY.SLOT_MACHINE_THEME_NULLABLE)
	BCnSlotMachineTheme getSlotMachineTheme();

}
