package com.bcpraha.prj.psafs.bl.facade.admin.paymentterm;

import java.util.List;

import org.apache.commons.lang3.tuple.Pair;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptions;
import com.bcpraha.common.test.param.BCiExpectedExceptionsProvider;

/**
 * <p>
 * Title: {@link BCiPaymentTermApprovalTypeTestParameter}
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
 * @date 13.04.2023 10:13
 */
public interface BCiPaymentTermApprovalTypeTestParameter extends BCiExpectedExceptionsProvider<BCiExpectedExceptions> {

	/**
	 * @return payment term approval authorization group pair list
	 */
	List<Pair<BCcDataId, Integer>> getPaymentTermApprovalAuthorizationGroupPairList();
}
