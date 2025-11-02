package com.bcpraha.prj.sdsc.dal.dao.competition.salesman.trophy;

import java.util.Collection;
import java.util.List;
import java.util.Map;

import org.hibernate.LockMode;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.dal.dao.common.BCiCommonDAO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.trophy.BCcEnhancedTrophySaleEvaluationEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.trophy.BCcReplicaTrophyStepEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.trophy.BCcTrophyEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.trophy.BCcTrophyEvaluationEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.trophy.BCcTrophySaleEvaluationEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.trophy.BCcTrophySaleEvaluationGroupEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.trophy.BCcTrophyStepEO;

/**
 * <p>
 * Title: {@link BCiTrophyDAO}
 * </p>
 * <p>
 * Description: Trophy DAO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 29.08.2017 14:23
 */
public interface BCiTrophyDAO extends BCiCommonDAO {

	/**
	 * Gets trophy
	 *
	 * @param <T> Type of the trophy
	 * @param aTrophyClass Trophy class
	 * @param aTrophyId The trophy identifier
	 * @param aLockMode the lock mode
	 * @return Reloaded data in different type
	 */
	<T extends BCcTrophyEO> T getTrophy(
			Class<T> aTrophyClass,
			BCcDataId aTrophyId,
			LockMode aLockMode);

	/**
	 * Gets trophy step
	 *
	 * @param aTrophyStepId identifier of the trophy step
	 * @param aLockMode lock mode
	 * @return the trophy step
	 */
	BCcTrophyStepEO getTrophyStep(BCcDataId aTrophyStepId, LockMode aLockMode);

	/**
	 * Gets replica trophy step list
	 *
	 * @param aReplicaTrophyId identifier of the trophy
	 * @param aSalesmanIdCollection collection of salesman ids
	 * @return replica trophy step
	 */
	List<BCcReplicaTrophyStepEO> getReplicaTrophyStepList(BCcDataId aReplicaTrophyId, Collection<BCcDataId> aSalesmanIdCollection);

	/**
	 * Gets the trophy sale evaluation group
	 *
	 * @param aTrophySaleEvaluationGroupId the identifier of the trophy sale evaluation group
	 * @param aLockMode the lock mode
	 * @return the trophy sale evaluation group
	 */
	BCcTrophySaleEvaluationGroupEO getTrophySaleEvaluationGroup(BCcDataId aTrophySaleEvaluationGroupId, LockMode aLockMode);

	/**
	 * Resolves list of trophy sale evaluation groups
	 *
	 * @param aTrophySaleEvaluationGroupIds Array of sale evaluation group identifiers
	 * @return list of trophy sale evaluation groups
	 */
	List<BCcTrophySaleEvaluationGroupEO> getTrophySaleEvaluationGroupList(BCcDataId[] aTrophySaleEvaluationGroupIds);

	/**
	 * Gets trophy evaluation
	 *
	 * @param aTrophyEvaluationId identifier of the trophy evaluation
	 * @param aLockMode lock mode
	 * @return trophy evaluation
	 */
	BCcTrophyEvaluationEO getTrophyEvaluation(BCcDataId aTrophyEvaluationId, LockMode aLockMode);

	/**
	 * Inserts trophy evaluation
	 *
	 * @param aTrophyEvaluationEO the trophy evaluation
	 * @return inserted trophy evaluation
	 */
	BCcTrophyEvaluationEO insertTrophyEvaluation(BCcTrophyEvaluationEO aTrophyEvaluationEO);

	/**
	 * Deletes trophy evaluation
	 *
	 * @param aTrophyEvaluationEO trophy evaluation
	 */
	void deleteTrophyEvaluation(BCcTrophyEvaluationEO aTrophyEvaluationEO);

	/**
	 * Gets the list of the trophy evaluations for the particular trophy sale evaluation group and the salesman
	 *
	 * @param aTrophySaleEvaluationGroupId the identifier of the trophy sale evaluation group
	 * @param aSalesmanIdCollection the salesman id collection
	 * @return the list of the trophy evaluations
	 */
	List<BCcTrophyEvaluationEO> getTrophyEvaluationList(BCcDataId aTrophySaleEvaluationGroupId, Collection<BCcDataId> aSalesmanIdCollection);

