package com.bcpraha.prj.psafs.bl.facade.admin.paymentterm;

import java.util.List;

import org.apache.commons.lang3.tuple.Pair;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptions;

/**
 * <p>
 * Title: {@link BCcPaymentTermApprovalTypeTestParameter}
 * </p>
 * <p>
 * Description: payment term approval type test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 13.04.2023 10:23
 */
public class BCcPaymentTermApprovalTypeTestParameter implements BCiPaymentTermApprovalTypeTestParameter {

	private final List<Pair<BCcDataId, Integer>> paymentTermApprovalAuthorizationGroupPairList;
	private final BCiExpectedExceptions expectedExceptions;

	/**
	 * @param aPaymentTermApprovalAuthorizationGroupPairList ...
	 * @param aExpectedExceptions ...
	 */
	public BCcPaymentTermApprovalTypeTestParameter(
			List<Pair<BCcDataId, Integer>> aPaymentTermApprovalAuthorizationGroupPairList,
			BCiExpectedExceptions aExpectedExceptions) {
		paymentTermApprovalAuthorizationGroupPairList = aPaymentTermApprovalAuthorizationGroupPairList;
		expectedExceptions = aExpectedExceptions;
	}

	@Override
	public List<Pair<BCcDataId, Integer>> getPaymentTermApprovalAuthorizationGroupPairList() {
		return paymentTermApprovalAuthorizationGroupPairList;
	}

	@Override
	public BCiExpectedExceptions getExpectedExceptions() {
		return expectedExceptions;
	}
}
