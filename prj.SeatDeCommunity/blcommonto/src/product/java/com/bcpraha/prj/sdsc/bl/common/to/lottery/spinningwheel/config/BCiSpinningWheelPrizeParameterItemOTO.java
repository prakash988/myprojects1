package com.bcpraha.prj.sdsc.bl.common.to.lottery.spinningwheel.config;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnLotteryPrizeParameterType;

/**
 * <p>
 * Title: {@link BCiSpinningWheelPrizeParameterItemOTO}
 * </p>
 * <p>
 * Description: Spinning wheel prize parameter item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 17.07.2024 12:48
 */
@PlTO(idProperty = "spinningWheelPrizeParameterId")
@BlTO
public interface BCiSpinningWheelPrizeParameterItemOTO extends BCiOutputDataObject {

	/**
	 * @return spinning wheel prize parameter id
	 */
	BCcDataId getSpinningWheelPrizeParameterId();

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
