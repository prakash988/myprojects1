package com.bcpraha.prj.psafs.bl.core.contact;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

import org.hibernate.LockMode;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.common.security.BCiSecurityManager;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.contact.BCnContactState;
import com.bcpraha.prj.psafs.bl.common.contact.BCnContactTargetType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.core.common.BCcCommonSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.common.BCnSecurityAccessType;
import com.bcpraha.prj.psafs.bl.core.common.BCsCommonSecurityUtils;
import com.bcpraha.prj.psafs.bl.common.customer.BCiCustomerDealerCondition;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.contact.BCiContactDAO;
import com.bcpraha.prj.psafs.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.psafs.dal.dao.dealer.BCiDealerDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.contact.BCcContactCategoryEO;
import com.bcpraha.prj.psafs.dal.eo.contact.BCcContactEO;
import com.bcpraha.prj.psafs.dal.eo.contact.BCcContactPersonEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserRoleEO;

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
		else if (BCnContactSecurityAction.LINK_CONTACT_WITH_OTHER_MANDANT.equals(aSecurityAction)) {
			return resolveContactOtherMandantLinkingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnContactSecurityAction.COPY_AND_LINK_CONTACT_DATA_WITH_OTHER_MANDANT.equals(aSecurityAction)) {
			return resolveContactDataOtherMandantCopyingAndLinkingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnContactSecurityAction.GENERATE_CONTACT_REPORT.equals(aSecurityAction)) {
			return resolveContactReportGenerationPermissionLevel(aSessionUser, aDataId);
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
		if (BCnContactSecurityAction.VIEW_CONTACT_OVERVIEW.equals(aSecurityAction)) {
			return resolveContactOverviewViewingPermissionLevel(aSessionUser);
		}
		else if (BCnContactSecurityAction.GENERATE_CUSTOMER_CONTACT_LIST_REPORT.equals(aSecurityAction)) {
			return resolveCustomerContactListReportGenerationPermissionLevel(aSessionUser);
		}
		else if (BCnContactSecurityAction.GENERATE_CONTACT_FREQUENCY_REPORT.equals(aSecurityAction)) {
			return resolveContactFrequencyPerCustomerReportGenerationPermissionLevel(aSessionUser);
		}
		else if (BCnContactSecurityAction.GENERATE_CONTACT_FREQUENCY_PER_CUSTOMER_REPORT.equals(aSecurityAction)) {
			return resolveContactFrequencyPerCustomerReportGenerationPermissionLevel(aSessionUser);
		}
		else {
			throw new IllegalArgumentException("Unknown security action [" + aSecurityAction + "]!");
		}
	}

	@Override
	public BCnPermissionLevel resolveContactOverviewViewingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnContactSecurityAction.VIEW_CONTACT_OVERVIEW);
		return permissionLevel;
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
	public BCnPermissionLevel resolveContactOtherMandantViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aContactId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnContactSecurityAction.VIEW_CONTACT_OF_OTHER_MANDANT);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}
		BCcContactEO contactEO = resolveContact(aContactId);

		permissionLevel = validateContactAccess(aSessionUser, contactEO, false);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCiContactDAO contactDAO = getDaoManager().getContactDAO();
		List<BCcContactEO> linkedContactList = contactDAO.getLinkedContactList(aContactId);
		if (linkedContactList.isEmpty()) {
			return BCnPermissionLevel.HIDDEN;
		}

		List<BCnMandant> linkedMandantList = linkedContactList.stream().map(e -> e.getMandant().getMandant()).collect(Collectors.toList());

		boolean userCanChangeContext = resolveUserCanChangeContext(aSessionUser, linkedMandantList);
		if (!userCanChangeContext) {
			return BCnPermissionLevel.HIDDEN;
		}

		return BCnPermissionLevel.ENABLED;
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
	public BCnPermissionLevel resolveContactOverviewForOtherUsersPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnContactSecurityAction.OVERVIEW_CONTACTS_OF_OTHER_USERS);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveContactOtherMandantLinkingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aContactId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnContactSecurityAction.LINK_CONTACT_WITH_OTHER_MANDANT);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}
		BCcContactEO contactEO = resolveContact(aContactId);
		permissionLevel = validateContactAccess(aSessionUser, contactEO, true);

		/* The contact has to be connected with a customer */
		if (contactEO.getCustomer() == null) {
			return BCnPermissionLevel.HIDDEN;
		}

		/* The contact can't be linked with another contact */
		BCiContactDAO contactDAO = getDaoManager().getContactDAO();

		List<BCcContactEO> linkedContactList = contactDAO.getLinkedContactList(aContactId);
		if (!linkedContactList.isEmpty()) {
			return BCnPermissionLevel.HIDDEN;
		}

		/* The customer has to be linked with another customer */
		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
		List<BCcCustomerEO> linkedCustomerList = customerDAO.getLinkedCustomerList(contactEO.getCustomerId());
		if (linkedCustomerList.isEmpty()) {
			return BCnPermissionLevel.HIDDEN;
		}

		List<BCnMandant> linkedMandantList = new ArrayList<>();
		for (BCcCustomerEO linkedCustomerEO : linkedCustomerList) {

			BCnMandant linkedMandant = linkedCustomerEO.getMandant().getMandant();

			/*
			 * The contact responsible user has to have at least one role in the context of the other
			 * mandant
			 */
			boolean responsibleUserHasMandantRole = resolveUserHasMandantRole(contactEO.getResponsibleUser(), linkedMandant);
			if (!responsibleUserHasMandantRole) {
				return BCnPermissionLevel.HIDDEN;
			}

			/* The contact category has to exist also for the other mandant */
			BCcContactCategoryEO linkedContactCategoryEO = contactDAO.findLinkedContactCategory(
					contactEO.getContactCategory().getContactCategoryId(),
					linkedMandant);
			if (linkedContactCategoryEO == null) {
				return BCnPermissionLevel.HIDDEN;
			}

			linkedMandantList.add(linkedMandant);
		}

		/* The user can be logged in the context of the other mandant */
		boolean userCanChangeContext = resolveUserCanChangeContext(aSessionUser, linkedMandantList);
		if (!userCanChangeContext) {
			return BCnPermissionLevel.HIDDEN;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveContactDataOtherMandantCopyingAndLinkingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aContactId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnContactSecurityAction.COPY_AND_LINK_CONTACT_DATA_WITH_OTHER_MANDANT);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}
		BCcContactEO contactEO = resolveContact(aContactId);
		permissionLevel = validateContactAccess(aSessionUser, contactEO, true);

		/* The contact has to be linked with another contact */
		BCiContactDAO contactDAO = getDaoManager().getContactDAO();
		List<BCcContactEO> linkedContactList = contactDAO.getLinkedContactList(aContactId);
		if (linkedContactList.isEmpty()) {
			return BCnPermissionLevel.HIDDEN;
		}

		List<BCnMandant> linkedMandantList = linkedContactList.stream().map(e -> e.getMandant().getMandant()).collect(Collectors.toList());

		/* The user can be logged in the context of the other mandant */
		boolean userCanChangeContext = resolveUserCanChangeContext(aSessionUser, linkedMandantList);
		if (!userCanChangeContext) {
			return BCnPermissionLevel.HIDDEN;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveContactReportGenerationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aContactId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnContactSecurityAction.GENERATE_CONTACT_REPORT);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}
		BCcContactEO contactEO = resolveContact(aContactId);
		permissionLevel = validateContactAccess(aSessionUser, contactEO, true);

		if (!BCnContactState.CLOSED.equals(contactEO.getContactState())) {
			return BCnPermissionLevel.HIDDEN;
		}

		if (!BCnContactTargetType.CUSTOMER.equals(contactEO.getContactTargetType())) {
			return BCnPermissionLevel.HIDDEN;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerContactListReportGenerationPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnContactSecurityAction.GENERATE_CUSTOMER_CONTACT_LIST_REPORT);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveContactFrequencyReportGenerationPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnContactSecurityAction.GENERATE_CONTACT_FREQUENCY_REPORT);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveContactFrequencyPerCustomerReportGenerationPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnContactSecurityAction.GENERATE_CONTACT_FREQUENCY_PER_CUSTOMER_REPORT);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveIsConfidentialShowingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aContactId) {
		BCnUserRole userRole = aSessionUser.getCurrentUserRole();

		if (userRole.isDealerUserRole()) {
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
	public boolean resolveIsValidContactResponsibleUser(BCiSessionUser aSessionUser, BCcDataId aUserId, boolean aIsContactConfidential) {
		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcUserEO userEO = systemDAO.getUser(aUserId, LockMode.NONE);

		boolean userHasMandantRole = resolveUserHasMandantRole(userEO, aSessionUser.getCurrentMandant());
		if (!userHasMandantRole) {
			return false;
		}

		if (aIsContactConfidential) {
			boolean nonDealerUser = false;

			Collection<BCcUserRoleEO> userRoleCollection = userEO.getUserRoleCollection();
			for (BCcUserRoleEO userRoleEO : userRoleCollection) {
				if (BCsObjectUtils.objectsEqual(userRoleEO.getMandant().getMandant(), aSessionUser.getCurrentMandant())) {
					if (!userRoleEO.getUserRoleDefinition().getUserRole().isDealerUserRole()) {
						nonDealerUser = true;
					}
				}
			}

			if (!nonDealerUser) {
				return false;
			}

		}

		return true;
	}

	@Override
	public BCiContactSecurityCondition resolveContactSecurityCondition(BCiSessionUser aSessionUser, boolean aWriteableAccess) {
		BCnUserRole userRole = aSessionUser.getCurrentUserRole();

		BCiDaoManager daoManager = getDaoManager();
		BCcDataId[] availableDealers = BCsCommonSecurityUtils.resolveAvailableDealers(aSessionUser, daoManager, aWriteableAccess);
		Boolean dealerBrokerFilter = BCsCommonSecurityUtils.resolveIsDealerBrokerFilter(aSessionUser, aWriteableAccess);
		BCcDataId[] excludedCustomers = BCsCommonSecurityUtils.resolveExcludedCustomers(aSessionUser, daoManager);
		BCiCustomerDealerCondition[] customerDealerConditions = BCsCommonSecurityUtils.resolveCustomerDealerConditions(
				aSessionUser,
				daoManager,
				aWriteableAccess);

		Boolean isConfidentail;
		if (userRole.isDealerUserRole()) {
			isConfidentail = Boolean.FALSE;
		}
		else {
			isConfidentail = null;
		}

		return new BCcContactSecurityCondition(
				availableDealers,
				dealerBrokerFilter,
				excludedCustomers,
				customerDealerConditions,
				isConfidentail);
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
		BCnSecurityAccessType securityAccessType = BCsCommonSecurityUtils.validateCustomerAccess(aSessionUser, aCustomerEO);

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

		if (userRole.isDealerUserRole()) {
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
