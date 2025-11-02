package com.bcpraha.prj.psafs.bl.facade.admin.paymentterm;

import com.bcpraha.prj.psafs.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.system.BCiUserTestParameter;

/**
 * <p>
 * Title: {@link BCcPaymentTermFacadeTestParameter}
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
 * @date 21.03.2023 17:26
 */
public class BCcPaymentTermFacadeTestParameter extends BCcCommonTestParameter implements BCiPaymentTermFacadeTestParameter {

	private final BCiPaymentTermLeadTimeTestParameter paymentTermLeadTimeTestParameter;
	private final BCiPaymentTermLeadTimeTypeTestParameter paymentTermLeadTimeTypeTestParameter;
	private final BCiPaymentTermApprovalTypeTestParameter paymentTermApprovalTypeTestParameter;

	/**
	 * Constructs {@link BCcPaymentTermFacadeTestParameter}.
	 *
	 * @param aUserTestParameter ...
	 * @param aPaymentTermLeadTimeTestParameter ...
	 * @param aPaymentTermLeadTimeTypeTestParameter ...
	 * @param aPaymentTermApprovalTypeTestParameter ...
	 */
	public BCcPaymentTermFacadeTestParameter(
			BCiUserTestParameter aUserTestParameter,
			BCiPaymentTermLeadTimeTestParameter aPaymentTermLeadTimeTestParameter,
			BCiPaymentTermLeadTimeTypeTestParameter aPaymentTermLeadTimeTypeTestParameter,
			BCiPaymentTermApprovalTypeTestParameter aPaymentTermApprovalTypeTestParameter) {
		super(aUserTestParameter);
		paymentTermLeadTimeTestParameter = aPaymentTermLeadTimeTestParameter;
		paymentTermLeadTimeTypeTestParameter = aPaymentTermLeadTimeTypeTestParameter;
		paymentTermApprovalTypeTestParameter = aPaymentTermApprovalTypeTestParameter;
	}

	@Override
	public BCiPaymentTermLeadTimeTestParameter getPaymentTermLeadTimeTestParameter() {
		return paymentTermLeadTimeTestParameter;
	}

	@Override
	public BCiPaymentTermLeadTimeTypeTestParameter getPaymentTermLeadTimeTypeTestParameter() {
		return paymentTermLeadTimeTypeTestParameter;
	}

	@Override
	public BCiPaymentTermApprovalTypeTestParameter getPaymentTermApprovalTypeTestParameter() {
		return paymentTermApprovalTypeTestParameter;
	}
}
