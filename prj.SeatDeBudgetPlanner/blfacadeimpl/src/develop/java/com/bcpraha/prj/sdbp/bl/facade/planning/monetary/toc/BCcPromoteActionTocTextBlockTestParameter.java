package com.bcpraha.prj.sdbp.bl.facade.planning.monetary.toc;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCcPromoteActionTocTextBlockTestParameter}
 * </p>
 * <p>
 * Description: Test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 09.09.2022 11:30
 */
public class BCcPromoteActionTocTextBlockTestParameter implements BCiPromoteActionTocTextBlockTestParameter {

	private final BCcDataId promoteActionVersionId;
	private final BCcDataId tocTextBlockId;
	private final BCcDataId promoteActionTocTextBlockId;
	private final BCiPromoteActionTocTextBlockExpectedExceptions expectedExceptions;

	/**
	 * @param aPromoteActionVersionId ..
	 * @param aTocTextBlockId ..
	 * @param aPromoteActionTocTextBlockId ..
	 * @param aExpectedExceptions ..
	 */
	public BCcPromoteActionTocTextBlockTestParameter(
			BCcDataId aPromoteActionVersionId,
			BCcDataId aTocTextBlockId,
			BCcDataId aPromoteActionTocTextBlockId,
			BCiPromoteActionTocTextBlockExpectedExceptions aExpectedExceptions) {
		promoteActionVersionId = aPromoteActionVersionId;
		tocTextBlockId = aTocTextBlockId;
		promoteActionTocTextBlockId = aPromoteActionTocTextBlockId;
		expectedExceptions = aExpectedExceptions;
	}

	@Override
	public BCcDataId getPromoteActionVersionId() {
		return promoteActionVersionId;
	}

	@Override
	public BCcDataId getTocTextBlockId() {
		return tocTextBlockId;
	}

	@Override
	public BCcDataId getPromoteActionTocTextBlockId() {
		return promoteActionTocTextBlockId;
	}

	@Override
	public BCiPromoteActionTocTextBlockExpectedExceptions getExpectedExceptions() {
		return expectedExceptions;
	}
}
