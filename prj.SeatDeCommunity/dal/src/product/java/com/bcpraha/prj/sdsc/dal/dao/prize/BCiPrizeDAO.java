package com.bcpraha.prj.sdsc.dal.dao.prize;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import java.util.Set;

import org.hibernate.LockMode;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnPrizeRefusalDeadlineNotificationType;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnPrizeState;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnPrizeType;
import com.bcpraha.prj.sdsc.bl.common.to.common.BCiRecordPositionInResultSetOTO;
import com.bcpraha.prj.sdsc.bl.common.to.prize.BCiAcceptedPrizeItemOTO;
import com.bcpraha.prj.sdsc.bl.common.to.prize.BCiNewPrizeItemOTO;
import com.bcpraha.prj.sdsc.bl.common.to.prize.BCiPrizeItemOTO;
import com.bcpraha.prj.sdsc.bl.common.to.prize.BCiRefusedPrizeItemOTO;
import com.bcpraha.prj.sdsc.dal.dao.common.BCiCommonDAO;
import com.bcpraha.prj.sdsc.dal.eo.prize.BCcPrizeDefinitionEO;
import com.bcpraha.prj.sdsc.dal.eo.prize.BCcPrizeDocumentEO;
import com.bcpraha.prj.sdsc.dal.eo.prize.BCcPrizeEO;
import com.bcpraha.prj.sdsc.dal.eo.prize.BCcPrizeNotificationEO;

/**
 * <p>
 * Title: {@link BCiPrizeDAO}
 * </p>
 * <p>
 * Description: The club prize DAO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 1527 $
 * @date 29.11.2018 13:15:21
 */
public interface BCiPrizeDAO extends BCiCommonDAO {

	/**
	 * Gets prize definition
	 *
	 * @param aPrizeDefinitionId the identifier of the prize definition
	 * @param aLockMode the lock mode
	 * @return prize definition
	 */
	BCcPrizeDefinitionEO getPrizeDefinition(BCcDataId aPrizeDefinitionId, LockMode aLockMode);

	/**
	 * Finds prize definition
	 *
	 * @param aDepartmentId department id
	 * @param aYear the year
	 * @param aPrizeCode the prize code
	 * @return prize definition
	 */
	BCcPrizeDefinitionEO findPrizeDefinition(BCcDataId aDepartmentId, Integer aYear, String aPrizeCode);

	/**
	 * Finds prize definition
	 *
	 * @param aLotteryPrizeId the identifier of the lottery prize
	 * @return prize definition
	 */
	BCcPrizeDefinitionEO findPrizeDefinitionByLotteryPrize(BCcDataId aLotteryPrizeId);

	/**
	 * Finds prize definition
	 *
	 * @param aTrophySaleEvaluationGroupId trophy sale evaluation group id
	 * @return prize definition
	 */
	BCcPrizeDefinitionEO findPrizeDefinitionByTrophySaleEvaluationGroupId(BCcDataId aTrophySaleEvaluationGroupId);

	/**
	 * Finds the prize definition
	 *
	 * @param aYear the year
	 * @param aPrizeName the prize name
	 * @param aPrizeType prize type
	 * @return prize definition
	 */
	BCcPrizeDefinitionEO findPrizeDefinition(
			Integer aYear,
			String aPrizeName,
			BCnPrizeType aPrizeType);

	/**
	 * Inserts prize definition
	 *
	 * @param aPrizeDefinitionEO the prize definition
	 * @return inserted prize definition
	 */
	BCcPrizeDefinitionEO insertPrizeDefinition(BCcPrizeDefinitionEO aPrizeDefinitionEO);

	/**
	 * @param aPrizeDefinitionEO the prize definition
	 */
	void deletePrizeDefinition(BCcPrizeDefinitionEO aPrizeDefinitionEO);

	/**
	 * Gets the list of the club prizes for the particular year
	 *
	 * @param aYear the year
	 * @return the list of the club prizes
	 */
	List<BCcPrizeDefinitionEO> getPrizeDefinitionList(Integer aYear);

	/**
	 * Finds the prize
	 *
	 * @param aPrizeDefinitionId the identifier of the prize definition
	 * @param aSalesmanId the identifier of the salesman
	 * @return found "winner" record or null
	 */
	BCcPrizeEO findPrize(BCcDataId aPrizeDefinitionId, BCcDataId aSalesmanId);

	/**
	 * Gets prize
	 *
	 * @param aPrizeId the identifier of the prize
	 * @param aLockMode the lock mode
	 * @return prize
	 */
	BCcPrizeEO getPrize(BCcDataId aPrizeId, LockMode aLockMode);

