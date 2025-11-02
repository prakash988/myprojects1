package com.bcpraha.prj.psafs.bl.facade.bonus;

import java.math.BigDecimal;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCigdKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.util.datatype.BCcDateRange;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.BCsCommonConsts;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusCalculationType;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusPerimeter;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusRecipientType;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusState;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusValueType;
import com.bcpraha.prj.psafs.bl.common.context.BCsLocaleContextHolder;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemType;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.to.bonus.BCiBonusItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.bonus.BCiBonusPaymentExportSelectionItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.bonus.BCiBonusPaymentItemOTO;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonTOHelper;
import com.bcpraha.prj.psafs.bl.facade.customer.BCcCustomerTOHelper;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.BCiBonusBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.BCiBonusCustomerInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.BCiBonusDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.BCigdBonusBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.BCigdBonusCustomerInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.BCigdBonusDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.base.BCiBonusBaseDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.base.BCiBonusCreationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.base.BCiBonusModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.base.BCiBonusValidationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.base.BCigdBonusBaseDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.base.BCigdBonusCreationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.base.BCigdBonusModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.base.BCigdBonusValidationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.base.BCnBonusModificationStep;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.common.BCiBonusCustomerRecipientKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.common.BCigdBonusCustomerRecipientKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.configuration.BCcgdBonusCarModelAdditionResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.configuration.BCiAvailableBonusCarModelOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.configuration.BCiBonusCarModelAdditionResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.configuration.BCiBonusCarModelItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.configuration.BCiBonusConfigurationDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.configuration.BCiBonusConfigurationValidationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.configuration.BCiBonusLevelOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.configuration.BCigdAvailableBonusCarModelOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.configuration.BCigdBonusCarModelAdditionResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.configuration.BCigdBonusCarModelItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.configuration.BCigdBonusConfigurationDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.configuration.BCigdBonusConfigurationValidationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.configuration.BCigdBonusLevelOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.customer.BCiBonusCustomerItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.customer.BCiBonusCustomerRecipientDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.customer.BCiBonusProtocolItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.customer.BCigdBonusCustomerItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.customer.BCigdBonusCustomerRecipientDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.customer.BCigdBonusProtocolItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.exclusions.BCiBonusExclusionConditionItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.exclusions.BCiBonusExclusionConditionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.exclusions.BCiBonusExclusionListConditionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.exclusions.BCiBonusExclusionsDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.exclusions.BCiCarModelExclusionConditionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.exclusions.BCiCarModelExclusionItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.exclusions.BCiCarUtilizationExclusionConditionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.exclusions.BCiCustomerExclusionConditionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.exclusions.BCiCustomerExclusionItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.exclusions.BCiCustomerSubsidiaryExclusionConditionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.exclusions.BCiCustomerSubsidiaryExclusionItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.exclusions.BCiLeaserExclusionConditionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.exclusions.BCiLeaserExclusionItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.exclusions.BCigdBonusExclusionConditionItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.exclusions.BCigdBonusExclusionConditionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.exclusions.BCigdBonusExclusionListConditionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.exclusions.BCigdBonusExclusionsDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.exclusions.BCigdCarModelExclusionConditionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.exclusions.BCigdCarModelExclusionItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.exclusions.BCigdCarUtilizationExclusionConditionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.exclusions.BCigdCustomerExclusionConditionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.exclusions.BCigdCustomerExclusionItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.exclusions.BCigdCustomerSubsidiaryExclusionConditionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.exclusions.BCigdCustomerSubsidiaryExclusionItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.exclusions.BCigdLeaserExclusionConditionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.exclusions.BCigdLeaserExclusionItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.payment.BCiBonusPaymentBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.payment.BCiBonusPaymentDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.payment.BCiBonusPaymentExportSelectionBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.payment.BCigdBonusPaymentBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.payment.BCigdBonusPaymentDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.payment.BCigdBonusPaymentExportSelectionBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.report.BCiBonusCarModelReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.report.BCiBonusExclusionCustomerReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.report.BCiBonusLevelReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.report.BCiBonusProtocolReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.report.BCiBonusReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.report.BCiBonusReportInfoItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.report.BCigdBonusCarModelReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.report.BCigdBonusExclusionCustomerReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.report.BCigdBonusLevelReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.report.BCigdBonusProtocolReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.report.BCigdBonusReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.report.BCigdBonusReportInfoItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.report.BCnBonusReportBonusStateColor;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.report.BCnBonusReportState;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCnCustomerMarketDependentCareType;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiAreaAssigmentOTO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcBonusCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcBonusCarUtilizationExclusionEO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcBonusEO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcBonusExcludedCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcBonusExcludedCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcBonusExclusionEO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcBonusLevelEO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcBonusProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolTypeEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcCurrencyEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcLanguageEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCcBonusTOHelper}
 * </p>
 * <p>
 * Description: bonus TO helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 7/2/2021 9:51 AM
 */
@Service
public class BCcBonusTOHelper extends BCcCommonTOHelper {

	@Autowired
	private BCcCustomerTOHelper customerTOHelper;

	/**
	 * Fills {@link BCiBonusBrowseViewOTO}
	 *
	 * @param aBonusBrowseViewOTO OTO to fill
	 * @param aBonusItemList The bonus item list
	 * @param aBonusItemCount the bonus total count
	 * @param aBonusCreationPermissionLevel permission
	 * @param aBonusExportListPermissionLevel permission
	 * @return filled OTO
	 */
	public BCigdBonusBrowseViewOTO fillBonusBrowseViewOTO(
			BCigdBonusBrowseViewOTO aBonusBrowseViewOTO,
			List<BCiBonusItemOTO> aBonusItemList,
			Long aBonusItemCount,
			BCnPermissionLevel aBonusCreationPermissionLevel,
			BCnPermissionLevel aBonusExportListPermissionLevel) {

		fillBaseDataList(aBonusBrowseViewOTO, aBonusItemList, aBonusItemCount);
		aBonusBrowseViewOTO.setBonusCreationPermissionLevel(aBonusCreationPermissionLevel);
		aBonusBrowseViewOTO.setBonusExportListPermissionLevel(aBonusExportListPermissionLevel);

		return aBonusBrowseViewOTO;
	}

	/**
	 * Fills {@link BCiBonusPaymentBrowseViewOTO}
	 *
	 * @param aBonusPaymentBrowseViewOTO OTO to fill
	 * @param aBonusPaymentItemList The bonus payment item list
	 * @param aBonusPaymentItemCount the bonus payment total count
	 * @param aBonusPaymentExportListPermissionLevel permission level
	 * @param aBonusPaymentMarkingAsPaidPermissionLevel permission level
	 * @param aBonusPaymentMarkingAsUnPaidPermissionLevel permission level
	 * @param aBonusPaymentExportSelectionPreparationPermissionLevel permission level
	 * @return filled OTO
	 */
	public BCigdBonusPaymentBrowseViewOTO fillBonusPaymentBrowseViewOTO(
			BCigdBonusPaymentBrowseViewOTO aBonusPaymentBrowseViewOTO,
			List<BCiBonusPaymentItemOTO> aBonusPaymentItemList,
			Long aBonusPaymentItemCount,
			BCnPermissionLevel aBonusPaymentExportListPermissionLevel,
			BCnPermissionLevel aBonusPaymentMarkingAsPaidPermissionLevel,
			BCnPermissionLevel aBonusPaymentMarkingAsUnPaidPermissionLevel,
			BCnPermissionLevel aBonusPaymentExportSelectionPreparationPermissionLevel) {

		fillBaseDataList(aBonusPaymentBrowseViewOTO, aBonusPaymentItemList, aBonusPaymentItemCount);
		aBonusPaymentBrowseViewOTO.setBonusPaymentExportListPermissionLevel(aBonusPaymentExportListPermissionLevel);
		aBonusPaymentBrowseViewOTO.setBonusPaymentMarkingAsPaidPermissionLevel(aBonusPaymentMarkingAsPaidPermissionLevel);
		aBonusPaymentBrowseViewOTO.setBonusPaymentMarkingAsUnpaidPermissionLevel(aBonusPaymentMarkingAsUnPaidPermissionLevel);
		aBonusPaymentBrowseViewOTO.setBonusPaymentExportSelectionPreparationPermissionLevel(
				aBonusPaymentExportSelectionPreparationPermissionLevel);

		return aBonusPaymentBrowseViewOTO;
	}

	/**
	 * Fills {@link BCiBonusDetailOTO}
	 *
	 * @param aBonusDetailOTO OTO to fill
	 * @param aBonusEO bonus eo
	 * @param aOwnerUserEO owner user
	 * @param aBonusCustomerInfoList bonus customer info list
	 * @param aMarketFieldPermissionLevel market field permission level
	 * @param aMandantFieldPermissionLevel mandant field permission level
	 * @param aBonusDeletionPermissionLevel bonus deletion permission level
	 * @param aViewBonusBaseDataPermissionLevel view bonus base data permission level
	 * @param aViewBonusCustomerRecipientDataPermissionLevel view bonus customer recipient data permission level
	 * @param aViewBonusConfigurationDataPermissionLevel view bonus configuration data permission level
	 * @param aViewBonusExclusionsDataPermissionLevel view bonus exclusions data permission level
	 * @param aViewBonusPaymentListPermissionLevel view bonus payment list permission level
	 * @param aViewBonusPaymentDataPermissionLevel view bonus payment permission level
	 * @return filled OTO
	 */
	public BCigdBonusDetailOTO fillBonusDetailOTO(
			BCigdBonusDetailOTO aBonusDetailOTO,
			BCcBonusEO aBonusEO,
			BCcUserEO aOwnerUserEO,
			List<BCiBonusCustomerInfoOTO> aBonusCustomerInfoList,
			BCnPermissionLevel aMarketFieldPermissionLevel,
			BCnPermissionLevel aMandantFieldPermissionLevel,
			BCnPermissionLevel aBonusDeletionPermissionLevel,
			BCnPermissionLevel aViewBonusBaseDataPermissionLevel,
			BCnPermissionLevel aViewBonusCustomerRecipientDataPermissionLevel,
			BCnPermissionLevel aViewBonusConfigurationDataPermissionLevel,
			BCnPermissionLevel aViewBonusExclusionsDataPermissionLevel,
			BCnPermissionLevel aViewBonusPaymentListPermissionLevel,
			BCnPermissionLevel aViewBonusPaymentDataPermissionLevel) {

		fillMarketMandantContextAwareOTO(aBonusDetailOTO, aBonusEO, aMarketFieldPermissionLevel, aMandantFieldPermissionLevel);

		aBonusDetailOTO.setBonusId(aBonusEO.getBonusId());
		aBonusDetailOTO.setBonusCode(aBonusEO.getBonusCode());
		aBonusDetailOTO.setBonusName(aBonusEO.getBonusName());
		aBonusDetailOTO.setBonusShortName(aBonusEO.getBonusShortName());
		aBonusDetailOTO.setOwnerInfo(resolveDisplayName(aOwnerUserEO));
		aBonusDetailOTO.setValidSince(aBonusEO.getValidSince());
		aBonusDetailOTO.setValidUntil(aBonusEO.getValidUntil());
		aBonusDetailOTO.setBonusType(aBonusEO.getBonusType());
		aBonusDetailOTO.setBonusState(aBonusEO.getBonusState());
		aBonusDetailOTO.setBonusRecipientType(aBonusEO.getBonusRecipientType());

		aBonusDetailOTO.setBonusCustomerInfoList(aBonusCustomerInfoList);

		aBonusDetailOTO.setBonusDeletionPermissionLevel(aBonusDeletionPermissionLevel);
		aBonusDetailOTO.setViewBonusBaseDataPermissionLevel(aViewBonusBaseDataPermissionLevel);
		aBonusDetailOTO.setViewBonusCustomerRecipientDataPermissionLevel(aViewBonusCustomerRecipientDataPermissionLevel);
		aBonusDetailOTO.setViewBonusConfigurationDataPermissionLevel(aViewBonusConfigurationDataPermissionLevel);
		aBonusDetailOTO.setViewBonusExclusionsDataPermissionLevel(aViewBonusExclusionsDataPermissionLevel);
		aBonusDetailOTO.setViewBonusPaymentListPermissionLevel(aViewBonusPaymentListPermissionLevel);
		aBonusDetailOTO.setViewBonusPaymentDataPermissionLevel(aViewBonusPaymentDataPermissionLevel);

		aBonusDetailOTO.setChangeTimestamp(aBonusEO.getChangeTimestamp());

		return aBonusDetailOTO;
	}

