package com.bcpraha.prj.sdsc.dal.dao.competition.salesman.lottery;

import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.hibernate.LockMode;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnLotteryDrawState;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnLotteryRestrictionMode;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnLotteryRestrictionType;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnLotteryType;
import com.bcpraha.prj.sdsc.bl.common.salesman.BCnSalesmanType;
import com.bcpraha.prj.sdsc.dal.dao.common.BCiCommonDAO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcExtraLotteryTicketDefinitionEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcExtraLotteryTicketEvaluationEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotteryDrawEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotteryDrawStrategyEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotteryEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotteryEvaluationEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotteryPeriodEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotteryPrizeCategoryEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotteryPrizeEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotteryPrizeParameterDefinitionEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotteryPrizeParameterDefinitionOptionEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotteryPrizeParameterValueEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotteryRestrictionEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotterySaleEvaluationEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotterySaleEvaluationGroupEO;

/**
 * <p>
 * Title: {@link BCiLotteryDAO}
 * </p>
 * <p>
 * Description: Lottery DAO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 28.08.2017 13:59
 */
public interface BCiLotteryDAO extends BCiCommonDAO {

	/**
	 * Resolves whether a lottery exists for the particular competition
	 *
	 * @param aCompetitionId the identifier of the competition
	 * @param aLotteryType the lottery type
	 * @return <code>true</code> if the lottery exists for the competition
	 */
	boolean resolveLotteryExist(BCcDataId aCompetitionId, BCnLotteryType aLotteryType);

	/**
	 * Gets the lottery sale evaluation group
	 *
	 * @param aLotterySaleEvaluationGroupId the identifier of the lottery sale evaluation group
	 * @param aLockMode the lock mode
	 * @return the lottery sale evaluation group
	 */
	BCcLotterySaleEvaluationGroupEO getLotterySaleEvaluationGroup(BCcDataId aLotterySaleEvaluationGroupId, LockMode aLockMode);

	/**
	 * Resolves list of lottery sale evaluation groups
	 *
	 * @param aLotterySaleEvaluationGroupIds Array of lottery sale evaluation group identifiers
	 * @return list of lottery sale evaluation groups
	 */
	List<BCcLotterySaleEvaluationGroupEO> getLotterySaleEvaluationGroupList(BCcDataId[] aLotterySaleEvaluationGroupIds);

	/**
	 * Gets lottery sale evaluation
	 *
	 * @param aLotterySaleEvaluationId the lottery sale evaluation identifier
	 * @param aLockMode lock mode
	 * @return lottery sale evaluation
	 */
	BCcLotterySaleEvaluationEO getLotterySaleEvaluation(BCcDataId aLotterySaleEvaluationId, LockMode aLockMode);

	/**
	 * Gets lottery sale evaluation
	 *
	 * @param aLotterySaleEvaluationEO lottery sale evaluation EO
	 * @return inserted lottery sale evaluation
	 */
	BCcLotterySaleEvaluationEO insertLotterySaleEvaluation(BCcLotterySaleEvaluationEO aLotterySaleEvaluationEO);

	/**
	 * Deletes lottery sale evaluation
	 *
	 * @param aLotterySaleEvaluationEO lottery sale evaluation
	 */
	void deleteLotterySaleEvaluation(BCcLotterySaleEvaluationEO aLotterySaleEvaluationEO);

	/**
	 * Gets  lottery sale evaluations
	 *
	 * @param aSaleRegistrationId Identifier of the sale registration
	 * @return all lottery sale evaluations
	 */
	List<BCcLotterySaleEvaluationEO> getLotterySaleEvaluationList(BCcDataId aSaleRegistrationId);

	/**
	 * Resolves map with all lottery sale evaluations for the sale registration, grouped by the sale
	 * evaluation
	 *
	 * @param aSaleRegistrationId Identifier of the sale registration
	 * @param aSalesCompetitionIds Array of identifiers of the sales competitions
	 * @return Map with lottery sale evaluations grouped by the sale evaluation
	 */
	Map<BCcDataId, List<BCcLotterySaleEvaluationEO>> resolveLotterySaleEvaluationMap(
			BCcDataId aSaleRegistrationId,
			BCcDataId[] aSalesCompetitionIds);

