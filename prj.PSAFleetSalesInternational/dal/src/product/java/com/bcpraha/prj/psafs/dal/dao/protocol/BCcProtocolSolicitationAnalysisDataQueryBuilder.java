package com.bcpraha.prj.psafs.dal.dao.protocol;

import static com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory.createDetachedQueryFrom;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.querydsl.query.BCcQueryBuilder;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.common.to.protocol.solicitation.analysis.BCcgdProtocolSolicitationAnalysisDataFlatCellValueOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.solicitation.analysis.BCiProtocolSolicitationAnalysisDataFlatCellValueOTO;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolSolicitationAnalysisCarModelEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolSolicitationAnalysisDataEOMetadata;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.dsl.CaseBuilder;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcProtocolSolicitationAnalysisDataQueryBuilder}
 * </p>
 * <p>
 * Description: Protocol solicitation analysis data query builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 15.11.2023 14:07
 */
public abstract class BCcProtocolSolicitationAnalysisDataQueryBuilder
		extends BCcQueryBuilder<BCiProtocolSolicitationAnalysisDataFlatCellValueOTO> {

	private final Collection<BCcDataId> scoringGroupProtocolBaseConditionIdCollection;
	private final Collection<BCcDataId> protocolSolicitationAnalysisKpiIdCollection;

	private BCcgProtocolSolicitationAnalysisDataEOMetadata metadata;
	private BCcgProtocolSolicitationAnalysisCarModelEOMetadata protocolSolicitationAnalysisCarModelMetadata;

	/**
	 * @param aScoringGroupProtocolBaseConditionIdCollection collection of scoring group protocol base condition identifiers
	 * @param aProtocolSolicitationAnalysisKpiIdCollection collection of protocol solicitation analysis kpi identifiers
	 */
	public BCcProtocolSolicitationAnalysisDataQueryBuilder(
			Collection<BCcDataId> aScoringGroupProtocolBaseConditionIdCollection,
			Collection<BCcDataId> aProtocolSolicitationAnalysisKpiIdCollection) {
		scoringGroupProtocolBaseConditionIdCollection = aScoringGroupProtocolBaseConditionIdCollection;
		protocolSolicitationAnalysisKpiIdCollection = aProtocolSolicitationAnalysisKpiIdCollection;
	}

	@Override
	protected void initBuilder(String aQueryBuilderAlias) {
		super.initBuilder(aQueryBuilderAlias);
		String entityAlias = resolveEntityAlias("psadqb", aQueryBuilderAlias);
		metadata = new BCcgProtocolSolicitationAnalysisDataEOMetadata(entityAlias);
		protocolSolicitationAnalysisCarModelMetadata = BCcgProtocolSolicitationAnalysisCarModelEOMetadata.protocolSolicitationAnalysisCarModel;
	}

	protected abstract void addConditions(
			HibernateQuery<BCiProtocolSolicitationAnalysisDataFlatCellValueOTO> aQuery,
			BCcgProtocolSolicitationAnalysisCarModelEOMetadata aProtocolSolicitationAnalysisCarModelMetadata);

	@Override
	protected HibernateQuery<BCiProtocolSolicitationAnalysisDataFlatCellValueOTO> createQuery(BCcDataId aTransactionId) {
		HibernateQuery<BCiProtocolSolicitationAnalysisDataFlatCellValueOTO> query = createDetachedQueryFrom(metadata);

		query.join(metadata.protocolSolicitationAnalysisCarModel, protocolSolicitationAnalysisCarModelMetadata);

		query.where(protocolSolicitationAnalysisCarModelMetadata.protocolBaseConditionCarModel.isNotNull());

		query.where(protocolSolicitationAnalysisCarModelMetadata.scoringGroupProtocolBaseCondition.isNotNull());

		if (scoringGroupProtocolBaseConditionIdCollection != null) {
			query.where(protocolSolicitationAnalysisCarModelMetadata.scoringGroupProtocolBaseCondition.scoringGroupProtocolBaseConditionId.in(
					scoringGroupProtocolBaseConditionIdCollection,
					false));
		}

		if (protocolSolicitationAnalysisKpiIdCollection != null) {
			query.where(metadata.protocolSolicitationAnalysisKpi.protocolSolicitationAnalysisKpiId.in(
					protocolSolicitationAnalysisKpiIdCollection,
					false));
		}
		addConditions(query, protocolSolicitationAnalysisCarModelMetadata);

		return query;
	}

	@Override
	protected void addSingleItemPredicate(
			HibernateQuery<BCiProtocolSolicitationAnalysisDataFlatCellValueOTO> aQuery,
			BCcDataId aItemId) {
		aQuery.where(metadata.protocolSolicitationAnalysisDataId.eq(aItemId));
	}

	@Override
	protected Class<? extends BCiProtocolSolicitationAnalysisDataFlatCellValueOTO> getResultTypeClass() {
		return BCcgdProtocolSolicitationAnalysisDataFlatCellValueOTO.class;
	}

	@Override
	protected Map<String, Expression<?>> getFieldProjectionMap() {

		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>();

		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_SOLICITATION_ANALYSIS_PROTOCOL_SOLICITATION_ANALYSIS_DATA_FLAT_CELL_VALUE_OTO.PROTOCOL_SOLICITATION_ANALYSIS_DATA_ID,
				metadata.protocolSolicitationAnalysisDataId);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_SOLICITATION_ANALYSIS_PROTOCOL_SOLICITATION_ANALYSIS_DATA_FLAT_CELL_VALUE_OTO.SCORING_GROUP_PROTOCOL_BASE_CONDITION_ID,
				protocolSolicitationAnalysisCarModelMetadata.scoringGroupProtocolBaseCondition.scoringGroupProtocolBaseConditionId);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_SOLICITATION_ANALYSIS_PROTOCOL_SOLICITATION_ANALYSIS_DATA_FLAT_CELL_VALUE_OTO.PROTOCOL_SOLICITATION_ANALYSIS_KPI_ID,
				metadata.protocolSolicitationAnalysisKpi.protocolSolicitationAnalysisKpiId);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_SOLICITATION_ANALYSIS_PROTOCOL_SOLICITATION_ANALYSIS_DATA_FLAT_CELL_VALUE_OTO.CAR_MODEL_ID,
				protocolSolicitationAnalysisCarModelMetadata.protocolBaseConditionCarModel.carModel.carModelId);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_SOLICITATION_ANALYSIS_PROTOCOL_SOLICITATION_ANALYSIS_DATA_FLAT_CELL_VALUE_OTO.ZONE_MANAGER_SALES_AREA_ID,
				new CaseBuilder().when(protocolSolicitationAnalysisCarModelMetadata.zoneManagerSalesArea.isNotNull())
						.then(protocolSolicitationAnalysisCarModelMetadata.zoneManagerSalesArea.salesAreaId)
						.otherwise(BCsCommonDaoUtils.createNullExpression(BCcDataId.class)));
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_SOLICITATION_ANALYSIS_PROTOCOL_SOLICITATION_ANALYSIS_DATA_FLAT_CELL_VALUE_OTO.DEALER_SALES_AREA_ID,
				new CaseBuilder().when(protocolSolicitationAnalysisCarModelMetadata.dealerSalesArea.isNotNull())
						.then(protocolSolicitationAnalysisCarModelMetadata.dealerSalesArea.salesAreaId)
						.otherwise(BCsCommonDaoUtils.createNullExpression(BCcDataId.class)));
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_SOLICITATION_ANALYSIS_PROTOCOL_SOLICITATION_ANALYSIS_DATA_FLAT_CELL_VALUE_OTO.DEALER_ID,
				new CaseBuilder().when(protocolSolicitationAnalysisCarModelMetadata.dealer.isNotNull())
						.then(protocolSolicitationAnalysisCarModelMetadata.dealer.dealerId)
						.otherwise(BCsCommonDaoUtils.createNullExpression(BCcDataId.class)));
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_SOLICITATION_ANALYSIS_PROTOCOL_SOLICITATION_ANALYSIS_DATA_FLAT_CELL_VALUE_OTO.DEALER_PERSON_ID,
				new CaseBuilder().when(protocolSolicitationAnalysisCarModelMetadata.dealerPerson.isNotNull())
						.then(protocolSolicitationAnalysisCarModelMetadata.dealerPerson.dealerPersonId)
						.otherwise(BCsCommonDaoUtils.createNullExpression(BCcDataId.class)));
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_SOLICITATION_ANALYSIS_PROTOCOL_SOLICITATION_ANALYSIS_DATA_FLAT_CELL_VALUE_OTO.MANUAL_PROTOCOL_SOLICITATION_COUNT_RATIO,
				BCsCommonDaoUtils.calculatePercentageRoundingDown(metadata.manualProtocolSolicitationCount, metadata.protocolSolicitationCount, 2));
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_SOLICITATION_ANALYSIS_PROTOCOL_SOLICITATION_ANALYSIS_DATA_FLAT_CELL_VALUE_OTO.PROTOCOL_SOLICITATION_COUNT,
				metadata.protocolSolicitationCount);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_SOLICITATION_ANALYSIS_PROTOCOL_SOLICITATION_ANALYSIS_DATA_FLAT_CELL_VALUE_OTO.MANUAL_PROTOCOL_SOLICITATION_COUNT,
				metadata.manualProtocolSolicitationCount);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_SOLICITATION_ANALYSIS_PROTOCOL_SOLICITATION_ANALYSIS_DATA_FLAT_CELL_VALUE_OTO.AVERAGE_REQUESTED_DISCOUNT,
				metadata.averageRequestedDiscount);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_SOLICITATION_ANALYSIS_PROTOCOL_SOLICITATION_ANALYSIS_DATA_FLAT_CELL_VALUE_OTO.AVERAGE_APPROVED_DISCOUNT,
				metadata.averageApprovedDiscount);

		return fieldProjectionMap;
	}

	@Override
	protected ComparableExpression<BCcDataId> getIdentProjection() {
		return metadata.protocolSolicitationAnalysisDataId;
	}

	@Override
	protected void addDefaultOrder(HibernateQuery<BCiProtocolSolicitationAnalysisDataFlatCellValueOTO> aQuery) {
		aQuery.orderBy(metadata.protocolSolicitationAnalysisDataId.asc());
	}
}