	/**
	 * Fills {@link BCiBonusCustomerInfoOTO}
	 *
	 * @param aBonusCustomerInfoOTO OTO to fill
	 * @param aCustomerEO customer EO
	 * @param aCustomerCareType customer care type
	 * @param aCustomerViewingPermissionLevel customer viewing permission level
	 * @return filled OTO
	 */
	public BCigdBonusCustomerInfoOTO fillBonusCustomerInfoOTO(
			BCigdBonusCustomerInfoOTO aBonusCustomerInfoOTO,
			BCcCustomerEO aCustomerEO,
			BCnCustomerMarketDependentCareType aCustomerCareType,
			BCnPermissionLevel aCustomerViewingPermissionLevel) {

		aBonusCustomerInfoOTO.setCustomerId(aCustomerEO.getCustomerId());
		aBonusCustomerInfoOTO.setCustomerNationalIdent(aCustomerEO.getCustomerNationalIdent());
		aBonusCustomerInfoOTO.setCustomerLegalName(aCustomerEO.getCustomerLegalName());
		aBonusCustomerInfoOTO.setCustomerCareType(aCustomerCareType);
		aBonusCustomerInfoOTO.setViewCustomerPermissionLevel(aCustomerViewingPermissionLevel);

		return aBonusCustomerInfoOTO;
	}

	/**
	 * Fills {@link BCiBonusDetailOTO}
	 *
	 * @param aBonusDetailOTO OTO to fill
	 * @param aCustomerEO customer eo
	 * @param aBonusRecipientType recipient type
	 * @param aOwnerInfo owner info
	 * @param aBonusCustomerInfoList bonus customer info list
	 * @param aMarketFieldPermissionLevel market field permission level
	 * @param aMandantFieldPermissionLevel mandant field permission level
	 * @return filled OTO
	 */
	public BCigdBonusDetailOTO fillBonusDetailOTOForNew(
			BCigdBonusDetailOTO aBonusDetailOTO,
			BCcCustomerEO aCustomerEO, BCnBonusRecipientType aBonusRecipientType,
			String aOwnerInfo,
			List<BCiBonusCustomerInfoOTO> aBonusCustomerInfoList,
			BCnPermissionLevel aMarketFieldPermissionLevel,
			BCnPermissionLevel aMandantFieldPermissionLevel) {

		fillMarketMandantContextAwareOTO(
				aBonusDetailOTO,
				aCustomerEO.getMarket(),
				null,
				aMarketFieldPermissionLevel,
				aMandantFieldPermissionLevel);

		aBonusDetailOTO.setBonusId(null);
		aBonusDetailOTO.setBonusCode(null);
		aBonusDetailOTO.setBonusName(null);
		aBonusDetailOTO.setBonusShortName(null);
		aBonusDetailOTO.setOwnerInfo(aOwnerInfo);
		aBonusDetailOTO.setValidSince(null);
		aBonusDetailOTO.setValidUntil(null);
		aBonusDetailOTO.setBonusType(null);
		aBonusDetailOTO.setBonusState(BCnBonusState.IN_PROCESS);
		aBonusDetailOTO.setBonusRecipientType(aBonusRecipientType);

		aBonusDetailOTO.setBonusCustomerInfoList(aBonusCustomerInfoList);

		aBonusDetailOTO.setBonusDeletionPermissionLevel(BCnPermissionLevel.HIDDEN);
		aBonusDetailOTO.setViewBonusBaseDataPermissionLevel(BCnPermissionLevel.ENABLED);
		aBonusDetailOTO.setViewBonusCustomerRecipientDataPermissionLevel(BCnPermissionLevel.HIDDEN);
		aBonusDetailOTO.setViewBonusConfigurationDataPermissionLevel(BCnPermissionLevel.HIDDEN);
		aBonusDetailOTO.setViewBonusExclusionsDataPermissionLevel(BCnPermissionLevel.HIDDEN);
		aBonusDetailOTO.setViewBonusPaymentListPermissionLevel(BCnPermissionLevel.HIDDEN);
		aBonusDetailOTO.setViewBonusPaymentDataPermissionLevel(BCnPermissionLevel.HIDDEN);

		aBonusDetailOTO.setChangeTimestamp(null);

		return aBonusDetailOTO;
	}

	/**
	 * Fills {@link BCiBonusCreationResultOTO}
	 *
	 * @param aBonusCreationResultOTO OTO to fill
	 * @param aBonusId Identifier of the bonus
	 * @param aNextSteps next steps
	 * @return filled OTO
	 */
	public BCigdBonusCreationResultOTO fillBonusCreationResultOTO(
			BCigdBonusCreationResultOTO aBonusCreationResultOTO,
			BCcDataId aBonusId,
			List<BCnBonusModificationStep> aNextSteps) {

		aBonusCreationResultOTO.setBonusId(aBonusId);
		aBonusCreationResultOTO.setNextSteps(aNextSteps);

		return aBonusCreationResultOTO;
	}

	/**
	 * Fills {@link BCiBonusBaseDataOTO}
	 *
	 * @param aBonusBaseDataOTO OTO to fill
	 * @param aBonusEO bonus eo
	 * @param aBonusOwnerAreaOTO bonus owner area OTO
	 * @param aAvailableBonusRecipientTypeList available bonus recipient type list
	 * @param aMarketFieldPermissionLevel market field permission level
	 * @param aMandantFieldPermissionLevel mandant field permission level
	 * @param aValidSinceFieldPermissionLevel permission level
	 * @param aValidUntilFieldPermissionLevel permission level
	 * @param aBonusRecipientTypeFieldPermissionLevel permission level
	 * @param aReferenceDateTypeFieldPermissionLevel permission level
	 * @param aPaymentDateFieldPermissionLevel payment date field permission level
	 * @param aTotalAmountFieldPermissionLevel total amount field permission level
	 * @param aBonusBaseDataModificationPermissionLevel bonus base data modification permissionLevel
	 * @return filled OTO
	 */
	public BCigdBonusBaseDataOTO fillBonusBaseDataOTO(
			BCigdBonusBaseDataOTO aBonusBaseDataOTO,
			BCcBonusEO aBonusEO,
			BCiAreaAssigmentOTO aBonusOwnerAreaOTO,
			List<BCnBonusRecipientType> aAvailableBonusRecipientTypeList,
			BCnPermissionLevel aMarketFieldPermissionLevel,
			BCnPermissionLevel aMandantFieldPermissionLevel,
			BCnPermissionLevel aValidSinceFieldPermissionLevel,
			BCnPermissionLevel aValidUntilFieldPermissionLevel,
			BCnPermissionLevel aBonusRecipientTypeFieldPermissionLevel,
			BCnPermissionLevel aReferenceDateTypeFieldPermissionLevel,
			BCnPermissionLevel aPaymentDateFieldPermissionLevel,
			BCnPermissionLevel aTotalAmountFieldPermissionLevel,
			BCnPermissionLevel aBonusBaseDataModificationPermissionLevel) {

		fillMarketMandantContextAwareOTO(aBonusBaseDataOTO, aBonusEO, aMarketFieldPermissionLevel, aMandantFieldPermissionLevel);

		BCcCurrencyEO currencyEO = aBonusEO.getMarket().getCurrency();

		aBonusBaseDataOTO.setBonusId(aBonusEO.getBonusId());
		aBonusBaseDataOTO.setBonusName(aBonusEO.getBonusName());
		aBonusBaseDataOTO.setBonusShortName(aBonusEO.getBonusShortName());
		aBonusBaseDataOTO.setBonusOwnerArea(aBonusOwnerAreaOTO);
		aBonusBaseDataOTO.setBonusPerimeter(aBonusEO.getBonusPerimeter());
		aBonusBaseDataOTO.setValidSince(aBonusEO.getValidSince());
		aBonusBaseDataOTO.setValidUntil(aBonusEO.getValidUntil());
		aBonusBaseDataOTO.setBonusType(aBonusEO.getBonusType());
		aBonusBaseDataOTO.setBonusState(aBonusEO.getBonusState());
		aBonusBaseDataOTO.setBonusRecipientType(aBonusEO.getBonusRecipientType());
		aBonusBaseDataOTO.setReferenceDateType(aBonusEO.getReferenceDateType());
		aBonusBaseDataOTO.setPaymentDate(aBonusEO.getPaymentDate());
		aBonusBaseDataOTO.setTotalAmount(aBonusEO.getTotalAmount());
		aBonusBaseDataOTO.setCurrencySymbol(currencyEO.getCurrencySymbol());
		aBonusBaseDataOTO.setComment(aBonusEO.getComment());
		aBonusBaseDataOTO.setInternalComment(aBonusEO.getInternalComment());
		aBonusBaseDataOTO.setCreatedByUserName(resolveDisplayName(aBonusEO.getCreatedBy()));
		aBonusBaseDataOTO.setCreatedAt(aBonusEO.getCreatedAt());
		aBonusBaseDataOTO.setChangedByUserName(resolveDisplayName(aBonusEO.getChangedBy()));
		aBonusBaseDataOTO.setChangedAt(aBonusEO.getChangedAt());

		aBonusBaseDataOTO.setAvailableBonusRecipientBonusTypeList(aAvailableBonusRecipientTypeList);

		aBonusBaseDataOTO.setValidSinceFieldPermissionLevel(aValidSinceFieldPermissionLevel);
		aBonusBaseDataOTO.setValidUntilFieldPermissionLevel(aValidUntilFieldPermissionLevel);
		aBonusBaseDataOTO.setBonusRecipientTypeFieldPermissionLevel(aBonusRecipientTypeFieldPermissionLevel);
		aBonusBaseDataOTO.setReferenceDateTypeFieldPermissionLevel(aReferenceDateTypeFieldPermissionLevel);
		aBonusBaseDataOTO.setPaymentDateFieldPermissionLevel(aPaymentDateFieldPermissionLevel);
		aBonusBaseDataOTO.setTotalAmountFieldPermissionLevel(aTotalAmountFieldPermissionLevel);
		aBonusBaseDataOTO.setBonusBaseDataModificationPermissionLevel(aBonusBaseDataModificationPermissionLevel);

		aBonusBaseDataOTO.setChangeTimestamp(aBonusEO.getChangeTimestamp());

		return aBonusBaseDataOTO;
	}