	/**
	 * Inserts prize
	 *
	 * @param aPrizeEO the prize
	 * @return inserted prize
	 */
	BCcPrizeEO insertPrize(BCcPrizeEO aPrizeEO);

	/**
	 * Deletes prize
	 *
	 * @param aPrizeEO the prize
	 */
	void deletePrize(BCcPrizeEO aPrizeEO);

	/**
	 * Gets prize list
	 *
	 * @param aDepartmentId department id
	 * @param aSalesmanIdSet the set of salesman ids
	 * @param aPrizeDefinitionId the identifier of the prize definition
	 * @param aPrizeState prize state
	 * @param aTaxPaidBySeat is tax paid
	 * @param aPrizeAvailableAtStartDate prize available at start date
	 * @param aPrizeAvailableAtEndDate prize available at end date
	 * @return prize list
	 */
	List<BCcPrizeEO> getPrizeList(
			BCcDataId aDepartmentId, Set<BCcDataId> aSalesmanIdSet,
			BCcDataId aPrizeDefinitionId,
			BCnPrizeState aPrizeState,
			Boolean aTaxPaidBySeat,
			Date aPrizeAvailableAtStartDate,
			Date aPrizeAvailableAtEndDate);

	/**
	 * Gets prize list
	 *
	 * @param aPrizeState prize state
	 * @param aRefusalDeadlineStartDate refusal deadline start date
	 * @param aRefusalDeadlineEndDate refusal deadline end date
	 * @return prize list
	 */
	List<BCcPrizeEO> getPrizeList(
			BCnPrizeState aPrizeState,
			Date aRefusalDeadlineStartDate,
			Date aRefusalDeadlineEndDate);

	/**
	 * Gets prize count
	 *
	 * @param aDepartmentId department id
	 * @param aSalesmanId the identifier of the salesman
	 * @param aLotteryPrizeCategoryId the identifier of the lottery prize category
	 * @param aPrizeState prize state
	 * @return prize count
	 */
	Long getPrizeCount(
			BCcDataId aDepartmentId,
			BCcDataId aSalesmanId,
			BCcDataId aLotteryPrizeCategoryId,
			BCnPrizeState aPrizeState);

	/**
	 * Gets prize count
	 *
	 * @param aOriginalPrizeId the identifier of the original prize
	 * @param aTrophyEvaluationId the identifier of the trophy evaluation
	 * @return prize count
	 */
	Long getPrizeCount(BCcDataId aOriginalPrizeId, BCcDataId aTrophyEvaluationId);

