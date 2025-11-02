package com.bcpraha.prj.psafs.bl.core.contact;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.core.common.BCiCommonSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCiContactSecurityResolver}
 * </p>
 * <p>
 * Description: Contact security resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @date 9.2.2013 18:55:13
 * @version $Rev$
 */
public interface BCiContactSecurityResolver extends BCiCommonSecurityResolver<BCnContactSecurityAction> {

	/**
	 * Resolves permission level for contact overview viewing
	 * 
	 * @param aSessionUser Session user
	 * @return permission level for contact overview viewing
	 */
	BCnPermissionLevel resolveContactOverviewViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for contacts viewing
	 * 
	 * @param aSessionUser Session user
	 * @param aDealerId Identifier of the dealer
	 * @param aCustomerId Identifier of the customer
	 * @return permission level for contacts viewing
	 */
	BCnPermissionLevel resolveContactListViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aDealerId, BCcDataId aCustomerId);

	/**
	 * Resolves permission level for contacts export
	 * 
	 * @param aSessionUser Session user
	 * @param aDealerId Identifier of the dealer
	 * @param aCustomerId Identifier of the customer
	 * @return permission level for contacts exporting
	 */
	BCnPermissionLevel resolveContactListExportPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aDealerId, BCcDataId aCustomerId);

	/**
	 * Resolves permission level for contact viewing
	 * 
	 * @param aSessionUser Session user
	 * @param aContactId Identifier of the contact or <code>null</code> for all contact
	 * @return permission level for contact viewing
	 */
	BCnPermissionLevel resolveContactViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aContactId);

	/**
	 * Resolves permission level for viewing the contact data but of the other mandant
	 * 
	 * @param aSessionUser Session user
	 * @param aContactId Identifier of the contact
	 * @return permission level for viewing the contact data of the other mandant
	 */
	BCnPermissionLevel resolveContactOtherMandantViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aContactId);

	/**
	 * Resolves permission level for contact creation
	 * 
	 * @param aSessionUser Session user
	 * @param aDealerId Identifier of the dealer
	 * @param aCustomerId Identifier of the customer
	 * @return permission level for contact creation
	 */
	BCnPermissionLevel resolveContactCreationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aDealerId, BCcDataId aCustomerId);

	/**
	 * Resolves permission level for contacts modification
	 * 
	 * @param aSessionUser Session user
	 * @param aDealerId Identifier of the dealer
	 * @param aCustomerId Identifier of the customer
	 * @return permission level for contacts modification
	 */
	BCnPermissionLevel resolveContactsModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aDealerId, BCcDataId aCustomerId);

	/**
	 * Resolves permission level for contact modification
	 * 
	 * @param aSessionUser Session user
	 * @param aContactId Identifier of the contact
	 * @return permission level for contact modification
	 */
	BCnPermissionLevel resolveContactModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aContactId);

	/**
	 * Resolves permission level for closing of the planned contact
	 * 
	 * @param aSessionUser Session user
	 * @param aContactId Identifier of the contact
	 * @return permission level for closing of the planned contact
	 */
	BCnPermissionLevel resolvePlannedContactClosingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aContactId);

	/**
	 * Resolves permission level for contact deletion
	 * 
	 * @param aSessionUser Session user
	 * @param aContactId Identifier of the contact
	 * @return permission level for Contact deletion
	 */
	BCnPermissionLevel resolveContactDeletionPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aContactId);

	/**
	 * Resolves permission level for contact overview whether the context can be switched to another
	 * user
	 * 
	 * @param aSessionUser Session user
	 * @return permission level for contact overview
	 */
	BCnPermissionLevel resolveContactOverviewForOtherUsersPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for contact linking with other mandant data
	 * 
	 * @param aSessionUser Session user
	 * @param aContactId Identifier of the contact
	 * @return permission level for contact linking
	 */
	BCnPermissionLevel resolveContactOtherMandantLinkingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aContactId);

	/**
	 * Resolves permission level for contact data copying&linking with other mandant
	 * 
	 * @param aSessionUser Session user
	 * @param aContactId Identifier of the contact
	 * @return permission level for contact data copying&linking
	 */
	BCnPermissionLevel resolveContactDataOtherMandantCopyingAndLinkingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aContactId);

	/**
	 * Resolves permission level for contact report generation
	 * 
	 * @param aSessionUser Session user
	 * @param aContactId Identifier of the contact
	 * @return permission level for contact report generation
	 */
	BCnPermissionLevel resolveContactReportGenerationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aContactId);

	/**
	 * Resolves permission level for customer contact list report generation
	 * 
	 * @param aSessionUser Session user
	 * @return permission level for contact report generation
	 */
	BCnPermissionLevel resolveCustomerContactListReportGenerationPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for contact frequency report generation
	 * 
	 * @param aSessionUser Session user
	 * @return permission level for contact frequency generation
	 */
	BCnPermissionLevel resolveContactFrequencyReportGenerationPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for contact frequency per customer report generation
	 * 
	 * @param aSessionUser Session user
	 * @return permission level for contact frequency per customer generation
	 */
	BCnPermissionLevel resolveContactFrequencyPerCustomerReportGenerationPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for showing of the "IsConfidential" field
	 * 
	 * @param aSessionUser Session user
	 * @param aContactId Identifier of the contact
	 * @return permission level for showing of the "IsConfidential" field
	 */
	BCnPermissionLevel resolveIsConfidentialShowingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aContactId);

	/**
	 * Resolves whether user can be contact responsible user
	 * 
	 * @param aSessionUser Session user
	 * @param aUserId Identifier of the user
	 * @param aIsContactConfidential Indicates whether the contact is confidential or not
	 * @return <code>true</code> if the user is valid responsible user for the contact; otherwise
	 *         <code>false</code>
	 */
	boolean resolveIsValidContactResponsibleUser(BCiSessionUser aSessionUser, BCcDataId aUserId, boolean aIsContactConfidential);

	/**
	 * Resolves the security condition for the contact entity
	 * 
	 * @param aSessionUser Session user
	 * @param aWriteableAccess Indicates whether the readonly or writeable access is required
	 * @return the security condition for the contact entity
	 */
	BCiContactSecurityCondition resolveContactSecurityCondition(BCiSessionUser aSessionUser, boolean aWriteableAccess);

	/**
	 * Resolves permission level for contact's person viewing
	 * 
	 * @param aSessionUser Session user
	 * @param aContactPersonId Identifier of the contact's person
	 * @return permission level for contact viewing
	 */
	BCnPermissionLevel resolveContactPersonViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aContactPersonId);

	/**
	 * Resolves permission level for contact person creation
	 * 
	 * @param aSessionUser Session user
	 * @param aContactId Identifier of the contact
	 * @return permission level for contact person creation
	 */
	BCnPermissionLevel resolveContactPersonCreationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aContactId);

	/**
	 * Resolves permission level for contact persons modification
	 * 
	 * @param aSessionUser Session user
	 * @param aContactId Identifier of the contact
	 * @return permission level for contact persons modification
	 */
	BCnPermissionLevel resolveContactPersonsModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aContactId);

	/**
	 * Resolves permission level for contact person modification
	 * 
	 * @param aSessionUser Session user
	 * @param aContactPersonId Identifier of the contact person
	 * @return permission level for contact person modification
	 */
	BCnPermissionLevel resolveContactPersonModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aContactPersonId);

}
