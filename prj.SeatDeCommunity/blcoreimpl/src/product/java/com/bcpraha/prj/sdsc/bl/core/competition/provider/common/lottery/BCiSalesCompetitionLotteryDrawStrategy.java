package com.bcpraha.prj.sdsc.bl.core.competition.provider.common.lottery;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.bl.common.salesman.BCnSalesmanType;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.BCiCompetitionScope;

/**
 * <p>
 * Title: {@link BCiSalesCompetitionLotteryDrawStrategy}
 * </p>
 * <p>
 * Description: Sales competition lottery draw strategy
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 26. 5. 2014 15:05:45
 */
public interface BCiSalesCompetitionLotteryDrawStrategy {

	/**
	 * Finds the next free lottery draw
	 *
	 * @param aLotteryPeriodId Identifier of the lottery period
	 * @param aCompetitionScope Identifier of the salesman
	 * @param aSalesmanLotteryStatus the salesman lottery status
	 * @return the identifier of the next free lottery draw
	 */
	BCcDataId findNextFreeLotteryDraw(
			BCcDataId aLotteryPeriodId,
			BCiCompetitionScope aCompetitionScope,
			BCiSalesmanLotteryStatus aSalesmanLotteryStatus);

	/**
	 * Resolves won prize count for salesman type
	 *
	 * @param aLotteryPrizeCategoryId the identifier of the prize category
	 * @param aSalesmanType the salesman type
	 * @return max won prize count
	 */
	Integer resolveMaxWonPrizeCountForSalesmanType(BCcDataId aLotteryPrizeCategoryId, BCnSalesmanType aSalesmanType);

}