	/**
	 * Fills {@link BCiBonusBaseDataOTO}
	 *
	 * @param aBonusBaseDataOTO OTO to fill
	 * @param aMarketEO market EO
	 * @param aMandantEO mandant EO
	 * @param aBonusPerimeter bonus perimeter
	 * @param aBonusRecipientType recipient type
	 * @param aAvailableBonusRecipientTypeList available bonus recipient type list
	 * @param aMarketFieldPermissionLevel market field permission level
	 * @param aMandantFieldPermissionLevel mandant field permission level
	 * @param aValidSinceFieldPermissionLevel permission level
	 * @param aValidUntilFieldPermissionLevel permission level
	 * @param aBonusRecipientTypeFieldPermissionLevel permission level
	 * @param aReferenceDateTypeFieldPermissionLevel permission level
	 * @param aPaymentDateFieldPermissionLevel payment date field permission level
	 * @param aTotalAmountFieldPermissionLevel total amount field permission level
	 * @param aBonusBaseDataModificationPermissionLevel bonus base data modification permissionLevel
	 * @return filled OTO
	 */
	public BCigdBonusBaseDataOTO fillBonusBaseDataOTOForNew(
			BCigdBonusBaseDataOTO aBonusBaseDataOTO,
			BCcMarketEO aMarketEO,
			BCcMandantEO aMandantEO,
			BCnBonusPerimeter aBonusPerimeter,
			BCnBonusRecipientType aBonusRecipientType,
			List<BCnBonusRecipientType> aAvailableBonusRecipientTypeList,
			BCnPermissionLevel aMarketFieldPermissionLevel,
			BCnPermissionLevel aMandantFieldPermissionLevel,
			BCnPermissionLevel aValidSinceFieldPermissionLevel,
			BCnPermissionLevel aValidUntilFieldPermissionLevel,
			BCnPermissionLevel aBonusRecipientTypeFieldPermissionLevel,
			BCnPermissionLevel aReferenceDateTypeFieldPermissionLevel,
			BCnPermissionLevel aPaymentDateFieldPermissionLevel,
			BCnPermissionLevel aTotalAmountFieldPermissionLevel,
			BCnPermissionLevel aBonusBaseDataModificationPermissionLevel) {

		fillMarketMandantContextAwareOTO(aBonusBaseDataOTO, aMarketEO, aMandantEO, aMarketFieldPermissionLevel, aMandantFieldPermissionLevel);

		String currencySymbol = aMarketEO != null ? aMarketEO.getCurrency().getCurrencySymbol() : null;

		aBonusBaseDataOTO.setBonusId(null);
		aBonusBaseDataOTO.setBonusName(null);
		aBonusBaseDataOTO.setBonusShortName(null);
		aBonusBaseDataOTO.setBonusOwnerArea(null);
		aBonusBaseDataOTO.setBonusPerimeter(aBonusPerimeter);
		aBonusBaseDataOTO.setValidSince(null);
		aBonusBaseDataOTO.setValidUntil(null);
		aBonusBaseDataOTO.setBonusType(null);
		aBonusBaseDataOTO.setBonusState(null);
		aBonusBaseDataOTO.setBonusRecipientType(aBonusRecipientType);
		aBonusBaseDataOTO.setReferenceDateType(null);
		aBonusBaseDataOTO.setPaymentDate(null);
		aBonusBaseDataOTO.setTotalAmount(null);
		aBonusBaseDataOTO.setCurrencySymbol(currencySymbol);
		aBonusBaseDataOTO.setComment(null);
		aBonusBaseDataOTO.setInternalComment(null);
		aBonusBaseDataOTO.setCreatedByUserName(null);
		aBonusBaseDataOTO.setCreatedAt(null);
		aBonusBaseDataOTO.setChangedByUserName(null);
		aBonusBaseDataOTO.setChangedAt(null);

		aBonusBaseDataOTO.setAvailableBonusRecipientBonusTypeList(aAvailableBonusRecipientTypeList);
		aBonusBaseDataOTO.setValidSinceFieldPermissionLevel(aValidSinceFieldPermissionLevel);
		aBonusBaseDataOTO.setValidUntilFieldPermissionLevel(aValidUntilFieldPermissionLevel);
		aBonusBaseDataOTO.setBonusRecipientTypeFieldPermissionLevel(aBonusRecipientTypeFieldPermissionLevel);
		aBonusBaseDataOTO.setReferenceDateTypeFieldPermissionLevel(aReferenceDateTypeFieldPermissionLevel);
		aBonusBaseDataOTO.setPaymentDateFieldPermissionLevel(aPaymentDateFieldPermissionLevel);
		aBonusBaseDataOTO.setTotalAmountFieldPermissionLevel(aTotalAmountFieldPermissionLevel);
		aBonusBaseDataOTO.setBonusBaseDataModificationPermissionLevel(aBonusBaseDataModificationPermissionLevel);

		aBonusBaseDataOTO.setChangeTimestamp(null);

		return aBonusBaseDataOTO;
	}

	/**
	 * Fills {@link BCiBonusValidationResultOTO}
	 *
	 * @param aBonusValidationResultOTO OTO to fill
	 * @param aIsSuccess is success
	 * @param aMessage message
	 * @param aPaymentDateFieldPermissionLevel payment data field permission level
	 * @param aTotalAmountFieldPermissionLevel total amount field permission level
	 * @return filled OTO
	 */
	public BCigdBonusValidationResultOTO fillBonusValidationResultOTO(
			BCigdBonusValidationResultOTO aBonusValidationResultOTO,
			boolean aIsSuccess,
			String aMessage,
			BCnPermissionLevel aPaymentDateFieldPermissionLevel,
			BCnPermissionLevel aTotalAmountFieldPermissionLevel) {

		aBonusValidationResultOTO.setSuccess(aIsSuccess);
		aBonusValidationResultOTO.setMessage(aMessage);
		aBonusValidationResultOTO.setPaymentDateFieldPermissionLevel(aPaymentDateFieldPermissionLevel);
		aBonusValidationResultOTO.setTotalAmountFieldPermissionLevel(aTotalAmountFieldPermissionLevel);

		return aBonusValidationResultOTO;
	}

	/**
	 * Fills {@link BCiBonusCustomerRecipientDataOTO}
	 *
	 * @param aBonusCustomerRecipientDataOTO OTO to fill
	 * @param aBonusEO bonus eo
	 * @param aBonusCustomerList bonus customer item list
	 * @param aBonusProtocolList bonus protocol item list
	 * @param aTripartiteSalesInclusionTypeFieldPermissionLevel permission level
	 * @param aBonusCustomerRecipientDataModificationPermissionLevel bonus customer recipient data modification permission level
	 * @param aBonusProtocolAddingPermissionLevel bonus protocol adding permission level
	 * @param aBonusCustomerAddingPermissionLevel bonus customer adding permission level
	 * @return filled OTO
	 */
	public BCigdBonusCustomerRecipientDataOTO fillBonusCustomerRecipientDataOTO(
			BCigdBonusCustomerRecipientDataOTO aBonusCustomerRecipientDataOTO,
			BCcBonusEO aBonusEO,
			List<BCiBonusCustomerItemOTO> aBonusCustomerList,
			List<BCiBonusProtocolItemOTO> aBonusProtocolList,
			BCnPermissionLevel aTripartiteSalesInclusionTypeFieldPermissionLevel,
			BCnPermissionLevel aBonusCustomerRecipientDataModificationPermissionLevel,
			BCnPermissionLevel aBonusProtocolAddingPermissionLevel,
			BCnPermissionLevel aBonusCustomerAddingPermissionLevel) {

		aBonusCustomerRecipientDataOTO.setBonusCustomerList(aBonusCustomerList);
		aBonusCustomerRecipientDataOTO.setBonusProtocolList(aBonusProtocolList);
		aBonusCustomerRecipientDataOTO.setBonusId(aBonusEO.getBonusId());
		aBonusCustomerRecipientDataOTO.setTripartiteSalesInclusionType(aBonusEO.getTripartiteSalesInclusionType());
		aBonusCustomerRecipientDataOTO.setChangeTimestamp(aBonusEO.getChangeTimestamp());

		aBonusCustomerRecipientDataOTO.setTripartiteSalesInclusionTypeFieldPermissionLevel(aTripartiteSalesInclusionTypeFieldPermissionLevel);
		aBonusCustomerRecipientDataOTO.setBonusCustomerRecipientDataModificationPermissionLevel(
				aBonusCustomerRecipientDataModificationPermissionLevel);
		aBonusCustomerRecipientDataOTO.setBonusProtocolAddingPermissionLevel(aBonusProtocolAddingPermissionLevel);
		aBonusCustomerRecipientDataOTO.setBonusCustomerAddingPermissionLevel(aBonusCustomerAddingPermissionLevel);

		return aBonusCustomerRecipientDataOTO;
	}

	/**
	 * Fills {@link BCiBonusCustomerItemOTO}
	 *
	 * @param aBonusCustomerItemOTO TO to fill
	 * @param aCustomerEO Source data
	 * @param aCustomerOwnerUserName customer owner user name
	 * @param aBonusCustomerRemovalPermissionLevel the permission level
	 * @return Filled OTO
	 */
	public BCigdBonusCustomerItemOTO fillBonusCustomerItemOTO(
			BCigdBonusCustomerItemOTO aBonusCustomerItemOTO,
			BCcCustomerEO aCustomerEO,
			String aCustomerOwnerUserName,
			BCnPermissionLevel aBonusCustomerRemovalPermissionLevel) {

		BCnCustomerMarketDependentCareType customerCareType = BCnCustomerMarketDependentCareType.resolveCustomerMarketDependentCareType(
				aCustomerEO.getCustomerCareType(),
				aCustomerEO.getMarket().isInternationalMarket());

		aBonusCustomerItemOTO.setCustomerId(aCustomerEO.getCustomerId());
		aBonusCustomerItemOTO.setCustomerCode(aCustomerEO.getCustomerCode());
		aBonusCustomerItemOTO.setCustomerType(aCustomerEO.getCustomerType());
		aBonusCustomerItemOTO.setIsLeaser(aCustomerEO.isLeaser());
		aBonusCustomerItemOTO.setCareType(customerCareType);
		aBonusCustomerItemOTO.setOwnerUserName(aCustomerOwnerUserName);
		aBonusCustomerItemOTO.setCustomerNationalIdent(aCustomerEO.getCustomerNationalIdent());
		aBonusCustomerItemOTO.setCustomerLegalName(aCustomerEO.getCustomerLegalName());

		aBonusCustomerItemOTO.setBonusCustomerRemovalPermissionLevel(aBonusCustomerRemovalPermissionLevel);

		return aBonusCustomerItemOTO;
	}

	/**
	 * Fills {@link BCiBonusProtocolItemOTO}
	 *
	 * @param aBonusProtocolItemOTO TO to fill
	 * @param aProtocolEO Source data
	 * @param aProtocolOwnerUserName protocol owner user name
	 * @param aBonusProtocolRemovalPermissionLevel the permission level
	 * @return Filled OTO
	 */
	public BCigdBonusProtocolItemOTO fillBonusProtocolItemOTO(
			BCigdBonusProtocolItemOTO aBonusProtocolItemOTO,
			BCcProtocolEO aProtocolEO,
			String aProtocolOwnerUserName,
			BCnPermissionLevel aBonusProtocolRemovalPermissionLevel) {

		String promoCodes = aProtocolEO.getProtocolPromoCodeCollection().stream()
				.map(aProtocolPromoCodeEO -> aProtocolPromoCodeEO.getPromoCode().getPromoCode())
				.collect(Collectors.joining(", "));

		BCcCustomerEO customerEO = aProtocolEO.getCustomer();
		BCcProtocolTypeEO protocolTypeEO = aProtocolEO.getProtocolBaseCondition().getProtocolType();

		boolean isExported = aProtocolEO.getExternalProtocolCollection().stream()
				.filter(e -> BCnExternalSystemType.IFDB.getItemCode().equals(e.getExternalSystem().getExternalSystemCode()))
				.anyMatch(e -> e.getLastExternalExportLog() != null);

		aBonusProtocolItemOTO.setProtocolId(aProtocolEO.getProtocolId());
		aBonusProtocolItemOTO.setCustomerId(customerEO.getCustomerId());
		aBonusProtocolItemOTO.setProtocolCode(aProtocolEO.getProtocolCode());
		aBonusProtocolItemOTO.setProtocolState(aProtocolEO.getProtocolState());
		aBonusProtocolItemOTO.setValidUntil(aProtocolEO.getValidUntil());
		aBonusProtocolItemOTO.setValidSince(aProtocolEO.getValidSince());
		aBonusProtocolItemOTO.setExported(isExported);
		aBonusProtocolItemOTO.setPromoCodes(promoCodes);
		aBonusProtocolItemOTO.setProtocolTypeName(protocolTypeEO.getProtocolTypeName());
		aBonusProtocolItemOTO.setProtocolSalesType(protocolTypeEO.getProtocolSalesType());
		aBonusProtocolItemOTO.setProtocolLevel(protocolTypeEO.getProtocolLevel());

		/* HPTASK simon.kohout 05.08.2021 10:12  */
		aBonusProtocolItemOTO.setCurrentCarCount(null);
		aBonusProtocolItemOTO.setTargetCarCount(null);
		aBonusProtocolItemOTO.setOwnerUserName(aProtocolOwnerUserName);

		aBonusProtocolItemOTO.setBonusProtocolRemovalPermissionLevel(aBonusProtocolRemovalPermissionLevel);

		return aBonusProtocolItemOTO;
	}

