package com.bcpraha.prj.psafs.bl.facade.admin.system;

import com.bcpraha.common.test.param.BCiExpectedExceptions;

/**
 * <p>
 * Title: {@link BCiMarketSystemConfigurationExpectedExceptions}
 * </p>
 * <p>
 * Description: market system configuration expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 03.11.2022 15:32
 */
public interface BCiMarketSystemConfigurationExpectedExceptions extends BCiExpectedExceptions {

	/**
	 * @return expected exception for viewing market system configuration base data
	 */
	Class<?> getExpectedViewMarketSystemConfigurationBaseDataException();
}
