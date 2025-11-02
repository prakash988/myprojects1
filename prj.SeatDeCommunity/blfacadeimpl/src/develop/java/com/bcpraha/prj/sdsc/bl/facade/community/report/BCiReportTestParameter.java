package com.bcpraha.prj.sdsc.bl.facade.community.report;

import com.bcpraha.prj.sdsc.bl.common.param.BCiCommonTestParameter;

/**
 * <p>
 * Title: {@link BCiReportTestParameter}
 * </p>
 * <p>
 * Description: Report test parameter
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
public interface BCiReportTestParameter extends BCiCommonTestParameter {

	/**
	 * @return expected exceptions
	 */
	BCiReportExpectedExceptions getExpectedExceptions();
}
