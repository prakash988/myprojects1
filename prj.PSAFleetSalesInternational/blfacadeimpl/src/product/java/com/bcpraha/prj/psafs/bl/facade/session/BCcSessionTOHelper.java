package com.bcpraha.prj.psafs.bl.facade.session;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;

import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserManualType;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRoleGroup;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonTOHelper;
import com.bcpraha.prj.psafs.bl.facade.to.dealer.BCiDealerInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.session.BCiPortletInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.session.BCiUserActionPermissionsOTO;
import com.bcpraha.prj.psafs.bl.facade.to.session.BCiUserLoginDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.session.BCiUserLoginPossibilityOTO;
import com.bcpraha.prj.psafs.bl.facade.to.session.BCiUserSessionInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.session.BCigdPortletInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.session.BCigdUserActionPermissionsOTO;
import com.bcpraha.prj.psafs.bl.facade.to.session.BCigdUserLoginDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.session.BCigdUserLoginPossibilityOTO;
import com.bcpraha.prj.psafs.bl.facade.to.session.BCigdUserManualInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.session.BCigdUserSessionInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.session.BCnPortletType;
import com.bcpraha.prj.psafs.bl.facade.to.session.BCnTheme;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiLanguageKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiSystemMessageOTO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;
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

		BCnUserRole userRole = aUserRoleEO.getUserRoleDefinition().getUserRole();
		BCcMarketEO marketEO = aUserRoleEO.getMarket();
		BCnMandant mandant = aUserRoleEO.getMandant() != null ? aUserRoleEO.getMandant().getMandant() : null;
		BCcDealerEO dealerEO = aUserRoleEO.getDealer();

		String text = marketEO.getMarketName();
		if (mandant != null) {
			text += " - " + BCsLocalizator.getText(mandant.getLocalizationKey());
		}
		text += " - " + BCsLocalizator.getText(userRole.getLocalizationKey());
		if (dealerEO != null) {
			text += " (" + dealerEO.getRrdiNumber() + ")";
		}

		aUserLoginPossibilityOTO.setUserRole(userRole);
		aUserLoginPossibilityOTO.setMarketId(marketEO.getMarketId());
		aUserLoginPossibilityOTO.setMandant(mandant);
		aUserLoginPossibilityOTO.setDealerId(dealerEO == null ? null : dealerEO.getDealerId());
		aUserLoginPossibilityOTO.setText(text);

		return aUserLoginPossibilityOTO;
	}

	/**
	 * Fills {@link BCiUserLoginDataOTO}
	 *
	 * @param aUserLoginDataOTO OTO to fill
	 * @param aUserEO the user EO
	 * @param aUserLoginPossibilityList user login possibility list
	 * @return filled OTO
	 */
	public BCiUserLoginDataOTO fillUserLoginDataOTO(
			BCigdUserLoginDataOTO aUserLoginDataOTO,
			BCcUserEO aUserEO,
			List<BCiUserLoginPossibilityOTO> aUserLoginPossibilityList) {

		String externalCorruptedUserRoles = aUserEO.getExternalCorruptedUserRoles();
		List<String> externalCorruptedUserRoleList;
		if (externalCorruptedUserRoles == null) {
			externalCorruptedUserRoleList = Collections.emptyList();
		}
		else {
			String[] splitCorruptedUserRoles = externalCorruptedUserRoles.split("\n");
			externalCorruptedUserRoleList = Arrays.asList(splitCorruptedUserRoles);
		}

		String externalInvalidUserRoles = aUserEO.getExternalInvalidUserRoles();
		List<String> externalInvalidUserRoleList;
		if (externalInvalidUserRoles == null) {
			externalInvalidUserRoleList = Collections.emptyList();
		}
		else {
			String[] splitInvalidUserRoles = externalInvalidUserRoles.split("\n");
			externalInvalidUserRoleList = Arrays.asList(splitInvalidUserRoles);
		}

		aUserLoginDataOTO.setUserLoginPossibilityList(aUserLoginPossibilityList);
		aUserLoginDataOTO.setCorruptedUserLoginPossibilityList(externalCorruptedUserRoleList);
		aUserLoginDataOTO.setInvalidUserLoginPossibilityList(externalInvalidUserRoleList);

		return aUserLoginDataOTO;
	}

	/**
	 * Fills {@link BCiUserSessionInfoOTO}
	 *
	 * @param aUserSessionInfoOTO TO to fill
	 * @param aUserId identifier of the user
	 * @param aDisplayName Current user display name
	 * @param aUserRole Current user role
	 * @param aIsConsentToPersonalDataProcessingGiven consent given flag
	 * @param aTheme Current theme
	 * @param aMarketName Current market
	 * @param aMandant Current mandant
	 * @param aDealerInfoOTO dealer info OTO
	 * @param aIsLoginPossibilitiesChoiceNeeded is login possibilities choice needed
	 * @param aAvailableUserLoginPossibility Array of available user login possibilities
	 * @param aPortletLayout Portlet layout
	 * @param aSystemMessageOTO System message
	 * @param aLanguageOTO language key value
	 * @param aCurrentLocale user current locale
	 * @param aCurrentFormattingLocale user current formatting locale
	 * @param aCurrentTimeZone user current time zone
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
			BCnTheme aTheme,
			String aMarketName,
			BCnMandant aMandant,
			BCiDealerInfoOTO aDealerInfoOTO,
			boolean aIsLoginPossibilitiesChoiceNeeded,
			BCiUserLoginPossibilityOTO[] aAvailableUserLoginPossibility,
			BCiPortletInfoOTO[][] aPortletLayout,
			BCiSystemMessageOTO aSystemMessageOTO,
			BCiLanguageKeyValueOTO aLanguageOTO,
			Locale aCurrentLocale,
			Locale aCurrentFormattingLocale,
			TimeZone aCurrentTimeZone,
			BCnPermissionLevel aChangeUserLoginPossibilityPermission,
			BCiUserActionPermissionsOTO aUserActionPermissionsOTO) {

		aUserSessionInfoOTO.setUserId(aUserId);
		aUserSessionInfoOTO.setDisplayName(aDisplayName);
		aUserSessionInfoOTO.setUserRole(aUserRole);
		aUserSessionInfoOTO.setIsDealerUser(BCnUserRoleGroup.DEALER.equals(aUserRole.getUserRoleGroup()));
		aUserSessionInfoOTO.setDealerInfo(aDealerInfoOTO);
		aUserSessionInfoOTO.setIsCustomerUser(BCnUserRoleGroup.CUSTOMER.equals(aUserRole.getUserRoleGroup()));
		aUserSessionInfoOTO.setIsConsentToPersonalDataProcessingGiven(aIsConsentToPersonalDataProcessingGiven);
		aUserSessionInfoOTO.setLoginPossibilitiesChoiceNeeded(aIsLoginPossibilitiesChoiceNeeded);
		aUserSessionInfoOTO.setTheme(aTheme);
		aUserSessionInfoOTO.setMarketName(aMarketName);
		aUserSessionInfoOTO.setMandant(aMandant);
		aUserSessionInfoOTO.setAvailableUserLoginPossibilities(aAvailableUserLoginPossibility);
		aUserSessionInfoOTO.setPortletLayout(aPortletLayout);
		aUserSessionInfoOTO.setUserManualList(Collections.emptyList());
		aUserSessionInfoOTO.setSystemMessage(aSystemMessageOTO);
		aUserSessionInfoOTO.setLanguage(aLanguageOTO);
		aUserSessionInfoOTO.setLocale(aCurrentLocale);
		aUserSessionInfoOTO.setFormattingLocale(aCurrentFormattingLocale);
		aUserSessionInfoOTO.setTimeZone(aCurrentTimeZone);
		aUserSessionInfoOTO.setChangeUserLoginPossibilityPermissionLevel(aChangeUserLoginPossibilityPermission);
		aUserSessionInfoOTO.setUserActionPermissions(aUserActionPermissionsOTO);

		return aUserSessionInfoOTO;
	}

	/**
	 * Fills {@link BCiUserActionPermissionsOTO}
	 *
	 * @param aUserActionPermissionsOTO TO to fill
	 * @param aViewHomeDashboardPermissionLevel Permission level for viewing home dashboard
	 * @param aViewCustomerListPermissionLevel Permission level for viewing customers
	 * @param aViewProtocolListPermissionLevel Permission level for viewing protocols
	 * @param aViewProtocolRequestListPermissionLevel Permission level for viewing protocol requests
	 * @param aViewBonusListPermissionLevel permission level
	 * @param aViewBonusPaymentListPermissionLevel permission level
	 * @param aViewContactListPermissionLevel Permission level for viewing contacts
	 * @param aViewDealerListPermissionLevel Permission level for viewing dealers
	 * @param aViewMarketSystemConfigurationListPermissionLevel Permission level
	 * @param aViewMarketMandantSystemConfigurationListPermissionLevel Permission level
	 * @param aViewExternalSystemConfigurationListPermissionLevel Permission level
	 * @param aViewUserListPermissionLevel Permission level for viewing users
	 * @param aViewEmailNotificationConfigurationListPermissionLevel permission
	 * @param aViewEmailTemplateConfigurationListPermissionLevel permission
	 * @param aViewKamDistrictListPermissionLevel Permission level for viewing KAM district list
	 * @param aViewDealerSalesAreaListPermissionLevel Permission level for viewing dealer sales area list
	 * @param aViewZoneManagerSalesAreaListPermissionLevel Permission level for viewing zone manager sales area list
	 * @param aViewF2mLeaserSalesAreaListPermissionLevel Permission level for viewing f2m leaser sales area list
	 * @param aViewBenefitListPermissionLevel Permission level for viewing benefit list
	 * @param aViewCarBrandConfigurationListPermissionLevel permission
	 * @param aViewCarSegmentConfigurationListPermissionLevel permission
	 * @param aViewCustomerInterestListPermissionLevel Permission level for viewing customer interests
	 * @param aViewCustomerBranchListPermissionLevel permission
	 * @param aViewCustomerOriginListPermissionLevel permission
	 * @param aViewPaymentTermLeadTimeListPermissionLevel permission level
	 * @param aViewPaymentTermLeadTimeTypeListPermissionLevel permission level
	 * @param aViewPaymentTermApprovalTypePermissionLevel permission level
	 * @param aViewCarModelSetListPermissionLevel Permission
	 * @param aViewCarModelListPermissionLevel Permission
	 * @param aViewCapReferenceListListPermissionLevel permission
	 * @param aViewCentralAccountListPermissionLevel permission level
	 * @param aViewPromoCodeGroupListPermissionLevel Permission level for promo code group list view
	 * @param aViewPromoCodeListPermissionLevel Permission level for promo code list view
	 * @param aViewSubSubChannelListPermissionLevel the permission level
	 * @param aViewProtocolAccountingDefinitionListPermissionLevel the permission level
	 * @param aProtocolTypeListViewingPermissionLevel permission level for protocol type list view
	 * @param aProtocolBaseConditionListViewingPermissionLevel permission level for protocol base condition list view
	 * @param aScoringKpiValueListViewingPermissionLevel permission level
	 * @param aScoringGroupListViewingPermissionLevel permission level
	 * @param aViewProtocolDiscountAuthorizationDataPermissionLevel permission level for protocol authorization data view
	 * @param aViewProtocolMarginAuthorizationDataPermissionLevel permission level for viewing protocol margin authorization data
	 * @param aViewProtocolSolicitationAnalysisDataPermissionLevel permission level for viewing protocol solicitation analysis data
	 * @param aViewSalesAnalysisListPermissionLevel permission level for viewing sales analysis list
	 * @param aViewFinancialApprovalListPermissionLevel permission level for viewing financial approval list
	 * @param aViewFinancialApprovalTypeListPermissionLevel permission level for viewing financial approval type list
	 * @param aViewFinancialApprovalAuthorizationRuleListPermissionLevel permission level for viewing financial approval authorization rule list
	 * @param aViewFinancialApprovalDocumentTypeListPermissionLevel Permission level for viewing financial approval document type list
	 * @param aViewFinancialApprovalRequestTypeListPermissionLevel Permission level for viewing financial approval request type list
	 * @param aViewFinancialApprovalUserListPermissionLevel Permission level for viewing financial approval user list
	 * @param aViewFinancialApprovalEmailNotificationListPermissionLevel Permission level for viewing financial approval email notification list
	 * @param aViewFinancialApprovalTooltipListPermissionLevel permission level
	 * @param aViewCustomerPaymentApprovalListPermissionLevel permission level
	 * @param aViewCustomerUserNotesPermissionLevel Permission level for viewing customer user notes
	 * @param aChangeUserRolePermissionLevel Permission level for changing user role
	 * @param aChangeUserPasswordPermissionLevel Permission level for changing user password
	 * @param aChangeUserLanguagePermissionLevel permission level
	 * @param aGenerateKamSalesAreaReportPermissionLevel Permission
	 * @param aViewSecurityActionListPermissionLevel permission
	 * @param aScheduleExternalSystemExportDataPermissionLevel permission
	 * @param aScheduleExternalFadDataExportPermissionLevel permission
	 * @param aExportC1stInitDataPermissionLevel permission level
	 * @param aViewExternalSystemLogListPermissionLevel Permission level for viewing the external system logs
	 * @param aExternalFadDataImportingPermissionLevel permission level
	 * @param aFixOverlappingProtocolsPermissionLevel permission level
	 * @param aBulkScheduleExternalSystemProtocolDataExportPermissionLevel the permission level
	 * @param aExportProtocolCommercialPolicyDataPermissionLevel the permission level
	 * @param aImportProtocolCommercialPolicyDataPermissionLevel the permission level
	 * @param aImportCustomerSubsidiaryGlobalDataPermissionLevel permission
	 * @param aGenerateUserLoginStatisticsReportPermissionLevel Permission level for user login statistics export
	 * @param aViewQuartzJobListPermissionLevel the permission level
	 * @return Filled TO
	 */
	public BCigdUserActionPermissionsOTO fillUserActionPermissionsOTO(
			BCigdUserActionPermissionsOTO aUserActionPermissionsOTO,
			BCnPermissionLevel aViewHomeDashboardPermissionLevel,
			BCnPermissionLevel aViewCustomerListPermissionLevel,
			BCnPermissionLevel aViewProtocolListPermissionLevel,
			BCnPermissionLevel aViewProtocolRequestListPermissionLevel,
			BCnPermissionLevel aViewBonusListPermissionLevel,
			BCnPermissionLevel aViewBonusPaymentListPermissionLevel,
			BCnPermissionLevel aViewContactListPermissionLevel,
			BCnPermissionLevel aViewDealerListPermissionLevel,
			BCnPermissionLevel aViewMarketSystemConfigurationListPermissionLevel,
			BCnPermissionLevel aViewMarketMandantSystemConfigurationListPermissionLevel,
			BCnPermissionLevel aViewExternalSystemConfigurationListPermissionLevel,
			BCnPermissionLevel aViewUserListPermissionLevel,
			BCnPermissionLevel aViewEmailNotificationConfigurationListPermissionLevel,
			BCnPermissionLevel aViewEmailTemplateConfigurationListPermissionLevel,
			BCnPermissionLevel aViewKamDistrictListPermissionLevel,
			BCnPermissionLevel aViewDealerSalesAreaListPermissionLevel,
			BCnPermissionLevel aViewZoneManagerSalesAreaListPermissionLevel,
			BCnPermissionLevel aViewF2mLeaserSalesAreaListPermissionLevel,
			BCnPermissionLevel aViewBenefitListPermissionLevel,
			BCnPermissionLevel aViewCarBrandConfigurationListPermissionLevel,
			BCnPermissionLevel aViewCarSegmentConfigurationListPermissionLevel,
			BCnPermissionLevel aViewCustomerInterestListPermissionLevel,
			BCnPermissionLevel aViewCustomerBranchListPermissionLevel,
			BCnPermissionLevel aViewCustomerOriginListPermissionLevel,
			BCnPermissionLevel aViewPaymentTermLeadTimeListPermissionLevel,
			BCnPermissionLevel aViewPaymentTermLeadTimeTypeListPermissionLevel,
			BCnPermissionLevel aViewPaymentTermApprovalTypePermissionLevel,
			BCnPermissionLevel aViewCarModelSetListPermissionLevel,
			BCnPermissionLevel aViewCarModelListPermissionLevel,
			BCnPermissionLevel aViewCapReferenceListListPermissionLevel,
			BCnPermissionLevel aViewCentralAccountListPermissionLevel, BCnPermissionLevel aViewPromoCodeGroupListPermissionLevel,
			BCnPermissionLevel aViewPromoCodeListPermissionLevel,
			BCnPermissionLevel aViewSubSubChannelListPermissionLevel,
			BCnPermissionLevel aViewProtocolAccountingDefinitionListPermissionLevel,
			BCnPermissionLevel aProtocolTypeListViewingPermissionLevel,
			BCnPermissionLevel aProtocolBaseConditionListViewingPermissionLevel,
			BCnPermissionLevel aProtocolMassOperationListViewingPermissionLevel,
			BCnPermissionLevel aScoringKpiValueListViewingPermissionLevel,
			BCnPermissionLevel aScoringGroupListViewingPermissionLevel,
			BCnPermissionLevel aViewProtocolDiscountAuthorizationDataPermissionLevel,
			BCnPermissionLevel aViewProtocolMarginAuthorizationDataPermissionLevel,
			BCnPermissionLevel aViewProtocolSolicitationAnalysisDataPermissionLevel,
			BCnPermissionLevel aViewSalesAnalysisListPermissionLevel,
			BCnPermissionLevel aViewFinancialApprovalListPermissionLevel,
			BCnPermissionLevel aViewFinancialApprovalTypeListPermissionLevel,
			BCnPermissionLevel aViewFinancialApprovalAuthorizationRuleListPermissionLevel,
			BCnPermissionLevel aViewFinancialApprovalDocumentTypeListPermissionLevel,
			BCnPermissionLevel aViewFinancialApprovalRequestTypeListPermissionLevel,
			BCnPermissionLevel aViewFinancialApprovalUserListPermissionLevel,
			BCnPermissionLevel aViewFinancialApprovalEmailNotificationListPermissionLevel,
			BCnPermissionLevel aViewFinancialApprovalTooltipListPermissionLevel,
			BCnPermissionLevel aViewCustomerPaymentApprovalListPermissionLevel,
			BCnPermissionLevel aViewCustomerUserNotesPermissionLevel,
			BCnPermissionLevel aChangeUserRolePermissionLevel,
			BCnPermissionLevel aChangeUserPasswordPermissionLevel,
			BCnPermissionLevel aChangeUserLanguagePermissionLevel,
			BCnPermissionLevel aGenerateKamSalesAreaReportPermissionLevel,
			BCnPermissionLevel aViewSecurityActionListPermissionLevel,
			BCnPermissionLevel aScheduleExternalSystemExportDataPermissionLevel,
			BCnPermissionLevel aScheduleExternalFadDataExportPermissionLevel,
			BCnPermissionLevel aExportC1stInitDataPermissionLevel,
			BCnPermissionLevel aViewExternalSystemLogListPermissionLevel,
			BCnPermissionLevel aExternalFadDataImportingPermissionLevel,
			BCnPermissionLevel aFixOverlappingProtocolsPermissionLevel,
			BCnPermissionLevel aBulkScheduleExternalSystemProtocolDataExportPermissionLevel,
			BCnPermissionLevel aExportProtocolCommercialPolicyDataPermissionLevel,
			BCnPermissionLevel aImportProtocolCommercialPolicyDataPermissionLevel,
			BCnPermissionLevel aImportCustomerSubsidiaryGlobalDataPermissionLevel,
			BCnPermissionLevel aGenerateUserLoginStatisticsReportPermissionLevel,
			BCnPermissionLevel aViewQuartzJobListPermissionLevel) {

		aUserActionPermissionsOTO.setViewHomeDashboard(aViewHomeDashboardPermissionLevel);
		aUserActionPermissionsOTO.setViewCustomerListPermissionLevel(aViewCustomerListPermissionLevel);
		aUserActionPermissionsOTO.setViewProtocolListPermissionLevel(aViewProtocolListPermissionLevel);
		aUserActionPermissionsOTO.setViewProtocolRequestListPermissionLevel(aViewProtocolRequestListPermissionLevel);
		aUserActionPermissionsOTO.setViewBonusListPermissionLevel(aViewBonusListPermissionLevel);
		aUserActionPermissionsOTO.setViewBonusPaymentListPermissionLevel(aViewBonusPaymentListPermissionLevel);
		aUserActionPermissionsOTO.setViewContactListPermissionLevel(aViewContactListPermissionLevel);
		aUserActionPermissionsOTO.setViewDealerListPermissionLevel(aViewDealerListPermissionLevel);
		aUserActionPermissionsOTO.setViewMarketSystemConfigurationListPermissionLevel(aViewMarketSystemConfigurationListPermissionLevel);
		aUserActionPermissionsOTO.setViewMarketMandantSystemConfigurationListPermissionLevel(
				aViewMarketMandantSystemConfigurationListPermissionLevel);
		aUserActionPermissionsOTO.setViewExternalSystemConfigurationListPermissionLevel(aViewExternalSystemConfigurationListPermissionLevel);
		aUserActionPermissionsOTO.setViewUserListPermissionLevel(aViewUserListPermissionLevel);
		aUserActionPermissionsOTO.setViewEmailTemplateConfigurationListPermissionLevel(
				aViewEmailTemplateConfigurationListPermissionLevel);
		aUserActionPermissionsOTO.setViewEmailNotificationConfigurationListPermissionLevel(
				aViewEmailNotificationConfigurationListPermissionLevel);
		aUserActionPermissionsOTO.setViewKamDistrictListPermissionLevel(aViewKamDistrictListPermissionLevel);
		aUserActionPermissionsOTO.setViewDealerSalesAreaListPermissionLevel(aViewDealerSalesAreaListPermissionLevel);
		aUserActionPermissionsOTO.setViewZoneManagerSalesAreaListPermissionLevel(aViewZoneManagerSalesAreaListPermissionLevel);
		aUserActionPermissionsOTO.setViewF2mLeaserSalesAreaListPermissionLevel(aViewF2mLeaserSalesAreaListPermissionLevel);
		aUserActionPermissionsOTO.setViewBenefitListPermissionLevel(aViewBenefitListPermissionLevel);
		aUserActionPermissionsOTO.setViewCarBrandConfigurationListPermissionLevel(aViewCarBrandConfigurationListPermissionLevel);
		aUserActionPermissionsOTO.setViewCarSegmentConfigurationListPermissionLevel(aViewCarSegmentConfigurationListPermissionLevel);
		aUserActionPermissionsOTO.setViewCustomerInterestListPermissionLevel(aViewCustomerInterestListPermissionLevel);
		aUserActionPermissionsOTO.setViewCustomerBranchListPermissionLevel(aViewCustomerBranchListPermissionLevel);
		aUserActionPermissionsOTO.setViewCustomerOriginListPermissionLevel(aViewCustomerOriginListPermissionLevel);
		aUserActionPermissionsOTO.setViewPaymentTermLeadTimeListPermissionLevel(aViewPaymentTermLeadTimeListPermissionLevel);
		aUserActionPermissionsOTO.setViewPaymentTermLeadTimeTypeListPermissionLevel(aViewPaymentTermLeadTimeTypeListPermissionLevel);
		aUserActionPermissionsOTO.setViewPaymentTermApprovalTypePermissionLevel(aViewPaymentTermApprovalTypePermissionLevel);
		aUserActionPermissionsOTO.setViewCarModelSetListPermissionLevel(aViewCarModelSetListPermissionLevel);
		aUserActionPermissionsOTO.setViewCarModelListPermissionLevel(aViewCarModelListPermissionLevel);
		aUserActionPermissionsOTO.setViewCapReferenceListPermissionLevel(aViewCapReferenceListListPermissionLevel);
		aUserActionPermissionsOTO.setViewCentralAccountListPermissionLevel(aViewCentralAccountListPermissionLevel);

		aUserActionPermissionsOTO.setViewPromoCodeGroupListPermissionLevel(aViewPromoCodeGroupListPermissionLevel);
		aUserActionPermissionsOTO.setViewPromoCodeListPermissionLevel(aViewPromoCodeListPermissionLevel);
		aUserActionPermissionsOTO.setViewProtocolAccountingDefinitionListPermissionLevel(aViewProtocolAccountingDefinitionListPermissionLevel);
		aUserActionPermissionsOTO.setViewSubSubChannelListPermissionLevel(aViewSubSubChannelListPermissionLevel);
		aUserActionPermissionsOTO.setViewProtocolTypeListPermissionLevel(aProtocolTypeListViewingPermissionLevel);
		aUserActionPermissionsOTO.setViewProtocolBaseConditionListPermissionLevel(aProtocolBaseConditionListViewingPermissionLevel);
		aUserActionPermissionsOTO.setViewProtocolMassOperationListPermissionLevel(aProtocolMassOperationListViewingPermissionLevel);
		aUserActionPermissionsOTO.setViewScoringKpiValueListPermissionLevel(aScoringKpiValueListViewingPermissionLevel);
		aUserActionPermissionsOTO.setViewScoringGroupListPermissionLevel(aScoringGroupListViewingPermissionLevel);
		aUserActionPermissionsOTO.setViewProtocolDiscountAuthorizationListPermissionLevel(aViewProtocolDiscountAuthorizationDataPermissionLevel);
		aUserActionPermissionsOTO.setViewProtocolMarginAuthorizationListPermissionLevel(aViewProtocolMarginAuthorizationDataPermissionLevel);
		aUserActionPermissionsOTO.setViewProtocolSolicitationAnalysisDataPermissionLevel(aViewProtocolSolicitationAnalysisDataPermissionLevel);
		aUserActionPermissionsOTO.setFixOverlappingProtocolsPermissionLevel(aFixOverlappingProtocolsPermissionLevel);
		aUserActionPermissionsOTO.setBulkScheduleExternalSystemProtocolDataExportPermissionLevel(
				aBulkScheduleExternalSystemProtocolDataExportPermissionLevel);

		aUserActionPermissionsOTO.setViewSalesAnalysisListPermissionLevel(aViewSalesAnalysisListPermissionLevel);

		aUserActionPermissionsOTO.setViewFinancialApprovalListPermissionLevel(aViewFinancialApprovalListPermissionLevel);
		aUserActionPermissionsOTO.setViewFinancialApprovalTypeListPermissionLevel(aViewFinancialApprovalTypeListPermissionLevel);
		aUserActionPermissionsOTO.setViewFinancialApprovalAuthorizationRuleListPermissionLevel(
				aViewFinancialApprovalAuthorizationRuleListPermissionLevel);
		aUserActionPermissionsOTO.setViewFinancialApprovalDocumentTypeListPermissionLevel(aViewFinancialApprovalDocumentTypeListPermissionLevel);
		aUserActionPermissionsOTO.setViewFinancialApprovalRequestTypeListPermissionLevel(aViewFinancialApprovalRequestTypeListPermissionLevel);
		aUserActionPermissionsOTO.setViewFinancialApprovalUserListPermissionLevel(aViewFinancialApprovalUserListPermissionLevel);
		aUserActionPermissionsOTO.setViewFinancialApprovalEmailNotificationListPermissionLevel(
				aViewFinancialApprovalEmailNotificationListPermissionLevel);
		aUserActionPermissionsOTO.setViewFinancialApprovalTooltipListPermissionLevel(aViewFinancialApprovalTooltipListPermissionLevel);

		aUserActionPermissionsOTO.setViewCustomerPaymentApprovalListPermissionLevel(aViewCustomerPaymentApprovalListPermissionLevel);

		aUserActionPermissionsOTO.setViewCustomerUserNotesPermissionLevel(aViewCustomerUserNotesPermissionLevel);

		aUserActionPermissionsOTO.setChangeUserRolePermissionLevel(aChangeUserRolePermissionLevel);
		aUserActionPermissionsOTO.setChangeUserPasswordPermissionLevel(aChangeUserPasswordPermissionLevel);
		aUserActionPermissionsOTO.setChangeUserLanguagePermissionLevel(aChangeUserLanguagePermissionLevel);

		aUserActionPermissionsOTO.setGenerateKamSalesAreaReportPermissionLevel(aGenerateKamSalesAreaReportPermissionLevel);
		aUserActionPermissionsOTO.setViewSecurityActionListPermissionLevel(aViewSecurityActionListPermissionLevel);

		aUserActionPermissionsOTO.setScheduleExternalSystemDataExportPermissionLevel(aScheduleExternalSystemExportDataPermissionLevel);
		aUserActionPermissionsOTO.setScheduleFadInitDataExportPermissionLevel(aScheduleExternalFadDataExportPermissionLevel);
		aUserActionPermissionsOTO.setExportC1stInitDataPermissionLevel(aExportC1stInitDataPermissionLevel);
		aUserActionPermissionsOTO.setViewExternalSystemLogListPermissionLevel(aViewExternalSystemLogListPermissionLevel);
		aUserActionPermissionsOTO.setImportExternalFadDataPermissionLevel(aExternalFadDataImportingPermissionLevel);
		aUserActionPermissionsOTO.setExportProtocolCommercialPolicyDataPermissionLevel(aExportProtocolCommercialPolicyDataPermissionLevel);
		aUserActionPermissionsOTO.setImportProtocolCommercialPolicyDataPermissionLevel(aImportProtocolCommercialPolicyDataPermissionLevel);
		aUserActionPermissionsOTO.setImportCustomerSubsidiaryGlobalDataPermissionLevel(aImportCustomerSubsidiaryGlobalDataPermissionLevel);

		aUserActionPermissionsOTO.setGenerateUserLoginStatisticsReportPermissionLevel(aGenerateUserLoginStatisticsReportPermissionLevel);

		aUserActionPermissionsOTO.setViewQuartzJobListPermissionLevel(aViewQuartzJobListPermissionLevel);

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
