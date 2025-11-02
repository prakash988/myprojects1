package com.bcpraha.prj.psafs.bl.core.admin;

import org.hibernate.LockMode;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeType;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelType;
import com.bcpraha.prj.psafs.bl.core.common.BCcCommonSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.common.BCnSecurityAccessType;
import com.bcpraha.prj.psafs.bl.core.common.BCsCommonSecurityUtils;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.car.BCiCarDAO;
import com.bcpraha.prj.psafs.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelAttributeEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelSetEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarLineEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerInterestEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractConditionEO;

/**
 * <p>
 * Title: {@link BCcAdminSecurityResolver}
 * </p>
 * <p>
 * Description: Security resolver for administration
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jiri.pergl
 * @version $Rev$
 * @date 22.10.2013 13:34:51
 */

@Service
public class BCcAdminSecurityResolver extends BCcCommonSecurityResolver<BCnAdminSecurityAction> implements BCiAdminSecurityResolver {

	@Override
	public Class<BCnAdminSecurityAction> getSecurityActionClass() {
		return BCnAdminSecurityAction.class;
	}

	@Override
	public BCnPermissionLevel resolvePermissionLevel(BCiSessionUser aSessionUser, BCcDataId aDataId, BCnAdminSecurityAction aSecurityAction) {

		if (BCnAdminSecurityAction.VIEW_USER.equals(aSecurityAction)) {
			return resolveUserViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.MODIFY_USER.equals(aSecurityAction)) {
			return resolveUserModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.DELETE_USER.equals(aSecurityAction)) {
			return resolveUserDeletionPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.VIEW_CUSTOMER_INTEREST.equals(aSecurityAction)) {
			return resolveCustomerInterestViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.MODIFY_CUSTOMER_INTEREST.equals(aSecurityAction)) {
			return resolveCustomerInterestModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.DELETE_CUSTOMER_INTEREST.equals(aSecurityAction)) {
			return resolveCustomerInterestDeletionPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.VIEW_CAR_MODEL_SET.equals(aSecurityAction)) {
			return resolveCarModelSetViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.CREATE_CAR_MODEL_SET.equals(aSecurityAction)) {
			return resolveCarModelSetCreationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.MODIFY_CAR_MODEL_SET.equals(aSecurityAction)) {
			return resolveCarModelSetModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.DELETE_CAR_MODEL_SET.equals(aSecurityAction)) {
			return resolveCarModelSetDeletionPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.GENERATE_CAR_MODEL_SET_CONDITION_TEMPLATE.equals(aSecurityAction)) {
			return resolveCarModelSetConditionTemplateGenerationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.VIEW_CAR_MODEL.equals(aSecurityAction)) {
			return resolveCarModelViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.CREATE_CAR_MODEL.equals(aSecurityAction)) {
			return resolveCarModelCreationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.MODIFY_CAR_MODEL.equals(aSecurityAction)) {
			return resolveCarModelModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.DELETE_CAR_MODEL.equals(aSecurityAction)) {
			return resolveCarModelDeletionPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.GENERATE_AFFECTED_LCDV_CODES_REPORT.equals(aSecurityAction)) {
			return resolveAffectedLcdvCodesReportGenerationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.EXPORT_CUSTOMER_CONTRACT_CONDITION_DATA.equals(aSecurityAction)) {
			return resolveCustomerContractConditionDataExportPermissionLevel(aSessionUser, aDataId);
		}
		else {
			throw new IllegalArgumentException("Unknown security action [" + aSecurityAction + "]!");
		}

	}

