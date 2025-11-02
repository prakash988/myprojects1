package com.bcpraha.prj.psafs.bl.facade.admin.paymentterm;

import com.bcpraha.common.test.param.BCiExpectedExceptions;

/**
 * <p>
 * Title: {@link BCiPaymentTermLeadTimeExpectedExceptions}
 * </p>
 * <p>
 * Description: Payment term lead time expected exceptions
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 21.03.2023 16:11
 */
public interface BCiPaymentTermLeadTimeExpectedExceptions extends BCiExpectedExceptions {

	/**
	 * @return expected exception for viewing detail for new
	 */
	Class<?> getExpectedViewDetailForNewException();
}
