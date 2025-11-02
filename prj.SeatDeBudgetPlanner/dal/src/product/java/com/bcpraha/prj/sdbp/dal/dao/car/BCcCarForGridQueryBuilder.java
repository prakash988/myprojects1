package com.bcpraha.prj.sdbp.dal.dao.car;

import java.util.HashMap;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCcgDataIdMetadata;
import com.bcpraha.common.hibernate.querydsl.query.BCcQueryBuilder;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.common.util.filter.builder.BCiFilterFieldBuilder;
import com.bcpraha.prj.sdbp.bl.common.planning.parameter.BCnPlanningParameterDefinitionType;
import com.bcpraha.prj.sdbp.bl.common.planning.volume.BCiPotentialVolumePlanCondition;
import com.bcpraha.prj.sdbp.bl.common.to.car.BCcgdCarItemOTO;
import com.bcpraha.prj.sdbp.bl.common.to.car.BCiCarItemOTO;
import com.bcpraha.prj.sdbp.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.sdbp.dal.dao.common.BCcCommonSelectionFilterFieldBuilder;
import com.bcpraha.prj.sdbp.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcgCarForGridEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcgCarSelectionTransactionEOMetadata;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.BooleanExpression;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.core.types.dsl.Expressions;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcCarForGridQueryBuilder}
 * </p>
 * <p>
 * Description: Car for Grid Query Builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 17.09.2021 17:13
 */
public class BCcCarForGridQueryBuilder extends BCcQueryBuilder<BCiCarItemOTO> {

	private final BCcDataId transportPlanningParameterId;
	private final BCcDataId stockPlanningParameterId;
	private final BCcDataId correctionPlanningParameterId;
	private final BCiPotentialVolumePlanCondition potentialVolumePlanCondition;

	private BCcgCarForGridEOMetadata metadata;
	private final BooleanExpression isSelectedMetadata;

	/**
	 * Constructs {@link BCcCarForGridQueryBuilder}.
	 *
	 * @param aTransportPlanningParameterId planning parameter id
	 * @param aStockPlanningParameterId planning parameter id
	 * @param aCorrectionPlanningParameterId planning parameter id
	 * @param aPotentialVolumePlanCondition potential volume plan condition
	 */
	public BCcCarForGridQueryBuilder(
			BCcDataId aTransportPlanningParameterId,
			BCcDataId aStockPlanningParameterId,
			BCcDataId aCorrectionPlanningParameterId,
			BCiPotentialVolumePlanCondition aPotentialVolumePlanCondition) {
		transportPlanningParameterId = aTransportPlanningParameterId;
		stockPlanningParameterId = aStockPlanningParameterId;
		correctionPlanningParameterId = aCorrectionPlanningParameterId;
		potentialVolumePlanCondition = aPotentialVolumePlanCondition;
		isSelectedMetadata = Expressions.asBoolean(false);
	}

	@Override
	protected void initBuilder(String aQueryBuilderAlias) {
		String entityAlias = resolveEntityAlias("cfg", aQueryBuilderAlias);
		metadata = new BCcgCarForGridEOMetadata(entityAlias);
	}

	@Override
	protected HibernateQuery<BCiCarItemOTO> createQuery(BCcDataId aTransactionId) {
		HibernateQuery<BCiCarItemOTO> query = BCsQueryDslFactory.createDetachedQueryFrom(metadata);
		BCsCommonDaoUtils.appendPotentialVolumePlanCondition(query, metadata.carId, null, potentialVolumePlanCondition);

		if (transportPlanningParameterId != null) {
			BCsCommonDaoUtils.appendCarPlanningParameterCondition(
					query,
					metadata.carId,
					BCnPlanningParameterDefinitionType.TRANSPORT,
					transportPlanningParameterId);
		}
		if (stockPlanningParameterId != null) {
			BCsCommonDaoUtils.appendCarPlanningParameterCondition(
					query,
					metadata.carId,
					BCnPlanningParameterDefinitionType.STOCK,
					stockPlanningParameterId);
		}
		if (correctionPlanningParameterId != null) {
			BCsCommonDaoUtils.appendCarPlanningParameterCondition(
					query,
					metadata.carId,
					BCnPlanningParameterDefinitionType.CORRECTION,
					correctionPlanningParameterId);
		}

		return query;
	}

