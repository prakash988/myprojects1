package com.bcpraha.prj.sdsc.bl.common.to.lottery.slotmachine.config;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnLotteryRestrictionMode;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnLotteryRestrictionType;

/**
 * <p>
 * Title: {@link BCiSlotMachineRestrictionItemOTO}
 * </p>
 * <p>
 * Description: Slot machine restriction id
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 31.10.2017 14:59
 */
@PlTO(idProperty = "slotMachineRestrictionId")
@BlTO
public interface BCiSlotMachineRestrictionItemOTO extends BCiOutputDataObject {

	/**
	 * @return slot machine restriction id
	 */
	BCcDataId getSlotMachineRestrictionId();

	/**
	 * @return restriction type
	 */
	BCnLotteryRestrictionType getRestrictionType();

	/**
	 * @return restriction mode
	 */
	BCnLotteryRestrictionMode getRestrictionMode();

	/**
	 * @return first name
	 */
	String getFirstName();

	/**
	 * @return last name
	 */
	String getLastName();

	/**
	 * @return title
	 */
	String getSlotMachinePeriodTitle();

	/**
	 * @return prize category name
	 */
	String getPrizeCategoryName();

}
