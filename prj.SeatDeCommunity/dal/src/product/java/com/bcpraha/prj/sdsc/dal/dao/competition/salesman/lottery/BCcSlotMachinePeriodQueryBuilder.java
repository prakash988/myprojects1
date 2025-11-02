package com.bcpraha.prj.sdsc.dal.dao.competition.salesman.lottery;

import java.util.HashMap;
import java.util.Map;

import org.apache.commons.lang3.StringUtils;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.prj.sdsc.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.sdsc.bl.common.to.lottery.slotmachine.config.BCcgdSlotMachinePeriodItemOTO;
import com.bcpraha.prj.sdsc.bl.common.to.lottery.slotmachine.config.BCiSlotMachinePeriodItemOTO;
import com.bcpraha.prj.sdsc.dal.dao.common.BCcCommonQueryBuilder;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcgLotteryPeriodEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.slotmachine.BCcgSlotMachineInfoEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.slotmachine.BCcgSlotMachinePeriodEOMetadata;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.core.types.dsl.Expressions;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcSlotMachinePeriodQueryBuilder}
 * </p>
 * <p>
 * Description: Slot machine period query builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 07/12/2020 18:13
 */
public class BCcSlotMachinePeriodQueryBuilder extends BCcCommonQueryBuilder<BCiSlotMachinePeriodItemOTO> {

	private final BCcDataId lotteryId;

	private BCcgSlotMachinePeriodEOMetadata metadata;
	private BCcgSlotMachineInfoEOMetadata slotMachineInfoMetadata;
	private BCcgLotteryPeriodEOMetadata lotteryPeriodMetadata;

	/**
	 * @param aLotteryId Identifier of the lottery
	 */
	public BCcSlotMachinePeriodQueryBuilder(BCcDataId aLotteryId) {
		lotteryId = aLotteryId;
	}

	@Override
	protected void initBuilder(String aQueryBuilderAlias) {
		super.initBuilder(aQueryBuilderAlias);

		String slotMachinePeriodEntityAlias = resolveEntityAlias("smp", aQueryBuilderAlias);
		String slotMachineInfoEntityAlias = resolveEntityAlias("smi", aQueryBuilderAlias);
		String lotteryPeriodEntityAlias = resolveEntityAlias("lp", aQueryBuilderAlias);

		metadata = new BCcgSlotMachinePeriodEOMetadata(slotMachinePeriodEntityAlias);
		slotMachineInfoMetadata = new BCcgSlotMachineInfoEOMetadata(slotMachineInfoEntityAlias);
		lotteryPeriodMetadata = new BCcgLotteryPeriodEOMetadata(lotteryPeriodEntityAlias);
	}

	@Override
	protected HibernateQuery<BCiSlotMachinePeriodItemOTO> createQuery(BCcDataId aTransactionId) {
		HibernateQuery<BCiSlotMachinePeriodItemOTO> query = BCsQueryDslFactory.createDetachedQueryFrom(metadata);

		query.innerJoin(metadata.slotMachineInfo, slotMachineInfoMetadata);
		query.innerJoin(metadata.lotteryPeriod, lotteryPeriodMetadata);

		if (lotteryId != null) {
			query.where(lotteryPeriodMetadata.lottery.lotteryId.eq(lotteryId));
		}

		return query;
	}

	@Override
	protected void addSingleItemPredicate(HibernateQuery<BCiSlotMachinePeriodItemOTO> aQuery, BCcDataId aItemId) {
		aQuery.where(metadata.lotteryPeriodId.eq(aItemId));
	}

	@Override
	protected Class<? extends BCiSlotMachinePeriodItemOTO> getResultTypeClass() {
		return BCcgdSlotMachinePeriodItemOTO.class;
	}

	@Override
	protected Map<String, Expression<?>> getFieldProjectionMap() {
		Map<String, Expression<?>> projectionMap = new HashMap<>(9);

		projectionMap.put(
				BCcgTOMetadata.LOTTERY_SLOTMACHINE_CONFIG_SLOT_MACHINE_PERIOD_ITEM_OTO.SLOT_MACHINE_PERIOD_ID, metadata.lotteryPeriodId);
		projectionMap.put(BCcgTOMetadata.LOTTERY_SLOTMACHINE_CONFIG_SLOT_MACHINE_PERIOD_ITEM_OTO.STATE, metadata.slotMachinePeriodState);
		projectionMap.put(BCcgTOMetadata.LOTTERY_SLOTMACHINE_CONFIG_SLOT_MACHINE_PERIOD_ITEM_OTO.SLOT_MACHINE_MODE, metadata.slotMachineMode);
		projectionMap.put(BCcgTOMetadata.LOTTERY_SLOTMACHINE_CONFIG_SLOT_MACHINE_PERIOD_ITEM_OTO.TITLE, slotMachineInfoMetadata.title);
		projectionMap.put(BCcgTOMetadata.LOTTERY_SLOTMACHINE_CONFIG_SLOT_MACHINE_PERIOD_ITEM_OTO.TOP_LINE, slotMachineInfoMetadata.topLine);
		projectionMap.put(
				BCcgTOMetadata.LOTTERY_SLOTMACHINE_CONFIG_SLOT_MACHINE_PERIOD_ITEM_OTO.DESCRIPTION, slotMachineInfoMetadata.description);
		/* HPTASK roman.kunovsky 13.11.2017 20:45 Is there any reason to generate empty string ??? */
		if (lotteryId == null) {
			projectionMap.put(
					BCcgTOMetadata.LOTTERY_SLOTMACHINE_CONFIG_SLOT_MACHINE_PERIOD_ITEM_OTO.PERIOD_NAME,
					Expressions.asString(StringUtils.EMPTY));
		}
		else {
			projectionMap.put(
					BCcgTOMetadata.LOTTERY_SLOTMACHINE_CONFIG_SLOT_MACHINE_PERIOD_ITEM_OTO.PERIOD_NAME,
					lotteryPeriodMetadata.lotteryPeriodName);
		}

		projectionMap.put(BCcgTOMetadata.LOTTERY_SLOTMACHINE_CONFIG_SLOT_MACHINE_PERIOD_ITEM_OTO.VALID_SINCE, lotteryPeriodMetadata.validSince);
		projectionMap.put(BCcgTOMetadata.LOTTERY_SLOTMACHINE_CONFIG_SLOT_MACHINE_PERIOD_ITEM_OTO.VALID_UNTIL, lotteryPeriodMetadata.validUntil);

		return projectionMap;
	}

	@Override
	protected ComparableExpression<?> getIdentProjection() {
		return metadata.lotteryPeriodId;
	}

	@Override
	protected void addDefaultOrder(HibernateQuery<BCiSlotMachinePeriodItemOTO> aQuery) {
		aQuery.orderBy(metadata.lotteryPeriodId.asc());
	}
}
