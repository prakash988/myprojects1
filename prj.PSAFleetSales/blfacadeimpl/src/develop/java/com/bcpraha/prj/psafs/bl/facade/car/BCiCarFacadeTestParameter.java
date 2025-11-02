package com.bcpraha.prj.psafs.bl.facade.car;

import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;

/**
 * <p>
 * Title: {@link BCiCarFacadeTestParameter}
 * </p>
 * <p>
 * Description: Car facade test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author martin.stepan
 * @date 17.9.2013 8:46:50
 * @version $Rev$
 */
public interface BCiCarFacadeTestParameter extends BCiCommonTestParameter {

	/**
	 * @return car test parameter
	 */
	BCiCarTestParameter getCarTestParameter();

	/**
	 * @return car bonus application test parameter
	 */
	BCiCarBonusApplicationTestParameter getCarBonusApplicationTestParameter();
	
}
