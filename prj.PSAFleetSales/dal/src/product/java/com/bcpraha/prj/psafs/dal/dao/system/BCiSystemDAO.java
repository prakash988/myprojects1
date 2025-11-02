package com.bcpraha.prj.psafs.dal.dao.system;

import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.hibernate.LockMode;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.prj.psafs.bl.common.system.BCnFinancingProviderContext;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.system.BCnSalesAreaResponsibilityType;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.common.to.admin.BCiUserItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.admin.BCiUserLoginStatisticsItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.system.BCiExternalBankProductItemOTO;
import com.bcpraha.prj.psafs.dal.dao.common.BCiCommonDAO;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerUserEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcEmailEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcExternalBankProductEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcExternalSsoUserEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcFinancingProviderEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcFinancingTypeEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcJobEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcRegionEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSalesAreaEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSalutationEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSystemConfigurationEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSystemContactPersonEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSystemMessageEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserRoleDefinitionEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserRoleEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserSalesAreaEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserSessionEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserSystemMessageEO;

/**
 * <p>
 * Title: {@link BCiSystemDAO}
 * </p>
 * <p>
 * Description: System DAO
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
 * @date 10.2.2013 14:47:03
 */
public interface BCiSystemDAO extends BCiCommonDAO {

	/* Mandant */

	/**
	 * Gets mandant
	 *
	 * @param aMandantId Identifier of the mandant
	 * @return mandant
	 */
	BCcMandantEO getMandant(BCcDataId aMandantId);

	/**
	 * Gets mandant according to the mandant type
	 *
	 * @param aMandant mandant type
	 * @return mandant
	 */
	BCcMandantEO getMandant(BCnMandant aMandant);

	/* Sales area */

	/**
	 * Gets sales area according to the sales area identifier
	 *
	 * @param aSalesAreaId Identifier of the Sales area
	 * @return sales area
	 */
	BCcSalesAreaEO getSalesArea(BCcDataId aSalesAreaId);

	/**
	 * Finds sales area according to the sales area code
	 *
	 * @param aMandantId Identifier of the mandant
	 * @param aSalesAreaCode Sales area code
	 * @return sales area or <code>null</code>
	 */
	BCcSalesAreaEO findSalesArea(BCcDataId aMandantId, String aSalesAreaCode);

	/**
	 * Finds KAM sales area according to the zip code
	 *
	 * @param aMandantId Identifier of the mandant
	 * @param aZipCode the ZIP code
	 * @return sales area or <code>null</code>
	 */
	BCcSalesAreaEO findKamSalesArea(BCcDataId aMandantId, String aZipCode);

	/**
	 * Finds sales area for the other mandant
	 *
	 * @param aSalesAreaId Identifier of the sales area
	 * @param aLinkedMandant the linked mandant
	 * @return sales area
	 */
	BCcSalesAreaEO findLinkedSalesArea(BCcDataId aSalesAreaId, BCnMandant aLinkedMandant);

	/**
	 * Inserts sales area
	 *
	 * @param aSalesAreaEO Sales area EO
	 * @return reloaded sales area
	 */
	BCcSalesAreaEO insertSalesArea(BCcSalesAreaEO aSalesAreaEO);

	/**
	 * Deletes sales area
	 *
	 * @param aSalesAreaEO Sales area EO
	 */
	void deleteSalesArea(BCcSalesAreaEO aSalesAreaEO);

	/**
	 * Gets list of sales areas assigned to active dealers
	 *
	 * @param aMandantId Identifier of mandant
	 * @param aAssignedToActiveDealers Indicates whether only sales areas from active dealers are
	 * 		selected
	 * @param aAssignedToUsers Indicates whether only sales areas which are assigned to users are
	 * 		selected
	 * @param aIsKamSalesArea the KAM sales area filter
	 * @return list of sales areas
	 */
	List<BCcSalesAreaEO> getSalesAreaList(
			BCcDataId aMandantId,
			boolean aAssignedToActiveDealers,
			boolean aAssignedToUsers,
			Boolean aIsKamSalesArea);

