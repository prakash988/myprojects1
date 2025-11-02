package com.bcpraha.prj.psafs.dal.dao.protocol;

import java.util.HashMap;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.querydsl.query.BCcQueryBuilder;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.prj.psafs.bl.common.system.BCiMarketMandantCondition;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.common.to.protocol.accounting.BCcgdProtocolAccountingDefinitionFlatItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.accounting.BCiProtocolAccountingDefinitionFlatItemOTO;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolAccountingDefinitionForGridEOMetadata;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcProtocolAccountingDefinitionForGridQueryBuilder}
 * </p>
 * <p>
 * Description: Protocol accounting definition for grid query builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 19.05.2023 9:58
 */
public class BCcProtocolAccountingDefinitionForGridQueryBuilder extends BCcQueryBuilder<BCiProtocolAccountingDefinitionFlatItemOTO> {

	private final BCiMarketMandantCondition marketMandantCondition;
	private BCcgProtocolAccountingDefinitionForGridEOMetadata metadata;

	/**
	 * @param aMarketMandantCondition market mandant condition
	 */
	public BCcProtocolAccountingDefinitionForGridQueryBuilder(BCiMarketMandantCondition aMarketMandantCondition) {
		marketMandantCondition = aMarketMandantCondition;
	}

	@Override
	protected void initBuilder(String aQueryBuilderAlias) {
		super.initBuilder(aQueryBuilderAlias);
		String entityAlias = resolveEntityAlias("padfg", aQueryBuilderAlias);
		metadata = new BCcgProtocolAccountingDefinitionForGridEOMetadata(entityAlias);
	}

	@Override
	protected HibernateQuery<BCiProtocolAccountingDefinitionFlatItemOTO> createQuery(BCcDataId aDataId) {
		HibernateQuery<BCiProtocolAccountingDefinitionFlatItemOTO> query = BCsQueryDslFactory.createDetachedQueryFrom(metadata);

		BCsCommonDaoUtils.appendMarketMandantCondition(
				query,
				marketMandantCondition,
				metadata.marketId,
				metadata.mandantId,
				metadata.marketMandantId);

		return query;
	}

	@Override
	protected void addSingleItemPredicate(
			HibernateQuery<BCiProtocolAccountingDefinitionFlatItemOTO> aQuery,
			BCcDataId aDataId) {
		throw new UnsupportedOperationException("Unsupported operation");
	}

	@Override
	protected Class<? extends BCiProtocolAccountingDefinitionFlatItemOTO> getResultTypeClass() {
		return BCcgdProtocolAccountingDefinitionFlatItemOTO.class;
	}

	/**
	 * @return the query builder metadata
	 */
	public BCcgProtocolAccountingDefinitionForGridEOMetadata getMetadata() {
		return metadata;
	}

	@Override
	protected Map<String, Expression<?>> getFieldProjectionMap() {

		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>();

		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_ACCOUNTING_PROTOCOL_ACCOUNTING_DEFINITION_FLAT_ITEM_OTO.PROTOCOL_ACCOUNTING_DEFINITION_IDENT,
				metadata.protocolAccountingDefinitionIdent);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_ACCOUNTING_PROTOCOL_ACCOUNTING_DEFINITION_FLAT_ITEM_OTO.PROTOCOL_ACCOUNTING_DEFINITION_ID,
				metadata.protocolAccountingDefinitionId);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_ACCOUNTING_PROTOCOL_ACCOUNTING_DEFINITION_FLAT_ITEM_OTO.MARKET_NAME,
				metadata.marketName);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_ACCOUNTING_PROTOCOL_ACCOUNTING_DEFINITION_FLAT_ITEM_OTO.MANDANT,
				metadata.mandant);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_ACCOUNTING_PROTOCOL_ACCOUNTING_DEFINITION_FLAT_ITEM_OTO.PROMO_CODE_ID,
				metadata.promoCodeId);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_ACCOUNTING_PROTOCOL_ACCOUNTING_DEFINITION_FLAT_ITEM_OTO.PROMO_CODE,
				metadata.promoCode);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_ACCOUNTING_PROTOCOL_ACCOUNTING_DEFINITION_FLAT_ITEM_OTO.SUB_SUB_CHANNEL_ID,
				metadata.subSubChannelId);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_ACCOUNTING_PROTOCOL_ACCOUNTING_DEFINITION_FLAT_ITEM_OTO.SUB_SUB_CHANNEL_NAME,
				metadata.subSubChannelName);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_ACCOUNTING_PROTOCOL_ACCOUNTING_DEFINITION_FLAT_ITEM_OTO.OPE_CODE,
				metadata.opeCode);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_ACCOUNTING_PROTOCOL_ACCOUNTING_DEFINITION_FLAT_ITEM_OTO.EOTP_CODE,
				metadata.eotpCode);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_ACCOUNTING_PROTOCOL_ACCOUNTING_DEFINITION_FLAT_ITEM_OTO.VALID_SINCE,
				metadata.validSince);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_ACCOUNTING_PROTOCOL_ACCOUNTING_DEFINITION_FLAT_ITEM_OTO.VALID_UNTIL,
				metadata.validUntil);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_ACCOUNTING_PROTOCOL_ACCOUNTING_DEFINITION_FLAT_ITEM_OTO.STATE,
				metadata.state);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_ACCOUNTING_PROTOCOL_ACCOUNTING_DEFINITION_FLAT_ITEM_OTO.INCONSISTENT,
				metadata.isInconsistent);

		return fieldProjectionMap;
	}

	@Override
	protected ComparableExpression<BCcDataId> getIdentProjection() {
		return metadata.protocolAccountingDefinitionId;
	}

	@Override
	protected void addDefaultOrder(HibernateQuery<BCiProtocolAccountingDefinitionFlatItemOTO> aQuery) {
		aQuery.orderBy(metadata.protocolAccountingDefinitionId.asc());
	}
}
