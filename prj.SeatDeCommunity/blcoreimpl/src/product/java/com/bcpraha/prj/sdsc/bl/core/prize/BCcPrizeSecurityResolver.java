package com.bcpraha.prj.sdsc.bl.core.prize;

import java.util.Date;

import org.hibernate.LockMode;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnPrizeState;
import com.bcpraha.prj.sdsc.bl.core.common.BCnSecurityAccessType;
import com.bcpraha.prj.sdsc.bl.core.common.BCsCommonSecurityUtils;
import com.bcpraha.prj.sdsc.bl.core.community.BCcCommunitySecurityResolver;
import com.bcpraha.prj.sdsc.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.sdsc.dal.dao.BCiDaoManager;
import com.bcpraha.prj.sdsc.dal.dao.prize.BCiPrizeDAO;
import com.bcpraha.prj.sdsc.dal.eo.prize.BCcPrizeDefinitionEO;
import com.bcpraha.prj.sdsc.dal.eo.prize.BCcPrizeEO;
import com.bcpraha.prj.sdsc.dal.eo.salesman.BCcSalesmanEO;

/**
 * <p>
 * Title: {@link BCcPrizeSecurityResolver}
 * </p>
 * <p>
 * Description: Prize security resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author sergio.kriz
 * @date 5/3/2019 10:08 AM
 */
@Service
public class BCcPrizeSecurityResolver extends BCcCommunitySecurityResolver<BCnPrizeSecurityAction> implements BCiPrizeSecurityResolver {

	@Override
	public Class<BCnPrizeSecurityAction> getSecurityActionClass() {
		return BCnPrizeSecurityAction.class;
	}

