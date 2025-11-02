package com.bcpraha.prj.psafs.dal.dao.protocol;

import java.util.HashMap;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.querydsl.query.BCcQueryBuilder;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.common.to.protocol.BCcgdProtocolHistoryItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.BCiProtocolHistoryItemOTO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolHistoryForGridEOMetadata;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcProtocolHistoryForGridQueryBuilder}
 * </p>
 * <p>
 * Description: protocol history for grid query builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 5/20/2021 9:27 AM
 */
public class BCcProtocolHistoryForGridQueryBuilder extends BCcQueryBuilder<BCiProtocolHistoryItemOTO> {

	private BCcgProtocolHistoryForGridEOMetadata metadata;

	private final BCcDataId protocolId;

	/**
	 * @param aProtocolId Identifier of the protocol
	 */
	public BCcProtocolHistoryForGridQueryBuilder(BCcDataId aProtocolId) {
		protocolId = aProtocolId;
	}

	@Override
	protected void initBuilder(String aQueryBuilderAlias) {
		String entityAlias = resolveEntityAlias("phfg", aQueryBuilderAlias);
		metadata = new BCcgProtocolHistoryForGridEOMetadata(entityAlias);
	}

	@Override
	protected HibernateQuery<BCiProtocolHistoryItemOTO> createQuery(BCcDataId aTransactionId) {
		HibernateQuery<BCiProtocolHistoryItemOTO> query = BCsQueryDslFactory.createDetachedQueryFrom(metadata);

		if (protocolId != null) {
			query.where(metadata.protocolId.eq(protocolId));
		}

		return query;
	}

	@Override
	protected void addSingleItemPredicate(HibernateQuery<BCiProtocolHistoryItemOTO> aQuery, BCcDataId aItemId) {
		throw new UnsupportedOperationException("Method addSingleItemPredicate not supported.");
	}

	@Override
	protected Class<? extends BCiProtocolHistoryItemOTO> getResultTypeClass() {
		return BCcgdProtocolHistoryItemOTO.class;
	}

	/**
	 * @return the query builder metadata
	 */
	public BCcgProtocolHistoryForGridEOMetadata getMetadata() {
		return metadata;
	}

