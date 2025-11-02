package com.bcpraha.prj.psafs.dal.dao.customer;

import java.math.BigDecimal;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.hibernate.LockMode;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarBonusApplicationState;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeState;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelType;
import com.bcpraha.prj.psafs.bl.common.customer.BCiCustomerDealerCondition;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerCareType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerContractAdvertisingSubsidyType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerContractExtensionType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerContractState;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerInterestType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerRelationType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.system.BCnPasswordEncryptionType;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.common.to.admin.BCiCustomerContractConditionItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.admin.BCiCustomerInterestItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCiCustomerContractEmployeeCertificateItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCiCustomerContractItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCiCustomerDocumentItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCiCustomerItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCiCustomerPerformanceItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCiCustomerPersonItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCiCustomerUserItemOTO;
import com.bcpraha.prj.psafs.dal.dao.common.BCiCommonDAO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcConsentToPersonalDataProcessingEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerBranchEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerClassificationEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerCustomerInterestEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerDealerAccessEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerDocumentEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerInterestEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerInterestGroupEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerMandantGroupEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerOptInEmailEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerOriginEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerOriginGroupEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerPersonEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerPersonInterestEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerPersonOptInEmailEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerPersonResponsiblePersonEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerSalesTargetEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerUserEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerVehicleSegmentEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcExternalCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcExternalCustomerPersonEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractAdvertisingSubsidyEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractCarModelBonusAdvertisingSubsidyEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractCarModelBonusEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractConditionCarModelBonusEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractConditionCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractConditionEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractConditionSpecialBonusEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractConditionVolumeBonusEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractEmployeeCertificateEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractHistoryEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractPeriodEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractSpecialBonusEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractTypeEO;

/**
 * <p>
 * Title: {@link BCiCustomerDAO}
 * </p>
 * <p>
 * Description: Customer DAO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev$
 * @date 10.2.2013 14:43:21
 */
public interface BCiCustomerDAO extends BCiCommonDAO {

	/* Library data */

	/**
	 * Gets customer classification
	 *
	 * @param aCustomerClassificationId Identifier of the customer classification
	 * @return customer classification
	 */
	BCcCustomerClassificationEO getCustomerClassification(BCcDataId aCustomerClassificationId);

	/**
	 * Finds customer classification for given code and mandant
	 *
	 * @param aMandantId Identifier of the mandant
	 * @param aCustomerClassificationCode customer classification code
	 * @return customer classification
	 */
	BCcCustomerClassificationEO getCustomerClassification(BCcDataId aMandantId, String aCustomerClassificationCode);

	/**
	 * Finds customer classification for the other mandant
	 *
	 * @param aCustomerClassificationId Identifier of the customer classification
	 * @param aLinkedMandant the linked mandant
	 * @return the customer classification
	 */
	BCcCustomerClassificationEO findLinkedCustomerClassification(
			BCcDataId aCustomerClassificationId,
			BCnMandant aLinkedMandant);

	/**
	 * Gets customer classification list
	 *
	 * @param aMandantId Identifier of the mandant
	 * @param aCustomerCareType Customer care type
	 * @return customer classification list
	 */
	List<BCcCustomerClassificationEO> getCustomerClassificationList(BCcDataId aMandantId, BCnCustomerCareType aCustomerCareType);

	/**
	 * Gets customer origin
	 *
	 * @param aCustomerOriginId Identifier of the customer origin
	 * @return customer origin
	 */
	BCcCustomerOriginEO getCustomerOrigin(BCcDataId aCustomerOriginId);

	/**
	 * Finds customer origin for the other mandant
	 *
	 * @param aCustomerOriginId Identifier of the customer origin
	 * @param aLinkedMandant the linked mandant
	 * @return the customer origin
	 */
	BCcCustomerOriginEO findLinkedCustomerOrigin(
			BCcDataId aCustomerOriginId,
			BCnMandant aLinkedMandant);

	/**
	 * Gets customer origin list
	 *
	 * @param aCustomerOriginGroupId Identifier of the customer origin group
	 * @param aActive Activity filter
	 * @return customer origin list
	 */
	List<BCcCustomerOriginEO> getCustomerOriginList(BCcDataId aCustomerOriginGroupId, Boolean aActive);

	/**
	 * Gets customer origin group list
	 *
	 * @param aMandantId Identifier of the mandant
	 * @param aDealerGroup Dealer group filter
	 * @param aActive Activity filter
	 * @return customer origin group list
	 */
	List<BCcCustomerOriginGroupEO> getCustomerOriginGroupList(BCcDataId aMandantId, Boolean aDealerGroup, Boolean aActive);

	/**
	 * Gets customer interest
	 *
	 * @param aCustomerInterestId Identifier of the customer interest
	 * @param aLockMode lock mode
	 * @return customer interest
	 */
	BCcCustomerInterestEO getCustomerInterest(BCcDataId aCustomerInterestId, LockMode aLockMode);

	/**
	 * Finds customer interest
	 *
	 * @param aCustomerInterestGroupId customer interest group ID
	 * @param aCustomerInterestCode customer interest code to search for
	 * @param aCustomerInterestName customer interest name
	 * @return found EO or <code>null</code>
	 */
	BCcCustomerInterestEO findCustomerInterest(
			BCcDataId aCustomerInterestGroupId,
			String aCustomerInterestCode,
			String aCustomerInterestName);

	/**
	 * Finds customer interest for the other mandant
	 *
	 * @param aCustomerInterestId Identifier of the customer interest
	 * @param aLinkedMandant the linked mandant
	 * @return the customer interest
	 */
	BCcCustomerInterestEO findLinkedCustomerInterest(
			BCcDataId aCustomerInterestId,
			BCnMandant aLinkedMandant);

	/**
	 * Inserts customer interest
	 *
	 * @param aCustomerInterestEO EO to insert
	 * @return reloaded EO
	 */
	BCcCustomerInterestEO insertCustomerInterest(BCcCustomerInterestEO aCustomerInterestEO);

	/**
	 * Deletes customer interest EO
	 *
	 * @param aCustomerInterestEO EO to be deleted
	 */
	void deleteCustomerInterest(BCcCustomerInterestEO aCustomerInterestEO);

	/**
	 * Resolves whether the customer interest is referenced or not
	 *
	 * @param aCustomerInterestId Identifier of the customer interest
	 * @return <code>true</code> if the customer interest is referenced or not
	 */
	boolean resolveIsCustomerInterestReferenced(BCcDataId aCustomerInterestId);

	/**
	 * Gets customer interest list
	 *
	 * @param aMandantId Identifier of the mandant
	 * @param aCustomerInterestType The type of the customer interest
	 * @param aActive Activity filter
	 * @return customer interest list
	 */
	List<BCcCustomerInterestEO> getCustomerInterestList(BCcDataId aMandantId, BCnCustomerInterestType aCustomerInterestType, Boolean aActive);

	/**
	 * Get list of currently filtered customer interests
	 *
	 * @param aMandantId Identifier of the mandant
	 * @param aDataFilter customer data filter
	 * @return customer interest list
	 */
	List<BCiCustomerInterestItemOTO> getCustomerInterestItemList(BCcDataId aMandantId, BCiDataFilterITO<?> aDataFilter);

	/**
	 * Get total count of available customer interests.
	 *
	 * @param aMandantId Identifier of the mandant
	 * @param aDataFilter customer data filter
	 * @return total count
	 */
	Long getCustomerInterestItemCount(BCcDataId aMandantId, BCiDataFilterITO<?> aDataFilter);

	/**
	 * Gets customer interest group
	 *
	 * @param aCustomerInterestGroupId customer interest group ID
	 * @param aLockMode lock mode
	 * @return found EO
	 */
	BCcCustomerInterestGroupEO getCustomerInterestGroup(BCcDataId aCustomerInterestGroupId, LockMode aLockMode);

	/**
	 * Gets customer interest group list
	 *
	 * @param aMandantId Identifier of the mandant
	 * @param aCustomerInterestType The type of the customer interest
	 * @return customer interest group list
	 */
	List<BCcCustomerInterestGroupEO> getCustomerInterestGroupList(BCcDataId aMandantId, BCnCustomerInterestType aCustomerInterestType);

	/**
	 * Gets customer branch
	 *
	 * @param aCustomerBranchId Identifier of the customer branch
	 * @return customer branch
	 */
	BCcCustomerBranchEO getCustomerBranch(BCcDataId aCustomerBranchId);

	/**
	 * Gets customer branch list
	 *
	 * @param aMandantId Identifier of the mandant
	 * @param aActive Activity filter
	 * @return customer branch list
	 */
	List<BCcCustomerBranchEO> getCustomerBranchList(BCcDataId aMandantId, Boolean aActive);

	/* Customer */

	/**
	 * Gets customer
	 *
	 * @param aCustomerId Identifier of the customer
	 * @param aLockMode Lock mode
	 * @return customer
	 */
	BCcCustomerEO getCustomer(BCcDataId aCustomerId, LockMode aLockMode);

	/**
	 * Finds customer according to the business customer number
	 *
	 * @param aMandantId Identifier of the mandant
	 * @param aBusinessCustomerNumber Business customer number
	 * @return found customer or <code>null</code>
	 */
	BCcCustomerEO findCustomer(BCcDataId aMandantId, String aBusinessCustomerNumber);

	/**
	 * Gets the list of the linked customers
	 *
	 * @param aCustomerId the customer identifier
	 * @return the list of the linked customers
	 */
	List<BCcCustomerEO> getLinkedCustomerList(BCcDataId aCustomerId);

	/**
	 * Finds the customers of the other mandant
	 *
	 * @param aCustomerIds Array of identifiers of the customer
	 * @param aLinkedMandant the linked mandant
	 * @return list of the linked customers
	 */
	List<BCcCustomerEO> getLinkedCustomerList(BCcDataId[] aCustomerIds, BCnMandant aLinkedMandant);

