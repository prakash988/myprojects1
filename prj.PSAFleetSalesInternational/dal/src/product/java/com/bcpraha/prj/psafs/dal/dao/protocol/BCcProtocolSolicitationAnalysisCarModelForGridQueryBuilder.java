package com.bcpraha.prj.psafs.dal.dao.protocol;

import static com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory.createDetachedQueryFrom;

import java.math.BigDecimal;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.querydsl.query.BCcQueryBuilder;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryPredicateUtils;
import com.bcpraha.common.util.filter.BCcSingleRightValue;
import com.bcpraha.common.util.filter.BCnComparisonOperator;
import com.bcpraha.common.util.filter.builder.BCiFilterFieldBuilder;
import com.bcpraha.prj.psafs.bl.common.protocol.BCiProtocolSolicitationAnalysisScoringLevelFieldDefinition;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolSolicitationAnalysisFieldType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnScoringGroupCarModelState;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.common.to.protocol.solicitation.analysis.BCcgdProtocolSolicitationAnalysisCarModelFlatItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.solicitation.analysis.BCiProtocolSolicitationAnalysisCarModelFlatItemOTO;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolBaseConditionCarModelEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolSolicitationAnalysisCarModelEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolSolicitationAnalysisDataEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgScoringGroupCarModelForGridEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgScoringGroupChangeRequestCarModelEOMetadata;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.core.types.dsl.Expressions;
import com.querydsl.core.types.dsl.NumberExpression;
import com.querydsl.core.types.dsl.StringExpression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcProtocolSolicitationAnalysisCarModelForGridQueryBuilder}
 * </p>
 * <p>
 * Description: Protocol solicitation analysis car model for grid query builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 08.11.2023 9:20
 */
