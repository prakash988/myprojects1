package com.bcpraha.prj.sdbp.bl.facade.admin.toctextblock;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptions;

/**
 * <p>
 * Title: {@link BCcTocTextBlockTestParameter}
 * </p>
 * <p>
 * Description: Toc Text Block Test Parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 02.09.2022 12:01
 */
public class BCcTocTextBlockTestParameter implements BCiTocTextBlockTestParameter {

	private final BCcDataId tocTextBlockId;
	private final BCcDataId tocCategoryId;
	private final Integer expectedTocTextBlockCount;
	private final Integer expectedTocCategoryCount;

	private final BCiExpectedExceptions expectedExceptions;

	/**
	 * Constructs {@link BCcTocTextBlockTestParameter}
	 *
	 * @param aTocTextBlockId toc text block id
	 * @param aTocCategoryId toc category id
	 * @param aExpectedTocTextBlockCount expected toc text block count
	 * @param aExpectedTocCategoryCount expected toc category count
	 * @param aExpectedExceptions expected exceptions
	 */
	public BCcTocTextBlockTestParameter(
			BCcDataId aTocTextBlockId,
			BCcDataId aTocCategoryId,
			Integer aExpectedTocTextBlockCount,
			Integer aExpectedTocCategoryCount,
			BCiExpectedExceptions aExpectedExceptions) {

		tocTextBlockId = aTocTextBlockId;
		tocCategoryId = aTocCategoryId;
		expectedTocTextBlockCount = aExpectedTocTextBlockCount;
		expectedTocCategoryCount = aExpectedTocCategoryCount;
		expectedExceptions = aExpectedExceptions;
	}

	@Override
	public BCcDataId getTocTextBlockId() {
		return tocTextBlockId;
	}

	@Override
	public BCcDataId getTocCategoryId() {
		return tocCategoryId;
	}

	@Override
	public Integer getExpectedTocTextBlockCount() {
		return expectedTocTextBlockCount;
	}

	@Override
	public Integer getExpectedTocCategoryCount() {
		return expectedTocCategoryCount;
	}

	@Override
	public BCiExpectedExceptions getExpectedExceptions() {
		return expectedExceptions;
	}
}
