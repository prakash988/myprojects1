package com.bcpraha.prj.sdsc.bl.facade.community.activity;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.sdsc.bl.common.system.BCiUserTestParameter;

/**
 * <p>
 * Title: {@link BCcActivityTestParameter}
 * </p>
 * <p>
 * Description: Activity test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 17. 10. 2016 22:10:03
 * @version $Rev$
 */
public class BCcActivityTestParameter extends BCcCommonTestParameter implements BCiActivityTestParameter {

	private final BCcDataId memberId;
	private final Integer expectedActivityCount;

	private final BCiActivityExpectedExceptions expectedExceptions;

	/**
	 * Constructs {@link BCcActivityTestParameter}
	 * 
	 * @param aUserTestParameter user test parameter
	 * @param aMemberId identifier of the member
	 * @param aExpectedActivityCount the expected number of the activities
	 * @param aExpectedExceptions expected exceptions
	 */
	public BCcActivityTestParameter(
			BCiUserTestParameter aUserTestParameter,
			BCcDataId aMemberId,
			Integer aExpectedActivityCount,
			BCiActivityExpectedExceptions aExpectedExceptions) {
		super(aUserTestParameter);

		memberId = aMemberId;
		expectedActivityCount = aExpectedActivityCount;

		expectedExceptions = aExpectedExceptions;
	}

	@Override
	public BCcDataId getMemberId() {
		return memberId;
	}

	@Override
	public Integer getExpectedActivityCount() {
		return expectedActivityCount;
	}

	@Override
	public BCiActivityExpectedExceptions getExpectedExceptions() {
		return expectedExceptions;
	}

}
