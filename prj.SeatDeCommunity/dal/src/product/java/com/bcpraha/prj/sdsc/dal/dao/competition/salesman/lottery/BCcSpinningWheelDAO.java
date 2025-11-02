package com.bcpraha.prj.sdsc.dal.dao.competition.salesman.lottery;

import java.util.Collection;
import java.util.Date;
import java.util.List;

import org.hibernate.LockMode;
import org.springframework.stereotype.Repository;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryPredicateUtils;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnSpinningWheelPeriodState;
import com.bcpraha.prj.sdsc.bl.common.to.lottery.spinningwheel.config.BCiSpinningWheelPeriodItemOTO;
import com.bcpraha.prj.sdsc.bl.common.to.lottery.spinningwheel.config.BCiSpinningWheelPrizeCategoryItemOTO;
import com.bcpraha.prj.sdsc.dal.dao.common.BCcCommonDAO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.spinningwheel.BCcSpinningWheelPeriodEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.spinningwheel.BCcgSpinningWheelPeriodEOMetadata;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcSpinningWheelDAO}
 * </p>
 * <p>
 * Description: Spinning wheel DAO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 19.07.2024 11:54
 */
@Repository
public class BCcSpinningWheelDAO extends BCcCommonDAO implements BCiSpinningWheelDAO {

	@Override
	public BCcSpinningWheelPeriodEO getSpinningWheelPeriod(BCcDataId aSpinningWheelPeriodId, LockMode aLockMode) {
		BCcSpinningWheelPeriodEO spinningWheelPeriodEO = resolveData(BCcSpinningWheelPeriodEO.class, aSpinningWheelPeriodId, aLockMode);
		return spinningWheelPeriodEO;
	}

	@Override
	public BCcSpinningWheelPeriodEO insertSpinningWheelPeriod(BCcSpinningWheelPeriodEO aSpinningWheelPeriodEO) {
		BCcSpinningWheelPeriodEO spinningWheelPeriodEO = insertData(aSpinningWheelPeriodEO, true);
		return spinningWheelPeriodEO;
	}

	@Override
	public void deleteSpinningWheelPeriod(BCcSpinningWheelPeriodEO aSpinningWheelPeriodEO) {
		deleteData(aSpinningWheelPeriodEO);
	}

	@Override
	public List<BCcSpinningWheelPeriodEO> getSpinningWheelPeriodList(
			BCcDataId aLotteryId,
			Date aValidSinceStartDate,
			Date aValidSinceEndDate,
			Date aValidUntilStartDate,
			Date aValidUntilEndDate,
			Collection<BCnSpinningWheelPeriodState> aSpinningWheelPeriodStateCollection) {

		BCcgSpinningWheelPeriodEOMetadata metadata = BCcgSpinningWheelPeriodEOMetadata.spinningWheelPeriod;
		HibernateQuery<BCcSpinningWheelPeriodEO> query = createDetachedQueryFrom(metadata);

		if (aLotteryId != null) {
			query.where(metadata.lotteryPeriod.lottery.lotteryId.eq(aLotteryId));
		}
		if (aValidSinceStartDate != null || aValidSinceEndDate != null) {
			query.where(metadata.lotteryPeriod.validSince.between(aValidSinceStartDate, aValidSinceEndDate));
		}
		if (aValidUntilStartDate != null || aValidUntilEndDate != null) {
			query.where(metadata.lotteryPeriod.validUntil.between(aValidUntilStartDate, aValidUntilEndDate));
		}
		if (aSpinningWheelPeriodStateCollection != null) {
			query.where(BCsQueryPredicateUtils.createInPredicate(
					metadata.spinningWheelPeriodState, aSpinningWheelPeriodStateCollection, false));
		}

		List<BCcSpinningWheelPeriodEO> list = findAll(query);
		return list;
	}

	@Override
	public List<BCiSpinningWheelPeriodItemOTO> getSpinningWheelPeriodItemList(BCcDataId aLotteryId, BCiDataFilterITO<?> aDataFilter) {
		BCcSpinningWheelPeriodQueryBuilder queryBuilder = createSpinningWheelPeriodQueryBuilder(aLotteryId);
		HibernateQuery<BCiSpinningWheelPeriodItemOTO> query = queryBuilder.buildQuery(
				null, aDataFilter, true, true);

		List<BCiSpinningWheelPeriodItemOTO> list = findAll(query, aDataFilter);
		return list;
	}

	@Override
	public Long getSpinningWheelPeriodCount(BCcDataId aLotteryId, BCiDataFilterITO<?> aDataFilter) {
		BCcSpinningWheelPeriodQueryBuilder queryBuilder = createSpinningWheelPeriodQueryBuilder(aLotteryId);
		HibernateQuery<BCiSpinningWheelPeriodItemOTO> query = queryBuilder.buildQuery(
				null, aDataFilter, false, false);

		Long count = getCount(query);
		return count;
	}

	private BCcSpinningWheelPeriodQueryBuilder createSpinningWheelPeriodQueryBuilder(BCcDataId aLotteryId) {
		return new BCcSpinningWheelPeriodQueryBuilder(aLotteryId);
	}

	@Override
	public List<BCiSpinningWheelPrizeCategoryItemOTO> getSpinningWheelPrizeCategoryItemList(
			BCcDataId aSpinningWheelPeriodId,
			BCiDataFilterITO<?> aDataFilter) {
		BCcSpinningWheelPrizeCategoryQueryBuilder queryBuilder = createSpinningWheelPrizeCategoryQueryBuilder(aSpinningWheelPeriodId);
		HibernateQuery<BCiSpinningWheelPrizeCategoryItemOTO> query = queryBuilder.buildQuery(null, aDataFilter,
				true, true);

		List<BCiSpinningWheelPrizeCategoryItemOTO> list = findAll(query, aDataFilter);
		return list;
	}

	@Override
	public Long getSpinningWheelPrizeCategoryCount(BCcDataId aSpinningWheelPeriodId, BCiDataFilterITO<?> aDataFilter) {
		BCcSpinningWheelPrizeCategoryQueryBuilder queryBuilder = createSpinningWheelPrizeCategoryQueryBuilder(aSpinningWheelPeriodId);
		HibernateQuery<BCiSpinningWheelPrizeCategoryItemOTO> query = queryBuilder.buildQuery(null, aDataFilter,
				false, false);

		Long count = getCount(query);
		return count;
	}

	private BCcSpinningWheelPrizeCategoryQueryBuilder createSpinningWheelPrizeCategoryQueryBuilder(BCcDataId aSpinningWheelPeriodId) {
		return new BCcSpinningWheelPrizeCategoryQueryBuilder(aSpinningWheelPeriodId);
	}

}