	/**
	 * Fills {@link BCiBonusConfigurationDataOTO}
	 *
	 * @param aBonusConfigurationDataOTO OTO to fill
	 * @param aBonusEO bonus EO
	 * @param aBonusLevelList bonus level list
	 * @param aCurrentBonusLevelName current bonus level name
	 * @param aBonusCarModelItemList bonus car model item list
	 * @param aBonusValueType bonus value type
	 * @param aBonusConfigurationDataModificationPermissionLevel bonus customer recipient data modification permission level
	 * @param aBonusCarModelAddingPermissionLevel bonus car model adding permission level
	 * @param aCurrentPaidVolumeFieldPermissionLevel current paid volume field permission level
	 * @param aPricePerCarFieldPermissionLevel price per car field permission level
	 * @param aBonusCarModelListViewingPermissionLevel bonus car model list viewing permission level
	 * @return filled OTO
	 */
	public BCigdBonusConfigurationDataOTO fillBonusConfigurationDataOTO(
			BCigdBonusConfigurationDataOTO aBonusConfigurationDataOTO,
			BCcBonusEO aBonusEO,
			List<BCiBonusLevelOTO> aBonusLevelList,
			String aCurrentBonusLevelName,
			List<BCiBonusCarModelItemOTO> aBonusCarModelItemList,
			BCnBonusValueType aBonusValueType,
			BCnPermissionLevel aBonusConfigurationDataModificationPermissionLevel,
			BCnPermissionLevel aBonusCarModelAddingPermissionLevel,
			BCnPermissionLevel aCurrentPaidVolumeFieldPermissionLevel,
			BCnPermissionLevel aPricePerCarFieldPermissionLevel,
			BCnPermissionLevel aBonusCarModelListViewingPermissionLevel) {

		BCcCurrencyEO currencyEO = aBonusEO.getMarket().getCurrency();

		aBonusConfigurationDataOTO.setBonusId(aBonusEO.getBonusId());
		aBonusConfigurationDataOTO.setBonusType(aBonusEO.getBonusType());
		aBonusConfigurationDataOTO.setBonusCalculationType(aBonusEO.getBonusCalculationType());

		aBonusConfigurationDataOTO.setBonusValueType(aBonusValueType);
		aBonusConfigurationDataOTO.setCurrencySymbol(currencyEO.getCurrencySymbol());
		aBonusConfigurationDataOTO.setBonusLevelList(aBonusLevelList);
		aBonusConfigurationDataOTO.setMaximalBonusLevelCount(BCsCommonConsts.MAXIMAL_BONUS_LEVEL_COUNT);

		/* HPTASK roman.kunovsky 09.08.2021 9:11 Fill the data properly */
		aBonusConfigurationDataOTO.setTotalTargetVolume(aBonusEO.getTotalTargetVolume());
		aBonusConfigurationDataOTO.setCurrentVolume(0);
		aBonusConfigurationDataOTO.setCurrentPaidVolume(0);
		aBonusConfigurationDataOTO.setCurrentPaidAmount(BigDecimal.ZERO);
		aBonusConfigurationDataOTO.setCurrentBonusLevelName(aCurrentBonusLevelName);
		aBonusConfigurationDataOTO.setPricePerCar(aBonusEO.getPricePerCar());

		aBonusConfigurationDataOTO.setBonusCarModelList(aBonusCarModelItemList);

		aBonusConfigurationDataOTO.setChangeTimestamp(aBonusEO.getChangeTimestamp());

		aBonusConfigurationDataOTO.setBonusConfigurationDataModificationPermissionLevel(
				aBonusConfigurationDataModificationPermissionLevel);
		aBonusConfigurationDataOTO.setBonusCarModelAddingPermissionLevel(aBonusCarModelAddingPermissionLevel);
		aBonusConfigurationDataOTO.setCurrentPaidVolumeFieldPermissionLevel(aCurrentPaidVolumeFieldPermissionLevel);
		aBonusConfigurationDataOTO.setPricePerCarFieldPermissionLevel(aPricePerCarFieldPermissionLevel);
		aBonusConfigurationDataOTO.setViewBonusCarModelListPermissionLevel(aBonusCarModelListViewingPermissionLevel);

		return aBonusConfigurationDataOTO;
	}

	/**
	 * fills {@link BCiBonusLevelOTO}
	 *
	 * @param aBonusLevelOTO OTO to fill
	 * @param aBonusLevelEO bonus level EO
	 * @param aBonusLevelNumber bonus level number
	 * @param aVolumeTo volume to
	 * @return filled OTO
	 */
	public BCigdBonusLevelOTO fillBonusLevelOTO(
			BCigdBonusLevelOTO aBonusLevelOTO,
			BCcBonusLevelEO aBonusLevelEO,
			int aBonusLevelNumber,
			Integer aVolumeTo) {

		String bonusLevelIdent = resolveBonusLevelIdent(aBonusLevelNumber);

		aBonusLevelOTO.setBonusLevelId(aBonusLevelEO.getBonusLevelId());
		aBonusLevelOTO.setBonusLevelIdent(bonusLevelIdent);
		aBonusLevelOTO.setBonusLevelName(
				BCsLocalizator.getText(
						BCrgPSAFSBundle.BONUS_FACADE_BONUSLEVEL_NAME,
						aBonusLevelNumber));
		aBonusLevelOTO.setBonusValue(aBonusLevelEO.getBonusValue());
		aBonusLevelOTO.setVolumeFrom(aBonusLevelEO.getVolumeFrom());
		aBonusLevelOTO.setVolumeTo(aVolumeTo);

		return aBonusLevelOTO;
	}

	/**
	 * fills {@link BCiBonusLevelOTO}
	 *
	 * @param aBonusLevelOTO OTO to fill
	 * @param aBonusLevelNumber bonus level number
	 * @return filled OTO
	 */
	public BCigdBonusLevelOTO fillBonusLevelOTOForNew(
			BCigdBonusLevelOTO aBonusLevelOTO,
			int aBonusLevelNumber) {

		String bonusLevelIdent = resolveBonusLevelIdent(aBonusLevelNumber);

		aBonusLevelOTO.setBonusLevelId(null);
		aBonusLevelOTO.setBonusLevelIdent(bonusLevelIdent);
		aBonusLevelOTO.setBonusLevelName(
				BCsLocalizator.getText(
						BCrgPSAFSBundle.BONUS_FACADE_BONUSLEVEL_NAME,
						aBonusLevelNumber));
		aBonusLevelOTO.setBonusValue(null);
		aBonusLevelOTO.setVolumeFrom(null);
		aBonusLevelOTO.setVolumeTo(null);

		return aBonusLevelOTO;
	}

	private String resolveBonusLevelIdent(int aBonusLevelNumber) {
		return "level" + aBonusLevelNumber;
	}

	/**
	 * Fills {@link BCiBonusCarModelItemOTO}
	 *
	 * @param aBonusCarModelItemOTO TO to fill
	 * @param aBonusCarModelEO bonus car model EO
	 * @param aCarLineName car line name
	 * @param aBonusValueMap bonus value map
	 * @param aBonusCarModelRemovalPermissionLevel bonus car model removal permission level
	 * @return filled TO
	 */
	public BCigdBonusCarModelItemOTO fillBonusCarModelItemOTO(
			BCigdBonusCarModelItemOTO aBonusCarModelItemOTO,
			BCcBonusCarModelEO aBonusCarModelEO,
			String aCarLineName,
			Map<String, BigDecimal> aBonusValueMap,
			BCnPermissionLevel aBonusCarModelRemovalPermissionLevel) {

		BCcCarModelEO carModelEO = aBonusCarModelEO.getCarModel();

		aBonusCarModelItemOTO.setCarModelId(carModelEO.getCarModelId());
		aBonusCarModelItemOTO.setCarModelCode(carModelEO.getCarModelCode());
		aBonusCarModelItemOTO.setCarModelName(carModelEO.getCarModelName());
		aBonusCarModelItemOTO.setCarModelType(carModelEO.getCarModelType());
		aBonusCarModelItemOTO.setCarLineName(aCarLineName);
		aBonusCarModelItemOTO.setTargetVolume(aBonusCarModelEO.getTargetVolume());
		aBonusCarModelItemOTO.setPricePerCar(aBonusCarModelEO.getBonus().getPricePerCar());
		aBonusCarModelItemOTO.setCurrentPaidVolume(0);
		aBonusCarModelItemOTO.setCurrentVolume(0);

		aBonusCarModelItemOTO.setBonusValueMap(aBonusValueMap);

		aBonusCarModelItemOTO.setBonusCarModelRemovalPermissionLevel(aBonusCarModelRemovalPermissionLevel);

		return aBonusCarModelItemOTO;
	}

	/**
	 * Fills {@link BCiBonusCarModelItemOTO}
	 *
	 * @param aBonusCarModelItemOTO TO to fill
	 * @param aBonusEO bonus EO
	 * @param aCarModelEO car model EO
	 * @param aCarLineName car line name
	 * @param aBonusValueMap bonus value map
	 * @param aBonusCarModelRemovalPermissionLevel bonus car model removal permission level
	 * @return filled TO
	 */
	public BCigdBonusCarModelItemOTO fillBonusCarModelItemOTOForNewCarModel(
			BCigdBonusCarModelItemOTO aBonusCarModelItemOTO,
			BCcBonusEO aBonusEO,
			BCcCarModelEO aCarModelEO,
			String aCarLineName,
			Map<String, BigDecimal> aBonusValueMap,
			BCnPermissionLevel aBonusCarModelRemovalPermissionLevel) {

		aBonusCarModelItemOTO.setCarModelId(aCarModelEO.getCarModelId());
		aBonusCarModelItemOTO.setCarModelCode(aCarModelEO.getCarModelCode());
		aBonusCarModelItemOTO.setCarModelName(aCarModelEO.getCarModelName());
		aBonusCarModelItemOTO.setCarModelType(aCarModelEO.getCarModelType());
		aBonusCarModelItemOTO.setCarLineName(aCarLineName);
		aBonusCarModelItemOTO.setTargetVolume(null);
		aBonusCarModelItemOTO.setPricePerCar(aBonusEO.getPricePerCar());
		aBonusCarModelItemOTO.setCurrentPaidVolume(0);
		aBonusCarModelItemOTO.setCurrentVolume(0);

		aBonusCarModelItemOTO.setBonusValueMap(aBonusValueMap);

		aBonusCarModelItemOTO.setBonusCarModelRemovalPermissionLevel(aBonusCarModelRemovalPermissionLevel);

		return aBonusCarModelItemOTO;
	}

	/**
	 * Fills {@link BCiBonusCarModelAdditionResultOTO}
	 *
	 * @param aBonusCarModelAdditionResultOTO TO to fill
	 * @param aBonusCarModelItemOTO bonus car model item OTO
	 * @param aRelevantCarModel is relevant car model
	 * @return filled TO
	 */
	public BCigdBonusCarModelAdditionResultOTO fillBonusCarModelAdditionResultOTO(
			BCcgdBonusCarModelAdditionResultOTO aBonusCarModelAdditionResultOTO,
			BCiBonusCarModelItemOTO aBonusCarModelItemOTO,
			boolean aRelevantCarModel) {

		aBonusCarModelAdditionResultOTO.setBonusCarModelItem(aBonusCarModelItemOTO);
		aBonusCarModelAdditionResultOTO.setRelevantCarModel(aRelevantCarModel);

		return aBonusCarModelAdditionResultOTO;
	}

	/**
	 * Fills {@link BCiBonusConfigurationValidationResultOTO}
	 *
	 * @param aBonusConfigurationValidationResultOTO TO to fill
	 * @param aSuccess success
	 * @param aMessage message
	 * @param aBonusValueType bonus value type
	 * @param aViewBonusCarModelListPermissionLevel view bonus car model list permission level
	 * @param aCurrentPaidVolumeFieldPermissionLevel current paid volume field permission level
	 * @param aPricePerCarFieldPermissionLevel price per car field permission level
	 * @return filled TO
	 */
	public BCigdBonusConfigurationValidationResultOTO fillBonusConfigurationValidationResultOTO(
			BCigdBonusConfigurationValidationResultOTO aBonusConfigurationValidationResultOTO,
			boolean aSuccess,
			String aMessage,
			BCnBonusValueType aBonusValueType,
			BCnPermissionLevel aViewBonusCarModelListPermissionLevel,
			BCnPermissionLevel aCurrentPaidVolumeFieldPermissionLevel,
			BCnPermissionLevel aPricePerCarFieldPermissionLevel) {

		aBonusConfigurationValidationResultOTO.setSuccess(aSuccess);
		aBonusConfigurationValidationResultOTO.setMessage(aMessage);
		aBonusConfigurationValidationResultOTO.setBonusValueType(aBonusValueType);
		aBonusConfigurationValidationResultOTO.setViewBonusCarModelListPermissionLevel(aViewBonusCarModelListPermissionLevel);
		aBonusConfigurationValidationResultOTO.setCurrentPaidVolumeFieldPermissionLevel(aCurrentPaidVolumeFieldPermissionLevel);
		aBonusConfigurationValidationResultOTO.setPricePerCarFieldPermissionLevel(aPricePerCarFieldPermissionLevel);

		return aBonusConfigurationValidationResultOTO;
	}

	/**
	 * Fills {@link BCiAvailableBonusCarModelOTO}
	 *
	 * @param aAvailableBonusCarModelOTO TO to fill
	 * @param aCarModelEO car model name
	 * @param aBonusCarModel bonus car model
	 * @return filled TO
	 */
	public BCigdAvailableBonusCarModelOTO fillAvailableBonusCarModelOTO(
			BCigdAvailableBonusCarModelOTO aAvailableBonusCarModelOTO,
			BCcCarModelEO aCarModelEO,
			boolean aBonusCarModel) {

		aAvailableBonusCarModelOTO.setBonusProtocolCarModel(aBonusCarModel);

		fillCarModelKeyValueOTO(aAvailableBonusCarModelOTO, aCarModelEO);

		return aAvailableBonusCarModelOTO;
	}

