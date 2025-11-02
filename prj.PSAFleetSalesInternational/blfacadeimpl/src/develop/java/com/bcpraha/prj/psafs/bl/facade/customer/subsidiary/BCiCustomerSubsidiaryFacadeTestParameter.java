package com.bcpraha.prj.psafs.bl.facade.customer.subsidiary;

import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;

/**
 * <p>
 * Title: {@link BCiCustomerSubsidiaryFacadeTestParameter}
 * </p>
 * <p>
 * Description: Customer subsidiary facade test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 2/8/2022 5:58 PM
 */
public interface BCiCustomerSubsidiaryFacadeTestParameter extends BCiCommonTestParameter {

	/**
	 * @return customer subsidiary test parameter
	 */
	BCiCustomerSubsidiaryTestParameter getCustomerSubsidiaryTestParameter();
}
