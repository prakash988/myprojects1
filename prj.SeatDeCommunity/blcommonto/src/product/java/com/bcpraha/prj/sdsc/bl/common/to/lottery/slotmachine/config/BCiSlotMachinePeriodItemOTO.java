package com.bcpraha.prj.sdsc.bl.common.to.lottery.slotmachine.config;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnSlotMachineMode;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnSlotMachinePeriodState;

/**
 * <p>
 * Title: {@link BCiSlotMachinePeriodItemOTO}
 * </p>
 * <p>
 * Description: Slot machine period item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 18.09.2017 14:31
 */
@PlTO(idProperty = "slotMachinePeriodId")
@BlTO
public interface BCiSlotMachinePeriodItemOTO extends BCiOutputDataObject {

	/**
	 * @return Identifier of the slot machine period
	 */
	BCcDataId getSlotMachinePeriodId();

	/**
	 * @return is slot machine state
	 */
	BCnSlotMachinePeriodState getState();

	/**
	 * @return slot machine mode
	 */
	BCnSlotMachineMode getSlotMachineMode();

	/**
	 * @return period name
	 */
	String getPeriodName();

	/**
	 * @return title
	 */
	String getTitle();

	/**
	 * @return top line
	 */
	String getTopLine();

	/**
	 * @return description
	 */
	String getDescription();

	/**
	 * @return the start date of the lottery period
	 */
	Date getValidSince();

	/**
	 * @return the end date of the lottery period
	 */
	Date getValidUntil();

}
