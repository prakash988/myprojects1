package com.bcpraha.prj.sdsc.bl.core.sales;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.common.system.BCnUserRole;
import com.bcpraha.prj.sdsc.bl.core.common.BCcCommonSecurityResolver;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.BCiCompetitionProvider;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.BCiCompetitionProviders;
import com.bcpraha.prj.sdsc.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.sdsc.dal.dao.BCiDaoManager;
import com.bcpraha.prj.sdsc.dal.dao.competition.salesman.BCiSalesCompetitionDAO;
import com.bcpraha.prj.sdsc.dal.dao.sale.BCiSaleRegistrationDAO;
import com.bcpraha.prj.sdsc.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.BCcSaleEvaluationEO;
import com.bcpraha.prj.sdsc.dal.eo.sale.BCcExternalGsCarEO;
import com.bcpraha.prj.sdsc.dal.eo.sale.BCcSaleRegistrationEO;
import com.bcpraha.prj.sdsc.dal.eo.salesman.BCcSalesmanEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcExternalDwhUserEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCcSalesSecurityResolver}
 * </p>
 * <p>
 * Description: Sales security resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 15.01.2019 14:40
 */
@Service
public class BCcSalesSecurityResolver extends BCcCommonSecurityResolver<BCnSalesSecurityAction>
		implements BCiSalesSecurityResolver {

	@Autowired
	private BCiCompetitionProviders competitionProviders;

	@Override
	public Class<BCnSalesSecurityAction> getSecurityActionClass() {
		return BCnSalesSecurityAction.class;
	}

	@Override
	public BCnPermissionLevel resolvePermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aDataId, BCnSalesSecurityAction aSecurityAction) {

		if (BCnSalesSecurityAction.VIEW_SALE_REGISTRATION_STATISTICS.equals(aSecurityAction)) {
			return resolveSaleRegistrationStatisticsViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnSalesSecurityAction.UPDATE_SALE_REGISTRATION.equals(aSecurityAction)) {
			return resolveSaleRegistrationUpdatingPermissionLevel(aSessionUser, aDataId);
		}
		if (BCnSalesSecurityAction.DELETE_SALE_REGISTRATION.equals(aSecurityAction)) {
			return resolveSaleRegistrationDeletionPermissionLevel(aSessionUser, aDataId);
		}
		if (BCnSalesSecurityAction.VIEW_SALE_REGISTRATION_FORCE_VALIDATION_DATA.equals(aSecurityAction)) {
			return resolveSaleRegistrationForceValidationDataViewingPermissionLevel(aSessionUser, aDataId);
		}
		if (BCnSalesSecurityAction.MODIFY_SALE_REGISTRATION_FORCE_VALIDATION_DATA.equals(aSecurityAction)) {
			return resolveSaleRegistrationForceValidationDataModificationPermissionLevel(aSessionUser, aDataId);
		}
		throw new IllegalArgumentException("Unknown security action [" + aSecurityAction + "]!");
	}

	@Override
	public BCnPermissionLevel resolvePermissionLevel(
			BCiSessionUser aSessionUser, BCnSalesSecurityAction aSecurityAction) {

		if (BCnSalesSecurityAction.VIEW_SALES_RATING.equals(aSecurityAction)) {
			return resolveSalesRatingViewingPermissionLevel(aSessionUser);
		}
		if (BCnSalesSecurityAction.VIEW_SALE_REGISTRATION_LIST.equals(aSecurityAction)) {
			return resolveSaleRegistrationListViewingPermissionLevel(aSessionUser);
		}
		if (BCnSalesSecurityAction.SEARCH_SALE_REGISTRATION.equals(aSecurityAction)) {
			return resolveSaleRegistrationSearchingPermissionLevel(aSessionUser);
		}
		else if (BCnSalesSecurityAction.UPDATE_ALL_SALE_REGISTRATIONS.equals(aSecurityAction)) {
			return resolveAllSaleRegistrationsUpdatingPermissionLevel(aSessionUser);
		}
		else {
			throw new IllegalArgumentException("Unknown security action [" + aSecurityAction + "]!");
		}
	}

	@Override
	public BCnPermissionLevel resolveSalesRatingViewingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnSalesSecurityAction.VIEW_SALES_RATING);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcSalesmanEO salesmanEO = resolveCurrentSalesman(aSessionUser, false);
		if (salesmanEO == null) {
			BCnUserRole currentUserRole = aSessionUser.getCurrentUserRole();

			if (currentUserRole.isSalesmanUserRole()) {
				return BCnPermissionLevel.HIDDEN;
			}
		}
		else {
			permissionLevel = validateSalesmanAccess(aSessionUser, salesmanEO, false);
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveSaleRegistrationListViewingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnSalesSecurityAction.VIEW_SALE_REGISTRATION_LIST);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcSalesmanEO salesmanEO = resolveCurrentSalesman(aSessionUser, false);
		if (salesmanEO == null) {
			BCnUserRole currentUserRole = aSessionUser.getCurrentUserRole();

			if (currentUserRole.isSalesmanUserRole()) {
				return BCnPermissionLevel.HIDDEN;
			}
		}
		else {
			permissionLevel = validateSalesmanAccess(aSessionUser, salesmanEO, false);
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveSaleRegistrationSearchingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnSalesSecurityAction.SEARCH_SALE_REGISTRATION);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveSaleRegistrationCreationPermissionLevel(
			BCiSessionUser aSessionUser,
			boolean aSkipExternalCarValidation) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnSalesSecurityAction.CREATE_SALE_REGISTRATION);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcSalesmanEO salesmanEO = resolveCurrentSalesman(aSessionUser, false);
		if (salesmanEO == null) {
			return BCnPermissionLevel.HIDDEN;
		}

		permissionLevel = validateSalesmanAccess(aSessionUser, salesmanEO, true);

		BCnUserRole currentUserRole = aSessionUser.getCurrentUserRole();
		if (currentUserRole.isSalesmanUserRole() && aSkipExternalCarValidation) {
			return BCnPermissionLevel.HIDDEN;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveAvailableSaleDeletionPermissionLevel(
			BCiSessionUser aSessionUser, String aCommissionNumber, Integer aCommissionYear) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnSalesSecurityAction.DELETE_AVAILABLE_SALE);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcSalesmanEO salesmanEO = resolveCurrentSalesman(aSessionUser, true);
		permissionLevel = validateSalesmanAccess(aSessionUser, salesmanEO, true);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		if (aCommissionNumber != null && aCommissionYear != null) {

			BCiDaoManager daoManager = getDaoManager();
			BCiSaleRegistrationDAO saleRegistrationDAO = daoManager.getSaleRegistrationDAO();

			BCcExternalGsCarEO externalGsCarEO = saleRegistrationDAO.findExternalGsCar(aCommissionNumber, aCommissionYear);

			if (externalGsCarEO == null) {
				return BCnPermissionLevel.HIDDEN;
			}

			String salesmanNumber = externalGsCarEO.getSalesmanNumber();
			if (StringUtils.isNotEmpty(salesmanNumber)) {
				BCcUserEO userEO = salesmanEO.getUser();

				BCiSystemDAO systemDAO = daoManager.getSystemDAO();
				BCcExternalDwhUserEO externalUserEO = systemDAO.findExternalUser(userEO.getPortalUserId());
				if (externalUserEO == null || !BCsObjectUtils.objectsEqual(externalUserEO.getSalesmanNumber(), salesmanNumber)) {
					return BCnPermissionLevel.HIDDEN;
				}
			}
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveSaleRegistrationUpdatingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aSaleRegistrationId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnSalesSecurityAction.UPDATE_SALE_REGISTRATION);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		if (aSaleRegistrationId == null) {
			throw new IllegalArgumentException("Sale registration id cant be null!");
		}

		BCiDaoManager daoManager = getDaoManager();

		BCiSaleRegistrationDAO saleRegistrationDAO = daoManager.getSaleRegistrationDAO();
		BCcSaleRegistrationEO salesRegistrationEO = saleRegistrationDAO.getSalesRegistration(aSaleRegistrationId, LockMode.NONE);

		permissionLevel = validateSaleRegistrationAccess(aSessionUser, salesRegistrationEO, true);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCiSalesCompetitionDAO salesCompetitionDAO = daoManager.getSalesCompetitionDAO();
		List<BCcSaleEvaluationEO> saleEvaluationList = salesCompetitionDAO.getSaleEvaluationList(aSaleRegistrationId, null);

		if (!saleEvaluationList.isEmpty()) {
			boolean evaluationActive = saleEvaluationList.stream()
					.anyMatch(e -> e.getSaleEvaluationGroup().getSalesCompetition().isEvaluationActive());

			if (!evaluationActive) {
				return BCnPermissionLevel.HIDDEN;
			}
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveAllSaleRegistrationsUpdatingPermissionLevel(
			BCiSessionUser aSessionUser) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnSalesSecurityAction.UPDATE_ALL_SALE_REGISTRATIONS);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveSaleRegistrationDeletionPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aSaleRegistrationId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnSalesSecurityAction.DELETE_SALE_REGISTRATION);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		if (aSaleRegistrationId == null) {
			throw new IllegalArgumentException("Sale registration id cant be null!");
		}

		BCiDaoManager daoManager = getDaoManager();
		BCiSaleRegistrationDAO saleRegistrationDAO = daoManager.getSaleRegistrationDAO();
		BCiSalesCompetitionDAO salesCompetitionDAO = daoManager.getSalesCompetitionDAO();

		BCcSaleRegistrationEO salesRegistrationEO = saleRegistrationDAO.getSalesRegistration(aSaleRegistrationId, LockMode.NONE);

		permissionLevel = validateSaleRegistrationAccess(aSessionUser, salesRegistrationEO, true);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		List<BCcSaleEvaluationEO> saleEvaluationList = salesCompetitionDAO.getSaleEvaluationList(aSaleRegistrationId, null);

		if (!saleEvaluationList.isEmpty()) {
			boolean closedEvaluation = saleEvaluationList.stream()
					.anyMatch(e -> e.getPoints() != null && !e.getSaleEvaluationGroup().getSalesCompetition().isEvaluationActive());

			if (closedEvaluation) {
				return BCnPermissionLevel.HIDDEN;
			}
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveSaleRegistrationStatisticsViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSaleRegistrationId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnSalesSecurityAction.VIEW_SALE_REGISTRATION_STATISTICS);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		if (aSaleRegistrationId != null) {
			BCiSaleRegistrationDAO saleRegistrationDAO = getDaoManager().getSaleRegistrationDAO();

			BCcSaleRegistrationEO salesRegistrationEO = saleRegistrationDAO.getSalesRegistration(aSaleRegistrationId, LockMode.NONE);
			permissionLevel = validateSaleRegistrationAccess(aSessionUser, salesRegistrationEO, false);
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveSaleRegistrationForceValidationDataViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSaleRegistrationId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnSalesSecurityAction.VIEW_SALE_REGISTRATION_FORCE_VALIDATION_DATA);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		if (aSaleRegistrationId != null) {
			BCiSaleRegistrationDAO saleRegistrationDAO = getDaoManager().getSaleRegistrationDAO();

			BCcSaleRegistrationEO salesRegistrationEO = saleRegistrationDAO.getSalesRegistration(aSaleRegistrationId, LockMode.NONE);
			permissionLevel = validateSaleRegistrationAccess(aSessionUser, salesRegistrationEO, false);
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveSaleRegistrationForceValidationDataModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSaleRegistrationId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnSalesSecurityAction.MODIFY_SALE_REGISTRATION_FORCE_VALIDATION_DATA);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCiSaleRegistrationDAO saleRegistrationDAO = getDaoManager().getSaleRegistrationDAO();
		BCcSaleRegistrationEO salesRegistrationEO = saleRegistrationDAO.getSalesRegistration(aSaleRegistrationId, LockMode.NONE);
		permissionLevel = validateSaleRegistrationAccess(aSessionUser, salesRegistrationEO, true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveSaleRegistrationForceValidationItemModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSaleRegistrationId,
			BCcDataId aCompetitionId) {

		BCnPermissionLevel permissionLevel = resolveSaleRegistrationForceValidationDataModificationPermissionLevel(
				aSessionUser,
				aSaleRegistrationId);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCiCompetitionProvider provider = competitionProviders.getProvider(aCompetitionId);
		if (!provider.resolveIsEvaluationActive()) {
			return BCnPermissionLevel.DISABLED;
		}

		return permissionLevel;
	}
}
