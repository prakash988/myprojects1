package com.bcpraha.prj.sdbp.bl.facade.planning.monetary.action.extsys;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCcExternalBankActionTestParameter}
 * </p>
 * <p>
 * Description: External bank action test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author sergio kriz
 * @date 4/9/2020 10:37 AM
 */
public class BCcExternalBankActionTestParameter implements BCiExternalBankActionTestParameter {

	private final BCcDataId promoteActionId;
	private final Integer externalBankActionCount;
	private final BCiExternalBankActionExpectedExceptions externalBankActionExpectedExceptions;

	/**
	 * Constructs {@link BCcExternalBankActionTestParameter}
	 *
	 * @param aPromoteActionId the promote action identifier
	 * @param aExternalBankActionCount external bank action count
	 * @param aExternalBankActionExpectedExceptions expected exceptions
	 */
	public BCcExternalBankActionTestParameter(
			BCcDataId aPromoteActionId,
			Integer aExternalBankActionCount,
			BCiExternalBankActionExpectedExceptions aExternalBankActionExpectedExceptions) {
		promoteActionId = aPromoteActionId;
		externalBankActionCount = aExternalBankActionCount;
		externalBankActionExpectedExceptions = aExternalBankActionExpectedExceptions;
	}

	@Override
	public BCcDataId getPromoteActionId() {
		return promoteActionId;
	}

	@Override
	public Integer getExpectedExternalBankActionCount() {
		return externalBankActionCount;
	}

	@Override
	public BCiExternalBankActionExpectedExceptions getExpectedExceptions() {
		return externalBankActionExpectedExceptions;
	}
}
