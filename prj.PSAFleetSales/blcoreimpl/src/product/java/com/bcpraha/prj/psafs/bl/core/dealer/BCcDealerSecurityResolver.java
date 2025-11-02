package com.bcpraha.prj.psafs.bl.core.dealer;

import java.util.List;
import java.util.stream.Collectors;

import org.hibernate.LockMode;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.core.common.BCcCommonSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.common.BCnSecurityAccessType;
import com.bcpraha.prj.psafs.bl.core.common.BCsCommonSecurityUtils;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.dealer.BCiDealerDAO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerDocumentEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerPersonEO;

/**
 * <p>
 * Title: {@link BCcDealerSecurityResolver}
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
 * @date 6.3.2013 18:13:49
 */
@Service
public class BCcDealerSecurityResolver extends BCcCommonSecurityResolver<BCnDealerSecurityAction> implements BCiDealerSecurityResolver {

	@Override
	public Class<BCnDealerSecurityAction> getSecurityActionClass() {
		return BCnDealerSecurityAction.class;
	}

	@Override
	public BCnPermissionLevel resolvePermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aDataId,
			BCnDealerSecurityAction aSecurityAction) {
		if (BCnDealerSecurityAction.VIEW_DEALER.equals(aSecurityAction)) {
			return resolveDealerViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnDealerSecurityAction.VIEW_DEALER_INFO.equals(aSecurityAction)) {
			return resolveDealerInfoViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnDealerSecurityAction.MODIFY_DEALER.equals(aSecurityAction)) {
			return resolveDealerModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnDealerSecurityAction.VIEW_DEALER_CARE_DATA.equals(aSecurityAction)) {
			return resolveDealerCareDataViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnDealerSecurityAction.MODIFY_DEALER_CARE_DATA.equals(aSecurityAction)) {
			return resolveDealerCareDataModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnDealerSecurityAction.VIEW_DEALER_PERSON_LIST.equals(aSecurityAction)) {
			return resolveDealerPersonListViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnDealerSecurityAction.EXPORT_DEALER_PERSON_LIST.equals(aSecurityAction)) {
			return resolveDealerPersonListExportPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnDealerSecurityAction.VIEW_DEALER_PERSON.equals(aSecurityAction)) {
			return resolveDealerPersonViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnDealerSecurityAction.MODIFY_DEALER_PERSON.equals(aSecurityAction)) {
			return resolveDealerPersonModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnDealerSecurityAction.VIEW_DEALER_DOCUMENT_LIST.equals(aSecurityAction)) {
			return resolveDealerDocumentListViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnDealerSecurityAction.EXPORT_DEALER_DOCUMENT_LIST.equals(aSecurityAction)) {
			return resolveDealerDocumentListExportPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnDealerSecurityAction.VIEW_DEALER_DOCUMENT.equals(aSecurityAction)) {
			return resolveDealerDocumentViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnDealerSecurityAction.CREATE_DEALER_DOCUMENT.equals(aSecurityAction)) {
			return resolveDealerDocumentCreationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnDealerSecurityAction.MODIFY_DEALER_DOCUMENT.equals(aSecurityAction)) {
			return resolveDealerDocumentModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnDealerSecurityAction.DELETE_DEALER_DOCUMENT.equals(aSecurityAction)) {
			return resolveDealerDocumentDeletionPermissionLevel(aSessionUser, aDataId);
		}
		else {
			throw new IllegalArgumentException("Unknown security action [" + aSecurityAction + "]!");
		}
	}

	@Override
	public BCnPermissionLevel resolvePermissionLevel(BCiSessionUser aSessionUser, BCnDealerSecurityAction aSecurityAction) {
		if (BCnDealerSecurityAction.VIEW_DEALER_LIST.equals(aSecurityAction)) {
			return resolveDealerListViewingPermissionLevel(aSessionUser);
		}
		else if (BCnDealerSecurityAction.EXPORT_DEALER_LIST.equals(aSecurityAction)) {
			return resolveDealerListExportPermissionLevel(aSessionUser);
		}
		else if (BCnDealerSecurityAction.VIEW_DEALER_PERSON_LIST.equals(aSecurityAction)) {
			return resolveDealerPersonListViewingPermissionLevel(aSessionUser, null);
		}
		else if (BCnDealerSecurityAction.EXPORT_DEALER_PERSON_LIST.equals(aSecurityAction)) {
			return resolveDealerPersonListExportPermissionLevel(aSessionUser, null);
		}
		else {
			throw new IllegalArgumentException("Unknown security action [" + aSecurityAction + "]!");
		}
	}

	@Override
	public BCnPermissionLevel resolveDealerListViewingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnDealerSecurityAction.VIEW_DEALER_LIST);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveDealerListExportPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnDealerSecurityAction.EXPORT_DEALER_LIST);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveDealerViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aDealerId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnDealerSecurityAction.VIEW_DEALER);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}
		BCcDealerEO dealerEO = resolveDealer(aDealerId);
		permissionLevel = validateDealerAccess(aSessionUser, dealerEO, false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveDealerInfoViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aDealerId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnDealerSecurityAction.VIEW_DEALER_INFO);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}
		BCcDealerEO dealerEO = resolveDealer(aDealerId);
		permissionLevel = validateDealerAccess(aSessionUser, dealerEO, false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveDealerOtherMandantViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aDealerId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnDealerSecurityAction.VIEW_DEALER_OF_OTHER_MANDANT);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}
		BCcDealerEO dealerEO = resolveDealer(aDealerId);
		permissionLevel = validateDealerAccess(aSessionUser, dealerEO, false);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCiDealerDAO dealerDAO = getDaoManager().getDealerDAO();
		List<BCcDealerEO> linkedDealerList = dealerDAO.getLinkedDealerList(aDealerId);
		if (linkedDealerList.isEmpty()) {
			return BCnPermissionLevel.HIDDEN;
		}

		List<BCnMandant> linkedMandantList = linkedDealerList.stream().map(e -> e.getMandant().getMandant()).collect(Collectors.toList());

		boolean userCanChangeContext = resolveUserCanChangeContext(aSessionUser, linkedMandantList);
		if (!userCanChangeContext) {
			return BCnPermissionLevel.HIDDEN;
		}

		return BCnPermissionLevel.ENABLED;
	}

	@Override
	public BCnPermissionLevel resolveDealerModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aDealerId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnDealerSecurityAction.MODIFY_DEALER);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}
		BCcDealerEO dealerEO = resolveDealer(aDealerId);
		permissionLevel = validateDealerAccess(aSessionUser, dealerEO, true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveDealerCareDataViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aDealerId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnDealerSecurityAction.VIEW_DEALER_CARE_DATA);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}
		BCcDealerEO dealerEO = resolveDealer(aDealerId);
		permissionLevel = validateDealerAccess(aSessionUser, dealerEO, false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveDealerCareDataModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aDealerId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnDealerSecurityAction.MODIFY_DEALER_CARE_DATA);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}
		BCcDealerEO dealerEO = resolveDealer(aDealerId);
		permissionLevel = validateDealerAccess(aSessionUser, dealerEO, true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveUsedCarDealerTypeNameViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aDealerId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnDealerSecurityAction.VIEW_DEALER_INFO);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return BCnPermissionLevel.HIDDEN;
		}

		BCnMandant mandant;
		if (aDealerId != null) {
			BCcDealerEO dealerEO = resolveDealer(aDealerId);
			permissionLevel = validateDealerAccess(aSessionUser, dealerEO, false);
			if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
				return BCnPermissionLevel.HIDDEN;
			}

			mandant = dealerEO.getMandant().getMandant();
		}
		else {
			mandant = aSessionUser.getCurrentMandant();
		}

		return BCnMandant.PEUGEOT.equals(mandant) ? BCnPermissionLevel.ENABLED : BCnPermissionLevel.HIDDEN;
	}

	@Override
	public BCiDealerSecurityCondition resolveDealerSecurityCondition(BCiSessionUser aSessionUser, boolean aWriteableAccess) {
		return resolveDealerSecurityCondition(aSessionUser, aSessionUser.getCurrentMandant(), aWriteableAccess);
	}

	@Override
	public BCiDealerSecurityCondition resolveDealerSecurityCondition(
			BCiSessionUser aSessionUser,
			BCnMandant aMandant,
			boolean aWriteableAccess) {

		BCcDataId[] availableDealers = BCsCommonSecurityUtils.resolveAvailableDealers(
				aSessionUser,
				getDaoManager(),
				aMandant,
				aWriteableAccess);
		Boolean dealerBrokerFilter = BCsCommonSecurityUtils.resolveIsDealerBrokerFilter(aSessionUser, aMandant, aWriteableAccess);

		return new BCcDealerSecurityCondition(availableDealers, dealerBrokerFilter);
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

	@Override
	public BCnPermissionLevel resolveDealerPersonListViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aDealerId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnDealerSecurityAction.VIEW_DEALER_PERSON_LIST);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}
		if (aDealerId != null) {
			BCcDealerEO dealerEO = resolveDealer(aDealerId);
			permissionLevel = validateDealerAccess(aSessionUser, dealerEO, false);
		}
		else {
			permissionLevel = BCnPermissionLevel.ENABLED;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveDealerPersonListExportPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aDealerId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnDealerSecurityAction.EXPORT_DEALER_PERSON_LIST);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}
		if (aDealerId != null) {
			BCcDealerEO dealerEO = resolveDealer(aDealerId);
			permissionLevel = validateDealerAccess(aSessionUser, dealerEO, false);
		}
		else {
			permissionLevel = BCnPermissionLevel.ENABLED;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveDealerPersonViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aDealerPersonId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnDealerSecurityAction.VIEW_DEALER_PERSON);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}
		BCcDealerPersonEO dealerPersonEO = resolveDealerPerson(aDealerPersonId);
		permissionLevel = validateDealerPersonAccess(aSessionUser, dealerPersonEO, false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveDealerPersonModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aDealerPersonId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnDealerSecurityAction.MODIFY_DEALER_PERSON);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}
		BCcDealerPersonEO dealerPersonEO = resolveDealerPerson(aDealerPersonId);
		permissionLevel = validateDealerPersonAccess(aSessionUser, dealerPersonEO, true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveDealerPersonsModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aDealerId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnDealerSecurityAction.MODIFY_DEALER_PERSON);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}
		if (aDealerId != null) {
			BCcDealerEO dealerEO = resolveDealer(aDealerId);
			permissionLevel = validateDealerAccess(aSessionUser, dealerEO, true);
		}
		else {
			permissionLevel = BCnPermissionLevel.ENABLED;
		}

		return permissionLevel;
	}

	/* DEALER DOCUMENT */

	/**
	 * Validates whether the dealer person is accessible for the given user
	 *
	 * @param aSessionUser Session user
	 * @param aDealerPersonEO Tested dealer person
	 * @param aWritableAccess Indicates whether the access mode is for writing or read-only
	 * @return Permission level
	 */
	private BCnPermissionLevel validateDealerPersonAccess(
			BCiSessionUser aSessionUser,
			BCcDealerPersonEO aDealerPersonEO,
			boolean aWritableAccess) {
		BCcDealerEO dealerEO = aDealerPersonEO.getDealer();

		return validateDealerAccess(aSessionUser, dealerEO, aWritableAccess);
	}

	@Override
	public BCnPermissionLevel resolveDealerDocumentListViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aDealerId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnDealerSecurityAction.VIEW_DEALER_DOCUMENT_LIST);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}
		if (aDealerId != null) {
			BCcDealerEO dealerEO = resolveDealer(aDealerId);
			permissionLevel = validateDealerDocumentAccess(aSessionUser, dealerEO, null, false);
		}
		else {
			permissionLevel = BCnPermissionLevel.ENABLED;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveDealerDocumentListExportPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aDealerId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnDealerSecurityAction.EXPORT_DEALER_DOCUMENT_LIST);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}
		if (aDealerId != null) {
			BCcDealerEO dealerEO = resolveDealer(aDealerId);
			permissionLevel = validateDealerDocumentAccess(aSessionUser, dealerEO, null, false);
		}
		else {
			permissionLevel = BCnPermissionLevel.ENABLED;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveDealerDocumentViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aDealerDocumentId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnDealerSecurityAction.VIEW_DEALER_DOCUMENT);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}
		BCcDealerDocumentEO dealerDocumentEO = resolveDealerDocument(aDealerDocumentId);
		permissionLevel = validateDealerDocumentAccess(aSessionUser, null, dealerDocumentEO, false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveDealerDocumentCreationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aDealerId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnDealerSecurityAction.CREATE_DEALER_DOCUMENT);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}
		BCcDealerEO dealerEO = resolveDealer(aDealerId);
		permissionLevel = validateDealerDocumentAccess(aSessionUser, dealerEO, null, true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveDealerDocumentModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aDealerDocumentId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnDealerSecurityAction.MODIFY_DEALER_DOCUMENT);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}
		BCcDealerDocumentEO dealerDocumentEO = resolveDealerDocument(aDealerDocumentId);
		permissionLevel = validateDealerDocumentAccess(aSessionUser, null, dealerDocumentEO, true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveDealerDocumentDeletionPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aDealerDocumentId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnDealerSecurityAction.DELETE_DEALER_DOCUMENT);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}
		BCcDealerDocumentEO dealerDocumentEO = resolveDealerDocument(aDealerDocumentId);
		permissionLevel = validateDealerDocumentAccess(aSessionUser, null, dealerDocumentEO, true);

		return permissionLevel;
	}

	/**
	 * Validates whether the dealer document is accessible for the given user
	 *
	 * @param aSessionUser Session user
	 * @param aDealerEO Associated dealer
	 * @param aDealerDocumentEO Tested dealer document
	 * @param aWritableAccess Indicates whether the access mode is for writing or read-only
	 * @return permission level
	 */
	private BCnPermissionLevel validateDealerDocumentAccess(
			BCiSessionUser aSessionUser,
			BCcDealerEO aDealerEO,
			BCcDealerDocumentEO aDealerDocumentEO,
			boolean aWritableAccess) {

		BCcDealerEO dealerEO;
		if (aDealerDocumentEO != null) {
			dealerEO = aDealerDocumentEO.getDealer();
		}
		else {
			dealerEO = aDealerEO;
		}

		if (dealerEO == null) {
			throw new IllegalArgumentException("Dealer hasn't been specified!");
		}

		BCnPermissionLevel permissionLevel = validateDealerAccess(aSessionUser, dealerEO, aWritableAccess);
		return permissionLevel;
	}

	/**
	 * Resolves dealer according to its identifier
	 *
	 * @param aDealerId Dealer identifier
	 * @return Dealer
	 */
	private BCcDealerEO resolveDealer(BCcDataId aDealerId) {
		BCiDaoManager daoManager = getDaoManager();
		BCiDealerDAO dealerDAO = daoManager.getDealerDAO();

		BCcDealerEO dealerEO = dealerDAO.getDealer(aDealerId, LockMode.NONE);

		return dealerEO;
	}

	/**
	 * Resolves dealer person according to its identifier
	 *
	 * @param aDealerPersonId Dealer person identifier
	 * @return Dealer person
	 */
	private BCcDealerPersonEO resolveDealerPerson(BCcDataId aDealerPersonId) {
		BCiDaoManager daoManager = getDaoManager();
		BCiDealerDAO dealerDAO = daoManager.getDealerDAO();

		BCcDealerPersonEO dealerPersonEO = dealerDAO.getDealerPerson(aDealerPersonId, LockMode.NONE);

		return dealerPersonEO;
	}

	/**
	 * Resolves dealer document according to its identifier
	 *
	 * @param aDealerDocumentId dealer document identifier
	 * @return Customer document
	 */
	private BCcDealerDocumentEO resolveDealerDocument(BCcDataId aDealerDocumentId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiDealerDAO dealerDAO = daoManager.getDealerDAO();

		BCcDealerDocumentEO dealerDocumentEO = dealerDAO.getDealerDocument(aDealerDocumentId, LockMode.NONE);

		return dealerDocumentEO;
	}

}
