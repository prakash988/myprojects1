package com.bcpraha.prj.psafs.dal.dao.protocol;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.querydsl.query.BCcQueryBuilder;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryPredicateUtils;
import com.bcpraha.common.util.filter.builder.BCiFilterFieldBuilder;
import com.bcpraha.prj.psafs.bl.common.protocol.BCiProtocolRequestResponsibleUserCondition;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolLevel;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestType;
import com.bcpraha.prj.psafs.bl.common.system.BCiMarketMandantCondition;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.common.to.protocol.request.BCcgdProtocolRequestItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.request.BCiProtocolRequestItemOTO;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.psafs.dal.dao.system.BCcPaymentTermLeadTimeTypeNameFilterFieldBuilder;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolRequestForGridEOMetadata;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.core.types.dsl.StringExpression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcProtocolRequestForGridQueryBuilder}
 * </p>
 * <p>
 * Description: protocol request for grid query builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 12/18/2020 12:10 AM
 */
public class BCcProtocolRequestForGridQueryBuilder extends BCcQueryBuilder<BCiProtocolRequestItemOTO> {

	private final BCiMarketMandantCondition marketMandantCondition;
	private final BCiProtocolRequestResponsibleUserCondition protocolRequestResponsibleUserCondition;
	private final BCcDataId customerId;
	private final BCcDataId protocolId;
	private final Boolean isConfidential;
	private final BCnProtocolLevel protocolLevel;
	private final List<BCcDataId> dealerIdList;
	private final List<BCnProtocolRequestType> protocolRequestTypeList;

	private BCcgProtocolRequestForGridEOMetadata metadata;

	private StringExpression paymentTermLeadTimeTypeName;

	/**
	 * @param aMarketMandantCondition market mandant condition
	 * @param aProtocolRequestResponsibleUserCondition protocol request responsible user condition
	 * @param aCustomerId Identifier of the customer
	 * @param aProtocolId Identifier of the protocol
	 * @param aIsConfidential is confidential
	 * @param aProtocolLevel protocol level
	 * @param aDealerIdList List of identifiers of the dealer
	 * @param aProtocolRequestTypeList List of protocol request types
	 */
	public BCcProtocolRequestForGridQueryBuilder(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCiProtocolRequestResponsibleUserCondition aProtocolRequestResponsibleUserCondition,
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			Boolean aIsConfidential,
			BCnProtocolLevel aProtocolLevel,
			List<BCcDataId> aDealerIdList,
			List<BCnProtocolRequestType> aProtocolRequestTypeList) {
		marketMandantCondition = aMarketMandantCondition;
		protocolRequestResponsibleUserCondition = aProtocolRequestResponsibleUserCondition;
		customerId = aCustomerId;
		protocolId = aProtocolId;
		protocolLevel = aProtocolLevel;
		isConfidential = aIsConfidential;
		dealerIdList = aDealerIdList;
		protocolRequestTypeList = aProtocolRequestTypeList;
	}

	@Override
	protected void initBuilder(String aQueryBuilderAlias) {
		super.initBuilder(aQueryBuilderAlias);
		String entityAlias = resolveEntityAlias("prfgqb", aQueryBuilderAlias);
		metadata = new BCcgProtocolRequestForGridEOMetadata(entityAlias);
	}

	@Override
	protected HibernateQuery<BCiProtocolRequestItemOTO> createQuery(BCcDataId aTransactionId) {
		HibernateQuery<BCiProtocolRequestItemOTO> query = BCsQueryDslFactory.createDetachedQueryFrom(metadata);

		BCsCommonDaoUtils.appendMarketMandantCondition(
				query,
				marketMandantCondition,
				metadata.marketId,
				metadata.mandantId,
				metadata.marketMandantId);

		if (customerId != null) {
			query.where(metadata.customerId.eq(customerId));
		}

		if (protocolId != null) {
			query.where(metadata.protocolId.eq(protocolId));
		}

		if (isConfidential != null) {
			query.where(metadata.isConfidential.eq(isConfidential));
		}

		if (protocolLevel != null) {
			query.where(metadata.protocolLevel.eq(protocolLevel));
		}

		if (dealerIdList != null) {
			BCcgProtocolEOMetadata protocolMetadata = BCcgProtocolEOMetadata.protocol;
			query.join(protocolMetadata).on(metadata.protocolId.eq(protocolMetadata.protocolId));

			BooleanBuilder booleanBuilder = new BooleanBuilder();

			booleanBuilder.and(metadata.dealerId.in(dealerIdList, false));
			booleanBuilder.and(BCsProtocolDaoUtils.createProtocolDealerPredicate(
					dealerIdList,
					metadata.marketMandantId,
					protocolMetadata.protocolId,
					protocolMetadata.protocolDealerAccessType,
					false));

			query.where(booleanBuilder);
		}

		if (protocolRequestResponsibleUserCondition != null) {

			BCsProtocolDaoUtils.appendProtocolRequestResponsibleUserCondition(
					query,
					protocolRequestResponsibleUserCondition,
					metadata.marketId, metadata.responsibleUserId,
					metadata.ownerUserId,
					metadata.responsibleUserGroup);

		}

		if (protocolRequestTypeList != null) {
			query.where(BCsQueryPredicateUtils.createInPredicate(metadata.protocolRequestType, protocolRequestTypeList, false));
		}

		paymentTermLeadTimeTypeName = BCsCommonDaoUtils.createLocalizedValueExpression(
				query,
				metadata.paymentTermLeadTimeTypeResourceKeyId,
				"qb3",
				metadata.paymentTermLeadTimeTypeName);

		return query;
	}

