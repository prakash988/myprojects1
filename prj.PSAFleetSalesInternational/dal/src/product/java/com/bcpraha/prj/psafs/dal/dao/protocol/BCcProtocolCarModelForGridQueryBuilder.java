package com.bcpraha.prj.psafs.dal.dao.protocol;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.enums.BCnSortType;
import com.bcpraha.common.common.grid.BCcgdGridConfigSortITO;
import com.bcpraha.common.common.grid.BCiGridConfigSortITO;
import com.bcpraha.common.hibernate.querydsl.query.BCcQueryBuilder;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.common.util.filter.BCcSingleRightValue;
import com.bcpraha.common.util.filter.BCnComparisonOperator;
import com.bcpraha.common.util.filter.builder.BCiFilterFieldBuilder;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.common.to.protocol.discount.BCcgdProtocolCarModelFlatItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.discount.BCiProtocolCarModelFlatItemOTO;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.psafs.dal.eo.car.BCcgCarModelEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.car.BCcgCarModelOptionEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.car.BCcgCarModelTransactionEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.car.BCcgCarModelVersionEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolBaseConditionCarModelEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolCarModelForGridEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolCarModelOptionEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolCarModelOptionTransactionEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolCarModelTransactionEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolCarModelVersionEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolCarModelVersionTransactionEOMetadata;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.JoinType;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.BooleanExpression;
import com.querydsl.core.types.dsl.CaseBuilder;
import com.querydsl.core.types.dsl.Coalesce;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.core.types.dsl.Expressions;
import com.querydsl.core.types.dsl.NumberExpression;
import com.querydsl.core.types.dsl.SimpleExpression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcProtocolCarModelForGridQueryBuilder}
 * </p>
 * <p>
 * Description: protocol car model for grid query builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 24.10.2020 19:29:00
 */
public class BCcProtocolCarModelForGridQueryBuilder extends BCcQueryBuilder<BCiProtocolCarModelFlatItemOTO> {

	enum BCnProtocolCarModelQueryBuilderMode {
		NO_TRANSACTION,
		NEW_PROTOCOL_CAR_MODELS,
		EXISTING_PROTOCOL_CAR_MODELS
	}

	private final BCcDataId protocolId;
	private final BCcDataId protocolCarModelId;
	private final BCcDataId protocolCarModelTransactionId;
	private final Date referenceDate;
	private final BCnProtocolCarModelQueryBuilderMode mode;

	private BCcgProtocolCarModelForGridEOMetadata protocolCarModelMetadata;
	private BCcgProtocolCarModelTransactionEOMetadata protocolCarModelTransactionMetadata;
	private BCcgProtocolBaseConditionCarModelEOMetadata protocolBaseConditionCarModelMetadata;
	private BCcgCarModelEOMetadata carModelMetadata;
	private BCcgCarModelTransactionEOMetadata carModelTransactionMetadata;

	/**
	 * @param aProtocolId Identifier of the protocol
	 * @param aProtocolCarModelId protocol car model id
	 * @param aProtocolCarModelTransactionId protocol car model transaction id
	 * @param aReferenceDate the reference date
	 * @param aMode mode
	 */
	public BCcProtocolCarModelForGridQueryBuilder(
			BCcDataId aProtocolId,
			BCcDataId aProtocolCarModelId,
			BCcDataId aProtocolCarModelTransactionId,
			Date aReferenceDate,
			BCnProtocolCarModelQueryBuilderMode aMode) {
		protocolId = aProtocolId;
		protocolCarModelId = aProtocolCarModelId;
		protocolCarModelTransactionId = aProtocolCarModelTransactionId;
		referenceDate = aReferenceDate;
		mode = aMode;
	}

	@Override
	protected void initBuilder(String aQueryBuilderAlias) {
		super.initBuilder(aQueryBuilderAlias);
		String entityAlias = resolveEntityAlias("pcmfgqb", aQueryBuilderAlias);
		protocolCarModelMetadata = new BCcgProtocolCarModelForGridEOMetadata(entityAlias);

		protocolCarModelTransactionMetadata = null;
		protocolBaseConditionCarModelMetadata = null;
		carModelMetadata = null;
		carModelTransactionMetadata = null;
	}

	@Override
	protected HibernateQuery<BCiProtocolCarModelFlatItemOTO> createQuery(BCcDataId aTransactionId) {
		HibernateQuery<BCiProtocolCarModelFlatItemOTO> query = BCsQueryDslFactory.createDetachedQueryFrom(protocolCarModelMetadata);

		if (protocolCarModelId != null) {
			query.where(protocolCarModelMetadata.protocolCarModelId.eq(protocolCarModelId));
		}

		if (aTransactionId == null) {
			if (!BCnProtocolCarModelQueryBuilderMode.NO_TRANSACTION.equals(mode)) {
				throw new IllegalArgumentException("Invalid builder mode!");
			}
			if (protocolCarModelTransactionId != null) {
				throw new IllegalArgumentException("The protocol car model transaction identifier is defined but the transaction not!");
			}

			if (protocolId != null) {
				query.where(protocolCarModelMetadata.protocolId.eq(protocolId));
			}

			if (referenceDate != null) {
				query.where(protocolCarModelMetadata.validSince.loe(referenceDate));
				query.where(protocolCarModelMetadata.validUntil.goe(referenceDate));
			}
		}
		else {
			if (protocolId == null && protocolCarModelId == null && protocolCarModelTransactionId == null) {
				throw new IllegalArgumentException(
						"The protocol has to be specified! Either by protocolId or by protocolCarModelId or protocolCarModelTransactionId, which both have a reference to a protocol");
			}
			if (!BCnProtocolCarModelQueryBuilderMode.EXISTING_PROTOCOL_CAR_MODELS.equals(mode)
					&& !BCnProtocolCarModelQueryBuilderMode.NEW_PROTOCOL_CAR_MODELS.equals(mode)) {
				throw new IllegalArgumentException("Invalid builder mode!");
			}

			protocolCarModelTransactionMetadata = BCcgProtocolCarModelTransactionEOMetadata.protocolCarModelTransaction;

			if (BCnProtocolCarModelQueryBuilderMode.EXISTING_PROTOCOL_CAR_MODELS.equals(mode)) {
				/* Instead of query.fullJoin(protocolCarModelTransactionMetadata).on(...) */
				query.getMetadata().addJoin(JoinType.FULLJOIN, protocolCarModelTransactionMetadata);
				query.getMetadata().addJoinCondition(
						protocolCarModelTransactionMetadata.protocolCarModel.protocolCarModelId.eq(protocolCarModelMetadata.protocolCarModelId)
								.and(protocolCarModelTransactionMetadata.transaction.transactionId.eq(aTransactionId)));
			}
			else {
				query.rightJoin(protocolCarModelTransactionMetadata).on(protocolCarModelTransactionMetadata.transaction.transactionId.eq(
						aTransactionId).and(protocolCarModelMetadata.isNull()));
			}

			protocolBaseConditionCarModelMetadata = BCcgProtocolBaseConditionCarModelEOMetadata.protocolBaseConditionCarModel;
			query.leftJoin(protocolCarModelTransactionMetadata.protocolBaseConditionCarModel, protocolBaseConditionCarModelMetadata);

			carModelMetadata = BCcgCarModelEOMetadata.carModel;
			query.leftJoin(protocolBaseConditionCarModelMetadata.carModel, carModelMetadata);

			carModelTransactionMetadata = BCcgCarModelTransactionEOMetadata.carModelTransaction;
			query.leftJoin(protocolCarModelTransactionMetadata.carModelTransaction, carModelTransactionMetadata);

			/* Conditions */

			if (protocolCarModelTransactionId != null) {
				query.where(protocolCarModelTransactionMetadata.protocolCarModelTransactionId.eq(protocolCarModelTransactionId));
			}

			if (protocolId != null) {
				if (BCnProtocolCarModelQueryBuilderMode.EXISTING_PROTOCOL_CAR_MODELS.equals(mode)) {
					query.where(protocolCarModelMetadata.protocolId.eq(protocolId));
				}
				else {
					query.where(protocolCarModelTransactionMetadata.protocolCarModel.isNull().and(protocolCarModelTransactionMetadata.protocol.protocolId.eq(
							protocolId)));
				}
			}

			if (referenceDate != null) {

				ComparableExpression<Date> validSinceExpression = new Coalesce<Date>(
						protocolCarModelMetadata.validSince,
						protocolCarModelTransactionMetadata.validSince).getValue();
				ComparableExpression<Date> validUntilExpression = new Coalesce<Date>(
						protocolCarModelMetadata.validUntil,
						protocolCarModelTransactionMetadata.validUntil).getValue();

				query.where(validSinceExpression.loe(referenceDate));
				query.where(validUntilExpression.goe(referenceDate));
			}

			BooleanBuilder protocolCarModelTransactionBooleanBuilder = new BooleanBuilder();

			protocolCarModelTransactionBooleanBuilder.or(protocolCarModelTransactionMetadata.isNull());
			protocolCarModelTransactionBooleanBuilder.orAllOf(
					protocolCarModelTransactionMetadata.transaction.transactionId.eq(aTransactionId),
					protocolCarModelTransactionMetadata.isDeleted.eq(false));

			query.where(protocolCarModelTransactionBooleanBuilder);
		}

		return query;
	}

