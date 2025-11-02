package com.bcpraha.prj.psafs.bl.facade.admin;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptions;
import com.bcpraha.common.test.param.BCiExpectedExceptionsProvider;

/**
 * <p>
 * Title: {@link BCiCarModelHistoryTestParameter}
 * </p>
 * <p>
 * Description: car model history test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 5/24/2021 8:21 AM
 */
public interface BCiCarModelHistoryTestParameter extends BCiExpectedExceptionsProvider<BCiExpectedExceptions> {

	/**
	 * @return car model ID
	 */
	BCcDataId getCarModelId();

	/**
	 * @return expected car model history count
	 */
	Integer getExpectedCarModelHistoryCount();
}
