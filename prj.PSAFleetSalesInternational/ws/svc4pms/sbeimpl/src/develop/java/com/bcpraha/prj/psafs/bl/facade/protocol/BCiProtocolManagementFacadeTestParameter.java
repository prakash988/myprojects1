package com.bcpraha.prj.psafs.bl.facade.protocol;

import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;

/**
 * <p>
 * Title: {@link BCiProtocolManagementFacadeTestParameter}
 * </p>
 * <p>
 * Description: Protocol Management Facade Test Parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 21.02.2022 15:08
 */
public interface BCiProtocolManagementFacadeTestParameter extends BCiCommonTestParameter {

	/**
	 * @return query protocol changes of customer for dealer test parameter
	 */
	BCiQueryProtocolChangesOfCustomerForDealerTestParameter getQueryProtocolChangesOfCustomerForDealerTestParameter();
}
