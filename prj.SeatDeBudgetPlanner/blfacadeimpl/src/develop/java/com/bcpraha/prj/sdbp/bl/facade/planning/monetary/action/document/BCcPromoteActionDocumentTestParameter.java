package com.bcpraha.prj.sdbp.bl.facade.planning.monetary.action.document;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptions;
import com.bcpraha.prj.sdbp.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.sdbp.bl.common.system.BCiUserTestParameter;

/**
 * <p>
 * Title: {@link BCcPromoteActionDocumentTestParameter}
 * </p>
 * <p>
 * Description: promote action document facade test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 8/5/2019 11:29 AM
 */
public class BCcPromoteActionDocumentTestParameter extends BCcCommonTestParameter
		implements BCiPromoteActionDocumentTestParameter {

	private final BCcDataId promoteActionId;
	private final BCcDataId promoteActionVersionId;
	private final BCcDataId promoteActionDocumentId;
	private final Integer expectedPromoteActionDocumentCount;
	private final BCiExpectedExceptions expectedExceptions;

	/**
	 * @param aUserTestParameter user test parameter
	 * @param aPromoteActionId identifier of the promote action
	 * @param aPromoteActionVersionId promote action version id
	 * @param aPromoteActionDocumentId identifier of the promote action document
	 * @param aExpectedPromoteActionDocumentCount expected promote action document count
	 * @param aExpectedExceptions expected exceptions
	 */
	public BCcPromoteActionDocumentTestParameter(
			BCiUserTestParameter aUserTestParameter,
			BCcDataId aPromoteActionId,
			BCcDataId aPromoteActionVersionId,
			BCcDataId aPromoteActionDocumentId,
			Integer aExpectedPromoteActionDocumentCount,
			BCiExpectedExceptions aExpectedExceptions) {
		super(aUserTestParameter);
		promoteActionId = aPromoteActionId;
		promoteActionVersionId = aPromoteActionVersionId;
		promoteActionDocumentId = aPromoteActionDocumentId;
		expectedPromoteActionDocumentCount = aExpectedPromoteActionDocumentCount;
		expectedExceptions = aExpectedExceptions;
	}

	@Override
	public BCcDataId getPromoteActionId() {
		return promoteActionId;
	}

	@Override
	public BCcDataId getPromoteActionVersionId() {
		return promoteActionVersionId;
	}

	@Override
	public BCcDataId getPromoteActionDocumentId() {
		return promoteActionDocumentId;
	}

	@Override
	public Integer getExpectedPromoteActionDocumentCount() {
		return expectedPromoteActionDocumentCount;
	}

	@Override
	public BCiExpectedExceptions getExpectedExceptions() {
		return expectedExceptions;
	}
}
