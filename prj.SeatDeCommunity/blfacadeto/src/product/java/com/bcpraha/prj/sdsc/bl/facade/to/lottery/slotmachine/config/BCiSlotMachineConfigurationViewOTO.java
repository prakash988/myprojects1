package com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config;

import java.util.Date;

import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;

/**
 * <p>
 * Title: {@link BCiSlotMachineConfigurationViewOTO}
 * </p>
 * <p>
 * Description: Slot machine configuration view OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 13.09.2017 10:29
 */
@PlTO
public interface BCiSlotMachineConfigurationViewOTO extends BCiOutputDataObject {

	/**
	 * @return the identifier of the competition
	 */
	@NotNull
	BCcDataId getCompetitionId();

	/**
	 * @return competition name
	 */
	@NotNull
	String getCompetitionName();

	/**
	 * @return display since
	 */
	@NotNull
	Date getDisplaySince();

	/**
	 * @return display until
	 */
	@NotNull
	Date getDisplayUntil();

	/* Action permissions */

	/**
	 * @return view slot machine period list permission level
	 */
	@NotNull
	BCnPermissionLevel getViewSlotMachinePeriodListPermissionLevel();

	/**
	 * @return view slot machine restriction list permission level
	 */
	@NotNull
	BCnPermissionLevel getViewSlotMachineRestrictionListPermissionLevel();

}