	/**
	 * Fills {@link com.bcpraha.common.common.BCiKeyValueOTO}
	 *
	 * @param aKeyValueOTO TO to fill
	 * @param aCarModelEO car model EO
	 * @return Filled OTO
	 */
	public BCigdKeyValueOTO<BCcDataId, String> fillCarModelKeyValueOTO(
			BCigdKeyValueOTO<BCcDataId, String> aKeyValueOTO,
			BCcCarModelEO aCarModelEO) {

		fillKeyValueOTO(
				aKeyValueOTO,
				aCarModelEO.getCarModelId(),
				BCsCommonUtils.concatenateValues(" - ", aCarModelEO.getCarModelCode(), aCarModelEO.getCarModelName()));
		return aKeyValueOTO;
	}

	/**
	 * Fills {@link BCiBonusExclusionsDataOTO}
	 *
	 * @param aBonusExclusionsDataOTO OTO to fill
	 * @param aBonusEO bonus EO
	 * @param aCarUtilizationExclusionCondition car utilization exclusion condition
	 * @param aCustomerExclusionConditionOTO customer exclusion condition OTO
	 * @param aCustomerSubsidiaryExclusionCondition customer subsidiary exclusion condition
	 * @param aLeaserExclusionCondition leaser exclusion condition
	 * @param aCarModelExclusionCondition car model exclusion condition
	 * @param aBonusExclusionsDataModificationPermissionLevel bonus customer recipient data modification permission level
	 * @return filled OTO
	 */
	public BCigdBonusExclusionsDataOTO fillBonusExclusionsDataOTO(
			BCigdBonusExclusionsDataOTO aBonusExclusionsDataOTO,
			BCcBonusEO aBonusEO,
			BCiCarUtilizationExclusionConditionOTO aCarUtilizationExclusionCondition,
			BCiCustomerExclusionConditionOTO aCustomerExclusionConditionOTO,
			BCiCustomerSubsidiaryExclusionConditionOTO aCustomerSubsidiaryExclusionCondition,
			BCiLeaserExclusionConditionOTO aLeaserExclusionCondition,
			BCiCarModelExclusionConditionOTO aCarModelExclusionCondition,
			BCnPermissionLevel aBonusExclusionsDataModificationPermissionLevel) {

		aBonusExclusionsDataOTO.setBonusId(aBonusEO.getBonusId());
		aBonusExclusionsDataOTO.setChangeTimestamp(aBonusEO.getChangeTimestamp());

		aBonusExclusionsDataOTO.setCarUtilizationExclusionCondition(aCarUtilizationExclusionCondition);
		aBonusExclusionsDataOTO.setCustomerExclusionCondition(aCustomerExclusionConditionOTO);
		aBonusExclusionsDataOTO.setCarModelExclusionCondition(aCarModelExclusionCondition);
		aBonusExclusionsDataOTO.setCustomerSubsidiaryExclusionCondition(aCustomerSubsidiaryExclusionCondition);
		aBonusExclusionsDataOTO.setLeaserExclusionCondition(aLeaserExclusionCondition);

		aBonusExclusionsDataOTO.setBonusExclusionsDataModificationPermissionLevel(
				aBonusExclusionsDataModificationPermissionLevel);

		return aBonusExclusionsDataOTO;
	}

	/**
	 * Fills {@link BCiBonusExclusionConditionOTO}
	 *
	 * @param aBonusExclusionConditionOTO TO to fill
	 * @param aBonusExclusionEO Source data
	 * @param aBonusExclusionConditionPermissionLevel the permission level
	 * @return Filled OTO
	 */
	public BCigdBonusExclusionConditionOTO fillBonusExclusionConditionOTO(
			BCigdBonusExclusionConditionOTO aBonusExclusionConditionOTO,
			BCcBonusExclusionEO aBonusExclusionEO,
			BCnPermissionLevel aBonusExclusionConditionPermissionLevel) {

		aBonusExclusionConditionOTO.setExclusionType(aBonusExclusionEO == null ? null : aBonusExclusionEO.getBonusExclusionType());
		aBonusExclusionConditionOTO.setValidSince(aBonusExclusionEO == null ? null : aBonusExclusionEO.getValidSince());
		aBonusExclusionConditionOTO.setValidUntil(aBonusExclusionEO == null ? null : aBonusExclusionEO.getValidUntil());

		aBonusExclusionConditionOTO.setBonusExclusionConditionPermissionLevel(aBonusExclusionConditionPermissionLevel);

		return aBonusExclusionConditionOTO;
	}

	/**
	 * Fills {@link BCiBonusExclusionListConditionOTO}
	 *
	 * @param aBonusExclusionListConditionOTO TO to fill
	 * @param aItemList Source data
	 * @param aBonusExclusionEO Source data
	 * @param aBonusExclusionConditionPermissionLevel the permission level
	 * @param aExclusionItemAddingPermissionLevel the permission level
	 * @param <T> exclusion condition type
	 * @return Filled OTO
	 */
	public <T extends BCiBonusExclusionConditionItemOTO> BCigdBonusExclusionListConditionOTO<T> fillBonusExclusionListConditionOTO(
			BCigdBonusExclusionListConditionOTO<T> aBonusExclusionListConditionOTO,
			List<T> aItemList,
			BCcBonusExclusionEO aBonusExclusionEO,
			BCnPermissionLevel aBonusExclusionConditionPermissionLevel,
			BCnPermissionLevel aExclusionItemAddingPermissionLevel) {

		fillBonusExclusionConditionOTO(aBonusExclusionListConditionOTO, aBonusExclusionEO, aBonusExclusionConditionPermissionLevel);

		aBonusExclusionListConditionOTO.setItemList(aItemList);
		aBonusExclusionListConditionOTO.setExclusionItemAddingPermissionLevel(aExclusionItemAddingPermissionLevel);

		return aBonusExclusionListConditionOTO;
	}

	/**
	 * Fills {@link BCiBonusExclusionConditionItemOTO}
	 *
	 * @param aBonusExclusionConditionItemOTO TO to fill
	 * @param aExclusionDescription Source data
	 * @param aCreatedAt Source data
	 * @param aChangedAt Source data
	 * @param aCreatedBy Source data
	 * @param aChangedBy Source data
	 * @param aBonusExclusionItemRemovalPermissionLevel the permission level
	 * @return Filled OTO
	 */
	public BCigdBonusExclusionConditionItemOTO fillBonusExclusionConditionItemOTO(
			BCigdBonusExclusionConditionItemOTO aBonusExclusionConditionItemOTO,
			String aExclusionDescription,
			Date aCreatedAt,
			Date aChangedAt,
			BCcUserEO aCreatedBy,
			BCcUserEO aChangedBy,
			BCnPermissionLevel aBonusExclusionItemRemovalPermissionLevel) {

		aBonusExclusionConditionItemOTO.setExclusionDescription(aExclusionDescription);
		aBonusExclusionConditionItemOTO.setCreatedAt(aCreatedAt);
		aBonusExclusionConditionItemOTO.setChangedAt(aChangedAt);

		aBonusExclusionConditionItemOTO.setCreatedByUserName(resolveDisplayName(aCreatedBy));
		aBonusExclusionConditionItemOTO.setChangedByUserName(resolveDisplayName(aChangedBy));

		aBonusExclusionConditionItemOTO.setExclusionItemRemovalPermissionLevel(aBonusExclusionItemRemovalPermissionLevel);

		return aBonusExclusionConditionItemOTO;
	}

	/**
	 * Fills {@link BCiCarUtilizationExclusionConditionOTO}
	 *
	 * @param aCarUtilizationExclusionConditionOTO TO to fill
	 * @param aBonusCarUtilizationExclusionEO Source data
	 * @param aBonusExclusionConditionPermissionLevel the permission level
	 * @return Filled OTO
	 */
	public BCigdCarUtilizationExclusionConditionOTO fillCarUtilizationExclusionConditionOTO(
			BCigdCarUtilizationExclusionConditionOTO aCarUtilizationExclusionConditionOTO,
			BCcBonusCarUtilizationExclusionEO aBonusCarUtilizationExclusionEO,
			BCnPermissionLevel aBonusExclusionConditionPermissionLevel) {

		fillBonusExclusionConditionOTO(
				aCarUtilizationExclusionConditionOTO,
				aBonusCarUtilizationExclusionEO,
				aBonusExclusionConditionPermissionLevel);

		aCarUtilizationExclusionConditionOTO.setCarUtilizationType(
				aBonusCarUtilizationExclusionEO == null ? null : aBonusCarUtilizationExclusionEO.getCarUtilizationType());

		return aCarUtilizationExclusionConditionOTO;
	}

	/**
	 * Fills {@link BCiCustomerExclusionItemOTO}
	 *
	 * @param aCustomerExclusionItemOTO TO to fill
	 * @param aBonusExcludedCustomerEO Source data
	 * @param aBonusExclusionItemRemovalPermissionLevel the permission level
	 * @return Filled OTO
	 */
	public BCigdCustomerExclusionItemOTO fillCustomerExclusionItemOTO(
			BCigdCustomerExclusionItemOTO aCustomerExclusionItemOTO,
			BCcBonusExcludedCustomerEO aBonusExcludedCustomerEO,
			BCnPermissionLevel aBonusExclusionItemRemovalPermissionLevel) {

		fillCustomerExclusionItemOTO(
				aCustomerExclusionItemOTO,
				aBonusExcludedCustomerEO.getCustomer(),
				aBonusExcludedCustomerEO.getDescription(),
				aBonusExcludedCustomerEO.getCreatedAt(),
				aBonusExcludedCustomerEO.getChangedAt(),
				aBonusExcludedCustomerEO.getCreatedBy(),
				aBonusExcludedCustomerEO.getChangedBy(),
				aBonusExclusionItemRemovalPermissionLevel);

		return aCustomerExclusionItemOTO;
	}

	/**
	 * Fills {@link BCiCustomerExclusionItemOTO}
	 *
	 * @param aCustomerExclusionItemOTO TO to fill
	 * @param aCustomerEO Source data
	 * @param aDescription Source data
	 * @param aCreatedAt Source data
	 * @param aChangedAt Source data
	 * @param aCreatedBy Source data
	 * @param aChangedBy Source data
	 * @param aBonusExclusionItemRemovalPermissionLevel the permission level
	 * @return Filled OTO
	 */
	public BCigdCustomerExclusionItemOTO fillCustomerExclusionItemOTO(
			BCigdCustomerExclusionItemOTO aCustomerExclusionItemOTO,
			BCcCustomerEO aCustomerEO,
			String aDescription,
			Date aCreatedAt,
			Date aChangedAt,
			BCcUserEO aCreatedBy,
			BCcUserEO aChangedBy,
			BCnPermissionLevel aBonusExclusionItemRemovalPermissionLevel) {

		fillBonusExclusionConditionItemOTO(
				aCustomerExclusionItemOTO,
				aDescription,
				aCreatedAt,
				aChangedAt,
				aCreatedBy,
				aChangedBy,
				aBonusExclusionItemRemovalPermissionLevel);

		aCustomerExclusionItemOTO.setCustomerId(aCustomerEO.getCustomerId());
		aCustomerExclusionItemOTO.setCustomerCode(aCustomerEO.getCustomerCode());
		aCustomerExclusionItemOTO.setCustomerNationalIdent(aCustomerEO.getCustomerNationalIdent());
		aCustomerExclusionItemOTO.setCustomerLegalName(aCustomerEO.getCustomerLegalName());

		return aCustomerExclusionItemOTO;
	}

	/**
	 * Fills {@link BCiCustomerExclusionConditionOTO}
	 *
	 * @param aCustomerExclusionConditionOTO TO to fill
	 * @param aItemList Source data
	 * @param aBonusExclusionEO Source data
	 * @param aBonusExclusionConditionPermissionLevel the permission level
	 * @param aExclusionItemAddingPermissionLevel the permission level
	 * @return Filled OTO
	 */
	public BCigdCustomerExclusionConditionOTO fillCustomerExclusionConditionOTO(
			BCigdCustomerExclusionConditionOTO aCustomerExclusionConditionOTO,
			List<BCiCustomerExclusionItemOTO> aItemList,
			BCcBonusExclusionEO aBonusExclusionEO,
			BCnPermissionLevel aBonusExclusionConditionPermissionLevel,
			BCnPermissionLevel aExclusionItemAddingPermissionLevel) {

		fillBonusExclusionListConditionOTO(
				aCustomerExclusionConditionOTO,
				aItemList,
				aBonusExclusionEO,
				aBonusExclusionConditionPermissionLevel,
				aExclusionItemAddingPermissionLevel);

		return aCustomerExclusionConditionOTO;
	}

