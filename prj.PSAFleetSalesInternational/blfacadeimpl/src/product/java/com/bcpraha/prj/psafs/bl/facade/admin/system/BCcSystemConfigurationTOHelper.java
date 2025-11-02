package com.bcpraha.prj.psafs.bl.facade.admin.system;

import java.math.BigDecimal;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCcgdKeyValueOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.BCigdKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.to.admin.system.BCiExternalSystemConfigurationItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.admin.system.BCiMarketMandantSystemConfigurationItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.admin.system.BCiMarketSystemConfigurationItemOTO;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonTOHelper;
import com.bcpraha.prj.psafs.bl.facade.to.admin.system.BCiExternalSystemConfigurationBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.system.BCiExternalSystemConfigurationDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.system.BCiMarketMandantSystemConfigurationBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.system.BCiMarketMandantSystemConfigurationDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.system.BCiMarketSystemConfigurationBaseDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.system.BCiMarketSystemConfigurationBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.system.BCiMarketSystemConfigurationDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.system.BCiMarketSystemConfigurationValidationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.system.BCigdExternalSystemConfigurationBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.system.BCigdExternalSystemConfigurationDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.system.BCigdMarketMandantSystemConfigurationBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.system.BCigdMarketMandantSystemConfigurationDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.system.BCigdMarketMandantSystemConfigurationValidationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.system.BCigdMarketSystemConfigurationBaseDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.system.BCigdMarketSystemConfigurationBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.system.BCigdMarketSystemConfigurationDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.system.BCigdMarketSystemConfigurationValidationResultOTO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemConfigurationEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcCentralAccountSystemConfigurationEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcCurrencyEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcLanguageEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketCountryEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSystemConfigurationEO;

/**
 * <p>
 * Title: {@link BCcSystemConfigurationTOHelper}
 * </p>
 * <p>
 * Description: system configuration TO helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 25.10.2022 8:35
 */
@Service
public class BCcSystemConfigurationTOHelper extends BCcCommonTOHelper {

	/**
	 * Fills {@link BCiMarketMandantSystemConfigurationBrowseViewOTO}
	 *
	 * @param aMarketMandantSystemConfigurationBrowseViewOTO OTO to fill
	 * @param aMarketMandantSystemConfigurationItemList browse data
	 * @param aTotalCount total count
	 * @param aMarketMandantSystemConfigurationListExportPermissionLevel permission level
	 * @return filled OTO
	 */
	public BCigdMarketMandantSystemConfigurationBrowseViewOTO fillMarketMandantSystemConfigurationBrowseViewOTO(
			BCigdMarketMandantSystemConfigurationBrowseViewOTO aMarketMandantSystemConfigurationBrowseViewOTO,
			List<BCiMarketMandantSystemConfigurationItemOTO> aMarketMandantSystemConfigurationItemList,
			Long aTotalCount,
			BCnPermissionLevel aMarketMandantSystemConfigurationListExportPermissionLevel) {

		fillBaseDataList(aMarketMandantSystemConfigurationBrowseViewOTO, aMarketMandantSystemConfigurationItemList, aTotalCount);

		aMarketMandantSystemConfigurationBrowseViewOTO.setMarketMandantSystemConfigurationListExportPermissionLevel(
				aMarketMandantSystemConfigurationListExportPermissionLevel);

		return aMarketMandantSystemConfigurationBrowseViewOTO;
	}

