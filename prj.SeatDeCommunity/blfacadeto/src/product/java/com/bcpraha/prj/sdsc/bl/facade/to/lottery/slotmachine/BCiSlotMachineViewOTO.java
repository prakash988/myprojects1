package com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine;

import javax.validation.Valid;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiSlotMachineViewOTO}
 * </p>
 * <p>
 * Description: Slot machine view OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @version $Rev$
 * @date 2. 8. 2017 10:37:13
 */
@PlTO
public interface BCiSlotMachineViewOTO extends BCiOutputDataObject {

	/**
	 * @return identifier of the lottery sale evaluation group
	 */
	BCcDataId getLotterySaleEvaluationGroupId();

	/**
	 * @return identifier of the lottery period
	 */
	BCcDataId getLotteryPeriodId();

	/**
	 * @return slot machine layout
	 */
	@Valid
	BCiSlotMachineLayoutOTO getSlotMachineLayout();

	/**
	 * @return slot machine data
	 */
	@Valid
	BCiSlotMachineDataOTO getSlotMachineData();

}
