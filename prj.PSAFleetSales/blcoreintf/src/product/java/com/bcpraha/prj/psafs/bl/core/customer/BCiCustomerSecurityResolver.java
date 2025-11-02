package com.bcpraha.prj.psafs.bl.core.customer;

import java.util.Set;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.core.common.BCiCommonSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCiCustomerSecurityResolver}
 * </p>
 * <p>
 * Description: Customer security resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.stepan
 * @version $Rev$
 * @date 13.9.2013 9:35:07
 */
public interface BCiCustomerSecurityResolver extends BCiCommonSecurityResolver<BCnCustomerSecurityAction> {

	/**
	 * Resolves permission level for customer overview viewing
	 *
	 * @param aSessionUser Session user
	 * @return permission level for customer overview viewing
	 */
	BCnPermissionLevel resolveCustomerOverviewViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for customers viewing
	 *
	 * @param aSessionUser Session user
	 * @return permission level for customers viewing
	 */
	BCnPermissionLevel resolveCustomerListViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for customer list exporting
	 *
	 * @param aSessionUser Session user
	 * @return permission level for customer exporting
	 */
	BCnPermissionLevel resolveCustomerListExportPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for customer viewing
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerId ID of a customer
	 * @return permission level for customer viewing
	 */
	BCnPermissionLevel resolveCustomerViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves permission level for viewing the customer data but of the other mandant
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerId Identifier of the customer
	 * @return permission level for viewing the customer data of the other mandant
	 */
	BCnPermissionLevel resolveCustomerOtherMandantViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves permission level for customer creation
	 *
	 * @param aSessionUser Session user
	 * @param aDealerId Identifier of the dealer
	 * @param aIncludingCustomerContract Indicates whether customer will be created also with the
	 * 		first customer contract
	 * @return permission level for customer creation
	 */
	BCnPermissionLevel resolveCustomerCreationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aDealerId,
			boolean aIncludingCustomerContract);

	/**
	 * Resolves permission level for customer modification
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerId ID of a customer
	 * @return permission level for customer modification
	 */
	BCnPermissionLevel resolveCustomerModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves permission level for customer deletion
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerId ID of a customer
	 * @return permission level for customer deletion
	 */
	BCnPermissionLevel resolveCustomerDeletionPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves permission level for customer overview whether the context can be switched to another
	 * user
	 *
	 * @param aSessionUser Session user
	 * @return permission level for customer overview
	 */
	BCnPermissionLevel resolveCustomerOverviewForOtherUsersPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for customer linking with other mandant data
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerId ID of a customer
	 * @return permission level for customer linking
	 */
	BCnPermissionLevel resolveCustomerOtherMandantLinkingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves permission level for customer unlinking from other mandant data
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerId ID of a customer
	 * @return permission level for customer unlinking
	 */
	BCnPermissionLevel resolveCustomerOtherMandantUnlinkingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves permission level for copying of the customer data to the context of the other mandant
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerId ID of a customer
	 * @return permission level for customer duplication
	 */
	BCnPermissionLevel resolveCustomerOtherMandantCopyingAndLinkingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves permission level for customer address data viewing
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerId Identifier of the customer
	 * @return permission level for customer address data viewing
	 */
	BCnPermissionLevel resolveCustomerAddressDataViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves permission level for customer address data modification
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerId Identifier of the customer
	 * @return permission level for customer address data modification
	 */
	BCnPermissionLevel resolveCustomerAddressDataModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves permission level for customer care data viewing
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerId Identifier of the customer
	 * @return permission level for customer care data viewing
	 */
	BCnPermissionLevel resolveCustomerCareDataViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves permission level for customer care "B2b" data viewing
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerId Identifier of the customer
	 * @return permission level for customer care "B2B" data viewing
	 */
	BCnPermissionLevel resolveCustomerCareB2bDataViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves permission level for customer care data modification
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerId Identifier of the customer
	 * @return permission level for customer care data modification
	 */
	BCnPermissionLevel resolveCustomerCareDataModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves permission level for customer profile data viewing
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerId Identifier of the customer
	 * @return permission level for customer profile data viewing
	 */
	BCnPermissionLevel resolveCustomerProfileDataViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves permission level for customer profile data modification
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerId Identifier of the customer
	 * @return permission level for customer profile data modification
	 */
	BCnPermissionLevel resolveCustomerProfileDataModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves permission level for customer interest data viewing
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerId Identifier of the customer
	 * @return permission level for customer interest data viewing
	 */
	BCnPermissionLevel resolveCustomerInterestDataViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves permission level for customer interest data modification
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerId Identifier of the customer
	 * @return permission level for customer interest data modification
	 */
	BCnPermissionLevel resolveCustomerInterestDataModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves permission level for customer contract data viewing
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerId Identifier of the customer
	 * @return permission level for customer contract data viewing
	 */
	BCnPermissionLevel resolveCustomerContractDataViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves permission level for customer dealer access data viewing
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerId Identifier of the customer
	 * @return permission level for customer dealer access data viewing
	 */
	BCnPermissionLevel resolveCustomerDealerAccessDataViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves permission level for customer dealer access data modification
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerId Identifier of the customer
	 * @return permission level for customer dealer access data modification
	 */
	BCnPermissionLevel resolveCustomerDealerAccessDataModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves permission level for customer subsidiary data viewing
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerId Identifier of the customer
	 * @return permission level for customer subsidiary data viewing
	 */
	BCnPermissionLevel resolveCustomerSubsidiaryDataViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves permission level for customer subsidiary data modification
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerId Identifier of the customer
	 * @return permission level for customer subsidiary data modification
	 */
	BCnPermissionLevel resolveCustomerSubsidiaryDataModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves permission level for customer user management data viewing
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerId Identifier of the customer
	 * @return permission level for customer user management data viewing
	 */
	BCnPermissionLevel resolveCustomerUserManagementDataViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves permission level for customer user data viewing
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerId Identifier of the customer
	 * @return permission level for customer user data viewing
	 */
	BCnPermissionLevel resolveCustomerUserDataViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves permission level for customer user data modification
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerId Identifier of the customer
	 * @return permission level for customer user data modification
	 */
	BCnPermissionLevel resolveCustomerUserDataModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves permission level for customers updating
	 *
	 * @param aSessionUser session user session user
	 * @return permission level for customers updating
	 */
	BCnPermissionLevel resolveCustomersUpdatePermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for main customer person viewing
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerId Identifier of the customer
	 * @return permission level for viewing main customer person
	 */
	BCnPermissionLevel resolveCustomerMainCustomerPersonViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves permission level for customer phone viewing
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerId Identifier of the customer
	 * @return permission level for viewing customer phone
	 */
	BCnPermissionLevel resolveCustomerPhoneViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves permission level for customer fax viewing
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerId Identifier of the customer
	 * @return permission level for viewing customer fax
	 */
	BCnPermissionLevel resolveCustomerFaxViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves permission level for customer email viewing
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerId Identifier of the customer
	 * @return permission level for viewing customer email
	 */
	BCnPermissionLevel resolveCustomerEmailViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves permission level for "customer type" field modification
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerId Identifier of the customer
	 * @return permission level for customer type modification
	 */
	BCnPermissionLevel resolveCustomerTypeModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves permission level for "customer origin group" field modification
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerId Identifier of the customer
	 * @return permission level for customer origin group modification
	 */
	BCnPermissionLevel resolveCustomerOriginGroupModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves permission level for "customer origin" field modification
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerId Identifier of the customer
	 * @return permission level for customer origin modification
	 */
	BCnPermissionLevel resolveCustomerOriginModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves permission level for "main dealer" field modification
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerId Identifier of the customer
	 * @return permission level for the "main dealer" modification
	 */
	BCnPermissionLevel resolveMainDealerModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves permission level for "preferred KAM sales area" field modification
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerId Identifier of the customer
	 * @return permission level for the "preferred KAM sales area" modification
	 */
	BCnPermissionLevel resolvePreferredKamSalesAreaModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves permission level for "customer care type" field modification
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerId Identifier of the customer
	 * @return permission level for the "customer care type" modification
	 */
	BCnPermissionLevel resolveCustomerCareTypeModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves permission level for "customer classification" field modification
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerId Identifier of the customer
	 * @return permission level for the "customer classification" modification
	 */
	BCnPermissionLevel resolveCustomerClassificationModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves permission level for "customer direct care" field viewing
	 *
	 * @param aSessionUser Session user
	 * @return permission level for the "customer direct care" viewing
	 */
	BCnPermissionLevel resolveCustomerDirectCareViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for "customer classification name" field viewing
	 *
	 * @param aSessionUser Session user
	 * @return permission level for the "customer classification" viewing
	 */
	BCnPermissionLevel resolveCustomerClassificationNameViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves the security condition for the customer entity
	 *
	 * @param aSessionUser Session user
	 * @param aWriteableAccess Indicates whether the readonly or writeable access is required
	 * @return the security condition for the customer entity
	 */
	BCiCustomerSecurityCondition resolveCustomerSecurityCondition(BCiSessionUser aSessionUser, boolean aWriteableAccess);

	/**
	 * Resolves the security condition for the customer entity
	 *
	 * @param aSessionUser Session user
	 * @param aMandant Mandant
	 * @param aWriteableAccess Indicates whether the readonly or writeable access is required
	 * @return the security condition for the customer entity
	 */
	BCiCustomerSecurityCondition resolveCustomerSecurityCondition(BCiSessionUser aSessionUser, BCnMandant aMandant, boolean aWriteableAccess);

	/**
	 * Resolves the security condition for the customer entity fields
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerContractRequired Indicates whether securities are calculated for the customer
	 * 		with customer contracts
	 * @return the security condition for the customer entity fields
	 */
	BCiCustomerFieldSecurityCondition resolveCustomerFieldSecurityCondition(
			BCiSessionUser aSessionUser,
			boolean aCustomerContractRequired);

	/**
	 * Resolves the security condition for the customer entity fields
	 *
	 * @param aSessionUser Session user
	 * @param aMandant Mandant
	 * @param aCustomerContractRequired Indicates whether securities are calculated for the customer
	 * 		with customer contracts
	 * @return the security condition for the customer entity fields
	 */
	BCiCustomerFieldSecurityCondition resolveCustomerFieldSecurityCondition(
			BCiSessionUser aSessionUser,
			BCnMandant aMandant,
			boolean aCustomerContractRequired);

	/* Customer person */

	/**
	 * Resolves permission level for customer's persons viewing
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerId Identifier of the customer
	 * @return permission level for customers viewing
	 */
	BCnPermissionLevel resolveCustomerPersonListViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves permission level for customer's persons exporting
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerId Identifier of the customer
	 * @return permission level for customers export
	 */
	BCnPermissionLevel resolveCustomerPersonListExportPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves permission level for customer's person viewing
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerPersonId Identifier of the customer's person
	 * @return permission level for customer viewing
	 */
	BCnPermissionLevel resolveCustomerPersonViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerPersonId);

	/**
	 * Resolves permission level for customer person creation
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerId Identifier of the customer
	 * @return permission level for customer person creation
	 */
	BCnPermissionLevel resolveCustomerPersonCreationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves permission level for customer persons modification
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerId Identifier of the customer
	 * @return permission level for customer persons modification
	 */
	BCnPermissionLevel resolveCustomerPersonsModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves permission level for customer person modification
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerPersonId Identifier of the customer person
	 * @return permission level for customer person modification
	 */
	BCnPermissionLevel resolveCustomerPersonModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerPersonId);

	/**
	 * Resolves permission level for customer person deletion
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerPersonId Identifier of the customer person
	 * @return permission level for customer person deletion
	 */
	BCnPermissionLevel resolveCustomerPersonDeletionPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerPersonId);

	/**
	 * Resolves permission level for customer person copy and link
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerPersonId Identifier of the customer person
	 * @return permission level for customer person deletion
	 */
	BCnPermissionLevel resolveCustomerPersonOtherMandantCopyingAndLinkingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerPersonId);

	/**
	 * Resolves permission level for customer person "is active" flag modification
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerPersonId Identifier of the customer person
	 * @return permission level for customer person "is active" flag modification
	 */
	BCnPermissionLevel resolveIsActiveCustomerPersonModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerPersonId);

	/**
	 * Resolves permission level for customer person "is main" flag modification
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerPersonId Identifier of the customer person
	 * @return permission level for customer person "is main" flag modification
	 */
	BCnPermissionLevel resolveIsMainCustomerPersonModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerPersonId);

	/**
	 * Resolves the security condition for the customer person entity fields
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerContractRequired Indicates whether securities are calculated for the customer
	 * 		with customer contracts
	 * @return the security condition for the customer person entity fields
	 */
	BCiCustomerPersonFieldSecurityCondition resolveCustomerPersonFieldSecurityCondition(
			BCiSessionUser aSessionUser,
			boolean aCustomerContractRequired);

	/**
	 * Resolves the security condition for the customer person entity fields
	 *
	 * @param aSessionUser Session user
	 * @param aMandant Mandant
	 * @param aCustomerContractRequired Indicates whether securities are calculated for the customer
	 * 		with customer contracts
	 * @return the security condition for the customer person entity fields
	 */
	BCiCustomerPersonFieldSecurityCondition resolveCustomerPersonFieldSecurityCondition(
			BCiSessionUser aSessionUser,
			BCnMandant aMandant,
			boolean aCustomerContractRequired);

	/* Customer document */

	/**
	 * Resolves permission level for customer's documents viewing
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerId Identifier of the customer
	 * @return permission level for customer documents viewing
	 */
	BCnPermissionLevel resolveCustomerDocumentListViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves permission level for customer's documents exporting
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerId Identifier of the customer
	 * @return permission level for customer documents export
	 */
	BCnPermissionLevel resolveCustomerDocumentListExportPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves permission level for customer's document viewing
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerDocumentId Identifier of the customer's document
	 * @return permission level for customer document viewing
	 */
	BCnPermissionLevel resolveCustomerDocumentViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerDocumentId);

	/**
	 * Resolves permission level for customer document creation
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerId Identifier of the customer
	 * @return permission level for customer document creation
	 */
	BCnPermissionLevel resolveCustomerDocumentCreationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves permission level for customer document modification
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerDocumentId Identifier of the customer document
	 * @return permission level for customer document modification
	 */
	BCnPermissionLevel resolveCustomerDocumentModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerDocumentId);

	/**
	 * Resolves permission level for customer document deletion
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerDocumentId Identifier of the customer document
	 * @return permission level for customer document deletion
	 */
	BCnPermissionLevel resolveCustomerDocumentDeletionPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerDocumentId);

	/**
	 * Resolves permission level for customer document internality modification
	 *
	 * @param aSessionUser session user
	 * @param aCustomerDocumentId customer document ID
	 * @return permission level for customer document internality modification
	 */
	BCnPermissionLevel resolveCustomerDocumentInternalityModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerDocumentId);

	/**
	 * Resolves permission level for customer document internality column displaying
	 *
	 * @param aSessionUser session user
	 * @param aCustomerId customer ID
	 * @return resolved permission level
	 */
	BCnPermissionLevel resolveCustomerDocumentInternalityColumnDisplayPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves the security condition for the customer document entity
	 *
	 * @param aSessionUser Session user
	 * @param aWriteableAccess Indicates whether the readonly or writeable access is required
	 * @return the security condition for the customer document entity
	 */
	BCiCustomerDocumentSecurityCondition resolveCustomerDocumentSecurityCondition(BCiSessionUser aSessionUser, boolean aWriteableAccess);

	/**
	 * Resolves the security condition for the customer document entity
	 *
	 * @param aSessionUser Session user
	 * @param aMandant Mandant
	 * @param aWriteableAccess Indicates whether the readonly or writeable access is required
	 * @return the security condition for the customer document entity
	 */
	BCiCustomerDocumentSecurityCondition resolveCustomerDocumentSecurityCondition(
			BCiSessionUser aSessionUser,
			BCnMandant aMandant,
			boolean aWriteableAccess);

	/* Customer users */

	/**
	 * Resolves permission level for customer's user overview viewing
	 *
	 * @param aSessionUser Session user
	 * @return permission level for customer user overview viewing
	 */
	BCnPermissionLevel resolveCustomerUserOverviewViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for customer's users viewing
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerId Identifier of the customer
	 * @return permission level for customer users viewing
	 */
	BCnPermissionLevel resolveCustomerUserListViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves permission level for customer's users exporting
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerId Identifier of the customer
	 * @return permission level for customer users export
	 */
	BCnPermissionLevel resolveCustomerUserListExportPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves permission level for customer's user viewing
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerUserId Identifier of the customer's user
	 * @return permission level for customer user viewing
	 */
	BCnPermissionLevel resolveCustomerUserViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerUserId);

	/**
	 * Resolves permission level for customer user creation
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerId Identifier of the customer
	 * @return permission level for customer user creation
	 */
	BCnPermissionLevel resolveCustomerUserCreationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves permission level for customer user modification
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerUserId Identifier of the customer user
	 * @return permission level for customer user modification
	 */
	BCnPermissionLevel resolveCustomerUserModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerUserId);

	/**
	 * Resolves permission level for customer user deletion
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerUserId Identifier of the customer user
	 * @return permission level for customer user deletion
	 */
	BCnPermissionLevel resolveCustomerUserDeletionPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerUserId);

	/**
	 * Resolves permission level for customer user deletion
	 *
	 * @param aSessionUser Session user
	 * @return permission level for customer user deletion
	 */
	BCnPermissionLevel resolveCurrentCustomerUserDeletionPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for customer user password sending
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerUserId Identifier of the customer user
	 * @return permission level for customer user password sending
	 */
	BCnPermissionLevel resolveCustomerUserPasswordSendingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerUserId);

	/**
	 * Resolves permission level for modification of the customer user "is active" flag
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerUserId Identifier of the customer user
	 * @param aIsAdmin Indicates
	 * @return permission level for modification of the customer user "is active" flag
	 */
	BCnPermissionLevel resolveCustomerUserIsActiveModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerUserId,
			boolean aIsAdmin);

	/**
	 * Resolves permission level for customer users deactivation
	 *
	 * @param aSessionUser session user session user
	 * @return permission level for customer users deactivation
	 */
	BCnPermissionLevel resolveCustomersUsersDeactivationPermissionLevel(BCiSessionUser aSessionUser);

	/* Customer contract */

	/**
	 * Resolves permission level for customer contract overview viewing
	 *
	 * @param aSessionUser Session user
	 * @return permission level for customer contract overview viewing
	 */
	BCnPermissionLevel resolveCustomerContractOverviewViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for customer contracts viewing
	 *
	 * @param aSessionUser Session user
	 * @return permission level for customer contracts viewing
	 */
	BCnPermissionLevel resolveCustomerContractListViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for customer contracts exporting
	 *
	 * @param aSessionUser Session user
	 * @return permission level for customer contracts export
	 */
	BCnPermissionLevel resolveCustomerContractListExportPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for customer contract viewing
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerContractId Identifier of the customer contract
	 * @return permission level for customer contract viewing
	 */
	BCnPermissionLevel resolveCustomerContractViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerContractId);

	/**
	 * Resolves permission level for current customer contract viewing
	 *
	 * @param aSessionUser Session user
	 * @return permission level for current customer contract viewing
	 */
	BCnPermissionLevel resolveCurrentCustomerContractViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for customer contract creation
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerId Identifier of the customer
	 * @return permission level for customer contract creation
	 */
	BCnPermissionLevel resolveCustomerContractCreationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves permission level for customer contract creation including of customer modification
	 * because of some required fields are still missing
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerId Identifier of the customer
	 * @return permission level for customer contract creation
	 */
	BCnPermissionLevel resolveCustomerContractCreationIncludingCustomerModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId);

	/**
	 * Resolves permission level for customer contract creation and the new contract would contain
	 * more periods
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerId Identifier of the customer
	 * @return permission level for customer contract creation
	 */
	BCnPermissionLevel resolveCustomerContractCreationWithMoreContractPeriodsPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId);

	/**
	 * Resolves permission level for customer contract modification
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerContractId Identifier of the customer contract
	 * @return permission level for customer contract modification
	 */
	BCnPermissionLevel resolveCustomerContractModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerContractId);

	/**
	 * Resolves permission level for customer contract deletion
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerContractId Identifier of the customer contract
	 * @return permission level for customer contract deletion
	 */
	BCnPermissionLevel resolveCustomerContractDeletionPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerContractId);

	/**
	 * Resolves permission level for customer contract overview whether the context can be switched to
	 * another user
	 *
	 * @param aSessionUser Session user
	 * @return permission level for customer contract overview
	 */
	BCnPermissionLevel resolveCustomerContractOverviewForOtherUsersPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for customer contract report generation
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerContractId Identifier of the customer contract
	 * @return permission level for customer contract report generation
	 */
	BCnPermissionLevel resolveCustomerContractReportGenerationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerContractId);

	/**
	 * Resolves permission level for customer contract bonus report generation
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerContractId Identifier of the customer contract
	 * @return permission level for customer contract bonus report generation
	 */
	BCnPermissionLevel resolveCustomerContractBonusReportGenerationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerContractId);

	/**
	 * Resolves permission level for customer contract "Appendix 1" report generation
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerContractId Identifier of the customer contract
	 * @return permission level for customer contract "Appendix 1" report generation
	 */
	BCnPermissionLevel resolveCustomerContractAppendix1ReportGenerationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerContractId);

	/**
	 * Resolves permission level for customer contract "Appendix A" report generation
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerContractId Identifier of the customer contract
	 * @return permission level for customer contract "Appendix A" report generation
	 */
	BCnPermissionLevel resolveCustomerContractAppendixAReportGenerationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerContractId);

	/**
	 * Resolves permission level for customer contract "Appendix A" report generation
	 *
	 * @param aSessionUser Session user
	 * @return permission level for customer contract "Appendix A" report generation
	 */
	BCnPermissionLevel resolveCurrentCustomerContractAppendixAReportGenerationPermissionLevel(
			BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for customer contract "Appendix B" report generation
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerContractId Identifier of the customer contract
	 * @return permission level for customer contract "Appendix B" report generation
	 */
	BCnPermissionLevel resolveCustomerContractAppendixBReportGenerationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerContractId);

	/**
	 * Resolves permission level for customer contract "Fleet certificate" report generation
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerContractId Identifier of the customer contract
	 * @return permission level for customer contract "Fleet certificate" report generation
	 */
	BCnPermissionLevel resolveCustomerContractFleetCertificateReportGenerationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerContractId);

	/**
	 * Resolves permission level for modification of the "valid since" field
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerContractId Identifier of the customer contract
	 * @return permission level for modification of the "valid since" field
	 */
	BCnPermissionLevel resolveValidSinceModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerContractId);

	/**
	 * Resolves permission level for modification of the "valid until" field
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerContractId Identifier of the customer contract
	 * @return permission level for modification of the "valid until" field
	 */
	BCnPermissionLevel resolveValidUntilModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerContractId);

	/**
	 * Resolves permission level for modification of the "contract type" field
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerContractId Identifier of the customer contract
	 * @return permission level for modification of the "contract type" field
	 */
	BCnPermissionLevel resolveContractTypeModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerContractId);

	/**
	 * Resolves permission level for modification of the "contract state" field
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerContractId Identifier of the customer contract
	 * @return permission level for modification of the "contract state" field
	 */
	BCnPermissionLevel resolveContractStateModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerContractId);

	/**
	 * Resolves permission level for modification of the "contract extension type" field
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerContractId Identifier of the customer contract
	 * @return permission level for modification of the "contract extension type" field
	 */
	BCnPermissionLevel resolveContractExtensionTypeModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerContractId);

	/**
	 * Resolves permission level for modification of the "responsible user role" field
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerContractId Identifier of the customer contract
	 * @return permission level for modification of the "responsible user role" field
	 */
	BCnPermissionLevel resolveResponsibleUserRoleModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerContractId);

	/**
	 * Resolves permission level for modification of the "comment" field
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerContractId Identifier of the customer contract
	 * @return permission level for modification of the "comment" field
	 */
	BCnPermissionLevel resolveCommentModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerContractId);

	/**
	 * Resolves permission level for modification of the "internal comment" field
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerContractId Identifier of the customer contract
	 * @return permission level for modification of the "internal comment" field
	 */
	BCnPermissionLevel resolveInternalCommentModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerContractId);

	/**
	 * Resolves permission level for modification of the "certificate subsidiaries flag" field
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerContractId Identifier of the customer contract
	 * @return permission level for modification of the "certificate subsidiaries flag" field
	 */
	BCnPermissionLevel resolveCertificateSubsidiariesFlagModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerContractId);

	/**
	 * Resolves permission level for modification of the "certificate employee flag" field
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerContractId Identifier of the customer contract
	 * @return permission level for modification of the "certificate employee flag" field
	 */
	BCnPermissionLevel resolveCertificateEmployeeFlagModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerContractId);

	/**
	 * Resolves permission level for modification of the "appendix-A flag" field
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerContractId Identifier of the customer contract
	 * @return permission level for modification of the "appendix-A flag" field
	 */
	BCnPermissionLevel resolveAppendixAFlagModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerContractId);

	/**
	 * Resolves permission level for modification of the "maximal employee certificate count" field
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerContractId Identifier of the customer contract
	 * @return permission level for modification of the "maximal employee certificate count" field
	 */
	BCnPermissionLevel resolveMaximalEmployeeCertificateCountModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerContractId);

	/**
	 * Resolves permission level for modification of the "advertising subsidy data" fields
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerContractId Identifier of the customer contract
	 * @return permission level for modification of the "advertising subsidy data" fields
	 */
	BCnPermissionLevel resolveAdvertisingSubsidyDataModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerContractId);

	/**
	 * Resolves permission level for modification of the customer contract period
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerContractPeriodId Identifier of the customer contract period
	 * @return permission level for modification of the customer contract period
	 */
	BCnPermissionLevel resolveCustomerContractPeriodModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerContractPeriodId);

	/**
	 * Resolves permission level for splitting of the customer contract period
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerContractPeriodId Identifier of the customer contract period
	 * @return permission level for splitting of the customer contract period
	 */
	BCnPermissionLevel resolveCustomerContractPeriodSplittingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerContractPeriodId);

	/**
	 * Resolves permission level for adding the "car model"
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerContractId Identifier of the customer contract period
	 * @param aCustomerContractPeriodId Identifier of the customer contract period
	 * @param aCustomerContractConditionId Identifier of the customer contract condition
	 * @return permission level for adding the "car model"
	 */
	BCnPermissionLevel resolveCustomerContractPeriodCarModelAddingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerContractId,
			BCcDataId aCustomerContractPeriodId,
			BCcDataId aCustomerContractConditionId);

	/**
	 * Resolves permission level for modification of the "car model"
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerContractId Identifier of the customer contract
	 * @param aCustomerContractPeriodId Identifier of the customer contract period
	 * @param aCustomerContractConditionCarModelId Identifier of the customer contract condition car
	 * 		model
	 * @return permission level for modification of the "car model"
	 */
	BCnPermissionLevel resolveCustomerContractPeriodCarModelModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerContractId,
			BCcDataId aCustomerContractPeriodId,
			BCcDataId aCustomerContractConditionCarModelId);

	/**
	 * Resolves permission level for deletion of the "car model"
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerContractId Identifier of the customer contract
	 * @param aCustomerContractPeriodId Identifier of the customer contract period
	 * @param aCustomerContractConditionId Identifier of the customer contract condition
	 * @param aCustomerContractConditionCarModelId Identifier of the customer contract condition car
	 * 		model
	 * @return permission level for deletion of the "car model"
	 */
	BCnPermissionLevel resolveCustomerContractPeriodCarModelDeletionPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerContractId,
			BCcDataId aCustomerContractPeriodId,
			BCcDataId aCustomerContractConditionId,
			BCcDataId aCustomerContractConditionCarModelId);

	/**
	 * Resolves permission level for generation of the "affected lcdv codes" report for the "car model"
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerContractId Identifier of the customer contract
	 * @param aCustomerContractPeriodId Identifier of the customer contract period
	 * @param aCustomerContractConditionId Identifier of the customer contract condition
	 * @param aCustomerContractConditionCarModelId Identifier of the customer contract condition car
	 * 		model
	 * @return permission level for generation of the "affected lcdv codes" report
	 */
	BCnPermissionLevel resolveCustomerContractPeriodCarModelAffectedLcdvCodesReportGenerationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerContractId,
			BCcDataId aCustomerContractPeriodId,
			BCcDataId aCustomerContractConditionId,
			BCcDataId aCustomerContractConditionCarModelId);

	/**
	 * Resolves permission level for assigning the "car model"
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerContractId Identifier of the customer contract period
	 * @param aCustomerContractPeriodId Identifier of the customer contract period
	 * @param aCustomerContractConditionId Identifier of the customer condition
	 * @return permission level for assigning the "car model"
	 */
	BCnPermissionLevel resolveCustomerContractPeriodCarModelAssigningPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerContractId,
			BCcDataId aCustomerContractPeriodId,
			BCcDataId aCustomerContractConditionId);

	/**
	 * Resolves permission level for unassigning the "car model"
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerContractId Identifier of the customer contract
	 * @param aCustomerContractPeriodId Identifier of the customer contract period
	 * @param aCustomerContractConditionId Identifier of the customer contract condition
	 * @param aCustomerContractConditionCarModelId Identifier of the customer contract condition car
	 * 		model
	 * @param aCustomerContractCarModelBonusId Identifier of the customer contract car model bonus
	 * @return permission level for unassigning the "car model"
	 */
	BCnPermissionLevel resolveAssignedCustomerContractPeriodCarModelRemovalPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerContractId,
			BCcDataId aCustomerContractPeriodId,
			BCcDataId aCustomerContractConditionId,
			BCcDataId aCustomerContractConditionCarModelId,
			BCcDataId aCustomerContractCarModelBonusId);

	/**
	 * Resolves permission level for modification of the "car model comment" field
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerContractId Identifier of the customer contract
	 * @param aCustomerContractPeriodId Identifier of the customer contract period
	 * @return permission level for modification of the "car model comment" field
	 */
	BCnPermissionLevel resolveCarModelCommentModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerContractId,
			BCcDataId aCustomerContractPeriodId);

	/**
	 * Resolves permission level for modification of the "car count" field
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerContractId Identifier of the customer contract
	 * @param aCustomerContractPeriodId Identifier of the customer contract period
	 * @return permission level for modification of the "car count" field
	 */
	BCnPermissionLevel resolveCarCountModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerContractId,
			BCcDataId aCustomerContractPeriodId);

	/**
	 * Resolves permission level for modification of the "discount" field
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerContractId Identifier of the customer contract
	 * @param aCustomerContractPeriodId Identifier of the customer contract period
	 * @return permission level for modification of the "discount" field
	 */
	BCnPermissionLevel resolveDiscountModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerContractId,
			BCcDataId aCustomerContractPeriodId);

	/**
	 * Resolves permission level for modification of the "bonus" field
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerContractId Identifier of the customer contract
	 * @param aCustomerContractPeriodId Identifier of the customer contract period
	 * @param aCustomerContractConditionId Identifier of the customer contract condition
	 * @return permission level for modification of the "bonus" field
	 */
	BCnPermissionLevel resolveBonusModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerContractId,
			BCcDataId aCustomerContractPeriodId,
			BCcDataId aCustomerContractConditionId);

	/**
	 * Resolves permission level for modification of the "volume bonus" field
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerContractId Identifier of the customer contract
	 * @param aCustomerContractPeriodId Identifier of the customer contract period
	 * @param aCustomerContractConditionId Identifier of the customer contract condition
	 * @return permission level for modification of the "volume bonus" field
	 */
	BCnPermissionLevel resolveVolumeBonusModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerContractId,
			BCcDataId aCustomerContractPeriodId,
			BCcDataId aCustomerContractConditionId);

	/**
	 * Resolves permission level for modification of the "action bonus" field
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerContractId Identifier of the customer contract
	 * @param aCustomerContractPeriodId Identifier of the customer contract period
	 * @param aCustomerContractConditionId Identifier of the customer contract condition
	 * @return permission level for modification of the "action bonus" field
	 */
	BCnPermissionLevel resolveActionBonusModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerContractId,
			BCcDataId aCustomerContractPeriodId,
			BCcDataId aCustomerContractConditionId);

	/**
	 * Resolves permission level for modification of the "bonus comment" field
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerContractId Identifier of the customer contract
	 * @param aCustomerContractPeriodId Identifier of the customer contract period
	 * @return permission level for modification of the "bonus comment" field
	 */
	BCnPermissionLevel resolveBonusCommentModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerContractId,
			BCcDataId aCustomerContractPeriodId);

	/**
	 * Resolves permission level for modification of the "advertising subsidy" field
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerContractId Identifier of the customer contract
	 * @param aCustomerContractPeriodId Identifier of the customer contract period
	 * @param aAdvertisingSubsidySupported Forced information whether the advertising subsidy is
	 * 		supported
	 * @return permission level for modification of the "advertising subsidy" field
	 */
	BCnPermissionLevel resolveAdvertisingSubsidyModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerContractId,
			BCcDataId aCustomerContractPeriodId,
			Boolean aAdvertisingSubsidySupported);

	/**
	 * Resolves permission level for modification of the "action code" field
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerContractId Identifier of the customer contract
	 * @param aCustomerContractPeriodId Identifier of the customer contract period
	 * @param aCustomerContractConditionId Identifier of the customer contract condition
	 * @return permission level for modification of the "action code" field
	 */
	BCnPermissionLevel resolveActionCodeModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerContractId,
			BCcDataId aCustomerContractPeriodId,
			BCcDataId aCustomerContractConditionId);

	/**
	 * Resolves permission level for viewing of the "special bonus" list
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerContractId Identifier of the customer contract
	 * @param aCustomerContractPeriodId Identifier of the customer contract period
	 * @param aCustomerContractConditionId Identifier of the customer contract condition
	 * @return permission level for modification of the "special bonus" field
	 */
	BCnPermissionLevel resolveCustomerContractSpecialBonusListViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerContractId,
			BCcDataId aCustomerContractPeriodId,
			BCcDataId aCustomerContractConditionId);

	/**
	 * Resolves permission level for modification of the "special bonus" item
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerContractId Identifier of the customer contract
	 * @param aCustomerContractPeriodId Identifier of the customer contract period
	 * @param aCustomerContractConditionId Identifier of the customer contract condition
	 * @return permission level for modification of the "special bonus" field
	 */
	BCnPermissionLevel resolveCustomerContractSpecialBonusModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerContractId,
			BCcDataId aCustomerContractPeriodId,
			BCcDataId aCustomerContractConditionId);

	/**
	 * Resolves the security condition for the customer contract entity
	 *
	 * @param aSessionUser Session user
	 * @param aWriteableAccess Indicates whether the readonly or writeable access is required
	 * @return the security condition for the customer contract entity
	 */
	BCiCustomerContractSecurityCondition resolveCustomerContractSecurityCondition(BCiSessionUser aSessionUser, boolean aWriteableAccess);

	/**
	 * Resolves the security condition for the customer contract entity
	 *
	 * @param aSessionUser Session user
	 * @param aMandant Mandant
	 * @param aWriteableAccess Indicates whether the readonly or writeable access is required
	 * @return the security condition for the customer contract entity
	 */
	BCiCustomerContractSecurityCondition resolveCustomerContractSecurityCondition(
			BCiSessionUser aSessionUser,
			BCnMandant aMandant,
			boolean aWriteableAccess);

	/**
	 * Excludes the special customer contract validation for KAM users. This method is designed only
	 * for one special case in customer wizard. Do not use it in other cases
	 */
	void excludeCustomerContractResponsibleUsersValidation();

	/**
	 * Resets the special customer contract validation for KAM users. This method is designed only for
	 * one special case in customer wizard. Do not use it in other cases.
	 */
	void resetCustomerContractResponsibleUsersValidation();

	/**
	 * Resolves set of manager user roles for customer contract
	 *
	 * @param aCustomerContractId the identifier of the customer contract
	 * @param aCustomerContractPeriodId the identifier of the customer contract period
	 * @param aCustomerContractTypeId the identifier of the customer contract type
	 * @return set of manager user roles
	 */
	Set<BCnUserRole> resolveCustomerContractManagerUserRoleSet(
			BCcDataId aCustomerContractId,
			BCcDataId aCustomerContractPeriodId,
			BCcDataId aCustomerContractTypeId);

	/* Customer contract employee certificate */

	/**
	 * Resolves permission level for customer contract employee certificates viewing
	 *
	 * @param aSessionUser Session user
	 * @return permission level for customer contract employee certificates viewing
	 */
	BCnPermissionLevel resolveCustomerContractEmployeeCertificateListViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for customer contract employee certificates exporting
	 *
	 * @param aSessionUser Session user
	 * @return permission level for customer contract employee certificates export
	 */
	BCnPermissionLevel resolveCustomerContractEmployeeCertificateListExportPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for customer contract employee certificate viewing
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerContractEmployeeCertificateId Identifier of the customer contract employee
	 * 		certificate
	 * @return permission level for customer contract employee certificate viewing
	 */
	BCnPermissionLevel resolveCustomerContractEmployeeCertificateViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerContractEmployeeCertificateId);

	/**
	 * Resolves permission level for customer contract employee certificate creation
	 *
	 * @param aSessionUser Session user
	 * @return permission level for customer contract employee certificate creation
	 */
	BCnPermissionLevel resolveCustomerContractEmployeeCertificateCreationPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for customer contract employee certificate modification
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerContractEmployeeCertificateId Identifier of the customer contract employee
	 * 		certificate
	 * @return permission level for customer contract employee certificate modification
	 */
	BCnPermissionLevel resolveCustomerContractEmployeeCertificateModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerContractEmployeeCertificateId);

	/**
	 * Resolves permission level for customer contract employee certificate deletion
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerContractEmployeeCertificateId Identifier of the customer contract employee
	 * 		certificate
	 * @return permission level for customer contract employee certificate deletion
	 */
	BCnPermissionLevel resolveCustomerContractEmployeeCertificateDeletionPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerContractEmployeeCertificateId);

	/**
	 * Resolves permission level for customer contract employee certificate report generation
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerContractEmployeeCertificateId Identifier of the customer contract employee
	 * 		certificate
	 * @return permission level for customer contract employee certificate report generation
	 */
	BCnPermissionLevel resolveCustomerContractEmployeeCertificateReportGenerationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerContractEmployeeCertificateId);

	/* Customer performance */

	/**
	 * Resolves permission level for customer performance list viewing
	 *
	 * @param aSessionUser Session user
	 * @return permission level for customer performance list viewing
	 */
	BCnPermissionLevel resolveCustomerPerformanceListViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for customer performance list exporting
	 *
	 * @param aSessionUser Session user
	 * @return permission level for customer performance list export
	 */
	BCnPermissionLevel resolveCustomerPerformanceListExportPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for customer performance overview viewing
	 *
	 * @param aSessionUser session user session user
	 * @return permission level for customer performance overview viewing
	 */
	BCnPermissionLevel resolveCustomerPerformanceOverviewPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for customer sales target viewing
	 *
	 * @param aSessionUser session user session user
	 * @param aCustomerId Identifier of the customer
	 * @return permission level for customer sales target viewing
	 */
	BCnPermissionLevel resolveCustomerSalesTargetViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves permission level for customer sales target modification
	 *
	 * @param aSessionUser session user session user
	 * @param aCustomerId Identifier of the customer
	 * @return permission level for customer sales target modification
	 */
	BCnPermissionLevel resolveCustomerSalesTargetModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Resolves permission level for customer performance report generation
	 *
	 * @param aSessionUser session user session user
	 * @return permission level for customer performance report generation
	 */
	BCnPermissionLevel resolveCustomerPerformanceReportGenerationPermissionLevel(BCiSessionUser aSessionUser);

}
