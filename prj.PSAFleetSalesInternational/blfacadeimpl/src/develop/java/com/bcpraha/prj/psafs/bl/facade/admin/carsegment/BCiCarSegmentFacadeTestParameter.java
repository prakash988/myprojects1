package com.bcpraha.prj.psafs.bl.facade.admin.carsegment;

import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;

/**
 * <p>
 * Title: {@link BCiCarSegmentFacadeTestParameter}
 * </p>
 * <p>
 * Description: Car segment facade test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 03/02/2021 11:02
 */
public interface BCiCarSegmentFacadeTestParameter extends BCiCommonTestParameter {

	/**
	 * @return car segment configuration test parameter
	 */
	BCiCarSegmentConfigurationTestParameter getCarSegmentConfigurationTestParameter();

	/**
	 * @return car segment test parameter
	 */
	BCiCarSegmentTestParameter getCarSegmentTestParameter();
}
