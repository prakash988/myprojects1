package com.bcpraha.prj.sdsc.dal.dao.system;

import java.util.Collection;
import java.util.Date;
import java.util.List;

import org.hibernate.LockMode;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnCompetitionGroupType;
import com.bcpraha.prj.sdsc.bl.common.system.BCnApplicationModule;
import com.bcpraha.prj.sdsc.bl.common.system.BCnDepartment;
import com.bcpraha.prj.sdsc.bl.common.system.BCnMailingListType;
import com.bcpraha.prj.sdsc.bl.common.system.BCnUserRole;
import com.bcpraha.prj.sdsc.bl.common.system.BCnUserState;
import com.bcpraha.prj.sdsc.bl.common.to.admin.BCiMailingListFlatItemOTO;
import com.bcpraha.prj.sdsc.bl.common.to.admin.BCiUserAccountGroupFlatItemOTO;
import com.bcpraha.prj.sdsc.dal.dao.common.BCiCommonDAO;
import com.bcpraha.prj.sdsc.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcDepartmentEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcDistrictEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcEmailEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcExternalDwhUserEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcMailingListEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcMailingListItemEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcRegionEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcSystemConfigurationEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcSystemMessageEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcUserAccountGroupEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcUserAccountGroupItemEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcUserDistrictEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcUserRegionEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcUserRoleDefinitionEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcUserRoleEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcUserSessionEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcUserStateHistoryEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcUserSystemMessageEO;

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
 * @version $Rev: 1545 $
 * @date 10.2.2013 14:47:03
 */
public interface BCiSystemDAO extends BCiCommonDAO {

	/**
	 * @return system configuration
	 */
	BCcSystemConfigurationEO getSystemConfiguration();

	/*  Department */

	/**
	 * Gets department
	 *
	 * @param aDepartmentId Identifier of the department
	 * @return the department
	 */
	BCcDepartmentEO getDepartment(BCcDataId aDepartmentId);

	/**
	 * Gets department
	 *
	 * @param aDepartment the department
	 * @return the department
	 */
	BCcDepartmentEO getDepartment(BCnDepartment aDepartment);

	/* User */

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
	 * @param aSsoPortalUserId Identifier of the SSO portal user
	 * @param aLoginName Login name
	 * @param aCaseInsensitive Search mode
	 * @return Found user or <code>null</code>
	 */
	BCcUserEO findUser(Integer aSsoPortalUserId, String aLoginName, boolean aCaseInsensitive);

	/**
	 * Finds user data
	 *
	 * @param aEmail User's email
	 * @param aApplicationModule Application module
	 * @return User data
	 */
	BCcUserEO findUser(String aEmail, BCnApplicationModule aApplicationModule);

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
	 * Resolves the list of the users
	 *
	 * @param aDepartmentId department id
	 * @param aUserStateChangeStartDate user state change start
	 * @param aUserStateChangeEndDate user state change end
	 * @param aUserState The user state flag
	 * @return the list of the users
	 */
	List<BCcUserEO> getUserList(
			BCcDataId aDepartmentId, Date aUserStateChangeStartDate,
			Date aUserStateChangeEndDate,
			BCnUserState... aUserState);

	/**
	 * Inserts user state history
	 *
	 * @param aUserStateHistoryEO the user state history
	 * @return inserted user state history
	 */
	BCcUserStateHistoryEO insertUserStateHistory(BCcUserStateHistoryEO aUserStateHistoryEO);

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
	 * Inserts user region
	 *
	 * @param aUserRegionEO user region EO
	 * @return inserted EO
	 */
	BCcUserRegionEO insertUserRegion(BCcUserRegionEO aUserRegionEO);

	/**
	 * Deletes user region EO
	 *
	 * @param aUserRegionEO user region EO
	 */
	void deleteUserRegion(BCcUserRegionEO aUserRegionEO);

	/**
	 * Inserts user district
	 *
	 * @param aUserDistrictEO user district EO
	 * @return inserted EO
	 */
	BCcUserDistrictEO insertUserDistrict(BCcUserDistrictEO aUserDistrictEO);

	/**
	 * Deletes user district EO
	 *
	 * @param aUserDistrictEO user district EO
	 */
	void deleteUserDistrict(BCcUserDistrictEO aUserDistrictEO);