	/**
	 * Resolves sum of lottery sale evaluation coins
	 *
	 * @param aLotterySaleEvaluationGroupId Identifier of lottery sale evaluation group
	 * @param aSalesmanIdCollection the collection of salesman ids
	 * @return sum of lottery sale evaluation coins
	 */
	Integer resolveLotterySaleEvaluationCoinCount(BCcDataId aLotterySaleEvaluationGroupId, Collection<BCcDataId> aSalesmanIdCollection);

	/**
	 * Resolves sum of lottery sale evaluation lottery tickets
	 *
	 * @param aLotterySaleEvaluationGroupId Identifier of lottery sale evaluation group
	 * @param aSalesmanIdCollection the collection of salesman ids
	 * @return sum of lottery sale evaluation lottery tickets
	 */
	Integer resolveLotterySaleEvaluationLotteryTicketCount(
			BCcDataId aLotterySaleEvaluationGroupId,
			Collection<BCcDataId> aSalesmanIdCollection);

	/**
	 * Gets the lottery
	 *
	 * @param aLotteryId the identifier of the lottery
	 * @param aLockMode the lock mode
	 * @return the lottery
	 */
	BCcLotteryEO getLottery(BCcDataId aLotteryId, LockMode aLockMode);

	/**
	 * Gets the lottery period
	 *
	 * @param aLotteryPeriodId the identifier of the lottery period
	 * @param aLockMode the lock mode
	 * @return the lottery period
	 */
	BCcLotteryPeriodEO getLotteryPeriod(BCcDataId aLotteryPeriodId, LockMode aLockMode);

	/**
	 * Inserts lottery period
	 *
	 * @param aLotteryPeriodEO lottery period to insert
	 * @return inserted lottery period
	 */
	BCcLotteryPeriodEO insertLotteryPeriod(BCcLotteryPeriodEO aLotteryPeriodEO);

	/**
	 * Deletes lottery period
	 *
	 * @param aLotteryPeriodEO the lottery period
	 */
	void deleteLotteryPeriod(BCcLotteryPeriodEO aLotteryPeriodEO);

	/**
	 * Finds lottery evaluation
	 *
	 * @param aLotterySaleEvaluationGroupId Identifier of lottery sale evaluation group
	 * @param aSalesmanId Identifier of the salesman
	 * @return lottery evaluation or <code>null</code>
	 */
	BCcLotteryEvaluationEO findLotteryEvaluation(BCcDataId aLotterySaleEvaluationGroupId, BCcDataId aSalesmanId);

	/**
	 * Inserts the lottery evaluation
	 *
	 * @param aLotteryEvaluationEO the lottery evaluation EO
	 * @return the lottery evaluation EO
	 */
	BCcLotteryEvaluationEO insertLotteryEvaluation(BCcLotteryEvaluationEO aLotteryEvaluationEO);

	/**
	 * Deletes the lottery evaluation
	 *
	 * @param aLotteryEvaluationEO the lottery evaluation EO
	 */
	void deleteLotteryEvaluation(BCcLotteryEvaluationEO aLotteryEvaluationEO);

	/**
	 * Gets lottery evaluation list
	 *
	 * @param aLotterySaleEvaluationGroupId the lottery sale evaluation group id
	 * @param aSalesmanIdCollection the salesman id collection
	 * @return lottery evaluation list
	 */
	List<BCcLotteryEvaluationEO> getLotteryEvaluationList(
			BCcDataId aLotterySaleEvaluationGroupId,
			Collection<BCcDataId> aSalesmanIdCollection);

