package com.bcpraha.prj.sdsc.bl.facade.system;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.bl.common.param.BCiCommonTestParameter;

/**
 * <p>
 * Title: {@link BCiSystemTestParameter}
 * </p>
 * <p>
 * Description: System test parameters.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author sergio.kriz
 * @date 2/21/2019 9:41 AM
 */
public interface BCiSystemTestParameter extends BCiCommonTestParameter {

	/**
	 * @return system message id
	 */
	BCcDataId getSystemMessageId();

	/**
	 * @return competition id
	 */
	BCcDataId getCompetitionId();

	/**
	 * @return expected exceptions
	 */
	BCiSystemExpectedExceptions getExpectedException();
}
