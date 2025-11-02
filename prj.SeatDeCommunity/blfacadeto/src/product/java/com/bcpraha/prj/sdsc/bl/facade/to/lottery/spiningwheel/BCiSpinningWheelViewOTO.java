package com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiSpinningWheelViewOTO}
 * </p>
 * <p>
 * Description: Spinning wheel view
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 16.07.2024 11:05
 */
@PlTO
public interface BCiSpinningWheelViewOTO extends BCiOutputDataObject {

	/**
	 * @return identifier of the lottery sale evaluation group
	 */
	@NotNull
	BCcDataId getLotterySaleEvaluationGroupId();

	/**
	 * @return identifier of the lottery period
	 */
	@NotNull
	BCcDataId getLotteryPeriodId();

	/**
	 * @return spinning wheel layout
	 */
	@Valid
	BCiSpinningWheelLayoutOTO getSpinningWheelLayout();

	/**
	 * @return spinning wheel data
	 */
	@Valid
	BCiSpinningWheelDataOTO getSpinningWheelData();

}