	/**
	 * Resolves count of trophy evaluations for the trophy sale evaluation group and the trophy step
	 * (how many salesmen has won the trophy step)
	 *
	 * @param aTrophySaleEvaluationGroupId Identifier of trophy sale evaluation group
	 * @param aTrophyStepId Identifier of the trophy step
	 * @param aSalesmanId Identifier of the salesman
	 * @param aExcludedSalesmanIdCollection the excluded salesman id collection
	 * @return count of trophy evaluations
	 */
	Integer getTrophyEvaluationCount(
			BCcDataId aTrophySaleEvaluationGroupId,
			BCcDataId aTrophyStepId,
			BCcDataId aSalesmanId,
			Collection<BCcDataId> aExcludedSalesmanIdCollection);

	/**
	 * Resolves trophy coins for the salesman from all trophies which are connected to the given
	 * lottery
	 *
	 * @param aTrophySaleEvaluationGroupId Identifier of the trophy sale evaulation group
	 * @param aLotterySaleEvaluationGroupId Identifier of the lottery sale evaluation group
	 * @param aSalesmanIdCollection the collection of salesman ids
	 * @return number of trophy coins
	 */
	Integer resolveTrophyCoins(
			BCcDataId aTrophySaleEvaluationGroupId,
			BCcDataId aLotterySaleEvaluationGroupId,
			Collection<BCcDataId> aSalesmanIdCollection);

	/**
	 * Resolves trophy lottery tickets for the salesman from all trophies which are connected to the
	 * given lottery
	 *
	 * @param aLotterySaleEvaluationGroupId Identifier of the lottery sale evaluation group
	 * @param aSalesmanIdCollection the collection of salesman ids
	 * @return number of trophy lottery tickets
	 */
	Integer resolveTrophyLotteryTickets(BCcDataId aLotterySaleEvaluationGroupId, Collection<BCcDataId> aSalesmanIdCollection);

	/**
	 * Resolves trophy lottery tickets for all salesmen
	 *
	 * @param aTrophySaleEvaluationGroupId Identifier of the trophy sale evaluation group
	 * @return number of trophy lottery tickets
	 */
	Integer resolveTrophyLotteryTickets(BCcDataId aTrophySaleEvaluationGroupId);

	/**
	 * Gets trophy sale evaluation
	 *
	 * @param aTrophySaleEvaluationId the trophy sale evaluation identifier
	 * @param aLockMode lock mode
	 * @return trophy sale evaluation
	 */
	BCcTrophySaleEvaluationEO getTrophySaleEvaluation(BCcDataId aTrophySaleEvaluationId, LockMode aLockMode);

	/**
	 * Inserts trophy sale evaluation
	 *
	 * @param aTrophySaleEvaluationEO trophy sale evaluation
	 * @return inserted trophy sale evaluation
	 */
	BCcTrophySaleEvaluationEO insertTrophySaleEvaluation(BCcTrophySaleEvaluationEO aTrophySaleEvaluationEO);

	/**
	 * Deletes trophy sale evaluation
	 *
	 * @param aTrophySaleEvaluationEO trophy sale evaluation
	 */
	void deleteTrophySaleEvaluation(BCcTrophySaleEvaluationEO aTrophySaleEvaluationEO);

	/**
	 * Resolves sale evaluations
	 *
	 * @param aSaleRegistrationId Identifier of the sale registration
	 * @return trophy sale evaluations
	 */
	List<BCcTrophySaleEvaluationEO> getTrophySaleEvaluationList(BCcDataId aSaleRegistrationId);

	/**
	 * Resolves map with all trophy sale evaluations for the sale registration, grouped by the sale
	 * evaluation
	 *
	 * @param aSaleRegistrationId Identifier of the sale registration
	 * @param aSalesCompetitionIds Array of identifiers of the sales competitions
	 * @return Map with trophy sale evaluations grouped by the sale evaluation
	 */
	Map<BCcDataId, List<BCcTrophySaleEvaluationEO>> resolveTrophySaleEvaluationMap(
			BCcDataId aSaleRegistrationId,
			BCcDataId[] aSalesCompetitionIds);