	@Override
	protected void addSingleItemPredicate(HibernateQuery<BCiCarItemOTO> aQuery, BCcDataId aItemId) {
		aQuery.where(metadata.carId.eq(aItemId));

	}

	@Override
	protected Class<? extends BCiCarItemOTO> getResultTypeClass() {
		return BCcgdCarItemOTO.class;
	}

	@Override
	protected Map<String, Expression<?>> getFieldProjectionMap() {

		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>(42);

		fieldProjectionMap.put(BCcgTOMetadata.CAR_CAR_ITEM_OTO.IS_SELECTED, isSelectedMetadata);
		fieldProjectionMap.put(BCcgTOMetadata.CAR_CAR_ITEM_OTO.CAR_ID, metadata.carId);
		fieldProjectionMap.put(BCcgTOMetadata.CAR_CAR_ITEM_OTO.COMMISSION_NUMBER, metadata.commissionNumber);
		fieldProjectionMap.put(BCcgTOMetadata.CAR_CAR_ITEM_OTO.COMMISSION_YEAR, metadata.commissionYear);
		fieldProjectionMap.put(BCcgTOMetadata.CAR_CAR_ITEM_OTO.VIN, metadata.vin);
		fieldProjectionMap.put(BCcgTOMetadata.CAR_CAR_ITEM_OTO.CAR_BRAND, metadata.carBrand);
		fieldProjectionMap.put(BCcgTOMetadata.CAR_CAR_ITEM_OTO.CAR_LINE_CODE, metadata.carLineCode);
		fieldProjectionMap.put(BCcgTOMetadata.CAR_CAR_ITEM_OTO.CAR_LINE_NAME, metadata.carLineName);
		fieldProjectionMap.put(BCcgTOMetadata.CAR_CAR_ITEM_OTO.CAR_LINE_GROUP_NAME, metadata.carLineGroupName);
		fieldProjectionMap.put(BCcgTOMetadata.CAR_CAR_ITEM_OTO.CAR_MODEL_CODE, metadata.carModelCode);
		fieldProjectionMap.put(BCcgTOMetadata.CAR_CAR_ITEM_OTO.CAR_MODEL_NAME, metadata.carModelName);
		fieldProjectionMap.put(BCcgTOMetadata.CAR_CAR_ITEM_OTO.SPECIAL_CAR_MODEL_NAME, metadata.specialCarModelName);
		fieldProjectionMap.put(BCcgTOMetadata.CAR_CAR_ITEM_OTO.CAR_STATUS_CODE, metadata.carStatusCode);
		fieldProjectionMap.put(BCcgTOMetadata.CAR_CAR_ITEM_OTO.CAR_STATUS_NAME, metadata.carStatusName);
		fieldProjectionMap.put(BCcgTOMetadata.CAR_CAR_ITEM_OTO.CUSTOMER_CATEGORY_CODE, metadata.customerCategoryCode);
		fieldProjectionMap.put(BCcgTOMetadata.CAR_CAR_ITEM_OTO.ASSIGNED_TO_CUSTOMER, metadata.assignedToCustomer);
		fieldProjectionMap.put(BCcgTOMetadata.CAR_CAR_ITEM_OTO.PROCESSING_TYPE_CODE, metadata.processingTypeCode);
		fieldProjectionMap.put(BCcgTOMetadata.CAR_CAR_ITEM_OTO.CAR_NADIN_ACTION_CODES, metadata.carNadinActionCodes);
		fieldProjectionMap.put(BCcgTOMetadata.CAR_CAR_ITEM_OTO.INVOICE_DATE, metadata.invoiceDate);
		fieldProjectionMap.put(BCcgTOMetadata.CAR_CAR_ITEM_OTO.ORDER_DATE, metadata.orderDate);
		fieldProjectionMap.put(BCcgTOMetadata.CAR_CAR_ITEM_OTO.SUPPLIER_DEALER_NUMBER, metadata.supplierDealerNumber);
		fieldProjectionMap.put(BCcgTOMetadata.CAR_CAR_ITEM_OTO.SELLING_DEALER_NUMBER, metadata.sellingDealerNumber);
		fieldProjectionMap.put(BCcgTOMetadata.CAR_CAR_ITEM_OTO.DELIVERY_DEALER_NUMBER, metadata.deliveryDealerNumber);
		fieldProjectionMap.put(BCcgTOMetadata.CAR_CAR_ITEM_OTO.RESERVED_BY_SEAT, metadata.isReservedBySeat);
		fieldProjectionMap.put(BCcgTOMetadata.CAR_CAR_ITEM_OTO.TRANSSHIP_POINT_NAME, metadata.transshipPointName);
		fieldProjectionMap.put(BCcgTOMetadata.CAR_CAR_ITEM_OTO.PRODUCTION_DATE, metadata.productionDate);
		fieldProjectionMap.put(BCcgTOMetadata.CAR_CAR_ITEM_OTO.PRODUCTION_WEEK, metadata.productionWeek);
		fieldProjectionMap.put(BCcgTOMetadata.CAR_CAR_ITEM_OTO.PRODUCED, metadata.isProduced);
		fieldProjectionMap.put(BCcgTOMetadata.CAR_CAR_ITEM_OTO.PLANNED_TRANSSHIP_POINT_ARRIVAL_DATE, metadata.plannedTransshipPointArrivalDate);
		fieldProjectionMap.put(
				BCcgTOMetadata.CAR_CAR_ITEM_OTO.CALCULATED_TRANSSHIP_POINT_ARRIVAL_DATE,
				metadata.calculatedTransshipPointArrivalDate);
		fieldProjectionMap.put(BCcgTOMetadata.CAR_CAR_ITEM_OTO.ACTUAL_TRANSSHIP_POINT_ARRIVAL_DATE, metadata.actualTransshipPointArrivalDate);
		fieldProjectionMap.put(
				BCcgTOMetadata.CAR_CAR_ITEM_OTO.CORRECTED_ACTUAL_TRANSSHIP_POINT_ARRIVAL_DATE,
				metadata.correctedActualTransshipPointArrivalDate);
		fieldProjectionMap.put(BCcgTOMetadata.CAR_CAR_ITEM_OTO.CURRENT_TRANSSHIP_POINT_ARRIVAL_DATE, metadata.currentTransshipPointArrivalDate);
		fieldProjectionMap.put(
				BCcgTOMetadata.CAR_CAR_ITEM_OTO.PLANNED_TRANSSHIP_POINT_DEPARTURE_DATE,
				metadata.plannedTransshipPointDepartureDate);
		fieldProjectionMap.put(
				BCcgTOMetadata.CAR_CAR_ITEM_OTO.CALCULATED_TRANSSHIP_POINT_DEPARTURE_DATE,
				metadata.calculatedTransshipPointDepartureDate);
		fieldProjectionMap.put(
				BCcgTOMetadata.CAR_CAR_ITEM_OTO.ACTUAL_TRANSSHIP_POINT_DEPARTURE_DATE,
				metadata.actualTransshipPointDepartureDate);
		fieldProjectionMap.put(
				BCcgTOMetadata.CAR_CAR_ITEM_OTO.CORRECTED_ACTUAL_TRANSSHIP_POINT_DEPARTURE_DATE,
				metadata.correctedActualTransshipPointDepartureDate);
		fieldProjectionMap.put(
				BCcgTOMetadata.CAR_CAR_ITEM_OTO.CURRENT_TRANSSHIP_POINT_DEPARTURE_DATE,
				metadata.currentTransshipPointDepartureDate);
		fieldProjectionMap.put(BCcgTOMetadata.CAR_CAR_ITEM_OTO.PLANNED_STOCK_ARRIVAL_DATE, metadata.plannedStockArrivalDate);
		fieldProjectionMap.put(BCcgTOMetadata.CAR_CAR_ITEM_OTO.CALCULATED_STOCK_ARRIVAL_DATE, metadata.calculatedStockArrivalDate);
		fieldProjectionMap.put(BCcgTOMetadata.CAR_CAR_ITEM_OTO.ACTUAL_STOCK_ARRIVAL_DATE, metadata.actualStockArrivalDate);
		fieldProjectionMap.put(
				BCcgTOMetadata.CAR_CAR_ITEM_OTO.CORRECTED_ACTUAL_STOCK_ARRIVAL_DATE,
				metadata.correctedActualStockArrivalDate);
		fieldProjectionMap.put(BCcgTOMetadata.CAR_CAR_ITEM_OTO.CURRENT_STOCK_ARRIVAL_DATE, metadata.currentStockArrivalDate);
		fieldProjectionMap.put(BCcgTOMetadata.CAR_CAR_ITEM_OTO.PLANNED_CUSTOMER_DELIVERY_DATE, metadata.plannedCustomerDeliveryDate);
		fieldProjectionMap.put(BCcgTOMetadata.CAR_CAR_ITEM_OTO.CALCULATED_CUSTOMER_DELIVERY_DATE, metadata.calculatedCustomerDeliveryDate);
		fieldProjectionMap.put(BCcgTOMetadata.CAR_CAR_ITEM_OTO.EXPECTED_CUSTOMER_DELIVERY_DATE, metadata.expectedCustomerDeliveryDate);
		fieldProjectionMap.put(BCcgTOMetadata.CAR_CAR_ITEM_OTO.REPORTED_CUSTOMER_DELIVERY_DATE, metadata.reportedCustomerDeliveryDate);
		fieldProjectionMap.put(BCcgTOMetadata.CAR_CAR_ITEM_OTO.ACTUAL_CUSTOMER_DELIVERY_DATE, metadata.actualCustomerDeliveryDate);
		fieldProjectionMap.put(BCcgTOMetadata.CAR_CAR_ITEM_OTO.CURRENT_CUSTOMER_DELIVERY_DATE, metadata.currentCustomerDeliveryDate);

		return fieldProjectionMap;
	}

