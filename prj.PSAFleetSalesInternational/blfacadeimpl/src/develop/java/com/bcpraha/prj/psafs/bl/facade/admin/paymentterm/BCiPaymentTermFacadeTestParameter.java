package com.bcpraha.prj.psafs.bl.facade.admin.paymentterm;

import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;

/**
 * <p>
 * Title: {@link BCiPaymentTermFacadeTestParameter}
 * </p>
 * <p>
 * Description: Payment term facade test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 21.03.2023 16:06
 */
public interface BCiPaymentTermFacadeTestParameter extends BCiCommonTestParameter {

	/**
	 * @return payment term lead time test parameter
	 */
	BCiPaymentTermLeadTimeTestParameter getPaymentTermLeadTimeTestParameter();

	/**
	 * @return payment term lead time type test parameter
	 */
	BCiPaymentTermLeadTimeTypeTestParameter getPaymentTermLeadTimeTypeTestParameter();

	/**
	 * @return payment term approval type test parameter
	 */
	BCiPaymentTermApprovalTypeTestParameter getPaymentTermApprovalTypeTestParameter();
}