	@Override
	public BCnPermissionLevel resolvePermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aDataId, BCnPrizeSecurityAction aSecurityAction) {

		if (BCnPrizeSecurityAction.DECIDE_PRIZE_ACCEPTANCE.equals(aSecurityAction)) {
			return resolvePrizeAcceptanceDecidingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnPrizeSecurityAction.MODIFY_PRIZE.equals(aSecurityAction)) {
			return resolvePrizeModificationPermissionLevel(aSessionUser, aDataId);
		}
		else {
			throw new IllegalArgumentException("Unknown security action [" + aSecurityAction + "]!");
		}
	}

	@Override
	public BCnPermissionLevel resolvePermissionLevel(
			BCiSessionUser aSessionUser, BCnPrizeSecurityAction aSecurityAction) {

		if (BCnPrizeSecurityAction.VIEW_SALESMAN_PRIZE.equals(aSecurityAction)) {
			return resolveSalesmanPrizeViewingPermissionLevel(aSessionUser);
		}
		else if (BCnPrizeSecurityAction.VIEW_NEW_PRIZE_LIST.equals(aSecurityAction)) {
			return resolveNewPrizeListViewingPermissionLevel(aSessionUser);
		}
		else if (BCnPrizeSecurityAction.VIEW_ACCEPTED_PRIZE_LIST.equals(aSecurityAction)) {
			return resolveAcceptedPrizeListViewingPermissionLevel(aSessionUser);
		}
		else if (BCnPrizeSecurityAction.VIEW_REFUSED_PRIZE_LIST.equals(aSecurityAction)) {
			return resolveRefusedPrizeListViewingPermissionLevel(aSessionUser);
		}
		else if (BCnPrizeSecurityAction.VIEW_PRIZE_LIST.equals(aSecurityAction)) {
			return resolvePrizeListViewingPermissionLevel(aSessionUser);
		}
		else if (BCnPrizeSecurityAction.GENERATE_PROFIT_TAXATION_REPORT.equals(aSecurityAction)) {
			return resolveProfitTaxationReportGenerationPermissionLevel(aSessionUser);
		}
		else if (BCnPrizeSecurityAction.NOTIFY_PRIZE_REFUSAL_DEADLINE.equals(aSecurityAction)) {
			return resolvePrizeRefusalDeadlineNotificationPermissionLevel(aSessionUser);
		}
		else if (BCnPrizeSecurityAction.GENERATE_COMPETITION_PRIZES.equals(aSecurityAction)) {
			return resolveCompetitionPrizesGenerationPermissionLevel(aSessionUser);
		}
		else if (BCnPrizeSecurityAction.IMPORT_PRIZES.equals(aSecurityAction)) {
			return resolvePrizeImportPermissionLevel(aSessionUser);
		}
		else if (BCnPrizeSecurityAction.ACCEPT_PRIZES.equals(aSecurityAction)) {
			return resolvePrizeAcceptancePermissionLevel(aSessionUser);
		}
		else if (BCnPrizeSecurityAction.UPDATE_PRIZES_TAXATION.equals(aSecurityAction)) {
			return resolvePrizeTaxationUpdatePermissionLevel(aSessionUser);
		}
		else {
			throw new IllegalArgumentException("Unknown security action [" + aSecurityAction + "]!");
		}
	}

	@Override
	public BCnPermissionLevel resolveSalesmanPrizeViewingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveCommunityPermissionLevel(aSessionUser, BCnPrizeSecurityAction.VIEW_SALESMAN_PRIZE);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcSalesmanEO salesmanEO = resolveCurrentSalesman(aSessionUser, false);
		if (salesmanEO != null) {
			permissionLevel = validateSalesmanAccess(aSessionUser, salesmanEO, false);
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveNewPrizeListViewingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveCommunityPermissionLevel(aSessionUser, BCnPrizeSecurityAction.VIEW_NEW_PRIZE_LIST);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcSalesmanEO salesmanEO = resolveCurrentSalesman(aSessionUser, false);
		if (salesmanEO != null) {
			permissionLevel = validateSalesmanAccess(aSessionUser, salesmanEO, false);
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolvePrizeAcceptanceDecidingPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aPrizeId) {

		BCnPermissionLevel permissionLevel = resolveCommunityPermissionLevel(aSessionUser, BCnPrizeSecurityAction.DECIDE_PRIZE_ACCEPTANCE);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		if (aPrizeId != null) {
			BCcPrizeEO prizeEO = resolvePrize(aPrizeId);

			if (!BCnPrizeState.NEW.equals(prizeEO.getPrizeState())) {
				return BCnPermissionLevel.HIDDEN;
			}

			BCcPrizeDefinitionEO prizeDefinitionEO = prizeEO.getPrizeDefinition();
			Date refusalDeadline = prizeDefinitionEO.getRefusalDeadline();
			Date currentDate = BCsDateTimeUtils.createCurrentDate();

			if (refusalDeadline != null && currentDate.after(refusalDeadline)) {
				return BCnPermissionLevel.HIDDEN;
			}

			permissionLevel = validatePrizeAccess(aSessionUser, prizeEO, true);

		}
		else {
			BCcSalesmanEO salesmanEO = resolveCurrentSalesman(aSessionUser, false);
			if (salesmanEO == null) {
				return BCnPermissionLevel.HIDDEN;
			}
			permissionLevel = validateSalesmanAccess(aSessionUser, salesmanEO, true);
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveAcceptedPrizeListViewingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveCommunityPermissionLevel(aSessionUser, BCnPrizeSecurityAction.VIEW_ACCEPTED_PRIZE_LIST);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcSalesmanEO salesmanEO = resolveCurrentSalesman(aSessionUser, false);
		if (salesmanEO != null) {
			permissionLevel = validateSalesmanAccess(aSessionUser, salesmanEO, false);
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveProfitTaxationReportGenerationPermissionLevel(BCiSessionUser aSessionUser) {

		BCnPermissionLevel permissionLevel = resolveCommunityPermissionLevel(
				aSessionUser,
				BCnPrizeSecurityAction.GENERATE_PROFIT_TAXATION_REPORT);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcSalesmanEO salesmanEO = resolveCurrentSalesman(aSessionUser, false);
		if (salesmanEO == null) {
			return BCnPermissionLevel.HIDDEN;
		}

		permissionLevel = validateSalesmanAccess(aSessionUser, salesmanEO, false);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCiDaoManager daoManager = getDaoManager();
		BCiPrizeDAO prizeDAO = daoManager.getPrizeDAO();

		Long prizeCount = prizeDAO.getPrizeCount(
				aSessionUser.getCurrentDepartmentId(),
				salesmanEO.getSalesmanId(),
				null,
				BCnPrizeState.ACCEPTED);
		if (prizeCount == null || prizeCount < 1) {
			return BCnPermissionLevel.HIDDEN;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveRefusedPrizeListViewingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveCommunityPermissionLevel(aSessionUser, BCnPrizeSecurityAction.VIEW_REFUSED_PRIZE_LIST);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcSalesmanEO salesmanEO = resolveCurrentSalesman(aSessionUser, false);
		if (salesmanEO != null) {
			permissionLevel = validateSalesmanAccess(aSessionUser, salesmanEO, false);
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolvePrizeListViewingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveCommunityPermissionLevel(aSessionUser, BCnPrizeSecurityAction.VIEW_PRIZE_LIST);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolvePrizeModificationPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aPrizeId) {

		BCnPermissionLevel permissionLevel = resolveCommunityPermissionLevel(aSessionUser, BCnPrizeSecurityAction.MODIFY_PRIZE);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		if (aPrizeId != null) {
			BCcPrizeEO prizeEO = resolvePrize(aPrizeId);
			permissionLevel = validatePrizeAccess(aSessionUser, prizeEO, true);
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolvePrizeSalesmanModificationPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aPrizeId) {

		BCnPermissionLevel permissionLevel = resolvePrizeAssignationFieldModificationPermissionLevel(aSessionUser, aPrizeId);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveIsPrizeRefusedModificationPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aPrizeId) {

		BCnPermissionLevel permissionLevel = resolvePrizeAssignationFieldModificationPermissionLevel(
				aSessionUser,
				aPrizeId);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcPrizeEO prizeEO = resolvePrize(aPrizeId);
		if (BCnPrizeState.FREE.equals(prizeEO.getPrizeState())) {
			return BCnPermissionLevel.DISABLED;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolvePrizeCountModificationPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aPrizeId) {

		BCnPermissionLevel permissionLevel = resolvePrizeAssignationFieldModificationPermissionLevel(aSessionUser, aPrizeId);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcPrizeEO prizeEO = resolvePrize(aPrizeId);
		if (prizeEO.getPrizeCount() <= 1 && !prizeEO.getPrizeDefinition().isPrizeSplitPossible()) {
			return BCnPermissionLevel.DISABLED;
		}

		return permissionLevel;
	}

	private BCnPermissionLevel resolvePrizeAssignationFieldModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aPrizeId) {
		BCnPermissionLevel permissionLevel = resolveCommunityPermissionLevel(aSessionUser, BCnPrizeSecurityAction.MODIFY_PRIZE);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcPrizeEO prizeEO = resolvePrize(aPrizeId);
		permissionLevel = validatePrizeAccess(aSessionUser, prizeEO, true);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		if (BCnPrizeState.REFUSED.equals(prizeEO.getPrizeState())) {
			return BCnPermissionLevel.DISABLED;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolvePrizeRefusalDeadlineNotificationPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnPrizeSecurityAction.NOTIFY_PRIZE_REFUSAL_DEADLINE);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCompetitionPrizesGenerationPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnPrizeSecurityAction.GENERATE_COMPETITION_PRIZES);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolvePrizeImportPermissionLevel(BCiSessionUser aSessionUser) {

		BCnPermissionLevel permissionLevel = resolveCommunityPermissionLevel(aSessionUser, BCnPrizeSecurityAction.IMPORT_PRIZES);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolvePrizeAcceptancePermissionLevel(BCiSessionUser aSessionUser) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnPrizeSecurityAction.ACCEPT_PRIZES);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolvePrizeTaxationUpdatePermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnPrizeSecurityAction.UPDATE_PRIZES_TAXATION);
		return permissionLevel;
	}

	private BCcPrizeEO resolvePrize(BCcDataId aPrizeId) {
		BCiPrizeDAO prizeDAO = getDaoManager().getPrizeDAO();
		BCcPrizeEO prizeEO = prizeDAO.getPrize(aPrizeId, LockMode.NONE);

		return prizeEO;
	}

	/**
	 * Validates whether the prize is accessible for the given user
	 *
	 * @param aSessionUser Session user
	 * @param aPrizeEO the prize EO
	 * @param aWritableAccess Indicates whether the access mode is for writing or read-only
	 * @return permission level
	 */
	protected BCnPermissionLevel validatePrizeAccess(BCiSessionUser aSessionUser, BCcPrizeEO aPrizeEO, boolean aWritableAccess) {
		BCnSecurityAccessType securityAccessType = BCsCommonSecurityUtils.validateDepartmentDependentDataAccess(
				aSessionUser,
				aPrizeEO.getPrizeDefinition());

		if (aPrizeEO.getSalesman() != null) {
			BCnSecurityAccessType salesmanAccessType = BCsCommonSecurityUtils.validateSalesmanAccess(aSessionUser, aPrizeEO.getSalesman());
			securityAccessType = BCsCommonSecurityUtils.resolveSecurityAccessType(
					salesmanAccessType,
					securityAccessType);
		}

		return resolvePermissionLevel(securityAccessType, aWritableAccess);
	}

}
