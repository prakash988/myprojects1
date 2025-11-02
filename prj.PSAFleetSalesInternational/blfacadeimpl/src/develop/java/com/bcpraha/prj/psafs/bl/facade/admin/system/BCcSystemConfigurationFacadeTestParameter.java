package com.bcpraha.prj.psafs.bl.facade.admin.system;

import com.bcpraha.prj.psafs.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.system.BCiUserTestParameter;

/**
 * <p>
 * Title: {@link BCcSystemConfigurationFacadeTestParameter}
 * </p>
 * <p>
 * Description: BCicystemConfigurationFacadeTestParameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 25.10.2022 10:30
 */
public class BCcSystemConfigurationFacadeTestParameter extends BCcCommonTestParameter implements BCiSystemConfigurationFacadeTestParameter{

	private final BCiMarketSystemConfigurationTestParameter marketSystemConfigurationTestParameter;
	private final BCiMarketMandantSystemConfigurationTestParameter marketMandantSystemConfigurationTestParameter;
	private final BCiExternalSystemConfigurationTestParameter externalSystemConfigurationTestParameter;

	/**
	 * Constructs {@link BCcSystemConfigurationFacadeTestParameter}
	 *
	 * @param aUserTestParameter user parameter
	 * @param aMarketSystemConfigurationTestParameter aMarketSystemConfigurationTestParameter
	 * @param aMarketMandantSystemConfigurationTestParameter aMarketMandantSystemConfigurationTestParameter
	 * @param aExternalSystemConfigurationTestParameter aExternalSystemConfigurationTestParameter
	 */
	public BCcSystemConfigurationFacadeTestParameter(
			BCiUserTestParameter aUserTestParameter,
			BCiMarketSystemConfigurationTestParameter aMarketSystemConfigurationTestParameter,
			BCiMarketMandantSystemConfigurationTestParameter aMarketMandantSystemConfigurationTestParameter,
			BCiExternalSystemConfigurationTestParameter aExternalSystemConfigurationTestParameter) {
		super(aUserTestParameter);
		marketSystemConfigurationTestParameter = aMarketSystemConfigurationTestParameter;
		marketMandantSystemConfigurationTestParameter = aMarketMandantSystemConfigurationTestParameter;
		externalSystemConfigurationTestParameter = aExternalSystemConfigurationTestParameter;
	}

	@Override
	public BCiMarketSystemConfigurationTestParameter getMarketSystemConfigurationTestParameter() {
		return marketSystemConfigurationTestParameter;
	}

	@Override
	public BCiMarketMandantSystemConfigurationTestParameter getMarketMandantSystemConfigurationTestParameter() {
		return marketMandantSystemConfigurationTestParameter;
	}

	@Override
	public BCiExternalSystemConfigurationTestParameter getExternalSystemConfigurationTestParameter() {
		return externalSystemConfigurationTestParameter;
	}
}
