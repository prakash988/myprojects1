package com.bcpraha.prj.psafs.bl.facade.customer;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.BCiMessageOTO;
import com.bcpraha.common.common.BCigdKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.common.BCsBeanUtils;
import com.bcpraha.common.util.common.BCsFormatUtils;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerContractAdvertisingSubsidyType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerContractBonusType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerContractConditionTemplateType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerContractExtensionType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerContractReportType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerContractState;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCustomerContractGridViewType;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCiCustomerContractItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.customer.report.BCcgdCustomerContractConditionBonusTemplateReportItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.customer.report.BCiCustomerContractConditionBonusTemplateReportItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.customer.report.BCiCustomerContractConditionTemplateReportDataOTO;
import com.bcpraha.prj.psafs.bl.common.to.customer.report.BCiCustomerContractConditionTemplateReportItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.customer.report.BCigdCustomerContractConditionBonusTemplateReportItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.customer.report.BCigdCustomerContractConditionTemplateReportDataOTO;
import com.bcpraha.prj.psafs.bl.common.to.customer.report.BCigdCustomerContractConditionTemplateReportItemOTO;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonTOHelper;
import com.bcpraha.prj.psafs.bl.facade.customer.contract.BCiCustomerContractConditionCarModelBonusData;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerContractDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdCustomerContractDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCcgdCustomerContractBonusOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCcgdCustomerContractStateOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCcgdCustomerContractTypeOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCurrentCustomerContractDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractAdvertisingSubsidyDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractAdvertisingSubsidyITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractAdvertisingSubsidyOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractBonusOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractCarModelBonusITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractCarModelBonusInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractCarModelBonusOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractCarModelOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractConditionBonusOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractOverviewItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractOverviewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractPeriodOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractSpecialBonusOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractStateOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractTypeOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractValidationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiMoreCustomerContractConditionsDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiNewCustomerContractPeriodForModificationOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCigdCurrentCustomerContractDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCigdCustomerContractAdvertisingSubsidyOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCigdCustomerContractBonusOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCigdCustomerContractBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCigdCustomerContractCarModelBonusInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCigdCustomerContractCarModelBonusOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCigdCustomerContractCarModelOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCigdCustomerContractConditionBonusOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCigdCustomerContractDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCigdCustomerContractInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCigdCustomerContractOverviewItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCigdCustomerContractOverviewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCigdCustomerContractPeriodOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCigdCustomerContractSpecialBonusOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCigdCustomerContractStateOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCigdCustomerContractTypeOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCigdCustomerContractValidationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCigdMoreCustomerContractConditionsDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCigdNewCustomerContractPeriodForModificationOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCnCustomerContractAdvertisingSubsidyAssignmentType;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCnCustomerContractValidationResultType;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.report.BCiCustomerContractAdvertisingSubsidyReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.report.BCiCustomerContractAppendix1ReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.report.BCiCustomerContractAppendixBReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.report.BCiCustomerContractCarModelAdvertisingSubsidyReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.report.BCiCustomerContractCarModelBonusReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.report.BCiCustomerContractFleetCertificateReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.report.BCiCustomerContractReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.report.BCigdCustomerContractAdvertisingSubsidyReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.report.BCigdCustomerContractAppendix1ReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.report.BCigdCustomerContractAppendixBReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.report.BCigdCustomerContractCarModelAdvertisingSubsidyReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.report.BCigdCustomerContractCarModelBonusReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.report.BCigdCustomerContractFleetCertificateReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.report.BCigdCustomerContractReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.fleet.BCiVehicleSegmentItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.fleet.BCiVehicleSegmentValueOTO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelAttributeEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelSetEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerPersonEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractAdvertisingSubsidyEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractCarModelBonusAdvertisingSubsidyEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractCarModelBonusEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractConditionCarModelBonusEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractConditionCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractConditionEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractConditionSpecialBonusEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractHistoryEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractPeriodEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractTypeEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractTypeReportEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerPersonEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSalesAreaEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserRoleDefinitionEO;

/**
 * <p>
 * Title: {@link BCcCustomerContractTOHelper}
 * </p>
 * <p>
 * Description: Customer TO helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.stepan
 * @version $Rev$
 * @date 13.9.2013 9:28:58
 */
@Service
public class BCcCustomerContractTOHelper extends BCcCommonTOHelper {

	private static final BigDecimal MINIMAL_DISCOUNT = BigDecimal.ZERO;

	/**
	 * Fills {@link BCiCustomerContractBrowseViewOTO}
	 *
	 * @param aCustomerContractBrowseViewOTO customer contract browse view OTO
	 * @param aCustomerContractItemList customer contract browse data
	 * @param aTotalCount total count
	 * @param aCustomerContractListExportPermissionLevel permission level
	 * @return filled customer contract OTO
	 */
	public BCigdCustomerContractBrowseViewOTO fillCustomerContractBrowseViewOTO(
			BCigdCustomerContractBrowseViewOTO aCustomerContractBrowseViewOTO,
			List<BCiCustomerContractItemOTO> aCustomerContractItemList,
			Long aTotalCount, BCnPermissionLevel aCustomerContractListExportPermissionLevel) {

		fillBaseDataList(aCustomerContractBrowseViewOTO, aCustomerContractItemList, aTotalCount);

		aCustomerContractBrowseViewOTO.setCustomerContractListExportPermissionLevel(aCustomerContractListExportPermissionLevel);

		return aCustomerContractBrowseViewOTO;
	}

	/**
	 * Fills {@link BCiCustomerContractOverviewItemOTO}
	 *
	 * @param aCustomerContractOverviewItemOTO TO to fill
	 * @param aCustomerContractCount Number of customer contracts
	 * @param aCustomerContractGridViewType Customer contract grid view type
	 * @param aViewCustomerContractOverviewItemPermissionLevel the item visibility - permission level
	 * @return Filled TO
	 */
	public BCigdCustomerContractOverviewItemOTO fillCustomerContractOverviewItemOTO(
			BCigdCustomerContractOverviewItemOTO aCustomerContractOverviewItemOTO,
			Integer aCustomerContractCount,
			BCnCustomerContractGridViewType aCustomerContractGridViewType,
			BCnPermissionLevel aViewCustomerContractOverviewItemPermissionLevel) {

		aCustomerContractOverviewItemOTO.setCustomerContractCount(aCustomerContractCount == null ? 0 : aCustomerContractCount);
		aCustomerContractOverviewItemOTO.setCustomerContractGridViewType(aCustomerContractGridViewType);

		aCustomerContractOverviewItemOTO.setViewCustomerContractOverviewItemPermissionLevel(aViewCustomerContractOverviewItemPermissionLevel);

		return aCustomerContractOverviewItemOTO;
	}

	/**
	 * Fills {@link BCiCustomerContractOverviewOTO}
	 *
	 * @param aCustomerContractOverviewOTO TO to fill
	 * @param aIsDealerUserContext indicates whether the customer overview is for the "dealer" user or
	 * 		"non-dealer" user
	 * @param aResponsibleUserRoleOTO Selected responsible user role
	 * @param aSalesAreaResponsibleUserOTO Selected sales area responsible user
	 * @param aCurrentCustomerContractsInProgress Number current customer contracts currently in
	 * 		progress
	 * @param aCustomerContractsInProgress Number customer contracts currently in progress
	 * @param aExpiredCustomerContracts Number of expired customer contracts
	 * @param aCustomerContractsExpireIn30Days Number of customer contracts that will expire in the
	 * 		next 30 days
	 * @param aAppliedCustomerContracts Number of customer contracts that are in the "apply" state
	 * @param aReleasedCustomerContracts Number of customer contracts that have been released
	 * @param aActiveCustomerContracts Number of customer contracts that are in the "active" state
	 * @param aAvailableResponsibleUserRoleList the list of available responsible user roles
	 * @param aCustomerContractOverviewForOtherUsersPermissionLevel Customer overview for other users
	 * 		- permission level
	 * @return Filled TO
	 */
	public BCigdCustomerContractOverviewOTO fillCustomerContractOverviewOTO(
			BCigdCustomerContractOverviewOTO aCustomerContractOverviewOTO,
			boolean aIsDealerUserContext,
			BCiKeyValueOTO<String, String> aResponsibleUserRoleOTO,
			BCiKeyValueOTO<BCcDataId, String> aSalesAreaResponsibleUserOTO,
			BCiCustomerContractOverviewItemOTO aCurrentCustomerContractsInProgress,
			BCiCustomerContractOverviewItemOTO aCustomerContractsInProgress,
			BCiCustomerContractOverviewItemOTO aExpiredCustomerContracts,
			BCiCustomerContractOverviewItemOTO aCustomerContractsExpireIn30Days,
			BCiCustomerContractOverviewItemOTO aAppliedCustomerContracts,
			BCiCustomerContractOverviewItemOTO aReleasedCustomerContracts,
			BCiCustomerContractOverviewItemOTO aActiveCustomerContracts,
			List<BCiKeyValueOTO<String, String>> aAvailableResponsibleUserRoleList,
			BCnPermissionLevel aCustomerContractOverviewForOtherUsersPermissionLevel) {

		aCustomerContractOverviewOTO.setDealerUserContext(aIsDealerUserContext);
		aCustomerContractOverviewOTO.setResponsibleUserRole(aResponsibleUserRoleOTO);
		aCustomerContractOverviewOTO.setSalesAreaResponsibleUser(aSalesAreaResponsibleUserOTO);

		aCustomerContractOverviewOTO.setCurrentCustomerContractsInProgress(aCurrentCustomerContractsInProgress);
		aCustomerContractOverviewOTO.setCustomerContractsInProgress(aCustomerContractsInProgress);
		aCustomerContractOverviewOTO.setExpiredCustomerContracts(aExpiredCustomerContracts);
		aCustomerContractOverviewOTO.setCustomerContractsExpireIn30Days(aCustomerContractsExpireIn30Days);
		aCustomerContractOverviewOTO.setAppliedCustomerContracts(aAppliedCustomerContracts);
		aCustomerContractOverviewOTO.setReleasedCustomerContracts(aReleasedCustomerContracts);
		aCustomerContractOverviewOTO.setActiveCustomerContracts(aActiveCustomerContracts);

		aCustomerContractOverviewOTO.setAvailableResponsibleUserRoleList(aAvailableResponsibleUserRoleList);

		aCustomerContractOverviewOTO.setCustomerContractOverviewForOtherUsersPermissionLevel(
				aCustomerContractOverviewForOtherUsersPermissionLevel);

		return aCustomerContractOverviewOTO;
	}

	/**
	 * Fills {@link BCiKeyValueOTO}
	 *
	 * @param aCustomerContractDescriptorOTO TO to fill
	 * @param aSessionUser Session user
	 * @param aCustomerContractEO Customer contract EO
	 * @return Filled TO
	 */
	public BCigdKeyValueOTO<BCcDataId, String> fillCustomerContractDescriptorOTO(
			BCigdKeyValueOTO<BCcDataId, String> aCustomerContractDescriptorOTO,
			BCiSessionUser aSessionUser,
			BCcCustomerContractEO aCustomerContractEO) {

		BCcCustomerContractHistoryEO customerContractHistoryEO = aCustomerContractEO.getLastCustomerContractHistory();

		String value = BCsLocalizator.getText(BCrgPSAFSBundle.CUSTOMER_CONTRACT_FACADE_VALID_SINCE)
				+ " "
				+ BCsCommonUtils.formatShortDate(
				aCustomerContractEO.getValidSince(),
				aSessionUser.getCurrentTimeZone(),
				aSessionUser.getCurrentLocale())
				+ " "
				+ BCsLocalizator.getText(BCrgPSAFSBundle.CUSTOMER_CONTRACT_FACADE_VALID_UNTIL)
				+ " "
				+ BCsCommonUtils.formatShortDate(
				aCustomerContractEO.getValidUntil(),
				aSessionUser.getCurrentTimeZone(),
				aSessionUser.getCurrentLocale()) + " ("
				+ BCsCommonUtils.localizeItem(customerContractHistoryEO.getContractState(), aSessionUser.getCurrentLocale()) + ")";

		fillKeyValueOTO(aCustomerContractDescriptorOTO, aCustomerContractEO.getCustomerContractId(), value);

		return aCustomerContractDescriptorOTO;
	}

	/**
	 * Fills {@link BCiCustomerContractStateOTO}
	 *
	 * @param aCustomerContractStateOTO TO to fill
	 * @param aCustomerContractState Customer contract state
	 * @param aAvailableResponsibleUserRoleList The list of available responsible user roles
	 * @param aDefaultResponsibleUserRole Default responsible user role
	 * @return Filled TO
	 */
	public BCigdCustomerContractStateOTO fillCustomerContractStateOTO(
			BCigdCustomerContractStateOTO aCustomerContractStateOTO,
			BCnCustomerContractState aCustomerContractState,
			List<BCnUserRole> aAvailableResponsibleUserRoleList,
			BCnUserRole aDefaultResponsibleUserRole) {

		boolean highlighted = BCnCustomerContractState.ACTIVE.equals(aCustomerContractState);

		aCustomerContractStateOTO.setContractState(aCustomerContractState);
		aCustomerContractStateOTO.setAvailableResponsibleUserRoleList(aAvailableResponsibleUserRoleList);
		aCustomerContractStateOTO.setDefaultResponsibleUserRole(aDefaultResponsibleUserRole);
		aCustomerContractStateOTO.setHighlighted(highlighted);

		return aCustomerContractStateOTO;
	}

	/**
	 * Fills {@link BCiCustomerContractInfoOTO}
	 *
	 * @param aCustomerContractInfoOTO TO to fill
	 * @param aCustomerContractEO Source data
	 * @return Filled TO
	 */
	public BCigdCustomerContractInfoOTO fillCustomerContractInfoOTO(
			BCigdCustomerContractInfoOTO aCustomerContractInfoOTO,
			BCcCustomerContractEO aCustomerContractEO) {

		BCcCustomerContractHistoryEO lastCustomerContractHistoryEO = aCustomerContractEO.getLastCustomerContractHistory();
		BCcUserRoleDefinitionEO responsibleUserRoleDefinitionEO = lastCustomerContractHistoryEO.getResponsibleUserRoleDefinition();

		BCiCustomerContractTypeOTO contractTypeOTO = createCustomerContractTypeOTO(lastCustomerContractHistoryEO.getContractType());

		aCustomerContractInfoOTO.setCustomerContractId(aCustomerContractEO.getCustomerContractId());
		aCustomerContractInfoOTO.setValidSince(aCustomerContractEO.getValidSince());
		aCustomerContractInfoOTO.setValidUntil(aCustomerContractEO.getValidUntil());
		aCustomerContractInfoOTO.setContractType(contractTypeOTO);
		aCustomerContractInfoOTO.setContractUsageType(lastCustomerContractHistoryEO.getContractUsageType());
		aCustomerContractInfoOTO.setContractState(lastCustomerContractHistoryEO.getContractState());
		aCustomerContractInfoOTO.setContractStateChangedByUserName(resolveDisplayName(lastCustomerContractHistoryEO.getContractStateChangedBy()));
		aCustomerContractInfoOTO.setContractStateChangedAt(lastCustomerContractHistoryEO.getContractStateChangedAt());
		aCustomerContractInfoOTO.setContractExtensionType(lastCustomerContractHistoryEO.getContractExtensionType());
		aCustomerContractInfoOTO.setResponsibleUserRole(responsibleUserRoleDefinitionEO == null ? null
				: responsibleUserRoleDefinitionEO.getUserRole());

		return aCustomerContractInfoOTO;
	}

