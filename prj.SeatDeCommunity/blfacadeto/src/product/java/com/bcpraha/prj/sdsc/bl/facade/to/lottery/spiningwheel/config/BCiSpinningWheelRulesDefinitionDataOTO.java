package com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.config;

import javax.validation.constraints.Min;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.sdsc.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiSpinningWheelRulesDefinitionDataOTO}
 * </p>
 * <p>
 * Description: Spinning wheel rules definition data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 16.07.2024 16:17
 */
@PlTO
@BlTO
public interface BCiSpinningWheelRulesDefinitionDataOTO extends BCiOutputDataObject, BCiVersionable {

	/**
	 * @return spinning wheel period id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_LOTTERY_PERIOD_ENTITY.LOTTERY_PERIOD_ID_NULLABLE)
	BCcDataId getSpinningWheelPeriodId();

	/**
	 * @return the number of "non winner" draws
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_LOTTERY_PERIOD_ENTITY.NO_PRIZE_COUNT_NULLABLE)
	@Min(value = 0)
	Integer getNoPrizeCount();

	/**
	 * @return the maximal number of draws per day (per user)
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_SPINNING_WHEEL_PERIOD_ENTITY.MAXIMAL_DRAWS_PER_DAY_NULLABLE)
	@Min(value = 0)
	Integer getMaximalDrawsPerDay();

	/**
	 * @return maximal won prizes
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_SPINNING_WHEEL_PERIOD_ENTITY.MAXIMAL_WON_PRIZES_NULLABLE)
	@Min(value = 1)
	Integer getMaximalWonPrizes();

	/**
	 * @return the number of coins per attempt
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_SPINNING_WHEEL_PERIOD_ENTITY.COINS_PER_ATTEMPT_NULLABLE)
	@Min(value = 1)
	Integer getCoinsPerAttempt();

	/**
	 * @return the minimal number of coins for win
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_SPINNING_WHEEL_PERIOD_ENTITY.MINIMAL_COINS_FOR_WIN_NULLABLE)
	@Min(value = 0)
	Integer getMinimalCoinsForWin();

	/**
	 * @return the minimal number of "non-winning" draws
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_SPINNING_WHEEL_PERIOD_ENTITY.MINIMAL_NO_WINNING_DRAWS_NULLABLE)
	@Min(value = 0)
	Integer getMinimalNoWinningDraws();

	/**
	 * @return the minimal number of "no-prize-count"
	 */
	@Nullable(value = false)
	Integer getMinimalNoPrizeCount();

	/* Activity permissions */

	/**
	 * Indicates whether "spinning wheel rules definition" can be modified or not
	 *
	 * @return permission level for the "spinning wheel rules definition modification
	 */
	BCnPermissionLevel getSpinningWheelRulesDefinitionDataModificationPermissionLevel();
}
