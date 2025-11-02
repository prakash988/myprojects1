package com.bcpraha.prj.psafs.bl.core.customer;

import java.util.List;

import com.bcpraha.prj.psafs.bl.core.common.BCcCommonFieldSecurityCondition;

/**
 * <p>
 * Title: {@link BCcCustomerPersonFieldSecurityCondition}
 * </p>
 * <p>
 * Description: Customer person field security condition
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
public class BCcCustomerPersonFieldSecurityCondition extends BCcCommonFieldSecurityCondition<BCnCustomerPersonField> implements
		BCiCustomerPersonFieldSecurityCondition {

	/**
	 * Constructs {@link BCcCustomerPersonFieldSecurityCondition}
	 * 
	 * @param aMandatoryFieldList The list of mandatory fields
	 * @param aRecommendedFieldList The list of recommended fields
	 * @param aOptionalFieldList The list of optional fields
	 */
	public BCcCustomerPersonFieldSecurityCondition(
			List<BCnCustomerPersonField> aMandatoryFieldList,
			List<BCnCustomerPersonField> aRecommendedFieldList,
			List<BCnCustomerPersonField> aOptionalFieldList) {
		super(aMandatoryFieldList, aRecommendedFieldList, aOptionalFieldList);
	}

}
