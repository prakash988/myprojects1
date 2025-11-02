package com.bcpraha.prj.sdsc.dal.dao.competition.salesman.lottery;

import java.util.HashMap;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.prj.sdsc.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.sdsc.bl.common.to.lottery.slotmachine.config.BCcgdSlotMachinePrizeCategoryItemOTO;
import com.bcpraha.prj.sdsc.bl.common.to.lottery.slotmachine.config.BCiSlotMachinePrizeCategoryItemOTO;
import com.bcpraha.prj.sdsc.dal.dao.common.BCcCommonQueryBuilder;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcgLotteryPrizeCategoryEOMetadata;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcSlotMachinePrizeCategoryQueryBuilder}
 * </p>
 * <p>
 * Description: Slot machine prize category query builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 25/12/2020 23:12
 */
public class BCcSlotMachinePrizeCategoryQueryBuilder extends BCcCommonQueryBuilder<BCiSlotMachinePrizeCategoryItemOTO> {

	private final BCcDataId slotMachinePeriodId;

	private BCcgLotteryPrizeCategoryEOMetadata metadata;

	/**
	 * @param aSlotMachinePeriodId identifier of the slot machine period
	 */
	public BCcSlotMachinePrizeCategoryQueryBuilder(BCcDataId aSlotMachinePeriodId) {
		slotMachinePeriodId = aSlotMachinePeriodId;
	}

	@Override
	protected void initBuilder(String aQueryBuilderAlias) {
		super.initBuilder(aQueryBuilderAlias);

		String prizeCategoryEntityAlias = resolveEntityAlias("smpc", aQueryBuilderAlias);

		metadata = new BCcgLotteryPrizeCategoryEOMetadata(prizeCategoryEntityAlias);
	}

	@Override
	protected HibernateQuery<BCiSlotMachinePrizeCategoryItemOTO> createQuery(BCcDataId aTransactionId) {
		HibernateQuery<BCiSlotMachinePrizeCategoryItemOTO> query = BCsQueryDslFactory.createDetachedQueryFrom(metadata);

		if (slotMachinePeriodId != null) {
			query.where(metadata.lotteryPeriod.lotteryPeriodId.eq(slotMachinePeriodId));
		}

		return query;
	}

	@Override
	protected void addSingleItemPredicate(HibernateQuery<BCiSlotMachinePrizeCategoryItemOTO> aQuery, BCcDataId aItemId) {
		aQuery.where(metadata.lotteryPrizeCategoryId.eq(aItemId));
	}

	@Override
	protected Class<? extends BCiSlotMachinePrizeCategoryItemOTO> getResultTypeClass() {
		return BCcgdSlotMachinePrizeCategoryItemOTO.class;
	}

	@Override
	protected Map<String, Expression<?>> getFieldProjectionMap() {
		Map<String, Expression<?>> projectionMap = new HashMap<>(5);

		projectionMap.put(
				BCcgTOMetadata.LOTTERY_SLOTMACHINE_CONFIG_SLOT_MACHINE_PRIZE_CATEGORY_ITEM_OTO.PRIZE_CATEGORY_NAME, metadata.prizeCategoryName);
		projectionMap.put(
				BCcgTOMetadata.LOTTERY_SLOTMACHINE_CONFIG_SLOT_MACHINE_PRIZE_CATEGORY_ITEM_OTO.SLOT_MACHINE_PRIZE_CATEGORY_ID,
				metadata.lotteryPrizeCategoryId);
		projectionMap.put(
				BCcgTOMetadata.LOTTERY_SLOTMACHINE_CONFIG_SLOT_MACHINE_PRIZE_CATEGORY_ITEM_OTO.PRIZE_CATEGORY_DESCRIPTION,
				metadata.prizeCategoryDescription);
		projectionMap.put(
				BCcgTOMetadata.LOTTERY_SLOTMACHINE_CONFIG_SLOT_MACHINE_PRIZE_CATEGORY_ITEM_OTO.PRIZE_TOTAL_COUNT, metadata.prizeTotalCount);
		projectionMap.put(BCcgTOMetadata.LOTTERY_SLOTMACHINE_CONFIG_SLOT_MACHINE_PRIZE_CATEGORY_ITEM_OTO.EXTRA_DRAW, metadata.isExtraDrawPrize);

		return projectionMap;
	}

	@Override
	protected ComparableExpression<?> getIdentProjection() {
		return metadata.lotteryPrizeCategoryId;
	}

	@Override
	protected void addDefaultOrder(HibernateQuery<BCiSlotMachinePrizeCategoryItemOTO> aQuery) {
		aQuery.orderBy(metadata.lotteryPrizeCategoryId.asc());
	}
}
