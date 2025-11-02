package com.bcpraha.prj.psafs.dal.dao.protocol;

import java.util.HashMap;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.querydsl.query.BCcQueryBuilder;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.common.to.protocol.request.BCcgdProtocolRequestCarModelFlatItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.request.BCiProtocolRequestCarModelFlatItemOTO;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolRequestCarModelEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolRequestCarModelForGridEOMetadata;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcProtocolRequestCarModelForGridQueryBuilder}
 * </p>
 * <p>
 * Description: protocol request car model for grid query builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 11/23/2020 12:44 AM
 */
public class BCcProtocolRequestCarModelForGridQueryBuilder extends BCcQueryBuilder<BCiProtocolRequestCarModelFlatItemOTO> {

	private final BCcDataId protocolRequestId;

	private BCcgProtocolRequestCarModelForGridEOMetadata protocolRequestCarModelForGridMetadata;
	private BCcgProtocolRequestCarModelEOMetadata protocolRequestCarModelMetadata;

	/**
	 * @param aProtocolRequestId Identifier of the protocol request
	 */
	public BCcProtocolRequestCarModelForGridQueryBuilder(
			BCcDataId aProtocolRequestId) {
		protocolRequestId = aProtocolRequestId;
	}

	@Override
	protected void initBuilder(String aQueryBuilderAlias) {
		super.initBuilder(aQueryBuilderAlias);
		String entityAlias = resolveEntityAlias("prcmfgqb", aQueryBuilderAlias);
		protocolRequestCarModelForGridMetadata = new BCcgProtocolRequestCarModelForGridEOMetadata(entityAlias);
		protocolRequestCarModelMetadata = null;
	}

	@Override
	protected HibernateQuery<BCiProtocolRequestCarModelFlatItemOTO> createQuery(BCcDataId aTransactionId) {
		HibernateQuery<BCiProtocolRequestCarModelFlatItemOTO> query = BCsQueryDslFactory.createDetachedQueryFrom(
				protocolRequestCarModelForGridMetadata);

		if (protocolRequestId != null) {
			query.where(protocolRequestCarModelForGridMetadata.protocolRequestId.eq(protocolRequestId));
		}

		protocolRequestCarModelMetadata = BCcgProtocolRequestCarModelEOMetadata.protocolRequestCarModel;

		query.leftJoin(protocolRequestCarModelMetadata).on(protocolRequestCarModelMetadata.protocolRequestCarModelId.eq(
				protocolRequestCarModelForGridMetadata.protocolRequestCarModelId));

		return query;
	}

	@Override
	protected void addSingleItemPredicate(HibernateQuery<BCiProtocolRequestCarModelFlatItemOTO> aQuery, BCcDataId aItemId) {
		aQuery.where(protocolRequestCarModelForGridMetadata.protocolRequestCarModelId.eq(aItemId));
	}

	@Override
	protected Class<? extends BCiProtocolRequestCarModelFlatItemOTO> getResultTypeClass() {
		return BCcgdProtocolRequestCarModelFlatItemOTO.class;
	}

