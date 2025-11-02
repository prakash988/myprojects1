package com.bcpraha.prj.psafs.bl.core.dealer;

import java.util.List;
import java.util.function.Function;

import org.hibernate.LockMode;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.system.BCiMarketMandantCondition;
import com.bcpraha.prj.psafs.bl.core.common.BCcCommonSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.common.BCnSecurityAccessType;
import com.bcpraha.prj.psafs.bl.core.common.BCsCommonSecurityUtils;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.dealer.BCiDealerDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerDocumentEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerPersonEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSystemConfigurationEO;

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
		else if (BCnDealerSecurityAction.UPDATE_DEALERS.equals(aSecurityAction)) {
			return resolveDealersUpdatePermissionLevel(aSessionUser);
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
		return resolveDealerPermissionLevel(aSessionUser, BCnDealerSecurityAction.VIEW_DEALER, aDealerId, false, null);
	}

	@Override
	public BCnPermissionLevel resolveDealerInfoViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aDealerId) {
		return resolveDealerPermissionLevel(aSessionUser, BCnDealerSecurityAction.VIEW_DEALER_INFO, aDealerId, false, null);
	}

	@Override
	public BCnPermissionLevel resolveDealerCareDataViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aDealerId) {
		return resolveDealerPermissionLevel(aSessionUser, BCnDealerSecurityAction.VIEW_DEALER_CARE_DATA, aDealerId, false, null);
	}

	@Override
	public BCnPermissionLevel resolveDealerCareDataModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aDealerId) {
		return resolveDealerPermissionLevel(aSessionUser, BCnDealerSecurityAction.MODIFY_DEALER_CARE_DATA, aDealerId, true, null);
	}

	@Override
	public BCnPermissionLevel resolveDealerIsScoringToolSupportedFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aDealerId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCnPermissionLevel permissionLevel = resolveDealerPermissionLevel(
				aSessionUser,
				BCnDealerSecurityAction.MODIFY_DEALER_CARE_DATA,
				aDealerId,
				true,
				(aDealerEO -> {
					BCcDataId marketMandantId = aDealerEO.getMarketMandant().getMarketMandantId();
					BCcSystemConfigurationEO systemConfigurationEO = systemDAO.getSystemConfiguration(marketMandantId);

					if (!systemConfigurationEO.isScoringToolSupported() || systemConfigurationEO.isScoringToolSupportedForAllDealers()) {
						return BCnPermissionLevel.DISABLED;
					}
					return BCnPermissionLevel.ENABLED;
				}));

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveDealerMarketFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aDealerId) {
		return resolveGeneralMarketFieldPermissionLevel(aSessionUser, aDealerId);
	}

	@Override
	public BCnPermissionLevel resolveDealerMandantFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aDealerId) {
		return resolveGeneralMandantFieldPermissionLevel(aSessionUser, aDealerId);
	}

	@Override
	public BCnPermissionLevel resolveDealersUpdatePermissionLevel(BCiSessionUser aSessionUser) {
		return resolveBasicPermissionLevel(aSessionUser, BCnDealerSecurityAction.UPDATE_DEALERS);
	}

	/**
	 * Resolves dealer general permission level
	 *
	 * @param aSessionUser the session user
	 * @param aSecurityAction the dealer security action
	 * @param aDealerId the identification of the dealer
	 * @param aWritableAccess Indicates whether the access mode is for writing or read-only
	 * @return the permission level
	 */
	private BCnPermissionLevel resolveDealerPermissionLevel(
			BCiSessionUser aSessionUser,
			BCnDealerSecurityAction aSecurityAction,
			BCcDataId aDealerId,
			boolean aWritableAccess,
			Function<BCcDealerEO, BCnPermissionLevel> aCustomPermissionResolver) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, aSecurityAction);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcDealerEO dealerEO = resolveDealer(aDealerId);
		permissionLevel = validateDealerAccess(aSessionUser, dealerEO, aWritableAccess);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		if (aCustomPermissionResolver != null) {
			permissionLevel = aCustomPermissionResolver.apply(dealerEO);
		}

		return permissionLevel;
	}

	@Override
	public BCiDealerSecurityCondition resolveDealerSecurityCondition(BCiSessionUser aSessionUser, boolean aWriteableAccess) {

		BCiDaoManager daoManager = getDaoManager();

		BCiMarketMandantCondition marketMandantCondition = BCsCommonSecurityUtils.resolveMarketMandantCondition(
				aSessionUser,
				daoManager,
				null,
				true,
				null,
				null,
				true);
		List<BCcDataId> availableDealerIdList = BCsCommonSecurityUtils.resolveAvailableDealerIdList(
				aSessionUser,
				daoManager,
				aWriteableAccess);

		return new BCcDealerSecurityCondition(marketMandantCondition, availableDealerIdList);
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
		return resolveDealerPersonListPermissionLevel(aSessionUser, BCnDealerSecurityAction.VIEW_DEALER_PERSON_LIST, aDealerId);
	}

	@Override
	public BCnPermissionLevel resolveDealerPersonListExportPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aDealerId) {
		return resolveDealerPersonListPermissionLevel(aSessionUser, BCnDealerSecurityAction.EXPORT_DEALER_PERSON_LIST, aDealerId);
	}

	private BCnPermissionLevel resolveDealerPersonListPermissionLevel(
			BCiSessionUser aSessionUser,
			BCnDealerSecurityAction aSecurityAction,
			BCcDataId aDealerId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, aSecurityAction);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}
		if (aDealerId != null) {
			BCcDealerEO dealerEO = resolveDealer(aDealerId);
			permissionLevel = validateDealerAccess(aSessionUser, dealerEO, false);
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

		return permissionLevel;
	}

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

	/* DEALER DOCUMENT */

	@Override
	public BCnPermissionLevel resolveDealerDocumentListViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aDealerId) {
		return resolveDealerDocumentListPermissionLevel(aSessionUser, BCnDealerSecurityAction.VIEW_DEALER_DOCUMENT_LIST, aDealerId);
	}

	@Override
	public BCnPermissionLevel resolveDealerDocumentListExportPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aDealerId) {
		return resolveDealerDocumentListPermissionLevel(aSessionUser, BCnDealerSecurityAction.EXPORT_DEALER_DOCUMENT_LIST, aDealerId);
	}

	private BCnPermissionLevel resolveDealerDocumentListPermissionLevel(
			BCiSessionUser aSessionUser,
			BCnDealerSecurityAction aSecurityAction,
			BCcDataId aDealerId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, aSecurityAction);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}
		if (aDealerId != null) {
			BCcDealerEO dealerEO = resolveDealer(aDealerId);
			permissionLevel = validateDealerDocumentAccess(aSessionUser, dealerEO, null, false);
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

	@Override
	public BCnPermissionLevel resolveDealerDocumentDownloadingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aDealerDocumentId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnDealerSecurityAction.DOWNLOAD_DEALER_DOCUMENT);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}
		BCcDealerDocumentEO dealerDocumentEO = resolveDealerDocument(aDealerDocumentId);
		permissionLevel = validateDealerDocumentAccess(aSessionUser, null, dealerDocumentEO, false);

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
