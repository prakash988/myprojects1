package com.bcpraha.prj.sdbp.bl.core.admin;

import java.util.List;

import com.bcpraha.prj.sdbp.bl.core.common.BCcCommonFieldSecurityCondition;

/**
 * <p>
 * Title: {@link BCcStockPlanningParameterFieldSecurityCondition}
 * </p>
 * <p>
 * Description: Stock planning parameter field security condition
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
public class BCcStockPlanningParameterFieldSecurityCondition extends BCcCommonFieldSecurityCondition<BCnStockPlanningParameterField>
		implements BCiStockPlanningParameterFieldSecurityCondition {

	/**
	 * Constructs {@link BCcStockPlanningParameterFieldSecurityCondition}
	 *
	 * @param aMandatoryFieldList The list of mandatory fields
	 * @param aRecommendedFieldList The list of recommended fields
	 * @param aOptionalFieldList The list of optional fields
	 */
	public BCcStockPlanningParameterFieldSecurityCondition(
			List<BCnStockPlanningParameterField> aMandatoryFieldList,
			List<BCnStockPlanningParameterField> aRecommendedFieldList,
			List<BCnStockPlanningParameterField> aOptionalFieldList) {
		super(aMandatoryFieldList, aRecommendedFieldList, aOptionalFieldList);
	}

}
