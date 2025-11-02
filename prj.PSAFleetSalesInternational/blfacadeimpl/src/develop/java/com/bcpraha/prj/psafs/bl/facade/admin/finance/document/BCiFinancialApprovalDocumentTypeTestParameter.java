package com.bcpraha.prj.psafs.bl.facade.admin.finance.document;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptionsProvider;
import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalDocumentTypeTestParameter}
 * </p>
 * <p>
 * Description: Financial Approval Document Type test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 05.08.2022 09:33
 */
public interface BCiFinancialApprovalDocumentTypeTestParameter
		extends BCiCommonTestParameter, BCiExpectedExceptionsProvider<BCiFinancialApprovalDocumentTypeExpectedExceptions> {

	/**
	 * @return FinancialApprovalDocumentType id
	 */
	BCcDataId getFinancialApprovalDocumentTypeId();

	/**
	 * @return FinancialApprovalDocumentType name
	 */
	String getFinancialApprovalDocumentTypeName();

	/**
	 * @return expected number of found financial approval document types
	 */
	int getExpectedFinancialApprovalDocumentTypeCount();

}