	/**
	 * Fills {@link BCiCustomerContractInfoOTO}
	 *
	 * @param aCustomerContractInfoOTO TO to fill
	 * @return Filled TO
	 */
	public BCigdCustomerContractInfoOTO fillCustomerContractInfoOTOForNewCustomerContract(
			BCigdCustomerContractInfoOTO aCustomerContractInfoOTO) {

		aCustomerContractInfoOTO.setCustomerContractId(null);
		aCustomerContractInfoOTO.setValidSince(null);
		aCustomerContractInfoOTO.setValidUntil(null);
		aCustomerContractInfoOTO.setContractType(null);
		aCustomerContractInfoOTO.setContractUsageType(null);
		aCustomerContractInfoOTO.setContractState(null);
		aCustomerContractInfoOTO.setContractStateChangedByUserName(null);
		aCustomerContractInfoOTO.setContractStateChangedAt(null);
		aCustomerContractInfoOTO.setContractExtensionType(null);
		aCustomerContractInfoOTO.setResponsibleUserRole(null);

		return aCustomerContractInfoOTO;
	}

	/**
	 * Fills {@link BCiCustomerContractPeriodOTO}
	 *
	 * @param aCustomerContractPeriodOTO TO to fill
	 * @param aSessionUser Session user
	 * @param aCustomerContractPeriodId The identifier of the customer contract period
	 * @param aValidSince Valid since
	 * @param aValidUntil Valid until
	 * @param aCustomerContractPeriodModificationPermissionLevel Permission level
	 * @param aCustomerContractPeriodSplittingPermissionLevel Permission level
	 * @param aCarModelAddingPermissionLevel Permission level
	 * @param aCarModelDeletionPermissionLevel Permission level
	 * @param aCarModelAssigningPermissionLevel Permission level
	 * @param aAssignedCarModelRemovalPermissionLevel Permission level
	 * @return Filled OTO
	 */
	public BCigdCustomerContractPeriodOTO fillCustomerContractPeriodOTO(
			BCigdCustomerContractPeriodOTO aCustomerContractPeriodOTO,
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerContractPeriodId,
			Date aValidSince,
			Date aValidUntil,
			BCnPermissionLevel aCustomerContractPeriodModificationPermissionLevel,
			BCnPermissionLevel aCustomerContractPeriodSplittingPermissionLevel,
			BCnPermissionLevel aCarModelAddingPermissionLevel,
			BCnPermissionLevel aCarModelDeletionPermissionLevel,
			BCnPermissionLevel aCarModelAssigningPermissionLevel,
			BCnPermissionLevel aAssignedCarModelRemovalPermissionLevel) {

		String value = null;
		if (aValidSince != null && aValidUntil != null) {
			value = BCsCommonUtils.formatShortDate(aValidSince, aSessionUser.getCurrentTimeZone(), aSessionUser.getCurrentLocale());
			value = value + "  (" + BCsLocalizator.getText(BCrgPSAFSBundle.CUSTOMER_CONTRACT_FACADE_VALID_SINCE1) + " " + value + " "
					+ BCsLocalizator.getText(BCrgPSAFSBundle.CUSTOMER_CONTRACT_FACADE_VALID_UNTIL) + " "
					+ BCsCommonUtils.formatShortDate(aValidUntil, aSessionUser.getCurrentTimeZone(), aSessionUser.getCurrentLocale()) + ")";
		}

		BCnPermissionLevel carModelRemovalPermissionLevel = resolveCarModelRemovalPermissionLevel(
				aCarModelDeletionPermissionLevel,
				aAssignedCarModelRemovalPermissionLevel);

		fillKeyValueOTO(aCustomerContractPeriodOTO, aCustomerContractPeriodId, value);

		aCustomerContractPeriodOTO.setCustomerContractPeriodModificationPermissionLevel(aCustomerContractPeriodModificationPermissionLevel);
		aCustomerContractPeriodOTO.setCustomerContractPeriodSplittingPermissionLevel(aCustomerContractPeriodSplittingPermissionLevel);
		aCustomerContractPeriodOTO.setCarModelAddingPermissionLevel(aCarModelAddingPermissionLevel);
		aCustomerContractPeriodOTO.setCarModelAssigningPermissionLevel(aCarModelAssigningPermissionLevel);
		aCustomerContractPeriodOTO.setCarModelRemovalPermissionLevel(carModelRemovalPermissionLevel);

		return aCustomerContractPeriodOTO;
	}

	/**
	 * Fills {@link BCiCustomerContractPeriodOTO}
	 *
	 * @param aCustomerContractPeriodOTO TO to fill
	 * @param aSessionUser Session user
	 * @param aCustomerContractPeriodEO Source data
	 * @param aCustomerContractPeriodModificationPermissionLevel Permission level
	 * @param aCustomerContractPeriodSplittingPermissionLevel Permission level
	 * @param aCarModelAddingPermissionLevel Permission level
	 * @param aCarModelDeletionPermissionLevel Permission level
	 * @param aCarModelAssigningPermissionLevel Permission level
	 * @param aAssignedCarModelRemovalPermissionLevel Permission level
	 * @return Filled OTO
	 */
	public BCigdCustomerContractPeriodOTO fillCustomerContractPeriodOTO(
			BCigdCustomerContractPeriodOTO aCustomerContractPeriodOTO,
			BCiSessionUser aSessionUser,
			BCcCustomerContractPeriodEO aCustomerContractPeriodEO,
			BCnPermissionLevel aCustomerContractPeriodModificationPermissionLevel,
			BCnPermissionLevel aCustomerContractPeriodSplittingPermissionLevel,
			BCnPermissionLevel aCarModelAddingPermissionLevel,
			BCnPermissionLevel aCarModelDeletionPermissionLevel,
			BCnPermissionLevel aCarModelAssigningPermissionLevel,
			BCnPermissionLevel aAssignedCarModelRemovalPermissionLevel) {

		fillCustomerContractPeriodOTO(
				aCustomerContractPeriodOTO,
				aSessionUser,
				aCustomerContractPeriodEO.getCustomerContractPeriodId(),
				aCustomerContractPeriodEO.getValidSince(),
				aCustomerContractPeriodEO.getValidUntil(),
				aCustomerContractPeriodModificationPermissionLevel,
				aCustomerContractPeriodSplittingPermissionLevel,
				aCarModelAddingPermissionLevel,
				aCarModelDeletionPermissionLevel,
				aCarModelAssigningPermissionLevel,
				aAssignedCarModelRemovalPermissionLevel);

		return aCustomerContractPeriodOTO;
	}

	private BCnPermissionLevel resolveCarModelRemovalPermissionLevel(
			BCnPermissionLevel aCarModelDeletionPermissionLevel,
			BCnPermissionLevel aAssignedCarModelRemovalPermissionLevel) {

		BCnPermissionLevel carModelRemovalPermissionLevel = aAssignedCarModelRemovalPermissionLevel;
		if (BCnPermissionLevel.HIDDEN.equals(carModelRemovalPermissionLevel) || BCnPermissionLevel.ENABLED.equals(
				aCarModelDeletionPermissionLevel)) {
			carModelRemovalPermissionLevel = aCarModelDeletionPermissionLevel;
		}

		return carModelRemovalPermissionLevel;
	}

	/**
	 * Fills {@link BCiCustomerContractAdvertisingSubsidyOTO}
	 *
	 * @param aCustomerContractAdvertisingSubsidyOTO TO to fill
	 * @param aCustomerContractAdvertisingSubsidyEO the source data
	 * @param aAdvertisingSubsidyIdent the identification of the advertising subsidy step
	 * @param aExportedCarCount the number of exported cars
	 * @return Filled TO
	 */
	public BCigdCustomerContractAdvertisingSubsidyOTO fillCustomerContractAdvertisingSubsidyOTO(
			BCigdCustomerContractAdvertisingSubsidyOTO aCustomerContractAdvertisingSubsidyOTO,
			BCcCustomerContractAdvertisingSubsidyEO aCustomerContractAdvertisingSubsidyEO,
			String aAdvertisingSubsidyIdent,
			Integer aExportedCarCount) {

		aCustomerContractAdvertisingSubsidyOTO.setCustomerContractAdvertisingSubsidyId(aCustomerContractAdvertisingSubsidyEO.getCustomerContractAdvertisingSubsidyId());
		aCustomerContractAdvertisingSubsidyOTO.setCustomerContractAdvertisingSubsidyIdent(aAdvertisingSubsidyIdent);
		aCustomerContractAdvertisingSubsidyOTO.setApplicationFrom(aCustomerContractAdvertisingSubsidyEO.getApplicationFrom());
		aCustomerContractAdvertisingSubsidyOTO.setApplicationTo(aCustomerContractAdvertisingSubsidyEO.getApplicationTo());
		aCustomerContractAdvertisingSubsidyOTO.setAdvertisingSubsidy(aCustomerContractAdvertisingSubsidyEO.getAdvertisingSubsidy());
		aCustomerContractAdvertisingSubsidyOTO.setExportedCarCount(aExportedCarCount);

		return aCustomerContractAdvertisingSubsidyOTO;
	}

	/**
	 * Fills {@link BCiCustomerContractCarModelOTO}
	 *
	 * @param aCustomerContractCarModelOTO TO to fill
	 * @param aCustomerContractCarModelBonusEO Source data
	 * @return Filled TO
	 */
	public BCigdCustomerContractCarModelOTO fillCustomerContractCarModelOTO(
			BCigdCustomerContractCarModelOTO aCustomerContractCarModelOTO,
			BCcCustomerContractCarModelBonusEO aCustomerContractCarModelBonusEO) {

		BCcCustomerContractConditionCarModelEO customerContractConditionCarModelEO = aCustomerContractCarModelBonusEO.getCustomerContractConditionCarModel();
		BCcCustomerContractConditionEO customerContractConditionEO = customerContractConditionCarModelEO.getCustomerContractCondition();
		BCcCarModelEO carModelEO = customerContractConditionCarModelEO.getCarModel();

		Collection<BCcCustomerContractConditionCarModelBonusEO> customerContractConditionCarModelBonusCollection = customerContractConditionCarModelEO.getCustomerContractConditionCarModelBonusCollection();
		boolean isDefaultDiscountMinimalDiscount =
				!customerContractConditionEO.isDefaultDiscountRecommended() || customerContractConditionCarModelBonusCollection.isEmpty();

		fillKeyValueOTO(
				aCustomerContractCarModelOTO,
				aCustomerContractCarModelBonusEO.getCustomerContractCarModelBonusId(),
				carModelEO.getCarModelName());

		aCustomerContractCarModelOTO.setMinimalDiscount(isDefaultDiscountMinimalDiscount
				? aCustomerContractCarModelBonusEO.getDiscount()
				: MINIMAL_DISCOUNT);
		aCustomerContractCarModelOTO.setDiscount(aCustomerContractCarModelBonusEO.getDiscount());
		aCustomerContractCarModelOTO.setBonus(aCustomerContractCarModelBonusEO.getBonus());

		return aCustomerContractCarModelOTO;
	}

	/**
	 * Fills {@link BCiCustomerContractCarModelBonusOTO}
	 *
	 * @param aCustomerContractCarModelBonusInfoOTO TO to fill
	 * @param aCustomerContractConditionCarModelEO Source data
	 * @param aCustomerContractCarModelBonusEO Source data
	 * @param aCustomerContractConditionCarModelBonusEO Source data
	 * @param aSourceCustomerContractCarModelBonusITO Source data
	 * @return Filled TO
	 */
	public BCigdCustomerContractCarModelBonusInfoOTO fillCustomerContractCarModelBonusInfoOTO(
			BCigdCustomerContractCarModelBonusInfoOTO aCustomerContractCarModelBonusInfoOTO,
			BCcCustomerContractConditionCarModelEO aCustomerContractConditionCarModelEO,
			BCcCustomerContractCarModelBonusEO aCustomerContractCarModelBonusEO,
			BCcCustomerContractConditionCarModelBonusEO aCustomerContractConditionCarModelBonusEO,
			BCiCustomerContractCarModelBonusITO aSourceCustomerContractCarModelBonusITO) {

		String carModelComment;
		BigDecimal discount;

		if (aSourceCustomerContractCarModelBonusITO != null) {
			carModelComment = aSourceCustomerContractCarModelBonusITO.getCarModelComment();

			discount = aSourceCustomerContractCarModelBonusITO.getDiscount();
		}
		else if (aCustomerContractCarModelBonusEO == null) {
			carModelComment = null;

			if (aCustomerContractConditionCarModelBonusEO == null) {
				discount = null;
			}
			else {
				BCcCustomerContractConditionCarModelEO customerContractConditionCarModelEO = aCustomerContractConditionCarModelBonusEO.getCustomerContractConditionCarModel();
				BCcCustomerContractConditionEO customerContractConditionEO = customerContractConditionCarModelEO.getCustomerContractCondition();
				BCcCustomerContractTypeEO customerContractTypeEO = customerContractConditionEO.getCustomerContractType();
				BCnCustomerContractBonusType customerContractBonusType = customerContractTypeEO.getCustomerContractBonusType();

				if (BCnCustomerContractBonusType.DISCOUNT_DEPENDENT_BONUS.equals(customerContractBonusType)) {
					discount = aCustomerContractConditionCarModelBonusEO.getDependentValueFrom();
				}
				else if (BCnCustomerContractBonusType.CAR_COUNT_DEPENDENT_BONUS.equals(customerContractBonusType)) {
					discount = null;
				}
				else {
					throw new IllegalStateException("Unknown customer contract bonus type [" + customerContractBonusType + "]!");
				}
			}

		}
		else {
			carModelComment = aCustomerContractCarModelBonusEO.getCarModelComment();
			discount = aCustomerContractCarModelBonusEO.getDiscount();
		}

		BCcCarModelEO carModelEO = aCustomerContractConditionCarModelEO.getCarModel();
		String carModelName = carModelEO.getCarModelName();
		BCnCarModelType carModelType = carModelEO.getCarModelType();
		BCcDataId carModelId = carModelEO.getCarModelId();

		aCustomerContractCarModelBonusInfoOTO.setCustomerContractConditionCarModelId(aCustomerContractConditionCarModelEO.getCustomerContractConditionCarModelId());
		aCustomerContractCarModelBonusInfoOTO.setCarModelId(carModelId);
		aCustomerContractCarModelBonusInfoOTO.setCarModelName(carModelName);
		aCustomerContractCarModelBonusInfoOTO.setCarModelType(carModelType);
		aCustomerContractCarModelBonusInfoOTO.setCarModelComment(carModelComment);
		aCustomerContractCarModelBonusInfoOTO.setDiscount(discount);

		return aCustomerContractCarModelBonusInfoOTO;
	}

