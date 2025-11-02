package com.bcpraha.prj.psafs.bl.core.extsys;

import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.core.common.BCcCommonSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCcExternalSystemSecurityResolver}
 * </p>
 * <p>
 * Description: External System Security Resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 04.10.2019 12:23
 */
@Service
public class BCcExternalSystemSecurityResolver extends BCcCommonSecurityResolver<BCnExternalSystemSecurityAction>
		implements BCiExternalSystemSecurityResolver {

	@Override
	public Class<BCnExternalSystemSecurityAction> getSecurityActionClass() {
		return BCnExternalSystemSecurityAction.class;
	}

	@Override
	public BCnPermissionLevel resolvePermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aDataId,
			BCnExternalSystemSecurityAction aSecurityAction) {
		throw new IllegalArgumentException("Unknown security action [" + aSecurityAction + "]!");
	}

	@Override
	public BCnPermissionLevel resolvePermissionLevel(BCiSessionUser aSessionUser, BCnExternalSystemSecurityAction aSecurityAction) {
		if (BCnExternalSystemSecurityAction.IMPORT_EXTERNAL_ARCAD_DATA.equals(aSecurityAction)) {
			return resolveExternalArcadDataImportingPermissionLevel(aSessionUser);
		}
		else if (BCnExternalSystemSecurityAction.IMPORT_EXTERNAL_DIALOG_DATA.equals(aSecurityAction)) {
			return resolveExternalDialogDataImportingPermissionLevel(aSessionUser);
		}
		else if (BCnExternalSystemSecurityAction.IMPORT_EXTERNAL_ESSOR_DATA.equals(aSecurityAction)) {
			return resolveExternalEssorDataImportingPermissionLevel(aSessionUser);
		}
		else if (BCnExternalSystemSecurityAction.IMPORT_EXTERNAL_PSA_SSO_DATA.equals(aSecurityAction)) {
			return resolveExternalPsaSsoDataImportingPermissionLevel(aSessionUser);
		}
		else if (BCnExternalSystemSecurityAction.IMPORT_EXTERNAL_PSA_BANK_DATA.equals(aSecurityAction)) {
			return resolveExternalPsaBankDataImportingPermissionLevel(aSessionUser);
		}
		else if (BCnExternalSystemSecurityAction.IMPORT_EXTERNAL_PROFLEETS_DATA.equals(aSecurityAction)) {
			return resolveExternalProfleetsDataImportingPermissionLevel(aSessionUser);
		}
		else if (BCnExternalSystemSecurityAction.IMPORT_EXTERNAL_AO_DATA.equals(aSecurityAction)) {
			return resolveExternalAODataImportingPermissionLevel(aSessionUser);
		}
		else if (BCnExternalSystemSecurityAction.CHECK_EXTERNAL_IMPORT_DATA_RECEPTION.equals(aSecurityAction)) {
			return resolveExternalImportDataReceptionCheckPermissionLevel(aSessionUser);
		}
		else if (BCnExternalSystemSecurityAction.IMPORT_EXTERNAL_PV_DATA.equals(aSecurityAction)) {
			return resolveExternalPvDataImportingPermissionLevel(aSessionUser);
		}
		else {
			throw new IllegalArgumentException("Unknown security action [" + aSecurityAction + "]!");
		}
	}

	@Override
	public BCnPermissionLevel resolveExternalArcadDataImportingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnExternalSystemSecurityAction.IMPORT_EXTERNAL_ARCAD_DATA);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveExternalDialogDataImportingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnExternalSystemSecurityAction.IMPORT_EXTERNAL_DIALOG_DATA);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveExternalEssorDataImportingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnExternalSystemSecurityAction.IMPORT_EXTERNAL_ESSOR_DATA);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveExternalPsaSsoDataImportingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnExternalSystemSecurityAction.IMPORT_EXTERNAL_PSA_SSO_DATA);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveExternalPsaBankDataImportingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnExternalSystemSecurityAction.IMPORT_EXTERNAL_PSA_BANK_DATA);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveExternalProfleetsDataImportingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnExternalSystemSecurityAction.IMPORT_EXTERNAL_PROFLEETS_DATA);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveExternalAODataImportingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnExternalSystemSecurityAction.IMPORT_EXTERNAL_AO_DATA);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveExternalImportDataReceptionCheckPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnExternalSystemSecurityAction.CHECK_EXTERNAL_IMPORT_DATA_RECEPTION);
		return permissionLevel;
	}

	/**
	 * Resolves permission level for external PV data importing
	 *
	 * @param aSessionUser Session user
	 * @return permission level for external PV data importing
	 */
	@Override
	public BCnPermissionLevel resolveExternalPvDataImportingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnExternalSystemSecurityAction.IMPORT_EXTERNAL_PV_DATA);
		return permissionLevel;
	}
}
