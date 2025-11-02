package com.bcpraha.prj.psafs.dal.dao.protocol;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.querydsl.query.BCcQueryBuilder;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.common.util.filter.BCcSingleRightValue;
import com.bcpraha.common.util.filter.BCnComparisonOperator;
import com.bcpraha.common.util.filter.builder.BCiFilterFieldBuilder;
import com.bcpraha.prj.psafs.bl.common.protocol.BCiScoringGroupCarModelFieldDefinition;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.common.to.protocol.scoring.BCcgdScoringGroupCarModelItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.scoring.BCiScoringGroupCarModelItemOTO;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.psafs.dal.eo.car.BCcgCarModelEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.car.BCcgCarModelSetItemEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolBaseConditionCarModelEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolBaseConditionEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgScoringGroupEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgScoringGroupProtocolTypeEOMetadata;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.core.types.dsl.Expressions;
import com.querydsl.core.types.dsl.StringExpression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcScoringGroupCarModelForGridQueryBuilder}
 * </p>
 * <p>
 * Description: ScoringGroupCarModelForGridQueryBuilder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Prakash Gangappa
 * @date 27-07-2023 11:20
 */
public class BCcScoringGroupCarModelForGridQueryBuilder extends BCcQueryBuilder<BCiScoringGroupCarModelItemOTO> {

	private final BCcDataId scoringGroupId;
	private final Map<String, Expression<?>> protocolBaseConditionCarModelFieldProjectionMap;

	private final Map<BCcDataId, Expression<?>> protocolBaseConditionCarModelFieldDefinitionMap;

	private BCcgCarModelSetItemEOMetadata carModelSetItemMetadata;
	private BCcgScoringGroupEOMetadata scoringGroupMetadata;
	private BCcgCarModelEOMetadata carModelMetadata;

	/**
	 * Constructor to initialize the BCcScoringGroupCarModelForGridQueryBuilder.
	 *
	 * @param aScoringGroupId The car model ID used for filtering the query.
	 * @param aScoringGroupCarModelFieldDefinitionList ScoringGroupCarModelFieldDefinitionList
	 */
	public BCcScoringGroupCarModelForGridQueryBuilder(
			BCcDataId aScoringGroupId,
			List<BCiScoringGroupCarModelFieldDefinition> aScoringGroupCarModelFieldDefinitionList) {

		this.scoringGroupId = aScoringGroupId;
		this.protocolBaseConditionCarModelFieldDefinitionMap = new HashMap<>();
		this.protocolBaseConditionCarModelFieldProjectionMap = new HashMap<>();
		if (aScoringGroupCarModelFieldDefinitionList != null) {
			for (BCiScoringGroupCarModelFieldDefinition fieldDefinition : aScoringGroupCarModelFieldDefinitionList) {
				String fieldAlias = fieldDefinition.getFieldIndent();
				StringExpression expression = Expressions.asString(fieldAlias);

				protocolBaseConditionCarModelFieldDefinitionMap.put(fieldDefinition.getProtocolTypeId(), expression);
				protocolBaseConditionCarModelFieldProjectionMap.put(fieldAlias, expression);
			}
		}
	}

	/**
	 * Get the metadata for the scoring group car model entity.
	 *
	 * @return BCcScoringGroupCarModelEOMetadata The scoring group car model metadata.
	 */
	public BCcgCarModelSetItemEOMetadata getCarModelSetItemMetadata() {
		return carModelSetItemMetadata;
	}

	@Override
	protected void initBuilder(String aQueryBuilderAlias) {
		super.initBuilder(aQueryBuilderAlias);
		carModelSetItemMetadata = new BCcgCarModelSetItemEOMetadata(resolveEntityAlias("cms", aQueryBuilderAlias));
		scoringGroupMetadata = new BCcgScoringGroupEOMetadata(resolveEntityAlias("scg", aQueryBuilderAlias));
		carModelMetadata = new BCcgCarModelEOMetadata(resolveEntityAlias("cm", aQueryBuilderAlias));
	}

	@Override
	protected HibernateQuery<BCiScoringGroupCarModelItemOTO> createQuery(BCcDataId aTransactionId) {
		HibernateQuery<BCiScoringGroupCarModelItemOTO> query = BCsQueryDslFactory.createDetachedQueryFrom(carModelSetItemMetadata);

		query.join(scoringGroupMetadata).on(scoringGroupMetadata.carModelSet.eq(carModelSetItemMetadata.carModelSet));
		query.join(carModelMetadata).on(carModelSetItemMetadata.carModel.eq(carModelMetadata));

		if (scoringGroupId != null) {
			query.where(scoringGroupMetadata.scoringGroupId.eq(scoringGroupId));
		}

		return query;
	}

	@Override
	protected void addSingleItemPredicate(HibernateQuery<BCiScoringGroupCarModelItemOTO> aQuery, BCcDataId aCarModelSetId) {
		aQuery.where(carModelSetItemMetadata.carModelSet.carModelSetId.eq(aCarModelSetId));
	}

	@Override
	protected Class<? extends BCcgdScoringGroupCarModelItemOTO> getResultTypeClass() {
		return BCcgdScoringGroupCarModelItemOTO.class;
	}