	/**
	 * Fills {@link BCiCustomerContractCarModelBonusOTO}
	 *
	 * @param aCustomerContractCarModelBonusOTO TO to fill
	 * @param aCustomerContractConditionCarModelEO Source data
	 * @param aCustomerContractCarModelBonusEO Source data
	 * @param aCustomerContractConditionCarModelBonusEO Source data
	 * @param aCustomerContractAdvertisingSubsidyIdentMap The map with advertising subsidy
	 * 		identifications
	 * @param aSourceCustomerContractCarModelBonusITO Source data
	 * @param aCustomerContractAdvertisingSubsidyDataITO The current customer contract advertising
	 * 		subsidy data
	 * @param aCarBonusApplicationApplied Indicates whether the car bonus application has been applied
	 * @param aCarCountRequired Indicates whether the car count is required or not
	 * @param aCarModelModificationPermissionLevel Security flag
	 * @param aCarModelDeletionPermissionLevel Security flag
	 * @param aAssignedCarModelRemovalPermissionLevel Security flag
	 * @param aCarModelAffectedLcdvCodesReportGenerationPermissionLevel Security flag
	 * @param aCarModelCommentModificationPermissionLevel Security flag
	 * @param aCarCountModificationPermissionLevel Security flag
	 * @param aDiscountModificationPermissionLevel Security flag
	 * @param aBonusModificationPermissionLevel Security flag
	 * @param aVolumeBonusModificationPermissionLevel Security flag
	 * @param aActionBonusModificationPermissionLevel Security flag
	 * @param aBonusCommentModificationPermissionLevel Security flag
	 * @param aAdvertisingSubsidyModificationPermissionLevel Security flag
	 * @param aActionCodeModificationPermissionLevel Security flag
	 * @return Filled TO
	 */
	public BCigdCustomerContractCarModelBonusOTO fillCustomerContractCarModelBonusOTO(
			BCigdCustomerContractCarModelBonusOTO aCustomerContractCarModelBonusOTO,
			BCcCustomerContractConditionCarModelEO aCustomerContractConditionCarModelEO,
			BCcCustomerContractCarModelBonusEO aCustomerContractCarModelBonusEO,
			BCcCustomerContractConditionCarModelBonusEO aCustomerContractConditionCarModelBonusEO,
			Map<BCcCustomerContractAdvertisingSubsidyEO, String> aCustomerContractAdvertisingSubsidyIdentMap,
			BCiCustomerContractCarModelBonusITO aSourceCustomerContractCarModelBonusITO,
			BCiCustomerContractAdvertisingSubsidyDataITO aCustomerContractAdvertisingSubsidyDataITO,
			boolean aCarBonusApplicationApplied,
			boolean aCarCountRequired,
			BCnPermissionLevel aCarModelModificationPermissionLevel,
			BCnPermissionLevel aCarModelDeletionPermissionLevel,
			BCnPermissionLevel aAssignedCarModelRemovalPermissionLevel,
			BCnPermissionLevel aCarModelAffectedLcdvCodesReportGenerationPermissionLevel,
			BCnPermissionLevel aCarModelCommentModificationPermissionLevel,
			BCnPermissionLevel aCarCountModificationPermissionLevel,
			BCnPermissionLevel aDiscountModificationPermissionLevel,
			BCnPermissionLevel aBonusModificationPermissionLevel,
			BCnPermissionLevel aVolumeBonusModificationPermissionLevel,
			BCnPermissionLevel aActionBonusModificationPermissionLevel,
			BCnPermissionLevel aBonusCommentModificationPermissionLevel,
			BCnPermissionLevel aAdvertisingSubsidyModificationPermissionLevel,
			BCnPermissionLevel aActionCodeModificationPermissionLevel) {

		fillCustomerContractCarModelBonusInfoOTO(
				aCustomerContractCarModelBonusOTO,
				aCustomerContractConditionCarModelEO,
				aCustomerContractCarModelBonusEO,
				aCustomerContractConditionCarModelBonusEO,
				aSourceCustomerContractCarModelBonusITO);

		Integer carCount;
		BigDecimal bonus;
		String bonusComment;
		BigDecimal volumeBonus;
		BigDecimal actionBonus;
		String actionCode = aCustomerContractConditionCarModelEO.getActionCode();
		BigDecimal advertisingSubsidy;
		Map<String, BigDecimal> advertisingSubsidyMap;

		BigDecimal currentAdvertisingSubsidy = null;
		Map<String, BigDecimal> currentAdvertisingSubsidyMap = null;

		if (aCustomerContractAdvertisingSubsidyDataITO != null) {
			if (aCustomerContractAdvertisingSubsidyDataITO.isAdvertisingSubsidy()) {
				BCnCustomerContractAdvertisingSubsidyAssignmentType advertisingSubsidyAssignmentType = aCustomerContractAdvertisingSubsidyDataITO.getAdvertisingSubsidyAssignmentType();
				if (BCnCustomerContractAdvertisingSubsidyAssignmentType.ALL_CAR_MODELS.equals(advertisingSubsidyAssignmentType)) {
					currentAdvertisingSubsidy = aCustomerContractAdvertisingSubsidyDataITO.getGlobalAdvertisingSubsidy();
				}
				else if (BCnCustomerContractAdvertisingSubsidyAssignmentType.APPLICATION_DEPENDENT_STEPS.equals(advertisingSubsidyAssignmentType)) {
					List<BCiCustomerContractAdvertisingSubsidyITO> advertisingSubsidyList = aCustomerContractAdvertisingSubsidyDataITO.getAdvertisingSubsidyList();
					if (advertisingSubsidyList != null) {
						currentAdvertisingSubsidyMap = new HashMap<>();
						for (BCiCustomerContractAdvertisingSubsidyITO customerContractAdvertisingSubsidyITO : advertisingSubsidyList) {
							currentAdvertisingSubsidyMap.put(
									customerContractAdvertisingSubsidyITO.getCustomerContractAdvertisingSubsidyIdent(),
									customerContractAdvertisingSubsidyITO.getAdvertisingSubsidy());
						}
					}
				}
			}
		}

		if (aSourceCustomerContractCarModelBonusITO != null) {
			carCount = aSourceCustomerContractCarModelBonusITO.getCarCount();

			bonus = aSourceCustomerContractCarModelBonusITO.getBonus();
			bonusComment = aSourceCustomerContractCarModelBonusITO.getBonusComment();
			volumeBonus = aSourceCustomerContractCarModelBonusITO.getVolumeBonus();
			actionBonus = aSourceCustomerContractCarModelBonusITO.getActionBonus();
			advertisingSubsidy = aSourceCustomerContractCarModelBonusITO.getAdvertisingSubsidy();
			advertisingSubsidyMap = aSourceCustomerContractCarModelBonusITO.getAdvertisingSubsidyMap();
		}
		else if (aCustomerContractCarModelBonusEO == null) {
			carCount = null;
			bonusComment = null;
			volumeBonus = null;
			advertisingSubsidy = currentAdvertisingSubsidy;

			if (aCustomerContractConditionCarModelBonusEO == null) {
				bonus = null;
				actionBonus = null;
			}
			else {
				BCcCustomerContractConditionCarModelEO customerContractConditionCarModelEO = aCustomerContractConditionCarModelBonusEO.getCustomerContractConditionCarModel();
				BCcCustomerContractConditionEO customerContractConditionEO = customerContractConditionCarModelEO.getCustomerContractCondition();
				BCcCustomerContractTypeEO customerContractTypeEO = customerContractConditionEO.getCustomerContractType();
				BCnCustomerContractBonusType customerContractBonusType = customerContractTypeEO.getCustomerContractBonusType();

				if (BCnCustomerContractBonusType.DISCOUNT_DEPENDENT_BONUS.equals(customerContractBonusType)) {
					carCount = null;
				}
				else if (BCnCustomerContractBonusType.CAR_COUNT_DEPENDENT_BONUS.equals(customerContractBonusType)) {
					carCount = aCustomerContractConditionCarModelBonusEO.getDependentValueFrom().intValue();
				}
				else {
					throw new IllegalStateException("Unknown customer contract bonus type [" + customerContractBonusType + "]!");
				}

				bonus = aCustomerContractConditionCarModelBonusEO.getBonus();
				actionBonus = aCustomerContractConditionCarModelBonusEO.getActionBonus();
			}

			if (aCustomerContractAdvertisingSubsidyIdentMap != null) {
				advertisingSubsidyMap = aCustomerContractAdvertisingSubsidyIdentMap.entrySet()
						.stream()
						.collect(Collectors.toMap(Map.Entry::getValue, e -> e.getKey().getAdvertisingSubsidy()));
			}
			else {
				advertisingSubsidyMap = currentAdvertisingSubsidyMap;
			}

		}
		else {
			carCount = aCustomerContractCarModelBonusEO.getCarCount();

			bonus = aCustomerContractCarModelBonusEO.getBonus();
			bonusComment = aCustomerContractCarModelBonusEO.getBonusComment();
			volumeBonus = aCustomerContractCarModelBonusEO.getVolumeBonus();
			actionBonus = aCustomerContractCarModelBonusEO.getActionBonus();
			if (aCustomerContractCarModelBonusEO.getActionCode() != null) {
				actionCode = aCustomerContractCarModelBonusEO.getActionCode();
			}

			if (aCustomerContractAdvertisingSubsidyDataITO != null) {
				advertisingSubsidy = currentAdvertisingSubsidy;
				advertisingSubsidyMap = currentAdvertisingSubsidyMap;
			}
			else {

				advertisingSubsidy = aCustomerContractCarModelBonusEO.getAdvertisingSubsidy();

				Collection<BCcCustomerContractCarModelBonusAdvertisingSubsidyEO> customerContractCarModelBonusAdvertisingSubsidyCollection = aCustomerContractCarModelBonusEO.getCustomerContractCarModelBonusAdvertisingSubsidyCollection();
				if (customerContractCarModelBonusAdvertisingSubsidyCollection.isEmpty()) {
					advertisingSubsidyMap = null;
				}
				else {
					advertisingSubsidyMap = new HashMap<>(customerContractCarModelBonusAdvertisingSubsidyCollection.size());
					for (BCcCustomerContractCarModelBonusAdvertisingSubsidyEO customerContractCarModelBonusAdvertisingSubsidyEO : customerContractCarModelBonusAdvertisingSubsidyCollection) {
						BCcCustomerContractAdvertisingSubsidyEO customerContractAdvertisingSubsidyEO = customerContractCarModelBonusAdvertisingSubsidyEO.getCustomerContractAdvertisingSubsidy();

						String advertisingSubsidyIdent = aCustomerContractAdvertisingSubsidyIdentMap.get(customerContractAdvertisingSubsidyEO);
						if (advertisingSubsidyIdent == null) {
							throw new IllegalStateException("The advertising subsidy identification was not found the item ["
									+ customerContractAdvertisingSubsidyEO.getCustomerContractAdvertisingSubsidyId() + "]!");
						}
						advertisingSubsidyMap.put(advertisingSubsidyIdent, customerContractCarModelBonusAdvertisingSubsidyEO.getAdvertisingSubsidy());
					}
				}
			}
		}

		BCnPermissionLevel discountModificationPermissionLevel = aDiscountModificationPermissionLevel;
		if (BCnPermissionLevel.CENSORED.equals(aDiscountModificationPermissionLevel)) {
			aCustomerContractCarModelBonusOTO.setDiscount(null);
			discountModificationPermissionLevel = BCnPermissionLevel.DISABLED;
		}
		BCnPermissionLevel bonusModificationPermissionLevel = aBonusModificationPermissionLevel;
		if (BCnPermissionLevel.CENSORED.equals(aBonusModificationPermissionLevel)) {
			bonus = null;
			bonusModificationPermissionLevel = BCnPermissionLevel.DISABLED;
		}

		BCnPermissionLevel carModelRemovalPermissionLevel = resolveCarModelRemovalPermissionLevel(
				aCarModelDeletionPermissionLevel,
				aAssignedCarModelRemovalPermissionLevel);

		BCcCarModelEO carModelEO = aCustomerContractConditionCarModelEO.getCarModel();

		String carModelNameTooltip = resolveCarModelNameTooltip(carModelEO);

		aCustomerContractCarModelBonusOTO.setCarCount(carCount);
		aCustomerContractCarModelBonusOTO.setBonus(bonus);
		aCustomerContractCarModelBonusOTO.setVolumeBonus(volumeBonus);
		aCustomerContractCarModelBonusOTO.setActionBonus(actionBonus);
		aCustomerContractCarModelBonusOTO.setBonusComment(bonusComment);
		aCustomerContractCarModelBonusOTO.setAdvertisingSubsidy(advertisingSubsidy);
		aCustomerContractCarModelBonusOTO.setAdvertisingSubsidyMap(advertisingSubsidyMap);
		aCustomerContractCarModelBonusOTO.setActionCode(actionCode);
		aCustomerContractCarModelBonusOTO.setCarModelNameTooltip(carModelNameTooltip);
		aCustomerContractCarModelBonusOTO.setCarBonusApplicationApplied(aCarBonusApplicationApplied);
		aCustomerContractCarModelBonusOTO.setCarCountRequired(aCarCountRequired);

		aCustomerContractCarModelBonusOTO.setCarModelModificationPermissionLevel(aCarModelModificationPermissionLevel);
		aCustomerContractCarModelBonusOTO.setCarModelRemovalPermissionLevel(carModelRemovalPermissionLevel);
		aCustomerContractCarModelBonusOTO.setCarModelAffectedLcdvCodesReportGenerationPermissionLevel(
				aCarModelAffectedLcdvCodesReportGenerationPermissionLevel);

		aCustomerContractCarModelBonusOTO.setCarModelCommentModificationPermissionLevel(aCarModelCommentModificationPermissionLevel);
		aCustomerContractCarModelBonusOTO.setCarCountModificationPermissionLevel(aCarCountModificationPermissionLevel);
		aCustomerContractCarModelBonusOTO.setDiscountModificationPermissionLevel(discountModificationPermissionLevel);
		aCustomerContractCarModelBonusOTO.setBonusModificationPermissionLevel(bonusModificationPermissionLevel);
		aCustomerContractCarModelBonusOTO.setVolumeBonusModificationPermissionLevel(aVolumeBonusModificationPermissionLevel);
		aCustomerContractCarModelBonusOTO.setActionBonusModificationPermissionLevel(aActionBonusModificationPermissionLevel);
		aCustomerContractCarModelBonusOTO.setBonusCommentModificationPermissionLevel(aBonusCommentModificationPermissionLevel);
		aCustomerContractCarModelBonusOTO.setAdvertisingSubsidyModificationPermissionLevel(aAdvertisingSubsidyModificationPermissionLevel);
		aCustomerContractCarModelBonusOTO.setAdvertisingSubsidyStepsModificationPermissionLevel(aAdvertisingSubsidyModificationPermissionLevel);
		aCustomerContractCarModelBonusOTO.setOriginalAdvertisingSubsidyModificationPermissionLevel(
				aAdvertisingSubsidyModificationPermissionLevel);
		aCustomerContractCarModelBonusOTO.setActionCodeModificationPermissionLevel(aActionCodeModificationPermissionLevel);

		return aCustomerContractCarModelBonusOTO;
	}

	private String resolveCarModelNameTooltip(BCcCarModelEO aCarModelEO) {

		String carModelName = aCarModelEO.getCarModelName();

		if (StringUtils.isNotEmpty(aCarModelEO.getLcdvCode())) {
			return aCarModelEO.getLcdvCode() + " " + carModelName;
		}

		Collection<BCcCarModelAttributeEO> carModelAttributeCollection = aCarModelEO.getCarModelAttributeCollection();

		if (carModelAttributeCollection.isEmpty()) {
			return carModelName;
		}

		StringBuffer sb = new StringBuffer(carModelName);

		carModelAttributeCollection
				.stream()
				.collect(Collectors.groupingBy(
						BCcCarModelAttributeEO::getAttributeType))
				.entrySet()
				.stream()
				.sorted(Map.Entry.comparingByKey())
				.forEach(aEntry -> {

					sb.append("\n").append(BCsLocalizator.getText(aEntry.getKey().getLocalizationKey())).append(": ");

					List<BCcCarModelAttributeEO> carModelAttributeList = aEntry.getValue();
					List<String> valueList = carModelAttributeList.stream().map(BCcCarModelAttributeEO::getValue).collect(Collectors.toList());
					boolean included = carModelAttributeList.get(0).isIncluded();

					sb.append(StringUtils.join(valueList, ", "));

					sb.append(" (").append(included
							? BCsLocalizator.getText(BCrgPSAFSBundle.CUSTOMERCONTRACT_FACADE_CARMODELATTRIBUTEASSIGNEMNTTYPE_INC)
							: BCsLocalizator.getText(BCrgPSAFSBundle.CUSTOMERCONTRACT_FACADE_CARMODELATTRIBUTEASSIGNEMNTTYPE_EXC)).append(")");

				});
		return sb.toString();
	}

