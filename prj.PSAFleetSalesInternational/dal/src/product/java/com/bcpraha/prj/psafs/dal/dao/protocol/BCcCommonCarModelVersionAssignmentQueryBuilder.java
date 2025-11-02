package com.bcpraha.prj.psafs.dal.dao.protocol;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

import org.apache.commons.lang3.StringUtils;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.common.to.protocol.carmodel.BCcgdCarModelVersionAssignmentFlatItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.carmodel.BCiCarModelVersionAssignmentFlatItemOTO;
import com.bcpraha.prj.psafs.dal.dao.common.BCcCommonQueryBuilder;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.psafs.dal.eo.car.BCcgCarModelVersionForGridEOMetadata;
import com.querydsl.core.Tuple;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.Projections;
import com.querydsl.core.types.dsl.BooleanExpression;
import com.querydsl.core.types.dsl.CaseBuilder;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.core.types.dsl.EntityPathBase;
import com.querydsl.core.types.dsl.Expressions;
import com.querydsl.core.types.dsl.NumberExpression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcCommonCarModelVersionAssignmentQueryBuilder}
 * </p>
 * <p>
 * Description: Common car model version for grid query builder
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
public abstract class BCcCommonCarModelVersionAssignmentQueryBuilder<AssignmentMetadata extends EntityPathBase<?>, AssignmentTransactionMetadata extends EntityPathBase<?>>
		extends BCcCommonQueryBuilder<BCiCarModelVersionAssignmentFlatItemOTO> {

	private final BCcDataId carModelId;
	private final BCcDataId carModelTransactionId;

	private BCcgCarModelVersionForGridEOMetadata carModelVersionForGridMetadata;
	private AssignmentMetadata assignmentMetadata;
	private AssignmentTransactionMetadata assignmentTransactionMetadata;

	protected BCcCommonCarModelVersionAssignmentQueryBuilder(
			BCcDataId aCarModelId,
			BCcDataId aCarModelTransactionId) {

		if (aCarModelId == null && aCarModelTransactionId == null) {
			throw new IllegalArgumentException("Both car model id and car model transaction id can not be null!");
		}

		carModelId = aCarModelId;
		carModelTransactionId = aCarModelTransactionId;
	}

	@Override
	protected void initBuilder(String aQueryBuilderAlias) {
		super.initBuilder(aQueryBuilderAlias);
		carModelVersionForGridMetadata = new BCcgCarModelVersionForGridEOMetadata(resolveEntityAlias("cmo", aQueryBuilderAlias));
	}

	@Override
	protected HibernateQuery<BCiCarModelVersionAssignmentFlatItemOTO> createQuery(BCcDataId aTransactionId) {
		HibernateQuery<BCiCarModelVersionAssignmentFlatItemOTO> query = BCsQueryDslFactory.createDetachedQueryFrom(
				carModelVersionForGridMetadata);

		if (carModelId != null) {
			query.where(carModelVersionForGridMetadata.carModelId.eq(carModelId));
		}
		if (carModelTransactionId != null) {
			query.where(carModelVersionForGridMetadata.carModelTransactionId.eq(carModelTransactionId));
		}

		assignmentMetadata = initAssignmentMetadata(query);
		assignmentTransactionMetadata = initAssignmentTransactionMetadata(query, aTransactionId, assignmentMetadata);

		BooleanExpression selectionExpression = Expressions.asBoolean(createValueExpression(
				assignmentTransactionMetadata,
				this::resolveAssignmentTransactionSelectionExpression,
				assignmentMetadata,
				this::resolveAssignmentSelectionExpression,
				false,
				Boolean.class));

		query.where(carModelVersionForGridMetadata.isDeleted.eq(false).or(selectionExpression.eq(true)));

		return query;
	}

	@Override
	protected void addSingleItemPredicate(HibernateQuery<BCiCarModelVersionAssignmentFlatItemOTO> aQuery, BCcDataId aItemId) {
		aQuery.where(carModelVersionForGridMetadata.carModelVersionId.eq(aItemId));
	}

	@Override
	protected Class<? extends BCiCarModelVersionAssignmentFlatItemOTO> getResultTypeClass() {
		return BCcgdCarModelVersionAssignmentFlatItemOTO.class;
	}

	@Override
	protected ComparableExpression<BCcDataId> getIdentProjection() {
		return carModelVersionForGridMetadata.carModelVersionId;
	}

	@Override
	protected Map<String, Expression<?>> getFieldProjectionMap() {

		Expression<Integer> carCountExpression = createValueExpression(
				assignmentTransactionMetadata,
				this::resolveAssignmentTransactionCarCountExpression,
				assignmentMetadata,
				this::resolveAssignmentCarCountExpression,
				null,
				Integer.class);
		Expression<Boolean> selectionExpression = createValueExpression(
				assignmentTransactionMetadata,
				this::resolveAssignmentTransactionSelectionExpression,
				assignmentMetadata,
				this::resolveAssignmentSelectionExpression,
				false,
				Boolean.class);

		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>();
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_CARMODEL_CAR_MODEL_VERSION_ASSIGNMENT_FLAT_ITEM_OTO.CAR_MODEL_VERSION_ID,
				carModelVersionForGridMetadata.carModelVersionId);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_CARMODEL_CAR_MODEL_VERSION_ASSIGNMENT_FLAT_ITEM_OTO.CAR_MODEL_VERSION_CODE,
				carModelVersionForGridMetadata.carModelVersionCode);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_CARMODEL_CAR_MODEL_VERSION_ASSIGNMENT_FLAT_ITEM_OTO.CAR_MODEL_VERSION_NAME,
				carModelVersionForGridMetadata.carModelVersionName);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_CARMODEL_CAR_MODEL_VERSION_ASSIGNMENT_FLAT_ITEM_OTO.STATE,
				carModelVersionForGridMetadata.state);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_CARMODEL_CAR_MODEL_VERSION_ASSIGNMENT_FLAT_ITEM_OTO.SIGNIFICANT,
				carModelVersionForGridMetadata.isSignificant);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_CARMODEL_CAR_MODEL_VERSION_ASSIGNMENT_FLAT_ITEM_OTO.CAR_LINE_CODE,
				carModelVersionForGridMetadata.carLineCode);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_CARMODEL_CAR_MODEL_VERSION_ASSIGNMENT_FLAT_ITEM_OTO.CAR_BODY_CODE,
				carModelVersionForGridMetadata.carBodyCode);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_CARMODEL_CAR_MODEL_VERSION_ASSIGNMENT_FLAT_ITEM_OTO.CAR_DESIGN_CODE,
				carModelVersionForGridMetadata.carDesignCode);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_CARMODEL_CAR_MODEL_VERSION_ASSIGNMENT_FLAT_ITEM_OTO.CAR_ENGINE_CODE,
				carModelVersionForGridMetadata.carEngineCode);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_CARMODEL_CAR_MODEL_VERSION_ASSIGNMENT_FLAT_ITEM_OTO.CAR_GEAR_BOX_CODE,
				carModelVersionForGridMetadata.carGearBoxCode);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_CARMODEL_CAR_MODEL_VERSION_ASSIGNMENT_FLAT_ITEM_OTO.COUNTRY_CODE,
				carModelVersionForGridMetadata.carCountryCode);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_CARMODEL_CAR_MODEL_VERSION_ASSIGNMENT_FLAT_ITEM_OTO.CUSTOMER_SEGMENT_CODE,
				carModelVersionForGridMetadata.carCustomerSegmentCode);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_CARMODEL_CAR_MODEL_VERSION_ASSIGNMENT_FLAT_ITEM_OTO.CAR_MODEL_YEAR_CODE,
				carModelVersionForGridMetadata.carModelYearCode);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_CARMODEL_CAR_MODEL_VERSION_ASSIGNMENT_FLAT_ITEM_OTO.CAR_MODEL_YEAR_VERSION_CODE,
				carModelVersionForGridMetadata.carModelYearVersionCode);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_CARMODEL_CAR_MODEL_VERSION_ASSIGNMENT_FLAT_ITEM_OTO.CAR_UTILIZATION_CODE,
				carModelVersionForGridMetadata.carUtilizationCode);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_CARMODEL_CAR_MODEL_VERSION_ASSIGNMENT_FLAT_ITEM_OTO.CAR_FUEL_TYPE_CODE,
				carModelVersionForGridMetadata.carFuelCode);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_CARMODEL_CAR_MODEL_VERSION_ASSIGNMENT_FLAT_ITEM_OTO.CAR_TAX_CODE,
				carModelVersionForGridMetadata.carTaxCode);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_CARMODEL_CAR_MODEL_VERSION_ASSIGNMENT_FLAT_ITEM_OTO.COMMERCIAL_CAR_MODEL_CODE,
				carModelVersionForGridMetadata.commercialCarModelCode);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_CARMODEL_CAR_MODEL_VERSION_ASSIGNMENT_FLAT_ITEM_OTO.COMMERCIAL_CAR_MODEL_VERSION_CODE,
				carModelVersionForGridMetadata.commercialCarModelVersionCode);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_CARMODEL_CAR_MODEL_VERSION_ASSIGNMENT_FLAT_ITEM_OTO.LOGISTIC_CAR_MODEL_VERSION_CODE,
				carModelVersionForGridMetadata.logisticCarModelVersionCode);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_CARMODEL_CAR_MODEL_VERSION_ASSIGNMENT_FLAT_ITEM_OTO.CAR_MODEL_SERIE_CODE,
				carModelVersionForGridMetadata.carModelSerieCode);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_CARMODEL_CAR_MODEL_VERSION_ASSIGNMENT_FLAT_ITEM_OTO.CAR_MODEL_SPECIAL_SERIE_CODE,
				carModelVersionForGridMetadata.carModelSpecialSerieCode);

		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_CARMODEL_CAR_MODEL_VERSION_ASSIGNMENT_FLAT_ITEM_OTO.CAR_COUNT,
				carCountExpression);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_CARMODEL_CAR_MODEL_VERSION_ASSIGNMENT_FLAT_ITEM_OTO.MODIFIED_CAR_COUNT,
				carCountExpression);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_CARMODEL_CAR_MODEL_VERSION_ASSIGNMENT_FLAT_ITEM_OTO.ORIGINAL_CAR_COUNT,
				createValueExpression(
						null,
						null,
						assignmentMetadata,
						this::resolveAssignmentCarCountExpression,
						null,
						Integer.class));
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_CARMODEL_CAR_MODEL_VERSION_ASSIGNMENT_FLAT_ITEM_OTO.CAR_COUNT_CHANGE_DATE,
				createValueExpression(
						null,
						null,
						assignmentMetadata,
						this::resolveAssignmentChangeDateExpression,
						null,
						Date.class));

		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_CARMODEL_CAR_MODEL_VERSION_ASSIGNMENT_FLAT_ITEM_OTO.IS_SELECTED,
				selectionExpression);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_CARMODEL_CAR_MODEL_VERSION_ASSIGNMENT_FLAT_ITEM_OTO.MODIFIED_IS_SELECTED,
				selectionExpression);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_CARMODEL_CAR_MODEL_VERSION_ASSIGNMENT_FLAT_ITEM_OTO.ORIGINAL_IS_SELECTED,
				createValueExpression(
						null,
						null,
						assignmentMetadata,
						this::resolveAssignmentSelectionExpression,
						false,
						Boolean.class));
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_CARMODEL_CAR_MODEL_VERSION_ASSIGNMENT_FLAT_ITEM_OTO.IS_SELECTED_CHANGE_DATE,
				createValueExpression(
						null,
						null,
						assignmentMetadata,
						this::resolveAssignmentChangeDateExpression,
						null,
						Date.class));
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_CARMODEL_CAR_MODEL_VERSION_ASSIGNMENT_FLAT_ITEM_OTO.CHANGE_DATE,
				createValueExpression(
						assignmentTransactionMetadata,
						this::resolveAssignmentTransactionChangeDateExpression,
						assignmentMetadata,
						this::resolveAssignmentChangeDateExpression,
						null,
						Date.class));
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_CARMODEL_CAR_MODEL_VERSION_ASSIGNMENT_FLAT_ITEM_OTO.PROFITABILITY_STUDY_OPTION_COUNT,
				createValueExpression(
						null,
						null,
						assignmentMetadata,
						this::resolveProfitabilityStudyOptionCountExpression,
						null,
						Integer.class));
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_CARMODEL_CAR_MODEL_VERSION_ASSIGNMENT_FLAT_ITEM_OTO.PROFITABILITY_STUDY_OPTION_CODES,
				createValueExpression(
						null,
						null,
						assignmentMetadata,
						this::resolveProfitabilityStudyOptionCodesExpression,
						StringUtils.EMPTY,
						String.class));

		return fieldProjectionMap;
	}

	private <T> Expression<T> createValueExpression(
			AssignmentTransactionMetadata aAssignmentTransactionMetadata,
			Function<AssignmentTransactionMetadata, Expression<T>> aAssignmentTransactionValueExpressionResolver,
			AssignmentMetadata aAssignmentMetadata,
			Function<AssignmentMetadata, Expression<T>> aAssignmentValueExpressionResolver,
			T aDefaultValue,
			Class<T> aClass) {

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

		return defaultExpression;
	}

	/**
	 * @return base metadata
	 */
	protected BCcgCarModelVersionForGridEOMetadata getCarModelVersionForGridMetadata() {
		return carModelVersionForGridMetadata;
	}

	protected abstract AssignmentMetadata initAssignmentMetadata(HibernateQuery<BCiCarModelVersionAssignmentFlatItemOTO> aQuery);

	protected abstract AssignmentTransactionMetadata initAssignmentTransactionMetadata(
			HibernateQuery<BCiCarModelVersionAssignmentFlatItemOTO> aQuery,
			BCcDataId aTransactionId, AssignmentMetadata aAssignmentMetadata);

	protected abstract Expression<Integer> resolveAssignmentCarCountExpression(AssignmentMetadata aAssignmentMetadata);

	protected abstract Expression<Integer> resolveAssignmentTransactionCarCountExpression(AssignmentTransactionMetadata aAssignmentTransactionMetadata);

	protected abstract Expression<Boolean> resolveAssignmentSelectionExpression(AssignmentMetadata aAssignmentMetadata);

	protected abstract Expression<Boolean> resolveAssignmentTransactionSelectionExpression(AssignmentTransactionMetadata aAssignmentTransactionMetadata);

	protected abstract Expression<Integer> resolveProfitabilityStudyOptionCountExpression(AssignmentMetadata aAssignmentMetadata);

	protected abstract Expression<Date> resolveAssignmentTransactionChangeDateExpression(AssignmentTransactionMetadata aAssignmentTransactionMetadata);

	protected abstract Expression<String> resolveProfitabilityStudyOptionCodesExpression(AssignmentMetadata aAssignmentMetadata);

	protected abstract Expression<Date> resolveAssignmentChangeDateExpression(AssignmentMetadata aAssignmentMetadata);

	/**
	 * Creates summary item
	 *
	 * @param aTransactionId transaction id
	 * @param aDataFilter data filter
	 * @param aQueryFetch query fetch command
	 * @return summary item
	 */
	public BCiCarModelVersionAssignmentFlatItemOTO createSummaryItem(
			BCcDataId aTransactionId,
			BCiDataFilterITO<?> aDataFilter, Function<HibernateQuery<Tuple>, List<Tuple>> aQueryFetch) {

		HibernateQuery<BCiCarModelVersionAssignmentFlatItemOTO> query = this.buildQuery(aTransactionId, aDataFilter, false, false);

		Map<String, Expression<?>> fieldProjectionMap = this.getFieldProjectionMap();
		Expression<?> expression = fieldProjectionMap.get(BCcgTOMetadata.PROTOCOL_CARMODEL_CAR_MODEL_VERSION_ASSIGNMENT_FLAT_ITEM_OTO.CAR_COUNT);

		@SuppressWarnings("unchecked")
		NumberExpression<Integer> sumExpression = Expressions.asNumber((Expression<Integer>) expression).sum();

		List<Tuple> tuples = aQueryFetch.apply(query.select(Projections.tuple(sumExpression)));

		Integer carCountTotal;
		if (tuples.isEmpty()) {
			carCountTotal = 0;
		}
		else {
			Tuple tuple = tuples.get(0);
			carCountTotal = BCsCommonUtils.coalesce(tuple.get(sumExpression));
		}

		BCcgdCarModelVersionAssignmentFlatItemOTO itemOTO = new BCcgdCarModelVersionAssignmentFlatItemOTO();
		itemOTO.setCarModelVersionId(null);
		itemOTO.setCarModelVersionCode(null);
		itemOTO.setCarModelVersionName(null);
		itemOTO.setState(null);
		itemOTO.setSignificant(null);
		itemOTO.setCarLineCode(null);
		itemOTO.setCarBodyCode(null);
		itemOTO.setCarDesignCode(null);
		itemOTO.setCarEngineCode(null);
		itemOTO.setCarGearBoxCode(null);
		itemOTO.setCountryCode(null);
		itemOTO.setCustomerSegmentCode(null);
		itemOTO.setCarModelYearCode(null);
		itemOTO.setCarModelYearVersionCode(null);
		itemOTO.setCarUtilizationCode(null);
		itemOTO.setCarFuelTypeCode(null);
		itemOTO.setCarTaxCode(null);
		itemOTO.setCommercialCarModelCode(null);
		itemOTO.setCommercialCarModelVersionCode(null);
		itemOTO.setLogisticCarModelVersionCode(null);
		itemOTO.setCarModelSerieCode(null);
		itemOTO.setCarModelSpecialSerieCode(null);
		itemOTO.setIsSelected(null);
		itemOTO.setOriginalIsSelected(null);
		itemOTO.setModifiedIsSelected(null);
		itemOTO.setIsSelectedChangeDate(null);
		itemOTO.setCarCount(carCountTotal);
		itemOTO.setOriginalCarCount(null);
		itemOTO.setModifiedCarCount(null);
		itemOTO.setCarCountChangeDate(null);
		itemOTO.setChangeDate(null);
		itemOTO.setProfitabilityStudyOptionCount(null);
		itemOTO.setProfitabilityStudyOptionCodes(null);

		return itemOTO;
	}
}
