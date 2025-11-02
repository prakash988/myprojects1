package com.bcpraha.prj.sdsc.dal.dao.competition.salesman;

import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.hibernate.LockMode;
import org.springframework.stereotype.Repository;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.hibernate.querydsl.query.BCcBeanTransformer;
import com.bcpraha.prj.sdsc.bl.common.sale.BCnCarBrand;
import com.bcpraha.prj.sdsc.bl.common.to.common.BCiRecordPositionInResultSetOTO;
import com.bcpraha.prj.sdsc.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.sdsc.bl.common.to.competition.ranking.BCcgdSalesmanRankingInfoItemOTO;
import com.bcpraha.prj.sdsc.bl.common.to.competition.ranking.BCiDistrictRankingItemOTO;
import com.bcpraha.prj.sdsc.bl.common.to.competition.ranking.BCiRegionRankingItemOTO;
import com.bcpraha.prj.sdsc.bl.common.to.competition.ranking.BCiSalesmanRankingFlatItemOTO;
import com.bcpraha.prj.sdsc.bl.common.to.competition.ranking.BCiSalesmanRankingInfoItemOTO;
import com.bcpraha.prj.sdsc.bl.common.to.competition.ranking.BCiSalesmanRankingReportItemOTO;
import com.bcpraha.prj.sdsc.dal.common.competition.BCiRankingEvaluationData;
import com.bcpraha.prj.sdsc.dal.dao.common.BCcCommonDAO;
import com.bcpraha.prj.sdsc.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.BCcSaleEvaluationEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.BCcSaleEvaluationGroupEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.BCcSaleForceValidationEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.BCcSalesCompetitionEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.BCcSalesmanGroupDefinitionEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.BCcSalesmanGroupEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.BCcSalesmanParticipationEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.BCcgSaleEvaluationEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.BCcgSaleEvaluationGroupEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.BCcgSaleForceValidationEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.BCcgSalesCompetitionEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.BCcgSalesmanGroupDefinitionEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.BCcgSalesmanGroupEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.BCcgSalesmanParticipationEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.ranking.BCcSalesmanRankingForGridEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.ranking.BCcgSalesmanRankingForGridEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.trophy.BCcTrophySaleEvaluationGroupEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.trophy.BCcTrophyStepEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.trophy.BCcgTrophySaleEvaluationGroupEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.trophy.BCcgTrophyStepEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.salesman.BCcgSalesmanEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcgDistrictEOMetadata;
import com.querydsl.core.types.Expression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcSalesCompetitionDAO}
 * </p>
 * <p>
 * Description: Sales competition DAO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 23.08.2017 16:40
 */
@Repository
public class BCcSalesCompetitionDAO extends BCcCommonDAO implements BCiSalesCompetitionDAO {

	@Override
	public List<BCcSalesCompetitionEO> getSalesCompetitionList(
			BCcDataId aTrophyStepId,
			Date aSaleRegistrationStartDateStartDate,
			Date aSaleRegistrationStartDateEndDate,
			Date aDisplayUntilStartDate,
			Date aDisplayUntilEndDate) {
		BCcgSalesCompetitionEOMetadata salesCompetitionMetadata = BCcgSalesCompetitionEOMetadata.salesCompetition;
		HibernateQuery<BCcSalesCompetitionEO> query = createDetachedQueryFrom(salesCompetitionMetadata);

		if (aTrophyStepId != null) {
			BCcgTrophySaleEvaluationGroupEOMetadata trophySaleEvaluationGroupMetadata =
					BCcgTrophySaleEvaluationGroupEOMetadata.trophySaleEvaluationGroup;
			HibernateQuery<BCcTrophySaleEvaluationGroupEO> subQuery = createDetachedQueryFrom(trophySaleEvaluationGroupMetadata);

			BCcgTrophyStepEOMetadata trophyStepMetadata = BCcgTrophyStepEOMetadata.trophyStep;
			HibernateQuery<BCcTrophyStepEO> subSubQuery = createDetachedQueryFrom(trophyStepMetadata);

			subSubQuery.where(trophyStepMetadata.trophy.trophyId.eq(trophySaleEvaluationGroupMetadata.trophy.trophyId));
			subSubQuery.where(trophyStepMetadata.trophyStepId.eq(aTrophyStepId));

			subQuery.where(subSubQuery.exists());
			subQuery.where(trophySaleEvaluationGroupMetadata.saleEvaluationGroup.salesCompetition.competitionId.eq(salesCompetitionMetadata.competitionId));
			subQuery.select(trophySaleEvaluationGroupMetadata.trophySaleEvaluationGroupId);

			query.where(subQuery.exists());
		}

		if (aSaleRegistrationStartDateStartDate != null || aSaleRegistrationStartDateEndDate != null) {
			query.where(salesCompetitionMetadata.saleRegistrationStartDate.between(
					aSaleRegistrationStartDateStartDate,
					aSaleRegistrationStartDateEndDate));
		}

		if (aDisplayUntilStartDate != null || aDisplayUntilEndDate != null) {
			query.where(salesCompetitionMetadata.displayUntil.between(aDisplayUntilStartDate, aDisplayUntilEndDate));
		}

		List<BCcSalesCompetitionEO> resultList = findAll(query);
		return resultList;
	}

