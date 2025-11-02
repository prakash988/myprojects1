package com.bcpraha.prj.psafs.dal.common.query;

import java.util.Collection;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryPredicateUtils;
import com.querydsl.core.annotations.QueryDelegate;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.SimpleExpression;

/**
 * <p>
 * Title: {@link com.bcpraha.prj.psafs.dal.common.query.BCsDataIdQueryExtensions}
 * </p>
 * <p>
 * Description: Data Id Query Extensions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 27.04.2020 7:59
 */
public class BCsDataIdQueryExtensions {

	/**
	 * @param aField field
	 * @param aValue value
	 * @return predicate equivalent to eq(value) if the value is not null, isNull otherwise
	 */
	@QueryDelegate(BCcDataId.class)
	public static Predicate eqOrNull(SimpleExpression<BCcDataId> aField, BCcDataId aValue) {
		return BCsQueryPredicateUtils.createPredicateOrIsNull(aField, aValue, SimpleExpression::eq);
	}

	/**
	 * @param aField field
	 * @param aValueCollection value collection
	 * @param aIncludeAllForEmptyCollection indicator whether to include all results if the collection is empty
	 * @return in predicate
	 */
	@QueryDelegate(BCcDataId.class)
	public static Predicate in(
			SimpleExpression<BCcDataId> aField,
			Collection<BCcDataId> aValueCollection,
			boolean aIncludeAllForEmptyCollection) {
		return BCsQueryPredicateUtils.createInPredicate(aField, aValueCollection, aIncludeAllForEmptyCollection);
	}

	/**
	 * @param aField field
	 * @param aValues value
	 * @param aIncludeAllForEmptyCollection indicator whether to include all results if the collection is empty
	 * @return in predicate
	 */
	@QueryDelegate(BCcDataId.class)
	public static Predicate in(
			SimpleExpression<BCcDataId> aField,
			BCcDataId[] aValues,
			boolean aIncludeAllForEmptyCollection) {
		return BCsQueryPredicateUtils.createInPredicate(aField, aValues, aIncludeAllForEmptyCollection);
	}

}
