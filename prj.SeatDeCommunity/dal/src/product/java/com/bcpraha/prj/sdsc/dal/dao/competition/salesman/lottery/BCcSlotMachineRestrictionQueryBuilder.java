package com.bcpraha.prj.sdsc.dal.dao.competition.salesman.lottery;

import java.util.HashMap;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.prj.sdsc.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.sdsc.bl.common.to.lottery.slotmachine.config.BCcgdSlotMachineRestrictionItemOTO;
import com.bcpraha.prj.sdsc.bl.common.to.lottery.slotmachine.config.BCiSlotMachineRestrictionItemOTO;
import com.bcpraha.prj.sdsc.dal.dao.common.BCcCommonQueryBuilder;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcgLotteryPeriodEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcgLotteryPrizeCategoryEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcgLotteryRestrictionEOMetadata;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcSlotMachineRestrictionQueryBuilder}
 * </p>
 * <p>
 * Description: Slot machine restriction query builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 27/12/2020 17:12
 */
public class BCcSlotMachineRestrictionQueryBuilder extends BCcCommonQueryBuilder<BCiSlotMachineRestrictionItemOTO> {

	private final BCcDataId lotteryId;

	private BCcgLotteryRestrictionEOMetadata metadata;
	private BCcgLotteryPeriodEOMetadata lotteryPeriodMetadata;
	private BCcgLotteryPrizeCategoryEOMetadata lotteryPrizeCategoryMetadata;

	/**
	 * @param aLotteryId lottery id
	 */
	public BCcSlotMachineRestrictionQueryBuilder(BCcDataId aLotteryId) {
		lotteryId = aLotteryId;
	}

	@Override
	protected void initBuilder(String aQueryBuilderAlias) {
		super.initBuilder(aQueryBuilderAlias);

		String lotteryRestrictionEntityAlias = resolveEntityAlias("smr", aQueryBuilderAlias);
		String lotteryPeriodEntityAlias = resolveEntityAlias("lp", aQueryBuilderAlias);
		String lotteryPrizeCategoryEntityAlias = resolveEntityAlias("lpc", aQueryBuilderAlias);

		metadata = new BCcgLotteryRestrictionEOMetadata(lotteryRestrictionEntityAlias);
		lotteryPeriodMetadata = new BCcgLotteryPeriodEOMetadata(lotteryPeriodEntityAlias);
		lotteryPrizeCategoryMetadata = new BCcgLotteryPrizeCategoryEOMetadata(lotteryPrizeCategoryEntityAlias);
	}

	@Override
	protected HibernateQuery<BCiSlotMachineRestrictionItemOTO> createQuery(BCcDataId aTransactionId) {
		HibernateQuery<BCiSlotMachineRestrictionItemOTO> query = BCsQueryDslFactory.createDetachedQueryFrom(metadata);

		query.leftJoin(metadata.lotteryPeriod, lotteryPeriodMetadata);
		query.leftJoin(metadata.lotteryPrizeCategory, lotteryPrizeCategoryMetadata);

		if (lotteryId != null) {
			query.where(metadata.lottery.lotteryId.eq(lotteryId));
		}

		return query;
	}

	@Override
	protected void addSingleItemPredicate(HibernateQuery<BCiSlotMachineRestrictionItemOTO> aQuery, BCcDataId aItemId) {
		aQuery.where(metadata.lotteryRestrictionId.eq(aItemId));
	}

	@Override
	protected Class<? extends BCiSlotMachineRestrictionItemOTO> getResultTypeClass() {
		return BCcgdSlotMachineRestrictionItemOTO.class;
	}

	@Override
	protected Map<String, Expression<?>> getFieldProjectionMap() {
		Map<String, Expression<?>> projectionMap = new HashMap<>(7);

		projectionMap.put(
				BCcgTOMetadata.LOTTERY_SLOTMACHINE_CONFIG_SLOT_MACHINE_RESTRICTION_ITEM_OTO.SLOT_MACHINE_RESTRICTION_ID,
				metadata.lotteryRestrictionId);
		projectionMap.put(
				BCcgTOMetadata.LOTTERY_SLOTMACHINE_CONFIG_SLOT_MACHINE_RESTRICTION_ITEM_OTO.RESTRICTION_TYPE, metadata.restrictionType);
		projectionMap.put(
				BCcgTOMetadata.LOTTERY_SLOTMACHINE_CONFIG_SLOT_MACHINE_RESTRICTION_ITEM_OTO.RESTRICTION_MODE, metadata.restrictionMode);
		projectionMap.put(
				BCcgTOMetadata.LOTTERY_SLOTMACHINE_CONFIG_SLOT_MACHINE_RESTRICTION_ITEM_OTO.FIRST_NAME, metadata.salesman.user.firstName);
		projectionMap.put(
				BCcgTOMetadata.LOTTERY_SLOTMACHINE_CONFIG_SLOT_MACHINE_RESTRICTION_ITEM_OTO.LAST_NAME, metadata.salesman.user.lastName);
		projectionMap.put(
				BCcgTOMetadata.LOTTERY_SLOTMACHINE_CONFIG_SLOT_MACHINE_RESTRICTION_ITEM_OTO.SLOT_MACHINE_PERIOD_TITLE,
				lotteryPeriodMetadata.lotteryPeriodName);
		projectionMap.put(
				BCcgTOMetadata.LOTTERY_SLOTMACHINE_CONFIG_SLOT_MACHINE_RESTRICTION_ITEM_OTO.PRIZE_CATEGORY_NAME,
				lotteryPrizeCategoryMetadata.prizeCategoryName);

		return projectionMap;
	}

	@Override
	protected ComparableExpression<?> getIdentProjection() {
		return metadata.lotteryRestrictionId;
	}

	@Override
	protected void addDefaultOrder(HibernateQuery<BCiSlotMachineRestrictionItemOTO> aQuery) {
		aQuery.orderBy(metadata.lotteryRestrictionId.asc());
	}
}
