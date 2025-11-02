package com.bcpraha.prj.psafs.bl.facade.admin.system;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptionsProvider;

/**
 * <p>
 * Title: {@link BCiMarketMandantSystemConfigurationTestParameter}
 * </p>
 * <p>
 * Description: BCiMarketMandantSystemConfigurationTestParameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 25.10.2022 10:23
 */
public interface BCiMarketMandantSystemConfigurationTestParameter extends BCiExpectedExceptionsProvider<BCiMarketMandantSystemConfigurationExpectedExceptions> {

	/**
	 * @return market id
	 */
	BCcDataId getMarketId();

	/**
	 * @return system configuration id
	 */
	BCcDataId getSystemConfigurationId();

	/**
	 * @return expected number of found market mandant system configurations
	 */
	int getExpectedMarketMandantSystemConfigurationCount();
}