	/**
	 * Fills {@link BCiCustomerSubsidiaryExclusionItemOTO}
	 *
	 * @param aCustomerSubsidiaryExclusionItemOTO TO to fill
	 * @param aBonusExcludedCustomerEO Source data
	 * @param aBonusExclusionItemRemovalPermissionLevel the permission level
	 * @return Filled OTO
	 */
	public BCigdCustomerSubsidiaryExclusionItemOTO fillCustomerSubsidiaryExclusionItemOTO(
			BCigdCustomerSubsidiaryExclusionItemOTO aCustomerSubsidiaryExclusionItemOTO,
			BCcBonusExcludedCustomerEO aBonusExcludedCustomerEO,
			BCnPermissionLevel aBonusExclusionItemRemovalPermissionLevel) {

		fillCustomerSubsidiaryExclusionItemOTO(
				aCustomerSubsidiaryExclusionItemOTO,
				aBonusExcludedCustomerEO.getCustomer(),
				aBonusExcludedCustomerEO.getDescription(),
				aBonusExcludedCustomerEO.getCreatedAt(),
				aBonusExcludedCustomerEO.getChangedAt(),
				aBonusExcludedCustomerEO.getCreatedBy(),
				aBonusExcludedCustomerEO.getChangedBy(),
				aBonusExclusionItemRemovalPermissionLevel);

		return aCustomerSubsidiaryExclusionItemOTO;
	}

	/**
	 * Fills {@link BCiCustomerSubsidiaryExclusionItemOTO}
	 *
	 * @param aCustomerSubsidiaryExclusionItemOTO TO to fill
	 * @param aExcludedCustomerEO Source data
	 * @param aDescription Source data
	 * @param aCreatedAt Source data
	 * @param aChangedAt Source data
	 * @param aCreatedBy Source data
	 * @param aChangedBy Source data
	 * @param aBonusExclusionItemRemovalPermissionLevel the permission level
	 * @return Filled OTO
	 */
	public BCigdCustomerSubsidiaryExclusionItemOTO fillCustomerSubsidiaryExclusionItemOTO(
			BCigdCustomerSubsidiaryExclusionItemOTO aCustomerSubsidiaryExclusionItemOTO,
			BCcCustomerEO aExcludedCustomerEO,
			String aDescription,
			Date aCreatedAt,
			Date aChangedAt,
			BCcUserEO aCreatedBy,
			BCcUserEO aChangedBy,
			BCnPermissionLevel aBonusExclusionItemRemovalPermissionLevel) {

		fillBonusExclusionConditionItemOTO(
				aCustomerSubsidiaryExclusionItemOTO,
				aDescription,
				aCreatedAt,
				aChangedAt,
				aCreatedBy,
				aChangedBy,
				aBonusExclusionItemRemovalPermissionLevel);

		aCustomerSubsidiaryExclusionItemOTO.setCustomerId(aExcludedCustomerEO.getCustomerId());
		aCustomerSubsidiaryExclusionItemOTO.setCustomerCode(aExcludedCustomerEO.getCustomerCode());
		aCustomerSubsidiaryExclusionItemOTO.setCustomerNationalIdent(aExcludedCustomerEO.getCustomerNationalIdent());
		aCustomerSubsidiaryExclusionItemOTO.setCustomerLegalName(aExcludedCustomerEO.getCustomerLegalName());

		return aCustomerSubsidiaryExclusionItemOTO;
	}

	/**
	 * Fills {@link BCiCustomerSubsidiaryExclusionConditionOTO}
	 *
	 * @param aCustomerSubsidiaryExclusionConditionOTO TO to fill
	 * @param aItemList Source data
	 * @param aBonusExclusionEO Source data
	 * @param aBonusExclusionConditionPermissionLevel the permission level
	 * @param aExclusionItemAddingPermissionLevel the permission level
	 * @return Filled OTO
	 */
	public BCigdCustomerSubsidiaryExclusionConditionOTO fillCustomerSubsidiaryExclusionConditionOTO(
			BCigdCustomerSubsidiaryExclusionConditionOTO aCustomerSubsidiaryExclusionConditionOTO,
			List<BCiCustomerSubsidiaryExclusionItemOTO> aItemList,
			BCcBonusExclusionEO aBonusExclusionEO,
			BCnPermissionLevel aBonusExclusionConditionPermissionLevel,
			BCnPermissionLevel aExclusionItemAddingPermissionLevel) {

		fillBonusExclusionListConditionOTO(
				aCustomerSubsidiaryExclusionConditionOTO,
				aItemList,
				aBonusExclusionEO,
				aBonusExclusionConditionPermissionLevel,
				aExclusionItemAddingPermissionLevel);

		return aCustomerSubsidiaryExclusionConditionOTO;
	}

	/**
	 * Fills {@link BCiLeaserExclusionItemOTO}
	 *
	 * @param aLeaserExclusionItemOTO TO to fill
	 * @param aBonusExcludedCustomerEO Source data
	 * @param aBonusExclusionItemRemovalPermissionLevel the permission level
	 * @return Filled OTO
	 */
	public BCigdLeaserExclusionItemOTO fillLeaserExclusionItemOTO(
			BCigdLeaserExclusionItemOTO aLeaserExclusionItemOTO,
			BCcBonusExcludedCustomerEO aBonusExcludedCustomerEO,
			BCnPermissionLevel aBonusExclusionItemRemovalPermissionLevel) {

		fillLeaserExclusionItemOTO(
				aLeaserExclusionItemOTO,
				aBonusExcludedCustomerEO.getCustomer(),
				aBonusExcludedCustomerEO.getDescription(),
				aBonusExcludedCustomerEO.getCreatedAt(),
				aBonusExcludedCustomerEO.getChangedAt(),
				aBonusExcludedCustomerEO.getCreatedBy(),
				aBonusExcludedCustomerEO.getChangedBy(),
				aBonusExclusionItemRemovalPermissionLevel);

		return aLeaserExclusionItemOTO;
	}

	/**
	 * Fills {@link BCiLeaserExclusionItemOTO}
	 *
	 * @param aLeaserExclusionItemOTO TO to fill
	 * @param aLeaserEO Source data
	 * @param aDescription Source data
	 * @param aCreatedAt Source data
	 * @param aChangedAt Source data
	 * @param aCreatedBy Source data
	 * @param aChangedBy Source data
	 * @param aBonusExclusionItemRemovalPermissionLevel the permission level
	 * @return Filled OTO
	 */
	public BCigdLeaserExclusionItemOTO fillLeaserExclusionItemOTO(
			BCigdLeaserExclusionItemOTO aLeaserExclusionItemOTO,
			BCcCustomerEO aLeaserEO,
			String aDescription,
			Date aCreatedAt,
			Date aChangedAt,
			BCcUserEO aCreatedBy,
			BCcUserEO aChangedBy,
			BCnPermissionLevel aBonusExclusionItemRemovalPermissionLevel) {

		fillBonusExclusionConditionItemOTO(
				aLeaserExclusionItemOTO,
				aDescription,
				aCreatedAt,
				aChangedAt,
				aCreatedBy,
				aChangedBy,
				aBonusExclusionItemRemovalPermissionLevel);

		aLeaserExclusionItemOTO.setLeaserId(aLeaserEO.getCustomerId());
		aLeaserExclusionItemOTO.setCustomerCode(aLeaserEO.getCustomerCode());
		aLeaserExclusionItemOTO.setCustomerNationalIdent(aLeaserEO.getCustomerNationalIdent());
		aLeaserExclusionItemOTO.setCustomerLegalName(aLeaserEO.getCustomerLegalName());

		return aLeaserExclusionItemOTO;
	}

	/**
	 * Fills {@link BCiLeaserExclusionConditionOTO}
	 *
	 * @param aLeaserExclusionConditionOTO TO to fill
	 * @param aItemList Source data
	 * @param aBonusExclusionEO Source data
	 * @param aBonusExclusionConditionPermissionLevel the permission level
	 * @param aExclusionItemAddingPermissionLevel the permission level
	 * @return Filled OTO
	 */
	public BCigdLeaserExclusionConditionOTO fillLeaserExclusionConditionOTO(
			BCigdLeaserExclusionConditionOTO aLeaserExclusionConditionOTO,
			List<BCiLeaserExclusionItemOTO> aItemList,
			BCcBonusExclusionEO aBonusExclusionEO,
			BCnPermissionLevel aBonusExclusionConditionPermissionLevel,
			BCnPermissionLevel aExclusionItemAddingPermissionLevel) {

		fillBonusExclusionListConditionOTO(
				aLeaserExclusionConditionOTO,
				aItemList,
				aBonusExclusionEO,
				aBonusExclusionConditionPermissionLevel,
				aExclusionItemAddingPermissionLevel);

		return aLeaserExclusionConditionOTO;
	}

	/**
	 * Fills {@link BCiCarModelExclusionItemOTO}
	 *
	 * @param aCarModelExclusionItemOTO TO to fill
	 * @param aBonusExcludedCarModelEO Source data
	 * @param aBonusExclusionItemRemovalPermissionLevel the permission level
	 * @return Filled OTO
	 */
	public BCigdCarModelExclusionItemOTO fillCarModelExclusionItemOTO(
			BCigdCarModelExclusionItemOTO aCarModelExclusionItemOTO,
			BCcBonusExcludedCarModelEO aBonusExcludedCarModelEO,
			BCnPermissionLevel aBonusExclusionItemRemovalPermissionLevel) {

		fillCarModelExclusionItemOTO(
				aCarModelExclusionItemOTO,
				aBonusExcludedCarModelEO.getCarModel(),
				aBonusExcludedCarModelEO.getDescription(),
				aBonusExcludedCarModelEO.getCreatedAt(),
				aBonusExcludedCarModelEO.getChangedAt(),
				aBonusExcludedCarModelEO.getCreatedBy(),
				aBonusExcludedCarModelEO.getChangedBy(),
				aBonusExclusionItemRemovalPermissionLevel);

		return aCarModelExclusionItemOTO;
	}

	/**
	 * Fills {@link BCiCarModelExclusionItemOTO}
	 *
	 * @param aCarModelExclusionItemOTO TO to fill
	 * @param aExcludedCarModelEO Source data
	 * @param aDescription Source data
	 * @param aCreatedAt Source data
	 * @param aChangedAt Source data
	 * @param aCreatedBy Source data
	 * @param aChangedBy Source data
	 * @param aBonusExclusionItemRemovalPermissionLevel the permission level
	 * @return Filled OTO
	 */
	public BCigdCarModelExclusionItemOTO fillCarModelExclusionItemOTO(
			BCigdCarModelExclusionItemOTO aCarModelExclusionItemOTO,
			BCcCarModelEO aExcludedCarModelEO,
			String aDescription,
			Date aCreatedAt,
			Date aChangedAt,
			BCcUserEO aCreatedBy,
			BCcUserEO aChangedBy,
			BCnPermissionLevel aBonusExclusionItemRemovalPermissionLevel) {

		fillBonusExclusionConditionItemOTO(
				aCarModelExclusionItemOTO,
				aDescription,
				aCreatedAt,
				aChangedAt,
				aCreatedBy,
				aChangedBy,
				aBonusExclusionItemRemovalPermissionLevel);

		aCarModelExclusionItemOTO.setCarModelId(aExcludedCarModelEO.getCarModelId());
		aCarModelExclusionItemOTO.setCarModelCode(aExcludedCarModelEO.getCarModelCode());
		aCarModelExclusionItemOTO.setCarModelName(aExcludedCarModelEO.getCarModelName());

		return aCarModelExclusionItemOTO;
	}

	/**
	 * Fills {@link BCiCarModelExclusionConditionOTO}
	 *
	 * @param aCarModelExclusionConditionOTO TO to fill
	 * @param aItemList Source data
	 * @param aBonusExclusionEO Source data
	 * @param aBonusExclusionConditionPermissionLevel the permission level
	 * @param aExclusionItemAddingPermissionLevel the permission level
	 * @return Filled OTO
	 */
	public BCigdCarModelExclusionConditionOTO fillCarModelExclusionConditionOTO(
			BCigdCarModelExclusionConditionOTO aCarModelExclusionConditionOTO,
			List<BCiCarModelExclusionItemOTO> aItemList,
			BCcBonusExclusionEO aBonusExclusionEO,
			BCnPermissionLevel aBonusExclusionConditionPermissionLevel,
			BCnPermissionLevel aExclusionItemAddingPermissionLevel) {

		fillBonusExclusionListConditionOTO(
				aCarModelExclusionConditionOTO,
				aItemList,
				aBonusExclusionEO,
				aBonusExclusionConditionPermissionLevel,
				aExclusionItemAddingPermissionLevel);

		return aCarModelExclusionConditionOTO;
	}

