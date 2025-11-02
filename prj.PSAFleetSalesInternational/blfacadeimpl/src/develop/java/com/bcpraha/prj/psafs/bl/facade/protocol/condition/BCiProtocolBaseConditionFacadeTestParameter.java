package com.bcpraha.prj.psafs.bl.facade.protocol.condition;

import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;

/**
 * <p>
 * Title: {@link BCiProtocolBaseConditionFacadeTestParameter}
 * </p>
 * <p>
 * Description: protocol facade test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 8/26/2020 9:15 AM
 */
public interface BCiProtocolBaseConditionFacadeTestParameter extends BCiCommonTestParameter {

	/**
	 * @return protocol base condition test parameter
	 */
	BCiProtocolBaseConditionTestParameter getProtocolBaseConditionTestParameter();

	/**
	 * @return protocol base condition car model test parameter
	 */
	BCiProtocolBaseConditionCarModelTestParameter getProtocolBaseConditionCarModelTestParameter();

	/**
	 * @return protocol base condition option test parameter
	 */
	BCiProtocolBaseConditionOptionTestParameter getProtocolBaseConditionOptionTestParameter();

	/**
	 * @return protocol base condition car model version test parameter
	 */
	BCiProtocolBaseConditionCarModelVersionTestParameter getProtocolBaseConditionCarModelVersionTestParameter();
}