	/**
	 * Gets map with all sale trophy evaluations in frozen state for commission number/year,salesman and state grouped by the trophy sale evaluation group
	 *
	 * @param aCommissionNumber the commission number
	 * @param aCommissionYear commission year
	 * @param aSalesmanId salesman id
	 * @return Map with trophy sale evaluations grouped by the trophy sale evaluation group
	 */
	Map<BCcDataId, List<BCcTrophySaleEvaluationEO>> getFrozenTrophySaleEvaluationMap(
			String aCommissionNumber,
			Integer aCommissionYear,
			BCcDataId aSalesmanId);

	/**
	 * Gets enhanced trophy sale evaluation list
	 *
	 * @param aTrophySaleEvaluationGroupId Identifier of trophy sale evaluation group
	 * @param aSalesmanIdCollection the collection of salesman ids
	 * @return enhanced trophy sale evaluation list
	 */
	List<BCcEnhancedTrophySaleEvaluationEO> getEnhancedTrophySaleEvaluationList(
			BCcDataId aTrophySaleEvaluationGroupId,
			Collection<BCcDataId> aSalesmanIdCollection);

	/**
	 * Gets enhanced trophy sale evaluation count
	 *
	 * @param aTrophySaleEvaluationGroupId the identifier of the trophy sale valuation group
	 * @param aSalesmanIdCollection the salesman id collection
	 * @return trophy sale evaluation count
	 */
	Long getEnhancedTrophySaleEvaluationCount(BCcDataId aTrophySaleEvaluationGroupId, Collection<BCcDataId> aSalesmanIdCollection);

	/**
	 * Resolves sum of trophy sale evaluation points
	 *
	 * @param aTrophySaleEvaluationGroupId Identifier of trophy sale evaluation group
	 * @param aSalesmanIdCollection the collection of salesman ids
	 * @return sum of trophy sale evaluation points
	 */
	Integer resolveTrophySaleEvaluationPointCount(BCcDataId aTrophySaleEvaluationGroupId, Collection<BCcDataId> aSalesmanIdCollection);

	/**
	 * Resolves sum of trophy sale evaluation coins
	 *
	 * @param aTrophySaleEvaluationGroupId Identifier of trophy sale evaluation group
	 * @param aSalesmanIdCollection collection of salesman ids
	 * @return sum of trophy sale evaluation coins
	 */
	Integer resolveTrophySaleEvaluationCoinCount(BCcDataId aTrophySaleEvaluationGroupId, Collection<BCcDataId> aSalesmanIdCollection);

	/**
	 * Resolves sum of lottery sale evaluation lottery tickets but only from the sale registrations
	 * which are part of the trophy sale evaluation group
	 *
	 * @param aLotterySaleEvaluationGroupId Identifier of lottery sale evaluation group
	 * @param aTrophySaleEvaluationGroupId Identifier of trophy sale evaluation group
	 * @param aSalesmanIdCollection the collection of salesman ids
	 * @return sum of lottery sale evaluation lottery tickets
	 */
	Integer resolveLotterySaleEvaluationLotteryTicketCount(
			BCcDataId aLotterySaleEvaluationGroupId,
			BCcDataId aTrophySaleEvaluationGroupId,
			Collection<BCcDataId> aSalesmanIdCollection);

	/**
	 * Resolves sum of trophy sale evaluation lottery tickets
	 *
	 * @param aTrophySaleEvaluationGroupId Identifier of trophy sale evaluation group
	 * @param aSalesmanIdCollection the collection of salesman ids
	 * @return sum of trophy sale evaluation lottery tickets
	 */
	Integer resolveTrophySaleEvaluationLotteryTicketCount(
			BCcDataId aTrophySaleEvaluationGroupId,
			Collection<BCcDataId> aSalesmanIdCollection);

}