	/**
	 * Resolves sum of lottery sale evaluation coins
	 *
	 * @param aLotteryId Identifier of lottery
	 * @param aExcludedSalesmanIdCollection Identifiers of the excluded salesman
	 * @return sum of lottery sale evaluation coins
	 */
	Integer resolveLotteryEvaluationCoinCount(
			BCcDataId aLotteryId,
			Collection<BCcDataId> aExcludedSalesmanIdCollection);

	/**
	 * Resolves salesman lottery evaluation coin count map
	 *
	 * @param aLotteryId Identifier of lottery
	 * @return salesman lottery evaluation coin count map
	 */
	Map<BCcDataId, Integer> resolveSalesmanLotteryEvaluationCoinCountMap(BCcDataId aLotteryId);

	/**
	 * Gets the extra lottery ticket definition
	 *
	 * @param <T> the class parameter
	 * @param aExtraLotteryTicketDefinitionClass the class
	 * @param aExtraLotteryTicketDefinitionId the identifier of the extra lottery ticket definition
	 * @param aLockMode the lock mode
	 * @return the extra lottery ticket definition
	 */
	<T extends BCcExtraLotteryTicketDefinitionEO> T getExtraLotteryTicketDefinition(
			Class<T> aExtraLotteryTicketDefinitionClass,
			BCcDataId aExtraLotteryTicketDefinitionId,
			LockMode aLockMode);

	/**
	 * Finds extra lottery ticket evaluation for the definition and salesman
	 *
	 * @param aExtraLotteryTicketDefinitionId Identifier of the extra lottery ticket definition
	 * @param aSalesmanId Identifier of the salesman
	 * @return extra lottery ticket evaluation or <code>null</code>
	 */
	BCcExtraLotteryTicketEvaluationEO findExtraLotteryTicketEvaluation(BCcDataId aExtraLotteryTicketDefinitionId, BCcDataId aSalesmanId);

	/**
	 * Inserts the extra lottery ticket evaluation
	 *
	 * @param aExtraLotteryTicketEvaluationEO the extra lottery ticket evaluation
	 * @return the extra lottery ticket evaluation
	 */
	BCcExtraLotteryTicketEvaluationEO insertExtraLotteryTicketEvaluation(BCcExtraLotteryTicketEvaluationEO aExtraLotteryTicketEvaluationEO);

	/**
	 * Resolves sum of extra coins
	 *
	 * @param aExtraLotteryTicketDefinitionId Identifier of extra lottery ticket definition
	 * @param aSalesmanId Identifier of salesman
	 * @return sum of extra coins
	 */
	Integer resolveExtraCoinCount(BCcDataId aExtraLotteryTicketDefinitionId, BCcDataId aSalesmanId);

	/**
	 * Resolves sum of extra coins
	 *
	 * @param aLotterySaleEvaluationGroupId Identifier of lottery sale evaluation group
	 * @param aSalesmanIdCollection the collection of salesman ids
	 * @return sum of extra coins
	 */
	Integer resolveExtraCoinTotalCount(BCcDataId aLotterySaleEvaluationGroupId, Collection<BCcDataId> aSalesmanIdCollection);

	/**
	 * Resolves sum of extra lottery tickets
	 *
	 * @param aLotterySaleEvaluationGroupId Identifier of lottery sale evaluation group
	 * @param aSalesmanIdCollection the collection of salesman ids
	 * @return sum of extra lottery tickets
	 */
	Integer resolveExtraLotteryTicketTotalCount(BCcDataId aLotterySaleEvaluationGroupId, Collection<BCcDataId> aSalesmanIdCollection);

	/**
	 * Gets the lottery draw
	 *
	 * @param aLotteryDrawId the identifier of the lottery draw
	 * @param aLockMode the lock mode
	 * @return the lottery draw
	 */
	BCcLotteryDrawEO getLotteryDraw(BCcDataId aLotteryDrawId, LockMode aLockMode);

	/**
	 * Inserts the lottery draw
	 *
	 * @param aLotteryDrawEO the lottery draw
	 * @return the lottery draw
	 */
	BCcLotteryDrawEO insertLotteryDraw(BCcLotteryDrawEO aLotteryDrawEO);

