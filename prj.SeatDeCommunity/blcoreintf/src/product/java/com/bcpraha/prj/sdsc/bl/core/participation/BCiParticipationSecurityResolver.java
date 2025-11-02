package com.bcpraha.prj.sdsc.bl.core.participation;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.core.common.BCiCommonSecurityResolver;
import com.bcpraha.prj.sdsc.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCiParticipationSecurityResolver}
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
 * @date 15.01.2019 14:34
 */
public interface BCiParticipationSecurityResolver extends BCiCommonSecurityResolver<BCnParticipationSecurityAction> {

	/**
	 * Resolves permission level for the participation viewing
	 *
	 * @param aSessionUser session user
	 * @return permission level for the participation viewing
	 */
	BCnPermissionLevel resolveParticipationViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for the term of conditions notification viewing
	 *
	 * @param aSessionUser session user
	 * @return permission level for the term of conditions notification viewing
	 */
	BCnPermissionLevel resolveTocNotificationViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for the term of conditions viewing
	 *
	 * @param aSessionUser session user
	 * @return permission level for the term of conditions viewing
	 */
	BCnPermissionLevel resolveTocViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for the user agreement viewing
	 *
	 * @param aSessionUser session user
	 * @return permission level for the user agreement viewing
	 */
	BCnPermissionLevel resolveTocUserAgreementViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for the user summary viewing
	 *
	 * @param aSessionUser session user
	 * @return permission level for the user summary viewing
	 */
	BCnPermissionLevel resolveTocUserSummaryViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for the toc acceptance
	 *
	 * @param aSessionUser session user
	 * @return permission level for the toc acceptance
	 */
	BCnPermissionLevel resolveTocAcceptancePermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for the toc rejection
	 *
	 * @param aSessionUser session user
	 * @return permission level for the toc rejection
	 */
	BCnPermissionLevel resolveTocRejectionPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for the dealer participation viewing
	 *
	 * @param aSessionUser session user
	 * @return permission level for the dealer participation viewing
	 */
	BCnPermissionLevel resolveDealerParticipationViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for toc dealer agreement viewing
	 *
	 * @param aSessionUser session user
	 * @return permission level for the toc dealer agreement viewing
	 */
	BCnPermissionLevel resolveTocDealerAgreementViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * @param aSessionUser session user
	 * @param aAgreementId the identifier of the agreement
	 * @return permission level for the dealer toc acceptance
	 */
	BCnPermissionLevel resolveDealerTocAcceptancePermissionLevel(BCiSessionUser aSessionUser, BCcDataId aAgreementId);

	/**
	 * @param aSessionUser session user
	 * @param aAgreementId the identifier of the agreement
	 * @return permission level for the dealer toc rejection
	 */
	BCnPermissionLevel resolveDealerTocRejectionPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aAgreementId);

	/**
	 * Resolves permission level for sale competition email modification
	 *
	 * @param aSessionUser session user
	 * @return permission level for sale competition email modification
	 */
	BCnPermissionLevel resolveSaleCompetitionEmailModificationPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for the salesman registration
	 *
	 * @param aSessionUser session user
	 * @return permission level for the salesman registration
	 */
	BCnPermissionLevel resolveSalesmanRegistrationPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for the user list viewing
	 *
	 * @param aSessionUser the session user
	 * @return permission level for the user list  viewing
	 */
	BCnPermissionLevel resolveUserListViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for the user list report.
	 *
	 * @param aSessionUser the session user.
	 * @return permission level for the user list report.
	 */
	BCnPermissionLevel resolveUserListReportGenerationPermissionLevel(BCiSessionUser aSessionUser);

}