	@Override
	public BCcSaleEvaluationGroupEO getSaleEvaluationGroup(BCcDataId aSaleEvaluationGroupId, LockMode aLockMode) {
		BCcSaleEvaluationGroupEO salesEvaluationGroupEO = resolveData(BCcSaleEvaluationGroupEO.class, aSaleEvaluationGroupId, aLockMode);
		return salesEvaluationGroupEO;
	}

	@Override
	public BCcSaleEvaluationGroupEO findSaleEvaluationGroup(BCcDataId aCompetitionId, BCcDataId aSalesmanId) {
		BCcgSaleEvaluationGroupEOMetadata saleEvaluationGroupMetadata = BCcgSaleEvaluationGroupEOMetadata.saleEvaluationGroup;
		HibernateQuery<BCcSaleEvaluationGroupEO> query = createDetachedQueryFrom(saleEvaluationGroupMetadata);

		BCcgSalesmanGroupEOMetadata salesmanGroupMetadata = BCcgSalesmanGroupEOMetadata.salesmanGroup;
		HibernateQuery<BCcSalesmanGroupEO> subQuery = createDetachedQueryFrom(salesmanGroupMetadata);

		subQuery.where(salesmanGroupMetadata.salesman.salesmanId.eq(aSalesmanId));
		subQuery.where(salesmanGroupMetadata.salesmanGroupDefinition.saleEvaluationGroup.saleEvaluationGroupId.eq(saleEvaluationGroupMetadata.saleEvaluationGroupId));
		subQuery.select(salesmanGroupMetadata.salesmanGroupId);

		query.where(subQuery.exists());
		query.where(saleEvaluationGroupMetadata.salesCompetition.competitionId.eq(aCompetitionId));

		BCcSaleEvaluationGroupEO saleEvaluationGroupEO = findUniqueByQuery(query, false);

		return saleEvaluationGroupEO;

	}

	@Override
	public BCcSalesmanGroupDefinitionEO findSalesmanGroupDefinition(BCcDataId aCompetitionId, BCcDataId aSalesmanId) {
		BCcgSalesmanGroupDefinitionEOMetadata salesmanGroupDefinitionMetadata = BCcgSalesmanGroupDefinitionEOMetadata.salesmanGroupDefinition;
		HibernateQuery<BCcSalesmanGroupDefinitionEO> query = createDetachedQueryFrom(salesmanGroupDefinitionMetadata);

		BCcgSalesmanGroupEOMetadata salesmanGroupMetadata = BCcgSalesmanGroupEOMetadata.salesmanGroup;
		HibernateQuery<BCcSalesmanGroupEO> subQuery = createDetachedQueryFrom(salesmanGroupMetadata);

		subQuery.where(salesmanGroupMetadata.salesman.salesmanId.eq(aSalesmanId));
		subQuery.where(salesmanGroupMetadata.salesmanGroupDefinition.salesmanGroupDefinitionId.eq(salesmanGroupDefinitionMetadata.salesmanGroupDefinitionId));
		subQuery.select(salesmanGroupMetadata.salesmanGroupId);

		query.where(subQuery.exists());
		query.where(salesmanGroupDefinitionMetadata.saleEvaluationGroup.salesCompetition.competitionId.eq(aCompetitionId));

		BCcSalesmanGroupDefinitionEO salesmanGroupDefinitionEO = findUniqueByQuery(query, false);
		return salesmanGroupDefinitionEO;
	}