	/**
	 * Deletes the lottery draw
	 *
	 * @param aLotteryDrawEO the lottery draw
	 */
	void deleteLotteryDraw(BCcLotteryDrawEO aLotteryDrawEO);

	/**
	 * Resolves lottery draw records
	 *
	 * @param aLotteryPeriodId Identifier of lottery period
	 * @param aLotteryPrizeCategoryId Identifier of lottery prize category
	 * @param aLotteryPrizeId Identifier of lottery prize
	 * @param aSalesmanIdCollection The salesman id collection
	 * @param aDrawStates Array of accepted draw states
	 * @param aOrderByDrawDate Indicates whether the list is sorted according to the draw date
	 * @param aStartIndex Index of the start record
	 * @param aRecordCount Number of maximum records
	 * @return lottery draw records
	 */
	List<BCcLotteryDrawEO> resolveLotteryDrawList(
			BCcDataId aLotteryPeriodId,
			BCcDataId aLotteryPrizeCategoryId,
			BCcDataId aLotteryPrizeId,
			Collection<BCcDataId> aSalesmanIdCollection,
			BCnLotteryDrawState[] aDrawStates,
			boolean aOrderByDrawDate,
			Integer aStartIndex,
			Integer aRecordCount);

	/**
	 * Gets lottery draw count
	 *
	 * @param aLotteryPeriodId Identifier of lottery period
	 * @param aLotteryPrizeCategoryId Identifier of lottery prize category
	 * @param aLotteryPrizeId Identifier of lottery prize
	 * @param aSalesmanIdCollection The salesman id collection
	 * @param aDrawStates Array of accepted draw states
	 * @param aStartDrawDate Start draw date filter
	 * @param aEndDrawDate End draw date filter
	 * @return lottery draw count
	 */
	Long getLotteryDrawCount(
			BCcDataId aLotteryPeriodId,
			BCcDataId aLotteryPrizeCategoryId,
			BCcDataId aLotteryPrizeId,
			Collection<BCcDataId> aSalesmanIdCollection,
			BCnLotteryDrawState[] aDrawStates,
			Date aStartDrawDate,
			Date aEndDrawDate);

	/**
	 * Gets list of salesman ids
	 *
	 * @param aLotteryPeriodId Identifier of the lottery period
	 * @param aNoPrize Indicates whether the draw with or without prize is considered
	 * @param aDrawStates draw state
	 * @param aDrawStartDate draw date
	 * @param aDrawEndDate draw date
	 * @return the list of salesman ids
	 */
	List<BCcDataId> getLotteryDrawSalesmanIdList(
			BCcDataId aLotteryPeriodId,
			Boolean aNoPrize,
			BCnLotteryDrawState[] aDrawStates,
			Date aDrawStartDate,
			Date aDrawEndDate);

	/**
	 * Resolves number of used coin.
	 *
	 * @param aLotteryId Identifier of the lottery
	 * @param aExcludedSalesmanIdCollection excluded salesmen
	 * @param aDrawStartDate Start draw date filter
	 * @param aDrawEndDate End draw date filter
	 * @return number of used coin.
	 */
	Integer getUsedCoinCount(
			BCcDataId aLotteryId,
			Collection<BCcDataId> aExcludedSalesmanIdCollection,
			Date aDrawStartDate,
			Date aDrawEndDate);

	/**
	 * Resolves map with numbers of used coin. <code>true</code> key represents extra coins,
	 * <code>false</code> key represents standard coins
	 *
	 * @param aLotteryId Identifier of the lottery
	 * @param aSalesmanIdCollection Salesman id collection
	 * @param aStartDrawDate Start draw date filter
	 * @param aEndDrawDate End draw date filter
	 * @return map with numbers of used coins
	 */
	Map<Boolean, Integer> resolveUsedCoinCountMap(
			BCcDataId aLotteryId,
			Collection<BCcDataId> aSalesmanIdCollection,
			Date aStartDrawDate,
			Date aEndDrawDate);

