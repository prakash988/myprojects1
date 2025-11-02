package com.bcpraha.prj.sdsc.dal.dao.competition.salesman.lottery;

import java.util.Date;
import java.util.List;

import org.hibernate.LockMode;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnSlotMachinePeriodState;
import com.bcpraha.prj.sdsc.bl.common.to.lottery.slotmachine.config.BCiSlotMachinePeriodItemOTO;
import com.bcpraha.prj.sdsc.bl.common.to.lottery.slotmachine.config.BCiSlotMachinePrizeCategoryItemOTO;
import com.bcpraha.prj.sdsc.bl.common.to.lottery.slotmachine.config.BCiSlotMachinePrizeParameterItemOTO;
import com.bcpraha.prj.sdsc.bl.common.to.lottery.slotmachine.config.BCiSlotMachineRestrictionItemOTO;
import com.bcpraha.prj.sdsc.dal.dao.common.BCiCommonDAO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.slotmachine.BCcSlotMachineBoxEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.slotmachine.BCcSlotMachineButtonEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.slotmachine.BCcSlotMachineImageEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.slotmachine.BCcSlotMachineInfoEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.slotmachine.BCcSlotMachineOverviewEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.slotmachine.BCcSlotMachinePanelEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.slotmachine.BCcSlotMachinePeriodEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.slotmachine.BCcSlotMachinePreviewDrawEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.slotmachine.BCcSlotMachinePreviewEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.slotmachine.BCcSlotMachinePrizeOverviewEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.slotmachine.BCcSlotMachinePuzzleEO;

/**
 * <p>
 * Title: {@link BCiSlotMachineDAO}
 * </p>
 * <p>
 * Description: Slot Machine DAO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 28.08.2017 14:00
 */
public interface BCiSlotMachineDAO extends BCiCommonDAO {

	/**
	 * Finds slot machine period
	 *
	 * @param aLotteryPeriodId Identifier of the lottery period
	 * @return slot machine period
	 */
	BCcSlotMachinePeriodEO findSlotMachinePeriod(BCcDataId aLotteryPeriodId);

	/**
	 * Gets slot machine period
	 *
	 * @param aSlotMachinePeriodId Identifier of the slot machine period
	 * @param aLockMode lock mode
	 * @return slot machine period
	 */
	BCcSlotMachinePeriodEO getSlotMachinePeriod(BCcDataId aSlotMachinePeriodId, LockMode aLockMode);

	/**
	 * Inserts slot machine period
	 *
	 * @param aSlotMachinePeriodEO slot machine period
	 * @return inserted slot machine period
	 */
	BCcSlotMachinePeriodEO insertSlotMachinePeriod(BCcSlotMachinePeriodEO aSlotMachinePeriodEO);

	/**
	 * Deletes slot machine period
	 *
	 * @param aSlotMachinePeriodEO slot machine period
	 */
	void deleteSlotMachinePeriod(BCcSlotMachinePeriodEO aSlotMachinePeriodEO);

	/**
	 * Slot machine period list
	 *
	 * @param aLotteryId Identifier of the lottery
	 * @param aValidSinceStartDate the "valid since" start date
	 * @param aValidSinceEndDate the "valid since" end date
	 * @param aValidUntilStartDate the "valid until" start date
	 * @param aValidUntilEndDate the "valid until" end date
	 * @param aSlotMachinePeriodStates the slot machine period states
	 * @return slot machine period list
	 */
	List<BCcSlotMachinePeriodEO> getSlotMachinePeriodList(
			BCcDataId aLotteryId,
			Date aValidSinceStartDate,
			Date aValidSinceEndDate,
			Date aValidUntilStartDate,
			Date aValidUntilEndDate,
			BCnSlotMachinePeriodState... aSlotMachinePeriodStates);

	/**
	 * Gets slot machine period item list
	 *
	 * @param aLotteryId Identifier of the lottery
	 * @param aDataFilter data filter
	 * @return slot machine period item list
	 */
	List<BCiSlotMachinePeriodItemOTO> getSlotMachinePeriodItemList(BCcDataId aLotteryId, BCiDataFilterITO<?> aDataFilter);

	/**
	 * Gets slot machine period count
	 *
	 * @param aLotteryId Identifier of the lottery
	 * @param aDataFilter data filter
	 * @return slot machine period count
	 */
	Long getSlotMachinePeriodCount(BCcDataId aLotteryId, BCiDataFilterITO<?> aDataFilter);

