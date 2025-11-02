package com.bcpraha.prj.sdbp.bl.facade.planning.monetary.action.extsys;

import com.bcpraha.prj.sdbp.bl.common.param.BCiCommonTestParameter;

/**
 * <p>
 * Title: {@link BCiExternalActionFacadeTestParameter}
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
 * @date 07.04.2020 17:25
 */
public interface BCiExternalActionFacadeTestParameter extends BCiCommonTestParameter {

	/**
	 * @return the external incentive action test parameter
	 */
	BCiExternalIncentiveActionTestParameter getExternalIncentiveActionTestParameter();

	/**
	 * @return the external bank action test parameter
	 */
	BCiExternalBankActionTestParameter getExternalBankActionTestParameter();

	/**
	 * @return the external action test parameter
	 */
	BCiExternalActionTestParameter getExternalActionTestParameter();

}