	/**
	 * Resolves salesman used coin count map
	 *
	 * @param aLotteryId Identifier of the lottery
	 * @return map with used coins for salesman
	 */
	Map<BCcDataId, Integer> resolveSalesmanUsedCoinCountMap(
			BCcDataId aLotteryId);

	/**
	 * Resolves map with numbers of used lottery tickets. <code>true</code> key represents extra
	 * lottery tickets, <code>false</code> key represents standard tickets
	 *
	 * @param aLotteryId Identifier of the lottery
	 * @param aSalesmanIdCollection Salesman id collection
	 * @param aStartDrawDate Start draw date filter
	 * @param aEndDrawDate End draw date filter
	 * @return map with numbers of used lottery tickets
	 */
	Map<Boolean, Integer> resolveUsedLotteryTicketCountMap(
			BCcDataId aLotteryId,
			Collection<BCcDataId> aSalesmanIdCollection,
			Date aStartDrawDate,
			Date aEndDrawDate);

	/**
	 * Resolves the last (maximum) lottery draw sort order
	 *
	 * @param aLotteryPeriodId Identifier of the lottery period
	 * @return maximum sort order
	 */
	Integer resolveLastLotteryDrawSortOrder(BCcDataId aLotteryPeriodId);

	/**
	 * Finds the lottery draw strategy
	 *
	 * @param aLotteryId the identifier of the lottery
	 * @param aSalesmanId the identifier of the salesman
	 * @return the lottery draw strategy
	 */
	BCcLotteryDrawStrategyEO findLotteryDrawStrategy(BCcDataId aLotteryId, BCcDataId aSalesmanId);

	/**
	 * Gets lottery prize category
	 *
	 * @param aLotteryPrizeCategoryId Identifier of the lottery prize category
	 * @param aLockMode lock mode
	 * @return prize category
	 */
	BCcLotteryPrizeCategoryEO getLotteryPrizeCategory(BCcDataId aLotteryPrizeCategoryId, LockMode aLockMode);

	/**
	 * inserts lottery prize category EO
	 *
	 * @param aLotteryPrizeCategoryEO lottery prize category
	 * @return inserted lottery prize category
	 */
	BCcLotteryPrizeCategoryEO insertLotteryPrizeCategory(BCcLotteryPrizeCategoryEO aLotteryPrizeCategoryEO);

	/**
	 * Deletes lottery prize category
	 *
	 * @param aLotteryPrizeCategoryEO lottery prize category
	 */
	void deleteLotteryPrizeCategory(BCcLotteryPrizeCategoryEO aLotteryPrizeCategoryEO);

	/**
	 * Gets lottery prize category list
	 *
	 * @param aIsExtraDrawPrize is extra draw prize
	 * @param aSalesmanIdCollection the salesman id collection
	 * @return prize category list
	 */
	List<BCcLotteryPrizeCategoryEO> getLotteryPrizeCategoryList(Boolean aIsExtraDrawPrize, Collection<BCcDataId> aSalesmanIdCollection);

	/**
	 * Resolves map with lottery prize category and its number of records
	 *
	 * @param aLotteryPeriodId Identifier of the lottery period
	 * @param aSalesmanIdCollection Salesman id collection
	 * @param aSalesmanType the salesman type
	 * @param aDrawStates Array of accepted draw states
	 * @param aDrawStartDate draw star date
	 * @param aDrawEndDate draw end date
	 * @param aExtraDrawPrize extra draw prize
	 * @return map with lottery prize category and its number of records
	 */
	Map<BCcDataId, Integer> resolveLotteryPrizeCategoryCountMap(
			BCcDataId aLotteryPeriodId,
			Collection<BCcDataId> aSalesmanIdCollection,
			BCnSalesmanType aSalesmanType,
			BCnLotteryDrawState[] aDrawStates,
			Date aDrawStartDate,
			Date aDrawEndDate,
			Boolean aExtraDrawPrize);

