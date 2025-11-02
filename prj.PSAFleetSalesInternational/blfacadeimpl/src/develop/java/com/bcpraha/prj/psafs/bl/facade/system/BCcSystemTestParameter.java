package com.bcpraha.prj.psafs.bl.facade.system;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.system.BCiUserTestParameter;

/**
 * <p>
 * Title: {@link BCcSystemTestParameter}
 * </p>
 * <p>
 * Description: Task test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: $
 * @date 6.2.2013 23:34:22
 */
public class BCcSystemTestParameter extends BCcCommonTestParameter implements BCiSystemTestParameter {

	private final String searchPattern;
	private final Integer expectedUserCount;
	private final BCcDataId systemMessageId;
	private final Integer temporaryDataMaxAge;
	private final Integer expectedDoneTaskCount;
	private final BCiSystemExpectedExceptions systemExpectedExceptions;

	/**
	 * Constructs {@link BCcSystemTestParameter}
	 *
	 * @param aUser Test user
	 * @param aSearchPattern Search pattern
	 * @param aExpectedUserCount Expected number of found users
	 * @param aSystemMessageId Identifier of the system message
	 * @param aTemporaryDataMaxAge temporary data max age
	 * @param aExpectedDoneTaskCount expected finished task count
	 * @param aSystemExpectedExceptions expected exceptions
	 */
	public BCcSystemTestParameter(
			BCiUserTestParameter aUser,
			String aSearchPattern,
			Integer aExpectedUserCount,
			BCcDataId aSystemMessageId,
			Integer aTemporaryDataMaxAge,
			Integer aExpectedDoneTaskCount,
			BCiSystemExpectedExceptions aSystemExpectedExceptions) {
		super(aUser);
		searchPattern = aSearchPattern;
		expectedUserCount = aExpectedUserCount;
		systemMessageId = aSystemMessageId;
		temporaryDataMaxAge = aTemporaryDataMaxAge;
		expectedDoneTaskCount = aExpectedDoneTaskCount;
		systemExpectedExceptions = aSystemExpectedExceptions;
	}

	@Override
	public String getSearchPattern() {
		return searchPattern;
	}

	@Override
	public Integer getExpectedUserCount() {
		return expectedUserCount;
	}

	@Override
	public BCcDataId getSystemMessageId() {
		return this.systemMessageId;
	}

	@Override
	public Integer getTemporaryDataMaxAge() {
		return temporaryDataMaxAge;
	}

	@Override
	public Integer getExpectedDoneTaskCount() {
		return expectedDoneTaskCount;
	}

	@Override
	public BCiSystemExpectedExceptions getExpectedExceptions() {
		return systemExpectedExceptions;
	}
}