	/**
	 * Fills {@link BCiCustomerContractCarModelBonusOTO}
	 *
	 * @param aCustomerContractCarModelBonusReportDataOTO TO to fill
	 * @param aCustomerContractConditionCarModelEO Source data
	 * @param aCustomerContractCarModelBonusEO Source data
	 * @param aCustomerContractConditionCarModelBonusEO Source data
	 * @param aCustomerContractAdvertisingSubsidyIdentMap The map with advertising subsidy
	 * 		identifications
	 * @param aSourceCustomerContractCarModelBonusITO Source data
	 * @param aCustomerContractAdvertisingSubsidyDataITO The current customer contract advertising
	 * 		subsidy data
	 * @param aCarBonusApplicationApplied Indicates whether the car bonus application has been applied
	 * @param aCarCountRequired Indicates whether the car count is required or not
	 * @param aDiscountValue discount value
	 * @param aCarModelModificationPermissionLevel Security flag
	 * @param aCarModelDeletionPermissionLevel Security flag
	 * @param aAssignedCarModelRemovalPermissionLevel Security flag
	 * @param aCarModelAffectedLcdvCodesReportGenerationPermissionLevel Security flag
	 * @param aCarModelCommentModificationPermissionLevel Security flag
	 * @param aCarCountModificationPermissionLevel Security flag
	 * @param aDiscountModificationPermissionLevel Security flag
	 * @param aBonusModificationPermissionLevel Security flag
	 * @param aVolumeBonusModificationPermissionLevel Security flag
	 * @param aActionBonusModificationPermissionLevel Security flag
	 * @param aBonusCommentModificationPermissionLevel Security flag
	 * @param aAdvertisingSubsidyModificationPermissionLevel Security flag
	 * @param aActionCodeModificationPermissionLevel Security flag
	 * @return Filled TO
	 */
	public BCigdCustomerContractCarModelBonusReportDataOTO fillCustomerContractCarModelBonusReportDataOTO(
			BCigdCustomerContractCarModelBonusReportDataOTO aCustomerContractCarModelBonusReportDataOTO,
			BCcCustomerContractConditionCarModelEO aCustomerContractConditionCarModelEO,
			BCcCustomerContractCarModelBonusEO aCustomerContractCarModelBonusEO,
			BCcCustomerContractConditionCarModelBonusEO aCustomerContractConditionCarModelBonusEO,
			Map<BCcCustomerContractAdvertisingSubsidyEO, String> aCustomerContractAdvertisingSubsidyIdentMap,
			BCiCustomerContractCarModelBonusITO aSourceCustomerContractCarModelBonusITO,
			BCiCustomerContractAdvertisingSubsidyDataITO aCustomerContractAdvertisingSubsidyDataITO,
			boolean aCarBonusApplicationApplied,
			boolean aCarCountRequired,
			String aDiscountValue,
			BCnPermissionLevel aCarModelModificationPermissionLevel,
			BCnPermissionLevel aCarModelDeletionPermissionLevel,
			BCnPermissionLevel aAssignedCarModelRemovalPermissionLevel,
			BCnPermissionLevel aCarModelAffectedLcdvCodesReportGenerationPermissionLevel,
			BCnPermissionLevel aCarModelCommentModificationPermissionLevel,
			BCnPermissionLevel aCarCountModificationPermissionLevel,
			BCnPermissionLevel aDiscountModificationPermissionLevel,
			BCnPermissionLevel aBonusModificationPermissionLevel,
			BCnPermissionLevel aVolumeBonusModificationPermissionLevel,
			BCnPermissionLevel aActionBonusModificationPermissionLevel,
			BCnPermissionLevel aBonusCommentModificationPermissionLevel,
			BCnPermissionLevel aAdvertisingSubsidyModificationPermissionLevel,
			BCnPermissionLevel aActionCodeModificationPermissionLevel) {

		fillCustomerContractCarModelBonusOTO(
				aCustomerContractCarModelBonusReportDataOTO,
				aCustomerContractConditionCarModelEO,
				aCustomerContractCarModelBonusEO,
				aCustomerContractConditionCarModelBonusEO,
				aCustomerContractAdvertisingSubsidyIdentMap,
				aSourceCustomerContractCarModelBonusITO,
				aCustomerContractAdvertisingSubsidyDataITO,
				aCarBonusApplicationApplied,
				aCarCountRequired,
				aCarModelModificationPermissionLevel,
				aCarModelDeletionPermissionLevel,
				aAssignedCarModelRemovalPermissionLevel,
				aCarModelAffectedLcdvCodesReportGenerationPermissionLevel,
				aCarModelCommentModificationPermissionLevel,
				aCarCountModificationPermissionLevel,
				aDiscountModificationPermissionLevel,
				aBonusModificationPermissionLevel,
				aVolumeBonusModificationPermissionLevel,
				aActionBonusModificationPermissionLevel,
				aBonusCommentModificationPermissionLevel,
				aAdvertisingSubsidyModificationPermissionLevel,
				aActionCodeModificationPermissionLevel);

		aCustomerContractCarModelBonusReportDataOTO.setDiscountValue(resolveContractReportDiscountValue(
				aDiscountValue,
				aCustomerContractCarModelBonusReportDataOTO.getDiscount()));

		return aCustomerContractCarModelBonusReportDataOTO;

	}

	private String resolveContractReportDiscountValue(String aDiscountString, BigDecimal aDiscountNumber) {
		if (aDiscountString != null) {
			return aDiscountString;
		}
		if (aDiscountNumber == null) {
			return null;
		}

		return BCsFormatUtils.formatNumber(aDiscountNumber, "#0.00#", LocaleContextHolder.getLocale());
	}

	/**
	 * Fills {@link BCiCustomerContractCarModelBonusOTO}
	 *
	 * @param aCustomerContractCarModelBonusOTO TO to fill
	 * @param aCarCount count of car
	 * @param aDiscount discount
	 * @param aBonus bonus
	 * @param aCarModelComment comment for car model
	 * @param aBonusComment comment for bonus
	 * @return Filled TO
	 */
	public BCigdCustomerContractCarModelBonusOTO fillAssumedCustomerContractCarModelBonusOTO(
			BCigdCustomerContractCarModelBonusOTO aCustomerContractCarModelBonusOTO,
			Integer aCarCount,
			BigDecimal aDiscount,
			BigDecimal aBonus,
			String aCarModelComment,
			String aBonusComment) {

		aCustomerContractCarModelBonusOTO.setCarCount(aCarCount);
		aCustomerContractCarModelBonusOTO.setDiscount(aDiscount);
		aCustomerContractCarModelBonusOTO.setBonus(aBonus);
		aCustomerContractCarModelBonusOTO.setCarModelComment(aCarModelComment);
		aCustomerContractCarModelBonusOTO.setBonusComment(aBonusComment);

		return aCustomerContractCarModelBonusOTO;
	}

	/**
	 * Fills {@link BCiCustomerContractSpecialBonusOTO}
	 *
	 * @param aCustomerContractSpecialBonusOTO TO to fill
	 * @param aCustomerContractConditionSpecialBonusEO Source data
	 * @param aIsUsed <code>true</code> if the special bonus is used ...
	 * @param aCustomerContractSpecialBonusModificationPermissionLevel the permission level
	 * @return Filled TO
	 */
	public BCigdCustomerContractSpecialBonusOTO fillCustomerContractSpecialBonusOTO(
			BCigdCustomerContractSpecialBonusOTO aCustomerContractSpecialBonusOTO,
			BCcCustomerContractConditionSpecialBonusEO aCustomerContractConditionSpecialBonusEO,
			boolean aIsUsed,
			BCnPermissionLevel aCustomerContractSpecialBonusModificationPermissionLevel) {

		String additionalInfo = Boolean.TRUE.equals(aIsUsed) ? aCustomerContractConditionSpecialBonusEO.getSpecialBonusApplicationComment()
				: null;

		fillKeyValueOTO(
				aCustomerContractSpecialBonusOTO,
				aCustomerContractConditionSpecialBonusEO.getCustomerContractConditionSpecialBonusId(),
				aCustomerContractConditionSpecialBonusEO.getActionName());

		aCustomerContractSpecialBonusOTO.setUsed(aIsUsed);
		aCustomerContractSpecialBonusOTO.setAdditionalInfo(additionalInfo);

		aCustomerContractSpecialBonusOTO.setCustomerContractSpecialBonusModificationPermissionLevel(
				aCustomerContractSpecialBonusModificationPermissionLevel);

		return aCustomerContractSpecialBonusOTO;
	}

	/**
	 * Fills {@link BCiCustomerContractBonusOTO}
	 *
	 * @param aCustomerContractBonusOTO TO to fill
	 * @param aSessionUser Session user
	 * @param aCustomerContractEO Customer contract EO
	 * @param aCustomerContractPeriodEO Customer contract period EO
	 * @param aCustomerContractConditionEO Customer contract condition EO
	 * @param aCarModelBonusList the list of the car model bonus
	 * @param aCustomerContractSpecialBonusList the list of customer contract special bonuses
	 * @param aTotalPaidApplicationCount The total number of applications
	 * @param aViewCarBonusApplicationListPermissionLevel The permission level
	 * @param aViewCustomerContractSpecialBonusListPermissionLevel The permission level
	 * @param aCustomerContractSpecialBonusListModificationPermissionLevel The permission level
	 * @param aAffectedLcdvCodesReportGenerationSupported The flag indicating whether the affected LCDV codes report generation is supported
	 * @param aVolumeBonusSupported The flag indicating whether the volume bonus is supported
	 * @param aActionBonusSupported The flag indicating whether the action bonus is supported
	 * @param aBonusCommentSupported The flag indicating whether the bonus comment is supported
	 * @param aAdvertisingSubsidySupported The flag indicating whether the advertising subsidy is
	 * 		supported
	 * @param aActionCodeSupported The flag indicating whether the action code is supported
	 * @param aAvailableCustomerContractPeriodList List of available customer contract periods
	 * @param aMinimalNewContractPeriodDate It indicates the minimal start date of the new period
	 * @param aRecommendedNewContractPeriodDate It indicates the recommended start date of the new
	 * 		period
	 * @param aLastCarBonusApplicationSalesContractDate the sales contract date of the last car bonus
	 * 		application
	 * @param aNewContractPeriodDate Indicates that the start date for the new contract period
	 * @param aPreferCustomerContractCondition Indicates whether customer contract condition is
	 * 		preferred
	 * @param aIsCustomerContractPeriodSplit Indicates whether the customer contract period has been
	 * 		split
	 * @return Filled TO
	 */
	public BCigdCustomerContractBonusOTO fillCustomerContractBonusOTO(
			BCigdCustomerContractBonusOTO aCustomerContractBonusOTO,
			BCiSessionUser aSessionUser,
			BCcCustomerContractEO aCustomerContractEO,
			BCcCustomerContractPeriodEO aCustomerContractPeriodEO,
			BCcCustomerContractConditionEO aCustomerContractConditionEO,
			List<BCiCustomerContractCarModelBonusOTO> aCarModelBonusList,
			List<BCiCustomerContractSpecialBonusOTO> aCustomerContractSpecialBonusList,
			Integer aTotalPaidApplicationCount,
			BCnPermissionLevel aViewCarBonusApplicationListPermissionLevel,
			BCnPermissionLevel aViewCustomerContractSpecialBonusListPermissionLevel,
			BCnPermissionLevel aCustomerContractSpecialBonusListModificationPermissionLevel,
			boolean aAffectedLcdvCodesReportGenerationSupported,
			boolean aVolumeBonusSupported,
			boolean aActionBonusSupported,
			boolean aBonusCommentSupported,
			boolean aAdvertisingSubsidySupported,
			boolean aActionCodeSupported,
			List<BCiCustomerContractPeriodOTO> aAvailableCustomerContractPeriodList,
			Date aMinimalNewContractPeriodDate,
			Date aRecommendedNewContractPeriodDate,
			Date aLastCarBonusApplicationSalesContractDate,
			Date aNewContractPeriodDate,
			boolean aPreferCustomerContractCondition,
			boolean aIsCustomerContractPeriodSplit) {

		BCiCustomerContractPeriodOTO selectedCustomerContractPeriodOTO;
		BCcCustomerContractPeriodEO selectedCustomerContractPeriodEO;

		if (aCustomerContractEO == null) {
			selectedCustomerContractPeriodOTO = null;

			if (!aAvailableCustomerContractPeriodList.isEmpty()) {
				selectedCustomerContractPeriodOTO = aAvailableCustomerContractPeriodList.get(0);
			}

			selectedCustomerContractPeriodEO = null;

			if (aCustomerContractPeriodEO != null) {
				throw new IllegalArgumentException(
						"The selected customer contract period is defined but the list of available contract period is empty!");
			}
			if (aAvailableCustomerContractPeriodList.size() > 1) {
				throw new IllegalArgumentException(
						"The available customer contract periods for new customer contract can't contain more than one record!");
			}
		}
		else {

			selectedCustomerContractPeriodEO = null;
			selectedCustomerContractPeriodOTO = null;

			BCcDataId customerContractPeriodId = aCustomerContractPeriodEO == null ? null
					: aCustomerContractPeriodEO.getCustomerContractPeriodId();

			for (BCiCustomerContractPeriodOTO customerContractPeriodOTO : aAvailableCustomerContractPeriodList) {

				if ((selectedCustomerContractPeriodOTO == null)
						|| (BCsObjectUtils.objectsEqual(customerContractPeriodOTO.getId(), customerContractPeriodId))) {

					Collection<BCcCustomerContractPeriodEO> customerContractPeriodCollection = aCustomerContractEO.getCustomerContractPeriodCollection();
					for (BCcCustomerContractPeriodEO customerContractPeriodEO : customerContractPeriodCollection) {
						if (BCsObjectUtils.objectsEqual(customerContractPeriodEO.getCustomerContractPeriodId(), customerContractPeriodOTO.getId())) {
							selectedCustomerContractPeriodEO = customerContractPeriodEO;
							break;
						}
					}

					selectedCustomerContractPeriodOTO = customerContractPeriodOTO;
				}

			}

			if ((aCustomerContractPeriodEO != null)
					&& (!BCsObjectUtils.objectsEqual(aCustomerContractPeriodEO, selectedCustomerContractPeriodEO))) {
				throw new IllegalArgumentException(
						"The selected customer contract period is defined it doesn't exist among the available contract periods!");
			}
		}

		BCcCustomerContractConditionEO customerContractConditionEO;
		if ((selectedCustomerContractPeriodEO != null) && (!aPreferCustomerContractCondition)) {
			customerContractConditionEO = selectedCustomerContractPeriodEO.getCustomerContractCondition();
		}
		else {
			customerContractConditionEO = aCustomerContractConditionEO;
		}

		if ((aCustomerContractConditionEO != null) && (!BCsObjectUtils.objectsEqual(
				customerContractConditionEO,
				aCustomerContractConditionEO))) {
			throw new IllegalArgumentException("Invalid customer contract condition!");
		}

		Integer totalCarCount = null;
		for (BCiCustomerContractCarModelBonusOTO customerContractCarModelBonusOTO : aCarModelBonusList) {
			totalCarCount = BCsCommonUtils.sumIntegers(totalCarCount, customerContractCarModelBonusOTO.getCarCount());
		}

		BCcDataId lastContractPeriodCustomerContractConditionId;
		if (aCustomerContractEO == null || (aPreferCustomerContractCondition && !aIsCustomerContractPeriodSplit)) {
			lastContractPeriodCustomerContractConditionId = customerContractConditionEO == null ? null
					: customerContractConditionEO.getCustomerContractConditionId();
		}
		else {
			BCcCustomerContractPeriodEO lastCustomerContractPeriodEO = aCustomerContractEO.getLastCustomerContractPeriod();
			BCcCustomerContractConditionEO lastCustomerContractConditionEO = lastCustomerContractPeriodEO == null ? null
					: lastCustomerContractPeriodEO.getCustomerContractCondition();
			lastContractPeriodCustomerContractConditionId = lastCustomerContractConditionEO == null ? null
					: lastCustomerContractConditionEO.getCustomerContractConditionId();
		}

		aCustomerContractBonusOTO.setContractPeriod(selectedCustomerContractPeriodOTO);
		aCustomerContractBonusOTO.setLastContractPeriodCustomerContractConditionId(lastContractPeriodCustomerContractConditionId);
		aCustomerContractBonusOTO.setCustomerContractConditionId(customerContractConditionEO == null ? null
				: customerContractConditionEO.getCustomerContractConditionId());

		aCustomerContractBonusOTO.setCarModelBonusList(aCarModelBonusList);
		aCustomerContractBonusOTO.setCustomerContractSpecialBonusList(aCustomerContractSpecialBonusList);
		aCustomerContractBonusOTO.setTotalCarCount(totalCarCount);
		aCustomerContractBonusOTO.setTotalPaidApplicationCount(aTotalPaidApplicationCount);

		aCustomerContractBonusOTO.setViewCarBonusApplicationListPermissionLevel(aViewCarBonusApplicationListPermissionLevel);
		aCustomerContractBonusOTO.setViewCustomerContractSpecialBonusListPermissionLevel(aViewCustomerContractSpecialBonusListPermissionLevel);
		aCustomerContractBonusOTO.setCustomerContractSpecialBonusListModificationPermissionLevel(
				aCustomerContractSpecialBonusListModificationPermissionLevel);

		aCustomerContractBonusOTO.setAffectedLcdvCodesReportGenerationSupported(aAffectedLcdvCodesReportGenerationSupported);
		aCustomerContractBonusOTO.setVolumeBonusSupported(aVolumeBonusSupported);
		aCustomerContractBonusOTO.setActionBonusSupported(aActionBonusSupported);
		aCustomerContractBonusOTO.setBonusCommentSupported(aBonusCommentSupported);
		aCustomerContractBonusOTO.setAdvertisingSubsidySupported(aAdvertisingSubsidySupported);
		aCustomerContractBonusOTO.setActionCodeSupported(aActionCodeSupported);

		aCustomerContractBonusOTO.setAvailableContractPeriodList(aAvailableCustomerContractPeriodList);

		Date maximalNewContractPeriodDate;

		if (selectedCustomerContractPeriodEO != null && aMinimalNewContractPeriodDate != null) {
			maximalNewContractPeriodDate = selectedCustomerContractPeriodEO.getValidUntil();
		}
		else {
			maximalNewContractPeriodDate = null;
		}

		aCustomerContractBonusOTO.setMinimalNewContractPeriodDate(aMinimalNewContractPeriodDate);
		aCustomerContractBonusOTO.setMaximalNewContractPeriodDate(maximalNewContractPeriodDate);
		aCustomerContractBonusOTO.setRecommendedNewContractPeriodDate(aRecommendedNewContractPeriodDate);
		aCustomerContractBonusOTO.setLastCarBonusApplicationSalesContractDate(aLastCarBonusApplicationSalesContractDate);
		aCustomerContractBonusOTO.setNewContractPeriodStartDate(aNewContractPeriodDate);

		return aCustomerContractBonusOTO;
	}

