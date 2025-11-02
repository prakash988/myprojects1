package com.bcpraha.prj.sdbp.bl.facade.planning.monetary.action.extsys;

import com.bcpraha.prj.sdbp.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.sdbp.bl.common.system.BCiUserTestParameter;

/**
 * <p>
 * Title: {@link BCcExternalActionFacadeTestParameter}
 * </p>
 * <p>
 * Description: External action facade test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 07.04.2020 17:29
 */
public class BCcExternalActionFacadeTestParameter extends BCcCommonTestParameter implements BCiExternalActionFacadeTestParameter {

	private final BCiExternalIncentiveActionTestParameter externalIncentiveActionTestParameter;
	private final BCiExternalBankActionTestParameter externalBankActionTestParameter;
	private final BCiExternalActionTestParameter externalActionTestParameter;

	/**
	 * Constructs {@link BCcCommonTestParameter}
	 *
	 * @param aUserTestParameter user test parameter
	 * @param aExternalIncentiveActionTestParameter external incentive action test parameter
	 * @param aExternalBankActionTestParameter external bank action test parameter
	 * @param aExternalActionTestParameter external action test parameter
	 */
	public BCcExternalActionFacadeTestParameter(
			BCiUserTestParameter aUserTestParameter,
			BCiExternalIncentiveActionTestParameter aExternalIncentiveActionTestParameter,
			BCiExternalBankActionTestParameter aExternalBankActionTestParameter,
			BCiExternalActionTestParameter aExternalActionTestParameter) {
		super(aUserTestParameter);
		externalIncentiveActionTestParameter = aExternalIncentiveActionTestParameter;
		externalBankActionTestParameter = aExternalBankActionTestParameter;
		externalActionTestParameter = aExternalActionTestParameter;
	}

	@Override
	public BCiExternalIncentiveActionTestParameter getExternalIncentiveActionTestParameter() {
		return externalIncentiveActionTestParameter;
	}

	@Override
	public BCiExternalBankActionTestParameter getExternalBankActionTestParameter() {
		return externalBankActionTestParameter;
	}

	@Override
	public BCiExternalActionTestParameter getExternalActionTestParameter() {
		return externalActionTestParameter;
	}

}
