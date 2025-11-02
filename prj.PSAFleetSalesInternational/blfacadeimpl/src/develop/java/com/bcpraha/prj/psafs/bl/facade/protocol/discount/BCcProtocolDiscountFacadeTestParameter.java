package com.bcpraha.prj.psafs.bl.facade.protocol.discount;

import com.bcpraha.prj.psafs.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.system.BCiUserTestParameter;

/**
 * <p>
 * Title: {@link BCcProtocolDiscountFacadeTestParameter}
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
 * @date 10/19/2020 3:17 AM
 */
public class BCcProtocolDiscountFacadeTestParameter extends BCcCommonTestParameter implements BCiProtocolDiscountFacadeTestParameter {

	private final BCiProtocolDiscountTestParameter protocolDiscountTestParameter;
	private final BCiProtocolCarModelTestParameter protocolCarModelTestParameter;
	private final BCiProtocolCarModelOptionTestParameter protocolCarModelOptionTestParameter;
	private final BCiProtocolCarModelVersionTestParameter protocolCarModelVersionTestParameter;

	/**
	 * Constructs {@link BCcProtocolDiscountFacadeTestParameter}
	 *
	 * @param aUserTestParameter user test parameter
	 * @param aProtocolDiscountTestParameter protocol discount test parameter
	 * @param aProtocolCarModelTestParameter protocol car model test parameter
	 * @param aProtocolCarModelOptionTestParameter protocol car model option test parameter
	 * @param aProtocolCarModelVersionTestParameter protocol car model version test parameter
	 */
	public BCcProtocolDiscountFacadeTestParameter(
			BCiUserTestParameter aUserTestParameter,
			BCiProtocolDiscountTestParameter aProtocolDiscountTestParameter,
			BCiProtocolCarModelTestParameter aProtocolCarModelTestParameter,
			BCiProtocolCarModelOptionTestParameter aProtocolCarModelOptionTestParameter,
			BCiProtocolCarModelVersionTestParameter aProtocolCarModelVersionTestParameter) {
		super(aUserTestParameter);
		protocolDiscountTestParameter = aProtocolDiscountTestParameter;
		protocolCarModelTestParameter = aProtocolCarModelTestParameter;
		protocolCarModelOptionTestParameter = aProtocolCarModelOptionTestParameter;
		protocolCarModelVersionTestParameter = aProtocolCarModelVersionTestParameter;
	}

	@Override
	public BCiProtocolDiscountTestParameter getProtocolDiscountTestParameter() {
		return protocolDiscountTestParameter;
	}

	@Override
	public BCiProtocolCarModelTestParameter getProtocolCarModelTestParameter() {
		return protocolCarModelTestParameter;
	}

	@Override
	public BCiProtocolCarModelOptionTestParameter getProtocolCarModelOptionTestParameter() {
		return protocolCarModelOptionTestParameter;
	}

	@Override
	public BCiProtocolCarModelVersionTestParameter getProtocolCarModelVersionTestParameter() {
		return protocolCarModelVersionTestParameter;
	}
}