	/**
	 * Fills {@link BCiCustomerContractBonusOTO}
	 *
	 * @param aOriginalCustomerContractBonusOTO Original TO
	 * @param aAssumedCarModelBonusList List of the assumed car model bonus
	 * @return Filled TO
	 */
	public BCigdCustomerContractBonusOTO fillAssumedCustomerContractBonusOTO(
			BCiCustomerContractBonusOTO aOriginalCustomerContractBonusOTO,
			List<BCiCustomerContractCarModelBonusOTO> aAssumedCarModelBonusList) {

		BCcgdCustomerContractBonusOTO customerContractBonusOTO = BCsBeanUtils.copyObjectProperties(
				BCcgdCustomerContractBonusOTO.class,
				aOriginalCustomerContractBonusOTO);

		customerContractBonusOTO.setCarModelBonusList(aAssumedCarModelBonusList);

		return customerContractBonusOTO;
	}

	/**
	 * Fills {@link BCiCustomerContractDetailOTO}
	 *
	 * @param aCustomerContractDetailOTO TO to fill
	 * @param aCustomerContractEO Customer contract EO
	 * @param aContractBonusOTO The contract bonus
	 * @param aAdvertisingSubsidyList The list of advertising subsidy steps
	 * @param aCustomerContractModificationPermissionLevel Permission level
	 * @param aCustomerContractDeletionPermissionLevel Permission level
	 * @param aCustomerContractReportGenerationPermissionLevel Permission level
	 * @param aCustomerContractBonusReportGenerationPermissionLevel Permission level
	 * @param aCustomerContractAppendix1ReportGenerationPermissionLevel Permission level
	 * @param aCustomerContractAppendixAReportGenerationPermissionLevel permission level
	 * @param aCustomerContractAppendixBReportGenerationPermissionLevel Permission level
	 * @param aCustomerContractFleetCertificateReportGenerationPermissionLevel Permission level
	 * @param aValidSinceModificationPermissionLevel Permission level
	 * @param aValidUntilModificationPermissionLevel Permission level
	 * @param aContractTypeModificationPermissionLevel Permission level
	 * @param aContractStateModificationPermissionLevel Permission level
	 * @param aContractExtensionTypeModificationPermissionLevel Permission level
	 * @param aResponsibleUserRoleModificationPermissionLevel Permission level
	 * @param aCommentModificationPermissionLevel Permission level
	 * @param aInternalCommentModificationPermissionLevel Permission level
	 * @param aCertificateSubsidiariesFlagModificationPermissionLevel Permission level
	 * @param aCertificateEmployeeFlagModificationPermissionLevel Permission level
	 * @param aAppendixAFlagModificationPermissionLevel Permission level
	 * @param aMaximalEmployeeCertificateCountModificationPermissionLevel Permission level
	 * @param aAdvertisingSubsidyDataModificationPermissionLevel Permission level
	 * @param aCustomerContractStateModificationRequired it indicates whether
	 * 		the customer contract state has to be modified after opening the data in edit-mode
	 * @param aAvailableResponsibleUserRoleList The list of available responsible user roles
	 * @param aDefaultResponsibleUserRole The default responsible user role
	 * @param aAvailableContractExtensionTypeList The list of available contract extension types
	 * @param aMaximalCustomerContractDurationInDays The maximal number of days for the customer
	 * 		contract duration
	 * @return Filled TO
	 */
	public BCigdCustomerContractDetailOTO fillCustomerContractDetailOTO(
			BCigdCustomerContractDetailOTO aCustomerContractDetailOTO,
			BCcCustomerContractEO aCustomerContractEO,
			BCiCustomerContractBonusOTO aContractBonusOTO,
			List<BCiCustomerContractAdvertisingSubsidyOTO> aAdvertisingSubsidyList,
			BCnPermissionLevel aCustomerContractModificationPermissionLevel,
			BCnPermissionLevel aCustomerContractDeletionPermissionLevel,
			BCnPermissionLevel aCustomerContractReportGenerationPermissionLevel,
			BCnPermissionLevel aCustomerContractBonusReportGenerationPermissionLevel,
			BCnPermissionLevel aCustomerContractAppendix1ReportGenerationPermissionLevel,
			BCnPermissionLevel aCustomerContractAppendixAReportGenerationPermissionLevel,
			BCnPermissionLevel aCustomerContractAppendixBReportGenerationPermissionLevel,
			BCnPermissionLevel aCustomerContractFleetCertificateReportGenerationPermissionLevel,
			BCnPermissionLevel aValidSinceModificationPermissionLevel,
			BCnPermissionLevel aValidUntilModificationPermissionLevel,
			BCnPermissionLevel aContractTypeModificationPermissionLevel,
			BCnPermissionLevel aContractStateModificationPermissionLevel,
			BCnPermissionLevel aContractExtensionTypeModificationPermissionLevel,
			BCnPermissionLevel aResponsibleUserRoleModificationPermissionLevel,
			BCnPermissionLevel aCommentModificationPermissionLevel,
			BCnPermissionLevel aInternalCommentModificationPermissionLevel,
			BCnPermissionLevel aCertificateSubsidiariesFlagModificationPermissionLevel,
			BCnPermissionLevel aCertificateEmployeeFlagModificationPermissionLevel,
			BCnPermissionLevel aAppendixAFlagModificationPermissionLevel,
			BCnPermissionLevel aMaximalEmployeeCertificateCountModificationPermissionLevel,
			BCnPermissionLevel aAdvertisingSubsidyDataModificationPermissionLevel,
			boolean aCustomerContractStateModificationRequired,
			List<BCnUserRole> aAvailableResponsibleUserRoleList,
			BCnUserRole aDefaultResponsibleUserRole,
			List<BCnCustomerContractExtensionType> aAvailableContractExtensionTypeList,
			Integer aMaximalCustomerContractDurationInDays) {

		fillCustomerContractInfoOTO(aCustomerContractDetailOTO, aCustomerContractEO);

		BCcCustomerEO customerEO = aCustomerContractEO.getCustomer();
		BCcCustomerContractHistoryEO lastCustomerContractHistoryEO = aCustomerContractEO.getLastCustomerContractHistory();
		BCcDealerEO dealerEO = customerEO.getDealer();

		BCnCustomerContractAdvertisingSubsidyType advertisingSubsidyType = aCustomerContractEO.getAdvertisingSubsidyType();
		if (advertisingSubsidyType == null) {
			advertisingSubsidyType = BCnCustomerContractAdvertisingSubsidyType.PERCENTAGE;
		}

		BCnCustomerContractAdvertisingSubsidyAssignmentType advertisingSubsidyAssignmentType;
		if (!aAdvertisingSubsidyList.isEmpty()) {
			advertisingSubsidyAssignmentType = BCnCustomerContractAdvertisingSubsidyAssignmentType.APPLICATION_DEPENDENT_STEPS;
		}
		else if (aCustomerContractEO.getGlobalAdvertisingSubsidy() == null) {
			advertisingSubsidyAssignmentType = BCnCustomerContractAdvertisingSubsidyAssignmentType.SINGLE_CAR_MODEL;
		}
		else {
			advertisingSubsidyAssignmentType = BCnCustomerContractAdvertisingSubsidyAssignmentType.ALL_CAR_MODELS;
		}

		BCiCustomerContractStateOTO customerContractStateOTO = fillCustomerContractStateOTO(
				new BCcgdCustomerContractStateOTO(),
				lastCustomerContractHistoryEO.getContractState(),
				aAvailableResponsibleUserRoleList,
				aDefaultResponsibleUserRole);

		int generatedEmployeeCertificateCount = aCustomerContractEO.getCustomerContractEmployeeCertificateCollection().size();

		aCustomerContractDetailOTO.setDealerId(dealerEO.getDealerId());
		aCustomerContractDetailOTO.setCustomerId(customerEO.getCustomerId());
		aCustomerContractDetailOTO.setCustomerKamSalesAreaId(customerEO.getFinalKamSalesAreaId());
		aCustomerContractDetailOTO.setCustomerCareType(customerEO.getCustomerCareType());
		aCustomerContractDetailOTO.setBusinessCustomerNumber(customerEO.getBusinessCustomerNumber());
		aCustomerContractDetailOTO.setCustomerContractState(customerContractStateOTO);
		aCustomerContractDetailOTO.setCustomerContractStateModificationRequired(aCustomerContractStateModificationRequired);
		aCustomerContractDetailOTO.setComment(aCustomerContractEO.getComment());
		aCustomerContractDetailOTO.setInternalComment(aCustomerContractEO.getInternalComment());
		aCustomerContractDetailOTO.setCertificateSubsidiaries(aCustomerContractEO.isCertificateSubsidiaries());
		aCustomerContractDetailOTO.setCertificateEmployee(aCustomerContractEO.isCertificateEmployee());
		aCustomerContractDetailOTO.setAppendixA(aCustomerContractEO.isAppendixA());
		aCustomerContractDetailOTO.setMaximalEmployeeCertificateCount(aCustomerContractEO.getMaxEmployeeCertificates());
		aCustomerContractDetailOTO.setGeneratedEmployeeCertificateCount(generatedEmployeeCertificateCount);

		aCustomerContractDetailOTO.setAdvertisingSubsidy(aCustomerContractEO.isAdvertisingSubsidySupported());
		aCustomerContractDetailOTO.setAdvertisingSubsidyType(advertisingSubsidyType);
		aCustomerContractDetailOTO.setDealerNumberForCustomer(aCustomerContractEO.getDealerNumberForCustomer());
		aCustomerContractDetailOTO.setAdvertisingSubsidyAssignmentType(advertisingSubsidyAssignmentType);
		aCustomerContractDetailOTO.setGlobalAdvertisingSubsidy(aCustomerContractEO.getGlobalAdvertisingSubsidy());
		aCustomerContractDetailOTO.setAdvertisingSubsidyList(aAdvertisingSubsidyList);
		aCustomerContractDetailOTO.setContractBonus(aContractBonusOTO);
		aCustomerContractDetailOTO.setChangeTimestamp(aCustomerContractEO.getChangeTimestamp());

		aCustomerContractDetailOTO.setCustomerContractModificationPermissionLevel(aCustomerContractModificationPermissionLevel);
		aCustomerContractDetailOTO.setCustomerContractDeletionPermissionLevel(aCustomerContractDeletionPermissionLevel);
		aCustomerContractDetailOTO.setCustomerContractReportGenerationPermissionLevel(aCustomerContractReportGenerationPermissionLevel);
		aCustomerContractDetailOTO.setCustomerContractBonusReportGenerationPermissionLevel(aCustomerContractBonusReportGenerationPermissionLevel);
		aCustomerContractDetailOTO.setCustomerContractAppendix1ReportGenerationPermissionLevel(
				aCustomerContractAppendix1ReportGenerationPermissionLevel);
		aCustomerContractDetailOTO.setCustomerContractAppendixAReportGenerationPermissionLevel(
				aCustomerContractAppendixAReportGenerationPermissionLevel);
		aCustomerContractDetailOTO.setCustomerContractAppendixBReportGenerationPermissionLevel(
				aCustomerContractAppendixBReportGenerationPermissionLevel);
		aCustomerContractDetailOTO.setCustomerContractFleetCertificateReportGenerationPermissionLevel(
				aCustomerContractFleetCertificateReportGenerationPermissionLevel);

		aCustomerContractDetailOTO.setValidSinceModificationPermissionLevel(aValidSinceModificationPermissionLevel);
		aCustomerContractDetailOTO.setValidUntilModificationPermissionLevel(aValidUntilModificationPermissionLevel);
		aCustomerContractDetailOTO.setContractTypeModificationPermissionLevel(aContractTypeModificationPermissionLevel);
		aCustomerContractDetailOTO.setContractStateModificationPermissionLevel(aContractStateModificationPermissionLevel);
		aCustomerContractDetailOTO.setContractExtensionTypeModificationPermissionLevel(aContractExtensionTypeModificationPermissionLevel);
		aCustomerContractDetailOTO.setResponsibleUserRoleModificationPermissionLevel(aResponsibleUserRoleModificationPermissionLevel);
		aCustomerContractDetailOTO.setCommentModificationPermissionLevel(aCommentModificationPermissionLevel);
		aCustomerContractDetailOTO.setInternalCommentModificationPermissionLevel(aInternalCommentModificationPermissionLevel);
		aCustomerContractDetailOTO.setCertificateSubsidiariesFlagModificationPermissionLevel(
				aCertificateSubsidiariesFlagModificationPermissionLevel);
		aCustomerContractDetailOTO.setCertificateEmployeeFlagModificationPermissionLevel(aCertificateEmployeeFlagModificationPermissionLevel);
		aCustomerContractDetailOTO.setAppendixAFlagModificationPermissionLevel(aAppendixAFlagModificationPermissionLevel);
		aCustomerContractDetailOTO.setMaximalEmployeeCertificateCountModificationPermissionLevel(
				aMaximalEmployeeCertificateCountModificationPermissionLevel);
		aCustomerContractDetailOTO.setAdvertisingSubsidyDataModificationPermissionLevel(aAdvertisingSubsidyDataModificationPermissionLevel);

		aCustomerContractDetailOTO.setAvailableContractExtensionTypeList(aAvailableContractExtensionTypeList);
		aCustomerContractDetailOTO.setMaximalCustomerContractDurationInDays(aMaximalCustomerContractDurationInDays);

		return aCustomerContractDetailOTO;
	}

