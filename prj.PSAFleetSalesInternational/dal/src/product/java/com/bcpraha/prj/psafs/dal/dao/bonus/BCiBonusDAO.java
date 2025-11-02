package com.bcpraha.prj.psafs.dal.dao.bonus;

import java.util.Collection;
import java.util.Date;
import java.util.List;

import org.hibernate.LockMode;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.util.datatype.BCcDateRange;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusExclusionConditionType;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusRecipientType;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusSalesEvaluationType;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusState;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusType;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnReferenceDateType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolLevel;
import com.bcpraha.prj.psafs.bl.common.sales.BCnSalesType;
import com.bcpraha.prj.psafs.bl.common.system.BCiMarketMandantCondition;
import com.bcpraha.prj.psafs.bl.common.to.bonus.BCiBonusItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.bonus.BCiBonusPaymentExportSelectionItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.bonus.BCiBonusPaymentItemOTO;
import com.bcpraha.prj.psafs.dal.dao.common.BCiCommonDAO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcBonusCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcBonusCarUtilizationExclusionEO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcBonusCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcBonusEO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcBonusExcludedCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcBonusExcludedCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcBonusExclusionEO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcBonusLevelEO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcBonusNumberSequenceEO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcBonusPaymentEO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcBonusPaymentTransactionEO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcBonusProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcBonusSaleEvaluationEO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcExternalBonusCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcExternalBonusCarModelLogEO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcExternalBonusEO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcExternalBonusExcludedCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcExternalBonusExcludedCustomerLogEO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcExternalBonusLogEO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcExternalBonusPaymentEO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcExternalBonusPaymentLogEO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcExternalBonusProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcExternalBonusProtocolLogEO;

/**
 * <p>
 * Title: {@link BCiBonusDAO}
 * </p>
 * <p>
 * Description: Bonus DAO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 7/2/2021 9:38 AM
 */
public interface BCiBonusDAO extends BCiCommonDAO {

	/* Bonus */

	/**
	 * Gets bonus
	 *
	 * @param aBonusId Identifier of the bonus
	 * @param aLockMode Lock mode
	 * @return bonus
	 */
	BCcBonusEO getBonus(BCcDataId aBonusId, LockMode aLockMode);

	/**
	 * Inserts new bonus
	 *
	 * @param aBonusEO Bonus EO
	 * @return reloaded bonus
	 */
	BCcBonusEO insertBonus(BCcBonusEO aBonusEO);

	/**
	 * Deletes the bonus
	 *
	 * @param aBonusEO Bonus EO
	 */
	void deleteBonus(BCcBonusEO aBonusEO);

	/**
	 * Gets bonus ID list.
	 *
	 * @param aBonusStates Array of bonus states
	 * @param aProtocolId protocol id
	 * @param aIncludeTripartiteProtocolBonuses include tripartite protocols bonuses
	 * @param aApplyReferenceDateCondition apply reference date condition
	 * @param aOrderDate order date
	 * @param aDeliveryDate delivery date
	 * @param aRegistrationDate registration date
	 * @param aSaleIdCollection sale id collection for which bonus sale evaluation exists
	 * @param aMinimalBonusId Minimal bonus ID
	 * @param aRecordCount record count
	 * @return list of bonus IDs
	 */
	List<BCcDataId> getBonusIdList(
			BCnBonusState[] aBonusStates,
			BCcDataId aProtocolId,
			Boolean aIncludeTripartiteProtocolBonuses,
			Boolean aApplyReferenceDateCondition,
			Date aOrderDate,
			Date aDeliveryDate,
			Date aRegistrationDate,
			Collection<BCcDataId> aSaleIdCollection,
			BCcDataId aMinimalBonusId,
			Integer aRecordCount);

