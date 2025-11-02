package com.bcpraha.prj.sdbp.bl.facade.admin.carmodel;

import com.bcpraha.prj.sdbp.bl.common.param.BCiCommonTestParameter;

/**
 * <p>
 * Title: {@link BCiCarModelFacadeTestParameter}
 * </p>
 * <p>
 * Description: Car model facade test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 7/12/2023 2:31 PM
 */
public interface BCiCarModelFacadeTestParameter extends BCiCommonTestParameter {

	/**
	 * Get car model test parameter
	 *
	 * @return car model test parameter
	 */
	BCiCarModelTestParameter getCarModelTestParameter();

	/**
	 * Get car model set test parameter
	 *
	 * @return car model set test parameter
	 */
	BCiCarModelSetTestParameter getCarModelSetTestParameter();
}
