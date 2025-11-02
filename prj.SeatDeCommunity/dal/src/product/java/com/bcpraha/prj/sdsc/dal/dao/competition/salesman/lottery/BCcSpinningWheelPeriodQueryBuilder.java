package com.bcpraha.prj.sdsc.dal.dao.competition.salesman.lottery;

import java.util.HashMap;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.prj.sdsc.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.sdsc.bl.common.to.lottery.spinningwheel.config.BCcgdSpinningWheelPeriodItemOTO;
import com.bcpraha.prj.sdsc.bl.common.to.lottery.spinningwheel.config.BCiSpinningWheelPeriodItemOTO;
import com.bcpraha.prj.sdsc.dal.dao.common.BCcCommonQueryBuilder;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcgLotteryPeriodEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.spinningwheel.BCcgSpinningWheelPeriodEOMetadata;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcSpinningWheelPeriodQueryBuilder}
 * </p>
 * <p>
 * Description: Spinning wheel period query builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author dagmar.kalabova
 * @date 19.07.2024 18:29
 */
public class BCcSpinningWheelPeriodQueryBuilder extends BCcCommonQueryBuilder<BCiSpinningWheelPeriodItemOTO> {

	private final BCcDataId lotteryId;
	private BCcgSpinningWheelPeriodEOMetadata metadata;
	private BCcgLotteryPeriodEOMetadata lotteryPeriodMetadata;

	/**
	 * @param aLotteryId Identifier of the lottery
	 */
	public BCcSpinningWheelPeriodQueryBuilder(BCcDataId aLotteryId) {
		lotteryId = aLotteryId;
	}

	@Override
	protected void initBuilder(String aQueryBuilderAlias) {
		super.initBuilder(aQueryBuilderAlias);

		String spinningWheelPeriodEntityAlias = resolveEntityAlias("swp", aQueryBuilderAlias);
		String lotteryPeriodEntityAlias = resolveEntityAlias("lp", aQueryBuilderAlias);

		metadata = new BCcgSpinningWheelPeriodEOMetadata(spinningWheelPeriodEntityAlias);
		lotteryPeriodMetadata = new BCcgLotteryPeriodEOMetadata(lotteryPeriodEntityAlias);
	}

	@Override
	protected HibernateQuery<BCiSpinningWheelPeriodItemOTO> createQuery(BCcDataId aTransactionId) {
		HibernateQuery<BCiSpinningWheelPeriodItemOTO> query = BCsQueryDslFactory.createDetachedQueryFrom(metadata);

		query.innerJoin(metadata.lotteryPeriod, lotteryPeriodMetadata);

		if (lotteryId != null) {
			query.where(lotteryPeriodMetadata.lottery.lotteryId.eq(lotteryId));
		}

		return query;
	}

	@Override
	protected void addSingleItemPredicate(HibernateQuery<BCiSpinningWheelPeriodItemOTO> aQuery, BCcDataId aItemId) {
		aQuery.where(metadata.lotteryPeriodId.eq(aItemId));
	}

	@Override
	protected Class<? extends BCiSpinningWheelPeriodItemOTO> getResultTypeClass() {
		return BCcgdSpinningWheelPeriodItemOTO.class;
	}

	@Override
	protected Map<String, Expression<?>> getFieldProjectionMap() {
		Map<String, Expression<?>> projectionMap = new HashMap<>(8);

		projectionMap.put(
				BCcgTOMetadata.LOTTERY_SPINNINGWHEEL_CONFIG_SPINNING_WHEEL_PERIOD_ITEM_OTO.SPINNING_WHEEL_PERIOD_ID,
				metadata.lotteryPeriodId);
		projectionMap.put(BCcgTOMetadata.LOTTERY_SPINNINGWHEEL_CONFIG_SPINNING_WHEEL_PERIOD_ITEM_OTO.STATE, metadata.spinningWheelPeriodState);
		projectionMap.put(
				BCcgTOMetadata.LOTTERY_SPINNINGWHEEL_CONFIG_SPINNING_WHEEL_PERIOD_ITEM_OTO.PERIOD_NAME,
				lotteryPeriodMetadata.lotteryPeriodName);
		projectionMap.put(BCcgTOMetadata.LOTTERY_SPINNINGWHEEL_CONFIG_SPINNING_WHEEL_PERIOD_ITEM_OTO.TITLE, metadata.title);
		projectionMap.put(BCcgTOMetadata.LOTTERY_SPINNINGWHEEL_CONFIG_SPINNING_WHEEL_PERIOD_ITEM_OTO.SUBTITLE, metadata.subtitle);
		projectionMap.put(BCcgTOMetadata.LOTTERY_SPINNINGWHEEL_CONFIG_SPINNING_WHEEL_PERIOD_ITEM_OTO.DESCRIPTION, metadata.description);
		projectionMap.put(
				BCcgTOMetadata.LOTTERY_SPINNINGWHEEL_CONFIG_SPINNING_WHEEL_PERIOD_ITEM_OTO.VALID_SINCE,
				lotteryPeriodMetadata.validSince);
		projectionMap.put(
				BCcgTOMetadata.LOTTERY_SPINNINGWHEEL_CONFIG_SPINNING_WHEEL_PERIOD_ITEM_OTO.VALID_UNTIL,
				lotteryPeriodMetadata.validUntil);

		return projectionMap;
	}

	@Override
	protected ComparableExpression<?> getIdentProjection() {
		return metadata.lotteryPeriodId;
	}

	@Override
	protected void addDefaultOrder(HibernateQuery<BCiSpinningWheelPeriodItemOTO> aQuery) {
		aQuery.orderBy(metadata.lotteryPeriodId.asc());
	}

}