	/**
	 * Fills {@link BCiCustomerContractDetailOTO}
	 *
	 * @param aCustomerContractDetailOTO TO to fill
	 * @param aCustomerEO Customer EO
	 * @param aContractBonusOTO The contract bonus
	 * @param aCustomerContractModificationPermissionLevel Permission level
	 * @param aCustomerContractDeletionPermissionLevel Permission level
	 * @param aCustomerContractReportGenerationPermissionLevel Permission level
	 * @param aCustomerContractBonusReportGenerationPermissionLevel Permission level
	 * @param aCustomerContractAppendix1ReportGenerationPermissionLevel Permission level
	 * @param aCustomerContractAppendixAReportGenerationPermissionLevel Permission level
	 * @param aCustomerContractAppendixBReportGenerationPermissionLevel Permission level
	 * @param aCustomerContractFleetCertificateReportGenerationPermissionLevel Permission level
	 * @param aValidSinceModificationPermissionLevel Permission level
	 * @param aValidUntilModificationPermissionLevel Permission level
	 * @param aContractTypeModificationPermissionLevel Permission level
	 * @param aContractStateModificationPermissionLevel Permission level
	 * @param aContractExtensionTypeModificationPermissionLevel Permission level
	 * @param aResponsibleUserRoleModificationPermissionLevel Permission level
	 * @param aCommentModificationPermissionLevel Permission level
	 * @param aInternalCommentModificationPermissionLevel Permission level
	 * @param aCertificateSubsidiariesFlagModificationPermissionLevel Permission level
	 * @param aCertificateEmployeeFlagModificationPermissionLevel Permission level
	 * @param aAppendixAFlagModificationPermissionLevel Permission level
	 * @param aMaximalEmployeeCertificateCountModificationPermissionLevel Permission level
	 * @param aAdvertisingSubsidyDataModificationPermissionLevel Permission level
	 * @param aAvailableContractExtensionTypeList The list of available contract extension types
	 * @param aMaximalCustomerContractDurationInDays The maximal number of days for the customer
	 * 		contract duration
	 * @return Filled TO
	 */
	public BCigdCustomerContractDetailOTO fillCustomerContractDetailOTOForNewCustomerContract(
			BCigdCustomerContractDetailOTO aCustomerContractDetailOTO,
			BCcCustomerEO aCustomerEO,
			BCiCustomerContractBonusOTO aContractBonusOTO,
			BCnPermissionLevel aCustomerContractModificationPermissionLevel,
			BCnPermissionLevel aCustomerContractDeletionPermissionLevel,
			BCnPermissionLevel aCustomerContractReportGenerationPermissionLevel,
			BCnPermissionLevel aCustomerContractBonusReportGenerationPermissionLevel,
			BCnPermissionLevel aCustomerContractAppendix1ReportGenerationPermissionLevel,
			BCnPermissionLevel aCustomerContractAppendixAReportGenerationPermissionLevel,
			BCnPermissionLevel aCustomerContractAppendixBReportGenerationPermissionLevel,
			BCnPermissionLevel aCustomerContractFleetCertificateReportGenerationPermissionLevel,
			BCnPermissionLevel aValidSinceModificationPermissionLevel,
			BCnPermissionLevel aValidUntilModificationPermissionLevel,
			BCnPermissionLevel aContractTypeModificationPermissionLevel,
			BCnPermissionLevel aContractStateModificationPermissionLevel,
			BCnPermissionLevel aContractExtensionTypeModificationPermissionLevel,
			BCnPermissionLevel aResponsibleUserRoleModificationPermissionLevel,
			BCnPermissionLevel aCommentModificationPermissionLevel,
			BCnPermissionLevel aInternalCommentModificationPermissionLevel,
			BCnPermissionLevel aCertificateSubsidiariesFlagModificationPermissionLevel,
			BCnPermissionLevel aCertificateEmployeeFlagModificationPermissionLevel,
			BCnPermissionLevel aAppendixAFlagModificationPermissionLevel,
			BCnPermissionLevel aMaximalEmployeeCertificateCountModificationPermissionLevel,
			BCnPermissionLevel aAdvertisingSubsidyDataModificationPermissionLevel,
			List<BCnCustomerContractExtensionType> aAvailableContractExtensionTypeList,
			Integer aMaximalCustomerContractDurationInDays) {

		fillCustomerContractInfoOTOForNewCustomerContract(aCustomerContractDetailOTO);

		List<BCiCustomerContractAdvertisingSubsidyOTO> advertisingSubsidyList = Collections.emptyList();

		aCustomerContractDetailOTO.setDealerId(aCustomerEO == null ? null : aCustomerEO.getDealer().getDealerId());
		aCustomerContractDetailOTO.setCustomerId(aCustomerEO == null ? null : aCustomerEO.getCustomerId());
		aCustomerContractDetailOTO.setCustomerKamSalesAreaId(aCustomerEO == null ? null : aCustomerEO.getFinalKamSalesAreaId());
		aCustomerContractDetailOTO.setCustomerCareType(aCustomerEO == null ? null : aCustomerEO.getCustomerCareType());
		aCustomerContractDetailOTO.setBusinessCustomerNumber(aCustomerEO == null ? null : aCustomerEO.getBusinessCustomerNumber());
		aCustomerContractDetailOTO.setCustomerContractState(null);
		aCustomerContractDetailOTO.setCustomerContractStateModificationRequired(false);
		aCustomerContractDetailOTO.setComment(null);
		aCustomerContractDetailOTO.setInternalComment(null);
		aCustomerContractDetailOTO.setCertificateSubsidiaries(false);
		aCustomerContractDetailOTO.setCertificateEmployee(false);
		aCustomerContractDetailOTO.setAppendixA(false);
		aCustomerContractDetailOTO.setMaximalEmployeeCertificateCount(null);
		aCustomerContractDetailOTO.setGeneratedEmployeeCertificateCount(null);
		aCustomerContractDetailOTO.setAdvertisingSubsidy(false);
		aCustomerContractDetailOTO.setAdvertisingSubsidyType(null);
		aCustomerContractDetailOTO.setDealerNumberForCustomer(null);
		aCustomerContractDetailOTO.setAdvertisingSubsidyAssignmentType(null);
		aCustomerContractDetailOTO.setGlobalAdvertisingSubsidy(null);
		aCustomerContractDetailOTO.setAdvertisingSubsidyList(advertisingSubsidyList);
		aCustomerContractDetailOTO.setContractBonus(aContractBonusOTO);
		aCustomerContractDetailOTO.setChangeTimestamp(null);

		aCustomerContractDetailOTO.setCustomerContractModificationPermissionLevel(aCustomerContractModificationPermissionLevel);
		aCustomerContractDetailOTO.setCustomerContractDeletionPermissionLevel(aCustomerContractDeletionPermissionLevel);
		aCustomerContractDetailOTO.setCustomerContractReportGenerationPermissionLevel(aCustomerContractReportGenerationPermissionLevel);
		aCustomerContractDetailOTO.setCustomerContractBonusReportGenerationPermissionLevel(aCustomerContractBonusReportGenerationPermissionLevel);
		aCustomerContractDetailOTO.setCustomerContractAppendix1ReportGenerationPermissionLevel(
				aCustomerContractAppendix1ReportGenerationPermissionLevel);
		aCustomerContractDetailOTO.setCustomerContractAppendixAReportGenerationPermissionLevel(
				aCustomerContractAppendixAReportGenerationPermissionLevel);
		aCustomerContractDetailOTO.setCustomerContractAppendixBReportGenerationPermissionLevel(
				aCustomerContractAppendixBReportGenerationPermissionLevel);
		aCustomerContractDetailOTO.setCustomerContractFleetCertificateReportGenerationPermissionLevel(
				aCustomerContractFleetCertificateReportGenerationPermissionLevel);

		aCustomerContractDetailOTO.setValidSinceModificationPermissionLevel(aValidSinceModificationPermissionLevel);
		aCustomerContractDetailOTO.setValidUntilModificationPermissionLevel(aValidUntilModificationPermissionLevel);
		aCustomerContractDetailOTO.setContractTypeModificationPermissionLevel(aContractTypeModificationPermissionLevel);
		aCustomerContractDetailOTO.setContractStateModificationPermissionLevel(aContractStateModificationPermissionLevel);
		aCustomerContractDetailOTO.setContractExtensionTypeModificationPermissionLevel(aContractExtensionTypeModificationPermissionLevel);
		aCustomerContractDetailOTO.setResponsibleUserRoleModificationPermissionLevel(aResponsibleUserRoleModificationPermissionLevel);
		aCustomerContractDetailOTO.setCommentModificationPermissionLevel(aCommentModificationPermissionLevel);
		aCustomerContractDetailOTO.setInternalCommentModificationPermissionLevel(aInternalCommentModificationPermissionLevel);
		aCustomerContractDetailOTO.setCertificateSubsidiariesFlagModificationPermissionLevel(
				aCertificateSubsidiariesFlagModificationPermissionLevel);
		aCustomerContractDetailOTO.setCertificateEmployeeFlagModificationPermissionLevel(aCertificateEmployeeFlagModificationPermissionLevel);
		aCustomerContractDetailOTO.setAppendixAFlagModificationPermissionLevel(aAppendixAFlagModificationPermissionLevel);
		aCustomerContractDetailOTO.setMaximalEmployeeCertificateCountModificationPermissionLevel(
				aMaximalEmployeeCertificateCountModificationPermissionLevel);
		aCustomerContractDetailOTO.setAdvertisingSubsidyDataModificationPermissionLevel(aAdvertisingSubsidyDataModificationPermissionLevel);

		aCustomerContractDetailOTO.setAvailableContractExtensionTypeList(aAvailableContractExtensionTypeList);
		aCustomerContractDetailOTO.setMaximalCustomerContractDurationInDays(aMaximalCustomerContractDurationInDays);

		return aCustomerContractDetailOTO;
	}

	/**
	 * Fills {@link BCiCurrentCustomerContractDetailOTO}
	 *
	 * @param aCurrentCustomerContractDetailOTO TO to fill
	 * @param aCustomerContractEO the customer contract EO
	 * @param aCarModelBonusList the list of car models
	 * @param aCurrentCustomerContractAppendixAReportGenerationPermissionLevel the permission level
	 * @param aCustomerContractEmployeeCertificateCreationPermissionLevel the permission level
	 * @return filled TO
	 */
	public BCigdCurrentCustomerContractDetailOTO fillCurrentCustomerContractDetailOTO(
			BCigdCurrentCustomerContractDetailOTO aCurrentCustomerContractDetailOTO,
			BCcCustomerContractEO aCustomerContractEO,
			List<BCiCustomerContractCarModelBonusInfoOTO> aCarModelBonusList,
			BCnPermissionLevel aCurrentCustomerContractAppendixAReportGenerationPermissionLevel,
			BCnPermissionLevel aCustomerContractEmployeeCertificateCreationPermissionLevel) {

		fillCustomerContractInfoOTO(aCurrentCustomerContractDetailOTO, aCustomerContractEO);

		aCurrentCustomerContractDetailOTO.setCarModelBonusList(aCarModelBonusList);
		aCurrentCustomerContractDetailOTO.setCurrentCustomerContractAppendixAReportGenerationPermissionLevel(
				aCurrentCustomerContractAppendixAReportGenerationPermissionLevel);
		aCurrentCustomerContractDetailOTO.setCustomerContractEmployeeCertificateCreationPermissionLevel(
				aCustomerContractEmployeeCertificateCreationPermissionLevel);

		return aCurrentCustomerContractDetailOTO;
	}

	/**
	 * Fills {@link BCiNewCustomerContractPeriodForModificationOTO}
	 *
	 * @param aNewCustomerContractPeriodForModificationOTO TO to fill
	 * @param aCustomerContractBonusOTO The customer contract bonus OTO
	 * @param aAffectedCustomerContractBonusOTO The affected customer contract bonus OTO
	 * @param aNewCustomerContractPeriodCreated Indicates that the new customer contract period can be
	 * 		created
	 * @param aMessageOTO the additional message for the user
	 * @return Filled TO
	 */
	public BCigdNewCustomerContractPeriodForModificationOTO fillNewCustomerContractPeriodForModificationOTO(
			BCigdNewCustomerContractPeriodForModificationOTO aNewCustomerContractPeriodForModificationOTO,
			BCiCustomerContractBonusOTO aCustomerContractBonusOTO,
			BCiCustomerContractBonusOTO aAffectedCustomerContractBonusOTO,
			boolean aNewCustomerContractPeriodCreated,
			BCiMessageOTO aMessageOTO) {

		aNewCustomerContractPeriodForModificationOTO.setCustomerContractBonus(aCustomerContractBonusOTO);
		aNewCustomerContractPeriodForModificationOTO.setAffectedCustomerContractBonus(aAffectedCustomerContractBonusOTO);
		aNewCustomerContractPeriodForModificationOTO.setNewCustomerContractPeriodCreated(aNewCustomerContractPeriodCreated);
		aNewCustomerContractPeriodForModificationOTO.setMessage(aMessageOTO);

		return aNewCustomerContractPeriodForModificationOTO;
	}

	/**
	 * Fills {@link BCiCustomerContractDataOTO}
	 *
	 * @param aCustomerContractDataOTO TO to fill
	 * @param aCustomerContractOTO Selected customer contract
	 * @param aCustomerContractDetailOTO Customer contract detail
	 * @param aMasterCustomerContractDescription the description from which master customer are the
	 * 		contracts used
	 * @param aMessageOTO an user message
	 * @param aCustomerContractCreationPermissionLevel Permission level
	 * @param aCustomerContractCreationIncludingCustomerModificationPermissionLevel Permission level
	 * @param aAvailableCustomerContractList List of available customer contract list
	 * @return Filled TO
	 */
	public BCigdCustomerContractDataOTO fillCustomerContractDataOTO(
			BCigdCustomerContractDataOTO aCustomerContractDataOTO,
			BCiKeyValueOTO<BCcDataId, String> aCustomerContractOTO,
			BCiCustomerContractDetailOTO aCustomerContractDetailOTO,
			String aMasterCustomerContractDescription,
			BCiMessageOTO aMessageOTO,
			BCnPermissionLevel aCustomerContractCreationPermissionLevel,
			BCnPermissionLevel aCustomerContractCreationIncludingCustomerModificationPermissionLevel,
			List<BCiKeyValueOTO<BCcDataId, String>> aAvailableCustomerContractList) {

		String customerContractTypeName;
		BCnCustomerContractState customerContractState;
		if ((aCustomerContractDetailOTO == null) || (aCustomerContractDetailOTO.getCustomerContractId() == null)) {
			customerContractTypeName = null;
			customerContractState = null;
		}
		else {
			customerContractTypeName = aCustomerContractDetailOTO.getContractType().getText();
			customerContractState = aCustomerContractDetailOTO.getContractState();
		}

		aCustomerContractDataOTO.setCustomerContract(aCustomerContractOTO);
		aCustomerContractDataOTO.setCustomerContractDetail(aCustomerContractDetailOTO);
		aCustomerContractDataOTO.setCustomerContractTypeName(customerContractTypeName);
		aCustomerContractDataOTO.setCustomerContractState(customerContractState);
		aCustomerContractDataOTO.setSlaveCustomer(aMasterCustomerContractDescription != null);
		aCustomerContractDataOTO.setMasterCustomerContractDescription(aMasterCustomerContractDescription);
		aCustomerContractDataOTO.setMessage(aMessageOTO);

		aCustomerContractDataOTO.setCustomerContractCreationPermissionLevel(aCustomerContractCreationPermissionLevel);
		aCustomerContractDataOTO.setCustomerContractCreationIncludingCustomerModificationPermissionLevel(
				aCustomerContractCreationIncludingCustomerModificationPermissionLevel);
		aCustomerContractDataOTO.setCustomerContractModificationPermissionLevel(aCustomerContractDetailOTO == null
				? BCnPermissionLevel.HIDDEN
				: aCustomerContractDetailOTO.getCustomerContractModificationPermissionLevel());
		aCustomerContractDataOTO.setCustomerContractDeletionPermissionLevel(aCustomerContractDetailOTO == null
				? BCnPermissionLevel.HIDDEN
				: aCustomerContractDetailOTO.getCustomerContractDeletionPermissionLevel());

		aCustomerContractDataOTO.setAvailableCustomerContractList(aAvailableCustomerContractList);

		return aCustomerContractDataOTO;
	}

