package com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel;

import java.util.List;

import javax.validation.Valid;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiSpinningWheelPrizeSelectionITO}
 * </p>
 * <p>
 * Description: Spinning wheel prize selection ITO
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
 * @date 11. 8. 2017 13:42:09
 */
@PlTO
public interface BCiSpinningWheelPrizeSelectionITO extends BCiInputDataObject {

	/**
	 * @return the identifier of the lottery draw
	 */
	BCcDataId getLotteryDrawId();

	/**
	 * @return identifier of the lottery prize
	 */
	BCcDataId getLotteryPrizeId();

	/**
	 * @return prize parameter list
	 */
	@Valid
	List<BCiSpinningWheelPrizeParameterITO> getPrizeParameterList();

}