	/**
	 * Gets the lottery prize
	 *
	 * @param aLotteryPrizeId the identifier of the lottery prize
	 * @param aLockMode the lock mode
	 * @return the lottery prize
	 */
	BCcLotteryPrizeEO getLotteryPrize(BCcDataId aLotteryPrizeId, LockMode aLockMode);

	/**
	 * Inserts lottery prize
	 *
	 * @param aLotteryPrizeEO lottery prize
	 * @return lottery prize
	 */
	BCcLotteryPrizeEO insertLotteryPrize(BCcLotteryPrizeEO aLotteryPrizeEO);

	/**
	 * Resolves number of no prizes
	 *
	 * @param aLotteryPeriodId Identifier of the lottery period
	 * @param aSalesmanIdCollection Salesman id collection
	 * @param aDrawStates Array of accepted draw states
	 * @return number of no prizes
	 */
	Integer resolveLotteryNoPrizeCount(
			BCcDataId aLotteryPeriodId,
			Collection<BCcDataId> aSalesmanIdCollection,
			BCnLotteryDrawState[] aDrawStates);

	/**
	 * Resolves number of won prizes
	 *
	 * @param aLotteryPeriodId Identifier of the lottery period
	 * @param aSalesmanIdCollection Salesman id collection
	 * @param aDrawStates Array of accepted draw states
	 * @param aDrawStartDate draw star date
	 * @param aDrawEndDate draw end date
	 * @param aExtraDrawPrize extra draw prize
	 * @return number of won prizes
	 */
	Integer resolveLotteryWonPrizeCount(
			BCcDataId aLotteryPeriodId,
			Collection<BCcDataId> aSalesmanIdCollection,
			BCnLotteryDrawState[] aDrawStates,
			Date aDrawStartDate,
			Date aDrawEndDate,
			Boolean aExtraDrawPrize);

	/**
	 * Resolves map with lottery prize and its number of records
	 *
	 * @param aLotteryPeriodId Identifier of the lottery period
	 * @param aLotteryPrizeCategoryId Identifier of the lottery prize category
	 * @param aSalesmanId Identifier of the salesman
	 * @param aDrawStates Array of accepted draw states
	 * @return map with lottery prize category and its number of records
	 */
	Map<BCcDataId, Integer> resolveLotteryPrizeCountMap(
			BCcDataId aLotteryPeriodId,
			BCcDataId aLotteryPrizeCategoryId,
			BCcDataId aSalesmanId,
			BCnLotteryDrawState[] aDrawStates);

	/**
	 * Gets lottery prize total count of a given lottery period
	 *
	 * @param aLotteryPeriodId Identifier of the lottery period
	 * @return won prize count
	 */
	Integer getLotteryPrizeTotalCount(BCcDataId aLotteryPeriodId);

	/**
	 * Gets lottery prize parameter definition
	 *
	 * @param aLotteryPrizeParameterDefinitionId identifier of the lottery prize parameter definition
	 * @param aLockMode lock mode
	 * @return lottery prize parameter definition
	 */
	BCcLotteryPrizeParameterDefinitionEO getLotteryPrizeParameterDefinition(
			BCcDataId aLotteryPrizeParameterDefinitionId,
			LockMode aLockMode);

	/**
	 * Inserts lottery prize parameter definition
	 *
	 * @param aLotteryPrizeParameterDefinitionEO lottery prize parameter definition
	 * @return inserted lottery prize parameter definition
	 */
	BCcLotteryPrizeParameterDefinitionEO insertLotteryPrizeParameterDefinition(BCcLotteryPrizeParameterDefinitionEO aLotteryPrizeParameterDefinitionEO);

	/**
	 * Deletes lottery prize parameter definition
	 *
	 * @param aLotteryPrizeParameterDefinitionEO lottery prize parameter definition
	 */
	void deleteLotteryPrizeParameterDefinition(BCcLotteryPrizeParameterDefinitionEO aLotteryPrizeParameterDefinitionEO);

