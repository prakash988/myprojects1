package com.bcpraha.prj.psafs.bl.facade.admin.finance.document;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.system.BCiUserTestParameter;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalDocumentTypeTestParameter}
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
public class BCcFinancialApprovalDocumentTypeTestParameter extends BCcCommonTestParameter implements BCiFinancialApprovalDocumentTypeTestParameter {

	private final BCcDataId financialApprovalDocumentTypeId;
	private final String financialApprovalDocumentTypeName;
	private final Integer expectedFinancialApprovalDocumentTypeCount;
	private final BCiFinancialApprovalDocumentTypeExpectedExceptions expectedExceptions;

	/**
	 * Constructs {@link BCcFinancialApprovalDocumentTypeTestParameter}.
	 *
	 * @param aUserTestParameter user test parameter
	 * @param aFinancialApprovalDocumentTypeId Financial approval document type id
	 * @param aFinancialApprovalDocumentTypeName Financial approval document type name
	 * @param aExpectedFinancialApprovalDocumentTypeCount expected financial approval document type count
	 * @param aExpectedExceptions expected exceptions
	 */
	public BCcFinancialApprovalDocumentTypeTestParameter(
			BCiUserTestParameter aUserTestParameter,
			BCcDataId aFinancialApprovalDocumentTypeId,
			String aFinancialApprovalDocumentTypeName,
			int aExpectedFinancialApprovalDocumentTypeCount,
			BCiFinancialApprovalDocumentTypeExpectedExceptions aExpectedExceptions) {
		super(aUserTestParameter);
		financialApprovalDocumentTypeId = aFinancialApprovalDocumentTypeId;
		financialApprovalDocumentTypeName = aFinancialApprovalDocumentTypeName;
		expectedFinancialApprovalDocumentTypeCount = aExpectedFinancialApprovalDocumentTypeCount;
		expectedExceptions = aExpectedExceptions;
	}

	@Override
	public BCcDataId getFinancialApprovalDocumentTypeId() {
		return financialApprovalDocumentTypeId;
	}

	@Override
	public String getFinancialApprovalDocumentTypeName() {
		return financialApprovalDocumentTypeName;
	}

	@Override
	public int getExpectedFinancialApprovalDocumentTypeCount() {
		return expectedFinancialApprovalDocumentTypeCount;
	}

	@Override
	public BCiFinancialApprovalDocumentTypeExpectedExceptions getExpectedExceptions() {
		return expectedExceptions;
	}
}