	/**
	 * Gets the list of new prize
	 *
	 * @param aDepartmentId department id
	 * @param aSalesmanIdSet the set of salesman ids
	 * @param aYear the year
	 * @param aDataFilter data filter
	 * @return new prize item list
	 */
	List<BCiNewPrizeItemOTO> getNewPrizeItemList(
			BCcDataId aDepartmentId,
			Set<BCcDataId> aSalesmanIdSet,
			Integer aYear,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Gets new prize count
	 *
	 * @param aDepartmentId department id
	 * @param aSalesmanIdSet the set of salesman ids
	 * @param aYear the year
	 * @param aDataFilter data filter
	 * @return new prize count
	 */
	Long getNewPrizeItemCount(
			BCcDataId aDepartmentId,
			Set<BCcDataId> aSalesmanIdSet,
			Integer aYear,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Gets the list of accepted prize
	 *
	 * @param aDepartmentId department id
	 * @param aSalesmanIdSet the set of salesman ids
	 * @param aYear the year
	 * @param aDataFilter data filter
	 * @return list of accepted prize
	 */
	List<BCiAcceptedPrizeItemOTO> getAcceptedPrizeItemList(
			BCcDataId aDepartmentId,
			Set<BCcDataId> aSalesmanIdSet,
			Integer aYear,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Gets accepted prize count
	 *
	 * @param aDepartmentId department id
	 * @param aSalesmanIdSet the set of salesman ids
	 * @param aYear the year
	 * @param aDataFilter data filter
	 * @return accepted prize count
	 */
	Long getAcceptedPrizeCount(
			BCcDataId aDepartmentId,
			Set<BCcDataId> aSalesmanIdSet,
			Integer aYear,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Gets prize available year list
	 *
	 * @param aDepartmentId the department id
	 * @param aSalesmanIdSet the set of salesman ids
	 * @return prize available year list
	 */
	List<Integer> getAcceptedPrizeAvailableYearList(BCcDataId aDepartmentId, Set<BCcDataId> aSalesmanIdSet);

	/**
	 * Gets prize total price
	 *
	 * @param aDepartmentId department id
	 * @param aSalesmanIdSet the set of salesman ids
	 * @param aYear the year
	 * @param aTaxPaidBySeat is tax paid
	 * @return total price
	 */
	BigDecimal getAcceptedPrizeTotalPrice(
			BCcDataId aDepartmentId,
			Set<BCcDataId> aSalesmanIdSet,
			Integer aYear,
			Boolean aTaxPaidBySeat);

	/**
	 * Gets the list of refused prize items
	 *
	 * @param aDepartmentId department id
	 * @param aSalesmanIdSet the set of salesman ids
	 * @param aYear the year
	 * @param aDataFilter data filter
	 * @return list of refused prize
	 */
	List<BCiRefusedPrizeItemOTO> getRefusedPrizeItemList(
			BCcDataId aDepartmentId,
			Set<BCcDataId> aSalesmanIdSet,
			Integer aYear,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Gets refused prize count
	 *
	 * @param aDepartmentId department id
	 * @param aSalesmanIdSet the set of salesman ids
	 * @param aYear the year
	 * @param aDataFilter data filter
	 * @return refused prize count
	 */
	Long getRefusedPrizeCount(
			BCcDataId aDepartmentId,
			Set<BCcDataId> aSalesmanIdSet,
			Integer aYear,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Gets the prize list
	 *
	 * @param aDepartmentId department id
	 * @param aSalesmanIdSet the set of salesman ids
	 * @param aYear the year
	 * @param aActive active flag
	 * @param aDataFilter data filter
	 * @return prize list
	 */
	List<BCiPrizeItemOTO> getPrizeItemList(
			BCcDataId aDepartmentId,
			Set<BCcDataId> aSalesmanIdSet,
			Integer aYear,
			Boolean aActive,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Gets prize count
	 *
	 * @param aDepartmentId department id
	 * @param aSalesmanIdSet the set of salesman ids
	 * @param aYear the year
	 * @param aActive active flag
	 * @param aDataFilter data filter
	 * @return prize count
	 */
	Long getPrizeCount(
			BCcDataId aDepartmentId,
			Set<BCcDataId> aSalesmanIdSet,
			Integer aYear,
			Boolean aActive,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Gets prize position by filter
	 *
	 * @param aDepartmentId department id
	 * @param aPrizeId the identifier of the prize
	 * @param aSalesmanIdSet the set of salesman ids
	 * @param aYear the year
	 * @param aActive active
	 * @param aDataFilter data filter
	 * @return prize position
	 */
	BCiRecordPositionInResultSetOTO getPrizePositionByFilter(
			BCcDataId aDepartmentId,
			BCcDataId aPrizeId,
			Set<BCcDataId> aSalesmanIdSet,
			Integer aYear,
			Boolean aActive,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Inserts Prize document.
	 *
	 * @param aPrizeDocumentEO prize document
	 * @return inserted prize document EO
	 */
	BCcPrizeDocumentEO insertPrizeDocument(BCcPrizeDocumentEO aPrizeDocumentEO);

	/**
	 * Deletes the prize document
	 *
	 * @param aPrizeDocumentEO the prize document
	 */
	void deletePrizeDocument(BCcPrizeDocumentEO aPrizeDocumentEO);

	/**
	 * Gets prize notification
	 *
	 * @param aPrizeNotificationId the identifier of the prize notification
	 * @param aLockMode the lock mode
	 * @return prize notification
	 */
	BCcPrizeNotificationEO getPrizeNotification(BCcDataId aPrizeNotificationId, LockMode aLockMode);

	/**
	 * Gets prize notification count
	 *
	 * @param aPrizeId the identifier of the prize
	 * @param aPrizeRefusalDeadlineNotificationType prize refusal deadline notification type
	 * @return year list
	 */
	Long getPrizeNotificationCount(BCcDataId aPrizeId, BCnPrizeRefusalDeadlineNotificationType aPrizeRefusalDeadlineNotificationType);

	/**
	 * Inserts prize notification
	 *
	 * @param aPrizeNotificationEO the prize notification
	 * @return inserted prize notification
	 */
	BCcPrizeNotificationEO insertPrizeNotification(BCcPrizeNotificationEO aPrizeNotificationEO);

	/**
	 * @param aPrizeNotificationEO the prize notification
	 */
	void deletePrizeNotification(BCcPrizeNotificationEO aPrizeNotificationEO);

}
