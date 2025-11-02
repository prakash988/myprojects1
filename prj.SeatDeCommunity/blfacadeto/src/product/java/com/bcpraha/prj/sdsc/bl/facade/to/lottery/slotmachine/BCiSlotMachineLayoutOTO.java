package com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine;

import javax.validation.Valid;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnSlotMachineTheme;
import com.bcpraha.prj.sdsc.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiSlotMachineLayoutOTO}
 * </p>
 * <p>
 * Description: Slot machine layout OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 8. 8. 2017 17:19:01
 */
@PlTO
public interface BCiSlotMachineLayoutOTO extends BCiOutputDataObject {

	/**
	 * @return slot machine theme
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_SLOT_MACHINE_PERIOD_ENTITY.SLOT_MACHINE_THEME_NULLABLE)
	BCnSlotMachineTheme getSlotMachineTheme();

	/**
	 * @return slot machine info panel
	 */
	@Valid
	BCiSlotMachineInfoPanelOTO getSlotMachineInfoPanel();

	/**
	 * @return slot machine panel
	 */
	@Valid
	BCiSlotMachinePanelOTO getSlotMachinePanelOTO();

	/**
	 * @return slot machine overview panel
	 */
	@Valid
	BCiSlotMachineOverviewPanelOTO getSlotMachineOverviewPanel();

	/**
	 * @return slot machine prize panel
	 */
	@Valid
	BCiSlotMachinePrizeOverviewPanelOTO getSlotMachinePrizeOverviewPanel();

}