	@Override
	public BCcSalesmanGroupDefinitionEO getSalesmanGroupDefinition(BCcDataId aSalesmanGroupDefinitionId, LockMode aLockMode) {
		BCcSalesmanGroupDefinitionEO salesmanGroupDefinitionEO = resolveData(
				BCcSalesmanGroupDefinitionEO.class,
				aSalesmanGroupDefinitionId,
				aLockMode);

		return salesmanGroupDefinitionEO;
	}

	@Override
	public List<BCcSalesmanGroupDefinitionEO> getSalesmanGroupDefinitionList(BCcDataId aCompetitionId) {
		BCcgSalesmanGroupDefinitionEOMetadata salesmanGroupDefinitionMetadata = BCcgSalesmanGroupDefinitionEOMetadata.salesmanGroupDefinition;
		HibernateQuery<BCcSalesmanGroupDefinitionEO> query = createDetachedQueryFrom(salesmanGroupDefinitionMetadata);

		query.where(salesmanGroupDefinitionMetadata.saleEvaluationGroup.salesCompetition.competitionId.eq(aCompetitionId));

		List<BCcSalesmanGroupDefinitionEO> locRecordList = findAll(query);
		return locRecordList;
	}

	@Override
	public BCcSaleEvaluationEO findSaleEvaluation(BCcDataId aSaleRegistrationId, BCcDataId aSaleEvaluationGroupId) {
		BCcgSaleEvaluationEOMetadata saleEvaluationMetadata = BCcgSaleEvaluationEOMetadata.saleEvaluation;
		HibernateQuery<BCcSaleEvaluationEO> query = createDetachedQueryFrom(saleEvaluationMetadata);

		query.where(saleEvaluationMetadata.saleRegistration.saleRegistrationId.eq(aSaleRegistrationId));
		query.where(saleEvaluationMetadata.saleEvaluationGroup.saleEvaluationGroupId.eq(aSaleEvaluationGroupId));

		BCcSaleEvaluationEO saleEvaluationEO = findUniqueByQuery(query, false);
		return saleEvaluationEO;
	}

	@Override
	public BCcSaleEvaluationEO getSaleEvaluation(BCcDataId aSaleEvaluationId, LockMode aLockMode) {
		BCcSaleEvaluationEO saleEvaluationEO = resolveData(BCcSaleEvaluationEO.class, aSaleEvaluationId, aLockMode);
		return saleEvaluationEO;
	}

	@Override
	public BCcSaleEvaluationEO insertSaleEvaluation(BCcSaleEvaluationEO aSaleEvaluationEO) {
		BCcSaleEvaluationEO saleEvaluationEO = insertData(aSaleEvaluationEO, true);
		return saleEvaluationEO;
	}

	@Override
	public void deleteSaleEvaluation(BCcSaleEvaluationEO aSaleEvaluationEO) {
		deleteData(aSaleEvaluationEO);
	}

	@Override
	public List<BCcSaleEvaluationEO> getSaleEvaluationList(BCcDataId aSaleRegistrationId, BCcDataId[] aSalesCompetitionIds) {
		BCcgSaleEvaluationEOMetadata saleEvaluationMetadata = BCcgSaleEvaluationEOMetadata.saleEvaluation;
		HibernateQuery<BCcSaleEvaluationEO> query = createDetachedQueryFrom(saleEvaluationMetadata);

		if (aSaleRegistrationId != null) {
			query.where(saleEvaluationMetadata.saleRegistration.saleRegistrationId.eq(aSaleRegistrationId));
		}

		if (aSalesCompetitionIds != null) {
			query.where(
					saleEvaluationMetadata.saleEvaluationGroup.salesCompetition.competitionId.in(aSalesCompetitionIds, true)
			);
		}

		List<BCcSaleEvaluationEO> saleEvaluationList = findAll(query);
		return saleEvaluationList;
	}

