package com.bcpraha.prj.sdbp.dal.dao.common;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.orm.hibernate.BCsQueryDslDaoUtils;
import com.bcpraha.common.util.filter.BCcSingleRightValue;
import com.bcpraha.common.util.filter.BCnComparisonOperator;
import com.bcpraha.common.util.filter.builder.BCiFilterFieldBuilder;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.Expressions;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcCommonSelectionFilterFieldBuilder}
 * </p>
 * <p>
 * Description: Common Selection Filter Field Builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 20.09.2021 14:58
 */
public abstract class BCcCommonSelectionFilterFieldBuilder<T> implements BCiFilterFieldBuilder<Predicate, Expression<String>, Boolean> {

	private final BCcDataId transactionId;

	protected BCcCommonSelectionFilterFieldBuilder(BCcDataId aTransactionId) {
		transactionId = aTransactionId;
	}

	@Override
	public Predicate buildFieldCondition(
			Expression<String> aField,
			BCnComparisonOperator aComparisonOperator,
			BCcSingleRightValue<Boolean> aRightValue,
			boolean aIsNegation,
			boolean aIsCaseInsensitive) {

		if (transactionId != null) {
			HibernateQuery<T> subQuery = createTransactionQuery(transactionId);

			Predicate predicate = BCsQueryDslDaoUtils.buildSubqueryPredicate(subQuery, aComparisonOperator, aRightValue, aIsNegation);
			return predicate;
		}
		else {
			boolean existsCondition = Boolean.TRUE.equals(aRightValue.getValue());

			if (aIsNegation) {
				existsCondition = !existsCondition;
			}

			return existsCondition ? Expressions.booleanTemplate("1=0") : Expressions.booleanTemplate("1=1");
		}
	}

	/**
	 * @param aTransactionId transaction id
	 * @return create transaction query
	 */
	protected abstract HibernateQuery<T> createTransactionQuery(BCcDataId aTransactionId);

}
