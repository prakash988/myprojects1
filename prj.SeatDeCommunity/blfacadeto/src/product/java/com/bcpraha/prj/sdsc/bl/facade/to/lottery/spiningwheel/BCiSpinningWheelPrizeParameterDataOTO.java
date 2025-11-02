package com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel;

import java.util.List;

import javax.validation.Valid;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiSpinningWheelPrizeParameterDataOTO}
 * </p>
 * <p>
 * Description: Spinning wheel prize parameter data OTO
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
 * @date 10. 8. 2017 16:31:20
 */
@PlTO
public interface BCiSpinningWheelPrizeParameterDataOTO extends BCiOutputDataObject {

	/**
	 * @return prize parameter list
	 */
	@Valid
	List<BCiSpinningWheelPrizeParameterOTO> getPrizeParameterList();

}