	@Override
	public Long getSaleEvaluationCount(
			BCcDataId[] aSalesCompetitionIds,
			BCcDataId aSaleEvaluationGroupId,
			BCcDataId aExcludedSaleEvaluationId,
			BCnCarBrand aCarBrand,
			Date aSellingStartDate,
			Date aSellingEndDate,
			BCcDataId aRegionId,
			BCcDataId aDistrictId,
			BCcDataId aSalesmanId,
			BCcDataId aSalesmanGroupDefinitionId,
			String aCustomerName,
			String aCustomerCategoryCode) {
		BCcgSaleEvaluationEOMetadata saleEvaluationMetadata = BCcgSaleEvaluationEOMetadata.saleEvaluation;
		HibernateQuery<BCcSaleEvaluationEO> query = createDetachedQueryFrom(saleEvaluationMetadata);

		if (aExcludedSaleEvaluationId != null) {
			query.where(saleEvaluationMetadata.saleEvaluationId.eq(aExcludedSaleEvaluationId));
		}

		appendSaleEvaluationQuery(
				query,
				saleEvaluationMetadata,
				aSalesCompetitionIds,
				aSaleEvaluationGroupId,
				aCarBrand,
				aSellingStartDate,
				aSellingEndDate,
				aRegionId,
				aDistrictId,
				aSalesmanId,
				aSalesmanGroupDefinitionId,
				aCustomerName,
				aCustomerCategoryCode);

		Long count = getCount(query);
		return count;
	}

	private void appendSaleEvaluationQuery(
			HibernateQuery<BCcSaleEvaluationEO> aQuery,
			BCcgSaleEvaluationEOMetadata aSaleEvaluationMetadata,
			BCcDataId[] aSalesCompetitionIds,
			BCcDataId aSaleEvaluationGroupId,
			BCnCarBrand aCarBrand,
			Date aSellingStartDate,
			Date aSellingEndDate,
			BCcDataId aRegionId,
			BCcDataId aDistrictId,
			BCcDataId aSalesmanId,
			BCcDataId aSalesmanGroupDefinitionId,
			String aCustomerName,
			String aCustomerCategoryCode) {

		if (aRegionId != null || aDistrictId != null) {
			BCcgSalesmanEOMetadata salesmanMetadata = BCcgSalesmanEOMetadata.salesman;
			aQuery.innerJoin(aSaleEvaluationMetadata.saleRegistration.salesman, salesmanMetadata);

			BCcgDistrictEOMetadata districtMetadata = BCcgDistrictEOMetadata.district;
			aQuery.innerJoin(salesmanMetadata.dealer.district, districtMetadata);

			if (aRegionId != null) {
				aQuery.where(districtMetadata.region.regionId.eq(aRegionId));
			}
			if (aDistrictId != null) {
				aQuery.where(districtMetadata.districtId.eq(aDistrictId));
			}
		}
		if (aSalesCompetitionIds != null) {
			aQuery.where(aSaleEvaluationMetadata.saleEvaluationGroup.salesCompetition.competitionId.in(aSalesCompetitionIds, true));
		}
		if (aSaleEvaluationGroupId != null) {
			aQuery.where(aSaleEvaluationMetadata.saleEvaluationGroup.saleEvaluationGroupId.eq(aSaleEvaluationGroupId));
		}
		if (aCarBrand != null) {
			aQuery.where(aSaleEvaluationMetadata.saleRegistration.carBrand.eq(aCarBrand));
		}
		if (aSellingStartDate != null || aSellingEndDate != null) {
			aQuery.where(aSaleEvaluationMetadata.saleRegistration.sellingDate.between(aSellingStartDate, aSellingEndDate));
		}
		if (aSalesmanId != null) {
			aQuery.where(aSaleEvaluationMetadata.saleRegistration.salesman.salesmanId.eq(aSalesmanId));
		}
		if (aSalesmanGroupDefinitionId != null) {
			HibernateQuery<BCcDataId> subQuery = BCsCommonDaoUtils.createSalesmanGroupSubQuery(
					aSalesmanGroupDefinitionId, aSaleEvaluationMetadata.saleRegistration.salesman.salesmanId
			);

			subQuery.where(subQuery.exists());
		}
		if (aCustomerName != null) {
			aQuery.where(aSaleEvaluationMetadata.saleRegistration.customerName1.eq(aCustomerName));
		}
		if (aCustomerCategoryCode != null) {
			aQuery.where(aSaleEvaluationMetadata.saleRegistration.customerCategoryCode.eq(aCustomerCategoryCode));
		}
	}