	/**
	 * Fills {@link BCiCustomerContractConditionBonusOTO}
	 *
	 * @param aCustomerContractConditionBonusOTO TO to fill
	 * @return Filled TO
	 */
	public BCigdCustomerContractConditionBonusOTO fillCustomerContractConditionBonusOTO(
			BCigdCustomerContractConditionBonusOTO aCustomerContractConditionBonusOTO) {

		aCustomerContractConditionBonusOTO.setDiscount(null);
		aCustomerContractConditionBonusOTO.setBonus(null);
		aCustomerContractConditionBonusOTO.setActionBonus(null);

		return aCustomerContractConditionBonusOTO;
	}

	/**
	 * Fills {@link BCiCustomerContractConditionBonusOTO}
	 *
	 * @param aCustomerContractConditionBonusOTO TO to fill
	 * @param aCustomerContractConditionCarModelBonusData Source data
	 * @return Filled TO
	 */
	public BCigdCustomerContractConditionBonusOTO fillCustomerContractConditionBonusOTO(
			BCigdCustomerContractConditionBonusOTO aCustomerContractConditionBonusOTO,
			BCiCustomerContractConditionCarModelBonusData aCustomerContractConditionCarModelBonusData) {

		aCustomerContractConditionBonusOTO.setDiscount(aCustomerContractConditionCarModelBonusData.getDependentValue());
		aCustomerContractConditionBonusOTO.setBonus(aCustomerContractConditionCarModelBonusData.getBonus());
		aCustomerContractConditionBonusOTO.setActionBonus(aCustomerContractConditionCarModelBonusData.getActionBonus());

		return aCustomerContractConditionBonusOTO;
	}

	/**
	 * Fills {@link BCiMoreCustomerContractConditionsDataOTO}
	 *
	 * @param aMoreCustomerContractConditionsDataOTO TO to fill
	 * @param aOldCarModelsInPreviousConditions Indicates whether there some old car models in the
	 * 		previous customer contract conditions
	 * @param aAffectedCarModelNameList the list of affected old car models.
	 * @param aRecommendedContractState the new recommended contract state
	 * @return Filled TO
	 */
	public BCigdMoreCustomerContractConditionsDataOTO fillMoreCustomerContractConditionsDataOTO(
			BCigdMoreCustomerContractConditionsDataOTO aMoreCustomerContractConditionsDataOTO,
			boolean aOldCarModelsInPreviousConditions,
			List<String> aAffectedCarModelNameList,
			BCnCustomerContractState aRecommendedContractState) {

		aMoreCustomerContractConditionsDataOTO.setOldCarModelsInPreviousConditions(aOldCarModelsInPreviousConditions);
		aMoreCustomerContractConditionsDataOTO.setAffectedCarModelNameList(aAffectedCarModelNameList);
		aMoreCustomerContractConditionsDataOTO.setRecommendedContractState(aRecommendedContractState);

		return aMoreCustomerContractConditionsDataOTO;
	}

	/**
	 * Fills {@link BCiCustomerContractValidationResultOTO}
	 *
	 * @param aCustomerContractValidationResultOTO TO to fill
	 * @param aSuccess Indicates successful validation
	 * @param aValidationResultType the validation result type
	 * @param aMessage Error/Warning message
	 * @param aCustomerContractBonusReloadNecessary Indicates that the customer contract bonus has to
	 * 		be reloaded
	 * @param aCustomerContractBonusOTO New customer contract bonus (in case of necessary reloading)
	 * 		or <code>null</code>
	 * @param aBusinessCustomerNumberRequired Indicates that the new business customer number has to
	 * 		be entered
	 * @param aMoreCustomerContractConditionsAvailable Indicates whether more contract conditions are
	 * 		available
	 * @param aMoreCustomerContractConditionsDataOTO the additional data for the case when there are
	 * 		more customer contract conditions available
	 * @param aAssumedCustomerContractBonusOTO assumed customer contract bonus
	 * @return Filled TO
	 */
	public BCigdCustomerContractValidationResultOTO fillCustomerContractValidationResultOTO(
			BCigdCustomerContractValidationResultOTO aCustomerContractValidationResultOTO,
			boolean aSuccess,
			BCnCustomerContractValidationResultType aValidationResultType,
			String aMessage,
			boolean aCustomerContractBonusReloadNecessary,
			BCiCustomerContractBonusOTO aCustomerContractBonusOTO,
			boolean aBusinessCustomerNumberRequired,
			boolean aMoreCustomerContractConditionsAvailable,
			BCiMoreCustomerContractConditionsDataOTO aMoreCustomerContractConditionsDataOTO,
			BCiCustomerContractBonusOTO aAssumedCustomerContractBonusOTO) {

		aCustomerContractValidationResultOTO.setSuccess(aSuccess);
		aCustomerContractValidationResultOTO.setValidationResultType(aValidationResultType);
		aCustomerContractValidationResultOTO.setMessage(aMessage);
		aCustomerContractValidationResultOTO.setCustomerContractBonusReloadNecessary(aCustomerContractBonusReloadNecessary);
		aCustomerContractValidationResultOTO.setCustomerContractBonus(aCustomerContractBonusOTO);
		aCustomerContractValidationResultOTO.setBusinessCustomerNumberRequired(aBusinessCustomerNumberRequired);
		aCustomerContractValidationResultOTO.setMoreCustomerContractConditionsAvailable(aMoreCustomerContractConditionsAvailable);
		aCustomerContractValidationResultOTO.setMoreCustomerContractConditionsData(aMoreCustomerContractConditionsDataOTO);
		aCustomerContractValidationResultOTO.setAssumedCustomerContractBonus(aAssumedCustomerContractBonusOTO);

		return aCustomerContractValidationResultOTO;
	}

	/**
	 * Fills {@link BCiCustomerContractReportDataOTO}
	 *
	 * @param aCustomerContractReportDataOTO TO to fill
	 * @param aCustomerContractEO Customer contract data
	 * @param aCurrentUserDisplayName current user display name
	 * @param aCarModelBonusList The list of car model bonus data
	 * @param aCarModelCommentList The list of car model comments
	 * @param aCustomerContractSpecialBonusList The list of special bonus
	 * @param aCustomerContractReportType contract report type
	 * @return Filled TO
	 */
	public BCigdCustomerContractReportDataOTO fillCustomerContractReportDataOTO(
			BCigdCustomerContractReportDataOTO aCustomerContractReportDataOTO,
			BCcCustomerContractEO aCustomerContractEO,
			String aCurrentUserDisplayName,
			List<BCiCustomerContractCarModelBonusReportDataOTO> aCarModelBonusList,
			List<String> aCarModelCommentList,
			List<BCiCustomerContractSpecialBonusOTO> aCustomerContractSpecialBonusList,
			BCnCustomerContractReportType aCustomerContractReportType) {

		BCcCustomerEO customerEO = aCustomerContractEO.getCustomer();
		BCcDealerEO dealerEO = customerEO.getDealer();
		BCcCustomerContractHistoryEO customerContractHistoryEO = aCustomerContractEO.getLastCustomerContractHistory();
		BCcCustomerContractTypeEO contractTypeEO = customerContractHistoryEO.getContractType();

		BCcCustomerContractTypeReportEO customerContractTypeReportEO = contractTypeEO.getCustomerContractTypeReportCollection().stream()
				.filter(e -> BCsObjectUtils.objectsEqual(e.getReportType(), aCustomerContractReportType))
				.findFirst()
				.orElse(null);

		String customerContractTypeAlias =
				customerContractTypeReportEO != null ? customerContractTypeReportEO.getCustomerContractTypeAlias() : null;
		if (customerContractTypeAlias == null) {
			customerContractTypeAlias = contractTypeEO.getCustomerContractTypeName();
		}

		aCustomerContractReportDataOTO.setBusinessCustomerNumber(customerEO.getBusinessCustomerNumber());
		aCustomerContractReportDataOTO.setCustomerName(customerEO.getCustomerName());
		aCustomerContractReportDataOTO.setCustomerStreet(customerEO.getStreet());
		aCustomerContractReportDataOTO.setCustomerStreetNumber(customerEO.getStreetNumber());
		aCustomerContractReportDataOTO.setCustomerCity(customerEO.getCity());
		aCustomerContractReportDataOTO.setCustomerZip(customerEO.getZip());

		aCustomerContractReportDataOTO.setIsMandantDealer(dealerEO.isMandantDealer());
		aCustomerContractReportDataOTO.setDealerNumber(dealerEO.getDealerNumber());
		aCustomerContractReportDataOTO.setDealerName(dealerEO.getDealerName());
		aCustomerContractReportDataOTO.setDealerStreet(dealerEO.getStreet());
		aCustomerContractReportDataOTO.setDealerStreetNumber(dealerEO.getStreetNumber());
		aCustomerContractReportDataOTO.setDealerCity(dealerEO.getCity());
		aCustomerContractReportDataOTO.setDealerZip(dealerEO.getZip());

		aCustomerContractReportDataOTO.setValidSince(aCustomerContractEO.getValidSince());
		aCustomerContractReportDataOTO.setValidUntil(aCustomerContractEO.getValidUntil());
		aCustomerContractReportDataOTO.setCustomerContractTypeCode(contractTypeEO.getCustomerContractTypeCode());
		aCustomerContractReportDataOTO.setCustomerContractTypeName(contractTypeEO.getCustomerContractTypeName());
		aCustomerContractReportDataOTO.setCustomerContractTypeAlias(customerContractTypeAlias);
		aCustomerContractReportDataOTO.setIsCertificateEmployee(aCustomerContractEO.isCertificateEmployee());
		aCustomerContractReportDataOTO.setIsActionBonusSupported(contractTypeEO.isActionBonusSupported());
		aCustomerContractReportDataOTO.setIsActionCodeSupported(contractTypeEO.isActionCodeSupported());
		aCustomerContractReportDataOTO.setCarModelBonusList(aCarModelBonusList);
		aCustomerContractReportDataOTO.setCarModelCommentList(aCarModelCommentList);

		aCustomerContractReportDataOTO.setSpecialBonusList(aCustomerContractSpecialBonusList);

		aCustomerContractReportDataOTO.setCurrentUserDisplayName(aCurrentUserDisplayName);
		aCustomerContractReportDataOTO.setCurrentDate(BCsDateTimeUtils.createCurrentDate());

		return aCustomerContractReportDataOTO;
	}

	/**
	 * Fills {@link BCiCustomerContractAppendix1ReportDataOTO}
	 *
	 * @param aCustomerContractAppendix1ReportDataOTO TO to fill
	 * @param aCustomerContractEO Customer contract data
	 * @param aMainCustomerPersonEO Main customer person
	 * @param aSalesAreaResponsibleKamUserEO Responsible KAM user for the sales area
	 * @param aVehicleSegmentList The list of vehicle segments
	 * @param aTotalVehicleCountOTO The total number of vehicles
	 * @param aCarModelBonusList The list of car model bonus data
	 * @param aCarModelCommentList The list of car model comments
	 * @return Filled TO
	 */
	public BCigdCustomerContractAppendix1ReportDataOTO fillCustomerContractAppendix1ReportDataOTO(
			BCigdCustomerContractAppendix1ReportDataOTO aCustomerContractAppendix1ReportDataOTO,
			BCcCustomerContractEO aCustomerContractEO,
			BCcCustomerPersonEO aMainCustomerPersonEO,
			BCcUserEO aSalesAreaResponsibleKamUserEO,
			List<BCiVehicleSegmentItemOTO> aVehicleSegmentList,
			BCiVehicleSegmentValueOTO aTotalVehicleCountOTO,
			List<BCiCustomerContractCarModelBonusReportDataOTO> aCarModelBonusList,
			List<String> aCarModelCommentList) {

		BCcCustomerEO customerEO = aCustomerContractEO.getCustomer();
		BCcDealerPersonEO responsibleDealerPersonEO = customerEO.getResponsibleDealerPerson();

		BCcDealerEO dealerEO = customerEO.getDealer();

		String mainCustomerPersonName;
		String mainCustomerPersonJobName;
		String mainCustomerPersonPhone;
		if (aMainCustomerPersonEO == null) {
			mainCustomerPersonName = null;
			mainCustomerPersonJobName = null;
			mainCustomerPersonPhone = null;
		}
		else {
			mainCustomerPersonName = BCsCommonUtils.resolveDisplayName(aMainCustomerPersonEO.getFirstName(), aMainCustomerPersonEO.getLastName());
			mainCustomerPersonJobName = aMainCustomerPersonEO.getJobName();
			mainCustomerPersonPhone = aMainCustomerPersonEO.getBusinessPhone();
		}

		String mainDealerPersonName;
		String mainDealerPersonJobName;
		String mainDealerPersonPhone;

		if (responsibleDealerPersonEO != null) {
			mainDealerPersonName = BCsCommonUtils.resolveDisplayName(
					responsibleDealerPersonEO.getFirstName(),
					responsibleDealerPersonEO.getLastName());
			mainDealerPersonJobName = responsibleDealerPersonEO.getJob() == null ? null : responsibleDealerPersonEO.getJob().getJobName();
			mainDealerPersonPhone = responsibleDealerPersonEO.getPhone();
		}
		else {
			if (dealerEO.isMandantDealer() && (aSalesAreaResponsibleKamUserEO != null)) {
				mainDealerPersonName = resolveDisplayName(aSalesAreaResponsibleKamUserEO);
			}
			else {
				mainDealerPersonName = null;
			}
			mainDealerPersonJobName = null;
			mainDealerPersonPhone = null;
		}

		BCcSalesAreaEO finalSalesAreaEO = dealerEO.getFinalSalesArea();

		aCustomerContractAppendix1ReportDataOTO.setBusinessCustomerNumber(customerEO.getBusinessCustomerNumber());
		aCustomerContractAppendix1ReportDataOTO.setCustomerName(customerEO.getCustomerName());
		aCustomerContractAppendix1ReportDataOTO.setCustomerStreet(customerEO.getStreet());
		aCustomerContractAppendix1ReportDataOTO.setCustomerStreetNumber(customerEO.getStreetNumber());
		aCustomerContractAppendix1ReportDataOTO.setCustomerCity(customerEO.getCity());
		aCustomerContractAppendix1ReportDataOTO.setCustomerZip(customerEO.getZip());
		aCustomerContractAppendix1ReportDataOTO.setMainCustomerPersonName(mainCustomerPersonName);
		aCustomerContractAppendix1ReportDataOTO.setMainCustomerPersonJobName(mainCustomerPersonJobName);
		aCustomerContractAppendix1ReportDataOTO.setMainCustomerPersonPhone(mainCustomerPersonPhone);

		aCustomerContractAppendix1ReportDataOTO.setDealerNumber(dealerEO.getDealerNumber());
		aCustomerContractAppendix1ReportDataOTO.setDealerName(dealerEO.getDealerName());
		aCustomerContractAppendix1ReportDataOTO.setSalesAreaName(finalSalesAreaEO == null ? null
				: finalSalesAreaEO.getSalesAreaName());
		aCustomerContractAppendix1ReportDataOTO.setDealerStreet(dealerEO.getStreet());
		aCustomerContractAppendix1ReportDataOTO.setDealerStreetNumber(dealerEO.getStreetNumber());
		aCustomerContractAppendix1ReportDataOTO.setDealerCity(dealerEO.getCity());
		aCustomerContractAppendix1ReportDataOTO.setDealerZip(dealerEO.getZip());
		aCustomerContractAppendix1ReportDataOTO.setMainDealerPersonName(mainDealerPersonName);
		aCustomerContractAppendix1ReportDataOTO.setMainDealerPersonJobName(mainDealerPersonJobName);
		aCustomerContractAppendix1ReportDataOTO.setMainDealerPersonPhone(mainDealerPersonPhone);

		aCustomerContractAppendix1ReportDataOTO.setCustomerBranchName(customerEO.getCustomerBranch() == null ? null
				: customerEO.getCustomerBranch().getCustomerBranchName());
		aCustomerContractAppendix1ReportDataOTO.setEmployeeCount(customerEO.getEmployeeCount());
		aCustomerContractAppendix1ReportDataOTO.setPrivateVehicleLifetime(customerEO.getPrivateVehicleLifetime());
		aCustomerContractAppendix1ReportDataOTO.setAnnualPrivateVehicleMileage(customerEO.getAnnualPrivateVehicleMileage());
		aCustomerContractAppendix1ReportDataOTO.setCommercialVehicleLifetime(customerEO.getCommercialVehicleLifetime());
		aCustomerContractAppendix1ReportDataOTO.setAnnualCommercialVehicleMileage(customerEO.getAnnualCommercialVehicleMileage());
		aCustomerContractAppendix1ReportDataOTO.setFinancingTypeName(customerEO.getFinancingType() == null ? null
				: customerEO.getFinancingType().getFinancingTypeName());
		aCustomerContractAppendix1ReportDataOTO.setFinancingProviderName(customerEO.getFinancingProvider() == null ? null
				: customerEO.getFinancingProvider().getFinancingProviderName());
		aCustomerContractAppendix1ReportDataOTO.setVehicleSegmentList(aVehicleSegmentList);
		aCustomerContractAppendix1ReportDataOTO.setTotalVehicleCount(aTotalVehicleCountOTO.getTotalVehicleCount());
		aCustomerContractAppendix1ReportDataOTO.setMandantVehicleCount(aTotalVehicleCountOTO.getMandantVehicleCount());

		aCustomerContractAppendix1ReportDataOTO.setValidSince(aCustomerContractEO.getValidSince());
		aCustomerContractAppendix1ReportDataOTO.setValidUntil(aCustomerContractEO.getValidUntil());
		aCustomerContractAppendix1ReportDataOTO.setCarModelBonusList(aCarModelBonusList);
		aCustomerContractAppendix1ReportDataOTO.setCarModelCommentList(aCarModelCommentList);

		return aCustomerContractAppendix1ReportDataOTO;
	}

