package com.bcpraha.prj.sdsc.bl.core.community.member;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.LockMode;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.common.community.BCnMemberContactState;
import com.bcpraha.prj.sdsc.bl.core.common.BCnSecurityAccessType;
import com.bcpraha.prj.sdsc.bl.core.community.BCcCommunitySecurityResolver;
import com.bcpraha.prj.sdsc.bl.core.community.BCsCommunitySecurityUtils;
import com.bcpraha.prj.sdsc.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.sdsc.dal.dao.BCiDaoManager;
import com.bcpraha.prj.sdsc.dal.dao.community.member.BCiMemberDAO;
import com.bcpraha.prj.sdsc.dal.eo.community.member.BCcMemberContactEO;
import com.bcpraha.prj.sdsc.dal.eo.community.member.BCcMemberEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCcMemberSecurityResolver}
 * </p>
 * <p>
 * Description: Member security resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 17. 10. 2016 10:58:52
 */
@Service
public class BCcMemberSecurityResolver extends BCcCommunitySecurityResolver<BCnMemberSecurityAction> implements BCiMemberSecurityResolver {

	@Override
	public Class<BCnMemberSecurityAction> getSecurityActionClass() {
		return BCnMemberSecurityAction.class;
	}

	@Override
	public BCnPermissionLevel resolvePermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aDataId,
			BCnMemberSecurityAction aSecurityAction) {
		if (BCnMemberSecurityAction.VIEW_MEMBER_LIST.equals(aSecurityAction)) {
			return resolveMemberListViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnMemberSecurityAction.VIEW_MEMBER.equals(aSecurityAction)) {
			return resolveMemberViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnMemberSecurityAction.MODIFY_MEMBER_IMAGE.equals(aSecurityAction)) {
			return resolveMemberImageModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnMemberSecurityAction.MODIFY_MEMBER_HOBBY_DESCRIPTION.equals(aSecurityAction)) {
			return resolveMemberHobbyDescriptionModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnMemberSecurityAction.MODIFY_MEMBER_SIGNATURE.equals(aSecurityAction)) {
			return resolveMemberSignatureModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnMemberSecurityAction.MODIFY_MEMBER_EMAIL_NOTIFICATION_TYPE.equals(aSecurityAction)) {
			return resolveMemberEmailNotificationTypeModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnMemberSecurityAction.SEND_MEMBER_CONTACT_REQUEST.equals(aSecurityAction)) {
			return resolveMemberContactRequestSendingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnMemberSecurityAction.ACCEPT_MEMBER_CONTACT_REQUEST.equals(aSecurityAction)) {
			return resolveMemberContactRequestAcceptingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnMemberSecurityAction.REFUSE_MEMBER_CONTACT_REQUEST.equals(aSecurityAction)) {
			return resolveMemberContactRequestRefusingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnMemberSecurityAction.DELETE_MEMBER_CONTACT.equals(aSecurityAction)) {
			return resolveMemberContactDeletionPermissionLevel(aSessionUser, aDataId);
		}
		else {
			throw new IllegalArgumentException("Unknown security action [" + aSecurityAction + "]!");
		}
	}

	@Override
	public BCnPermissionLevel resolvePermissionLevel(BCiSessionUser aSessionUser, BCnMemberSecurityAction aSecurityAction) {
		if (BCnMemberSecurityAction.VIEW_MEMBER_LIST.equals(aSecurityAction)) {
			return resolveMemberListViewingPermissionLevel(aSessionUser, null);
		}
		else if (BCnMemberSecurityAction.VIEW_LOGGED_IN_MEMBER_LIST.equals(aSecurityAction)) {
			return resolveLoggedInMemberListViewingPermissionLevel(aSessionUser);
		}
		else if (BCnMemberSecurityAction.VIEW_NEW_MEMBER_LIST.equals(aSecurityAction)) {
			return resolveNewMemberListViewingPermissionLevel(aSessionUser);
		}
		else if (BCnMemberSecurityAction.VIEW_MEMBER.equals(aSecurityAction)) {
			return resolveMemberViewingPermissionLevel(aSessionUser, null);
		}
		else if (BCnMemberSecurityAction.VIEW_MEMBER_SEARCH_RESULT.equals(aSecurityAction)) {
			return resolveMemberSearchResultViewingPermissionLevel(aSessionUser);
		}
		else {
			throw new IllegalArgumentException("Unknown security action [" + aSecurityAction + "]!");
		}
	}

	@Override
	public BCnPermissionLevel resolveMemberListViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aMemberId) {

		BCnPermissionLevel permissionLevel = resolveCommunityPermissionLevel(aSessionUser, BCnMemberSecurityAction.VIEW_MEMBER_LIST);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		if (aMemberId != null) {
			BCcMemberEO memberEO = resolveMember(aMemberId);
			permissionLevel = validateMemberAccess(aSessionUser, memberEO, false);
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveMemberContactListViewingPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aMemberId, boolean aPendingContactsOnly) {

		BCnPermissionLevel permissionLevel = resolveCommunityPermissionLevel(aSessionUser, BCnMemberSecurityAction.VIEW_MEMBER_CONTACT_LIST);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcMemberEO memberEO = resolveMember(aMemberId);
		permissionLevel = aPendingContactsOnly
				? validateMemberAccess(aSessionUser, memberEO, true)
				: validateMemberAccess(aSessionUser, memberEO, false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveLoggedInMemberListViewingPermissionLevel(BCiSessionUser aSessionUser) {

		BCnPermissionLevel permissionLevel = resolveCommunityPermissionLevel(aSessionUser, BCnMemberSecurityAction.VIEW_LOGGED_IN_MEMBER_LIST);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveNewMemberListViewingPermissionLevel(BCiSessionUser aSessionUser) {

		BCnPermissionLevel permissionLevel = resolveCommunityPermissionLevel(aSessionUser, BCnMemberSecurityAction.VIEW_NEW_MEMBER_LIST);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveMemberViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aMemberId) {

		BCnPermissionLevel permissionLevel = resolveMemberViewingPermissionLevel(aSessionUser, aMemberId, false);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveMemberCreationPermissionLevel(BCiSessionUser aSessionUser) {

		BCnPermissionLevel permissionLevel = resolveCommunityPermissionLevel(aSessionUser, BCnMemberSecurityAction.CREATE_MEMBER);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCiMemberDAO memberDAO = getDaoManager().getMemberDAO();

		BCcMemberEO memberEO = memberDAO.findMember(aSessionUser.getUserId(), aSessionUser.getCurrentDepartmentId());
		if (memberEO != null) {
			return BCnPermissionLevel.HIDDEN;
		}

		return BCnPermissionLevel.ENABLED;
	}

	@Override
	public BCnPermissionLevel resolveMemberImageModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aMemberId) {
		BCnPermissionLevel permissionLevel = resolveMemberModificationPermissionLevel(
				aSessionUser,
				aMemberId,
				BCnMemberSecurityAction.MODIFY_MEMBER_IMAGE);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveMemberHobbyDescriptionModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aMemberId) {
		BCnPermissionLevel permissionLevel = resolveMemberModificationPermissionLevel(
				aSessionUser,
				aMemberId,
				BCnMemberSecurityAction.MODIFY_MEMBER_HOBBY_DESCRIPTION);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveMemberSignatureViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aMemberId) {
		BCnPermissionLevel permissionLevel = resolveMemberViewingPermissionLevel(aSessionUser, aMemberId, true);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveMemberSignatureModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aMemberId) {
		BCnPermissionLevel permissionLevel = resolveMemberModificationPermissionLevel(
				aSessionUser,
				aMemberId,
				BCnMemberSecurityAction.MODIFY_MEMBER_SIGNATURE);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveMemberEmailNotificationTypeViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aMemberId) {
		BCnPermissionLevel permissionLevel = resolveMemberViewingPermissionLevel(aSessionUser, aMemberId, true);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveMemberEmailNotificationTypeModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aMemberId) {
		BCnPermissionLevel permissionLevel = resolveMemberModificationPermissionLevel(
				aSessionUser,
				aMemberId,
				BCnMemberSecurityAction.MODIFY_MEMBER_EMAIL_NOTIFICATION_TYPE);
		return permissionLevel;
	}

	/**
	 * Resolves the permission level for the member data viewing
	 *
	 * @param aSessionUser the session user
	 * @param aMemberId the identifier of the member
	 * @param aIsField indicates the field
	 * @return the permission level
	 */
	private BCnPermissionLevel resolveMemberViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aMemberId, boolean aIsField) {

		BCnPermissionLevel permissionLevel = resolveCommunityPermissionLevel(aSessionUser, BCnMemberSecurityAction.VIEW_MEMBER);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return aIsField ? BCnPermissionLevel.HIDDEN : permissionLevel;
		}

		BCcMemberEO memberEO;
		BCcDataId userId = aSessionUser.getUserId();
		if ((aMemberId == null) && (!aIsField)) {
			BCiMemberDAO memberDAO = getDaoManager().getMemberDAO();
			memberEO = memberDAO.findMember(userId, aSessionUser.getCurrentDepartmentId());
			if (memberEO == null) {
				return BCnPermissionLevel.HIDDEN;
			}
		}
		else {
			memberEO = resolveMember(aMemberId);
		}

		permissionLevel = validateMemberAccess(aSessionUser, memberEO, aIsField);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return BCnPermissionLevel.HIDDEN;
		}

		return permissionLevel;
	}

	/**
	 * Resolves the member modification permission level
	 *
	 * @param aSessionUser the session user
	 * @param aMemberId the identifier of the member
	 * @param aSecurityAction the security action
	 * @return the permission level
	 */
	private BCnPermissionLevel resolveMemberModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aMemberId,
			BCnMemberSecurityAction aSecurityAction) {

		BCnPermissionLevel permissionLevel = resolveCommunityPermissionLevel(aSessionUser, aSecurityAction);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcMemberEO memberEO = resolveMember(aMemberId);

		permissionLevel = validateMemberAccess(aSessionUser, memberEO, true);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return BCnPermissionLevel.HIDDEN;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveMemberEmailSendingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aMemberId) {
		BCnPermissionLevel permissionLevel = resolveCommunityPermissionLevel(aSessionUser, BCnMemberSecurityAction.SEND_EMAIL);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcMemberEO memberEO = resolveMember(aMemberId);

		permissionLevel = validateMemberAccess(aSessionUser, memberEO, false);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return BCnPermissionLevel.HIDDEN;
		}

		BCcUserEO userEO = memberEO.getUser();
		if (StringUtils.isEmpty(userEO.getSalesCompetitionEmail())) {
			return BCnPermissionLevel.HIDDEN;
		}

		if (BCsObjectUtils.objectsEqual(userEO.getUserId(), aSessionUser.getUserId())) {
			return BCnPermissionLevel.HIDDEN;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveMemberContactRequestSendingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aMemberId) {

		BCnPermissionLevel permissionLevel = resolveCommunityPermissionLevel(aSessionUser, BCnMemberSecurityAction.SEND_MEMBER_CONTACT_REQUEST);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcMemberEO memberEO;
		BCcMemberEO contactMemberEO;

		BCcMemberContactEO memberContactEO = findMemberContact(aSessionUser.getUserId(), aMemberId);
		if (memberContactEO != null) {
			BCnMemberContactState contactState = memberContactEO.getContactState();

			if (!BCnMemberContactState.DELETED.equals(contactState) && !BCnMemberContactState.REFUSED.equals(contactState)) {
				return BCnPermissionLevel.HIDDEN;
			}

			// Date currentDate = BCsDateTimeUtils.createCurrentDate();
			// Date contactChangedAt = memberContactEO.getContactChangedAt();
			//
			// Long differenceMillis = BCsDateTimeUtils.dateDifference(currentDate, contactChangedAt);
			// if (differenceMillis.longValue() < BCsDateTimeUtils.MILLISECONDS_PER_DAY * 7) {
			// return BCnPermissionLevel.HIDDEN;
			// }

			memberEO = memberContactEO.getMember();
			contactMemberEO = memberContactEO.getContact();
		}
		else {
			BCiMemberDAO memberDAO = getDaoManager().getMemberDAO();

			memberEO = memberDAO.findMember(aSessionUser.getUserId(), aSessionUser.getCurrentDepartmentId());
			contactMemberEO = resolveMember(aMemberId);
		}

		if (BCsObjectUtils.objectsEqual(memberEO, contactMemberEO)) {
			return BCnPermissionLevel.HIDDEN;
		}

		permissionLevel = validateMemberAccess(aSessionUser, memberEO, true);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return BCnPermissionLevel.HIDDEN;
		}

		permissionLevel = validateMemberAccess(aSessionUser, contactMemberEO, false);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return BCnPermissionLevel.HIDDEN;
		}

		return BCnPermissionLevel.ENABLED;
	}

	@Override
	public BCnPermissionLevel resolveMemberContactRequestAcceptingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aMemberContactId) {

		BCnPermissionLevel permissionLevel = resolveMemberContactModificationPermissionLevel(
				aSessionUser,
				null,
				aMemberContactId,
				BCnMemberSecurityAction.ACCEPT_MEMBER_CONTACT_REQUEST,
				BCnMemberContactState.INCOMING_REQUEST);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveMemberContactRequestRefusingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aMemberContactId) {

		BCnPermissionLevel permissionLevel = resolveMemberContactModificationPermissionLevel(
				aSessionUser,
				null,
				aMemberContactId,
				BCnMemberSecurityAction.REFUSE_MEMBER_CONTACT_REQUEST,
				BCnMemberContactState.INCOMING_REQUEST);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveMemberContactDeletionPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aMemberId) {

		BCnPermissionLevel permissionLevel = resolveMemberContactModificationPermissionLevel(
				aSessionUser,
				aMemberId,
				null,
				BCnMemberSecurityAction.DELETE_MEMBER_CONTACT,
				BCnMemberContactState.OUTGOING_REQUEST,
				BCnMemberContactState.ACCEPTED);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveMemberSearchResultViewingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveCommunityPermissionLevel(aSessionUser, BCnMemberSecurityAction.VIEW_MEMBER_SEARCH_RESULT);
		return permissionLevel;
	}

	/**
	 * Resolves the member contact "modification" permission level
	 *
	 * @param aSessionUser the session user
	 * @param aMemberId the identifier of the member (contact)
	 * @param aMemberContactId the identifier of the member contact
	 * @param aSecurityAction the member security action
	 * @param aMemberContactStates array of accepted member contact states
	 * @return the permission level
	 */
	private BCnPermissionLevel resolveMemberContactModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aMemberId,
			BCcDataId aMemberContactId,
			BCnMemberSecurityAction aSecurityAction,
			BCnMemberContactState... aMemberContactStates) {

		BCnPermissionLevel permissionLevel = resolveCommunityPermissionLevel(aSessionUser, aSecurityAction);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcMemberContactEO memberContactEO;
		if (aMemberId != null) {
			memberContactEO = findMemberContact(aSessionUser.getUserId(), aMemberId);
		}
		else if (aMemberContactId != null) {
			memberContactEO = resolveMemberContact(aMemberContactId);
		}
		else {
			throw new IllegalArgumentException("Neither member nor member contact has been specified!");
		}

		if (memberContactEO == null) {
			return BCnPermissionLevel.HIDDEN;
		}

		if ((aMemberContactStates != null) && (aMemberContactStates.length > 0)) {
			BCnMemberContactState contactState = memberContactEO.getContactState();

			boolean found = false;
			for (BCnMemberContactState acceptedContactState : aMemberContactStates) {
				if (BCsObjectUtils.objectsEqual(contactState, acceptedContactState)) {
					found = true;
					break;
				}
			}

			if (!found) {
				return BCnPermissionLevel.HIDDEN;
			}
		}

		BCcMemberEO memberEO = memberContactEO.getMember();
		BCcMemberEO contactMemberEO = memberContactEO.getContact();

		permissionLevel = validateMemberAccess(aSessionUser, memberEO, true);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return BCnPermissionLevel.HIDDEN;
		}

		permissionLevel = validateMemberAccess(aSessionUser, contactMemberEO, false);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return BCnPermissionLevel.HIDDEN;
		}

		return BCnPermissionLevel.ENABLED;
	}

	/**
	 * Validates whether the member is accessible for the given user
	 *
	 * @param aSessionUser Session user
	 * @param aMemberEO Tested member
	 * @param aWritableAccess Indicates whether the access mode is for writing or read-only
	 * @return permission level
	 */
	private BCnPermissionLevel validateMemberAccess(
			BCiSessionUser aSessionUser,
			BCcMemberEO aMemberEO,
			boolean aWritableAccess) {
		BCnSecurityAccessType securityAccessType = BCsCommunitySecurityUtils.validateMemberAccess(aSessionUser, aMemberEO);

		return resolvePermissionLevel(securityAccessType, aWritableAccess);
	}

	/**
	 * Resolves member according to the member identifier
	 *
	 * @param aMemberId Member identifier
	 * @return the member
	 */
	private BCcMemberEO resolveMember(BCcDataId aMemberId) {
		BCiDaoManager daoManager = getDaoManager();
		BCiMemberDAO memberDAO = daoManager.getMemberDAO();

		BCcMemberEO memberEO = memberDAO.getMember(aMemberId, LockMode.NONE);

		return memberEO;
	}

	/**
	 * Resolves member according to the member contact identifier
	 *
	 * @param aMemberContactId Member contact identifier
	 * @return the member contact
	 */
	private BCcMemberContactEO resolveMemberContact(BCcDataId aMemberContactId) {
		BCiDaoManager daoManager = getDaoManager();
		BCiMemberDAO memberDAO = daoManager.getMemberDAO();

		BCcMemberContactEO memberContactEO = memberDAO.getMemberContact(aMemberContactId, LockMode.NONE);

		return memberContactEO;
	}

	/**
	 * Finds member contact for the current user and a member
	 *
	 * @param aUserId the user identifier
	 * @param aMemberId the member identifier
	 * @return the member contact or <code>null</code>
	 */
	private BCcMemberContactEO findMemberContact(BCcDataId aUserId, BCcDataId aMemberId) {
		BCiDaoManager daoManager = getDaoManager();
		BCiMemberDAO memberDAO = daoManager.getMemberDAO();

		BCcMemberContactEO memberContactEO = memberDAO.findMemberContactByUser(aUserId, aMemberId);

		return memberContactEO;
	}

}