	/* Sale force validation */

	@Override
	public BCcSaleForceValidationEO findSaleForceValidation(BCcDataId aSaleRegistrationId, BCcDataId aSaleCompetitionId) {
		BCcgSaleForceValidationEOMetadata saleForceValidationMetadata = BCcgSaleForceValidationEOMetadata.saleForceValidation;
		HibernateQuery<BCcSaleForceValidationEO> query = createDetachedQueryFrom(saleForceValidationMetadata);

		query.where(saleForceValidationMetadata.saleRegistration.saleRegistrationId.eq(aSaleRegistrationId));
		query.where(saleForceValidationMetadata.salesCompetition.competitionId.eq(aSaleCompetitionId));

		BCcSaleForceValidationEO result = findUniqueByQuery(query, false);
		return result;
	}

	@Override
	public BCcSaleForceValidationEO insertSaleForceValidation(BCcSaleForceValidationEO aSaleForceValidationEO) {
		BCcSaleForceValidationEO saleForceValidationEO = insertData(aSaleForceValidationEO, true);
		return saleForceValidationEO;
	}

	@Override
	public void deleteSaleForceValidation(BCcSaleForceValidationEO aSaleForceValidationEO) {
		deleteData(aSaleForceValidationEO);
	}

	@Override
	public List<BCcSaleForceValidationEO> getSaleForceValidationList(BCcDataId aSaleRegistrationId) {
		BCcgSaleForceValidationEOMetadata saleForceValidationMetadata = BCcgSaleForceValidationEOMetadata.saleForceValidation;
		HibernateQuery<BCcSaleForceValidationEO> query = createDetachedQueryFrom(saleForceValidationMetadata);

		if (aSaleRegistrationId != null) {
			query.where(saleForceValidationMetadata.saleRegistration.saleRegistrationId.eq(aSaleRegistrationId));
		}

		List<BCcSaleForceValidationEO> list = findAll(query);
		return list;
	}

	/* Salesman group */

	@Override
	public BCcSalesmanGroupEO findSalesmanGroup(BCcDataId aSalesmanGroupDefinitionId, BCcDataId aSalesmanId) {
		BCcgSalesmanGroupEOMetadata salesmanGroupMetadata = BCcgSalesmanGroupEOMetadata.salesmanGroup;
		HibernateQuery<BCcSalesmanGroupEO> query = createDetachedQueryFrom(salesmanGroupMetadata);

		query.where(salesmanGroupMetadata.salesmanGroupDefinition.salesmanGroupDefinitionId.eq(aSalesmanGroupDefinitionId));
		query.where(salesmanGroupMetadata.salesman.salesmanId.eq(aSalesmanId));

		BCcSalesmanGroupEO salesmanGroupEO = findUniqueByQuery(query, false);
		return salesmanGroupEO;
	}

	@Override
	public BCcSalesmanGroupEO insertSalesmanGroup(BCcSalesmanGroupEO aSalesmanGroupEO) {
		BCcSalesmanGroupEO salesmanGroupEO = insertData(aSalesmanGroupEO, true);
		return salesmanGroupEO;
	}

	@Override
	public void deleteSalesmanGroup(BCcSalesmanGroupEO aSalesmanGroupEO) {
		deleteData(aSalesmanGroupEO);
	}

