package com.bcpraha.prj.psafs.bl.core.system;

import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.core.common.BCcCommonSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerUserEO;

/**
 * <p>
 * Title: {@link BCcSystemSecurityResolver}
 * </p>
 * <p>
 * Description: System security resolver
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
 * @date 15. 4. 2014 14:34:04
 */
@Service
public class BCcSystemSecurityResolver extends BCcCommonSecurityResolver<BCnSystemSecurityAction> implements BCiSystemSecurityResolver {

	@Override
	public Class<BCnSystemSecurityAction> getSecurityActionClass() {
		return BCnSystemSecurityAction.class;
	}

	@Override
	public BCnPermissionLevel resolvePermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aDataId,
			BCnSystemSecurityAction aSecurityAction) {
		throw new IllegalArgumentException("Unknown security action [" + aSecurityAction + "]!");
	}

	@Override
	public BCnPermissionLevel resolvePermissionLevel(BCiSessionUser aSessionUser, BCnSystemSecurityAction aSecurityAction) {
		if (BCnSystemSecurityAction.CLEAN_DATABASE.equals(aSecurityAction)) {
			return resolveDatabaseCleaningPermissionLevel(aSessionUser);
		}
		else if (BCnSystemSecurityAction.CHANGE_USER_PASSWORD.equals(aSecurityAction)) {
			return resolveUserPasswordChangingPermissionLevel(aSessionUser);
		}
		else if (BCnSystemSecurityAction.VIEW_SYSTEM_CONTACT_PERSON_LIST.equals(aSecurityAction)) {
			return resolveSystemContactPersonListViewingPermissionLevel(aSessionUser);
		}
		else if (BCnSystemSecurityAction.GENERATE_KAM_SALES_AREA_REPORT.equals(aSecurityAction)) {
			return resolveKamSalesAreaReportGenerationPermissionLevel(aSessionUser);
		}
		else if (BCnSystemSecurityAction.GIVE_CONSENT_TO_PERSONAL_DATA_PROCESSING.equals(aSecurityAction)) {
			return resolveConsentToPersonalDataProcessingGivingPermissionLevel(aSessionUser);
		}
		else if (BCnSystemSecurityAction.WITHDRAW_CONSENT_TO_PERSONAL_DATA_PROCESSING.equals(aSecurityAction)) {
			return resolveConsentToPersonalDataProcessingWithdrawingPermissionLevel(aSessionUser);
		}
		else if (BCnSystemSecurityAction.VIEW_EXTERNAL_BANK_PRODUCT_LIST.equals(aSecurityAction)) {
			return resolveExternalBankProductListViewingPermissionLevel(aSessionUser);
		}
		else if (BCnSystemSecurityAction.EXPORT_EXTERNAL_BANK_PRODUCT_LIST.equals(aSecurityAction)) {
			return resolveExternalBankProductListExportPermissionLevel(aSessionUser);
		}
		else {
			throw new IllegalArgumentException("Unknown security action [" + aSecurityAction + "]!");
		}
	}

	@Override
	public BCnPermissionLevel resolveDatabaseCleaningPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnSystemSecurityAction.CLEAN_DATABASE);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveUserPasswordChangingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnSystemSecurityAction.CHANGE_USER_PASSWORD);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveConsentToPersonalDataProcessingGivingPermissionLevel(BCiSessionUser aSessionUser) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnSystemSecurityAction.GIVE_CONSENT_TO_PERSONAL_DATA_PROCESSING);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		if (aSessionUser.isCurrentConsentToPersonalDataProcessingGiven()) {
			return BCnPermissionLevel.HIDDEN;
		}

		boolean isCustomerUser = isCustomerUser(aSessionUser);

		if (!isCustomerUser) {
			return BCnPermissionLevel.HIDDEN;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveConsentToPersonalDataProcessingWithdrawingPermissionLevel(BCiSessionUser aSessionUser) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnSystemSecurityAction.WITHDRAW_CONSENT_TO_PERSONAL_DATA_PROCESSING);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		boolean isCustomerUser = isCustomerUser(aSessionUser);

		if (!isCustomerUser) {
			return BCnPermissionLevel.HIDDEN;
		}

		return permissionLevel;
	}

	private boolean isCustomerUser(BCiSessionUser aSessionUser) {

		BCcDataId currentCustomerId = aSessionUser.getCurrentCustomerId();
		if (currentCustomerId == null) {
			return false;
		}

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
		BCcCustomerUserEO customerUserEO = customerDAO.findCustomerUser(aSessionUser.getCurrentCustomerId(), aSessionUser.getUserId());

		return customerUserEO != null;

	}

	@Override
	public BCnPermissionLevel resolveSystemContactPersonListViewingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnSystemSecurityAction.VIEW_SYSTEM_CONTACT_PERSON_LIST);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveKamSalesAreaReportGenerationPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnSystemSecurityAction.GENERATE_KAM_SALES_AREA_REPORT);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveExternalBankProductListViewingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnSystemSecurityAction.VIEW_EXTERNAL_BANK_PRODUCT_LIST);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveExternalBankProductListExportPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnSystemSecurityAction.EXPORT_EXTERNAL_BANK_PRODUCT_LIST);
		return permissionLevel;
	}

}
