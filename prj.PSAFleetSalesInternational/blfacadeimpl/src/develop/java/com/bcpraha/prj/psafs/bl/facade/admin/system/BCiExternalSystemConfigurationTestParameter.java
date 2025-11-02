package com.bcpraha.prj.psafs.bl.facade.admin.system;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptions;
import com.bcpraha.common.test.param.BCiExpectedExceptionsProvider;

/**
 * <p>
 * Title: {@link BCiExternalSystemConfigurationTestParameter}
 * </p>
 * <p>
 * Description: BCiExternalSystemConfigurationTestParameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 04.11.2022 9:36
 */
public interface BCiExternalSystemConfigurationTestParameter extends BCiExpectedExceptionsProvider<BCiExpectedExceptions> {

	/**
	 * @return market id
	 */
	BCcDataId getMarketId();

	/**
	 * @return external system configuration id
	 */
	BCcDataId getExternalSystemConfigurationId();

	/**
	 * @return expected number of found external system configurations
	 */
	int getExpectedExternalSystemConfigurationCount();
}