	@Override
	protected void addSingleItemPredicate(HibernateQuery<BCiProtocolRequestItemOTO> aQuery, BCcDataId aItemId) {
		aQuery.where(metadata.protocolRequestId.eq(aItemId));
	}

	@Override
	protected Class<? extends BCiProtocolRequestItemOTO> getResultTypeClass() {
		return BCcgdProtocolRequestItemOTO.class;
	}

	@Override
	protected Map<String, Expression<?>> getFieldProjectionMap() {

		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>(16);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_ITEM_OTO.PROTOCOL_REQUEST_ID,
				metadata.protocolRequestId);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_ITEM_OTO.MARKET_NAME,
				metadata.marketName);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_ITEM_OTO.MANDANT,
				metadata.mandant);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_ITEM_OTO.PROTOCOL_REQUEST_CODE,
				metadata.protocolRequestCode);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_ITEM_OTO.PROTOCOL_REQUEST_TYPE,
				metadata.protocolRequestType);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_ITEM_OTO.PROTOCOL_ID,
				metadata.protocolId);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_ITEM_OTO.PROTOCOL_CODE,
				metadata.protocolCode);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_ITEM_OTO.PROTOCOL_TYPE_NAME,
				metadata.protocolTypeName);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_ITEM_OTO.PROTOCOL_LEVEL,
				metadata.protocolLevel);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_ITEM_OTO.PROTOCOL_SALES_TYPE,
				metadata.protocolSalesType);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_ITEM_OTO.CONFIDENTIAL,
				metadata.isConfidential);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_ITEM_OTO.PROMO_CODES,
				metadata.promoCodes);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_ITEM_OTO.PROMO_CODE_NAMES,
				metadata.promoCodeNames);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_ITEM_OTO.OWNER_USER_NAME,
				metadata.ownerUserName);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_ITEM_OTO.OWNER_AREA_NAME,
				metadata.ownerAreaName);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_ITEM_OTO.OWNER_AREA_TYPE,
				metadata.ownerAreaType);

		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_ITEM_OTO.CUSTOMER_ID,
				metadata.customerId);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_ITEM_OTO.CUSTOMER_CODE,
				metadata.customerCode);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_ITEM_OTO.CUSTOMER_NATIONAL_IDENT,
				metadata.customerNationalIdent);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_ITEM_OTO.CUSTOMER_LEGAL_NAME,
				metadata.customerLegalName);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_ITEM_OTO.PAYMENT_TERM_LEAD_TYPE_NAME,
				paymentTermLeadTimeTypeName);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_ITEM_OTO.PAYMENT_TERM_LEAD_TIME_IN_DAYS,
				metadata.paymentTermLeadTimeInDays);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_ITEM_OTO.DEALER_ID,
				metadata.dealerId);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_ITEM_OTO.DEALER_NUMBER,
				metadata.dealerNumber);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_ITEM_OTO.DEALER_NAME,
				metadata.dealerName);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_ITEM_OTO.CAR_MODEL_COUNT,
				metadata.carModelCount);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_ITEM_OTO.TOTAL_ANNUAL_DEMAND,
				metadata.totalAnnualDemand);

		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_ITEM_OTO.COMMENT,
				metadata.comment);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_ITEM_OTO.PROTOCOL_REQUEST_STATE,
				metadata.protocolRequestState);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_ITEM_OTO.PROCESSED,
				metadata.isProcessed);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_ITEM_OTO.PROTOCOL_FINANCING_TYPE,
				metadata.protocolFinancingType);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.CURRENT_PROFITABILITY_STUDY_STATE,
				metadata.currentProfitabilityStudyState);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_ITEM_OTO.CREATED_BY_USER_NAME,
				metadata.createdByUserName);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_ITEM_OTO.CREATED_AT,
				metadata.createdAt);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_ITEM_OTO.RESPONSIBLE_USER_NAME,
				metadata.responsibleUserName);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_ITEM_OTO.RESPONSIBLE_USER_GROUP,
				metadata.responsibleUserGroup);

		return fieldProjectionMap;
	}

	@Override
	protected ComparableExpression<BCcDataId> getIdentProjection() {
		return metadata.protocolRequestId;
	}

	@Override
	protected Map<Expression<?>, BCiFilterFieldBuilder<Predicate, ? extends Expression<?>, ?>> createCustomFilterBuilderMap(
			BCcDataId aTransactionId) {

		Map<Expression<?>, BCiFilterFieldBuilder<Predicate, ? extends Expression<?>, ?>> filterFieldBuilderMap = new HashMap<>();
		filterFieldBuilderMap.put(
				paymentTermLeadTimeTypeName,
				new BCcPaymentTermLeadTimeTypeNameFilterFieldBuilder(metadata.paymentTermLeadTimeTypeId));

		return filterFieldBuilderMap;
	}

	@Override
	protected void addDefaultOrder(HibernateQuery<BCiProtocolRequestItemOTO> aQuery) {
		aQuery.orderBy(metadata.protocolRequestId.asc());
	}
}
