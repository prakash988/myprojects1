package com.bcpraha.prj.sdbp.bl.core.admin;

import java.util.List;

import com.bcpraha.prj.sdbp.bl.core.common.BCcCommonFieldSecurityCondition;

/**
 * <p>
 * Title: {@link BCcTransportPlanningParameterFieldSecurityCondition}
 * </p>
 * <p>
 * Description: Transport planning parameter field security condition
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
public class BCcTransportPlanningParameterFieldSecurityCondition extends BCcCommonFieldSecurityCondition<BCnTransportPlanningParameterField>
		implements BCiTransportPlanningParameterFieldSecurityCondition {

	/**
	 * Constructs {@link BCcTransportPlanningParameterFieldSecurityCondition}
	 *
	 * @param aMandatoryFieldList The list of mandatory fields
	 * @param aRecommendedFieldList The list of recommended fields
	 * @param aOptionalFieldList The list of optional fields
	 */
	public BCcTransportPlanningParameterFieldSecurityCondition(
			List<BCnTransportPlanningParameterField> aMandatoryFieldList,
			List<BCnTransportPlanningParameterField> aRecommendedFieldList,
			List<BCnTransportPlanningParameterField> aOptionalFieldList) {
		super(aMandatoryFieldList, aRecommendedFieldList, aOptionalFieldList);
	}

}