	/**
	 * Gets list of unassigned sales areas (the areas are not assigned to any user)
	 *
	 * @param aMandantId Identifier of the mandant
	 * @param aAssignedToDealerSalesArea indicates whether are included the sales area which are
	 * 		assigned to dealer
	 * @param aIsKamSalesArea the KAM sales area filter
	 * @param aResponsibilityType Responsibility type flag
	 * @param aExcludedSalesAreaIds Array of sales areas which are excluded
	 * @return list of unassigned sales areas
	 */
	List<BCcSalesAreaEO> getUnassignedSalesAreaList(
			BCcDataId aMandantId,
			boolean aAssignedToDealerSalesArea,
			Boolean aIsKamSalesArea,
			BCnSalesAreaResponsibilityType aResponsibilityType,
			BCcDataId... aExcludedSalesAreaIds);

	/* Region */

	/**
	 * Gets region according to the region identifier
	 *
	 * @param aRegionId Identifier of the region
	 * @return region
	 */
	BCcRegionEO getRegion(BCcDataId aRegionId);

	/**
	 * Finds region according to the region code
	 *
	 * @param aRegionCode Code of the region
	 * @param aMandantId mandant ID
	 * @return region
	 */
	BCcRegionEO findRegion(BCcDataId aMandantId, String aRegionCode);

	/**
	 * Inserts a region
	 *
	 * @param aRegionEO EO to insert
	 * @return reloaded EO
	 */
	BCcRegionEO insertRegion(BCcRegionEO aRegionEO);

	/**
	 * Gets a list of all regions for the given mandant
	 *
	 * @param aMandantId mandant ID
	 * @return list of region EOs
	 */
	List<BCcRegionEO> getRegionList(BCcDataId aMandantId);

	/**
	 * Resolves region sales target count
	 *
	 * @param aMandantId Identifier of the mandant
	 * @param aRegionId Identifier of the region
	 * @param aYear Year
	 * @param aMonth Month
	 * @return Sales target for the region
	 */
	Integer resolveRegionSalesTargetCount(BCcDataId aMandantId, BCcDataId aRegionId, Integer aYear, Integer aMonth);

	/* Salutation */

	/**
	 * Gets salutation according to the salutation identifier
	 *
	 * @param aSalutationId Identifier of the salutation
	 * @return salutation
	 */
	BCcSalutationEO getSalutation(BCcDataId aSalutationId);

	/**
	 * Gets salutation list
	 *
	 * @return salutation list
	 */
	List<BCcSalutationEO> getSalutationList();

	/* Job */

	/**
	 * Gets job according to the job identifier
	 *
	 * @param aJobId Identifier of the job
	 * @return job
	 */
	BCcJobEO getJob(BCcDataId aJobId);

	/**
	 * Gets job list
	 *
	 * @param aOnlyDealerJobs Indicates whether only dealers jobs are returned
	 * @return job list
	 */
	List<BCcJobEO> getJobList(boolean aOnlyDealerJobs);

	/* Financing type */

	/**
	 * Gets financing type according to the financing type identifier
	 *
	 * @param aFinancingTypeId Identifier of the financing type
	 * @return financing type
	 */
	BCcFinancingTypeEO getFinancingType(BCcDataId aFinancingTypeId);

	/**
	 * Finds financing provider for the other mandant
	 *
	 * @param aFinancingProviderId Identifier of the financing provider
	 * @param aLinkedMandant the linked mandant
	 * @return financing provider
	 */
	BCcFinancingProviderEO findLinkedFinancingProvider(
			BCcDataId aFinancingProviderId,
			BCnMandant aLinkedMandant);

	/**
	 * Gets financing type list
	 *
	 * @return financing type list
	 */
	List<BCcFinancingTypeEO> getFinancingTypeList();

	/* Financing provider */

	/**
	 * Gets financing provider according to the financing provider identifier
	 *
	 * @param aFinancingProviderId Identifier of the financing provider
	 * @return financing provider
	 */
	BCcFinancingProviderEO getFinancingProvider(BCcDataId aFinancingProviderId);

	/**
	 * Gets financing provider list
	 *
	 * @param aMandantId Identifier of the mandant
	 * @param aFinancingProviderContext the financing provider context
	 * @return financing provider list
	 */
	List<BCcFinancingProviderEO> getFinancingProviderList(
			BCcDataId aMandantId,
			BCnFinancingProviderContext aFinancingProviderContext);

	/* User */

