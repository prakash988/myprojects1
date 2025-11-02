package com.bcpraha.prj.psafs.bl.core.system;

import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.core.common.BCiCommonSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCiSystemSecurityResolver}
 * </p>
 * <p>
 * Description: System security resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 939 $
 * @date 9.2.2013 18:55:13
 */
public interface BCiSystemSecurityResolver extends BCiCommonSecurityResolver<BCnSystemSecurityAction> {

	/**
	 * Resolves permission level for database cleaning
	 *
	 * @param aSessionUser Session user
	 * @return permission level for database cleaning
	 */
	BCnPermissionLevel resolveDatabaseCleaningPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for changing of the user password
	 *
	 * @param aSessionUser Session user
	 * @return permission level for changing of the user password
	 */
	BCnPermissionLevel resolveUserPasswordChangingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for giving consent to personal data processing
	 *
	 * @param aSessionUser Session user
	 * @return permission level for giving consent to personal data processing
	 */
	BCnPermissionLevel resolveConsentToPersonalDataProcessingGivingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for withdrawing consent to personal data processing
	 *
	 * @param aSessionUser Session user
	 * @return permission level for withdrawing consent to personal data processing
	 */
	BCnPermissionLevel resolveConsentToPersonalDataProcessingWithdrawingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for viewing of the system contact persons
	 *
	 * @param aSessionUser Session user
	 * @return permission level for viewing of the system contact persons
	 */
	BCnPermissionLevel resolveSystemContactPersonListViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for report generation
	 *
	 * @param aSessionUser Session user
	 * @return permission level for generating of the sales area report
	 */
	BCnPermissionLevel resolveKamSalesAreaReportGenerationPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for external bank products exporting
	 *
	 * @param aSessionUser Session user
	 * @return permission level for external bank products export
	 */
	BCnPermissionLevel resolveExternalBankProductListViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for external bank products exporting
	 *
	 * @param aSessionUser Session user
	 * @return permission level for external bank products export
	 */
	BCnPermissionLevel resolveExternalBankProductListExportPermissionLevel(BCiSessionUser aSessionUser);


}
