package com.bcpraha.prj.psafs.bl.core.customer;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.core.common.BCiCommonSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCiCustomerSelectionSecurityResolver}
 * </p>
 * <p>
 * Description: Customer selection security resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author roman.kunovsky
 * @date 13.8.2014 22:41:07
 * @version $Rev$
 */
public interface BCiCustomerSelectionSecurityResolver extends BCiCommonSecurityResolver<BCnCustomerSelectionSecurityAction> {

	/* Customer selection */

	/**
	 * Resolves permission level for customer selections viewing
	 * 
	 * @param aSessionUser Session user
	 * @return permission level for customer selections viewing
	 */
	BCnPermissionLevel resolveCustomerSelectionListViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for customer selection list exporting
	 * 
	 * @param aSessionUser Session user
	 * @return permission level for customer selection exporting
	 */
	BCnPermissionLevel resolveCustomerSelectionListExportPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for customer selection viewing
	 * 
	 * @param aSessionUser Session user
	 * @param aCustomerSelectionId The identifier of the customer selection
	 * @return permission level for customer selection viewing
	 */
	BCnPermissionLevel resolveCustomerSelectionViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerSelectionId);

	/**
	 * Resolves permission level for customer selection creation
	 * 
	 * @param aSessionUser Session user
	 * @return permission level for customer selection creation
	 */
	BCnPermissionLevel resolveCustomerSelectionCreationPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for customer selection deletion
	 * 
	 * @param aSessionUser Session user
	 * @param aCustomerSelectionId The identifier of the customer selection
	 * @return permission level for customer selection deletion
	 */
	BCnPermissionLevel resolveCustomerSelectionDeletionPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerSelectionId);

	/**
	 * Resolves permission level for customer selection modification
	 * 
	 * @param aSessionUser Session user
	 * @param aCustomerSelectionId The identifier of the customer selection
	 * @return permission level for customer selection modification
	 */
	BCnPermissionLevel resolveCustomerSelectionModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerSelectionId);
	
	/* Customer selection member */

	/**
	 * Resolves permission level for customer selection members viewing
	 * 
	 * @param aSessionUser Session user
	 * @param aCustomerSelectionId Identifier of the customer selection
	 * @return permission level for customer selection members viewing
	 */
	BCnPermissionLevel resolveCustomerSelectionMemberListViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerSelectionId);

	/**
	 * Resolves permission level for customer selection member list exporting
	 * 
	 * @param aSessionUser Session user
	 * @param aCustomerSelectionId Identifier of the customer selection
	 * @return permission level for customer selection members exporting
	 */
	BCnPermissionLevel resolveCustomerSelectionMemberListExportPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerSelectionId);

	/**
	 * Resolves permission level for customer selection member adding
	 * 
	 * @param aSessionUser Session user
	 * @param aCustomerSelectionId The identifier of the customer selection
	 * @return permission level for customer selection member adding
	 */
	BCnPermissionLevel resolveCustomerSelectionMemberAddingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerSelectionId);

	/**
	 * Resolves permission level for customer selection members adding
	 * 
	 * @param aSessionUser Session user
	 * @param aCustomerSelectionId The identifier of the customer selection
	 * @return permission level for customer selection members adding
	 */
	BCnPermissionLevel resolveCustomerSelectionMembersAddingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerSelectionId);

	/**
	 * Resolves permission level for the customer selection member removing
	 * 
	 * @param aSessionUser Session user
	 * @param aCustomerSelectionId The identifier of the customer selection
	 * @param aCustomerSelectionMemberId The identifier of the customer selection member
	 * @return permission level for the customer selection member removing
	 */
	BCnPermissionLevel resolveCustomerSelectionMemberRemovingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerSelectionId,
			BCcDataId aCustomerSelectionMemberId);

	/**
	 * Resolves permission level for customer selection members removing
	 * 
	 * @param aSessionUser Session user
	 * @param aCustomerSelectionId The identifier of the customer selection
	 * @return permission level for customer selection members removing
	 */
	BCnPermissionLevel resolveCustomerSelectionMembersRemovingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerSelectionId);

	/**
	 * Resolves permission level for all customer selection members removing
	 * 
	 * @param aSessionUser Session user
	 * @param aCustomerSelectionId The identifier of the customer selection
	 * @return permission level for all customer selection members removing
	 */
	BCnPermissionLevel resolveAllCustomerSelectionMembersRemovingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerSelectionId);

	/* Serial actions */

	/**
	 * Resolves permission level for modification of customer interests (for the specified target group)
	 * 
	 * @param aSessionUser Session user
	 * @return permission level for customer interests modification
	 */
	BCnPermissionLevel resolveCustomerInterestsModificationPermissionLevel(BCiSessionUser aSessionUser);
	
}
