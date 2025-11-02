package com.bcpraha.prj.sdsc.bl.core.prize;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnPrizeRefusalDeadlineNotificationType;
import com.bcpraha.prj.sdsc.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCiPrizeCoreService}
 * </p>
 * <p>
 * Description: Prize core service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 14.05.2019 14:40
 */
public interface BCiPrizeCoreService {

	/**
	 * Creates prize
	 *
	 * @param aPrizeDefinitionId the identifier of the prize definition
	 * @param aSalesmanId the identifier of the salesman
	 * @param aLotteryDrawId the identifier of the lottery draw
	 * @param aTrophyEvaluationId the identifier of the trophy evaluation
	 * @return identifier of the prize
	 */
	BCcDataId createWonPrize(
			BCcDataId aPrizeDefinitionId,
			BCcDataId aSalesmanId,
			BCcDataId aLotteryDrawId,
			BCcDataId aTrophyEvaluationId);

	/**
	 * Assigns prize to salesman
	 *
	 * @param aSessionUser the session user
	 * @param aPrizeId the identifier of the prize
	 * @param aSalesmanId the identifier of the salesman
	 * @param aWonAt won at
	 * @param aPrizeCount prize count
	 */
	void modifyPrizeAssignation(
			BCiSessionUser aSessionUser,
			BCcDataId aPrizeId,
			BCcDataId aSalesmanId,
			Date aWonAt,
			Integer aPrizeCount);

	/**
	 * Accepts prize
	 *
	 * @param aSessionUser session user
	 * @param aPrizeId identifier of the prize
	 */
	void acceptPrize(BCiSessionUser aSessionUser, BCcDataId aPrizeId);

	/**
	 * Partially accepts prize
	 *
	 * @param aSessionUser session user
	 * @param aPrizeId identifier of the prize
	 * @param aAcceptedPrizeCount accepted prize count
	 * @return identifier of the accepted prize
	 */
	BCcDataId partiallyAcceptPrize(BCiSessionUser aSessionUser, BCcDataId aPrizeId, Integer aAcceptedPrizeCount);

	/**
	 * Refuses prize
	 *
	 * @param aSessionUser session user
	 * @param aPrizeId identifier of the prize
	 */
	void refusePrize(BCiSessionUser aSessionUser, BCcDataId aPrizeId);

	/**
	 * notifies user about prize refusal deadline
	 *
	 * @param aSessionUser session user
	 * @param aPrizeId identifier of the prize
	 * @param aPrizeRefusalDeadlineNotificationType prize refusal deadline notification type
	 */
	void notifyPrizeRefusalDeadline(
			BCiSessionUser aSessionUser,
			BCcDataId aPrizeId,
			BCnPrizeRefusalDeadlineNotificationType aPrizeRefusalDeadlineNotificationType);

	/**
	 * Import prizes
	 *
	 * @param aSessionUser the session user
	 * @param aDocumentId the identifier of the document
	 * @param aProcessTask process task
	 */
	void importPrizes(
			BCiSessionUser aSessionUser,
			BCcDataId aDocumentId,
			BCcProcessTask<Void> aProcessTask);

	/**
	 * Updates the prizes taxation of all salesman within the given year
	 *
	 * @param aSessionUser the session user
	 */
	void updatePrizesTaxation(BCiSessionUser aSessionUser);

	/**
	 * Recalculates the prizes taxation of all salesman who won the given prize
	 *
	 * @param aSessionUser the session user
	 * @param aPrizeDefinitionId identifier of the prize definition
	 */
	void updatePrizesTaxation(BCiSessionUser aSessionUser, BCcDataId aPrizeDefinitionId);

}
