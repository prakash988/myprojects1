package com.bcpraha.prj.sdsc.dal.dao.competition.salesman.lottery;

import java.util.HashMap;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.prj.sdsc.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.sdsc.bl.common.to.lottery.slotmachine.config.BCcgdSlotMachinePrizeParameterItemOTO;
import com.bcpraha.prj.sdsc.bl.common.to.lottery.slotmachine.config.BCiSlotMachinePrizeParameterItemOTO;
import com.bcpraha.prj.sdsc.dal.dao.common.BCcCommonQueryBuilder;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcgLotteryPrizeParameterDefinitionEOMetadata;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcSlotMachinePrizeParameterQueryBuilder}
 * </p>
 * <p>
 * Description: Slot machine prize parameter query builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 27/12/2020 16:27
 */
public class BCcSlotMachinePrizeParameterQueryBuilder extends BCcCommonQueryBuilder<BCiSlotMachinePrizeParameterItemOTO> {

	private final BCcDataId lotteryPrizeId;

	private BCcgLotteryPrizeParameterDefinitionEOMetadata metadata;

	/**
	 * @param aLotteryPrizeId identifier of the prize id
	 */
	public BCcSlotMachinePrizeParameterQueryBuilder(BCcDataId aLotteryPrizeId) {
		lotteryPrizeId = aLotteryPrizeId;
	}

	@Override
	protected void initBuilder(String aQueryBuilderAlias) {
		super.initBuilder(aQueryBuilderAlias);

		String entityAlias = resolveEntityAlias("smpp", aQueryBuilderAlias);
		metadata = new BCcgLotteryPrizeParameterDefinitionEOMetadata(entityAlias);
	}

	@Override
	protected HibernateQuery<BCiSlotMachinePrizeParameterItemOTO> createQuery(BCcDataId aTransactionId) {
		HibernateQuery<BCiSlotMachinePrizeParameterItemOTO> query = BCsQueryDslFactory.createDetachedQueryFrom(metadata);

		if (lotteryPrizeId != null) {
			query.where(metadata.lotteryPrize.lotteryPrizeId.eq(lotteryPrizeId));
		}

		return query;
	}

	@Override
	protected void addSingleItemPredicate(HibernateQuery<BCiSlotMachinePrizeParameterItemOTO> aQuery, BCcDataId aItemId) {
		aQuery.where(metadata.lotteryPrizeParameterDefinitionId.eq(aItemId));
	}

	@Override
	protected Class<? extends BCiSlotMachinePrizeParameterItemOTO> getResultTypeClass() {
		return BCcgdSlotMachinePrizeParameterItemOTO.class;
	}

	@Override
	protected Map<String, Expression<?>> getFieldProjectionMap() {
		Map<String, Expression<?>> projectionMap = new HashMap<>(4);

		projectionMap.put(
				BCcgTOMetadata.LOTTERY_SLOTMACHINE_CONFIG_SLOT_MACHINE_PRIZE_PARAMETER_ITEM_OTO.SLOT_MACHINE_PRIZE_PARAMETER_ID,
				metadata.lotteryPrizeParameterDefinitionId);
		projectionMap.put(
				BCcgTOMetadata.LOTTERY_SLOTMACHINE_CONFIG_SLOT_MACHINE_PRIZE_PARAMETER_ITEM_OTO.PARAMETER_TYPE, metadata.parameterType);
		projectionMap.put(
				BCcgTOMetadata.LOTTERY_SLOTMACHINE_CONFIG_SLOT_MACHINE_PRIZE_PARAMETER_ITEM_OTO.PARAMETER_NAME, metadata.parameterName);
		projectionMap.put(BCcgTOMetadata.LOTTERY_SLOTMACHINE_CONFIG_SLOT_MACHINE_PRIZE_PARAMETER_ITEM_OTO.IS_MANDATORY, metadata.isMandatory);

		return projectionMap;
	}

	@Override
	protected ComparableExpression<?> getIdentProjection() {
		return metadata.lotteryPrizeParameterDefinitionId;
	}

	@Override
	protected void addDefaultOrder(HibernateQuery<BCiSlotMachinePrizeParameterItemOTO> aQuery) {
		aQuery.orderBy(metadata.lotteryPrizeParameterDefinitionId.asc());
	}
}