	/**
	 * Fills {@link BCiMarketMandantSystemConfigurationDetailOTO}
	 *
	 * @param aMarketMandantSystemConfigurationDetailOTO OTO to fill
	 * @param aSystemConfigurationEO system configuration EO
	 * @param aIsProtocolManagementSupportedFieldPermissionLevel permission level
	 * @param aIsFinancialApprovalSupportedFieldPermissionLevel permission level
	 * @param aIsProfitabilityStudyMandatoryForFinancialApprovalFieldPermissionLevel permission level
	 * @param aFinancialApprovalOpinionAuthorizationExpirationFieldPermissionLevel permission level
	 * @param aIsPassengerCarSupportedFieldPermissionLevel permission level
	 * @param aIsCommercialCarSupportedFieldPermissionLevel permission level
	 * @param aFtExportTerminatedProtocolsThresholdInMonthsFieldPermissionLevel permission level
	 * @param aIsScoringToolSupportedFieldPermissionLevel permission level
	 * @param aIsScoringToolSupportedForAllDealersFieldPermissionLevel permission level
	 * @param aMaxAutomaticSolicitationCarPoolsRatioThresholdFieldPermissionLevel permission level
	 * @param aMaxAutomaticSolicitationCarPoolCarCountRatioThresholdFieldPermissionLevel permission level
	 * @param aMinAutomaticSolicitationCarCountThresholdFieldPermissionLevel permission level
	 * @param aMarketFieldPermissionLevel permission level
	 * @param aMandantFieldPermissionLevel permission level
	 * @param aMarketMandantSystemConfigurationModificationPermissionLevel permission level
	 * @return filled OTO
	 */
	public BCigdMarketMandantSystemConfigurationDetailOTO fillMarketMandantSystemConfigurationDetailOTO(
			BCigdMarketMandantSystemConfigurationDetailOTO aMarketMandantSystemConfigurationDetailOTO,
			BCcSystemConfigurationEO aSystemConfigurationEO,
			BCnPermissionLevel aIsProtocolManagementSupportedFieldPermissionLevel,
			BCnPermissionLevel aIsFinancialApprovalSupportedFieldPermissionLevel,
			BCnPermissionLevel aIsProfitabilityStudyMandatoryForFinancialApprovalFieldPermissionLevel,
			BCnPermissionLevel aFinancialApprovalOpinionAuthorizationExpirationFieldPermissionLevel,
			BCnPermissionLevel aIsPassengerCarSupportedFieldPermissionLevel,
			BCnPermissionLevel aIsCommercialCarSupportedFieldPermissionLevel,
			BCnPermissionLevel aFtExportTerminatedProtocolsThresholdInMonthsFieldPermissionLevel,
			BCnPermissionLevel aIsScoringToolSupportedFieldPermissionLevel,
			BCnPermissionLevel aIsScoringToolSupportedForAllDealersFieldPermissionLevel,
			BCnPermissionLevel aMaxAutomaticSolicitationCarPoolsRatioThresholdFieldPermissionLevel,
			BCnPermissionLevel aMaxAutomaticSolicitationCarPoolCarCountRatioThresholdFieldPermissionLevel,
			BCnPermissionLevel aMinAutomaticSolicitationCarCountThresholdFieldPermissionLevel,
			BCnPermissionLevel aCentralAccountActorTypeFieldPermissionLevel,
			BCnPermissionLevel aMarketFieldPermissionLevel,
			BCnPermissionLevel aMandantFieldPermissionLevel,
			BCnPermissionLevel aMarketMandantSystemConfigurationModificationPermissionLevel) {

		fillMarketMandantContextAwareOTO(
				aMarketMandantSystemConfigurationDetailOTO,
				aSystemConfigurationEO,
				aMarketFieldPermissionLevel,
				aMandantFieldPermissionLevel);

		Collection<BCcCentralAccountSystemConfigurationEO> centralAccountSystemConfigurationList = aSystemConfigurationEO.getCentralAccountSystemConfigurationCollection();
		List<String> centralAccountActorTypeList = centralAccountSystemConfigurationList.stream()
				.map(BCcCentralAccountSystemConfigurationEO::getActorType)
				.sorted()
				.collect(Collectors.toList());

		aMarketMandantSystemConfigurationDetailOTO.setSystemConfigurationId(aSystemConfigurationEO.getSystemConfigurationId());
		aMarketMandantSystemConfigurationDetailOTO.setLocalProtocolAccessibleForAllDealers(aSystemConfigurationEO.isLocalProtocolAccessibleForAllDealers());
		aMarketMandantSystemConfigurationDetailOTO.setNationalProtocolExportedAsLocal(aSystemConfigurationEO.isNationalProtocolExportedAsLocal());
		aMarketMandantSystemConfigurationDetailOTO.setRegularInitExportSupported(aSystemConfigurationEO.isRegularInitExportSupported());
		aMarketMandantSystemConfigurationDetailOTO.setProfitabilityStudyProgressDurationInMinutes(aSystemConfigurationEO.getProfitabilityStudyProgressDurationInMinutes());
		aMarketMandantSystemConfigurationDetailOTO.setProtocolManagementSupported(aSystemConfigurationEO.isProtocolManagementSupported());
		aMarketMandantSystemConfigurationDetailOTO.setFinancialApprovalSupported(aSystemConfigurationEO.isFinancialApprovalSupported());
		aMarketMandantSystemConfigurationDetailOTO.setProfitabilityStudyMandatoryForFinancialApproval(aSystemConfigurationEO.isProfitabilityStudyMandatoryForFinancialApproval());
		aMarketMandantSystemConfigurationDetailOTO.setFinancialApprovalOpinionAuthorizationExpirationInHours(aSystemConfigurationEO.getFinancialApprovalOpinionAuthorizationExpirationInHours());
		aMarketMandantSystemConfigurationDetailOTO.setPassengerCarSupported(aSystemConfigurationEO.isPassengerCarSupported());
		aMarketMandantSystemConfigurationDetailOTO.setCommercialCarSupported(aSystemConfigurationEO.isCommercialCarSupported());
		aMarketMandantSystemConfigurationDetailOTO.setFtExportTerminatedProtocolsThresholdInMonths(aSystemConfigurationEO.getFtExportTerminatedProtocolsThresholdInMonths());
		aMarketMandantSystemConfigurationDetailOTO.setScoringToolSupported(aSystemConfigurationEO.isScoringToolSupported());
		aMarketMandantSystemConfigurationDetailOTO.setScoringToolSupportedForAllDealers(aSystemConfigurationEO.isScoringToolSupportedForAllDealers());
		aMarketMandantSystemConfigurationDetailOTO.setMaxAutomaticSolicitationCarPoolsRatioThreshold(aSystemConfigurationEO.getMaxAutomaticSolicitationCarPoolsRatioThreshold());
		aMarketMandantSystemConfigurationDetailOTO.setMaxAutomaticSolicitationCarPoolCarCountRatioThreshold(aSystemConfigurationEO.getMaxAutomaticSolicitationCarPoolCarCountRatioThreshold());
		aMarketMandantSystemConfigurationDetailOTO.setMinAutomaticSolicitationCarCountThreshold(aSystemConfigurationEO.getMinAutomaticSolicitationCarCountThreshold());
		aMarketMandantSystemConfigurationDetailOTO.setCentralAccountActorTypeList(centralAccountActorTypeList);

		aMarketMandantSystemConfigurationDetailOTO.setIsProtocolManagementSupportedFieldPermissionLevel(
				aIsProtocolManagementSupportedFieldPermissionLevel);
		aMarketMandantSystemConfigurationDetailOTO.setIsFinancialApprovalSupportedFieldPermissionLevel(
				aIsFinancialApprovalSupportedFieldPermissionLevel);
		aMarketMandantSystemConfigurationDetailOTO.setIsProfitabilityStudyMandatoryForFinancialApprovalFieldPermissionLevel(
				aIsProfitabilityStudyMandatoryForFinancialApprovalFieldPermissionLevel);
		aMarketMandantSystemConfigurationDetailOTO.setFinancialApprovalOpinionAuthorizationExpirationInHoursFieldPermissionLevel(
				aFinancialApprovalOpinionAuthorizationExpirationFieldPermissionLevel);
		aMarketMandantSystemConfigurationDetailOTO.setIsPassengerCarSupportedFieldPermissionLevel(aIsPassengerCarSupportedFieldPermissionLevel);
		aMarketMandantSystemConfigurationDetailOTO.setIsCommercialCarSupportedFieldPermissionLevel(aIsCommercialCarSupportedFieldPermissionLevel);
		aMarketMandantSystemConfigurationDetailOTO.setFtExportTerminatedProtocolsThresholdInMonthsFieldPermissionLevel(
				aFtExportTerminatedProtocolsThresholdInMonthsFieldPermissionLevel);
		aMarketMandantSystemConfigurationDetailOTO.setIsScoringToolSupportedFieldPermissionLevel(aIsScoringToolSupportedFieldPermissionLevel);
		aMarketMandantSystemConfigurationDetailOTO.setIsScoringToolSupportedForAllDealersFieldPermissionLevel(
				aIsScoringToolSupportedForAllDealersFieldPermissionLevel);
		aMarketMandantSystemConfigurationDetailOTO.setMaxAutomaticSolicitationCarPoolsRatioThresholdFieldPermissionLevel(
				aMaxAutomaticSolicitationCarPoolsRatioThresholdFieldPermissionLevel);
		aMarketMandantSystemConfigurationDetailOTO.setMaxAutomaticSolicitationCarPoolCarCountRatioThresholdFieldPermissionLevel(
				aMaxAutomaticSolicitationCarPoolCarCountRatioThresholdFieldPermissionLevel);
		aMarketMandantSystemConfigurationDetailOTO.setMinAutomaticSolicitationCarCountThresholdFieldPermissionLevel(
				aMinAutomaticSolicitationCarCountThresholdFieldPermissionLevel);
		aMarketMandantSystemConfigurationDetailOTO.setCentralAccountActorTypeFieldPermissionLevel(aCentralAccountActorTypeFieldPermissionLevel);
		aMarketMandantSystemConfigurationDetailOTO.setMarketMandantSystemConfigurationModificationPermissionLevel(
				aMarketMandantSystemConfigurationModificationPermissionLevel);
		aMarketMandantSystemConfigurationDetailOTO.setChangeTimestamp(aSystemConfigurationEO.getChangeTimestamp());

		return aMarketMandantSystemConfigurationDetailOTO;
	}

