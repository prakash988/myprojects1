package com.bcpraha.prj.sdbp.dal.dao.planning.monetary;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCcgDataIdMetadata;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.common.util.filter.BCcSingleRightValue;
import com.bcpraha.common.util.filter.BCnComparisonOperator;
import com.bcpraha.common.util.filter.builder.BCiFilterFieldBuilder;
import com.bcpraha.prj.sdbp.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcgPromoteActionCarModelEOMetadata;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.Predicate;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcPromoteActionCarModelCodesFieldBuilder}
 * </p>
 * <p>
 * Description: Car model codes field builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 11.06.2020 14:52
 */
public class BCcPromoteActionCarModelCodesFieldBuilder implements BCiFilterFieldBuilder<Predicate, Expression<String>, String> {

	private final BCcgDataIdMetadata promoteActionVersionIdMetadata;

	/**
	 * @param aPromoteActionVersionIdMetadata promote action version id metadata
	 */
	public BCcPromoteActionCarModelCodesFieldBuilder(BCcgDataIdMetadata aPromoteActionVersionIdMetadata) {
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

		BCcgPromoteActionCarModelEOMetadata promoteActionCarModelMetadata = BCcgPromoteActionCarModelEOMetadata.promoteActionCarModel;

		HibernateQuery<BCcDataId> subQuery = BCsQueryDslFactory.createDetachedQueryFrom(promoteActionCarModelMetadata);
		subQuery.select(promoteActionCarModelMetadata.promoteActionCarModelId);

		BCsCommonUtils.decodeCarModelCode(
				value,
				(carBrand) -> subQuery.where(promoteActionCarModelMetadata.carModel.carBrand.eq(carBrand)),
				(carModelCode) -> subQuery.where(promoteActionCarModelMetadata.carModel.carModelCode.eq(carModelCode)));

		subQuery.where(promoteActionCarModelMetadata.promoteActionVersion.promoteActionVersionId.eq(promoteActionVersionIdMetadata));

		return aIsNegation ? subQuery.notExists() : subQuery.exists();
	}
}