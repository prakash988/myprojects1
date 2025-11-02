package com.bcpraha.prj.psafs.dal.common.query;

import java.util.Collection;

import com.bcpraha.common.hibernate.querydsl.query.BCsQueryPredicateUtils;
import com.querydsl.core.annotations.QueryDelegate;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.SimpleExpression;

/**
 * <p>
 * Title: {@link com.bcpraha.prj.psafs.dal.common.query.BCsIntegerQueryExtensions}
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
public class BCsIntegerQueryExtensions {

	/**
	 * @param aField field
	 * @param aValue value
	 * @return predicate equivalent to eq(value) if the value is not null, isNull otherwise
	 */
	@QueryDelegate(Integer.class)
	public static Predicate eqOrNull(SimpleExpression<Integer> aField, Integer aValue) {
		return BCsQueryPredicateUtils.createPredicateOrIsNull(aField, aValue, SimpleExpression::eq);
	}

	/**
	 * @param aField field
	 * @param aValueCollection value collection
	 * @param aIncludeAllForEmptyCollection indicator whether to include all results if the collection is empty
	 * @return in predicate
	 */
	@QueryDelegate(Integer.class)
	public static Predicate in(
			SimpleExpression<Integer> aField,
			Collection<Integer> aValueCollection,
			boolean aIncludeAllForEmptyCollection) {

		return BCsQueryPredicateUtils.createInPredicate(aField, aValueCollection, aIncludeAllForEmptyCollection);
	}

	/**
	 * @param aField field
	 * @param aValues values
	 * @param aIncludeAllForEmptyCollection indicator whether to include all results if the collection is empty
	 * @return in predicate
	 */
	@QueryDelegate(Integer.class)
	public static Predicate in(
			SimpleExpression<Integer> aField,
			Integer[] aValues,
			boolean aIncludeAllForEmptyCollection) {

		return BCsQueryPredicateUtils.createInPredicate(aField, aValues, aIncludeAllForEmptyCollection);
	}
}
