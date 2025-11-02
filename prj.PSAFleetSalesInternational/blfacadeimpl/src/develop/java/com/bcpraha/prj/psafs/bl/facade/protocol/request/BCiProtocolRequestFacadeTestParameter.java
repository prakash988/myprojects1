package com.bcpraha.prj.psafs.bl.facade.protocol.request;

import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;

/**
 * <p>
 * Title: {@link BCiProtocolRequestFacadeTestParameter}
 * </p>
 * <p>
 * Description: protocol request facade test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 11/20/2020 10:09 AM
 */
public interface BCiProtocolRequestFacadeTestParameter extends BCiCommonTestParameter {

	/**
	 * @return protocol request test parameter
	 */
	BCiProtocolRequestTestParameter getProtocolRequestTestParameter();

	/**
	 * @return protocol request assignment test parameter
	 */
	BCiProtocolRequestAssignmentTestParameter getProtocolRequestAssignmentTestParameter();

	/**
	 * @return protocol request car model test parameter
	 */
	BCiProtocolRequestCarModelTestParameter getProtocolRequestCarModelTestParameter();

	/**
	 * @return protocol request car model option test parameter
	 */
	BCiProtocolRequestCarModelOptionTestParameter getProtocolRequestCarModelOptionTestParameter();

	/**
	 * @return protocol request car model version test parameter
	 */
	BCiProtocolRequestCarModelVersionTestParameter getProtocolRequestCarModelVersionTestParameter();
}