	/**
	 * Finds an external SSO user according to provided information
	 *
	 * @param aMandantId mandant ID
	 * @param aUserIdentification identification of the user to be found
	 * @return found external SSO user EO, <code>null</code> if none applicable located
	 */
	BCcExternalSsoUserEO findExternalSsoUser(BCcDataId aMandantId, String aUserIdentification);

	/**
	 * Finds an external SSO user according to provided information
	 *
	 * @param aMandantId mandant ID
	 * @param aUserId id of the user
	 * @return found external SSO user EO, <code>null</code> if none applicable located
	 */
	BCcExternalSsoUserEO findExternalSsoUser(BCcDataId aMandantId, BCcDataId aUserId);

	/**
	 * Inserts external SSO user
	 *
	 * @param aExternalSsoUserEO external SSO user EO
	 * @return reloaded external SSO user
	 */
	BCcExternalSsoUserEO insertExternalSsoUser(BCcExternalSsoUserEO aExternalSsoUserEO);

	/**
	 * Deletes the external SSO user EO
	 *
	 * @param aExternalSsoUserEO EO to be deleted
	 */
	void deleteExternalSsoUser(BCcExternalSsoUserEO aExternalSsoUserEO);

	/**
	 * @param aMandantId mandant ID
	 * @return a list of all external SSO users
	 */
	List<BCcExternalSsoUserEO> getExternalSsoUserList(BCcDataId aMandantId);

	/**
	 * @param aMandantId mandant ID
	 * @return count of external SSO users for given mandant
	 */
	Long countExternalSsoUsers(BCcDataId aMandantId);

	/**
	 * @param aUserId user ID
	 * @return a list of all external SSO users for internal user
	 */
	List<BCcExternalSsoUserEO> getExternalSsoUserListForUser(BCcDataId aUserId);

	/**
	 * Gets user according to the user identifier
	 *
	 * @param aUserId Identifier of the user
	 * @param aLockMode Lock mode
	 * @return User
	 */
	BCcUserEO getUser(BCcDataId aUserId, LockMode aLockMode);

	/**
	 * Finds an user according to the login name
	 *
	 * @param aLoginName Login name
	 * @param aCaseInsensitive Search mode
	 * @return Found user or <code>null</code>
	 */
	BCcUserEO findUser(String aLoginName, boolean aCaseInsensitive);

	/**
	 * @param aCommonPersistentEO common persistent EO
	 * @return createUser
	 */
	BCcUserEO getCreateEntityUser(BCcCommonPersistentEO aCommonPersistentEO);

	/**
	 * @param aCommonPersistentEO common persistent EO
	 * @return changeUser
	 */
	BCcUserEO getChangeEntityUser(BCcCommonPersistentEO aCommonPersistentEO);

	/**
	 * Inserts user
	 *
	 * @param aUserEO User EO
	 * @return reloaded user
	 */
	BCcUserEO insertUser(BCcUserEO aUserEO);

	/**
	 * Deletes user
	 *
	 * @param aUserEO User EO
	 */
	void deleteUser(BCcUserEO aUserEO);

	/**
	 * Swaps user references
	 *
	 * @param aSourceUserId user to copy referents from
	 * @param aTargetUserId user to copy referents to
	 */
	void swapUserReferences(BCcDataId aSourceUserId, BCcDataId aTargetUserId);

	/**
	 * @param aUserId user ID
	 * @return referent list
	 */
	List<BCcExternalSsoUserEO> resolveUserSsoUserReferentList(BCcDataId aUserId);

	/**
	 * @param aUserId user ID
	 * @return referent list
	 */
	List<BCcCustomerUserEO> resolveCustomerUserReferentList(BCcDataId aUserId);

	/**
	 * Finds the responsible user for given sales area
	 *
	 * @param aMandantId Identifier of the mandant
	 * @param aSalesAreaId Identifier of the sales area
	 * @param aResponsibilityType the type of sales area responsibility
	 * @return Found user or <code>null</code>
	 */
	BCcUserEO findResponsibleUserForSalesArea(
			BCcDataId aMandantId,
			BCcDataId aSalesAreaId,
			BCnSalesAreaResponsibilityType aResponsibilityType);

