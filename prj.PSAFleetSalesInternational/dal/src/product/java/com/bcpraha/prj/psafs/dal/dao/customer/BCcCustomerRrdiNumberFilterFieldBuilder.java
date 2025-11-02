package com.bcpraha.prj.psafs.dal.dao.customer;


import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCcgDataIdMetadata;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.common.util.filter.BCcSingleRightValue;
import com.bcpraha.common.util.filter.BCnComparisonOperator;
import com.bcpraha.common.util.filter.builder.BCiFilterFieldBuilder;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcgCustomerRrdiNumberEOMetadata;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.Predicate;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcCustomerRrdiNumberFilterFieldBuilder}
 * </p>
 * <p>
 * Description: The customer RRDI number filter field builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 30.09.2023 9:06
 */
public class BCcCustomerRrdiNumberFilterFieldBuilder implements BCiFilterFieldBuilder<Predicate, Expression<String>, Object> {

	private final BCcgDataIdMetadata customerIdMetadata;

	/**
	 * @param aCustomerIdMetadata customerId
	 */
	public BCcCustomerRrdiNumberFilterFieldBuilder(BCcgDataIdMetadata aCustomerIdMetadata) {
		customerIdMetadata = aCustomerIdMetadata;
	}

	@Override
	public Predicate buildFieldCondition(
			Expression<String> aField,
			BCnComparisonOperator aComparisonOperator,
			BCcSingleRightValue<Object> aRightValue,
			boolean aIsNegation,
			boolean aIsCaseInsensitive) {

		String value;
		if (aRightValue.getValue() instanceof String) {
			value = (String) aRightValue.getValue();
		}
		else {
			throw new IllegalArgumentException("Unsupported value : " + aRightValue.getValue() + ")");
		}

		BCcgCustomerRrdiNumberEOMetadata metadata = BCcgCustomerRrdiNumberEOMetadata.customerRrdiNumber;
		HibernateQuery<BCcDataId> query = BCsQueryDslFactory.createDetachedQueryFrom(metadata);

		query.where(metadata.customer.customerId.eq(customerIdMetadata));
		query.where(metadata.active.isTrue());

		query.where(BCsCommonDaoUtils.createComparisonPredicate(
				metadata.rrdiNumber,
				value,
				aComparisonOperator,
				aIsCaseInsensitive));

		return aIsNegation ? query.notExists() : query.exists();
	}
}
