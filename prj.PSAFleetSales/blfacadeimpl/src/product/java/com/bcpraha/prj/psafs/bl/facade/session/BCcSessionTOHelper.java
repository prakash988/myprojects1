package com.bcpraha.prj.psafs.bl.facade.session;

import java.util.List;

import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserManualType;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonTOHelper;
import com.bcpraha.prj.psafs.bl.facade.to.session.BCiPortletInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.session.BCiUserActionPermissionsOTO;
import com.bcpraha.prj.psafs.bl.facade.to.session.BCiUserLoginPossibilityOTO;
import com.bcpraha.prj.psafs.bl.facade.to.session.BCiUserManualInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.session.BCiUserSessionInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.session.BCigdPortletInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.session.BCigdUserActionPermissionsOTO;
import com.bcpraha.prj.psafs.bl.facade.to.session.BCigdUserLoginPossibilityOTO;
import com.bcpraha.prj.psafs.bl.facade.to.session.BCigdUserManualInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.session.BCigdUserSessionInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.session.BCnPortletType;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiSystemMessageOTO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserRoleEO;

/**
 * <p>
 * Title: {@link BCcSessionTOHelper}
 * </p>
 * <p>
 * Description: Session TO helper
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
 * @date 4.2.2013 17:44:50
 */
@Service
public class BCcSessionTOHelper extends BCcCommonTOHelper {

	/**
	 * Fills {@link BCiUserLoginPossibilityOTO}
	 *
	 * @param aUserLoginPossibilityOTO TO to fill
	 * @param aUserRoleEO Source data
	 * @return Filled TO
	 */
	public BCigdUserLoginPossibilityOTO fillUserLoginPossibilityOTO(
			BCigdUserLoginPossibilityOTO aUserLoginPossibilityOTO,
			BCcUserRoleEO aUserRoleEO) {

		aUserLoginPossibilityOTO.setUserRole(aUserRoleEO.getUserRoleDefinition().getUserRole());
		aUserLoginPossibilityOTO.setMandant(aUserRoleEO.getMandant().getMandant());

		return aUserLoginPossibilityOTO;
	}

	/**
	 * Fills {@link BCiUserSessionInfoOTO}
	 *
	 * @param aUserSessionInfoOTO TO to fill
	 * @param aUserId identifier of the user
	 * @param aDisplayName Current user display name
	 * @param aUserRole Current user role
	 * @param aIsConsentToPersonalDataProcessingGiven consent given flag
	 * @param aMandant Current mandant
	 * @param aAvailableUserLoginPossibility Array of available user login possibilities
	 * @param aPortletLayout Portlet layout
	 * @param aUserManualList User manual list
	 * @param aSystemMessageOTO System message
	 * @param aChangeUserLoginPossibilityPermission indicator
	 * @param aUserActionPermissionsOTO User action permissions
	 * @return Filled TO
	 */
	public BCigdUserSessionInfoOTO fillUserSessionInfoOTO(
			BCigdUserSessionInfoOTO aUserSessionInfoOTO,
			BCcDataId aUserId,
			String aDisplayName,
			BCnUserRole aUserRole,
			boolean aIsConsentToPersonalDataProcessingGiven,
			BCnMandant aMandant,
			BCiUserLoginPossibilityOTO[] aAvailableUserLoginPossibility,
			BCiPortletInfoOTO[][] aPortletLayout,
			List<BCiUserManualInfoOTO> aUserManualList,
			BCiSystemMessageOTO aSystemMessageOTO,
			BCnPermissionLevel aChangeUserLoginPossibilityPermission,
			BCiUserActionPermissionsOTO aUserActionPermissionsOTO) {

		aUserSessionInfoOTO.setUserId(aUserId);
		aUserSessionInfoOTO.setDisplayName(aDisplayName);
		aUserSessionInfoOTO.setUserRole(aUserRole);
		aUserSessionInfoOTO.setIsDealerUser(aUserRole.isDealerUserRole());
		aUserSessionInfoOTO.setIsCustomerUser(aUserRole.isCustomerUserRole());
		aUserSessionInfoOTO.setIsConsentToPersonalDataProcessingGiven(aIsConsentToPersonalDataProcessingGiven);
		aUserSessionInfoOTO.setMandant(aMandant);
		aUserSessionInfoOTO.setAvailableUserLoginPossibilities(aAvailableUserLoginPossibility);
		aUserSessionInfoOTO.setPortletLayout(aPortletLayout);
		aUserSessionInfoOTO.setUserManualList(aUserManualList);
		aUserSessionInfoOTO.setSystemMessage(aSystemMessageOTO);
		aUserSessionInfoOTO.setChangeUserLoginPossibilityPermissionLevel(aChangeUserLoginPossibilityPermission);
		aUserSessionInfoOTO.setUserActionPermissions(aUserActionPermissionsOTO);

		return aUserSessionInfoOTO;
	}

