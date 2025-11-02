package com.bcpraha.prj.psafs.bl.facade.admin.carbrand;

import com.bcpraha.prj.psafs.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.system.BCiUserTestParameter;

/**
 * <p>
 * Title: {@link BCcCarBrandFacadeTestParameter}
 * </p>
 * <p>
 * Description: Car brand facade test parameter implementation
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 28/02/2021 19:38
 */
public class BCcCarBrandFacadeTestParameter extends BCcCommonTestParameter implements BCiCarBrandFacadeTestParameter {

	private final BCiCarBrandConfigurationTestParameter carBrandConfigurationTestParameter;
	private final BCiCarBrandTestParameter carBrandTestParameter;
	private final BCiExternalCarBrandTestParameter externalCarBrandTestParameter;

	/**
	 * Constructs {@link BCcCarBrandFacadeTestParameter}.
	 *
	 * @param aUserTestParameter user test parameter
	 * @param aCarBrandConfigurationTestParameter car brand configuration test parameter
	 * @param aCarBrandTestParameter car brand test parameter
	 * @param aExternalCarBrandTestParameter external car brand test parameter
	 */
	public BCcCarBrandFacadeTestParameter(
			BCiUserTestParameter aUserTestParameter,
			BCiCarBrandConfigurationTestParameter aCarBrandConfigurationTestParameter,
			BCiCarBrandTestParameter aCarBrandTestParameter, BCiExternalCarBrandTestParameter aExternalCarBrandTestParameter) {

		super(aUserTestParameter);
		carBrandConfigurationTestParameter = aCarBrandConfigurationTestParameter;
		carBrandTestParameter = aCarBrandTestParameter;
		externalCarBrandTestParameter = aExternalCarBrandTestParameter;
	}

	@Override
	public BCiCarBrandConfigurationTestParameter getCarBrandConfigurationTestParameter() {
		return carBrandConfigurationTestParameter;
	}

	@Override
	public BCiCarBrandTestParameter getCarBrandTestParameter() {
		return carBrandTestParameter;
	}

	@Override
	public BCiExternalCarBrandTestParameter getExternalCarBrandTestParameter() {
		return externalCarBrandTestParameter;
	}
}
