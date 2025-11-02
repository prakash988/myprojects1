package com.bcpraha.prj.psafs.bl.facade.protocol;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptionsProvider;

/**
 * <p>
 * Title: {@link BCiProfitabilityStudyTestParameter}
 * </p>
 * <p>
 * Description: profitability study test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 7/1/2021 10:40 AM
 */
public interface BCiProfitabilityStudyTestParameter extends BCiExpectedExceptionsProvider<BCiProfitabilityStudyExpectedExceptions> {

	/**
	 * @return protocol id
	 */
	BCcDataId getProtocolId();

	/**
	 * @return protocol request id
	 */
	BCcDataId getProtocolRequestId();

	/**
	 * @return profitability study id
	 */
	BCcDataId getProfitabilityStudyId();
}