	/**
	 * Gets user account group
	 *
	 * @param aUserAccountGroupId the user account group identifier
	 * @param aLockMode the lock mode
	 * @return user account group
	 */
	BCcUserAccountGroupEO getUserAccountGroup(BCcDataId aUserAccountGroupId, LockMode aLockMode);

	/**
	 * Finds user account group (without any parent - "top/active" group)
	 *
	 * @param aDepartmentId department id
	 * @param aUserId the user identifier
	 * @return user account group
	 */
	BCcUserAccountGroupEO findUserAccountGroup(BCcDataId aDepartmentId, BCcDataId aUserId);

	/**
	 * Inserts user account group
	 *
	 * @param aUserAccountGroupEO user account group EO
	 * @return inserted EO
	 */
	BCcUserAccountGroupEO insertUserAccountGroup(BCcUserAccountGroupEO aUserAccountGroupEO);

	/**
	 * Deletes the user account group eo
	 *
	 * @param aUserAccountGroupEO EO
	 */
	void deleteUserAccountGroup(BCcUserAccountGroupEO aUserAccountGroupEO);

	/**
	 * Finds user account group for master user
	 *
	 * @param aDepartmentId department id
	 * @param aMasterUserId the master user id
	 * @param aUserIdSet the user id set
	 * @param aSlaveUserIdCollection collection of slave ids
	 * @param aParentUserAccountGroupId parent user account group id
	 * @param aParentUserGroupExist indicates whether parent group exist
	 * @return user account group
	 */
	List<BCcUserAccountGroupEO> getUserAccountGroupList(
			BCcDataId aDepartmentId, BCcDataId aMasterUserId,
			Collection<BCcDataId> aUserIdSet,
			Collection<BCcDataId> aSlaveUserIdCollection,
			BCcDataId aParentUserAccountGroupId,
			Boolean aParentUserGroupExist);

	/**
	 * Gets the list of all user account group
	 *
	 * @param aDataFilter data filter to apply to the criteria.
	 * @return user account group flat item list.
	 */
	List<BCiUserAccountGroupFlatItemOTO> getUserAccountGroupFlatItemList(BCiDataFilterITO<?> aDataFilter);

	/**
	 * Gets user account group count.
	 *
	 * @param aDataFilter data filter to apply to the criteria.
	 * @return user account group count.
	 */
	Long getUserAccountGroupCount(BCiDataFilterITO<?> aDataFilter);

	/**
	 * Generates user account group number
	 *
	 * @return user account group number
	 */
	String generateUserAccountGroupNumber();

	/**
	 * Inserts user account group item
	 *
	 * @param aUserAccountGroupItemEO user account group item EO
	 * @return inserted EO
	 */
	BCcUserAccountGroupItemEO insertUserAccountGroupItem(BCcUserAccountGroupItemEO aUserAccountGroupItemEO);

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
	 * Gets the list of user sessions
	 *
	 * @param aDepartmentId the department id
	 * @param aUserIds the array of the user identifiers
	 * @param aLastActivityStartDate the last activity start date
	 * @param aLastActivityEndDate the last activity end date
	 * @return the list of user sessions
	 */
	List<BCcUserSessionEO> getUserSessionList(
			BCcDataId aDepartmentId,
			BCcDataId[] aUserIds,
			Date aLastActivityStartDate,
			Date aLastActivityEndDate);

	/**
	 * Gets the number of user login(s)
	 *
	 * @param aDepartmentId department id
	 * @param aApplicationModule the application module
	 * @param aLoginStartDate login start date
	 * @param aLoginEndDate login end date
	 * @return user login count
	 */
	Long getUserLoginCount(
			BCcDataId aDepartmentId,
			BCnApplicationModule aApplicationModule,
			Date aLoginStartDate,
			Date aLoginEndDate);

	/**
	 * Gets the number of logged user count
	 *
	 * @param aDepartmentId department id
	 * @param aApplicationModule the application module
	 * @param aLoginStartDate login start date
	 * @param aLoginEndDate login end date
	 * @param aOnlySalesman only salesman
	 * @return number of logged user count
	 */
	Long getLoggedUserCount(
			BCcDataId aDepartmentId,
			BCnApplicationModule aApplicationModule,
			Date aLoginStartDate,
			Date aLoginEndDate,
			boolean aOnlySalesman);

