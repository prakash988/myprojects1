package com.bcpraha.prj.sdsc.dal.dao.prize;

import java.math.BigDecimal;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.Set;

import org.hibernate.LockMode;
import org.springframework.stereotype.Repository;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnPrizeRefusalDeadlineNotificationType;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnPrizeState;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnPrizeType;
import com.bcpraha.prj.sdsc.bl.common.to.common.BCiRecordPositionInResultSetOTO;
import com.bcpraha.prj.sdsc.bl.common.to.prize.BCiAcceptedPrizeItemOTO;
import com.bcpraha.prj.sdsc.bl.common.to.prize.BCiNewPrizeItemOTO;
import com.bcpraha.prj.sdsc.bl.common.to.prize.BCiPrizeItemOTO;
import com.bcpraha.prj.sdsc.bl.common.to.prize.BCiRefusedPrizeItemOTO;
import com.bcpraha.prj.sdsc.dal.dao.common.BCcCommonDAO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcgLotteryPrizeEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.prize.BCcAcceptedPrizeForGridEO;
import com.bcpraha.prj.sdsc.dal.eo.prize.BCcPrizeDefinitionEO;
import com.bcpraha.prj.sdsc.dal.eo.prize.BCcPrizeDocumentEO;
import com.bcpraha.prj.sdsc.dal.eo.prize.BCcPrizeEO;
import com.bcpraha.prj.sdsc.dal.eo.prize.BCcPrizeNotificationEO;
import com.bcpraha.prj.sdsc.dal.eo.prize.BCcgAcceptedPrizeForGridEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.prize.BCcgPrizeDefinitionEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.prize.BCcgPrizeEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.prize.BCcgPrizeNotificationEOMetadata;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcPrizeDAO}
 * </p>
 * <p>
 * Description: The club prize DAO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 20/11/2020 17:28
 */
@Repository
public class BCcPrizeDAO extends BCcCommonDAO implements BCiPrizeDAO {

	@Override
	public BCcPrizeDefinitionEO getPrizeDefinition(BCcDataId aPrizeDefinitionId, LockMode aLockMode) {
		BCcPrizeDefinitionEO prizeDefinitionEO = resolveData(BCcPrizeDefinitionEO.class, aPrizeDefinitionId, aLockMode);
		return prizeDefinitionEO;
	}

	@Override
	public BCcPrizeDefinitionEO findPrizeDefinition(BCcDataId aDepartmentId, Integer aYear, String aPrizeCode) {
		BCcgPrizeDefinitionEOMetadata metadata = BCcgPrizeDefinitionEOMetadata.prizeDefinition;
		HibernateQuery<BCcPrizeDefinitionEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.department.departmentId.eq(aDepartmentId));
		query.where(metadata.year.eq(aYear));
		query.where(metadata.prizeCode.eq(aPrizeCode));