	/**
	 * Resolves whether the customer is referenced or not
	 *
	 * @param aCustomerId Identifier of the person
	 * @return <code>true</code> if the customer is referenced or not
	 */
	boolean resolveIsCustomerReferenced(BCcDataId aCustomerId);

	/**
	 * Generates the business customer number
	 *
	 * @param aMandantId The identifier of the mandant
	 * @return generated business customer number
	 */
	String generateBusinessCustomerNumber(BCcDataId aMandantId);

	/**
	 * Inserts customer
	 *
	 * @param aCustomerEO Customer EO
	 * @return reloaded customer
	 */
	BCcCustomerEO insertCustomer(BCcCustomerEO aCustomerEO);

	/**
	 * Deletes customer data
	 *
	 * @param aCustomerEO Customer EO
	 */
	void deleteCustomer(BCcCustomerEO aCustomerEO);

	/**
	 * Gets the list of customers
	 *
	 * @param aCustomerIdCollection the collection of customer identifiers
	 * @return the list of customers
	 */
	List<BCcCustomerEO> getCustomerList(Collection<BCcDataId> aCustomerIdCollection);

	/**
	 * Finds customers data according to specified search pattern
	 *
	 * @param aMandantId Identifier of the mandant
	 * @param aDealerIds Array of dealer identifiers
	 * @param aIsDealerBroker the filter for the "dealer broker" flag
	 * @param aExcludedCustomerIds Array of excluded customers
	 * @param aCustomerNationalIdent customer national ident
	 * @param aCustomerDealerConditions Array of customer dealer conditions
	 * @param aCustomerTypes Array of customer types
	 * @param aCustomerRelationTypes Array of customer relation types
	 * @param aResponsibleSalesAreaKamUserIds Array of responsible sales area KAM users
	 * @param aCustomerClassificationId customer classification ID
	 * @param aIsDirectCustomerCare is direct customer care?
	 * @param aCustomerBranchIds Array of customer branch identifiers
	 * @param aCustomerInterestIds Array of customer interest identifiers
	 * @param aLastCustomerContractMinimalDate the last customer contract minimal date
	 * @param aZipCodes Array of zip codes
	 * @param aSearchPattern Search pattern
	 * @return List of found customers
	 */
	List<BCcCustomerEO> resolveCustomerList(
			BCcDataId aMandantId,
			BCcDataId[] aDealerIds,
			Boolean aIsDealerBroker,
			BCcDataId[] aExcludedCustomerIds,
			String aCustomerNationalIdent,
			BCiCustomerDealerCondition[] aCustomerDealerConditions,
			BCnCustomerType[] aCustomerTypes,
			BCnCustomerRelationType[] aCustomerRelationTypes,
			BCcDataId[] aResponsibleSalesAreaKamUserIds,
			BCcDataId aCustomerClassificationId,
			Boolean aIsDirectCustomerCare,
			BCcDataId[] aCustomerBranchIds,
			BCcDataId[] aCustomerInterestIds,
			Date aLastCustomerContractMinimalDate,
			String[] aZipCodes,
			String aSearchPattern);

	/**
	 * Finds customers data according to specified search pattern and returns only projected IDs
	 *
	 * @param aMandantId Identifier of the mandant
	 * @param aDealerIds Array of dealer identifiers
	 * @param aIsDealerBroker the filter for the "dealer broker" flag
	 * @param aExcludedCustomerIds Array of excluded customers
	 * @param aCustomerDealerConditions Array of customer dealer conditions
	 * @param aCustomerTypes Array of customer types
	 * @param aCustomerRelationTypes Array of customer relation types
	 * @param aResponsibleSalesAreaKamUserIds Array of responsible sales area KAM users
	 * @param aCustomerClassificationId customer classification ID
	 * @param aIsDirectCustomerCare is direct customer care?
	 * @param aCustomerBranchIds Array of customer branch identifiers
	 * @param aCustomerInterestIds Array of customer interest identifiers
	 * @param aLastCustomerContractMinimalDate the last customer contract minimal date
	 * @param aZipCodes Array of zip codes
	 * @param aSearchPattern Search pattern
	 * @return List of found customer IDs
	 */
	List<BCcDataId> resolveCustomerIdList(
			BCcDataId aMandantId,
			BCcDataId[] aDealerIds,
			Boolean aIsDealerBroker,
			BCcDataId[] aExcludedCustomerIds,
			BCiCustomerDealerCondition[] aCustomerDealerConditions,
			BCnCustomerType[] aCustomerTypes,
			BCnCustomerRelationType[] aCustomerRelationTypes,
			BCcDataId[] aResponsibleSalesAreaKamUserIds,
			BCcDataId aCustomerClassificationId,
			Boolean aIsDirectCustomerCare,
			BCcDataId[] aCustomerBranchIds,
			BCcDataId[] aCustomerInterestIds,
			Date aLastCustomerContractMinimalDate,
			String[] aZipCodes,
			String aSearchPattern);

	/**
	 * Counts all customer entries
	 *
	 * @param aMandantId Identifier of the mandant
	 * @param aDealerIds Array of dealer identifiers
	 * @param aIsDealerBroker the filter for the "dealer broker" flag
	 * @param aExcludedCustomerIds Array of excluded customers
	 * @param aCustomerDealerConditions Array of customer dealer conditions
	 * @param aCustomerTypes Array of customer types
	 * @param aCustomerRelationTypes Array of customer relation types
	 * @param aResponsibleSalesAreaKamUserIds Array of responsible sales area KAM users
	 * @param aCustomerClassificationId customer classification ID
	 * @param aIsDirectCustomerCare is direct customer care?
	 * @param aCustomerBranchIds Array of customer branch identifiers
	 * @param aCustomerInterestIds Array of customer interest identifiers
	 * @param aLastCustomerContractMinimalDate the last customer contract minimal date
	 * @param aZipCodes Array of zip codes
	 * @param aSearchPattern Search pattern
	 * @return number of customers
	 */
	Long countCustomers(
			BCcDataId aMandantId,
			BCcDataId[] aDealerIds,
			Boolean aIsDealerBroker,
			BCcDataId[] aExcludedCustomerIds,
			BCiCustomerDealerCondition[] aCustomerDealerConditions,
			BCnCustomerType[] aCustomerTypes,
			BCnCustomerRelationType[] aCustomerRelationTypes,
			BCcDataId[] aResponsibleSalesAreaKamUserIds,
			BCcDataId aCustomerClassificationId,
			Boolean aIsDirectCustomerCare,
			BCcDataId[] aCustomerBranchIds,
			BCcDataId[] aCustomerInterestIds,
			Date aLastCustomerContractMinimalDate,
			String[] aZipCodes,
			String aSearchPattern);

	/**
	 * Resolves the list of hidden customers for the given dealers (@ForDealerIds)
	 *
	 * @param aMandantId Identifier of the mandant
	 * @param aDealerIds Array of dealer identifiers. The tested customers belongs to them
	 * @param aForDealerIds Array of the dealers for which the selected customers are hidden
	 * @return the list of hidden customers for the given dealers
	 */
	List<BCcCustomerEO> resolveHiddenCustomerList(BCcDataId aMandantId, BCcDataId[] aDealerIds, BCcDataId[] aForDealerIds);

