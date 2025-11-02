package com.bcpraha.prj.sdbp.bl.core.admin;

import java.util.List;

import com.bcpraha.prj.sdbp.bl.core.common.BCcCommonFieldSecurityCondition;

/**
 * <p>
 * Title: {@link BCcCorrectionPlanningParameterFieldSecurityCondition}
 * </p>
 * <p>
 * Description: Correction planning parameter field security condition
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 23. 1. 2014 16:39:27
 */
public class BCcCorrectionPlanningParameterFieldSecurityCondition
		extends BCcCommonFieldSecurityCondition<BCnCorrectionPlanningParameterField>
		implements BCiCorrectionPlanningParameterFieldSecurityCondition {

	/**
	 * Constructs {@link BCcCorrectionPlanningParameterFieldSecurityCondition}
	 *
	 * @param aMandatoryFieldList The list of mandatory fields
	 * @param aRecommendedFieldList The list of recommended fields
	 * @param aOptionalFieldList The list of optional fields
	 */
	public BCcCorrectionPlanningParameterFieldSecurityCondition(
			List<BCnCorrectionPlanningParameterField> aMandatoryFieldList,
			List<BCnCorrectionPlanningParameterField> aRecommendedFieldList,
			List<BCnCorrectionPlanningParameterField> aOptionalFieldList) {
		super(aMandatoryFieldList, aRecommendedFieldList, aOptionalFieldList);
	}

}
