package com.bcpraha.prj.sdsc.dal.dao.competition.salesman.lottery;

import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Optional;

import org.hibernate.LockMode;
import org.springframework.stereotype.Repository;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryPredicateUtils;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnSlotMachinePeriodState;
import com.bcpraha.prj.sdsc.bl.common.to.lottery.slotmachine.config.BCiSlotMachinePeriodItemOTO;
import com.bcpraha.prj.sdsc.bl.common.to.lottery.slotmachine.config.BCiSlotMachinePrizeCategoryItemOTO;
import com.bcpraha.prj.sdsc.bl.common.to.lottery.slotmachine.config.BCiSlotMachinePrizeParameterItemOTO;
import com.bcpraha.prj.sdsc.bl.common.to.lottery.slotmachine.config.BCiSlotMachineRestrictionItemOTO;
import com.bcpraha.prj.sdsc.dal.dao.common.BCcCommonDAO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.slotmachine.BCcSlotMachineBoxEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.slotmachine.BCcSlotMachineButtonEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.slotmachine.BCcSlotMachineImageEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.slotmachine.BCcSlotMachineInfoEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.slotmachine.BCcSlotMachineOverviewEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.slotmachine.BCcSlotMachinePanelEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.slotmachine.BCcSlotMachinePeriodEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.slotmachine.BCcSlotMachinePreviewDrawEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.slotmachine.BCcSlotMachinePreviewEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.slotmachine.BCcSlotMachinePrizeOverviewEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.slotmachine.BCcSlotMachinePuzzleEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.slotmachine.BCcgSlotMachineImageEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.slotmachine.BCcgSlotMachinePeriodEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.slotmachine.BCcgSlotMachinePreviewDrawEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.slotmachine.BCcgSlotMachinePreviewEOMetadata;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcSlotMachineDAO}
 * </p>
 * <p>
 * Description: Slot machine DAO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 07/12/2020 15:44
 */
@Repository
public class BCcSlotMachineDAO extends BCcCommonDAO implements BCiSlotMachineDAO {

	@Override
	public BCcSlotMachinePeriodEO getSlotMachinePeriod(BCcDataId aSlotMachinePeriodId, LockMode aLockMode) {
		BCcSlotMachinePeriodEO slotMachinePeriodEO = resolveData(BCcSlotMachinePeriodEO.class, aSlotMachinePeriodId, aLockMode);
		return slotMachinePeriodEO;
	}

	@Override
	public BCcSlotMachinePeriodEO findSlotMachinePeriod(BCcDataId aLotteryPeriodId) {
		BCcgSlotMachinePeriodEOMetadata metadata = BCcgSlotMachinePeriodEOMetadata.slotMachinePeriod;
		HibernateQuery<BCcSlotMachinePeriodEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.lotteryPeriod.lotteryPeriodId.eq(aLotteryPeriodId));

