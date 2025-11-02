package com.bcpraha.prj.psafs.bl.core.finance;

import java.util.List;

import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalFieldType;
import com.bcpraha.prj.psafs.bl.core.common.BCcCommonFieldSecurityCondition;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalFieldSecurityCondition}
 * </p>
 * <p>
 * Description: Financial approval field security condition
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 30.11.2022 15:21
 */
public class BCcFinancialApprovalFieldSecurityCondition extends BCcCommonFieldSecurityCondition<BCnFinancialApprovalFieldType> implements
		BCiFinancialApprovalFieldSecurityCondition {

	/**
	 * Constructs {@link BCcCommonFieldSecurityCondition}
	 *
	 * @param aMandatoryFieldList The list of mandatory fields
	 * @param aRecommendedFieldList The list of recommended fields
	 * @param aOptionalFieldList The list of optional fields
	 */
	public BCcFinancialApprovalFieldSecurityCondition(
			List<BCnFinancialApprovalFieldType> aMandatoryFieldList,
			List<BCnFinancialApprovalFieldType> aRecommendedFieldList,
			List<BCnFinancialApprovalFieldType> aOptionalFieldList) {
		super(aMandatoryFieldList, aRecommendedFieldList, aOptionalFieldList);
	}
}