	@Override
	public List<BCcSalesmanGroupEO> getSalesmanGroupList(
			BCcDataId aSalesmanGroupDefinitionId,
			Collection<BCcDataId> aSalesmanIdCollection,
			BCcDataId[] aSalesCompetitionIds) {
		BCcgSalesmanGroupEOMetadata salesmanGroupMetadata = BCcgSalesmanGroupEOMetadata.salesmanGroup;
		HibernateQuery<BCcSalesmanGroupEO> query = createDetachedQueryFrom(salesmanGroupMetadata);

		if (aSalesmanIdCollection != null) {
			query.where(salesmanGroupMetadata.salesman.salesmanId.in(aSalesmanIdCollection, false));
		}

		if (aSalesmanGroupDefinitionId != null) {
			query.where(salesmanGroupMetadata.salesmanGroupDefinition.salesmanGroupDefinitionId.eq(aSalesmanGroupDefinitionId));
		}

		if (aSalesCompetitionIds != null) {
			BCcgSaleEvaluationGroupEOMetadata saleEvaluationGroupMetadata = BCcgSaleEvaluationGroupEOMetadata.saleEvaluationGroup;
			query.innerJoin(salesmanGroupMetadata.salesmanGroupDefinition.saleEvaluationGroup, saleEvaluationGroupMetadata);

			query.where(saleEvaluationGroupMetadata.salesCompetition.competitionId.in(aSalesCompetitionIds, true));
		}

		List<BCcSalesmanGroupEO> salesmanGroupList = findAll(query);
		return salesmanGroupList;

	}

	@Override
	public BCcSalesmanParticipationEO findSalesmanParticipation(BCcDataId aCompetitionId, BCcDataId aSalesmanId) {
		BCcgSalesmanParticipationEOMetadata salesmanParticipationMetadata = BCcgSalesmanParticipationEOMetadata.salesmanParticipation;
		HibernateQuery<BCcSalesmanParticipationEO> query = createDetachedQueryFrom(salesmanParticipationMetadata);

		query.where(salesmanParticipationMetadata.salesCompetition.competitionId.eq(aCompetitionId));
		query.where(salesmanParticipationMetadata.salesman.salesmanId.eq(aSalesmanId));

		BCcSalesmanParticipationEO salesmanParticipationEO = findUniqueByQuery(query, false);
		return salesmanParticipationEO;
	}

	@Override
	public BCcSalesmanParticipationEO insertSalesmanParticipation(BCcSalesmanParticipationEO aSalesmanParticipationEO) {
		BCcSalesmanParticipationEO salesmanParticipationEO = insertData(aSalesmanParticipationEO, true);
		return salesmanParticipationEO;
	}

	@Override
	public List<BCiRankingEvaluationData> getRankingEvaluationList(BCcDataId aCompetitionId, BCcDataId aSalesmanGroupDefinitionId) {
		BCcgSalesmanRankingForGridEOMetadata salesmanRankingForGridMetadata = BCcgSalesmanRankingForGridEOMetadata.salesmanRankingForGrid;
		HibernateQuery<BCiRankingEvaluationData> query = createDetachedQueryFrom(salesmanRankingForGridMetadata);

		query.where(salesmanRankingForGridMetadata.competitionId.eq(aCompetitionId));
		query.where(salesmanRankingForGridMetadata.salesmanGroupDefinitionId.eq(aSalesmanGroupDefinitionId));
		query.orderBy(salesmanRankingForGridMetadata.position.asc());
		query.orderBy(salesmanRankingForGridMetadata.salesmanId.asc());

		List<BCiRankingEvaluationData> list = findAll(query);
		return list;
	}

	@Override
	public List<BCiSalesmanRankingFlatItemOTO> getSalesmanRankingFlatItemList(
			BCcDataId aCompetitionId, BCcDataId aSalesmanGroupDefinitionId, BCiDataFilterITO<?> aDataFilter) {

		BCcSalesmanRankingForGridQueryBuilder queryBuilder = createSalesmanRankingForGridQueryBuilder(
				aCompetitionId, aSalesmanGroupDefinitionId);

		HibernateQuery<BCiSalesmanRankingFlatItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, true, true);

