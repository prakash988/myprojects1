package com.bcpraha.prj.psafs.dal.dao.system;

import java.util.HashMap;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.querydsl.query.BCcQueryBuilder;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.prj.psafs.bl.common.system.BCiMarketMandantCondition;
import com.bcpraha.prj.psafs.bl.common.to.admin.system.BCcgdMarketMandantSystemConfigurationItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.admin.system.BCiMarketMandantSystemConfigurationItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.psafs.dal.eo.system.BCcgSystemConfigurationEOMetadata;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcMarketMandantSystemConfigurationForGridQueryBuilder}
 * </p>
 * <p>
 * Description: market mandant system configuration for grid query builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 25.10.2022 9:10
 */
public class BCcMarketMandantSystemConfigurationForGridQueryBuilder extends BCcQueryBuilder<BCiMarketMandantSystemConfigurationItemOTO> {

	private BCcgSystemConfigurationEOMetadata metadata;

	private final BCiMarketMandantCondition marketMandantCondition;
	private final BCcDataId marketId;

	/**
	 * Constructs {@link BCcMarketMandantSystemConfigurationForGridQueryBuilder}.
	 *
	 * @param aMarketMandantCondition market mandant condition
	 * @param aMarketId market ID
	 */
	public BCcMarketMandantSystemConfigurationForGridQueryBuilder(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCcDataId aMarketId) {
		marketMandantCondition = aMarketMandantCondition;
		marketId = aMarketId;
	}

	@Override
	protected void initBuilder(String aQueryBuilderAlias) {
		super.initBuilder(aQueryBuilderAlias);

		String systemConfigurationAlias = resolveEntityAlias("scqb", aQueryBuilderAlias);
		metadata = new BCcgSystemConfigurationEOMetadata(systemConfigurationAlias);
	}

	@Override
	protected HibernateQuery<BCiMarketMandantSystemConfigurationItemOTO> createQuery(BCcDataId aTransactionId) {
		HibernateQuery<BCiMarketMandantSystemConfigurationItemOTO> query = BCsQueryDslFactory.createDetachedQueryFrom(metadata);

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
	protected void addSingleItemPredicate(HibernateQuery<BCiMarketMandantSystemConfigurationItemOTO> aQuery, BCcDataId aItemId) {
		aQuery.where(metadata.systemConfigurationId.eq(aItemId));
	}

	@Override
	protected Class<? extends BCiMarketMandantSystemConfigurationItemOTO> getResultTypeClass() {
		return BCcgdMarketMandantSystemConfigurationItemOTO.class;
	}

	@Override
	protected Map<String, Expression<?>> getFieldProjectionMap() {
		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>();

		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_SYSTEM_MARKET_MANDANT_SYSTEM_CONFIGURATION_ITEM_OTO.SYSTEM_CONFIGURATION_ID,
				metadata.systemConfigurationId);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_SYSTEM_MARKET_MANDANT_SYSTEM_CONFIGURATION_ITEM_OTO.MARKET_NAME,
				metadata.marketMandant.market.marketName);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_SYSTEM_MARKET_MANDANT_SYSTEM_CONFIGURATION_ITEM_OTO.MANDANT,
				metadata.marketMandant.mandant.mandant);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_SYSTEM_MARKET_MANDANT_SYSTEM_CONFIGURATION_ITEM_OTO.PROTOCOL_MANAGEMENT_SUPPORTED,
				metadata.isProtocolManagementSupported);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_SYSTEM_MARKET_MANDANT_SYSTEM_CONFIGURATION_ITEM_OTO.LOCAL_PROTOCOL_ACCESSIBLE_FOR_ALL_DEALERS,
				metadata.isLocalProtocolAccessibleForAllDealers);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_SYSTEM_MARKET_MANDANT_SYSTEM_CONFIGURATION_ITEM_OTO.NATIONAL_PROTOCOL_EXPORTED_AS_LOCAL,
				metadata.isNationalProtocolExportedAsLocal);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_SYSTEM_MARKET_MANDANT_SYSTEM_CONFIGURATION_ITEM_OTO.REGULAR_INIT_EXPORT_SUPPORTED,
				metadata.isRegularInitExportSupported);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_SYSTEM_MARKET_MANDANT_SYSTEM_CONFIGURATION_ITEM_OTO.PROFITABILITY_STUDY_PROGRESS_DURATION_IN_MINUTES,
				metadata.profitabilityStudyProgressDurationInMinutes);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_SYSTEM_MARKET_MANDANT_SYSTEM_CONFIGURATION_ITEM_OTO.FINANCIAL_APPROVAL_SUPPORTED,
				metadata.isFinancialApprovalSupported);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_SYSTEM_MARKET_MANDANT_SYSTEM_CONFIGURATION_ITEM_OTO.PROFITABILITY_STUDY_MANDATORY_FOR_FINANCIAL_APPROVAL,
				metadata.isProfitabilityStudyMandatoryForFinancialApproval);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_SYSTEM_MARKET_MANDANT_SYSTEM_CONFIGURATION_ITEM_OTO.FINANCIAL_APPROVAL_OPINION_AUTHORIZATION_EXPIRATION_IN_HOURS,
				metadata.financialApprovalOpinionAuthorizationExpirationInHours);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_SYSTEM_MARKET_MANDANT_SYSTEM_CONFIGURATION_ITEM_OTO.PASSENGER_CAR_SUPPORTED,
				metadata.isPassengerCarSupported);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_SYSTEM_MARKET_MANDANT_SYSTEM_CONFIGURATION_ITEM_OTO.COMMERCIAL_CAR_SUPPORTED,
				metadata.isCommercialCarSupported);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_SYSTEM_MARKET_MANDANT_SYSTEM_CONFIGURATION_ITEM_OTO.SCORING_TOOL_SUPPORTED,
				metadata.isScoringToolSupported);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_SYSTEM_MARKET_MANDANT_SYSTEM_CONFIGURATION_ITEM_OTO.SCORING_TOOL_SUPPORTED_FOR_ALL_DEALERS,
				metadata.isScoringToolSupportedForAllDealers);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_SYSTEM_MARKET_MANDANT_SYSTEM_CONFIGURATION_ITEM_OTO.MAX_AUTOMATIC_SOLICITATION_CAR_POOLS_RATIO_THRESHOLD,
				metadata.maxAutomaticSolicitationCarPoolsRatioThreshold);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_SYSTEM_MARKET_MANDANT_SYSTEM_CONFIGURATION_ITEM_OTO.MAX_AUTOMATIC_SOLICITATION_CAR_POOL_CAR_COUNT_RATIO_THRESHOLD,
				metadata.maxAutomaticSolicitationCarPoolCarCountRatioThreshold);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_SYSTEM_MARKET_MANDANT_SYSTEM_CONFIGURATION_ITEM_OTO.MIN_AUTOMATIC_SOLICITATION_CAR_COUNT_THRESHOLD,
				metadata.minAutomaticSolicitationCarCountThreshold);

		return fieldProjectionMap;
	}

	@Override
	protected ComparableExpression<BCcDataId> getIdentProjection() {
		return metadata.systemConfigurationId;
	}
}
