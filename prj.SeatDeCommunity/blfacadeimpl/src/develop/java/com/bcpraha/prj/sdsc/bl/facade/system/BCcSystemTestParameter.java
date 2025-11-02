package com.bcpraha.prj.sdsc.bl.facade.system;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.sdsc.bl.common.system.BCiUserTestParameter;

/**
 * <p>
 * Title: {@link BCcSystemTestParameter}
 * </p>
 * <p>
 * Description: System test parameter.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author sergio.kriz
 * @date 2/21/2019 9:41 AM
 */
public class BCcSystemTestParameter extends BCcCommonTestParameter implements BCiSystemTestParameter {

	private final BCcDataId systemMessageId;
	private final BCcDataId competitionId;
	private final BCiSystemExpectedExceptions systemExpectedExceptions;

	/**
	 * Constructs {@link BCcCommonTestParameter}
	 *
	 * @param aUserTestParameter user test parameter
	 * @param aSystemMessageId system message id
	 * @param aCompetitionId competition id
	 * @param aSystemExpectedExceptions system expected exceptions
	 */
	public BCcSystemTestParameter(
			BCiUserTestParameter aUserTestParameter,
			BCcDataId aSystemMessageId,
			BCcDataId aCompetitionId, BCiSystemExpectedExceptions aSystemExpectedExceptions) {
		super(aUserTestParameter);
		systemMessageId = aSystemMessageId;
		competitionId = aCompetitionId;
		systemExpectedExceptions = aSystemExpectedExceptions;
	}

	@Override
	public BCcDataId getSystemMessageId() {
		return systemMessageId;
	}

	@Override
	public BCcDataId getCompetitionId() {
		return competitionId;
	}

	@Override
	public BCiSystemExpectedExceptions getExpectedException() {
		return systemExpectedExceptions;
	}
}
