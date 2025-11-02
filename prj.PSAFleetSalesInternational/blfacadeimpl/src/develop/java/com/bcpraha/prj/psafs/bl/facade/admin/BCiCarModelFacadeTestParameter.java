package com.bcpraha.prj.psafs.bl.facade.admin;

import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;

/**
 * <p>
 * Title: {@link BCiCarModelFacadeTestParameter}
 * </p>
 * <p>
 * Description: BCiCarModelFacadeTestParameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Tomas Zvara
 * @version $Rev$
 * @date 31. 5. 2018 12:39
 */
public interface BCiCarModelFacadeTestParameter extends BCiCommonTestParameter {

	/**
	 * @return Car model test parameter
	 */
	BCiCarModelTestParameter getCarModelTestParameter();

	/**
	 * @return car model version test parameter
	 */
	BCiCarModelVersionTestParameter getCarModelVersionTestParameter();

	/**
	 * @return Car model set test parameter
	 */
	BCiCarModelSetTestParameter getCarModelSetTestParameter();

	/**
	 * @return Car model history test parameter
	 */
	BCiCarModelHistoryTestParameter getCarModelHistoryTestParameter();

	/**
	 * @return CAP reference test parameter
	 */
	BCiCapReferenceTestParameter getCapReferenceTestParameter();
}
