package com.bcpraha.prj.psafs.bl.core.admin;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.core.common.BCiCommonSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCiAdminSecurityResolver}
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
 * @date 22.10.2013 13:29:00
 */
public interface BCiAdminSecurityResolver extends BCiCommonSecurityResolver<BCnAdminSecurityAction> {

	/* User management */

	/**
	 * Resolves permission level for the user list viewing
	 *
	 * @param aSessionUser Session user
	 * @return permission level for the user viewing
	 */
	BCnPermissionLevel resolveUserListViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for the user list exporting
	 *
	 * @param aSessionUser Session user
	 * @return permission level for the user export
	 */
	BCnPermissionLevel resolveUserListExportPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for the user viewing
	 *
	 * @param aSessionUser Session user
	 * @param aUserId Identifier of the user
	 * @return permission level for the user modification
	 */
	BCnPermissionLevel resolveUserViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aUserId);

	/**
	 * Resolves permission level for the user creation
	 *
	 * @param aSessionUser Session user
	 * @return permission level for the user creation
	 */
	BCnPermissionLevel resolveUserCreationPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for the user modification
	 *
	 * @param aSessionUser Session user
	 * @param aUserId Identifier of the user
	 * @return permission level for the user modification
	 */
	BCnPermissionLevel resolveUserModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aUserId);

	/**
	 * Resolves permission level for the user deletion
	 *
	 * @param aSessionUser Session user
	 * @param aUserId Identifier of the user
	 * @return permission level for the user modification
	 */
	BCnPermissionLevel resolveUserDeletionPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aUserId);

	/**
	 * Resolves user merging permission level
	 *
	 * @param aSessionUser session user
	 * @return permission level for user merging
	 */
	BCnPermissionLevel resolveUserMergingPermissionLevel(BCiSessionUser aSessionUser);

	/* Customer interest management */

	/**
	 * Resolves permission level for the customer interest list viewing
	 *
	 * @param aSessionUser Session user
	 * @return permission level for the customer interest viewing
	 */
	BCnPermissionLevel resolveCustomerInterestListViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for the customer interest list exporting
	 *
	 * @param aSessionUser Session user
	 * @return permission level for the customer interest export
	 */
	BCnPermissionLevel resolveCustomerInterestListExportPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for the customer interest viewing
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerInterestId Identifier of the customer interest
	 * @return permission level for the customer interest modification
	 */
	BCnPermissionLevel resolveCustomerInterestViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerInterestId);

	/**
	 * Resolves permission level for the customer interest creation
	 *
	 * @param aSessionUser Session user
	 * @return permission level for the customer interest creation
	 */
	BCnPermissionLevel resolveCustomerInterestCreationPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for the customer interest modification
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerInterestId Identifier of the customer interest
	 * @return permission level for the customer interest modification
	 */
	BCnPermissionLevel resolveCustomerInterestModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerInterestId);

	/**
	 * Resolves permission level for the customer interest deletion
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerInterestId Identifier of the customer interest
	 * @return permission level for the customer interest modification
	 */
	BCnPermissionLevel resolveCustomerInterestDeletionPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerInterestId);

	/**
	 * Resolves permission level for modification of the customer interest type
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerInterestId Identifier of the customer interest
	 * @return permission level for the customer interest type modification
	 */
	BCnPermissionLevel resolveCustomerInterestTypeModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCustomerInterestId);

	/* Car model set */

	/**
	 * Resolves permission level for the car model set viewing
	 *
	 * @param aSessionUser Session user
	 * @return permission level for the car model set viewing
	 */
	BCnPermissionLevel resolveCarModelSetListViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for the car model set list exporting
	 *
	 * @param aSessionUser Session user
	 * @return permission level for the car set model export
	 */
	BCnPermissionLevel resolveCarModelSetListExportPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for the car model set viewing
	 *
	 * @param aSessionUser Session user
	 * @param aCarModelSetId car model set id
	 * @return permission level for the car model set viewing
	 */
	BCnPermissionLevel resolveCarModelSetViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCarModelSetId);

	/**
	 * Resolves permission level for the car model set creation
	 *
	 * @param aSessionUser Session user
	 * @param aCarModelSetId car model set id (the source car model set in case of the copying)
	 * @return permission level for the car model set creation
	 */
	BCnPermissionLevel resolveCarModelSetCreationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCarModelSetId);

	/**
	 * Resolves permission level for the car model set modification
	 *
	 * @param aSessionUser Session user
	 * @param aCarModelSetId Identifier of the car model set
	 * @return permission level for the car model set modification
	 */
	BCnPermissionLevel resolveCarModelSetModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCarModelSetId);

	/**
	 * Resolves permission level for the car model set deletion
	 *
	 * @param aSessionUser Session user
	 * @param aCarModelSetId Identifier of the car model set
	 * @return permission level for the car model set modification
	 */
	BCnPermissionLevel resolveCarModelSetDeletionPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCarModelSetId);

	/**
	 * Resolves permission level for generation of car model set condition template
	 *
	 * @param aSessionUser Session user
	 * @param aCarModelSetId Identifier of the car model set
	 * @return permission level for car model set condition template generation
	 */
	BCnPermissionLevel resolveCarModelSetConditionTemplateGenerationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCarModelSetId);

	/* Car model */

	/**
	 * Resolves permission level for the car model viewing
	 *
	 * @param aSessionUser Session user
	 * @return permission level for the car model viewing
	 */
	BCnPermissionLevel resolveCarModelListViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for the car model list exporting
	 *
	 * @param aSessionUser Session user
	 * @return permission level for the car model export
	 */
	BCnPermissionLevel resolveCarModelListExportPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for the car model viewing
	 *
	 * @param aSessionUser Session user
	 * @param aCarModelId car model id
	 * @return permission level for the car model viewing
	 */
	BCnPermissionLevel resolveCarModelViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCarModelId);

	/**
	 * Resolves permission level for the car model creation
	 *
	 * @param aSessionUser Session user
	 * @param aCarModelId car model id (the source car model in case of the copying)
	 * @return permission level for the car model creation
	 */
	BCnPermissionLevel resolveCarModelCreationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCarModelId);

	/**
	 * Resolves permission level for the car model modification
	 *
	 * @param aSessionUser Session user
	 * @param aCarModelId Identifier of the car model
	 * @return permission level for the car model modification
	 */
	BCnPermissionLevel resolveCarModelModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCarModelId);

	/**
	 * Resolves permission level for the car model attribute modification
	 *
	 * @param aSessionUser Session user
	 * @param aCarModelId Identifier of the car model
	 * @return permission level for the car model attribute modification
	 */
	BCnPermissionLevel resolveCarModelAttributeModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCarModelId);

	/**
	 * Resolves permission level for the car model deletion
	 *
	 * @param aSessionUser Session customer interest
	 * @param aCarModelId Identifier of the car model
	 * @return permission level for the car model modification
	 */
	BCnPermissionLevel resolveCarModelDeletionPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCarModelId);

	/**
	 * Resolves permission level for generation of the "affected lcdv codes" report
	 *
	 * @param aSessionUser Session user
	 * @param aCarModelId Identifier of the car model set
	 * @return permission level for "affected lcdv codes" report generation
	 */
	BCnPermissionLevel resolveAffectedLcdvCodesReportGenerationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCarModelId);

	/* Data import/export */

	/**
	 * Resolves permission level for the ARCAD data import run allowance
	 *
	 * @param aSessionUser Session user
	 * @return permission level for the data import execution
	 */
	BCnPermissionLevel resolveArcadDataImportPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for the SSO data import run allowance
	 *
	 * @param aSessionUser Session user
	 * @return permission level for the data import execution
	 */
	BCnPermissionLevel resolveSsoDataImportPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for the DIALOG data import run allowance
	 *
	 * @param aSessionUser Session user
	 * @return permission level for the data import execution
	 */
	BCnPermissionLevel resolveDialogDataImportPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for the BKO data export run allowance
	 *
	 * @param aSessionUser Session user
	 * @return permission level for the data export execution
	 */
	BCnPermissionLevel resolveBkoDataExportPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for the BKO data export run allowance
	 *
	 * @param aSessionUser session user
	 * @return permission level for the data export execution
	 */
	BCnPermissionLevel resolveEssorDataExportPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for the ESSOR data import run allowance
	 *
	 * @param aSessionUser session user
	 * @return permission level for the data import execution
	 */
	BCnPermissionLevel resolveEssorDataImportPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for the Essor export log list viewing
	 *
	 * @param aSessionUser Session user
	 * @return permission level for the Essor export log viewing
	 */
	BCnPermissionLevel resolveEssortExportLogListViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for the Essor export log list exporting
	 *
	 * @param aSessionUser Session user
	 * @return permission level for the Essor export log export
	 */
	BCnPermissionLevel resolveEssorExportLogListExportPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for user login statistics report
	 *
	 * @param aSessionUser session user
	 * @return permission level for user login statistics report
	 */
	BCnPermissionLevel resolveUserLoginStatisticsReportGenerationPermissionLevel(BCiSessionUser aSessionUser);

	/* Customer contract condition */

	/**
	 * Resolves permission level for the customer contract condition list viewing
	 *
	 * @param aSessionUser Session user
	 * @return permission level for the customer contract condition viewing
	 */
	BCnPermissionLevel resolveCustomerContractConditionListViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for the customer contract condition list exporting
	 *
	 * @param aSessionUser Session user
	 * @return permission level for the customer contract condition export
	 */
	BCnPermissionLevel resolveCustomerContractConditionListExportPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for the customer contract condition data exporting
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerContractConditionId the identifier of the customer contract condition
	 * @return permission level for the customer contract condition data export
	 */
	BCnPermissionLevel resolveCustomerContractConditionDataExportPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerContractConditionId);

	/**
	 * Resolves permission level for customer contract condition validation
	 *
	 * @param aSessionUser session user
	 * @return permission for customer contract condition validation
	 */
	BCnPermissionLevel resolveCustomerContractConditionValidationPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for customer contract condition import
	 *
	 * @param aSessionUser session user
	 * @return permission for customer contract condition import
	 */
	BCnPermissionLevel resolveCustomerContractConditionImportPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for customer contract periods splitting
	 *
	 * @param aSessionUser session user
	 * @return permission for customer contract periods splitting
	 */
	BCnPermissionLevel resolveCustomerContractPeriodsSplittingPermissionLevel(BCiSessionUser aSessionUser);
}
