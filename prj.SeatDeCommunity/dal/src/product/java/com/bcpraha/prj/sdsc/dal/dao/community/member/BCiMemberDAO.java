package com.bcpraha.prj.sdsc.dal.dao.community.member;

import java.util.Date;
import java.util.List;
import java.util.Map;

import org.hibernate.LockMode;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.bl.common.community.BCnMemberContactState;
import com.bcpraha.prj.sdsc.bl.common.system.BCnEmailNotificationType;
import com.bcpraha.prj.sdsc.bl.common.system.BCnUserState;
import com.bcpraha.prj.sdsc.dal.dao.common.BCiCommonDAO;
import com.bcpraha.prj.sdsc.dal.eo.community.member.BCcMemberContactEO;
import com.bcpraha.prj.sdsc.dal.eo.community.member.BCcMemberEO;
import com.bcpraha.prj.sdsc.dal.eo.community.member.BCcMemberImageEO;
import com.bcpraha.prj.sdsc.dal.eo.community.member.BCcMemberSearchQueryEO;

/**
 * <p>
 * Title: {@link BCiMemberDAO}
 * </p>
 * <p>
 * Description: Member DAO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 1527 $
 * @date 17.10.2016 9:35:21
 */
public interface BCiMemberDAO extends BCiCommonDAO {

	/**
	 * Gets the member
	 *
	 * @param aMemberId the identifier of the member
	 * @param aLockMode the lock mode
	 * @return the member
	 */
	BCcMemberEO getMember(BCcDataId aMemberId, LockMode aLockMode);

	/**
	 * Gets the member
	 *
	 * @param aUserId the identifier of the user
	 * @param aDepartmentId the identifier of the department
	 * @return the member
	 */
	BCcMemberEO getMemberByUser(BCcDataId aUserId, BCcDataId aDepartmentId);

	/**
	 * Finds the member according to the user identifier
	 *
	 * @param aUserId the user identifier
	 * @param aDepartmentId the identifier of the department
	 * @return the member or <code>null</code>
	 */
	BCcMemberEO findMember(BCcDataId aUserId, BCcDataId aDepartmentId);

	/**
	 * Inserts member
	 *
	 * @param aMemberEO Member EO
	 * @return reloaded member
	 */
	BCcMemberEO insertMember(BCcMemberEO aMemberEO);

	/**
	 * Gets the number of members
	 *
	 * @param aDepartmentId the department id
	 * @param aSearchPattern the search pattern (display name, hobby, signature)
	 * @param aMemberCreateStartDate the member create start date
	 * @param aMemberCreateEndDate the member create end date
	 * @param aLastActivityStartDate the last member activity start date
	 * @param aLastActivityEndDate the last member activity end date
	 * @param aUserState the user state flag
	 * @return the number of members
	 */
	Long getMemberCount(
			BCcDataId aDepartmentId,
			String aSearchPattern,
			Date aMemberCreateStartDate,
			Date aMemberCreateEndDate,
			Date aLastActivityStartDate,
			Date aLastActivityEndDate,
			BCnUserState aUserState);

	/**
	 * Gets the list of members
	 *
	 * @param aDepartmentId the department id
	 * @param aSearchPattern the search pattern (display name, hobby, signature)
	 * @param aMemberCreateStartDate the member create start date
	 * @param aMemberCreateEndDate the member create end date
	 * @param aLastActivityStartDate the last member activity start date
	 * @param aLastActivityEndDate the last member activity end date
	 * @param aUserState the user state flag
	 * @param aStartIndex the index of a first list's record (optional)
	 * @param aRecordCount the maximal number of records to be returned (optional)
	 * @return the list of members
	 */
	List<BCcMemberEO> getMemberList(
			BCcDataId aDepartmentId,
			String aSearchPattern,
			Date aMemberCreateStartDate,
			Date aMemberCreateEndDate,
			Date aLastActivityStartDate,
			Date aLastActivityEndDate,
			BCnUserState aUserState,
			Integer aStartIndex,
			Integer aRecordCount);

	/**
	 * Gets map of highlighted member signature
	 *
	 * @param aSearchPattern search pattern (display name, hobby, signature)
	 * @param aMemberList the article list
	 * @return map of highlighted member signature
	 */
	Map<BCcDataId, String> getMemberSignatureHighlightedMap(String aSearchPattern, List<BCcMemberEO> aMemberList);

	/**
	 * Gets map of highlighted member hobby
	 *
	 * @param aSearchPattern search pattern (display name, hobby, signature)
	 * @param aMemberList the article list
	 * @return map of highlighted member hobby
	 */
	Map<BCcDataId, String> getMemberHobbyDescriptionHighlightedMap(String aSearchPattern, List<BCcMemberEO> aMemberList);

	/**
	 * Gets the list of members
	 *
	 * @param aUserId the user id
	 * @return the list of members
	 */
	List<BCcMemberEO> getMemberList(BCcDataId aUserId);

	/**
	 * Gets the list of member ids
	 *
	 * @param aEmailNotificationType email notification type
	 * @return the list of member ids
	 */
	List<BCcDataId> getMemberIdList(BCnEmailNotificationType aEmailNotificationType);

	/* Member contact */

