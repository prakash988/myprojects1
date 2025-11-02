package com.bcpraha.prj.psafs.dal.dao.protocol;

import static com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory.createDetachedQueryFrom;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.querydsl.query.BCcQueryBuilder;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.common.to.protocol.solicitation.analysis.BCcgdProtocolSolicitationAnalysisCurrentDiscountFlatCellValueOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.solicitation.analysis.BCiProtocolSolicitationAnalysisCurrentDiscountFlatCellValueOTO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolBaseConditionCarModelEOMetadata;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcProtocolSolicitationAnalysisCurrentDiscountQueryBuilder}
 * </p>
 * <p>
 * Description: Protocol solicitation analysis current discount query builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 15.11.2023 13:42
 */
public class BCcProtocolSolicitationAnalysisCurrentDiscountQueryBuilder
		extends BCcQueryBuilder<BCiProtocolSolicitationAnalysisCurrentDiscountFlatCellValueOTO> {

	private final Collection<BCcDataId> carModelIdCollection;
	private final Collection<BCcDataId> protocolBaseConditionIdCollection;

	private BCcgProtocolBaseConditionCarModelEOMetadata metadata;

	/**
	 * @param aCarModelIdCollection collection of car model identifiers
	 * @param aProtocolBaseConditionIdCollection collection of protocol base condition identifiers
	 */
	public BCcProtocolSolicitationAnalysisCurrentDiscountQueryBuilder(
			Collection<BCcDataId> aCarModelIdCollection,
			Collection<BCcDataId> aProtocolBaseConditionIdCollection) {
		carModelIdCollection = aCarModelIdCollection;
		protocolBaseConditionIdCollection = aProtocolBaseConditionIdCollection;
	}

	@Override
	protected void initBuilder(String aQueryBuilderAlias) {
		super.initBuilder(aQueryBuilderAlias);
		String entityAlias = resolveEntityAlias("pbccmqb", aQueryBuilderAlias);
		metadata = new BCcgProtocolBaseConditionCarModelEOMetadata(entityAlias);
	}

	@Override
	protected HibernateQuery<BCiProtocolSolicitationAnalysisCurrentDiscountFlatCellValueOTO> createQuery(BCcDataId aTransactionId) {
		HibernateQuery<BCiProtocolSolicitationAnalysisCurrentDiscountFlatCellValueOTO> query = createDetachedQueryFrom(metadata);

		if (carModelIdCollection != null) {
			query.where(metadata.carModel.carModelId.in(carModelIdCollection, false));
		}

		if (protocolBaseConditionIdCollection != null) {
			query.where(metadata.protocolBaseCondition.protocolBaseConditionId.in(protocolBaseConditionIdCollection, false));
		}

		return query;
	}

	@Override
	protected void addSingleItemPredicate(
			HibernateQuery<BCiProtocolSolicitationAnalysisCurrentDiscountFlatCellValueOTO> aQuery,
			BCcDataId aItemId) {
		aQuery.where(metadata.protocolBaseConditionCarModelId.eq(aItemId));
	}

	@Override
	protected Class<? extends BCiProtocolSolicitationAnalysisCurrentDiscountFlatCellValueOTO> getResultTypeClass() {
		return BCcgdProtocolSolicitationAnalysisCurrentDiscountFlatCellValueOTO.class;
	}

	@Override
	protected Map<String, Expression<?>> getFieldProjectionMap() {

		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>();

		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_SOLICITATION_ANALYSIS_PROTOCOL_SOLICITATION_ANALYSIS_CURRENT_DISCOUNT_FLAT_CELL_VALUE_OTO.PROTOCOL_BASE_CONDITION_CAR_MODEL_ID,
				metadata.protocolBaseConditionCarModelId);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_SOLICITATION_ANALYSIS_PROTOCOL_SOLICITATION_ANALYSIS_CURRENT_DISCOUNT_FLAT_CELL_VALUE_OTO.PROTOCOL_BASE_CONDITION_ID,
				metadata.protocolBaseCondition.protocolBaseConditionId);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_SOLICITATION_ANALYSIS_PROTOCOL_SOLICITATION_ANALYSIS_CURRENT_DISCOUNT_FLAT_CELL_VALUE_OTO.CAR_MODEL_ID,
				metadata.carModel.carModelId);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_SOLICITATION_ANALYSIS_PROTOCOL_SOLICITATION_ANALYSIS_CURRENT_DISCOUNT_FLAT_CELL_VALUE_OTO.DEFAULT_DISCOUNT,
				metadata.defaultDiscount);

		return fieldProjectionMap;
	}

	@Override
	protected ComparableExpression<BCcDataId> getIdentProjection() {
		return metadata.protocolBaseConditionCarModelId;
	}

	@Override
	protected void addDefaultOrder(HibernateQuery<BCiProtocolSolicitationAnalysisCurrentDiscountFlatCellValueOTO> aQuery) {
		aQuery.orderBy(metadata.protocolBaseConditionCarModelId.asc());
	}
}
