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
 * @version $Rev$
 * @date 9.2.2013 18:55:13
 */
public interface BCiContactSecurityResolver extends BCiCommonSecurityResolver<BCnContactSecurityAction> {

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
	 * Resolves permission level for showing of the "IsConfidential" field
	 *
	 * @param aSessionUser Session user
	 * @param aContactId Identifier of the contact
	 * @return permission level for showing of the "IsConfidential" field
	 */
	BCnPermissionLevel resolveIsConfidentialShowingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aContactId);

	/**
	 * Resolves permission level for car model market field
	 *
	 * @param aSessionUser the session user
	 * @param aContactId Identifier of the contact
	 * @return permission level for car model market field
	 */
	BCnPermissionLevel resolveContactMarketFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aContactId);

	/**
	 * Resolves permission level for car model mandant field
	 *
	 * @param aSessionUser the session user
	 * @param aContactId Identifier of the contact
	 * @return permission level for car model mandant field
	 */
	BCnPermissionLevel resolveContactMandantFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aContactId);

	/**
	 * Resolves the security condition for the contact entity
	 *
	 * @param aSessionUser Session user
	 * @param aWriteableAccess Indicates whether the readonly or writeable access is required
	 * @return the security condition for the contact entity
	 */
	BCiContactSecurityCondition resolveContactSecurityCondition(BCiSessionUser aSessionUser, boolean aWriteableAccess);

	/**
	 * Resolves permission level for contact document downloading
	 *
	 * @param aSessionUser Session user
	 * @param aContactDocumentId Identifier of the contact document or <code>null</code> for all contact
	 * @return permission level for contact document downloading
	 */
	BCnPermissionLevel resolveContactDocumentDownloadingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aContactDocumentId);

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