	@Override
	protected ComparableExpression<BCcDataId> getIdProjection() {
		return metadata.carId;
	}

	/**
	 * @return car id metadata
	 */
	public ComparableExpression<BCcDataId> getCarIdExpression() {
		return getIdProjection();
	}

	@Override
	protected Map<Expression<?>, BCiFilterFieldBuilder<Predicate, ? extends Expression<?>, ?>> createCustomFilterBuilderMap(
			BCcDataId aTransactionId) {

		Map<Expression<?>, BCiFilterFieldBuilder<Predicate, ? extends Expression<?>, ?>> filterFieldBuilderMap = new HashMap<>(1);

		filterFieldBuilderMap.put(
				isSelectedMetadata,
				new BCcCarSelectionFieldBuilder(metadata.carId, aTransactionId));

		return filterFieldBuilderMap;
	}

	private static final class BCcCarSelectionFieldBuilder extends BCcCommonSelectionFilterFieldBuilder<BCcDataId> {

		private final BCcgDataIdMetadata carIdMetadata;

		/**
		 * Constructs {@link BCcCarSelectionFieldBuilder}
		 *
		 * @param aCarIdMetadata car identifier metadata
		 * @param aTransactionId the identifier of the transaction
		 */
		private BCcCarSelectionFieldBuilder(BCcgDataIdMetadata aCarIdMetadata, BCcDataId aTransactionId) {
			super(aTransactionId);
			carIdMetadata = aCarIdMetadata;
		}

		@Override
		protected HibernateQuery<BCcDataId> createTransactionQuery(BCcDataId aTransactionId) {
			BCcgCarSelectionTransactionEOMetadata carSelectionTransactionMetadata = BCcgCarSelectionTransactionEOMetadata.carSelectionTransaction;
			HibernateQuery<BCcDataId> subQuery = BCsQueryDslFactory.createDetachedQueryFrom(carSelectionTransactionMetadata);

			subQuery.select(carSelectionTransactionMetadata.carSelectionTransactionId);

			subQuery.where(carSelectionTransactionMetadata.car.carId.eq(carIdMetadata));
			subQuery.where(carSelectionTransactionMetadata.transaction.transactionId.eq(aTransactionId));

			return subQuery;
		}

	}
}
