package com.bcpraha.prj.psafs.dal.dao.system;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCcgDataIdMetadata;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.common.util.filter.BCcSingleRightValue;
import com.bcpraha.common.util.filter.BCnComparisonOperator;
import com.bcpraha.common.util.filter.builder.BCiFilterFieldBuilder;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.psafs.dal.eo.resource.BCcgResourceKeyEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.system.BCcgPaymentTermLeadTimeTypeEOMetadata;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.BooleanExpression;
import com.querydsl.core.types.dsl.StringExpression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcPaymentTermLeadTimeTypeNameFilterFieldBuilder}
 * </p>
 * <p>
 * Description: Common payment term lead time type name filter field builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 10.05.2023 14:41
 */
public class BCcPaymentTermLeadTimeTypeNameFilterFieldBuilder
		implements BCiFilterFieldBuilder<Predicate, Expression<String>, Object> {

	private final BCcgDataIdMetadata paymentTermLeadTimeTypeId;

	/**
	 * @param aPaymentTermLeadTimeTypeId paymentTermLeadTimeTypeId
	 */
	public BCcPaymentTermLeadTimeTypeNameFilterFieldBuilder(BCcgDataIdMetadata aPaymentTermLeadTimeTypeId) {
		paymentTermLeadTimeTypeId = aPaymentTermLeadTimeTypeId;
	}

	@Override
	public Predicate buildFieldCondition(
			Expression<String> aField,
			BCnComparisonOperator aComparisonOperator,
			BCcSingleRightValue<Object> aRightValue,
			boolean aIsNegation,
			boolean aIsCaseInsensitive) {

		Object value = aRightValue.getValue();
		if (value instanceof String) {
			BCcgPaymentTermLeadTimeTypeEOMetadata metadata = new BCcgPaymentTermLeadTimeTypeEOMetadata("ptlttnf");
			HibernateQuery<BCcDataId> query = BCsQueryDslFactory.createDetachedQueryFrom(metadata);

			query.where(metadata.paymentTermLeadTimeTypeId.eq(paymentTermLeadTimeTypeId));

			BCcgResourceKeyEOMetadata resourceKeyMetadata = BCcgResourceKeyEOMetadata.resourceKey;
			query.leftJoin(metadata.resourceKey, resourceKeyMetadata);

			StringExpression paymentTermLeadTimeName = BCsCommonDaoUtils.createLocalizedValueExpression(
					query,
					resourceKeyMetadata.resourceKeyId,
					null,
					metadata.paymentTermLeadTimeTypeName);

			String stringValue = (String) value;
			query.where(BCsCommonDaoUtils.createComparisonPredicate(
					paymentTermLeadTimeName,
					stringValue,
					aComparisonOperator,
					aIsCaseInsensitive));

			return aIsNegation ? query.notExists() : query.exists();
		}
		else if (value instanceof BCcDataId) {
			BCcDataId dataId = (BCcDataId) value;

			BooleanExpression expression = paymentTermLeadTimeTypeId.eq(dataId);
			return aIsNegation ? expression.not() : expression;
		}
		else {
			throw new IllegalArgumentException("Unsupported value : " + value + ")");
		}

	}
}
