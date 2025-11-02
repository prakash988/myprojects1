package com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config;

import java.util.List;

import javax.validation.Valid;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.common.to.common.BCiVersionable;

/**
 * <p>
 * Title: {@link BCiSlotMachinePanelLayoutDefinitionDataOTO}
 * </p>
 * <p>
 * Description: Slot machine panel layout definition data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 19.09.2017 17:19
 */
@PlTO
public interface BCiSlotMachinePanelLayoutDefinitionDataOTO extends BCiOutputDataObject, BCiVersionable {

	/**
	 * @return slot machine period id
	 */
	BCcDataId getSlotMachinePeriodId();

	/**
	 * @return slot machine panel background image
	 */
	@Valid
	BCiSlotMachineImageFieldKeyValueOTO getSlotMachinePanelBackgroundImage();

	/**
	 * @return slot machine box background image
	 */
	@Valid
	BCiSlotMachineImageFieldKeyValueOTO getSlotMachineBoxBackgroundImage();

	/**
	 * @return slot machine image list
	 */
	@Valid
	List<BCiSlotMachineImageKeyValueOTO> getSlotMachineImageList();

	/**
	 * template "empty" object
	 *
	 * @return default slot machine image
	 */
	@Valid
	BCiSlotMachineImageKeyValueOTO getDefaultSlotMachineImage();

	/**
	 * @return slot machine X
	 */
	Integer getSlotMachineX();

	/**
	 * @return slot machine Y
	 */
	Integer getSlotMachineY();

	/* Lever */

	/**
	 * @return lever X
	 */
	Integer getLeverX();

	/**
	 * @return lever y
	 */
	Integer getLeverY();

	/**
	 * @return lever image
	 */
	@Valid
	BCiSlotMachineImageFieldKeyValueOTO getLeverImage();

	/**
	 * @return lever animation
	 */
	@Valid
	BCiSlotMachineImageFieldKeyValueOTO getLeverAnimation();

	/**
	 * @return lever start delay
	 */
	Integer getLeverStartDelay();

	/* Activity permissions */

	/**
	 * Indicates whether "slot machine panel layout definition" can be modified or not
	 *
	 * @return permission level for the "slot machine panel layout definition modification
	 */
	BCnPermissionLevel getSlotMachinePanelLayoutDefinitionDataModificationPermissionLevel();
}