	/**
	 * @param aMarketMandantSystemConfigurationValidationResultOTO OTO to fill
	 * @param aIsScoringToolSupportedForAllDealers scoring tool supported for all dealers
	 * @param aMaxAutomaticSolicitationCarPoolsRatioThreshold max ratio
	 * @param aMaxAutomaticSolicitationCarPoolCarCountRatioThreshold max ratio
	 * @param aMinAutomaticSolicitationCarCountThreshold min car count
	 * @param aProfitabilityStudyMandatoryForFinancialApproval profitability study mandatory for financial approval
	 * @param aProfitabilityStudyMandatoryForFinancialApprovalFieldPermissionLevel permission level
	 * @param aIsScoringToolSupportedForAllDealersFieldPermissionLevel permission level
	 * @param aMaxAutomaticSolicitationCarPoolsRatioThresholdFieldPermissionLevel permission level
	 * @param aMaxAutomaticSolicitationCarPoolCarCountRatioThresholdFieldPermissionLevel permission level
	 * @param aMinAutomaticSolicitationCarCountThresholdFieldPermissionLevel permission level
	 * @return marketMandantSystemConfigurationValidationResultOTO
	 */
	public BCigdMarketMandantSystemConfigurationValidationResultOTO fillMarketMandantSystemConfigurationValidationResultOTO(
			BCigdMarketMandantSystemConfigurationValidationResultOTO aMarketMandantSystemConfigurationValidationResultOTO,
			boolean aIsScoringToolSupportedForAllDealers,
			BigDecimal aMaxAutomaticSolicitationCarPoolsRatioThreshold,
			BigDecimal aMaxAutomaticSolicitationCarPoolCarCountRatioThreshold,
			Integer aMinAutomaticSolicitationCarCountThreshold,
			boolean aProfitabilityStudyMandatoryForFinancialApproval,
			BCnPermissionLevel aProfitabilityStudyMandatoryForFinancialApprovalFieldPermissionLevel,
			BCnPermissionLevel aIsScoringToolSupportedForAllDealersFieldPermissionLevel,
			BCnPermissionLevel aMaxAutomaticSolicitationCarPoolsRatioThresholdFieldPermissionLevel,
			BCnPermissionLevel aMaxAutomaticSolicitationCarPoolCarCountRatioThresholdFieldPermissionLevel,
			BCnPermissionLevel aMinAutomaticSolicitationCarCountThresholdFieldPermissionLevel) {

		aMarketMandantSystemConfigurationValidationResultOTO.setScoringToolSupportedForAllDealers(aIsScoringToolSupportedForAllDealers);
		aMarketMandantSystemConfigurationValidationResultOTO.setMaxAutomaticSolicitationCarPoolsRatioThreshold(
				aMaxAutomaticSolicitationCarPoolsRatioThreshold);
		aMarketMandantSystemConfigurationValidationResultOTO.setMaxAutomaticSolicitationCarPoolCarCountRatioThreshold(
				aMaxAutomaticSolicitationCarPoolCarCountRatioThreshold);
		aMarketMandantSystemConfigurationValidationResultOTO.setMinAutomaticSolicitationCarCountThreshold(
				aMinAutomaticSolicitationCarCountThreshold);

		aMarketMandantSystemConfigurationValidationResultOTO.setProfitabilityStudyMandatoryForFinancialApproval(
				aProfitabilityStudyMandatoryForFinancialApproval);
		aMarketMandantSystemConfigurationValidationResultOTO.setIsProfitabilityStudyMandatoryForFinancialApprovalFieldPermissionLevel(
				aProfitabilityStudyMandatoryForFinancialApprovalFieldPermissionLevel);
		aMarketMandantSystemConfigurationValidationResultOTO.setIsScoringToolSupportedForAllDealersFieldPermissionLevel(
				aIsScoringToolSupportedForAllDealersFieldPermissionLevel);
		aMarketMandantSystemConfigurationValidationResultOTO.setMaxAutomaticSolicitationCarPoolCarCountRatioThresholdFieldPermissionLevel(
				aMaxAutomaticSolicitationCarPoolCarCountRatioThresholdFieldPermissionLevel);
		aMarketMandantSystemConfigurationValidationResultOTO.setMaxAutomaticSolicitationCarPoolsRatioThresholdFieldPermissionLevel(
				aMaxAutomaticSolicitationCarPoolsRatioThresholdFieldPermissionLevel);
		aMarketMandantSystemConfigurationValidationResultOTO.setMinAutomaticSolicitationCarCountThresholdFieldPermissionLevel(
				aMinAutomaticSolicitationCarCountThresholdFieldPermissionLevel);
		return aMarketMandantSystemConfigurationValidationResultOTO;
	}

