package com.bcpraha.prj.sdsc.bl.common.to.lottery.slotmachine.config;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnLotteryPrizeParameterType;

/**
 * <p>
 * Title: {@link BCiSlotMachinePrizeParameterItemOTO}
 * </p>
 * <p>
 * Description: Slot machine prize parameter item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 18.09.2017 14:50
 */
@PlTO(idProperty = "slotMachinePrizeParameterId")
@BlTO
public interface BCiSlotMachinePrizeParameterItemOTO extends BCiOutputDataObject {

	/**
	 * @return slot machine prize parameter id
	 */
	BCcDataId getSlotMachinePrizeParameterId();

	/**
	 * @return parameter name
	 */
	String getParameterName();

	/**
	 * @return parameter type
	 */
	BCnLotteryPrizeParameterType getParameterType();

	/**
	 * @return is mandatory
	 */
	boolean getIsMandatory();

}