	/**
	 * Fills {@link BCiCustomerContractCarModelAdvertisingSubsidyReportDataOTO}
	 *
	 * @param aCustomerContractCarModelAdvertisingSubsidyReportDataOTO TO to fill
	 * @param aCarModelName the car model name
	 * @param aAdvertisingSubsidy the advertising subsidy
	 * @return Filled TO
	 */
	public BCigdCustomerContractCarModelAdvertisingSubsidyReportDataOTO fillCustomerContractCarModelAdvertisingSubsidyReportDataOTO(
			BCigdCustomerContractCarModelAdvertisingSubsidyReportDataOTO aCustomerContractCarModelAdvertisingSubsidyReportDataOTO,
			String aCarModelName,
			BigDecimal aAdvertisingSubsidy) {

		aCustomerContractCarModelAdvertisingSubsidyReportDataOTO.setCarModelName(aCarModelName);
		aCustomerContractCarModelAdvertisingSubsidyReportDataOTO.setAdvertisingSubsidy(aAdvertisingSubsidy);

		return aCustomerContractCarModelAdvertisingSubsidyReportDataOTO;
	}

	/**
	 * Fills {@link BCiCustomerContractAdvertisingSubsidyReportDataOTO}
	 *
	 * @param aCustomerContractAdvertisingSubsidyReportDataOTO TO to fill
	 * @param aCustomerContractAdvertisingSubsidyEO the source data
	 * @param aCarModelList the list of car models
	 * @return Filled TO
	 */
	public BCigdCustomerContractAdvertisingSubsidyReportDataOTO fillCustomerContractAdvertisingSubsidyReportDataOTO(
			BCigdCustomerContractAdvertisingSubsidyReportDataOTO aCustomerContractAdvertisingSubsidyReportDataOTO,
			BCcCustomerContractAdvertisingSubsidyEO aCustomerContractAdvertisingSubsidyEO,
			List<BCiCustomerContractCarModelAdvertisingSubsidyReportDataOTO> aCarModelList) {

		aCustomerContractAdvertisingSubsidyReportDataOTO.setApplicationFrom(aCustomerContractAdvertisingSubsidyEO.getApplicationFrom());
		aCustomerContractAdvertisingSubsidyReportDataOTO.setCarModelList(aCarModelList);

		return aCustomerContractAdvertisingSubsidyReportDataOTO;
	}

	/**
	 * Fills {@link BCiCustomerContractAppendixBReportDataOTO}
	 *
	 * @param aCustomerContractAppendixBReportDataOTO TO to fill
	 * @param aCustomerContractEO Customer contract data
	 * @param aAdvertisingSubsidyList The list of advertising subsidy
	 * @return Filled TO
	 */
	public BCigdCustomerContractAppendixBReportDataOTO fillCustomerContractAppendixBReportDataOTO(
			BCigdCustomerContractAppendixBReportDataOTO aCustomerContractAppendixBReportDataOTO,
			BCcCustomerContractEO aCustomerContractEO,
			List<BCiCustomerContractAdvertisingSubsidyReportDataOTO> aAdvertisingSubsidyList) {

		BCcCustomerEO customerEO = aCustomerContractEO.getCustomer();

		StringBuilder advertisingSubsidySteps = new StringBuilder();
		for (BCiCustomerContractAdvertisingSubsidyReportDataOTO customerContractAdvertisingSubsidyReportDataOTO : aAdvertisingSubsidyList) {
			if (advertisingSubsidySteps.length() != 0) {
				advertisingSubsidySteps.append("/");
			}
			advertisingSubsidySteps.append(customerContractAdvertisingSubsidyReportDataOTO.getApplicationFrom());
		}

		aCustomerContractAppendixBReportDataOTO.setBusinessCustomerNumber(customerEO.getBusinessCustomerNumber());
		aCustomerContractAppendixBReportDataOTO.setCustomerName(customerEO.getCustomerName());
		aCustomerContractAppendixBReportDataOTO.setCustomerCity(customerEO.getCity());

		aCustomerContractAppendixBReportDataOTO.setValidSince(aCustomerContractEO.getValidSince());
		aCustomerContractAppendixBReportDataOTO.setValidUntil(aCustomerContractEO.getValidUntil());
		aCustomerContractAppendixBReportDataOTO.setAdvertisingSubsidySteps(advertisingSubsidySteps.toString());
		aCustomerContractAppendixBReportDataOTO.setAdvertisingSubsidyTypeCode(aCustomerContractEO.getAdvertisingSubsidyType().getItemCode());

		aCustomerContractAppendixBReportDataOTO.setAdvertisingSubsidyList(aAdvertisingSubsidyList);

		aCustomerContractAppendixBReportDataOTO.setCurrentDate(BCsDateTimeUtils.createCurrentDate());

		return aCustomerContractAppendixBReportDataOTO;
	}

	/**
	 * Fills {@link BCiCustomerContractFleetCertificateReportDataOTO}
	 *
	 * @param aCustomerContractFleetCertificateReportDataOTO TO to fill
	 * @param aCustomerEO customer EO
	 * @param aMainCustomerPersonEO the main customer person EO
	 * @return Filled TO
	 */
	public BCigdCustomerContractFleetCertificateReportDataOTO fillCustomerContractFleetCertificateReportDataOTO(
			BCigdCustomerContractFleetCertificateReportDataOTO aCustomerContractFleetCertificateReportDataOTO,
			BCcCustomerEO aCustomerEO,
			BCcCustomerPersonEO aMainCustomerPersonEO) {

		BCcDealerEO dealerEO = aCustomerEO.getDealer();

		String mainCustomerPersonName = StringUtils.EMPTY;

		if (aMainCustomerPersonEO != null) {
			mainCustomerPersonName = BCsCommonUtils.resolveDisplayName(
					aMainCustomerPersonEO.getFirstName(),
					aMainCustomerPersonEO.getLastName());
		}

		aCustomerContractFleetCertificateReportDataOTO.setBusinessCustomerNumber(aCustomerEO.getBusinessCustomerNumber());
		aCustomerContractFleetCertificateReportDataOTO.setCustomerName(aCustomerEO.getCustomerName());
		aCustomerContractFleetCertificateReportDataOTO.setCustomerStreetAndNumber(BCsCommonUtils.resolveStreetAndNumber(
				aCustomerEO.getStreet(),
				aCustomerEO.getStreetNumber()));
		aCustomerContractFleetCertificateReportDataOTO.setCustomerZipAndCity(BCsCommonUtils.resolveZipAndCity(
				aCustomerEO.getZip(),
				aCustomerEO.getCity()));
		aCustomerContractFleetCertificateReportDataOTO.setDealerName(dealerEO.getDealerName());
		aCustomerContractFleetCertificateReportDataOTO.setMainCustomerPersonName(mainCustomerPersonName);
		aCustomerContractFleetCertificateReportDataOTO.setCurrentDate(BCsDateTimeUtils.createCurrentDate());

		return aCustomerContractFleetCertificateReportDataOTO;
	}

	/**
	 * Creates customer contract type
	 *
	 * @param aCustomerContractTypeEO Customer contract type EO
	 * @return customer contract type OTO
	 */
	private BCiCustomerContractTypeOTO createCustomerContractTypeOTO(BCcCustomerContractTypeEO aCustomerContractTypeEO) {
		if (aCustomerContractTypeEO == null) {
			return null;
		}

		BCigdCustomerContractTypeOTO customerContractTypeOTO = new BCcgdCustomerContractTypeOTO();
		fillKeyValueOTO(
				customerContractTypeOTO,
				aCustomerContractTypeEO.getCustomerContractTypeId(),
				aCustomerContractTypeEO.getCustomerContractTypeName());

		customerContractTypeOTO.setContractUsageType(aCustomerContractTypeEO.getCustomerContractUsageType());

		return customerContractTypeOTO;
	}

	/**
	 * Creates the customer contract type list
	 *
	 * @param aCustomerContractTypeList List of customer contract type EOs
	 * @return the customer contract type list
	 */
	public List<BCiCustomerContractTypeOTO> createCustomerContractTypeList(List<BCcCustomerContractTypeEO> aCustomerContractTypeList) {

		List<BCiCustomerContractTypeOTO> customerContractTypeList = new ArrayList<>();
		for (BCcCustomerContractTypeEO customerContractTypeEO : aCustomerContractTypeList) {
			BCiCustomerContractTypeOTO customerContractTypeOTO = createCustomerContractTypeOTO(customerContractTypeEO);
			customerContractTypeList.add(customerContractTypeOTO);
		}

		return customerContractTypeList;
	}

	/**
	 * Fills {@link BCiCustomerContractConditionTemplateReportItemOTO}
	 *
	 * @param aCarModelSetConditionTemplateReportItemOTO TO to fill
	 * @param aCarModelEO car model EO
	 * @return Filled TO
	 */
	public BCigdCustomerContractConditionTemplateReportItemOTO fillCustomerContractConditionTemplateReportItemOTO(
			BCigdCustomerContractConditionTemplateReportItemOTO aCarModelSetConditionTemplateReportItemOTO,
			BCcCarModelEO aCarModelEO) {

		aCarModelSetConditionTemplateReportItemOTO.setCarModelCode(aCarModelEO.getCarModelCode());
		aCarModelSetConditionTemplateReportItemOTO.setCarModelName(aCarModelEO.getCarModelName());
		aCarModelSetConditionTemplateReportItemOTO.setActionCode(null);
		aCarModelSetConditionTemplateReportItemOTO.setBonusList(null);

		return aCarModelSetConditionTemplateReportItemOTO;
	}

	/**
	 * Fills {@link BCiCustomerContractConditionTemplateReportItemOTO}
	 *
	 * @param aCarModelSetConditionTemplateReportItemOTO TO to fill
	 * @param aCustomerContractConditionCarModelEO customer contract condition car model EO
	 * @param aDefaultBonusOnly default bonus only
	 * @return Filled TO
	 */
	public BCigdCustomerContractConditionTemplateReportItemOTO fillCustomerContractConditionTemplateReportItemOTO(
			BCigdCustomerContractConditionTemplateReportItemOTO aCarModelSetConditionTemplateReportItemOTO,
			BCcCustomerContractConditionCarModelEO aCustomerContractConditionCarModelEO,
			boolean aDefaultBonusOnly) {

		BCcCarModelEO carModelEO = aCustomerContractConditionCarModelEO.getCarModel();

		List<BCiCustomerContractConditionBonusTemplateReportItemOTO> bonusList;

		bonusList = aCustomerContractConditionCarModelEO.getCustomerContractConditionCarModelBonusCollection().stream()
				.filter(aCustomerContractConditionCarModelBonusEO -> !aDefaultBonusOnly || aCustomerContractConditionCarModelBonusEO.isDefault())
				.map(aCustomerContractConditionCarModelBonusEO -> fillCustomerContractConditionBonusTemplateReportItemOTO(
						new BCcgdCustomerContractConditionBonusTemplateReportItemOTO(),
						aCustomerContractConditionCarModelBonusEO))
				.collect(Collectors.toList());

		aCarModelSetConditionTemplateReportItemOTO.setCarModelCode(carModelEO.getCarModelCode());
		aCarModelSetConditionTemplateReportItemOTO.setCarModelName(carModelEO.getCarModelName());
		aCarModelSetConditionTemplateReportItemOTO.setActionCode(aCustomerContractConditionCarModelEO.getActionCode());
		aCarModelSetConditionTemplateReportItemOTO.setBonusList(bonusList);

		return aCarModelSetConditionTemplateReportItemOTO;
	}

	/**
	 * Creates {@link BCiCustomerContractConditionBonusTemplateReportItemOTO}
	 *
	 * @param aCustomerContractConditionBonusTemplateReportItemOTO OTO to fill
	 * @param aCustomerContractConditionCarModelBonusEO customer contract condition car model bonus EO
	 * @return created OTO
	 */
	public BCigdCustomerContractConditionBonusTemplateReportItemOTO fillCustomerContractConditionBonusTemplateReportItemOTO(
			BCigdCustomerContractConditionBonusTemplateReportItemOTO aCustomerContractConditionBonusTemplateReportItemOTO,
			BCcCustomerContractConditionCarModelBonusEO aCustomerContractConditionCarModelBonusEO) {

		aCustomerContractConditionBonusTemplateReportItemOTO.setActionBonus(aCustomerContractConditionCarModelBonusEO.getActionBonus());
		aCustomerContractConditionBonusTemplateReportItemOTO.setBonus(aCustomerContractConditionCarModelBonusEO.getBonus());
		aCustomerContractConditionBonusTemplateReportItemOTO.setDefaultBonus(aCustomerContractConditionCarModelBonusEO.isDefault());
		aCustomerContractConditionBonusTemplateReportItemOTO.setDiscount(aCustomerContractConditionCarModelBonusEO.getDependentValueFrom());

		return aCustomerContractConditionBonusTemplateReportItemOTO;
	}

	/**
	 * Fills {@link BCiCustomerContractConditionTemplateReportDataOTO}
	 *
	 * @param aCustomerContractConditionTemplateReportDataOTO TO to fill
	 * @param aTemplateType template type
	 * @param aCarModelSetEO car model set EO
	 * @param aReportItemList report item list
	 * @param aCustomerContractTypeNameList customer contract type name list
	 * @param aDataIncluded Indicates whether the data is included
	 * @return filled TO
	 */
	public BCigdCustomerContractConditionTemplateReportDataOTO fillCustomerContractConditionTemplateReportDataOTO(
			BCigdCustomerContractConditionTemplateReportDataOTO aCustomerContractConditionTemplateReportDataOTO,
			BCnCustomerContractConditionTemplateType aTemplateType,
			BCcCarModelSetEO aCarModelSetEO,
			List<BCiCustomerContractConditionTemplateReportItemOTO> aReportItemList,
			List<String> aCustomerContractTypeNameList,
			boolean aDataIncluded) {

		aCustomerContractConditionTemplateReportDataOTO.setTemplateType(aTemplateType);
		aCustomerContractConditionTemplateReportDataOTO.setCarModelSetCode(aCarModelSetEO.getCarModelSetCode());
		aCustomerContractConditionTemplateReportDataOTO.setReportItemList(aReportItemList);
		aCustomerContractConditionTemplateReportDataOTO.setCustomerContractTypeNameList(aCustomerContractTypeNameList);
		aCustomerContractConditionTemplateReportDataOTO.setDataIncluded(aDataIncluded);

		return aCustomerContractConditionTemplateReportDataOTO;
	}

}
