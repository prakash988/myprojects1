package com.bcpraha.prj.sdsc.bl.core.participation;

import org.hibernate.LockMode;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.common.security.BCiSecurityManager;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnCompetitionGroupType;
import com.bcpraha.prj.sdsc.bl.common.participation.BCnAgreementType;
import com.bcpraha.prj.sdsc.bl.common.system.BCnUserRole;
import com.bcpraha.prj.sdsc.bl.core.common.BCcCommonSecurityResolver;
import com.bcpraha.prj.sdsc.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.sdsc.dal.dao.BCiDaoManager;
import com.bcpraha.prj.sdsc.dal.dao.participation.BCiParticipationDAO;
import com.bcpraha.prj.sdsc.dal.eo.participation.BCcAgreementEO;
import com.bcpraha.prj.sdsc.dal.eo.participation.BCcDealerAgreementEO;

/**
 * <p>
 * Title: {@link BCcParticipationSecurityResolver}
 * </p>
 * <p>
 * Description: Participation security resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 15.01.2019 14:36
 */
@Service
public class BCcParticipationSecurityResolver extends BCcCommonSecurityResolver<BCnParticipationSecurityAction>
		implements BCiParticipationSecurityResolver {

	@Override
	public Class<BCnParticipationSecurityAction> getSecurityActionClass() {
		return BCnParticipationSecurityAction.class;
	}

	@Override
	public BCnPermissionLevel resolvePermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aDataId, BCnParticipationSecurityAction aSecurityAction) {
		if (BCnParticipationSecurityAction.ACCEPT_DEALER_TOC.equals(aSecurityAction)) {
			return resolveDealerTocAcceptancePermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnParticipationSecurityAction.REJECT_DEALER_TOC.equals(aSecurityAction)) {
			return resolveDealerTocRejectionPermissionLevel(aSessionUser, aDataId);
		}
		throw new IllegalArgumentException("Unknown security action [" + aSecurityAction + "]!");
	}

	@Override
	public BCnPermissionLevel resolvePermissionLevel(
			BCiSessionUser aSessionUser, BCnParticipationSecurityAction aSecurityAction) {

		if (BCnParticipationSecurityAction.VIEW_PARTICIPATION.equals(aSecurityAction)) {
			return resolveParticipationViewingPermissionLevel(aSessionUser);
		}
		else if (BCnParticipationSecurityAction.VIEW_TOC_USER_AGREEMENT.equals(aSecurityAction)) {
			return resolveTocUserAgreementViewingPermissionLevel(aSessionUser);
		}
		else if (BCnParticipationSecurityAction.VIEW_TOC_USER_SUMMARY.equals(aSecurityAction)) {
			return resolveTocUserSummaryViewingPermissionLevel(aSessionUser);
		}
		else if (BCnParticipationSecurityAction.ACCEPT_TOC.equals(aSecurityAction)) {
			return resolveTocAcceptancePermissionLevel(aSessionUser);
		}
		else if (BCnParticipationSecurityAction.REJECT_TOC.equals(aSecurityAction)) {
			return resolveTocRejectionPermissionLevel(aSessionUser);
		}
		else if (BCnParticipationSecurityAction.VIEW_DEALER_PARTICIPATION.equals(aSecurityAction)) {
			return resolveDealerParticipationViewingPermissionLevel(aSessionUser);
		}
		else if (BCnParticipationSecurityAction.VIEW_TOC_DEALER_AGREEMENT.equals(aSecurityAction)) {
			return resolveTocDealerAgreementViewingPermissionLevel(aSessionUser);
		}
		else if (BCnParticipationSecurityAction.MODIFY_SALE_COMPETITION_EMAIL.equals(aSecurityAction)) {
			return resolveSaleCompetitionEmailModificationPermissionLevel(aSessionUser);
		}
		else if (BCnParticipationSecurityAction.REGISTER_SALESMAN.equals(aSecurityAction)) {
			return resolveSalesmanRegistrationPermissionLevel(aSessionUser);
		}
		else if (BCnParticipationSecurityAction.VIEW_USER_LIST.equals(aSecurityAction)) {
			return resolveUserListViewingPermissionLevel(aSessionUser);
		}
		else if (BCnParticipationSecurityAction.GENERATE_USER_LIST_REPORT.equals(aSecurityAction)) {
			return resolveUserListReportGenerationPermissionLevel(aSessionUser);
		}
		else {
			throw new IllegalArgumentException("Unknown security action [" + aSecurityAction + "]!");
		}

	}

	@Override
	public BCnPermissionLevel resolveParticipationViewingPermissionLevel(BCiSessionUser aSessionUser) {

		BCnPermissionLevel permissionLevel = resolveParticipationPermissionLevel(
				aSessionUser,
				BCnParticipationSecurityAction.VIEW_PARTICIPATION,
				null,
				null,
				null);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveTocViewingPermissionLevel(BCiSessionUser aSessionUser) {

		BCnPermissionLevel permissionLevel = resolveParticipationPermissionLevel(
				aSessionUser,
				BCnParticipationSecurityAction.VIEW_TOC,
				null,
				null,
				null);

		return permissionLevel;

	}

	@Override
	public BCnPermissionLevel resolveTocNotificationViewingPermissionLevel(BCiSessionUser aSessionUser) {

		BCnPermissionLevel permissionLevel = resolveParticipationPermissionLevel(
				aSessionUser,
				BCnParticipationSecurityAction.VIEW_TOC_NOTIFICATION,
				false,
				null,
				null);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveTocUserAgreementViewingPermissionLevel(BCiSessionUser aSessionUser) {

		BCnUserRole currentUserRole = aSessionUser.getCurrentUserRole();
		if (currentUserRole.isSalesmanUserRole() && aSessionUser.getCurrentSalesmanId() == null) {
			BCiSecurityManager securityManager = aSessionUser.getCurrentSecurityManager();
			boolean possibleTo = securityManager.isPossibleTo(BCnParticipationSecurityAction.VIEW_TOC_USER_AGREEMENT);
			if (!possibleTo) {
				return BCnPermissionLevel.HIDDEN;
			}
		}

		BCnPermissionLevel permissionLevel = resolveParticipationPermissionLevel(
				aSessionUser,
				BCnParticipationSecurityAction.VIEW_TOC_USER_AGREEMENT,
				false,
				null,
				null);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveTocUserSummaryViewingPermissionLevel(BCiSessionUser aSessionUser) {

		BCnPermissionLevel permissionLevel = resolveParticipationPermissionLevel(
				aSessionUser,
				BCnParticipationSecurityAction.VIEW_TOC_USER_SUMMARY,
				true,
				true,
				null);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveTocAcceptancePermissionLevel(BCiSessionUser aSessionUser) {

		BCnPermissionLevel permissionLevel = resolveParticipationPermissionLevel(
				aSessionUser,
				BCnParticipationSecurityAction.ACCEPT_TOC,
				false,
				true,
				null);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveTocRejectionPermissionLevel(BCiSessionUser aSessionUser) {

		BCnPermissionLevel permissionLevel = resolveParticipationPermissionLevel(
				aSessionUser,
				BCnParticipationSecurityAction.REJECT_TOC,
				null,
				null,
				null);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveDealerParticipationViewingPermissionLevel(BCiSessionUser aSessionUser) {

		BCnPermissionLevel permissionLevel = resolveParticipationPermissionLevel(
				aSessionUser,
				BCnParticipationSecurityAction.VIEW_DEALER_PARTICIPATION,
				null,
				null,
				true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveTocDealerAgreementViewingPermissionLevel(BCiSessionUser aSessionUser) {

		BCnPermissionLevel permissionLevel = resolveParticipationPermissionLevel(
				aSessionUser,
				BCnParticipationSecurityAction.VIEW_TOC_DEALER_AGREEMENT,
				null,
				null,
				true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveDealerTocAcceptancePermissionLevel(BCiSessionUser aSessionUser, BCcDataId aAgreementId) {

		return resolveDealerAgreementPermissionLevel(
				aSessionUser,
				BCnParticipationSecurityAction.ACCEPT_DEALER_TOC,
				aAgreementId,
				false);
	}

	@Override
	public BCnPermissionLevel resolveDealerTocRejectionPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aAgreementId) {

		return resolveDealerAgreementPermissionLevel(
				aSessionUser,
				BCnParticipationSecurityAction.REJECT_DEALER_TOC,
				aAgreementId,
				true);
	}

	private BCnPermissionLevel resolveDealerAgreementPermissionLevel(
			BCiSessionUser aSessionUser,
			BCnParticipationSecurityAction aSecurityAction,
			BCcDataId aAgreementId,
			Boolean aDealerAgreementExist) {

		BCiParticipationDAO participationDAO = getDaoManager().getParticipationDAO();
		BCnPermissionLevel permissionLevel = resolveParticipationPermissionLevel(
				aSessionUser,
				aSecurityAction,
				null,
				null,
				true);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		if (aAgreementId == null) {
			return BCnPermissionLevel.HIDDEN;
		}

		BCcAgreementEO agreementEO = resolveAgreement(aAgreementId);
		if (!agreementEO.isActive()) {
			return BCnPermissionLevel.HIDDEN;
		}

		if (!BCnAgreementType.DEALER.equals(agreementEO.getAgreementType())) {
			return BCnPermissionLevel.HIDDEN;
		}

		if (!BCnCompetitionGroupType.SALESMAN_COMPETITION.equals(agreementEO.getCompetitionGroupType())) {
			return BCnPermissionLevel.HIDDEN;
		}

		if (aDealerAgreementExist != null) {
			BCcDealerAgreementEO dealerAgreementEO = participationDAO.findDealerAgreement(aAgreementId, aSessionUser.getCurrentDealerId());
			if (dealerAgreementEO == null == aDealerAgreementExist) {
				return BCnPermissionLevel.HIDDEN;
			}
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveSaleCompetitionEmailModificationPermissionLevel(BCiSessionUser aSessionUser) {

		BCnPermissionLevel permissionLevel = resolveParticipationPermissionLevel(
				aSessionUser,
				BCnParticipationSecurityAction.MODIFY_SALE_COMPETITION_EMAIL,
				true,
				null,
				null);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveSalesmanRegistrationPermissionLevel(BCiSessionUser aSessionUser) {

		BCnPermissionLevel permissionLevel = resolveParticipationPermissionLevel(
				aSessionUser,
				BCnParticipationSecurityAction.REGISTER_SALESMAN,
				null,
				false,
				null);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveUserListViewingPermissionLevel(BCiSessionUser aSessionUser) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnParticipationSecurityAction.VIEW_USER_LIST);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveUserListReportGenerationPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnParticipationSecurityAction.GENERATE_USER_LIST_REPORT);
		return permissionLevel;
	}

	private BCnPermissionLevel resolveParticipationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCnParticipationSecurityAction aSecurityAction,
			Boolean aAgreementAccepted,
			Boolean aSalesmanExist,
			Boolean aDealerExist) {

		BCiSecurityManager securityManager = aSessionUser.getCurrentSecurityManager();
		boolean possibleTo = securityManager.isPossibleTo(aSecurityAction);

		if (!possibleTo) {
			return BCnPermissionLevel.HIDDEN;
		}

		if (aAgreementAccepted != null && aSessionUser.isCurrentLastAgreementAccepted() != aAgreementAccepted) {
			return BCnPermissionLevel.HIDDEN;
		}

		if (aSalesmanExist != null && aSessionUser.getCurrentUserRole().isSalesmanUserRole()) {
			if (aSessionUser.getCurrentSalesmanId() == null == aSalesmanExist) {
				return BCnPermissionLevel.HIDDEN;
			}
		}

		if (aDealerExist != null && aSessionUser.getCurrentUserRole().isDealerUserRole()) {
			if (aSessionUser.getCurrentDealerId() == null == aDealerExist) {
				return BCnPermissionLevel.HIDDEN;
			}
		}

		return BCnPermissionLevel.ENABLED;
	}

	private BCcAgreementEO resolveAgreement(BCcDataId aAgreementId) {
		BCiDaoManager daoManager = getDaoManager();
		BCiParticipationDAO participationDAO = daoManager.getParticipationDAO();

		BCcAgreementEO agreementEO = participationDAO.getAgreement(aAgreementId, LockMode.NONE);

		return agreementEO;
	}
}