	/**
	 * Resolves whether the lottery prize parameter definition is referenced or not
	 *
	 * @param aLotteryPrizeParameterDefinitionId Identifier of the lottery prize parameter definition
	 * @return lottery prize parameter definition is referenced
	 */
	boolean resolveIsLotteryPrizeParameterDefinitionReferenced(BCcDataId aLotteryPrizeParameterDefinitionId);

	/**
	 * Gets lottery prize parameter definition option
	 *
	 * @param aLotteryPrizeParameterDefinitionOptionId identifier of the lottery prize parameter definition option
	 * @param aLockMode lock mode lock mode
	 * @return lottery prize parameter definition option
	 */
	BCcLotteryPrizeParameterDefinitionOptionEO getLotteryPrizeParameterDefinitionOption(
			BCcDataId aLotteryPrizeParameterDefinitionOptionId,
			LockMode aLockMode);

	/**
	 * Inserts lottery prize parameter definition option
	 *
	 * @param aLotteryPrizeParameterDefinitionOptionEO lottery prize parameter definition option
	 * @return lottery prize parameter definition option
	 */
	BCcLotteryPrizeParameterDefinitionOptionEO insertLotteryPrizeParameterDefinitionOption(BCcLotteryPrizeParameterDefinitionOptionEO aLotteryPrizeParameterDefinitionOptionEO);

	/**
	 * Deletes lottery prize definition option
	 *
	 * @param aLotteryPrizeParameterDefinitionOptionEO lottery prize parameter definition option
	 */
	void deleteLotteryPrizeParameterDefinitionOption(BCcLotteryPrizeParameterDefinitionOptionEO aLotteryPrizeParameterDefinitionOptionEO);

	/**
	 * Inserts lottery prize parameter value
	 *
	 * @param aLotteryPrizeParameterValueEO lottery prize parameter value
	 * @return inserted  lottery prize parameter value
	 */
	BCcLotteryPrizeParameterValueEO insertLotteryPrizeParameterValue(BCcLotteryPrizeParameterValueEO aLotteryPrizeParameterValueEO);

	/**
	 * Deletes lottery prize parameter value
	 *
	 * @param aLotteryPrizeParameterValueEO lottery prize parameter value
	 */
	void deleteLotteryPrizeParameterValue(BCcLotteryPrizeParameterValueEO aLotteryPrizeParameterValueEO);

	/**
	 * Gets lottery restriction
	 *
	 * @param aLotteryRestrictionId identifier of the lottery restriction
	 * @param aLockMode lock mode
	 * @return lottery restriction
	 */
	BCcLotteryRestrictionEO getLotteryRestriction(BCcDataId aLotteryRestrictionId, LockMode aLockMode);

	/**
	 * Inserts lottery restriction
	 *
	 * @param aLotteryRestrictionEO lottery restriction
	 * @return inserted lottery restriction
	 */
	BCcLotteryRestrictionEO insertLotteryRestriction(BCcLotteryRestrictionEO aLotteryRestrictionEO);

	/**
	 * Deletes lottery restriction
	 *
	 * @param aLotteryRestrictionEO lottery restriction
	 */
	void deleteLotteryRestriction(BCcLotteryRestrictionEO aLotteryRestrictionEO);

	/**
	 * Gets lottery restriction list
	 *
	 * @param aLotteryId the identifier of the lottery
	 * @param aSalesmanId the identifier of the salesman
	 * @param aLotteryPeriodId the identifier of the lottery period
	 * @param aLotteryPrizeCategoryId the identifier of the prize category
	 * @param aLotteryRestrictionType the restriction type
	 * @param aLotteryRestrictionMode the restriction mode
	 * @return lottery restriction list
	 */
	List<BCcLotteryRestrictionEO> getLotteryRestrictionList(
			BCcDataId aLotteryId,
			BCcDataId aSalesmanId,
			BCcDataId aLotteryPeriodId,
			BCcDataId aLotteryPrizeCategoryId,
			BCnLotteryRestrictionType aLotteryRestrictionType,
			BCnLotteryRestrictionMode aLotteryRestrictionMode);
}
