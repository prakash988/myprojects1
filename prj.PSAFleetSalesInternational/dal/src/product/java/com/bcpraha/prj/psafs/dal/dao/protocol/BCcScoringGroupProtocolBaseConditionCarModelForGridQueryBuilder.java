package com.bcpraha.prj.psafs.dal.dao.protocol;

import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.querydsl.query.BCcQueryBuilder;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryPredicateUtils;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBaseConditionState;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.common.to.protocol.condition.BCcgdProtocolBaseConditionCarModelItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.condition.BCiProtocolBaseConditionCarModelItemOTO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolBaseConditionCarModelEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolBaseConditionEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolTypeEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgScoringGroupProtocolBaseConditionEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgScoringGroupProtocolTypeEOMetadata;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcScoringGroupProtocolBaseConditionCarModelForGridQueryBuilder}
 * </p>
 * <p>
 * Description: ScoringGroupProtocolBaseConditionCarModel For Grid QueryBuilder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Prakash Gangappa
 * @date 30-07-2023 21:40
 */
public class BCcScoringGroupProtocolBaseConditionCarModelForGridQueryBuilder
		extends BCcQueryBuilder<BCiProtocolBaseConditionCarModelItemOTO> {

	private final BCcDataId scoringGroupId;
	private final Date referenceDate;
	private final Collection<BCcDataId> carModelIdCollection;
	private final Collection<BCcDataId> protocolTypeIdCollection;

	private BCcgProtocolBaseConditionCarModelEOMetadata metadata;

	/**
	 * @param aScoringGroupId scoring group id
	 * @param aReferenceDate ReferenceDate
	 * @param aCarModelIdCollection Collection of CarModelId
	 * @param aProtocolTypeIdCollection Collection of protocol types
	 */
	public BCcScoringGroupProtocolBaseConditionCarModelForGridQueryBuilder(
			BCcDataId aScoringGroupId,
			Date aReferenceDate,
			Collection<BCcDataId> aCarModelIdCollection,
			Collection<BCcDataId> aProtocolTypeIdCollection) {
		this.scoringGroupId = aScoringGroupId;
		this.referenceDate = aReferenceDate;
		this.carModelIdCollection = aCarModelIdCollection;
		this.protocolTypeIdCollection = aProtocolTypeIdCollection;
	}

	/**
	 * @return metadata
	 */
	public BCcgProtocolBaseConditionCarModelEOMetadata getMetadata() {
		return metadata;
	}

	@Override
	protected void initBuilder(String aQueryBuilderAlias) {
		super.initBuilder(aQueryBuilderAlias);
		String entityAlias = resolveEntityAlias("protocol_base_condition_car_model", aQueryBuilderAlias);
		metadata = new BCcgProtocolBaseConditionCarModelEOMetadata(entityAlias);
	}

	@Override
	protected HibernateQuery<BCiProtocolBaseConditionCarModelItemOTO> createQuery(BCcDataId aTransactionId) {

		HibernateQuery<BCiProtocolBaseConditionCarModelItemOTO> query = BCsQueryDslFactory.createDetachedQueryFrom(metadata);

		BCcgProtocolBaseConditionEOMetadata baseConditionEOMetadata = BCcgProtocolBaseConditionEOMetadata.protocolBaseCondition;
		query.join(metadata.protocolBaseCondition, baseConditionEOMetadata);

		if (scoringGroupId != null) {
			BCcgScoringGroupProtocolBaseConditionEOMetadata scoringGroupProtocolBaseConditionMetadata = BCcgScoringGroupProtocolBaseConditionEOMetadata.scoringGroupProtocolBaseCondition;
			query.join(scoringGroupProtocolBaseConditionMetadata).on(scoringGroupProtocolBaseConditionMetadata.protocolBaseCondition.eq(
					baseConditionEOMetadata));

			BCcgScoringGroupProtocolTypeEOMetadata scoringGroupProtocolTypeMetadata = BCcgScoringGroupProtocolTypeEOMetadata.scoringGroupProtocolType;
			query.join(scoringGroupProtocolBaseConditionMetadata.scoringGroupProtocolType, scoringGroupProtocolTypeMetadata);

			query.where(scoringGroupProtocolTypeMetadata.scoringGroup.scoringGroupId.eq(scoringGroupId));
		}

		if (referenceDate != null) {
			query.where(baseConditionEOMetadata.validSince.loe(referenceDate));
			query.where(baseConditionEOMetadata.validUntil.goe(referenceDate));
		}

		BCcgProtocolTypeEOMetadata protocolTypeEOMetadata = BCcgProtocolTypeEOMetadata.protocolType;
		query.join(baseConditionEOMetadata.protocolType, protocolTypeEOMetadata);
		query.where(protocolTypeEOMetadata.protocolTypeId.in(protocolTypeIdCollection, false));
		query.where(metadata.carModel.carModelId.in(carModelIdCollection, false));
		query.where(BCsQueryPredicateUtils.createInPredicate(
				baseConditionEOMetadata.state,
				BCnProtocolBaseConditionState.getReleasedStateSet(),
				false));

		return query;
	}

	@Override
	protected void addSingleItemPredicate(
			HibernateQuery<BCiProtocolBaseConditionCarModelItemOTO> aQuery,
			BCcDataId aProtocolBaseConditionCarModelId) {
		aQuery.where(metadata.protocolBaseConditionCarModelId.eq(aProtocolBaseConditionCarModelId));
	}

	@Override
	protected Class<? extends BCiProtocolBaseConditionCarModelItemOTO> getResultTypeClass() {
		return BCcgdProtocolBaseConditionCarModelItemOTO.class;
	}

	@Override
	protected ComparableExpression<BCcDataId> getIdentProjection() {
		return metadata.protocolBaseConditionCarModelId;
	}

	@Override
	protected void addDefaultOrder(HibernateQuery<BCiProtocolBaseConditionCarModelItemOTO> aQuery) {
		aQuery.orderBy(metadata.protocolBaseConditionCarModelId.asc());
	}

	@Override
	protected Map<String, Expression<?>> getFieldProjectionMap() {
		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>();

		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_CAR_MODEL_ITEM_OTO.PROTOCOL_TYPE_ID,
				metadata.protocolBaseCondition.protocolType.protocolTypeId);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_CAR_MODEL_ITEM_OTO.CAR_MODEL_ID,
				metadata.carModel.carModelId);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_CAR_MODEL_ITEM_OTO.DEFAULT_DISCOUNT,
				metadata.defaultDiscount);

		return fieldProjectionMap;
	}
}