	@Override
	protected Map<String, Expression<?>> getFieldProjectionMap() {
		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>();

		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_SCORING_SCORING_GROUP_CAR_MODEL_ITEM_OTO.CAR_MODEL_ID,
				carModelMetadata.carModelId);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_SCORING_SCORING_GROUP_CAR_MODEL_ITEM_OTO.CAR_MODEL_CODE,
				carModelMetadata.carModelCode);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_SCORING_SCORING_GROUP_CAR_MODEL_ITEM_OTO.CAR_MODEL_NAME,
				carModelMetadata.carModelName);
		fieldProjectionMap.putAll(protocolBaseConditionCarModelFieldProjectionMap);
		return fieldProjectionMap;
	}

	@Override
	protected ComparableExpression<BCcDataId> getIdentProjection() {
		return carModelSetItemMetadata.carModelSet.carModelSetId;
	}

	@Override
	protected void addDefaultOrder(HibernateQuery<BCiScoringGroupCarModelItemOTO> aQuery) {
		aQuery.orderBy(carModelSetItemMetadata.carModelSetItemId.asc());
	}

	@Override
	protected Map<Expression<?>, BCiFilterFieldBuilder<Predicate, ? extends Expression<?>, ?>> createCustomFilterBuilderMap(BCcDataId aTransactionId) {

		Map<Expression<?>, BCiFilterFieldBuilder<Predicate, ? extends Expression<?>, ?>> filterFieldBuilderMap = new HashMap<>();

		for (Map.Entry<BCcDataId, Expression<?>> pairEntry : protocolBaseConditionCarModelFieldDefinitionMap.entrySet()) {
			filterFieldBuilderMap.put(
					pairEntry.getValue(),
					new BCcScoringGroupCarModelFilterFieldBuilder(scoringGroupMetadata, carModelMetadata, pairEntry.getKey()));
		}
		return filterFieldBuilderMap;
	}

	private static final class BCcScoringGroupCarModelFilterFieldBuilder
			implements BCiFilterFieldBuilder<Predicate, Expression<?>, BigDecimal> {

		private final BCcDataId protocolTypeId;
		private final BCcgScoringGroupEOMetadata scoringGroupMetadata;
		private final BCcgCarModelEOMetadata carModelMetadata;

		/**
		 * @param aScoringGroupMetadata scoring group metadata
		 * @param aCarModelMetadata car model metadata
		 * @param aProtocolTypeId Scoring level
		 */
		private BCcScoringGroupCarModelFilterFieldBuilder(
				BCcgScoringGroupEOMetadata aScoringGroupMetadata,
				BCcgCarModelEOMetadata aCarModelMetadata, BCcDataId aProtocolTypeId) {
			scoringGroupMetadata = aScoringGroupMetadata;
			carModelMetadata = aCarModelMetadata;
			this.protocolTypeId = aProtocolTypeId;

		}

		@Override
		public Predicate buildFieldCondition(
				Expression<?> aField,
				BCnComparisonOperator aComparisonOperator,
				BCcSingleRightValue<BigDecimal> aRightValue,
				boolean aIsNegation,
				boolean aIsCaseInsensitive) {

			BCcgProtocolBaseConditionCarModelEOMetadata protocolBaseConditionCarModelMetadata = BCcgProtocolBaseConditionCarModelEOMetadata.protocolBaseConditionCarModel;

			HibernateQuery<BCcDataId> query = BCsQueryDslFactory.createDetachedQueryFrom(protocolBaseConditionCarModelMetadata);
			query.select(protocolBaseConditionCarModelMetadata.carModel.carModelId);

			query.where(protocolBaseConditionCarModelMetadata.carModel.eq(this.carModelMetadata));

			BCcgProtocolBaseConditionEOMetadata protocolBaseConditionMetadata = BCcgProtocolBaseConditionEOMetadata.protocolBaseCondition;
			query.join(protocolBaseConditionCarModelMetadata.protocolBaseCondition, protocolBaseConditionMetadata);

			BCcgScoringGroupProtocolTypeEOMetadata scoringGroupProtocolTypeMetadata = BCcgScoringGroupProtocolTypeEOMetadata.scoringGroupProtocolType;
			query.innerJoin(scoringGroupProtocolTypeMetadata).on(scoringGroupProtocolTypeMetadata.protocolType.eq(
					protocolBaseConditionMetadata.protocolType));

			BCcgScoringGroupEOMetadata scoringGroupMetadata = BCcgScoringGroupEOMetadata.scoringGroup;
			query.join(scoringGroupMetadata).on(scoringGroupProtocolTypeMetadata.scoringGroup.eq(scoringGroupMetadata));
			query.where(scoringGroupMetadata.eq(this.scoringGroupMetadata));

			query.where(scoringGroupProtocolTypeMetadata.protocolType.protocolTypeId.eq(protocolTypeId));

			query.where(BCsCommonDaoUtils.createComparisonPredicate(
					protocolBaseConditionCarModelMetadata.defaultDiscount,
					aRightValue.getValue(),
					aComparisonOperator));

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

