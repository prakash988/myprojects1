package com.bcpraha.prj.psafs.dal.dao.protocol;

import java.util.HashMap;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.querydsl.query.BCcQueryBuilder;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.prj.psafs.bl.common.system.BCiMarketMandantCondition;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.common.to.protocol.massoperation.BCcgdProtocolCreationDescriptorItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.massoperation.BCiProtocolCreationDescriptorItemOTO;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolCreationDescriptorForGridEOMetadata;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcProtocolCreationDescriptorForGridQueryBuilder}
 * </p>
 * <p>
 * Description: Protocol creation descriptor for grid query builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 6/15/2023 1:10 PM
 */
public class BCcProtocolCreationDescriptorForGridQueryBuilder extends BCcQueryBuilder<BCiProtocolCreationDescriptorItemOTO> {

	private BCcgProtocolCreationDescriptorForGridEOMetadata metadata;

	private final BCiMarketMandantCondition marketMandantCondition;
	private final BCcDataId protocolMassOperationId;

	/**
	 * Constructs {@link BCcProtocolCreationDescriptorForGridQueryBuilder}
	 *
	 * @param aMarketMandantCondition market mandant condition
	 * @param aProtocolMassOperationId protocol mass operation id
	 */
	public BCcProtocolCreationDescriptorForGridQueryBuilder(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCcDataId aProtocolMassOperationId) {
		marketMandantCondition = aMarketMandantCondition;
		protocolMassOperationId = aProtocolMassOperationId;
	}

	@Override
	protected void initBuilder(String aQueryBuilderAlias) {
		super.initBuilder(aQueryBuilderAlias);

		String entityAlias = resolveEntityAlias("pcdfgqb", aQueryBuilderAlias);
		metadata = new BCcgProtocolCreationDescriptorForGridEOMetadata(entityAlias);
	}

	@Override
	protected HibernateQuery<BCiProtocolCreationDescriptorItemOTO> createQuery(BCcDataId aTransactionId) {
		HibernateQuery<BCiProtocolCreationDescriptorItemOTO> query = BCsQueryDslFactory.createDetachedQueryFrom(metadata);

		BCsCommonDaoUtils.appendMarketMandantCondition(
				query,
				marketMandantCondition,
				metadata.marketId,
				metadata.mandantId,
				metadata.marketMandantId);

		if (protocolMassOperationId != null) {
			query.where(metadata.protocolMassOperationId.eq(protocolMassOperationId));
		}

		return query;
	}

	@Override
	protected void addSingleItemPredicate(
			HibernateQuery<BCiProtocolCreationDescriptorItemOTO> aQuery,
			BCcDataId aItemId) {
		aQuery.where(metadata.protocolCreationDescriptorId.eq(aItemId));
	}

	@Override
	protected Class<? extends BCiProtocolCreationDescriptorItemOTO> getResultTypeClass() {
		return BCcgdProtocolCreationDescriptorItemOTO.class;
	}

	@Override
	protected Map<String, Expression<?>> getFieldProjectionMap() {
		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>();

		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_CREATION_DESCRIPTOR_ITEM_OTO.PROTOCOL_OPERATION_DESCRIPTOR_ID,
				metadata.protocolCreationDescriptorId);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_CREATION_DESCRIPTOR_ITEM_OTO.MARKET_NAME,
				metadata.marketName);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_CREATION_DESCRIPTOR_ITEM_OTO.MANDANT,
				metadata.mandant);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_CREATION_DESCRIPTOR_ITEM_OTO.PROTOCOL_MASS_OPERATION_ID,
				metadata.protocolMassOperationId);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_CREATION_DESCRIPTOR_ITEM_OTO.OPERATION_TYPE,
				metadata.operationType);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_CREATION_DESCRIPTOR_ITEM_OTO.DATA_CONSISTENCY_STATE,
				metadata.dataConsistencyState);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_CREATION_DESCRIPTOR_ITEM_OTO.CUSTOMER_ID,
				metadata.customerId);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_CREATION_DESCRIPTOR_ITEM_OTO.CUSTOMER_NATIONAL_IDENT,
				metadata.customerNationalIdent);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_CREATION_DESCRIPTOR_ITEM_OTO.CUSTOMER_NAME,
				metadata.customerName);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_CREATION_DESCRIPTOR_ITEM_OTO.PROTOCOL_ID,
				metadata.protocolId);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_CREATION_DESCRIPTOR_ITEM_OTO.PROTOCOL_CODE,
				metadata.protocolCode);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_CREATION_DESCRIPTOR_ITEM_OTO.PROTOCOL_VALID_SINCE,
				metadata.protocolValidSince);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_CREATION_DESCRIPTOR_ITEM_OTO.PROTOCOL_VALID_UNTIL,
				metadata.protocolValidUntil);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_CREATION_DESCRIPTOR_ITEM_OTO.PROTOCOL_STATE,
				metadata.protocolState);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_CREATION_DESCRIPTOR_ITEM_OTO.PROTOCOL_OWNER_AREA_NAME,
				metadata.protocolOwnerAreaName);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_CREATION_DESCRIPTOR_ITEM_OTO.PROTOCOL_TYPE_NAME,
				metadata.protocolTypeName);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_CREATION_DESCRIPTOR_ITEM_OTO.PROTOCOL_LEVEL,
				metadata.protocolLevel);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_CREATION_DESCRIPTOR_ITEM_OTO.PROTOCOL_SALES_TYPE,
				metadata.protocolSalesType);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_CREATION_DESCRIPTOR_ITEM_OTO.TCO_CODE,
				metadata.tcoCode);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_CREATION_DESCRIPTOR_ITEM_OTO.CASH_CCB_CODE,
				metadata.cashCcbCode);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_CREATION_DESCRIPTOR_ITEM_OTO.LEASER_CCB_CODE,
				metadata.leaserCcbCode);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_CREATION_DESCRIPTOR_ITEM_OTO.PROMO_CODES,
				metadata.promoCodes);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_CREATION_DESCRIPTOR_ITEM_OTO.PROTOCOL_DEALER_ACCESS_TYPE,
				metadata.protocolDealerAccessType);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_CREATION_DESCRIPTOR_ITEM_OTO.DEALER_NUMBERS,
				metadata.dealerNumbers);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_CREATION_DESCRIPTOR_ITEM_OTO.ADDED_BY_USER_NAME,
				metadata.addedByUserName);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_CREATION_DESCRIPTOR_ITEM_OTO.ADDED_AT,
				metadata.addedAt);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_CREATION_DESCRIPTOR_ITEM_OTO.LEASERS,
				metadata.leasers);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_CREATION_DESCRIPTOR_ITEM_OTO.MESSAGE,
				metadata.isMessage);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_CREATION_DESCRIPTOR_ITEM_OTO.EXECUTION_STATE,
				metadata.executionState);

		return fieldProjectionMap;
	}

	@Override
	protected ComparableExpression<BCcDataId> getIdentProjection() {
		return metadata.protocolCreationDescriptorId;
	}
}
