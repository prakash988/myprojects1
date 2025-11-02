package com.bcpraha.prj.psafs.dal.dao.dealer;

import java.util.List;

import org.hibernate.LockMode;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.to.dealer.BCiDealerDocumentItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.dealer.BCiDealerItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.dealer.BCiDealerPersonItemOTO;
import com.bcpraha.prj.psafs.dal.dao.common.BCiCommonDAO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerDocumentEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerPersonEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerStatusEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcExternalDealerPersonEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcUsedCarDealerTypeEO;

/**
 * <p>
 * Title: {@link BCiDealerDAO}
 * </p>
 * <p>
 * Description: Dealer DAO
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
public interface BCiDealerDAO extends BCiCommonDAO {

	/**
	 * Gets dealer
	 *
	 * @param aDealerId Identifier of the dealer
	 * @param aLockMode Lock mode
	 * @return dealer
	 */
	BCcDealerEO getDealer(BCcDataId aDealerId, LockMode aLockMode);

	/**
	 * Finds dealer according to the dealer number
	 *
	 * @param aMandantId Identifier of the mandant
	 * @param aDealerNumber Dealer number
	 * @return found dealer or <code>null</code>
	 */
	BCcDealerEO findDealer(BCcDataId aMandantId, String aDealerNumber);

	/**
	 * Finds a dealer according to provided RRDI number
	 *
	 * @param aMandantId mandant ID
	 * @param aRrdiNumber the RRDI number
	 * @return found dealer, <code>null</code> if none applicable has been found
	 */
	BCcDealerEO findDealerByRrdiNumber(BCcDataId aMandantId, String aRrdiNumber);

	/**
	 * Gets the list of linked dealers
	 *
	 * @param aDealerId the identifier of the dealer
	 * @return the list of linked dealers
	 */
	List<BCcDealerEO> getLinkedDealerList(BCcDataId aDealerId);

	/**
	 * Finds the dealers of the other mandant
	 *
	 * @param aDealerIds Array of identifiers of the dealer
	 * @param aLinkedMandant the linked mandant
	 * @return list of the linked dealers
	 */
	List<BCcDealerEO> getLinkedDealerList(BCcDataId[] aDealerIds, BCnMandant aLinkedMandant);

	/**
	 * Inserts dealer
	 *
	 * @param aDealerEO Dealer EO
	 * @return reloaded dealer
	 */
	BCcDealerEO insertDealer(BCcDealerEO aDealerEO);

	/**
	 * Deletes dealer data
	 *
	 * @param aDealerEO Dealer EO
	 */
	void deleteDealer(BCcDealerEO aDealerEO);

	/**
	 * Gets a list of dealer that are connected to the provided user for the given mandant.
	 *
	 * @param aMandantId mandant ID
	 * @param aUserId user ID
	 * @param aDealerPersonActive <code>true</code> to consider connection only through active dealer
	 * 		persons, <code>false</code> for the opposite. <code>null</code> to ignore this
	 * 		condition.
	 * @param aSsoUserActive <code>true</code> to consider connection only through active external SSO
	 * 		users, <code>false</code> for the opposite. <code>null</code> to ignore this condition.
	 * @return dealer list
	 */
	List<BCcDealerEO> getDealerListForUser(BCcDataId aMandantId, BCcDataId aUserId, Boolean aDealerPersonActive, Boolean aSsoUserActive);

	/**
	 * Finds dealer data according to specified search pattern
	 *
	 * @param aMandantId Identifier of the mandant
	 * @param aDealerIds Array of dealer identifiers for filtering
	 * @param aMainDealerId Resolves the dealers only for this main dealer
	 * @param aIncludeMainDealer If the main dealer is specified then this flag indicates whether also
	 * 		the main dealer is part of this list
	 * @param aIsMandantDealer Indicates whether the dealer is a mandant dealer
	 * @param aIsOwnedByMandant Indicates whether the dealer is owned by the mandant
	 * @param aIsDealerBroker Indicates whether the dealer is the broker
	 * @param aOnlyMainDealer Indicates whether only main dealers are considered
	 * @param aSearchPattern Search pattern
	 * @return List of found dealers
	 */
	List<BCcDealerEO> resolveDealerList(
			BCcDataId aMandantId,
			BCcDataId[] aDealerIds,
			BCcDataId aMainDealerId,
			Boolean aIncludeMainDealer,
			Boolean aIsMandantDealer,
			Boolean aIsOwnedByMandant,
			Boolean aIsDealerBroker,
			Boolean aOnlyMainDealer,
			String aSearchPattern);

	/**
	 * Finds dealer data according to specified search pattern and returns only projected IDs
	 *
	 * @param aMandantId Identifier of the mandant
	 * @param aDealerIds Array of dealer identifiers for filtering
	 * @param aMainDealerId Resolves the dealers only for this main dealer
	 * @param aIncludeMainDealer If the main dealer is specified then this flag indicates whether also
	 * 		the main dealer is part of this list
	 * @param aIsMandantDealer Indicates whether the dealer is a mandant dealer
	 * @param aIsOwnedByMandant Indicates whether the dealer is owned by the mandant
	 * @param aIsDealerBroker Indicates whether the dealer is the broker
	 * @param aOnlyMainDealer Indicates whether only main dealers are considered
	 * @param aSearchPattern Search pattern
	 * @return List of found dealer IDs
	 */
	List<BCcDataId> resolveDealerIdList(
			BCcDataId aMandantId,
			BCcDataId[] aDealerIds,
			BCcDataId aMainDealerId,
			Boolean aIncludeMainDealer,
			Boolean aIsMandantDealer,
			Boolean aIsOwnedByMandant,
			Boolean aIsDealerBroker,
			Boolean aOnlyMainDealer,
			String aSearchPattern);

	/**
	 * Counts dealer data according to specified search pattern
	 *
	 * @param aMandantId Identifier of the mandant
	 * @param aDealerIds Array of dealer identifiers for filtering
	 * @param aMainDealerId Resolves the dealers only for this main dealer
	 * @param aIncludeMainDealer If the main dealer is specified then this flag indicates whether also
	 * 		the main dealer is part of this list
	 * @param aIsMandantDealer Indicates whether the dealer is a mandant dealer
	 * @param aIsOwnedByMandant Indicates whether the dealer is owned by the mandant
	 * @param aIsDealerBroker Indicates whether the dealer is the broker
	 * @param aOnlyMainDealer Indicates whether only main dealers are considered
	 * @param aSearchPattern Search pattern
	 * @return Count of found dealers
	 */
	Long countDealers(
			BCcDataId aMandantId,
			BCcDataId[] aDealerIds,
			BCcDataId aMainDealerId,
			Boolean aIncludeMainDealer,
			Boolean aIsMandantDealer,
			Boolean aIsOwnedByMandant,
			Boolean aIsDealerBroker,
			Boolean aOnlyMainDealer,
			String aSearchPattern);

	/**
	 * Get list of currently filtered dealers.
	 *
	 * @param aMandantId Identifier of the mandant
	 * @param aDealerId Identifier of the dealer
	 * @param aIsDealerBroker the filter for the "dealer broker" flag
	 * @return dealer data list
	 */
	BCiDealerItemOTO getDealerItem(
			BCcDataId aMandantId,
			BCcDataId aDealerId,
			Boolean aIsDealerBroker);

	/**
	 * Get list of currently filtered dealers.
	 *
	 * @param aMandantId Identifier of the mandant
	 * @param aDealerIds Array of the dealer identifiers
	 * @param aIsDealerBroker the filter for the "dealer broker" flag
	 * @param aDataFilter data filter
	 * @return dealer data list
	 */
	List<BCiDealerItemOTO> getDealerItemList(
			BCcDataId aMandantId,
			BCcDataId[] aDealerIds,
			Boolean aIsDealerBroker,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Get total count of available dealers.
	 *
	 * @param aMandantId Identifier of the mandant
	 * @param aDealerIds Array of the dealer identifiers
	 * @param aIsDealerBroker the filter for the "dealer broker" flag
	 * @param aDataFilter data filter
	 * @return dealer data list
	 */
	Long getDealerCount(
			BCcDataId aMandantId,
			BCcDataId[] aDealerIds,
			Boolean aIsDealerBroker,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Finds dealer status according to the dealer status code
	 *
	 * @param aDealerStatusCode Dealer status code
	 * @return found dealer status or <code>null</code>
	 */
	BCcDealerStatusEO findDealerStatus(String aDealerStatusCode);

	/**
	 * Inserts dealer status
	 *
	 * @param aDealerStatusEO Dealer status EO
	 * @return reloaded dealer status
	 */
	BCcDealerStatusEO insertDealerStatus(BCcDealerStatusEO aDealerStatusEO);

	/**
	 * Finds used car dealer type according to the used car dealer type code
	 *
	 * @param aUsedCarDealerTypeCode Used car dealer type code
	 * @return found used car dealer type or <code>null</code>
	 */
	BCcUsedCarDealerTypeEO findUsedCarDealerType(String aUsedCarDealerTypeCode);

	/**
	 * Inserts used car dealer type
	 *
	 * @param aUsedCarDealerTypeEO Used car dealer type EO
	 * @return reloaded used car dealer type
	 */
	BCcUsedCarDealerTypeEO insertUsedCarDealerType(BCcUsedCarDealerTypeEO aUsedCarDealerTypeEO);

	/**
	 * Gets dealer person
	 *
	 * @param aDealerPersonId Identifier of the dealer person
	 * @param aLockMode Lock mode
	 * @return dealer person
	 */
	BCcDealerPersonEO getDealerPerson(BCcDataId aDealerPersonId, LockMode aLockMode);

	/**
	 * Finds dealer person of the given dealer
	 *
	 * @param aDealerId Identifier of the dealer
	 * @param aFirstName First name
	 * @param aLastName Last name
	 * @return found dealer person or <code>null</code> if the dealer person was not found or there
	 * 		are more dealer persons
	 */
	BCcDealerPersonEO findDealerPerson(BCcDataId aDealerId, String aFirstName, String aLastName);

	/**
	 * Finds dealer person of the given dealer
	 *
	 * @param aDealerId Identifier of the dealer
	 * @param aUserId Identifier of the user
	 * @return found dealer person or <code>null</code> if the dealer person was not found
	 */
	BCcDealerPersonEO findDealerPerson(BCcDataId aDealerId, BCcDataId aUserId);

	/**
	 * Finds a dealer person according to provided external SSO user
	 *
	 * @param aDealerId dealer ID
	 * @param aExternalSsoUserId the external SSO user id
	 * @return found dealer person, <code>null</code> if none applicable located
	 */
	BCcDealerPersonEO findDealerPersonForExternalSsoUser(BCcDataId aDealerId, BCcDataId aExternalSsoUserId);

	/**
	 * Resolves the dealer person records for the given user
	 *
	 * @param aMandantId Identifier of the mandant
	 * @param aUserId Identifier of the user
	 * @return Array of dealer persons
	 */
	List<BCcDealerPersonEO> resolveDealerPersonList(BCcDataId aMandantId, BCcDataId aUserId);

	/**
	 * Resolves all dealer persons that reference the given SSO user
	 *
	 * @param aMandantId mandant ID
	 * @param aExternalSsoUserId the SSO user to search by
	 * @return all dealer persons that reference the given SSO user
	 */
	List<BCcDealerPersonEO> resolveDealerPersonForExternalSsoUserList(BCcDataId aMandantId, BCcDataId aExternalSsoUserId);

	/**
	 * Resolves whether the dealer person is referenced or not
	 *
	 * @param aDealerPersonId Identifier of the dealer person
	 * @return <code>true</code> if the dealer person is referenced or not
	 */
	boolean resolveIsDealerPersonReferenced(BCcDataId aDealerPersonId);

	/**
	 * Inserts dealer person
	 *
	 * @param aDealerPersonEO Dealer person
	 * @return reloaded dealer person
	 */
	BCcDealerPersonEO insertDealerPerson(BCcDealerPersonEO aDealerPersonEO);

	/**
	 * Deletes the dealer person
	 *
	 * @param aDealerPersonEO Dealer person EO
	 */
	void deleteDealerPerson(BCcDealerPersonEO aDealerPersonEO);

	/**
	 * Finds dealer persons data according to specified search pattern
	 *
	 * @param aDealerId Identifier of the dealer
	 * @param aSearchPattern Search pattern
	 * @param aActive Indicates whether only active dealer persons are considered
	 * @param aSsoUserAttached only get dealer persons with SSO user associated with them
	 * @return List of found dealer persons
	 */
	List<BCcDealerPersonEO> resolveDealerPersonList(BCcDataId aDealerId, String aSearchPattern, Boolean aActive, Boolean aSsoUserAttached);

	/**
	 * Counts dealer persons
	 *
	 * @param aMandantId mandant ID
	 * @param aDealerId dealer ID
	 * @return count
	 */
	Long countDealerPersons(BCcDataId aMandantId, BCcDataId aDealerId);

	/**
	 * Get list of currently filtered dealer's person.
	 *
	 * @param aDealerId Identifier of the dealer
	 * @param aDataFilter task data filter
	 * @return dealer data list
	 */
	List<BCiDealerPersonItemOTO> getDealerPersonItemList(BCcDataId aDealerId, BCiDataFilterITO<?> aDataFilter);

	/**
	 * Get count of currently filtered dealer's person
	 *
	 * @param aDealerId Identifier of the dealer
	 * @param aDataFilter task data filter
	 * @return dealer person count
	 */
	Long getDealerPersonItemCount(BCcDataId aDealerId, BCiDataFilterITO<?> aDataFilter);

	/**
	 * Finds external customer person
	 *
	 * @param aExternalSystemId external system ID
	 * @param aExternalDealerPersonIdent external dealer person ident
	 * @return found EO or null
	 */
	BCcExternalDealerPersonEO findExternalDealerPerson(BCcDataId aExternalSystemId, String aExternalDealerPersonIdent);

	/**
	 * Finds the highest external dealer person identification
	 *
	 * @param aExternalSystemId external system ID
	 * @return found EO or null
	 */
	String findLastExternalDealerPersonIdent(BCcDataId aExternalSystemId);

	/**
	 * Inserts external dealer person
	 *
	 * @param aExternalDealerPersonEO EO to insert
	 * @return reloaded EO
	 */
	BCcExternalDealerPersonEO insertExternalDealerPerson(BCcExternalDealerPersonEO aExternalDealerPersonEO);

	/**
	 * Gets dealer document
	 *
	 * @param aDealerDocumentId dealer document ID
	 * @param aLockMode lock mode
	 * @return dealer document EO
	 */
	BCcDealerDocumentEO getDealerDocument(BCcDataId aDealerDocumentId, LockMode aLockMode);

	/**
	 * Inserts dealer document
	 *
	 * @param aDealerDocumentEO Dealer document
	 * @return reloaded dealer document
	 */
	BCcDealerDocumentEO insertDealerDocument(BCcDealerDocumentEO aDealerDocumentEO);

	/**
	 * Deletes the dealer document
	 *
	 * @param aDealerDocumentEO Dealer document
	 */
	void deleteDealerDocument(BCcDealerDocumentEO aDealerDocumentEO);

	/**
	 * Gets dealer document item list
	 *
	 * @param aDealerId dealer ID
	 * @param aDataFilter data filter
	 * @return document item list
	 */
	List<BCiDealerDocumentItemOTO> getDealerDocumentItemList(BCcDataId aDealerId, BCiDataFilterITO<?> aDataFilter);

	/**
	 * Gets dealer item count
	 *
	 * @param aDealerId dealer ID
	 * @param aDataFilter data filter
	 * @return browse data list
	 */
	Long getDealerDocumentItemCount(BCcDataId aDealerId, BCiDataFilterITO<?> aDataFilter);
}
