package com.bcpraha.prj.psafs.dal.dao.protocol;

import java.math.BigDecimal;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.common.util.datatype.BCcDateRange;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.common.to.protocol.carmodel.BCcgdCarModelOptionAssignmentFlatItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.carmodel.BCiCarModelOptionAssignmentFlatItemOTO;
import com.bcpraha.prj.psafs.dal.dao.common.BCcCommonQueryBuilder;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.psafs.dal.eo.car.BCcgCarModelOptionForGridEOMetadata;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.ExpressionUtils;
import com.querydsl.core.types.dsl.CaseBuilder;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.core.types.dsl.EntityPathBase;
import com.querydsl.core.types.dsl.Expressions;
import com.querydsl.core.types.dsl.NumberExpression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcCommonCarModelOptionForGridQueryBuilder}
 * </p>
 * <p>
 * Description: Common car model option for grid query builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 26.11.2021 10:45
 */
public abstract class BCcCommonCarModelOptionForGridQueryBuilder<AssignmentMetadata extends EntityPathBase<?>, AssignmentTransactionMetadata extends EntityPathBase<?>>
		extends BCcCommonQueryBuilder<BCiCarModelOptionAssignmentFlatItemOTO> {

	private final BCcDataId carModelId;
	private final BCcDataId carModelTransactionId;
	private final BCcDateRange carModelOptionValidityRange;
	private final BigDecimal defaultDiscount;

	private BCcgCarModelOptionForGridEOMetadata carModelOptionForGridMetadata;
	private AssignmentMetadata assignmentMetadata;
	private AssignmentTransactionMetadata assignmentTransactionMetadata;

	protected BCcCommonCarModelOptionForGridQueryBuilder(
			BCcDataId aCarModelId,
			BCcDataId aCarModelTransactionId,
			BCcDateRange aCarModelOptionValidityRange,
			BigDecimal aDefaultDiscount) {

		if (aCarModelId == null && aCarModelTransactionId == null) {
			throw new IllegalArgumentException("Both car model id and car model transaction id can not be null!");
		}

		carModelId = aCarModelId;
		carModelTransactionId = aCarModelTransactionId;
		carModelOptionValidityRange = aCarModelOptionValidityRange;
		defaultDiscount = aDefaultDiscount;
	}

	@Override
	protected void initBuilder(String aQueryBuilderAlias) {
		super.initBuilder(aQueryBuilderAlias);
		carModelOptionForGridMetadata = new BCcgCarModelOptionForGridEOMetadata(resolveEntityAlias("cmo", aQueryBuilderAlias));
	}

	@Override
	protected HibernateQuery<BCiCarModelOptionAssignmentFlatItemOTO> createQuery(BCcDataId aTransactionId) {
		HibernateQuery<BCiCarModelOptionAssignmentFlatItemOTO> query = BCsQueryDslFactory.createDetachedQueryFrom(carModelOptionForGridMetadata);

		if (carModelId != null) {
			query.where(carModelOptionForGridMetadata.carModelId.eq(carModelId));
		}
		if (carModelTransactionId != null) {
			query.where(carModelOptionForGridMetadata.carModelTransactionId.eq(carModelTransactionId));
		}

		assignmentMetadata = initAssignmentMetadata(query);
		assignmentTransactionMetadata = initAssignmentTransactionMetadata(query, aTransactionId, assignmentMetadata);

		if (carModelOptionValidityRange != null) {
			BooleanBuilder booleanBuilder = new BooleanBuilder();
			BooleanBuilder rangeConditionBuilder = new BooleanBuilder();
			if (carModelOptionValidityRange.getEndDate() != null) {
				rangeConditionBuilder.and(carModelOptionForGridMetadata.validSince.isNull().or(carModelOptionForGridMetadata.validSince.loe(
						carModelOptionValidityRange.getEndDate())));
			}
			if (carModelOptionValidityRange.getEndDate() != null) {
				rangeConditionBuilder.and(carModelOptionForGridMetadata.validUntil.isNull().or(carModelOptionForGridMetadata.validUntil.goe(
						carModelOptionValidityRange.getStartDate())));
			}

			booleanBuilder.or(rangeConditionBuilder);
			if (assignmentMetadata != null) {
				booleanBuilder.or(assignmentMetadata.isNotNull());
			}
			if (assignmentTransactionMetadata != null) {
				booleanBuilder.or(assignmentTransactionMetadata.isNotNull());
			}

			query.where(booleanBuilder);
		}

		return query;
	}

	@Override
	protected void addSingleItemPredicate(HibernateQuery<BCiCarModelOptionAssignmentFlatItemOTO> aQuery, BCcDataId aItemId) {
		aQuery.where(carModelOptionForGridMetadata.carModelOptionId.eq(aItemId));
	}

	@Override
	protected Class<? extends BCiCarModelOptionAssignmentFlatItemOTO> getResultTypeClass() {
		return BCcgdCarModelOptionAssignmentFlatItemOTO.class;
	}

	@Override
	protected ComparableExpression<BCcDataId> getIdentProjection() {
		return carModelOptionForGridMetadata.carModelOptionId;
	}

	@Override
	protected Map<String, Expression<?>> getFieldProjectionMap() {

		Expression<Boolean> selectionExpression = createProtocolCarModelValueExpression(
				assignmentTransactionMetadata,
				this::resolveAssignmentTransactionSelectionExpression,
				assignmentMetadata,
				this::resolveAssignmentSelectionExpression,
				false,
				Boolean.class);
		NumberExpression<BigDecimal> discountExpression = Expressions.asNumber(createProtocolCarModelValueExpression(
				assignmentTransactionMetadata,
				this::resolveAssignmentTransactionDiscountExpression,
				assignmentMetadata,
				this::resolveAssignmentDiscountExpression,
				null,
				BigDecimal.class));
		NumberExpression<BigDecimal> discountAmountExpression = Expressions.asNumber(createProtocolCarModelValueExpression(
				assignmentTransactionMetadata,
				this::resolveAssignmentTransactionDiscountAmountExpression,
				assignmentMetadata,
				this::resolveAssignmentDiscountAmountExpression,
				null,
				BigDecimal.class));

		Expression<BigDecimal> defaultDiscountExpression =
				defaultDiscount != null ? Expressions.asSimple(defaultDiscount) : BCsCommonDaoUtils.createNullExpression(BigDecimal.class);

		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>();
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_CARMODEL_CAR_MODEL_OPTION_ASSIGNMENT_FLAT_ITEM_OTO.CAR_MODEL_OPTION_ID,
				carModelOptionForGridMetadata.carModelOptionId);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_CARMODEL_CAR_MODEL_OPTION_ASSIGNMENT_FLAT_ITEM_OTO.CAR_MODEL_OPTION_CODE,
				carModelOptionForGridMetadata.carModelOptionCode);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_CARMODEL_CAR_MODEL_OPTION_ASSIGNMENT_FLAT_ITEM_OTO.CAR_MODEL_OPTION_NAME,
				carModelOptionForGridMetadata.carModelOptionName);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_CARMODEL_CAR_MODEL_OPTION_ASSIGNMENT_FLAT_ITEM_OTO.CAR_MODEL_OPTION_CATEGORY_NAME,
				carModelOptionForGridMetadata.carModelOptionCategoryName);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_CARMODEL_CAR_MODEL_OPTION_ASSIGNMENT_FLAT_ITEM_OTO.CAR_MODEL_OPTION_TYPE,
				carModelOptionForGridMetadata.carModelOptionType);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_CARMODEL_CAR_MODEL_OPTION_ASSIGNMENT_FLAT_ITEM_OTO.MINIMAL_PRICE,
				carModelOptionForGridMetadata.minimalPrice);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_CARMODEL_CAR_MODEL_OPTION_ASSIGNMENT_FLAT_ITEM_OTO.MAXIMAL_PRICE,
				carModelOptionForGridMetadata.maximalPrice);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_CARMODEL_CAR_MODEL_OPTION_ASSIGNMENT_FLAT_ITEM_OTO.IS_SELECTED,
				selectionExpression);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_CARMODEL_CAR_MODEL_OPTION_ASSIGNMENT_FLAT_ITEM_OTO.MODIFIED_IS_SELECTED,
				selectionExpression);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_CARMODEL_CAR_MODEL_OPTION_ASSIGNMENT_FLAT_ITEM_OTO.ORIGINAL_IS_SELECTED,
				createProtocolCarModelValueExpression(
						null,
						null,
						assignmentMetadata,
						this::resolveAssignmentSelectionExpression,
						false,
						Boolean.class));
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_CARMODEL_CAR_MODEL_OPTION_ASSIGNMENT_FLAT_ITEM_OTO.IS_SELECTED_CHANGE_DATE,
				createProtocolCarModelValueExpression(
						null,
						null,
						assignmentMetadata,
						this::resolveAssignmentChangeDateExpression,
						null,
						Date.class));
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_CARMODEL_CAR_MODEL_OPTION_ASSIGNMENT_FLAT_ITEM_OTO.DISCOUNT,
				new CaseBuilder()
						.when(ExpressionUtils.or(ExpressionUtils.isNotNull(discountExpression), ExpressionUtils.isNotNull(discountAmountExpression)))
						.then(discountExpression)
						.otherwise(defaultDiscountExpression));
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_CARMODEL_CAR_MODEL_OPTION_ASSIGNMENT_FLAT_ITEM_OTO.MODIFIED_DISCOUNT,
				discountExpression);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_CARMODEL_CAR_MODEL_OPTION_ASSIGNMENT_FLAT_ITEM_OTO.ORIGINAL_DISCOUNT,
				createProtocolCarModelValueExpression(
						null,
						null,
						assignmentMetadata,
						this::resolveAssignmentDiscountExpression,
						null,
						BigDecimal.class));
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_CARMODEL_CAR_MODEL_OPTION_ASSIGNMENT_FLAT_ITEM_OTO.DISCOUNT_CHANGE_DATE,
				createProtocolCarModelValueExpression(
						null,
						null,
						assignmentMetadata,
						this::resolveAssignmentChangeDateExpression,
						null,
						Date.class));
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_CARMODEL_CAR_MODEL_OPTION_ASSIGNMENT_FLAT_ITEM_OTO.DISCOUNT_AMOUNT,
				discountAmountExpression);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_CARMODEL_CAR_MODEL_OPTION_ASSIGNMENT_FLAT_ITEM_OTO.MODIFIED_DISCOUNT_AMOUNT,
				discountAmountExpression);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_CARMODEL_CAR_MODEL_OPTION_ASSIGNMENT_FLAT_ITEM_OTO.ORIGINAL_DISCOUNT_AMOUNT,
				createProtocolCarModelValueExpression(
						null,
						null,
						assignmentMetadata,
						this::resolveAssignmentDiscountAmountExpression,
						null,
						BigDecimal.class));
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_CARMODEL_CAR_MODEL_OPTION_ASSIGNMENT_FLAT_ITEM_OTO.DISCOUNT_AMOUNT_CHANGE_DATE,
				createProtocolCarModelValueExpression(
						null,
						null,
						assignmentMetadata,
						this::resolveAssignmentChangeDateExpression,
						null,
						Date.class));
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_CARMODEL_CAR_MODEL_OPTION_ASSIGNMENT_FLAT_ITEM_OTO.CHANGE_DATE,
				createProtocolCarModelValueExpression(
						assignmentTransactionMetadata,
						this::resolveAssignmentTransactionChangeDateExpression,
						assignmentMetadata,
						this::resolveAssignmentChangeDateExpression,
						null, Date.class));

		return fieldProjectionMap;
	}

	private <T> Expression<T> createProtocolCarModelValueExpression(
			AssignmentTransactionMetadata aAssignmentTransactionMetadata,
			Function<AssignmentTransactionMetadata, Expression<T>> aAssignmentTransactionValueExpressionResolver,
			AssignmentMetadata aAssignmentMetadata,
			Function<AssignmentMetadata, Expression<T>> aAssignmentValueExpressionResolver,
			T aDefaultValue, Class<T> aClass) {

		Expression<T> baseValueExpression = null;
		if (aAssignmentMetadata != null) {
			baseValueExpression = aAssignmentValueExpressionResolver.apply(aAssignmentMetadata);
		}

		Expression<T> defaultExpression;
		if (aDefaultValue == null) {
			defaultExpression = BCsCommonDaoUtils.createNullExpression(aClass);
		}
		else {
			defaultExpression = Expressions.asSimple(aDefaultValue);
		}

		if (aAssignmentTransactionMetadata != null) {
			Expression<T> transactionValueExpression = aAssignmentTransactionValueExpressionResolver.apply(aAssignmentTransactionMetadata);
			if (baseValueExpression != null) {
				return new CaseBuilder().when(aAssignmentTransactionMetadata.isNotNull())
						.then(transactionValueExpression)
						.when(aAssignmentMetadata.isNotNull())
						.then(baseValueExpression)
						.otherwise(defaultExpression);
			}
			return new CaseBuilder().when(aAssignmentTransactionMetadata.isNotNull())
					.then(transactionValueExpression).otherwise(defaultExpression);
		}
		if (baseValueExpression != null) {
			return new CaseBuilder().when(aAssignmentMetadata.isNotNull())
					.then(baseValueExpression).otherwise(defaultExpression);
		}

		return BCsCommonDaoUtils.createNullExpression(aClass);
	}

	/**
	 * @return base metadata
	 */
	protected BCcgCarModelOptionForGridEOMetadata getCarModelOptionForGridMetadata() {
		return carModelOptionForGridMetadata;
	}

	protected abstract AssignmentMetadata initAssignmentMetadata(HibernateQuery<BCiCarModelOptionAssignmentFlatItemOTO> aQuery);

	protected abstract AssignmentTransactionMetadata initAssignmentTransactionMetadata(
			HibernateQuery<BCiCarModelOptionAssignmentFlatItemOTO> aQuery,
			BCcDataId aTransactionId, AssignmentMetadata aAssignmentMetadata);

	protected abstract Expression<Boolean> resolveAssignmentSelectionExpression(AssignmentMetadata aAssignmentMetadata);

	protected abstract Expression<Boolean> resolveAssignmentTransactionSelectionExpression(AssignmentTransactionMetadata aAssignmentTransactionMetadata);

	protected abstract Expression<BigDecimal> resolveAssignmentDiscountExpression(AssignmentMetadata aAssignmentMetadata);

	protected abstract Expression<BigDecimal> resolveAssignmentTransactionDiscountExpression(AssignmentTransactionMetadata aAssignmentTransactionMetadata);

	protected abstract Expression<BigDecimal> resolveAssignmentDiscountAmountExpression(AssignmentMetadata aAssignmentMetadata);

	protected abstract Expression<BigDecimal> resolveAssignmentTransactionDiscountAmountExpression(AssignmentTransactionMetadata aAssignmentTransactionMetadata);

	protected abstract Expression<Date> resolveAssignmentChangeDateExpression(AssignmentMetadata aAssignmentMetadata);

	protected abstract Expression<Date> resolveAssignmentTransactionChangeDateExpression(AssignmentTransactionMetadata aAssignmentTransactionMetadata);

}
