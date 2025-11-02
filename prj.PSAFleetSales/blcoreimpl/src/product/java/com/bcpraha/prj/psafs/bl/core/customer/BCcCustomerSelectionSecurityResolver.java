package com.bcpraha.prj.psafs.bl.core.customer;

import org.hibernate.LockMode;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.core.common.BCcCommonSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.common.BCnSecurityAccessType;
import com.bcpraha.prj.psafs.bl.core.common.BCsCommonSecurityUtils;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.customer.BCiCustomerSelectionDAO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerSelectionEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerSelectionMemberEO;

/**
 * <p>
 * Title: {@link BCcCustomerSelectionSecurityResolver}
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
 * @version $Rev$
 * @date 13. 8. 2014 22:51:44
 */
@Service
public class BCcCustomerSelectionSecurityResolver extends BCcCommonSecurityResolver<BCnCustomerSelectionSecurityAction> implements
		BCiCustomerSelectionSecurityResolver {

	@Override
	public Class<BCnCustomerSelectionSecurityAction> getSecurityActionClass() {
		return BCnCustomerSelectionSecurityAction.class;
	}

	@Override
	public BCnPermissionLevel resolvePermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aDataId,
			BCnCustomerSelectionSecurityAction aSecurityAction) {

		if (BCnCustomerSelectionSecurityAction.VIEW_CUSTOMER_SELECTION.equals(aSecurityAction)) {
			return resolveCustomerSelectionViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnCustomerSelectionSecurityAction.MODIFY_CUSTOMER_SELECTION.equals(aSecurityAction)) {
			return resolveCustomerSelectionModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnCustomerSelectionSecurityAction.DELETE_CUSTOMER_SELECTION.equals(aSecurityAction)) {
			return resolveCustomerSelectionDeletionPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnCustomerSelectionSecurityAction.VIEW_CUSTOMER_SELECTION_MEMBER_LIST.equals(aSecurityAction)) {
			return resolveCustomerSelectionMemberListViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnCustomerSelectionSecurityAction.EXPORT_CUSTOMER_SELECTION_MEMBER_LIST.equals(aSecurityAction)) {
			return resolveCustomerSelectionMemberListExportPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnCustomerSelectionSecurityAction.ADD_CUSTOMER_SELECTION_MEMBER.equals(aSecurityAction)) {
			return resolveCustomerSelectionMemberAddingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnCustomerSelectionSecurityAction.ADD_CUSTOMER_SELECTION_MEMBERS.equals(aSecurityAction)) {
			return resolveCustomerSelectionMembersAddingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnCustomerSelectionSecurityAction.REMOVE_CUSTOMER_SELECTION_MEMBER.equals(aSecurityAction)) {
			return resolveCustomerSelectionMemberRemovingPermissionLevel(aSessionUser, null, aDataId);
		}
		else if (BCnCustomerSelectionSecurityAction.REMOVE_CUSTOMER_SELECTION_MEMBERS.equals(aSecurityAction)) {
			return resolveCustomerSelectionMembersRemovingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnCustomerSelectionSecurityAction.REMOVE_ALL_CUSTOMER_SELECTION_MEMBERS.equals(aSecurityAction)) {
			return resolveAllCustomerSelectionMembersRemovingPermissionLevel(aSessionUser, aDataId);
		}
		else {
			throw new IllegalArgumentException("Unknown security action [" + aSecurityAction + "]!");
		}
	}

	@Override
	public BCnPermissionLevel resolvePermissionLevel(BCiSessionUser aSessionUser, BCnCustomerSelectionSecurityAction aSecurityAction) {
		if (BCnCustomerSelectionSecurityAction.VIEW_CUSTOMER_SELECTION_LIST.equals(aSecurityAction)) {
			return resolveCustomerSelectionListViewingPermissionLevel(aSessionUser);
		}
		else if (BCnCustomerSelectionSecurityAction.EXPORT_CUSTOMER_SELECTION_LIST.equals(aSecurityAction)) {
			return resolveCustomerSelectionListExportPermissionLevel(aSessionUser);
		}
		else if (BCnCustomerSelectionSecurityAction.CREATE_CUSTOMER_SELECTION.equals(aSecurityAction)) {
			return resolveCustomerSelectionCreationPermissionLevel(aSessionUser);
		}
		else if (BCnCustomerSelectionSecurityAction.MODIFY_CUSTOMER_INTERESTS.equals(aSecurityAction)) {
			return resolveCustomerInterestsModificationPermissionLevel(aSessionUser);
		}
		else {
			throw new IllegalArgumentException("Unknown security action [" + aSecurityAction + "]!");
		}
	}

	/* Customer selection */

	@Override
	public BCnPermissionLevel resolveCustomerSelectionListViewingPermissionLevel(BCiSessionUser aSessionUser) {

		BCnPermissionLevel permissionLevel = resolveCustomerSelectionPermissionLevel(
				aSessionUser,
				null,
				BCnCustomerSelectionSecurityAction.VIEW_CUSTOMER_SELECTION_LIST,
				false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerSelectionListExportPermissionLevel(BCiSessionUser aSessionUser) {

		BCnPermissionLevel permissionLevel = resolveCustomerSelectionPermissionLevel(
				aSessionUser,
				null,
				BCnCustomerSelectionSecurityAction.EXPORT_CUSTOMER_SELECTION_LIST,
				false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerSelectionViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerSelectionId) {

		BCnPermissionLevel permissionLevel = resolveCustomerSelectionPermissionLevel(
				aSessionUser,
				aCustomerSelectionId,
				BCnCustomerSelectionSecurityAction.VIEW_CUSTOMER_SELECTION,
				false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerSelectionCreationPermissionLevel(BCiSessionUser aSessionUser) {

		BCnPermissionLevel permissionLevel = resolveCustomerSelectionPermissionLevel(
				aSessionUser,
				null,
				BCnCustomerSelectionSecurityAction.CREATE_CUSTOMER_SELECTION,
				true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerSelectionModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerSelectionId) {

		BCnPermissionLevel permissionLevel = resolveCustomerSelectionPermissionLevel(
				aSessionUser,
				aCustomerSelectionId,
				BCnCustomerSelectionSecurityAction.MODIFY_CUSTOMER_SELECTION,
				true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerSelectionDeletionPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerSelectionId) {

		BCnPermissionLevel permissionLevel = resolveCustomerSelectionPermissionLevel(
				aSessionUser,
				aCustomerSelectionId,
				BCnCustomerSelectionSecurityAction.DELETE_CUSTOMER_SELECTION,
				true);

		return permissionLevel;
	}

	/**
	 * Resolves permission level for customer selection actions
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerSelectionId Identifier of the customer selection
	 * @param aSecurityAction The security action
	 * @param aWritableAccess Indicates whether the access mode is for writing or read-only
	 * @return the permission level
	 */
	private BCnPermissionLevel resolveCustomerSelectionPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerSelectionId,
			BCnCustomerSelectionSecurityAction aSecurityAction,
			boolean aWritableAccess) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, aSecurityAction);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}
		if (aCustomerSelectionId != null) {
			BCcCustomerSelectionEO customerSelectionEO = resolveCustomerSelection(aCustomerSelectionId);
			permissionLevel = validateCustomerSelectionAccess(aSessionUser, customerSelectionEO, aWritableAccess);
		}
		else {
			permissionLevel = BCnPermissionLevel.ENABLED;
		}

		return permissionLevel;
	}

	/**
	 * Validates whether the customer selection is accessible for the given user
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerSelectionEO Tested customer selection
	 * @param aWritableAccess Indicates whether the access mode is for writing or read-only
	 * @return permission level
	 */
	private BCnPermissionLevel validateCustomerSelectionAccess(
			BCiSessionUser aSessionUser,
			BCcCustomerSelectionEO aCustomerSelectionEO,
			boolean aWritableAccess) {
		BCnSecurityAccessType securityAccessType = BCsCommonSecurityUtils.validateMandantDependentDataAccess(
				aSessionUser,
				aCustomerSelectionEO);

		return resolvePermissionLevel(securityAccessType, aWritableAccess);
	}

	/* Customer selection member */

	@Override
	public BCnPermissionLevel resolveCustomerSelectionMemberListViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerSelectionId) {

		BCnPermissionLevel permissionLevel = resolveCustomerSelectionMemberPermissionLevel(
				aSessionUser,
				aCustomerSelectionId,
				null,
				false,
				BCnCustomerSelectionSecurityAction.VIEW_CUSTOMER_SELECTION_MEMBER_LIST,
				false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerSelectionMemberListExportPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerSelectionId) {

		BCnPermissionLevel permissionLevel = resolveCustomerSelectionMemberPermissionLevel(
				aSessionUser,
				aCustomerSelectionId,
				null,
				false,
				BCnCustomerSelectionSecurityAction.EXPORT_CUSTOMER_SELECTION_MEMBER_LIST,
				false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerSelectionMemberAddingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerSelectionId) {

		BCnPermissionLevel permissionLevel = resolveCustomerSelectionMemberPermissionLevel(
				aSessionUser,
				aCustomerSelectionId,
				null,
				false,
				BCnCustomerSelectionSecurityAction.ADD_CUSTOMER_SELECTION_MEMBER,
				true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerSelectionMembersAddingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerSelectionId) {

		BCnPermissionLevel permissionLevel = resolveCustomerSelectionMemberPermissionLevel(
				aSessionUser,
				aCustomerSelectionId,
				null,
				false,
				BCnCustomerSelectionSecurityAction.ADD_CUSTOMER_SELECTION_MEMBERS,
				true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerSelectionMemberRemovingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerSelectionId,
			BCcDataId aCustomerSelectionMemberId) {

		BCnPermissionLevel permissionLevel = resolveCustomerSelectionMemberPermissionLevel(
				aSessionUser,
				aCustomerSelectionId,
				aCustomerSelectionMemberId,
				true,
				BCnCustomerSelectionSecurityAction.REMOVE_CUSTOMER_SELECTION_MEMBER,
				true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerSelectionMembersRemovingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerSelectionId) {

		BCnPermissionLevel permissionLevel = resolveCustomerSelectionMemberPermissionLevel(
				aSessionUser,
				aCustomerSelectionId,
				null,
				true,
				BCnCustomerSelectionSecurityAction.REMOVE_CUSTOMER_SELECTION_MEMBERS,
				true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveAllCustomerSelectionMembersRemovingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerSelectionId) {

		BCnPermissionLevel permissionLevel = resolveCustomerSelectionMemberPermissionLevel(
				aSessionUser,
				aCustomerSelectionId,
				null,
				true,
				BCnCustomerSelectionSecurityAction.REMOVE_ALL_CUSTOMER_SELECTION_MEMBERS,
				true);

		return permissionLevel;
	}

	/**
	 * Resolves permission level for customer selection member actions
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerSelectionId Identifier of the customer selection
	 * @param aCustomerSelectionMemberId Identifier of the customer selection member
	 * @param aCheckNotEmptyCustomerSelection Indicates whether the selection should be not empty
	 * @param aSecurityAction The security action
	 * @param aWritableAccess Indicates whether the access mode is for writing or read-only
	 * @return the permission level
	 */
	private BCnPermissionLevel resolveCustomerSelectionMemberPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerSelectionId,
			BCcDataId aCustomerSelectionMemberId,
			boolean aCheckNotEmptyCustomerSelection,
			BCnCustomerSelectionSecurityAction aSecurityAction,
			boolean aWritableAccess) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, aSecurityAction);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}
		if (aCustomerSelectionMemberId != null) {
			BCcCustomerSelectionMemberEO customerSelectionMemberEO = resolveCustomerSelectionMember(aCustomerSelectionMemberId);
			permissionLevel = validateCustomerSelectionMemberAccess(aSessionUser, customerSelectionMemberEO, aWritableAccess);

		}
		else {
			BCcCustomerSelectionEO customerSelectionEO = resolveCustomerSelection(aCustomerSelectionId);
			permissionLevel = validateCustomerSelectionAccess(aSessionUser, customerSelectionEO, aWritableAccess);

			if (aCheckNotEmptyCustomerSelection) {
				if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
					return permissionLevel;
				}

				BCiCustomerSelectionDAO customerSelectionDAO = getDaoManager().getCustomerSelectionDAO();
				Integer customerSelectionMemberCount = customerSelectionDAO.countCustomerSelectionMembers(aCustomerSelectionId, null);
				if (customerSelectionMemberCount == 0) {
					return BCnPermissionLevel.DISABLED;
				}
			}
		}

		return permissionLevel;
	}

	/**
	 * Validates whether the customer selection is accessible for the given user
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerSelectionMemberEO Tested customer selection
	 * @param aWritableAccess Indicates whether the access mode is for writing or read-only
	 * @return permission level
	 */
	private BCnPermissionLevel validateCustomerSelectionMemberAccess(
			BCiSessionUser aSessionUser,
			BCcCustomerSelectionMemberEO aCustomerSelectionMemberEO,
			boolean aWritableAccess) {

		BCnPermissionLevel permissionLevel = validateCustomerSelectionAccess(
				aSessionUser,
				aCustomerSelectionMemberEO.getCustomerSelection(),
				aWritableAccess);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerInterestsModificationPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnCustomerSelectionSecurityAction.MODIFY_CUSTOMER_INTERESTS);
		return permissionLevel;
	}

	/**
	 * Resolves customer selection according to the customer selection identifier
	 *
	 * @param aCustomerSelectionId Customer selection identifier
	 * @return customer selection EO
	 */
	private BCcCustomerSelectionEO resolveCustomerSelection(BCcDataId aCustomerSelectionId) {
		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerSelectionDAO customerSelectionDAO = daoManager.getCustomerSelectionDAO();

		BCcCustomerSelectionEO customerSelectionEO = customerSelectionDAO.getCustomerSelection(aCustomerSelectionId, LockMode.NONE);

		return customerSelectionEO;
	}

	/**
	 * Resolves customer selection member according to the customer selection member identifier
	 *
	 * @param aCustomerSelectionMemberId Customer selection member identifier
	 * @return customer selection member EO
	 */
	private BCcCustomerSelectionMemberEO resolveCustomerSelectionMember(BCcDataId aCustomerSelectionMemberId) {
		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerSelectionDAO customerSelectionDAO = daoManager.getCustomerSelectionDAO();

		BCcCustomerSelectionMemberEO customerSelectionMemberEO = customerSelectionDAO.getCustomerSelectionMember(
				aCustomerSelectionMemberId,
				LockMode.NONE);

		return customerSelectionMemberEO;
	}

}