		BCcSlotMachinePeriodEO slotMachinePeriodEO = findUniqueByQuery(query, false);
		return slotMachinePeriodEO;
	}

	@Override
	public BCcSlotMachinePeriodEO insertSlotMachinePeriod(BCcSlotMachinePeriodEO aSlotMachinePeriodEO) {
		BCcSlotMachinePeriodEO slotMachinePeriodEO = insertData(aSlotMachinePeriodEO, true);
		return slotMachinePeriodEO;
	}

	@Override
	public void deleteSlotMachinePeriod(BCcSlotMachinePeriodEO aSlotMachinePeriodEO) {
		Collection<BCcSlotMachineImageEO> slotMachineImageCollection = Optional.of(aSlotMachinePeriodEO)
				.map(BCcSlotMachinePeriodEO::getSlotMachinePanel)
				.map(BCcSlotMachinePanelEO::getSlotMachineBox)
				.map(BCcSlotMachineBoxEO::getSlotMachineImageCollection)
				.orElse(Collections.emptyList());

		Collection<BCcSlotMachinePreviewEO> slotMachinePreviewCollection = aSlotMachinePeriodEO.getSlotMachinePreviewCollection();
		for (BCcSlotMachinePreviewEO slotMachinePreviewEO : slotMachinePreviewCollection) {
			deleteSlotMachinePreview(slotMachinePreviewEO);
		}
		if (!slotMachinePreviewCollection.isEmpty()) {
			flush();
		}

		for (BCcSlotMachineImageEO slotMachineImageEO : slotMachineImageCollection) {
			slotMachineImageEO.setLotteryPrizeCategory(null);
		}

		deleteData(aSlotMachinePeriodEO);
	}

	@Override
	public List<BCcSlotMachinePeriodEO> getSlotMachinePeriodList(
			BCcDataId aLotteryId,
			Date aValidSinceStartDate,
			Date aValidSinceEndDate,
			Date aValidUntilStartDate,
			Date aValidUntilEndDate,
			BCnSlotMachinePeriodState... aSlotMachinePeriodStates) {

		BCcgSlotMachinePeriodEOMetadata metadata = BCcgSlotMachinePeriodEOMetadata.slotMachinePeriod;
		HibernateQuery<BCcSlotMachinePeriodEO> query = createDetachedQueryFrom(metadata);

		if (aLotteryId != null) {
			query.where(metadata.lotteryPeriod.lottery.lotteryId.eq(aLotteryId));
		}

		if (aValidSinceStartDate != null || aValidSinceEndDate != null) {
			query.where(metadata.lotteryPeriod.validSince.between(aValidSinceStartDate, aValidSinceEndDate));
		}
		if (aValidUntilStartDate != null || aValidUntilEndDate != null) {
			query.where(metadata.lotteryPeriod.validUntil.between(aValidUntilStartDate, aValidUntilEndDate));
		}
		if (aSlotMachinePeriodStates != null) {
			query.where(BCsQueryPredicateUtils.createInPredicate(
					metadata.slotMachinePeriodState, aSlotMachinePeriodStates, true));
		}

		List<BCcSlotMachinePeriodEO> list = findAll(query);
		return list;
	}

	@Override
	public List<BCiSlotMachinePeriodItemOTO> getSlotMachinePeriodItemList(BCcDataId aLotteryId, BCiDataFilterITO<?> aDataFilter) {
		BCcSlotMachinePeriodQueryBuilder queryBuilder = createSlotMachinePeriodQueryBuilder(aLotteryId);
		HibernateQuery<BCiSlotMachinePeriodItemOTO> query = queryBuilder.buildQuery(
				null, aDataFilter, true, true);

		List<BCiSlotMachinePeriodItemOTO> list = findAll(query, aDataFilter);
		return list;
	}

	@Override
	public Long getSlotMachinePeriodCount(BCcDataId aLotteryId, BCiDataFilterITO<?> aDataFilter) {
		BCcSlotMachinePeriodQueryBuilder queryBuilder = createSlotMachinePeriodQueryBuilder(aLotteryId);
		HibernateQuery<BCiSlotMachinePeriodItemOTO> query = queryBuilder.buildQuery(
				null, aDataFilter, false, false);

		Long count = getCount(query);
		return count;
	}

	private BCcSlotMachinePeriodQueryBuilder createSlotMachinePeriodQueryBuilder(BCcDataId aLotteryId) {
		return new BCcSlotMachinePeriodQueryBuilder(aLotteryId);
	}

	@Override
	public BCcSlotMachineInfoEO insertSlotMachineInfo(BCcSlotMachineInfoEO aSlotMachineInfoEO) {
		BCcSlotMachineInfoEO slotMachineInfoEO = insertData(aSlotMachineInfoEO, true);
		return slotMachineInfoEO;
	}

	@Override
	public BCcSlotMachineButtonEO insertSlotMachineButton(BCcSlotMachineButtonEO aSlotMachineButtonEO) {
		BCcSlotMachineButtonEO slotMachineButtonEO = insertData(aSlotMachineButtonEO, true);
		return slotMachineButtonEO;
	}

	@Override
	public void deleteSlotMachineButton(BCcSlotMachineButtonEO aSlotMachineButtonEO) {
		deleteData(aSlotMachineButtonEO);
	}

	@Override
	public BCcSlotMachinePanelEO insertSlotMachinePanel(BCcSlotMachinePanelEO aSlotMachinePanelEO) {
		BCcSlotMachinePanelEO slotMachinePanelEO = insertData(aSlotMachinePanelEO, true);
		return slotMachinePanelEO;
	}

	@Override
	public BCcSlotMachineBoxEO insertSlotMachineBox(BCcSlotMachineBoxEO aSlotMachineBoxEO) {
		BCcSlotMachineBoxEO slotMachineBoxEO = insertData(aSlotMachineBoxEO, true);
		return slotMachineBoxEO;
	}

	@Override
	public BCcSlotMachineImageEO getSlotMachineImage(BCcDataId aSlotMachineImageId, LockMode aLockMode) {
		BCcSlotMachineImageEO slotMachineImageEO = resolveData(BCcSlotMachineImageEO.class, aSlotMachineImageId, aLockMode);
		return slotMachineImageEO;
	}

	@Override
	public BCcSlotMachineImageEO findSlotMachineImage(BCcDataId aLotteryPrizeCategoryId) {
		BCcgSlotMachineImageEOMetadata metadata = BCcgSlotMachineImageEOMetadata.slotMachineImage;
		HibernateQuery<BCcSlotMachineImageEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.lotteryPrizeCategory.lotteryPrizeCategoryId.eq(aLotteryPrizeCategoryId));

		BCcSlotMachineImageEO slotMachineImageEO = findUniqueByQuery(query, false);
		return slotMachineImageEO;
	}

	@Override
	public BCcSlotMachineImageEO insertSlotMachineImage(BCcSlotMachineImageEO aSlotMachineImageEO) {
		BCcSlotMachineImageEO slotMachineImageEO = insertData(aSlotMachineImageEO, true);
		slotMachineImageEO.getSlotMachineBox().getSlotMachineImageCollection().add(slotMachineImageEO);
		return slotMachineImageEO;
	}

	@Override
	public void deleteSlotMachineImage(BCcSlotMachineImageEO aSlotMachineImageEO) {
		for (BCcSlotMachinePreviewEO slotMachinePreviewEO : getSlotMachinePreviewList(aSlotMachineImageEO.getSlotMachineImageId())) {
			slotMachinePreviewEO.setNextSlotMachineImage(null);
		}

		aSlotMachineImageEO.getSlotMachineBox().getSlotMachineImageCollection().remove(aSlotMachineImageEO);
		deleteData(aSlotMachineImageEO);
	}

	@Override
	public BCcSlotMachineOverviewEO insertSlotMachineOverview(BCcSlotMachineOverviewEO aSlotMachineOverviewEO) {
		BCcSlotMachineOverviewEO slotMachineOverviewEO = insertData(aSlotMachineOverviewEO, true);
		return slotMachineOverviewEO;
	}

	@Override
	public BCcSlotMachinePuzzleEO insertSlotMachinePuzzle(BCcSlotMachinePuzzleEO aSlotMachinePuzzleEO) {
		BCcSlotMachinePuzzleEO slotMachinePuzzleEO = insertData(aSlotMachinePuzzleEO, true);
		slotMachinePuzzleEO.getSlotMachineOverview().getSlotMachinePuzzleCollection().add(slotMachinePuzzleEO);
		return slotMachinePuzzleEO;
	}

	@Override
	public void deleteSlotMachinePuzzle(BCcSlotMachinePuzzleEO aSlotMachinePuzzleEO) {
		aSlotMachinePuzzleEO.getSlotMachineOverview().getSlotMachinePuzzleCollection().remove(aSlotMachinePuzzleEO);
		deleteData(aSlotMachinePuzzleEO);
	}

	@Override
	public BCcSlotMachinePrizeOverviewEO insertSlotMachinePrizeOverview(BCcSlotMachinePrizeOverviewEO aSlotMachinePrizeOverviewEO) {
		BCcSlotMachinePrizeOverviewEO slotMachinePrizeOverviewEO = insertData(aSlotMachinePrizeOverviewEO, true);
		return slotMachinePrizeOverviewEO;
	}

	@Override
	public void deleteSlotMachinePrizeOverview(BCcSlotMachinePrizeOverviewEO aSlotMachinePrizeOverviewEO) {
		deleteData(aSlotMachinePrizeOverviewEO);
	}

	@Override
	public List<BCiSlotMachinePrizeCategoryItemOTO> getSlotMachinePrizeCategoryItemList(
			BCcDataId aSlotMachinePeriodId,
			BCiDataFilterITO<?> aDataFilter) {
		BCcSlotMachinePrizeCategoryQueryBuilder queryBuilder = createSlotMachinePrizeCategoryQueryBuilder(aSlotMachinePeriodId);
		HibernateQuery<BCiSlotMachinePrizeCategoryItemOTO> query = queryBuilder.buildQuery(null, aDataFilter,
				true, true);

		List<BCiSlotMachinePrizeCategoryItemOTO> list = findAll(query, aDataFilter);
		return list;
	}

	@Override
	public Long getSlotMachinePrizeCategoryCount(BCcDataId aSlotMachinePeriodId, BCiDataFilterITO<?> aDataFilter) {
		BCcSlotMachinePrizeCategoryQueryBuilder queryBuilder = createSlotMachinePrizeCategoryQueryBuilder(aSlotMachinePeriodId);
		HibernateQuery<BCiSlotMachinePrizeCategoryItemOTO> query = queryBuilder.buildQuery(
				null, aDataFilter, false, false);

		Long count = getCount(query);
		return count;
	}

	private BCcSlotMachinePrizeCategoryQueryBuilder createSlotMachinePrizeCategoryQueryBuilder(BCcDataId aSlotMachinePeriodId) {
		return new BCcSlotMachinePrizeCategoryQueryBuilder(aSlotMachinePeriodId);
	}

	@Override
	public List<BCiSlotMachinePrizeParameterItemOTO> getSlotMachinePrizeParameterItemList(
			BCcDataId aLotteryPrizeId, BCiDataFilterITO<?> aDataFilter) {

		BCcSlotMachinePrizeParameterQueryBuilder queryBuilder = createSlotMachinePrizeParameterQueryBuilder(aLotteryPrizeId);
		HibernateQuery<BCiSlotMachinePrizeParameterItemOTO> query = queryBuilder.buildQuery(
				null, aDataFilter, true, true);

		List<BCiSlotMachinePrizeParameterItemOTO> list = findAll(query, aDataFilter);
		return list;
	}

	@Override
	public Long getSlotMachinePrizeParameterCount(BCcDataId aLotteryPrizeId, BCiDataFilterITO<?> aDataFilter) {
		BCcSlotMachinePrizeParameterQueryBuilder queryBuilder = createSlotMachinePrizeParameterQueryBuilder(aLotteryPrizeId);
		HibernateQuery<BCiSlotMachinePrizeParameterItemOTO> query = queryBuilder.buildQuery(
				null, aDataFilter, false, false);

		Long count = getCount(query);
		return count;
	}

	private BCcSlotMachinePrizeParameterQueryBuilder createSlotMachinePrizeParameterQueryBuilder(BCcDataId aLotteryPrizeId) {
		return new BCcSlotMachinePrizeParameterQueryBuilder(aLotteryPrizeId);
	}

	@Override
	public BCcSlotMachinePreviewEO findSlotMachinePreview(BCcDataId aSlotMachinePeriodId, BCcDataId aUserId) {
		BCcgSlotMachinePreviewEOMetadata metadata = BCcgSlotMachinePreviewEOMetadata.slotMachinePreview;
		HibernateQuery<BCcSlotMachinePreviewEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.slotMachinePeriod.lotteryPeriodId.eq(aSlotMachinePeriodId));
		query.where(metadata.user.userId.eq(aUserId));

		BCcSlotMachinePreviewEO slotMachinePreviewEO = findUniqueByQuery(query, false);
		return slotMachinePreviewEO;
	}

	@Override
	public BCcSlotMachinePreviewEO getSlotMachinePreview(BCcDataId aSlotMachinePreviewId, LockMode aLockMode) {
		BCcSlotMachinePreviewEO slotMachinePreviewEO = resolveData(BCcSlotMachinePreviewEO.class, aSlotMachinePreviewId, aLockMode);
		return slotMachinePreviewEO;
	}

	@Override
	public BCcSlotMachinePreviewEO insertSlotMachinePreview(BCcSlotMachinePreviewEO aSlotMachinePreviewEO) {
		BCcSlotMachinePreviewEO slotMachinePreviewEO = insertData(aSlotMachinePreviewEO, true);
		slotMachinePreviewEO.getSlotMachinePeriod().getSlotMachinePreviewCollection().add(slotMachinePreviewEO);

		return slotMachinePreviewEO;
	}

	@Override
	public void deleteSlotMachinePreview(BCcSlotMachinePreviewEO aSlotMachinePreviewEO) {
		aSlotMachinePreviewEO.getSlotMachinePeriod().getSlotMachinePreviewCollection().remove(aSlotMachinePreviewEO);
		deleteData(aSlotMachinePreviewEO);
	}

	@Override
	public List<BCcSlotMachinePreviewEO> getSlotMachinePreviewList(BCcDataId aSlotMachineImageId) {
		BCcgSlotMachinePreviewEOMetadata metadata = BCcgSlotMachinePreviewEOMetadata.slotMachinePreview;
		HibernateQuery<BCcSlotMachinePreviewEO> query = createDetachedQueryFrom(metadata);

		if (aSlotMachineImageId != null) {
			query.where(metadata.nextSlotMachineImage.slotMachineImageId.eq(aSlotMachineImageId));
		}

		List<BCcSlotMachinePreviewEO> list = findAll(query);
		return list;
	}

	@Override
	public BCcSlotMachinePreviewDrawEO getSlotMachinePreviewDraw(BCcDataId aSlotMachinePreviewDrawId, LockMode aLockMode) {
		BCcSlotMachinePreviewDrawEO slotMachinePreviewDrawEO = resolveData(
				BCcSlotMachinePreviewDrawEO.class, aSlotMachinePreviewDrawId, aLockMode);
		return slotMachinePreviewDrawEO;
	}

	@Override
	public BCcSlotMachinePreviewDrawEO insertSlotMachinePreviewDraw(BCcSlotMachinePreviewDrawEO aSlotMachinePreviewDrawEO) {
		BCcSlotMachinePreviewDrawEO slotMachinePreviewDrawEO = insertData(aSlotMachinePreviewDrawEO, true);
		slotMachinePreviewDrawEO.getSlotMachinePreview().getSlotMachinePreviewDrawCollection().add(slotMachinePreviewDrawEO);

		return slotMachinePreviewDrawEO;
	}

	@Override
	public void deleteSlotMachinePreviewDraw(BCcSlotMachinePreviewDrawEO aSlotMachinePreviewDrawEO) {
		aSlotMachinePreviewDrawEO.getSlotMachinePreview().getSlotMachinePreviewDrawCollection().remove(aSlotMachinePreviewDrawEO);
		deleteData(aSlotMachinePreviewDrawEO);
	}

	@Override
	public List<BCcSlotMachinePreviewDrawEO> getSlotMachinePreviewDrawList(BCcDataId aLotteryPrizeCategoryId) {
		BCcgSlotMachinePreviewDrawEOMetadata metadata = BCcgSlotMachinePreviewDrawEOMetadata.slotMachinePreviewDraw;
		HibernateQuery<BCcSlotMachinePreviewDrawEO> query = createDetachedQueryFrom(metadata);

		if (aLotteryPrizeCategoryId != null) {
			query.where(metadata.lotteryPrizeCategory.lotteryPrizeCategoryId.eq(aLotteryPrizeCategoryId));
		}

		List<BCcSlotMachinePreviewDrawEO> list = findAll(query);
		return list;
	}

	@Override
	public List<BCiSlotMachineRestrictionItemOTO> getSlotMachineRestrictionItemList(BCcDataId aLotteryId, BCiDataFilterITO<?> aDataFilter) {
		BCcSlotMachineRestrictionQueryBuilder queryBuilder = createSlotMachineRestrictionQueryBuilder(aLotteryId);
		HibernateQuery<BCiSlotMachineRestrictionItemOTO> query = queryBuilder.buildQuery(
				null, aDataFilter, true, true);

		List<BCiSlotMachineRestrictionItemOTO> list = findAll(query, aDataFilter);
		return list;
	}

	@Override
	public Long getSlotMachineRestrictionCount(BCcDataId aLotteryId, BCiDataFilterITO<?> aDataFilter) {
		BCcSlotMachineRestrictionQueryBuilder queryBuilder = createSlotMachineRestrictionQueryBuilder(aLotteryId);
		HibernateQuery<BCiSlotMachineRestrictionItemOTO> query = queryBuilder.buildQuery(
				null, aDataFilter, false, false);

		Long count = getCount(query);
		return count;
	}

	private BCcSlotMachineRestrictionQueryBuilder createSlotMachineRestrictionQueryBuilder(BCcDataId aLotteryId) {
		return new BCcSlotMachineRestrictionQueryBuilder(aLotteryId);
	}
}
