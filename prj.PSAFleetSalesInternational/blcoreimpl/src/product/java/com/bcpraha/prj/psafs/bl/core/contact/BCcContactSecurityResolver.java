package com.bcpraha.prj.psafs.bl.core.contact;

import java.util.List;

import org.hibernate.LockMode;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.common.security.BCiSecurityManager;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.contact.BCnContactState;
import com.bcpraha.prj.psafs.bl.common.contact.BCnContactTargetType;
import com.bcpraha.prj.psafs.bl.common.system.BCiMarketMandantCondition;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRoleGroup;
import com.bcpraha.prj.psafs.bl.core.common.BCcCommonSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.common.BCnSecurityAccessType;
import com.bcpraha.prj.psafs.bl.core.common.BCsCommonSecurityUtils;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.contact.BCiContactDAO;
import com.bcpraha.prj.psafs.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.psafs.dal.dao.dealer.BCiDealerDAO;
import com.bcpraha.prj.psafs.dal.eo.contact.BCcContactDocumentEO;
import com.bcpraha.prj.psafs.dal.eo.contact.BCcContactEO;
import com.bcpraha.prj.psafs.dal.eo.contact.BCcContactPersonEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerEO;

/**
 * <p>
 * Title: {@link BCcContactSecurityResolver}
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
 * @date 29.4.2013 18:13:49
 */
@Service
public class BCcContactSecurityResolver extends BCcCommonSecurityResolver<BCnContactSecurityAction> implements BCiContactSecurityResolver {

	@Override
	public Class<BCnContactSecurityAction> getSecurityActionClass() {
		return BCnContactSecurityAction.class;
	}

