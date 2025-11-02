package com.bcpraha.prj.psafs.bl.facade.protocol.discount;

import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;

/**
 * <p>
 * Title: {@link BCiProtocolDiscountFacadeTestParameter}
 * </p>
 * <p>
 * Description: protocol discount facade test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 10/19/2020 3:09 AM
 */
public interface BCiProtocolDiscountFacadeTestParameter extends BCiCommonTestParameter {

	/**
	 * @return protocol discount test parameter
	 */
	BCiProtocolDiscountTestParameter getProtocolDiscountTestParameter();

	/**
	 * @return protocol car model test parameter
	 */
	BCiProtocolCarModelTestParameter getProtocolCarModelTestParameter();

	/**
	 * @return protocol car model option test parameter
	 */
	BCiProtocolCarModelOptionTestParameter getProtocolCarModelOptionTestParameter();

	/**
	 * @return protocol car model version test parameter
	 */
	BCiProtocolCarModelVersionTestParameter getProtocolCarModelVersionTestParameter();
}
