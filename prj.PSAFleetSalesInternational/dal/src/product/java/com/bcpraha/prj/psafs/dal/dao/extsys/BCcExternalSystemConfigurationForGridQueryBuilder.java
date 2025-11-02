package com.bcpraha.prj.psafs.dal.dao.extsys;

import java.util.HashMap;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.querydsl.query.BCcQueryBuilder;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.prj.psafs.bl.common.system.BCiMarketMandantCondition;
import com.bcpraha.prj.psafs.bl.common.to.admin.system.BCcgdExternalSystemConfigurationItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.admin.system.BCiExternalSystemConfigurationItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcgExternalSystemConfigurationEOMetadata;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcExternalSystemConfigurationForGridQueryBuilder}
 * </p>
 * <p>
 * Description: external system configuration for grid query builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 04.11.2022 9:20
 */
public class BCcExternalSystemConfigurationForGridQueryBuilder extends BCcQueryBuilder<BCiExternalSystemConfigurationItemOTO> {

	private BCcgExternalSystemConfigurationEOMetadata metadata;

	private final BCiMarketMandantCondition marketMandantCondition;
	private final BCcDataId marketId;

	/**
	 * Constructs {@link BCcExternalSystemConfigurationForGridQueryBuilder}.
	 *
	 * @param aMarketMandantCondition market mandant condition
	 * @param aMarketId market ID
	 */
	public BCcExternalSystemConfigurationForGridQueryBuilder(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCcDataId aMarketId) {
		marketMandantCondition = aMarketMandantCondition;
		marketId = aMarketId;
	}

	@Override
	protected void initBuilder(String aQueryBuilderAlias) {
		super.initBuilder(aQueryBuilderAlias);

		String externalSystemConfigurationAlias = resolveEntityAlias("escqb", aQueryBuilderAlias);
		metadata = new BCcgExternalSystemConfigurationEOMetadata(externalSystemConfigurationAlias);
	}

	@Override
	protected HibernateQuery<BCiExternalSystemConfigurationItemOTO> createQuery(BCcDataId aTransactionId) {
		HibernateQuery<BCiExternalSystemConfigurationItemOTO> query = BCsQueryDslFactory.createDetachedQueryFrom(metadata);

		BCsCommonDaoUtils.appendMarketMandantCondition(
				query,
				marketMandantCondition,
				metadata.marketMandant,
				null);

		if (marketId != null) {
			query.where(metadata.marketMandant.market.marketId.eq(marketId));
		}

		return query;
	}

	@Override
	protected void addSingleItemPredicate(HibernateQuery<BCiExternalSystemConfigurationItemOTO> aQuery, BCcDataId aItemId) {
		aQuery.where(metadata.externalSystemConfigurationId.eq(aItemId));
	}

	@Override
	protected Class<? extends BCiExternalSystemConfigurationItemOTO> getResultTypeClass() {
		return BCcgdExternalSystemConfigurationItemOTO.class;
	}

	@Override
	protected Map<String, Expression<?>> getFieldProjectionMap() {
		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>();

		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_SYSTEM_EXTERNAL_SYSTEM_CONFIGURATION_ITEM_OTO.EXTERNAL_SYSTEM_CONFIGURATION_ID,
				metadata.externalSystemConfigurationId);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_SYSTEM_EXTERNAL_SYSTEM_CONFIGURATION_ITEM_OTO.MARKET_NAME,
				metadata.marketMandant.market.marketName);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_SYSTEM_EXTERNAL_SYSTEM_CONFIGURATION_ITEM_OTO.MANDANT,
				metadata.marketMandant.mandant.mandant);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_SYSTEM_EXTERNAL_SYSTEM_CONFIGURATION_ITEM_OTO.EXTERNAL_SYSTEM_CODE,
				metadata.externalSystem.externalSystemCode);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_SYSTEM_EXTERNAL_SYSTEM_CONFIGURATION_ITEM_OTO.EXTERNAL_SYSTEM_NAME,
				metadata.externalSystem.externalSystemName);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_SYSTEM_EXTERNAL_SYSTEM_CONFIGURATION_ITEM_OTO.EXTERNAL_MARKET_CODE,
				metadata.externalMarketCode);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_SYSTEM_EXTERNAL_SYSTEM_CONFIGURATION_ITEM_OTO.EXTERNAL_MANDANT_CODE,
				metadata.externalMandantCode);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_SYSTEM_EXTERNAL_SYSTEM_CONFIGURATION_ITEM_OTO.EXTERNAL_MANDANT_SUBSIDIARY_CODE,
				metadata.externalMandantSubsidiaryCode);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_SYSTEM_EXTERNAL_SYSTEM_CONFIGURATION_ITEM_OTO.EXTERNAL_SYSTEM_SUPPORTED,
				metadata.isExternalSystemSupported);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_SYSTEM_EXTERNAL_SYSTEM_CONFIGURATION_ITEM_OTO.IMPORT_SUPPORTED,
				metadata.isImportSupported);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_SYSTEM_EXTERNAL_SYSTEM_CONFIGURATION_ITEM_OTO.EXPORT_SUPPORTED,
				metadata.isExportSupported);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_SYSTEM_EXTERNAL_SYSTEM_CONFIGURATION_ITEM_OTO.EXPORT_PROCESSING_SUPPORTED,
				metadata.isExportProcessingSupported);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_SYSTEM_EXTERNAL_SYSTEM_CONFIGURATION_ITEM_OTO.EXPORT_FILE_NAME_PATTERN,
				metadata.exportFileNamePattern);

		return fieldProjectionMap;
	}

	@Override
	protected ComparableExpression<BCcDataId> getIdentProjection() {
		return metadata.externalSystemConfigurationId;
	}
}
