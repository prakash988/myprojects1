package com.bcpraha.prj.sdsc.bl.facade.community.report;

import com.bcpraha.prj.sdsc.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.sdsc.bl.common.system.BCiUserTestParameter;

/**
 * <p>
 * Title: {@link BCcReportTestParameter}
 * </p>
 * <p>
 * Description: Report test parameter implementation
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 2/4/2020 9:28 AM
 */
public class BCcReportTestParameter extends BCcCommonTestParameter implements BCiReportTestParameter {

	private final BCiReportExpectedExceptions expectedExceptions;

	/**
	 * Constructs {@link BCcReportTestParameter}
	 *
	 * @param aUserTestParameter user test parameter
	 * @param aExpectedExceptions expected exceptions
	 */
	public BCcReportTestParameter(BCiUserTestParameter aUserTestParameter, BCiReportExpectedExceptions aExpectedExceptions) {
		super(aUserTestParameter);
		expectedExceptions = aExpectedExceptions;
	}

	@Override
	public BCiReportExpectedExceptions getExpectedExceptions() {
		return expectedExceptions;
	}
}