		BCcPrizeDefinitionEO prizeDefinitionEO = findUniqueByQuery(query, false);
		return prizeDefinitionEO;
	}

	@Override
	public BCcPrizeDefinitionEO findPrizeDefinitionByLotteryPrize(BCcDataId aLotteryPrizeId) {
		BCcgPrizeDefinitionEOMetadata metadata = BCcgPrizeDefinitionEOMetadata.prizeDefinition;
		HibernateQuery<BCcPrizeDefinitionEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.lotteryPrize.lotteryPrizeId.eq(aLotteryPrizeId));

		BCcPrizeDefinitionEO prizeDefinitionEO = findUniqueByQuery(query, false);
		return prizeDefinitionEO;
	}

	@Override
	public BCcPrizeDefinitionEO findPrizeDefinitionByTrophySaleEvaluationGroupId(BCcDataId aTrophySaleEvaluationGroupId) {
		BCcgPrizeDefinitionEOMetadata metadata = BCcgPrizeDefinitionEOMetadata.prizeDefinition;
		HibernateQuery<BCcPrizeDefinitionEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.trophySaleEvaluationGroup.trophySaleEvaluationGroupId.eq(aTrophySaleEvaluationGroupId));

		BCcPrizeDefinitionEO prizeDefinitionEO = findUniqueByQuery(query, false);
		return prizeDefinitionEO;
	}

	@Override
	public BCcPrizeDefinitionEO findPrizeDefinition(Integer aYear, String aPrizeName, BCnPrizeType aPrizeType) {
		if (aPrizeType != BCnPrizeType.OTHER) {
			throw new IllegalArgumentException("This method can't be used for [" + aPrizeType + "]!");
		}

		BCcgPrizeDefinitionEOMetadata metadata = BCcgPrizeDefinitionEOMetadata.prizeDefinition;
		HibernateQuery<BCcPrizeDefinitionEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.year.eq(aYear));
		query.where(metadata.prizeName.eq(aPrizeName));
		query.where(metadata.prizeType.eq(aPrizeType));

		BCcPrizeDefinitionEO prizeDefinitionEO = findUniqueByQuery(query, false);
		return prizeDefinitionEO;
	}

	@Override
	public BCcPrizeDefinitionEO insertPrizeDefinition(BCcPrizeDefinitionEO aPrizeDefinitionEO) {
		BCcPrizeDefinitionEO prizeDefinitionEO = insertData(aPrizeDefinitionEO, true);
		return prizeDefinitionEO;
	}

	@Override
	public void deletePrizeDefinition(BCcPrizeDefinitionEO aPrizeDefinitionEO) {
		List<BCcPrizeEO> prizeList = getPrizeList(
				null,
				null,
				aPrizeDefinitionEO.getPrizeDefinitionId(),
				null,
				null,
				null,
				null);

		prizeList.forEach(this::deletePrize);
		deleteData(aPrizeDefinitionEO);
	}

	@Override
	public List<BCcPrizeDefinitionEO> getPrizeDefinitionList(Integer aYear) {
		BCcgPrizeDefinitionEOMetadata metadata = BCcgPrizeDefinitionEOMetadata.prizeDefinition;
		HibernateQuery<BCcPrizeDefinitionEO> query = createDetachedQueryFrom(metadata);

		if (aYear != null) {
			query.where(metadata.year.eq(aYear));
		}

		List<BCcPrizeDefinitionEO> clubPrizeList = findAll(query);
		return clubPrizeList;
	}

	@Override
	public BCcPrizeEO findPrize(BCcDataId aPrizeDefinitionId, BCcDataId aSalesmanId) {
		BCcgPrizeEOMetadata metadata = BCcgPrizeEOMetadata.prize;
		HibernateQuery<BCcPrizeEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.prizeDefinition.prizeDefinitionId.eq(aPrizeDefinitionId));
		query.where(metadata.salesman.salesmanId.eq(aSalesmanId));

		BCcPrizeEO prizeEO = findUniqueByQuery(query, false);
		return prizeEO;
	}

	@Override
	public BCcPrizeEO getPrize(BCcDataId aPrizeId, LockMode aLockMode) {
		BCcPrizeEO prizeEO = resolveData(BCcPrizeEO.class, aPrizeId, aLockMode);
		return prizeEO;
	}

	@Override
	public BCcPrizeEO insertPrize(BCcPrizeEO aPrizeEO) {
		BCcPrizeEO prizeEO = insertData(aPrizeEO, true);
		return prizeEO;
	}

	@Override
	public void deletePrize(BCcPrizeEO aPrizeEO) {
		Collection<BCcPrizeDocumentEO> prizeDocumentCollection = aPrizeEO.getPrizeDocumentCollection();
		prizeDocumentCollection.forEach(this::deletePrizeDocument);
		deleteData(aPrizeEO);
	}

	@Override
	public List<BCcPrizeEO> getPrizeList(
			BCcDataId aDepartmentId,
			Set<BCcDataId> aSalesmanIdSet,
			BCcDataId aPrizeDefinitionId,
			BCnPrizeState aPrizeState,
			Boolean aTaxPaidBySeat,
			Date aPrizeAvailableAtStartDate,
			Date aPrizeAvailableAtEndDate) {

		BCcgPrizeEOMetadata metadata = BCcgPrizeEOMetadata.prize;
		HibernateQuery<BCcPrizeEO> query = createDetachedQueryFrom(metadata);

		if (aDepartmentId != null) {
			query.where(metadata.prizeDefinition.department.departmentId.eq(aDepartmentId));
		}

		if (aSalesmanIdSet != null) {
			query.where(metadata.salesman.salesmanId.in(aSalesmanIdSet, false));
		}

		if (aPrizeDefinitionId != null) {
			query.where(metadata.prizeDefinition.prizeDefinitionId.eq(aPrizeDefinitionId));
		}

		if (aPrizeState != null) {
			query.where(metadata.prizeState.eq(aPrizeState));
		}

		if (aTaxPaidBySeat != null) {
			query.where(metadata.isTaxPaidBySeat.eq(aTaxPaidBySeat));
		}

		if (aPrizeAvailableAtStartDate != null || aPrizeAvailableAtEndDate != null) {
			query.where(metadata.prizeAvailableAt.between(aPrizeAvailableAtStartDate, aPrizeAvailableAtEndDate));
		}

		List<BCcPrizeEO> list = findAll(query);
		return list;
	}

	@Override
	public List<BCcPrizeEO> getPrizeList(BCnPrizeState aPrizeState, Date aRefusalDeadlineStartDate, Date aRefusalDeadlineEndDate) {
		BCcgPrizeEOMetadata metadata = BCcgPrizeEOMetadata.prize;
		HibernateQuery<BCcPrizeEO> query = createDetachedQueryFrom(metadata);

		if (aPrizeState != null) {
			query.where(metadata.prizeState.eq(aPrizeState));
		}

		if (aRefusalDeadlineStartDate != null || aRefusalDeadlineEndDate != null) {
			query.where(metadata.refusalDeadline.between(aRefusalDeadlineStartDate, aRefusalDeadlineEndDate));
		}

		List<BCcPrizeEO> list = findAll(query);
		return list;
	}

	@Override
	public Long getPrizeCount(BCcDataId aDepartmentId, BCcDataId aSalesmanId, BCcDataId aLotteryPrizeCategoryId, BCnPrizeState aPrizeState) {
		BCcgPrizeEOMetadata prizeMetadata = BCcgPrizeEOMetadata.prize;
		HibernateQuery<BCcPrizeEO> query = createDetachedQueryFrom(prizeMetadata);

		if (aDepartmentId != null) {
			query.where(prizeMetadata.prizeDefinition.department.departmentId.eq(aDepartmentId));
		}

		if (aSalesmanId != null) {
			query.where(prizeMetadata.salesman.salesmanId.eq(aSalesmanId));
		}

		if (aLotteryPrizeCategoryId != null) {
			BCcgLotteryPrizeEOMetadata lotteryPrizeMetadata = BCcgLotteryPrizeEOMetadata.lotteryPrize;

			query.innerJoin(prizeMetadata.prizeDefinition.lotteryPrize, lotteryPrizeMetadata);
			query.where(lotteryPrizeMetadata.lotteryPrizeCategory.lotteryPrizeCategoryId.eq(aLotteryPrizeCategoryId));
		}

		if (aPrizeState != null) {
			query.where(prizeMetadata.prizeState.eq(aPrizeState));
		}

		Long count = getCount(query);
		return count;
	}

	@Override
	public Long getPrizeCount(BCcDataId aOriginalPrizeId, BCcDataId aTrophyEvaluationId) {
		BCcgPrizeEOMetadata metadata = BCcgPrizeEOMetadata.prize;
		HibernateQuery<BCcPrizeEO> query = createDetachedQueryFrom(metadata);

		if (aOriginalPrizeId != null) {
			query.where(metadata.originalPrize.prizeId.eq(aOriginalPrizeId));
		}

		if (aTrophyEvaluationId != null) {
			query.where(metadata.trophyEvaluation.trophyEvaluationId.eq(aTrophyEvaluationId));
		}

		Long count = getCount(query);
		return count;
	}

	@Override
	public List<BCiNewPrizeItemOTO> getNewPrizeItemList(
			BCcDataId aDepartmentId, Set<BCcDataId> aSalesmanIdSet, Integer aYear, BCiDataFilterITO<?> aDataFilter) {

		BCcNewPrizeForGridQueryBuilder queryBuilder = createNewPrizeForGridQueryBuilder(aDepartmentId, aSalesmanIdSet, aYear);
		HibernateQuery<BCiNewPrizeItemOTO> query = queryBuilder.buildQuery(
				null, aDataFilter, true, true);

		List<BCiNewPrizeItemOTO> list = findAll(query, aDataFilter);
		return list;
	}

	@Override
	public Long getNewPrizeItemCount(BCcDataId aDepartmentId, Set<BCcDataId> aSalesmanIdSet, Integer aYear, BCiDataFilterITO<?> aDataFilter) {
		BCcNewPrizeForGridQueryBuilder queryBuilder = createNewPrizeForGridQueryBuilder(aDepartmentId, aSalesmanIdSet, aYear);
		HibernateQuery<BCiNewPrizeItemOTO> query = queryBuilder.buildQuery(
				null, aDataFilter, false, false);

		Long count = getCount(query);
		return count;
	}

	private BCcNewPrizeForGridQueryBuilder createNewPrizeForGridQueryBuilder(
			BCcDataId aDepartmentId, Set<BCcDataId> aSalesmanIdSet, Integer aYear) {

		BCcNewPrizeForGridQueryBuilder newPrizeForGridQueryBuilder = new BCcNewPrizeForGridQueryBuilder(aDepartmentId, aSalesmanIdSet, aYear);
		return newPrizeForGridQueryBuilder;
	}

	@Override
	public List<BCiAcceptedPrizeItemOTO> getAcceptedPrizeItemList(
			BCcDataId aDepartmentId, Set<BCcDataId> aSalesmanIdSet, Integer aYear, BCiDataFilterITO<?> aDataFilter) {

		BCcAcceptedPrizeForGridQueryBuilder queryBuilder = createAcceptedPrizeForGridQueryBuilder(aDepartmentId, aSalesmanIdSet, aYear);
		HibernateQuery<BCiAcceptedPrizeItemOTO> query = queryBuilder.buildQuery(
				null, aDataFilter, true, true);

		List<BCiAcceptedPrizeItemOTO> list = findAll(query, aDataFilter);
		return list;
	}

	@Override
	public Long getAcceptedPrizeCount(
			BCcDataId aDepartmentId, Set<BCcDataId> aSalesmanIdSet, Integer aYear, BCiDataFilterITO<?> aDataFilter) {

		BCcAcceptedPrizeForGridQueryBuilder queryBuilder = createAcceptedPrizeForGridQueryBuilder(aDepartmentId, aSalesmanIdSet, aYear);
		HibernateQuery<BCiAcceptedPrizeItemOTO> query = queryBuilder.buildQuery(
				null, aDataFilter, false, false);

		Long count = getCount(query);
		return count;
	}

	private BCcAcceptedPrizeForGridQueryBuilder createAcceptedPrizeForGridQueryBuilder(
			BCcDataId aDepartmentId, Set<BCcDataId> aSalesmanIdSet, Integer aYear) {

		BCcAcceptedPrizeForGridQueryBuilder acceptedPrizeForGridQueryBuilder = new BCcAcceptedPrizeForGridQueryBuilder(
				aDepartmentId, aSalesmanIdSet, aYear);

		return acceptedPrizeForGridQueryBuilder;
	}

	@Override
	public List<Integer> getAcceptedPrizeAvailableYearList(BCcDataId aDepartmentId, Set<BCcDataId> aSalesmanIdSet) {
		BCcgAcceptedPrizeForGridEOMetadata metadata = BCcgAcceptedPrizeForGridEOMetadata.acceptedPrizeForGrid;
		HibernateQuery<BCcAcceptedPrizeForGridEO> query = createDetachedQueryFrom(metadata);

		if (aDepartmentId != null) {
			query.where(metadata.departmentId.eq(aDepartmentId));
		}
		if (aSalesmanIdSet != null) {
			query.where(metadata.salesmanId.in(aSalesmanIdSet, false));
		}

		query.orderBy(metadata.prizeAvailableYear.desc());

		List<Integer> yearList = findAll(query.select(metadata.prizeAvailableYear).distinct());
		return yearList;
	}

	@Override
	public BigDecimal getAcceptedPrizeTotalPrice(
			BCcDataId aDepartmentId, Set<BCcDataId> aSalesmanIdSet, Integer aYear, Boolean aTaxPaidBySeat) {

		BCcAcceptedPrizeForGridQueryBuilder queryBuilder = createAcceptedPrizeForGridQueryBuilder(aDepartmentId, aSalesmanIdSet, aYear);
		HibernateQuery<BCiAcceptedPrizeItemOTO> query = queryBuilder.buildQuery(
				null, null, false, false);

		BCcgAcceptedPrizeForGridEOMetadata metadata = queryBuilder.getMetadata();

		if (aTaxPaidBySeat != null) {
			query.where(metadata.isTaxPaidBySeat.eq(aTaxPaidBySeat));
		}

		BigDecimal sum = findUniqueByQuery(query.select(metadata.totalPrice.sum()), false);
		return sum;
	}

	@Override
	public List<BCiRefusedPrizeItemOTO> getRefusedPrizeItemList(
			BCcDataId aDepartmentId, Set<BCcDataId> aSalesmanIdSet, Integer aYear, BCiDataFilterITO<?> aDataFilter) {

		BCcRefusedPrizeForGridQueryBuilder queryBuilder = createdRefusedPrizeForGridQueryBuilder(aDepartmentId, aSalesmanIdSet, aYear);
		HibernateQuery<BCiRefusedPrizeItemOTO> query = queryBuilder.buildQuery(
				null, aDataFilter, true, true);

		List<BCiRefusedPrizeItemOTO> list = findAll(query, aDataFilter);
		return list;
	}

	@Override
	public Long getRefusedPrizeCount(BCcDataId aDepartmentId, Set<BCcDataId> aSalesmanIdSet, Integer aYear, BCiDataFilterITO<?> aDataFilter) {
		BCcRefusedPrizeForGridQueryBuilder queryBuilder = createdRefusedPrizeForGridQueryBuilder(aDepartmentId, aSalesmanIdSet, aYear);
		HibernateQuery<BCiRefusedPrizeItemOTO> query = queryBuilder.buildQuery(
				null, aDataFilter, false, false);

		Long count = getCount(query);
		return count;
	}

	private BCcRefusedPrizeForGridQueryBuilder createdRefusedPrizeForGridQueryBuilder(
			BCcDataId aDepartmentId, Set<BCcDataId> aSalesmanIdSet, Integer aYear) {

		BCcRefusedPrizeForGridQueryBuilder refusedPrizeForGridQueryBuilder = new BCcRefusedPrizeForGridQueryBuilder(
				aDepartmentId, aSalesmanIdSet, aYear);

		return refusedPrizeForGridQueryBuilder;
	}

	@Override
	public List<BCiPrizeItemOTO> getPrizeItemList(
			BCcDataId aDepartmentId, Set<BCcDataId> aSalesmanIdSet, Integer aYear, Boolean aActive, BCiDataFilterITO<?> aDataFilter) {

		BCcPrizeForGridQueryBuilder queryBuilder = createdPrizeForGridQueryBuilder(aDepartmentId, aSalesmanIdSet, aYear, aActive);
		HibernateQuery<BCiPrizeItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, true, true);

		List<BCiPrizeItemOTO> list = findAll(query, aDataFilter);
		return list;
	}

	@Override
	public Long getPrizeCount(
			BCcDataId aDepartmentId, Set<BCcDataId> aSalesmanIdSet, Integer aYear, Boolean aActive, BCiDataFilterITO<?> aDataFilter) {

		BCcPrizeForGridQueryBuilder queryBuilder = createdPrizeForGridQueryBuilder(aDepartmentId, aSalesmanIdSet, aYear, aActive);
		HibernateQuery<BCiPrizeItemOTO> query = queryBuilder.buildQuery(
				null, aDataFilter, false, false);

		Long count = getCount(query);
		return count;
	}

	@Override
	public BCiRecordPositionInResultSetOTO getPrizePositionByFilter(
			BCcDataId aDepartmentId,
			BCcDataId aPrizeId,
			Set<BCcDataId> aSalesmanIdSet,
			Integer aYear,
			Boolean aActive,
			BCiDataFilterITO<?> aDataFilter) {

		BCcPrizeForGridQueryBuilder queryBuilder = createdPrizeForGridQueryBuilder(aDepartmentId, aSalesmanIdSet, aYear, aActive);
		HibernateQuery<BCiPrizeItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, false, true);

		BCiRecordPositionInResultSetOTO recordPositionInResultSetOTO = resolveRecordPositionInResultSet(
				query.select(queryBuilder.getMetadata().prizeId), queryBuilder.getMetadata().prizeId, aPrizeId, aDataFilter.getRecordCount());

		return recordPositionInResultSetOTO;
	}

	private BCcPrizeForGridQueryBuilder createdPrizeForGridQueryBuilder(
			BCcDataId aDepartmentId, Set<BCcDataId> aSalesmanIdSet, Integer aYear, Boolean aActive) {

		BCcPrizeForGridQueryBuilder prizeForGridQueryBuilder = new BCcPrizeForGridQueryBuilder(aDepartmentId, aSalesmanIdSet, aYear, aActive);

		return prizeForGridQueryBuilder;
	}

	@Override
	public BCcPrizeDocumentEO insertPrizeDocument(BCcPrizeDocumentEO aPrizeDocumentEO) {
		BCcPrizeDocumentEO prizeDocumentEO = insertData(aPrizeDocumentEO, true);

		BCcPrizeEO prizeEO = prizeDocumentEO.getPrize();
		prizeEO.getPrizeDocumentCollection().add(prizeDocumentEO);

		return prizeDocumentEO;
	}

	@Override
	public void deletePrizeDocument(BCcPrizeDocumentEO aPrizeDocumentEO) {
		aPrizeDocumentEO.getPrize().getPrizeDocumentCollection().remove(aPrizeDocumentEO);
		deleteData(aPrizeDocumentEO);
	}

	@Override
	public BCcPrizeNotificationEO getPrizeNotification(BCcDataId aPrizeNotificationId, LockMode aLockMode) {
		BCcPrizeNotificationEO prizeNotificationEO = resolveData(BCcPrizeNotificationEO.class, aPrizeNotificationId, aLockMode);
		return prizeNotificationEO;
	}

	@Override
	public Long getPrizeNotificationCount(BCcDataId aPrizeId, BCnPrizeRefusalDeadlineNotificationType aPrizeRefusalDeadlineNotificationType) {
		BCcgPrizeNotificationEOMetadata metadata = BCcgPrizeNotificationEOMetadata.prizeNotification;
		HibernateQuery<BCcPrizeNotificationEO> query = createDetachedQueryFrom(metadata);

		if (aPrizeId != null) {
			query.where(metadata.prize.prizeId.eq(aPrizeId));
		}
		if (aPrizeRefusalDeadlineNotificationType != null) {
			query.where(metadata.prizeRefusalDeadlineNotificationType.eq(aPrizeRefusalDeadlineNotificationType));
		}

		Long count = getCount(query);
		return count;
	}

	@Override
	public BCcPrizeNotificationEO insertPrizeNotification(BCcPrizeNotificationEO aPrizeNotificationEO) {
		BCcPrizeNotificationEO prizeNotificationEO = insertData(aPrizeNotificationEO, true);
		prizeNotificationEO.getPrize().getPrizeNotificationCollection().add(prizeNotificationEO);

		return prizeNotificationEO;
	}

	@Override
	public void deletePrizeNotification(BCcPrizeNotificationEO aPrizeNotificationEO) {
		aPrizeNotificationEO.getPrize().getPrizeNotificationCollection().remove(aPrizeNotificationEO);
		deleteData(aPrizeNotificationEO);
	}
}
