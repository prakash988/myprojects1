package com.bcpraha.prj.psafs.bl.facade.admin.system;

import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;

/**
 * <p>
 * Title: {@link BCiSystemConfigurationFacadeTestParameter}
 * </p>
 * <p>
 * Description: BCiSystemConfigurationFacadeTestParameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 25.10.2022 10:21
 */
public interface BCiSystemConfigurationFacadeTestParameter extends BCiCommonTestParameter {

	/**
	 * @return Market system configuration test parameter
	 */
	BCiMarketSystemConfigurationTestParameter getMarketSystemConfigurationTestParameter();

	/**
	 * @return Market mandant system configuration test parameter
	 */
	BCiMarketMandantSystemConfigurationTestParameter getMarketMandantSystemConfigurationTestParameter();

	/**
	 * @return External system configuration test parameter
	 */
	BCiExternalSystemConfigurationTestParameter getExternalSystemConfigurationTestParameter();
}