public class BCcProtocolSolicitationAnalysisCarModelForGridQueryBuilder
		extends BCcQueryBuilder<BCiProtocolSolicitationAnalysisCarModelFlatItemOTO> {

	private final BCcDataId scoringGroupId;
	private final BCcDataId scoringGroupChangeRequestId;

	private final Map<String, Expression<?>> dynamicFieldProjectionMap;
	private final Map<Expression<?>, BCiProtocolSolicitationAnalysisScoringLevelFieldDefinition> dynamicFieldDefinitionMap;
	private final Collection<BCnScoringGroupCarModelState> scoringGroupCarModelStateCollection;

	private BCcgScoringGroupCarModelForGridEOMetadata metadata;

	/**
	 * @param aScoringGroupId scoring group
	 * @param aScoringGroupChangeRequestId scoring group change request
	 * @param aScoringGroupCarModelStateCollection scoring grou car model state collection
	 * @param aFieldDefinitionList field definition list
	 */
	public BCcProtocolSolicitationAnalysisCarModelForGridQueryBuilder(
			BCcDataId aScoringGroupId,
			BCcDataId aScoringGroupChangeRequestId,
			Collection<BCnScoringGroupCarModelState> aScoringGroupCarModelStateCollection,
			List<BCiProtocolSolicitationAnalysisScoringLevelFieldDefinition> aFieldDefinitionList) {
		scoringGroupId = aScoringGroupId;
		scoringGroupChangeRequestId = aScoringGroupChangeRequestId;
		scoringGroupCarModelStateCollection = aScoringGroupCarModelStateCollection;
		dynamicFieldProjectionMap = new HashMap<>();
		dynamicFieldDefinitionMap = new HashMap<>();

		if (aFieldDefinitionList != null) {
			for (BCiProtocolSolicitationAnalysisScoringLevelFieldDefinition fieldDefinition : aFieldDefinitionList) {

				StringExpression expression = Expressions.asString(fieldDefinition.getFieldIdent());

				dynamicFieldProjectionMap.put(
						fieldDefinition.getFieldIdent(),
						expression);
				dynamicFieldDefinitionMap.put(
						expression,
						fieldDefinition);
			}
		}
	}

	@Override
	protected void initBuilder(String aQueryBuilderAlias) {
		super.initBuilder(aQueryBuilderAlias);
		String entityAlias = resolveEntityAlias("sgcmfgqb", aQueryBuilderAlias);
		metadata = new BCcgScoringGroupCarModelForGridEOMetadata(entityAlias);
	}

	@Override
	protected HibernateQuery<BCiProtocolSolicitationAnalysisCarModelFlatItemOTO> createQuery(BCcDataId aTransactionId) {
		HibernateQuery<BCiProtocolSolicitationAnalysisCarModelFlatItemOTO> query = createDetachedQueryFrom(metadata);

		if (scoringGroupId == null) {
			throw new IllegalArgumentException("Scoring group id is mandatory!");
		}

		query.where(metadata.scoringGroupId.eq(scoringGroupId));

		if (scoringGroupChangeRequestId != null) {
			query.where(metadata.scoringGroupChangeRequestId.eq(scoringGroupChangeRequestId).or(metadata.scoringGroupChangeRequestId.isNull()));
		}
		if (scoringGroupCarModelStateCollection != null) {
			query.where(BCsQueryPredicateUtils.createInPredicate(metadata.carModelState, scoringGroupCarModelStateCollection, false));
		}

		return query;
	}

	@Override
	protected void addSingleItemPredicate(HibernateQuery<BCiProtocolSolicitationAnalysisCarModelFlatItemOTO> aQuery, BCcDataId aItemId) {
		aQuery.where(metadata.carModelId.eq(aItemId));
	}

	@Override
	protected Class<? extends BCiProtocolSolicitationAnalysisCarModelFlatItemOTO> getResultTypeClass() {
		return BCcgdProtocolSolicitationAnalysisCarModelFlatItemOTO.class;
	}

	@Override
	protected Map<String, Expression<?>> getFieldProjectionMap() {

		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>();

		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_SOLICITATION_ANALYSIS_PROTOCOL_SOLICITATION_ANALYSIS_CAR_MODEL_FLAT_ITEM_OTO.CAR_MODEL_ID,
				metadata.carModelId);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_SOLICITATION_ANALYSIS_PROTOCOL_SOLICITATION_ANALYSIS_CAR_MODEL_FLAT_ITEM_OTO.SORT_ORDER,
				metadata.carModelSortOrder);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_SOLICITATION_ANALYSIS_PROTOCOL_SOLICITATION_ANALYSIS_CAR_MODEL_FLAT_ITEM_OTO.CAR_MODEL_CODE,
				metadata.carModelCode);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_SOLICITATION_ANALYSIS_PROTOCOL_SOLICITATION_ANALYSIS_CAR_MODEL_FLAT_ITEM_OTO.CAR_MODEL_NAME,
				metadata.carModelName);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_SOLICITATION_ANALYSIS_PROTOCOL_SOLICITATION_ANALYSIS_CAR_MODEL_FLAT_ITEM_OTO.CAR_MODEL_STATE,
				metadata.carModelState);

		fieldProjectionMap.putAll(dynamicFieldProjectionMap);

		return fieldProjectionMap;
	}

	@Override
	protected ComparableExpression<BCcDataId> getIdentProjection() {
		return metadata.carModelId;
	}

	@Override
	protected void addDefaultOrder(HibernateQuery<BCiProtocolSolicitationAnalysisCarModelFlatItemOTO> aQuery) {
		aQuery.orderBy(metadata.carModelId.asc());
	}

	@Override
	protected Map<Expression<?>, BCiFilterFieldBuilder<Predicate, ? extends Expression<?>, ?>> createCustomFilterBuilderMap(BCcDataId aTransactionId) {

		Map<Expression<?>, BCiFilterFieldBuilder<Predicate, ? extends Expression<?>, ?>> filterFieldBuilderMap = new HashMap<>();

		for (Map.Entry<Expression<?>, BCiProtocolSolicitationAnalysisScoringLevelFieldDefinition> entry : dynamicFieldDefinitionMap.entrySet()) {

			BCiProtocolSolicitationAnalysisScoringLevelFieldDefinition fieldDefinition = entry.getValue();
			BCnProtocolSolicitationAnalysisFieldType fieldType = fieldDefinition.getAnalysisFieldType();

			BCiFilterFieldBuilder<Predicate, ? extends Expression<?>, ?> filter;
			switch (fieldType) {
			case CURRENT_DISCOUNT:
				filter = new BCcProtocolSolicitationAnalysisCarModelCurrentDiscountFilterFieldBuilder(
						fieldDefinition.getProtocolBaseConditionId(), metadata);
				break;
			case MANUAL_SOLICITATION_RATIO:
				filter = new BCcProtocolSolicitationAnalysisCarModelManualSolicitationRatioFilterFieldBuilder(
						fieldDefinition.getScoringGroupProtocolBaseConditionId(), fieldDefinition.getProtocolSolicitationAnalysisKpiId(), metadata);
				break;
			case AVERAGE_REQUESTED_DISCOUNT:
				filter = new BCcProtocolSolicitationAnalysisCarModelAverageRequestedDiscountFilterFieldBuilder(
						fieldDefinition.getScoringGroupProtocolBaseConditionId(), fieldDefinition.getProtocolSolicitationAnalysisKpiId(), metadata);
				break;
			case AVERAGE_APPROVED_DISCOUNT:
				filter = new BCcProtocolSolicitationAnalysisCarModelAverageApprovedDiscountFilterFieldBuilder(
						fieldDefinition.getScoringGroupProtocolBaseConditionId(), fieldDefinition.getProtocolSolicitationAnalysisKpiId(), metadata);
				break;
			case NEW_DISCOUNT:
				filter = new BCcProtocolSolicitationAnalysisCarModelNewDiscountFilterFieldBuilder(
						fieldDefinition.getScoringGroupProtocolTypeId(), metadata);
				break;
			default:
				throw new IllegalArgumentException("Unsupported field type [" + fieldType + "]!");
			}

			filterFieldBuilderMap.put(entry.getKey(), filter);
		}

		return filterFieldBuilderMap;
	}

	private static final class BCcProtocolSolicitationAnalysisCarModelCurrentDiscountFilterFieldBuilder
			implements BCiFilterFieldBuilder<Predicate, Expression<?>, BigDecimal> {

		private final BCcDataId protocolBaseConditionId;
		private final BCcgScoringGroupCarModelForGridEOMetadata scoringGroupCarModelForGridMetadata;

		/**
		 * @param aProtocolBaseConditionId the identifier of the protocol base condition
		 * @param aScoringGroupCarModelForGridMetadata entity metadata
		 */
		private BCcProtocolSolicitationAnalysisCarModelCurrentDiscountFilterFieldBuilder(
				BCcDataId aProtocolBaseConditionId,
				BCcgScoringGroupCarModelForGridEOMetadata aScoringGroupCarModelForGridMetadata) {
			protocolBaseConditionId = aProtocolBaseConditionId;
			scoringGroupCarModelForGridMetadata = aScoringGroupCarModelForGridMetadata;
		}

		@Override
		public Predicate buildFieldCondition(
				Expression<?> aField,
				BCnComparisonOperator aComparisonOperator,
				BCcSingleRightValue<BigDecimal> aRightValue,
				boolean aIsNegation,
				boolean aIsCaseInsensitive) {

			BCcgProtocolBaseConditionCarModelEOMetadata metadata = BCcgProtocolBaseConditionCarModelEOMetadata.protocolBaseConditionCarModel;

			HibernateQuery<BCcDataId> query = BCsQueryDslFactory.createDetachedQueryFrom(metadata);

			query.select(metadata.protocolBaseConditionCarModelId);

			query.where(metadata.protocolBaseCondition.protocolBaseConditionId.eq(protocolBaseConditionId));
			query.where(metadata.carModel.carModelId.eq(scoringGroupCarModelForGridMetadata.carModelId));

			query.where(BCsCommonDaoUtils.createComparisonPredicate(metadata.defaultDiscount, aRightValue.getValue(), aComparisonOperator));

			Predicate result;
			if (aIsNegation) {
				result = query.notExists();
			}
			else {
				result = query.exists();
			}
			return result;
		}
	}

	private static final class BCcProtocolSolicitationAnalysisCarModelManualSolicitationRatioFilterFieldBuilder
			extends BCcProtocolSolicitationAnalysisCarModelDataFilterFieldBuilder {

		/**
		 * @param aScoringGroupProtocolBaseConditionId the identifier of the scoring group protocol base condition
		 * @param aProtocolSolicitationAnalysisKpiId the identifier of the protocol solicitation analysis kpi
		 * @param aScoringGroupCarModelForGridMetadata entity metadata
		 */
		private BCcProtocolSolicitationAnalysisCarModelManualSolicitationRatioFilterFieldBuilder(
				BCcDataId aScoringGroupProtocolBaseConditionId,
				BCcDataId aProtocolSolicitationAnalysisKpiId,
				BCcgScoringGroupCarModelForGridEOMetadata aScoringGroupCarModelForGridMetadata) {
			super(aScoringGroupProtocolBaseConditionId, aProtocolSolicitationAnalysisKpiId, aScoringGroupCarModelForGridMetadata);
		}

		@Override
		protected NumberExpression<BigDecimal> getFilteredValue(BCcgProtocolSolicitationAnalysisDataEOMetadata aMetadata) {
			return BCsCommonDaoUtils.calculatePercentageRoundingDown(
					aMetadata.manualProtocolSolicitationCount, aMetadata.protocolSolicitationCount, 2);
		}
	}

	private static final class BCcProtocolSolicitationAnalysisCarModelAverageRequestedDiscountFilterFieldBuilder
			extends BCcProtocolSolicitationAnalysisCarModelDataFilterFieldBuilder {

		/**
		 * @param aScoringGroupProtocolBaseConditionId the identifier of the scoring group protocol base condition
		 * @param aProtocolSolicitationAnalysisKpiId the identifier of the protocol solicitation analysis kpi
		 * @param aScoringGroupCarModelForGridMetadata entity metadata
		 */
		private BCcProtocolSolicitationAnalysisCarModelAverageRequestedDiscountFilterFieldBuilder(
				BCcDataId aScoringGroupProtocolBaseConditionId,
				BCcDataId aProtocolSolicitationAnalysisKpiId,
				BCcgScoringGroupCarModelForGridEOMetadata aScoringGroupCarModelForGridMetadata) {
			super(aScoringGroupProtocolBaseConditionId, aProtocolSolicitationAnalysisKpiId, aScoringGroupCarModelForGridMetadata);
		}

		@Override
		protected NumberExpression<BigDecimal> getFilteredValue(BCcgProtocolSolicitationAnalysisDataEOMetadata aMetadata) {
			return aMetadata.averageRequestedDiscount;
		}
	}

	private static final class BCcProtocolSolicitationAnalysisCarModelAverageApprovedDiscountFilterFieldBuilder
			extends BCcProtocolSolicitationAnalysisCarModelDataFilterFieldBuilder {

		/**
		 * @param aScoringGroupProtocolBaseConditionId the identifier of the scoring group protocol base condition
		 * @param aProtocolSolicitationAnalysisKpiId the identifier of the protocol solicitation analysis kpi
		 * @param aScoringGroupCarModelForGridMetadata entity metadata
		 */
		private BCcProtocolSolicitationAnalysisCarModelAverageApprovedDiscountFilterFieldBuilder(
				BCcDataId aScoringGroupProtocolBaseConditionId,
				BCcDataId aProtocolSolicitationAnalysisKpiId,
				BCcgScoringGroupCarModelForGridEOMetadata aScoringGroupCarModelForGridMetadata) {
			super(aScoringGroupProtocolBaseConditionId, aProtocolSolicitationAnalysisKpiId, aScoringGroupCarModelForGridMetadata);
		}

		@Override
		protected NumberExpression<BigDecimal> getFilteredValue(BCcgProtocolSolicitationAnalysisDataEOMetadata aMetadata) {
			return aMetadata.averageApprovedDiscount;
		}
	}

	private static abstract class BCcProtocolSolicitationAnalysisCarModelDataFilterFieldBuilder
			implements BCiFilterFieldBuilder<Predicate, Expression<?>, BigDecimal> {

		private final BCcDataId scoringGroupProtocolBaseConditionId;
		private final BCcDataId protocolSolicitationAnalysisKpiId;
		private final BCcgScoringGroupCarModelForGridEOMetadata scoringGroupCarModelForGridMetadata;

		/**
		 * @param aScoringGroupProtocolBaseConditionId the identifier of the scoring group protocol base condition
		 * @param aProtocolSolicitationAnalysisKpiId the identifier of the protocol solicitation analysis kpi
		 * @param aScoringGroupCarModelForGridMetadata entity metadata
		 */
		private BCcProtocolSolicitationAnalysisCarModelDataFilterFieldBuilder(
				BCcDataId aScoringGroupProtocolBaseConditionId,
				BCcDataId aProtocolSolicitationAnalysisKpiId,
				BCcgScoringGroupCarModelForGridEOMetadata aScoringGroupCarModelForGridMetadata) {
			scoringGroupProtocolBaseConditionId = aScoringGroupProtocolBaseConditionId;
			protocolSolicitationAnalysisKpiId = aProtocolSolicitationAnalysisKpiId;
			scoringGroupCarModelForGridMetadata = aScoringGroupCarModelForGridMetadata;
		}

		@Override
		public Predicate buildFieldCondition(
				Expression<?> aField,
				BCnComparisonOperator aComparisonOperator,
				BCcSingleRightValue<BigDecimal> aRightValue,
				boolean aIsNegation,
				boolean aIsCaseInsensitive) {

			BCcgProtocolSolicitationAnalysisDataEOMetadata metadata = BCcgProtocolSolicitationAnalysisDataEOMetadata.protocolSolicitationAnalysisData;

			HibernateQuery<BCcDataId> query = BCsQueryDslFactory.createDetachedQueryFrom(metadata);

			BCcgProtocolSolicitationAnalysisCarModelEOMetadata protocolSolicitationAnalysisCarModelMetadata =
					BCcgProtocolSolicitationAnalysisCarModelEOMetadata.protocolSolicitationAnalysisCarModel;
			query.join(metadata.protocolSolicitationAnalysisCarModel, protocolSolicitationAnalysisCarModelMetadata);

			query.select(metadata.protocolSolicitationAnalysisDataId);

			query.where(protocolSolicitationAnalysisCarModelMetadata.scoringGroupProtocolBaseCondition.scoringGroupProtocolBaseConditionId.eq(
					scoringGroupProtocolBaseConditionId));
			query.where(metadata.protocolSolicitationAnalysisKpi.protocolSolicitationAnalysisKpiId.eq(protocolSolicitationAnalysisKpiId));
			query.where(protocolSolicitationAnalysisCarModelMetadata.protocolBaseConditionCarModel.carModel.carModelId.eq(
					scoringGroupCarModelForGridMetadata.carModelId));

			query.where(BCsCommonDaoUtils.createComparisonPredicate(getFilteredValue(metadata), aRightValue.getValue(), aComparisonOperator));

			Predicate result;
			if (aIsNegation) {
				result = query.notExists();
			}
			else {
				result = query.exists();
			}
			return result;
		}

		protected abstract NumberExpression<BigDecimal> getFilteredValue(BCcgProtocolSolicitationAnalysisDataEOMetadata aMetadata);
	}

	private static final class BCcProtocolSolicitationAnalysisCarModelNewDiscountFilterFieldBuilder
			implements BCiFilterFieldBuilder<Predicate, Expression<?>, BigDecimal> {

		private final BCcDataId scoringGroupProtocolTypeId;
		private final BCcgScoringGroupCarModelForGridEOMetadata scoringGroupCarModelForGridMetadata;

		/**
		 * @param aScoringGroupProtocolTypeId the identifier of the scoring group protocol type
		 * @param aScoringGroupCarModelForGridMetadata entity metadata
		 */
		private BCcProtocolSolicitationAnalysisCarModelNewDiscountFilterFieldBuilder(
				BCcDataId aScoringGroupProtocolTypeId,
				BCcgScoringGroupCarModelForGridEOMetadata aScoringGroupCarModelForGridMetadata) {
			scoringGroupProtocolTypeId = aScoringGroupProtocolTypeId;
			scoringGroupCarModelForGridMetadata = aScoringGroupCarModelForGridMetadata;
		}

		@Override
		public Predicate buildFieldCondition(
				Expression<?> aField,
				BCnComparisonOperator aComparisonOperator,
				BCcSingleRightValue<BigDecimal> aRightValue,
				boolean aIsNegation,
				boolean aIsCaseInsensitive) {

			BCcgScoringGroupChangeRequestCarModelEOMetadata metadata = BCcgScoringGroupChangeRequestCarModelEOMetadata.scoringGroupChangeRequestCarModel;

			HibernateQuery<BCcDataId> query = BCsQueryDslFactory.createDetachedQueryFrom(metadata);

			query.select(metadata.scoringGroupChangeRequestCarModelId);

			query.where(metadata.scoringGroupProtocolType.scoringGroupProtocolTypeId.eq(scoringGroupProtocolTypeId));
			query.where(metadata.scoringGroupChangeRequest.scoringGroupChangeRequestId.eq(scoringGroupCarModelForGridMetadata.scoringGroupChangeRequestId));
			query.where(metadata.carModel.carModelId.eq(scoringGroupCarModelForGridMetadata.carModelId));

			query.where(BCsCommonDaoUtils.createComparisonPredicate(metadata.discount, aRightValue.getValue(), aComparisonOperator));

			Predicate result;
			if (aIsNegation) {
				result = query.notExists();
			}
			else {
				result = query.exists();
			}
			return result;
		}
	}
}
