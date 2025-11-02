package com.bcpraha.prj.psafs.dal.dao.protocol;

import java.util.HashMap;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.querydsl.query.BCcQueryBuilder;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.common.to.protocol.solicitation.BCcgdProtocolSolicitationCarModelFlatItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.solicitation.BCiProtocolSolicitationCarModelFlatItemOTO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolBaseConditionCarModelEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolSolicitationCarModelForGridEOMetadata;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcProtocolSolicitationCarModelForGridQueryBuilder}
 * </p>
 * <p>
 * Description: Protocol solicitation car model for grid query builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 08.03.2023 14:27
 */
public class BCcProtocolSolicitationCarModelForGridQueryBuilder extends BCcQueryBuilder<BCiProtocolSolicitationCarModelFlatItemOTO> {

	private BCcgProtocolSolicitationCarModelForGridEOMetadata metadata;
	private BCcgProtocolBaseConditionCarModelEOMetadata protocolBaseConditionCarModelMetadata;
	private final BCcDataId protocolSolicitationId;

	/**
	 * @param aProtocolSolicitationId protocol solicitation id
	 */
	public BCcProtocolSolicitationCarModelForGridQueryBuilder(BCcDataId aProtocolSolicitationId) {
		protocolSolicitationId = aProtocolSolicitationId;
	}

	@Override
	protected void initBuilder(String aQueryBuilderAlias) {
		super.initBuilder(aQueryBuilderAlias);
		String entityAlias = resolveEntityAlias("pscmfg", aQueryBuilderAlias);
		metadata = new BCcgProtocolSolicitationCarModelForGridEOMetadata(entityAlias);
		protocolBaseConditionCarModelMetadata = BCcgProtocolBaseConditionCarModelEOMetadata.protocolBaseConditionCarModel;
	}

	@Override
	protected HibernateQuery<BCiProtocolSolicitationCarModelFlatItemOTO> createQuery(BCcDataId aTransactionId) {
		HibernateQuery<BCiProtocolSolicitationCarModelFlatItemOTO> query = BCsQueryDslFactory.createDetachedQueryFrom(metadata);

		if (protocolSolicitationId != null) {
			query.where(metadata.protocolSolicitationId.eq(protocolSolicitationId));
		}
		query.leftJoin(protocolBaseConditionCarModelMetadata).on(metadata.protocolBaseConditionCarModelId.eq(
				protocolBaseConditionCarModelMetadata.protocolBaseConditionCarModelId));

		return query;
	}

	@Override
	protected void addSingleItemPredicate(HibernateQuery<BCiProtocolSolicitationCarModelFlatItemOTO> aQuery, BCcDataId aItemId) {
		aQuery.where(metadata.carModelId.eq(aItemId));
	}

	@Override
	protected Class<? extends BCiProtocolSolicitationCarModelFlatItemOTO> getResultTypeClass() {
		return BCcgdProtocolSolicitationCarModelFlatItemOTO.class;
	}

	@Override
	protected Map<String, Expression<?>> getFieldProjectionMap() {

		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>();

		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_SOLICITATION_PROTOCOL_SOLICITATION_CAR_MODEL_FLAT_ITEM_OTO.CAR_MODEL_ID,
				metadata.carModelId);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_SOLICITATION_PROTOCOL_SOLICITATION_CAR_MODEL_FLAT_ITEM_OTO.PROTOCOL_BASE_CONDITION_CAR_MODEL_ID,
				metadata.protocolBaseConditionCarModelId);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_SOLICITATION_PROTOCOL_SOLICITATION_CAR_MODEL_FLAT_ITEM_OTO.CAR_MODEL_CODE,
				metadata.carModelCode);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_SOLICITATION_PROTOCOL_SOLICITATION_CAR_MODEL_FLAT_ITEM_OTO.CAR_MODEL_NAME,
				metadata.carModelName);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_SOLICITATION_PROTOCOL_SOLICITATION_CAR_MODEL_FLAT_ITEM_OTO.CURRENT_CAR_COUNT,
				metadata.currentCarCount);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_SOLICITATION_PROTOCOL_SOLICITATION_CAR_MODEL_FLAT_ITEM_OTO.CURRENT_DISCOUNT,
				metadata.currentDiscount);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_SOLICITATION_PROTOCOL_SOLICITATION_CAR_MODEL_FLAT_ITEM_OTO.REQUESTED_CAR_COUNT,
				metadata.requestedCarCount);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_SOLICITATION_PROTOCOL_SOLICITATION_CAR_MODEL_FLAT_ITEM_OTO.REQUESTED_DISCOUNT,
				metadata.requestedDiscount);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_SOLICITATION_PROTOCOL_SOLICITATION_CAR_MODEL_FLAT_ITEM_OTO.CAR_MODEL_COMMENT,
				metadata.carModelComment);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_SOLICITATION_PROTOCOL_SOLICITATION_CAR_MODEL_FLAT_ITEM_OTO.DEFAULT_DISCOUNT,
				protocolBaseConditionCarModelMetadata.defaultDiscount);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_SOLICITATION_PROTOCOL_SOLICITATION_CAR_MODEL_FLAT_ITEM_OTO.CHANGE_DATE,
				metadata.changeDate);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_SOLICITATION_PROTOCOL_SOLICITATION_CAR_MODEL_FLAT_ITEM_OTO.SORT_ORDER,
				metadata.carModelSortOrder);

		return fieldProjectionMap;
	}

	@Override
	protected ComparableExpression<BCcDataId> getIdentProjection() {
		return metadata.carModelId;
	}

	@Override
	protected void addDefaultOrder(HibernateQuery<BCiProtocolSolicitationCarModelFlatItemOTO> aQuery) {
		aQuery.orderBy(metadata.carModelId.asc());
	}
}
