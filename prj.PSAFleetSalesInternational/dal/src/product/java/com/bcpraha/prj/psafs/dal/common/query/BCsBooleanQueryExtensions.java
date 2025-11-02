package com.bcpraha.prj.psafs.dal.common.query;

import com.bcpraha.common.hibernate.querydsl.query.BCsQueryPredicateUtils;
import com.querydsl.core.annotations.QueryDelegate;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.SimpleExpression;

/**
 * <p>
 * Title: {@link com.bcpraha.prj.psafs.dal.common.query.BCsBooleanQueryExtensions}
 * </p>
 * <p>
 * Description: Boolean Query Extensions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 04.05.2020 11:10
 */
public class BCsBooleanQueryExtensions {

	/**
	 * @param aField field
	 * @param aValue value
	 * @return predicate equivalent to eq(value) if the value is not null, isNull otherwise
	 */
	@QueryDelegate(Boolean.class)
	public static Predicate eqOrNull(SimpleExpression<Boolean> aField, Boolean aValue) {
		return BCsQueryPredicateUtils.createPredicateOrIsNull(aField, aValue, SimpleExpression::eq);
	}
}