	/**
	 * Fills {@link BCiMarketSystemConfigurationBrowseViewOTO}
	 *
	 * @param aMarketSystemConfigurationBrowseViewOTO OTO to fill
	 * @param aMarketSystemConfigurationItemList browse data
	 * @param aTotalCount total count
	 * @param aMarketSystemConfigurationListExportPermissionLevel permission level
	 * @return filled OTO
	 */
	public BCigdMarketSystemConfigurationBrowseViewOTO fillMarketSystemConfigurationBrowseViewOTO(
			BCigdMarketSystemConfigurationBrowseViewOTO aMarketSystemConfigurationBrowseViewOTO,
			List<BCiMarketSystemConfigurationItemOTO> aMarketSystemConfigurationItemList,
			Long aTotalCount,
			BCnPermissionLevel aMarketSystemConfigurationListExportPermissionLevel) {

		fillBaseDataList(aMarketSystemConfigurationBrowseViewOTO, aMarketSystemConfigurationItemList, aTotalCount);

		aMarketSystemConfigurationBrowseViewOTO.setMarketSystemConfigurationListExportPermissionLevel(
				aMarketSystemConfigurationListExportPermissionLevel);

		return aMarketSystemConfigurationBrowseViewOTO;
	}

	/**
	 * Fills {@link BCiMarketSystemConfigurationDetailOTO}
	 *
	 * @param aMarketSystemConfigurationDetailOTO OTO to fill
	 * @param aMarketEO market EO
	 * @param aMarketFieldPermissionLevel permission level
	 * @param aMarketSystemConfigurationBaseDataViewingPermissionLevel permission level
	 * @param aMarketMandantSystemConfigurationListViewingPermissionLevel permission level
	 * @param aExternalSystemConfigurationListViewingPermissionLevel permission level
	 * @return filled OTO
	 */
	public BCigdMarketSystemConfigurationDetailOTO fillMarketSystemConfigurationDetailOTO(
			BCigdMarketSystemConfigurationDetailOTO aMarketSystemConfigurationDetailOTO,
			BCcMarketEO aMarketEO,
			BCnPermissionLevel aMarketFieldPermissionLevel,
			BCnPermissionLevel aMarketSystemConfigurationBaseDataViewingPermissionLevel,
			BCnPermissionLevel aMarketMandantSystemConfigurationListViewingPermissionLevel,
			BCnPermissionLevel aExternalSystemConfigurationListViewingPermissionLevel) {

		fillMarketContextAwareOTO(
				aMarketSystemConfigurationDetailOTO,
				aMarketEO,
				aMarketFieldPermissionLevel);

		aMarketSystemConfigurationDetailOTO.setMarketId(aMarketEO.getMarketId());
		aMarketSystemConfigurationDetailOTO.setMarketCode(aMarketEO.getMarketCode());
		aMarketSystemConfigurationDetailOTO.setMarketName(aMarketEO.getMarketName());
		aMarketSystemConfigurationDetailOTO.setCurrencyName(aMarketEO.getCurrency().getCurrencyName());
		aMarketSystemConfigurationDetailOTO.setPreferredLanguageName(aMarketEO.getPreferredLanguage().getLanguageName());
		aMarketSystemConfigurationDetailOTO.setTimeZone(aMarketEO.getTimeZone());
		aMarketSystemConfigurationDetailOTO.setDistanceUnitType(aMarketEO.getDistanceUnitType());
		aMarketSystemConfigurationDetailOTO.setC1stCustomerManagementSupported(aMarketEO.isC1stCustomerManagementSupported());
		aMarketSystemConfigurationDetailOTO.setProtocolManagementSupported(aMarketEO.isProtocolManagementSupported());
		aMarketSystemConfigurationDetailOTO.setFinancialApprovalSupported(aMarketEO.isFinancialApprovalSupported());
		aMarketSystemConfigurationDetailOTO.setLoginEnabled(aMarketEO.isLoginEnabled());

		aMarketSystemConfigurationDetailOTO.setMarketSystemConfigurationBaseDataViewingPermissionLevel(
				aMarketSystemConfigurationBaseDataViewingPermissionLevel);
		aMarketSystemConfigurationDetailOTO.setMarketMandantSystemConfigurationListViewingPermissionLevel(
				aMarketMandantSystemConfigurationListViewingPermissionLevel);
		aMarketSystemConfigurationDetailOTO.setExternalSystemConfigurationListViewingPermissionLevel(
				aExternalSystemConfigurationListViewingPermissionLevel);

		aMarketSystemConfigurationDetailOTO.setChangeTimestamp(aMarketEO.getChangeTimestamp());

		return aMarketSystemConfigurationDetailOTO;
	}

