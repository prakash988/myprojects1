package com.bcpraha.prj.psafs.dal.common.query;

import java.math.BigDecimal;
import java.util.Collection;

import com.bcpraha.common.hibernate.querydsl.query.BCsQueryPredicateUtils;
import com.querydsl.core.annotations.QueryDelegate;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.SimpleExpression;

/**
 * <p>
 * Title: {@link com.bcpraha.prj.psafs.dal.common.query.BCsBigDecimalQueryExtensions}
 * </p>
 * <p>
 * Description: Number Query Extensions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 15.05.2020 15:34
 */
public class BCsBigDecimalQueryExtensions {

	/**
	 * @param aField field
	 * @param aValue value
	 * @return predicate equivalent to eq(value) if the value is not null, isNull otherwise
	 */
	@QueryDelegate(BigDecimal.class)
	public static Predicate eqOrNull(SimpleExpression<BigDecimal> aField, BigDecimal aValue) {
		return BCsQueryPredicateUtils.createPredicateOrIsNull(aField, aValue, SimpleExpression::eq);
	}

	/**
	 * @param aField field
	 * @param aValueCollection value collection
	 * @param aIncludeAllForEmptyCollection indicator whether to include all results if the collection is empty
	 * @return in predicate
	 */
	@QueryDelegate(BigDecimal.class)
	public static Predicate in(
			SimpleExpression<BigDecimal> aField,
			Collection<BigDecimal> aValueCollection,
			boolean aIncludeAllForEmptyCollection) {
		return BCsQueryPredicateUtils.createInPredicate(aField, aValueCollection, aIncludeAllForEmptyCollection);
	}

	/**
	 * @param aField field
	 * @param aValues values
	 * @param aIncludeAllForEmptyCollection indicator whether to include all results if the collection is empty
	 * @return in predicate
	 */
	@QueryDelegate(BigDecimal.class)
	public static Predicate in(
			SimpleExpression<BigDecimal> aField,
			BigDecimal[] aValues,
			boolean aIncludeAllForEmptyCollection) {
		return BCsQueryPredicateUtils.createInPredicate(aField, aValues, aIncludeAllForEmptyCollection);
	}
}
