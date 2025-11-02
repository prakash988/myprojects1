package com.bcpraha.prj.sdsc.dal.dao.competition.salesman.lottery;

import java.util.Collection;
import java.util.Date;
import java.util.List;

import org.hibernate.LockMode;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnSpinningWheelPeriodState;
import com.bcpraha.prj.sdsc.bl.common.to.lottery.spinningwheel.config.BCiSpinningWheelPeriodItemOTO;
import com.bcpraha.prj.sdsc.bl.common.to.lottery.spinningwheel.config.BCiSpinningWheelPrizeCategoryItemOTO;
import com.bcpraha.prj.sdsc.dal.dao.common.BCiCommonDAO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.spinningwheel.BCcSpinningWheelPeriodEO;

/**
 * <p>
 * Title: {@link BCiSpinningWheelDAO}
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
 * @date 19.07.2024 11:53
 */
public interface BCiSpinningWheelDAO extends BCiCommonDAO {

	/**
	 * Gets spinning wheel period
	 *
	 * @param aSpinningWheelPeriodId Identifier of the spinning wheel period
	 * @param aLockMode lock mode
	 * @return spinning wheel period
	 */
	BCcSpinningWheelPeriodEO getSpinningWheelPeriod(BCcDataId aSpinningWheelPeriodId, LockMode aLockMode);

	/**
	 * Inserts spinning wheel period
	 *
	 * @param aSpinningWheelPeriodEO spinning wheel period
	 * @return inserted spinning wheel period
	 */
	BCcSpinningWheelPeriodEO insertSpinningWheelPeriod(BCcSpinningWheelPeriodEO aSpinningWheelPeriodEO);

	/**
	 * Deletes spinning wheel period
	 *
	 * @param aSpinningWheelPeriodEO spinning wheel period
	 */
	void deleteSpinningWheelPeriod(BCcSpinningWheelPeriodEO aSpinningWheelPeriodEO);

	/**
	 * Gets spinning wheel period list
	 *
	 * @param aLotteryId Identifier of the lottery
	 * @param aValidSinceStartDate the "valid since" start date
	 * @param aValidSinceEndDate the "valid since" end date
	 * @param aValidUntilStartDate the "valid until" start date
	 * @param aValidUntilEndDate the "valid until" end date
	 * @param aSpinningWheelPeriodStateCollection the spinning wheel period states
	 * @return spinning wheel period list
	 */
	List<BCcSpinningWheelPeriodEO> getSpinningWheelPeriodList(
			BCcDataId aLotteryId,
			Date aValidSinceStartDate,
			Date aValidSinceEndDate,
			Date aValidUntilStartDate,
			Date aValidUntilEndDate,
			Collection<BCnSpinningWheelPeriodState> aSpinningWheelPeriodStateCollection);

	/**
	 * Gets spinning wheel period item list
	 *
	 * @param aLotteryId Identifier of the lottery
	 * @param aDataFilter data filter
	 * @return spinning wheel period item list
	 */
	List<BCiSpinningWheelPeriodItemOTO> getSpinningWheelPeriodItemList(BCcDataId aLotteryId, BCiDataFilterITO<?> aDataFilter);

	/**
	 * Gets spinning wheel period count
	 *
	 * @param aLotteryId Identifier of the lottery
	 * @param aDataFilter data filter
	 * @return spinning wheel period count
	 */
	Long getSpinningWheelPeriodCount(BCcDataId aLotteryId, BCiDataFilterITO<?> aDataFilter);

	/**
	 * Gets spinning wheel prize category item list
	 *
	 * @param aSpinningWheelPeriodId identifier of the spinning wheel period
	 * @param aDataFilter data filter
	 * @return spinning wheel prize category item list
	 */
	List<BCiSpinningWheelPrizeCategoryItemOTO> getSpinningWheelPrizeCategoryItemList(
			BCcDataId aSpinningWheelPeriodId,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Gets spinning wheel prize category count
	 *
	 * @param aSpinningWheelPeriodId Identifier of the spinning wheel period
	 * @param aDataFilter data filter
	 * @return spinning wheel prize category count
	 */
	Long getSpinningWheelPrizeCategoryCount(BCcDataId aSpinningWheelPeriodId, BCiDataFilterITO<?> aDataFilter);

}