	/**
	 * Fills {@link BCiMarketSystemConfigurationBaseDataOTO}
	 *
	 * @param aMarketSystemConfigurationBaseDataOTO OTO to fill
	 * @param aMarketEO market EO
	 * @param aIsIfdbProtocolAccountingDefinitionDsMandantCodeIndependentOnCitroen aIsIfdbProtocolAccountingDefinitionDsMandantCodeIndependentOnCitroen
	 * @param aMarketSystemConfigurationModificationPermissionLevel permission level
	 * @param aMarketFieldPermissionLevel permission level
	 * @param aPreferredLanguageFieldPermissionLevel permission level
	 * @param aDistanceUnitTypeFieldPermissionLevel permission level
	 * @param aIsIfdbProtocolAccountingDefinitionDsMandantCodeIndependentOnCitroenFieldPermissionLevel permission level
	 * @param aCustomerNationalIdentNameFieldPermissionLevel permission level
	 * @param aRemainingDaysThresholdFieldPermissionLevel permission level
	 * @param aCustomerWithoutProtocolInDaysFieldPermissionLevel permission level
	 * @param aShortTermSolicitationAnalysisInDaysFieldPermissionLevel permission level
	 * @param aLongTermSolicitationAnalysisInDaysFieldPermissionLevel permission level
	 * @param aScoringPointsValidityInDaysFieldPermissionLevel permission level
	 * @param aIsScoringToolProtocolSolicitationDocumentMandatoryFieldPermissionLevel permission level
	 * @param aProtocolManagementSupportedFieldPermissionLevel permission level
	 * @param aIsMultiMandantProtocolCreationSupportedFieldPermissionLevel permission level
	 * @param aIsDefaultDiscountGeneratedInProtocolSolicitationFieldPermissionLevel permission level
	 * @param aIsFinancialApprovalSupportedFieldPermissionLevel permission level
	 * @param aIsAlphanumericZipCodeSupportedFieldPermissionLevel permission level
	 * @param aIsDvlaSupportedFieldPermissionLevel permission level
	 * @param aIsCapReferenceSupportedFieldPermissionLevel permission level
	 * @param aIsLoginEnabledFieldPermissionLevel permission level
	 * @return filled OTO
	 */
	public BCigdMarketSystemConfigurationBaseDataOTO fillMarketSystemConfigurationBaseDataOTO(
			BCigdMarketSystemConfigurationBaseDataOTO aMarketSystemConfigurationBaseDataOTO,
			BCcMarketEO aMarketEO,
			boolean aIsIfdbProtocolAccountingDefinitionDsMandantCodeIndependentOnCitroen,
			BCnPermissionLevel aMarketSystemConfigurationModificationPermissionLevel,
			BCnPermissionLevel aMarketFieldPermissionLevel,
			BCnPermissionLevel aPreferredLanguageFieldPermissionLevel,
			BCnPermissionLevel aDistanceUnitTypeFieldPermissionLevel,
			BCnPermissionLevel aIsIfdbProtocolAccountingDefinitionDsMandantCodeIndependentOnCitroenFieldPermissionLevel,
			BCnPermissionLevel aCustomerNationalIdentNameFieldPermissionLevel,
			BCnPermissionLevel aRemainingDaysThresholdFieldPermissionLevel,
			BCnPermissionLevel aCustomerWithoutProtocolInDaysFieldPermissionLevel,
			BCnPermissionLevel aShortTermSolicitationAnalysisInDaysFieldPermissionLevel,
			BCnPermissionLevel aLongTermSolicitationAnalysisInDaysFieldPermissionLevel,
			BCnPermissionLevel aScoringPointsValidityInDaysFieldPermissionLevel,
			BCnPermissionLevel aIsScoringToolProtocolSolicitationDocumentMandatoryFieldPermissionLevel,
			BCnPermissionLevel aProtocolManagementSupportedFieldPermissionLevel,
			BCnPermissionLevel aIsMultiMandantProtocolCreationSupportedFieldPermissionLevel,
			BCnPermissionLevel aIsDefaultDiscountGeneratedInProtocolSolicitationFieldPermissionLevel,
			BCnPermissionLevel aIsFinancialApprovalSupportedFieldPermissionLevel,
			BCnPermissionLevel aIsAlphanumericZipCodeSupportedFieldPermissionLevel,
			BCnPermissionLevel aIsDvlaSupportedFieldPermissionLevel,
			BCnPermissionLevel aIsCapReferenceSupportedFieldPermissionLevel,
			BCnPermissionLevel aIsLoginEnabledFieldPermissionLevel) {

		fillMarketContextAwareOTO(
				aMarketSystemConfigurationBaseDataOTO,
				aMarketEO,
				aMarketFieldPermissionLevel);

		List<BCnMandant> mandantList = aMarketEO.getMarketMandantCollection().stream()
				.map(aMarketMandantEO -> aMarketMandantEO.getMandant().getMandant())
				.distinct()
				.collect(Collectors.toList());

		List<BCiKeyValueOTO<BCcDataId, String>> countryList = aMarketEO.getMarketCountryCollection().stream()
				.map(BCcMarketCountryEO::getCountry)
				.distinct()
				.map(aCountryEO -> fillKeyValueOTO(
						new BCcgdKeyValueOTO<>(),
						aCountryEO.getCountryId(),
						aCountryEO.getCountryName()))
				.collect(Collectors.toList());

		BCcLanguageEO preferredLanguage = aMarketEO.getPreferredLanguage();
		BCigdKeyValueOTO<BCcDataId, String> preferredLanguageKeyValue = fillKeyValueOTO(
				new BCcgdKeyValueOTO<>(),
				preferredLanguage.getLanguageId(),
				preferredLanguage.getLanguageName());

		BCcCurrencyEO currencyEO = aMarketEO.getCurrency();
		BCigdKeyValueOTO<BCcDataId, String> currencyKeyValue = fillKeyValueOTO(
				new BCcgdKeyValueOTO<>(),
				currencyEO.getCurrencyId(),
				currencyEO.getCurrencyName());

		aMarketSystemConfigurationBaseDataOTO.setMarketId(aMarketEO.getMarketId());
		aMarketSystemConfigurationBaseDataOTO.setMarketCode(aMarketEO.getMarketCode());
		aMarketSystemConfigurationBaseDataOTO.setMarketName(aMarketEO.getMarketName());
		aMarketSystemConfigurationBaseDataOTO.setNscName(aMarketEO.getNscName());
		aMarketSystemConfigurationBaseDataOTO.setPreferredLanguage(preferredLanguageKeyValue);
		aMarketSystemConfigurationBaseDataOTO.setCurrency(currencyKeyValue);
		aMarketSystemConfigurationBaseDataOTO.setTimeZone(aMarketEO.getTimeZone());
		aMarketSystemConfigurationBaseDataOTO.setDistanceUnitType(aMarketEO.getDistanceUnitType());
		aMarketSystemConfigurationBaseDataOTO.setDsRrdiSharedWithCitroen(aMarketEO.isDsRrdiSharedWithCitroen());
		aMarketSystemConfigurationBaseDataOTO.setIfdbProtocolAccountingDefinitionDsMandantCodeIndependentOnCitroen(
				aIsIfdbProtocolAccountingDefinitionDsMandantCodeIndependentOnCitroen);
		aMarketSystemConfigurationBaseDataOTO.setCustomerNationalIdentType(aMarketEO.getCustomerNationalIdentType());
		aMarketSystemConfigurationBaseDataOTO.setCustomerNationalIdentName(aMarketEO.getCustomerNationalIdentName());

		aMarketSystemConfigurationBaseDataOTO.setProtocolRemainingDaysThreshold(aMarketEO.getProtocolRemainingDaysThreshold());
		aMarketSystemConfigurationBaseDataOTO.setCustomerWithoutProtocolInDays(aMarketEO.getCustomerWithoutProtocolInDays());
		aMarketSystemConfigurationBaseDataOTO.setShortTermSolicitationAnalysisInDays(aMarketEO.getShortTermSolicitationAnalysisInDays());
		aMarketSystemConfigurationBaseDataOTO.setLongTermSolicitationAnalysisInDays(aMarketEO.getLongTermSolicitationAnalysisInDays());
		aMarketSystemConfigurationBaseDataOTO.setScoringPointsValidityInDays(aMarketEO.getScoringPointsValidityInDays());
		aMarketSystemConfigurationBaseDataOTO.setScoringToolProtocolSolicitationDocumentMandatory(
				aMarketEO.isScoringToolProtocolSolicitationDocumentMandatory());

		aMarketSystemConfigurationBaseDataOTO.setC1stCustomerManagementSupported(aMarketEO.isC1stCustomerManagementSupported());

		aMarketSystemConfigurationBaseDataOTO.setProtocolManagementSupported(aMarketEO.isProtocolManagementSupported());
		aMarketSystemConfigurationBaseDataOTO.setMultiMandantProtocolCreationSupported(
				aMarketEO.isMultiMandantProtocolCreationSupported());
		aMarketSystemConfigurationBaseDataOTO.setDefaultDiscountGeneratedInProtocolSolicitation(
				aMarketEO.isDefaultDiscountGeneratedInProtocolSolicitation());

		aMarketSystemConfigurationBaseDataOTO.setFinancialApprovalSupported(aMarketEO.isFinancialApprovalSupported());
		aMarketSystemConfigurationBaseDataOTO.setAlphanumericZipCodeSupported(aMarketEO.isAlphanumericZipCodeSupported());
		aMarketSystemConfigurationBaseDataOTO.setDvlaSupported(aMarketEO.isDvlaSupported());
		aMarketSystemConfigurationBaseDataOTO.setCapReferenceSupported(aMarketEO.isCapReferenceSupported());
		aMarketSystemConfigurationBaseDataOTO.setLoginEnabled(aMarketEO.isLoginEnabled());
		aMarketSystemConfigurationBaseDataOTO.setMandantList(mandantList);
		aMarketSystemConfigurationBaseDataOTO.setCountryList(countryList);

		aMarketSystemConfigurationBaseDataOTO.setChangeTimestamp(aMarketEO.getChangeTimestamp());

		aMarketSystemConfigurationBaseDataOTO.setPreferredLanguageFieldPermissionLevel(aPreferredLanguageFieldPermissionLevel);
		aMarketSystemConfigurationBaseDataOTO.setDistanceUnitTypeFieldPermissionLevel(aDistanceUnitTypeFieldPermissionLevel);
		aMarketSystemConfigurationBaseDataOTO.setIsIfdbProtocolAccountingDefinitionDsMandantCodeIndependentOnCitroenFieldPermission(
				aIsIfdbProtocolAccountingDefinitionDsMandantCodeIndependentOnCitroenFieldPermissionLevel);
		aMarketSystemConfigurationBaseDataOTO.setCustomerNationalIdentNameFieldPermissionLevel(aCustomerNationalIdentNameFieldPermissionLevel);

		aMarketSystemConfigurationBaseDataOTO.setProtocolRemainingDaysThresholdFieldPermissionLevel(aRemainingDaysThresholdFieldPermissionLevel);
		aMarketSystemConfigurationBaseDataOTO.setCustomerWithoutProtocolInDaysFieldPermissionLevel(
				aCustomerWithoutProtocolInDaysFieldPermissionLevel);
		aMarketSystemConfigurationBaseDataOTO.setShortTermSolicitationAnalysisInDaysFieldPermissionLevel(
				aShortTermSolicitationAnalysisInDaysFieldPermissionLevel);
		aMarketSystemConfigurationBaseDataOTO.setLongTermSolicitationAnalysisInDaysFieldPermissionLevel(
				aLongTermSolicitationAnalysisInDaysFieldPermissionLevel);
		aMarketSystemConfigurationBaseDataOTO.setScoringPointsValidityInDaysFieldPermissionLevel(
				aScoringPointsValidityInDaysFieldPermissionLevel);
		aMarketSystemConfigurationBaseDataOTO.setIsScoringToolProtocolSolicitationDocumentMandatoryFieldPermissionLevel(
				aIsScoringToolProtocolSolicitationDocumentMandatoryFieldPermissionLevel);

		aMarketSystemConfigurationBaseDataOTO.setIsProtocolManagementSupportedFieldPermissionLevel(
				aProtocolManagementSupportedFieldPermissionLevel);
		aMarketSystemConfigurationBaseDataOTO.setIsMultiMandantProtocolCreationSupportedFieldPermissionLevel(
				aIsMultiMandantProtocolCreationSupportedFieldPermissionLevel);
		aMarketSystemConfigurationBaseDataOTO.setIsDefaultDiscountGeneratedInProtocolSolicitationFieldPermissionLevel(
				aIsDefaultDiscountGeneratedInProtocolSolicitationFieldPermissionLevel);

		aMarketSystemConfigurationBaseDataOTO.setIsFinancialApprovalSupportedFieldPermissionLevel(
				aIsFinancialApprovalSupportedFieldPermissionLevel);
		aMarketSystemConfigurationBaseDataOTO.setIsAlphanumericZipCodeSupportedFieldPermissionLevel(
				aIsAlphanumericZipCodeSupportedFieldPermissionLevel);
		aMarketSystemConfigurationBaseDataOTO.setIsDvlaSupportedFieldPermissionLevel(aIsDvlaSupportedFieldPermissionLevel);
		aMarketSystemConfigurationBaseDataOTO.setIsCapReferenceSupportedFieldPermissionLevel(aIsCapReferenceSupportedFieldPermissionLevel);
		aMarketSystemConfigurationBaseDataOTO.setIsLoginEnabledFieldPermissionLevel(aIsLoginEnabledFieldPermissionLevel);

		aMarketSystemConfigurationBaseDataOTO.setMarketSystemConfigurationModificationPermissionLevel(
				aMarketSystemConfigurationModificationPermissionLevel);

		return aMarketSystemConfigurationBaseDataOTO;
	}

