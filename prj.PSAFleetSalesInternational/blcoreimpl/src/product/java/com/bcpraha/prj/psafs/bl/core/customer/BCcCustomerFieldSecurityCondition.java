package com.bcpraha.prj.psafs.bl.core.customer;

import java.util.List;

import com.bcpraha.prj.psafs.bl.core.common.BCcCommonFieldSecurityCondition;

/**
 * <p>
 * Title: {@link BCcCustomerFieldSecurityCondition}
 * </p>
 * <p>
 * Description: Customer field security condition
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author roman.kunovsky
 * @date 23. 1. 2014 16:39:27
 * @version $Rev$
 */
public class BCcCustomerFieldSecurityCondition extends BCcCommonFieldSecurityCondition<BCnCustomerField> implements
		BCiCustomerFieldSecurityCondition {

	/**
	 * Constructs {@link BCcCustomerFieldSecurityCondition}
	 * 
	 * @param aMandatoryFieldList The list of mandatory fields
	 * @param aRecommendedFieldList The list of recommended fields
	 * @param aOptionalFieldList The list of optional fields
	 */
	public BCcCustomerFieldSecurityCondition(
			List<BCnCustomerField> aMandatoryFieldList,
			List<BCnCustomerField> aRecommendedFieldList,
			List<BCnCustomerField> aOptionalFieldList) {
		super(aMandatoryFieldList, aRecommendedFieldList, aOptionalFieldList);
	}

}
