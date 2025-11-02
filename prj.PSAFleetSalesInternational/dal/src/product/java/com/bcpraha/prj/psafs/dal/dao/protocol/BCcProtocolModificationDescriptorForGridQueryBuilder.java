package com.bcpraha.prj.psafs.dal.dao.protocol;

import java.util.HashMap;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.querydsl.query.BCcQueryBuilder;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.common.to.protocol.massoperation.BCcgdProtocolModificationDescriptorItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.massoperation.BCiProtocolModificationDescriptorItemOTO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolModificationDescriptorForGridEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolModificationDescriptorTransactionEOMetadata;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.dsl.CaseBuilder;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.core.types.dsl.Expressions;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcProtocolModificationDescriptorForGridQueryBuilder}
 * </p>
 * <p>
 * Description: Protocol modification descriptor for grid query builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 22.04.2024 11:05
 */
public class BCcProtocolModificationDescriptorForGridQueryBuilder extends BCcQueryBuilder<BCiProtocolModificationDescriptorItemOTO> {

	private final BCcDataId protocolMassOperationId;

	private BCcgProtocolModificationDescriptorForGridEOMetadata metadata;
	private BCcgProtocolModificationDescriptorTransactionEOMetadata transactionMetadata;

	/**
	 * Constructs {@link BCcProtocolModificationDescriptorForGridQueryBuilder}
	 *
	 * @param aProtocolMassOperationId protocol mass operation ID
	 */
	public BCcProtocolModificationDescriptorForGridQueryBuilder(BCcDataId aProtocolMassOperationId) {
		protocolMassOperationId = aProtocolMassOperationId;
	}

	@Override
	protected void initBuilder(String aQueryBuilderAlias) {
		super.initBuilder(aQueryBuilderAlias);
		String entityAlias = resolveEntityAlias("pmdfgqb", aQueryBuilderAlias);
		metadata = new BCcgProtocolModificationDescriptorForGridEOMetadata(entityAlias);
		transactionMetadata = null;
	}

	@Override
	protected HibernateQuery<BCiProtocolModificationDescriptorItemOTO> createQuery(BCcDataId aTransactionId) {
		HibernateQuery<BCiProtocolModificationDescriptorItemOTO> query = BCsQueryDslFactory.createDetachedQueryFrom(metadata);

		if (aTransactionId != null) {
			transactionMetadata = BCcgProtocolModificationDescriptorTransactionEOMetadata.protocolModificationDescriptorTransaction;
			query.leftJoin(transactionMetadata).on(
					Expressions.allOf(
							metadata.protocolModificationDescriptorId.eq(transactionMetadata.protocolModificationDescriptor.protocolModificationDescriptorId),
							transactionMetadata.transaction.transactionId.eq(aTransactionId)));
		}

		if (protocolMassOperationId != null) {
			query.where(metadata.protocolMassOperationId.eq(protocolMassOperationId));
		}

		return query;
	}

	@Override
	protected void addSingleItemPredicate(
			HibernateQuery<BCiProtocolModificationDescriptorItemOTO> aQuery,
			BCcDataId aItemId) {

		aQuery.where(metadata.protocolModificationDescriptorId.eq(aItemId));
	}

	@Override
	protected Class<? extends BCiProtocolModificationDescriptorItemOTO> getResultTypeClass() {
		return BCcgdProtocolModificationDescriptorItemOTO.class;
	}