	/**
	 * Fills {@link BCiMarketSystemConfigurationValidationResultOTO}
	 *
	 * @param aMarketSystemConfigurationValidationResultOTO OTO to fill
	 * @param aMultiMandantProtocolCreationSupported source data
	 * @param aDefaultDiscountGeneratedInProtocolSolicitation source data
	 * @param aIsMultMandantProtocolCreationSupportedFieldPermissionLevel the permission level
	 * @param aIsDefaultDiscountGeneratedInProtocolSolicitationFieldPermissionLevel the permission level
	 * @return Filled OTO
	 */
	public BCigdMarketSystemConfigurationValidationResultOTO fillMarketSystemConfigurationValidationResultOTO(
			BCigdMarketSystemConfigurationValidationResultOTO aMarketSystemConfigurationValidationResultOTO,
			boolean aMultiMandantProtocolCreationSupported,
			boolean aDefaultDiscountGeneratedInProtocolSolicitation,
			BCnPermissionLevel aIsMultMandantProtocolCreationSupportedFieldPermissionLevel,
			BCnPermissionLevel aIsDefaultDiscountGeneratedInProtocolSolicitationFieldPermissionLevel) {

		aMarketSystemConfigurationValidationResultOTO.setMultiMandantProtocolCreationSupported(aMultiMandantProtocolCreationSupported);
		aMarketSystemConfigurationValidationResultOTO.setDefaultDiscountGeneratedInProtocolSolicitation(
				aDefaultDiscountGeneratedInProtocolSolicitation);

		aMarketSystemConfigurationValidationResultOTO.setIsMultiMandantProtocolCreationSupportedFieldPermissionLevel(
				aIsMultMandantProtocolCreationSupportedFieldPermissionLevel);
		aMarketSystemConfigurationValidationResultOTO.setIsDefaultDiscountGeneratedInProtocolSolicitationFieldPermissionLevel(aIsDefaultDiscountGeneratedInProtocolSolicitationFieldPermissionLevel);

		return aMarketSystemConfigurationValidationResultOTO;
	}