	/**
	 * Bonus list
	 *
	 * @param aMarketMandantCondition market mandant condition
	 * @param aMarketMandantId identifier of the market mandant
	 * @param aCustomerRecipientIdCollection customer id collection
	 * @param aProtocolId protocol id
	 * @param aIncludeTripartiteProtocolBonuses include tripartite protocol bonuses
	 * @param aValidSinceDateRange valid since start date
	 * @param aValidUntilDateRange valid until start date
	 * @param aBonusStates bonus states
	 * @param aBonusRecipientTypeCollection bonus recipient type collection
	 * @param aBonusType bonus type
	 * @param aReferenceDateType reference date type
	 * @return bonus list
	 */
	List<BCcBonusEO> getBonusList(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCcDataId aMarketMandantId,
			Collection<BCcDataId> aCustomerRecipientIdCollection,
			BCcDataId aProtocolId,
			Boolean aIncludeTripartiteProtocolBonuses,
			BCcDateRange aValidSinceDateRange,
			BCcDateRange aValidUntilDateRange,
			BCnBonusState[] aBonusStates,
			Collection<BCnBonusRecipientType> aBonusRecipientTypeCollection,
			BCnBonusType aBonusType,
			BCnReferenceDateType aReferenceDateType);

	/**
	 * Gets Bonus Item List
	 *
	 * @param aCustomerId Identifier of the customer
	 * @param aMarketMandantCondition market mandant condition
	 * @param aDataFilter data filter
	 * @return bonus item list
	 */
	List<BCiBonusItemOTO> getBonusItemList(
			BCcDataId aCustomerId,
			BCiMarketMandantCondition aMarketMandantCondition,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Gets Bonus Item Count
	 *
	 * @param aCustomerId Identifier of the customer
	 * @param aMarketMandantCondition market mandant condition
	 * @param aDataFilter data filter
	 * @return bonus item count
	 */
	Long getBonusItemCount(BCcDataId aCustomerId, BCiMarketMandantCondition aMarketMandantCondition, BCiDataFilterITO<?> aDataFilter);

	/**
	 * Finds bonus number sequence for the market mandant.
	 *
	 * @param aMarketMandantId Identifier of the market mandant
	 * @param aYear year
	 * @return bonus number sequence
	 */
	BCcBonusNumberSequenceEO findOrCreateBonusNumberSequence(BCcDataId aMarketMandantId, Integer aYear);

	/* Bonus customer */

	/**
	 * Inserts new bonus customer
	 *
	 * @param aBonusCustomerEO Bonus customer EO
	 * @return reloaded bonus customer
	 */
	BCcBonusCustomerEO insertBonusCustomer(BCcBonusCustomerEO aBonusCustomerEO);

	/**
	 * Deletes bonus customer
	 *
	 * @param aBonusCustomerEO EO to be deleted
	 */
	void deleteBonusCustomer(BCcBonusCustomerEO aBonusCustomerEO);

	/**
	 * Inserts bonus protocol
	 *
	 * @param aBonusProtocolEO EO to be inserted
	 * @return reloaded EO
	 */
	BCcBonusProtocolEO insertBonusProtocol(BCcBonusProtocolEO aBonusProtocolEO);

	/**
	 * Deletes bonus protocol
	 *
	 * @param aBonusProtocolEO EO to be deleted
	 */
	void deleteBonusProtocol(BCcBonusProtocolEO aBonusProtocolEO);

	/* Bonus level */

	/**
	 * Inserts new bonus level
	 *
	 * @param aBonusLevelEO Bonus Level EO
	 * @return reloaded bonus level
	 */
	BCcBonusLevelEO insertBonusLevel(BCcBonusLevelEO aBonusLevelEO);

	/**
	 * Deletes the bonus level
	 *
	 * @param aBonusLevelEO Bonus Level EO
	 */
	void deleteBonusLevel(BCcBonusLevelEO aBonusLevelEO);

	/* Bonus car model */

	/**
	 * @param aBonusCarModelId bonus car model id
	 * @param aLockMode lock mode
	 * @return bonus car model
	 */
	BCcBonusCarModelEO getBonusCarModel(BCcDataId aBonusCarModelId, LockMode aLockMode);

	/**
	 * Inserts new bonus car model
	 *
	 * @param aBonusCarModelEO Bonus Car Model EO
	 * @return reloaded bonus car model
	 */
	BCcBonusCarModelEO insertBonusCarModel(BCcBonusCarModelEO aBonusCarModelEO);

	/**
	 * Deletes bonus car model
	 *
	 * @param aBonusCarModelEO Bonus Car Model EO
	 */
	void deleteBonusCarModel(BCcBonusCarModelEO aBonusCarModelEO);




	/* Bonus exclusions */

	/**
	 * Inserts new bonus exclusion
	 *
	 * @param aBonusExclusionEO Bonus exclusion EO
	 * @return reloaded EO
	 */
	BCcBonusExclusionEO insertBonusExclusion(BCcBonusExclusionEO aBonusExclusionEO);

	/**
	 * Deletes bonus exclusion
	 *
	 * @param aBonusExclusionEO EO to be deleted
	 */
	void deleteBonusExclusion(BCcBonusExclusionEO aBonusExclusionEO);

	/**
	 * Gets bonus car utilization exclusion
	 *
	 * @param aBonusExclusionId the bonus exclusion id
	 * @param aLockMode the lock mode
	 * @return bonus car utilization exclusion
	 */
	BCcBonusCarUtilizationExclusionEO getBonusCarUtilizationExclusion(BCcDataId aBonusExclusionId, LockMode aLockMode);

	/**
	 * Inserts new bonus car utilization exclusion
	 *
	 * @param aBonusCarUtilizationExclusionEO Bonus car utilization exclusion EO
	 * @return reloaded EO
	 */
	BCcBonusCarUtilizationExclusionEO insertBonusCarUtilizationExclusion(BCcBonusCarUtilizationExclusionEO aBonusCarUtilizationExclusionEO);

	/**
	 * Deletes bonus car utilization exclusion
	 *
	 * @param aBonusCarUtilizationExclusionEO EO to be deleted
	 */
	void deleteBonusCarUtilizationExclusion(BCcBonusCarUtilizationExclusionEO aBonusCarUtilizationExclusionEO);

	/* Bonus excluded customer */

	/**
	 * Finds bonus excluded customer
	 *
	 * @param aBonusId Identifier of the bonus
	 * @param aCustomerId Identifier of the excluded customer
	 * @param aBonusExclusionConditionType bonus exclusion condition type
	 * @return bonus excluded customer
	 */
	BCcBonusExcludedCustomerEO findBonusExcludedCustomer(
			BCcDataId aBonusId,
			BCcDataId aCustomerId,
			BCnBonusExclusionConditionType aBonusExclusionConditionType);

	/**
	 * Gets excluded customer
	 *
	 * @param aBonusExcludedCustomerId excluded customer id
	 * @param aLockMode lock mode
	 * @return excluded customer
	 */
	BCcBonusExcludedCustomerEO getBonusExcludedCustomer(BCcDataId aBonusExcludedCustomerId, LockMode aLockMode);

	/**
	 * Inserts new bonus excluded customer
	 *
	 * @param aBonusExcludedCustomerEO Bonus excluded customer EO
	 * @return reloaded EO
	 */
	BCcBonusExcludedCustomerEO insertBonusExcludedCustomer(BCcBonusExcludedCustomerEO aBonusExcludedCustomerEO);

	/**
	 * Deletes bonus excluded customer
	 *
	 * @param aBonusExcludedCustomerEO EO to be deleted
	 */
	void deleteBonusExcludedCustomer(BCcBonusExcludedCustomerEO aBonusExcludedCustomerEO);

	/* Bonus excluded car model */

	/**
	 * Finds bonus excluded car model
	 *
	 * @param aBonusId Identifier of the bonus
	 * @param aCarModelId Identifier of the excluded car model
	 * @param aBonusExclusionConditionType bonus exclusion condition type
	 * @return bonus excluded car model
	 */
	BCcBonusExcludedCarModelEO findBonusExcludedCarModel(
			BCcDataId aBonusId,
			BCcDataId aCarModelId,
			BCnBonusExclusionConditionType aBonusExclusionConditionType);

	/**
	 * Gets excluded car model
	 *
	 * @param aBonusExcludedCarModelId excluded car model id
	 * @param aLockMode lock mode
	 * @return excluded car model
	 */
	BCcBonusExcludedCarModelEO getBonusExcludedCarModel(BCcDataId aBonusExcludedCarModelId, LockMode aLockMode);

	/**
	 * Inserts new bonus excluded car model
	 *
	 * @param aBonusExcludedCarModelEO Bonus excluded car model EO
	 * @return reloaded EO
	 */
	BCcBonusExcludedCarModelEO insertBonusExcludedCarModel(BCcBonusExcludedCarModelEO aBonusExcludedCarModelEO);

	/**
	 * Deletes bonus excluded car model
	 *
	 * @param aBonusExcludedCarModelEO EO to be deleted
	 */
	void deleteBonusExcludedCarModel(BCcBonusExcludedCarModelEO aBonusExcludedCarModelEO);

	/* External bonus */

	/**
	 * Gets external bonus
	 *
	 * @param aExternalBonusId external bonus id
	 * @param aLockMode lock mode
	 * @return external bonus
	 */
	BCcExternalBonusEO getExternalBonus(BCcDataId aExternalBonusId, LockMode aLockMode);

	/**
	 * Inserts external bonus
	 *
	 * @param aExternalBonusEO external bonus
	 * @return external bonus
	 */
	BCcExternalBonusEO insertExternalBonus(BCcExternalBonusEO aExternalBonusEO);

	/**
	 * Gets external bonus id list
	 *
	 * @param aMarketMandantId the market mandant
	 * @param aExternalSystemCode external system code
	 * @param aIsExportRequired is export required
	 * @param aLastExternalSystemLogId last external system log
	 * @return external bonus id list
	 */
	List<BCcDataId> getExternalBonusIdList(
			BCcDataId aMarketMandantId,
			String aExternalSystemCode,
			Boolean aIsExportRequired,
			BCcDataId aLastExternalSystemLogId);

	/* External bonus log */

	/**
	 * Inserts external bonus log
	 *
	 * @param aExternalBonusLogEO external bonus log EO
	 * @return external bonus log
	 */
	BCcExternalBonusLogEO insertExternalBonusLog(BCcExternalBonusLogEO aExternalBonusLogEO);

	/**
	 * Deletes external bonus log
	 *
	 * @param aExternalBonusLogEO external bonus log
	 */
	void deleteExternalBonusLog(BCcExternalBonusLogEO aExternalBonusLogEO);

	/* External bonus protocol */

	/**
	 * Gets external bonus protocol
	 *
	 * @param aExternalBonusProtocolId external bonus protocol id
	 * @param aLockMode lock mode
	 * @return external bonus protocol
	 */
	BCcExternalBonusProtocolEO getExternalBonusProtocol(BCcDataId aExternalBonusProtocolId, LockMode aLockMode);

	/**
	 * Inserts external bonus protocol
	 *
	 * @param aExternalBonusProtocolEO external bonus protocol
	 * @return external bonus protocol
	 */
	BCcExternalBonusProtocolEO insertExternalBonusProtocol(BCcExternalBonusProtocolEO aExternalBonusProtocolEO);

	/**
	 * Gets external bonus protocol id list
	 *
	 * @param aMarketMandantId the market mandant
	 * @param aExternalSystemCode external system code
	 * @param aIsExportRequired is export required
	 * @param aLastExternalSystemLogId last external system log
	 * @return external bonus protocol id list
	 */
	List<BCcDataId> getExternalBonusProtocolIdList(
			BCcDataId aMarketMandantId,
			String aExternalSystemCode,
			Boolean aIsExportRequired,
			BCcDataId aLastExternalSystemLogId);

	/* External bonus protocol log */

	/**
	 * Inserts external bonus protocol log
	 *
	 * @param aExternalBonusProtocolLogEO external bonus protocol log EO
	 * @return external bonus protocol log
	 */
	BCcExternalBonusProtocolLogEO insertExternalBonusProtocolLog(BCcExternalBonusProtocolLogEO aExternalBonusProtocolLogEO);

	/**
	 * Deletes external bonus protocol log
	 *
	 * @param aExternalBonusProtocolLogEO external bonus protocol log
	 */
	void deleteExternalBonusProtocolLog(BCcExternalBonusProtocolLogEO aExternalBonusProtocolLogEO);

	/* External bonus excluded customer */

	/**
	 * Gets external bonus excluded customer
	 *
	 * @param aExternalBonusExcludedCustomerId external bonus excluded customer id
	 * @param aLockMode lock mode
	 * @return external bonus excluded customer
	 */
	BCcExternalBonusExcludedCustomerEO getExternalBonusExcludedCustomer(BCcDataId aExternalBonusExcludedCustomerId, LockMode aLockMode);

	/**
	 * Inserts external bonus excluded customer
	 *
	 * @param aExternalBonusExcludedCustomerEO external bonus excluded customer
	 * @return external bonus excluded customer
	 */
	BCcExternalBonusExcludedCustomerEO insertExternalBonusExcludedCustomer(BCcExternalBonusExcludedCustomerEO aExternalBonusExcludedCustomerEO);

	/**
	 * Gets external bonus excluded customer id list
	 *
	 * @param aMarketMandantId the market mandant
	 * @param aExternalSystemCode external system code
	 * @param aIsExportRequired is export required
	 * @param aBonusExclusionConditionType bonus exclusion condition type
	 * @param aLastExternalSystemLogId last external system log
	 * @return external bonus excluded customer id list
	 */
	List<BCcDataId> getExternalBonusExcludedCustomerIdList(
			BCcDataId aMarketMandantId,
			String aExternalSystemCode,
			Boolean aIsExportRequired,
			BCnBonusExclusionConditionType aBonusExclusionConditionType,
			BCcDataId aLastExternalSystemLogId);

	/* External bonus excluded customer log */

	/**
	 * Inserts external bonus excluded customer log
	 *
	 * @param aExternalBonusExcludedCustomerLogEO external bonus excluded customer log EO
	 * @return external bonus excluded customer log
	 */
	BCcExternalBonusExcludedCustomerLogEO insertExternalBonusExcludedCustomerLog(BCcExternalBonusExcludedCustomerLogEO aExternalBonusExcludedCustomerLogEO);

	/**
	 * Deletes external bonus excluded customer log
	 *
	 * @param aExternalBonusExcludedCustomerLogEO external bonus excluded customer log
	 */
	void deleteExternalBonusExcludedCustomerLog(BCcExternalBonusExcludedCustomerLogEO aExternalBonusExcludedCustomerLogEO);

	/* External bonus car model */

	/**
	 * Gets external bonus car model
	 *
	 * @param aExternalBonusCarModelId external bonus car model id
	 * @param aLockMode lock mode
	 * @return external bonus car model
	 */
	BCcExternalBonusCarModelEO getExternalBonusCarModel(BCcDataId aExternalBonusCarModelId, LockMode aLockMode);

	/**
	 * Inserts external bonus car model
	 *
	 * @param aExternalBonusCarModelEO external bonus car model
	 * @return external bonus car model
	 */
	BCcExternalBonusCarModelEO insertExternalBonusCarModel(BCcExternalBonusCarModelEO aExternalBonusCarModelEO);

	/**
	 * Gets external bonus car model id list
	 *
	 * @param aMarketMandantId the market mandant
	 * @param aExternalSystemCode external system code
	 * @param aIsExportRequired is export required
	 * @param aLastExternalSystemLogId last external system log
	 * @return external bonus car model id list
	 */
	List<BCcDataId> getExternalBonusCarModelIdList(
			BCcDataId aMarketMandantId,
			String aExternalSystemCode,
			Boolean aIsExportRequired,
			BCcDataId aLastExternalSystemLogId);

	/* External bonus car model log */

	/**
	 * Inserts external bonus car model log
	 *
	 * @param aExternalBonusCarModelLogEO external bonus car model log EO
	 * @return external bonus car model log
	 */
	BCcExternalBonusCarModelLogEO insertExternalBonusCarModelLog(BCcExternalBonusCarModelLogEO aExternalBonusCarModelLogEO);

	/**
	 * Deletes external bonus car model log
	 *
	 * @param aExternalBonusCarModelLogEO external bonus car model log
	 */
	void deleteExternalBonusCarModelLog(BCcExternalBonusCarModelLogEO aExternalBonusCarModelLogEO);


	/* Bonus sale evaluation */

	/**
	 * @param aBonusSaleEvaluationId bonus sale evaluation id
	 * @param aLockMode lock mode
	 * @return bonus evaluation
	 */
	BCcBonusSaleEvaluationEO getBonusSaleEvaluation(BCcDataId aBonusSaleEvaluationId, LockMode aLockMode);

	/**
	 * Inserts bonus sale evaluation
	 *
	 * @param aBonusSaleEvaluationEO bonus sale evaluation
	 * @return bonus sale evaluation
	 */
	BCcBonusSaleEvaluationEO insertBonusSaleEvaluation(BCcBonusSaleEvaluationEO aBonusSaleEvaluationEO);

	/**
	 * Gets bonus sale evaluation count
	 *
	 * @param aBonusId bonus id
	 * @param aBonusSalesEvaluationType bonus sales evaluation type
	 * @param aIsDeleted is deleted
	 * @return bonus sale evaluation count
	 */
	Long getBonusSaleEvaluationCount(BCcDataId aBonusId, BCnBonusSalesEvaluationType aBonusSalesEvaluationType, Boolean aIsDeleted);

	/**
	 * Gets bonus sale evaluation list
	 *
	 * @param aBonusId bonus id
	 * @param aExcludedBonusLevelId excluded bonus level id
	 * @param aBonusSalesEvaluationType bonus sales evaluation type
	 * @param aBonusPaymentExist bonus payment exist
	 * @param aIsDeleted is deleted
	 * @param aRecordCount record count
	 * @return bonus sale evaluation list
	 */
	List<BCcBonusSaleEvaluationEO> getBonusSaleEvaluationList(
			BCcDataId aBonusId,
			BCcDataId aExcludedBonusLevelId,
			BCnBonusSalesEvaluationType aBonusSalesEvaluationType,
			Boolean aBonusPaymentExist,
			Boolean aIsDeleted,
			Integer aRecordCount);

	/* Bonus payment */

	/**
	 * Gets bonus payment
	 *
	 * @param aBonusPaymentId bonus payment id
	 * @param aLockMode lock mode
	 * @return bonus payment
	 */
	BCcBonusPaymentEO getBonusPayment(BCcDataId aBonusPaymentId, LockMode aLockMode);

	/**
	 * @param aBonusPaymentEO bonus payment
	 * @return bonus payment
	 */
	BCcBonusPaymentEO insertBonusPayment(BCcBonusPaymentEO aBonusPaymentEO);

	/**
	 * Deletes bonus payment
	 *
	 * @param aBonusPaymentEO bonus payment
	 */
	void deleteBonusPayment(BCcBonusPaymentEO aBonusPaymentEO);

	/**
	 * Gets bonus payment list
	 *
	 * @param aBonusId bonus id
	 * @param aIsBonusEvaluationValid is bonus evaluation valid (evaluation is not deleted + is assigned to valid bonus level)
	 * @param aValidBonusLevelIdSet valid bonus level id set
	 * @param aIsPaid is paid
	 * @return bonus payment list
	 */
	List<BCcBonusPaymentEO> getBonusPaymentList(
			BCcDataId aBonusId,
			Boolean aIsBonusEvaluationValid,
			Collection<BCcDataId> aValidBonusLevelIdSet,
			Boolean aIsPaid);

	/**
	 * Gets bonus payment list
	 *
	 * @param aCustomerId customer id
	 * @param aProtocolId protocol id
	 * @param aBonusId bonus id
	 * @param aMarketMandantCondition market mandant condition
	 * @param aProtocolLevel protocol level
	 * @param aSalesType sales type
	 * @param aDataFilter data filter
	 * @return bonus payment list
	 */
	List<BCcBonusPaymentEO> getBonusPaymentList(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aBonusId,
			BCnProtocolLevel aProtocolLevel,
			BCnSalesType aSalesType,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Gets bonus payment list
	 *
	 * @param aBonusPaymentIdList bonus payment id list
	 * @return bonus payment list
	 */
	List<BCcBonusPaymentEO> getBonusPaymentList(List<BCcDataId> aBonusPaymentIdList);

	/**
	 * Gets bonus payment list
	 *
	 * @param aCustomerId customer id
	 * @param aProtocolId protocol id
	 * @param aBonusId bonus id
	 * @param aMarketMandantCondition market mandant condition
	 * @param aIsPaid is paid
	 * @param aExternalBonusPaymentConfigurationExist external bonus payment configuratii
	 * @param aExternalSystemIdList list of external system id
	 * @param aDataFilter data filter
	 * @return bonus payment list
	 */
	List<BCcDataId> getBonusPaymentIdList(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aBonusId,
			Boolean aIsPaid,
			Boolean aExternalBonusPaymentConfigurationExist,
			List<BCcDataId> aExternalSystemIdList,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Gets Bonus payment Item List
	 *
	 * @param aMarketMandantCondition market mandant condition
	 * @param aCustomerId Identifier of the customer
	 * @param aProtocolId Identifier of the protocol
	 * @param aBonusId Identifier of the bonus
	 * @param aDataFilter data filter
	 * @return bonus payment item list
	 */
	List<BCiBonusPaymentItemOTO> getBonusPaymentItemList(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aBonusId,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Gets Bonus payment Item Count
	 *
	 * @param aMarketMandantCondition market mandant condition
	 * @param aCustomerId Identifier of the customer
	 * @param aProtocolId Identifier of the protocol
	 * @param aBonusId Identifier of the bonus
	 * @param aDataFilter data filter
	 * @return bonus payment item count
	 */
	Long getBonusPaymentItemCount(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aBonusId,
			BCiDataFilterITO<?> aDataFilter);

	/* Bonus payment transaction */

	/**
	 * Inserts the bonus payment transaction
	 *
	 * @param aBonusPaymentTransactionEO bonus payment transaction
	 * @return bonus payment transaction
	 */
	BCcBonusPaymentTransactionEO insertBonusPaymentTransaction(BCcBonusPaymentTransactionEO aBonusPaymentTransactionEO);

	/**
	 * Deletes bonus payment transaction
	 *
	 * @param aBonusPaymentTransactionEO bonus payment
	 */
	void deleteBonusPaymentTransaction(BCcBonusPaymentTransactionEO aBonusPaymentTransactionEO);

	/**
	 * Gets the list of the bonus payment transactions
	 *
	 * @param aTransactionId the identifier of the transaction
	 * @return the list of the bonus payment transactions
	 */
	List<BCcBonusPaymentTransactionEO> getBonusPaymentTransactionList(BCcDataId aTransactionId);

	/* External bonus payment */

	/**
	 * Inserts external bonus payment
	 *
	 * @param aExternalBonusPaymentEO external bonus payment EO
	 * @return external bonus payment
	 */
	BCcExternalBonusPaymentEO insertExternalBonusPayment(BCcExternalBonusPaymentEO aExternalBonusPaymentEO);

	/**
	 * Inserts external bonus payment log
	 *
	 * @param aExternalBonusPaymentLogEO external bonus payment log
	 * @return external bonus payment log
	 */
	BCcExternalBonusPaymentLogEO insertExternalBonusPaymentLog(BCcExternalBonusPaymentLogEO aExternalBonusPaymentLogEO);

	/* Bonus payment export selection */

	/**
	 * Gets list of bonus payment identifiers
	 *
	 * @param aTransactionId the identifier of the transaction
	 * @param aDataFilter data filter
	 * @return bonus payment id list
	 */
	List<BCcDataId> getBonusPaymentIdSelectionList(
			BCcDataId aTransactionId,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Gets Bonus payment Item List
	 *
	 * @param aTransactionId Identifier of the transaction
	 * @param aMarketMandantCondition market mandant condition
	 * @param aDataFilter data filter
	 * @return bonus payment item list
	 */
	List<BCiBonusPaymentExportSelectionItemOTO> getBonusPaymentExportSelectionItemList(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCcDataId aTransactionId,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Gets Bonus payment Item Count
	 *
	 * @param aTransactionId Identifier of the transaction
	 * @param aMarketMandantCondition market mandant condition
	 * @param aDataFilter data filter
	 * @return bonus payment item count
	 */
	Long getBonusPaymentExportSelectionItemCount(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCcDataId aTransactionId,
			BCiDataFilterITO<?> aDataFilter);

}