	@Override
	protected Map<String, Expression<?>> getFieldProjectionMap() {
		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>();

		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MODIFICATION_DESCRIPTOR_ITEM_OTO.PROTOCOL_MODIFICATION_DESCRIPTOR_ID,
				metadata.protocolModificationDescriptorId);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MODIFICATION_DESCRIPTOR_ITEM_OTO.MARKET_NAME,
				metadata.marketName);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MODIFICATION_DESCRIPTOR_ITEM_OTO.MANDANT,
				metadata.mandant);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MODIFICATION_DESCRIPTOR_ITEM_OTO.CUSTOMER_ID,
				metadata.customerId);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MODIFICATION_DESCRIPTOR_ITEM_OTO.CUSTOMER_CODE,
				metadata.customerCode);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MODIFICATION_DESCRIPTOR_ITEM_OTO.CUSTOMER_NATIONAL_IDENT,
				metadata.customerNationalIdent);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MODIFICATION_DESCRIPTOR_ITEM_OTO.CUSTOMER_LEGAL_NAME,
				metadata.customerLegalName);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MODIFICATION_DESCRIPTOR_ITEM_OTO.PROTOCOL_ID,
				metadata.protocolId);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MODIFICATION_DESCRIPTOR_ITEM_OTO.PROTOCOL_CODE,
				metadata.protocolCode);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MODIFICATION_DESCRIPTOR_ITEM_OTO.PROTOCOL_TYPE_NAME,
				metadata.protocolTypeName);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MODIFICATION_DESCRIPTOR_ITEM_OTO.PROTOCOL_LEVEL,
				metadata.protocolLevel);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MODIFICATION_DESCRIPTOR_ITEM_OTO.PROTOCOL_SALES_TYPE,
				metadata.protocolSalesType);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MODIFICATION_DESCRIPTOR_ITEM_OTO.PROMO_CODES,
				metadata.promoCodes);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MODIFICATION_DESCRIPTOR_ITEM_OTO.VALID_SINCE,
				metadata.validSince);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MODIFICATION_DESCRIPTOR_ITEM_OTO.VALID_UNTIL,
				metadata.validUntil);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MODIFICATION_DESCRIPTOR_ITEM_OTO.PROTOCOL_STATE,
				metadata.protocolState);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MODIFICATION_DESCRIPTOR_ITEM_OTO.IS_FINANCIAL_APPROVAL,
				metadata.isFinancialApproval);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MODIFICATION_DESCRIPTOR_ITEM_OTO.IS_PROFITABILITY_STUDY,
				metadata.isProfitabilityStudy);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MODIFICATION_DESCRIPTOR_ITEM_OTO.ESTIMATED_RBCV_PERCENTAGE,
				metadata.estimatedRbcvPercentage);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MODIFICATION_DESCRIPTOR_ITEM_OTO.ADDED_BY_USER_NAME,
				metadata.addedByUserName);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MODIFICATION_DESCRIPTOR_ITEM_OTO.ADDED_AT,
				metadata.addedAt);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MODIFICATION_DESCRIPTOR_ITEM_OTO.PROTOCOL_VALIDITY_CHANGE_TYPE,
				metadata.protocolValidityChangeType);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MODIFICATION_DESCRIPTOR_ITEM_OTO.IS_CAR_MODEL_OVERLAPPING,
				metadata.isCarModelOverlapping);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MODIFICATION_DESCRIPTOR_ITEM_OTO.DATA_CONSISTENCY_STATE,
				metadata.dataConsistencyState);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MODIFICATION_DESCRIPTOR_ITEM_OTO.PROTOCOL_UP_TO_DATE,
				metadata.isProtocolUpToDate);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MODIFICATION_DESCRIPTOR_ITEM_OTO.MESSAGE,
				metadata.isMessage);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MODIFICATION_DESCRIPTOR_ITEM_OTO.EXECUTION_STATE,
				metadata.executionState);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MODIFICATION_DESCRIPTOR_ITEM_OTO.IS_SELECTED,
				transactionMetadata == null
						? Expressions.asBoolean(false)
						: new CaseBuilder()
								.when(transactionMetadata.isNull())
								.then(false)
								.otherwise(transactionMetadata.isSelected));

		return fieldProjectionMap;
	}

	@Override
	protected ComparableExpression<?> getIdentProjection() {
		return metadata.protocolModificationDescriptorId;
	}

	/**
	 * @return the metadata
	 */
	public BCcgProtocolModificationDescriptorForGridEOMetadata getMetadata() {
		return metadata;
	}
}