	/**
	 * Finds users data according to specified search pattern
	 *
	 * @param aMandantId Identifier of the mandant
	 * @param aSearchPattern Search pattern
	 * @param aOnlyVisibleUsers Indicates whether only visible users are considered
	 * @param aIncludeInvisibleUserId The identifier of the user who is added also if the user is not
	 * 		visible and the flag onlyVisibleUsers is set
	 * @return List of found users
	 */
	List<BCcUserEO> resolveUserList(
			BCcDataId aMandantId,
			String aSearchPattern,
			boolean aOnlyVisibleUsers,
			BCcDataId aIncludeInvisibleUserId);

	/**
	 * Finds users data according to specified user identifiers
	 *
	 * @param aMandantId Identifier of the mandant
	 * @param aUserIds Array of user identifiers
	 * @return List of found users
	 */
	List<BCcUserEO> resolveUserList(BCcDataId aMandantId, BCcDataId[] aUserIds);

	/**
	 * Finds users data according to specified user roles
	 *
	 * @param aMandantId Identifier of the mandant
	 * @param aDealerIds Array of dealer identifiers
	 * @param aUserRoles Array of user roles
	 * @param aActive Activity flag filter
	 * @param aSalesAreaResponsibilityTypes the array of sales area responsibility types
	 * @param aUserLoginStartDate Filter for user login (start date)
	 * @param aUserLoginEndDate Filter for user login (end date)
	 * @param aExcludedUserIds Array of excluded users
	 * @param aSearchPattern Search pattern
	 * @return List of found users
	 */
	List<BCcUserEO> resolveUserList(
			BCcDataId aMandantId,
			BCcDataId[] aDealerIds,
			BCnUserRole[] aUserRoles,
			Boolean aActive,
			BCnSalesAreaResponsibilityType[] aSalesAreaResponsibilityTypes,
			Date aUserLoginStartDate,
			Date aUserLoginEndDate,
			BCcDataId[] aExcludedUserIds,
			String aSearchPattern);

	/**
	 * Gets user list
	 *
	 * @param aUserIdCollection user id collection
	 * @return user list
	 */
	List<BCcUserEO> getUserList(Collection<BCcDataId> aUserIdCollection);

	/**
	 * Gets user id set
	 *
	 * @param aUserIdSet the set of the user identifier
	 * @param aExternalSsoUserExist external sso user exist
	 * @param aExternalUserMandantId mandant for which the external sso user exist - this parameter makes sense only if aExternalSsoUserExist!=null
	 * @return set of user identifiers
	 */
	List<BCcDataId> getUserIdList(
			Collection<BCcDataId> aUserIdSet,
			Boolean aExternalSsoUserExist,
			BCcDataId aExternalUserMandantId);

	/**
	 * Resolves whether the user is referenced or not
	 *
	 * @param aUserId Identifier of the user
	 * @param aIncludeCustomerUser Indicates whether customer user reference is considered
	 * @return <code>true</code> if the user is referenced or not
	 */
	boolean resolveIsUserReferenced(BCcDataId aUserId, boolean aIncludeCustomerUser);

	/**
	 * Get list of currently filtered user and total count of available users.
	 *
	 * @param aDataFilter data filter
	 * @return user data list
	 */
	List<BCiUserItemOTO> getUserItemList(BCiDataFilterITO<?> aDataFilter);

	/**
	 * Get total count of currently filtered count users.
	 *
	 * @param aDataFilter data filter
	 * @return user data list
	 */
	Long getUserItemCount(BCiDataFilterITO<?> aDataFilter);

	/**
	 * Gets user role definition
	 *
	 * @param aUserRole User role
	 * @return user role definition
	 */
	BCcUserRoleDefinitionEO getUserRoleDefinition(BCnUserRole aUserRole);

	/**
	 * Gets list of user role definitions
	 *
	 * @return user role definition
	 */
	List<BCcUserRoleDefinitionEO> getUserRoleDefinitionList();

	/**
	 * Gets user role for user by specific mandant
	 *
	 * @param aUserId Identifier of the user
	 * @param aMandantId Identifier of the mandant
	 * @return user role
	 */
	BCcUserRoleEO findUserRole(BCcDataId aUserId, BCcDataId aMandantId);