	/**
	 * Fills {@link BCiBonusPaymentDataOTO}
	 *
	 * @param aBonusPaymentDataOTO TO to fill
	 * @param aBonusEO bonus EO
	 * @param aBonusCustomerRecipientOTO bonus customer recipient
	 * @param aBonusPaymentModificationPermissionLevel the permission level
	 * @return Filled OTO
	 */
	public BCigdBonusPaymentDataOTO fillBonusPaymentDataOTO(
			BCigdBonusPaymentDataOTO aBonusPaymentDataOTO,
			BCcBonusEO aBonusEO,
			BCiBonusCustomerRecipientKeyValueOTO aBonusCustomerRecipientOTO,
			BCnPermissionLevel aBonusPaymentModificationPermissionLevel) {

		aBonusPaymentDataOTO.setBonusId(aBonusEO.getBonusId());
		aBonusPaymentDataOTO.setPaymentScheduleType(aBonusEO.getBonusPaymentScheduleType());
		aBonusPaymentDataOTO.setPaymentRecipientType(aBonusEO.getBonusPaymentRecipientType());
		aBonusPaymentDataOTO.setCustomerPaymentRecipient(aBonusCustomerRecipientOTO);
		aBonusPaymentDataOTO.setBonusPaymentModificationPermissionLevel(aBonusPaymentModificationPermissionLevel);
		aBonusPaymentDataOTO.setChangeTimestamp(aBonusEO.getChangeTimestamp());

		return aBonusPaymentDataOTO;
	}

	/**
	 * Fills {@link BCiBonusCustomerRecipientKeyValueOTO}
	 *
	 * @param aBonusCustomerRecipientKeyValueOTO TO to fill
	 * @param aCustomerEO customer EO
	 * @return Filled OTO
	 */
	public BCigdBonusCustomerRecipientKeyValueOTO fillBonusCustomerRecipientKeyValueOTO(
			BCigdBonusCustomerRecipientKeyValueOTO aBonusCustomerRecipientKeyValueOTO,
			BCcCustomerEO aCustomerEO) {

		customerTOHelper.fillCustomerKeyValueOTO(aBonusCustomerRecipientKeyValueOTO, aCustomerEO);

		aBonusCustomerRecipientKeyValueOTO.setStreetAndNumber(BCsCommonUtils.resolveStreetAndNumber(
				aCustomerEO.getStreet(),
				aCustomerEO.getStreetNumber()));
		aBonusCustomerRecipientKeyValueOTO.setZipAndCity(BCsCommonUtils.resolveZipAndCity(aCustomerEO.getZip(), aCustomerEO.getCity()));

		return aBonusCustomerRecipientKeyValueOTO;
	}

	/**
	 * Fills {@link BCiBonusModificationResultOTO}
	 *
	 * @param aBonusModificationResultOTO TO to fill
	 * @param aProtocolList protocol list
	 * @return filled TO
	 */
	public BCigdBonusModificationResultOTO fillBonusModificationResultOTO(
			BCigdBonusModificationResultOTO aBonusModificationResultOTO,
			Set<BCcProtocolEO> aProtocolList) {

		List<String> list = aProtocolList != null
				? aProtocolList.stream()
				.map(aProtocolEO ->
						String.join(
								", ",
								aProtocolEO.getProtocolCode(),
								aProtocolEO.getCustomer().getCustomerCode(),
								aProtocolEO.getCustomer().getCustomerLegalName()))
				.sorted(Comparator.naturalOrder())
				.collect(Collectors.toList())
				: Collections.emptyList();
		aBonusModificationResultOTO.setInvalidatedProfitabilityStudyList(list);

		return aBonusModificationResultOTO;
	}

	/**
	 * Fills {@link BCiBonusReportInfoItemOTO}
	 *
	 * @param aBonusReportInfoItemOTO TO to fill
	 * @param aBonusEO bonus EO
	 * @param aBonusValidityRange the bonus validity range
	 * @param aBonusReportState bonus report state
	 * @param aIsSelected is selected
	 * @return filled OTO
	 */
	public BCigdBonusReportInfoItemOTO fillBonusReportInfoItemOTO(
			BCigdBonusReportInfoItemOTO aBonusReportInfoItemOTO,
			BCcBonusEO aBonusEO,
			BCcDateRange aBonusValidityRange,
			BCnBonusReportState aBonusReportState,
			Boolean aIsSelected) {

		BCnBonusState bonusState = aBonusEO.getBonusState();

		BCnBonusReportBonusStateColor bonusStateColor;
		if (BCnBonusState.EXPIRED.equals(bonusState) || BCnBonusState.CANCELLED.equals(bonusState)) {
			bonusStateColor = BCnBonusReportBonusStateColor.RED;
		}
		else if (BCnBonusState.RELEASED.equals(bonusState) || BCnBonusState.ACTIVE.equals(bonusState)) {
			bonusStateColor = BCnBonusReportBonusStateColor.GREEN;
		}
		else {
			bonusStateColor = BCnBonusReportBonusStateColor.YELLOW;
		}

		aBonusReportInfoItemOTO.setBonusId(aBonusEO.getBonusId());
		aBonusReportInfoItemOTO.setSelected(Boolean.TRUE.equals(aIsSelected));
		aBonusReportInfoItemOTO.setBonusCode(aBonusEO.getBonusCode());
		aBonusReportInfoItemOTO.setMandant(aBonusEO.getMarketMandant().getMandant().getMandant());
		aBonusReportInfoItemOTO.setBonusState(bonusState);
		aBonusReportInfoItemOTO.setBonusStateColor(bonusStateColor);
		aBonusReportInfoItemOTO.setValidSince(aBonusValidityRange.getStartDate());
		aBonusReportInfoItemOTO.setValidUntil(aBonusValidityRange.getEndDate());
		aBonusReportInfoItemOTO.setBonusReportState(aBonusReportState);

		return aBonusReportInfoItemOTO;
	}

	/**
	 * Fills {@link BCiBonusReportDataOTO}
	 *
	 * @param aBonusReportDataOTO OTO to fill
	 * @param aTemplateMarketEO template market EO
	 * @param aLanguageEO language EO
	 * @param aReportLocale the report locale
	 * @param aReportFormattingLocale the report formatting locale
	 * @param aBonusEO bonus EO
	 * @param aValidSince valid since
	 * @param aValidUntil valid until
	 * @param aIsFirstPage is first page
	 * @param aBonusLevelList bonus level list
	 * @param aBonusCarModelList bonus car model list
	 * @param aBonusExclusionUtilizationEO bonus exclusion utilization
	 * @param aBonusExclusionCarModelEO bonus exclusion car model
	 * @param aBonusExclusionCarModelList bonus exclusion car model list
	 * @param aBonusExclusionCustomerSubsidiaryEO bonus exclusion customer subsidiary
	 * @param aBonusExclusionCustomerSubsidiaryList bonus exclusion customer subsidiary list
	 * @param aBonusExclusionLeaserEO bonus exclusion leaser
	 * @param aBonusExclusionLeaserList bonus exclusion leaser list
	 * @param aBonusExclusionCustomerEO bonus exclusion customer
	 * @param aBonusExclusionCustomerList bonus exclusion customer list
	 * @param aBonusProtocolList bonus protocol list
	 * @return filled OTO
	 */
	public BCigdBonusReportDataOTO fillBonusReportDataOTO(
			BCigdBonusReportDataOTO aBonusReportDataOTO,
			BCcMarketEO aTemplateMarketEO,
			BCcLanguageEO aLanguageEO,
			Locale aReportLocale,
			Locale aReportFormattingLocale,
			BCcBonusEO aBonusEO,
			Date aValidSince,
			Date aValidUntil,
			boolean aIsFirstPage,
			List<BCiBonusLevelReportItemOTO> aBonusLevelList,
			List<BCiBonusCarModelReportItemOTO> aBonusCarModelList,
			BCcBonusCarUtilizationExclusionEO aBonusExclusionUtilizationEO,
			BCcBonusExclusionEO aBonusExclusionCarModelEO,
			List<BCiBonusCarModelReportItemOTO> aBonusExclusionCarModelList,
			BCcBonusExclusionEO aBonusExclusionCustomerSubsidiaryEO,
			List<BCiBonusExclusionCustomerReportItemOTO> aBonusExclusionCustomerSubsidiaryList,
			BCcBonusExclusionEO aBonusExclusionLeaserEO,
			List<BCiBonusExclusionCustomerReportItemOTO> aBonusExclusionLeaserList,
			BCcBonusExclusionEO aBonusExclusionCustomerEO,
			List<BCiBonusExclusionCustomerReportItemOTO> aBonusExclusionCustomerList,
			List<BCiBonusProtocolReportItemOTO> aBonusProtocolList) {

		BCcMarketMandantEO marketMandantEO = aBonusEO.getMarketMandant();
		BCcMarketEO marketEO = marketMandantEO.getMarket();
		BCnMandant mandant = marketMandantEO.getMandant().getMandant();

		fillCommonLocalizedReportDataOTO(aBonusReportDataOTO, aTemplateMarketEO, marketEO, aLanguageEO);

		String backColor;
		String foreColor = "#ffffff";

		if (BCnMandant.PEUGEOT.equals(mandant)) {
			backColor = BCsCommonConsts.PEUGEOT_COLOR;
		}
		else if (BCnMandant.CITROEN.equals(mandant)) {
			backColor = BCsCommonConsts.CITROEN_COLOR;
		}
		else if (BCnMandant.DS.equals(mandant)) {
			backColor = BCsCommonConsts.DS_COLOR;
		}
		else if (BCnMandant.OPEL.equals(mandant)) {
			backColor = BCsCommonConsts.OPEL_COLOR;
			foreColor = "#000000";
		}
		else {
			backColor = "#ffffff";
			foreColor = "#000000";
		}

		aBonusReportDataOTO.setIsFirstPage(aIsFirstPage);
		aBonusReportDataOTO.setValidSinceValue(aValidSince != null ? BCsCommonUtils.formatShortDate(
				aValidSince,
				BCsLocaleContextHolder.getTimeZone(),
				aReportFormattingLocale) : null);
		aBonusReportDataOTO.setValidUntilValue(aValidUntil != null ? BCsCommonUtils.formatShortDate(
				aValidUntil,
				BCsLocaleContextHolder.getTimeZone(),
				aReportFormattingLocale) : null);
		aBonusReportDataOTO.setBonusName(aBonusEO.getBonusName());
		aBonusReportDataOTO.setBonusType(BCsLocalizator.getText(aBonusEO.getBonusType().getLocalizationKey(), aReportLocale));
		aBonusReportDataOTO.setBonusValidSinceValue(BCsCommonUtils.formatShortDate(
				aBonusEO.getValidSince(),
				BCsLocaleContextHolder.getTimeZone(),
				aReportFormattingLocale));
		aBonusReportDataOTO.setBonusValidUntilValue(BCsCommonUtils.formatShortDate(
				aBonusEO.getValidUntil(),
				BCsLocaleContextHolder.getTimeZone(),
				aReportFormattingLocale));
		aBonusReportDataOTO.setBonusRecipientType(BCsLocalizator.getText(aBonusEO.getBonusRecipientType().getLocalizationKey(), aReportLocale));
		aBonusReportDataOTO.setBonusCalculationType(
				aBonusEO.getBonusCalculationType() != null
						? BCsLocalizator.getText(aBonusEO.getBonusCalculationType().getLocalizationKey(), aReportLocale)
						: null);
		aBonusReportDataOTO.setReferenceDateType(BCsLocalizator.getText(aBonusEO.getReferenceDateType().getLocalizationKey(), aReportLocale));
		aBonusReportDataOTO.setTotalTargetVolume(aBonusEO.getTotalTargetVolume());
		aBonusReportDataOTO.setBonusPaymentScheduleType(aBonusEO.getBonusPaymentScheduleType() != null
				? BCsLocalizator.getText(aBonusEO.getBonusPaymentScheduleType().getLocalizationKey(), aReportLocale)
				: null);
		aBonusReportDataOTO.setBonusTripartiteSalesInclusionType(aBonusEO.getTripartiteSalesInclusionType() != null
				? BCsLocalizator.getText(aBonusEO.getTripartiteSalesInclusionType().getLocalizationKey(), aReportLocale)
				: null);
		aBonusReportDataOTO.setCurrencySymbol(
				BCnBonusCalculationType.SOLD_PRICE_PERCENTAGE.equals(aBonusEO.getBonusCalculationType())
						|| BCnBonusCalculationType.PRICE_PERCENTAGE.equals(aBonusEO.getBonusCalculationType()) ? "%"
						: marketEO.getCurrency().getCurrencySymbol());
		aBonusReportDataOTO.setBonusLevelList(aBonusLevelList);
		aBonusReportDataOTO.setBonusCarModelList(aBonusCarModelList);
		aBonusReportDataOTO.setExclusionUtilizationType(aBonusExclusionUtilizationEO != null
				? BCsLocalizator.getText(aBonusExclusionUtilizationEO.getCarUtilizationType().getLocalizationKey(), aReportLocale)
				: null);
		aBonusReportDataOTO.setExclusionUtilizationValidSinceValue(aBonusExclusionUtilizationEO != null
				? BCsCommonUtils.formatShortDate(
				aBonusExclusionUtilizationEO.getValidSince(),
				BCsLocaleContextHolder.getTimeZone(),
				aReportFormattingLocale)
				: null);
		aBonusReportDataOTO.setExclusionUtilizationValidUntilValue(aBonusExclusionUtilizationEO != null
				? BCsCommonUtils.formatShortDate(
				aBonusExclusionUtilizationEO.getValidUntil(),
				BCsLocaleContextHolder.getTimeZone(),
				aReportFormattingLocale)
				: null);
		aBonusReportDataOTO.setExclusionCarModelType(aBonusExclusionCarModelEO != null
				? BCsLocalizator.getText(aBonusExclusionCarModelEO.getBonusExclusionType().getLocalizationKey(), aReportLocale)
				: null);
		aBonusReportDataOTO.setExclusionCarModelValidSinceValue(aBonusExclusionCarModelEO != null
				? BCsCommonUtils.formatShortDate(
				aBonusExclusionCarModelEO.getValidSince(),
				BCsLocaleContextHolder.getTimeZone(),
				aReportFormattingLocale)
				: null);
		aBonusReportDataOTO.setExclusionCarModelValidUntilValue(aBonusExclusionCarModelEO != null
				? BCsCommonUtils.formatShortDate(
				aBonusExclusionCarModelEO.getValidUntil(),
				BCsLocaleContextHolder.getTimeZone(),
				aReportFormattingLocale)
				: null);
		aBonusReportDataOTO.setBonusExclusionCarModelList(aBonusExclusionCarModelList);
		aBonusReportDataOTO.setExclusionCustomerSubsidiaryType(aBonusExclusionCustomerSubsidiaryEO != null
				? BCsLocalizator.getText(aBonusExclusionCustomerSubsidiaryEO.getBonusExclusionType().getLocalizationKey(), aReportLocale)
				: null);
		aBonusReportDataOTO.setExclusionCustomerSubsidiaryValidSinceValue(aBonusExclusionCustomerSubsidiaryEO != null
				? BCsCommonUtils.formatShortDate(
				aBonusExclusionCustomerSubsidiaryEO.getValidSince(),
				BCsLocaleContextHolder.getTimeZone(),
				aReportFormattingLocale)
				: null);
		aBonusReportDataOTO.setExclusionCustomerSubsidiaryValidUntilValue(aBonusExclusionCustomerSubsidiaryEO != null
				? BCsCommonUtils.formatShortDate(
				aBonusExclusionCustomerSubsidiaryEO.getValidUntil(),
				BCsLocaleContextHolder.getTimeZone(),
				aReportFormattingLocale)
				: null);
		aBonusReportDataOTO.setBonusExclusionCustomerSubsidiaryList(aBonusExclusionCustomerSubsidiaryList);
		aBonusReportDataOTO.setExclusionLeaserType(
				aBonusExclusionLeaserEO != null
						? BCsLocalizator.getText(aBonusExclusionLeaserEO.getBonusExclusionType().getLocalizationKey(), aReportLocale)
						: null);
		aBonusReportDataOTO.setExclusionLeaserValidSinceValue(aBonusExclusionLeaserEO != null
				? BCsCommonUtils.formatShortDate(
				aBonusExclusionLeaserEO.getValidSince(),
				BCsLocaleContextHolder.getTimeZone(),
				aReportFormattingLocale)
				: null);
		aBonusReportDataOTO.setExclusionLeaserValidUntilValue(aBonusExclusionLeaserEO != null
				? BCsCommonUtils.formatShortDate(
				aBonusExclusionLeaserEO.getValidUntil(),
				BCsLocaleContextHolder.getTimeZone(),
				aReportFormattingLocale)
				: null);
		aBonusReportDataOTO.setBonusExclusionLeaserList(aBonusExclusionLeaserList);
		aBonusReportDataOTO.setExclusionCustomerType(aBonusExclusionCustomerEO != null
				? BCsLocalizator.getText(aBonusExclusionCustomerEO.getBonusExclusionType().getLocalizationKey(), aReportLocale)
				: null);
		aBonusReportDataOTO.setExclusionCustomerValidSinceValue(aBonusExclusionCustomerEO != null
				? BCsCommonUtils.formatShortDate(
				aBonusExclusionCustomerEO.getValidSince(),
				BCsLocaleContextHolder.getTimeZone(),
				aReportFormattingLocale)
				: null);
		aBonusReportDataOTO.setExclusionCustomerValidUntilValue(aBonusExclusionCustomerEO != null
				? BCsCommonUtils.formatShortDate(
				aBonusExclusionCustomerEO.getValidUntil(),
				BCsLocaleContextHolder.getTimeZone(),
				aReportFormattingLocale)
				: null);
		aBonusReportDataOTO.setBonusExclusionCustomerList(aBonusExclusionCustomerList);
		aBonusReportDataOTO.setForeColor(foreColor);
		aBonusReportDataOTO.setBackColor(backColor);
		aBonusReportDataOTO.setBonusProtocolList(aBonusProtocolList);

		return aBonusReportDataOTO;
	}

