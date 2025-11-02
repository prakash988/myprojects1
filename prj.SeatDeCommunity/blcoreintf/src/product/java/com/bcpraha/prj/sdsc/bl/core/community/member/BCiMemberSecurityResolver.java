package com.bcpraha.prj.sdsc.bl.core.community.member;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.core.common.BCiCommonSecurityResolver;
import com.bcpraha.prj.sdsc.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCiMemberSecurityResolver}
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
 * @date 17. 10. 2016 10:52:55
 * @version $Rev$
 */
public interface BCiMemberSecurityResolver extends BCiCommonSecurityResolver<BCnMemberSecurityAction> {

	/**
	 * Resolves permission level for the member list viewing
	 * 
	 * @param aSessionUser Session user
	 * @param aMemberId the identifier of the member (optional, the contacts of the member)
	 * @return permission level for the member list viewing
	 */
	BCnPermissionLevel resolveMemberListViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aMemberId);

	/**
	 * Resolves permission level for the member contact list viewing
	 *
	 * @param aSessionUser Session user
	 * @param aMemberId the identifier of the member
	 * @param aPendingContactsOnly pending contacts only
	 * @return permission level for the member list viewing
	 */
	BCnPermissionLevel resolveMemberContactListViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aMemberId,
			boolean aPendingContactsOnly);

	/**
	 * Resolves permission level for the "logged-in" member list viewing
	 * 
	 * @param aSessionUser Session user
	 * @return permission level for the "logged-in" member list viewing
	 */
	BCnPermissionLevel resolveLoggedInMemberListViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for the "new" member list viewing
	 * 
	 * @param aSessionUser Session user
	 * @return permission level for the "new" member list viewing
	 */
	BCnPermissionLevel resolveNewMemberListViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for the member viewing
	 * 
	 * @param aSessionUser Session user
	 * @param aMemberId the identifier of the member (optional, <code>null</code> represents the
	 *        current member)
	 * @return permission level for the member viewing
	 */
	BCnPermissionLevel resolveMemberViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aMemberId);

	/**
	 * Resolves permission level for new member creation
	 * 
	 * @param aSessionUser Session user
	 * @return permission level for new member creation
	 */
	BCnPermissionLevel resolveMemberCreationPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for the member "image" modification
	 * 
	 * @param aSessionUser Session user
	 * @param aMemberId the identifier of the member
	 * @return permission level for the member "image" modification
	 */
	BCnPermissionLevel resolveMemberImageModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aMemberId);

	/**
	 * Resolves permission level for the member "hobby description" modification
	 * 
	 * @param aSessionUser Session user
	 * @param aMemberId the identifier of the member
	 * @return permission level for the member "hobby description" modification
	 */
	BCnPermissionLevel resolveMemberHobbyDescriptionModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aMemberId);

	/**
	 * Resolves permission level for the member "signature" field viewing
	 * 
	 * @param aSessionUser Session user
	 * @param aMemberId the identifier of the member
	 * @return permission level for the member "signature" field viewing
	 */
	BCnPermissionLevel resolveMemberSignatureViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aMemberId);

	/**
	 * Resolves permission level for the member "signature" modification
	 * 
	 * @param aSessionUser Session user
	 * @param aMemberId the identifier of the member
	 * @return permission level for the member "signature" modification
	 */
	BCnPermissionLevel resolveMemberSignatureModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aMemberId);

	/**
	 * Resolves permission level for the member "email notification type" field viewing
	 * 
	 * @param aSessionUser Session user
	 * @param aMemberId the identifier of the member
	 * @return permission level for the member "email notification type" field viewing
	 */
	BCnPermissionLevel resolveMemberEmailNotificationTypeViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aMemberId);

	/**
	 * Resolves permission level for the member "email notification type" modification
	 * 
	 * @param aSessionUser Session user
	 * @param aMemberId the identifier of the member
	 * @return permission level for the member "email notification type" modification
	 */
	BCnPermissionLevel resolveMemberEmailNotificationTypeModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aMemberId);

	/**
	 * Resolves permission level for the member email sending
	 * 
	 * @param aSessionUser Session user
	 * @param aMemberId the identifier of the member
	 * @return permission level for the member email sending
	 */
	BCnPermissionLevel resolveMemberEmailSendingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aMemberId);

	/**
	 * Resolves permission level for the sending of the member contact request
	 * 
	 * @param aSessionUser Session user
	 * @param aMemberId the identifier of the member
	 * @return permission level for the member contact request sending
	 */
	BCnPermissionLevel resolveMemberContactRequestSendingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aMemberId);

	/**
	 * Resolves permission level for the accepting of the member contact request
	 * 
	 * @param aSessionUser Session user
	 * @param aMemberContactId the identifier of the member contact
	 * @return permission level for the member contact request accepting
	 */
	BCnPermissionLevel resolveMemberContactRequestAcceptingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aMemberContactId);

	/**
	 * Resolves permission level for refusing of the member contact request
	 * 
	 * @param aSessionUser Session user
	 * @param aMemberContactId the identifier of the member contact
	 * @return permission level for the member contact request refusing
	 */
	BCnPermissionLevel resolveMemberContactRequestRefusingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aMemberContactId);

	/**
	 * Resolves permission level for the deletion of the member contact request
	 * 
	 * @param aSessionUser Session user
	 * @param aMemberId the identifier of the member
	 * @return permission level for the member contact request deletion
	 */
	BCnPermissionLevel resolveMemberContactDeletionPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aMemberId);

	/**
	 * Resolves permission level for the member search result viewing
	 * 
	 * @param aSessionUser Session user
	 * @return permission level for the member search result viewing
	 */
	BCnPermissionLevel resolveMemberSearchResultViewingPermissionLevel(BCiSessionUser aSessionUser);

}
