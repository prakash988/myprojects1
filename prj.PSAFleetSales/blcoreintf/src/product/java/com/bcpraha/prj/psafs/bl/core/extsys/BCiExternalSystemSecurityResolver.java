package com.bcpraha.prj.psafs.bl.core.extsys;

import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.core.common.BCiCommonSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCiExternalSystemSecurityResolver}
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
 * @date 04.10.2019 12:19
 */
public interface BCiExternalSystemSecurityResolver extends BCiCommonSecurityResolver<BCnExternalSystemSecurityAction> {

	/**
	 * Resolves permission level for external arcad data importing
	 *
	 * @param aSessionUser Session user
	 * @return permission level for external arcad data importing
	 */
	BCnPermissionLevel resolveExternalArcadDataImportingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for external dialog data importing
	 *
	 * @param aSessionUser Session user
	 * @return permission level for external dialog data importing
	 */
	BCnPermissionLevel resolveExternalDialogDataImportingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for external essor data importing
	 *
	 * @param aSessionUser Session user
	 * @return permission level for external essor data importing
	 */
	BCnPermissionLevel resolveExternalEssorDataImportingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for external psa sso data importing
	 *
	 * @param aSessionUser Session user
	 * @return permission level for external psa sso data importing
	 */
	BCnPermissionLevel resolveExternalPsaSsoDataImportingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for external psa bank data importing
	 *
	 * @param aSessionUser Session user
	 * @return permission level for external psa bank data importing
	 */
	BCnPermissionLevel resolveExternalPsaBankDataImportingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for external profleets data importing
	 *
	 * @param aSessionUser Session user
	 * @return permission level for external profleets data importing
	 */
	BCnPermissionLevel resolveExternalProfleetsDataImportingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for external AO data importing
	 *
	 * @param aSessionUser Session user
	 * @return permission level for external AO data importing
	 */
	BCnPermissionLevel resolveExternalAODataImportingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for external import data reception check
	 *
	 * @param aSessionUser Session user
	 * @return permission level for external import data reception check
	 */
	BCnPermissionLevel resolveExternalImportDataReceptionCheckPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for external PV data importing
	 *
	 * @param aSessionUser Session user
	 * @return permission level for external PV data importing
	 */
	BCnPermissionLevel resolveExternalPvDataImportingPermissionLevel(BCiSessionUser aSessionUser);
}
