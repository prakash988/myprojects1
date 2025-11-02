package com.bcpraha.prj.psafs.dal.dao.protocol;

import java.util.HashMap;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.querydsl.query.BCcQueryBuilder;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.prj.psafs.bl.common.system.BCiMarketMandantCondition;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.common.to.protocol.massoperation.BCcgdAvailableProtocolMassModificationProtocolFlatItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.massoperation.BCiAvailableProtocolMassModificationProtocolFlatItemOTO;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgAvailableProtocolMassModificationProtocolForGridEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolModificationDescriptorEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolModificationDescriptorTransactionEOMetadata;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.dsl.CaseBuilder;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.core.types.dsl.Expressions;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcAvailableProtocolMassModificationProtocolForGridQueryBuilder}
 * </p>
 * <p>
 * Description: Available Protocol Mass Modification Protocol For Grid Query Builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 25.04.2024 12:53
 */
public class BCcAvailableProtocolMassModificationProtocolForGridQueryBuilder
		extends BCcQueryBuilder<BCiAvailableProtocolMassModificationProtocolFlatItemOTO> {

	private final BCiMarketMandantCondition marketMandantCondition;
	private final BCcDataId marketId;
	private final BCcDataId protocolTypeId;
	private final BCcDataId protocolMassOperationId;

	private BCcgAvailableProtocolMassModificationProtocolForGridEOMetadata metadata;
	private BCcgProtocolModificationDescriptorTransactionEOMetadata transactionMetadata;

	/**
	 * @param aMarketMandantCondition market mandant condition
	 * @param aMarketId market id
	 * @param aProtocolTypeId protocol type id
	 * @param aProtocolMassOperationId protocol mass operation id
	 */
	public BCcAvailableProtocolMassModificationProtocolForGridQueryBuilder(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCcDataId aMarketId, BCcDataId aProtocolTypeId, BCcDataId aProtocolMassOperationId) {
		marketMandantCondition = aMarketMandantCondition;
		protocolMassOperationId = aProtocolMassOperationId;
		marketId = aMarketId;
		protocolTypeId = aProtocolTypeId;
	}

	@Override
	protected void initBuilder(String aQueryBuilderAlias) {
		super.initBuilder(aQueryBuilderAlias);
		String entityAlias = resolveEntityAlias("apmmpfgqb", aQueryBuilderAlias);
		metadata = new BCcgAvailableProtocolMassModificationProtocolForGridEOMetadata(entityAlias);
		transactionMetadata = null;
	}

	@Override
	protected HibernateQuery<BCiAvailableProtocolMassModificationProtocolFlatItemOTO> createQuery(BCcDataId aTransactionId) {

		HibernateQuery<BCiAvailableProtocolMassModificationProtocolFlatItemOTO> query = BCsQueryDslFactory.createDetachedQueryFrom(metadata);

		if (aTransactionId != null) {
			transactionMetadata = BCcgProtocolModificationDescriptorTransactionEOMetadata.protocolModificationDescriptorTransaction;
			query.leftJoin(transactionMetadata).on(
					Expressions.allOf(
							metadata.protocolId.eq(transactionMetadata.protocol.protocolId),
							transactionMetadata.transaction.transactionId.eq(aTransactionId)));
		}

		/* HPTASK simon.kohout 20.05.2024 11:23 maybe we should add more restrictions from BCiProtocolSecurityCondition */

		BCsCommonDaoUtils.appendMarketMandantCondition(
				query,
				marketMandantCondition,
				metadata.marketId,
				metadata.mandantId,
				metadata.marketMandantId);

		if (marketId != null) {
			query.where(metadata.marketId.eq(marketId));
		}
		if (protocolTypeId != null) {
			query.where(metadata.protocolTypeId.eq(protocolTypeId));
		}
		if (protocolMassOperationId != null) {

			BCcgProtocolModificationDescriptorEOMetadata protocolModificationDescriptorMetadata = BCcgProtocolModificationDescriptorEOMetadata.protocolModificationDescriptor;
			HibernateQuery<BCcgProtocolModificationDescriptorEOMetadata> subQuery = BCsQueryDslFactory.createDetachedQueryFrom(
					protocolModificationDescriptorMetadata);

			subQuery.where(protocolModificationDescriptorMetadata.protocolMassOperation.protocolMassOperationId.eq(protocolMassOperationId));
			subQuery.where(protocolModificationDescriptorMetadata.protocol.protocolId.eq(metadata.protocolId));
			query.where(subQuery.notExists());
		}

		return query;
	}

	@Override
	protected void addSingleItemPredicate(HibernateQuery<BCiAvailableProtocolMassModificationProtocolFlatItemOTO> aQuery, BCcDataId aItemId) {
		aQuery.where(metadata.protocolId.eq(aItemId));
	}

	@Override
	protected Class<? extends BCiAvailableProtocolMassModificationProtocolFlatItemOTO> getResultTypeClass() {
		return BCcgdAvailableProtocolMassModificationProtocolFlatItemOTO.class;
	}

	@Override
	protected Map<String, Expression<?>> getFieldProjectionMap() {

		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>();

		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_AVAILABLE_PROTOCOL_MASS_MODIFICATION_PROTOCOL_FLAT_ITEM_OTO.PROTOCOL_ID,
				metadata.protocolId);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_AVAILABLE_PROTOCOL_MASS_MODIFICATION_PROTOCOL_FLAT_ITEM_OTO.MANDANT,
				metadata.mandant);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_AVAILABLE_PROTOCOL_MASS_MODIFICATION_PROTOCOL_FLAT_ITEM_OTO.CONFIDENTIAL,
				metadata.isConfidential);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_AVAILABLE_PROTOCOL_MASS_MODIFICATION_PROTOCOL_FLAT_ITEM_OTO.CUSTOMER_ID,
				metadata.customerId);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_AVAILABLE_PROTOCOL_MASS_MODIFICATION_PROTOCOL_FLAT_ITEM_OTO.CUSTOMER_CODE,
				metadata.customerCode);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_AVAILABLE_PROTOCOL_MASS_MODIFICATION_PROTOCOL_FLAT_ITEM_OTO.CUSTOMER_NATIONAL_IDENT,
				metadata.customerNationalIdent);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_AVAILABLE_PROTOCOL_MASS_MODIFICATION_PROTOCOL_FLAT_ITEM_OTO.CUSTOMER_LEGAL_NAME,
				metadata.customerLegalName);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_AVAILABLE_PROTOCOL_MASS_MODIFICATION_PROTOCOL_FLAT_ITEM_OTO.PROTOCOL_CODE,
				metadata.protocolCode);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_AVAILABLE_PROTOCOL_MASS_MODIFICATION_PROTOCOL_FLAT_ITEM_OTO.PROTOCOL_TYPE_NAME,
				metadata.protocolTypeName);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_AVAILABLE_PROTOCOL_MASS_MODIFICATION_PROTOCOL_FLAT_ITEM_OTO.PROTOCOL_LEVEL,
				metadata.protocolLevel);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_AVAILABLE_PROTOCOL_MASS_MODIFICATION_PROTOCOL_FLAT_ITEM_OTO.PROTOCOL_SALES_TYPE,
				metadata.protocolSalesType);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_AVAILABLE_PROTOCOL_MASS_MODIFICATION_PROTOCOL_FLAT_ITEM_OTO.PROMO_CODES,
				metadata.promoCodes);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_AVAILABLE_PROTOCOL_MASS_MODIFICATION_PROTOCOL_FLAT_ITEM_OTO.OWNER_USER_NAME,
				metadata.ownerUserName);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_AVAILABLE_PROTOCOL_MASS_MODIFICATION_PROTOCOL_FLAT_ITEM_OTO.VALID_SINCE,
				metadata.validSince);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_AVAILABLE_PROTOCOL_MASS_MODIFICATION_PROTOCOL_FLAT_ITEM_OTO.VALID_UNTIL,
				metadata.validUntil);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_AVAILABLE_PROTOCOL_MASS_MODIFICATION_PROTOCOL_FLAT_ITEM_OTO.PROTOCOL_STATE,
				metadata.protocolState);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_AVAILABLE_PROTOCOL_MASS_MODIFICATION_PROTOCOL_FLAT_ITEM_OTO.CHANGED_BY_USER_NAME,
				metadata.changedByUserName);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_AVAILABLE_PROTOCOL_MASS_MODIFICATION_PROTOCOL_FLAT_ITEM_OTO.CHANGED_AT,
				metadata.changedAt);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_AVAILABLE_PROTOCOL_MASS_MODIFICATION_PROTOCOL_FLAT_ITEM_OTO.IS_SELECTED,
				transactionMetadata == null
						? Expressions.asBoolean(false)
						: new CaseBuilder()
								.when(transactionMetadata.isNull())
								.then(false)
								.otherwise(transactionMetadata.isSelected));
		/* USED_IN_OTHER_MASS_OPERATION is calculated in DAO method */
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_AVAILABLE_PROTOCOL_MASS_MODIFICATION_PROTOCOL_FLAT_ITEM_OTO.USED_IN_OTHER_OPEN_MASS_OPERATION,
				Expressions.asBoolean(false));

		return fieldProjectionMap;
	}

	@Override
	protected ComparableExpression<?> getIdentProjection() {
		return metadata.protocolId;
	}

	/**
	 * @return the metadata
	 */
	public BCcgAvailableProtocolMassModificationProtocolForGridEOMetadata getMetadata() {
		return metadata;
	}
}
