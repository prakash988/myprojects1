package com.bcpraha.prj.psafs.dal.common.finance;

import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalDocumentOriginType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalDocumentOriginTypeEnumUserType}
 * </p>
 * <p>
 * Description: Financial Approval Document Origin Type Enum User Type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 20.02.2023 11:38
 */
public class BCcFinancialApprovalDocumentOriginTypeEnumUserType extends BCcCommonEnumUserType<BCnFinancialApprovalDocumentOriginType> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.finance.BCcFinancialApprovalDocumentOriginTypeEnumUserType";

	/**
	 * Constructs {@link BCcFinancialApprovalDocumentOriginTypeEnumUserType}
	 */
	public BCcFinancialApprovalDocumentOriginTypeEnumUserType() {
		super(BCnFinancialApprovalDocumentOriginType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return false;
	}
}
