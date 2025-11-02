package com.bcpraha.prj.psafs.bl.facade.admin.paymentterm;

import com.bcpraha.common.test.param.BCiExpectedExceptions;

/**
 * <p>
 * Title: {@link BCiPaymentTermLeadTimeTypeExpectedExceptions}
 * </p>
 * <p>
 * Description: Payment term lead time type expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 21.03.2023 16:12
 */
public interface BCiPaymentTermLeadTimeTypeExpectedExceptions extends BCiExpectedExceptions {

	/**
	 * @return expected exception for viewing detail for new
	 */
	Class<?> getExpectedViewDetailForNewException();
}