	/**
	 * Finds external user record
	 *
	 * @param aPortalUserId the identifier of the portal user
	 * @return the external user record or <code>null</code>
	 */
	BCcExternalDwhUserEO findExternalUser(Integer aPortalUserId);

	/**
	 * Finds SSO user data
	 *
	 * @param aSessionId Identifier of the session
	 * @return SSO User data or <code>null</code>
	 */
	BCcExternalDwhUserEO findExternalUserBySessionId(Integer aSessionId);

	/**
	 * Finds external user records
	 *
	 * @param aUserRole the user role
	 * @return list of found external user records
	 */
	List<BCcExternalDwhUserEO> getExternalUserList(BCnUserRole aUserRole);

	/**
	 * Gets the external SSO user roles for the particular user
	 *
	 * @param aPortalUserId the identifier of the user in the portal
	 * @param aUserRoles the user roles (limitation)
	 * @return the list of the user roles
	 */
	List<BCnUserRole> getExternalUserRoleList(Integer aPortalUserId, BCnUserRole... aUserRoles);

	/**
	 * Gets external user count
	 *
	 * @param aIsActive Indicates the activity flag
	 * @param aUserRoles array of the user roles
	 * @return external user count
	 */
	Long getExternalUserCount(Boolean aIsActive, BCnUserRole... aUserRoles);


	/* System message */

	/**
	 * Finds user system message
	 *
	 * @param aSystemMessageId Identifier of system message
	 * @param aUserId Identifier of user
	 * @return user system message EO or <code>null</code> (if the record was not found)
	 */
	BCcUserSystemMessageEO findUserSystemMessage(BCcDataId aSystemMessageId, BCcDataId aUserId);

	/**
	 * Finds the last system active message
	 *
	 * @param aDepartmentId department id
	 * @param aCompetitionGroupType competition group type
	 * @return the last system message according to the aIsActive parameter.
	 */
	BCcSystemMessageEO findLastSystemMessage(
			BCcDataId aDepartmentId,
			BCnCompetitionGroupType aCompetitionGroupType);

	/**
	 * Inserts user system message
	 *
	 * @param aUserSystemMessageEO data to insert
	 * @return inserted user system message
	 */
	BCcUserSystemMessageEO insertUserSystemMessage(BCcUserSystemMessageEO aUserSystemMessageEO);

	/**
	 * Finds the system message
	 *
	 * @param aSystemMessageId system message id
	 * @param aLockMode lock mode
	 * @return BCcSystemMessageEO
	 */
	BCcSystemMessageEO getSystemMessage(BCcDataId aSystemMessageId, LockMode aLockMode);

	/* Region */

	/**
	 * @param aRegionId region id.
	 * @param aLockMode lock mode.
	 * @return region EO.
	 */
	BCcRegionEO getRegion(BCcDataId aRegionId, LockMode aLockMode);

	/**
	 * @param aRegionCode region code
	 * @return region EO
	 */
	BCcRegionEO findRegion(String aRegionCode);

	/**
	 * Finds region
	 *
	 * @param aExternalRegionIdent external region ident
	 * @return region
	 */
	BCcRegionEO findRegion(Long aExternalRegionIdent);

	/**
	 * Inserts region
	 *
	 * @param aRegionEO region EO
	 * @return inserted region
	 */
	BCcRegionEO insertRegion(BCcRegionEO aRegionEO);

	/**
	 * Gets region list
	 *
	 * @param aSearchPattern search pattern
	 * @return region list
	 */
	List<BCcRegionEO> getRegionList(String aSearchPattern);

	/* District */

	/**
	 * @param aDistrictId district id.
	 * @param aLockMode lock mode.
	 * @return District EO.
	 */
	BCcDistrictEO getDistrict(BCcDataId aDistrictId, LockMode aLockMode);

	/**
	 * @param aDistrictCode district code
	 * @return District EO.
	 */
	BCcDistrictEO findDistrict(String aDistrictCode);

