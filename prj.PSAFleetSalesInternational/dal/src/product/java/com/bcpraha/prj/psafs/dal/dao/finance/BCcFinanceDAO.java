package com.bcpraha.prj.psafs.dal.dao.finance;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.apache.commons.lang3.tuple.Pair;
import org.hibernate.LockMode;
import org.springframework.stereotype.Repository;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.hibernate.querydsl.query.BCcQueryBuilder;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryPredicateUtils;
import com.bcpraha.common.spring.orm.hibernate.BCsQueryDslDaoUtils;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.datatype.BCcDateRange;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarUtilizationType;
import com.bcpraha.prj.psafs.bl.common.finance.BCiFinancialApprovalAuthorizationRuleMandantFieldDefinition;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalAuthorizationGroupType;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalAuthorizationLevel;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalAuthorizationRuleState;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalAuthorizationRuleType;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalAuthorizationState;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalFieldType;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalFinancingType;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalPropertyType;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalState;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalTypeCarUtilizationType;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalTypeState;
import com.bcpraha.prj.psafs.bl.common.system.BCiMarketCondition;
import com.bcpraha.prj.psafs.bl.common.system.BCiMarketMandantCondition;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.common.to.admin.finance.document.BCiFinancialApprovalDocumentTypeItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.admin.finance.notification.BCiFinancialApprovalEmailNotificationItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.admin.finance.request.BCiFinancialApprovalRequestTypeItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.admin.finance.tooltip.BCiFinancialApprovalTooltipItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.admin.finance.user.BCiFinancialApprovalUserItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.finance.approval.BCiAvailableFinancialApprovalItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.finance.approval.BCiFinancialApprovalItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.finance.approval.authorization.BCiFinancialApprovalAuthorizationFlatItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.finance.approval.authorization.rule.BCiFinancialApprovalAuthorizationRuleFlatItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.finance.approval.authorization.rule.BCiFinancialApprovalAuthorizationRuleMandantRestrictionFlatCellValueOTO;
import com.bcpraha.prj.psafs.bl.common.to.finance.approval.authorization.rule.BCigdFinancialApprovalAuthorizationRuleFlatItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.finance.approval.request.BCiFinancialApprovalRequestItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.finance.approval.type.BCiFinancialApprovalTypeAuthorizationUserItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.finance.approval.type.BCiFinancialApprovalTypeItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.finance.approval.type.authorization.BCcgdFinancialApprovalTypeAuthorizationFlatItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.finance.approval.type.authorization.BCiFinancialApprovalTypeAuthorizationFlatItemOTO;
import com.bcpraha.prj.psafs.dal.dao.common.BCcCommonDAO;
import com.bcpraha.prj.psafs.dal.dao.common.BCcTransactionalQueryMerger;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcgCustomerEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcExternalFinancialApprovalDocumentEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcExternalFinancialApprovalDocumentLogEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcExternalFinancialApprovalEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcExternalFinancialApprovalLogEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalAuthorizationEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalAuthorizationGroupEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalAuthorizationRankingGroupEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalAuthorizationRuleEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalAuthorizationRuleMandantRestrictionEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalAuthorizationRuleMarketRestrictionEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalAuthorizationRuleRelationEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalAuthorizationRuleRestrictionEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalAuthorizationRuleVersionEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalCarSegmentEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalCarSegmentRelationEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalCustomerCategoryEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalDocumentEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalDocumentTypeEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalEmailNotificationEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalNotificationEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalNumberSequenceEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalPropertyEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalRequestAuthorizationGroupEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalRequestEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalRequestMessageDocumentEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalRequestMessageEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalRequestTypeEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalStateHistoryEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalTooltipEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalTypeAuthorizationEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalTypeAuthorizationMarketRestrictionEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalTypeAuthorizationRestrictionEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalTypeAuthorizationTransactionEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalTypeCustomerCategoryEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalTypeEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalTypeVersionEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcgExternalFinancialApprovalDocumentEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcgExternalFinancialApprovalEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcgFinancialApprovalAuthorizationEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcgFinancialApprovalAuthorizationGroupEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcgFinancialApprovalAuthorizationRankingGroupEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcgFinancialApprovalAuthorizationRuleEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcgFinancialApprovalAuthorizationRuleMandantRestrictionEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcgFinancialApprovalAuthorizationRuleMarketRestrictionEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcgFinancialApprovalAuthorizationRuleRelationEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcgFinancialApprovalAuthorizationRuleVersionEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcgFinancialApprovalCarSegmentEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcgFinancialApprovalCustomerCategoryEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcgFinancialApprovalCustomerCategoryRelationEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcgFinancialApprovalDocumentEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcgFinancialApprovalDocumentTypeEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcgFinancialApprovalEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcgFinancialApprovalEmailNotificationEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcgFinancialApprovalForGridEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcgFinancialApprovalNumberSequenceEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcgFinancialApprovalPropertyEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcgFinancialApprovalRequestEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcgFinancialApprovalRequestTypeEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcgFinancialApprovalTooltipEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcgFinancialApprovalTypeAuthorizationEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcgFinancialApprovalTypeAuthorizationTransactionEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcgFinancialApprovalTypeCustomerCategoryEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcgFinancialApprovalTypeEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcgFinancialApprovalTypeVersionEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProfitabilityStudyEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolBaseConditionEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolHistoryEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolRequestEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolRequestStateHistoryEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolTypeEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcgMandantEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.system.BCcgMarketEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.system.BCcgMarketMandantEOMetadata;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.Coalesce;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcFinanceDAO}
 * </p>
 * <p>
 * Description: Finance DAO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 22.04.2022 12:48
 */
@Repository
public class BCcFinanceDAO extends BCcCommonDAO implements BCiFinanceDAO {

	@Override
	public BCcFinancialApprovalEO getFinancialApproval(BCcDataId aFinancialApprovalId, LockMode aLockMode) {
		BCcFinancialApprovalEO financialApprovalEO = resolveData(BCcFinancialApprovalEO.class, aFinancialApprovalId, aLockMode);
		return financialApprovalEO;
	}

	@Override
	public BCcFinancialApprovalEO insertFinancialApproval(BCcFinancialApprovalEO aFinancialApprovalEO) {
		BCcFinancialApprovalEO financialApprovalEO = insertData(aFinancialApprovalEO, true);
		if (financialApprovalEO.getProfitabilityStudy() != null) {
			financialApprovalEO.getProfitabilityStudy().getFinancialApprovalCollection().add(financialApprovalEO);
		}
		return financialApprovalEO;
	}

	@Override
	public void deleteFinancialApproval(BCcFinancialApprovalEO aFinancialApprovalEO) {

		aFinancialApprovalEO.setLastFinancialApprovalStateHistory(null);

		List<BCcFinancialApprovalStateHistoryEO> financialApprovalStateHistoryList = new ArrayList<>(aFinancialApprovalEO.getFinancialApprovalStateHistoryCollection());
		for (BCcFinancialApprovalStateHistoryEO financialApprovalStateHistoryEO : financialApprovalStateHistoryList) {
			deleteFinancialApprovalStateHistory(financialApprovalStateHistoryEO);
		}

		if (aFinancialApprovalEO.getProfitabilityStudy() != null) {
			aFinancialApprovalEO.getProfitabilityStudy().getFinancialApprovalCollection().remove(aFinancialApprovalEO);
		}
		deleteData(aFinancialApprovalEO);
	}

	@Override
	public List<BCcFinancialApprovalEO> getFinancialApprovalList(
			Collection<BCcDataId> aMarketMandantIdCollection,
			BCcDataId aProtocolId,
			BCcDataId aEffectiveProtocolId,
			BCcDataId aProtocolRequestId,
			Collection<BCnFinancialApprovalState> aFinancialApprovalStateCollection,
			BCnFinancialApprovalAuthorizationState aFinancialApprovalAuthorizationGroupState,
			BCcDateRange aValidationStartedDateRange,
			Boolean aPendingOpinionAuthorizationExists,
			Pair<BCnFinancialApprovalPropertyType, String> aStringProperty) {

		BCcgFinancialApprovalEOMetadata metadata = BCcgFinancialApprovalEOMetadata.financialApproval;
		HibernateQuery<BCcFinancialApprovalEO> query = createDetachedQueryFrom(metadata);

		if (aMarketMandantIdCollection != null) {
			appendFinancialApprovalMarketMandantCondition(query, metadata, aMarketMandantIdCollection);
		}

		if (aProtocolId != null) {
			query.where(metadata.protocol.protocolId.eq(aProtocolId));
		}

		if (aEffectiveProtocolId != null) {
			BCcgProtocolEOMetadata protocolMetadata = new BCcgProtocolEOMetadata("p");
			query.leftJoin(metadata.protocol, protocolMetadata);

			BCcgProtocolRequestEOMetadata protocolRequestMetadata = new BCcgProtocolRequestEOMetadata("pr");
			query.leftJoin(metadata.protocolRequest, protocolRequestMetadata);
			BCcgProtocolEOMetadata protocolRequestProtocolMetadata = new BCcgProtocolEOMetadata("prp");
			query.leftJoin(protocolRequestMetadata.protocol, protocolRequestProtocolMetadata);

			BCcgProfitabilityStudyEOMetadata profitabilityStudyMetadata = new BCcgProfitabilityStudyEOMetadata("ps");
			query.leftJoin(metadata.profitabilityStudy, profitabilityStudyMetadata);
			BCcgProtocolEOMetadata profitabilityStudyProtocolMetadata = new BCcgProtocolEOMetadata("psp");
			query.leftJoin(profitabilityStudyMetadata.protocol, profitabilityStudyProtocolMetadata);

			query.where(protocolMetadata.protocolId.eq(aEffectiveProtocolId)
					.or(protocolRequestProtocolMetadata.protocolId.eq(aEffectiveProtocolId))
					.or(profitabilityStudyProtocolMetadata.protocolId.eq(aEffectiveProtocolId)));
		}

		if (aProtocolRequestId != null) {
			query.where(metadata.protocolRequest.protocolRequestId.eq(aProtocolRequestId));
		}

		if (aFinancialApprovalStateCollection != null) {
			query.where(BCsQueryPredicateUtils.createInPredicate(metadata.financialApprovalState, aFinancialApprovalStateCollection, false));
		}

		if (aFinancialApprovalAuthorizationGroupState != null
				|| aValidationStartedDateRange != null
				|| aPendingOpinionAuthorizationExists != null) {

			BCcgFinancialApprovalAuthorizationRankingGroupEOMetadata rankingGroupMetadata = BCcgFinancialApprovalAuthorizationRankingGroupEOMetadata.financialApprovalAuthorizationRankingGroup;
			HibernateQuery<BCcFinancialApprovalAuthorizationRankingGroupEO> rankingGroupSubQuery = createDetachedQueryFrom(rankingGroupMetadata);

			if (aFinancialApprovalAuthorizationGroupState != null) {
				rankingGroupSubQuery.where(rankingGroupMetadata.authorizationState.eq(aFinancialApprovalAuthorizationGroupState));
			}

			if (aValidationStartedDateRange != null) {
				rankingGroupSubQuery.where(rankingGroupMetadata.validationStartedAt.between(aValidationStartedDateRange));
			}

			if (aPendingOpinionAuthorizationExists != null) {

				BCcgFinancialApprovalAuthorizationEOMetadata financialApprovalAuthorizationMetadata = BCcgFinancialApprovalAuthorizationEOMetadata.financialApprovalAuthorization;
				HibernateQuery<BCcFinancialApprovalAuthorizationEO> financialApprovalAuthorizationSubQuery = createDetachedQueryFrom(
						financialApprovalAuthorizationMetadata);

				financialApprovalAuthorizationSubQuery.where(financialApprovalAuthorizationMetadata.authorizationState.eq(
						BCnFinancialApprovalAuthorizationState.PENDING));
				financialApprovalAuthorizationSubQuery.where(financialApprovalAuthorizationMetadata.financialApprovalAuthorizationRankingGroup.eq(
						rankingGroupMetadata));
				rankingGroupSubQuery.where(aPendingOpinionAuthorizationExists
						? financialApprovalAuthorizationSubQuery.exists()
						: financialApprovalAuthorizationSubQuery.notExists());
			}

			rankingGroupSubQuery.where(rankingGroupMetadata.financialApproval.eq(metadata));
			query.where(rankingGroupSubQuery.exists());
		}

		if (aStringProperty != null) {
			BCcgFinancialApprovalPropertyEOMetadata propertyMetadata = BCcgFinancialApprovalPropertyEOMetadata.financialApprovalProperty;
			HibernateQuery<BCcFinancialApprovalPropertyEO> subQuery = createDetachedQueryFrom(propertyMetadata);

			subQuery.where(propertyMetadata.propertyCode.eq(aStringProperty.getLeft()));
			subQuery.where(propertyMetadata.stringValue.eq(aStringProperty.getRight()));

			subQuery.where(propertyMetadata.financialApproval.financialApprovalId.eq(metadata.financialApprovalId));
			query.where(subQuery.exists());
		}

		List<BCcFinancialApprovalEO> result = findAll(query);
		return result;
	}

	@Override
	public List<BCiFinancialApprovalItemOTO> getFinancialApprovalItemList(
			BCiMarketMandantCondition aMarketMandantCondition,
			Boolean aIsConfidential,
			Collection<BCcDataId> aFinancialApprovalAuthorizationGroupIdCollection,
			BCiDataFilterITO<?> aDataFilter) {
		BCcFinancialApprovalForGridQueryBuilder queryBuilder = createFinancialApprovalForGridQueryBuilder(
				aMarketMandantCondition,
				aIsConfidential,
				aFinancialApprovalAuthorizationGroupIdCollection);
		HibernateQuery<BCiFinancialApprovalItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, true, true);