	@Override
	public BCnPermissionLevel resolvePermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aDataId,
			BCnContactSecurityAction aSecurityAction) {

		if (BCnContactSecurityAction.VIEW_CONTACT.equals(aSecurityAction)) {
			return resolveContactViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnContactSecurityAction.MODIFY_CONTACT.equals(aSecurityAction)) {
			return resolveContactModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnContactSecurityAction.DELETE_CONTACT.equals(aSecurityAction)) {
			return resolveContactDeletionPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnContactSecurityAction.VIEW_CONTACT_PERSON.equals(aSecurityAction)) {
			return resolveContactPersonViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnContactSecurityAction.CREATE_CONTACT_PERSON.equals(aSecurityAction)) {
			return resolveContactPersonCreationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnContactSecurityAction.MODIFY_CONTACT_PERSON.equals(aSecurityAction)) {
			return resolveContactPersonModificationPermissionLevel(aSessionUser, aDataId);
		}
		else {
			throw new IllegalArgumentException("Unknown security action [" + aSecurityAction + "]!");
		}
	}

	@Override
	public BCnPermissionLevel resolvePermissionLevel(BCiSessionUser aSessionUser, BCnContactSecurityAction aSecurityAction) {
		throw new IllegalArgumentException("Unknown security action [" + aSecurityAction + "]!");
	}

	@Override
	public BCnPermissionLevel resolveContactListViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aDealerId,
			BCcDataId aCustomerId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnContactSecurityAction.VIEW_CONTACT_LIST);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}
		permissionLevel = validateDealerOrCustomerAccess(aSessionUser, aDealerId, aCustomerId, false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveContactListExportPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aDealerId,
			BCcDataId aCustomerId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnContactSecurityAction.EXPORT_CONTACT_LIST);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}
		permissionLevel = validateDealerOrCustomerAccess(aSessionUser, aDealerId, aCustomerId, false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveContactViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aContactId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnContactSecurityAction.VIEW_CONTACT);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}
		BCcContactEO contactEO = resolveContact(aContactId);
		permissionLevel = validateContactAccess(aSessionUser, contactEO, false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveContactCreationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aDealerId, BCcDataId aCustomerId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnContactSecurityAction.CREATE_CONTACT);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}
		permissionLevel = validateDealerOrCustomerAccess(aSessionUser, aDealerId, aCustomerId, true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveContactsModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aDealerId,
			BCcDataId aCustomerId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnContactSecurityAction.MODIFY_CONTACT);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}
		permissionLevel = validateDealerOrCustomerAccess(aSessionUser, aDealerId, aCustomerId, true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveContactModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aContactId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnContactSecurityAction.MODIFY_CONTACT);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}
		BCcContactEO contactEO = resolveContact(aContactId);
		permissionLevel = validateContactAccess(aSessionUser, contactEO, true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolvePlannedContactClosingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aContactId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnContactSecurityAction.MODIFY_CONTACT);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcContactEO contactEO = resolveContact(aContactId);
		if (BCnContactState.CLOSED.equals(contactEO.getContactState())) {
			return BCnPermissionLevel.HIDDEN;
		}

		permissionLevel = validateContactAccess(aSessionUser, contactEO, true);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveContactDeletionPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aContactId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnContactSecurityAction.DELETE_CONTACT);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}
		BCiSecurityManager securityManager = aSessionUser.getCurrentSecurityManager();
		boolean possibleToDeleteClosedContact = securityManager.isPossibleTo(BCnContactSecurityAction.DELETE_CLOSED_CONTACT);

		BCcContactEO contactEO = resolveContact(aContactId);
		permissionLevel = validateContactAccess(aSessionUser, contactEO, true);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCnContactState state = contactEO.getContactState();
		if (BCnContactState.CLOSED.equals(state) && !possibleToDeleteClosedContact) {
			return BCnPermissionLevel.DISABLED;
		}

		return BCnPermissionLevel.ENABLED;
	}

	@Override
	public BCnPermissionLevel resolveIsConfidentialShowingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aContactId) {
		BCnUserRole userRole = aSessionUser.getCurrentUserRole();

		if (BCnUserRoleGroup.DEALER.equals(userRole.getUserRoleGroup())) {
			return BCnPermissionLevel.HIDDEN;
		}

		BCnPermissionLevel permissionLevel;
		if (aContactId != null) {
			BCcContactEO contactEO = resolveContact(aContactId);
			permissionLevel = validateContactAccess(aSessionUser, contactEO, false);
		}
		else {
			permissionLevel = BCnPermissionLevel.ENABLED;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveContactMarketFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aContactId) {
		return resolveGeneralMarketFieldPermissionLevel(aSessionUser, aContactId);
	}

	@Override
	public BCnPermissionLevel resolveContactMandantFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aContactId) {

		if (aContactId != null) {
			BCcContactEO contactEO = resolveContact(aContactId);
			if (BCnContactTargetType.CUSTOMER.equals(contactEO.getContactTargetType())) {
				return BCnPermissionLevel.HIDDEN;
			}
		}
		BCnPermissionLevel permissionLevel = resolveGeneralMandantFieldPermissionLevel(aSessionUser, aContactId);
		return permissionLevel;
	}

	@Override
	public BCiContactSecurityCondition resolveContactSecurityCondition(BCiSessionUser aSessionUser, boolean aWriteableAccess) {
		BCnUserRole userRole = aSessionUser.getCurrentUserRole();

		BCiDaoManager daoManager = getDaoManager();
		BCiMarketMandantCondition marketMandantCondition = BCsCommonSecurityUtils.resolveMarketMandantCondition(
				aSessionUser,
				daoManager,
				null,
				true,
				null,
				null,
				false);
		List<BCcDataId> availableDealerIdList = BCsCommonSecurityUtils.resolveAvailableDealerIdList(aSessionUser, daoManager, aWriteableAccess);

		Boolean isConfidential;
		if (BCnUserRoleGroup.DEALER.equals(userRole.getUserRoleGroup())) {
			isConfidential = Boolean.FALSE;
		}
		else {
			isConfidential = null;
		}

		return new BCcContactSecurityCondition(marketMandantCondition, availableDealerIdList, isConfidential);
	}

	@Override
	public BCnPermissionLevel resolveContactDocumentDownloadingPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aContactDocumentId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnContactSecurityAction.DOWNLOAD_CONTACT_DOCUMENT);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}
		BCcContactDocumentEO contactDocumentEO = resolveContactDocument(aContactDocumentId);
		permissionLevel = validateContactAccess(aSessionUser, contactDocumentEO.getContact(), false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveContactPersonViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aContactPersonId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnContactSecurityAction.VIEW_CONTACT_PERSON);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}
		BCcContactPersonEO contactPersonEO = resolveContactPerson(aContactPersonId);
		permissionLevel = validateContactPersonAccess(aSessionUser, contactPersonEO, false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveContactPersonCreationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aContactId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnContactSecurityAction.CREATE_CONTACT_PERSON);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}
		BCcContactEO contactEO = resolveContact(aContactId);
		permissionLevel = validateContactAccess(aSessionUser, contactEO, true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveContactPersonsModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aContactId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnContactSecurityAction.MODIFY_CONTACT_PERSON);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}
		BCcContactEO contactEO = resolveContact(aContactId);
		permissionLevel = validateContactAccess(aSessionUser, contactEO, true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveContactPersonModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aContactPersonId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnContactSecurityAction.MODIFY_CONTACT_PERSON);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}
		BCcContactPersonEO customerPersonEO = resolveContactPerson(aContactPersonId);
		permissionLevel = validateContactPersonAccess(aSessionUser, customerPersonEO, true);

		return permissionLevel;
	}

	/**
	 * Validates whether the dealer is accessible for the given user
	 *
	 * @param aSessionUser Session user
	 * @param aDealerEO Tested dealer
	 * @param aWritableAccess Indicates whether the access mode is for writing or read-only
	 * @return permission level
	 */
	private BCnPermissionLevel validateDealerAccess(BCiSessionUser aSessionUser, BCcDealerEO aDealerEO, boolean aWritableAccess) {
		BCnSecurityAccessType securityAccessType = BCsCommonSecurityUtils.validateDealerAccess(aSessionUser, aDealerEO);

		return resolvePermissionLevel(securityAccessType, aWritableAccess);
	}

	/**
	 * Validates whether the customer is accessible for the given user
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerEO Tested customer
	 * @param aWritableAccess Indicates whether the access mode is for writing or read-only
	 * @return permission level
	 */
	private BCnPermissionLevel validateCustomerAccess(BCiSessionUser aSessionUser, BCcCustomerEO aCustomerEO, boolean aWritableAccess) {
		BCnSecurityAccessType securityAccessType = BCsCommonSecurityUtils.validateCustomerAccess(aSessionUser, getDaoManager(), aCustomerEO);

		return resolvePermissionLevel(securityAccessType, aWritableAccess);
	}

	/**
	 * Validates dealer or customer context
	 *
	 * @param aSessionUser Session user
	 * @param aDealerId Identifier of the dealer
	 * @param aCustomerId Identifier of the customer
	 * @param aWritableAccess Indicates whether the access mode is for writing or read-only
	 * @return permission level
	 */
	private BCnPermissionLevel validateDealerOrCustomerAccess(
			BCiSessionUser aSessionUser,
			BCcDataId aDealerId,
			BCcDataId aCustomerId,
			boolean aWritableAccess) {

		if ((aDealerId != null) && (aCustomerId != null)) {
			throw new IllegalArgumentException("Invalid combination of dealer and customer identifiers. Only one of them can be specified!");
		}

		if (aDealerId != null) {
			BCiDealerDAO dealerDAO = getDaoManager().getDealerDAO();
			BCcDealerEO dealerEO = dealerDAO.getDealer(aDealerId, LockMode.NONE);

			return validateDealerAccess(aSessionUser, dealerEO, aWritableAccess);
		}
		else if (aCustomerId != null) {
			BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
			BCcCustomerEO customerEO = customerDAO.getCustomer(aCustomerId, LockMode.NONE);

			return validateCustomerAccess(aSessionUser, customerEO, aWritableAccess);
		}
		else {
			return BCnPermissionLevel.ENABLED;
		}
	}

	/**
	 * Validates whether the contact is accessible for the given user
	 *
	 * @param aSessionUser Session user
	 * @param aContactEO Tested contact
	 * @param aWritableAccess Indicates whether the access mode is for writing or read-only
	 * @return permission level
	 */
	private BCnPermissionLevel validateContactAccess(BCiSessionUser aSessionUser, BCcContactEO aContactEO, boolean aWritableAccess) {
		BCnUserRole userRole = aSessionUser.getCurrentUserRole();

		if (BCnUserRoleGroup.DEALER.equals(userRole.getUserRoleGroup())) {
			if (aContactEO.isConfidential()) {
				return BCnPermissionLevel.HIDDEN;
			}
		}

		if (aContactEO.getDealer() != null) {
			return validateDealerAccess(aSessionUser, aContactEO.getDealer(), aWritableAccess);
		}
		else if (aContactEO.getCustomer() != null) {
			return validateCustomerAccess(aSessionUser, aContactEO.getCustomer(), aWritableAccess);
		}
		else {
			throw new IllegalStateException("Invalid contact data!");
		}
	}

	/**
	 * Validates whether the contact person is accessible for the given user
	 *
	 * @param aSessionUser Session user
	 * @param aContactPersonEO Tested contact person
	 * @param aWritableAccess Indicates whether the access mode is for writing or read-only
	 * @return permission level
	 */
	private BCnPermissionLevel validateContactPersonAccess(
			BCiSessionUser aSessionUser,
			BCcContactPersonEO aContactPersonEO,
			boolean aWritableAccess) {

		return BCnPermissionLevel.ENABLED;
	}

	/**
	 * Resolves contact according to the contact identifier
	 *
	 * @param aContactId Contact identifier
	 * @return contact
	 */
	private BCcContactEO resolveContact(BCcDataId aContactId) {
		BCiDaoManager daoManager = getDaoManager();
		BCiContactDAO contactDAO = daoManager.getContactDAO();

		BCcContactEO contactEO = contactDAO.getContact(aContactId, LockMode.NONE);

		return contactEO;
	}

	/**
	 * Resolves contact document according to the contact document identifier
	 *
	 * @param aContactDocumentId Contact document identifier
	 * @return contact document
	 */
	private BCcContactDocumentEO resolveContactDocument(BCcDataId aContactDocumentId) {
		BCiDaoManager daoManager = getDaoManager();
		BCiContactDAO contactDAO = daoManager.getContactDAO();

		BCcContactDocumentEO contactDocumentEO = contactDAO.getContactDocument(aContactDocumentId, LockMode.NONE);

		return contactDocumentEO;
	}

	/**
	 * Resolves contact person according to the contact person identifier
	 *
	 * @param aContactPersonId Contact person identifier
	 * @return contact person
	 */
	private BCcContactPersonEO resolveContactPerson(BCcDataId aContactPersonId) {
		BCiDaoManager daoManager = getDaoManager();
		BCiContactDAO contactDAO = daoManager.getContactDAO();

		BCcContactPersonEO contactPersonEO = contactDAO.getContactPerson(aContactPersonId, LockMode.NONE);

		return contactPersonEO;
	}

}