	@Override
	protected void addSingleItemPredicate(HibernateQuery<BCiProtocolCarModelFlatItemOTO> aQuery, BCcDataId aItemId) {
		throw new IllegalStateException(
				"Given the full join on two tables, single item predicate is handled in the constructor and createQuery method");
	}

	@Override
	protected Class<? extends BCiProtocolCarModelFlatItemOTO> getResultTypeClass() {
		return BCcgdProtocolCarModelFlatItemOTO.class;
	}

	@Override
	protected Map<String, Expression<?>> getFieldProjectionMap() {

		if (protocolCarModelTransactionMetadata == null) {
			return getDefaultFieldProjectionMap();
		}
		else {
			return getTransactionFieldProjectionMap();
		}
	}

	private Map<String, Expression<?>> getDefaultFieldProjectionMap() {
		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>();

		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_FLAT_ITEM_OTO.PROTOCOL_CAR_MODEL_ID,
				protocolCarModelMetadata.protocolCarModelId);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_FLAT_ITEM_OTO.PROTOCOL_ID,
				protocolCarModelMetadata.protocolId);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_FLAT_ITEM_OTO.PROTOCOL_BASE_CONDITION_CAR_MODEL_ID,
				protocolCarModelMetadata.protocolBaseConditionCarModelId);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_FLAT_ITEM_OTO.PROTOCOL_CAR_MODEL_TRANSACTION_ID,
				BCsCommonDaoUtils.createNullExpression(BCcDataId.class));
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_FLAT_ITEM_OTO.PROTOCOL_CAR_MODEL_CODE,
				protocolCarModelMetadata.protocolCarModelCode);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_FLAT_ITEM_OTO.VALID_SINCE,
				protocolCarModelMetadata.validSince);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_FLAT_ITEM_OTO.VALID_UNTIL,
				protocolCarModelMetadata.validUntil);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_FLAT_ITEM_OTO.STATE,
				protocolCarModelMetadata.state);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_FLAT_ITEM_OTO.CAR_MODEL_CODE,
				protocolCarModelMetadata.carModelCode);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_FLAT_ITEM_OTO.CAR_MODEL_NAME,
				protocolCarModelMetadata.carModelName);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_FLAT_ITEM_OTO.CAR_MODEL_VERSION_CODE,
				protocolCarModelMetadata.carModelVersionCode);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_FLAT_ITEM_OTO.CAR_COUNT,
				protocolCarModelMetadata.carCount);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_FLAT_ITEM_OTO.ORIGINAL_CAR_COUNT,
				protocolCarModelMetadata.carCount);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_FLAT_ITEM_OTO.MODIFIED_CAR_COUNT,
				protocolCarModelMetadata.carCount);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_FLAT_ITEM_OTO.CAR_COUNT_CHANGE_DATE,
				protocolCarModelMetadata.protocolCarModelChangeDate);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_FLAT_ITEM_OTO.DISCOUNT,
				protocolCarModelMetadata.discount);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_FLAT_ITEM_OTO.DISCOUNT_TYPE,
				protocolCarModelMetadata.discountType);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_FLAT_ITEM_OTO.ORIGINAL_DISCOUNT_TYPE,
				protocolCarModelMetadata.discountType);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_FLAT_ITEM_OTO.MODIFIED_DISCOUNT_TYPE,
				protocolCarModelMetadata.discountType);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_FLAT_ITEM_OTO.DISCOUNT_TYPE_CHANGE_DATE,
				protocolCarModelMetadata.protocolCarModelChangeDate);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_FLAT_ITEM_OTO.DISCOUNT_AMOUNT,
				protocolCarModelMetadata.discountAmount);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_FLAT_ITEM_OTO.ORIGINAL_DISCOUNT,
				protocolCarModelMetadata.discount);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_FLAT_ITEM_OTO.MODIFIED_DISCOUNT,
				protocolCarModelMetadata.discount);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_FLAT_ITEM_OTO.DISCOUNT_CHANGE_DATE,
				protocolCarModelMetadata.protocolCarModelChangeDate);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_FLAT_ITEM_OTO.DEALER_REST_MARGIN,
				protocolCarModelMetadata.dealerRestMargin);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_FLAT_ITEM_OTO.ORIGINAL_DEALER_REST_MARGIN,
				protocolCarModelMetadata.dealerRestMargin);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_FLAT_ITEM_OTO.MODIFIED_DEALER_REST_MARGIN,
				protocolCarModelMetadata.dealerRestMargin);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_FLAT_ITEM_OTO.DEALER_REST_MARGIN_CHANGE_DATE,
				protocolCarModelMetadata.protocolCarModelChangeDate);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_FLAT_ITEM_OTO.DEALER_REST_MARGIN_AMOUNT,
				protocolCarModelMetadata.dealerRestMarginAmount);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_FLAT_ITEM_OTO.ORIGINAL_DEALER_REST_MARGIN_AMOUNT,
				protocolCarModelMetadata.dealerRestMarginAmount);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_FLAT_ITEM_OTO.MODIFIED_DEALER_REST_MARGIN_AMOUNT,
				protocolCarModelMetadata.dealerRestMarginAmount);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_FLAT_ITEM_OTO.DEALER_REST_MARGIN_AMOUNT_CHANGE_DATE,
				protocolCarModelMetadata.protocolCarModelChangeDate);

		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_FLAT_ITEM_OTO.PROFITABILITY_STUDY_CAR_MODEL_EXISTS,
				BCsCommonDaoUtils.createNullExpression(Boolean.class));
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_FLAT_ITEM_OTO.ESTIMATED_RBCV_PERCENTAGE,
				protocolCarModelMetadata.estimatedRbcvPerCarPercentage);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_FLAT_ITEM_OTO.ESTIMATED_RBCV_PER_CAR,
				protocolCarModelMetadata.estimatedRbcvPerCarAmount);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_FLAT_ITEM_OTO.PROFITABILITY_STUDY_CURRENCY_SYMBOL,
				protocolCarModelMetadata.profitabilityStudyCurrencySymbol);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_FLAT_ITEM_OTO.CAR_MODEL_VERSION_COUNT,
				protocolCarModelMetadata.carModelVersionCount);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_FLAT_ITEM_OTO.PROTOCOL_CAR_MODEL_VERSION_COUNT,
				protocolCarModelMetadata.protocolCarModelVersionCount);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_FLAT_ITEM_OTO.CAR_MODEL_OPTION_COUNT,
				protocolCarModelMetadata.carModelOptionCount);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_FLAT_ITEM_OTO.PROTOCOL_CAR_MODEL_OPTION_COUNT,
				protocolCarModelMetadata.protocolCarModelOptionCount);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_FLAT_ITEM_OTO.CAR_MODEL_COMMENT,
				protocolCarModelMetadata.carModelComment);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_FLAT_ITEM_OTO.ORIGINAL_CAR_MODEL_COMMENT,
				protocolCarModelMetadata.carModelComment);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_FLAT_ITEM_OTO.MODIFIED_CAR_MODEL_COMMENT,
				protocolCarModelMetadata.carModelComment);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_FLAT_ITEM_OTO.CAR_MODEL_COMMENT_CHANGE_DATE,
				protocolCarModelMetadata.protocolCarModelChangeDate);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_FLAT_ITEM_OTO.PREMIUM_COMMENT,
				protocolCarModelMetadata.premiumComment);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_FLAT_ITEM_OTO.ORIGINAL_PREMIUM_COMMENT,
				protocolCarModelMetadata.premiumComment);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_FLAT_ITEM_OTO.MODIFIED_PREMIUM_COMMENT,
				protocolCarModelMetadata.premiumComment);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_FLAT_ITEM_OTO.PREMIUM_COMMENT_CHANGE_DATE,
				protocolCarModelMetadata.protocolCarModelChangeDate);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_FLAT_ITEM_OTO.IS_FLEET_SALES_INCONSISTENCY,
				protocolCarModelMetadata.isFleetSalesInconsistency);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_FLAT_ITEM_OTO.IS_PROFLEETS_INCONSISTENCY,
				protocolCarModelMetadata.isProfleetsInconsistency);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_FLAT_ITEM_OTO.REQUEST_COUNT,
				protocolCarModelMetadata.requestCount);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_FLAT_ITEM_OTO.CHANGE_DATE,
				protocolCarModelMetadata.protocolCarModelChangeDate);

		return fieldProjectionMap;
	}

	private Map<String, Expression<?>> getTransactionFieldProjectionMap() {
		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>();

		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_FLAT_ITEM_OTO.PROTOCOL_CAR_MODEL_ID,
				protocolCarModelMetadata.protocolCarModelId);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_FLAT_ITEM_OTO.PROTOCOL_ID,
				caseExpression(
						protocolCarModelMetadata,
						protocolCarModelMetadata.protocolId,
						protocolCarModelTransactionMetadata.protocol.protocolId));
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_FLAT_ITEM_OTO.PROTOCOL_BASE_CONDITION_CAR_MODEL_ID,
				caseExpression(
						protocolCarModelMetadata,
						protocolCarModelMetadata.protocolBaseConditionCarModelId,
						protocolBaseConditionCarModelMetadata.protocolBaseConditionCarModelId));
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_FLAT_ITEM_OTO.PROTOCOL_CAR_MODEL_TRANSACTION_ID,
				protocolCarModelTransactionMetadata.protocolCarModelTransactionId);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_FLAT_ITEM_OTO.PROTOCOL_CAR_MODEL_CODE,
				caseExpression(
						protocolCarModelTransactionMetadata,
						protocolCarModelTransactionMetadata.protocolCarModelCode,
						protocolCarModelMetadata.protocolCarModelCode));
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_FLAT_ITEM_OTO.VALID_SINCE,
				caseExpression(
						protocolCarModelTransactionMetadata,
						protocolCarModelTransactionMetadata.validSince,
						protocolCarModelMetadata.validSince));
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_FLAT_ITEM_OTO.VALID_UNTIL,
				caseExpression(
						protocolCarModelTransactionMetadata,
						protocolCarModelTransactionMetadata.validUntil,
						protocolCarModelMetadata.validUntil));
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_FLAT_ITEM_OTO.STATE,
				protocolCarModelMetadata.state);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_FLAT_ITEM_OTO.CAR_MODEL_CODE,
				caseExpression(
						carModelTransactionMetadata,
						carModelTransactionMetadata.carModelCode,
						caseExpression(
								carModelMetadata,
								carModelMetadata.carModelCode,
								protocolCarModelMetadata.carModelCode)));
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_FLAT_ITEM_OTO.CAR_MODEL_NAME,
				caseExpression(
						carModelTransactionMetadata,
						carModelTransactionMetadata.carModelName,
						caseExpression(
								carModelMetadata,
								carModelMetadata.carModelName,
								protocolCarModelMetadata.carModelName)));
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_FLAT_ITEM_OTO.CAR_MODEL_VERSION_CODE,
				caseExpression(
						carModelTransactionMetadata,
						carModelTransactionMetadata.carModelVersionCode,
						caseExpression(
								carModelMetadata,
								carModelMetadata.carModelVersionCode,
								protocolCarModelMetadata.carModelVersionCode)));
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_FLAT_ITEM_OTO.CAR_COUNT,
				caseExpression(
						protocolCarModelTransactionMetadata,
						protocolCarModelTransactionMetadata.carCount,
						protocolCarModelMetadata.carCount));
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_FLAT_ITEM_OTO.ORIGINAL_CAR_COUNT,
				protocolCarModelMetadata.carCount);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_FLAT_ITEM_OTO.MODIFIED_CAR_COUNT,
				caseExpression(
						protocolCarModelTransactionMetadata,
						protocolCarModelTransactionMetadata.carCount,
						protocolCarModelMetadata.carCount));
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_FLAT_ITEM_OTO.CAR_COUNT_CHANGE_DATE,
				protocolCarModelMetadata.protocolCarModelChangeDate);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_FLAT_ITEM_OTO.DISCOUNT,
				caseExpression(
						protocolCarModelTransactionMetadata,
						protocolCarModelTransactionMetadata.discount,
						protocolCarModelMetadata.discount));
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_FLAT_ITEM_OTO.ORIGINAL_DISCOUNT,
				protocolCarModelMetadata.discount);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_FLAT_ITEM_OTO.DISCOUNT_AMOUNT,
				protocolCarModelMetadata.discountAmount);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_FLAT_ITEM_OTO.MODIFIED_DISCOUNT,
				caseExpression(
						protocolCarModelTransactionMetadata,
						protocolCarModelTransactionMetadata.discount,
						protocolCarModelMetadata.discount));
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_FLAT_ITEM_OTO.DISCOUNT_CHANGE_DATE,
				protocolCarModelMetadata.protocolCarModelChangeDate);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_FLAT_ITEM_OTO.DISCOUNT_TYPE,
				caseExpression(
						protocolCarModelTransactionMetadata,
						protocolCarModelTransactionMetadata.discountType,
						protocolCarModelMetadata.discountType));
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_FLAT_ITEM_OTO.ORIGINAL_DISCOUNT_TYPE,
				protocolCarModelMetadata.discountType);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_FLAT_ITEM_OTO.MODIFIED_DISCOUNT_TYPE,
				caseExpression(
						protocolCarModelTransactionMetadata,
						protocolCarModelTransactionMetadata.discountType,
						protocolCarModelMetadata.discountType));
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_FLAT_ITEM_OTO.DISCOUNT_TYPE_CHANGE_DATE,
				protocolCarModelMetadata.protocolCarModelChangeDate);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_FLAT_ITEM_OTO.DEALER_REST_MARGIN,
				caseExpression(
						protocolCarModelTransactionMetadata,
						protocolCarModelTransactionMetadata.dealerRestMargin,
						protocolCarModelMetadata.dealerRestMargin));
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_FLAT_ITEM_OTO.ORIGINAL_DEALER_REST_MARGIN,
				protocolCarModelMetadata.dealerRestMargin);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_FLAT_ITEM_OTO.MODIFIED_DEALER_REST_MARGIN,
				caseExpression(
						protocolCarModelTransactionMetadata,
						protocolCarModelTransactionMetadata.dealerRestMargin,
						protocolCarModelMetadata.dealerRestMargin));
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_FLAT_ITEM_OTO.DEALER_REST_MARGIN_CHANGE_DATE,
				protocolCarModelMetadata.protocolCarModelChangeDate);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_FLAT_ITEM_OTO.DEALER_REST_MARGIN_AMOUNT,
				caseExpression(
						protocolCarModelTransactionMetadata,
						protocolCarModelTransactionMetadata.dealerRestMarginAmount,
						protocolCarModelMetadata.discountAmount));
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_FLAT_ITEM_OTO.ORIGINAL_DEALER_REST_MARGIN_AMOUNT,
				protocolCarModelMetadata.dealerRestMarginAmount);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_FLAT_ITEM_OTO.MODIFIED_DEALER_REST_MARGIN_AMOUNT,
				caseExpression(
						protocolCarModelTransactionMetadata,
						protocolCarModelTransactionMetadata.dealerRestMarginAmount,
						protocolCarModelMetadata.discountAmount));
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_FLAT_ITEM_OTO.DEALER_REST_MARGIN_AMOUNT_CHANGE_DATE,
				protocolCarModelMetadata.protocolCarModelChangeDate);

		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_FLAT_ITEM_OTO.ESTIMATED_RBCV_PERCENTAGE,
				protocolCarModelMetadata.estimatedRbcvPerCarPercentage);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_FLAT_ITEM_OTO.ESTIMATED_RBCV_PER_CAR,
				protocolCarModelMetadata.estimatedRbcvPerCarAmount);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_FLAT_ITEM_OTO.PROFITABILITY_STUDY_CURRENCY_SYMBOL,
				protocolCarModelMetadata.profitabilityStudyCurrencySymbol);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_FLAT_ITEM_OTO.CAR_MODEL_VERSION_COUNT,
				caseExpression(
						protocolCarModelMetadata,
						protocolCarModelMetadata.carModelVersionCount,
						Expressions.ZERO));
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_FLAT_ITEM_OTO.PROTOCOL_CAR_MODEL_VERSION_COUNT,
				caseExpression(
						protocolCarModelMetadata,
						protocolCarModelMetadata.protocolCarModelVersionCount,
						Expressions.ZERO));
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_FLAT_ITEM_OTO.CAR_MODEL_OPTION_COUNT,
				caseExpression(
						protocolCarModelMetadata,
						protocolCarModelMetadata.carModelOptionCount,
						Expressions.ZERO));
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_FLAT_ITEM_OTO.PROTOCOL_CAR_MODEL_OPTION_COUNT,
				caseExpression(
						protocolCarModelMetadata,
						protocolCarModelMetadata.protocolCarModelOptionCount,
						Expressions.ZERO));
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_FLAT_ITEM_OTO.CAR_MODEL_COMMENT,
				caseExpression(
						protocolCarModelTransactionMetadata,
						protocolCarModelTransactionMetadata.carModelComment,
						protocolCarModelMetadata.carModelComment));
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_FLAT_ITEM_OTO.ORIGINAL_CAR_MODEL_COMMENT,
				protocolCarModelMetadata.carModelComment);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_FLAT_ITEM_OTO.MODIFIED_CAR_MODEL_COMMENT,
				caseExpression(
						protocolCarModelTransactionMetadata,
						protocolCarModelTransactionMetadata.carModelComment,
						protocolCarModelMetadata.carModelComment));
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_FLAT_ITEM_OTO.CAR_MODEL_COMMENT_CHANGE_DATE,
				protocolCarModelMetadata.protocolCarModelChangeDate);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_FLAT_ITEM_OTO.PREMIUM_COMMENT,
				caseExpression(
						protocolCarModelTransactionMetadata,
						protocolCarModelTransactionMetadata.premiumComment,
						protocolCarModelMetadata.premiumComment));
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_FLAT_ITEM_OTO.ORIGINAL_PREMIUM_COMMENT,
				protocolCarModelMetadata.premiumComment);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_FLAT_ITEM_OTO.MODIFIED_PREMIUM_COMMENT,
				caseExpression(
						protocolCarModelTransactionMetadata,
						protocolCarModelTransactionMetadata.premiumComment,
						protocolCarModelMetadata.premiumComment));
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_FLAT_ITEM_OTO.IS_FLEET_SALES_INCONSISTENCY,
				protocolCarModelMetadata.isFleetSalesInconsistency);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_FLAT_ITEM_OTO.IS_PROFLEETS_INCONSISTENCY,
				protocolCarModelMetadata.isProfleetsInconsistency);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_FLAT_ITEM_OTO.PREMIUM_COMMENT_CHANGE_DATE,
				protocolCarModelMetadata.protocolCarModelChangeDate);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_FLAT_ITEM_OTO.REQUEST_COUNT,
				protocolCarModelMetadata.requestCount);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_FLAT_ITEM_OTO.CHANGE_DATE,
				protocolCarModelMetadata.protocolCarModelChangeDate);

		return fieldProjectionMap;
	}

	private <T> Expression<T> caseExpression(
			SimpleExpression<?> aRequirementExpression,
			Expression<T> aNotNullExpression,
			Expression<T> aNullExpression) {

		return new CaseBuilder()
				.when(aRequirementExpression.isNotNull())
				.then(aNotNullExpression)
				.otherwise(aNullExpression);
	}

	@Override
	protected ComparableExpression<BCcDataId> getIdentProjection() {
		/* LPTASK vojtech.foret 13.11.2020 17:03 The caseExpression method maybe could be changed so it would return any class extending Expression<T>
		 *   because here we need ComparableExpression.
		 * */
		if (protocolCarModelTransactionMetadata == null) {
			return protocolCarModelMetadata.protocolCarModelId;
		}
		else {
			return new CaseBuilder()
					.when(protocolCarModelMetadata.isNotNull())
					.then(protocolCarModelMetadata.protocolCarModelId)
					.otherwise(protocolCarModelTransactionMetadata.protocolCarModelTransactionId);
		}
	}

	@Override
	protected void addDefaultOrder(HibernateQuery<BCiProtocolCarModelFlatItemOTO> aQuery) {
		aQuery.orderBy(protocolCarModelMetadata.protocolCarModelId.asc());
		if (protocolCarModelTransactionMetadata != null) {
			aQuery.orderBy(protocolCarModelTransactionMetadata.protocolCarModelTransactionId.asc());
		}
	}

	@Override
	protected Map<Expression<?>, BCiFilterFieldBuilder<Predicate, ? extends Expression<?>, ?>> createCustomFilterBuilderMap(BCcDataId aTransactionId) {

		if (protocolCarModelTransactionMetadata == null) {
			return null;
		}

		Map<Expression<?>, BCiFilterFieldBuilder<Predicate, ? extends Expression<?>, ?>> filterFieldBuilderMap = new HashMap<>();
		Map<String, Expression<?>> aliasFieldMap = getAliasFieldMap();

		Expression<?> carModelOptionCountExpression = aliasFieldMap.get(BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_FLAT_ITEM_OTO.CAR_MODEL_OPTION_COUNT);
		filterFieldBuilderMap.put(
				carModelOptionCountExpression,
				new BCcCarModelOptionFilterFieldBuilder(
						protocolCarModelMetadata,
						carModelTransactionMetadata,
						protocolCarModelTransactionMetadata));

		Expression<?> protocolCarModelOptionCountExpression = aliasFieldMap.get(BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_FLAT_ITEM_OTO.PROTOCOL_CAR_MODEL_OPTION_COUNT);
		filterFieldBuilderMap.put(
				protocolCarModelOptionCountExpression,
				new BCcProtocolCarModelOptionFilterFieldBuilder(protocolCarModelMetadata, protocolCarModelTransactionMetadata));

		Expression<?> carModelVersionCountExpression = aliasFieldMap.get(BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_FLAT_ITEM_OTO.CAR_MODEL_VERSION_COUNT);
		filterFieldBuilderMap.put(
				carModelVersionCountExpression,
				new BCcCarModelVersionFilterFieldBuilder(
						protocolCarModelMetadata,
						carModelTransactionMetadata,
						protocolCarModelTransactionMetadata));

		Expression<?> protocolCarModelVersionCountExpression = aliasFieldMap.get(BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_FLAT_ITEM_OTO.PROTOCOL_CAR_MODEL_VERSION_COUNT);
		filterFieldBuilderMap.put(
				protocolCarModelVersionCountExpression,
				new BCcProtocolCarModelVersionFilterFieldBuilder(protocolCarModelMetadata, protocolCarModelTransactionMetadata));

		return filterFieldBuilderMap;
	}

	private static final class BCcCarModelOptionFilterFieldBuilder implements BCiFilterFieldBuilder<Predicate, Expression<?>, Integer> {

		private final BCcgProtocolCarModelForGridEOMetadata protocolCarModelMetadata;
		private final BCcgCarModelTransactionEOMetadata carModelTransactionMetadata;
		private final BCcgProtocolCarModelTransactionEOMetadata protocolCarModelTransactionMetadata;

		/**
		 * @param aProtocolCarModelMetadata protocol car model metadata
		 * @param aCarModelTransactionMetadata car model transaction metadata
		 * @param aProtocolCarModelTransactionMetadata protocol car model transaction metadata
		 */
		private BCcCarModelOptionFilterFieldBuilder(
				BCcgProtocolCarModelForGridEOMetadata aProtocolCarModelMetadata,
				BCcgCarModelTransactionEOMetadata aCarModelTransactionMetadata,
				BCcgProtocolCarModelTransactionEOMetadata aProtocolCarModelTransactionMetadata) {

			protocolCarModelMetadata = aProtocolCarModelMetadata;
			carModelTransactionMetadata = aCarModelTransactionMetadata;
			protocolCarModelTransactionMetadata = aProtocolCarModelTransactionMetadata;
		}

		@Override
		public Predicate buildFieldCondition(
				Expression<?> aField,
				BCnComparisonOperator aComparisonOperator,
				BCcSingleRightValue<Integer> aRightValue,
				boolean aIsNegation,
				boolean aIsCaseInsensitive) {

			BCcgCarModelOptionEOMetadata carModelTransactionOptionMetadata = new BCcgCarModelOptionEOMetadata("carModelTransactionOption");
			HibernateQuery<Integer> carModelTransactionOptionCountQuery = BCsQueryDslFactory.createDetachedQueryFrom(
					carModelTransactionOptionMetadata);
			carModelTransactionOptionCountQuery.select(carModelTransactionOptionMetadata.carModelOptionId.count())
					.where(carModelTransactionOptionMetadata.carModelTransaction.carModelTransactionId.eq(protocolCarModelTransactionMetadata.carModelTransaction.carModelTransactionId));

			BCcgCarModelOptionEOMetadata protocolBaseConditionCarModelOptionMetadata = new BCcgCarModelOptionEOMetadata(
					"protocolBaseConditionCarModelOption");
			HibernateQuery<Integer> protocolBaseConditionCarModelOptionCountQuery = BCsQueryDslFactory.createDetachedQueryFrom(
					protocolBaseConditionCarModelOptionMetadata);
			protocolBaseConditionCarModelOptionCountQuery.select(protocolBaseConditionCarModelOptionMetadata.carModelOptionId.count())
					.where(protocolBaseConditionCarModelOptionMetadata.carModel.carModelId.eq(protocolCarModelTransactionMetadata.protocolBaseConditionCarModel.carModel.carModelId));

			NumberExpression<Integer> carModelOptionCountField = new CaseBuilder()
					.when(protocolCarModelMetadata.isNotNull())
					.then(protocolCarModelMetadata.carModelOptionCount)
					.otherwise(Expressions.ZERO);

			BooleanExpression carModelTransactionPredicate;
			BooleanExpression protocolBaseConditionCarModelPredicate;
			BooleanExpression carModelPredicate;
			if (BCnComparisonOperator.EQUALS.equals(aComparisonOperator)) {
				carModelTransactionPredicate = carModelTransactionOptionCountQuery.eq(aRightValue.getValue());
				protocolBaseConditionCarModelPredicate = protocolBaseConditionCarModelOptionCountQuery.eq(aRightValue.getValue());
				carModelPredicate = carModelOptionCountField.eq(aRightValue.getValue());
			}
			else if (BCnComparisonOperator.GREATER_THAN.equals(aComparisonOperator)) {
				carModelTransactionPredicate = carModelTransactionOptionCountQuery.gt(aRightValue.getValue());
				protocolBaseConditionCarModelPredicate = protocolBaseConditionCarModelOptionCountQuery.gt(aRightValue.getValue());
				carModelPredicate = carModelOptionCountField.gt(aRightValue.getValue());
			}
			else if (BCnComparisonOperator.GREATER_THAN_OR_EQUALS.equals(aComparisonOperator)) {
				carModelTransactionPredicate = carModelTransactionOptionCountQuery.goe(aRightValue.getValue());
				protocolBaseConditionCarModelPredicate = protocolBaseConditionCarModelOptionCountQuery.goe(aRightValue.getValue());
				carModelPredicate = carModelOptionCountField.goe(aRightValue.getValue());
			}
			else if (BCnComparisonOperator.LESS_THAN.equals(aComparisonOperator)) {
				carModelTransactionPredicate = carModelTransactionOptionCountQuery.lt(aRightValue.getValue());
				protocolBaseConditionCarModelPredicate = protocolBaseConditionCarModelOptionCountQuery.lt(aRightValue.getValue());
				carModelPredicate = carModelOptionCountField.lt(aRightValue.getValue());
			}
			else if (BCnComparisonOperator.LESS_THAN_OR_EQUALS.equals(aComparisonOperator)) {
				carModelTransactionPredicate = carModelTransactionOptionCountQuery.loe(aRightValue.getValue());
				protocolBaseConditionCarModelPredicate = protocolBaseConditionCarModelOptionCountQuery.loe(aRightValue.getValue());
				carModelPredicate = carModelOptionCountField.loe(aRightValue.getValue());
			}
			else if (BCnComparisonOperator.IS_NULL.equals(aComparisonOperator)) {
				carModelTransactionPredicate = carModelTransactionOptionCountQuery.isNull();
				protocolBaseConditionCarModelPredicate = protocolBaseConditionCarModelOptionCountQuery.isNull();
				carModelPredicate = carModelOptionCountField.isNull();
			}
			else {
				throw new IllegalArgumentException("The operator [" + aComparisonOperator + "] is not supported!");
			}
			return Expressions.anyOf(
					Expressions.allOf(
							carModelTransactionMetadata.isNotNull(),
							carModelTransactionPredicate),
					Expressions.allOf(
							protocolCarModelTransactionMetadata.protocolBaseConditionCarModel.isNotNull(),
							protocolBaseConditionCarModelPredicate),
					carModelPredicate);
		}
	}

	private static final class BCcProtocolCarModelOptionFilterFieldBuilder
			implements BCiFilterFieldBuilder<Predicate, Expression<?>, Integer> {

		private final BCcgProtocolCarModelForGridEOMetadata protocolCarModelMetadata;
		private final BCcgProtocolCarModelTransactionEOMetadata protocolCarModelTransactionMetadata;

		/**
		 * @param aProtocolCarModelMetadata protocol car model metadata
		 * @param aProtocolCarModelTransactionMetadata protocol car model transaction metadata
		 */
		private BCcProtocolCarModelOptionFilterFieldBuilder(
				BCcgProtocolCarModelForGridEOMetadata aProtocolCarModelMetadata,
				BCcgProtocolCarModelTransactionEOMetadata aProtocolCarModelTransactionMetadata) {

			protocolCarModelMetadata = aProtocolCarModelMetadata;
			protocolCarModelTransactionMetadata = aProtocolCarModelTransactionMetadata;
		}

		@Override
		public Predicate buildFieldCondition(
				Expression<?> aField,
				BCnComparisonOperator aComparisonOperator,
				BCcSingleRightValue<Integer> aRightValue,
				boolean aIsNegation,
				boolean aIsCaseInsensitive) {

			BCcgProtocolCarModelOptionEOMetadata protocolCarModelOptionMetadata = BCcgProtocolCarModelOptionEOMetadata.protocolCarModelOption;
			HibernateQuery<Integer> query = BCsQueryDslFactory.createDetachedQueryFrom(protocolCarModelOptionMetadata);

			BCcgProtocolCarModelOptionTransactionEOMetadata protocolCarModelOptionTransactionMetadata = BCcgProtocolCarModelOptionTransactionEOMetadata.protocolCarModelOptionTransaction;

			/* Instead of query.fullJoin(protocolCarModelOptionTransactionMetadata).on(...) */
			query.getMetadata().addJoin(JoinType.FULLJOIN, protocolCarModelOptionTransactionMetadata);
			query.getMetadata().addJoinCondition(
					protocolCarModelOptionTransactionMetadata.protocolCarModelOption.protocolCarModelOptionId.eq(protocolCarModelOptionMetadata.protocolCarModelOptionId));

			BooleanExpression carModelOptionCondition = Expressions.anyOf(
					protocolCarModelOptionMetadata.isNull(),
					protocolCarModelOptionMetadata.protocolCarModel.protocolCarModelId.eq(protocolCarModelMetadata.protocolCarModelId));
			query.where(carModelOptionCondition);

			BooleanExpression carModelOptionTransactionCondition = Expressions.anyOf(
					protocolCarModelOptionTransactionMetadata.isNull(),
					protocolCarModelOptionTransactionMetadata.protocolCarModelOption.protocolCarModelOptionId
							.eq(protocolCarModelOptionMetadata.protocolCarModelOptionId),
					protocolCarModelOptionTransactionMetadata.protocolCarModelTransaction.protocolCarModelTransactionId
							.eq(protocolCarModelTransactionMetadata.protocolCarModelTransactionId),
					protocolCarModelOptionTransactionMetadata.protocolCarModel.protocolCarModelId.eq(protocolCarModelMetadata.protocolCarModelId));
			query.where(carModelOptionTransactionCondition);

			NumberExpression<Integer> protocolCarModelOptionCountExpression = Expressions.asNumber(0)
					.add(new CaseBuilder() // count all the car model options
							.when(protocolCarModelOptionMetadata.isNotNull())
							.then(1)
							.otherwise(0))
					.subtract(new CaseBuilder() // subtract car model options that have a transaction that deletes them
							.when(protocolCarModelOptionTransactionMetadata.protocolCarModelOption.isNotNull().and(protocolCarModelTransactionMetadata.isDeleted.isTrue()))
							.then(1)
							.otherwise(0))
					.add(new CaseBuilder() // add car model option transactions connected to protocol car model or protocol car model transaction
							.when(protocolCarModelOptionTransactionMetadata.protocolCarModelTransaction.isNotNull()
									.or(protocolCarModelOptionTransactionMetadata.protocolCarModel.isNotNull()))
							.then(1)
							.otherwise(0))
					.sum();

			query.select(new CaseBuilder()
					.when(protocolCarModelOptionCountExpression.isNotNull())
					.then(protocolCarModelOptionCountExpression)
					.otherwise(0));

			if (BCnComparisonOperator.EQUALS.equals(aComparisonOperator)) {
				return query.eq(aRightValue.getValue());
			}
			else if (BCnComparisonOperator.GREATER_THAN.equals(aComparisonOperator)) {
				return query.gt(aRightValue.getValue());
			}
			else if (BCnComparisonOperator.GREATER_THAN_OR_EQUALS.equals(aComparisonOperator)) {
				return query.goe(aRightValue.getValue());
			}
			else if (BCnComparisonOperator.LESS_THAN.equals(aComparisonOperator)) {
				return query.lt(aRightValue.getValue());
			}
			else if (BCnComparisonOperator.LESS_THAN_OR_EQUALS.equals(aComparisonOperator)) {
				return query.loe(aRightValue.getValue());
			}
			else if (BCnComparisonOperator.IS_NULL.equals(aComparisonOperator)) {
				return query.isNull();
			}
			else {
				throw new IllegalArgumentException("The operator [" + aComparisonOperator + "] is not supported!");
			}
		}
	}

	private static final class BCcCarModelVersionFilterFieldBuilder implements BCiFilterFieldBuilder<Predicate, Expression<?>, Integer> {

		private final BCcgProtocolCarModelForGridEOMetadata protocolCarModelMetadata;
		private final BCcgCarModelTransactionEOMetadata carModelTransactionMetadata;
		private final BCcgProtocolCarModelTransactionEOMetadata protocolCarModelTransactionMetadata;

		/**
		 * @param aProtocolCarModelMetadata protocol car model metadata
		 * @param aCarModelTransactionMetadata car model transaction metadata
		 * @param aProtocolCarModelTransactionMetadata protocol car model transaction metadata
		 */
		private BCcCarModelVersionFilterFieldBuilder(
				BCcgProtocolCarModelForGridEOMetadata aProtocolCarModelMetadata,
				BCcgCarModelTransactionEOMetadata aCarModelTransactionMetadata,
				BCcgProtocolCarModelTransactionEOMetadata aProtocolCarModelTransactionMetadata) {

			protocolCarModelMetadata = aProtocolCarModelMetadata;
			carModelTransactionMetadata = aCarModelTransactionMetadata;
			protocolCarModelTransactionMetadata = aProtocolCarModelTransactionMetadata;
		}

		@Override
		public Predicate buildFieldCondition(
				Expression<?> aField,
				BCnComparisonOperator aComparisonOperator,
				BCcSingleRightValue<Integer> aRightValue,
				boolean aIsNegation,
				boolean aIsCaseInsensitive) {

			BCcgCarModelVersionEOMetadata carModelTransactionVersionMetadata = new BCcgCarModelVersionEOMetadata(
					"carModelTransactionVersionMetadata");
			HibernateQuery<Integer> carModelTransactionVersionCountQuery = BCsQueryDslFactory.createDetachedQueryFrom(
					carModelTransactionVersionMetadata);
			carModelTransactionVersionCountQuery.select(carModelTransactionVersionMetadata.carModelVersionId.count())
					.where(carModelTransactionVersionMetadata.carModelTransaction.carModelTransactionId.eq(protocolCarModelTransactionMetadata.carModelTransaction.carModelTransactionId));

			BCcgCarModelVersionEOMetadata protocolBaseConditionCarModelVersionMetadata = new BCcgCarModelVersionEOMetadata(
					"protocolBaseConditionCarModelVersion");
			HibernateQuery<Integer> protocolBaseConditionCarModelVersionCountQuery = BCsQueryDslFactory.createDetachedQueryFrom(
					protocolBaseConditionCarModelVersionMetadata);
			protocolBaseConditionCarModelVersionCountQuery.select(protocolBaseConditionCarModelVersionMetadata.carModelVersionId.count())
					.where(protocolBaseConditionCarModelVersionMetadata.carModel.carModelId.eq(protocolCarModelTransactionMetadata.protocolBaseConditionCarModel.carModel.carModelId));

			NumberExpression<Integer> carModelVersionCountField = new CaseBuilder().when(protocolCarModelMetadata.isNotNull())
					.then(protocolCarModelMetadata.carModelVersionCount)
					.otherwise(Expressions.ZERO);

			BooleanExpression carModelTransactionPredicate;
			BooleanExpression protocolBaseConditionCarModelPredicate;
			BooleanExpression carModelPredicate;
			if (BCnComparisonOperator.EQUALS.equals(aComparisonOperator)) {
				carModelTransactionPredicate = carModelTransactionVersionCountQuery.eq(aRightValue.getValue());
				protocolBaseConditionCarModelPredicate = protocolBaseConditionCarModelVersionCountQuery.eq(aRightValue.getValue());
				carModelPredicate = carModelVersionCountField.eq(aRightValue.getValue());
			}
			else if (BCnComparisonOperator.GREATER_THAN.equals(aComparisonOperator)) {
				carModelTransactionPredicate = carModelTransactionVersionCountQuery.gt(aRightValue.getValue());
				protocolBaseConditionCarModelPredicate = protocolBaseConditionCarModelVersionCountQuery.gt(aRightValue.getValue());
				carModelPredicate = carModelVersionCountField.gt(aRightValue.getValue());
			}
			else if (BCnComparisonOperator.GREATER_THAN_OR_EQUALS.equals(aComparisonOperator)) {
				carModelTransactionPredicate = carModelTransactionVersionCountQuery.goe(aRightValue.getValue());
				protocolBaseConditionCarModelPredicate = protocolBaseConditionCarModelVersionCountQuery.goe(aRightValue.getValue());
				carModelPredicate = carModelVersionCountField.goe(aRightValue.getValue());
			}
			else if (BCnComparisonOperator.LESS_THAN.equals(aComparisonOperator)) {
				carModelTransactionPredicate = carModelTransactionVersionCountQuery.lt(aRightValue.getValue());
				protocolBaseConditionCarModelPredicate = protocolBaseConditionCarModelVersionCountQuery.lt(aRightValue.getValue());
				carModelPredicate = carModelVersionCountField.lt(aRightValue.getValue());
			}
			else if (BCnComparisonOperator.LESS_THAN_OR_EQUALS.equals(aComparisonOperator)) {
				carModelTransactionPredicate = carModelTransactionVersionCountQuery.loe(aRightValue.getValue());
				protocolBaseConditionCarModelPredicate = protocolBaseConditionCarModelVersionCountQuery.loe(aRightValue.getValue());
				carModelPredicate = carModelVersionCountField.loe(aRightValue.getValue());
			}
			else if (BCnComparisonOperator.IS_NULL.equals(aComparisonOperator)) {
				carModelTransactionPredicate = carModelTransactionVersionCountQuery.isNull();
				protocolBaseConditionCarModelPredicate = protocolBaseConditionCarModelVersionCountQuery.isNull();
				carModelPredicate = carModelVersionCountField.isNull();
			}
			else {
				throw new IllegalArgumentException("The operator [" + aComparisonOperator + "] is not supported!");
			}

			return Expressions.anyOf(
					Expressions.allOf(
							carModelTransactionMetadata.isNotNull(),
							carModelTransactionPredicate),
					Expressions.allOf(
							protocolCarModelTransactionMetadata.protocolBaseConditionCarModel.isNotNull(),
							protocolBaseConditionCarModelPredicate),
					carModelPredicate);
		}
	}

	private static final class BCcProtocolCarModelVersionFilterFieldBuilder
			implements BCiFilterFieldBuilder<Predicate, Expression<?>, Integer> {

		private final BCcgProtocolCarModelForGridEOMetadata protocolCarModelMetadata;
		private final BCcgProtocolCarModelTransactionEOMetadata protocolCarModelTransactionMetadata;

		/**
		 * @param aProtocolCarModelMetadata protocol car model metadata
		 * @param aProtocolCarModelTransactionMetadata protocol car model transaction metadata
		 */
		private BCcProtocolCarModelVersionFilterFieldBuilder(
				BCcgProtocolCarModelForGridEOMetadata aProtocolCarModelMetadata,
				BCcgProtocolCarModelTransactionEOMetadata aProtocolCarModelTransactionMetadata) {

			protocolCarModelMetadata = aProtocolCarModelMetadata;
			protocolCarModelTransactionMetadata = aProtocolCarModelTransactionMetadata;
		}

		@Override
		public Predicate buildFieldCondition(
				Expression<?> aField,
				BCnComparisonOperator aComparisonOperator,
				BCcSingleRightValue<Integer> aRightValue,
				boolean aIsNegation,
				boolean aIsCaseInsensitive) {

			BCcgProtocolCarModelVersionEOMetadata protocolCarModelVersionMetadata = BCcgProtocolCarModelVersionEOMetadata.protocolCarModelVersion;
			HibernateQuery<Integer> query = BCsQueryDslFactory.createDetachedQueryFrom(protocolCarModelVersionMetadata);

			query.where(protocolCarModelVersionMetadata.protocolCarModel.protocolCarModelId.eq(protocolCarModelMetadata.protocolCarModelId));

			BCcgProtocolCarModelVersionTransactionEOMetadata protocolCarModelVersionTransactionMetadata = BCcgProtocolCarModelVersionTransactionEOMetadata.protocolCarModelVersionTransaction;

			/* Instead of query.fullJoin(protocolCarModelVersionTransactionMetadata).on(...) */
			query.getMetadata().addJoin(JoinType.FULLJOIN, protocolCarModelVersionTransactionMetadata);
			query.getMetadata().addJoinCondition(
					protocolCarModelVersionTransactionMetadata.protocolCarModelVersion.protocolCarModelVersionId.eq(protocolCarModelVersionMetadata.protocolCarModelVersionId));

			BooleanBuilder carModelVersionTransactionCondition = new BooleanBuilder();
			carModelVersionTransactionCondition.andAnyOf(
					protocolCarModelVersionTransactionMetadata.isNull(),
					protocolCarModelVersionTransactionMetadata.protocolCarModelTransaction.protocolCarModelTransactionId
							.eq(protocolCarModelTransactionMetadata.protocolCarModelTransactionId),
					protocolCarModelVersionTransactionMetadata.protocolCarModel.protocolCarModelId.eq(protocolCarModelMetadata.protocolCarModelId));

			query.where(carModelVersionTransactionCondition);

			NumberExpression<Integer> protocolCarModelVersionCountExpression = Expressions.asNumber(0)
					.add(new CaseBuilder() // count all the car model versions
							.when(protocolCarModelVersionMetadata.isNotNull())
							.then(1)
							.otherwise(0))
					.subtract(new CaseBuilder() // subtract car model versions that have a transaction that deletes them
							.when(protocolCarModelVersionTransactionMetadata.protocolCarModelVersion.isNotNull().and(protocolCarModelTransactionMetadata.isDeleted.isTrue()))
							.then(1)
							.otherwise(0))
					.add(new CaseBuilder() // add car model version transactions connected to protocol car model or protocol car model transaction
							.when(protocolCarModelVersionTransactionMetadata.protocolCarModelTransaction.isNotNull()
									.or(protocolCarModelVersionTransactionMetadata.protocolCarModel.isNotNull()))
							.then(1)
							.otherwise(0))
					.sum();

			query.select(protocolCarModelVersionCountExpression);

			if (BCnComparisonOperator.EQUALS.equals(aComparisonOperator)) {
				return query.eq(aRightValue.getValue());
			}
			else if (BCnComparisonOperator.GREATER_THAN.equals(aComparisonOperator)) {
				return query.gt(aRightValue.getValue());
			}
			else if (BCnComparisonOperator.GREATER_THAN_OR_EQUALS.equals(aComparisonOperator)) {
				return query.goe(aRightValue.getValue());
			}
			else if (BCnComparisonOperator.LESS_THAN.equals(aComparisonOperator)) {
				return query.lt(aRightValue.getValue());
			}
			else if (BCnComparisonOperator.LESS_THAN_OR_EQUALS.equals(aComparisonOperator)) {
				return query.loe(aRightValue.getValue());
			}
			else if (BCnComparisonOperator.IS_NULL.equals(aComparisonOperator)) {
				return query.isNull();
			}
			else {
				throw new IllegalArgumentException("The operator [" + aComparisonOperator + "] is not supported!");
			}
		}
	}

	/**
	 * @return default sort (should be same as default order)
	 */
	public static BCiGridConfigSortITO getDefaultSort() {
		BCcgdGridConfigSortITO sortITO = new BCcgdGridConfigSortITO();
		sortITO.setName(BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_FLAT_ITEM_OTO.PROTOCOL_CAR_MODEL_ID);
		sortITO.setType(BCnSortType.ASC);
		return sortITO;
	}

}