	@Override
	protected Map<String, Expression<?>> getFieldProjectionMap() {

		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>(16);

		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_CAR_MODEL_FLAT_ITEM_OTO.PROTOCOL_REQUEST_CAR_MODEL_ID,
				protocolRequestCarModelForGridMetadata.protocolRequestCarModelId);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_CAR_MODEL_FLAT_ITEM_OTO.PROTOCOL_REQUEST_ID,
				protocolRequestCarModelForGridMetadata.protocolRequestId);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_CAR_MODEL_FLAT_ITEM_OTO.PROTOCOL_REQUEST_CAR_MODEL_CODE,
				protocolRequestCarModelForGridMetadata.protocolRequestCarModelCode);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_CAR_MODEL_FLAT_ITEM_OTO.CAR_MODEL_CODE,
				protocolRequestCarModelForGridMetadata.carModelCode);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_CAR_MODEL_FLAT_ITEM_OTO.CAR_MODEL_NAME,
				protocolRequestCarModelForGridMetadata.carModelName);

		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_CAR_MODEL_FLAT_ITEM_OTO.CURRENT_CAR_COUNT,
				protocolRequestCarModelForGridMetadata.currentCarCount);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_CAR_MODEL_FLAT_ITEM_OTO.CURRENT_DISCOUNT_TYPE,
				protocolRequestCarModelForGridMetadata.currentDiscountType);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_CAR_MODEL_FLAT_ITEM_OTO.CURRENT_DISCOUNT,
				protocolRequestCarModelForGridMetadata.currentDiscount);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_CAR_MODEL_FLAT_ITEM_OTO.ORIGINAL_VALID_SINCE,
				protocolRequestCarModelForGridMetadata.originalValidSince);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_CAR_MODEL_FLAT_ITEM_OTO.ORIGINAL_VALID_UNTIL,
				protocolRequestCarModelForGridMetadata.originalValidUntil);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_CAR_MODEL_FLAT_ITEM_OTO.VALID_SINCE,
				protocolRequestCarModelForGridMetadata.validSince);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_CAR_MODEL_FLAT_ITEM_OTO.VALID_UNTIL,
				protocolRequestCarModelForGridMetadata.validUntil);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_CAR_MODEL_FLAT_ITEM_OTO.TRANSFORM_TYPE,
				protocolRequestCarModelForGridMetadata.transformType);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_CAR_MODEL_FLAT_ITEM_OTO.ORIGINAL_REQUESTED_CAR_COUNT,
				protocolRequestCarModelForGridMetadata.originalRequestedCarCount);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_CAR_MODEL_FLAT_ITEM_OTO.ORIGINAL_REQUESTED_DISCOUNT,
				protocolRequestCarModelForGridMetadata.originalRequestedDiscount);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_CAR_MODEL_FLAT_ITEM_OTO.REQUESTED_CAR_COUNT,
				protocolRequestCarModelForGridMetadata.requestedCarCount);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_CAR_MODEL_FLAT_ITEM_OTO.REQUESTED_DISCOUNT_TYPE,
				protocolRequestCarModelForGridMetadata.requestedDiscountType);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_CAR_MODEL_FLAT_ITEM_OTO.REQUESTED_DISCOUNT,
				protocolRequestCarModelForGridMetadata.requestedDiscount);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_CAR_MODEL_FLAT_ITEM_OTO.REQUESTED_DISCOUNT_AMOUNT,
				protocolRequestCarModelForGridMetadata.requestedDiscountAmount);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_CAR_MODEL_FLAT_ITEM_OTO.DEFAULT_DISCOUNT,
				protocolRequestCarModelForGridMetadata.defaultDiscount);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_CAR_MODEL_FLAT_ITEM_OTO.REQUESTED_DEALER_REST_MARGIN,
				protocolRequestCarModelForGridMetadata.requestedDealerRestMargin);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_CAR_MODEL_FLAT_ITEM_OTO.REQUESTED_DEALER_REST_MARGIN_AMOUNT,
				protocolRequestCarModelForGridMetadata.requestedDealerRestMarginAmount);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_CAR_MODEL_FLAT_ITEM_OTO.COMMENT,
				protocolRequestCarModelForGridMetadata.comment);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_CAR_MODEL_FLAT_ITEM_OTO.IS_FLEET_SALES_INCONSISTENCY,
				protocolRequestCarModelForGridMetadata.isFleetSalesInconsistency);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_CAR_MODEL_FLAT_ITEM_OTO.IS_PROFLEETS_INCONSISTENCY,
				protocolRequestCarModelForGridMetadata.isProfleetsInconsistency);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_CAR_MODEL_FLAT_ITEM_OTO.PROFITABILITY_STUDY_CAR_MODEL_EXISTS,
				BCsCommonDaoUtils.createNullExpression(Boolean.class));
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_CAR_MODEL_FLAT_ITEM_OTO.ESTIMATED_RBCV_PERCENTAGE,
				protocolRequestCarModelForGridMetadata.estimatedRbcvPerCarPercentage);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_CAR_MODEL_FLAT_ITEM_OTO.ESTIMATED_RBCV_PER_CAR,
				protocolRequestCarModelForGridMetadata.estimatedRbcvPerCarAmount);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_CAR_MODEL_FLAT_ITEM_OTO.PROFITABILITY_STUDY_CURRENCY_SYMBOL,
				protocolRequestCarModelForGridMetadata.profitabilityStudyCurrencySymbol);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_CAR_MODEL_FLAT_ITEM_OTO.CAR_MODEL_VERSION_COUNT,
				protocolRequestCarModelForGridMetadata.carModelVersionCount);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_CAR_MODEL_FLAT_ITEM_OTO.PROTOCOL_REQUEST_CAR_MODEL_VERSION_COUNT,
				protocolRequestCarModelForGridMetadata.protocolRequestCarModelVersionCount);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_CAR_MODEL_FLAT_ITEM_OTO.CAR_MODEL_OPTION_COUNT,
				protocolRequestCarModelForGridMetadata.carModelOptionCount);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_CAR_MODEL_FLAT_ITEM_OTO.PROTOCOL_REQUEST_CAR_MODEL_OPTION_COUNT,
				protocolRequestCarModelForGridMetadata.protocolRequestCarModelOptionCount);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_CAR_MODEL_FLAT_ITEM_OTO.STATE,
				protocolRequestCarModelForGridMetadata.state);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_CAR_MODEL_FLAT_ITEM_OTO.CHANGE_DATE,
				protocolRequestCarModelMetadata.changeDate);

		return fieldProjectionMap;
	}

	@Override
	protected ComparableExpression<BCcDataId> getIdentProjection() {
		return protocolRequestCarModelForGridMetadata.protocolRequestCarModelId;
	}

	@Override
	protected void addDefaultOrder(HibernateQuery<BCiProtocolRequestCarModelFlatItemOTO> aQuery) {
		aQuery.orderBy(protocolRequestCarModelForGridMetadata.protocolRequestCarModelId.asc());
	}

}