	/**
	 * Inserts user role
	 *
	 * @param aUserRoleEO user role EO
	 * @return inserted EO
	 */
	BCcUserRoleEO insertUserRole(BCcUserRoleEO aUserRoleEO);

	/**
	 * Deletes user role EO
	 *
	 * @param aUserRoleEO user role EO
	 */
	void deleteUserRole(BCcUserRoleEO aUserRoleEO);

	/**
	 * Inserts user sales area
	 *
	 * @param aUserSalesAreaEO user sales area EO
	 * @return inserted EO
	 */
	BCcUserSalesAreaEO insertUserSalesArea(BCcUserSalesAreaEO aUserSalesAreaEO);

	/**
	 * Deletes user sales area EO
	 *
	 * @param aUserSalesAreaEO user sales area EO
	 */
	void deleteUserSalesArea(BCcUserSalesAreaEO aUserSalesAreaEO);

	/**
	 * Finds user session
	 *
	 * @param aUserSessionId The identifier of the user session
	 * @return user session
	 */
	BCcUserSessionEO findUserSession(BCcDataId aUserSessionId);

	/**
	 * Gets the user session
	 *
	 * @param aUserSessionId The identifier of the user session
	 * @param aLockMode Lock mode
	 * @return the user session
	 */
	BCcUserSessionEO getUserSession(BCcDataId aUserSessionId, LockMode aLockMode);

	/**
	 * Inserts user session
	 *
	 * @param aUserSessionEO user session EO
	 * @return inserted EO
	 */
	BCcUserSessionEO insertUserSession(BCcUserSessionEO aUserSessionEO);

	/**
	 * Deletes user session
	 *
	 * @param aUserSessionEO user session EO
	 */
	void deleteUserSession(BCcUserSessionEO aUserSessionEO);

	/**
	 * Gets the list of user sessions of the given user
	 *
	 * @param aUserId Identifier of the user
	 * @return the list of user sessions
	 */
	List<BCcUserSessionEO> getUserSessionList(BCcDataId aUserId);

	/**
	 * Gets the map containing the latest login dates of the users who fulfill the conditions
	 *
	 * @param aMandantId Identifier of the mandant
	 * @param aDealerIds Array of dealer identifiers
	 * @param aUserRoles Array of user roles
	 * @param aActive Activity flag filter
	 * @param aSalesAreaResponsibilityTypes the array of sales area responsibility types
	 * @param aSearchPattern Search pattern
	 * @return the map containing the latest login dates of the users
	 */
	Map<BCcDataId, Date> getLatestUserLoginMap(
			BCcDataId aMandantId,
			BCcDataId[] aDealerIds,
			BCnUserRole[] aUserRoles,
			Boolean aActive,
			BCnSalesAreaResponsibilityType[] aSalesAreaResponsibilityTypes,
			String aSearchPattern);

	/**
	 * Gets the map containing the user login statistics of the users who fulfill the conditions
	 *
	 * @param aMandantId Identifier of the mandant
	 * @param aDealerIds Array of dealer identifiers
	 * @param aUserRoles Array of user roles
	 * @param aActive Activity flag filter
	 * @param aSalesAreaResponsibilityTypes the array of sales area responsibility types
	 * @param aUserLoginStartDate Filter for user logins (start date)
	 * @param aUserLoginEndDate Filter for user logins (end date)
	 * @param aSearchPattern Search pattern
	 * @return the map containing the latest login dates of the users
	 */
	Map<BCcDataId, BCiUserLoginStatisticsItemOTO> getUserLoginStatisticsMap(
			BCcDataId aMandantId,
			BCcDataId[] aDealerIds,
			BCnUserRole[] aUserRoles,
			Boolean aActive,
			BCnSalesAreaResponsibilityType[] aSalesAreaResponsibilityTypes,
			Date aUserLoginStartDate,
			Date aUserLoginEndDate,
			String aSearchPattern);

	/**
	 * Finds the first login date for any user of the provided user role
	 *
	 * @param aMandantId mandant ID
	 * @param aUserRole user role, <code>null</code> to consider all user roles
	 * @return found date
	 */
	Date findFirstLoginDateForUserRole(BCcDataId aMandantId, BCnUserRole aUserRole);

	/* System configuration */

