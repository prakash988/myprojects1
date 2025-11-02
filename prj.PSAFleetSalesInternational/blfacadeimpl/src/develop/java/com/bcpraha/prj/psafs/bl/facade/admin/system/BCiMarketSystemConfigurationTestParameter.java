package com.bcpraha.prj.psafs.bl.facade.admin.system;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptionsProvider;

/**
 * <p>
 * Title: {@link BCiMarketSystemConfigurationTestParameter}
 * </p>
 * <p>
 * Description: BCiMarketSystemConfigurationTestParameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 03.11.2022 12:23
 */
public interface BCiMarketSystemConfigurationTestParameter extends BCiExpectedExceptionsProvider<BCiMarketSystemConfigurationExpectedExceptions> {

	/**
	 * @return market id
	 */
	BCcDataId getMarketId();

	/**
	 * @return expected number of found market mandant system configurations
	 */
	int getExpectedMarketSystemConfigurationCount();
}