	/**
	 * Gets the member contact
	 *
	 * @param aMemberContactId the identifier of the member contact
	 * @param aLockMode the lock mode
	 * @return the member contact
	 */
	BCcMemberContactEO getMemberContact(BCcDataId aMemberContactId, LockMode aLockMode);

	/**
	 * Finds the member contact according to the members identifiers'
	 *
	 * @param aMemberId the member identifier
	 * @param aContactMemberId the "contact" member identifier
	 * @return the member or <code>null</code>
	 */
	BCcMemberContactEO findMemberContact(BCcDataId aMemberId, BCcDataId aContactMemberId);

	/**
	 * Finds the member contact according to the member and user identifier
	 *
	 * @param aUserId the user identifier
	 * @param aContactMemberId the "contact" member identifier
	 * @return the member or <code>null</code>
	 */
	BCcMemberContactEO findMemberContactByUser(BCcDataId aUserId, BCcDataId aContactMemberId);

	/**
	 * Inserts member contact
	 *
	 * @param aMemberContactEO Member contact EO
	 * @return reloaded member contact
	 */
	BCcMemberContactEO insertMemberContact(BCcMemberContactEO aMemberContactEO);

	/**
	 * Deletes member contact
	 *
	 * @param aMemberContactEO Member contact EO
	 */
	void deleteMemberContact(BCcMemberContactEO aMemberContactEO);

	/**
	 * Gets the number of member contacts
	 *
	 * @param aMemberId the identifier of the member
	 * @param aMemberContactStates the array of member contacts
	 * @return the number of member contacts
	 */
	Long getMemberContactCount(
			BCcDataId aMemberId,
			BCnMemberContactState... aMemberContactStates);

	/**
	 * Gets the list of member contacts
	 *
	 * @param aMemberId the identifier of the member
	 * @param aMemberContactStates the array of member contacts
	 * @param aStartIndex the index of a first list's record (optional)
	 * @param aRecordCount the maximal number of records to be returned (optional)
	 * @return the list of member contacts
	 */
	List<BCcMemberContactEO> getMemberContactList(
			BCcDataId aMemberId,
			BCnMemberContactState[] aMemberContactStates,
			Integer aStartIndex,
			Integer aRecordCount);

	/**
	 * * Gets the list of member contacts
	 *
	 * @param aMemberId the identifier of the member
	 * @param aContactMemberId the identifier of the contact "target" member
	 * @param aContactChangeStartDate contact change since
	 * @param aContactChangeEndDate contact change until
	 * @param aMemberContactStates the array of member contacts
	 * @return the list of member contacts
	 */
	List<BCcMemberContactEO> getMemberContactList(
			BCcDataId aMemberId,
			BCcDataId aContactMemberId,
			Date aContactChangeStartDate,
			Date aContactChangeEndDate,
			BCnMemberContactState... aMemberContactStates);

	/* Member image */

	/**
	 * Inserts member image
	 *
	 * @param aMemberImageEO Member image EO
	 * @return reloaded member image
	 */
	BCcMemberImageEO insertMemberImage(BCcMemberImageEO aMemberImageEO);

	/**
	 * Deletes member image
	 *
	 * @param aMemberImageEO Member image EO
	 */
	void deleteMemberImage(BCcMemberImageEO aMemberImageEO);

	/* Member search query */

	/**
	 * Gets member search query
	 *
	 * @param aMemberSearchQueryId the identifier of the member search query
	 * @param aLockMode the lock mode
	 * @return member search query
	 */
	BCcMemberSearchQueryEO getMemberSearchQuery(BCcDataId aMemberSearchQueryId, LockMode aLockMode);

	/**
	 * Finds member search query
	 *
	 * @param aSearchQuery the search query
	 * @param aMemberId the identifier of the member
	 * @return member search query
	 */
	BCcMemberSearchQueryEO findMemberSearchQuery(String aSearchQuery, BCcDataId aMemberId);

	/**
	 * Inserts member search query
	 *
	 * @param aMemberSearchQueryEO member search query to insert
	 * @return inserted member search query
	 */
	BCcMemberSearchQueryEO insertMemberSearchQuery(BCcMemberSearchQueryEO aMemberSearchQueryEO);

	/**
	 * Deletes member search query
	 *
	 * @param aMemberSearchQueryEO the member search query to delete
	 */
	void deleteMemberSearchQuery(BCcMemberSearchQueryEO aMemberSearchQueryEO);

	/**
	 * Gets list of member search queries
	 *
	 * @param aSearchPattern search pattern
	 * @param aStartIndex start index
	 * @param aRecordCount record count
	 * @return list of member search queries
	 */
	List<String> getMemberSearchQueryList(String aSearchPattern, Integer aStartIndex, Integer aRecordCount);

	/**
	 * Gets list of member search queries
	 *
	 * @param aMemberId the identifier of the member
	 * @param aStartIndex start index
	 * @param aRecordCount record count
	 * @return list of member search queries
	 */
	List<BCcMemberSearchQueryEO> getMemberSearchQueryList(BCcDataId aMemberId, Integer aStartIndex, Integer aRecordCount);

	/**
	 * Gets distinct count of member search queries
	 *
	 * @param aMemberId the identifier of the member
	 * @return list of member search queries
	 */
	Long getMemberSearchQueryCount(BCcDataId aMemberId);
}
