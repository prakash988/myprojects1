package com.bcpraha.prj.psafs.bl.core.common;

import java.util.List;

/**
 * <p>
 * Title: {@link BCcCommonFieldSecurityCondition}
 * </p>
 * <p>
 * Description: Common field security condition
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author roman.kunovsky
 * @date 23. 1. 2014 15:30:37
 * @version $Rev$
 */
public class BCcCommonFieldSecurityCondition<T extends Enum<T>> implements BCiCommonFieldSecurityCondition<T> {

	private final List<T> mandatoryFieldList;
	private final List<T> recommendedFieldList;
	private final List<T> optionalFieldList;

	/**
	 * Constructs {@link BCcCommonFieldSecurityCondition}
	 * 
	 * @param aMandatoryFieldList The list of mandatory fields
	 * @param aRecommendedFieldList The list of recommended fields
	 * @param aOptionalFieldList The list of optional fields
	 */
	public BCcCommonFieldSecurityCondition(List<T> aMandatoryFieldList, List<T> aRecommendedFieldList, List<T> aOptionalFieldList) {
		super();
		mandatoryFieldList = aMandatoryFieldList;
		recommendedFieldList = aRecommendedFieldList;
		optionalFieldList = aOptionalFieldList;
	}

	@Override
	public List<T> getMandatoryFieldList() {
		return mandatoryFieldList;
	}

	@Override
	public List<T> getRecommendedFieldList() {
		return recommendedFieldList;
	}

	@Override
	public List<T> getOptionalFieldList() {
		return optionalFieldList;
	}

}