		List<BCiSalesmanRankingFlatItemOTO> list = findAll(query, aDataFilter);
		return list;
	}

	@Override
	public Long getSalesmanRankingCount(BCcDataId aCompetitionId, BCcDataId aSalesmanGroupDefinitionId, BCiDataFilterITO<?> aDataFilter) {
		BCcSalesmanRankingForGridQueryBuilder queryBuilder = createSalesmanRankingForGridQueryBuilder(
				aCompetitionId, aSalesmanGroupDefinitionId);

		HibernateQuery<BCiSalesmanRankingFlatItemOTO> query = queryBuilder.buildQuery(
				null, aDataFilter, false, false);

		Long count = getCount(query);
		return count;
	}

	@Override
	public BCiRecordPositionInResultSetOTO getSalesmanRankingPositionByFilter(
			BCcDataId aCompetitionId, BCcDataId aSalesmanGroupDefinitionId, BCcDataId aSalesmanId, BCiDataFilterITO<?> aDataFilter) {
		BCcSalesmanRankingForGridQueryBuilder queryBuilder = createSalesmanRankingForGridQueryBuilder(
				aCompetitionId, aSalesmanGroupDefinitionId);

		HibernateQuery<BCiSalesmanRankingFlatItemOTO> query = queryBuilder.buildQuery(
				null, aDataFilter, false, true);

		BCcgSalesmanRankingForGridEOMetadata entityMetadata = queryBuilder.getSalesmanRankingForGridMetadata();

		BCiRecordPositionInResultSetOTO recordPositionInResultSet = resolveRecordPositionInResultSet(
				query.select(entityMetadata.salesmanId), entityMetadata.salesmanId, aSalesmanId, aDataFilter.getRecordCount());

		return recordPositionInResultSet;
	}

	private BCcSalesmanRankingForGridQueryBuilder createSalesmanRankingForGridQueryBuilder(
			BCcDataId aCompetitionId, BCcDataId aSalesmanGroupDefinitionId) {

		BCcSalesmanRankingForGridQueryBuilder queryBuilder = new BCcSalesmanRankingForGridQueryBuilder(
				aCompetitionId, aSalesmanGroupDefinitionId);

		return queryBuilder;
	}

	@Override
	public List<BCiSalesmanRankingInfoItemOTO> getTopSalesmanRankingInfoList(
			BCcDataId aCompetitionId,
			BCcDataId aSalesmanGroupDefinitionId,
			Collection<BCcDataId> aExcludedSalesmanIdCollection,
			Integer aStartIndex,
			Integer aRecordCount) {

		BCcgSalesmanRankingForGridEOMetadata salesmanRankingForGridMetadata = BCcgSalesmanRankingForGridEOMetadata.salesmanRankingForGrid;
		HibernateQuery<BCcSalesmanRankingForGridEO> query = createDetachedQueryFrom(salesmanRankingForGridMetadata);

		if (aCompetitionId != null) {
			query.where(salesmanRankingForGridMetadata.competitionId.eq(aCompetitionId));
		}

		if (aSalesmanGroupDefinitionId != null) {
			query.where(salesmanRankingForGridMetadata.salesmanGroupDefinitionId.eq(aSalesmanGroupDefinitionId));
		}

		if (aExcludedSalesmanIdCollection != null) {
			query.where(salesmanRankingForGridMetadata.salesmanId.in(aExcludedSalesmanIdCollection, true));
		}

		query.orderBy(salesmanRankingForGridMetadata.position.asc());
		query.orderBy(salesmanRankingForGridMetadata.salesmanId.asc());

		/* HPTASK martin.hruska 20.11.2023 10:10 otherwise the findAll method fails because aStartIndex is equal to -1 (should be probably handled in the findAll method) */

		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>(2);

		fieldProjectionMap.put(
				BCcgTOMetadata.COMPETITION_RANKING_SALESMAN_RANKING_INFO_ITEM_OTO.SALESMAN_ID,
				salesmanRankingForGridMetadata.salesmanId);
		fieldProjectionMap.put(
				BCcgTOMetadata.COMPETITION_RANKING_SALESMAN_RANKING_INFO_ITEM_OTO.TOTAL_POINTS, salesmanRankingForGridMetadata.totalPoints);

		List<BCiSalesmanRankingInfoItemOTO> list = findAll(
				query.select(new BCcBeanTransformer<>(BCcgdSalesmanRankingInfoItemOTO.class, fieldProjectionMap)),
				aStartIndex,
				aRecordCount);

		return list;
	}

	@Override
	public List<BCiDistrictRankingItemOTO> getDistrictRankingItemList(
			BCcDataId aCompetitionId, BCcDataId aSalesmanGroupDefinitionId, BCiDataFilterITO<?> aDataFilter) {

		BCcDistrictRankingForGridQueryBuilder queryBuilder = createDistrictRankingForGridQueryBuilder(
				aCompetitionId,
				aSalesmanGroupDefinitionId);

		HibernateQuery<BCiDistrictRankingItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, true, true);

		List<BCiDistrictRankingItemOTO> list = findAll(query, aDataFilter);
		return list;

	}

	@Override
	public Long getDistrictRankingCount(
			BCcDataId aCompetitionId, BCcDataId aSalesmanGroupDefinitionId, BCiDataFilterITO<?> aDataFilter) {

		BCcDistrictRankingForGridQueryBuilder queryBuilder = createDistrictRankingForGridQueryBuilder(
				aCompetitionId,
				aSalesmanGroupDefinitionId);

		HibernateQuery<BCiDistrictRankingItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, false, false);

		Long count = getCount(query);
		return count;
	}

	private BCcDistrictRankingForGridQueryBuilder createDistrictRankingForGridQueryBuilder(
			BCcDataId aCompetitionId,
			BCcDataId aSalesmanGroupDefinitionId) {

		BCcDistrictRankingForGridQueryBuilder queryBuilder = new BCcDistrictRankingForGridQueryBuilder(
				aCompetitionId,
				aSalesmanGroupDefinitionId);

		return queryBuilder;
	}

	@Override
	public List<BCiRegionRankingItemOTO> getRegionRankingItemList(
			BCcDataId aCompetitionId, BCcDataId aSalesmanGroupDefinitionId, BCiDataFilterITO<?> aDataFilter) {

		BCcRegionRankingForGridQueryBuilder queryBuilder = createRegionRankingForGridQueryBuilder(
				aCompetitionId,
				aSalesmanGroupDefinitionId);

		HibernateQuery<BCiRegionRankingItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, true, true);

		List<BCiRegionRankingItemOTO> list = findAll(query, aDataFilter);
		return list;

	}

	@Override
	public Long getRegionRankingCount(
			BCcDataId aCompetitionId, BCcDataId aSalesmanGroupDefinitionId, BCiDataFilterITO<?> aDataFilter) {

		BCcRegionRankingForGridQueryBuilder queryBuilder = createRegionRankingForGridQueryBuilder(
				aCompetitionId,
				aSalesmanGroupDefinitionId);

		HibernateQuery<BCiRegionRankingItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, false, false);

		Long count = getCount(query);
		return count;

	}

	private BCcRegionRankingForGridQueryBuilder createRegionRankingForGridQueryBuilder(
			BCcDataId aCompetitionId,
			BCcDataId aSalesmanGroupDefinitionId) {

		BCcRegionRankingForGridQueryBuilder queryBuilder = new BCcRegionRankingForGridQueryBuilder(
				aCompetitionId,
				aSalesmanGroupDefinitionId);

		return queryBuilder;
	}

	@Override
	public List<BCiSalesmanRankingReportItemOTO> getSalesmanRankingReportItemList(BCcDataId aCompetitionId) {
		BCcSalesmanRankingReportQueryBuilder queryBuilder = new BCcSalesmanRankingReportQueryBuilder(aCompetitionId);

		HibernateQuery<BCiSalesmanRankingReportItemOTO> query = queryBuilder.buildQuery(null, null, true, true);

		List<BCiSalesmanRankingReportItemOTO> list = findAll(query);
		return list;
	}

}
