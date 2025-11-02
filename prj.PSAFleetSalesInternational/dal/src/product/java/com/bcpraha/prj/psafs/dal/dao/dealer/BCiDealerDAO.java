package com.bcpraha.prj.psafs.dal.dao.dealer;

import java.util.Collection;
import java.util.List;

import org.hibernate.LockMode;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.util.datatype.BCcDateRange;
import com.bcpraha.prj.psafs.bl.common.system.BCiMarketMandantCondition;
import com.bcpraha.prj.psafs.bl.common.to.dealer.BCiDealerDocumentItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.dealer.BCiDealerItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.dealer.BCiDealerPersonItemOTO;
import com.bcpraha.prj.psafs.dal.dao.common.BCiCommonDAO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerDocumentEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerPersonEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerSalesAreaEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcExternalDealerEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcExternalDealerLogEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcExternalDealerPersonEO;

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
	 * Finds a dealer according to provided RRDI number
	 *
	 * @param aMarketMandantId market mandant ID
	 * @param aRrdiNumber the RRDI number
	 * @return found dealer, <code>null</code> if none applicable has been found
	 */
	BCcDealerEO findDealerByRrdiNumber(BCcDataId aMarketMandantId, String aRrdiNumber);

	/**
	 * Finds a dealer according to provided FRRBRS number
	 *
	 * @param aMarketMandantId market mandant ID
	 * @param aFrrBrsNumber the FRRBRS number
	 * @return found dealer, <code>null</code> if none applicable has been found
	 */
	BCcDealerEO findDealerByFrrBrsNumber(BCcDataId aMarketMandantId, String aFrrBrsNumber);

	/**
	 * Finds dealer by web dac number
	 *
	 * @param aMarketMandantId market mandant id
	 * @param aWebDacNumber web dac number
	 * @return dealer by web dac number or null
	 */
	BCcDealerEO findDealerByWebDacNumber(BCcDataId aMarketMandantId, String aWebDacNumber);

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
	 * @param aUserActive <code>true</code> to consider connection only through active external SSO
	 * 		users, <code>false</code> for the opposite. <code>null</code> to ignore this condition.
	 * @return dealer list
	 */
	List<BCcDealerEO> getDealerListForUser(BCcDataId aMandantId, BCcDataId aUserId, Boolean aDealerPersonActive, Boolean aUserActive);

	/**
	 * Finds dealer data according to specified search pattern
	 *
	 * @param aMarketMandantCondition market mandant condition
	 * @param aMarketId Identifier of the market
	 * @param aMandantId Identifier of the mandant
	 * @param aMarketMandantId Identifier of the market/mandant
	 * @param aDealerIdList List of dealer identifiers for filtering
	 * @param aExcludedDealerIdCollection excluded dealer id collection
	 * @param aFrrBrsNumber frr brs number
	 * @param aMainDealerId Resolves the dealers only for this main dealer
	 * @param aIncludeMainDealer If the main dealer is specified then this flag indicates whether also
	 * 		the main dealer is part of this list
	 * @param aOnlyMainDealer Indicates whether only main dealers are considered
	 * @param aActive The activity filter
	 * @param aSearchPattern Search pattern
	 * @return List of found dealers
	 */
	List<BCcDealerEO> getDealerList(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCcDataId aMarketId,
			BCcDataId aMandantId,
			BCcDataId aMarketMandantId,
			List<BCcDataId> aDealerIdList,
			Collection<BCcDataId> aExcludedDealerIdCollection,
			String aFrrBrsNumber,
			BCcDataId aMainDealerId,
			Boolean aIncludeMainDealer,
			Boolean aOnlyMainDealer,
			Boolean aActive,
			String aSearchPattern);

	/**
	 * @param aMarketMandantId market mandant
	 * @param aActive active
	 * @param aTerminatedAt termiated at
	 * @param aMinimalDealerId minimal dealer id
	 * @param aRecordCount record count
	 * @return dealer list
	 */

	List<BCcDataId> getDealerIdList(
			BCcDataId aMarketMandantId,
			Boolean aActive,
			BCcDateRange aTerminatedAt,
			BCcDataId aMinimalDealerId,
			Integer aRecordCount);

	/**
	 * Finds dealer data according to specified search pattern and returns only projected IDs
	 *
	 * @param aMarketMandantCondition market mandant condition
	 * @param aMarketId Identifier of the market
	 * @param aMandantId Identifier of the mandant
	 * @param aMarketMandantId Identifier of the market/mandant
	 * @param aMainDealerId Resolves the dealers only for this main dealer
	 * @param aDealerIdList Array of dealer identifiers for filtering
	 * @param aIncludeMainDealer If the main dealer is specified then this flag indicates whether also
	 * 		the main dealer is part of this list
	 * @param aOnlyMainDealer Indicates whether only main dealers are considered
	 * @param aActive the activity filter
	 * @param aSearchPattern Search pattern
	 * @return List of found dealer IDs
	 */
	List<BCcDataId> getDealerIdList(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCcDataId aMarketId,
			BCcDataId aMandantId,
			BCcDataId aMarketMandantId,
			BCcDataId aMainDealerId,
			List<BCcDataId> aDealerIdList,
			Boolean aIncludeMainDealer,
			Boolean aOnlyMainDealer,
			Boolean aActive,
			String aSearchPattern);

	/**
	 * Counts dealer data according to specified search pattern
	 *
	 * @param aMarketMandantCondition market mandant condition
	 * @param aMarketId Identifier of the market
	 * @param aMandantId Identifier of the mandant
	 * @param aMarketMandantId Identifier of the market/mandant
	 * @param aDealerIdList Array of dealer identifiers for filtering
	 * @param aMainDealerId Resolves the dealers only for this main dealer
	 * @param aIncludeMainDealer If the main dealer is specified then this flag indicates whether also
	 * 		the main dealer is part of this list
	 * @param aOnlyMainDealer Indicates whether only main dealers are considered
	 * @param aActive the activity filter
	 * @param aSearchPattern Search pattern
	 * @return Count of found dealers
	 */
	Long countDealers(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCcDataId aMarketId,
			BCcDataId aMandantId,
			BCcDataId aMarketMandantId,
			List<BCcDataId> aDealerIdList,
			BCcDataId aMainDealerId,
			Boolean aIncludeMainDealer,
			Boolean aOnlyMainDealer,
			Boolean aActive,
			String aSearchPattern);

	/**
	 * Get list of currently filtered dealers.
	 *
	 * @param aMarketMandantCondition market mandant condition
	 * @param aDealerId Identifier of the dealer
	 * @return dealer data list
	 */
	BCiDealerItemOTO getDealerItem(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCcDataId aDealerId);

	/**
	 * Get list of currently filtered dealers.
	 *
	 * @param aMarketMandantCondition market mandant condition
	 * @param aDealerIdList list of the dealer identifiers
	 * @param aDataFilter data filter
	 * @return dealer data list
	 */
	List<BCiDealerItemOTO> getDealerItemList(
			BCiMarketMandantCondition aMarketMandantCondition,
			List<BCcDataId> aDealerIdList,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Get total count of available dealers.
	 *
	 * @param aMarketMandantCondition market mandant condition
	 * @param aDealerIdList list of the dealer identifiers
	 * @param aDataFilter data filter
	 * @return dealer data list
	 */
	Long getDealerItemCount(
			BCiMarketMandantCondition aMarketMandantCondition,
			List<BCcDataId> aDealerIdList,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Inserts external dealer
	 *
	 * @param aExternalDealerEO EO to insert
	 * @return reloaded EO
	 */
	BCcExternalDealerEO insertExternalDealer(BCcExternalDealerEO aExternalDealerEO);

	/**
	 * Inserts external dealer log
	 *
	 * @param aExternalDealerLogEO external dealer log EO
	 * @return external dealer log
	 */
	BCcExternalDealerLogEO insertExternalDealerLog(BCcExternalDealerLogEO aExternalDealerLogEO);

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
	 * Finds dealer person of the given market mandant
	 *
	 * @param aMarketId Identifier of the market
	 * @param aMandantId Identifier of the mandant
	 * @param aUserId Identifier of the user
	 * @return found dealer person or <code>null</code> if the dealer person was not found
	 */
	BCcDealerPersonEO findDealerPerson(BCcDataId aMarketId, BCcDataId aMandantId, BCcDataId aUserId);

	/**
	 * Resolves the dealer person records for the given user
	 *
	 * @param aUserId Identifier of the user
	 * @return Array of dealer persons
	 */
	List<BCcDealerPersonEO> resolveDealerPersonList(BCcDataId aUserId);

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
	 * @param aUserAttached only get dealer persons with a user associated with them
	 * @return List of found dealer persons
	 */
	List<BCcDealerPersonEO> resolveDealerPersonList(BCcDataId aDealerId, String aSearchPattern, Boolean aActive, Boolean aUserAttached);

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

	/**
	 * Inserts dealer sales area
	 *
	 * @param aDealerSalesAreaEO dealer sales area EO
	 * @return inserted EO
	 */
	BCcDealerSalesAreaEO insertDealerSalesArea(BCcDealerSalesAreaEO aDealerSalesAreaEO);

	/**
	 * Deletes dealer sales area
	 *
	 * @param aDealerSalesAreaEO dealer sales area
	 */
	void deleteDealerSalesArea(BCcDealerSalesAreaEO aDealerSalesAreaEO);

}
