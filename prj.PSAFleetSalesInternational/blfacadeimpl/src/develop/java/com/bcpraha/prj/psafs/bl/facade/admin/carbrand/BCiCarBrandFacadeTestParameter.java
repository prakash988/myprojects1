package com.bcpraha.prj.psafs.bl.facade.admin.carbrand;

import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;

/**
 * <p>
 * Title: {@link BCiCarBrandFacadeTestParameter}
 * </p>
 * <p>
 * Description: Car brand facade test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 28/02/2021 18:36
 */
public interface BCiCarBrandFacadeTestParameter extends BCiCommonTestParameter {

	/**
	 * @return car brand configuration test parameter
	 */
	BCiCarBrandConfigurationTestParameter getCarBrandConfigurationTestParameter();

	/**
	 * @return car brand test parameter
	 */
	BCiCarBrandTestParameter getCarBrandTestParameter();

	/**
	 * @return external car brand test parameter
	 */
	BCiExternalCarBrandTestParameter getExternalCarBrandTestParameter();

}
