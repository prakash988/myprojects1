package com.bcpraha.prj.psafs.bl.core.dealer;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.core.common.BCiCommonSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCiDealerSecurityResolver}
 * </p>
 * <p>
 * Description: Dealer security resolver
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
public interface BCiDealerSecurityResolver extends BCiCommonSecurityResolver<BCnDealerSecurityAction> {

	/* Dealer */

	/**
	 * Resolves permission level for dealers viewing
	 *
	 * @param aSessionUser Session user
	 * @return permission level for dealers viewing
	 */
	BCnPermissionLevel resolveDealerListViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for dealers exporting
	 *
	 * @param aSessionUser Session user
	 * @return permission level for dealers export
	 */
	BCnPermissionLevel resolveDealerListExportPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for dealer viewing
	 *
	 * @param aSessionUser Session user
	 * @param aDealerId Identifier of the dealer
	 * @return permission level for dealer viewing
	 */
	BCnPermissionLevel resolveDealerViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aDealerId);

	/**
	 * Resolves permission level for dealer info viewing
	 *
	 * @param aSessionUser Session user
	 * @param aDealerId Identifier of the dealer
	 * @return permission level for dealer info viewing
	 */
	BCnPermissionLevel resolveDealerInfoViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aDealerId);

	/**
	 * Resolves permission level for dealer care data viewing
	 *
	 * @param aSessionUser Session user
	 * @param aDealerId Identifier of the dealer
	 * @return permission level for dealer care data viewing
	 */
	BCnPermissionLevel resolveDealerCareDataViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aDealerId);

	/**
	 * Resolves permission level for dealer care data modification
	 *
	 * @param aSessionUser Session user
	 * @param aDealerId Identifier of the dealer
	 * @return permission level for dealer care data modification
	 */
	BCnPermissionLevel resolveDealerCareDataModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aDealerId);

	/**
	 * @param aSessionUser session user
	 * @param aDealerId dealer document ID
	 * @return resolved permission level
	 */
	BCnPermissionLevel resolveDealerIsScoringToolSupportedFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aDealerId);

	/**
	 * Resolves permission level for car model market field
	 *
	 * @param aSessionUser the session user
	 * @param aDealerId Identifier of the dealer
	 * @return permission level for car model market field
	 */
	BCnPermissionLevel resolveDealerMarketFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aDealerId);

	/**
	 * Resolves permission level for car model mandant field
	 *
	 * @param aSessionUser the session user
	 * @param aDealerId Identifier of the dealer
	 * @return permission level for car model mandant field
	 */
	BCnPermissionLevel resolveDealerMandantFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aDealerId);

	/**
	 * Resolves permission level for dealers updating
	 *
	 * @param aSessionUser session user session user
	 * @return permission level for dealers updating
	 */
	BCnPermissionLevel resolveDealersUpdatePermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves the security condition for the dealer entity
	 *
	 * @param aSessionUser Session user
	 * @param aWriteableAccess Indicates whether the readonly or writeable access is required
	 * @return the security condition for the dealer entity
	 */
	BCiDealerSecurityCondition resolveDealerSecurityCondition(BCiSessionUser aSessionUser, boolean aWriteableAccess);

	/* Dealer person */

	/**
	 * Resolves permission level for dealer's persons viewing
	 *
	 * @param aSessionUser Session user
	 * @param aDealerId Identifier of the dealer or <code>null</code> if the context is not known
	 * @return permission level for dealers viewing
	 */
	BCnPermissionLevel resolveDealerPersonListViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aDealerId);

	/**
	 * Resolves permission level for dealer's persons exporting
	 *
	 * @param aSessionUser Session user
	 * @param aDealerId Identifier of the dealer or <code>null</code> if the context is not known
	 * @return permission level for dealers export
	 */
	BCnPermissionLevel resolveDealerPersonListExportPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aDealerId);

	/**
	 * Resolves permission level for dealer's person viewing
	 *
	 * @param aSessionUser Session user
	 * @param aDealerPersonId Identifier of the dealer's person
	 * @return permission level for dealer viewing
	 */
	BCnPermissionLevel resolveDealerPersonViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aDealerPersonId);

	/**
	 * Resolves permission level for dealer person modification
	 *
	 * @param aSessionUser Session user
	 * @param aDealerPersonId Identifier of the dealer person
	 * @return permission level for dealer person modification
	 */
	BCnPermissionLevel resolveDealerPersonModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aDealerPersonId);

	/**
	 * Resolves permission level for dealer persons modification
	 *
	 * @param aSessionUser session user
	 * @param aDealerId dealer ID
	 * @return permission level
	 */
	BCnPermissionLevel resolveDealerPersonsModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aDealerId);

	/* DEALER DOCUMENT */

	/**
	 * Resolves permission level for dealer document list viewing
	 *
	 * @param aSessionUser session user
	 * @param aDealerId dealer ID
	 * @return resolved permission level
	 */
	BCnPermissionLevel resolveDealerDocumentListViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aDealerId);

	/**
	 * Resolves permission level for dealer document list export
	 *
	 * @param aSessionUser session user
	 * @param aDealerId dealer ID
	 * @return resolved permission level
	 */
	BCnPermissionLevel resolveDealerDocumentListExportPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aDealerId);

	/**
	 * Resolves permission level for dealer document viewing
	 *
	 * @param aSessionUser session user
	 * @param aDealerDocumentId dealer document ID
	 * @return resolved permission level
	 */
	BCnPermissionLevel resolveDealerDocumentViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aDealerDocumentId);

	/**
	 * Resolves permission level for dealer document creation
	 *
	 * @param aSessionUser session user
	 * @param aDealerId dealer ID
	 * @return resolved permission level
	 */
	BCnPermissionLevel resolveDealerDocumentCreationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aDealerId);

	/**
	 * Resolves permission level for dealer document modification
	 *
	 * @param aSessionUser session user
	 * @param aDealerDocumentId dealer document ID
	 * @return resolved permission level
	 */
	BCnPermissionLevel resolveDealerDocumentModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aDealerDocumentId);

	/**
	 * Resolves permission level for dealer document deletion
	 *
	 * @param aSessionUser session user
	 * @param aDealerDocumentId dealer document ID
	 * @return resolved permission level
	 */
	BCnPermissionLevel resolveDealerDocumentDeletionPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aDealerDocumentId);

	/**
	 * Resolves permission level for dealer document downloading
	 *
	 * @param aSessionUser session user
	 * @param aDealerDocumentId dealer document ID
	 * @return resolved permission level
	 */
	BCnPermissionLevel resolveDealerDocumentDownloadingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aDealerDocumentId);
}
