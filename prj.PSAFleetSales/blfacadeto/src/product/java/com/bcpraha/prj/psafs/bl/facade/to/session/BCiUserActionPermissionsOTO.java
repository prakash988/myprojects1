package com.bcpraha.prj.psafs.bl.facade.to.session;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;

/**
 * <p>
 * Title: {@link BCiUserActionPermissionsOTO}
 * </p>
 * <p>
 * Description: User action permission OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev$
 * @date 14.3.2013 21:41:32
 */
@PlTO
public interface BCiUserActionPermissionsOTO extends BCiOutputDataObject {

	/**
	 * @return permission level for accessing customer list
	 */
	BCnPermissionLevel getViewCustomerListPermissionLevel();

	/**
	 * @return permission level for accessing customer contract list
	 */
	BCnPermissionLevel getViewCustomerContractListPermissionLevel();

	/**
	 * @return permission level for accessing customer performance list
	 */
	BCnPermissionLevel getViewCustomerPerformanceListPermissionLevel();

	/**
	 * @return permission level for accessing customer selection list
	 */
	BCnPermissionLevel getViewCustomerSelectionListPermissionLevel();

	/**
	 * @return permission level for modification of customer interests for
	 */
	BCnPermissionLevel getCustomerInterestsModificationPermissionLevel();

	/**
	 * @return permission level for accessing car bonus application global list
	 */
	BCnPermissionLevel getViewCarBonusApplicationListPermissionLevel();

	/**
	 * @return permission level for accessing car bonus application (advertising subsidy) global list
	 */
	BCnPermissionLevel getViewCarBonusApplicationAdvertisingSubsidyListPermissionLevel();

	/**
	 * @return permission level for accessing contact list
	 */
	BCnPermissionLevel getViewContactListPermissionLevel();

	/**
	 * @return permission level for accessing dealer list
	 */
	BCnPermissionLevel getViewDealerListPermissionLevel();

	/**
	 * @return permission level for accessing task list
	 */
	BCnPermissionLevel getViewTaskListPermissionLevel();

	/**
	 * @return permission level for accessing news list
	 */
	BCnPermissionLevel getViewNewsListPermissionLevel();

	/**
	 * @return permission level for accessing user list
	 */
	BCnPermissionLevel getViewUserListPermissionLevel();

	/**
	 * @return permission level for accessing customer interest list
	 */
	BCnPermissionLevel getViewCustomerInterestListPermissionLevel();

	/**
	 * @return permission level for accessing car model set list
	 */
	BCnPermissionLevel getViewCarModelSetListPermissionLevel();

	/**
	 * @return permission level for accessing car model list
	 */
	BCnPermissionLevel getViewCarModelListPermissionLevel();

	/**
	 * @return permission level for accessing external car list
	 */
	BCnPermissionLevel getViewExternalCarListPermissionLevel();

	/**
	 * @return permission level for accessing external bank product list
	 */
	BCnPermissionLevel getViewExternalBankProductListPermissionLevel();

	/* Customer user */

	/**
	 * @return permission level for accessing the current customer contract
	 */
	BCnPermissionLevel getViewCurrentCustomerContractPermissionLevel();

	/**
	 * @return permission level for accessing customer contract employee certificate list
	 */
	BCnPermissionLevel getViewCustomerContractEmployeeCertificateListPermissionLevel();

	/**
	 * @return permission level for accessing global customer user list
	 */
	BCnPermissionLevel getViewGlobalCustomerUserListPermissionLevel();

	/**
	 * @return permission level for accessing customer user list
	 */
	BCnPermissionLevel getViewCustomerUserListPermissionLevel();

	/**
	 * @return permission level for accessing the customer user notes
	 */
	BCnPermissionLevel getViewCustomerUserNotesPermissionLevel();

	/* Login and password */

	/**
	 * @return permission level for changing of the user role
	 */
	BCnPermissionLevel getChangeUserRolePermissionLevel();

	/**
	 * @return permission level for changing of the user role
	 */
	BCnPermissionLevel getChangeUserPasswordPermissionLevel();

	/* System */

	/**
	 * @return permission level for accessing system contact person list
	 */
	BCnPermissionLevel getViewSystemContactPersonListPermissionLevel();

	/**
	 * @return permission level for kam sales area report generation
	 */
	BCnPermissionLevel getGenerateKamSalesAreaReportPermissionLevel();

	/* Admin and reports */

	/**
	 * @return permission level for running the Arcad import manually
	 */
	BCnPermissionLevel getImportArcadDataPermissionLevel();

	/**
	 * @return permission level for running the SSO import manually
	 */
	BCnPermissionLevel getImportSsoDataPermissionLevel();

	/**
	 * @return permission level for running the BKO export manually
	 */
	BCnPermissionLevel getExportBkoDataPermissionLevel();

	/**
	 * @return permission level for running the DIALOG import manually
	 */
	BCnPermissionLevel getImportDialogDataPermissionLevel();

	/**
	 * @return permission level for running the ESSOR import manually
	 */
	BCnPermissionLevel getImportEssorDataPermissionLevel();

	/**
	 * @return permission level for running the ESSOR export manually
	 */
	BCnPermissionLevel getExportEssorDataPermissionLevel();

	/**
	 * @return permission level for accessing the ESSOR export log list
	 */
	BCnPermissionLevel getViewEssorExportLogListPermissionLevel();

	/**
	 * @return permission level for user login statistics export
	 */
	BCnPermissionLevel getGenerateUserLoginStatisticsReportPermissionLevel();

	/**
	 * @return permission level for customer contact report generation
	 */
	BCnPermissionLevel getGenerateCustomerContactReportPermissionLevel();

	/**
	 * @return permission level for contact frequency report generation
	 */
	BCnPermissionLevel getGenerateContactFrequencyReportPermissionLevel();

	/**
	 * @return permission level for contact frequency report generation
	 */
	BCnPermissionLevel getGenerateContactFrequencyPerCustomerReportPermissionLevel();

	/**
	 * @return permission level for customer performance report generation
	 */
	BCnPermissionLevel getGenerateCustomerPerformanceReportPermissionLevel();

	/**
	 * @return permission level for accessing customer contract conditions list
	 */
	BCnPermissionLevel getViewCustomerContractConditionsListPermissionLevel();

	/**
	 * @return permission level for customer contract condition validation
	 */
	BCnPermissionLevel getValidateCustomerContractConditionsPermissionLevel();

	/**
	 * @return permission level for customer contract condition import
	 */
	BCnPermissionLevel getImportCustomerContractConditionsPermissionLevel();

	/**
	 * @return permission level for customer contract periods splitting
	 */
	BCnPermissionLevel getSplitCustomerContractPeriodsPermissionLevel();

	/**
	 * Indicates whether "current customer user" can be deleted or not
	 *
	 * @return permission level for the "customer user" deletion
	 */
	BCnPermissionLevel getDeleteCurrentCustomerUserPermissionLevel();

}