	/**
	 * Fills {@link BCiBonusLevelReportItemOTO}
	 *
	 * @param aBonusLevelReportItemOTO TO to fill
	 * @param aBonusLevelEO bonus level EO
	 * @param aOrder order
	 * @return Filled OTO
	 */
	public BCigdBonusLevelReportItemOTO fillBonusLevelReportItemOTO(
			BCigdBonusLevelReportItemOTO aBonusLevelReportItemOTO,
			BCcBonusLevelEO aBonusLevelEO,
			Integer aOrder) {

		aBonusLevelReportItemOTO.setOrder(aOrder);
		aBonusLevelReportItemOTO.setVolumeFrom(aBonusLevelEO.getVolumeFrom());
		aBonusLevelReportItemOTO.setVolumeTo(aBonusLevelEO.getVolumeTo());
		aBonusLevelReportItemOTO.setBonusValue(aBonusLevelEO.getBonusValue());

		return aBonusLevelReportItemOTO;
	}

	/**
	 * Fills {@link BCiBonusCarModelReportItemOTO}
	 *
	 * @param aBonusCarModelReportItemOTO TO to fill
	 * @param aCarModelEO car mode EO
	 * @return Filled OTO
	 */
	public BCigdBonusCarModelReportItemOTO fillBonusCarModelReportItemOTO(
			BCigdBonusCarModelReportItemOTO aBonusCarModelReportItemOTO,
			BCcCarModelEO aCarModelEO) {

		aBonusCarModelReportItemOTO.setCarModelCode(aCarModelEO.getCarModelCode());
		aBonusCarModelReportItemOTO.setCarModelName(aCarModelEO.getCarModelName());

		return aBonusCarModelReportItemOTO;
	}

	/**
	 * Fills {@link BCiBonusExclusionCustomerReportItemOTO}
	 *
	 * @param aBonusExclusionCustomerReportItemOTO TO to fill
	 * @param aBonusExcludedCustomerEO bonus excluded customer EO
	 * @return Filled OTO
	 */
	public BCigdBonusExclusionCustomerReportItemOTO fillBonusExclusionCustomerReportItemOTO(
			BCigdBonusExclusionCustomerReportItemOTO aBonusExclusionCustomerReportItemOTO,
			BCcBonusExcludedCustomerEO aBonusExcludedCustomerEO) {

		BCcCustomerEO customerEO = aBonusExcludedCustomerEO.getCustomer();

		aBonusExclusionCustomerReportItemOTO.setCustomerNationalIdent(customerEO.getCustomerNationalIdent());
		aBonusExclusionCustomerReportItemOTO.setCustomerLegalName(customerEO.getCustomerLegalName());
		aBonusExclusionCustomerReportItemOTO.setZip(customerEO.getZip());
		aBonusExclusionCustomerReportItemOTO.setCity(customerEO.getCity());

		return aBonusExclusionCustomerReportItemOTO;
	}

	/**
	 * Fills {@link BCiBonusProtocolReportItemOTO}
	 *
	 * @param aBonusProtocolReportItemOTO TO to fill
	 * @param aBonusProtocolEO bonus protocol EO
	 * @param aReportLocale the report locale
	 * @return Filled OTO
	 */
	public BCigdBonusProtocolReportItemOTO fillBonusProtocolReportItemOTO(
			BCigdBonusProtocolReportItemOTO aBonusProtocolReportItemOTO,
			BCcBonusProtocolEO aBonusProtocolEO,
			Locale aReportLocale) {

		BCcProtocolEO protocolEO = aBonusProtocolEO.getProtocol();
		BCcProtocolTypeEO protocolTypeEO = protocolEO.getProtocolBaseCondition().getProtocolType();

		String promoCodes = protocolEO.getProtocolPromoCodeCollection().stream()
				.map(aProtocolPromoCodeEO -> aProtocolPromoCodeEO.getPromoCode().getPromoCode())
				.collect(Collectors.joining(", "));

		aBonusProtocolReportItemOTO.setProtocolCode(protocolEO.getProtocolCode());
		aBonusProtocolReportItemOTO.setPromoCode(promoCodes);
		aBonusProtocolReportItemOTO.setProtocolLevel(BCsLocalizator.getText(
				protocolTypeEO.getProtocolLevel().getLocalizationKey(),
				aReportLocale));
		aBonusProtocolReportItemOTO.setProtocolSalesType(BCsLocalizator.getText(
				protocolTypeEO.getProtocolSalesType().getLocalizationKey(),
				aReportLocale));
		aBonusProtocolReportItemOTO.setProtocolState(BCsLocalizator.getText(protocolEO.getProtocolState().getLocalizationKey(), aReportLocale));

		return aBonusProtocolReportItemOTO;
	}

	/**
	 * Fills {@link BCiBonusPaymentExportSelectionBrowseViewOTO}
	 *
	 * @param aBonusPaymentExportSelectionBrowseViewOTO TO to fill
	 * @param aBonusPaymentExportSelectionItemList bonus payment export selection item list
	 * @param aBonusPaymentExportSelectionItemCount bonus payment export selection item count
	 * @param aBonusPaymentExportSelectionExportListPermissionLevel permission level
	 * @param aBonusPaymentExportGenerationPermissionLevel permission level
	 * @return Filled OTO
	 */
	public BCigdBonusPaymentExportSelectionBrowseViewOTO fillBonusPaymentExportSelectionBrowseViewOTO(
			BCigdBonusPaymentExportSelectionBrowseViewOTO aBonusPaymentExportSelectionBrowseViewOTO,
			List<BCiBonusPaymentExportSelectionItemOTO> aBonusPaymentExportSelectionItemList,
			Long aBonusPaymentExportSelectionItemCount,
			BCnPermissionLevel aBonusPaymentExportSelectionExportListPermissionLevel,
			BCnPermissionLevel aBonusPaymentExportGenerationPermissionLevel) {

		fillBaseDataList(
				aBonusPaymentExportSelectionBrowseViewOTO,
				aBonusPaymentExportSelectionItemList,
				aBonusPaymentExportSelectionItemCount);

		aBonusPaymentExportSelectionBrowseViewOTO.setBonusPaymentExportSelectionExportListPermissionLevel(
				aBonusPaymentExportSelectionExportListPermissionLevel);
		aBonusPaymentExportSelectionBrowseViewOTO.setBonusPaymentExportGenerationPermissionLevel(aBonusPaymentExportGenerationPermissionLevel);

		return aBonusPaymentExportSelectionBrowseViewOTO;
	}
}