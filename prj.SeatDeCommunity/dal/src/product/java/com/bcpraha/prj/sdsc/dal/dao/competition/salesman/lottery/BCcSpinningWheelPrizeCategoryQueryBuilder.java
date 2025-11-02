package com.bcpraha.prj.sdsc.dal.dao.competition.salesman.lottery;

import java.util.HashMap;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.prj.sdsc.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.sdsc.bl.common.to.lottery.spinningwheel.config.BCcgdSpinningWheelPrizeCategoryItemOTO;
import com.bcpraha.prj.sdsc.bl.common.to.lottery.spinningwheel.config.BCiSpinningWheelPrizeCategoryItemOTO;
import com.bcpraha.prj.sdsc.dal.dao.common.BCcCommonQueryBuilder;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcgLotteryPrizeCategoryEOMetadata;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcSpinningWheelPrizeCategoryQueryBuilder}
 * </p>
 * <p>
 * Description: Spinning wheel prize category query builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author dagmar.kalabova
 * @date 26.07.2024 15:57
 */
public class BCcSpinningWheelPrizeCategoryQueryBuilder extends BCcCommonQueryBuilder<BCiSpinningWheelPrizeCategoryItemOTO> {

	private final BCcDataId spinningWheelPeriodId;

	private BCcgLotteryPrizeCategoryEOMetadata metadata;

	/**
	 * @param aSpinningWheelPeriodId identifier of the spinning wheel period
	 */
	public BCcSpinningWheelPrizeCategoryQueryBuilder(BCcDataId aSpinningWheelPeriodId) {
		spinningWheelPeriodId = aSpinningWheelPeriodId;
	}

	@Override
	protected void initBuilder(String aQueryBuilderAlias) {
		super.initBuilder(aQueryBuilderAlias);

		String prizeCategoryEntityAlias = resolveEntityAlias("swpc", aQueryBuilderAlias);

		metadata = new BCcgLotteryPrizeCategoryEOMetadata(prizeCategoryEntityAlias);
	}

	@Override
	protected HibernateQuery<BCiSpinningWheelPrizeCategoryItemOTO> createQuery(BCcDataId aTransactionId) {
		HibernateQuery<BCiSpinningWheelPrizeCategoryItemOTO> query = BCsQueryDslFactory.createDetachedQueryFrom(metadata);

		if (spinningWheelPeriodId != null) {
			query.where(metadata.lotteryPeriod.lotteryPeriodId.eq(spinningWheelPeriodId));
		}

		return query;
	}

	@Override
	protected void addSingleItemPredicate(HibernateQuery<BCiSpinningWheelPrizeCategoryItemOTO> aQuery, BCcDataId aItemId) {
		aQuery.where(metadata.lotteryPrizeCategoryId.eq(aItemId));
	}

	@Override
	protected Class<? extends BCiSpinningWheelPrizeCategoryItemOTO> getResultTypeClass() {
		return BCcgdSpinningWheelPrizeCategoryItemOTO.class;
	}

	@Override
	protected Map<String, Expression<?>> getFieldProjectionMap() {
		Map<String, Expression<?>> projectionMap = new HashMap<>(5);
		projectionMap.put(
				BCcgTOMetadata.LOTTERY_SPINNINGWHEEL_CONFIG_SPINNING_WHEEL_PRIZE_CATEGORY_ITEM_OTO.SPINNING_WHEEL_PRIZE_CATEGORY_ID,
				metadata.lotteryPrizeCategoryId);
		projectionMap.put(
				BCcgTOMetadata.LOTTERY_SPINNINGWHEEL_CONFIG_SPINNING_WHEEL_PRIZE_CATEGORY_ITEM_OTO.PRIZE_CATEGORY_NAME,
				metadata.prizeCategoryName);
		projectionMap.put(
				BCcgTOMetadata.LOTTERY_SPINNINGWHEEL_CONFIG_SPINNING_WHEEL_PRIZE_CATEGORY_ITEM_OTO.PRIZE_CATEGORY_DESCRIPTION,
				metadata.prizeCategoryDescription);
		projectionMap.put(
				BCcgTOMetadata.LOTTERY_SPINNINGWHEEL_CONFIG_SPINNING_WHEEL_PRIZE_CATEGORY_ITEM_OTO.EXTRA_DRAW,
				metadata.isExtraDrawPrize);
		projectionMap.put(
				BCcgTOMetadata.LOTTERY_SPINNINGWHEEL_CONFIG_SPINNING_WHEEL_PRIZE_CATEGORY_ITEM_OTO.PRIZE_TOTAL_COUNT,
				metadata.prizeTotalCount);

		return projectionMap;
	}

	@Override
	protected ComparableExpression<?> getIdentProjection() {
		return metadata.lotteryPrizeCategoryId;
	}

	@Override
	protected void addDefaultOrder(HibernateQuery<BCiSpinningWheelPrizeCategoryItemOTO> aQuery) {
		aQuery.orderBy(metadata.lotteryPrizeCategoryId.asc());
	}
}
