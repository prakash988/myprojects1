package com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine;

import java.util.List;

import javax.validation.Valid;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiSlotMachinePrizeParameterDataOTO}
 * </p>
 * <p>
 * Description: Slot machine prize parameter data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 10. 8. 2017 16:31:20
 * @version $Rev$
 */
@PlTO
public interface BCiSlotMachinePrizeParameterDataOTO extends BCiOutputDataObject {

	/**
	 * @return prize parameter list
	 */
	@Valid
	List<BCiSlotMachinePrizeParameterOTO> getPrizeParameterList();

}
