package com.bcpraha.prj.psafs.dal.dao.protocol;

import static com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory.createDetachedQueryFrom;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.querydsl.query.BCcQueryBuilder;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.common.to.protocol.solicitation.analysis.BCcgdProtocolSolicitationAnalysisNewDiscountFlatCellValueOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.solicitation.analysis.BCiProtocolSolicitationAnalysisNewDiscountFlatCellValueOTO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolBaseConditionCarModelEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolBaseConditionEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgScoringGroupChangeRequestCarModelEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgScoringGroupProtocolBaseConditionEOMetadata;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcProtocolSolicitationAnalysisNewDiscountQueryBuilder}
 * </p>
 * <p>
 * Description: Protocol solicitation analysis new discount query builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 15.11.2023 13:54
 */
public class BCcProtocolSolicitationAnalysisNewDiscountQueryBuilder extends
		BCcQueryBuilder<BCiProtocolSolicitationAnalysisNewDiscountFlatCellValueOTO> {

	private final Collection<BCcDataId> carModelIdCollection;
	private final Collection<BCcDataId> scoringGroupProtocolTypeIdCollection;
	private final Collection<BCcDataId> protocolBaseConditionIdCollection;
	private final BCcDataId scoringGroupChangeRequestId;

	private BCcgScoringGroupChangeRequestCarModelEOMetadata metadata;
	private BCcgProtocolBaseConditionCarModelEOMetadata protocolBaseConditionCarModelMetadata;

	/**
	 * @param aCarModelIdCollection collection of car model identifiers
	 * @param aScoringGroupProtocolTypeIdCollection collection of scoring group protocol type identifiers
	 * @param aProtocolBaseConditionIdCollection collection of protocol base condition ids
	 * @param aScoringGroupChangeRequestId identifier of the scoring group change request
	 */
	public BCcProtocolSolicitationAnalysisNewDiscountQueryBuilder(
			Collection<BCcDataId> aCarModelIdCollection,
			Collection<BCcDataId> aScoringGroupProtocolTypeIdCollection,
			Collection<BCcDataId> aProtocolBaseConditionIdCollection,
			BCcDataId aScoringGroupChangeRequestId) {
		carModelIdCollection = aCarModelIdCollection;
		scoringGroupProtocolTypeIdCollection = aScoringGroupProtocolTypeIdCollection;
		protocolBaseConditionIdCollection = aProtocolBaseConditionIdCollection;
		scoringGroupChangeRequestId = aScoringGroupChangeRequestId;
	}

	@Override
	protected void initBuilder(String aQueryBuilderAlias) {
		super.initBuilder(aQueryBuilderAlias);
		metadata = new BCcgScoringGroupChangeRequestCarModelEOMetadata(resolveEntityAlias("sgcrcmqb", aQueryBuilderAlias));
		protocolBaseConditionCarModelMetadata = new BCcgProtocolBaseConditionCarModelEOMetadata(resolveEntityAlias(
				"prbccm",
				aQueryBuilderAlias));

	}

	@Override
	protected HibernateQuery<BCiProtocolSolicitationAnalysisNewDiscountFlatCellValueOTO> createQuery(BCcDataId aTransactionId) {

		if (scoringGroupChangeRequestId == null) {
			throw new IllegalArgumentException("Scoring group change request id is mandatory!");
		}
		if (protocolBaseConditionIdCollection == null) {
			throw new IllegalArgumentException("Protocol base conditions must be defined");
		}

		HibernateQuery<BCiProtocolSolicitationAnalysisNewDiscountFlatCellValueOTO> query = createDetachedQueryFrom(metadata);

		BCcgScoringGroupProtocolBaseConditionEOMetadata scoringGroupProtocolBaseConditionMetadata = BCcgScoringGroupProtocolBaseConditionEOMetadata.scoringGroupProtocolBaseCondition;
		query.join(scoringGroupProtocolBaseConditionMetadata).on(metadata.scoringGroupProtocolType.eq(scoringGroupProtocolBaseConditionMetadata.scoringGroupProtocolType));

		BCcgProtocolBaseConditionEOMetadata protocolBaseConditionMetadata = BCcgProtocolBaseConditionEOMetadata.protocolBaseCondition;
		query.join(scoringGroupProtocolBaseConditionMetadata.protocolBaseCondition, protocolBaseConditionMetadata);

		query.leftJoin(protocolBaseConditionCarModelMetadata).on(metadata.carModel.eq(protocolBaseConditionCarModelMetadata.carModel).and(
				protocolBaseConditionCarModelMetadata.protocolBaseCondition.eq(protocolBaseConditionMetadata)));

		query.where(protocolBaseConditionMetadata.protocolBaseConditionId.in(protocolBaseConditionIdCollection, false));
		query.leftJoin(protocolBaseConditionCarModelMetadata).on(protocolBaseConditionCarModelMetadata.carModel.eq(metadata.carModel));

		if (carModelIdCollection != null) {
			query.where(metadata.carModel.carModelId.in(carModelIdCollection, false));
		}

		if (scoringGroupProtocolTypeIdCollection != null) {
			query.where(metadata.scoringGroupProtocolType.scoringGroupProtocolTypeId.in(scoringGroupProtocolTypeIdCollection, false));
		}

		query.where(metadata.scoringGroupChangeRequest.scoringGroupChangeRequestId.eq(scoringGroupChangeRequestId));

		return query;
	}

	@Override
	protected void addSingleItemPredicate(
			HibernateQuery<BCiProtocolSolicitationAnalysisNewDiscountFlatCellValueOTO> aQuery,
			BCcDataId aItemId) {
		aQuery.where(metadata.scoringGroupChangeRequestCarModelId.eq(aItemId));
	}

	@Override
	protected Class<? extends BCiProtocolSolicitationAnalysisNewDiscountFlatCellValueOTO> getResultTypeClass() {
		return BCcgdProtocolSolicitationAnalysisNewDiscountFlatCellValueOTO.class;
	}

	@Override
	protected Map<String, Expression<?>> getFieldProjectionMap() {

		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>();

		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_SOLICITATION_ANALYSIS_PROTOCOL_SOLICITATION_ANALYSIS_NEW_DISCOUNT_FLAT_CELL_VALUE_OTO.SCORING_GROUP_PROTOCOL_TYPE_ID,
				metadata.scoringGroupProtocolType.scoringGroupProtocolTypeId);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_SOLICITATION_ANALYSIS_PROTOCOL_SOLICITATION_ANALYSIS_NEW_DISCOUNT_FLAT_CELL_VALUE_OTO.CAR_MODEL_ID,
				metadata.carModel.carModelId);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_SOLICITATION_ANALYSIS_PROTOCOL_SOLICITATION_ANALYSIS_NEW_DISCOUNT_FLAT_CELL_VALUE_OTO.DISCOUNT,
				metadata.discount);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_SOLICITATION_ANALYSIS_PROTOCOL_SOLICITATION_ANALYSIS_NEW_DISCOUNT_FLAT_CELL_VALUE_OTO.ORIGINAL_DISCOUNT,
				protocolBaseConditionCarModelMetadata.defaultDiscount);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_SOLICITATION_ANALYSIS_PROTOCOL_SOLICITATION_ANALYSIS_NEW_DISCOUNT_FLAT_CELL_VALUE_OTO.CHANGE_DATE,
				metadata.changeDate);

		return fieldProjectionMap;
	}

	@Override
	protected ComparableExpression<BCcDataId> getIdentProjection() {
		return metadata.scoringGroupChangeRequestCarModelId;
	}

	@Override
	protected void addDefaultOrder(HibernateQuery<BCiProtocolSolicitationAnalysisNewDiscountFlatCellValueOTO> aQuery) {
		aQuery.orderBy(metadata.scoringGroupChangeRequestCarModelId.asc());
	}
}