	/**
	 * Get list of currently filtered customers
	 *
	 * @param aMandantId Identifier of the mandant
	 * @param aDealerIds Array of dealer identifiers
	 * @param aIsDealerBroker the filter for the "dealer broker" flag
	 * @param aExcludedCustomerIds Array of excluded customer identifiers
	 * @param aCustomerDealerConditions Array of customer dealer conditions
	 * @param aDataFilter customer data filter
	 * @return customer data list
	 */
	List<BCiCustomerItemOTO> getCustomerItemList(
			BCcDataId aMandantId,
			BCcDataId[] aDealerIds,
			Boolean aIsDealerBroker,
			BCcDataId[] aExcludedCustomerIds,
			BCiCustomerDealerCondition[] aCustomerDealerConditions,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Get count of currently filtered customers
	 *
	 * @param aMandantId Identifier of the mandant
	 * @param aDealerIds Array of dealer identifiers
	 * @param aIsDealerBroker the filter for the "dealer broker" flag
	 * @param aExcludedCustomerIds Array of excluded customer identifiers
	 * @param aCustomerDealerConditions Array of customer dealer conditions
	 * @param aDataFilter customer data filter
	 * @return customer count
	 */
	Long getCustomerItemCount(
			BCcDataId aMandantId,
			BCcDataId[] aDealerIds,
			Boolean aIsDealerBroker,
			BCcDataId[] aExcludedCustomerIds,
			BCiCustomerDealerCondition[] aCustomerDealerConditions,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Gets map containing number of customers for each customer type
	 *
	 * @param aMandantId Identifier of the mandant
	 * @param aDealerIds Array of dealer identifiers
	 * @param aIsDealerBroker the filter for the "dealer broker" flag
	 * @param aExcludedCustomerIds Array of excluded customer identifiers
	 * @param aCustomerDealerConditions Array of customer dealer conditions
	 * @param aSalesAreaResponsibleKamUserId identifier of the sales area responsible KAM user
	 * @param aOnlyDirectCustomerCare Indicates whether only customers with direct customer care are
	 * 		considered
	 * @param aOnlyLocalDealer Indicates whether only customers from the local dealers are considered
	 * @return map containing number of customers for each customer type
	 */
	Map<BCnCustomerType, Integer> getCustomerOverviewMap(
			BCcDataId aMandantId,
			BCcDataId[] aDealerIds,
			Boolean aIsDealerBroker,
			BCcDataId[] aExcludedCustomerIds,
			BCiCustomerDealerCondition[] aCustomerDealerConditions,
			BCcDataId aSalesAreaResponsibleKamUserId,
			boolean aOnlyDirectCustomerCare,
			boolean aOnlyLocalDealer);

	/**
	 * Gets map containing number of customers for each customer classification
	 *
	 * @param aMandantId Identifier of the mandant
	 * @param aDealerIds Array of dealer identifiers
	 * @param aIsDealerBroker the filter for the "dealer broker" flag
	 * @param aSalesAreaResponsibleKamUserId identifier of the sales area responsible KAM user
	 * @param aCustomerType Customer type
	 * @return map containing number of customers for each customer classification
	 */
	Map<BCcDataId, Integer> getCustomerClassificationOverviewMap(
			BCcDataId aMandantId,
			BCcDataId[] aDealerIds,
			Boolean aIsDealerBroker,
			BCcDataId aSalesAreaResponsibleKamUserId,
			BCnCustomerType aCustomerType);

	/**
	 * Finds the customer mandant group
	 *
	 * @param aCustomerId Identifier of the customer
	 * @return found customer mandant group or <code>null</code>
	 */
	BCcCustomerMandantGroupEO findCustomerMandantGroup(BCcDataId aCustomerId);

	/**
	 * Inserts customer mandant group
	 *
	 * @param aCustomerMandantGroupEO Customer mandant group
	 * @return reloaded customer mandant group
	 */
	BCcCustomerMandantGroupEO insertCustomerMandantGroup(BCcCustomerMandantGroupEO aCustomerMandantGroupEO);

	/**
	 * Deletes the customer mandant group
	 *
	 * @param aCustomerMandantGroupEO Customer mandant group
	 */
	void deleteCustomerMandantGroup(BCcCustomerMandantGroupEO aCustomerMandantGroupEO);

	/**
	 * Gets the customer opt-in email
	 *
	 * @param aCustomerOptInEmailId ID
	 * @param aLockMode lock mode
	 * @return found EO
	 */
	BCcCustomerOptInEmailEO getCustomerOptInEmail(BCcDataId aCustomerOptInEmailId, LockMode aLockMode);

	/**
	 * Inserts customer opt-in email EO
	 *
	 * @param aCustomerOptInEmailEO EO to insert
	 * @return reloaded EO
	 */
	BCcCustomerOptInEmailEO insertCustomerOptInEmail(BCcCustomerOptInEmailEO aCustomerOptInEmailEO);

	/* Customer document */

	/**
	 * Gets customer document
	 *
	 * @param aCustomerDocumentId Identifier of the customer document
	 * @param aLockMode Lock mode
	 * @return customer document
	 */
	BCcCustomerDocumentEO getCustomerDocument(BCcDataId aCustomerDocumentId, LockMode aLockMode);

	/**
	 * Inserts customer document
	 *
	 * @param aCustomerDocumentEO Customer document
	 * @return reloaded customer document
	 */
	BCcCustomerDocumentEO insertCustomerDocument(BCcCustomerDocumentEO aCustomerDocumentEO);

	/**
	 * Deletes the customer document
	 *
	 * @param aCustomerDocumentEO Customer document
	 */
	void deleteCustomerDocument(BCcCustomerDocumentEO aCustomerDocumentEO);

	/**
	 * Get list of currently filtered customer's document
	 * documents.
	 *
	 * @param aCustomerId Identifier of the customer
	 * @param aIsInternal The internal document filter flag
	 * @param aDataFilter data filter
	 * @return customer document list
	 */
	List<BCiCustomerDocumentItemOTO> getCustomerDocumentItemList(
			BCcDataId aCustomerId,
			Boolean aIsInternal,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Get currently filtered customer's document  count
	 * documents.
	 *
	 * @param aCustomerId Identifier of the customer
	 * @param aIsInternal The internal document filter flag
	 * @param aDataFilter data filter
	 * @return customer document count
	 */
	Long getCustomerDocumentItemCount(
			BCcDataId aCustomerId,
			Boolean aIsInternal,
			BCiDataFilterITO<?> aDataFilter);

	/* Customer vehicle segment */

	/**
	 * Inserts customer vehicle segment
	 *
	 * @param aCustomerVehicleSegmentEO Customer vehicle segment
	 * @return reloaded customer vehicle segment
	 */
	BCcCustomerVehicleSegmentEO insertCustomerVehicleSegment(BCcCustomerVehicleSegmentEO aCustomerVehicleSegmentEO);

	/**
	 * Deletes the customer vehicle segment
	 *
	 * @param aCustomerVehicleSegmentEO Customer vehicle segment
	 */
	void deleteCustomerVehicleSegment(BCcCustomerVehicleSegmentEO aCustomerVehicleSegmentEO);

	/* Customer customer interest */

	/**
	 * Inserts customer customer interest
	 *
	 * @param aCustomerCustomerInterestEO Customer interest
	 * @return reloaded customer customer interest
	 */
	BCcCustomerCustomerInterestEO insertCustomerCustomerInterest(BCcCustomerCustomerInterestEO aCustomerCustomerInterestEO);

	/**
	 * Deletes the customer customer interest
	 *
	 * @param aCustomerCustomerInterestEO Customer customer interest
	 */
	void deleteCustomerCustomerInterest(BCcCustomerCustomerInterestEO aCustomerCustomerInterestEO);

	/* Customer dealer access */

	/**
	 * Inserts customer dealer access
	 *
	 * @param aCustomerDealerAccessEO Customer dealer access
	 * @return reloaded customer dealer access
	 */
	BCcCustomerDealerAccessEO insertCustomerDealerAccess(BCcCustomerDealerAccessEO aCustomerDealerAccessEO);

	/**
	 * Deletes the customer dealer access
	 *
	 * @param aCustomerDealerAccessEO Customer dealer access
	 */
	void deleteCustomerDealerAccess(BCcCustomerDealerAccessEO aCustomerDealerAccessEO);

	/* Slave customer */

	/**
	 * Inserts slave customer
	 *
	 * @param aCustomerEO Customer
	 * @param aSlaveCustomerEO Slave customer
	 * @return slave customer
	 */
	BCcCustomerEO insertSlaveCustomer(BCcCustomerEO aCustomerEO, BCcCustomerEO aSlaveCustomerEO);

	/**
	 * Deletes the slave customer
	 *
	 * @param aSlaveCustomerEO Slave customer
	 */
	void deleteSlaveCustomer(BCcCustomerEO aSlaveCustomerEO);

	/* Customer person */

	/**
	 * Gets customer person
	 *
	 * @param aCustomerPersonId Identifier of the customer person
	 * @param aLockMode Lock mode
	 * @return customer person
	 */
	BCcCustomerPersonEO getCustomerPerson(BCcDataId aCustomerPersonId, LockMode aLockMode);

	/**
	 * Finds customer person of the given customer
	 *
	 * @param aCustomerId Identifier of the customer
	 * @param aFirstName First name
	 * @param aLastName Last name
	 * @return found customer person or <code>null</code> if the customer person was not found or
	 * 		there are more customer persons
	 */
	BCcCustomerPersonEO findCustomerPerson(BCcDataId aCustomerId, String aFirstName, String aLastName);

	/**
	 * Finds main customer person of the given customer
	 *
	 * @param aCustomerId Identifier of the customer
	 * @return found main customer person or <code>null</code> if the customer person was not found
	 */
	BCcCustomerPersonEO findMainCustomerPerson(BCcDataId aCustomerId);

	/**
	 * Resolves whether the customer person is referenced or not
	 *
	 * @param aCustomerPersonId Identifier of the customer person
	 * @return <code>true</code> if the customer person is referenced or not
	 */
	boolean resolveIsCustomerPersonReferenced(BCcDataId aCustomerPersonId);

	/**
	 * Inserts customer person
	 *
	 * @param aCustomerPersonEO Customer person
	 * @param aConsentToPersonalDataProcessingEO Consent to personal data processing
	 * @return reloaded customer person
	 */
	BCcCustomerPersonEO insertCustomerPerson(
			BCcCustomerPersonEO aCustomerPersonEO,
			BCcConsentToPersonalDataProcessingEO aConsentToPersonalDataProcessingEO);

	/**
	 * Updates customer person
	 *
	 * @param aCustomerPersonEO Customer person
	 * @param aConsentToPersonalDataProcessingEO Consent to personal data processing
	 */
	void updateCustomerPerson(BCcCustomerPersonEO aCustomerPersonEO, BCcConsentToPersonalDataProcessingEO aConsentToPersonalDataProcessingEO);

	/**
	 * Deletes the customer person
	 *
	 * @param aCustomerPersonEO Customer person EO
	 */
	void deleteCustomerPerson(BCcCustomerPersonEO aCustomerPersonEO);

	/**
	 * Finds customer persons data according to specified search pattern
	 *
	 * @param aMandantId Identifier of the mandant
	 * @param aDealerIds Array of dealer identifiers
	 * @param aIsDealerBroker the filter for the "dealer broker" flag
	 * @param aExcludedCustomerIds Array of excluded customers
	 * @param aCustomerDealerConditions Array of customer dealer conditions
	 * @param aCustomerTypes Array of customer types
	 * @param aResponsibleSalesAreaKamUserIds Array of responsible sales area KAM user identifiers
	 * @param aCustomerBranchIds Array of customer branch identifiers
	 * @param aCustomerInterestIds Array of customer interest identifiers
	 * @param aCustomerPersonInterestIds Array of customer person interest identifiers
	 * @param aCustomerPersonResponsibleUserIds Array of responsible users for the customer persons
	 * @param aIsMainCustomerPerson Indicates whether the customer person is main or not
	 * @param aIsPhoneNotAllowed Indicates whether the phone communication is not allowed or not
	 * @param aIsMobileNotAllowed Indicates whether the mobile communication is not allowed or not
	 * @param aIsPostNotAllowed Indicates whether the "post" communication is not allowed or not
	 * @param aIsEmailNotAllowed Indicates whether the "email" communication is not allowed or not
	 * @param aZipCodes Array of zip codes
	 * @param aSearchPattern Search pattern
	 * @return List of found customer persons
	 */
	List<BCcCustomerPersonEO> resolveCustomerPersonList(
			BCcDataId aMandantId,
			BCcDataId[] aDealerIds,
			Boolean aIsDealerBroker,
			BCcDataId[] aExcludedCustomerIds,
			BCiCustomerDealerCondition[] aCustomerDealerConditions,
			BCnCustomerType[] aCustomerTypes,
			BCcDataId[] aResponsibleSalesAreaKamUserIds,
			BCcDataId[] aCustomerBranchIds,
			BCcDataId[] aCustomerInterestIds,
			BCcDataId[] aCustomerPersonInterestIds,
			BCcDataId[] aCustomerPersonResponsibleUserIds,
			Boolean aIsMainCustomerPerson,
			Boolean aIsPhoneNotAllowed,
			Boolean aIsMobileNotAllowed,
			Boolean aIsPostNotAllowed,
			Boolean aIsEmailNotAllowed,
			String[] aZipCodes,
			String aSearchPattern);

	/**
	 * Counts customer persons according to specified search pattern
	 *
	 * @param aMandantId Identifier of the mandant
	 * @param aDealerIds Array of dealer identifiers
	 * @param aIsDealerBroker the filter for the "dealer broker" flag
	 * @param aExcludedCustomerIds Array of excluded customers
	 * @param aCustomerDealerConditions Array of customer dealer conditions
	 * @param aCustomerTypes Array of customer types
	 * @param aResponsibleSalesAreaKamUserIds Array of responsible sales area KAM user identifiers
	 * @param aCustomerBranchIds Array of customer branch identifiers
	 * @param aCustomerInterestIds Array of customer interest identifiers
	 * @param aCustomerPersonInterestIds Array of customer person interest identifiers
	 * @param aCustomerPersonResponsibleUserIds Array of responsible users for the customer persons
	 * @param aIsMainCustomerPerson Indicates whether the customer person is main or not
	 * @param aIsPhoneNotAllowed Indicates whether the phone communication is not allowed or not
	 * @param aIsMobileNotAllowed Indicates whether the mobile communication is not allowed or not
	 * @param aIsPostNotAllowed Indicates whether the "post" communication is not allowed or not
	 * @param aIsEmailNotAllowed Indicates whether the "email" communication is not allowed or not
	 * @param aZipCodes Array of zip codes
	 * @param aSearchPattern Search pattern
	 * @return Number of customer persons
	 */
	Long countCustomerPersons(
			BCcDataId aMandantId,
			BCcDataId[] aDealerIds,
			Boolean aIsDealerBroker,
			BCcDataId[] aExcludedCustomerIds,
			BCiCustomerDealerCondition[] aCustomerDealerConditions,
			BCnCustomerType[] aCustomerTypes,
			BCcDataId[] aResponsibleSalesAreaKamUserIds,
			BCcDataId[] aCustomerBranchIds,
			BCcDataId[] aCustomerInterestIds,
			BCcDataId[] aCustomerPersonInterestIds,
			BCcDataId[] aCustomerPersonResponsibleUserIds,
			Boolean aIsMainCustomerPerson,
			Boolean aIsPhoneNotAllowed,
			Boolean aIsMobileNotAllowed,
			Boolean aIsPostNotAllowed,
			Boolean aIsEmailNotAllowed,
			String[] aZipCodes,
			String aSearchPattern);

	/**
	 * Get list of currently filtered customer's person
	 *
	 * @param aCustomerId Identifier of the customer
	 * @param aDataFilter task data filter
	 * @return customer  list
	 */
	List<BCiCustomerPersonItemOTO> getCustomerPersonItemList(BCcDataId aCustomerId, BCiDataFilterITO<?> aDataFilter);

	/**
	 * Get currently filtered customer's person total count
	 *
	 * @param aCustomerId Identifier of the customer
	 * @param aDataFilter task data filter
	 * @return total count
	 */
	Long getCustomerPersonItemCount(BCcDataId aCustomerId, BCiDataFilterITO<?> aDataFilter);

	/**
	 * Inserts customer person interests
	 *
	 * @param aCustomerPersonInterestEO Customer person interest
	 * @return reloaded customer person interest
	 */
	BCcCustomerPersonInterestEO insertCustomerPersonInterest(BCcCustomerPersonInterestEO aCustomerPersonInterestEO);

	/**
	 * Deletes the customer person interests
	 *
	 * @param aCustomerPersonInterestEO Customer person interest EO
	 */
	void deleteCustomerPersonInterest(BCcCustomerPersonInterestEO aCustomerPersonInterestEO);

	/**
	 * Inserts customer person responsible persons
	 *
	 * @param aCustomerPersonResponsiblePersonEO Customer person responsible person
	 * @return reloaded customer person responsible person
	 */
	BCcCustomerPersonResponsiblePersonEO insertCustomerPersonResponsiblePerson(
			BCcCustomerPersonResponsiblePersonEO aCustomerPersonResponsiblePersonEO);

	/**
	 * Deletes the customer person responsible persons
	 *
	 * @param aCustomerPersonResponsiblePersonEO Customer person responsible person EO
	 */
	void deleteCustomerPersonResponsiblePerson(BCcCustomerPersonResponsiblePersonEO aCustomerPersonResponsiblePersonEO);

	/**
	 * Gets the customer person opt-in email
	 *
	 * @param aCustomerPersonOptInEmailId ID
	 * @param aLockMode lock mode
	 * @return found EO
	 */
	BCcCustomerPersonOptInEmailEO getCustomerPersonOptInEmail(BCcDataId aCustomerPersonOptInEmailId, LockMode aLockMode);

	/**
	 * Inserts customer person opt-in email EO
	 *
	 * @param aCustomerPersonOptInEmailEO EO to insert
	 * @return reloaded EO
	 */
	BCcCustomerPersonOptInEmailEO insertCustomerPersonOptInEmail(BCcCustomerPersonOptInEmailEO aCustomerPersonOptInEmailEO);

	/* Customer user */

	/**
	 * Gets customer user
	 *
	 * @param aCustomerUserId Identifier of the customer user
	 * @param aLockMode Lock mode
	 * @return customer user
	 */
	BCcCustomerUserEO getCustomerUser(BCcDataId aCustomerUserId, LockMode aLockMode);

	/**
	 * Finds customer user of the given customer
	 *
	 * @param aCustomerId Identifier of the customer
	 * @param aUserId Identifier of the user
	 * @return found customer user or <code>null</code> if the customer user was not found
	 */
	BCcCustomerUserEO findCustomerUser(BCcDataId aCustomerId, BCcDataId aUserId);

	/**
	 * Finds customer user of the given customer
	 *
	 * @param aCustomerId Identifier of the customer
	 * @param aPasswordEncryptionType password encryption type
	 * @param aUserPassword the user password
	 * @return found customer user or <code>null</code> if the customer user was not found
	 */
	BCcCustomerUserEO findCustomerUser(BCcDataId aCustomerId, BCnPasswordEncryptionType aPasswordEncryptionType, String aUserPassword);

	/**
	 * Finds customer user of the given customer
	 *
	 * @param aCustomerId Identifier of the customer
	 * @param aPasswordEncryptionTypeCollection collection of password encryption type
	 * @param aUserPassword the user password
	 * @return found customer user or <code>null</code> if the customer user was not found
	 */
	List<BCcCustomerUserEO> getCustomerUserList(
			BCcDataId aCustomerId,
			Collection<BCnPasswordEncryptionType> aPasswordEncryptionTypeCollection,
			String aUserPassword);

	/**
	 * Inserts customer user
	 *
	 * @param aCustomerUserEO Customer user
	 * @return reloaded customer user
	 */
	BCcCustomerUserEO insertCustomerUser(BCcCustomerUserEO aCustomerUserEO);

	/**
	 * Deletes the customer user
	 *
	 * @param aCustomerUserEO Customer user EO
	 */
	void deleteCustomerUser(BCcCustomerUserEO aCustomerUserEO);

	/**
	 * Resolves the customer user records for the given user
	 *
	 * @param aMandantId Identifier of the mandant
	 * @param aUserId Identifier of the user
	 * @return Array of customer users
	 */
	List<BCcCustomerUserEO> resolveCustomerUserList(BCcDataId aMandantId, BCcDataId aUserId);

	/**
	 * Gets customer user list
	 *
	 * @param aMandantId the mandant
	 * @param aIsConsentToPersonDataProcessingGiven is active
	 * @param aPasswordSentAtEndDate password sent at (if passwordSentAt is null the changeDate is used instead!)
	 * @param aIsPasswordSent password sent
	 * @return customer user list
	 */
	List<BCcCustomerUserEO> getCustomerUserList(
			BCcDataId aMandantId,
			Boolean aIsConsentToPersonDataProcessingGiven,
			Date aPasswordSentAtEndDate,
			Boolean aIsPasswordSent);

	/**
	 * Get list of currently filtered customer's user.
	 *
	 * @param aMandantId Identifier of the mandant
	 * @param aCustomerId Identifier of the customer
	 * @param aDataFilter the data filter
	 * @return customer user  list
	 */
	List<BCiCustomerUserItemOTO> getCustomerUserItemList(
			BCcDataId aMandantId,
			BCcDataId aCustomerId,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Get total count of available customer users.
	 *
	 * @param aMandantId Identifier of the mandant
	 * @param aCustomerId Identifier of the customer
	 * @param aDataFilter the data filter
	 * @return customer user total count
	 */
	Long getCustomerUserCount(
			BCcDataId aMandantId,
			BCcDataId aCustomerId,
			BCiDataFilterITO<?> aDataFilter);

	/* Customer contract */

	/**
	 * Gets customer contract type
	 *
	 * @param aCustomerContractTypeId Identifier of the customer contract type
	 * @return customer contract type
	 */
	BCcCustomerContractTypeEO getCustomerContractType(BCcDataId aCustomerContractTypeId);

	/**
	 * Finds customer contract type by its name
	 *
	 * @param aMandantId mandant ID
	 * @param aContractTypeName customer contract type name
	 * @return customer contract type EO or null
	 */
	BCcCustomerContractTypeEO findCustomerContractType(BCcDataId aMandantId, String aContractTypeName);

	/**
	 * Gets the list of customer contract types
	 *
	 * @param aContractTypeIdCollection the collection of the customer contract type identifiers
	 * @return the list of customer contract types
	 */
	List<BCcCustomerContractTypeEO> getCustomerContractTypeList(Collection<BCcDataId> aContractTypeIdCollection);

	/**
	 * Gets list of customer contract types
	 *
	 * @param aMandantId Identifier of the mandant
	 * @param aUserRole User role
	 * @param aCustomerContractConditionReferenceDate customer contract condition reference date ( customerContractCondition.validSince< 'reference date' < customerContractCondition.validUntil)
	 * @param aActive Active filter
	 * @param aForMandantCustomer Indicates whether contract types for mandant customers will be
	 * 		considered
	 * @param aForNonMandantCustomer Indicates whether contract types for non-mandant customers will
	 * 		be considered
	 * @return customer contract type
	 */
	List<BCcCustomerContractTypeEO> getCustomerContractTypeList(
			BCcDataId aMandantId,
			BCnUserRole aUserRole,
			Date aCustomerContractConditionReferenceDate,
			Boolean aActive,
			Boolean aForMandantCustomer,
			Boolean aForNonMandantCustomer);

	/**
	 * Gets the customer contract condition
	 *
	 * @param aCustomerContractConditionId Identifier of the customer contract condition
	 * @param aLockMode the lock mode
	 * @return the customer contract condition
	 */
	BCcCustomerContractConditionEO getCustomerContractCondition(BCcDataId aCustomerContractConditionId, LockMode aLockMode);

	/**
	 * Finds the customer contract condition for the given customer contract type and a customer
	 * contract since date
	 *
	 * @param aCustomerContractTypeId Identifier of the customer contract type
	 * @param aCustomerContractConditionReferenceDate customer contract condition reference date ( customerContractCondition.validSince< 'reference date' < customerContractCondition.validUntil)
	 * @return the customer contract condition or <code>null</code>
	 */
	BCcCustomerContractConditionEO findCustomerContractCondition(
			BCcDataId aCustomerContractTypeId,
			Date aCustomerContractConditionReferenceDate);

	/**
	 * Finds last customer contract condition (ordered by "valid since"). If there is no contract
	 * condition at all, returns <code>null</code>.
	 *
	 * @param aCustomerContractTypeId Identifier of the customer contract type
	 * @return found EO or <code>null</code>
	 */
	BCcCustomerContractConditionEO findLastCustomerContractCondition(BCcDataId aCustomerContractTypeId);

	/**
	 * Resolves the list of customer contract conditions according to given filter criteria
	 *
	 * @param aCustomerContractTypeId Identifier of the customer contract type
	 * @param aCustomerContractValidSinceStartDate The start date of the "valid since" date
	 * @param aCustomerContractValidSinceEndDate The end date of the "valid since" date
	 * @param aCarModelSetId the identifier of the car model set
	 * @param aCarModelId the identifier of the car model
	 * @return the list of customer contract conditions
	 */
	List<BCcCustomerContractConditionEO> resolveCustomerContractConditionList(
			BCcDataId aCustomerContractTypeId,
			Date aCustomerContractValidSinceStartDate,
			Date aCustomerContractValidSinceEndDate,
			BCcDataId aCarModelSetId,
			BCcDataId aCarModelId);

	/**
	 * Inserts customer contract condition
	 *
	 * @param aCustomerContractConditionEO EO to be inserted
	 * @return reloaded EO
	 */
	BCcCustomerContractConditionEO insertCustomerContractCondition(BCcCustomerContractConditionEO aCustomerContractConditionEO);

	/**
	 * Get list of currently filtered customer contract condition
	 *
	 * @param aMandantId Identifier of the mandant
	 * @param aDataFilter customer data filter
	 * @return customer contract condition list
	 */
	List<BCiCustomerContractConditionItemOTO> getCustomerContractConditionItemList(BCcDataId aMandantId, BCiDataFilterITO<?> aDataFilter);

	/**
	 * Get total count of available customer contract conditions
	 *
	 * @param aMandantId Identifier of the mandant
	 * @param aDataFilter customer data filter
	 * @return total count
	 */
	Long getCustomerContractConditionItemCount(BCcDataId aMandantId, BCiDataFilterITO<?> aDataFilter);

	/**
	 * Gets the customer contract condition car model
	 *
	 * @param aCustomerContractConditionCarModelId Identifier of the customer contract condition car
	 * 		model
	 * @return the customer contract condition car model
	 */
	BCcCustomerContractConditionCarModelEO getCustomerContractConditionCarModel(BCcDataId aCustomerContractConditionCarModelId);

	/**
	 * Finds customer contract condition car model
	 *
	 * @param aCustomerContractConditionId Identifier of the customer contract condition
	 * @param aCustomerContractPeriodId Identifier of the customer contract period
	 * @param aCarModelId Identifier of the car model
	 * @return the found customer contract condition car model or <code>null</code>
	 */
	BCcCustomerContractConditionCarModelEO findCustomerContractConditionCarModel(
			BCcDataId aCustomerContractConditionId,
			BCcDataId aCustomerContractPeriodId,
			BCcDataId aCarModelId);

	/**
	 * Inserts customer contract condition car model
	 *
	 * @param aCustomerContractConditionCarModelEO EO to be inserted
	 * @return reloaded EO
	 */
	BCcCustomerContractConditionCarModelEO insertCustomerContractConditionCarModel(
			BCcCustomerContractConditionCarModelEO aCustomerContractConditionCarModelEO);

	/**
	 * Deletes the customer contract condition car model
	 *
	 * @param aCustomerContractConditionCarModelEO EO to be inserted
	 */
	void deleteCustomerContractConditionCarModel(BCcCustomerContractConditionCarModelEO aCustomerContractConditionCarModelEO);

	/**
	 * Gets customer contract condition car model list
	 *
	 * @param aCustomerContractConditionId customer contract condition id
	 * @param aCustomerContractPeriodId customer contract period id
	 * @param aExcludedCustomerContractConditionCarModelIdCollection excluded customer contract condition car model id collection
	 * @param aCarModelAttributeState the car model attribute state
	 * @param aSignificant significant filter
	 * @param aSearchPattern the search pattern
	 * @return customer contract condition car model list
	 */
	List<BCcCustomerContractConditionCarModelEO> getCustomerContractConditionCarModelList(
			BCcDataId aCustomerContractConditionId,
			BCcDataId aCustomerContractPeriodId,
			Collection<BCcDataId> aExcludedCustomerContractConditionCarModelIdCollection,
			BCnCarModelAttributeState aCarModelAttributeState,
			Boolean aSignificant,
			String aSearchPattern);

	/**
	 * Resolves the maximal number of the sort order for customer contract condition car model
	 *
	 * @param aCustomerContractConditionId the identifier of the customer contract condition
	 * @return the maximal number of the sort order
	 */
	Integer resolveMaximalCustomerContractConditionCarModelSortOrder(BCcDataId aCustomerContractConditionId);

	/**
	 * Resolves the list of customer contract condition car models
	 *
	 * @param aCustomerContractConditionId the identifier of the customer contract condition
	 * @param aCustomerContractPeriodId the identifier of the customer contract period
	 * @return the list of customer contract condition car models
	 */
	List<BCcCustomerContractConditionCarModelEO> resolveCustomerContractConditionCarModelList(
			BCcDataId aCustomerContractConditionId,
			BCcDataId aCustomerContractPeriodId);

	/**
	 * Finds customer contract condition volume bonus record for the number of cars
	 *
	 * @param aCustomerContractConditionId the identifier of the customer contract condition
	 * @param aCarCount The number of cars
	 * @return found record or <code>null</code>
	 */
	BCcCustomerContractConditionVolumeBonusEO findCustomerContractConditionVolumeBonus(
			BCcDataId aCustomerContractConditionId,
			Integer aCarCount);

	/**
	 * Inserts customer contract condition volume bonus
	 *
	 * @param aCustomerContractConditionVolumeBonusEO EO to be inserted
	 * @return reloaded EO
	 */
	BCcCustomerContractConditionVolumeBonusEO insertCustomerContractConditionVolumeBonus(
			BCcCustomerContractConditionVolumeBonusEO aCustomerContractConditionVolumeBonusEO);

	/**
	 * Gets the customer contract condition special bonus record
	 *
	 * @param aCustomerContractConditionSpecialBonusId the identifier of the customer contract
	 * 		condition special bonus
	 * @param aLockMode The lock mode
	 * @return the record
	 */
	BCcCustomerContractConditionSpecialBonusEO getCustomerContractConditionSpecialBonus(
			BCcDataId aCustomerContractConditionSpecialBonusId,
			LockMode aLockMode);

	/**
	 * Inserts the customer contract condition special bonus
	 *
	 * @param aCustomerContractConditionSpecialBonusEO EO to be inserted
	 * @return reloaded EO
	 */
	BCcCustomerContractConditionSpecialBonusEO insertCustomerContractConditionSpecialBonus(
			BCcCustomerContractConditionSpecialBonusEO aCustomerContractConditionSpecialBonusEO);

	/**
	 * Finds customer contract condition car model bonus records for the given car model
	 *
	 * @param aCustomerContractConditionCarModelId the identifier of the customer contract condition
	 * 		car model
	 * @param aDependentValue Dependent value (discount or car count - depending on the customer
	 * 		contract type)
	 * @param aOnlyDefault Only default record will be considered
	 * @return found record or <code>null</code>
	 */
	BCcCustomerContractConditionCarModelBonusEO findCustomerContractConditionCarModelBonus(
			BCcDataId aCustomerContractConditionCarModelId,
			BigDecimal aDependentValue,
			boolean aOnlyDefault);

	/**
	 * Inserts customer contract car model bonus
	 *
	 * @param aCustomerContractConditionCarModelBonusEO EO to be inserted
	 * @return reloaded EO
	 */
	BCcCustomerContractConditionCarModelBonusEO insertCustomerContractConditionCarModelBonus(
			BCcCustomerContractConditionCarModelBonusEO aCustomerContractConditionCarModelBonusEO);

	/**
	 * Gets customer contract
	 *
	 * @param aCustomerContractId Identifier of the customer contract
	 * @param aLockMode Lock mode
	 * @return customer contract
	 */
	BCcCustomerContractEO getCustomerContract(BCcDataId aCustomerContractId, LockMode aLockMode);

	/**
	 * Inserts new customer contract
	 *
	 * @param aCustomerContractEO Customer contract EO
	 * @param aCustomerContractHistoryEO Customer contract history EO
	 * @return reloaded customer contract
	 */
	BCcCustomerContractEO insertCustomerContract(
			BCcCustomerContractEO aCustomerContractEO,
			BCcCustomerContractHistoryEO aCustomerContractHistoryEO);

	/**
	 * Updates the customer contract
	 *
	 * @param aCustomerContractEO Customer contract EO
	 * @param aCustomerContractHistoryEO Customer contract history EO
	 */
	void updateCustomerContract(BCcCustomerContractEO aCustomerContractEO, BCcCustomerContractHistoryEO aCustomerContractHistoryEO);

	/**
	 * Deletes the customer contract
	 *
	 * @param aCustomerContractEO Customer contract EO
	 */
	void deleteCustomerContract(BCcCustomerContractEO aCustomerContractEO);

	/**
	 * Gets the customer contract list
	 *
	 * @param aCustomerContractIdCollection the collection of the customer contract identifiers
	 * @return the customer contract list
	 */
	List<BCcCustomerContractEO> getCustomerContractList(Collection<BCcDataId> aCustomerContractIdCollection);

	/**
	 * Resolves the list of customer contracts for given customer which lie in the specified
	 * time-range
	 *
	 * @param aMandantId the identifier of the mandant
	 * @param aCustomerId Identifier of the customer
	 * @param aValidSince Valid since date
	 * @param aValidUntil Valid until date
	 * @param aCustomerContractStates The list of customer contract states. Only these states are
	 * 		considered.
	 * @return the list of customer contracts
	 */
	List<BCcCustomerContractEO> resolveCustomerContractList(
			BCcDataId aMandantId,
			BCcDataId aCustomerId,
			Date aValidSince,
			Date aValidUntil,
			BCnCustomerContractState... aCustomerContractStates);

	/**
	 * Resolves the number of customer contracts according to the given conditions
	 *
	 * @param aMandantId Identifier of the mandant
	 * @param aDealerIds Array of the dealer identifiers
	 * @param aExcludedCustomerIds Array of the excluded customer identifiers
	 * @param aCustomerDealerConditions Array of customer dealer conditions
	 * @param aValidSinceStartDate Start date of the valid since
	 * @param aValidSinceEndDate End date of the valid since
	 * @param aValidUntilStartDate Start date of the valid until
	 * @param aValidUntilEndDate End date of the valid until
	 * @param aContractStates Array of the contract states
	 * @param aContractStateChangedAtStartDate Start date of contract state changed at
	 * @param aContractStateChangedAtEndDate End date of contract state changed at
	 * @param aResponsibleSalesAreaKamUserId The identifier of the responsible sales area KAM user
	 * @param aResponsibleSalesAreaB2bUserId The identifier of the responsible sales area B2B user
	 * @param aResponsibleUserRoles Array of responsible user roles
	 * @param aContractExtensionType Contract extension type
	 * @return the number of customer contracts
	 */
	Integer resolveCustomerContractCount(
			BCcDataId aMandantId,
			BCcDataId[] aDealerIds,
			BCcDataId[] aExcludedCustomerIds,
			BCiCustomerDealerCondition[] aCustomerDealerConditions,
			Date aValidSinceStartDate,
			Date aValidSinceEndDate,
			Date aValidUntilStartDate,
			Date aValidUntilEndDate,
			BCnCustomerContractState[] aContractStates,
			Date aContractStateChangedAtStartDate,
			Date aContractStateChangedAtEndDate,
			BCcDataId aResponsibleSalesAreaKamUserId,
			BCcDataId aResponsibleSalesAreaB2bUserId,
			BCnUserRole[] aResponsibleUserRoles,
			BCnCustomerContractExtensionType aContractExtensionType);

	/**
	 * Get list of currently filtered customer contracts
	 * contracts.
	 *
	 * @param aMandantId Identifier of the mandant
	 * @param aDealerIds Array of dealer identifiers
	 * @param aExcludedCustomerIds Array of excluded customer identifiers
	 * @param aCustomerDealerConditions Array of customer dealer conditions
	 * @param aDataFilter task data filter
	 * @return customer contract list
	 */
	List<BCiCustomerContractItemOTO> getCustomerContractItemList(
			BCcDataId aMandantId,
			BCcDataId[] aDealerIds,
			BCcDataId[] aExcludedCustomerIds,
			BCiCustomerDealerCondition[] aCustomerDealerConditions,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Get total count of available customer contracts.
	 *
	 * @param aMandantId Identifier of the mandant
	 * @param aDealerIds Array of dealer identifiers
	 * @param aExcludedCustomerIds Array of excluded customer identifiers
	 * @param aCustomerDealerConditions Array of customer dealer conditions
	 * @param aDataFilter task data filter
	 * @return customer contract count
	 */
	Long getCustomerContractItemCount(
			BCcDataId aMandantId,
			BCcDataId[] aDealerIds,
			BCcDataId[] aExcludedCustomerIds,
			BCiCustomerDealerCondition[] aCustomerDealerConditions,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Gets customer contract
	 *
	 * @param aCustomerContractPeriodId Identifier of the customer contract period
	 * @param aLockMode Lock mode
	 * @return customer contract period
	 */
	BCcCustomerContractPeriodEO getCustomerContractPeriod(BCcDataId aCustomerContractPeriodId, LockMode aLockMode);

	/**
	 * Finds customer contract period
	 *
	 * @param aCustomerContractId Identifier of the customer contract
	 * @param aReferenceDate The reference date has to fit the customer contract period
	 * @return the customer contract period or <code>null</code>
	 */
	BCcCustomerContractPeriodEO findCustomerContractPeriod(BCcDataId aCustomerContractId, Date aReferenceDate);

	/**
	 * Finds customer contract period
	 *
	 * @param aCustomerId Identifier of the customer
	 * @param aCustomerContractTypeId Identifier of the customer contract type
	 * @param aReferenceDate The reference date has to fit the customer contract period
	 * @param aCustomerContractStates Array of customer contract states
	 * @return the customer contract period or <code>null</code>
	 */
	BCcCustomerContractPeriodEO findCustomerContractPeriod(
			BCcDataId aCustomerId,
			BCcDataId aCustomerContractTypeId,
			Date aReferenceDate,
			BCnCustomerContractState[] aCustomerContractStates);

	/**
	 * Inserts customer contract period
	 *
	 * @param aCustomerContractPeriodEO Customer contract period
	 * @return reloaded customer contract period
	 */
	BCcCustomerContractPeriodEO insertCustomerContractPeriod(BCcCustomerContractPeriodEO aCustomerContractPeriodEO);

	/**
	 * Deletes customer contract period
	 *
	 * @param aCustomerContractPeriodEO Customer contract period
	 */
	void deleteCustomerContractPeriod(BCcCustomerContractPeriodEO aCustomerContractPeriodEO);

	/**
	 * Gets the array contained customer contract periods
	 *
	 * @param aCustomerContractId the identifier of the customer contract
	 * @param aCustomerContractPeriodIds the list of the customer contract period identifiers
	 * @return the list with customer contract periods
	 */
	List<BCcCustomerContractPeriodEO> getCustomerContractPeriodList(BCcDataId aCustomerContractId, BCcDataId... aCustomerContractPeriodIds);

	/**
	 * Gets list of customer contract period
	 *
	 * @param aMandantId mandant id
	 * @param aCarModelType car model type
	 * @param aContractPeriodValidSinceStartDate contract period valid since start date
	 * @param aContractPeriodValidSinceEndDate contract period valid since end date
	 * @param aStartChangeDate start change date
	 * @param aEndChangeDate end change date
	 * @param aCarModelIdList car model id list
	 * @param aCustomerContractStates customer contract states
	 * @return the list of customer contract period
	 */
	List<BCcCustomerContractPeriodEO> getCustomerContractPeriodList(
			BCcDataId aMandantId,
			BCnCarModelType aCarModelType,
			Date aContractPeriodValidSinceStartDate,
			Date aContractPeriodValidSinceEndDate,
			Date aStartChangeDate,
			Date aEndChangeDate,
			List<BCcDataId> aCarModelIdList,
			BCnCustomerContractState... aCustomerContractStates);

	/**
	 * Gets list of customer contract period
	 *
	 * @param aCarModelSetId car model set id
	 * @param aCarModelIdList car model id list
	 * @param aContractPeriodValidSinceStartDate the contract period "Valid since" - start date
	 * @param aContractPeriodValidSinceEndDate the contract period "Valid since" - end date
	 * @param aCustomerContractStates customer contract states
	 * @return the list of customer contract period
	 */
	List<BCcCustomerContractPeriodEO> getCustomerContractPeriodList(
			BCcDataId aCarModelSetId,
			List<BCcDataId> aCarModelIdList,
			Date aContractPeriodValidSinceStartDate,
			Date aContractPeriodValidSinceEndDate,
			BCnCustomerContractState... aCustomerContractStates);

	/**
	 * Resolves the list of customer contract periods
	 *
	 * @param aMandantId Identifier of the mandant
	 * @param aCustomerContractTypeId customer contract type id
	 * @param aContractValidSinceStartDate the contract "Valid since" - start date
	 * @param aContractValidSinceEndDate the contract "Valid since" - end date
	 * @param aContractPeriodValidSinceStartDate the contract period "Valid since" - start date
	 * @param aContractPeriodValidSinceEndDate the contract period "Valid since" - end date
	 * @param aOverlappedCustomerContractConditions Indicates whether there are considered only such
	 * 		customer contract periods which cover more then one customer contract condition
	 * @return the list of customer contract periods
	 */
	List<BCcCustomerContractPeriodEO> resolveCustomerContractPeriodList(
			BCcDataId aMandantId,
			BCcDataId aCustomerContractTypeId,
			Date aContractValidSinceStartDate,
			Date aContractValidSinceEndDate,
			Date aContractPeriodValidSinceStartDate,
			Date aContractPeriodValidSinceEndDate,
			boolean aOverlappedCustomerContractConditions);

	/**
	 * Inserts customer contract advertising subsidy
	 *
	 * @param aCustomerContractAdvertisingSubsidyEO Customer contract advertising subsidy
	 * @return reloaded customer contract advertising subsidy
	 */
	BCcCustomerContractAdvertisingSubsidyEO insertCustomerContractAdvertisingSubsidy(
			BCcCustomerContractAdvertisingSubsidyEO aCustomerContractAdvertisingSubsidyEO);

	/**
	 * Deletes customer contract advertising subsidy
	 *
	 * @param aCustomerContractAdvertisingSubsidyEO Customer contract advertising subsidy
	 */
	void deleteCustomerContractAdvertisingSubsidy(BCcCustomerContractAdvertisingSubsidyEO aCustomerContractAdvertisingSubsidyEO);

	/**
	 * Inserts customer contract special bonus
	 *
	 * @param aCustomerContractSpecialBonusEO Customer contract special bonus
	 * @return reloaded customer contract special bonus
	 */
	BCcCustomerContractSpecialBonusEO insertCustomerContractSpecialBonus(BCcCustomerContractSpecialBonusEO aCustomerContractSpecialBonusEO);

	/**
	 * Deletes customer contract special bonus
	 *
	 * @param aCustomerContractSpecialBonusEO Customer contract special bonus
	 */
	void deleteCustomerContractSpecialBonus(BCcCustomerContractSpecialBonusEO aCustomerContractSpecialBonusEO);

	/**
	 * Deletes all customer contract special bonuses for the customer contract period
	 *
	 * @param aCustomerContractPeriodEO Customer contract period
	 */
	void deleteAllCustomerContractSpecialBonuses(BCcCustomerContractPeriodEO aCustomerContractPeriodEO);

	/**
	 * Gets customer contract car model bonus
	 *
	 * @param aCustomerContractCarModelBonusId Identifier of the customer contract car model bonus
	 * @param aLockMode Lock mode
	 * @return customer contract car model bonus
	 */
	BCcCustomerContractCarModelBonusEO getCustomerContractCarModelBonus(BCcDataId aCustomerContractCarModelBonusId, LockMode aLockMode);

	/**
	 * Inserts customer contract car model bonus
	 *
	 * @param aCustomerContractCarModelBonusEO Customer contract car model bonus
	 * @return reloaded customer contract car model bonus
	 */
	BCcCustomerContractCarModelBonusEO insertCustomerContractCarModelBonus(BCcCustomerContractCarModelBonusEO aCustomerContractCarModelBonusEO);

	/**
	 * Deletes customer contract car model bonus
	 *
	 * @param aCustomerContractCarModelBonusEO Customer contract car model bonus
	 */
	void deleteCustomerContractCarModelBonus(BCcCustomerContractCarModelBonusEO aCustomerContractCarModelBonusEO);

	/**
	 * Gets the customer contract car model bonus list
	 *
	 * @param aCustomerContractCarModelBonusIdCollection the collection of the customer contract car model bonus identifiers
	 * @return the customer contract car model bonus list
	 */
	List<BCcCustomerContractCarModelBonusEO> getCustomerContractCarModelBonusList(Collection<BCcDataId> aCustomerContractCarModelBonusIdCollection);

	/**
	 * Resolves the list of car model bonuses for given customer contract period
	 *
	 * @param aCustomerContractPeriodId Identifier of the customer contract period
	 * @param aOnlyCarModelsWithCarBonusApplication Indicates that only car models with assigned
	 * 		application are considered
	 * @return the list of car model bonuses
	 */
	List<BCcCustomerContractCarModelBonusEO> resolveCustomerContractCarModelBonusList(
			BCcDataId aCustomerContractPeriodId,
			boolean aOnlyCarModelsWithCarBonusApplication);

	/**
	 * Copies all customer contract car model bonuses
	 *
	 * @param aSourceCustomerContractPeriodEO Source customer contract period
	 * @param aTargetCustomerContractPeriodEO Target customer contract period
	 */
	void copyAllCustomerContractCarModelBonuses(
			BCcCustomerContractPeriodEO aSourceCustomerContractPeriodEO,
			BCcCustomerContractPeriodEO aTargetCustomerContractPeriodEO);

	/**
	 * Deletes all customer contract car model bonuses for the customer contract period
	 *
	 * @param aCustomerContractPeriodEO Customer contract period
	 */
	void deleteAllCustomerContractCarModelBonuses(BCcCustomerContractPeriodEO aCustomerContractPeriodEO);

	/**
	 * Inserts customer contract car model bonus advertising subsidy
	 *
	 * @param aCustomerContractCarModelBonusAdvertisingSubsidyEO Customer contract car model bonus
	 * 		advertising subsidy
	 * @return reloaded customer contract car model bonus advertising subsidy
	 */
	BCcCustomerContractCarModelBonusAdvertisingSubsidyEO insertCustomerContractCarModelBonusAdvertisingSubsidy(
			BCcCustomerContractCarModelBonusAdvertisingSubsidyEO aCustomerContractCarModelBonusAdvertisingSubsidyEO);

	/**
	 * Deletes customer contract car model bonus advertising subsidy
	 *
	 * @param aCustomerContractCarModelBonusAdvertisingSubsidyEO Customer contract car model bonus
	 * 		advertising subsidy
	 */
	void deleteCustomerContractCarModelBonusAdvertisingSubsidy(
			BCcCustomerContractCarModelBonusAdvertisingSubsidyEO aCustomerContractCarModelBonusAdvertisingSubsidyEO);

	/**
	 * Resolves the maximal sales contract date for the customer contract or the customer contract
	 * period
	 *
	 * @param aCustomerContractId Identifier of the customer contract
	 * @param aCustomerContractPeriodId Identifier of the customer contract period
	 * @param aSalesContractStartDate the sales contract start date
	 * @param aSalesContractEndDate the sales contract end date
	 * @return the maximal sales contract date
	 */
	Date resolveMaximalCarBonusApplicationSalesContractDate(
			BCcDataId aCustomerContractId,
			BCcDataId aCustomerContractPeriodId,
			Date aSalesContractStartDate,
			Date aSalesContractEndDate);

	/**
	 * Resolves whether exists any car bonus application for the customer contract
	 *
	 * @param aCustomerContractId Identifier of the customer contract
	 * @return <code>true</code> if any car bonus application exists; <code>false</code> otherwise
	 */
	boolean resolveCustomerContractCarBonusApplicationExists(BCcDataId aCustomerContractId);

	/**
	 * Resolves number of car bonus applications for the customer contract
	 *
	 * @param aCustomerContractId Identifier of the customer contract
	 * @param aCustomerContractCarModelBonusId Identifier of the customer contract car model bonus
	 * @param aCustomerContractConditionCarModelId Identifier of the customer contract condition car model
	 * @param aCarModelId Identifier of the car model
	 * @param aCarBonusApplicationStates Array of accepted car bonus application states
	 * @return the number of car bonus applications
	 */
	Integer resolveCustomerContractCarBonusApplicationCount(
			BCcDataId aCustomerContractId,
			BCcDataId aCustomerContractCarModelBonusId,
			BCcDataId aCustomerContractConditionCarModelId,
			BCcDataId aCarModelId,
			BCnCarBonusApplicationState... aCarBonusApplicationStates);

	/**
	 * Resolves number of car bonus applications for the customer contract which have been already
	 * exported
	 *
	 * @param aCustomerContractId Identifier of the customer contract
	 * @param aAdvertisingSubsidyType the type of the advertising subsidy
	 * @return the number of car bonus applications
	 */
	Integer resolveExportedCustomerContractAdvertisingSubsidyCarBonusApplicationCount(
			BCcDataId aCustomerContractId,
			BCnCustomerContractAdvertisingSubsidyType aAdvertisingSubsidyType);

	/* Customer contract employee certificate */

	/**
	 * Gets customer contract employee certificate
	 *
	 * @param aCustomerContractEmployeeCertificateId Identifier of the customer contract employee
	 * 		certificate
	 * @param aLockMode Lock mode
	 * @return customer contract employee certificate
	 */
	BCcCustomerContractEmployeeCertificateEO getCustomerContractEmployeeCertificate(
			BCcDataId aCustomerContractEmployeeCertificateId,
			LockMode aLockMode);

	/**
	 * Inserts new customer contract employee certificate
	 *
	 * @param aCustomerContractEmployeeCertificateEO Customer contract employee certificate EO
	 * @return reloaded customer contract employee certificate
	 */
	BCcCustomerContractEmployeeCertificateEO insertCustomerContractEmployeeCertificate(
			BCcCustomerContractEmployeeCertificateEO aCustomerContractEmployeeCertificateEO);

	/**
	 * Deletes the customer contract employee certificate
	 *
	 * @param aCustomerContractEmployeeCertificateEO Customer contract employee certificate EO
	 */
	void deleteCustomerContractEmployeeCertificate(BCcCustomerContractEmployeeCertificateEO aCustomerContractEmployeeCertificateEO);

	/**
	 * Get list of currently filtered customer contract employee certificates
	 *
	 * @param aCustomerId Identifier of the customer
	 * @param aDataFilter the data filter
	 * @return customer contract employee certificate item list
	 */
	List<BCiCustomerContractEmployeeCertificateItemOTO> getCustomerContractEmployeeCertificateItemList(
			BCcDataId aCustomerId,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Get total count of available customer contract employee certificates.
	 *
	 * @param aCustomerId Identifier of the customer
	 * @param aDataFilter the data filter
	 * @return total count of available customer contract employee certificates.
	 */
	Long getCustomerContractEmployeeCertificateItemCount(BCcDataId aCustomerId, BCiDataFilterITO<?> aDataFilter);

	/* Customer performance */

	/**
	 * Get list of currently filtered customer performance items.
	 *
	 * @param aMandantId Identifier of the mandant
	 * @param aDealerIds Array of dealer identifiers
	 * @param aIsDealerBroker the filter for the "dealer broker" flag
	 * @param aExcludedCustomerIds Array of excluded customer identifiers
	 * @param aCustomerDealerConditions Array of customer dealer conditions
	 * @param aCustomerTypes the array of the customer types
	 * @param aCustomerClassificationExists the filter for the
	 * 		"null"/"not null customer classification" flag
	 * @param aLastCustomerContractMinimalDate last customer contract minimal date
	 * @param aDataFilter the data filter
	 * @param aIncludeTotal It indicates whether the total line is icluded
	 * @return list of currently filtered customer performance items.
	 */
	List<BCiCustomerPerformanceItemOTO> getCustomerPerformanceItemList(
			BCcDataId aMandantId,
			BCcDataId[] aDealerIds,
			Boolean aIsDealerBroker,
			BCcDataId[] aExcludedCustomerIds,
			BCiCustomerDealerCondition[] aCustomerDealerConditions,
			BCnCustomerType[] aCustomerTypes,
			Boolean aCustomerClassificationExists,
			Date aLastCustomerContractMinimalDate,
			BCiDataFilterITO<?> aDataFilter,
			boolean aIncludeTotal);

	/**
	 * Get total count of available customer performance items.
	 *
	 * @param aMandantId Identifier of the mandant
	 * @param aDealerIds Array of dealer identifiers
	 * @param aIsDealerBroker the filter for the "dealer broker" flag
	 * @param aExcludedCustomerIds Array of excluded customer identifiers
	 * @param aCustomerDealerConditions Array of customer dealer conditions
	 * @param aCustomerTypes the array of the customer types
	 * @param aCustomerClassificationExists the filter for the
	 * 		"null"/"not null customer classification" flag
	 * @param aLastCustomerContractMinimalDate last customer contract minimal date
	 * @param aDataFilter the data filter
	 * @return total count of available customer performance items.
	 */
	Long getCustomerPerformanceItemCount(
			BCcDataId aMandantId,
			BCcDataId[] aDealerIds,
			Boolean aIsDealerBroker,
			BCcDataId[] aExcludedCustomerIds,
			BCiCustomerDealerCondition[] aCustomerDealerConditions,
			BCnCustomerType[] aCustomerTypes,
			Boolean aCustomerClassificationExists,
			Date aLastCustomerContractMinimalDate,
			BCiDataFilterITO<?> aDataFilter);

	/* Customer sales target */

	/**
	 * Inserts customer sales target
	 *
	 * @param aCustomerSalesTargetEO new customer sales target to insert
	 * @return Inserted customer sales target
	 */
	BCcCustomerSalesTargetEO insertCustomerSalesTarget(BCcCustomerSalesTargetEO aCustomerSalesTargetEO);

	/**
	 * Deletes customer sales target
	 *
	 * @param aCustomerSalesTargetEO customer sales target to delete
	 */
	void deleteCustomerSalesTarget(BCcCustomerSalesTargetEO aCustomerSalesTargetEO);

	/**
	 * Gets the list of customer sales targets
	 *
	 * @param aCustomerId Identifier of the customer
	 * @param aYears filtered years
	 * @return customer sales targets
	 */
	List<BCcCustomerSalesTargetEO> getCustomerSalesTargetList(BCcDataId aCustomerId, Integer... aYears);

	/**
	 * Counts customer sales targets
	 *
	 * @param aMandantId Identifier of the mandant
	 * @param aDealerIds Array of dealer identifiers
	 * @param aIsDealerBroker the filter for the "dealer broker" flag
	 * @param aExcludedCustomerIds Array of excluded customer identifiers
	 * @param aCustomerDealerConditions Array of customer dealer conditions
	 * @param aCustomerId Identifier of the customer
	 * @param aCustomerTypes The array of the customer types
	 * @param aCustomerClassificationId Identifier of the customer classification
	 * @param aIsNewCustomer aIsNewCustomer the flag "is new customer"
	 * @param aCustomerContractTypeId Identifier of the customer contract type
	 * @param aLastCustomerContractMinimalDate last customer contract minimal date
	 * @param aResponsibleSalesAreaKamUserIds Identifiers of the sales area responsible uses
	 * @param aYear the sales target year
	 * @param aMonths Array of sales targets months
	 * @return customer sales targets count
	 */
	Long countCustomerSalesTargets(
			BCcDataId aMandantId,
			BCcDataId[] aDealerIds,
			Boolean aIsDealerBroker,
			BCcDataId[] aExcludedCustomerIds,
			BCiCustomerDealerCondition[] aCustomerDealerConditions,
			BCcDataId aCustomerId,
			BCnCustomerType[] aCustomerTypes,
			BCcDataId aCustomerClassificationId,
			Boolean aIsNewCustomer,
			BCcDataId aCustomerContractTypeId,
			Date aLastCustomerContractMinimalDate,
			BCcDataId[] aResponsibleSalesAreaKamUserIds,
			Integer aYear,
			Integer[] aMonths);

	/* External customer */

	/**
	 * Finds external customer EO by ID
	 *
	 * @param aExternalCustomerId ID to look for
	 * @param aLockMode lock mode
	 * @return found EO
	 */
	BCcExternalCustomerEO getExternalCustomer(BCcDataId aExternalCustomerId, LockMode aLockMode);

	/**
	 * Finds external customer for given external system and external customer identification
	 *
	 * @param aExternalSystemId ID of the external system this customer belongs under
	 * @param aExternalCustomerIdent external customer identification to search for
	 * @return found EO or null
	 */
	BCcExternalCustomerEO findExternalCustomer(BCcDataId aExternalSystemId, String aExternalCustomerIdent);

	/**
	 * Finds external customer for given external system and customer identifier
	 *
	 * @param aExternalSystemId ID of the external system this customer belongs under
	 * @param aCustomerId Identifier of the customer
	 * @return found EO or null
	 */
	BCcExternalCustomerEO findExternalCustomer(BCcDataId aExternalSystemId, BCcDataId aCustomerId);

	/**
	 * Inserts external customer
	 *
	 * @param aExternalCustomerEO EO to insert
	 * @return reloaded EO
	 */
	BCcExternalCustomerEO insertExternalCustomer(BCcExternalCustomerEO aExternalCustomerEO);

	/**
	 * Deletes external customer
	 *
	 * @param aExternalCustomerEO EO to delete
	 */
	void deleteExternalCustomer(BCcExternalCustomerEO aExternalCustomerEO);

	/* External customer person */

	/**
	 * Finds external customer person EO by ID
	 *
	 * @param aExternalCustomerPersonId ID to look for
	 * @param aLockMode lock mode
	 * @return found EO
	 */
	BCcExternalCustomerPersonEO getExternalCustomerPerson(BCcDataId aExternalCustomerPersonId, LockMode aLockMode);

	/**
	 * Finds external customer person for given ident
	 *
	 * @param aExternalSystemId ID of the external system this customer person belongs under
	 * @param aExternalCustomerPersonIdent ident to search for
	 * @return found EO or null
	 */
	BCcExternalCustomerPersonEO findExternalCustomerPerson(BCcDataId aExternalSystemId, String aExternalCustomerPersonIdent);

	/**
	 * Inserts external customer person
	 *
	 * @param aExternalCustomerPersonEO EO to insert
	 * @return reloaded EO
	 */
	BCcExternalCustomerPersonEO insertExternalCustomerPerson(BCcExternalCustomerPersonEO aExternalCustomerPersonEO);

	/* Supportive methods */

	/**
	 * Gets the list of zip codes from the customer and customer person data
	 *
	 * @param aMandantId The identifier of the mandant
	 * @param aZipCodeEquals Zip code equals
	 * @param aZipCodeBeginsWith Zip code begins with
	 * @param aStartZipCode Zip code start pattern
	 * @param aEndZipCode Zip code end pattern
	 * @return the list of zip codes
	 */
	List<String> getCustomerOrCustomerPersonZipCodeList(
			BCcDataId aMandantId,
			String aZipCodeEquals,
			String aZipCodeBeginsWith,
			String aStartZipCode,
			String aEndZipCode);
}
