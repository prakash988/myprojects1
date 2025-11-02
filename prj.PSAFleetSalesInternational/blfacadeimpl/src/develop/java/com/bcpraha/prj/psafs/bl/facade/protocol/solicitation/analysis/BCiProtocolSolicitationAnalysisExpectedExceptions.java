package com.bcpraha.prj.psafs.bl.facade.protocol.solicitation.analysis;

import com.bcpraha.common.test.param.BCiExpectedExceptions;

/**
 * <p>
 * Title: {@link BCiProtocolSolicitationAnalysisExpectedExceptions}
 * </p>
 * <p>
 * Description: Protocol solicitation analysis expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 14.11.2023 11:22
 */
public interface BCiProtocolSolicitationAnalysisExpectedExceptions extends BCiExpectedExceptions {

	/**
	 * @return exception
	 */
	Class<?> getExpectedProtocolSolicitationAnalysisTreeDataViewingException();
}
