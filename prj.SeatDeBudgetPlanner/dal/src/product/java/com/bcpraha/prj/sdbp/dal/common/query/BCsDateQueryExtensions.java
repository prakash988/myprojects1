package com.bcpraha.prj.sdbp.dal.common.query;

import java.util.Collection;
import java.util.Date;

import com.bcpraha.common.hibernate.querydsl.query.BCsQueryPredicateUtils;
import com.bcpraha.common.util.datatype.BCcDateRange;
import com.querydsl.core.annotations.QueryDelegate;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.DateTimeExpression;
import com.querydsl.core.types.dsl.SimpleExpression;

/**
 * <p>
 * Title: {@link BCsDateQueryExtensions}
 * </p>
 * <p>
 * Description: Date Query Extensions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 27.04.2020 7:38
 */
public class BCsDateQueryExtensions {

	/**
	 * @param aField field
	 * @param aValue value
	 * @return predicate equivalent to eq(value) if the value is not null, isNull otherwise
	 */
	@QueryDelegate(Date.class)
	public static Predicate eqOrNull(SimpleExpression<Date> aField, Date aValue) {
		return BCsQueryPredicateUtils.createPredicateOrIsNull(aField, aValue, SimpleExpression::eq);
	}

	/**
	 * @param aField field
	 * @param aIsNull value
	 * @return predicate equivalent to isNull or isNotNull based on given value
	 */
	@QueryDelegate(Date.class)
	public static Predicate isNullOrNot(SimpleExpression<Date> aField, boolean aIsNull) {
		if (aIsNull) {
			return aField.isNull();
		}
		else {
			return aField.isNotNull();
		}
	}

	/**
	 * @param aField field
	 * @param aValueCollection value collection
	 * @param aIncludeAllForEmptyCollection indicator whether to include all results if the collection is empty
	 * @return in predicate
	 */
	@QueryDelegate(Date.class)
	public static Predicate in(
			SimpleExpression<Date> aField,
			Collection<Date> aValueCollection,
			boolean aIncludeAllForEmptyCollection) {
		return BCsQueryPredicateUtils.createInPredicate(aField, aValueCollection, aIncludeAllForEmptyCollection);
	}

	/**
	 * @param aField field
	 * @param aValues values
	 * @param aIncludeAllForEmptyCollection indicator whether to include all results if the collection is empty
	 * @return in predicate
	 */
	@QueryDelegate(Date.class)
	public static Predicate in(
			SimpleExpression<Date> aField,
			Date[] aValues,
			boolean aIncludeAllForEmptyCollection) {
		return BCsQueryPredicateUtils.createInPredicate(aField, aValues, aIncludeAllForEmptyCollection);
	}

	/**
	 * Creates between predicate
	 *
	 * @param aField field
	 * @param aRange date range
	 * @return between predicate
	 */
	@QueryDelegate(Date.class)
	public static Predicate between(DateTimeExpression<Date> aField, BCcDateRange aRange) {
		return aField.between(aRange.getStartDate(), aRange.getEndDate());
	}

}
