package com.bcpraha.prj.sdbp.bl.facade.admin.toctextblock;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptions;

/**
 * <p>
 * Title: {@link BCcTocTextBlockPromoteActionTestParameter}
 * </p>
 * <p>
 * Description: Toc Text Block Promote Action Test Parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 12.10.2023 10:44
 */
public class BCcTocTextBlockPromoteActionTestParameter implements BCiTocTextBlockPromoteActionTestParameter{

	private final BCcDataId tocTextBlockId;
	private final Integer expectedTocTextBlockPromoteActionCount;

	private final BCiExpectedExceptions expectedExceptions;

	/**
	 * Constructs {@link BCcTocTextBlockPromoteActionTestParameter}
	 *
	 * @param aTocTextBlockId toc text block id
	 * @param aExpectedTocTextBlockPromoteActionCount expected toc text block promote action count
	 * @param aExpectedExceptions expected exceptions
	 */
	public BCcTocTextBlockPromoteActionTestParameter(
			BCcDataId aTocTextBlockId,
			Integer aExpectedTocTextBlockPromoteActionCount,
			BCiExpectedExceptions aExpectedExceptions) {
		tocTextBlockId = aTocTextBlockId;
		expectedTocTextBlockPromoteActionCount = aExpectedTocTextBlockPromoteActionCount;
		expectedExceptions = aExpectedExceptions;
	}

	@Override
	public BCcDataId getTocTextBlockId() {
		return tocTextBlockId;
	}

	@Override
	public Integer getExpectedTocTextBlockPromoteActionCount() {
		return expectedTocTextBlockPromoteActionCount;
	}

	@Override
	public BCiExpectedExceptions getExpectedExceptions() {
		return expectedExceptions;
	}
}