	/**
	 * Fills {@link BCiUserActionPermissionsOTO}
	 *
	 * @param aUserActionPermissionsOTO TO to fill
	 * @param aViewCustomerListPermissionLevel Permission level for viewing customers
	 * @param aViewCustomerContractListPermissionLevel Permission level for viewing customer	contracts
	 * @param aViewCustomerPerformanceListPermissionLevel Permission level for viewing customer performance
	 * @param aViewCustomerSelectionListPermissionLevel Permission level for viewing customer selections
	 * @param aCustomerInterestsModificationPermissionLevel Permission level for modification of customer interests
	 * @param aViewCarBonusApplicationListPermissionLevel Permission level for viewing car bonus application global list
	 * @param aViewCarBonusApplicationAdvertisingSubsidyListPermissionLevel Permission level for viewing car bonus application advertising subsidy
	 * @param aViewContactListPermissionLevel Permission level for viewing contacts
	 * @param aViewDealerListPermissionLevel Permission level for viewing dealers
	 * @param aViewTaskListPermissionLevel Permission level for viewing tasks
	 * @param aViewNewsListPermissionLevel Permission level for viewing news
	 * @param aViewUserListPermissionLevel Permission level for viewing users
	 * @param aViewCustomerInterestListPermissionLevel Permission level for viewing customer interests
	 * @param aViewCarModelSetListPermissionLevel Permission
	 * @param aViewCarModelListPermissionLevel Permission
	 * @param aViewExternalCarListPermissionLevel Permission level for viewing the external cars
	 * @param aViewExternalBankProductListPermissionLevel permission level for viewing external bank product list
	 * @param aViewCurrentCustomerContractPermissionLevel Permission level for viewing current customer contract
	 * @param aViewCustomerContractEmployeeCertificateListPermissionLevel Permission level for viewing customer contract employee certificate
	 * @param aViewCustomerUserListPermissionLevel Permission level for viewing customer user list
	 * @param aViewGlobalCustomerUserListPermissionLevel Permission level for viewing customer user list
	 * @param aViewCustomerUserNotesPermissionLevel Permission level for viewing customer user notes
	 * @param aChangeUserRolePermissionLevel Permission level for changing user role
	 * @param aChangeUserPasswordPermissionLevel Permission level for changing user password
	 * @param aViewSystemContactPersonListPermissionLevel Permission level for viewing system contact person list
	 * @param aGenerateKamSalesAreaReportPermissionLevel Permission
	 * @param aImportArcadDataPermissionLevel Permission level for running the Arcad import manually
	 * @param aImportSsoDataPermissionLevel Permission level for running the SSO import manually
	 * @param aImportDialogDataPermissionLevel Permission level for running the DIALOG import manually
	 * @param aExportBkoDataPermissionLevel Permission level for running the BKO export manually
	 * @param aExportEssorDataPermissionLevel Permission level for running the ESSOR export manually
	 * @param aImportEssorDataPermissionLevel Permission level for running the ESSOR import manually
	 * @param aViewEssorExportLogListPermissionLevel Permission level for viewing the Essor export logs
	 * @param aGenerateUserLoginStatisticsReportPermissionLevel Permission level for user login statistics export
	 * @param aGenerateCustomerContactReportPermissionLevel Permission level for customer contact report generation
	 * @param aGenerateContactFrequencyReportPermissionLevel Permission level for contact frequency report generation
	 * @param aGenerateContactFrequencyPerCustomerReportPermissionLevel Permission level for contact frequency per customer report generation
	 * @param aCustomerPerformanceReportGenerationPermissionLevel Permission level for custome performance report generation
	 * @param aViewCustomerContractConditionsListPermissionLevel Permission level for customer contract condition view
	 * @param aValidateCustomerContractConditionsPermissionLevel Permission level for customer contract condition validation
	 * @param aImportCustomerContractConditionsPermissionLevel Permission level for customer contract condition import
	 * @param aSplitCustomerContractPeriodsPermissionLevel Permission level for customer contract periods splitting
	 * @param aCurrentCustomerUserDeletionPermissionLevel permission level for current customer user deletion
	 * @return Filled TO
	 */
	public BCigdUserActionPermissionsOTO fillUserActionPermissionsOTO(
			BCigdUserActionPermissionsOTO aUserActionPermissionsOTO,
			BCnPermissionLevel aViewCustomerListPermissionLevel,
			BCnPermissionLevel aViewCustomerContractListPermissionLevel,
			BCnPermissionLevel aViewCustomerPerformanceListPermissionLevel,
			BCnPermissionLevel aViewCustomerSelectionListPermissionLevel,
			BCnPermissionLevel aCustomerInterestsModificationPermissionLevel,
			BCnPermissionLevel aViewCarBonusApplicationListPermissionLevel,
			BCnPermissionLevel aViewCarBonusApplicationAdvertisingSubsidyListPermissionLevel,
			BCnPermissionLevel aViewContactListPermissionLevel,
			BCnPermissionLevel aViewDealerListPermissionLevel,
			BCnPermissionLevel aViewTaskListPermissionLevel,
			BCnPermissionLevel aViewNewsListPermissionLevel,
			BCnPermissionLevel aViewUserListPermissionLevel,
			BCnPermissionLevel aViewCustomerInterestListPermissionLevel,
			BCnPermissionLevel aViewCarModelSetListPermissionLevel,
			BCnPermissionLevel aViewCarModelListPermissionLevel,
			BCnPermissionLevel aViewExternalCarListPermissionLevel,
			BCnPermissionLevel aViewExternalBankProductListPermissionLevel,
			BCnPermissionLevel aViewCurrentCustomerContractPermissionLevel,
			BCnPermissionLevel aViewCustomerContractEmployeeCertificateListPermissionLevel,
			BCnPermissionLevel aViewCustomerUserListPermissionLevel,
			BCnPermissionLevel aViewGlobalCustomerUserListPermissionLevel,
			BCnPermissionLevel aViewCustomerUserNotesPermissionLevel,
			BCnPermissionLevel aChangeUserRolePermissionLevel,
			BCnPermissionLevel aChangeUserPasswordPermissionLevel,
			BCnPermissionLevel aViewSystemContactPersonListPermissionLevel,
			BCnPermissionLevel aGenerateKamSalesAreaReportPermissionLevel,
			BCnPermissionLevel aImportArcadDataPermissionLevel,
			BCnPermissionLevel aImportSsoDataPermissionLevel,
			BCnPermissionLevel aImportDialogDataPermissionLevel,
			BCnPermissionLevel aExportBkoDataPermissionLevel,
			BCnPermissionLevel aExportEssorDataPermissionLevel,
			BCnPermissionLevel aImportEssorDataPermissionLevel,
			BCnPermissionLevel aViewEssorExportLogListPermissionLevel,
			BCnPermissionLevel aGenerateUserLoginStatisticsReportPermissionLevel,
			BCnPermissionLevel aGenerateCustomerContactReportPermissionLevel,
			BCnPermissionLevel aGenerateContactFrequencyReportPermissionLevel,
			BCnPermissionLevel aGenerateContactFrequencyPerCustomerReportPermissionLevel,
			BCnPermissionLevel aCustomerPerformanceReportGenerationPermissionLevel,
			BCnPermissionLevel aViewCustomerContractConditionsListPermissionLevel,
			BCnPermissionLevel aValidateCustomerContractConditionsPermissionLevel,
			BCnPermissionLevel aImportCustomerContractConditionsPermissionLevel,
			BCnPermissionLevel aSplitCustomerContractPeriodsPermissionLevel,
			BCnPermissionLevel aCurrentCustomerUserDeletionPermissionLevel) {

		aUserActionPermissionsOTO.setViewCustomerListPermissionLevel(aViewCustomerListPermissionLevel);
		aUserActionPermissionsOTO.setViewCustomerContractListPermissionLevel(aViewCustomerContractListPermissionLevel);
		aUserActionPermissionsOTO.setViewCustomerPerformanceListPermissionLevel(aViewCustomerPerformanceListPermissionLevel);
		aUserActionPermissionsOTO.setViewCustomerSelectionListPermissionLevel(aViewCustomerSelectionListPermissionLevel);
		aUserActionPermissionsOTO.setCustomerInterestsModificationPermissionLevel(aCustomerInterestsModificationPermissionLevel);
		aUserActionPermissionsOTO.setViewCarBonusApplicationListPermissionLevel(aViewCarBonusApplicationListPermissionLevel);
		aUserActionPermissionsOTO.setViewCarBonusApplicationAdvertisingSubsidyListPermissionLevel(
				aViewCarBonusApplicationAdvertisingSubsidyListPermissionLevel);
		aUserActionPermissionsOTO.setViewContactListPermissionLevel(aViewContactListPermissionLevel);
		aUserActionPermissionsOTO.setViewDealerListPermissionLevel(aViewDealerListPermissionLevel);
		aUserActionPermissionsOTO.setViewTaskListPermissionLevel(aViewTaskListPermissionLevel);
		aUserActionPermissionsOTO.setViewNewsListPermissionLevel(aViewNewsListPermissionLevel);
		aUserActionPermissionsOTO.setViewUserListPermissionLevel(aViewUserListPermissionLevel);
		aUserActionPermissionsOTO.setViewCustomerInterestListPermissionLevel(aViewCustomerInterestListPermissionLevel);
		aUserActionPermissionsOTO.setViewCarModelSetListPermissionLevel(aViewCarModelSetListPermissionLevel);
		aUserActionPermissionsOTO.setViewCarModelListPermissionLevel(aViewCarModelListPermissionLevel);
		aUserActionPermissionsOTO.setViewExternalCarListPermissionLevel(aViewExternalCarListPermissionLevel);
		aUserActionPermissionsOTO.setViewExternalBankProductListPermissionLevel(aViewExternalBankProductListPermissionLevel);

		aUserActionPermissionsOTO.setViewCurrentCustomerContractPermissionLevel(aViewCurrentCustomerContractPermissionLevel);
		aUserActionPermissionsOTO.setViewCustomerContractEmployeeCertificateListPermissionLevel(
				aViewCustomerContractEmployeeCertificateListPermissionLevel);
		aUserActionPermissionsOTO.setViewCustomerUserListPermissionLevel(aViewCustomerUserListPermissionLevel);
		aUserActionPermissionsOTO.setViewGlobalCustomerUserListPermissionLevel(aViewGlobalCustomerUserListPermissionLevel);
		aUserActionPermissionsOTO.setViewCustomerUserNotesPermissionLevel(aViewCustomerUserNotesPermissionLevel);

		aUserActionPermissionsOTO.setChangeUserRolePermissionLevel(aChangeUserRolePermissionLevel);
		aUserActionPermissionsOTO.setChangeUserPasswordPermissionLevel(aChangeUserPasswordPermissionLevel);

		aUserActionPermissionsOTO.setViewSystemContactPersonListPermissionLevel(aViewSystemContactPersonListPermissionLevel);

		aUserActionPermissionsOTO.setGenerateKamSalesAreaReportPermissionLevel(aGenerateKamSalesAreaReportPermissionLevel);

		aUserActionPermissionsOTO.setImportArcadDataPermissionLevel(aImportArcadDataPermissionLevel);
		aUserActionPermissionsOTO.setImportSsoDataPermissionLevel(aImportSsoDataPermissionLevel);
		aUserActionPermissionsOTO.setImportDialogDataPermissionLevel(aImportDialogDataPermissionLevel);
		aUserActionPermissionsOTO.setExportBkoDataPermissionLevel(aExportBkoDataPermissionLevel);
		aUserActionPermissionsOTO.setExportEssorDataPermissionLevel(aExportEssorDataPermissionLevel);
		aUserActionPermissionsOTO.setImportEssorDataPermissionLevel(aImportEssorDataPermissionLevel);
		aUserActionPermissionsOTO.setViewEssorExportLogListPermissionLevel(aViewEssorExportLogListPermissionLevel);
		aUserActionPermissionsOTO.setGenerateUserLoginStatisticsReportPermissionLevel(aGenerateUserLoginStatisticsReportPermissionLevel);
		aUserActionPermissionsOTO.setGenerateCustomerContactReportPermissionLevel(aGenerateCustomerContactReportPermissionLevel);
		aUserActionPermissionsOTO.setGenerateContactFrequencyReportPermissionLevel(aGenerateContactFrequencyReportPermissionLevel);
		aUserActionPermissionsOTO.setGenerateContactFrequencyPerCustomerReportPermissionLevel(
				aGenerateContactFrequencyPerCustomerReportPermissionLevel);
		aUserActionPermissionsOTO.setGenerateCustomerPerformanceReportPermissionLevel(aCustomerPerformanceReportGenerationPermissionLevel);
		aUserActionPermissionsOTO.setViewCustomerContractConditionsListPermissionLevel(aViewCustomerContractConditionsListPermissionLevel);
		aUserActionPermissionsOTO.setValidateCustomerContractConditionsPermissionLevel(aValidateCustomerContractConditionsPermissionLevel);
		aUserActionPermissionsOTO.setImportCustomerContractConditionsPermissionLevel(aImportCustomerContractConditionsPermissionLevel);
		aUserActionPermissionsOTO.setSplitCustomerContractPeriodsPermissionLevel(aSplitCustomerContractPeriodsPermissionLevel);
		aUserActionPermissionsOTO.setDeleteCurrentCustomerUserPermissionLevel(aCurrentCustomerUserDeletionPermissionLevel);

		return aUserActionPermissionsOTO;
	}

	/**
	 * Fills {@link BCiPortletInfoOTO}
	 *
	 * @param aPortletInfoOTO TO to fill
	 * @param aPortletType Portlet type
	 * @return Filled TO
	 */
	public BCigdPortletInfoOTO fillPortletInfoOTO(BCigdPortletInfoOTO aPortletInfoOTO, BCnPortletType aPortletType) {

		aPortletInfoOTO.setPortletType(aPortletType);

		return aPortletInfoOTO;
	}

	/**
	 * Fills {@link BCigdUserManualInfoOTO}
	 *
	 * @param aUserManualInfoOTO TO to fill
	 * @param aUserManualType User manual type
	 * @return Filled TO
	 */
	public BCigdUserManualInfoOTO fillUserManualInfOTO(BCigdUserManualInfoOTO aUserManualInfoOTO, BCnUserManualType aUserManualType) {

		aUserManualInfoOTO.setUserManualType(aUserManualType);

		return aUserManualInfoOTO;
	}

}