	/**
	 * Finds district
	 *
	 * @param aExternalDistrictIdent exterbak district ident
	 * @return district
	 */
	BCcDistrictEO findDistrict(Long aExternalDistrictIdent);

	/**
	 * Inserts district
	 *
	 * @param aDistrictEO district EO
	 * @return inserted district
	 */
	BCcDistrictEO insertDistrict(BCcDistrictEO aDistrictEO);

	/**
	 * Gets district list
	 *
	 * @param aSearchPattern search pattern
	 * @return district list
	 */
	List<BCcDistrictEO> getDistrictList(String aSearchPattern);

	/**
	 * Retrieves the user session EO list from a given criteria
	 *
	 * @param aDepartmentId
	 * @param aUserId identifier of the user
	 * @param aApplicationModule application module
	 * @param aStartIndex starting index
	 * @param aRecordCount record count
	 * @param aAscendingLoginDataOrder ordering of the list
	 * @return list of user session EO
	 */
	List<BCcUserSessionEO> getUserSessionList(
			BCcDataId aDepartmentId, BCcDataId aUserId,
			BCnApplicationModule aApplicationModule,
			Integer aStartIndex,
			Integer aRecordCount,
			Boolean aAscendingLoginDataOrder);

	/**
	 * Finds the email list by their type
	 *
	 * @param aDepartmentId department id
	 * @param aMailingListType Mailing list type
	 * @return Mailing list EO
	 */
	BCcMailingListEO findMailingList(BCcDataId aDepartmentId, BCnMailingListType aMailingListType);

	/**
	 * @param aEmail email per which we find the lists
	 * @return list of all mailing lists which contains the email
	 */
	List<BCcMailingListEO> findMailingListsByEmail(String aEmail);

	/**
	 * @param aMailingListId id of mailing list
	 * @param aEmail email
	 * @return list of mailing list items which contains the email
	 */
	List<BCcMailingListItemEO> getMailingListItemList(BCcDataId aMailingListId, String aEmail);

	/**
	 * Gets email according to the user identifier
	 *
	 * @param aEmailId Identifier of the email
	 * @param aLockMode Lock mode
	 * @return User
	 */
	BCcEmailEO getEmail(BCcDataId aEmailId, LockMode aLockMode);

	/**
	 * Inserts email
	 *
	 * @param aEmailEO Email EO
	 * @return reloaded email
	 */
	BCcEmailEO insertEmail(BCcEmailEO aEmailEO);

	/**
	 * Deletes email
	 *
	 * @param aEmailEO Email EO
	 */
	void deleteEmail(BCcEmailEO aEmailEO);

	/**
	 * Gets list of mailing list items according to the mailing list identifier and data filter provided
	 *
	 * @param aMailingListId mailing list id
	 * @param aDataFilter data filter
	 * @return list of mailing items
	 */
	List<BCiMailingListFlatItemOTO> getMailingListFlatItemList(BCcDataId aMailingListId, BCiDataFilterITO<?> aDataFilter);

	/**
	 * Gets mailing list items count according to the mailing list identifier and data filter provided
	 *
	 * @param aMailingListId mailing list id
	 * @param aDataFilter data filter
	 * @return count of items
	 */
	Long getMailingListCount(BCcDataId aMailingListId, BCiDataFilterITO<?> aDataFilter);

	/**
	 * Gets mailing list
	 *
	 * @param aMailingListId mailing list id
	 * @param aLockMode lock mode
	 * @return mailing list EO
	 */
	BCcMailingListEO getMailingList(BCcDataId aMailingListId, LockMode aLockMode);

	/**
	 * Gets mailing list item
	 *
	 * @param aMailingListItemId mailing list item id
	 * @param aLockMode ...
	 * @return mailing list item EO
	 */
	BCcMailingListItemEO getMailingListItem(BCcDataId aMailingListItemId, LockMode aLockMode);

	/**
	 * Inserts mailing list item
	 *
	 * @param aMailingListItem mailing list item
	 * @return mailing list item EO
	 */
	BCcMailingListItemEO insertMailingListItem(BCcMailingListItemEO aMailingListItem);

	/**
	 * Deletes mailing list item
	 *
	 * @param aMailingListItem mailing list item
	 */
	void deleteMailingListItem(BCcMailingListItemEO aMailingListItem);

}