	/**
	 * Inserts slot machine info
	 *
	 * @param aSlotMachineInfoEO slot machine info
	 * @return inserted slot machine info
	 */
	BCcSlotMachineInfoEO insertSlotMachineInfo(BCcSlotMachineInfoEO aSlotMachineInfoEO);

	/**
	 * Inserts slot machine button
	 *
	 * @param aSlotMachineButtonEO slot machine button
	 * @return inserted slot machine button
	 */
	BCcSlotMachineButtonEO insertSlotMachineButton(BCcSlotMachineButtonEO aSlotMachineButtonEO);

	/**
	 * Deletes slot machine button
	 *
	 * @param aSlotMachineButtonEO slot machine button
	 */
	void deleteSlotMachineButton(BCcSlotMachineButtonEO aSlotMachineButtonEO);

	/**
	 * Inserts slot machine panel
	 *
	 * @param aSlotMachinePanelEO slot machine panel EO
	 * @return slot machine panel
	 */
	BCcSlotMachinePanelEO insertSlotMachinePanel(BCcSlotMachinePanelEO aSlotMachinePanelEO);

	/**
	 * Inserts slot machine box
	 *
	 * @param aSlotMachineBoxEO slot machine box
	 * @return inserted slot machine box
	 */
	BCcSlotMachineBoxEO insertSlotMachineBox(BCcSlotMachineBoxEO aSlotMachineBoxEO);

	/**
	 * Gets slot machine image
	 *
	 * @param aSlotMachineImageId slot machine image id
	 * @param aLockMode lock mode
	 * @return slot machine image
	 */
	BCcSlotMachineImageEO getSlotMachineImage(BCcDataId aSlotMachineImageId, LockMode aLockMode);

	/**
	 * Finds slot machine image for prize category
	 *
	 * @param aLotteryPrizeCategoryId identifier of the lottery prize category
	 * @return slot machine image
	 */
	BCcSlotMachineImageEO findSlotMachineImage(BCcDataId aLotteryPrizeCategoryId);

	/**
	 * Inserts slot machine image
	 *
	 * @param aSlotMachineImageEO slot machine image EO
	 * @return slot machine image
	 */
	BCcSlotMachineImageEO insertSlotMachineImage(BCcSlotMachineImageEO aSlotMachineImageEO);

	/**
	 * Deletes slot machine iamge
	 *
	 * @param aSlotMachineImageEO slot machine image
	 */
	void deleteSlotMachineImage(BCcSlotMachineImageEO aSlotMachineImageEO);

	/**
	 * Inserts slot machine overview
	 *
	 * @param aSlotMachineOverviewEO slot machine overview
	 * @return inserted slot machine overview
	 */
	BCcSlotMachineOverviewEO insertSlotMachineOverview(BCcSlotMachineOverviewEO aSlotMachineOverviewEO);

	/**
	 * Inserts slot machine puzzle
	 *
	 * @param aSlotMachinePuzzleEO slot machine puzzle
	 * @return insert slot machine puzzle
	 */
	BCcSlotMachinePuzzleEO insertSlotMachinePuzzle(BCcSlotMachinePuzzleEO aSlotMachinePuzzleEO);

	/**
	 * Deletes slot machine puzzle
	 *
	 * @param aSlotMachinePuzzleEO slot machine puzzle
	 */
	void deleteSlotMachinePuzzle(BCcSlotMachinePuzzleEO aSlotMachinePuzzleEO);

	/**
	 * Inserts slot machine prize overview
	 *
	 * @param aSlotMachinePrizeOverviewEO slot machine prize overview
	 * @return inserted slot machine prize overview
	 */
	BCcSlotMachinePrizeOverviewEO insertSlotMachinePrizeOverview(BCcSlotMachinePrizeOverviewEO aSlotMachinePrizeOverviewEO);

	/**
	 * Deletes slot machine prize overview
	 *
	 * @param aSlotMachinePrizeOverviewEO slot machine prize overview
	 */
	void deleteSlotMachinePrizeOverview(BCcSlotMachinePrizeOverviewEO aSlotMachinePrizeOverviewEO);