	/**
	 * Fills {@link BCiExternalSystemConfigurationBrowseViewOTO}
	 *
	 * @param aExternalSystemConfigurationBrowseViewOTO OTO to fill
	 * @param aExternalSystemConfigurationItemList browse data
	 * @param aTotalCount total count
	 * @param aExternalSystemConfigurationListExportPermissionLevel permission level
	 * @return filled OTO
	 */
	public BCigdExternalSystemConfigurationBrowseViewOTO fillExternalSystemConfigurationBrowseViewOTO(
			BCigdExternalSystemConfigurationBrowseViewOTO aExternalSystemConfigurationBrowseViewOTO,
			List<BCiExternalSystemConfigurationItemOTO> aExternalSystemConfigurationItemList,
			Long aTotalCount,
			BCnPermissionLevel aExternalSystemConfigurationListExportPermissionLevel) {

		fillBaseDataList(aExternalSystemConfigurationBrowseViewOTO, aExternalSystemConfigurationItemList, aTotalCount);

		aExternalSystemConfigurationBrowseViewOTO.setExternalSystemConfigurationListExportPermissionLevel(
				aExternalSystemConfigurationListExportPermissionLevel);

		return aExternalSystemConfigurationBrowseViewOTO;
	}

	/**
	 * Fills {@link BCiExternalSystemConfigurationDetailOTO}
	 *
	 * @param aExternalSystemConfigurationDetailOTO OTO to fill
	 * @param aExternalSystemConfigurationEO External system configuration EO
	 * @param aMarketFieldPermissionLevel permission level
	 * @param aMandantFieldPermissionLevel permission level
	 * @return filled OTO
	 */
	public BCigdExternalSystemConfigurationDetailOTO fillExternalSystemConfigurationDetailOTO(
			BCigdExternalSystemConfigurationDetailOTO aExternalSystemConfigurationDetailOTO,
			BCcExternalSystemConfigurationEO aExternalSystemConfigurationEO,
			BCnPermissionLevel aMarketFieldPermissionLevel,
			BCnPermissionLevel aMandantFieldPermissionLevel) {

		fillMarketMandantContextAwareOTO(
				aExternalSystemConfigurationDetailOTO,
				aExternalSystemConfigurationEO,
				aMarketFieldPermissionLevel,
				aMandantFieldPermissionLevel);

		BCcExternalSystemEO externalSystemEO = aExternalSystemConfigurationEO.getExternalSystem();

		aExternalSystemConfigurationDetailOTO.setExternalSystemConfigurationId(aExternalSystemConfigurationEO.getExternalSystemConfigurationId());
		aExternalSystemConfigurationDetailOTO.setExternalSystemCode(externalSystemEO.getExternalSystemCode());
		aExternalSystemConfigurationDetailOTO.setExternalSystemName(externalSystemEO.getExternalSystemName());
		aExternalSystemConfigurationDetailOTO.setExternalMarketCode(aExternalSystemConfigurationEO.getExternalMarketCode());
		aExternalSystemConfigurationDetailOTO.setExternalMandantCode(aExternalSystemConfigurationEO.getExternalMandantCode());
		aExternalSystemConfigurationDetailOTO.setExternalMandantSubsidiaryCode(aExternalSystemConfigurationEO.getExternalMandantSubsidiaryCode());
		aExternalSystemConfigurationDetailOTO.setExternalSystemSupported(aExternalSystemConfigurationEO.isExternalSystemSupported());
		aExternalSystemConfigurationDetailOTO.setImportSupported(aExternalSystemConfigurationEO.isImportSupported());
		aExternalSystemConfigurationDetailOTO.setExportSupported(aExternalSystemConfigurationEO.isExportSupported());
		aExternalSystemConfigurationDetailOTO.setExportProcessingSupported(aExternalSystemConfigurationEO.isExportProcessingSupported());
		aExternalSystemConfigurationDetailOTO.setExportFileNamePattern(aExternalSystemConfigurationEO.getExportFileNamePattern());

		aExternalSystemConfigurationDetailOTO.setChangeTimestamp(aExternalSystemConfigurationEO.getChangeTimestamp());

		return aExternalSystemConfigurationDetailOTO;
	}
}
