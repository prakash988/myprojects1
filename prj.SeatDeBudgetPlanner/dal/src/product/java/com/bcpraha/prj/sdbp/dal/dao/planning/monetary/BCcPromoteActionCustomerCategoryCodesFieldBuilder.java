package com.bcpraha.prj.sdbp.dal.dao.planning.monetary;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCcgDataIdMetadata;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.common.util.filter.BCcSingleRightValue;
import com.bcpraha.common.util.filter.BCnComparisonOperator;
import com.bcpraha.common.util.filter.builder.BCiFilterFieldBuilder;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcgEffectiveCustomerCategoryStructureEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcgPromoteActionCustomerCategoryEOMetadata;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.Predicate;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcPromoteActionCustomerCategoryCodesFieldBuilder}
 * </p>
 * <p>
 * Description: Customer category codes field builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 11.06.2020 14:56
 */
public class BCcPromoteActionCustomerCategoryCodesFieldBuilder implements BCiFilterFieldBuilder<Predicate, Expression<String>, String> {

	private final BCcgDataIdMetadata promoteActionVersionIdMetadata;

	/**
	 * @param aPromoteActionVersionIdMetadata version id metadata
	 */
	public BCcPromoteActionCustomerCategoryCodesFieldBuilder(BCcgDataIdMetadata aPromoteActionVersionIdMetadata) {
		promoteActionVersionIdMetadata = aPromoteActionVersionIdMetadata;
	}

	@Override
	public Predicate buildFieldCondition(
			Expression<String> aField,
			BCnComparisonOperator aComparisonOperator,
			BCcSingleRightValue<String> aRightValue,
			boolean aIsNegation,
			boolean aIsCaseInsensitive) {

		if (!BCnComparisonOperator.EQUALS.equals(aComparisonOperator)) {
			throw new IllegalArgumentException("Operator is not supported! [" + aComparisonOperator + "]");
		}

		String value = aRightValue.getValue();
		if (value == null) {
			return null;
		}

		BCcgPromoteActionCustomerCategoryEOMetadata promoteActionCustomerCategoryMetadata = BCcgPromoteActionCustomerCategoryEOMetadata.promoteActionCustomerCategory;
		BCcgEffectiveCustomerCategoryStructureEOMetadata effectiveCustomerCategoryStructureMetadata = BCcgEffectiveCustomerCategoryStructureEOMetadata.effectiveCustomerCategoryStructure;

		HibernateQuery<BCcDataId> subQuery = BCsQueryDslFactory.createDetachedQuery();
		subQuery.from(promoteActionCustomerCategoryMetadata, effectiveCustomerCategoryStructureMetadata);

		subQuery.where(effectiveCustomerCategoryStructureMetadata.customerCategoryName.eq(value));
		subQuery.where(effectiveCustomerCategoryStructureMetadata.customerCategoryId.eq(promoteActionCustomerCategoryMetadata.customerCategory.customerCategoryId));

		subQuery.where(promoteActionCustomerCategoryMetadata.promoteActionVersion.promoteActionVersionId.eq(promoteActionVersionIdMetadata));

		return aIsNegation ? subQuery.notExists() : subQuery.exists();
	}
}