	/**
	 * Gets slot machine prize category item list
	 *
	 * @param aSlotMachinePeriodId Identifier of the slot machine period
	 * @param aDataFilter data filter
	 * @return slot machine prize category item list
	 */
	List<BCiSlotMachinePrizeCategoryItemOTO> getSlotMachinePrizeCategoryItemList(
			BCcDataId aSlotMachinePeriodId,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Gets slot machine period count
	 *
	 * @param aSlotMachinePeriodId Identifier of the slot machine period
	 * @param aDataFilter data filter
	 * @return slot machine prize category count
	 */
	Long getSlotMachinePrizeCategoryCount(BCcDataId aSlotMachinePeriodId, BCiDataFilterITO<?> aDataFilter);

	/**
	 * Gets slot machine prize parameter item list
	 *
	 * @param aLotteryPrizeId Identifier of the lottery prize
	 * @param aDataFilter data filter
	 * @return slot machine prize parameter item list
	 */
	List<BCiSlotMachinePrizeParameterItemOTO> getSlotMachinePrizeParameterItemList(
			BCcDataId aLotteryPrizeId,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Gets slot machine prize parameter count
	 *
	 * @param aLotteryPrizeId Identifier of the lottery prize
	 * @param aDataFilter data filter
	 * @return slot machine prize parameter count
	 */
	Long getSlotMachinePrizeParameterCount(BCcDataId aLotteryPrizeId, BCiDataFilterITO<?> aDataFilter);

	/**
	 * Finds slot machine preview
	 *
	 * @param aSlotMachinePeriodId identifier of the slot machine period
	 * @param aUserId identifier of the user
	 * @return slot machine preview
	 */
	BCcSlotMachinePreviewEO findSlotMachinePreview(BCcDataId aSlotMachinePeriodId, BCcDataId aUserId);

	/**
	 * Finds slot machine preview
	 *
	 * @param aSlotMachinePreviewId identifier of the slot machine preview
	 * @param aLockMode lock mode
	 * @return slot machine preview
	 */
	BCcSlotMachinePreviewEO getSlotMachinePreview(BCcDataId aSlotMachinePreviewId, LockMode aLockMode);

	/**
	 * Inserts slot machine preview
	 *
	 * @param aSlotMachinePreviewEO slot machine preview
	 * @return inserted slot machine preview
	 */
	BCcSlotMachinePreviewEO insertSlotMachinePreview(BCcSlotMachinePreviewEO aSlotMachinePreviewEO);

	/**
	 * Deletes slot machine preview
	 *
	 * @param aSlotMachinePreviewEO slot machine preview
	 */
	void deleteSlotMachinePreview(BCcSlotMachinePreviewEO aSlotMachinePreviewEO);

	/**
	 * Gets slot machine preview list
	 *
	 * @param aSlotMachineImageId slot machine image id
	 * @return slot machine preview
	 */
	List<BCcSlotMachinePreviewEO> getSlotMachinePreviewList(BCcDataId aSlotMachineImageId);

	/**
	 * Gets slot machine preview
	 *
	 * @param aSlotMachinePreviewDrawId identifier of the slot machine preview draw
	 * @param aLockMode lock mode
	 * @return slot machine preview draw
	 */
	BCcSlotMachinePreviewDrawEO getSlotMachinePreviewDraw(BCcDataId aSlotMachinePreviewDrawId, LockMode aLockMode);

	/**
	 * Inserts slot machine preview
	 *
	 * @param aSlotMachinePreviewDrawEO slot machine preview draw
	 * @return insert slot machine preview draw
	 */
	BCcSlotMachinePreviewDrawEO insertSlotMachinePreviewDraw(BCcSlotMachinePreviewDrawEO aSlotMachinePreviewDrawEO);

	/**
	 * Deletes slot machine preview
	 *
	 * @param aSlotMachinePreviewDrawEO slot machine preview draw
	 */
	void deleteSlotMachinePreviewDraw(BCcSlotMachinePreviewDrawEO aSlotMachinePreviewDrawEO);

	/**
	 * Gets slot machine preview draw list category
	 *
	 * @param aLotteryPrizeCategoryId identifier of the lottery prize category id
	 * @return slot machine preview draw list
	 */
	List<BCcSlotMachinePreviewDrawEO> getSlotMachinePreviewDrawList(BCcDataId aLotteryPrizeCategoryId);

	/**
	 * Gets slot machine restriction item list
	 *
	 * @param aLotteryId Identifier of the lottery
	 * @param aDataFilter data filter
	 * @return slot machine restriction item list
	 */
	List<BCiSlotMachineRestrictionItemOTO> getSlotMachineRestrictionItemList(BCcDataId aLotteryId, BCiDataFilterITO<?> aDataFilter);

	/**
	 * Gets slot machine restriction count
	 *
	 * @param aLotteryId Identifier of the lottery
	 * @param aDataFilter data filter
	 * @return slot machine period count
	 */
	Long getSlotMachineRestrictionCount(BCcDataId aLotteryId, BCiDataFilterITO<?> aDataFilter);
}
