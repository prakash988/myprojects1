package com.bcpraha.prj.psafs.bl.facade.news;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.system.BCiUserTestParameter;

/**
 * <p>
 * Title: {@link BCcNewsTestParameter}
 * </p>
 * <p>
 * Description: News test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @date 6.2.2013 23:34:22
 * @version $Rev$
 */
public class BCcNewsTestParameter extends BCcCommonTestParameter implements BCiNewsTestParameter {

	private final Integer expectedNewsCount;
	private final BCcDataId newsId;
	private final BCiNewsExpectedExceptions expectedExceptions;

	/**
	 * Constructs {@link BCcNewsTestParameter}
	 * 
	 * @param aUser Test user
	 * @param aExpectedNewsCount Expected number of news
	 * @param aNewsId Identifier of the "news"
	 * @param aExpectedExceptions Expected exceptions
	 */
	public BCcNewsTestParameter(
			BCiUserTestParameter aUser,
			Integer aExpectedNewsCount,
			BCcDataId aNewsId,
			BCiNewsExpectedExceptions aExpectedExceptions) {

		super(aUser);
		this.expectedNewsCount = aExpectedNewsCount;
		this.newsId = aNewsId;
		this.expectedExceptions = aExpectedExceptions;
	}

	@Override
	public Integer getExpectedNewsCount() {
		return expectedNewsCount;
	}

	@Override
	public BCcDataId getNewsId() {
		return newsId;
	}

	@Override
	public BCiNewsExpectedExceptions getExpectedExceptions() {
		return this.expectedExceptions;
	}
}