	@Override
	protected Map<String, Expression<?>> getFieldProjectionMap() {

		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>(15);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_PROTOCOL_HISTORY_ITEM_OTO.PROTOCOL_HISTORY_IDENT,
				metadata.protocolHistoryIdent);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_PROTOCOL_HISTORY_ITEM_OTO.PROTOCOL_ID,
				metadata.protocolId);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_PROTOCOL_HISTORY_ITEM_OTO.CHANGE_TYPE,
				metadata.changeType);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_PROTOCOL_HISTORY_ITEM_OTO.CHANGED_BY_USER_NAME,
				metadata.changedByUserName);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_PROTOCOL_HISTORY_ITEM_OTO.CHANGED_AT,
				metadata.changedAt);

		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_PROTOCOL_HISTORY_ITEM_OTO.PROTOCOL_OWNER_USER_NAME,
				metadata.protocolOwnerUserName);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_PROTOCOL_HISTORY_ITEM_OTO.PROTOCOL_VALID_SINCE,
				metadata.protocolValidSince);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_PROTOCOL_HISTORY_ITEM_OTO.PROTOCOL_VALID_UNTIL,
				metadata.protocolValidUntil);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_PROTOCOL_HISTORY_ITEM_OTO.PROMO_CODES,
				metadata.promoCodes);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_PROTOCOL_HISTORY_ITEM_OTO.PROTOCOL_STATE,
				metadata.protocolState);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_PROTOCOL_HISTORY_ITEM_OTO.PROTOCOL_FINANCING_TYPE,
				metadata.protocolFinancingType);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_PROTOCOL_HISTORY_ITEM_OTO.SENT_TO_CUSTOMER,
				metadata.isSentToCustomer);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_PROTOCOL_HISTORY_ITEM_OTO.SIGNED,
				metadata.isSigned);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_PROTOCOL_HISTORY_ITEM_OTO.COMMENT,
				metadata.comment);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_PROTOCOL_HISTORY_ITEM_OTO.CONFIDENTIAL,
				metadata.isConfidential);

		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_PROTOCOL_HISTORY_ITEM_OTO.PROTOCOL_REQUEST_ID,
				metadata.protocolRequestId);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_PROTOCOL_HISTORY_ITEM_OTO.PROTOCOL_REQUEST_CODE,
				metadata.protocolRequestCode);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_PROTOCOL_HISTORY_ITEM_OTO.PROTOCOL_REQUEST_TYPE,
				metadata.protocolRequestType);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_PROTOCOL_HISTORY_ITEM_OTO.PROTOCOL_REQUEST_STATE,
				metadata.protocolRequestState);

		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_PROTOCOL_HISTORY_ITEM_OTO.FINANCIAL_APPROVAL_ID,
				metadata.financialApprovalId);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_PROTOCOL_HISTORY_ITEM_OTO.FINANCIAL_APPROVAL_CODE,
				metadata.financialApprovalCode);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_PROTOCOL_HISTORY_ITEM_OTO.FINANCIAL_APPROVAL_STATE,
				metadata.financialApprovalState);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_PROTOCOL_HISTORY_ITEM_OTO.FINANCIAL_APPROVAL_CANCELLATION_REASON,
				metadata.financialApprovalCancellationReason);

		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_PROTOCOL_HISTORY_ITEM_OTO.CAR_MODEL_CODE,
				metadata.carModelCode);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_PROTOCOL_HISTORY_ITEM_OTO.CAR_MODEL_NAME,
				metadata.carModelName);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_PROTOCOL_HISTORY_ITEM_OTO.PROTOCOL_CAR_MODEL_VALID_SINCE,
				metadata.protocolCarModelValidSince);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_PROTOCOL_HISTORY_ITEM_OTO.PROTOCOL_CAR_MODEL_VALID_UNTIL,
				metadata.protocolCarModelValidUntil);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_PROTOCOL_HISTORY_ITEM_OTO.TRANSFORM_TYPE,
				metadata.transformType);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_PROTOCOL_HISTORY_ITEM_OTO.CAR_COUNT,
				metadata.carCount);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_PROTOCOL_HISTORY_ITEM_OTO.DISCOUNT,
				metadata.discount);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_PROTOCOL_HISTORY_ITEM_OTO.DEALER_REST_MARGIN,
				metadata.dealerRestMargin);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_PROTOCOL_HISTORY_ITEM_OTO.DEALER_REST_MARGIN_AMOUNT,
				metadata.dealerRestMarginAmount);

		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_PROTOCOL_HISTORY_ITEM_OTO.DEALER_ACCESS_TYPE,
				metadata.dealerAccessType);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_PROTOCOL_HISTORY_ITEM_OTO.DEALER_ID,
				metadata.dealerId);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_PROTOCOL_HISTORY_ITEM_OTO.DEALER_NUMBER,
				metadata.dealerNumber);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_PROTOCOL_HISTORY_ITEM_OTO.DEALER_NAME,
				metadata.dealerName);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_PROTOCOL_HISTORY_ITEM_OTO.PROTOCOL_DEALER_VALID_SINCE,
				metadata.protocolDealerValidSince);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_PROTOCOL_HISTORY_ITEM_OTO.PROTOCOL_DEALER_VALID_UNTIL,
				metadata.protocolDealerValidUntil);

		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_PROTOCOL_HISTORY_ITEM_OTO.CUSTOMER_ID,
				metadata.customerId);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_PROTOCOL_HISTORY_ITEM_OTO.CUSTOMER_NATIONAL_IDENT,
				metadata.customerNationalIdent);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_PROTOCOL_HISTORY_ITEM_OTO.CUSTOMER_LEGAL_NAME,
				metadata.customerLegalName);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_PROTOCOL_HISTORY_ITEM_OTO.PROTOCOL_LEASER_VALID_SINCE,
				metadata.protocolLeaserValidSince);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_PROTOCOL_HISTORY_ITEM_OTO.PROTOCOL_LEASER_VALID_UNTIL,
				metadata.protocolLeaserValidUntil);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_PROTOCOL_HISTORY_ITEM_OTO.BENEFIT_NAME,
				metadata.benefitName);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_PROTOCOL_HISTORY_ITEM_OTO.BENEFIT_DESCRIPTION,
				metadata.benefitDescription);

		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_PROTOCOL_HISTORY_ITEM_OTO.DELETED,
				metadata.isDeleted);

		return fieldProjectionMap;
	}

	@Override
	protected ComparableExpression<BCcDataId> getIdentProjection() {
		throw new UnsupportedOperationException("Method getIdentProjection not supported.");
	}

	@Override
	protected void addDefaultOrder(HibernateQuery<BCiProtocolHistoryItemOTO> aQuery) {
		aQuery.orderBy(metadata.protocolHistoryIdent.asc());
	}
}
