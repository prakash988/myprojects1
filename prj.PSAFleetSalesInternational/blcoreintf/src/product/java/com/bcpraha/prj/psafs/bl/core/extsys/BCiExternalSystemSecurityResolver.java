package com.bcpraha.prj.psafs.bl.core.extsys;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.core.common.BCiCommonSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.common.BCiGeneralMarketMandantSecurityCondition;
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
	 * Resolves permission level for external system data export scheduling
	 *
	 * @param aSessionUser Session user
	 * @return permission level for external system data export scheduling
	 */
	BCnPermissionLevel resolveExternalSystemDataExportSchedulingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for ifdb init data export scheduling
	 *
	 * @param aSessionUser Session user
	 * @return permission level for ifdb init data export scheduling
	 */
	BCnPermissionLevel resolveExternalIfdbInitDataExportSchedulingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for fad init data export scheduling
	 *
	 * @param aSessionUser Session user
	 * @return permission level for fad init data export scheduling
	 */
	BCnPermissionLevel resolveExternalFadInitDataExportSchedulingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for external system export market field
	 *
	 * @param aSessionUser the session user
	 * @param aExternalSystemId Identifier of the external system
	 * @return permission level for external system export market field
	 */
	BCnPermissionLevel resolveExternalSystemDataExportMarketFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aExternalSystemId);

	/**
	 * Resolves permission level for external system export mandant field
	 *
	 * @param aSessionUser the session user
	 * @param aExternalSystemId Identifier of the external system
	 * @return permission level for external system export mandant field
	 */
	BCnPermissionLevel resolveExternalSystemDataExportMandantFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aExternalSystemId);

	/**
	 * Resolves the security condition for the external system data export
	 *
	 * @param aSessionUser Session user
	 * @param aExternalSystemId external system
	 * @return the security condition for the external system data export
	 */
	BCiGeneralMarketMandantSecurityCondition resolveExternalSystemDataExportSecurityCondition(
			BCiSessionUser aSessionUser,
			BCcDataId aExternalSystemId);

	/**
	 * Resolves permission level for the external system log list viewing
	 *
	 * @param aSessionUser Session user
	 * @return permission level for the external system log viewing
	 */
	BCnPermissionLevel resolveExternalSystemLogListViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for the external system log list exporting
	 *
	 * @param aSessionUser Session user
	 * @return permission level for the external system log export
	 */
	BCnPermissionLevel resolveExternalSystemLogListExportPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for the external system log document downloading
	 *
	 * @param aSessionUser Session user
	 * @param aExternalSystemLogId identifier of the external system log
	 * @return permission level for baseline budget document downloading
	 */
	BCnPermissionLevel resolveExternalSystemLogDocumentDownloadingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aExternalSystemLogId);

	/**
	 * Resolves security condition for external system log
	 *
	 * @param aSessionUser the session user
	 * @return security condition
	 */
	BCiGeneralMarketMandantSecurityCondition resolveExternalSystemLogSecurityCondition(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for external arcad data updating
	 *
	 * @param aSessionUser Session user
	 * @return permission level for external arcad data updating
	 */
	BCnPermissionLevel resolveExternalArcadDataUpdatingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for external arcad data importing
	 *
	 * @param aSessionUser Session user
	 * @return permission level for external arcad data importing
	 */
	BCnPermissionLevel resolveExternalArcadDataImportingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for external AO data importing
	 *
	 * @param aSessionUser Session user
	 * @return permission level for external AO data importing
	 */
	BCnPermissionLevel resolveExternalGeosDataImportingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for external FPC data importing
	 *
	 * @param aSessionUser Session user
	 * @return permission level for external FPC data importing
	 */
	BCnPermissionLevel resolveExternalFpcDataImportingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for external CRONOS data importing
	 *
	 * @param aSessionUser Session user
	 * @return permission level for external CRONOS data importing
	 */
	BCnPermissionLevel resolveExternalCronosDataImportingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for external ISIS data importing
	 *
	 * @param aSessionUser Session user
	 * @return permission level for external ISIS data importing
	 */
	BCnPermissionLevel resolveExternalIsisDataImportingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for external IFDB data importing
	 *
	 * @param aSessionUser Session user
	 * @return permission level for external IFDB data importing
	 */
	BCnPermissionLevel resolveExternalIfdbDataExportingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for external RECLID data importing
	 *
	 * @param aSessionUser Session user
	 * @return permission level for external RECLID data importing
	 */
	BCnPermissionLevel resolveExternalReclidDataExportingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for external FT data exporting
	 *
	 * @param aSessionUser Session user
	 * @return permission level for external FT data exporting
	 */
	BCnPermissionLevel resolveExternalFtDataExportingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for external FAD data exporting
	 *
	 * @param aSessionUser Session user
	 * @return permission level for external FAD data exporting
	 */
	BCnPermissionLevel resolveExternalFadDataExportingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for external FAD data importing
	 *
	 * @param aSessionUser Session user
	 * @return permission level for external FAD data importing
	 */
	BCnPermissionLevel resolveExternalFadDataImportingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for external dialog data exporting
	 *
	 * @param aSessionUser Session user
	 * @return permission level for external dialog data exporting
	 */
	BCnPermissionLevel resolveExternalDialogDataExportingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for external C1ST data importing
	 *
	 * @param aSessionUser Session user
	 * @return permission level for external C1ST data importing
	 */
	BCnPermissionLevel resolveExternalC1stDataExportingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for external IFDB data importing
	 *
	 * @param aSessionUser Session user
	 * @return permission level for external IFDB data importing
	 */
	BCnPermissionLevel resolveExternalC1stInitDataExportingPermissionLevel(BCiSessionUser aSessionUser);

}
