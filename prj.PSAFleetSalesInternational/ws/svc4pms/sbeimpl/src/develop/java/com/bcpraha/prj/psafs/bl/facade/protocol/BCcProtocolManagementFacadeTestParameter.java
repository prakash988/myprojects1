package com.bcpraha.prj.psafs.bl.facade.protocol;

import com.bcpraha.prj.psafs.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.system.BCiUserTestParameter;

/**
 * <p>
 * Title: {@link BCcProtocolManagementFacadeTestParameter}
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
 * @date 23.02.2022 15:42
 */
public class BCcProtocolManagementFacadeTestParameter extends BCcCommonTestParameter implements BCiProtocolManagementFacadeTestParameter {

	private final BCiQueryProtocolChangesOfCustomerForDealerTestParameter queryProtocolChangesOfCustomerForDealerTestParameter;

	/**
	 * Constructs {@link BCcCommonTestParameter}
	 *
	 * @param aUserTestParameter user test parameter
	 * @param aQueryProtocolChangesOfCustomerForDealerTestParameter query protocol changes of customer for dealer test parameter
	 */
	public BCcProtocolManagementFacadeTestParameter(
			BCiUserTestParameter aUserTestParameter,
			BCiQueryProtocolChangesOfCustomerForDealerTestParameter aQueryProtocolChangesOfCustomerForDealerTestParameter) {
		super(aUserTestParameter);
		queryProtocolChangesOfCustomerForDealerTestParameter = aQueryProtocolChangesOfCustomerForDealerTestParameter;
	}

	@Override
	public BCiQueryProtocolChangesOfCustomerForDealerTestParameter getQueryProtocolChangesOfCustomerForDealerTestParameter() {
		return queryProtocolChangesOfCustomerForDealerTestParameter;
	}
}