		List<BCiFinancialApprovalItemOTO> list = findAll(query, aDataFilter);
		return list;
	}

	@Override
	public List<BCcDataId> getFinancialApprovalIdList(
			BCiMarketMandantCondition aMarketMandantCondition,
			Collection<BCcDataId> aFinancialApprovalAuthorizationGroupIdCollection,
			Boolean aIsConfidential,
			BCiDataFilterITO<?> aDataFilter) {
		BCcFinancialApprovalForGridQueryBuilder queryBuilder = createFinancialApprovalForGridQueryBuilder(
				aMarketMandantCondition,
				aIsConfidential,
				aFinancialApprovalAuthorizationGroupIdCollection);
		HibernateQuery<BCiFinancialApprovalItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, false, true);

		List<BCcDataId> list = findAll(query.select(queryBuilder.getIdentProjection()));
		return list;
	}

	@Override
	public List<BCcDataId> getFinancialApprovalIdList(BCcDataId aMinimalFinancialApprovalId, Integer aRecordCount) {

		BCcgFinancialApprovalEOMetadata metadata = BCcgFinancialApprovalEOMetadata.financialApproval;

		HibernateQuery<BCcDataId> query = createDetachedQueryFrom(metadata);

		if (aMinimalFinancialApprovalId != null) {
			query.where(metadata.financialApprovalId.gt(aMinimalFinancialApprovalId));
		}
		query.orderBy(metadata.financialApprovalId.asc());

		List<BCcDataId> list = findAll(query.select(metadata.financialApprovalId), null, aRecordCount);
		return list;
	}

	@Override
	public boolean resolveFinancialApprovalExist(BCcDataId aMarketId, BCcDataId aMandantId) {

		BCcgFinancialApprovalForGridEOMetadata metadata = BCcgFinancialApprovalForGridEOMetadata.financialApprovalForGrid;
		HibernateQuery<Boolean> query = createDetachedQueryFrom(metadata);

		if (aMarketId != null) {
			query.where(metadata.marketId.eq(aMarketId));
		}
		if (aMandantId != null) {
			query.where(metadata.mandantId.eq(aMandantId));
		}

		boolean exist = getExist(query);
		return exist;
	}

	@Override
	public Long getFinancialApprovalItemCount(
			BCiMarketMandantCondition aMarketMandantCondition,
			Boolean aIsConfidential,
			Collection<BCcDataId> aFinancialApprovalAuthorizationGroupIdCollection,
			BCiDataFilterITO<?> aDataFilter) {
		BCcFinancialApprovalForGridQueryBuilder queryBuilder = createFinancialApprovalForGridQueryBuilder(
				aMarketMandantCondition,
				aIsConfidential,
				aFinancialApprovalAuthorizationGroupIdCollection);
		HibernateQuery<BCiFinancialApprovalItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, false, false);

		Long count = getCount(query);
		return count;
	}

	private BCcFinancialApprovalForGridQueryBuilder createFinancialApprovalForGridQueryBuilder(
			BCiMarketMandantCondition aMarketMandantCondition,
			Boolean aIsConfidential,
			Collection<BCcDataId> aFinancialApprovalAuthorizationGroupIdCollection) {
		return new BCcFinancialApprovalForGridQueryBuilder(
				aMarketMandantCondition,
				aIsConfidential,
				aFinancialApprovalAuthorizationGroupIdCollection);
	}

	@Override
	public BCcFinancialApprovalNumberSequenceEO findOrCreateFinancialApprovalNumberSequence(BCcDataId aMarketMandantId, Integer aYear) {
		BCcFinancialApprovalNumberSequenceEO resultEO = findOrCreateNumberSequence(
				BCcgFinancialApprovalNumberSequenceEOMetadata.financialApprovalNumberSequence,
				(HibernateQuery<BCcFinancialApprovalNumberSequenceEO> aQuery, BCcgFinancialApprovalNumberSequenceEOMetadata aMetadata) -> {
					aQuery.where(aMetadata.marketMandant.marketMandantId.eq(aMarketMandantId));
					aQuery.where(aMetadata.year.eq(aYear));
				},
				() -> {
					Integer initialNumber = 1;
					BCcMarketMandantEO marketMandantEO = resolveData(BCcMarketMandantEO.class, aMarketMandantId, LockMode.NONE);

					BCcFinancialApprovalNumberSequenceEO financialApprovalNumberSequenceEO = new BCcFinancialApprovalNumberSequenceEO();
					financialApprovalNumberSequenceEO.setMarketMandant(marketMandantEO);
					financialApprovalNumberSequenceEO.setYear(aYear);
					financialApprovalNumberSequenceEO.setNextFinancialApprovalTypeNumber(initialNumber);
					financialApprovalNumberSequenceEO.setNextFinancialApprovalNumber(initialNumber);
					financialApprovalNumberSequenceEO.setNextFinancialApprovalAuthorizationNumber(initialNumber);
					financialApprovalNumberSequenceEO = insertData(financialApprovalNumberSequenceEO, true);

					return financialApprovalNumberSequenceEO;
				});

		return resultEO;
	}

	/* Available financial approval */

	@Override
	public List<BCiAvailableFinancialApprovalItemOTO> getAvailableFinancialApprovalItemList(
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aMandantId,
			BCiMarketMandantCondition aMarketMandantCondition,
			Boolean aIsConfidential,
			BCiDataFilterITO<?> aDataFilter) {

		BCcAvailableFinancialApprovalForGridQueryBuilder queryBuilder = createAvailableFinancialApprovalForGridQueryBuilder(
				aCustomerId,
				aProtocolId,
				aMandantId,
				aMarketMandantCondition,
				aIsConfidential);
		HibernateQuery<BCiAvailableFinancialApprovalItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, true, true);

		List<BCiAvailableFinancialApprovalItemOTO> list = findAll(query, aDataFilter);
		return list;
	}

	@Override
	public Long getAvailableFinancialApprovalItemCount(
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aMarketMandantId,
			BCiMarketMandantCondition aMarketMandantCondition,
			Boolean aIsConfidential,
			BCiDataFilterITO<?> aDataFilter) {
		BCcAvailableFinancialApprovalForGridQueryBuilder queryBuilder = createAvailableFinancialApprovalForGridQueryBuilder(
				aCustomerId,
				aProtocolId,
				aMarketMandantId,
				aMarketMandantCondition,
				aIsConfidential);
		HibernateQuery<BCiAvailableFinancialApprovalItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, false, false);

		Long count = getCount(query);
		return count;
	}

	private BCcAvailableFinancialApprovalForGridQueryBuilder createAvailableFinancialApprovalForGridQueryBuilder(
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aMandantId,
			BCiMarketMandantCondition aMarketMandantCondition, Boolean aIsConfidential) {

		return new BCcAvailableFinancialApprovalForGridQueryBuilder(
				aCustomerId,
				aProtocolId,
				aMandantId,
				aMarketMandantCondition,
				aIsConfidential);
	}

	/* External financial approval */

	@Override
	public BCcExternalFinancialApprovalEO getExternalFinancialApproval(BCcDataId aExternalFinancialApprovalId, LockMode aLockMode) {
		BCcExternalFinancialApprovalEO externalFinancialApprovalEO = resolveData(
				BCcExternalFinancialApprovalEO.class,
				aExternalFinancialApprovalId,
				aLockMode);
		return externalFinancialApprovalEO;
	}

	@Override
	public BCcExternalFinancialApprovalEO insertExternalFinancialApproval(BCcExternalFinancialApprovalEO aExternalFinancialApprovalEO) {
		BCcExternalFinancialApprovalEO externalFinancialApprovalEO = insertData(aExternalFinancialApprovalEO, true);
		externalFinancialApprovalEO.getFinancialApproval().getExternalFinancialApprovalCollection().add(externalFinancialApprovalEO);
		return externalFinancialApprovalEO;
	}

	@Override
	public List<BCcDataId> getExternalFinancialApprovalIdList(
			BCcDataId aMarketMandantId,
			String aExternalSystemCode,
			Boolean aIsExportRequired,
			BCcDataId aLastExternalSystemLogId) {

		BCcgExternalFinancialApprovalEOMetadata metadata = BCcgExternalFinancialApprovalEOMetadata.externalFinancialApproval;
		HibernateQuery<BCcExternalFinancialApprovalEO> query = createDetachedQueryFrom(metadata);

		if (aMarketMandantId != null) {
			BCcgFinancialApprovalEOMetadata financialApprovalMetadata = BCcgFinancialApprovalEOMetadata.financialApproval;
			query.join(metadata.financialApproval, financialApprovalMetadata);

			appendFinancialApprovalMarketMandantCondition(query, financialApprovalMetadata, Set.of(aMarketMandantId));
		}
		if (aExternalSystemCode != null) {
			query.where(metadata.externalSystem.externalSystemCode.eq(aExternalSystemCode));
		}
		if (aIsExportRequired != null) {
			query.where(metadata.isExportRequired.eq(aIsExportRequired));
		}
		if (aLastExternalSystemLogId != null) {
			query.where(metadata.lastExternalExportLog.externalSystemLog.externalSystemLogId.eq(aLastExternalSystemLogId));
		}

		List<BCcDataId> result = findAll(query.select(metadata.externalFinancialApprovalId));
		return result;
	}

	@Override
	public BCcExternalFinancialApprovalLogEO insertExternalFinancialApprovalLog(BCcExternalFinancialApprovalLogEO aExternalFinancialApprovalLogEO) {
		BCcExternalFinancialApprovalLogEO externalFinancialApprovalLogEO = insertData(aExternalFinancialApprovalLogEO, true);
		externalFinancialApprovalLogEO.getExternalFinancialApproval().getExternalLogCollection().add(externalFinancialApprovalLogEO);

		return externalFinancialApprovalLogEO;
	}

	@Override
	public void deleteExternalFinancialApprovalLog(BCcExternalFinancialApprovalLogEO aExternalFinancialApprovalLogEO) {
		BCsCommonDaoUtils.releaseExternalSystemExportLog(
				aExternalFinancialApprovalLogEO.getExternalFinancialApproval(),
				aExternalFinancialApprovalLogEO);
		deleteData(aExternalFinancialApprovalLogEO);
	}

	/* Financial approval authorization */

	@Override
	public BCcFinancialApprovalAuthorizationEO getFinancialApprovalAuthorization(
			BCcDataId aFinancialApprovalAuthorizationId,
			LockMode aLockMode) {

		BCcFinancialApprovalAuthorizationEO financialApprovalAuthorizationEO = resolveData(
				BCcFinancialApprovalAuthorizationEO.class,
				aFinancialApprovalAuthorizationId,
				aLockMode);

		return financialApprovalAuthorizationEO;
	}

	@Override
	public BCcFinancialApprovalAuthorizationEO insertFinancialApprovalAuthorization(
			BCcFinancialApprovalAuthorizationEO aFinancialApprovalAuthorizationEO) {

		BCcFinancialApprovalAuthorizationEO financialApprovalAuthorizationEO = insertData(aFinancialApprovalAuthorizationEO, true);
		financialApprovalAuthorizationEO.getFinancialApprovalAuthorizationRankingGroup()
				.getFinancialApprovalAuthorizationCollection().add(financialApprovalAuthorizationEO);
		return financialApprovalAuthorizationEO;
	}

	@Override
	public Long getFinancialApprovalAuthorizationCount(
			BCiMarketMandantCondition aMarketMandantCondition,
			Boolean aIsConfidential,
			BCcDataId aFinancialApprovalAuthorizationGroupId,
			BCnUserRole aUserRole,
			Collection<BCnFinancialApprovalState> aFinancialApprovalStateCollection,
			Collection<BCnFinancialApprovalAuthorizationState> aFinancialApprovalAuthorizationStateCollection) {

		BCcgFinancialApprovalAuthorizationEOMetadata metadata = BCcgFinancialApprovalAuthorizationEOMetadata.financialApprovalAuthorization;
		HibernateQuery<Long> query = createDetachedQueryFrom(metadata);

		appendFinancialApprovalAuthorizationConditions(
				query,
				metadata,
				aMarketMandantCondition,
				aIsConfidential,
				aFinancialApprovalAuthorizationGroupId,
				aUserRole,
				aFinancialApprovalStateCollection,
				aFinancialApprovalAuthorizationStateCollection);

		Long count = getCount(query);
		return count;
	}

	@Override
	public List<BCcFinancialApprovalAuthorizationEO> getFinancialApprovalAuthorizationList(
			BCiMarketMandantCondition aMarketMandantCondition,
			Boolean aIsConfidential,
			BCnUserRole aUserRole,
			Collection<BCnFinancialApprovalState> aFinancialApprovalStateCollection,
			Collection<BCnFinancialApprovalAuthorizationState> aFinancialApprovalAuthorizationStateCollection) {

		BCcgFinancialApprovalAuthorizationEOMetadata metadata = BCcgFinancialApprovalAuthorizationEOMetadata.financialApprovalAuthorization;
		HibernateQuery<BCcFinancialApprovalAuthorizationEO> query = createDetachedQueryFrom(metadata);

		appendFinancialApprovalAuthorizationConditions(
				query,
				metadata,
				aMarketMandantCondition,
				aIsConfidential,
				null,
				aUserRole,
				aFinancialApprovalStateCollection,
				aFinancialApprovalAuthorizationStateCollection);

		List<BCcFinancialApprovalAuthorizationEO> list = findAll(query);
		return list;
	}

	private void appendFinancialApprovalAuthorizationConditions(
			HibernateQuery<?> aQuery,
			BCcgFinancialApprovalAuthorizationEOMetadata aMetadata,
			BCiMarketMandantCondition aMarketMandantCondition,
			Boolean aIsConfidential,
			BCcDataId aFinancialApprovalAuthorizationGroupId,
			BCnUserRole aUserRole,
			Collection<BCnFinancialApprovalState> aFinancialApprovalStateCollection,
			Collection<BCnFinancialApprovalAuthorizationState> aFinancialApprovalAuthorizationStateCollection) {

		if (aFinancialApprovalAuthorizationGroupId != null) {
			aQuery.where(aMetadata.financialApprovalAuthorizationGroup.financialApprovalAuthorizationGroupId.eq(
					aFinancialApprovalAuthorizationGroupId));
		}
		if (aUserRole != null) {
			aQuery.where(aMetadata.financialApprovalAuthorizationGroup.userRoleDefinition.userRole.eq(aUserRole));
		}
		if (aMarketMandantCondition != null || aIsConfidential != null) {
			BCcgFinancialApprovalEOMetadata financialApprovalMetadata = BCcgFinancialApprovalEOMetadata.financialApproval;
			aQuery.join(aMetadata.financialApprovalAuthorizationRankingGroup.financialApproval, financialApprovalMetadata);

			if (aMarketMandantCondition != null) {
				appendFinancialApprovalMarketMandantCondition(aQuery, financialApprovalMetadata, aMarketMandantCondition);
			}
			if (aIsConfidential != null) {
				BCcgProtocolEOMetadata protocolMetadata = new BCcgProtocolEOMetadata("p");
				aQuery.leftJoin(financialApprovalMetadata.protocol, protocolMetadata);

				BCcgProtocolRequestEOMetadata protocolRequestEOMetadata = new BCcgProtocolRequestEOMetadata("pr");
				aQuery.leftJoin(financialApprovalMetadata.protocolRequest, protocolRequestEOMetadata);
				BCcgProtocolEOMetadata protocolRequestProtocolMetadata = new BCcgProtocolEOMetadata("prp");
				aQuery.leftJoin(protocolRequestEOMetadata.protocol, protocolRequestProtocolMetadata);

				BCcgProfitabilityStudyEOMetadata profitabilityStudyEOMetadata = new BCcgProfitabilityStudyEOMetadata("ps");
				aQuery.leftJoin(financialApprovalMetadata.profitabilityStudy, profitabilityStudyEOMetadata);
				BCcgProtocolEOMetadata profitabilityStudyProtocolMetadata = new BCcgProtocolEOMetadata("psp");
				aQuery.leftJoin(profitabilityStudyEOMetadata.protocol, profitabilityStudyProtocolMetadata);

				aQuery.where(new Coalesce<>(
						financialApprovalMetadata.isConfidential,
						protocolMetadata.isConfidential,
						protocolRequestProtocolMetadata.isConfidential,
						profitabilityStudyProtocolMetadata.isConfidential).getValue()
						.eq(aIsConfidential));
			}
		}
		if (aFinancialApprovalStateCollection != null) {
			aQuery.where(BCsQueryPredicateUtils.createInPredicate(
					aMetadata.financialApprovalAuthorizationRankingGroup.financialApproval.financialApprovalState,
					aFinancialApprovalStateCollection,
					false));
		}
		if (aFinancialApprovalAuthorizationStateCollection != null) {
			aQuery.where(BCsQueryPredicateUtils.createInPredicate(
					aMetadata.authorizationState,
					aFinancialApprovalAuthorizationStateCollection,
					false));
		}
	}

	private void appendFinancialApprovalMarketMandantCondition(
			HibernateQuery<?> aQuery,
			BCcgFinancialApprovalEOMetadata aFinancialApprovalEOMetadata,
			BCiMarketMandantCondition aMarketMandantCondition) {

		appendFinancialApprovalMarketMandantCondition(
				aQuery,
				aFinancialApprovalEOMetadata,
				aMarketMandantEOMetadata -> {

					BCcgMarketEOMetadata marketMetadata = BCcgMarketEOMetadata.market;
					BCcgMandantEOMetadata mandantMetadata = BCcgMandantEOMetadata.bCcMandantEO1;
					BCcgCustomerEOMetadata customerMetadata = BCcgCustomerEOMetadata.customer;
					BCcgMarketEOMetadata marketMetadata2 = new BCcgMarketEOMetadata("cm");

					aQuery.leftJoin(aMarketMandantEOMetadata.market, marketMetadata);
					aQuery.leftJoin(aMarketMandantEOMetadata.mandant, mandantMetadata);
					aQuery.leftJoin(aFinancialApprovalEOMetadata.customer, customerMetadata);
					aQuery.leftJoin(customerMetadata.market, marketMetadata2);

					BooleanBuilder booleanBuilder = new BooleanBuilder();
					booleanBuilder.or(BCsCommonDaoUtils.createMarketMandantPredicate(
							aMarketMandantCondition,
							marketMetadata.marketId,
							mandantMetadata.mandantId,
							aMarketMandantEOMetadata.marketMandantId));
					booleanBuilder.or(aMarketMandantEOMetadata.marketMandantId.isNull().and(BCsCommonDaoUtils.createMarketConditionPredicate(
							aMarketMandantCondition,
							marketMetadata2.marketId)));

					return booleanBuilder;
				});
	}

	private void appendFinancialApprovalMarketMandantCondition(
			HibernateQuery<?> aQuery,
			BCcgFinancialApprovalEOMetadata aFinancialApprovalEOMetadata,
			Collection<BCcDataId> aMarketMandantCollection) {

		appendFinancialApprovalMarketMandantCondition(
				aQuery,
				aFinancialApprovalEOMetadata,
				aMarketMandantEOMetadata -> aMarketMandantEOMetadata.marketMandantId.in(aMarketMandantCollection, false));
	}

	private void appendFinancialApprovalMarketMandantCondition(
			HibernateQuery<?> aQuery,
			BCcgFinancialApprovalEOMetadata aFinancialApprovalEOMetadata,
			Function<BCcgMarketMandantEOMetadata, Predicate> aAppendMarketMandantCondition) {

		BCcgProfitabilityStudyEOMetadata profitabilityStudyMetadata = BCcgProfitabilityStudyEOMetadata.profitabilityStudy;
		aQuery.leftJoin(aFinancialApprovalEOMetadata.profitabilityStudy, profitabilityStudyMetadata);

		BCcgProtocolRequestEOMetadata protocolRequestMetadata = BCcgProtocolRequestEOMetadata.protocolRequest;
		aQuery.leftJoin(aFinancialApprovalEOMetadata.protocolRequest, protocolRequestMetadata);

		ComparableExpression<BCcDataId> protocolExpression = new Coalesce<BCcDataId>(
				protocolRequestMetadata.protocol.protocolId,
				profitabilityStudyMetadata.protocol.protocolId,
				aFinancialApprovalEOMetadata.protocol.protocolId).getValue();

		BCcgProtocolEOMetadata protocolMetadata = BCcgProtocolEOMetadata.protocol;
		aQuery.leftJoin(protocolMetadata).on(protocolExpression.eq(protocolMetadata.protocolId));

		BCcgProtocolBaseConditionEOMetadata protocolBaseConditionMetadata = BCcgProtocolBaseConditionEOMetadata.protocolBaseCondition;
		aQuery.leftJoin(protocolMetadata.protocolBaseCondition, protocolBaseConditionMetadata);

		BCcgProtocolTypeEOMetadata protocolTypeMetadata = BCcgProtocolTypeEOMetadata.protocolType;
		aQuery.leftJoin(protocolBaseConditionMetadata.protocolType, protocolTypeMetadata);

		ComparableExpression<BCcDataId> marketMandantIdExpression = new Coalesce<BCcDataId>(
				protocolTypeMetadata.marketMandant.marketMandantId,
				aFinancialApprovalEOMetadata.marketMandant.marketMandantId).getValue();

		BCcgMarketMandantEOMetadata marketMandantMetadata = BCcgMarketMandantEOMetadata.marketMandant;
		aQuery.leftJoin(marketMandantMetadata).on(marketMandantIdExpression.eq(marketMandantMetadata.marketMandantId));

		aQuery.where(aAppendMarketMandantCondition.apply(marketMandantMetadata));
	}

	@Override
	public List<BCiFinancialApprovalAuthorizationFlatItemOTO> getFinancialApprovalAuthorizationItemList(
			BCcDataId aFinancialApprovalId, BCiDataFilterITO<?> aDataFilter) {
		BCcFinancialApprovalAuthorizationForGridQueryBuilder queryBuilder = createFinancialApprovalAuthorizationForGridQueryBuilder(
				aFinancialApprovalId);
		HibernateQuery<BCiFinancialApprovalAuthorizationFlatItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, true, true);

		List<BCiFinancialApprovalAuthorizationFlatItemOTO> list = findAll(query, aDataFilter);
		return list;
	}

	@Override
	public Long getFinancialApprovalAuthorizationItemCount(
			BCcDataId aFinancialApprovalId, BCiDataFilterITO<?> aDataFilter) {
		BCcFinancialApprovalAuthorizationForGridQueryBuilder queryBuilder = createFinancialApprovalAuthorizationForGridQueryBuilder(
				aFinancialApprovalId);
		HibernateQuery<BCiFinancialApprovalAuthorizationFlatItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, false, false);

		Long count = getCount(query);
		return count;
	}

	private BCcFinancialApprovalAuthorizationForGridQueryBuilder createFinancialApprovalAuthorizationForGridQueryBuilder(BCcDataId aFinancialApprovalId) {
		return new BCcFinancialApprovalAuthorizationForGridQueryBuilder(aFinancialApprovalId);
	}

	/* Financial Approval Authorization Ranking Group */

	@Override
	public BCcFinancialApprovalAuthorizationRankingGroupEO getFinancialApprovalAuthorizationRankingGroup(
			BCcDataId aFinancialApprovalAuthorizationRankingGroupId,
			LockMode aLockMode) {
		BCcFinancialApprovalAuthorizationRankingGroupEO financialApprovalAuthorizationRankingGroupEO = resolveData(
				BCcFinancialApprovalAuthorizationRankingGroupEO.class,
				aFinancialApprovalAuthorizationRankingGroupId,
				aLockMode);
		return financialApprovalAuthorizationRankingGroupEO;
	}

	@Override
	public BCcFinancialApprovalAuthorizationRankingGroupEO insertFinancialApprovalAuthorizationRankingGroup(
			BCcFinancialApprovalAuthorizationRankingGroupEO aFinancialApprovalAuthorizationRankingGroupEO) {

		BCcFinancialApprovalAuthorizationRankingGroupEO financialApprovalAuthorizationRankingGroupEO = insertData(
				aFinancialApprovalAuthorizationRankingGroupEO,
				true);

		financialApprovalAuthorizationRankingGroupEO.getFinancialApproval()
				.getFinancialApprovalAuthorizationRankingGroupCollection().add(financialApprovalAuthorizationRankingGroupEO);

		return financialApprovalAuthorizationRankingGroupEO;
	}

	@Override
	public List<BCcDataId> getFinancialApprovalAuthorizationRankingGroupIdList(
			BCnFinancialApprovalState aFinancialApprovalState, BCnFinancialApprovalAuthorizationState aFinancialApprovalAuthorizationGroupState,
			BCcDateRange aValidationStartedDateRange,
			BCcDateRange aNotificationSentAtDateRange,
			Boolean aNotificationSentAtIsNull) {

		BCcgFinancialApprovalAuthorizationRankingGroupEOMetadata metadata = BCcgFinancialApprovalAuthorizationRankingGroupEOMetadata.financialApprovalAuthorizationRankingGroup;
		HibernateQuery<BCcFinancialApprovalAuthorizationRankingGroupEO> query = createDetachedQueryFrom(metadata);

		if (aFinancialApprovalState != null) {
			query.where(metadata.financialApproval.financialApprovalState.eq(aFinancialApprovalState));
		}

		if (aFinancialApprovalAuthorizationGroupState != null) {
			query.where(metadata.authorizationState.eq(aFinancialApprovalAuthorizationGroupState));
		}

		if (aValidationStartedDateRange != null) {
			query.where(metadata.validationStartedAt.between(aValidationStartedDateRange));
		}

		if (aNotificationSentAtDateRange != null) {
			query.where(metadata.notificationSentAt.between(aNotificationSentAtDateRange));
		}

		if (aNotificationSentAtIsNull != null) {
			if (aNotificationSentAtIsNull) {
				query.where(metadata.notificationSentAt.isNull());
			}
			else {
				query.where(metadata.notificationSentAt.isNotNull());
			}
		}

		List<BCcDataId> list = findAll(query.select(metadata.financialApprovalAuthorizationRankingGroupId));
		return list;
	}

	/* Financial Approval Request */

	@Override
	public BCcFinancialApprovalRequestEO insertFinancialApprovalRequest(
			BCcFinancialApprovalRequestEO aFinancialApprovalRequestEO) {
		BCcFinancialApprovalRequestEO financialApprovalRequestEO = insertData(aFinancialApprovalRequestEO, true);
		return financialApprovalRequestEO;
	}

	@Override
	public BCcFinancialApprovalRequestEO getFinancialApprovalRequest(BCcDataId aFinancialApprovalRequestId, LockMode aLockMode) {
		BCcFinancialApprovalRequestEO financialApprovalRequestEO = resolveData(
				BCcFinancialApprovalRequestEO.class,
				aFinancialApprovalRequestId,
				aLockMode);
		return financialApprovalRequestEO;
	}

	@Override
	public List<BCiFinancialApprovalRequestItemOTO> getFinancialApprovalRequestItemList(
			BCcDataId aFinancialApprovalId,
			Collection<BCcDataId> aFinancialApprovalAuthorizationGroupIdCollection,
			BCiDataFilterITO<?> aDataFilter) {
		BCcFinancialApprovalRequestForGridQueryBuilder queryBuilder = createFinancialApprovalRequestForGridQueryBuilder(
				aFinancialApprovalId,
				aFinancialApprovalAuthorizationGroupIdCollection);
		HibernateQuery<BCiFinancialApprovalRequestItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, true, true);

		List<BCiFinancialApprovalRequestItemOTO> list = findAll(query, aDataFilter);
		return list;
	}

	@Override
	public Long getFinancialApprovalRequestItemCount(
			BCcDataId aFinancialApprovalId,
			Collection<BCcDataId> aFinancialApprovalAuthorizationGroupIdCollection,
			BCiDataFilterITO<?> aDataFilter) {
		BCcFinancialApprovalRequestForGridQueryBuilder queryBuilder = createFinancialApprovalRequestForGridQueryBuilder(
				aFinancialApprovalId,
				aFinancialApprovalAuthorizationGroupIdCollection);
		HibernateQuery<BCiFinancialApprovalRequestItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, false, false);

		Long count = getCount(query);
		return count;
	}

	private BCcFinancialApprovalRequestForGridQueryBuilder createFinancialApprovalRequestForGridQueryBuilder(
			BCcDataId aFinancialApprovalId,
			Collection<BCcDataId> aFinancialApprovalAuthorizationGroupIdCollection) {
		return new BCcFinancialApprovalRequestForGridQueryBuilder(aFinancialApprovalId, aFinancialApprovalAuthorizationGroupIdCollection);
	}

	/* Financial Approval Request Type */

	@Override
	public BCcFinancialApprovalRequestTypeEO getFinancialApprovalRequestType(BCcDataId aFinancialApprovalRequestTypeId, LockMode aLockMode) {
		BCcFinancialApprovalRequestTypeEO financialApprovalRequestTypeEO = resolveData(
				BCcFinancialApprovalRequestTypeEO.class,
				aFinancialApprovalRequestTypeId,
				aLockMode);
		return financialApprovalRequestTypeEO;
	}

	@Override
	public BCcFinancialApprovalRequestTypeEO insertFinancialApprovalRequestType(BCcFinancialApprovalRequestTypeEO aFinancialApprovalRequestTypeEO) {
		BCcFinancialApprovalRequestTypeEO financialApprovalRequestTypeEO = insertData(aFinancialApprovalRequestTypeEO, true);
		return financialApprovalRequestTypeEO;
	}

	@Override
	public void deleteFinancialApprovalRequestType(BCcFinancialApprovalRequestTypeEO aFinancialApprovalRequestTypeEO) {
		deleteData(aFinancialApprovalRequestTypeEO);
	}

	@Override
	public boolean resolveIsFinancialApprovalRequestTypeReferenced(BCcDataId aFinancialApprovalRequestTypeId) {

		boolean referenced = BCsQueryDslDaoUtils.resolveIsDataReferenced(
				new ArrayList<>(Collections.singletonList(
						BCcgFinancialApprovalRequestEOMetadata.financialApprovalRequest)),
				new ArrayList<>(Collections.singletonList(
						BCcgFinancialApprovalRequestEOMetadata.financialApprovalRequest.financialApprovalRequestType.financialApprovalRequestTypeId)),
				aFinancialApprovalRequestTypeId,
				getQueryDslTemplate());

		return referenced;
	}

	@Override
	public List<BCcFinancialApprovalRequestTypeEO> getFinancialApprovalRequestTypeList(String aFinancialApprovalRequestTypeName) {
		BCcgFinancialApprovalRequestTypeEOMetadata metadata = BCcgFinancialApprovalRequestTypeEOMetadata.financialApprovalRequestType;
		HibernateQuery<BCcFinancialApprovalRequestTypeEO> query = createDetachedQueryFrom(metadata);

		if (aFinancialApprovalRequestTypeName != null) {
			query.where(metadata.requestTypeName.equalsIgnoreCase(aFinancialApprovalRequestTypeName));
		}

		List<BCcFinancialApprovalRequestTypeEO> result = findAll(query);
		return result;
	}

	@Override
	public List<BCiFinancialApprovalRequestTypeItemOTO> getFinancialApprovalRequestTypeItemList(BCiDataFilterITO<?> aDataFilter) {
		BCcQueryBuilder<BCiFinancialApprovalRequestTypeItemOTO> queryBuilder = createFinancialApprovalRequestTypeForGridQueryBuilder();
		HibernateQuery<BCiFinancialApprovalRequestTypeItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, true, true);

		List<BCiFinancialApprovalRequestTypeItemOTO> list = findAll(query, aDataFilter);
		return list;
	}

	@Override
	public Long getFinancialApprovalRequestTypeItemCount(BCiDataFilterITO<?> aDataFilter) {
		BCcQueryBuilder<BCiFinancialApprovalRequestTypeItemOTO> queryBuilder = createFinancialApprovalRequestTypeForGridQueryBuilder();
		HibernateQuery<BCiFinancialApprovalRequestTypeItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, false, false);

		Long count = getCount(query);
		return count;
	}

	private BCcQueryBuilder<BCiFinancialApprovalRequestTypeItemOTO> createFinancialApprovalRequestTypeForGridQueryBuilder() {
		return new BCcFinancialApprovalRequestTypeQueryBuilder();
	}

	/* Financial approval request message */

	@Override
	public BCcFinancialApprovalRequestMessageEO insertFinancialApprovalRequestMessage(BCcFinancialApprovalRequestMessageEO aFinancialApprovalRequestMessageEO) {
		BCcFinancialApprovalRequestMessageEO financialApprovalRequestMessageEO = insertData(aFinancialApprovalRequestMessageEO, true);
		return financialApprovalRequestMessageEO;
	}

	@Override
	public BCcFinancialApprovalRequestMessageDocumentEO getFinancialApprovalRequestMessageDocument(
			BCcDataId aFinancialApprovalRequestMessageDocumentId, LockMode aLockMode) {
		BCcFinancialApprovalRequestMessageDocumentEO financialApprovalRequestMessageDocumentEO = resolveData(
				BCcFinancialApprovalRequestMessageDocumentEO.class,
				aFinancialApprovalRequestMessageDocumentId,
				aLockMode);
		return financialApprovalRequestMessageDocumentEO;
	}

	@Override
	public BCcFinancialApprovalRequestMessageDocumentEO insertFinancialApprovalRequestMessageDocument(
			BCcFinancialApprovalRequestMessageDocumentEO aFinancialApprovalRequestMessageDocumentEO) {
		BCcFinancialApprovalRequestMessageDocumentEO financialApprovalRequestMessageDocumentEO = insertData(
				aFinancialApprovalRequestMessageDocumentEO,
				true);
		return financialApprovalRequestMessageDocumentEO;
	}

	/* Financial approval authorization group */

	@Override
	public BCcFinancialApprovalAuthorizationGroupEO getFinancialApprovalAuthorizationGroup(
			BCcDataId aFinancialApprovalAuthorizationGroupId,
			LockMode aLockMode) {
		BCcFinancialApprovalAuthorizationGroupEO financialApprovalAuthorizationGroupEO = resolveData(
				BCcFinancialApprovalAuthorizationGroupEO.class,
				aFinancialApprovalAuthorizationGroupId,
				LockMode.NONE);
		return financialApprovalAuthorizationGroupEO;
	}

	@Override
	public BCcFinancialApprovalAuthorizationGroupEO findFinancialApprovalUserRoleDependantAuthorizationGroup(
			BCcDataId aFinancialApprovalId, BCnUserRole aUserRole) {

		BCcgFinancialApprovalAuthorizationGroupEOMetadata metadata = BCcgFinancialApprovalAuthorizationGroupEOMetadata.financialApprovalAuthorizationGroup;
		HibernateQuery<BCcFinancialApprovalAuthorizationGroupEO> query = createDetachedQueryFrom(metadata);

		appendFinancialApprovalAuthorizationGroupCondition(
				query,
				metadata,
				aFinancialApprovalId,
				aUserRole,
				null);
		query.where(metadata.authorizationGroupType.eq(BCnFinancialApprovalAuthorizationGroupType.USER_ROLE_DEPENDENT_GROUP));

		BCcFinancialApprovalAuthorizationGroupEO approvalAuthorizationGroupEO = findUniqueByQuery(query, false);
		return approvalAuthorizationGroupEO;
	}

	@Override
	public BCcFinancialApprovalAuthorizationGroupEO findFinancialApprovalCreatorAuthorizationGroup() {
		BCcgFinancialApprovalAuthorizationGroupEOMetadata metadata = BCcgFinancialApprovalAuthorizationGroupEOMetadata.financialApprovalAuthorizationGroup;
		HibernateQuery<BCcFinancialApprovalAuthorizationGroupEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.authorizationGroupType.eq(BCnFinancialApprovalAuthorizationGroupType.FINANCIAL_APPROVAL_CREATOR));

		BCcFinancialApprovalAuthorizationGroupEO approvalAuthorizationGroupEO = findUniqueByQuery(query, false);
		return approvalAuthorizationGroupEO;
	}

	@Override
	public List<BCcFinancialApprovalAuthorizationGroupEO> getFinancialApprovalAuthorizationGroupList(
			Collection<BCcDataId> aFinancialApprovalAuthorizationGroupIdCollection,
			Collection<BCcDataId> aExcludedFinancialApprovalAuthorizationGroupIdCollection,
			BCnFinancialApprovalAuthorizationGroupType aAuthorizationGroupType,
			BCnFinancialApprovalAuthorizationLevel aAuthorizationLevel,
			BCnUserRole aUserRole,
			BCcDataId aFinancialApprovalId,
			String aSearchPattern) {

		BCcgFinancialApprovalAuthorizationGroupEOMetadata metadata = BCcgFinancialApprovalAuthorizationGroupEOMetadata.financialApprovalAuthorizationGroup;
		HibernateQuery<BCcFinancialApprovalAuthorizationGroupEO> query = createDetachedQueryFrom(metadata);

		appendFinancialApprovalAuthorizationGroupCondition(
				query,
				metadata,
				aFinancialApprovalId,
				aUserRole,
				aFinancialApprovalAuthorizationGroupIdCollection);

		if (aExcludedFinancialApprovalAuthorizationGroupIdCollection != null) {
			query.where(metadata.financialApprovalAuthorizationGroupId.notIn(aExcludedFinancialApprovalAuthorizationGroupIdCollection));
		}
		if (aAuthorizationGroupType != null) {
			query.where(metadata.authorizationGroupType.eq(aAuthorizationGroupType));
		}
		if (aAuthorizationLevel != null) {
			query.where(metadata.authorizationLevel.eq(aAuthorizationLevel));
		}
		if (aSearchPattern != null) {
			query.where(metadata.authorizationGroupName.startsWithIgnoreCase(aSearchPattern));
		}
		List<BCcFinancialApprovalAuthorizationGroupEO> result = findAll(query);
		return result;
	}

	private void appendFinancialApprovalAuthorizationGroupCondition(
			HibernateQuery<?> aQuery,
			BCcgFinancialApprovalAuthorizationGroupEOMetadata aMetadata,
			BCcDataId aFinancialApprovalId,
			BCnUserRole aUserRole,
			Collection<BCcDataId> aFinancialApprovalAuthorizationGroupIdCollection) {

		if (aUserRole != null) {
			aQuery.where(aMetadata.userRoleDefinition.userRole.eq(aUserRole));
		}

		if (aFinancialApprovalId != null) {
			BCcgFinancialApprovalAuthorizationEOMetadata financialApprovalAuthorizationMetadata = BCcgFinancialApprovalAuthorizationEOMetadata.financialApprovalAuthorization;

			HibernateQuery<Object> subQuery = createDetachedQueryFrom(financialApprovalAuthorizationMetadata);

			subQuery.where(financialApprovalAuthorizationMetadata.financialApprovalAuthorizationRankingGroup.financialApproval.financialApprovalId.eq(
					aFinancialApprovalId));

			subQuery.where(financialApprovalAuthorizationMetadata.financialApprovalAuthorizationGroup.eq(aMetadata));

			aQuery.where(subQuery.select(financialApprovalAuthorizationMetadata.financialApprovalAuthorizationId).exists());
		}

		if (aFinancialApprovalAuthorizationGroupIdCollection != null) {
			aQuery.where(aMetadata.financialApprovalAuthorizationGroupId.in(aFinancialApprovalAuthorizationGroupIdCollection, false));
		}
	}

	/* Financial Approval Customer Category */

	@Override
	public BCcFinancialApprovalCustomerCategoryEO getFinancialApprovalCustomerCategory(
			BCcDataId aFinancialApprovalCustomerCategoryId, LockMode aLockMode) {
		BCcFinancialApprovalCustomerCategoryEO financialApprovalCustomerCategoryEO = resolveData(
				BCcFinancialApprovalCustomerCategoryEO.class,
				aFinancialApprovalCustomerCategoryId,
				aLockMode);
		return financialApprovalCustomerCategoryEO;
	}

	@Override
	public List<BCcFinancialApprovalCustomerCategoryEO> getFinancialApprovalCustomerCategoryList(
			BCcDataId aCustomerBusinessTypeId,
			Collection<BCcDataId> aCustomerBusinessTypeIdCollection) {

		BCcgFinancialApprovalCustomerCategoryEOMetadata metadata = BCcgFinancialApprovalCustomerCategoryEOMetadata.financialApprovalCustomerCategory;
		HibernateQuery<BCcFinancialApprovalCustomerCategoryEO> query = createDetachedQueryFrom(metadata);

		if (aCustomerBusinessTypeId != null || aCustomerBusinessTypeIdCollection != null) {
			BCcgFinancialApprovalCustomerCategoryRelationEOMetadata financialApprovalCustomerCategoryRelationMetadata = BCcgFinancialApprovalCustomerCategoryRelationEOMetadata.financialApprovalCustomerCategoryRelation;

			HibernateQuery<Object> subQuery = createDetachedQueryFrom(financialApprovalCustomerCategoryRelationMetadata);
			subQuery.where(financialApprovalCustomerCategoryRelationMetadata.financialApprovalCustomerCategory.eq(metadata));

			if (aCustomerBusinessTypeId != null) {
				subQuery.where(financialApprovalCustomerCategoryRelationMetadata.customerBusinessType.customerBusinessTypeId.eq(
						aCustomerBusinessTypeId));
			}
			if (aCustomerBusinessTypeIdCollection != null) {
				subQuery.where(financialApprovalCustomerCategoryRelationMetadata.customerBusinessType.customerBusinessTypeId.in(
						aCustomerBusinessTypeIdCollection,
						false));
			}
			query.where(subQuery.exists());
		}

		List<BCcFinancialApprovalCustomerCategoryEO> list = findAll(query);
		return list;
	}

	/* Financial Approval Car Segment */

	@Override
	public BCcFinancialApprovalCarSegmentEO getFinancialApprovalCarSegment(
			BCcDataId aFinancialApprovalCarSegmentId, LockMode aLockMode) {
		BCcFinancialApprovalCarSegmentEO financialApprovalCarSegmentEO = resolveData(
				BCcFinancialApprovalCarSegmentEO.class,
				aFinancialApprovalCarSegmentId,
				aLockMode);
		return financialApprovalCarSegmentEO;
	}

	@Override
	public List<BCcFinancialApprovalCarSegmentEO> getFinancialApprovalCarSegmentList(
			Collection<BCnCarUtilizationType> aCarUtilizationTypeCollection,
			Boolean aIsDefault) {

		BCcgFinancialApprovalCarSegmentEOMetadata metadata = BCcgFinancialApprovalCarSegmentEOMetadata.financialApprovalCarSegment;
		HibernateQuery<BCcFinancialApprovalCarSegmentEO> query = createDetachedQueryFrom(metadata);

		if (aCarUtilizationTypeCollection != null) {
			query.where(BCsQueryPredicateUtils.createInPredicate(metadata.carUtilizationType, aCarUtilizationTypeCollection, false));
		}

		if (aIsDefault != null) {
			query.where(metadata.isDefault.eq(aIsDefault));
		}

		List<BCcFinancialApprovalCarSegmentEO> list = findAll(query);
		return list;
	}

	/* Financial Approval Document */

	@Override
	public BCcFinancialApprovalDocumentEO getFinancialApprovalDocument(BCcDataId aFinancialApprovalDocumentId, LockMode aLockMode) {
		BCcFinancialApprovalDocumentEO financialApprovalDocumentEO = resolveData(
				BCcFinancialApprovalDocumentEO.class,
				aFinancialApprovalDocumentId,
				aLockMode);
		return financialApprovalDocumentEO;
	}

	@Override
	public BCcFinancialApprovalDocumentEO insertFinancialApprovalDocument(BCcFinancialApprovalDocumentEO aFinancialApprovalDocumentEO) {

		BCcFinancialApprovalDocumentEO financialApprovalDocumentEO = insertData(aFinancialApprovalDocumentEO, true);

		BCcFinancialApprovalEO financialApprovalEO = aFinancialApprovalDocumentEO.getFinancialApproval();
		financialApprovalEO.getFinancialApprovalDocumentCollection().add(aFinancialApprovalDocumentEO);

		return financialApprovalDocumentEO;
	}

	@Override
	public void deleteFinancialApprovalDocument(BCcFinancialApprovalDocumentEO aFinancialApprovalDocumentEO) {

		BCcFinancialApprovalEO financialApprovalEO = aFinancialApprovalDocumentEO.getFinancialApproval();
		financialApprovalEO.getFinancialApprovalDocumentCollection().remove(aFinancialApprovalDocumentEO);

		deleteData(aFinancialApprovalDocumentEO);
	}

	/* External financial approval document */

	@Override
	public BCcExternalFinancialApprovalDocumentEO getExternalFinancialApprovalDocument(
			BCcDataId aExternalFinancialApprovalDocumentId,
			LockMode aLockMode) {
		BCcExternalFinancialApprovalDocumentEO externalFinancialApprovalDocumentEO = resolveData(
				BCcExternalFinancialApprovalDocumentEO.class,
				aExternalFinancialApprovalDocumentId,
				aLockMode);
		return externalFinancialApprovalDocumentEO;
	}

	@Override
	public BCcExternalFinancialApprovalDocumentEO insertExternalFinancialApprovalDocument(BCcExternalFinancialApprovalDocumentEO aExternalFinancialApprovalDocumentEO) {
		BCcExternalFinancialApprovalDocumentEO externalFinancialApprovalDocumentEO = insertData(aExternalFinancialApprovalDocumentEO, true);
		externalFinancialApprovalDocumentEO.getFinancialApprovalDocument().getExternalFinancialApprovalDocumentCollection().add(
				externalFinancialApprovalDocumentEO);
		return externalFinancialApprovalDocumentEO;
	}

	@Override
	public List<BCcDataId> getExternalFinancialApprovalDocumentIdList(
			Collection<BCcDataId> aMarketMandantIdCollection,
			String aExternalSystemCode,
			Boolean aIsExportRequired,
			BCcDataId aLastExternalSystemLogId) {

		BCcgExternalFinancialApprovalDocumentEOMetadata metadata = BCcgExternalFinancialApprovalDocumentEOMetadata.externalFinancialApprovalDocument;
		HibernateQuery<BCcExternalFinancialApprovalDocumentEO> query = createDetachedQueryFrom(metadata);

		if (aMarketMandantIdCollection != null) {
			BCcgFinancialApprovalEOMetadata financialApprovalMetadata = BCcgFinancialApprovalEOMetadata.financialApproval;
			query.join(metadata.financialApprovalDocument.financialApproval, financialApprovalMetadata);

			appendFinancialApprovalMarketMandantCondition(query, financialApprovalMetadata, aMarketMandantIdCollection);
		}
		if (aExternalSystemCode != null) {
			query.where(metadata.externalSystem.externalSystemCode.eq(aExternalSystemCode));
		}
		if (aIsExportRequired != null) {
			query.where(metadata.isExportRequired.eq(aIsExportRequired));
		}
		if (aLastExternalSystemLogId != null) {
			query.where(metadata.lastExternalExportLog.externalSystemLog.externalSystemLogId.eq(aLastExternalSystemLogId));
		}

		List<BCcDataId> result = findAll(query.select(metadata.externalFinancialApprovalDocumentId));
		return result;
	}

	@Override
	public BCcExternalFinancialApprovalDocumentLogEO insertExternalFinancialApprovalDocumentLog(BCcExternalFinancialApprovalDocumentLogEO aExternalFinancialApprovalDocumentLogEO) {
		BCcExternalFinancialApprovalDocumentLogEO externalFinancialApprovalDocumentLogEO = insertData(
				aExternalFinancialApprovalDocumentLogEO,
				true);
		externalFinancialApprovalDocumentLogEO.getExternalFinancialApprovalDocument().getExternalLogCollection().add(
				externalFinancialApprovalDocumentLogEO);

		return externalFinancialApprovalDocumentLogEO;
	}

	@Override
	public void deleteExternalFinancialApprovalDocumentLog(BCcExternalFinancialApprovalDocumentLogEO aExternalFinancialApprovalDocumentLogEO) {
		BCsCommonDaoUtils.releaseExternalSystemExportLog(
				aExternalFinancialApprovalDocumentLogEO.getExternalFinancialApprovalDocument(),
				aExternalFinancialApprovalDocumentLogEO);
		deleteData(aExternalFinancialApprovalDocumentLogEO);
	}

	@Override
	public BCcFinancialApprovalDocumentTypeEO getFinancialApprovalDocumentType(
			BCcDataId aFinancialApprovalDocumentTypeId,
			LockMode aLockMode) {

		BCcFinancialApprovalDocumentTypeEO financialApprovalDocumentTypeEO =
				resolveData(BCcFinancialApprovalDocumentTypeEO.class, aFinancialApprovalDocumentTypeId, aLockMode);

		return financialApprovalDocumentTypeEO;
	}

	@Override
	public BCcFinancialApprovalDocumentTypeEO getDealSheetFinancialApprovalDocumentType() {
		BCcgFinancialApprovalDocumentTypeEOMetadata metadata = BCcgFinancialApprovalDocumentTypeEOMetadata.financialApprovalDocumentType;

		return findUniqueByPredicates(
				metadata,
				true,
				metadata.isDealSheet.isTrue());
	}

	@Override
	public BCcFinancialApprovalDocumentTypeEO insertFinancialApprovalDocumentType(BCcFinancialApprovalDocumentTypeEO aFinancialApprovalDocumentTypeEO) {
		return insertData(aFinancialApprovalDocumentTypeEO, true);
	}

	@Override
	public void deleteFinancialApprovalDocumentType(BCcFinancialApprovalDocumentTypeEO aFinancialApprovalDocumentTypeEO) {
		deleteData(aFinancialApprovalDocumentTypeEO);
	}

	@Override
	public boolean resolveIsFinancialApprovalDocumentTypeReferenced(BCcDataId aFinancialApprovalDocumentTypeId) {

		boolean referenced = BCsQueryDslDaoUtils.resolveIsDataReferenced(
				List.of(BCcgFinancialApprovalDocumentEOMetadata.financialApprovalDocument),
				List.of(BCcgFinancialApprovalDocumentEOMetadata.financialApprovalDocument.financialApprovalDocumentType.financialApprovalDocumentTypeId),
				aFinancialApprovalDocumentTypeId,
				getQueryDslTemplate());

		return referenced;
	}

	@Override
	public List<BCcFinancialApprovalDocumentTypeEO> getFinancialApprovalDocumentTypeList(String aDocumentTypeName) {

		BCcgFinancialApprovalDocumentTypeEOMetadata metadata = BCcgFinancialApprovalDocumentTypeEOMetadata.financialApprovalDocumentType;
		HibernateQuery<BCcFinancialApprovalDocumentTypeEO> query = createDetachedQueryFrom(metadata);

		if (aDocumentTypeName != null) {
			query.where(metadata.documentTypeName.equalsIgnoreCase(aDocumentTypeName));
		}

		List<BCcFinancialApprovalDocumentTypeEO> list = findAll(query);
		return list;
	}

	@Override
	public List<BCiFinancialApprovalDocumentTypeItemOTO> getFinancialApprovalDocumentTypeItemList(BCiDataFilterITO<?> aDataFilter) {

		BCcQueryBuilder<BCiFinancialApprovalDocumentTypeItemOTO> queryBuilder = createFinancialApprovalDocumentTypeQueryBuilder();
		HibernateQuery<BCiFinancialApprovalDocumentTypeItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, true, true);

		List<BCiFinancialApprovalDocumentTypeItemOTO> list = findAll(query, aDataFilter);
		return list;
	}

	@Override
	public Long getFinancialApprovalDocumentTypeItemCount(BCiDataFilterITO<?> aDataFilter) {
		BCcQueryBuilder<BCiFinancialApprovalDocumentTypeItemOTO> queryBuilder = createFinancialApprovalDocumentTypeQueryBuilder();
		HibernateQuery<BCiFinancialApprovalDocumentTypeItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, false, false);

		Long count = getCount(query);
		return count;
	}

	private BCcQueryBuilder<BCiFinancialApprovalDocumentTypeItemOTO> createFinancialApprovalDocumentTypeQueryBuilder() {
		return new BCcFinancialApprovalDocumentTypeQueryBuilder();
	}

	/* Financial approval type */

	@Override
	public BCcFinancialApprovalTypeEO getFinancialApprovalType(
			BCcDataId aFinancialApprovalTypeId, LockMode aLockMode) {
		BCcFinancialApprovalTypeEO financialApprovalTypeEO = resolveData(
				BCcFinancialApprovalTypeEO.class,
				aFinancialApprovalTypeId,
				aLockMode);

		return financialApprovalTypeEO;
	}

	@Override
	public BCcFinancialApprovalTypeEO findActiveFinancialApprovalType(
			BCcDataId aMarketId,
			BCcDataId aMandantId,
			BCcDataId aFinancialApprovalCustomerCategoryId,
			BCnFinancialApprovalTypeCarUtilizationType aCarUtilizationType) {

		BCcgFinancialApprovalTypeEOMetadata metadata = BCcgFinancialApprovalTypeEOMetadata.financialApprovalType;
		HibernateQuery<BCcFinancialApprovalTypeEO> query = createDetachedQueryFrom(metadata);

		BCcgFinancialApprovalTypeCustomerCategoryEOMetadata customerCategoryMetadata = BCcgFinancialApprovalTypeCustomerCategoryEOMetadata.financialApprovalTypeCustomerCategory;
		HibernateQuery<BCcFinancialApprovalTypeCustomerCategoryEO> subQuery = createDetachedQueryFrom(customerCategoryMetadata);

		subQuery.where(customerCategoryMetadata.financialApprovalType.eq(metadata))
				.where(customerCategoryMetadata.financialApprovalCustomerCategory.financialApprovalCustomerCategoryId.eq(
						aFinancialApprovalCustomerCategoryId));

		query.where(metadata.marketMandant.market.marketId.eq(aMarketId))
				.where(metadata.marketMandant.mandant.mandantId.eq(aMandantId))
				.where(metadata.carUtilizationType.eq(aCarUtilizationType))
				.where(subQuery.exists());

		query.where(metadata.currentFinancialApprovalTypeVersion.financialApprovalTypeState.in(BCnFinancialApprovalTypeState.ACTIVE));

		BCcFinancialApprovalTypeEO financialApprovalTypeEO = findUniqueByQuery(query, false);
		return financialApprovalTypeEO;
	}

	@Override
	public BCcFinancialApprovalTypeEO insertFinancialApprovalType(BCcFinancialApprovalTypeEO aFinancialApprovalTypeEO) {
		BCcFinancialApprovalTypeEO financialApprovalTypeEO = insertData(aFinancialApprovalTypeEO, true);
		return financialApprovalTypeEO;
	}

	@Override
	public void deleteFinancialApprovalType(BCcFinancialApprovalTypeEO aFinancialApprovalTypeEO) {

		BCsQueryDslDaoUtils.deleteReferents(
				List.of(
						BCcgFinancialApprovalTypeAuthorizationTransactionEOMetadata.financialApprovalTypeAuthorizationTransaction),
				List.of(
						BCcgFinancialApprovalTypeAuthorizationTransactionEOMetadata.financialApprovalTypeAuthorizationTransaction.financialApprovalTypeVersion.financialApprovalType.financialApprovalTypeId),
				aFinancialApprovalTypeEO.getFinancialApprovalTypeId(),
				getQueryDslTemplate(),
				getHibernateTemplate());

		BCcgFinancialApprovalTypeAuthorizationTransactionEOMetadata metadata = BCcgFinancialApprovalTypeAuthorizationTransactionEOMetadata.financialApprovalTypeAuthorizationTransaction;
		BCcgFinancialApprovalTypeAuthorizationEOMetadata financialApprovalTypeAuthorizationMetadata = BCcgFinancialApprovalTypeAuthorizationEOMetadata.financialApprovalTypeAuthorization;

		HibernateQuery<BCcFinancialApprovalTypeAuthorizationTransactionEO> query = createDetachedQueryFrom(metadata);
		query.join(metadata.financialApprovalTypeAuthorization, financialApprovalTypeAuthorizationMetadata);

		query.where(financialApprovalTypeAuthorizationMetadata.financialApprovalTypeVersion.financialApprovalType.financialApprovalTypeId.eq(
				aFinancialApprovalTypeEO.getFinancialApprovalTypeId()));
		List<BCcFinancialApprovalTypeAuthorizationTransactionEO> list = findAll(query);
		list.forEach(this::deleteFinancialApprovalTypeAuthorizationTransaction);

		deleteData(aFinancialApprovalTypeEO);
	}

	@Override
	public List<BCcFinancialApprovalTypeEO> getFinancialApprovalTypeList(
			BCcDataId aMarketId,
			BCcDataId aMandantId,
			Collection<BCcDataId> aFinancialApprovalCustomerCategoryIdCollection,
			BCnFinancialApprovalTypeCarUtilizationType aCarUtilizationType,
			String aFinancialApprovalTypeName,
			BCnFinancialApprovalTypeState aFinancialApprovalTypeState) {

		BCcgFinancialApprovalTypeEOMetadata metadata = BCcgFinancialApprovalTypeEOMetadata.financialApprovalType;
		HibernateQuery<BCcFinancialApprovalTypeEO> query = createDetachedQueryFrom(metadata);

		if (aMarketId != null) {
			query.where(metadata.marketMandant.market.marketId.eq(aMarketId));
		}
		if (aMandantId != null) {
			query.where(metadata.marketMandant.mandant.mandantId.eq(aMandantId));
		}
		if (aFinancialApprovalCustomerCategoryIdCollection != null) {
			BCcgFinancialApprovalTypeCustomerCategoryEOMetadata customerCategoryMetadata = BCcgFinancialApprovalTypeCustomerCategoryEOMetadata.financialApprovalTypeCustomerCategory;
			HibernateQuery<BCcFinancialApprovalTypeCustomerCategoryEO> subQuery = createDetachedQueryFrom(customerCategoryMetadata);

			subQuery.where(customerCategoryMetadata.financialApprovalType.eq(metadata))
					.where(customerCategoryMetadata.financialApprovalCustomerCategory.financialApprovalCustomerCategoryId.in(
							aFinancialApprovalCustomerCategoryIdCollection));
			query.where(subQuery.exists());
		}
		if (aCarUtilizationType != null) {
			query.where(metadata.carUtilizationType.eq(aCarUtilizationType));
		}
		if (aFinancialApprovalTypeName != null) {
			query.where(metadata.financialApprovalTypeName.eq(aFinancialApprovalTypeName));
		}
		if (aFinancialApprovalTypeState != null) {
			query.where(metadata.currentFinancialApprovalTypeVersion.financialApprovalTypeState.eq(aFinancialApprovalTypeState));
		}

		List<BCcFinancialApprovalTypeEO> resultList = findAll(query);
		return resultList;
	}

	@Override
	public List<BCiFinancialApprovalTypeItemOTO> getFinancialApprovalTypeItemList(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCiDataFilterITO<?> aDataFilter) {
		BCcFinancialApprovalTypeForGridQueryBuilder queryBuilder = createFinancialApprovalTypeForGridQueryBuilder(
				aMarketMandantCondition);
		HibernateQuery<BCiFinancialApprovalTypeItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, true, true);

		List<BCiFinancialApprovalTypeItemOTO> list = findAll(query, aDataFilter);
		return list;
	}

	@Override
	public Long getFinancialApprovalTypeItemCount(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCiDataFilterITO<?> aDataFilter) {
		BCcFinancialApprovalTypeForGridQueryBuilder queryBuilder = createFinancialApprovalTypeForGridQueryBuilder(
				aMarketMandantCondition);
		HibernateQuery<BCiFinancialApprovalTypeItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, false, false);

		Long count = getCount(query);
		return count;
	}

	private BCcFinancialApprovalTypeForGridQueryBuilder createFinancialApprovalTypeForGridQueryBuilder(
			BCiMarketMandantCondition aMarketMandantCondition) {
		return new BCcFinancialApprovalTypeForGridQueryBuilder(aMarketMandantCondition);
	}

	@Override
	public BCcFinancialApprovalRequestAuthorizationGroupEO insertFinancialApprovalRequestAuthorizationGroup(
			BCcFinancialApprovalRequestAuthorizationGroupEO aFinancialApprovalRequestAuthorizationGroupEO) {
		BCcFinancialApprovalRequestAuthorizationGroupEO financialApprovalRequestAuthorizationGroupEO = insertData(
				aFinancialApprovalRequestAuthorizationGroupEO,
				true);
		financialApprovalRequestAuthorizationGroupEO.getFinancialApprovalRequest().getFinancialApprovalRequestAuthorizationGroupCollection().add(
				financialApprovalRequestAuthorizationGroupEO);
		return financialApprovalRequestAuthorizationGroupEO;
	}

	@Override
	public BCcFinancialApprovalRequestAuthorizationGroupEO getFinancialApprovalRequestAuthorizationGroup(
			BCcDataId aFinancialApprovalRequestAuthorizationGroupId, LockMode aLockMode) {
		BCcFinancialApprovalRequestAuthorizationGroupEO financialApprovalRequestAuthorizationGroupEO = resolveData(
				BCcFinancialApprovalRequestAuthorizationGroupEO.class,
				aFinancialApprovalRequestAuthorizationGroupId,
				aLockMode);

		return financialApprovalRequestAuthorizationGroupEO;
	}

	@Override
	public BCcFinancialApprovalTypeCustomerCategoryEO insertFinancialApprovalTypeCustomerCategory(BCcFinancialApprovalTypeCustomerCategoryEO aFinancialApprovalTypeCustomerCategoryEO) {
		BCcFinancialApprovalTypeCustomerCategoryEO financialApprovalTypeCustomerCategoryEO = insertData(
				aFinancialApprovalTypeCustomerCategoryEO,
				true);
		financialApprovalTypeCustomerCategoryEO.getFinancialApprovalType().getFinancialApprovalTypeCustomerCategoryCollection().add(
				financialApprovalTypeCustomerCategoryEO);
		return financialApprovalTypeCustomerCategoryEO;
	}

	@Override
	public void deleteFinancialApprovalTypeCustomerCategory(BCcFinancialApprovalTypeCustomerCategoryEO aFinancialApprovalTypeCustomerCategoryEO) {
		aFinancialApprovalTypeCustomerCategoryEO.getFinancialApprovalType().getFinancialApprovalTypeCustomerCategoryCollection().remove(
				aFinancialApprovalTypeCustomerCategoryEO);
		deleteData(aFinancialApprovalTypeCustomerCategoryEO);
	}


	/* Financial approval type version */

	@Override
	public BCcFinancialApprovalTypeVersionEO getFinancialApprovalTypeVersion(BCcDataId aFinancialApprovalTypeVersionId, LockMode aLockMode) {
		BCcFinancialApprovalTypeVersionEO financialApprovalTypeVersionEO = resolveData(
				BCcFinancialApprovalTypeVersionEO.class,
				aFinancialApprovalTypeVersionId,
				aLockMode);
		return financialApprovalTypeVersionEO;
	}

	@Override
	public BCcFinancialApprovalTypeVersionEO insertFinancialApprovalTypeVersion(BCcFinancialApprovalTypeVersionEO aFinancialApprovalTypeVersionEO) {
		BCcFinancialApprovalTypeVersionEO financialApprovalTypeVersionEO = insertData(aFinancialApprovalTypeVersionEO, true);
		financialApprovalTypeVersionEO.getFinancialApprovalType().getFinancialApprovalTypeVersionCollection().add(
				aFinancialApprovalTypeVersionEO);
		return financialApprovalTypeVersionEO;
	}

	@Override
	public void deleteFinancialApprovalTypeVersion(BCcFinancialApprovalTypeVersionEO aFinancialApprovalTypeVersionEO) {

		BCcgFinancialApprovalTypeAuthorizationTransactionEOMetadata financialApprovalTypeAuthorizationTransactionMetadata = BCcgFinancialApprovalTypeAuthorizationTransactionEOMetadata.financialApprovalTypeAuthorizationTransaction;
		BCsQueryDslDaoUtils.processReferencedData(
				financialApprovalTypeAuthorizationTransactionMetadata,
				financialApprovalTypeAuthorizationTransactionMetadata.financialApprovalTypeVersion.financialApprovalTypeVersionId,
				aFinancialApprovalTypeVersionEO.getFinancialApprovalTypeVersionId(),
				this::deleteFinancialApprovalTypeAuthorizationTransaction,
				getQueryDslTemplate());

		aFinancialApprovalTypeVersionEO.getFinancialApprovalType().getFinancialApprovalTypeVersionCollection().remove(
				aFinancialApprovalTypeVersionEO);
		if (BCsObjectUtils.objectsEqual(
				aFinancialApprovalTypeVersionEO.getFinancialApprovalType().getCurrentFinancialApprovalTypeVersion(),
				aFinancialApprovalTypeVersionEO)) {
			aFinancialApprovalTypeVersionEO.getFinancialApprovalType().setCurrentFinancialApprovalTypeVersion(null);
		}

		deleteData(aFinancialApprovalTypeVersionEO);
	}

	@Override
	public List<BCcFinancialApprovalTypeVersionEO> getFinancialApprovalTypeVersionList(
			Collection<BCcDataId> aOriginalFinancialApprovalTypeVersionIdCollection,
			Collection<BCnFinancialApprovalTypeState> aFinancialApprovalTypeStateCollection) {

		BCcgFinancialApprovalTypeVersionEOMetadata metadata = BCcgFinancialApprovalTypeVersionEOMetadata.financialApprovalTypeVersion;
		HibernateQuery<BCcFinancialApprovalTypeVersionEO> query = createDetachedQueryFrom(metadata);

		if (aOriginalFinancialApprovalTypeVersionIdCollection != null) {
			query.where(metadata.originalFinancialApprovalTypeVersion.financialApprovalTypeVersionId.in(
					aOriginalFinancialApprovalTypeVersionIdCollection,
					false));
		}
		if (aFinancialApprovalTypeStateCollection != null) {
			query.where(BCsQueryPredicateUtils.createInPredicate(
					metadata.financialApprovalTypeState,
					aFinancialApprovalTypeStateCollection,
					false));
		}

		List<BCcFinancialApprovalTypeVersionEO> list = findAll(query);
		return list;
	}

	@Override
	public boolean resolveIsFinancialApprovalTypeVersionReferenced(BCcDataId aFinancialApprovalTypeVersionId) {

		boolean isUsed = BCsQueryDslDaoUtils.resolveIsDataReferenced(
				List.of(BCcgFinancialApprovalEOMetadata.financialApproval, BCcgFinancialApprovalTypeVersionEOMetadata.financialApprovalTypeVersion),
				List.of(
						BCcgFinancialApprovalEOMetadata.financialApproval.financialApprovalTypeVersion.financialApprovalTypeVersionId,
						BCcgFinancialApprovalTypeVersionEOMetadata.financialApprovalTypeVersion.originalFinancialApprovalTypeVersion.financialApprovalTypeVersionId),
				aFinancialApprovalTypeVersionId,
				getQueryDslTemplate());

		return isUsed;

	}

	/* Financial approval type authorization */

	@Override
	public BCcFinancialApprovalTypeAuthorizationEO getFinancialApprovalTypeAuthorization(
			BCcDataId aFinancialApprovalTypeAuthorizationId, LockMode aLockMode) {
		BCcFinancialApprovalTypeAuthorizationEO financialApprovalTypeAuthorizationEO = resolveData(
				BCcFinancialApprovalTypeAuthorizationEO.class,
				aFinancialApprovalTypeAuthorizationId,
				aLockMode);

		return financialApprovalTypeAuthorizationEO;
	}

	@Override
	public BCcFinancialApprovalTypeAuthorizationEO insertFinancialApprovalTypeAuthorization(BCcFinancialApprovalTypeAuthorizationEO aFinancialApprovalTypeAuthorizationEO) {
		BCcFinancialApprovalTypeAuthorizationEO financialApprovalTypeAuthorizationEO = insertData(aFinancialApprovalTypeAuthorizationEO, true);
		financialApprovalTypeAuthorizationEO.getFinancialApprovalTypeVersion().getFinancialApprovalTypeAuthorizationCollection().add(
				financialApprovalTypeAuthorizationEO);
		return financialApprovalTypeAuthorizationEO;
	}

	@Override
	public void deleteFinancialApprovalTypeAuthorization(BCcFinancialApprovalTypeAuthorizationEO aFinancialApprovalTypeAuthorizationEO) {

		BCcgFinancialApprovalTypeAuthorizationTransactionEOMetadata financialApprovalTypeAuthorizationTransactionMetadata = BCcgFinancialApprovalTypeAuthorizationTransactionEOMetadata.financialApprovalTypeAuthorizationTransaction;
		BCsQueryDslDaoUtils.processReferencedData(
				financialApprovalTypeAuthorizationTransactionMetadata,
				financialApprovalTypeAuthorizationTransactionMetadata.financialApprovalTypeAuthorization.financialApprovalTypeAuthorizationId,
				aFinancialApprovalTypeAuthorizationEO.getFinancialApprovalTypeAuthorizationId(),
				this::deleteFinancialApprovalTypeAuthorizationTransaction,
				getQueryDslTemplate());

		aFinancialApprovalTypeAuthorizationEO.getFinancialApprovalTypeVersion().getFinancialApprovalTypeAuthorizationCollection().remove(
				aFinancialApprovalTypeAuthorizationEO);
		deleteData(aFinancialApprovalTypeAuthorizationEO);
	}

	@Override
	public BCiFinancialApprovalTypeAuthorizationFlatItemOTO getFinancialApprovalTypeAuthorizationItem(
			BCcDataId aFinancialApprovalTypeId,
			BCcDataId aFinancialApprovalTypeAuthorizationId,
			BCcDataId aFinancialApprovalTypeAuthorizationTransactionId,
			BCcDataId aTransactionId) {

		BCcTransactionalQueryMerger<BCiFinancialApprovalTypeAuthorizationFlatItemOTO, BCcFinancialApprovalTypeAuthorizationForGridQueryBuilder> queryMerger = createFinancialApprovalTypeAuthorizationForGridQueryMerger(
				aFinancialApprovalTypeId,
				null);
		BCiFinancialApprovalTypeAuthorizationFlatItemOTO financialApprovalTypeAuthorizationFlatItemOTO = queryMerger.executeItemQuery(
				aFinancialApprovalTypeAuthorizationId,
				aFinancialApprovalTypeAuthorizationTransactionId,
				aTransactionId,
				aQuery -> findUniqueByQuery(aQuery, false));
		return financialApprovalTypeAuthorizationFlatItemOTO;
	}

	@Override
	public List<BCiFinancialApprovalTypeAuthorizationFlatItemOTO> getFinancialApprovalTypeAuthorizationItemList(
			BCcDataId aFinancialApprovalTypeId,
			BCnFinancialApprovalAuthorizationLevel aAuthorizationLevel,
			BCcDataId aTransactionId,
			BCiDataFilterITO<?> aDataFilter) {

		BCcTransactionalQueryMerger<BCiFinancialApprovalTypeAuthorizationFlatItemOTO, BCcFinancialApprovalTypeAuthorizationForGridQueryBuilder> queryMerger = createFinancialApprovalTypeAuthorizationForGridQueryMerger(
				aFinancialApprovalTypeId,
				aAuthorizationLevel);
		List<BCiFinancialApprovalTypeAuthorizationFlatItemOTO> list = queryMerger.executeListQuery(
				aTransactionId,
				this::findAll,
				aDataFilter);

		return list;
	}

	@Override
	public Long getFinancialApprovalTypeAuthorizationItemCount(
			BCcDataId aFinancialApprovalTypeId,
			BCnFinancialApprovalAuthorizationLevel aAuthorizationLevel,
			BCcDataId aTransactionId,
			BCiDataFilterITO<?> aDataFilter) {

		BCcTransactionalQueryMerger<BCiFinancialApprovalTypeAuthorizationFlatItemOTO, BCcFinancialApprovalTypeAuthorizationForGridQueryBuilder> queryMerger = createFinancialApprovalTypeAuthorizationForGridQueryMerger(
				aFinancialApprovalTypeId,
				aAuthorizationLevel);
		Long count = queryMerger.executeCountQuery(
				aTransactionId,
				this::getCount,
				aDataFilter);
		return count;
	}

	private BCcTransactionalQueryMerger<BCiFinancialApprovalTypeAuthorizationFlatItemOTO, BCcFinancialApprovalTypeAuthorizationForGridQueryBuilder> createFinancialApprovalTypeAuthorizationForGridQueryMerger(
			BCcDataId aFinancialApprovalTypeId,
			BCnFinancialApprovalAuthorizationLevel aAuthorizationLevel) {

		BCcDataId financialApprovalTypeVersionId;
		if (aFinancialApprovalTypeId != null) {
			BCcFinancialApprovalTypeEO financialApprovalTypeEO = getFinancialApprovalType(aFinancialApprovalTypeId, LockMode.NONE);
			BCcFinancialApprovalTypeVersionEO financialApprovalTypeVersionEO = financialApprovalTypeEO.getCurrentFinancialApprovalTypeVersion();
			financialApprovalTypeVersionId = financialApprovalTypeVersionEO.getFinancialApprovalTypeVersionId();
		}
		else {
			financialApprovalTypeVersionId = null;
		}

		return new BCcTransactionalQueryMerger<>(
				(aBaseEntityId, aTransactionalEntityId, aQueryBuilderMode) -> new BCcFinancialApprovalTypeAuthorizationForGridQueryBuilder(
						aBaseEntityId,
						aTransactionalEntityId,
						financialApprovalTypeVersionId,
						aAuthorizationLevel,
						aQueryBuilderMode),
				BCcFinancialApprovalTypeAuthorizationForGridQueryBuilder.getDefaultSort(),
				BCcgdFinancialApprovalTypeAuthorizationFlatItemOTO.class);
	}


	/* Financial approval type authorization transaction */

	@Override
	public BCcFinancialApprovalTypeAuthorizationTransactionEO getFinancialApprovalTypeAuthorizationTransaction(
			BCcDataId aFinancialApprovalTypeAuthorizationTransactionalId, LockMode aLockMode) {

		BCcFinancialApprovalTypeAuthorizationTransactionEO financialApprovalTypeAuthorizationTransactionEO = resolveData(
				BCcFinancialApprovalTypeAuthorizationTransactionEO.class,
				aFinancialApprovalTypeAuthorizationTransactionalId,
				aLockMode);
		return financialApprovalTypeAuthorizationTransactionEO;
	}

	@Override
	public BCcFinancialApprovalTypeAuthorizationTransactionEO findFinancialApprovalTypeAuthorizationTransaction(
			BCcDataId aFinancialApprovalTypeAuthorizationId, BCcDataId aTransactionalId) {

		BCcgFinancialApprovalTypeAuthorizationTransactionEOMetadata metadata = BCcgFinancialApprovalTypeAuthorizationTransactionEOMetadata.financialApprovalTypeAuthorizationTransaction;
		HibernateQuery<BCcFinancialApprovalTypeAuthorizationTransactionEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.financialApprovalTypeAuthorization.financialApprovalTypeAuthorizationId.eq(aFinancialApprovalTypeAuthorizationId));
		query.where(metadata.transaction.transactionId.eq(aTransactionalId));

		BCcFinancialApprovalTypeAuthorizationTransactionEO financialApprovalTypeAuthorizationTransactionEO = findUniqueByQuery(query, false);
		return financialApprovalTypeAuthorizationTransactionEO;
	}

	@Override
	public BCcFinancialApprovalTypeAuthorizationTransactionEO insertFinancialApprovalTypeAuthorizationTransaction(
			BCcFinancialApprovalTypeAuthorizationTransactionEO aFinancialApprovalTypeAuthorizationTransactionEO) {

		BCcFinancialApprovalTypeAuthorizationTransactionEO financialApprovalTypeAuthorizationTransactionEO = insertData(
				aFinancialApprovalTypeAuthorizationTransactionEO,
				true);
		return financialApprovalTypeAuthorizationTransactionEO;
	}

	@Override
	public void deleteFinancialApprovalTypeAuthorizationTransaction(
			BCcFinancialApprovalTypeAuthorizationTransactionEO aFinancialApprovalTypeAuthorizationTransactionEO) {
		deleteData(aFinancialApprovalTypeAuthorizationTransactionEO);
	}

	@Override
	public List<BCcFinancialApprovalTypeAuthorizationTransactionEO> getFinancialApprovalTypeAuthorizationTransactionList(BCcDataId aTransactionId) {
		BCcgFinancialApprovalTypeAuthorizationTransactionEOMetadata metadata = BCcgFinancialApprovalTypeAuthorizationTransactionEOMetadata.financialApprovalTypeAuthorizationTransaction;
		HibernateQuery<BCcFinancialApprovalTypeAuthorizationTransactionEO> query = createDetachedQueryFrom(metadata);

		if (aTransactionId != null) {
			query.where(metadata.transaction.transactionId.eq(aTransactionId));
		}

		List<BCcFinancialApprovalTypeAuthorizationTransactionEO> list = findAll(query);
		return list;
	}

	@Override
	public BCcFinancialApprovalTypeAuthorizationMarketRestrictionEO insertFinancialApprovalTypeAuthorizationMarketRestriction(
			BCcFinancialApprovalTypeAuthorizationMarketRestrictionEO aFinancialApprovalTypeAuthorizationMarketRestrictionEO) {

		BCcFinancialApprovalTypeAuthorizationMarketRestrictionEO financialApprovalTypeAuthorizationMarketRestrictionEO = insertData(
				aFinancialApprovalTypeAuthorizationMarketRestrictionEO,
				true);

		if (financialApprovalTypeAuthorizationMarketRestrictionEO.getFinancialApprovalTypeAuthorization() != null) {
			financialApprovalTypeAuthorizationMarketRestrictionEO.getFinancialApprovalTypeAuthorization().getFinancialApprovalTypeAuthorizationMarketRestrictionCollection()
					.add(financialApprovalTypeAuthorizationMarketRestrictionEO);
		}
		if (financialApprovalTypeAuthorizationMarketRestrictionEO.getFinancialApprovalTypeAuthorizationTransaction() != null) {
			financialApprovalTypeAuthorizationMarketRestrictionEO.getFinancialApprovalTypeAuthorizationTransaction().getFinancialApprovalTypeAuthorizationMarketRestrictionCollection()
					.add(financialApprovalTypeAuthorizationMarketRestrictionEO);
		}

		return financialApprovalTypeAuthorizationMarketRestrictionEO;
	}

	@Override
	public void deleteFinancialApprovalTypeAuthorizationMarketRestriction(BCcFinancialApprovalTypeAuthorizationMarketRestrictionEO aFinancialApprovalTypeAuthorizationMarketRestrictionEO) {

		if (aFinancialApprovalTypeAuthorizationMarketRestrictionEO.getFinancialApprovalTypeAuthorization() != null) {
			aFinancialApprovalTypeAuthorizationMarketRestrictionEO.getFinancialApprovalTypeAuthorization().getFinancialApprovalTypeAuthorizationMarketRestrictionCollection()
					.remove(aFinancialApprovalTypeAuthorizationMarketRestrictionEO);
		}
		if (aFinancialApprovalTypeAuthorizationMarketRestrictionEO.getFinancialApprovalTypeAuthorizationTransaction() != null) {
			aFinancialApprovalTypeAuthorizationMarketRestrictionEO.getFinancialApprovalTypeAuthorizationTransaction().getFinancialApprovalTypeAuthorizationMarketRestrictionCollection()
					.remove(aFinancialApprovalTypeAuthorizationMarketRestrictionEO);
		}

		deleteData(aFinancialApprovalTypeAuthorizationMarketRestrictionEO);
	}

	@Override
	public BCcFinancialApprovalTypeAuthorizationRestrictionEO insertFinancialApprovalTypeAuthorizationRestriction(
			BCcFinancialApprovalTypeAuthorizationRestrictionEO aFinancialApprovalTypeAuthorizationRestrictionEO) {
		BCcFinancialApprovalTypeAuthorizationRestrictionEO financialApprovalTypeAuthorizationRestrictionEO = insertData(
				aFinancialApprovalTypeAuthorizationRestrictionEO,
				true);

		if (financialApprovalTypeAuthorizationRestrictionEO.getFinancialApprovalTypeAuthorization() != null) {
			financialApprovalTypeAuthorizationRestrictionEO.getFinancialApprovalTypeAuthorization().getFinancialApprovalTypeAuthorizationRestrictionCollection()
					.add(financialApprovalTypeAuthorizationRestrictionEO);
		}
		if (financialApprovalTypeAuthorizationRestrictionEO.getFinancialApprovalTypeAuthorizationTransaction() != null) {
			financialApprovalTypeAuthorizationRestrictionEO.getFinancialApprovalTypeAuthorizationTransaction().getFinancialApprovalTypeAuthorizationRestrictionCollection()
					.add(financialApprovalTypeAuthorizationRestrictionEO);
		}

		return financialApprovalTypeAuthorizationRestrictionEO;
	}

	@Override
	public void deleteFinancialApprovalTypeAuthorizationRestriction(BCcFinancialApprovalTypeAuthorizationRestrictionEO aFinancialApprovalTypeAuthorizationRestrictionEO) {
		if (aFinancialApprovalTypeAuthorizationRestrictionEO.getFinancialApprovalTypeAuthorization() != null) {
			aFinancialApprovalTypeAuthorizationRestrictionEO.getFinancialApprovalTypeAuthorization().getFinancialApprovalTypeAuthorizationRestrictionCollection()
					.remove(aFinancialApprovalTypeAuthorizationRestrictionEO);
		}
		if (aFinancialApprovalTypeAuthorizationRestrictionEO.getFinancialApprovalTypeAuthorizationTransaction() != null) {
			aFinancialApprovalTypeAuthorizationRestrictionEO.getFinancialApprovalTypeAuthorizationTransaction().getFinancialApprovalTypeAuthorizationRestrictionCollection()
					.remove(aFinancialApprovalTypeAuthorizationRestrictionEO);
		}

		deleteData(aFinancialApprovalTypeAuthorizationRestrictionEO);
	}



	/* Financial approval authorization rule */

	@Override
	public BCcFinancialApprovalAuthorizationRuleEO getFinancialApprovalAuthorizationRule(
			BCcDataId aFinancialApprovalAuthorizationRuleId,
			LockMode aLockMode) {

		BCcFinancialApprovalAuthorizationRuleEO financialApprovalAuthorizationRuleEO = resolveData(
				BCcFinancialApprovalAuthorizationRuleEO.class,
				aFinancialApprovalAuthorizationRuleId,
				aLockMode);
		return financialApprovalAuthorizationRuleEO;
	}

	@Override
	public BCcFinancialApprovalAuthorizationRuleEO insertFinancialApprovalAuthorizationRule(
			BCcFinancialApprovalAuthorizationRuleEO aFinancialApprovalAuthorizationRuleEO) {

		BCcFinancialApprovalAuthorizationRuleEO financialApprovalAuthorizationRuleEO = insertData(
				aFinancialApprovalAuthorizationRuleEO,
				true);
		return financialApprovalAuthorizationRuleEO;
	}

	@Override
	public void deleteFinancialApprovalAuthorizationRule(BCcFinancialApprovalAuthorizationRuleEO aFinancialApprovalAuthorizationRuleEO) {
		deleteData(aFinancialApprovalAuthorizationRuleEO);
	}

	@Override
	public boolean resolveIsFinancialApprovalAuthorizationRuleReferenced(BCcDataId aFinancialApprovalAuthorizationRuleId) {

		BCcgFinancialApprovalAuthorizationRuleRelationEOMetadata metadata = BCcgFinancialApprovalAuthorizationRuleRelationEOMetadata.financialApprovalAuthorizationRuleRelation;
		BCcgFinancialApprovalAuthorizationRuleVersionEOMetadata versionEOMetadata = BCcgFinancialApprovalAuthorizationRuleVersionEOMetadata.financialApprovalAuthorizationRuleVersion;

		HibernateQuery<BCcFinancialApprovalAuthorizationRuleEO> query = createDetachedQueryFrom(metadata);
		query.join(metadata.financialApprovalAuthorizationRuleVersion, versionEOMetadata);

		query.where(versionEOMetadata.financialApprovalAuthorizationRule.financialApprovalAuthorizationRuleId.eq(
				aFinancialApprovalAuthorizationRuleId));

		Long count = getCount(query);
		return count != null && count > 0;
	}

	@Override
	public List<BCcFinancialApprovalAuthorizationRuleEO> getFinancialApprovalAuthorizationRuleList(String aFinancialApprovalRuleName) {
		BCcgFinancialApprovalAuthorizationRuleEOMetadata metadata = BCcgFinancialApprovalAuthorizationRuleEOMetadata.financialApprovalAuthorizationRule;
		HibernateQuery<BCcFinancialApprovalAuthorizationRuleEO> query = createDetachedQueryFrom(metadata);

		if (aFinancialApprovalRuleName != null) {
			query.where(metadata.authorizationRuleName.equalsIgnoreCase(aFinancialApprovalRuleName));
		}

		List<BCcFinancialApprovalAuthorizationRuleEO> list = findAll(query);
		return list;
	}

	@Override
	public List<BCiFinancialApprovalAuthorizationRuleFlatItemOTO> getFinancialApprovalAuthorizationRuleItemList(
			BCiMarketCondition aMarketCondition,
			List<BCiFinancialApprovalAuthorizationRuleMandantFieldDefinition> aFinancialApprovalRuleAuthorizationMandantFieldDefinitionList,
			BCiDataFilterITO<?> aDataFilter) {

		BCcFinancialApprovalAuthorizationRuleForGridQueryBuilder queryBuilder = createFinancialApprovalAuthorizationRuleForGridQueryBuilder(
				aMarketCondition,
				aFinancialApprovalRuleAuthorizationMandantFieldDefinitionList);

		HibernateQuery<BCiFinancialApprovalAuthorizationRuleFlatItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, true, true);

		List<BCiFinancialApprovalAuthorizationRuleFlatItemOTO> list = findAll(query, aDataFilter);

		resolveFinancialApprovalAuthorizationRuleItemList(list, aFinancialApprovalRuleAuthorizationMandantFieldDefinitionList);

		return list;
	}

	@Override
	public Long getFinancialApprovalAuthorizationRuleItemCount(
			BCiMarketCondition aMarketCondition,
			List<BCiFinancialApprovalAuthorizationRuleMandantFieldDefinition> aFinancialApprovalRuleAuthorizationMandantFieldDefinitionList,
			BCiDataFilterITO<?> aDataFilter) {

		BCcFinancialApprovalAuthorizationRuleForGridQueryBuilder queryBuilder = createFinancialApprovalAuthorizationRuleForGridQueryBuilder(
				aMarketCondition,
				aFinancialApprovalRuleAuthorizationMandantFieldDefinitionList);
		HibernateQuery<BCiFinancialApprovalAuthorizationRuleFlatItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, false, false);

		Long count = this.getCount(query);

		return count;
	}

	private BCcFinancialApprovalAuthorizationRuleForGridQueryBuilder createFinancialApprovalAuthorizationRuleForGridQueryBuilder(
			BCiMarketCondition aMarketCondition,
			List<BCiFinancialApprovalAuthorizationRuleMandantFieldDefinition> aFinancialApprovalRuleAuthorizationMandantFieldDefinitionList) {

		BCcFinancialApprovalAuthorizationRuleForGridQueryBuilder queryBuilder = new BCcFinancialApprovalAuthorizationRuleForGridQueryBuilder(
				aMarketCondition,
				aFinancialApprovalRuleAuthorizationMandantFieldDefinitionList);

		return queryBuilder;
	}

	private void resolveFinancialApprovalAuthorizationRuleItemList(
			List<BCiFinancialApprovalAuthorizationRuleFlatItemOTO> aFinancialApprovalAuthorizationRuleFlatItemList,
			List<BCiFinancialApprovalAuthorizationRuleMandantFieldDefinition> aFinancialApprovalRuleAuthorizationMandantFieldDefinitionList) {

		if (aFinancialApprovalAuthorizationRuleFlatItemList.isEmpty()) {
			return;
		}

		Map<BCcDataId, List<BCiFinancialApprovalAuthorizationRuleMandantRestrictionFlatCellValueOTO>> financialApprovalAuthorizationRuleMandantRestrictionMap;
		Map<Pair<BCcDataId, BCnCarUtilizationType>, String> baseFieldDefinitionIdentMap;

		if (aFinancialApprovalRuleAuthorizationMandantFieldDefinitionList == null
				|| aFinancialApprovalRuleAuthorizationMandantFieldDefinitionList.isEmpty()) {
			financialApprovalAuthorizationRuleMandantRestrictionMap = Collections.emptyMap();
			baseFieldDefinitionIdentMap = Collections.emptyMap();
		}
		else {

			Set<BCcDataId> financialApprovalAuthorizationRuleIdSet = aFinancialApprovalAuthorizationRuleFlatItemList.stream()
					.map(BCiFinancialApprovalAuthorizationRuleFlatItemOTO::getFinancialApprovalAuthorizationRuleId)
					.collect(Collectors.toSet());

			Set<BCcDataId> mandantIdSet = new HashSet<>();
			Set<BCnCarUtilizationType> carUtilizationValueTypeSet = new HashSet<>();

			baseFieldDefinitionIdentMap = new HashMap<>();

			for (BCiFinancialApprovalAuthorizationRuleMandantFieldDefinition fieldDefinition : aFinancialApprovalRuleAuthorizationMandantFieldDefinitionList) {
				mandantIdSet.add(fieldDefinition.getMandantId());
				carUtilizationValueTypeSet.add(fieldDefinition.getCarUtilizationType());

				baseFieldDefinitionIdentMap.put(
						Pair.of(fieldDefinition.getMandantId(), fieldDefinition.getCarUtilizationType()),
						fieldDefinition.getFieldIdent());
			}

			BCcFinancialApprovalAuthorizationRuleMandantRestrictionForGridQueryBuilder queryBuilder = createFinancialApprovalAuthorizationRuleMandantRestrictionForGridQueryBuilder(
					financialApprovalAuthorizationRuleIdSet,
					mandantIdSet,
					carUtilizationValueTypeSet);
			HibernateQuery<BCiFinancialApprovalAuthorizationRuleMandantRestrictionFlatCellValueOTO> query = queryBuilder.buildQuery(
					null,
					null,
					true,
					true);
			List<BCiFinancialApprovalAuthorizationRuleMandantRestrictionFlatCellValueOTO> list = findAll(query);

			financialApprovalAuthorizationRuleMandantRestrictionMap = list.stream()
					.collect(Collectors.groupingBy(BCiFinancialApprovalAuthorizationRuleMandantRestrictionFlatCellValueOTO::getFinancialApprovalAuthorizationRuleId));

		}

		for (BCiFinancialApprovalAuthorizationRuleFlatItemOTO financialApprovalAuthorizationRuleFlatItemOTO : aFinancialApprovalAuthorizationRuleFlatItemList) {
			BCcDataId financialApprovalAuthorizationRuleId = financialApprovalAuthorizationRuleFlatItemOTO.getFinancialApprovalAuthorizationRuleId();
			List<BCiFinancialApprovalAuthorizationRuleMandantRestrictionFlatCellValueOTO> financialApprovalAuthorizationRuleMandantRestrictionFlatCellValueList =
					financialApprovalAuthorizationRuleMandantRestrictionMap.get(financialApprovalAuthorizationRuleId);

			Map<String, BCiFinancialApprovalAuthorizationRuleMandantRestrictionFlatCellValueOTO> restrictionValueMap = new HashMap<>();

			Map<Pair<BCcDataId, BCnCarUtilizationType>, String> fieldDefinitionIdentMap = new HashMap<>(baseFieldDefinitionIdentMap);

			if (financialApprovalAuthorizationRuleMandantRestrictionFlatCellValueList != null
					&& !financialApprovalAuthorizationRuleMandantRestrictionFlatCellValueList.isEmpty()) {
				for (BCiFinancialApprovalAuthorizationRuleMandantRestrictionFlatCellValueOTO valueFlatCellValueOTO : financialApprovalAuthorizationRuleMandantRestrictionFlatCellValueList) {
					Pair<BCcDataId, BCnCarUtilizationType> key = Pair.of(
							valueFlatCellValueOTO.getMandantId(),
							valueFlatCellValueOTO.getCarUtilizationType());
					String fieldIdent = fieldDefinitionIdentMap.remove(key);
					if (fieldIdent != null) {
						restrictionValueMap.put(fieldIdent, valueFlatCellValueOTO);
					}
				}
			}

			for (String fieldIdent : fieldDefinitionIdentMap.values()) {
				restrictionValueMap.put(fieldIdent, null);
			}

			((BCigdFinancialApprovalAuthorizationRuleFlatItemOTO) financialApprovalAuthorizationRuleFlatItemOTO).setRestrictionValueMap(
					restrictionValueMap);
		}
	}

	private BCcFinancialApprovalAuthorizationRuleMandantRestrictionForGridQueryBuilder createFinancialApprovalAuthorizationRuleMandantRestrictionForGridQueryBuilder(
			Collection<BCcDataId> aFinancialApprovalAuthorizationRuleIdCollection,
			Collection<BCcDataId> aMandantIdCollection,
			Collection<BCnCarUtilizationType> aCarUtilizationTypeCollection) {

		BCcFinancialApprovalAuthorizationRuleMandantRestrictionForGridQueryBuilder queryBuilder = new BCcFinancialApprovalAuthorizationRuleMandantRestrictionForGridQueryBuilder(
				aFinancialApprovalAuthorizationRuleIdCollection,
				aMandantIdCollection,
				aCarUtilizationTypeCollection);

		return queryBuilder;
	}

	/* Financial Approval Authorization Rule Version */

	@Override
	public BCcFinancialApprovalAuthorizationRuleVersionEO getFinancialApprovalAuthorizationRuleVersion(
			BCcDataId aFinancialApprovalAuthorizationRuleVersionId,
			LockMode aLockMode) {

		BCcFinancialApprovalAuthorizationRuleVersionEO financialApprovalAuthorizationRuleVersionEO = resolveData(
				BCcFinancialApprovalAuthorizationRuleVersionEO.class,
				aFinancialApprovalAuthorizationRuleVersionId,
				aLockMode);

		return financialApprovalAuthorizationRuleVersionEO;
	}

	@Override
	public BCcFinancialApprovalAuthorizationRuleVersionEO insertFinancialApprovalAuthorizationRuleVersion(
			BCcFinancialApprovalAuthorizationRuleVersionEO aFinancialApprovalAuthorizationRuleVersionEO) {

		BCcFinancialApprovalAuthorizationRuleVersionEO financialApprovalAuthorizationRuleVersionEO = insertData(
				aFinancialApprovalAuthorizationRuleVersionEO,
				true);
		financialApprovalAuthorizationRuleVersionEO.getFinancialApprovalAuthorizationRule().getFinancialApprovalAuthorizationRuleVersionCollection().add(
				financialApprovalAuthorizationRuleVersionEO);
		return financialApprovalAuthorizationRuleVersionEO;
	}

	@Override
	public List<BCcFinancialApprovalAuthorizationRuleVersionEO> getFinancialApprovalAuthorizationRuleVersionList(
			BCcDataId aFinancialApprovalCustomerCategoryId,
			Set<BCnFinancialApprovalFinancingType> aFinancialApprovalFinancingTypeCollection,
			BCcDataId aMarketId,
			BCcDataId aMandantId,
			Collection<BCnCarUtilizationType> aCarUtilizationTypeCollection,
			BCnFinancialApprovalAuthorizationRuleState aAuthorizationRuleState,
			Boolean aIsCurrentVersion) {

		BCcgFinancialApprovalAuthorizationRuleVersionEOMetadata metadata = BCcgFinancialApprovalAuthorizationRuleVersionEOMetadata.financialApprovalAuthorizationRuleVersion;
		HibernateQuery<BCcFinancialApprovalAuthorizationRuleVersionEO> query = createDetachedQueryFrom(metadata);

		if (aFinancialApprovalCustomerCategoryId != null) {
			query.where(metadata.financialApprovalAuthorizationRule.financialApprovalCustomerCategory.financialApprovalCustomerCategoryId.eq(
					aFinancialApprovalCustomerCategoryId));
		}

		if (aFinancialApprovalFinancingTypeCollection != null) {
			query.where(BCsQueryPredicateUtils.createInPredicate(metadata.financingType, aFinancialApprovalFinancingTypeCollection, false));
		}

		if (aMarketId != null) {
			BCcgFinancialApprovalAuthorizationRuleMarketRestrictionEOMetadata marketRestrictionMetadata = BCcgFinancialApprovalAuthorizationRuleMarketRestrictionEOMetadata.financialApprovalAuthorizationRuleMarketRestriction;
			HibernateQuery<BCcFinancialApprovalAuthorizationRuleMarketRestrictionEO> marketRestrictionSubQuery = createDetachedQueryFrom(
					marketRestrictionMetadata);

			marketRestrictionSubQuery.where(marketRestrictionMetadata.financialApprovalAuthorizationRuleVersion.eq(metadata))
					.where(marketRestrictionMetadata.market.marketId.eq(aMarketId));

			query.where(marketRestrictionSubQuery.exists());
		}

		if (aMandantId != null || aCarUtilizationTypeCollection != null) {

			HibernateQuery<?> mandantRestrictionSubQuery = createAuthorizationRuleMandantRestrictionQuery(
					metadata,
					aCarUtilizationTypeCollection,
					aMandantId != null ? Set.of(aMandantId) : null);
			query.where(mandantRestrictionSubQuery.exists());
		}

		if (aAuthorizationRuleState != null) {
			query.where(metadata.authorizationRuleState.eq(aAuthorizationRuleState));
		}

		if (aIsCurrentVersion != null) {
			if (aIsCurrentVersion) {
				query.where(metadata.financialApprovalAuthorizationRule.currentFinancialApprovalAuthorizationRuleVersion.eq(metadata));
			}
			else {
				query.where(metadata.financialApprovalAuthorizationRule.currentFinancialApprovalAuthorizationRuleVersion.ne(metadata));
			}
		}

		List<BCcFinancialApprovalAuthorizationRuleVersionEO> resultList = findAll(query);
		return resultList;
	}

	private HibernateQuery<?> createAuthorizationRuleMandantRestrictionQuery(
			BCcgFinancialApprovalAuthorizationRuleVersionEOMetadata aMetadata,
			Collection<BCnCarUtilizationType> aCarUtilizationTypeCollection,
			Collection<BCcDataId> aMandantIdCollection) {

		BCcgFinancialApprovalAuthorizationRuleMandantRestrictionEOMetadata mandantRestrictionMetadata
				= BCcgFinancialApprovalAuthorizationRuleMandantRestrictionEOMetadata.financialApprovalAuthorizationRuleMandantRestriction;
		HibernateQuery<BCcDataId> subQuery = createDetachedQueryFrom(mandantRestrictionMetadata);

		if (aMandantIdCollection != null) {
			subQuery.where(mandantRestrictionMetadata.mandant.mandantId.in(aMandantIdCollection, false));
		}
		if (aCarUtilizationTypeCollection != null) {
			subQuery.where(BCsQueryPredicateUtils.createInPredicate(
					mandantRestrictionMetadata.carUtilizationType,
					aCarUtilizationTypeCollection,
					false));
		}
		subQuery.where(mandantRestrictionMetadata.financialApprovalAuthorizationRuleVersion.eq(aMetadata));
		return subQuery;

	}

	@Override
	public List<BCcFinancialApprovalAuthorizationRuleVersionEO> getFinancialApprovalAuthorizationRuleVersionList(
			BCnFinancialApprovalAuthorizationRuleType aRuleType,
			BCcDataId aFinancialApprovalCustomerCategoryId,
			Collection<BCnFinancialApprovalFinancingType> aFinancialApprovalFinancingTypeCollection,
			Collection<BCcDataId> aMarketIdCollection,
			Collection<BCcDataId> aPassengerMandantIdCollection,
			Collection<BCcDataId> aCommercialMandantIdCollection,
			BCnFinancialApprovalAuthorizationRuleState aAuthorizationRuleState,
			Boolean aIsCurrentVersion) {

		BCcgFinancialApprovalAuthorizationRuleVersionEOMetadata metadata = BCcgFinancialApprovalAuthorizationRuleVersionEOMetadata.financialApprovalAuthorizationRuleVersion;
		HibernateQuery<BCcFinancialApprovalAuthorizationRuleVersionEO> query = createDetachedQueryFrom(metadata);

		if (aRuleType != null) {
			query.where(metadata.financialApprovalAuthorizationRule.authorizationRuleType.eq(aRuleType));
		}

		if (aFinancialApprovalCustomerCategoryId != null) {
			query.where(metadata.financialApprovalAuthorizationRule.financialApprovalCustomerCategory.financialApprovalCustomerCategoryId.eq(
					aFinancialApprovalCustomerCategoryId));
		}
		if (aFinancialApprovalFinancingTypeCollection != null) {
			query.where(BCsQueryPredicateUtils.createInPredicate(metadata.financingType, aFinancialApprovalFinancingTypeCollection, false));
		}

		if (aMarketIdCollection != null) {
			BCcgFinancialApprovalAuthorizationRuleMarketRestrictionEOMetadata marketRestrictionMetadata = BCcgFinancialApprovalAuthorizationRuleMarketRestrictionEOMetadata.financialApprovalAuthorizationRuleMarketRestriction;
			HibernateQuery<BCcFinancialApprovalAuthorizationRuleMarketRestrictionEO> marketRestrictionSubQuery = createDetachedQueryFrom(
					marketRestrictionMetadata);

			marketRestrictionSubQuery.where(marketRestrictionMetadata.financialApprovalAuthorizationRuleVersion.eq(metadata))
					.where(marketRestrictionMetadata.market.marketId.in(aMarketIdCollection, false));

			query.where(marketRestrictionSubQuery.exists());
		}

		if (aPassengerMandantIdCollection != null || aCommercialMandantIdCollection != null) {

			BooleanBuilder booleanBuilder = new BooleanBuilder();
			if (aPassengerMandantIdCollection != null) {
				HibernateQuery<?> passengerSubQuery = createAuthorizationRuleMandantRestrictionQuery(
						metadata,
						Set.of(BCnCarUtilizationType.PASSENGER_CAR),
						aPassengerMandantIdCollection);
				booleanBuilder.or(passengerSubQuery.exists());
			}
			if (aCommercialMandantIdCollection != null) {
				HibernateQuery<?> commercialSubQuery = createAuthorizationRuleMandantRestrictionQuery(
						metadata,
						Set.of(BCnCarUtilizationType.COMMERCIAL_CAR),
						aCommercialMandantIdCollection);
				booleanBuilder.or(commercialSubQuery.exists());
			}
			query.where(booleanBuilder);
		}

		if (aAuthorizationRuleState != null) {
			query.where(metadata.authorizationRuleState.eq(aAuthorizationRuleState));
		}

		if (aIsCurrentVersion != null) {
			if (aIsCurrentVersion) {
				query.where(metadata.financialApprovalAuthorizationRule.currentFinancialApprovalAuthorizationRuleVersion.eq(metadata));
			}
			else {
				query.where(metadata.financialApprovalAuthorizationRule.currentFinancialApprovalAuthorizationRuleVersion.ne(metadata));
			}
		}

		List<BCcFinancialApprovalAuthorizationRuleVersionEO> resultList = findAll(query);
		return resultList;
	}

	/* Financial Approval Authorization Rule Restriction */

	@Override
	public BCcFinancialApprovalAuthorizationRuleMarketRestrictionEO insertFinancialApprovalAuthorizationRuleMarketRestriction(
			BCcFinancialApprovalAuthorizationRuleMarketRestrictionEO aFinancialApprovalAuthorizationRuleMarketRestrictionEO) {

		BCcFinancialApprovalAuthorizationRuleMarketRestrictionEO marketRestrictionEO = insertData(
				aFinancialApprovalAuthorizationRuleMarketRestrictionEO,
				true);
		marketRestrictionEO.getFinancialApprovalAuthorizationRuleVersion().getFinancialApprovalAuthorizationRuleMarketRestrictionCollection().add(
				marketRestrictionEO);
		return marketRestrictionEO;
	}

	@Override
	public void deleteFinancialApprovalAuthorizationRuleMarketRestriction(
			BCcFinancialApprovalAuthorizationRuleMarketRestrictionEO
					aFinancialApprovalAuthorizationRuleMarketRestrictionEO) {
		aFinancialApprovalAuthorizationRuleMarketRestrictionEO.getFinancialApprovalAuthorizationRuleVersion().getFinancialApprovalAuthorizationRuleMarketRestrictionCollection().remove(
				aFinancialApprovalAuthorizationRuleMarketRestrictionEO);
		deleteData(aFinancialApprovalAuthorizationRuleMarketRestrictionEO);
	}

	@Override
	public BCcFinancialApprovalAuthorizationRuleMandantRestrictionEO getFinancialApprovalAuthorizationRuleMandantRestriction(
			BCcDataId aFinancialApprovalAuthorizationRuleMandantRestrictionId, LockMode aLockMode) {

		BCcFinancialApprovalAuthorizationRuleMandantRestrictionEO financialApprovalAuthorizationRuleMandantRestrictionEO = resolveData(
				BCcFinancialApprovalAuthorizationRuleMandantRestrictionEO.class,
				aFinancialApprovalAuthorizationRuleMandantRestrictionId,
				aLockMode);

		return financialApprovalAuthorizationRuleMandantRestrictionEO;
	}

	@Override
	public BCcFinancialApprovalAuthorizationRuleMandantRestrictionEO insertFinancialApprovalAuthorizationRuleMandantRestriction(
			BCcFinancialApprovalAuthorizationRuleMandantRestrictionEO aFinancialApprovalAuthorizationRuleMandantRestrictionEO) {

		BCcFinancialApprovalAuthorizationRuleMandantRestrictionEO mandantRestrictionEO = insertData(
				aFinancialApprovalAuthorizationRuleMandantRestrictionEO,
				true);
		mandantRestrictionEO.getFinancialApprovalAuthorizationRuleVersion().getFinancialApprovalAuthorizationRuleMandantRestrictionCollection().add(
				mandantRestrictionEO);
		return mandantRestrictionEO;
	}

	@Override
	public void deleteFinancialApprovalAuthorizationRuleMandantRestriction(
			BCcFinancialApprovalAuthorizationRuleMandantRestrictionEO
					aFinancialApprovalAuthorizationRuleMandantRestrictionEO) {

		aFinancialApprovalAuthorizationRuleMandantRestrictionEO.getFinancialApprovalAuthorizationRuleVersion().getFinancialApprovalAuthorizationRuleMandantRestrictionCollection().remove(
				aFinancialApprovalAuthorizationRuleMandantRestrictionEO);
		deleteData(aFinancialApprovalAuthorizationRuleMandantRestrictionEO);
	}

	@Override
	public BCcFinancialApprovalAuthorizationRuleRestrictionEO insertFinancialApprovalAuthorizationRuleRestriction(
			BCcFinancialApprovalAuthorizationRuleRestrictionEO aFinancialApprovalAuthorizationRuleRestrictionEO) {

		BCcFinancialApprovalAuthorizationRuleRestrictionEO financialApprovalAuthorizationRuleRestrictionEO = insertData(
				aFinancialApprovalAuthorizationRuleRestrictionEO,
				true);
		if (financialApprovalAuthorizationRuleRestrictionEO.getFinancialApprovalAuthorizationRuleVersion() != null) {
			financialApprovalAuthorizationRuleRestrictionEO.getFinancialApprovalAuthorizationRuleVersion().getFinancialApprovalAuthorizationRuleRestrictionCollection().add(
					financialApprovalAuthorizationRuleRestrictionEO);
		}
		if (financialApprovalAuthorizationRuleRestrictionEO.getFinancialApprovalAuthorizationRuleMandantRestriction() != null) {
			financialApprovalAuthorizationRuleRestrictionEO.getFinancialApprovalAuthorizationRuleMandantRestriction().getFinancialApprovalAuthorizationRuleRestrictionCollection().add(
					financialApprovalAuthorizationRuleRestrictionEO);
		}

		return financialApprovalAuthorizationRuleRestrictionEO;
	}

	@Override
	public void deleteFinancialApprovalAuthorizationRuleRestriction(
			BCcFinancialApprovalAuthorizationRuleRestrictionEO
					aFinancialApprovalAuthorizationRuleRestrictionEO) {
		if (aFinancialApprovalAuthorizationRuleRestrictionEO.getFinancialApprovalAuthorizationRuleVersion() != null) {
			aFinancialApprovalAuthorizationRuleRestrictionEO.getFinancialApprovalAuthorizationRuleVersion().getFinancialApprovalAuthorizationRuleRestrictionCollection().remove(
					aFinancialApprovalAuthorizationRuleRestrictionEO);
		}
		if (aFinancialApprovalAuthorizationRuleRestrictionEO.getFinancialApprovalAuthorizationRuleMandantRestriction() != null) {
			aFinancialApprovalAuthorizationRuleRestrictionEO.getFinancialApprovalAuthorizationRuleMandantRestriction().getFinancialApprovalAuthorizationRuleRestrictionCollection().remove(
					aFinancialApprovalAuthorizationRuleRestrictionEO);
		}
		deleteData(aFinancialApprovalAuthorizationRuleRestrictionEO);
	}

	/* Financial Approval Authorization Rule Relation */

	@Override
	public BCcFinancialApprovalAuthorizationRuleRelationEO insertFinancialApprovalAuthorizationRuleRelation(
			BCcFinancialApprovalAuthorizationRuleRelationEO aFinancialApprovalAuthorizationRuleRelationEO) {

		BCcFinancialApprovalAuthorizationRuleRelationEO financialApprovalAuthorizationRuleRelationEO = insertData(
				aFinancialApprovalAuthorizationRuleRelationEO,
				true);

		BCcFinancialApprovalEO financialApprovalEO = aFinancialApprovalAuthorizationRuleRelationEO.getFinancialApproval();
		financialApprovalEO.getFinancialApprovalAuthorizationRuleRelationCollection().add(aFinancialApprovalAuthorizationRuleRelationEO);

		return financialApprovalAuthorizationRuleRelationEO;
	}

	@Override
	public void deleteFinancialApprovalAuthorizationRuleRelation(BCcFinancialApprovalAuthorizationRuleRelationEO aFinancialApprovalAuthorizationRuleRelationEO) {

		BCcFinancialApprovalEO financialApprovalEO = aFinancialApprovalAuthorizationRuleRelationEO.getFinancialApproval();
		financialApprovalEO.getFinancialApprovalAuthorizationRuleRelationCollection().remove(aFinancialApprovalAuthorizationRuleRelationEO);

		deleteData(aFinancialApprovalAuthorizationRuleRelationEO);
	}

	@Override
	public BCcFinancialApprovalCarSegmentRelationEO insertFinancialApprovalCarSegmentRelation(BCcFinancialApprovalCarSegmentRelationEO aFinancialApprovalCarSegmentRelationEO) {

		BCcFinancialApprovalCarSegmentRelationEO financialApprovalCarSegmentRelationEO = insertData(
				aFinancialApprovalCarSegmentRelationEO,
				true);

		BCcFinancialApprovalEO financialApprovalEO = aFinancialApprovalCarSegmentRelationEO.getFinancialApproval();
		financialApprovalEO.getFinancialApprovalCarSegmentRelationCollection().add(aFinancialApprovalCarSegmentRelationEO);

		return financialApprovalCarSegmentRelationEO;
	}

	@Override
	public void deleteFinancialApprovalCarSegmentRelation(BCcFinancialApprovalCarSegmentRelationEO aFinancialApprovalCarSegmentRelationEO) {

		BCcFinancialApprovalEO financialApprovalEO = aFinancialApprovalCarSegmentRelationEO.getFinancialApproval();
		financialApprovalEO.getFinancialApprovalCarSegmentRelationCollection().remove(aFinancialApprovalCarSegmentRelationEO);

		deleteData(aFinancialApprovalCarSegmentRelationEO);
	}

	@Override
	public BCcFinancialApprovalStateHistoryEO insertFinancialApprovalStateHistory(BCcFinancialApprovalStateHistoryEO aFinancialApprovalStateHistoryEO) {

		BCcFinancialApprovalStateHistoryEO financialApprovalStateHistoryEO = insertData(
				aFinancialApprovalStateHistoryEO,
				true);

		BCcFinancialApprovalEO financialApprovalEO = aFinancialApprovalStateHistoryEO.getFinancialApproval();
		financialApprovalEO.getFinancialApprovalStateHistoryCollection().add(aFinancialApprovalStateHistoryEO);

		return financialApprovalStateHistoryEO;
	}

	@Override
	public void deleteFinancialApprovalStateHistory(BCcFinancialApprovalStateHistoryEO aFinancialApprovalStateHistoryEO) {

		BCcgProtocolHistoryEOMetadata protocolHistoryMetadata = BCcgProtocolHistoryEOMetadata.protocolHistory;
		BCsQueryDslDaoUtils.processReferencedData(
				protocolHistoryMetadata,
				protocolHistoryMetadata.financialApprovalStateHistory.financialApprovalStateHistoryId,
				aFinancialApprovalStateHistoryEO.getFinancialApprovalStateHistoryId(),
				aProtocolHistoryMetadataEO -> aProtocolHistoryMetadataEO.setFinancialApprovalStateHistory(null),
				getQueryDslTemplate());

		BCcgProtocolRequestStateHistoryEOMetadata protocolRequestStateHistoryMetadata = BCcgProtocolRequestStateHistoryEOMetadata.protocolRequestStateHistory;
		BCsQueryDslDaoUtils.processReferencedData(
				protocolRequestStateHistoryMetadata,
				protocolRequestStateHistoryMetadata.financialApprovalStateHistory.financialApprovalStateHistoryId,
				aFinancialApprovalStateHistoryEO.getFinancialApprovalStateHistoryId(),
				aProtocolRequestStateHistoryMetadataEO -> aProtocolRequestStateHistoryMetadataEO.setFinancialApprovalStateHistory(null),
				getQueryDslTemplate());

		BCcFinancialApprovalEO financialApprovalEO = aFinancialApprovalStateHistoryEO.getFinancialApproval();
		if (BCsObjectUtils.objectsEqual(financialApprovalEO.getLastFinancialApprovalStateHistory(), aFinancialApprovalStateHistoryEO)) {
			financialApprovalEO.setLastFinancialApprovalStateHistory(null);
		}

		financialApprovalEO.getFinancialApprovalStateHistoryCollection().remove(aFinancialApprovalStateHistoryEO);

		deleteData(aFinancialApprovalStateHistoryEO);
	}


	/* Financial Approval User */

	@Override
	public List<BCiFinancialApprovalUserItemOTO> getFinancialApprovalUserItemList(
			BCiMarketMandantCondition aMarketMandantCondition,
			Collection<BCnUserRole> aUserRoleCollection, BCiDataFilterITO<?> aDataFilter) {

		BCcQueryBuilder<BCiFinancialApprovalUserItemOTO> queryBuilder = createFinancialApprovalUserForGridQueryBuilder(
				aMarketMandantCondition,
				aUserRoleCollection);
		HibernateQuery<BCiFinancialApprovalUserItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, true, true);

		List<BCiFinancialApprovalUserItemOTO> list = findAll(query, aDataFilter);
		return list;
	}

	@Override
	public Long getFinancialApprovalUserItemCount(
			BCiMarketMandantCondition aMarketMandantCondition,
			Collection<BCnUserRole> aUserRoleCollection, BCiDataFilterITO<?> aDataFilter) {

		BCcQueryBuilder<BCiFinancialApprovalUserItemOTO> queryBuilder = createFinancialApprovalUserForGridQueryBuilder(
				aMarketMandantCondition,
				aUserRoleCollection);
		HibernateQuery<BCiFinancialApprovalUserItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, false, false);

		Long count = getCount(query);
		return count;
	}

	private BCcQueryBuilder<BCiFinancialApprovalUserItemOTO> createFinancialApprovalUserForGridQueryBuilder(
			BCiMarketMandantCondition aMarketMandantCondition,
			Collection<BCnUserRole> aUserRoleCollection) {
		return new BCcFinancialApprovalUserForGridQueryBuilder(aMarketMandantCondition, aUserRoleCollection);
	}

	/* Financial approval type authorization user */

	@Override
	public List<BCiFinancialApprovalTypeAuthorizationUserItemOTO> getFinancialApprovalTypeAuthorizationUserItemList(
			BCiMarketMandantCondition aMarketMandantCondition,
			Collection<BCcDataId> aMarketIdCollection,
			Collection<BCnUserRole> aUserRoleCollection,
			BCiDataFilterITO<?> aDataFilter) {

		BCcQueryBuilder<BCiFinancialApprovalTypeAuthorizationUserItemOTO> queryBuilder = createFinancialApprovalTypeAuthorizationUserForGridQueryBuilder(
				aMarketMandantCondition,
				aMarketIdCollection,
				aUserRoleCollection);
		HibernateQuery<BCiFinancialApprovalTypeAuthorizationUserItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, true, true);

		List<BCiFinancialApprovalTypeAuthorizationUserItemOTO> list = findAll(query, aDataFilter);
		return list;
	}

	@Override
	public Long getFinancialApprovalTypeAuthorizationUserItemCount(
			BCiMarketMandantCondition aMarketMandantCondition,
			Collection<BCcDataId> aMarketIdCollection,
			Collection<BCnUserRole> aUserRoleCollection,
			BCiDataFilterITO<?> aDataFilter) {

		BCcQueryBuilder<BCiFinancialApprovalTypeAuthorizationUserItemOTO> queryBuilder = createFinancialApprovalTypeAuthorizationUserForGridQueryBuilder(
				aMarketMandantCondition, aMarketIdCollection, aUserRoleCollection);
		HibernateQuery<BCiFinancialApprovalTypeAuthorizationUserItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, false, false);

		Long count = getCount(query);
		return count;
	}

	private BCcQueryBuilder<BCiFinancialApprovalTypeAuthorizationUserItemOTO> createFinancialApprovalTypeAuthorizationUserForGridQueryBuilder(
			BCiMarketMandantCondition aMarketMandantCondition,
			Collection<BCcDataId> aIncludedMarketIdCollection,
			Collection<BCnUserRole> aUserRoleCollection) {
		return new BCcFinancialApprovalTypeAuthorizationUserForGridQueryBuilder(
				aMarketMandantCondition,
				aIncludedMarketIdCollection,
				aUserRoleCollection);
	}


	/* Financial Approval Email Notification */

	@Override
	public BCcFinancialApprovalEmailNotificationEO getFinancialApprovalEmailNotification(
			BCcDataId aFinancialApprovalEmailNotificationId,
			LockMode aLockMode) {
		BCcFinancialApprovalEmailNotificationEO financialApprovalEmailNotificationEO = resolveData(
				BCcFinancialApprovalEmailNotificationEO.class,
				aFinancialApprovalEmailNotificationId,
				aLockMode);
		return financialApprovalEmailNotificationEO;
	}

	@Override
	public BCcFinancialApprovalEmailNotificationEO insertFinancialApprovalEmailNotification(BCcFinancialApprovalEmailNotificationEO aFinancialApprovalEmailNotificationEO) {
		BCcFinancialApprovalEmailNotificationEO financialApprovalEmailNotificationEO = insertData(aFinancialApprovalEmailNotificationEO, true);
		return financialApprovalEmailNotificationEO;
	}

	@Override
	public void deleteFinancialApprovalEmailNotification(BCcFinancialApprovalEmailNotificationEO aFinancialApprovalEmailNotificationEO) {
		deleteData(aFinancialApprovalEmailNotificationEO);
	}

	@Override
	public List<BCcFinancialApprovalEmailNotificationEO> getFinancialApprovalEmailNotificationList(
			BCcDataId aMarketId,
			BCcDataId aMandantId,
			BCcDataId aFinancialApprovalCustomerCategoryId,
			Boolean aIsBuyback,
			Boolean aIsF2m,
			Boolean aIsConfidential,
			Collection<BCcDataId> aFinancialApprovalAuthorizationGroupIdCollection,
			Collection<BCcDataId> aFinancialApprovalCarSegmentIdCollection) {

		BCcgFinancialApprovalEmailNotificationEOMetadata metadata = BCcgFinancialApprovalEmailNotificationEOMetadata.financialApprovalEmailNotification;
		HibernateQuery<BCcFinancialApprovalEmailNotificationEO> query = createDetachedQueryFrom(metadata);

		if (aFinancialApprovalAuthorizationGroupIdCollection != null) {
			query.where(metadata.financialApprovalAuthorizationGroup.financialApprovalAuthorizationGroupId.in(
					aFinancialApprovalAuthorizationGroupIdCollection,
					false));
		}

		if (aFinancialApprovalCarSegmentIdCollection != null) {
			query.where(metadata.financialApprovalCarSegment.isNull().or(metadata.financialApprovalCarSegment.financialApprovalCarSegmentId.in(
					aFinancialApprovalCarSegmentIdCollection,
					false)));
		}

		if (aMarketId != null) {
			query.where(metadata.market.isNull().or(metadata.market.marketId.eq(aMarketId)));
		}

		if (aMandantId != null) {
			query.where(metadata.mandant.isNull().or(metadata.mandant.mandantId.eq(aMandantId)));
		}

		if (aFinancialApprovalCustomerCategoryId != null) {
			query.where(metadata.financialApprovalCustomerCategory.isNull().or(metadata.financialApprovalCustomerCategory.financialApprovalCustomerCategoryId.eq(
					aFinancialApprovalCustomerCategoryId)));
		}

		if (aIsBuyback != null) {
			query.where(metadata.isBuyback.isNull().or(metadata.isBuyback.eq(aIsBuyback)));
		}

		if (aIsF2m != null) {
			query.where(metadata.isF2m.isNull().or(metadata.isF2m.eq(aIsF2m)));
		}

		if (aIsConfidential != null) {
			query.where(metadata.isConfidential.isNull().or(metadata.isConfidential.eq(aIsConfidential)));
		}

		List<BCcFinancialApprovalEmailNotificationEO> list = findAll(query);

		return list;
	}

	@Override
	public List<BCiFinancialApprovalEmailNotificationItemOTO> getFinancialApprovalEmailNotificationItemList(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCiDataFilterITO<?> aDataFilter) {

		BCcQueryBuilder<BCiFinancialApprovalEmailNotificationItemOTO> queryBuilder = createFinancialApprovalEmailNotificationForGridQueryBuilder(
				aMarketMandantCondition);
		HibernateQuery<BCiFinancialApprovalEmailNotificationItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, true, true);

		List<BCiFinancialApprovalEmailNotificationItemOTO> list = findAll(query, aDataFilter);
		return list;
	}

	@Override
	public Long getFinancialApprovalEmailNotificationItemCount(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCiDataFilterITO<?> aDataFilter) {

		BCcQueryBuilder<BCiFinancialApprovalEmailNotificationItemOTO> queryBuilder = createFinancialApprovalEmailNotificationForGridQueryBuilder(
				aMarketMandantCondition);
		HibernateQuery<BCiFinancialApprovalEmailNotificationItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, false, false);

		Long count = getCount(query);
		return count;
	}

	private BCcQueryBuilder<BCiFinancialApprovalEmailNotificationItemOTO> createFinancialApprovalEmailNotificationForGridQueryBuilder(
			BCiMarketMandantCondition aMarketMandantCondition) {
		return new BCcFinancialApprovalEmailNotificationForGridQueryBuilder(aMarketMandantCondition);
	}



	/* Financial approval notification */

	@Override
	public BCcFinancialApprovalNotificationEO insertFinancialApprovalNotification(BCcFinancialApprovalNotificationEO aFinancialApprovalNotificationEO) {
		BCcFinancialApprovalNotificationEO financialApprovalNotificationEO = insertData(aFinancialApprovalNotificationEO, true);
		return financialApprovalNotificationEO;
	}

	/* Financial Approval Tooltip*/

	@Override
	public BCcFinancialApprovalTooltipEO getFinancialApprovalTooltip(BCcDataId aFinancialApprovalTooltipId, LockMode aLockMode) {
		BCcFinancialApprovalTooltipEO financialApprovalTooltipEO = resolveData(
				BCcFinancialApprovalTooltipEO.class,
				aFinancialApprovalTooltipId,
				aLockMode);
		return financialApprovalTooltipEO;
	}

	@Override
	public BCcFinancialApprovalTooltipEO insertFinancialApprovalTooltip(BCcFinancialApprovalTooltipEO aFinancialApprovalTooltipEO) {
		BCcFinancialApprovalTooltipEO financialApprovalTooltipEO = insertData(aFinancialApprovalTooltipEO, true);
		return financialApprovalTooltipEO;
	}

	@Override
	public void deleteFinancialApprovalTooltip(BCcFinancialApprovalTooltipEO aFinancialApprovalTooltipEO) {
		deleteData(aFinancialApprovalTooltipEO);
	}

	@Override
	public List<BCcFinancialApprovalTooltipEO> getFinancialApprovalTooltipList(BCnFinancialApprovalFieldType aFinancialApprovalFieldType) {
		BCcgFinancialApprovalTooltipEOMetadata metadata = BCcgFinancialApprovalTooltipEOMetadata.financialApprovalTooltip;
		HibernateQuery<BCcFinancialApprovalTooltipEO> query = createDetachedQueryFrom(metadata);

		if (aFinancialApprovalFieldType != null) {
			query.where(metadata.financialApprovalFieldType.eq(aFinancialApprovalFieldType));
		}

		List<BCcFinancialApprovalTooltipEO> result = findAll(query);
		return result;
	}

	@Override
	public List<BCiFinancialApprovalTooltipItemOTO> getFinancialApprovalTooltipItemList(BCiDataFilterITO<?> aDataFilter) {
		BCcQueryBuilder<BCiFinancialApprovalTooltipItemOTO> queryBuilder = createFinancialApprovalTooltipForGridQueryBuilder();
		HibernateQuery<BCiFinancialApprovalTooltipItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, true, true);

		List<BCiFinancialApprovalTooltipItemOTO> list = findAll(query, aDataFilter);
		return list;
	}

	@Override
	public Long getFinancialApprovalTooltipItemCount(BCiDataFilterITO<?> aDataFilter) {
		BCcQueryBuilder<BCiFinancialApprovalTooltipItemOTO> queryBuilder = createFinancialApprovalTooltipForGridQueryBuilder();
		HibernateQuery<BCiFinancialApprovalTooltipItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, false, false);

		Long count = getCount(query);
		return count;
	}

	private BCcQueryBuilder<BCiFinancialApprovalTooltipItemOTO> createFinancialApprovalTooltipForGridQueryBuilder() {
		return new BCcFinancialApprovalTooltipQueryBuilder();
	}
}
