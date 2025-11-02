package com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel;

import javax.validation.Valid;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiSpinningWheelGameResultOTO}
 * </p>
 * <p>
 * Description: Spinning wheel game result OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 25.07.2024 12:12
 */
@PlTO
public interface BCiSpinningWheelGameResultOTO extends BCiOutputDataObject {

	/**
	 * @return spinning wheel data OTO
	 */
	@Valid
	BCiSpinningWheelDataOTO getSpinningWheelData();

	/**
	 * @return spinning wheel game result OTO
	 */
	@Valid
	BCiSpinningWheelGameResultDataOTO getSpinningWheelGameResultData();

}