	@Override
	public BCnPermissionLevel resolvePermissionLevel(BCiSessionUser aSessionUser, BCnAdminSecurityAction aSecurityAction) {
		if (BCnAdminSecurityAction.VIEW_USER_LIST.equals(aSecurityAction)) {
			return resolveUserListViewingPermissionLevel(aSessionUser);
		}
		else if (BCnAdminSecurityAction.EXPORT_USER_LIST.equals(aSecurityAction)) {
			return resolveUserListExportPermissionLevel(aSessionUser);
		}
		else if (BCnAdminSecurityAction.CREATE_USER.equals(aSecurityAction)) {
			return resolveUserCreationPermissionLevel(aSessionUser);
		}
		else if (BCnAdminSecurityAction.MERGE_USERS.equals(aSecurityAction)) {
			return resolveUserMergingPermissionLevel(aSessionUser);
		}
		else if (BCnAdminSecurityAction.VIEW_CUSTOMER_INTEREST_LIST.equals(aSecurityAction)) {
			return resolveCustomerInterestListViewingPermissionLevel(aSessionUser);
		}
		else if (BCnAdminSecurityAction.EXPORT_CUSTOMER_INTEREST_LIST.equals(aSecurityAction)) {
			return resolveCustomerInterestListExportPermissionLevel(aSessionUser);
		}
		else if (BCnAdminSecurityAction.CREATE_CUSTOMER_INTEREST.equals(aSecurityAction)) {
			return resolveCustomerInterestCreationPermissionLevel(aSessionUser);
		}
		else if (BCnAdminSecurityAction.VIEW_CAR_MODEL_SET_LIST.equals(aSecurityAction)) {
			return resolveCarModelSetListViewingPermissionLevel(aSessionUser);
		}
		else if (BCnAdminSecurityAction.EXPORT_CAR_MODEL_SET_LIST.equals(aSecurityAction)) {
			return resolveCarModelSetListExportPermissionLevel(aSessionUser);
		}
		else if (BCnAdminSecurityAction.CREATE_CAR_MODEL_SET.equals(aSecurityAction)) {
			return resolveCarModelSetCreationPermissionLevel(aSessionUser, null);
		}
		else if (BCnAdminSecurityAction.VIEW_CAR_MODEL_LIST.equals(aSecurityAction)) {
			return resolveCarModelListViewingPermissionLevel(aSessionUser);
		}
		else if (BCnAdminSecurityAction.EXPORT_CAR_MODEL_LIST.equals(aSecurityAction)) {
			return resolveCarModelListExportPermissionLevel(aSessionUser);
		}
		else if (BCnAdminSecurityAction.CREATE_CAR_MODEL.equals(aSecurityAction)) {
			return resolveCarModelCreationPermissionLevel(aSessionUser, null);
		}
		else if (BCnAdminSecurityAction.IMPORT_ARCAD_DATA.equals(aSecurityAction)) {
			return resolveArcadDataImportPermissionLevel(aSessionUser);
		}
		else if (BCnAdminSecurityAction.IMPORT_SSO_DATA.equals(aSecurityAction)) {
			return resolveSsoDataImportPermissionLevel(aSessionUser);
		}
		else if (BCnAdminSecurityAction.IMPORT_DIALOG_DATA.equals(aSecurityAction)) {
			return resolveDialogDataImportPermissionLevel(aSessionUser);
		}
		else if (BCnAdminSecurityAction.EXPORT_BKO_DATA.equals(aSecurityAction)) {
			return resolveBkoDataExportPermissionLevel(aSessionUser);
		}
		else if (BCnAdminSecurityAction.EXPORT_ESSOR_DATA.equals(aSecurityAction)) {
			return resolveEssorDataExportPermissionLevel(aSessionUser);
		}
		else if (BCnAdminSecurityAction.IMPORT_ESSOR_DATA.equals(aSecurityAction)) {
			return resolveEssorDataExportPermissionLevel(aSessionUser);
		}
		else if (BCnAdminSecurityAction.VIEW_ESSOR_EXPORT_LOG_LIST.equals(aSecurityAction)) {
			return resolveEssortExportLogListViewingPermissionLevel(aSessionUser);
		}
		else if (BCnAdminSecurityAction.EXPORT_ESSOR_EXPORT_LOG_LIST.equals(aSecurityAction)) {
			return resolveEssorExportLogListExportPermissionLevel(aSessionUser);
		}
		else if (BCnAdminSecurityAction.GENERATE_USER_LOGIN_STATISTICS_REPORT.equals(aSecurityAction)) {
			return resolveUserLoginStatisticsReportGenerationPermissionLevel(aSessionUser);
		}
		else if (BCnAdminSecurityAction.VIEW_CUSTOMER_CONTRACT_CONDITION_LIST.equals(aSecurityAction)) {
			return resolveCustomerContractConditionListViewingPermissionLevel(aSessionUser);
		}
		else if (BCnAdminSecurityAction.EXPORT_CUSTOMER_CONTRACT_CONDITION_LIST.equals(aSecurityAction)) {
			return resolveCustomerContractConditionListExportPermissionLevel(aSessionUser);
		}
		else if (BCnAdminSecurityAction.VALIDATE_CUSTOMER_CONTRACT_CONDITION_DATA.equals(aSecurityAction)) {
			return resolveCustomerContractConditionValidationPermissionLevel(aSessionUser);
		}
		else if (BCnAdminSecurityAction.IMPORT_CUSTOMER_CONTRACT_CONDITION_DATA.equals(aSecurityAction)) {
			return resolveCustomerContractConditionImportPermissionLevel(aSessionUser);
		}
		else if (BCnAdminSecurityAction.SPLIT_CUSTOMER_CONTRACT_PERIODS.equals(aSecurityAction)) {
			return resolveCustomerContractPeriodsSplittingPermissionLevel(aSessionUser);
		}
		else {
			throw new IllegalArgumentException("Unknown security action [" + aSecurityAction + "]!");
		}
	}