	/**
	 * Gets system configuration for the mandant
	 *
	 * @param aMandantId Identifier of the mandant
	 * @return system configuration
	 */
	BCcSystemConfigurationEO getSystemConfiguration(BCcDataId aMandantId);

	/* System message */

	/**
	 * Gets system message
	 *
	 * @param aSystemMessageId Identifier of the system message
	 * @return system message
	 */
	BCcSystemMessageEO getSystemMessage(BCcDataId aSystemMessageId);

	/**
	 * Finds system message for the user
	 *
	 * @param aSystemMessageId Identifier of the system message
	 * @param aUserId Identifier of the user
	 * @return user system message or <code>null</code>
	 */
	BCcUserSystemMessageEO findUserSystemMessage(BCcDataId aSystemMessageId, BCcDataId aUserId);

	/**
	 * Gets the list of system messages
	 *
	 * @param aMandantId the identifier of mandant
	 * @param aActive the activity flag
	 * @return the list of system messages
	 */
	List<BCcSystemMessageEO> getSystemMessageList(BCcDataId aMandantId, Boolean aActive);

	/**
	 * Inserts user system message
	 *
	 * @param aUserSystemMessageEO user system message
	 * @return inserted EO
	 */
	BCcUserSystemMessageEO insertUserSystemMessage(BCcUserSystemMessageEO aUserSystemMessageEO);

	/**
	 * Deletes user system message
	 *
	 * @param aUserSystemMessageEO user system message
	 */
	void deleteUserSystemMessage(BCcUserSystemMessageEO aUserSystemMessageEO);

	/* System email */

	/**
	 * Inserts email
	 *
	 * @param aEmailEO Email EO
	 * @return reloaded email
	 */
	BCcEmailEO insertEmail(BCcEmailEO aEmailEO);

	/* System contact person */

	/**
	 * Gets the list of system contact persons for the given mandant
	 *
	 * @param aMandantId the identifier of the mandant
	 * @return the list of system contact persons
	 */
	List<BCcSystemContactPersonEO> getSystemContactPersonList(BCcDataId aMandantId);

	/* External bank product */

	/**
	 * Gets the external bank product
	 *
	 * @param aExternalBankProductId the external bank product identifier
	 * @param aLockMode the lock mode
	 * @return the external bank product
	 */
	BCcExternalBankProductEO getExternalBankProduct(BCcDataId aExternalBankProductId, LockMode aLockMode);

	/**
	 * Finds the external bank product
	 *
	 * @param aBankProductNumber the bank product number
	 * @param aIsDeleted is deleted
	 * @return the external bank product
	 */
	BCcExternalBankProductEO findExternalBankProduct(String aBankProductNumber, Boolean aIsDeleted);

	/**
	 * Inserts the external bank product
	 *
	 * @param aExternalBankProductEO external bank product EO
	 * @return reloaded bank product
	 */
	BCcExternalBankProductEO insertExternalBankProduct(BCcExternalBankProductEO aExternalBankProductEO);

	/**
	 * Gets the external bank product list
	 *
	 * @param aVin the vin
	 * @param aIsDeleted is deleted
	 * @param aInvoiceDateExists if invoice date exists
	 * @return the external bank product list
	 */
	List<BCcExternalBankProductEO> getExternalBankProductList(String aVin, Boolean aIsDeleted, Boolean aInvoiceDateExists);

	/**
	 * Gets the external bank product map
	 *
	 * @param aBankProductNumberCollection bank product number collection
	 * @return the external bank product map
	 */
	Map<String, BCcExternalBankProductEO> getExternalBankProductMap(Collection<String> aBankProductNumberCollection);

	/**
	 * Get list of currently filtered external bank product;
	 *
	 * @param aMandantId Identifier of the mandant
	 * @param aDataFilter task data filter
	 * @return external bank product list
	 */
	List<BCiExternalBankProductItemOTO> getExternalBankProductItemList(BCcDataId aMandantId, BCiDataFilterITO<?> aDataFilter);

	/**
	 * Get count of currently filtered external bank product
	 *
	 * @param aMandantId Identifier of the mandant
	 * @param aDataFilter task data filter
	 * @return number of external bank product
	 */
	Long getExternalBankProductItemCount(BCcDataId aMandantId, BCiDataFilterITO<?> aDataFilter);
}