	/* User management */

	@Override
	public BCnPermissionLevel resolveUserListViewingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.VIEW_USER_LIST);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveUserListExportPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.EXPORT_USER_LIST);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveUserViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aUserId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.VIEW_USER);
		return permissionLevel;
	}

	/**
	 * {@inheritDoc}
	 *
	 * @see com.bcpraha.prj.psafs.bl.core.admin.BCiAdminSecurityResolver#resolveUserCreationPermissionLevel(com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser)
	 */
	@Override
	public BCnPermissionLevel resolveUserCreationPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.CREATE_USER);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveUserModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aUserId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.MODIFY_USER);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveUserDeletionPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aUserId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.DELETE_USER);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}
		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		if (systemDAO.resolveIsUserReferenced(aUserId, true)) {
			return BCnPermissionLevel.DISABLED;
		}

		return BCnPermissionLevel.ENABLED;
	}

	@Override
	public BCnPermissionLevel resolveUserMergingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.MERGE_USERS);
		return permissionLevel;
	}

	/* Customer interest management */

	@Override
	public BCnPermissionLevel resolveCustomerInterestListViewingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.VIEW_CUSTOMER_INTEREST_LIST);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerInterestListExportPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.EXPORT_CUSTOMER_INTEREST_LIST);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerInterestViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerInterestId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.VIEW_CUSTOMER_INTEREST);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}
		BCcCustomerInterestEO customerInterestEO = resolveCustomerInterest(aCustomerInterestId);
		permissionLevel = validateCustomerInterestAccess(aSessionUser, customerInterestEO, false);

		return permissionLevel;
	}

	/**
	 * {@inheritDoc}
	 *
	 * @see com.bcpraha.prj.psafs.bl.core.admin.BCiAdminSecurityResolver#resolveCustomerInterestCreationPermissionLevel(com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser)
	 */
	@Override
	public BCnPermissionLevel resolveCustomerInterestCreationPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.CREATE_CUSTOMER_INTEREST);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerInterestModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerInterestId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.MODIFY_CUSTOMER_INTEREST);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}
		BCcCustomerInterestEO customerInterestEO = resolveCustomerInterest(aCustomerInterestId);
		permissionLevel = validateCustomerInterestAccess(aSessionUser, customerInterestEO, true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerInterestDeletionPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerInterestId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.DELETE_CUSTOMER_INTEREST);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}
		BCcCustomerInterestEO customerInterestEO = resolveCustomerInterest(aCustomerInterestId);
		permissionLevel = validateCustomerInterestAccess(aSessionUser, customerInterestEO, true);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
		if (customerDAO.resolveIsCustomerInterestReferenced(aCustomerInterestId)) {
			return BCnPermissionLevel.DISABLED;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerInterestTypeModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerInterestId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.MODIFY_CUSTOMER_INTEREST);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}
		BCcCustomerInterestEO customerInterestEO = resolveCustomerInterest(aCustomerInterestId);
		permissionLevel = validateCustomerInterestAccess(aSessionUser, customerInterestEO, true);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
		if (customerDAO.resolveIsCustomerInterestReferenced(aCustomerInterestId)) {
			return BCnPermissionLevel.DISABLED;
		}

		return permissionLevel;
	}

	/* Car model set */

	@Override
	public BCnPermissionLevel resolveCarModelSetListViewingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.VIEW_CAR_MODEL_SET_LIST);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCarModelSetListExportPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.EXPORT_CAR_MODEL_SET_LIST);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCarModelSetViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCarModelSetId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.VIEW_CAR_MODEL_SET);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcCarModelSetEO carModelSetEO = resolveCarModelSet(aCarModelSetId);
		permissionLevel = validateCarModelSetAccess(aSessionUser, carModelSetEO, false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCarModelSetCreationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCarModelSetId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.CREATE_CAR_MODEL_SET);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		if (aCarModelSetId != null) {
			BCcCarModelSetEO carModelSetEO = resolveCarModelSet(aCarModelSetId);

			BCnCarModelType carModelSetType = carModelSetEO.getCarModelSetType();
			if (!BCnCarModelType.MANUAL.equals(carModelSetType)) {
				return BCnPermissionLevel.HIDDEN;
			}

			permissionLevel = validateCarModelSetAccess(aSessionUser, carModelSetEO, false);
			if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
				return permissionLevel;
			}

		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCarModelSetModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCarModelSetId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.MODIFY_CAR_MODEL_SET);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcCarModelSetEO carModelSetEO = resolveCarModelSet(aCarModelSetId);
		permissionLevel = validateCarModelSetAccess(aSessionUser, carModelSetEO, true);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCnCarModelType carModelSetType = carModelSetEO.getCarModelSetType();
		if (!BCnCarModelType.MANUAL.equals(carModelSetType)) {
			return BCnPermissionLevel.DISABLED;
		}

		BCiCarDAO carDAO = getDaoManager().getCarDAO();
		if (carDAO.resolveIsCarModelSetUsed(aCarModelSetId)) {
			return BCnPermissionLevel.DISABLED;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCarModelSetDeletionPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCarModelSetId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.DELETE_CAR_MODEL_SET);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcCarModelSetEO carModelSetEO = resolveCarModelSet(aCarModelSetId);
		permissionLevel = validateCarModelSetAccess(aSessionUser, carModelSetEO, true);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCnCarModelType carModelSetType = carModelSetEO.getCarModelSetType();
		if (!BCnCarModelType.MANUAL.equals(carModelSetType)) {
			return BCnPermissionLevel.DISABLED;
		}

		BCiCarDAO carDAO = getDaoManager().getCarDAO();
		if (carDAO.resolveIsCarModelSetReferenced(aCarModelSetId)) {
			return BCnPermissionLevel.DISABLED;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCarModelSetConditionTemplateGenerationPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aCarModelSetId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.GENERATE_CAR_MODEL_SET_CONDITION_TEMPLATE);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		if (aCarModelSetId != null) {
			BCcCarModelSetEO carModelSetEO = resolveCarModelSet(aCarModelSetId);
			permissionLevel = validateCarModelSetAccess(aSessionUser, carModelSetEO, false);
		}

		return permissionLevel;
	}

	/* Car model */

	@Override
	public BCnPermissionLevel resolveCarModelListViewingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.VIEW_CAR_MODEL_LIST);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCarModelListExportPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.EXPORT_CAR_MODEL_LIST);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCarModelViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCarModelId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.VIEW_CAR_MODEL);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcCarModelEO carModelEO = resolveCarModel(aCarModelId);
		permissionLevel = validateCarModelAccess(aSessionUser, carModelEO, false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCarModelCreationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCarModelId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.CREATE_CAR_MODEL);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		if (aCarModelId != null) {
			BCcCarModelEO carModelEO = resolveCarModel(aCarModelId);
			permissionLevel = validateCarModelAccess(aSessionUser, carModelEO, true);
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCarModelModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCarModelId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.MODIFY_CAR_MODEL);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcCarModelEO carModelEO = resolveCarModel(aCarModelId);

		permissionLevel = validateCarModelAccess(aSessionUser, carModelEO, true);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		if (!carModelEO.isUpdateEnabled()) {
			return BCnPermissionLevel.DISABLED;
		}

		BCnCarModelType carModelType = carModelEO.getCarModelType();
		if (!BCnCarModelType.MANUAL.equals(carModelType)) {
			return BCnPermissionLevel.DISABLED;
		}

		BCiCarDAO carDAO = getDaoManager().getCarDAO();

		BCcCarModelAttributeEO carModelAttributeEO = carModelEO.getCarModelAttributeCollection().stream()
				.filter(e -> BCnCarModelAttributeType.CAR_LINE.equals(e.getAttributeType()))
				.findFirst()
				.orElse(null);

		if (carModelAttributeEO == null) {
			return BCnPermissionLevel.DISABLED;
		}

		BCcExternalCarLineEO externalCarLineEO = carDAO.findExternalCarLine(carModelEO.getMandantId(), carModelAttributeEO.getValue());

		if (externalCarLineEO == null) {
			return BCnPermissionLevel.DISABLED;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCarModelAttributeModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCarModelId) {

		BCnPermissionLevel permissionLevel = resolveCarModelModificationPermissionLevel(aSessionUser, aCarModelId);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCarModelDeletionPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCarModelId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.DELETE_CAR_MODEL);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcCarModelEO carModelEO = resolveCarModel(aCarModelId);

		permissionLevel = validateCarModelAccess(aSessionUser, carModelEO, true);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		if (!carModelEO.isUpdateEnabled()) {
			return BCnPermissionLevel.DISABLED;
		}

		BCnCarModelType carModelType = carModelEO.getCarModelType();
		if (!BCnCarModelType.MANUAL.equals(carModelType)) {
			return BCnPermissionLevel.DISABLED;
		}

		BCiCarDAO carDAO = getDaoManager().getCarDAO();
		if (carDAO.resolveIsCarModelReferenced(aCarModelId)) {
			return BCnPermissionLevel.DISABLED;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveAffectedLcdvCodesReportGenerationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCarModelId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.GENERATE_AFFECTED_LCDV_CODES_REPORT);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		if (aCarModelId != null) {
			BCcCarModelEO carModelEO = resolveCarModel(aCarModelId);
			if (carModelEO.isSpecificCarModel()) {
				return BCnPermissionLevel.HIDDEN;
			}

			permissionLevel = validateCarModelAccess(aSessionUser, carModelEO, false);
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveArcadDataImportPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.IMPORT_ARCAD_DATA);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveSsoDataImportPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.IMPORT_SSO_DATA);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveDialogDataImportPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.IMPORT_DIALOG_DATA);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveBkoDataExportPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.EXPORT_BKO_DATA);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveEssorDataExportPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.EXPORT_ESSOR_DATA);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveEssorDataImportPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.IMPORT_ESSOR_DATA);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveEssortExportLogListViewingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.VIEW_ESSOR_EXPORT_LOG_LIST);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveEssorExportLogListExportPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.EXPORT_ESSOR_EXPORT_LOG_LIST);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveUserLoginStatisticsReportGenerationPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.GENERATE_USER_LOGIN_STATISTICS_REPORT);
		return permissionLevel;
	}

	/* Customer contract condition management */

	@Override
	public BCnPermissionLevel resolveCustomerContractConditionListViewingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.VIEW_CUSTOMER_CONTRACT_CONDITION_LIST);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerContractConditionListExportPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.EXPORT_CUSTOMER_CONTRACT_CONDITION_LIST);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerContractConditionDataExportPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerContractConditionId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.EXPORT_CUSTOMER_CONTRACT_CONDITION_DATA);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
		BCcCustomerContractConditionEO customerContractConditionEO = customerDAO.getCustomerContractCondition(
				aCustomerContractConditionId,
				LockMode.NONE);

		if (customerContractConditionEO.getCarModelSet() == null) {
			return BCnPermissionLevel.DISABLED;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerContractConditionValidationPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.VALIDATE_CUSTOMER_CONTRACT_CONDITION_DATA);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerContractConditionImportPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.IMPORT_CUSTOMER_CONTRACT_CONDITION_DATA);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerContractPeriodsSplittingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.SPLIT_CUSTOMER_CONTRACT_PERIODS);
		return permissionLevel;
	}

	/**
	 * Validates whether the customer interest is accessible for the given user
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerInterestEO Tested customer interest
	 * @param aWritableAccess Indicates whether the access mode is for writing or read-only
	 * @return permission level
	 */
	private BCnPermissionLevel validateCustomerInterestAccess(
			BCiSessionUser aSessionUser,
			BCcCustomerInterestEO aCustomerInterestEO,
			boolean aWritableAccess) {
		BCnSecurityAccessType securityAccessType = BCsCommonSecurityUtils.validateMandantDependentDataAccess(
				aSessionUser,
				aCustomerInterestEO.getCustomerInterestGroup());

		return resolvePermissionLevel(securityAccessType, aWritableAccess);
	}

	/**
	 * Resolves customer interest according to the customer interest identifier
	 *
	 * @param aCustomerInterestId Customer interest identifier
	 * @return customer interest EO
	 */
	private BCcCustomerInterestEO resolveCustomerInterest(BCcDataId aCustomerInterestId) {
		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcCustomerInterestEO customerInterestEO = customerDAO.getCustomerInterest(aCustomerInterestId, LockMode.NONE);

		return customerInterestEO;
	}

	/**
	 * Validates whether the car model set is accessible for the given user
	 *
	 * @param aSessionUser Session user
	 * @param aCarModelSetEO Tested car model set
	 * @param aWritableAccess Indicates whether the access mode is for writing or read-only
	 * @return permission level
	 */
	private BCnPermissionLevel validateCarModelSetAccess(
			BCiSessionUser aSessionUser,
			BCcCarModelSetEO aCarModelSetEO,
			boolean aWritableAccess) {
		BCnSecurityAccessType securityAccessType = BCsCommonSecurityUtils.validateMandantDependentDataAccess(
				aSessionUser,
				aCarModelSetEO);

		return resolvePermissionLevel(securityAccessType, aWritableAccess);
	}

	/**
	 * Resolves car model set according to the customer interest identifier
	 *
	 * @param aCarModelSetId Car model set identifier
	 * @return car model set EO
	 */
	private BCcCarModelSetEO resolveCarModelSet(BCcDataId aCarModelSetId) {
		BCiDaoManager daoManager = getDaoManager();
		BCiCarDAO carDAO = daoManager.getCarDAO();

		BCcCarModelSetEO carModelSetEO = carDAO.getCarModelSet(aCarModelSetId, LockMode.NONE);

		return carModelSetEO;
	}

	/**
	 * Validates whether the car model is accessible for the given user
	 *
	 * @param aSessionUser Session user
	 * @param aCarModelEO Tested car model
	 * @param aWritableAccess Indicates whether the access mode is for writing or read-only
	 * @return permission level
	 */
	private BCnPermissionLevel validateCarModelAccess(
			BCiSessionUser aSessionUser,
			BCcCarModelEO aCarModelEO,
			boolean aWritableAccess) {
		BCnSecurityAccessType securityAccessType = BCsCommonSecurityUtils.validateMandantDependentDataAccess(
				aSessionUser,
				aCarModelEO);

		return resolvePermissionLevel(securityAccessType, aWritableAccess);
	}

	/**
	 * Resolves car model according to the customer interest identifier
	 *
	 * @param aCarModelId Car model identifier
	 * @return car model set EO
	 */
	private BCcCarModelEO resolveCarModel(BCcDataId aCarModelId) {
		BCiDaoManager daoManager = getDaoManager();
		BCiCarDAO carDAO = daoManager.getCarDAO();

		BCcCarModelEO carModelEO = carDAO.getCarModel(aCarModelId, LockMode.NONE);

		return carModelEO;
	}

}
