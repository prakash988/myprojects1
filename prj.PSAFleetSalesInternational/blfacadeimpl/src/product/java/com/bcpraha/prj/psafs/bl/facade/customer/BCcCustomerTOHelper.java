package com.bcpraha.prj.psafs.bl.facade.customer;

import java.math.BigDecimal;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCcgdKeyValueOTO;
import com.bcpraha.common.common.BCiFieldDescriptorOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.BCiMessageOTO;
import com.bcpraha.common.common.BCigdKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.BCsCommonConsts;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.common.BCnDataLifecycleState;
import com.bcpraha.prj.psafs.bl.common.common.BCnEmailSupportLinkDataType;
import com.bcpraha.prj.psafs.bl.common.common.BCnEmailSupportType;
import com.bcpraha.prj.psafs.bl.common.common.BCnNoEmailReason;
import com.bcpraha.prj.psafs.bl.common.context.BCsLocaleContextHolder;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerCareType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerRelationType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerReportPart;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerReportType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCustomerGridViewType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolLevel;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolSalesType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiEmailSupportEmailDataOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.BCigdEmailSupportEmailDataOTO;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCiCustomerDocumentItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCiCustomerItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCiCustomerPersonItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCiCustomerRrdiNumberRelationItemOTO;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonTOHelper;
import com.bcpraha.prj.psafs.bl.facade.resource.BCcDocumentTOHelper;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.report.BCiBonusReportInfoItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdCustomerKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdCustomerTrafficLightOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiConsentToPersonalDataProcessingOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerAddressDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerAreaAssigmentOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerBusinessTypeOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerCarPoolDescriptionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerCarPoolProfileLeaserItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerCarPoolProfileOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerCarPoolSegmentItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerCareDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerCareTypeModificationDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerClassificationOverviewItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerCreationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerDocumentDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerDvlaOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerInterestDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerInterestGroupOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerInterestOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerOverviewItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerOverviewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerPersonBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerPersonDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerPersonInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerPersonInterestGroupOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerPersonInterestOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerPersonInvalidationOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerProfileDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerProtocolInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerProtocolStatisticsOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerReportValidationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerRrdiNumberKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerRrdiNumberRelationBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerRrdiNumberRelationDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerSalesAreaAssigmentOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerSalesAreaItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerSalesAreaMandantOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerScoringInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerScoringItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerScoringLevelOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerSubsidiaryDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerSubsidiaryGlobalImportDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerSubsidiaryGlobalImportItemITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerSubsidiaryItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerTrafficLightOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerWizardOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiExternalCustomerIdentificationOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiSimplifiedCustomerCreationDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdConsentToPersonalDataProcessingOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdCustomerAddressDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdCustomerAreaAssigmentOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdCustomerBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdCustomerBusinessTypeOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdCustomerCarPoolDescriptionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdCustomerCarPoolProfileLeaserItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdCustomerCarPoolProfileOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdCustomerCarPoolSegmentItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdCustomerCareDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdCustomerCareTypeModificationDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdCustomerClassificationOverviewItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdCustomerCreationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdCustomerDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdCustomerDocumentBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdCustomerDocumentDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdCustomerDvlaOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdCustomerInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdCustomerInterestDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdCustomerInterestGroupOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdCustomerInterestOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdCustomerKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdCustomerOverviewItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdCustomerOverviewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdCustomerPersonBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdCustomerPersonDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdCustomerPersonInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdCustomerPersonInterestGroupOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdCustomerPersonInterestOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdCustomerPersonInvalidationOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdCustomerProfileDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdCustomerProtocolInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdCustomerProtocolStatisticsOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdCustomerReportValidationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdCustomerRrdiNumberKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdCustomerRrdiNumberRelationBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdCustomerRrdiNumberRelationDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdCustomerSalesAreaAssigmentOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdCustomerSalesAreaItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdCustomerSalesAreaMandantOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdCustomerScoringInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdCustomerScoringItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdCustomerScoringLevelOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdCustomerSubsidiaryDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdCustomerSubsidiaryGlobalImportDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdCustomerSubsidiaryGlobalImportItemITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdCustomerSubsidiaryItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdCustomerTrafficLightOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdCustomerWizardOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdExternalCustomerIdentificationOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdSimplifiedCustomerCreationDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCnCustomerMarketDependentCareType;
import com.bcpraha.prj.psafs.bl.facade.to.customer.report.BCiCustomerPersonReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.report.BCiCustomerProtocolReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.report.BCiCustomerReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.report.BCiCustomerReportDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.report.BCiCustomerReportDocumentItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.report.BCiCustomerSubsidiaryReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.report.BCiCustomerSubsidiaryReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.report.BCigdCustomerPersonReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.report.BCigdCustomerProtocolReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.report.BCigdCustomerReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.report.BCigdCustomerReportDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.report.BCigdCustomerReportDocumentItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.report.BCigdCustomerSubsidiaryReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.report.BCigdCustomerSubsidiaryReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.extsys.BCiExternalSystemDataExportStatisticsOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.report.BCiProtocolReportInfoItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCcgdCurrencyKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCcgdLanguageKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiCurrencyKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiKamDistrictAssigmentOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiUserKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCnKamDistrictAssigmentType;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCnSalesAreaAssigmentType;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcConsentToPersonalDataProcessingEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerBusinessTypeEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerCarPoolProfileEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerCarPoolProfileLeaserEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerClassificationEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerDocumentEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerDvlaEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerInterestEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerInterestGroupEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerOriginEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerPersonEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerPersonOptInEmailEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerProtocolStatisticsEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerRelationEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerReportDocumentEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerReportDocumentItemEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerRrdiNumberEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerSalesAreaEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerTrafficLightEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.arcad.BCcArcadActorEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcPromoCodeEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolCustomerSubsidiaryAccessEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolPromoCodeEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolTypeEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcCountryEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcCurrencyEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcLanguageEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSalesAreaEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSalutationEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCcCustomerTOHelper}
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
public class BCcCustomerTOHelper extends BCcCommonTOHelper {

	@Autowired
	private BCcDocumentTOHelper documentTOHelper;

	/**
	 * Fills {@link BCiCustomerBrowseViewOTO}
	 *
	 * @param aCustomerBrowseViewOTO customer browse view OTO
	 * @param aCustomerList customer list
	 * @param aTotalCount total list
	 * @param aCustomerCreationPermissionLevel customer creation permission level
	 * @param aCustomerExportListPermissionLevel customer list export permission level
	 * @return filled customer OTO
	 */
	public BCigdCustomerBrowseViewOTO fillCustomerBrowseViewOTO(
			BCigdCustomerBrowseViewOTO aCustomerBrowseViewOTO,
			List<BCiCustomerItemOTO> aCustomerList,
			Long aTotalCount,
			BCnPermissionLevel aCustomerCreationPermissionLevel,
			BCnPermissionLevel aCustomerExportListPermissionLevel) {

		fillBaseDataList(aCustomerBrowseViewOTO, aCustomerList, aTotalCount);

		aCustomerBrowseViewOTO.setCustomerCreationPermissionLevel(aCustomerCreationPermissionLevel);
		aCustomerBrowseViewOTO.setCustomerExportListPermissionLevel(aCustomerExportListPermissionLevel);

		return aCustomerBrowseViewOTO;
	}

	/**
	 * Fills {@link BCiCustomerOverviewItemOTO}
	 *
	 * @param aCustomerOverviewItemOTO TO to fill
	 * @param aCustomerCount Number of customers
	 * @param aCustomerGridViewType Customer grid view type
	 * @param aViewCustomerOverviewItemPermissionLevel the item visibility - permission level
	 * @return Filled TO
	 */
	public BCigdCustomerOverviewItemOTO fillCustomerOverviewItemOTO(
			BCigdCustomerOverviewItemOTO aCustomerOverviewItemOTO,
			Integer aCustomerCount,
			BCnCustomerGridViewType aCustomerGridViewType,
			BCnPermissionLevel aViewCustomerOverviewItemPermissionLevel) {

		aCustomerOverviewItemOTO.setCustomerCount(aCustomerCount == null ? 0 : aCustomerCount);
		aCustomerOverviewItemOTO.setCustomerGridViewType(aCustomerGridViewType);

		aCustomerOverviewItemOTO.setViewCustomerOverviewItemPermissionLevel(aViewCustomerOverviewItemPermissionLevel);

		return aCustomerOverviewItemOTO;
	}

	/**
	 * Fills {@link BCiCustomerClassificationOverviewItemOTO}
	 *
	 * @param aCustomerClassificationOverviewItemOTO TO to fill
	 * @param aCustomerClassificationId Identifier of the customer classification
	 * @param aCustomerClassificationName Name of the customer classification
	 * @param aCustomerCount Number of customers
	 * @param aCustomerGridViewType Customer grid view type
	 * @param aViewCustomerOverviewItemPermissionLevel the item visibility - permission level
	 * @return Filled TO
	 */
	public BCigdCustomerClassificationOverviewItemOTO fillCustomerClassificationOverviewItemOTO(
			BCigdCustomerClassificationOverviewItemOTO aCustomerClassificationOverviewItemOTO,
			BCcDataId aCustomerClassificationId,
			String aCustomerClassificationName,
			Integer aCustomerCount,
			BCnCustomerGridViewType aCustomerGridViewType,
			BCnPermissionLevel aViewCustomerOverviewItemPermissionLevel) {

		fillCustomerOverviewItemOTO(
				aCustomerClassificationOverviewItemOTO,
				aCustomerCount,
				aCustomerGridViewType,
				aViewCustomerOverviewItemPermissionLevel);

		aCustomerClassificationOverviewItemOTO.setCustomerClassificationId(aCustomerClassificationId);
		aCustomerClassificationOverviewItemOTO.setCustomerClassificationName(aCustomerClassificationName);

		return aCustomerClassificationOverviewItemOTO;
	}

	/**
	 * Fills {@link BCiCustomerOverviewOTO}
	 *
	 * @param aCustomerOverviewOTO TO to fill
	 * @param aIsOnlyDirectCustomerCare Indicates whether there are shown only the customers with
	 * 		direct customer care
	 * @param aResponsibleKamUserOTO Selected kam responsible user
	 * @param aCustomers Number customers
	 * @param aProspectiveCustomers Number of prospective customers
	 * @param aFormerCustomers Number of former customers
	 * @param aCustomerClassificationOverviewList List of
	 * @param aCustomerOverviewForOtherUsersPermissionLevel Customer overview for other users -
	 * 		permission level
	 * @return Filled TO
	 */
	public BCigdCustomerOverviewOTO fillCustomerOverviewOTO(
			BCigdCustomerOverviewOTO aCustomerOverviewOTO,
			boolean aIsOnlyDirectCustomerCare,
			BCiKeyValueOTO<BCcDataId, String> aResponsibleKamUserOTO,
			BCiCustomerOverviewItemOTO aCustomers,
			BCiCustomerOverviewItemOTO aProspectiveCustomers,
			BCiCustomerOverviewItemOTO aFormerCustomers,
			List<BCiCustomerClassificationOverviewItemOTO> aCustomerClassificationOverviewList,
			BCnPermissionLevel aCustomerOverviewForOtherUsersPermissionLevel) {

		aCustomerOverviewOTO.setOnlyDirectCustomerCare(aIsOnlyDirectCustomerCare);
		aCustomerOverviewOTO.setResponsibleKamUser(aResponsibleKamUserOTO);

		aCustomerOverviewOTO.setCustomers(aCustomers);
		aCustomerOverviewOTO.setProspectiveCustomers(aProspectiveCustomers);
		aCustomerOverviewOTO.setFormerCustomers(aFormerCustomers);

		aCustomerOverviewOTO.setCustomerClassificationOverviewList(aCustomerClassificationOverviewList);

		aCustomerOverviewOTO.setCustomerOverviewForOtherUsersPermissionLevel(aCustomerOverviewForOtherUsersPermissionLevel);

		return aCustomerOverviewOTO;
	}

	/**
	 * Fills {@link BCiCustomerKeyValueOTO}
	 *
	 * @param aCustomerKeyValueOTO TO to fill
	 * @param aCustomerEO the name of the customer
	 * @return Filled TO
	 */
	public BCigdCustomerKeyValueOTO fillCustomerKeyValueOTO(BCigdCustomerKeyValueOTO aCustomerKeyValueOTO, BCcCustomerEO aCustomerEO) {

		super.fillCommonCustomerKeyValueOTO(aCustomerKeyValueOTO, aCustomerEO);

		return aCustomerKeyValueOTO;
	}

	/**
	 * Fills {@link BCiCustomerTrafficLightOTO}
	 *
	 * @param aCustomerTrafficLightOTO OTO to fill
	 * @param aCustomerTrafficLightEO Source data
	 * @return Filled OTO
	 */
	public BCigdCustomerTrafficLightOTO fillCustomerTrafficLightOTO(
			BCigdCustomerTrafficLightOTO aCustomerTrafficLightOTO,
			BCcCustomerTrafficLightEO aCustomerTrafficLightEO) {

		fillLibraryItemOTO(aCustomerTrafficLightOTO, aCustomerTrafficLightEO);
		aCustomerTrafficLightOTO.setColor(aCustomerTrafficLightEO.getColor());

		return aCustomerTrafficLightOTO;
	}

	/**
	 * Fills {@link BCiCustomerBusinessTypeOTO}
	 *
	 * @param aCustomerBusinessTypeOTO OTO to fill
	 * @param aCustomerBusinessTypeEO Source data
	 * @param aLeaserFieldPermissionLevel the permission level
	 * @return Filled OTO
	 */
	public BCigdCustomerBusinessTypeOTO fillCustomerBusinessTypeOTO(
			BCigdCustomerBusinessTypeOTO aCustomerBusinessTypeOTO,
			BCcCustomerBusinessTypeEO aCustomerBusinessTypeEO,
			BCnPermissionLevel aLeaserFieldPermissionLevel) {

		fillLibraryItemOTO(aCustomerBusinessTypeOTO, aCustomerBusinessTypeEO);
		aCustomerBusinessTypeOTO.setIsLeaser(aCustomerBusinessTypeEO.isLeaser() ? true : null);
		aCustomerBusinessTypeOTO.setLeaserFieldPermissionLevel(aLeaserFieldPermissionLevel);

		return aCustomerBusinessTypeOTO;
	}

	/**
	 * Fills {@link BCiCustomerInfoOTO}
	 *
	 * @param aCustomerInfoOTO TO to fill
	 * @param aCustomerEO Source data
	 * @param aMarketFieldPermissionLevel permission
	 * @return Filled TO
	 */
	public BCigdCustomerInfoOTO fillCustomerInfoOTO(
			BCigdCustomerInfoOTO aCustomerInfoOTO,
			BCcCustomerEO aCustomerEO,
			BCnPermissionLevel aMarketFieldPermissionLevel) {

		fillMarketContextAwareOTO(aCustomerInfoOTO, aCustomerEO.getMarket(), aMarketFieldPermissionLevel);

		String streetAndNumber = BCsCommonUtils.resolveStreetAndNumber(aCustomerEO.getStreet(), aCustomerEO.getStreetNumber());
		String zipAndCity = BCsCommonUtils.resolveZipAndCity(aCustomerEO.getZip(), aCustomerEO.getCity());
		BCnCustomerMarketDependentCareType customerCareType = BCnCustomerMarketDependentCareType.resolveCustomerMarketDependentCareType(
				aCustomerEO.getCustomerCareType(),
				aCustomerEO.getMarket().isInternationalMarket());
		BCcCustomerBusinessTypeEO customerBusinessTypeEO = aCustomerEO.getCustomerBusinessType();

		aCustomerInfoOTO.setCustomerId(aCustomerEO.getCustomerId());
		aCustomerInfoOTO.setMarketId(aCustomerEO.getMarketId());
		aCustomerInfoOTO.setCustomerCode(aCustomerEO.getCustomerCode());
		aCustomerInfoOTO.setCustomerNationalIdent(aCustomerEO.getCustomerNationalIdent());
		aCustomerInfoOTO.setCustomerVatIdent(aCustomerEO.getCustomerVatIdent());
		aCustomerInfoOTO.setCustomerLegalName(aCustomerEO.getCustomerLegalName());
		aCustomerInfoOTO.setStreet(aCustomerEO.getStreet());
		aCustomerInfoOTO.setStreetNumber(aCustomerEO.getStreetNumber());
		aCustomerInfoOTO.setStreetAndNumber(streetAndNumber);
		aCustomerInfoOTO.setCity(aCustomerEO.getCity());
		aCustomerInfoOTO.setZip(aCustomerEO.getZip());
		aCustomerInfoOTO.setZipAndCity(zipAndCity);
		aCustomerInfoOTO.setCustomerType(aCustomerEO.getCustomerType());
		aCustomerInfoOTO.setCustomerBusinessTypeName(
				customerBusinessTypeEO == null ? null : customerBusinessTypeEO.getCustomerBusinessTypeName());
		aCustomerInfoOTO.setCustomerCareType(customerCareType);

		return aCustomerInfoOTO;
	}

	/**
	 * Fills {@link BCiCustomerSubsidiaryItemOTO}
	 *
	 * @param aCustomerSubsidiaryInfoOTO TO to fill
	 * @param aCustomerRelationEO customer relation EO
	 * @param aState state
	 * @param aValidUntilModificationPermissionLevel permission level
	 * @param aSubsidiaryRemovalPermissionLevel permission level
	 * @param aCustomerViewingPermissionLevel permission level
	 * @param aCustomerModificationPermissionLevel permission level
	 * @return Filled TO
	 */
	public BCigdCustomerSubsidiaryItemOTO fillCustomerSubsidiaryItemOTO(
			BCigdCustomerSubsidiaryItemOTO aCustomerSubsidiaryInfoOTO,
			BCcCustomerRelationEO aCustomerRelationEO,
			BCnDataLifecycleState aState,
			BCnPermissionLevel aValidUntilModificationPermissionLevel,
			BCnPermissionLevel aSubsidiaryRemovalPermissionLevel,
			BCnPermissionLevel aCustomerViewingPermissionLevel,
			BCnPermissionLevel aCustomerModificationPermissionLevel) {

		fillCustomerSubsidiaryItemOTO(
				aCustomerSubsidiaryInfoOTO,
				aCustomerRelationEO,
				aCustomerRelationEO.getSlaveCustomer(),
				aCustomerRelationEO.getValidSince(),
				aCustomerRelationEO.getValidUntil(),
				aState,
				aValidUntilModificationPermissionLevel,
				aSubsidiaryRemovalPermissionLevel,
				aCustomerViewingPermissionLevel,
				aCustomerModificationPermissionLevel);

		return aCustomerSubsidiaryInfoOTO;
	}

	/**
	 * Fills {@link BCiCustomerSubsidiaryItemOTO}
	 *
	 * @param aCustomerSubsidiaryInfoOTO TO to fill
	 * @param aCustomerRelationEO customer relation
	 * @param aCustomerEO customer
	 * @param aValidSince validSince
	 * @param aValidUntil validUntil
	 * @param aState state
	 * @param aValidUntilModificationPermissionLevel permission level
	 * @param aSubsidiaryRemovalPermissionLevel permission level
	 * @param aCustomerViewingPermissionLevel permission level
	 * @param aCustomerModificationPermissionLevel permission level
	 * @return Filled TO
	 */
	public BCigdCustomerSubsidiaryItemOTO fillCustomerSubsidiaryItemOTO(
			BCigdCustomerSubsidiaryItemOTO aCustomerSubsidiaryInfoOTO,
			BCcCustomerRelationEO aCustomerRelationEO,
			BCcCustomerEO aCustomerEO,
			Date aValidSince,
			Date aValidUntil,
			BCnDataLifecycleState aState,
			BCnPermissionLevel aValidUntilModificationPermissionLevel,
			BCnPermissionLevel aSubsidiaryRemovalPermissionLevel,
			BCnPermissionLevel aCustomerViewingPermissionLevel,
			BCnPermissionLevel aCustomerModificationPermissionLevel) {

		boolean visible = BCnPermissionLevel.ENABLED.equals(aCustomerViewingPermissionLevel);
		aCustomerSubsidiaryInfoOTO.setCustomerRelationId(aCustomerRelationEO != null ? aCustomerRelationEO.getCustomerRelationId() : null);
		aCustomerSubsidiaryInfoOTO.setCustomerId(aCustomerEO.getCustomerId());
		aCustomerSubsidiaryInfoOTO.setCustomerCode(visible ? aCustomerEO.getCustomerCode() : INVISIBLE_DATA);
		aCustomerSubsidiaryInfoOTO.setCustomerNationalIdent(visible ? aCustomerEO.getCustomerNationalIdent() : INVISIBLE_DATA);
		aCustomerSubsidiaryInfoOTO.setCustomerLegalName(visible ? aCustomerEO.getCustomerLegalName() : INVISIBLE_DATA);
		aCustomerSubsidiaryInfoOTO.setLeaser(aCustomerEO.isLeaser());
		aCustomerSubsidiaryInfoOTO.setCity(visible ? aCustomerEO.getCity() : INVISIBLE_DATA);
		aCustomerSubsidiaryInfoOTO.setZip(visible ? aCustomerEO.getZip() : INVISIBLE_DATA);
		aCustomerSubsidiaryInfoOTO.setValidSince(aValidSince);
		aCustomerSubsidiaryInfoOTO.setValidUntil(aValidUntil);
		aCustomerSubsidiaryInfoOTO.setState(aState);

		aCustomerSubsidiaryInfoOTO.setSubsidiaryRemovalPermissionLevel(aSubsidiaryRemovalPermissionLevel);
		aCustomerSubsidiaryInfoOTO.setValidUntilModificationPermissionLevel(aValidUntilModificationPermissionLevel);
		aCustomerSubsidiaryInfoOTO.setSubsidiaryModificationPermissionLevel(aCustomerModificationPermissionLevel);
		aCustomerSubsidiaryInfoOTO.setCustomerViewingPermissionLevel(aCustomerViewingPermissionLevel);

		return aCustomerSubsidiaryInfoOTO;
	}

	/**
	 * Fills {@link BCiCustomerSubsidiaryGlobalImportItemITO}
	 *
	 * @param aCustomerSubsidiaryGlobalImportItemOTO TO to fill
	 * @param aCustomerRelationEO customer relation EO
	 * @param aSlaveCustomerEO slave customer EO
	 * @param aValidSince valid since
	 * @param aValidUntil valid until
	 * @return Filled TO
	 */
	public BCigdCustomerSubsidiaryGlobalImportItemITO fillCustomerSubsidiaryGlobalImportItemOTO(
			BCigdCustomerSubsidiaryGlobalImportItemITO aCustomerSubsidiaryGlobalImportItemOTO,
			BCcCustomerRelationEO aCustomerRelationEO, BCcCustomerEO aSlaveCustomerEO,
			Date aValidSince,
			Date aValidUntil) {

		aCustomerSubsidiaryGlobalImportItemOTO.setCustomerRelationId(
				aCustomerRelationEO != null ? aCustomerRelationEO.getCustomerRelationId() : null);
		aCustomerSubsidiaryGlobalImportItemOTO.setCustomerId(aSlaveCustomerEO.getCustomerId());
		aCustomerSubsidiaryGlobalImportItemOTO.setCustomerCode(aSlaveCustomerEO.getCustomerCode());
		aCustomerSubsidiaryGlobalImportItemOTO.setValidSince(aValidSince);
		aCustomerSubsidiaryGlobalImportItemOTO.setValidUntil(aValidUntil);

		return aCustomerSubsidiaryGlobalImportItemOTO;
	}

	/**
	 * Fills {@link BCiCustomerSubsidiaryGlobalImportDataITO}
	 *
	 * @param aCustomerSubsidiaryGlobalImportDataOTO TO to fill
	 * @param aMasterCustomerEO master customer EO
	 * @param aCustomerSubsidiaryGlobalImportItemList customer subsidiary import item list
	 * @return Filled TO
	 */
	public BCigdCustomerSubsidiaryGlobalImportDataITO fillCustomerSubsidiaryGlobalImportDataOTO(
			BCigdCustomerSubsidiaryGlobalImportDataITO aCustomerSubsidiaryGlobalImportDataOTO,
			BCcCustomerEO aMasterCustomerEO,
			List<BCiCustomerSubsidiaryGlobalImportItemITO> aCustomerSubsidiaryGlobalImportItemList) {

		aCustomerSubsidiaryGlobalImportDataOTO.setMasterCustomerId(aMasterCustomerEO.getCustomerId());
		aCustomerSubsidiaryGlobalImportDataOTO.setSlaveCustomerList(aCustomerSubsidiaryGlobalImportItemList);

		return aCustomerSubsidiaryGlobalImportDataOTO;
	}

	/**
	 * Fills {@link BCiCustomerDetailOTO}
	 *
	 * @param aCustomerDetailOTO TO to fill
	 * @param aCustomerEO Source data
	 * @param aMainCustomerPersonName Main customer person name
	 * @param aOwnerInfo owner info
	 * @param aOwnerAreaInfo owner area info
	 * @param aCustomerProtocolStatisticsOTO customer protocol statistics OTO
	 * @param aExternalSystemDataExportStatisticsOTO external system data export statistics OTO
	 * @param aCustomerDeletionPermissionLevel Permission level
	 * @param aViewCustomerReportPermissionLevel permission level
	 * @param aViewCustomerContactListPermissionLevel Permission level
	 * @param aViewCustomerPersonListPermissionLevel Permission level
	 * @param aViewCustomerDocumentListPermissionLevel Permission level
	 * @param aViewCustomerRrdiNumberRelationPermissionLevel Permission level
	 * @param aViewCustomerProtocolListPermissionLevel Permission level
	 * @param aViewCustomerProtocolRequestListPermissionLevel Permission level
	 * @param aViewCustomerBonusListPermissionLevel Permission level
	 * @param aViewCustomerBonusPaymentListPermissionLevel Permission level
	 * @param aViewCustomerAddressDataPermissionLevel Permission level
	 * @param aViewCustomerCareDataPermissionLevel Permission level
	 * @param aViewCustomerProfileDataPermissionLevel Permission level
	 * @param aViewCustomerInterestDataPermissionLevel Permission level
	 * @param aViewCustomerSubsidiaryDataPermissionLevel Permission level
	 * @param aViewCustomerSubsidiaryListPermissionLevel Permission level
	 * @param aViewCustomerPaymentTermListPermissionLevel Permission level
	 * @param aViewCustomerMainCustomerPersonPermissionLevel Permission level
	 * @param aViewCustomerPhonePermissionLevel Permission level
	 * @param aViewMasterCustomerPermissionLevel Permission level
	 * @param aViewCustomerProtocolStatisticsPermissionLevel Permission level
	 * @param aMarketFieldPermissionLevel Permission level
	 * @return Filled TO
	 */
	public BCigdCustomerDetailOTO fillCustomerDetailOTO(
			BCigdCustomerDetailOTO aCustomerDetailOTO,
			BCcCustomerEO aCustomerEO,
			String aMainCustomerPersonName,
			String aOwnerInfo,
			String aOwnerAreaInfo,
			BCiCustomerProtocolStatisticsOTO aCustomerProtocolStatisticsOTO,
			BCiExternalSystemDataExportStatisticsOTO aExternalSystemDataExportStatisticsOTO,
			BCnPermissionLevel aCustomerDeletionPermissionLevel,
			BCnPermissionLevel aViewCustomerReportPermissionLevel,
			BCnPermissionLevel aViewCustomerContactListPermissionLevel,
			BCnPermissionLevel aViewCustomerPersonListPermissionLevel,
			BCnPermissionLevel aViewCustomerDocumentListPermissionLevel,
			BCnPermissionLevel aViewCustomerRrdiNumberRelationPermissionLevel,
			BCnPermissionLevel aViewCustomerProtocolListPermissionLevel,
			BCnPermissionLevel aViewCustomerProtocolRequestListPermissionLevel,
			BCnPermissionLevel aViewCustomerBonusListPermissionLevel,
			BCnPermissionLevel aViewCustomerBonusPaymentListPermissionLevel,
			BCnPermissionLevel aViewCustomerAddressDataPermissionLevel,
			BCnPermissionLevel aViewCustomerCareDataPermissionLevel,
			BCnPermissionLevel aViewCustomerProfileDataPermissionLevel,
			BCnPermissionLevel aViewCustomerInterestDataPermissionLevel,
			BCnPermissionLevel aViewCustomerSubsidiaryDataPermissionLevel,
			BCnPermissionLevel aViewCustomerSubsidiaryListPermissionLevel,
			BCnPermissionLevel aViewCustomerPaymentTermListPermissionLevel,
			BCnPermissionLevel aViewCustomerMainCustomerPersonPermissionLevel,
			BCnPermissionLevel aViewCustomerPhonePermissionLevel,
			BCnPermissionLevel aViewMasterCustomerPermissionLevel,
			BCnPermissionLevel aViewCustomerProtocolStatisticsPermissionLevel,
			BCnPermissionLevel aMarketFieldPermissionLevel) {

		fillCustomerInfoOTO(aCustomerDetailOTO, aCustomerEO, aMarketFieldPermissionLevel);
		fillExternalSystemDataExportAwareOTO(aCustomerDetailOTO, aExternalSystemDataExportStatisticsOTO);

		BCnCustomerRelationType customerRelationType = aCustomerEO.getCustomerRelationType();
		BCiKeyValueOTO<BCcDataId, String> masterCustomerOTO;

		BCcCustomerEO masterCustomerEO = aCustomerEO.getMasterCustomer();
		if (masterCustomerEO != null) {
			masterCustomerOTO = fillKeyValueOTO(
					new BCcgdKeyValueOTO<>(),
					masterCustomerEO.getCustomerId(),
					BCsCommonUtils.resolveCustomerNameAndNumber(masterCustomerEO.getCustomerLegalName(), masterCustomerEO.getCustomerCode()));
		}
		else {
			masterCustomerOTO = null;
		}

		BCcCustomerClassificationEO customerClassificationEO = aCustomerEO.getCustomerClassification();
		BCiKeyValueOTO<BCcDataId, String> customerClassificationOTO = createLibraryItemOTO(customerClassificationEO);

		BCcCustomerOriginEO customerOriginEO = aCustomerEO.getCustomerOrigin();
		BCiKeyValueOTO<BCcDataId, String> customerOriginOTO;
		if (customerOriginEO == null) {
			customerOriginOTO = null;
		}
		else {
			customerOriginOTO = fillKeyValueOTO(
					new BCcgdKeyValueOTO<>(),
					customerOriginEO.getCustomerOriginId(),
					customerOriginEO.getCustomerOriginGroup().getCustomerOriginGroupName() + " - " + customerOriginEO.getCustomerOriginName());
		}

		aCustomerDetailOTO.setPhone(aCustomerEO.getPhone());
		aCustomerDetailOTO.setFax(aCustomerEO.getFax());
		aCustomerDetailOTO.setEmail(aCustomerEO.getEmail());
		aCustomerDetailOTO.setWww(aCustomerEO.getWww());
		aCustomerDetailOTO.setOwnerInfo(aOwnerInfo);
		aCustomerDetailOTO.setOwnerAreaInfo(aOwnerAreaInfo);
		aCustomerDetailOTO.setCustomerClassification(customerClassificationOTO);
		aCustomerDetailOTO.setCustomerOrigin(customerOriginOTO);
		aCustomerDetailOTO.setCustomerRelationType(customerRelationType);
		aCustomerDetailOTO.setMasterCustomer(masterCustomerOTO);
		aCustomerDetailOTO.setMainCustomerPersonName(aMainCustomerPersonName);
		aCustomerDetailOTO.setCustomerProtocolStatistics(aCustomerProtocolStatisticsOTO);

		aCustomerDetailOTO.setCustomerDeletionPermissionLevel(aCustomerDeletionPermissionLevel);

		aCustomerDetailOTO.setViewCustomerReportPermissionLevel(aViewCustomerReportPermissionLevel);
		aCustomerDetailOTO.setViewCustomerContactListPermissionLevel(aViewCustomerContactListPermissionLevel);
		aCustomerDetailOTO.setViewCustomerPersonListPermissionLevel(aViewCustomerPersonListPermissionLevel);
		aCustomerDetailOTO.setViewCustomerDocumentListPermissionLevel(aViewCustomerDocumentListPermissionLevel);
		aCustomerDetailOTO.setViewCustomerRrdiNumberRelationListPermissionLevel(aViewCustomerRrdiNumberRelationPermissionLevel);
		aCustomerDetailOTO.setViewCustomerProtocolListPermissionLevel(aViewCustomerProtocolListPermissionLevel);
		aCustomerDetailOTO.setViewCustomerProtocolRequestListPermissionLevel(aViewCustomerProtocolRequestListPermissionLevel);
		aCustomerDetailOTO.setViewCustomerBonusListPermissionLevel(aViewCustomerBonusListPermissionLevel);
		aCustomerDetailOTO.setViewCustomerBonusPaymentListPermissionLevel(aViewCustomerBonusPaymentListPermissionLevel);
		aCustomerDetailOTO.setViewCustomerAddressDataPermissionLevel(aViewCustomerAddressDataPermissionLevel);
		aCustomerDetailOTO.setViewCustomerCareDataPermissionLevel(aViewCustomerCareDataPermissionLevel);
		aCustomerDetailOTO.setViewCustomerProfileDataPermissionLevel(aViewCustomerProfileDataPermissionLevel);
		aCustomerDetailOTO.setViewCustomerInterestDataPermissionLevel(aViewCustomerInterestDataPermissionLevel);
		aCustomerDetailOTO.setViewCustomerSubsidiaryDataPermissionLevel(aViewCustomerSubsidiaryDataPermissionLevel);
		aCustomerDetailOTO.setViewCustomerSubsidiaryListPermissionLevel(aViewCustomerSubsidiaryListPermissionLevel);
		aCustomerDetailOTO.setViewCustomerPaymentTermListPermissionLevel(aViewCustomerPaymentTermListPermissionLevel);

		aCustomerDetailOTO.setViewCustomerMainCustomerPersonPermissionLevel(aViewCustomerMainCustomerPersonPermissionLevel);
		aCustomerDetailOTO.setViewCustomerPhonePermissionLevel(aViewCustomerPhonePermissionLevel);
		aCustomerDetailOTO.setViewMasterCustomerPermissionLevel(aViewMasterCustomerPermissionLevel);
		aCustomerDetailOTO.setViewCustomerProtocolStatistics(aViewCustomerProtocolStatisticsPermissionLevel);

		return aCustomerDetailOTO;
	}

	/**
	 * @param aCustomerProtocolStatisticsOTO OTO to fill
	 * @param aCustomerProtocolInfoList customer protocol info list
	 * @return filled OTO
	 */
	public BCigdCustomerProtocolStatisticsOTO fillCustomerProtocolStatistics(
			BCigdCustomerProtocolStatisticsOTO aCustomerProtocolStatisticsOTO,
			List<BCiCustomerProtocolInfoOTO> aCustomerProtocolInfoList) {

		aCustomerProtocolStatisticsOTO.setCustomerProtocolInfoList(aCustomerProtocolInfoList);

		return aCustomerProtocolStatisticsOTO;
	}

	/**
	 * @param aCustomerProtocolStatisticsOTO OTO to fill
	 * @param aMarketMandantEO the market mandant
	 * @param aCustomerProtocolStatisticsEO customer protocol statistics EO
	 * @return filled OTO
	 */
	public BCigdCustomerProtocolInfoOTO fillCustomerProtocolInfo(
			BCigdCustomerProtocolInfoOTO aCustomerProtocolStatisticsOTO,
			BCcMarketMandantEO aMarketMandantEO,
			BCcCustomerProtocolStatisticsEO aCustomerProtocolStatisticsEO) {

		BCcMandantEO mandantEO = aMarketMandantEO.getMandant();

		Integer lastProtocolRemainingDays =
				aCustomerProtocolStatisticsEO == null ? null : aCustomerProtocolStatisticsEO.getLastProtocolRemainingDays();

		aCustomerProtocolStatisticsOTO.setMandant(mandantEO.getMandant());
		aCustomerProtocolStatisticsOTO.setMandantCode(
				aMarketMandantEO.getExternalMandantCode() == null ? mandantEO.getMandantCode() : aMarketMandantEO.getExternalMandantCode());
		aCustomerProtocolStatisticsOTO.setLastProtocolRemainingDays(lastProtocolRemainingDays);

		return aCustomerProtocolStatisticsOTO;
	}

	/**
	 * Fills {@link BCiCustomerWizardOTO}
	 *
	 * @param aCustomerWizardOTO TO to fill
	 * @param aCustomerAddressDataOTO Customer address data
	 * @param aCustomerCareDataOTO Customer care data
	 * @param aMainCustomerPersonDetailOTO Main customer person detail
	 * @return Filled TO
	 */
	public BCigdCustomerWizardOTO fillCustomerWizard(
			BCigdCustomerWizardOTO aCustomerWizardOTO,
			BCiCustomerAddressDataOTO aCustomerAddressDataOTO,
			BCiCustomerCareDataOTO aCustomerCareDataOTO,
			BCiCustomerPersonDetailOTO aMainCustomerPersonDetailOTO) {

		aCustomerWizardOTO.setCustomerAddress(aCustomerAddressDataOTO);
		aCustomerWizardOTO.setCustomerCare(aCustomerCareDataOTO);
		aCustomerWizardOTO.setMainCustomerPerson(aMainCustomerPersonDetailOTO);

		return aCustomerWizardOTO;
	}

	/**
	 * Fills {@link BCiCustomerReportDetailOTO}
	 *
	 * @param aCustomerReportDetailOTO TO to fill
	 * @param aCustomerEO customer EO
	 * @param aCustomerReportType customer report type
	 * @param aLeaserCustomerEO leaser customer
	 * @param aAvailableCustomerReportPartList available part list
	 * @param aCustomerReportPartList customer report part list
	 * @param aIsCustomerSubsidiaryListIncluded include customer subsidiaries
	 * @param aProtocolList protocol list
	 * @param aBonusList bonus list
	 * @param aValidSince protocol valid since
	 * @param aValidUntil protocol valid until
	 * @param aLanguageEO language
	 * @param aAvailableLanguageList available language list
	 * @param aCustomerReportDocumentList customer report document list
	 * @param aCustomerLeaserFieldPermissionLevel permission level
	 * @param aCustomerReportGenerationPermissionLevel permission
	 * @param aCustomerLeaserProtocolCarModelVersionReportGenerationPermissionLevel permission level
	 * @return filled OTO
	 */
	public BCigdCustomerReportDetailOTO fillCustomerReportDetailOTO(
			BCigdCustomerReportDetailOTO aCustomerReportDetailOTO,
			BCcCustomerEO aCustomerEO,
			BCnCustomerReportType aCustomerReportType,
			BCcCustomerEO aLeaserCustomerEO,
			List<BCnCustomerReportPart> aAvailableCustomerReportPartList,
			List<BCnCustomerReportPart> aCustomerReportPartList,
			boolean aIsCustomerSubsidiaryListIncluded,
			List<BCiProtocolReportInfoItemOTO> aProtocolList,
			List<BCiBonusReportInfoItemOTO> aBonusList,
			Date aValidSince,
			Date aValidUntil,
			BCcLanguageEO aLanguageEO,
			List<BCiKeyValueOTO<BCcDataId, String>> aAvailableLanguageList,
			List<BCiCustomerReportDocumentItemOTO> aCustomerReportDocumentList,
			BCnPermissionLevel aCustomerLeaserFieldPermissionLevel,
			BCnPermissionLevel aCustomerReportGenerationPermissionLevel,
			BCnPermissionLevel aCustomerLeaserProtocolCarModelVersionReportGenerationPermissionLevel) {

		aCustomerReportDetailOTO.setCustomerId(aCustomerEO.getCustomerId());
		aCustomerReportDetailOTO.setCustomerReportType(aCustomerReportType);
		aCustomerReportDetailOTO.setCustomerLeaser(
				aLeaserCustomerEO != null ? fillCustomerKeyValueOTO(new BCcgdCustomerKeyValueOTO(), aLeaserCustomerEO) : null);
		aCustomerReportDetailOTO.setCustomerReportPartList(aCustomerReportPartList);
		aCustomerReportDetailOTO.setAvailableCustomerReportPartList(aAvailableCustomerReportPartList);
		aCustomerReportDetailOTO.setCustomerSubsidiaryListIncluded(aIsCustomerSubsidiaryListIncluded);
		aCustomerReportDetailOTO.setProtocolValidSince(aValidSince);
		aCustomerReportDetailOTO.setProtocolValidUntil(aValidUntil);
		aCustomerReportDetailOTO.setProtocolValidityPeriodFilterUsedForCarModels(false);
		aCustomerReportDetailOTO.setProtocolType(createAllItemKeyValueOTO());
		aCustomerReportDetailOTO.setProtocolList(aProtocolList);
		aCustomerReportDetailOTO.setBonusValidSince(aValidSince);
		aCustomerReportDetailOTO.setBonusValidUntil(aValidUntil);
		aCustomerReportDetailOTO.setBonusList(aBonusList);
		aCustomerReportDetailOTO.setComment(null);
		aCustomerReportDetailOTO.setLanguage(
				aLanguageEO != null ? fillKeyValueOTO(new BCcgdKeyValueOTO<>(), aLanguageEO.getLanguageId(), aLanguageEO.getLanguageName()) : null);
		aCustomerReportDetailOTO.setAvailableLanguageList(aAvailableLanguageList);
		aCustomerReportDetailOTO.setCustomerReportDocumentList(aCustomerReportDocumentList);
		aCustomerReportDetailOTO.setCustomerLeaserFieldPermissionLevel(aCustomerLeaserFieldPermissionLevel);
		aCustomerReportDetailOTO.setCustomerReportGenerationPermissionLevel(aCustomerReportGenerationPermissionLevel);
		aCustomerReportDetailOTO.setCustomerLeaserProtocolCarModelVersionReportGenerationPermissionLevel(
				aCustomerLeaserProtocolCarModelVersionReportGenerationPermissionLevel);

		return aCustomerReportDetailOTO;
	}

	/**
	 * Fills {@link BCiCustomerReportDocumentItemOTO}
	 *
	 * @param aCustomerReportDocumentItemOTO OTO to fill
	 * @param aCustomerReportDocumentEO customer report document EO
	 * @return filled OTO
	 */
	public BCigdCustomerReportDocumentItemOTO fillCustomerReportDocumentItemOTO(
			BCigdCustomerReportDocumentItemOTO aCustomerReportDocumentItemOTO,
			BCcCustomerReportDocumentEO aCustomerReportDocumentEO) {

		String customerReportPartCodes = aCustomerReportDocumentEO.getCustomerReportDocumentItemCollection().stream()
				.map(BCcCustomerReportDocumentItemEO::getCustomerReportPart)
				.distinct()
				.sorted(Comparator.comparing(e -> e))
				.map(e -> BCsLocalizator.getText(e.getShortcutLocalizationKey()))
				.collect(Collectors.joining(","));

		String description = aCustomerReportDocumentEO.getCustomerReportDocumentItemCollection().stream()
				.filter(aCustomerReportDocumentItemEO -> BCnCustomerReportPart.PROTOCOL.equals(aCustomerReportDocumentItemEO.getCustomerReportPart()))
				.map(aCustomerReportDocumentItemEO -> aCustomerReportDocumentItemEO.getProtocol().getProtocolCode())
				.collect(Collectors.joining(","));

		aCustomerReportDocumentItemOTO.setCustomerReportDocumentId(aCustomerReportDocumentEO.getCustomerReportDocumentId());
		aCustomerReportDocumentItemOTO.setDocumentId(aCustomerReportDocumentEO.getDocument().getDocumentId());
		aCustomerReportDocumentItemOTO.setCustomerReportPartCodes(customerReportPartCodes);
		aCustomerReportDocumentItemOTO.setDescription(description);
		aCustomerReportDocumentItemOTO.setComment(aCustomerReportDocumentEO.getComment());
		aCustomerReportDocumentItemOTO.setCreatedAt(aCustomerReportDocumentEO.getCreatedAt());
		aCustomerReportDocumentItemOTO.setCreatedByUserName(resolveDisplayName(aCustomerReportDocumentEO.getCreatedBy()));

		return aCustomerReportDocumentItemOTO;
	}

	/**
	 * Fills {@link BCiCustomerAddressDataOTO}
	 *
	 * @param aCustomerAddressDataOTO TO to fill
	 * @param aCustomerEO Source data
	 * @param aCustomerAddressCreatedByUserEO customer address created by user EO
	 * @param aCustomerBusinessTypeOTO the customer business type
	 * @param aCustomerDvlaList List of customer DVLA OTOs
	 * @param aCustomerAddressDataModificationPermissionLevel Permission level
	 * @param aCustomerVatIdentFieldPermissionLevel vat ident field permission level
	 * @param aCustomerNationalIdentFieldPermissionLevel Permission level
	 * @param aCustomerLegalNameFieldPermissionLevel Permission level
	 * @param aCustomerCommercialNameFieldPermissionLevel Permission level
	 * @param aDunsNumberFieldPermissionLevel Permission level
	 * @param aCustomerTypeFieldPermissionLevel Permission level
	 * @param aCustomerCareTypeModificationPermissionLevel permission level
	 * @param aCustomerBusinessTypeFieldPermissionLevel Permission level
	 * @param aIsLeaserFieldPermissionLevel Permission level
	 * @param aCustomerLeaserFieldPermissionLevel Permission level
	 * @param aTcoCodeFieldPermissionLevel Permission level
	 * @param aCcbCodeFieldPermissionLevel Permission level
	 * @param aCustomerOriginFieldPermissionLevel Permission level
	 * @param aStreetFieldPermissionLevel Permission level
	 * @param aStreetNumberFieldPermissionLevel Permission level
	 * @param aCityFieldPermissionLevel Permission level
	 * @param aZipFieldPermissionLevel Permission level
	 * @param aProvinceFieldPermissionLevel Permission level
	 * @param aCountryFieldPermissionLevel Permission level
	 * @param aCustomerAddress1FieldPermissionLevel Permission level
	 * @param aCustomerAddress2FieldPermissionLevel Permission level
	 * @param aPhoneFieldPermissionLevel Permission level
	 * @param aFaxFieldPermissionLevel Permission level
	 * @param aEmailFieldPermissionLevel Permission level
	 * @param aWwwFieldPermissionLevel Permission level
	 * @param aLanguageFieldPermissionLevel Permission level
	 * @param aCustomerDvlaListFieldPermissionLevel Permission level
	 * @param aAvailableCustomerTypes Array of available customer types
	 * @param aAvailableEmailSupportTypeList The list of available email support types
	 * @param aAvailableCustomerCareTypeList customer care type list
	 * @param aFieldDescriptorList The list of field descriptors
	 * @return Filled TO
	 */
	public BCigdCustomerAddressDataOTO fillCustomerAddressDataOTO(
			BCigdCustomerAddressDataOTO aCustomerAddressDataOTO,
			BCcCustomerEO aCustomerEO,
			BCcUserEO aCustomerAddressCreatedByUserEO,
			BCiCustomerBusinessTypeOTO aCustomerBusinessTypeOTO,
			List<BCiCustomerDvlaOTO> aCustomerDvlaList,
			BCnPermissionLevel aCustomerAddressDataModificationPermissionLevel,
			BCnPermissionLevel aCustomerVatIdentFieldPermissionLevel,
			BCnPermissionLevel aCustomerNationalIdentFieldPermissionLevel,
			BCnPermissionLevel aCustomerLegalNameFieldPermissionLevel,
			BCnPermissionLevel aCustomerCommercialNameFieldPermissionLevel,
			BCnPermissionLevel aDunsNumberFieldPermissionLevel,
			BCnPermissionLevel aCustomerTypeFieldPermissionLevel,
			BCnPermissionLevel aCustomerCareTypeModificationPermissionLevel,
			BCnPermissionLevel aCustomerBusinessTypeFieldPermissionLevel,
			BCnPermissionLevel aIsLeaserFieldPermissionLevel,
			BCnPermissionLevel aCustomerLeaserFieldPermissionLevel,
			BCnPermissionLevel aTcoCodeFieldPermissionLevel,
			BCnPermissionLevel aCcbCodeFieldPermissionLevel,
			BCnPermissionLevel aCustomerOriginFieldPermissionLevel,
			BCnPermissionLevel aStreetFieldPermissionLevel,
			BCnPermissionLevel aStreetNumberFieldPermissionLevel,
			BCnPermissionLevel aCityFieldPermissionLevel,
			BCnPermissionLevel aZipFieldPermissionLevel,
			BCnPermissionLevel aProvinceFieldPermissionLevel,
			BCnPermissionLevel aCountryFieldPermissionLevel,
			BCnPermissionLevel aCustomerAddress1FieldPermissionLevel,
			BCnPermissionLevel aCustomerAddress2FieldPermissionLevel,
			BCnPermissionLevel aPhoneFieldPermissionLevel,
			BCnPermissionLevel aFaxFieldPermissionLevel,
			BCnPermissionLevel aEmailFieldPermissionLevel,
			BCnPermissionLevel aWwwFieldPermissionLevel,
			BCnPermissionLevel aLanguageFieldPermissionLevel,
			BCnPermissionLevel aCustomerDvlaListFieldPermissionLevel,
			BCnCustomerType[] aAvailableCustomerTypes,
			List<BCnEmailSupportType> aAvailableEmailSupportTypeList,
			List<BCnCustomerMarketDependentCareType> aAvailableCustomerCareTypeList,
			List<BCiFieldDescriptorOTO> aFieldDescriptorList) {

		String streetAndNumber = BCsCommonUtils.resolveStreetAndNumber(aCustomerEO.getStreet(), aCustomerEO.getStreetNumber());
		String zipAndCity = BCsCommonUtils.resolveZipAndCity(aCustomerEO.getZip(), aCustomerEO.getCity());

		BCiKeyValueOTO<BCcDataId, String> countryTO = createLibraryItemOTO(aCustomerEO.getCountry());

		BCcCustomerOriginEO customerOriginEO = aCustomerEO.getCustomerOrigin();

		BCcMarketEO marketEO = aCustomerEO.getMarket();
		BCnCustomerMarketDependentCareType customerCareType = BCnCustomerMarketDependentCareType.resolveCustomerMarketDependentCareType(
				aCustomerEO.getCustomerCareType(),
				marketEO.isInternationalMarket());

		aCustomerAddressDataOTO.setCustomerId(aCustomerEO.getCustomerId());
		aCustomerAddressDataOTO.setCustomerCode(aCustomerEO.getCustomerCode());
		aCustomerAddressDataOTO.setCustomerNationalIdent(aCustomerEO.getCustomerNationalIdent());
		aCustomerAddressDataOTO.setCustomerVatIdent(aCustomerEO.getCustomerVatIdent());
		aCustomerAddressDataOTO.setCustomerLegalName(aCustomerEO.getCustomerLegalName());
		aCustomerAddressDataOTO.setCustomerCommercialName(aCustomerEO.getCustomerCommercialName());
		aCustomerAddressDataOTO.setDunsNumber(aCustomerEO.getDunsNumber());
		aCustomerAddressDataOTO.setCustomerType(aCustomerEO.getCustomerType());
		aCustomerAddressDataOTO.setCustomerCareType(customerCareType);
		aCustomerAddressDataOTO.setCustomerBusinessType(aCustomerBusinessTypeOTO);
		aCustomerAddressDataOTO.setLeaser(aCustomerEO.isLeaser());
		aCustomerAddressDataOTO.setLeaserType(aCustomerEO.getLeaserType());
		aCustomerAddressDataOTO.setTcoCode(aCustomerEO.getTcoCode());
		aCustomerAddressDataOTO.setCcbCode(aCustomerEO.getCcbCode());
		aCustomerAddressDataOTO.setStreet(aCustomerEO.getStreet());
		aCustomerAddressDataOTO.setStreetNumber(aCustomerEO.getStreetNumber());
		aCustomerAddressDataOTO.setStreetAndNumber(streetAndNumber);
		aCustomerAddressDataOTO.setCity(aCustomerEO.getCity());
		aCustomerAddressDataOTO.setZip(aCustomerEO.getZip());
		aCustomerAddressDataOTO.setZipAndCity(zipAndCity);
		aCustomerAddressDataOTO.setProvince(aCustomerEO.getProvince());
		aCustomerAddressDataOTO.setCountry(countryTO);
		aCustomerAddressDataOTO.setCustomerAddress1(aCustomerEO.getCustomerAddress1());
		aCustomerAddressDataOTO.setCustomerAddress2(aCustomerEO.getCustomerAddress2());
		aCustomerAddressDataOTO.setPhone(aCustomerEO.getPhone());
		aCustomerAddressDataOTO.setFax(aCustomerEO.getFax());
		aCustomerAddressDataOTO.setEmail(aCustomerEO.getEmail());
		aCustomerAddressDataOTO.setWww(aCustomerEO.getWww());
		aCustomerAddressDataOTO.setLanguage(fillLanguageKeyValueOTO(
				new BCcgdLanguageKeyValueOTO(),
				aCustomerEO.getEffectiveLanguage()));
		aCustomerAddressDataOTO.setCustomerOrigin(createLibraryItemOTO(customerOriginEO));
		aCustomerAddressDataOTO.setCustomerDvlaList(aCustomerDvlaList);

		aCustomerAddressDataOTO.setCustomerAddressCreatedByUserName(resolveDisplayName(aCustomerAddressCreatedByUserEO));
		aCustomerAddressDataOTO.setCustomerAddressCreatedAt(aCustomerEO.getCreateDate());
		aCustomerAddressDataOTO.setCustomerAddressChangedByUserName(resolveDisplayName(aCustomerEO.getCustomerAddressChangedBy()));
		aCustomerAddressDataOTO.setCustomerAddressChangedAt(aCustomerEO.getCustomerAddressChangedAt());
		aCustomerAddressDataOTO.setChangeTimestamp(aCustomerEO.getChangeTimestamp());

		aCustomerAddressDataOTO.setCustomerAddressDataModificationPermissionLevel(aCustomerAddressDataModificationPermissionLevel);

		aCustomerAddressDataOTO.setCustomerNationalIdentFieldPermissionLevel(aCustomerNationalIdentFieldPermissionLevel);
		aCustomerAddressDataOTO.setCustomerVatIdentFieldPermissionLevel(aCustomerVatIdentFieldPermissionLevel);
		aCustomerAddressDataOTO.setCustomerLegalNameFieldPermissionLevel(aCustomerLegalNameFieldPermissionLevel);
		aCustomerAddressDataOTO.setCustomerCommercialNameFieldPermissionLevel(aCustomerCommercialNameFieldPermissionLevel);
		aCustomerAddressDataOTO.setDunsNumberFieldPermissionLevel(aDunsNumberFieldPermissionLevel);
		aCustomerAddressDataOTO.setCustomerTypeFieldPermissionLevel(aCustomerTypeFieldPermissionLevel);
		aCustomerAddressDataOTO.setCustomerCareTypeModificationPermissionLevel(aCustomerCareTypeModificationPermissionLevel);
		aCustomerAddressDataOTO.setCustomerBusinessTypeFieldPermissionLevel(aCustomerBusinessTypeFieldPermissionLevel);
		aCustomerAddressDataOTO.setIsLeaserFieldPermissionLevel(aIsLeaserFieldPermissionLevel);
		aCustomerAddressDataOTO.setCustomerLeaserFieldPermissionLevel(aCustomerLeaserFieldPermissionLevel);
		aCustomerAddressDataOTO.setTcoCodeFieldPermissionLevel(aTcoCodeFieldPermissionLevel);
		aCustomerAddressDataOTO.setCcbCodeFieldPermissionLevel(aCcbCodeFieldPermissionLevel);
		aCustomerAddressDataOTO.setCustomerOriginFieldPermissionLevel(aCustomerOriginFieldPermissionLevel);
		aCustomerAddressDataOTO.setStreetFieldPermissionLevel(aStreetFieldPermissionLevel);
		aCustomerAddressDataOTO.setStreetNumberFieldPermissionLevel(aStreetNumberFieldPermissionLevel);
		aCustomerAddressDataOTO.setCityFieldPermissionLevel(aCityFieldPermissionLevel);
		aCustomerAddressDataOTO.setZipFieldPermissionLevel(aZipFieldPermissionLevel);
		aCustomerAddressDataOTO.setProvinceFieldPermissionLevel(aProvinceFieldPermissionLevel);
		aCustomerAddressDataOTO.setCountryFieldPermissionLevel(aCountryFieldPermissionLevel);
		aCustomerAddressDataOTO.setCustomerAddress1FieldPermissionLevel(aCustomerAddress1FieldPermissionLevel);
		aCustomerAddressDataOTO.setCustomerAddress2FieldPermissionLevel(aCustomerAddress2FieldPermissionLevel);
		aCustomerAddressDataOTO.setPhoneFieldPermissionLevel(aPhoneFieldPermissionLevel);
		aCustomerAddressDataOTO.setFaxFieldPermissionLevel(aFaxFieldPermissionLevel);
		aCustomerAddressDataOTO.setEmailFieldPermissionLevel(aEmailFieldPermissionLevel);
		aCustomerAddressDataOTO.setWwwFieldPermissionLevel(aWwwFieldPermissionLevel);
		aCustomerAddressDataOTO.setLanguageFieldPermissionLevel(aLanguageFieldPermissionLevel);
		aCustomerAddressDataOTO.setCustomerDvlaListFieldPermissionLevel(aCustomerDvlaListFieldPermissionLevel);

		aCustomerAddressDataOTO.setAvailableCustomerTypes(aAvailableCustomerTypes);
		aCustomerAddressDataOTO.setAvailableCustomerCareTypeList(aAvailableCustomerCareTypeList);
		aCustomerAddressDataOTO.setAvailableEmailSupportTypeList(aAvailableEmailSupportTypeList);
		aCustomerAddressDataOTO.setFieldDescriptorList(aFieldDescriptorList);
		aCustomerAddressDataOTO.setAlphanumericZipCodeSupported(marketEO.isAlphanumericZipCodeSupported());

		return aCustomerAddressDataOTO;
	}

	/**
	 * Fills {@link BCiCustomerAddressDataOTO}
	 *
	 * @param aCustomerAddressDataOTO TO to fill
	 * @param aMarketEO the market
	 * @param aDefaultCountryEO the default country
	 * @param aDefaultCustomerCareType default care type
	 * @param aCustomerAddressDataModificationPermissionLevel Permission level
	 * @param aCustomerNationalIdentFieldPermissionLevel Permission level
	 * @param aCustomerVatIdentFieldPermissionLevel Permission level
	 * @param aCustomerLegalNameFieldPermissionLevel Permission level
	 * @param aCustomerCommercialNameFieldPermissionLevel Permission level
	 * @param aDunsNumberFieldPermissionLevel Permission level
	 * @param aCustomerTypeFieldPermissionLevel Permission level
	 * @param aCustomerCareTypeModificationPermissionLevel permission level
	 * @param aCustomerBusinessTypeFieldPermissionLevel Permission level
	 * @param aIsLeaserFieldPermissionLevel Permission level
	 * @param aCustomerLeaserFieldPermissionLevel Permission level
	 * @param aTcoCodeFieldPermission tco code field permission
	 * @param aCcbCodeFieldPermission ccb code field permission
	 * @param aCustomerOriginFieldPermissionLevel Permission level
	 * @param aStreetFieldPermissionLevel Permission level
	 * @param aStreetNumberFieldPermissionLevel Permission level
	 * @param aCityFieldPermissionLevel Permission level
	 * @param aZipFieldPermissionLevel Permission level
	 * @param aProvinceFieldPermissionLevel Permission level
	 * @param aCountryFieldPermissionLevel Permission level
	 * @param aCustomerAddress1FieldPermissionLevel Permission level
	 * @param aCustomerAddress2FieldPermissionLevel Permission level
	 * @param aPhoneFieldPermissionLevel Permission level
	 * @param aFaxFieldPermissionLevel Permission level
	 * @param aEmailFieldPermissionLevel Permission level
	 * @param aWwwFieldPermissionLevel Permission level
	 * @param aLanguageFieldPermissionLevel Permission level
	 * @param aCustomerDvlaListFieldPermissionLevel Permission level
	 * @param aAvailableCustomerTypes Array of available customer types
	 * @param aAvailableCustomerCareTypeList available customer care type list
	 * @param aAvailableEmailSupportTypeList The list of available email support types
	 * @param aFieldDescriptorList The list of field descriptors
	 * @return Filled TO
	 */
	public BCigdCustomerAddressDataOTO fillCustomerAddressDataOTOForNewCustomer(
			BCigdCustomerAddressDataOTO aCustomerAddressDataOTO,
			BCcMarketEO aMarketEO,
			BCcCountryEO aDefaultCountryEO,
			BCnCustomerMarketDependentCareType aDefaultCustomerCareType,
			BCnPermissionLevel aCustomerAddressDataModificationPermissionLevel,
			BCnPermissionLevel aCustomerNationalIdentFieldPermissionLevel,
			BCnPermissionLevel aCustomerVatIdentFieldPermissionLevel,
			BCnPermissionLevel aCustomerLegalNameFieldPermissionLevel,
			BCnPermissionLevel aCustomerCommercialNameFieldPermissionLevel,
			BCnPermissionLevel aDunsNumberFieldPermissionLevel,
			BCnPermissionLevel aCustomerTypeFieldPermissionLevel,
			BCnPermissionLevel aCustomerCareTypeModificationPermissionLevel,
			BCnPermissionLevel aCustomerBusinessTypeFieldPermissionLevel,
			BCnPermissionLevel aIsLeaserFieldPermissionLevel,
			BCnPermissionLevel aCustomerLeaserFieldPermissionLevel,
			BCnPermissionLevel aTcoCodeFieldPermission,
			BCnPermissionLevel aCcbCodeFieldPermission,
			BCnPermissionLevel aCustomerOriginFieldPermissionLevel,
			BCnPermissionLevel aStreetFieldPermissionLevel,
			BCnPermissionLevel aStreetNumberFieldPermissionLevel,
			BCnPermissionLevel aCityFieldPermissionLevel,
			BCnPermissionLevel aZipFieldPermissionLevel,
			BCnPermissionLevel aProvinceFieldPermissionLevel,
			BCnPermissionLevel aCountryFieldPermissionLevel,
			BCnPermissionLevel aCustomerAddress1FieldPermissionLevel,
			BCnPermissionLevel aCustomerAddress2FieldPermissionLevel,
			BCnPermissionLevel aPhoneFieldPermissionLevel,
			BCnPermissionLevel aFaxFieldPermissionLevel,
			BCnPermissionLevel aEmailFieldPermissionLevel,
			BCnPermissionLevel aWwwFieldPermissionLevel,
			BCnPermissionLevel aLanguageFieldPermissionLevel,
			BCnPermissionLevel aCustomerDvlaListFieldPermissionLevel,
			BCnCustomerType[] aAvailableCustomerTypes,
			List<BCnCustomerMarketDependentCareType> aAvailableCustomerCareTypeList,
			List<BCnEmailSupportType> aAvailableEmailSupportTypeList,
			List<BCiFieldDescriptorOTO> aFieldDescriptorList) {

		BCiKeyValueOTO<BCcDataId, String> countryTO = createLibraryItemOTO(aDefaultCountryEO);

		aCustomerAddressDataOTO.setCustomerId(null);
		aCustomerAddressDataOTO.setCustomerCode(null);
		aCustomerAddressDataOTO.setCustomerNationalIdent(null);
		aCustomerAddressDataOTO.setCustomerVatIdent(null);
		aCustomerAddressDataOTO.setCustomerLegalName(null);
		aCustomerAddressDataOTO.setCustomerCommercialName(null);
		aCustomerAddressDataOTO.setDunsNumber(null);
		aCustomerAddressDataOTO.setCustomerType(BCnCustomerType.PROSPECTIVE_CUSTOMER);
		aCustomerAddressDataOTO.setCustomerCareType(aDefaultCustomerCareType);
		aCustomerAddressDataOTO.setCustomerBusinessType(null);
		aCustomerAddressDataOTO.setLeaser(false);
		aCustomerAddressDataOTO.setLeaserType(null);
		aCustomerAddressDataOTO.setTcoCode(null);
		aCustomerAddressDataOTO.setCcbCode(null);
		aCustomerAddressDataOTO.setStreet(null);
		aCustomerAddressDataOTO.setStreetNumber(null);
		aCustomerAddressDataOTO.setStreetAndNumber(null);
		aCustomerAddressDataOTO.setCity(null);
		aCustomerAddressDataOTO.setZip(null);
		aCustomerAddressDataOTO.setZipAndCity(null);
		aCustomerAddressDataOTO.setProvince(null);
		aCustomerAddressDataOTO.setCountry(countryTO);
		aCustomerAddressDataOTO.setCustomerAddress1(null);
		aCustomerAddressDataOTO.setCustomerAddress2(null);
		aCustomerAddressDataOTO.setPhone(null);
		aCustomerAddressDataOTO.setFax(null);
		aCustomerAddressDataOTO.setEmail(null);
		aCustomerAddressDataOTO.setWww(null);
		aCustomerAddressDataOTO.setLanguage(fillLanguageKeyValueOTO(
				new BCcgdLanguageKeyValueOTO(),
				aMarketEO.getPreferredLanguage()));
		aCustomerAddressDataOTO.setCustomerOrigin(null);
		aCustomerAddressDataOTO.setCustomerDvlaList(Collections.emptyList());
		aCustomerAddressDataOTO.setCustomerAddressCreatedByUserName(null);
		aCustomerAddressDataOTO.setCustomerAddressCreatedAt(null);
		aCustomerAddressDataOTO.setCustomerAddressChangedByUserName(null);
		aCustomerAddressDataOTO.setCustomerAddressChangedAt(null);
		aCustomerAddressDataOTO.setChangeTimestamp(null);

		aCustomerAddressDataOTO.setCustomerAddressDataModificationPermissionLevel(aCustomerAddressDataModificationPermissionLevel);

		aCustomerAddressDataOTO.setCustomerNationalIdentFieldPermissionLevel(aCustomerNationalIdentFieldPermissionLevel);
		aCustomerAddressDataOTO.setCustomerVatIdentFieldPermissionLevel(aCustomerVatIdentFieldPermissionLevel);
		aCustomerAddressDataOTO.setCustomerLegalNameFieldPermissionLevel(aCustomerLegalNameFieldPermissionLevel);
		aCustomerAddressDataOTO.setCustomerCommercialNameFieldPermissionLevel(aCustomerCommercialNameFieldPermissionLevel);
		aCustomerAddressDataOTO.setDunsNumberFieldPermissionLevel(aDunsNumberFieldPermissionLevel);
		aCustomerAddressDataOTO.setCustomerTypeFieldPermissionLevel(aCustomerTypeFieldPermissionLevel);
		aCustomerAddressDataOTO.setCustomerCareTypeModificationPermissionLevel(aCustomerCareTypeModificationPermissionLevel);
		aCustomerAddressDataOTO.setCustomerBusinessTypeFieldPermissionLevel(aCustomerBusinessTypeFieldPermissionLevel);
		aCustomerAddressDataOTO.setIsLeaserFieldPermissionLevel(aIsLeaserFieldPermissionLevel);
		aCustomerAddressDataOTO.setTcoCodeFieldPermissionLevel(aTcoCodeFieldPermission);
		aCustomerAddressDataOTO.setCcbCodeFieldPermissionLevel(aCcbCodeFieldPermission);
		aCustomerAddressDataOTO.setCustomerLeaserFieldPermissionLevel(aCustomerLeaserFieldPermissionLevel);
		aCustomerAddressDataOTO.setCustomerOriginFieldPermissionLevel(aCustomerOriginFieldPermissionLevel);
		aCustomerAddressDataOTO.setStreetFieldPermissionLevel(aStreetFieldPermissionLevel);
		aCustomerAddressDataOTO.setStreetNumberFieldPermissionLevel(aStreetNumberFieldPermissionLevel);
		aCustomerAddressDataOTO.setCityFieldPermissionLevel(aCityFieldPermissionLevel);
		aCustomerAddressDataOTO.setZipFieldPermissionLevel(aZipFieldPermissionLevel);
		aCustomerAddressDataOTO.setProvinceFieldPermissionLevel(aProvinceFieldPermissionLevel);
		aCustomerAddressDataOTO.setCountryFieldPermissionLevel(aCountryFieldPermissionLevel);
		aCustomerAddressDataOTO.setCustomerAddress1FieldPermissionLevel(aCustomerAddress1FieldPermissionLevel);
		aCustomerAddressDataOTO.setCustomerAddress2FieldPermissionLevel(aCustomerAddress2FieldPermissionLevel);
		aCustomerAddressDataOTO.setPhoneFieldPermissionLevel(aPhoneFieldPermissionLevel);
		aCustomerAddressDataOTO.setFaxFieldPermissionLevel(aFaxFieldPermissionLevel);
		aCustomerAddressDataOTO.setEmailFieldPermissionLevel(aEmailFieldPermissionLevel);
		aCustomerAddressDataOTO.setWwwFieldPermissionLevel(aWwwFieldPermissionLevel);
		aCustomerAddressDataOTO.setLanguageFieldPermissionLevel(aLanguageFieldPermissionLevel);
		aCustomerAddressDataOTO.setCustomerDvlaListFieldPermissionLevel(aCustomerDvlaListFieldPermissionLevel);

		aCustomerAddressDataOTO.setAvailableCustomerTypes(aAvailableCustomerTypes);
		aCustomerAddressDataOTO.setAvailableCustomerCareTypeList(aAvailableCustomerCareTypeList);
		aCustomerAddressDataOTO.setAvailableEmailSupportTypeList(aAvailableEmailSupportTypeList);
		aCustomerAddressDataOTO.setFieldDescriptorList(aFieldDescriptorList);
		aCustomerAddressDataOTO.setAlphanumericZipCodeSupported(aMarketEO.isAlphanumericZipCodeSupported());

		return aCustomerAddressDataOTO;
	}

	/**
	 * Fills {@link BCiCustomerDvlaOTO}
	 *
	 * @param aCustomerDvlaOTO TO to fill
	 * @param aCustomerDvlaEO customer DVLA EO
	 * @return Filled TO
	 */
	public BCigdCustomerDvlaOTO fillCustomerDvlaOTO(
			BCigdCustomerDvlaOTO aCustomerDvlaOTO,
			BCcCustomerDvlaEO aCustomerDvlaEO) {

		aCustomerDvlaOTO.setCustomerDvlaId(aCustomerDvlaEO.getCustomerDvlaId());
		aCustomerDvlaOTO.setDvlaCode(aCustomerDvlaEO.getDvlaCode());

		return aCustomerDvlaOTO;
	}

	/**
	 * Fills {@link BCiCustomerCareDataOTO}
	 *
	 * @param aCustomerCareDataOTO TO to fill
	 * @param aCustomerEO Source data
	 * @param aAreaAssigmentOTO assigment
	 * @param aExternalIfdbCustomerIdentificationList the list with the external IFDB customer identifications
	 * @param aPublicCompanyFieldPermissionLevel field permission level
	 * @param aCustomerBranchFieldPermissionLevel field permission level
	 * @param aCustomerActivityCodeFieldPermissionLevel field permission level
	 * @param aCustomerBusinessClassificationFieldPermissionLevel field permission level
	 * @param aCustomerCategoryFieldPermissionLevel field permission level
	 * @param aCustomerBranchExperienceFieldPermissionLevel field permission level
	 * @param aCustomerBranchExperienceCommentFieldPermissionLevel field permission level
	 * @param aCustomerTrafficLightFieldPermissionLevel field permission level
	 * @param aCustomerTrafficLightCommentFieldPermissionLevel field permission level
	 * @param aExternalIfdbCustomerIdentificationFieldPermissionLevel field permission level
	 * @param aCustomerCareDataModificationPermissionLevel Permission level
	 * @param aFieldDescriptorList field descriptor list
	 * @return Filled TO
	 */
	public BCigdCustomerCareDataOTO fillCustomerCareDataOTO(
			BCigdCustomerCareDataOTO aCustomerCareDataOTO,
			BCcCustomerEO aCustomerEO,
			BCiCustomerAreaAssigmentOTO aAreaAssigmentOTO,
			List<BCiExternalCustomerIdentificationOTO> aExternalIfdbCustomerIdentificationList,
			BCnPermissionLevel aPublicCompanyFieldPermissionLevel,
			BCnPermissionLevel aCustomerBranchFieldPermissionLevel,
			BCnPermissionLevel aCustomerActivityCodeFieldPermissionLevel,
			BCnPermissionLevel aCustomerBusinessClassificationFieldPermissionLevel,
			BCnPermissionLevel aCustomerCategoryFieldPermissionLevel,
			BCnPermissionLevel aCustomerBranchExperienceFieldPermissionLevel,
			BCnPermissionLevel aCustomerBranchExperienceCommentFieldPermissionLevel,
			BCnPermissionLevel aCustomerTrafficLightFieldPermissionLevel,
			BCnPermissionLevel aCustomerTrafficLightCommentFieldPermissionLevel,
			BCnPermissionLevel aExternalIfdbCustomerIdentificationFieldPermissionLevel,
			BCnPermissionLevel aCustomerCareDataModificationPermissionLevel,
			List<BCiFieldDescriptorOTO> aFieldDescriptorList) {

		BCigdKeyValueOTO<BCcDataId, String> customerBranchOTO = createLibraryItemOTO(aCustomerEO.getCustomerBranch());
		BCiKeyValueOTO<BCcDataId, String> customerBusinessClassificationOTO = createLibraryItemOTO(aCustomerEO.getCustomerBusinessClassification());
		BCiKeyValueOTO<BCcDataId, String> customerCategoryOTO = createLibraryItemOTO(aCustomerEO.getCustomerCategory());

		BCcCustomerTrafficLightEO customerTrafficLightEO = aCustomerEO.getCustomerTrafficLight();
		BCiCustomerTrafficLightOTO customerTrafficLightOTO;
		if (customerTrafficLightEO == null) {
			customerTrafficLightOTO = null;
		}
		else {
			customerTrafficLightOTO = fillCustomerTrafficLightOTO(new BCcgdCustomerTrafficLightOTO(), customerTrafficLightEO);
		}

		BCnCustomerMarketDependentCareType customerCareType = BCnCustomerMarketDependentCareType.resolveCustomerMarketDependentCareType(
				aCustomerEO.getCustomerCareType(),
				aCustomerEO.getMarket().isInternationalMarket());

		aCustomerCareDataOTO.setCustomerId(aCustomerEO.getCustomerId());
		aCustomerCareDataOTO.setChangeTimestamp(aCustomerEO.getChangeTimestamp());
		aCustomerCareDataOTO.setInternationalCustomer(aCustomerEO.getMarket().isInternationalMarket());
		aCustomerCareDataOTO.setCustomerCareType(customerCareType);
		aCustomerCareDataOTO.setCustomerBranch(customerBranchOTO);
		aCustomerCareDataOTO.setCustomerActivityCode(aCustomerEO.getCustomerActivityCode());
		aCustomerCareDataOTO.setPublicCompany(aCustomerEO.isPublicCompany());
		aCustomerCareDataOTO.setCustomerBusinessClassification(customerBusinessClassificationOTO);
		aCustomerCareDataOTO.setCustomerCategory(customerCategoryOTO);
		aCustomerCareDataOTO.setCustomerBranchExperience(aCustomerEO.getCustomerBranchExperience());
		aCustomerCareDataOTO.setCustomerBranchExperienceComment(aCustomerEO.getCustomerBranchExperienceComment());
		aCustomerCareDataOTO.setCustomerTrafficLight(customerTrafficLightOTO);
		aCustomerCareDataOTO.setCustomerTrafficLightComment(aCustomerEO.getCustomerTrafficLightComment());
		aCustomerCareDataOTO.setCustomerAreaAssigment(aAreaAssigmentOTO);
		aCustomerCareDataOTO.setExternalIfdbCustomerIdentificationList(aExternalIfdbCustomerIdentificationList);

		aCustomerCareDataOTO.setPublicCompanyFieldPermissionLevel(aPublicCompanyFieldPermissionLevel);
		aCustomerCareDataOTO.setCustomerBranchFieldPermissionLevel(aCustomerBranchFieldPermissionLevel);
		aCustomerCareDataOTO.setCustomerActivityCodeFieldPermissionLevel(aCustomerActivityCodeFieldPermissionLevel);
		aCustomerCareDataOTO.setCustomerBusinessClassificationFieldPermissionLevel(aCustomerBusinessClassificationFieldPermissionLevel);
		aCustomerCareDataOTO.setCustomerCategoryFieldPermissionLevel(aCustomerCategoryFieldPermissionLevel);
		aCustomerCareDataOTO.setCustomerBranchExperienceFieldPermissionLevel(aCustomerBranchExperienceFieldPermissionLevel);
		aCustomerCareDataOTO.setCustomerBranchExperienceCommentFieldPermissionLevel(aCustomerBranchExperienceCommentFieldPermissionLevel);
		aCustomerCareDataOTO.setCustomerTrafficLightFieldPermissionLevel(aCustomerTrafficLightFieldPermissionLevel);
		aCustomerCareDataOTO.setCustomerTrafficLightCommentFieldPermissionLevel(aCustomerTrafficLightCommentFieldPermissionLevel);
		aCustomerCareDataOTO.setExternalIfdbCustomerIdentificationFieldPermissionLevel(aExternalIfdbCustomerIdentificationFieldPermissionLevel);

		aCustomerCareDataOTO.setCustomerCareDataModificationPermissionLevel(aCustomerCareDataModificationPermissionLevel);
		aCustomerCareDataOTO.setFieldDescriptorList(aFieldDescriptorList);

		return aCustomerCareDataOTO;
	}

	/**
	 * {@link BCiCustomerAreaAssigmentOTO}
	 *
	 * @param aCustomerCareDataOTO TO to fill
	 * @param aCustomerEO Source data
	 * @param aKamDistrictAssigmentOTO kam assigment
	 * @param aPreferredKamDistrictAssigmentOTO preferred kam assigment
	 * @param aCustomerSalesAreaList customer sales area list
	 * @param aCustomerCareKamDistrictFieldsPermissionLevel permission level
	 * @param aCustomerCareSalesAreaFieldsPermissionLevel permission level
	 * @param aKamDistrictSelectionPermissionLevel permission level
	 * @param aPreferredKamDistrictSelectionPermissionLevel permission level
	 * @param aKamDistrictGenerationReportPermissionLevel permission level
	 * @return Filled TO
	 */
	public BCigdCustomerAreaAssigmentOTO fillCustomerAreaAssigmentOTO(
			BCigdCustomerAreaAssigmentOTO aCustomerCareDataOTO,
			BCcCustomerEO aCustomerEO,
			BCiKamDistrictAssigmentOTO aKamDistrictAssigmentOTO,
			BCiKamDistrictAssigmentOTO aPreferredKamDistrictAssigmentOTO,
			List<BCiCustomerSalesAreaItemOTO> aCustomerSalesAreaList,
			BCnPermissionLevel aCustomerCareKamDistrictFieldsPermissionLevel,
			BCnPermissionLevel aCustomerCareSalesAreaFieldsPermissionLevel,
			BCnPermissionLevel aKamDistrictSelectionPermissionLevel,
			BCnPermissionLevel aPreferredKamDistrictSelectionPermissionLevel,
			BCnPermissionLevel aKamDistrictGenerationReportPermissionLevel) {

		BCiKeyValueOTO<BCcDataId, String> customerClassificationOTO = createLibraryItemOTO(aCustomerEO.getCustomerClassification());

		BCnKamDistrictAssigmentType assigmentType;
		String responsibleKamUserName;
		if (aCustomerEO.getPreferredKamDistrict() != null) {
			assigmentType = BCnKamDistrictAssigmentType.MANUALLY;
			responsibleKamUserName =
					aPreferredKamDistrictAssigmentOTO != null ? aPreferredKamDistrictAssigmentOTO.getResponsibleUserName() : null;
		}
		else {
			assigmentType = BCnKamDistrictAssigmentType.DEFAULT;
			responsibleKamUserName =
					aKamDistrictAssigmentOTO != null ? aKamDistrictAssigmentOTO.getResponsibleUserName() : null;
		}

		aCustomerCareDataOTO.setKamDistrict(aKamDistrictAssigmentOTO);
		aCustomerCareDataOTO.setPreferredKamDistrict(aPreferredKamDistrictAssigmentOTO);
		aCustomerCareDataOTO.setKamDistrictAssigmentType(assigmentType);
		aCustomerCareDataOTO.setResponsibleKamUserName(responsibleKamUserName);
		aCustomerCareDataOTO.setCustomerClassification(customerClassificationOTO);
		aCustomerCareDataOTO.setCustomerSalesAreaList(aCustomerSalesAreaList);

		aCustomerCareDataOTO.setCustomerCareKamDistrictFieldsPermissionLevel(aCustomerCareKamDistrictFieldsPermissionLevel);
		aCustomerCareDataOTO.setCustomerCareSalesAreaFieldsPermissionLevel(aCustomerCareSalesAreaFieldsPermissionLevel);
		aCustomerCareDataOTO.setKamDistrictSelectionPermissionLevel(aKamDistrictSelectionPermissionLevel);
		aCustomerCareDataOTO.setPreferredKamDistrictSelectionPermissionLevel(aPreferredKamDistrictSelectionPermissionLevel);
		aCustomerCareDataOTO.setKamDistrictGenerationReportPermissionLevel(aKamDistrictGenerationReportPermissionLevel);

		return aCustomerCareDataOTO;
	}

	/**
	 * Fills {@link BCiCustomerCareDataOTO}
	 *
	 * @param aCustomerCareDataOTO TO to fill
	 * @param aMarketEO market EO
	 * @param aCustomerCareType customer care type
	 * @param aAreaAssigmentOTO customer area assigment
	 * @param aPublicCompanyFieldPermissionLevel field permission level
	 * @param aCustomerBranchFieldPermissionLevel field permission level
	 * @param aCustomerActivityCodeFieldPermissionLevel field permission level
	 * @param aCustomerBusinessClassificationFieldPermissionLevel field permission level
	 * @param aCustomerCategoryFieldPermissionLevel field permission level
	 * @param aCustomerBranchExperienceFieldPermissionLevel field permission level
	 * @param aCustomerBranchExperienceCommentFieldPermissionLevel field permission level
	 * @param aCustomerTrafficLightFieldPermissionLevel field permission level
	 * @param aCustomerTrafficLightCommentFieldPermissionLevel field permission level
	 * @param aExternalIfdbCustomerIdentificationFieldPermissionLevel field permission level
	 * @param aCustomerCareDataModificationPermissionLevel Permission level
	 * @param aCustomerCareDataFieldDescriptionList field descriptor list
	 * @return filled TO
	 */
	public BCigdCustomerCareDataOTO fillCustomerCareDataOTOForNewCustomer(
			BCigdCustomerCareDataOTO aCustomerCareDataOTO,
			BCcMarketEO aMarketEO,
			BCnCustomerMarketDependentCareType aCustomerCareType,
			BCiCustomerAreaAssigmentOTO aAreaAssigmentOTO,
			BCnPermissionLevel aPublicCompanyFieldPermissionLevel,
			BCnPermissionLevel aCustomerBranchFieldPermissionLevel,
			BCnPermissionLevel aCustomerActivityCodeFieldPermissionLevel,
			BCnPermissionLevel aCustomerBusinessClassificationFieldPermissionLevel,
			BCnPermissionLevel aCustomerCategoryFieldPermissionLevel,
			BCnPermissionLevel aCustomerBranchExperienceFieldPermissionLevel,
			BCnPermissionLevel aCustomerBranchExperienceCommentFieldPermissionLevel,
			BCnPermissionLevel aCustomerTrafficLightFieldPermissionLevel,
			BCnPermissionLevel aCustomerTrafficLightCommentFieldPermissionLevel,
			BCnPermissionLevel aExternalIfdbCustomerIdentificationFieldPermissionLevel,
			BCnPermissionLevel aCustomerCareDataModificationPermissionLevel,
			List<BCiFieldDescriptorOTO> aCustomerCareDataFieldDescriptionList) {

		aCustomerCareDataOTO.setCustomerId(null);
		aCustomerCareDataOTO.setChangeTimestamp(null);
		aCustomerCareDataOTO.setInternationalCustomer(aMarketEO.isInternationalMarket());
		aCustomerCareDataOTO.setCustomerCareType(aCustomerCareType);
		aCustomerCareDataOTO.setCustomerBranch(null);
		aCustomerCareDataOTO.setPublicCompany(false);
		aCustomerCareDataOTO.setCustomerActivityCode(null);
		aCustomerCareDataOTO.setCustomerBusinessClassification(null);
		aCustomerCareDataOTO.setCustomerCategory(null);
		aCustomerCareDataOTO.setCustomerBranchExperience(null);
		aCustomerCareDataOTO.setCustomerBranchExperienceComment(null);
		aCustomerCareDataOTO.setCustomerTrafficLight(null);
		aCustomerCareDataOTO.setCustomerTrafficLightComment(null);
		aCustomerCareDataOTO.setCustomerAreaAssigment(aAreaAssigmentOTO);
		aCustomerCareDataOTO.setExternalIfdbCustomerIdentificationList(Collections.emptyList());

		aCustomerCareDataOTO.setPublicCompanyFieldPermissionLevel(aPublicCompanyFieldPermissionLevel);
		aCustomerCareDataOTO.setCustomerBranchFieldPermissionLevel(aCustomerBranchFieldPermissionLevel);
		aCustomerCareDataOTO.setCustomerActivityCodeFieldPermissionLevel(aCustomerActivityCodeFieldPermissionLevel);
		aCustomerCareDataOTO.setCustomerBusinessClassificationFieldPermissionLevel(aCustomerBusinessClassificationFieldPermissionLevel);
		aCustomerCareDataOTO.setCustomerCategoryFieldPermissionLevel(aCustomerCategoryFieldPermissionLevel);
		aCustomerCareDataOTO.setCustomerBranchExperienceFieldPermissionLevel(aCustomerBranchExperienceFieldPermissionLevel);
		aCustomerCareDataOTO.setCustomerBranchExperienceCommentFieldPermissionLevel(aCustomerBranchExperienceCommentFieldPermissionLevel);
		aCustomerCareDataOTO.setCustomerTrafficLightFieldPermissionLevel(aCustomerTrafficLightFieldPermissionLevel);
		aCustomerCareDataOTO.setCustomerTrafficLightCommentFieldPermissionLevel(aCustomerTrafficLightCommentFieldPermissionLevel);
		aCustomerCareDataOTO.setExternalIfdbCustomerIdentificationFieldPermissionLevel(aExternalIfdbCustomerIdentificationFieldPermissionLevel);

		aCustomerCareDataOTO.setCustomerCareDataModificationPermissionLevel(aCustomerCareDataModificationPermissionLevel);
		aCustomerCareDataOTO.setFieldDescriptorList(aCustomerCareDataFieldDescriptionList);

		return aCustomerCareDataOTO;
	}

	/**
	 * {@link BCiCustomerAreaAssigmentOTO}
	 *
	 * @param aCustomerCareDataOTO TO to fill
	 * @param aKamDistrictAssigmentOTO kam assigment
	 * @param aCustomerCareKamDistrictFieldsPermissionLevel permission level
	 * @param aCustomerCareSalesAreaFieldsPermissionLevel permission level
	 * @param aKamDistrictSelectionPermissionLevel permission level
	 * @param aPreferredKamDistrictSelectionPermissionLevel permission level
	 * @param aKamDistrictGenerationReportPermissionLevel permission level
	 * @return Filled TO
	 */
	public BCigdCustomerAreaAssigmentOTO fillCustomerAreaAssigmentOTOForNewCustomer(
			BCigdCustomerAreaAssigmentOTO aCustomerCareDataOTO,
			BCiKamDistrictAssigmentOTO aKamDistrictAssigmentOTO,
			BCnPermissionLevel aCustomerCareKamDistrictFieldsPermissionLevel,
			BCnPermissionLevel aCustomerCareSalesAreaFieldsPermissionLevel,
			BCnPermissionLevel aKamDistrictSelectionPermissionLevel,
			BCnPermissionLevel aPreferredKamDistrictSelectionPermissionLevel,
			BCnPermissionLevel aKamDistrictGenerationReportPermissionLevel) {

		aCustomerCareDataOTO.setKamDistrict(aKamDistrictAssigmentOTO);
		aCustomerCareDataOTO.setPreferredKamDistrict(null);
		aCustomerCareDataOTO.setKamDistrictAssigmentType(
				aKamDistrictAssigmentOTO != null ? BCnKamDistrictAssigmentType.DEFAULT : BCnKamDistrictAssigmentType.MANUALLY);
		aCustomerCareDataOTO.setResponsibleKamUserName(
				aKamDistrictAssigmentOTO != null ? aKamDistrictAssigmentOTO.getResponsibleUserName() : null);
		aCustomerCareDataOTO.setCustomerClassification(null);
		aCustomerCareDataOTO.setCustomerSalesAreaList(Collections.emptyList());

		aCustomerCareDataOTO.setCustomerCareKamDistrictFieldsPermissionLevel(aCustomerCareKamDistrictFieldsPermissionLevel);
		aCustomerCareDataOTO.setCustomerCareSalesAreaFieldsPermissionLevel(aCustomerCareSalesAreaFieldsPermissionLevel);
		aCustomerCareDataOTO.setKamDistrictSelectionPermissionLevel(aKamDistrictSelectionPermissionLevel);
		aCustomerCareDataOTO.setPreferredKamDistrictSelectionPermissionLevel(aPreferredKamDistrictSelectionPermissionLevel);
		aCustomerCareDataOTO.setKamDistrictGenerationReportPermissionLevel(aKamDistrictGenerationReportPermissionLevel);

		return aCustomerCareDataOTO;
	}

	/**
	 * Fills {@link BCigdCustomerSalesAreaItemOTO}
	 *
	 * @param aCustomerSalesAreaItemOTO TO to fill
	 * @param aCustomerSalesAreaEO customer sales area EO
	 * @param aSalesAreaAssigmentOTO sales area
	 * @param aPreferredSalesAreaAssigmentOTO preferred sales area
	 * @param aMarketFieldPermissionLevel permission level
	 * @param aMandantFieldPermissionLevel permission level
	 * @param aSalesAreaSelectionPermissionLevel permission level
	 * @param aPreferredSalesAreaSelectionPermissionLevel permission level
	 * @param aCustomerSalesAreaModificationPermissionLevel permission
	 * @param aCustomerSalesAreaDeletionPermissionLevel permission
	 * @return Filled TO
	 */
	public BCigdCustomerSalesAreaItemOTO fillCustomerSalesAreaItemOTO(
			BCigdCustomerSalesAreaItemOTO aCustomerSalesAreaItemOTO,
			BCcCustomerSalesAreaEO aCustomerSalesAreaEO,
			BCiCustomerSalesAreaAssigmentOTO aSalesAreaAssigmentOTO,
			BCiCustomerSalesAreaAssigmentOTO aPreferredSalesAreaAssigmentOTO,
			BCnPermissionLevel aMarketFieldPermissionLevel,
			BCnPermissionLevel aMandantFieldPermissionLevel,
			BCnPermissionLevel aSalesAreaSelectionPermissionLevel,
			BCnPermissionLevel aPreferredSalesAreaSelectionPermissionLevel,
			BCnPermissionLevel aCustomerSalesAreaModificationPermissionLevel,
			BCnPermissionLevel aCustomerSalesAreaDeletionPermissionLevel) {

		fillMarketMandantContextAwareOTO(
				aCustomerSalesAreaItemOTO,
				aCustomerSalesAreaEO,
				aMarketFieldPermissionLevel,
				aMandantFieldPermissionLevel);

		Optional<BCiCustomerSalesAreaAssigmentOTO> finalSalesArea = Optional.ofNullable(
				aPreferredSalesAreaAssigmentOTO != null ? aPreferredSalesAreaAssigmentOTO : aSalesAreaAssigmentOTO);

		fillKeyValueOTO(
				aCustomerSalesAreaItemOTO,
				finalSalesArea.map(BCiCustomerSalesAreaAssigmentOTO::getId).orElse(null),
				finalSalesArea.map(BCiCustomerSalesAreaAssigmentOTO::getText).orElse(null));
		aCustomerSalesAreaItemOTO.setResponsibleUserId(finalSalesArea.map(BCiCustomerSalesAreaAssigmentOTO::getResponsibleUserId)
				.orElse(null));
		aCustomerSalesAreaItemOTO.setResponsibleUserName(finalSalesArea.map(BCiCustomerSalesAreaAssigmentOTO::getResponsibleUserName)
				.orElse(null));
		aCustomerSalesAreaItemOTO.setResponsibleSince(finalSalesArea.map(BCiCustomerSalesAreaAssigmentOTO::getResponsibleSince)
				.orElse(null));
		aCustomerSalesAreaItemOTO.setSalesAreaType(finalSalesArea.map(BCiCustomerSalesAreaAssigmentOTO::getSalesAreaType)
				.orElse(null));
		aCustomerSalesAreaItemOTO.setAssigmentType(finalSalesArea.map(BCiCustomerSalesAreaAssigmentOTO::getAssigmentType)
				.orElse(BCnSalesAreaAssigmentType.DEFAULT));

		aCustomerSalesAreaItemOTO.setMarketMandantId(aCustomerSalesAreaEO.getMarketMandantId());
		aCustomerSalesAreaItemOTO.setSalesArea(aSalesAreaAssigmentOTO);
		aCustomerSalesAreaItemOTO.setPreferredSalesArea(aPreferredSalesAreaAssigmentOTO);

		aCustomerSalesAreaItemOTO.setSalesAreaSelectionPermissionLevel(aSalesAreaSelectionPermissionLevel);
		aCustomerSalesAreaItemOTO.setPreferredSalesAreaSelectionPermissionLevel(aPreferredSalesAreaSelectionPermissionLevel);
		aCustomerSalesAreaItemOTO.setCustomerSalesAreaModificationPermissionLevel(aCustomerSalesAreaModificationPermissionLevel);
		aCustomerSalesAreaItemOTO.setCustomerSalesAreaDeletionPermissionLevel(aCustomerSalesAreaDeletionPermissionLevel);

		return aCustomerSalesAreaItemOTO;
	}

	/**
	 * Fills {@link BCiCustomerSalesAreaItemOTO}
	 *
	 * @param aCustomerSalesAreaItemOTO TO to fill
	 * @param aMarketMandantEO market mandant EO
	 * @param aPreferredSalesAreaAssigmentOTO customer sales are assignment OTO
	 * @param aMarketFieldPermissionLevel permission
	 * @param aMandantFieldPermissionLevel permission
	 * @param aSalesAreaSelectionPermissionLevel permission level
	 * @param aPreferredSalesAreaSelectionPermissionLevel permission level
	 * @param aCustomerSalesAreaModificationPermissionLevel permission
	 * @param aCustomerSalesAreaDeletionPermissionLevel permission
	 * @return filled OTO
	 */
	public BCigdCustomerSalesAreaItemOTO fillCustomerSalesAreaItemOTOForNew(
			BCigdCustomerSalesAreaItemOTO aCustomerSalesAreaItemOTO,
			BCcMarketMandantEO aMarketMandantEO,
			BCiCustomerSalesAreaAssigmentOTO aPreferredSalesAreaAssigmentOTO,
			BCnPermissionLevel aMarketFieldPermissionLevel,
			BCnPermissionLevel aMandantFieldPermissionLevel,
			BCnPermissionLevel aSalesAreaSelectionPermissionLevel,
			BCnPermissionLevel aPreferredSalesAreaSelectionPermissionLevel,
			BCnPermissionLevel aCustomerSalesAreaModificationPermissionLevel,
			BCnPermissionLevel aCustomerSalesAreaDeletionPermissionLevel) {

		fillMarketMandantContextAwareOTO(
				aCustomerSalesAreaItemOTO,
				aMarketMandantEO.getMarket(),
				aMarketMandantEO.getMandant(),
				aMarketFieldPermissionLevel,
				aMandantFieldPermissionLevel);

		fillKeyValueOTO(
				aCustomerSalesAreaItemOTO,
				aPreferredSalesAreaAssigmentOTO != null ? aPreferredSalesAreaAssigmentOTO.getId() : null,
				aPreferredSalesAreaAssigmentOTO != null ? aPreferredSalesAreaAssigmentOTO.getText() : null);
		aCustomerSalesAreaItemOTO.setResponsibleUserId(aPreferredSalesAreaAssigmentOTO != null
				? aPreferredSalesAreaAssigmentOTO.getResponsibleUserId()
				: null);
		aCustomerSalesAreaItemOTO.setResponsibleSince(aPreferredSalesAreaAssigmentOTO != null
				? aPreferredSalesAreaAssigmentOTO.getResponsibleSince()
				: null);
		aCustomerSalesAreaItemOTO.setResponsibleUserName(aPreferredSalesAreaAssigmentOTO != null
				? aPreferredSalesAreaAssigmentOTO.getResponsibleUserName()
				: null);
		aCustomerSalesAreaItemOTO.setSalesAreaType(aPreferredSalesAreaAssigmentOTO != null
				? aPreferredSalesAreaAssigmentOTO.getSalesAreaType()
				: null);
		aCustomerSalesAreaItemOTO.setAssigmentType(aPreferredSalesAreaAssigmentOTO != null
				? aPreferredSalesAreaAssigmentOTO.getAssigmentType()
				: BCnSalesAreaAssigmentType.MANUALLY);

		aCustomerSalesAreaItemOTO.setMarketMandantId(aMarketMandantEO.getMarketMandantId());
		aCustomerSalesAreaItemOTO.setSalesArea(null);
		aCustomerSalesAreaItemOTO.setPreferredSalesArea(aPreferredSalesAreaAssigmentOTO);

		aCustomerSalesAreaItemOTO.setSalesAreaSelectionPermissionLevel(aSalesAreaSelectionPermissionLevel);
		aCustomerSalesAreaItemOTO.setPreferredSalesAreaSelectionPermissionLevel(aPreferredSalesAreaSelectionPermissionLevel);
		aCustomerSalesAreaItemOTO.setCustomerSalesAreaModificationPermissionLevel(aCustomerSalesAreaModificationPermissionLevel);
		aCustomerSalesAreaItemOTO.setCustomerSalesAreaDeletionPermissionLevel(aCustomerSalesAreaDeletionPermissionLevel);

		return aCustomerSalesAreaItemOTO;
	}

	/**
	 * Fills {@link BCiCustomerSalesAreaMandantOTO}
	 *
	 * @param aCustomerSalesAreaMandantOTO TO to fill
	 * @param aMarketMandantEO market mandant
	 * @param aCustomerSalesAreaItemOTO sales area item
	 * @return filled OTO
	 */
	public BCigdCustomerSalesAreaMandantOTO fillCustomerSalesAreaMandantOTO(
			BCigdCustomerSalesAreaMandantOTO aCustomerSalesAreaMandantOTO,
			BCcMarketMandantEO aMarketMandantEO,
			BCiCustomerSalesAreaItemOTO aCustomerSalesAreaItemOTO) {

		fillMandantKeyValueOTO(aCustomerSalesAreaMandantOTO, aMarketMandantEO.getMandant());
		aCustomerSalesAreaMandantOTO.setCustomerSalesAreaItem(aCustomerSalesAreaItemOTO);

		return aCustomerSalesAreaMandantOTO;
	}

	/**
	 * Fills {@link BCiCustomerSalesAreaItemOTO}
	 *
	 * @param aCustomerSalesAreaAssigmentOTO TO to fill
	 * @param aCustomerSalesAreaEO customer sales area EO
	 * @param aSalesAreaEO sales area
	 * @return Filled TO
	 */
	public BCigdCustomerSalesAreaAssigmentOTO fillCustomerSalesAreaAssigmentOTO(
			BCigdCustomerSalesAreaAssigmentOTO aCustomerSalesAreaAssigmentOTO,
			BCcCustomerSalesAreaEO aCustomerSalesAreaEO,
			BCcSalesAreaEO aSalesAreaEO) {

		BCnSalesAreaAssigmentType assigmentType;
		if (BCsObjectUtils.objectsEqual(aCustomerSalesAreaEO.getPreferredSalesArea(), aSalesAreaEO)) {
			assigmentType = BCnSalesAreaAssigmentType.MANUALLY;
		}
		else {
			assigmentType = BCnSalesAreaAssigmentType.DEFAULT;
		}

		BCcUserEO userEO = aSalesAreaEO.getResponsibleUser();
		Date responsibleSince;
		if (userEO == null) {
			responsibleSince = aCustomerSalesAreaEO.getChangeDate();
		}
		else {
			responsibleSince = Stream.of(aCustomerSalesAreaEO.getChangeDate(), aSalesAreaEO.getChangeDate())
					.filter(Objects::nonNull)
					.max(Comparator.naturalOrder())
					.orElse(null);
		}

		fillKeyValueOTO(aCustomerSalesAreaAssigmentOTO, aSalesAreaEO.getSalesAreaId(), resolveSalesAreaName(aSalesAreaEO, true));

		aCustomerSalesAreaAssigmentOTO.setResponsibleUserId(userEO != null ? userEO.getUserId() : null);
		aCustomerSalesAreaAssigmentOTO.setResponsibleUserName(resolveDisplayName(userEO));
		aCustomerSalesAreaAssigmentOTO.setResponsibleSince(responsibleSince);
		aCustomerSalesAreaAssigmentOTO.setSalesAreaType(aSalesAreaEO.getSalesAreaType());
		aCustomerSalesAreaAssigmentOTO.setAssigmentType(assigmentType);

		return aCustomerSalesAreaAssigmentOTO;
	}

	/**
	 * Fills {@link BCiCustomerSalesAreaItemOTO}
	 *
	 * @param aCustomerSalesAreaAssigmentOTO TO to fill
	 * @param aSalesAreaEO sales area
	 * @return Filled TO
	 */
	public BCigdCustomerSalesAreaAssigmentOTO fillCustomerSalesAreaAssigmentOTOForNew(
			BCigdCustomerSalesAreaAssigmentOTO aCustomerSalesAreaAssigmentOTO,
			BCcSalesAreaEO aSalesAreaEO) {

		BCcUserEO responsibleUserEO = aSalesAreaEO.getResponsibleUser();

		fillKeyValueOTO(aCustomerSalesAreaAssigmentOTO, aSalesAreaEO.getSalesAreaId(), resolveSalesAreaName(aSalesAreaEO, true));
		aCustomerSalesAreaAssigmentOTO.setResponsibleUserId(responsibleUserEO != null ? responsibleUserEO.getUserId() : null);
		aCustomerSalesAreaAssigmentOTO.setResponsibleUserName(resolveDisplayName(responsibleUserEO));
		aCustomerSalesAreaAssigmentOTO.setResponsibleSince(BCsDateTimeUtils.createCurrentDate());
		aCustomerSalesAreaAssigmentOTO.setSalesAreaType(aSalesAreaEO.getSalesAreaType());
		aCustomerSalesAreaAssigmentOTO.setAssigmentType(BCnSalesAreaAssigmentType.MANUALLY);

		return aCustomerSalesAreaAssigmentOTO;
	}

	/**
	 * Fills {@link BCiCustomerCareTypeModificationDataOTO}
	 *
	 * @param aCustomerCareTypeModificationDataOTO TO to fill
	 * @param aCustomerEO customer EO
	 * @param aCustomerCareType customer care type
	 * @param aCustomerBusinessTypeEO business type
	 * @param aProtocolValidUntil valid until
	 * @param aMinimalProtocolValidUntil minimal valid until
	 * @param aCustomerAreaAssigmentOTO assignment
	 * @param aMessage message
	 * @param aFieldDescriptionList field descriptor
	 * @return Filled OTO
	 */
	public BCigdCustomerCareTypeModificationDataOTO fillCustomerCareTypeModificationDataOTO(
			BCigdCustomerCareTypeModificationDataOTO aCustomerCareTypeModificationDataOTO,
			BCcCustomerEO aCustomerEO,
			BCnCustomerCareType aCustomerCareType,
			BCcCustomerBusinessTypeEO aCustomerBusinessTypeEO, Date aProtocolValidUntil,
			Date aMinimalProtocolValidUntil,
			BCiCustomerAreaAssigmentOTO aCustomerAreaAssigmentOTO,
			String aMessage, List<BCiFieldDescriptorOTO> aFieldDescriptionList) {

		aCustomerCareTypeModificationDataOTO.setCustomerId(aCustomerEO.getCustomerId());
		aCustomerCareTypeModificationDataOTO.setChangeTimestamp(aCustomerEO.getChangeTimestamp());
		aCustomerCareTypeModificationDataOTO.setCustomerCareType(BCnCustomerMarketDependentCareType.resolveCustomerMarketDependentCareType(
				aCustomerCareType,
				aCustomerEO.getMarket().isInternationalMarket()));
		aCustomerCareTypeModificationDataOTO.setProtocolValidUntil(aProtocolValidUntil);
		aCustomerCareTypeModificationDataOTO.setMinimalProtocolValidUntil(aMinimalProtocolValidUntil);
		aCustomerCareTypeModificationDataOTO.setInternationalCustomer(aCustomerEO.getMarket().isInternationalMarket());

		aCustomerCareTypeModificationDataOTO.setCustomerBusinessType(
				aCustomerBusinessTypeEO != null ? fillKeyValueOTO(
						new BCcgdKeyValueOTO<>(),
						aCustomerBusinessTypeEO.getCustomerBusinessTypeId(),
						aCustomerBusinessTypeEO.getCustomerBusinessTypeName()) : null);
		aCustomerCareTypeModificationDataOTO.setCustomerOrigin(null);
		aCustomerCareTypeModificationDataOTO.setCustomerAreaAssigment(aCustomerAreaAssigmentOTO);
		aCustomerCareTypeModificationDataOTO.setMessage(aMessage);
		aCustomerCareTypeModificationDataOTO.setFieldDescriptorList(aFieldDescriptionList);

		return aCustomerCareTypeModificationDataOTO;
	}

	/**
	 * Fills {@link BCiCustomerProfileDataOTO}
	 *
	 * @param aCustomerProfileDataOTO TO to fill
	 * @param aCustomerEO Source data
	 * @param aCustomerProfileCreatedByUserEO Source data
	 * @param aCustomerCarPoolProfileOTO customer car pool profile OTO
	 * @param aCustomerScoringInfoOTO customer scoring info OTO
	 * @param aCustomerProfileDataModificationPermissionLevel Permission level
	 * @param aEmployeeCountFieldPermissionLevel Permission level
	 * @param aIsPsaSupplierFieldPermissionLevel Permission level
	 * @param aNationalTurnoverFieldPermissionLevel Permission level
	 * @param aSupplierTurnoverFieldPermissionLevel Permission level
	 * @param aFirstContactDateFieldPermissionLevel Permission level
	 * @param aCurrencyFieldPermissionLevel Permission level
	 * @param aCustomerProfileSectionPermissionLevel Permission level
	 * @param aCustomerScoringInfoViewingPermissionLevel Permission level
	 * @param aFieldDescriptorList The list of field descriptors
	 * @return Filled TO
	 */
	public BCigdCustomerProfileDataOTO fillCustomerProfileDataOTO(
			BCigdCustomerProfileDataOTO aCustomerProfileDataOTO,
			BCcCustomerEO aCustomerEO,
			BCcUserEO aCustomerProfileCreatedByUserEO,
			BCiCustomerCarPoolProfileOTO aCustomerCarPoolProfileOTO,
			BCiCustomerScoringInfoOTO aCustomerScoringInfoOTO,
			BCnPermissionLevel aCustomerProfileDataModificationPermissionLevel,
			BCnPermissionLevel aEmployeeCountFieldPermissionLevel,
			BCnPermissionLevel aIsPsaSupplierFieldPermissionLevel,
			BCnPermissionLevel aNationalTurnoverFieldPermissionLevel,
			BCnPermissionLevel aSupplierTurnoverFieldPermissionLevel,
			BCnPermissionLevel aFirstContactDateFieldPermissionLevel,
			BCnPermissionLevel aCurrencyFieldPermissionLevel,
			BCnPermissionLevel aCustomerProfileSectionPermissionLevel,
			BCnPermissionLevel aCustomerScoringInfoViewingPermissionLevel,
			List<BCiFieldDescriptorOTO> aFieldDescriptorList) {

		BCcCurrencyEO currencyEO = aCustomerEO.getPreferredCurrency();
		currencyEO = currencyEO != null ? currencyEO : aCustomerEO.getMarket().getCurrency();
		BCiCurrencyKeyValueOTO currencyOTO = null;
		if (currencyEO != null) {
			currencyOTO = fillCurrencyKeyValueOTO(
					new BCcgdCurrencyKeyValueOTO(),
					currencyEO);
		}

		aCustomerProfileDataOTO.setCustomerId(aCustomerEO.getCustomerId());
		aCustomerProfileDataOTO.setEmployeeCount(aCustomerEO.getEmployeeCount());
		aCustomerProfileDataOTO.setPsaSupplier(aCustomerEO.isPsaSupplier());
		aCustomerProfileDataOTO.setNationalTurnover(aCustomerEO.getNationalTurnover());
		aCustomerProfileDataOTO.setSupplierTurnover(aCustomerEO.getSupplierTurnover());
		aCustomerProfileDataOTO.setFirstContactDate(aCustomerEO.getFirstContactDate());
		aCustomerProfileDataOTO.setCurrency(currencyOTO);
		aCustomerProfileDataOTO.setCustomerProfileCreatedByUserName(resolveDisplayName(aCustomerProfileCreatedByUserEO));
		aCustomerProfileDataOTO.setCustomerProfileCreatedAt(aCustomerEO.getCreateDate());
		aCustomerProfileDataOTO.setCustomerProfileChangedByUserName(resolveDisplayName(aCustomerEO.getCustomerProfileChangedBy()));
		aCustomerProfileDataOTO.setCustomerProfileChangedAt(aCustomerEO.getCustomerProfileChangedAt());
		aCustomerProfileDataOTO.setCustomerCarPoolProfile(aCustomerCarPoolProfileOTO);
		aCustomerProfileDataOTO.setCustomerScoringInfo(aCustomerScoringInfoOTO);

		aCustomerProfileDataOTO.setChangeTimestamp(aCustomerEO.getChangeTimestamp());

		aCustomerProfileDataOTO.setCustomerProfileDataModificationPermissionLevel(aCustomerProfileDataModificationPermissionLevel);

		aCustomerProfileDataOTO.setEmployeeCountFieldPermissionLevel(aEmployeeCountFieldPermissionLevel);
		aCustomerProfileDataOTO.setIsPsaSupplierFieldPermissionLevel(aIsPsaSupplierFieldPermissionLevel);
		aCustomerProfileDataOTO.setNationalTurnoverFieldPermissionLevel(aNationalTurnoverFieldPermissionLevel);
		aCustomerProfileDataOTO.setSupplierTurnoverFieldPermissionLevel(aSupplierTurnoverFieldPermissionLevel);
		aCustomerProfileDataOTO.setFirstContactDateFieldPermissionLevel(aFirstContactDateFieldPermissionLevel);
		aCustomerProfileDataOTO.setCurrencyFieldPermissionLevel(aCurrencyFieldPermissionLevel);

		aCustomerProfileDataOTO.setCustomerProfileSectionPermissionLevel(aCustomerProfileSectionPermissionLevel);

		aCustomerProfileDataOTO.setCustomerScoringInfoViewingPermissionLevel(aCustomerScoringInfoViewingPermissionLevel);

		aCustomerProfileDataOTO.setFieldDescriptorList(aFieldDescriptorList);

		return aCustomerProfileDataOTO;
	}

	/**
	 * Fills {@link BCiCustomerCarPoolDescriptionOTO}
	 *
	 * @param aCustomerCarPoolDescriptionOTO OTO to fill
	 * @param aIdent ident
	 * @param aLabel label
	 * @return Filled OTO
	 */
	public BCigdCustomerCarPoolDescriptionOTO fillCustomerCarPoolDescriptionOTO(
			BCigdCustomerCarPoolDescriptionOTO aCustomerCarPoolDescriptionOTO,
			String aIdent,
			String aLabel) {

		aCustomerCarPoolDescriptionOTO.setIdent(aIdent);
		aCustomerCarPoolDescriptionOTO.setLabel(aLabel);

		return aCustomerCarPoolDescriptionOTO;
	}

	/**
	 * Fills {@link BCiCustomerCarPoolSegmentItemOTO}
	 *
	 * @param aCustomerCarPoolSegmentItemOTO TO to fill
	 * @param aCarPoolSegmentFiller car pool segment filter
	 * @param aCarCountMap car count map
	 * @return Filled OTO
	 */
	public BCigdCustomerCarPoolSegmentItemOTO fillCustomerCarPoolSegmentItemOTO(
			BCigdCustomerCarPoolSegmentItemOTO aCustomerCarPoolSegmentItemOTO,
			Consumer<BCigdCustomerCarPoolSegmentItemOTO> aCarPoolSegmentFiller,
			Map<String, Integer> aCarCountMap) {

		aCarPoolSegmentFiller.accept(aCustomerCarPoolSegmentItemOTO);
		aCustomerCarPoolSegmentItemOTO.setCarCountMap(aCarCountMap);

		return aCustomerCarPoolSegmentItemOTO;
	}

	/**
	 * Fills {@link BCiCustomerCarPoolProfileLeaserItemOTO}
	 *
	 * @param aCustomerCarPoolProfileLeaserItemOTO TO to fill
	 * @param aCustomerCarPoolProfileLeaserEO customer car pool profile leaser EO
	 * @param aTotalCarCount total car count
	 * @return Filled OTO
	 */
	public BCigdCustomerCarPoolProfileLeaserItemOTO fillCustomerCarPoolProfileLeaserItemOTO(
			BCigdCustomerCarPoolProfileLeaserItemOTO aCustomerCarPoolProfileLeaserItemOTO,
			BCcCustomerCarPoolProfileLeaserEO aCustomerCarPoolProfileLeaserEO,
			Integer aTotalCarCount) {

		BigDecimal carShare = BCsCommonUtils.calculatePercentage(aCustomerCarPoolProfileLeaserEO.getCarCount(), aTotalCarCount);

		fillCustomerCarPoolProfileLeaserItemOTO(
				aCustomerCarPoolProfileLeaserItemOTO,
				aCustomerCarPoolProfileLeaserEO.getCustomer(),
				aCustomerCarPoolProfileLeaserEO.getCustomerPerson(),
				aCustomerCarPoolProfileLeaserEO.getCarCount(),
				carShare);

		return aCustomerCarPoolProfileLeaserItemOTO;
	}

	/**
	 * Fills {@link BCiCustomerCarPoolProfileLeaserItemOTO}
	 *
	 * @param aCustomerCarPoolProfileLeaserItemOTO TO to fill
	 * @param aCustomerEO customer EO
	 * @param aCustomerPersonEO customer person EO
	 * @param aCarCount car count
	 * @return Filled OTO
	 */
	public BCigdCustomerCarPoolProfileLeaserItemOTO fillCustomerCarPoolProfileLeaserItemOTOForNew(
			BCigdCustomerCarPoolProfileLeaserItemOTO aCustomerCarPoolProfileLeaserItemOTO,
			BCcCustomerEO aCustomerEO,
			BCcCustomerPersonEO aCustomerPersonEO,
			Integer aCarCount) {

		fillCustomerCarPoolProfileLeaserItemOTO(aCustomerCarPoolProfileLeaserItemOTO, aCustomerEO, aCustomerPersonEO, aCarCount, null);

		return aCustomerCarPoolProfileLeaserItemOTO;
	}

	private BCigdCustomerCarPoolProfileLeaserItemOTO fillCustomerCarPoolProfileLeaserItemOTO(
			BCigdCustomerCarPoolProfileLeaserItemOTO aCustomerCarPoolProfileLeaserItemOTO, BCcCustomerEO aCustomerEO,
			BCcCustomerPersonEO aCustomerPersonEO,
			Integer aCarCount,
			BigDecimal aCarShare) {

		BCiKeyValueOTO<BCcDataId, String> leaserOTO = fillKeyValueOTO(
				new BCcgdKeyValueOTO<>(),
				aCustomerEO.getCustomerId(),
				aCustomerEO.getCustomerLegalName());
		BCiKeyValueOTO<BCcDataId, String> leaserPersonOTO = null;
		if (aCustomerPersonEO != null) {
			leaserPersonOTO = fillKeyValueOTO(new BCcgdKeyValueOTO<>(), aCustomerPersonEO.getCustomerPersonId(),
					BCsCommonUtils.resolveDisplayName(aCustomerPersonEO.getFirstName(), aCustomerPersonEO.getLastName()));
		}

		aCustomerCarPoolProfileLeaserItemOTO.setLeaser(leaserOTO);
		aCustomerCarPoolProfileLeaserItemOTO.setLeaserPerson(leaserPersonOTO);
		aCustomerCarPoolProfileLeaserItemOTO.setCarCount(aCarCount);
		aCustomerCarPoolProfileLeaserItemOTO.setCarShare(aCarShare);

		return aCustomerCarPoolProfileLeaserItemOTO;
	}

	/**
	 * Fills {@link BCiCustomerCarPoolProfileOTO}
	 *
	 * @param aCustomerCarPoolProfileOTO TO to fill
	 * @param aCustomerCarPoolProfileEO customer car pool profile EO
	 * @param aCustomerCarPoolDescriptionList customer car pool description list
	 * @param aCustomerCarPoolSegmentList customer car pool segment list
	 * @param aTotalLeaserCarCount total leaser car count
	 * @param aCustomerCarPoolProfileLeaserList customer car pool profile leaser list
	 * @param aTotalCarCountMap total car count map
	 * @param aEstimatedCarCountMap estimated car count map
	 * @param aYear year
	 * @param aYearList year list
	 * @param aFieldDescriptorList field descriptor list
	 * @param aIsCarPoolSegmentMandatory is car pool segment mandatory
	 * @param aCustomerCarPoolProfileLeaserPermissionLevel customer car pool profile leaser permission level
	 * @param aCustomerCarPoolDataModificationPermissionLevel permission leve
	 * @return Filled OTO
	 */
	public BCigdCustomerCarPoolProfileOTO fillCustomerCarPoolProfileOTO(
			BCigdCustomerCarPoolProfileOTO aCustomerCarPoolProfileOTO,
			BCcCustomerCarPoolProfileEO aCustomerCarPoolProfileEO,
			List<BCiCustomerCarPoolDescriptionOTO> aCustomerCarPoolDescriptionList,
			List<BCiCustomerCarPoolSegmentItemOTO> aCustomerCarPoolSegmentList,
			Integer aTotalLeaserCarCount,
			List<BCiCustomerCarPoolProfileLeaserItemOTO> aCustomerCarPoolProfileLeaserList,
			Map<String, Integer> aTotalCarCountMap,
			Map<String, Integer> aEstimatedCarCountMap,
			Integer aYear,
			List<Integer> aYearList,
			List<BCiFieldDescriptorOTO> aFieldDescriptorList,
			boolean aIsCarPoolSegmentMandatory,
			BCnPermissionLevel aCustomerCarPoolProfileLeaserPermissionLevel,
			BCnPermissionLevel aCustomerCarPoolDataModificationPermissionLevel) {

		Optional<BCcCustomerCarPoolProfileEO> optionalProfileEO = Optional.ofNullable(aCustomerCarPoolProfileEO);

		aCustomerCarPoolProfileOTO.setYear(aYear);

		aCustomerCarPoolProfileOTO.setPassengerCarLifetime(optionalProfileEO.map(BCcCustomerCarPoolProfileEO::getPassengerCarLifetime)
				.orElse(null));
		aCustomerCarPoolProfileOTO.setAnnualPassengerCarMileage(optionalProfileEO.map(BCcCustomerCarPoolProfileEO::getAnnualPassengerCarMileage)
				.orElse(null));
		aCustomerCarPoolProfileOTO.setCommercialCarLifetime(optionalProfileEO.map(BCcCustomerCarPoolProfileEO::getCommercialCarLifetime)
				.orElse(null));
		aCustomerCarPoolProfileOTO.setAnnualCommercialCarMileage(optionalProfileEO.map(BCcCustomerCarPoolProfileEO::getAnnualCommercialCarMileage)
				.orElse(null));

		aCustomerCarPoolProfileOTO.setTotalAnnualDemand(optionalProfileEO.map(BCcCustomerCarPoolProfileEO::getTotalAnnualDemand)
				.orElse(null));
		aCustomerCarPoolProfileOTO.setPeugeotAnnualDemand(optionalProfileEO.map(BCcCustomerCarPoolProfileEO::getPeugeotAnnualDemand)
				.orElse(null));
		aCustomerCarPoolProfileOTO.setCitroenAnnualDemand(optionalProfileEO.map(BCcCustomerCarPoolProfileEO::getCitroenAnnualDemand)
				.orElse(null));
		aCustomerCarPoolProfileOTO.setDsAnnualDemand(optionalProfileEO.map(BCcCustomerCarPoolProfileEO::getDsAnnualDemand)
				.orElse(null));
		aCustomerCarPoolProfileOTO.setOpelAnnualDemand(optionalProfileEO.map(BCcCustomerCarPoolProfileEO::getOpelAnnualDemand)
				.orElse(null));
		aCustomerCarPoolProfileOTO.setElectricThermicShare(optionalProfileEO.map(BCcCustomerCarPoolProfileEO::getElectricThermicShare)
				.orElse(null));
		aCustomerCarPoolProfileOTO.setFinancingType(createLibraryItemOTO(optionalProfileEO.map(BCcCustomerCarPoolProfileEO::getFinancingType)
				.orElse(null)));

		aCustomerCarPoolProfileOTO.setLeaserPassengerCarLifetime(optionalProfileEO.map(BCcCustomerCarPoolProfileEO::getLeaserPassengerCarLifetime)
				.orElse(null));
		aCustomerCarPoolProfileOTO.setLeaserAnnualPassengerCarMileage(optionalProfileEO.map(BCcCustomerCarPoolProfileEO::getLeaserAnnualPassengerCarMileage)
				.orElse(null));
		aCustomerCarPoolProfileOTO.setLeaserCommercialCarLifetime(optionalProfileEO.map(BCcCustomerCarPoolProfileEO::getLeaserCommercialCarLifetime)
				.orElse(null));
		aCustomerCarPoolProfileOTO.setLeaserAnnualCommercialCarMileage(optionalProfileEO.map(BCcCustomerCarPoolProfileEO::getLeaserAnnualCommercialCarMileage)
				.orElse(null));

		aCustomerCarPoolProfileOTO.setLeaserTotalAnnualDemand(optionalProfileEO.map(BCcCustomerCarPoolProfileEO::getLeaserTotalAnnualDemand)
				.orElse(null));
		aCustomerCarPoolProfileOTO.setLeaserPeugeotAnnualDemand(optionalProfileEO.map(BCcCustomerCarPoolProfileEO::getLeaserPeugeotAnnualDemand)
				.orElse(null));
		aCustomerCarPoolProfileOTO.setLeaserCitroenAnnualDemand(optionalProfileEO.map(BCcCustomerCarPoolProfileEO::getLeaserCitroenAnnualDemand)
				.orElse(null));
		aCustomerCarPoolProfileOTO.setLeaserDsAnnualDemand(optionalProfileEO.map(BCcCustomerCarPoolProfileEO::getLeaserDsAnnualDemand)
				.orElse(null));
		aCustomerCarPoolProfileOTO.setLeaserOpelAnnualDemand(optionalProfileEO.map(BCcCustomerCarPoolProfileEO::getLeaserOpelAnnualDemand)
				.orElse(null));
		aCustomerCarPoolProfileOTO.setLeaserElectricThermicShare(optionalProfileEO.map(BCcCustomerCarPoolProfileEO::getLeaserElectricThermicShare)
				.orElse(null));

		aCustomerCarPoolProfileOTO.setConverters(optionalProfileEO.map(BCcCustomerCarPoolProfileEO::getConverters).orElse(null));

		aCustomerCarPoolProfileOTO.setCustomerCarPoolSegmentList(aCustomerCarPoolSegmentList);
		aCustomerCarPoolProfileOTO.setTotalLeaserCarCount(aTotalLeaserCarCount);
		aCustomerCarPoolProfileOTO.setCustomerCarPoolProfileLeaserList(aCustomerCarPoolProfileLeaserList);
		aCustomerCarPoolProfileOTO.setTotalCarCountMap(aTotalCarCountMap);
		aCustomerCarPoolProfileOTO.setEstimatedCarCountMap(aEstimatedCarCountMap);
		aCustomerCarPoolProfileOTO.setCarPoolDescriptionList(aCustomerCarPoolDescriptionList);
		aCustomerCarPoolProfileOTO.setCustomerCarPoolChangedByUserName(resolveDisplayName(optionalProfileEO.map(BCcCustomerCarPoolProfileEO::getChangedBy)
				.orElse(null)));
		aCustomerCarPoolProfileOTO.setCustomerCarPoolChangedAt(optionalProfileEO.map(BCcCustomerCarPoolProfileEO::getChangedAt)
				.orElse(null));

		aCustomerCarPoolProfileOTO.setAvailableYearList(aYearList);
		aCustomerCarPoolProfileOTO.setCarPoolSegmentMandatory(aIsCarPoolSegmentMandatory);
		aCustomerCarPoolProfileOTO.setFieldDescriptorList(aFieldDescriptorList);

		aCustomerCarPoolProfileOTO.setCustomerCarPoolProfileLeaserPermissionLevel(aCustomerCarPoolProfileLeaserPermissionLevel);
		aCustomerCarPoolProfileOTO.setCustomerCarPoolProfileDataModificationPermissionLevel(aCustomerCarPoolDataModificationPermissionLevel);

		return aCustomerCarPoolProfileOTO;
	}

	/**
	 * Fills {@link BCiCustomerScoringInfoOTO}
	 *
	 * @param aCustomerScoringInfoOTO TO to fill
	 * @param aTotalCustomerScoringItem total customer scoring item
	 * @param aCustomerScoringItemList customer scoring item list
	 * @param aProtocolRequestEO protocol request
	 * @param aCustomerScoringLevelList customer scoring level list
	 * @param aProtocolRequestViewingPermissionLevel permission level
	 * @return Filled OTO
	 */
	public BCigdCustomerScoringInfoOTO fillCustomerScoringInfoOTO(
			BCigdCustomerScoringInfoOTO aCustomerScoringInfoOTO,
			BCiCustomerScoringItemOTO aTotalCustomerScoringItem,
			List<BCiCustomerScoringItemOTO> aCustomerScoringItemList,
			BCcProtocolRequestEO aProtocolRequestEO,
			List<BCiCustomerScoringLevelOTO> aCustomerScoringLevelList,
			BCnPermissionLevel aProtocolRequestViewingPermissionLevel) {

		aCustomerScoringInfoOTO.setTotalCustomerScoringItem(aTotalCustomerScoringItem);
		aCustomerScoringInfoOTO.setCustomerScoringItemList(aCustomerScoringItemList);
		aCustomerScoringInfoOTO.setProtocolId(aProtocolRequestEO == null ? null : aProtocolRequestEO.getProtocol().getProtocolId());
		aCustomerScoringInfoOTO.setProtocolRequestId(aProtocolRequestEO == null ? null : aProtocolRequestEO.getProtocolRequestId());
		aCustomerScoringInfoOTO.setProtocolRequestCode(aProtocolRequestEO == null ? null : aProtocolRequestEO.getProtocolRequestCode());
		aCustomerScoringInfoOTO.setProtocolRequestMandant(
				aProtocolRequestEO == null ? null : aProtocolRequestEO.getProtocol().getMandant().getMandant());
		aCustomerScoringInfoOTO.setProtocolRequestChangedByUserName(resolveDisplayName(
				aProtocolRequestEO == null ? null : aProtocolRequestEO.getChangedBy()));
		aCustomerScoringInfoOTO.setCustomerScoringLevelList(aCustomerScoringLevelList);
		aCustomerScoringInfoOTO.setProtocolRequestViewingPermissionLevel(aProtocolRequestViewingPermissionLevel);

		return aCustomerScoringInfoOTO;
	}

	/**
	 * Fills {@link BCiCustomerScoringItemOTO}
	 *
	 * @param aCustomerScoringItemOTO TO to fill
	 * @param aLabel scoring kpi type
	 * @param aVolume volume
	 * @param aPoints points
	 * @return Filled OTO
	 */
	public BCigdCustomerScoringItemOTO fillCustomerScoringItemOTO(
			BCigdCustomerScoringItemOTO aCustomerScoringItemOTO,
			String aLabel,
			Integer aVolume,
			BigDecimal aPoints) {

		aCustomerScoringItemOTO.setLabel(aLabel);
		aCustomerScoringItemOTO.setVolume(aVolume);
		aCustomerScoringItemOTO.setPoints(aPoints);

		return aCustomerScoringItemOTO;
	}

	/**
	 * Fills {@link BCiCustomerScoringLevelOTO}
	 *
	 * @param aCustomerScoringLevelOTO TO to fill
	 * @param aMandant mandant
	 * @param aScoringLevel scoring level
	 * @return Filled OTO
	 */
	public BCigdCustomerScoringLevelOTO fillCustomerScoringLevelOTO(
			BCigdCustomerScoringLevelOTO aCustomerScoringLevelOTO,
			BCnMandant aMandant,
			Integer aScoringLevel) {

		aCustomerScoringLevelOTO.setMandant(aMandant);
		aCustomerScoringLevelOTO.setScoringLevel(aScoringLevel);

		return aCustomerScoringLevelOTO;
	}

	/**
	 * Fills {@link BCiCustomerInterestDataOTO}
	 *
	 * @param aCustomerInterestDataOTO TO to fill
	 * @param aCustomerEO Source data
	 * @param aCustomerInterestGroupList the list of customer interest groups
	 * @param aCustomerInterestDataModificationPermissionLevel The permission level
	 * @return Filled TO
	 */
	public BCigdCustomerInterestDataOTO fillCustomerInterestDataOTO(
			BCigdCustomerInterestDataOTO aCustomerInterestDataOTO,
			BCcCustomerEO aCustomerEO,
			List<BCiCustomerInterestGroupOTO> aCustomerInterestGroupList,
			BCnPermissionLevel aCustomerInterestDataModificationPermissionLevel) {

		aCustomerInterestDataOTO.setCustomerId(aCustomerEO.getCustomerId());
		aCustomerInterestDataOTO.setCustomerInterestGroupList(aCustomerInterestGroupList);
		aCustomerInterestDataOTO.setChangeTimestamp(aCustomerEO.getChangeTimestamp());

		aCustomerInterestDataOTO.setCustomerInterestDataModificationPermissionLevel(aCustomerInterestDataModificationPermissionLevel);
		return aCustomerInterestDataOTO;
	}

	/**
	 * Fills {@link BCiCustomerInterestGroupOTO}
	 *
	 * @param aCustomerInterestGroupOTO TO to fill
	 * @param aCustomerInterestGroupEO Source data
	 * @param aCustomerInterestList List of customer interests
	 * @return Filled TO
	 */
	public BCigdCustomerInterestGroupOTO fillCustomerInterestGroupOTO(
			BCigdCustomerInterestGroupOTO aCustomerInterestGroupOTO,
			BCcCustomerInterestGroupEO aCustomerInterestGroupEO,
			List<BCiCustomerInterestOTO> aCustomerInterestList) {

		aCustomerInterestGroupOTO.setGroupName(aCustomerInterestGroupEO.getCustomerInterestGroupName());
		aCustomerInterestGroupOTO.setCustomerInterestList(aCustomerInterestList);

		return aCustomerInterestGroupOTO;
	}

	/**
	 * Fills {@link BCiCustomerInterestOTO}
	 *
	 * @param aCustomerInterestOTO TO to fill
	 * @param aCustomerInterestEO Source data
	 * @param aSelected Indicates whether the option is selected for the customer
	 * @return Filled TO
	 */
	public BCigdCustomerInterestOTO fillCustomerInterestOTO(
			BCigdCustomerInterestOTO aCustomerInterestOTO,
			BCcCustomerInterestEO aCustomerInterestEO,
			boolean aSelected) {

		aCustomerInterestOTO.setCustomerInterestId(aCustomerInterestEO.getCustomerInterestId());
		aCustomerInterestOTO.setInterestName(aCustomerInterestEO.getCustomerInterestName());
		aCustomerInterestOTO.setSelected(aSelected);

		return aCustomerInterestOTO;
	}

	/**
	 * Fills {@link BCiCustomerSubsidiaryDataOTO}
	 *
	 * @param aCustomerSubsidiaryDataOTO TO to fill
	 * @param aCustomerEO Source data
	 * @param aCustomerSubsidiaryList List of customer subsidiaries
	 * @param aCustomerSubsidiaryDataModificationPermissionLevel The permission level
	 * @return Filled TO
	 */
	public BCigdCustomerSubsidiaryDataOTO fillCustomerSubsidiaryDataOTO(
			BCigdCustomerSubsidiaryDataOTO aCustomerSubsidiaryDataOTO,
			BCcCustomerEO aCustomerEO,
			List<BCiCustomerSubsidiaryItemOTO> aCustomerSubsidiaryList,
			BCnPermissionLevel aCustomerSubsidiaryDataModificationPermissionLevel) {

		BCiKeyValueOTO<BCcDataId, String> externalCustomerSubsidiaryDocumentDescriptionOTO = createDocumentDescriptionOTO(
				aCustomerEO.getExternalSlaveCustomerDocument(),
				false);

		aCustomerSubsidiaryDataOTO.setCustomerId(aCustomerEO.getCustomerId());
		aCustomerSubsidiaryDataOTO.setLeaser(aCustomerEO.isLeaser());
		aCustomerSubsidiaryDataOTO.setCustomerSubsidiaryList(aCustomerSubsidiaryList);
		aCustomerSubsidiaryDataOTO.setExternalCustomerSubsidiaryDocument(externalCustomerSubsidiaryDocumentDescriptionOTO);
		aCustomerSubsidiaryDataOTO.setChangeTimestamp(aCustomerEO.getChangeTimestamp());

		aCustomerSubsidiaryDataOTO.setCustomerSubsidiaryDataModificationPermissionLevel(aCustomerSubsidiaryDataModificationPermissionLevel);
		return aCustomerSubsidiaryDataOTO;
	}

	/**
	 * Fills {@link BCiExternalCustomerIdentificationOTO}
	 *
	 * @param aExternalCustomerIdentificationOTO TO to fill
	 * @param aMandant the mandant
	 * @param aExternalCustomerIdent the external customer identification
	 * @return filled OTO
	 */
	public BCigdExternalCustomerIdentificationOTO fillExternalCustomerIdentificationOTO(
			BCigdExternalCustomerIdentificationOTO aExternalCustomerIdentificationOTO,
			BCnMandant aMandant,
			String aExternalCustomerIdent) {

		aExternalCustomerIdentificationOTO.setMandant(aMandant);
		aExternalCustomerIdentificationOTO.setExternalCustomerIdent(aExternalCustomerIdent);

		return aExternalCustomerIdentificationOTO;
	}

	/**
	 * Fills {@link BCiSimplifiedCustomerCreationDataOTO}
	 *
	 * @param aSimplifiedCustomerCreationDataOTO TO to fill
	 * @param aDefaultCountryEO country
	 * @return filled TO
	 */
	public BCigdSimplifiedCustomerCreationDataOTO fillSimplifiedCustomerCreationDataOTO(
			BCigdSimplifiedCustomerCreationDataOTO aSimplifiedCustomerCreationDataOTO,
			BCcCountryEO aDefaultCountryEO) {

		BCiKeyValueOTO<BCcDataId, String> countryTO = createLibraryItemOTO(aDefaultCountryEO);

		aSimplifiedCustomerCreationDataOTO.setCustomerNationalIdent(null);
		aSimplifiedCustomerCreationDataOTO.setCustomerLegalName(null);
		aSimplifiedCustomerCreationDataOTO.setStreet(null);
		aSimplifiedCustomerCreationDataOTO.setStreetNumber(null);
		aSimplifiedCustomerCreationDataOTO.setCity(null);
		aSimplifiedCustomerCreationDataOTO.setZip(null);
		aSimplifiedCustomerCreationDataOTO.setCountry(countryTO);
		aSimplifiedCustomerCreationDataOTO.setCustomerAddress1(null);
		aSimplifiedCustomerCreationDataOTO.setCustomerAddress2(null);
		aSimplifiedCustomerCreationDataOTO.setPhone(null);
		aSimplifiedCustomerCreationDataOTO.setPreferredKamDistrict(null);

		return aSimplifiedCustomerCreationDataOTO;
	}

	/**
	 * Fills {@link BCiCustomerCreationResultOTO}
	 *
	 * @param aCustomerCreationResultOTO TO to fill
	 * @param aCustomerEO Customer EO
	 * @return Filled TO
	 */
	public BCigdCustomerCreationResultOTO fillCustomerCreationResultOTO(
			BCigdCustomerCreationResultOTO aCustomerCreationResultOTO,
			BCcCustomerEO aCustomerEO) {

		aCustomerCreationResultOTO.setCustomerId(aCustomerEO.getCustomerId());

		return aCustomerCreationResultOTO;
	}

	/**
	 * Fills {@link BCiCustomerPersonBrowseViewOTO}
	 *
	 * @param aCustomerPersonBrowseViewOTO TO to fill
	 * @param aCustomerPersonItemList List of customer's person items
	 * @param aCustomerPersonCount total count
	 * @param aCustomerPersonCreationPermissionLevel Permission level
	 * @param aCustomerPersonsViewingPermissionLevel Permission level
	 * @param aCustomerPersonsModificationPermissionLevel Permission level
	 * @param aCustomerPersonListExportPermissionLevel Permission level
	 * @return Filled TO
	 */
	public BCigdCustomerPersonBrowseViewOTO fillCustomerPersonBrowseViewOTO(
			BCigdCustomerPersonBrowseViewOTO aCustomerPersonBrowseViewOTO,
			List<BCiCustomerPersonItemOTO> aCustomerPersonItemList,
			Long aCustomerPersonCount, BCnPermissionLevel aCustomerPersonCreationPermissionLevel,
			BCnPermissionLevel aCustomerPersonsViewingPermissionLevel,
			BCnPermissionLevel aCustomerPersonsModificationPermissionLevel,
			BCnPermissionLevel aCustomerPersonListExportPermissionLevel) {

		fillBaseDataList(aCustomerPersonBrowseViewOTO, aCustomerPersonItemList, aCustomerPersonCount);

		aCustomerPersonBrowseViewOTO.setCustomerPersonCreationPermissionLevel(aCustomerPersonCreationPermissionLevel);
		aCustomerPersonBrowseViewOTO.setCustomerPersonsViewingPermissionLevel(aCustomerPersonsViewingPermissionLevel);
		aCustomerPersonBrowseViewOTO.setCustomerPersonsModificationPermissionLevel(aCustomerPersonsModificationPermissionLevel);
		aCustomerPersonBrowseViewOTO.setCustomerPersonListExportPermissionLevel(aCustomerPersonListExportPermissionLevel);

		return aCustomerPersonBrowseViewOTO;
	}

	/**
	 * Fills {@link BCiCustomerPersonInfoOTO}
	 *
	 * @param aCustomerPersonInfoOTO TO to fill
	 * @param aCustomerPersonEO Source data
	 * @return Filled TO
	 */
	public BCigdCustomerPersonInfoOTO fillCustomerPersonInfoOTO(
			BCigdCustomerPersonInfoOTO aCustomerPersonInfoOTO,
			BCcCustomerPersonEO aCustomerPersonEO) {

		BCcSalutationEO salutationEO = aCustomerPersonEO.getSalutation();

		BCiKeyValueOTO<BCcDataId, String> salutationOTO = createLibraryItemOTO(salutationEO);

		aCustomerPersonInfoOTO.setCustomerPersonId(aCustomerPersonEO.getCustomerPersonId());
		aCustomerPersonInfoOTO.setSalutation(salutationOTO);
		aCustomerPersonInfoOTO.setTitle(aCustomerPersonEO.getTitle());
		aCustomerPersonInfoOTO.setFirstName(aCustomerPersonEO.getFirstName());
		aCustomerPersonInfoOTO.setLastName(aCustomerPersonEO.getLastName());
		aCustomerPersonInfoOTO.setStreet(aCustomerPersonEO.getStreet());
		aCustomerPersonInfoOTO.setStreetNumber(aCustomerPersonEO.getStreetNumber());
		aCustomerPersonInfoOTO.setCity(aCustomerPersonEO.getCity());
		aCustomerPersonInfoOTO.setZip(aCustomerPersonEO.getZip());
		aCustomerPersonInfoOTO.setBusinessPhone(aCustomerPersonEO.getBusinessPhone());
		aCustomerPersonInfoOTO.setPrivatePhone(aCustomerPersonEO.getPrivatePhone());
		aCustomerPersonInfoOTO.setMobile(aCustomerPersonEO.getMobile());
		aCustomerPersonInfoOTO.setFax(aCustomerPersonEO.getFax());
		aCustomerPersonInfoOTO.setEmail(aCustomerPersonEO.getEmail());
		aCustomerPersonInfoOTO.setNoEmailReason(aCustomerPersonEO.getNoEmailReason());
		aCustomerPersonInfoOTO.setEmailSupportType(aCustomerPersonEO.getEmailSupportType());
		aCustomerPersonInfoOTO.setBirthday(aCustomerPersonEO.getBirthday());
		aCustomerPersonInfoOTO.setJobName(aCustomerPersonEO.getJobName());
		aCustomerPersonInfoOTO.setIsMain(aCustomerPersonEO.isMain());
		aCustomerPersonInfoOTO.setIsDriver(aCustomerPersonEO.isDriver());
		aCustomerPersonInfoOTO.setIsActive(aCustomerPersonEO.isActive());

		return aCustomerPersonInfoOTO;
	}

	/**
	 * Fills {@link BCiCustomerPersonInfoOTO}
	 *
	 * @param aCustomerPersonInfoOTO TO to fill
	 * @param aCustomerEO Customer EO
	 * @param aIsMain Indicates whether the customer person is the main one
	 * @return Filled TO
	 */
	public BCigdCustomerPersonInfoOTO fillCustomerPersonInfoOTOForNewCustomerPerson(
			BCigdCustomerPersonInfoOTO aCustomerPersonInfoOTO,
			BCcCustomerEO aCustomerEO,
			boolean aIsMain) {

		aCustomerPersonInfoOTO.setCustomerPersonId(null);
		aCustomerPersonInfoOTO.setSalutation(null);
		aCustomerPersonInfoOTO.setTitle(null);
		aCustomerPersonInfoOTO.setFirstName(null);
		aCustomerPersonInfoOTO.setLastName(null);
		aCustomerPersonInfoOTO.setStreet(aCustomerEO == null ? null : aCustomerEO.getStreet());
		aCustomerPersonInfoOTO.setStreetNumber(aCustomerEO == null ? null : aCustomerEO.getStreetNumber());
		aCustomerPersonInfoOTO.setCity(aCustomerEO == null ? null : aCustomerEO.getCity());
		aCustomerPersonInfoOTO.setZip(aCustomerEO == null ? null : aCustomerEO.getZip());
		aCustomerPersonInfoOTO.setBusinessPhone(null);
		aCustomerPersonInfoOTO.setPrivatePhone(null);
		aCustomerPersonInfoOTO.setMobile(null);
		aCustomerPersonInfoOTO.setFax(null);
		aCustomerPersonInfoOTO.setEmail(null);
		aCustomerPersonInfoOTO.setNoEmailReason(BCnNoEmailReason.NO_EMAIL_EXISTS);
		aCustomerPersonInfoOTO.setEmailSupportType(null);
		aCustomerPersonInfoOTO.setBirthday(null);
		aCustomerPersonInfoOTO.setJobName(null);
		aCustomerPersonInfoOTO.setIsMain(aIsMain);
		aCustomerPersonInfoOTO.setIsDriver(false);
		aCustomerPersonInfoOTO.setIsActive(true);

		return aCustomerPersonInfoOTO;
	}

	/**
	 * Fills {@link BCiCustomerPersonDetailOTO}
	 *
	 * @param aCustomerPersonDetailOTO TO to fill
	 * @param aCustomerPersonEO Source data
	 * @param aConsentToPersonalDataProcessingOTO Consent to personal data processing
	 * @param aCustomerPersonInterestGroupList List of groups with customer person interests
	 * @param aOwnerInfo owner info
	 * @param aResponsiblePersonList List of responsible persons
	 * @param aIsCustomerPersonReferenced Indicates whether there is a reference to the customer
	 * 		person
	 * @param aIsWizard Indicates whether the data is for wizard or not
	 * @param aCustomerPersonCreationPermissionLevel Permission level
	 * @param aCustomerPersonModificationPermissionLevel Permission level
	 * @param aCustomerPersonDeletionPermissionLevel Permission level
	 * @param aIsActiveModificationPermissionLevel Permission level
	 * @param aIsMainModificationPermissionLevel Permission level
	 * @param aSecretaryCustomerPersonModificationPermissionLevel permission level
	 * @param aConsentModificationPermissionLevel Permission level
	 * @param aCustomerPersonBaseDataViewingPermissionLevel permission level
	 * @param aCustomerPersonInterestDataViewingPermissionLevel permission level
	 * @param aCustomerPersonCareDataViewingPermissionLevel permission level
	 * @param aCustomerPersonContactConsentDataViewingPermissionLevel permission level
	 * @param aAvailableEmailSupportTypeList The list of available email support types
	 * @param aFieldDescriptorList The list of the field descriptors
	 * @return Filled TO
	 */
	public BCigdCustomerPersonDetailOTO fillCustomerPersonDetailOTO(
			BCigdCustomerPersonDetailOTO aCustomerPersonDetailOTO,
			BCcCustomerPersonEO aCustomerPersonEO,
			BCiConsentToPersonalDataProcessingOTO aConsentToPersonalDataProcessingOTO,
			List<BCiCustomerPersonInterestGroupOTO> aCustomerPersonInterestGroupList,
			String aOwnerInfo,
			List<BCiUserKeyValueOTO> aResponsiblePersonList,
			boolean aIsCustomerPersonReferenced,
			boolean aIsWizard,
			BCnPermissionLevel aCustomerPersonCreationPermissionLevel,
			BCnPermissionLevel aCustomerPersonModificationPermissionLevel,
			BCnPermissionLevel aCustomerPersonDeletionPermissionLevel,
			BCnPermissionLevel aIsActiveModificationPermissionLevel,
			BCnPermissionLevel aIsMainModificationPermissionLevel,
			BCnPermissionLevel aSecretaryCustomerPersonModificationPermissionLevel,
			BCnPermissionLevel aConsentModificationPermissionLevel,
			BCnPermissionLevel aCustomerPersonBaseDataViewingPermissionLevel,
			BCnPermissionLevel aCustomerPersonInterestDataViewingPermissionLevel,
			BCnPermissionLevel aCustomerPersonCareDataViewingPermissionLevel,
			BCnPermissionLevel aCustomerPersonContactConsentDataViewingPermissionLevel,
			List<BCnEmailSupportType> aAvailableEmailSupportTypeList,
			List<BCiFieldDescriptorOTO> aFieldDescriptorList) {

		fillCustomerPersonInfoOTO(aCustomerPersonDetailOTO, aCustomerPersonEO);

		BCcCustomerPersonEO secretaryCustomerPersonEO = aCustomerPersonEO.getSecretaryCustomerPerson();
		BCiKeyValueOTO<BCcDataId, String> secretaryCustomerPersonOTO = null;
		if (secretaryCustomerPersonEO != null) {
			secretaryCustomerPersonOTO = fillKeyValueOTO(
					new BCcgdKeyValueOTO<>(),
					secretaryCustomerPersonEO.getCustomerPersonId(),
					BCsCommonUtils.resolveDisplayName(
							secretaryCustomerPersonEO.getFirstName(),
							secretaryCustomerPersonEO.getLastName()));
		}

		aCustomerPersonDetailOTO.setComment(aCustomerPersonEO.getComment());
		aCustomerPersonDetailOTO.setSecretaryCustomerPerson(secretaryCustomerPersonOTO);

		aCustomerPersonDetailOTO.setConsentToPersonalDataProcessing(aConsentToPersonalDataProcessingOTO);
		aCustomerPersonDetailOTO.setCustomerPersonInterestGroupList(aCustomerPersonInterestGroupList);

		aCustomerPersonDetailOTO.setOwnerInfo(aOwnerInfo);
		aCustomerPersonDetailOTO.setResponsiblePersonList(aResponsiblePersonList);

		aCustomerPersonDetailOTO.setIsCustomerPersonReferenced(aIsCustomerPersonReferenced);
		aCustomerPersonDetailOTO.setWizard(aIsWizard);

		aCustomerPersonDetailOTO.setChangeTimestamp(aCustomerPersonEO.getChangeTimestamp());

		aCustomerPersonDetailOTO.setCustomerPersonCreationPermissionLevel(aCustomerPersonCreationPermissionLevel);
		aCustomerPersonDetailOTO.setCustomerPersonModificationPermissionLevel(aCustomerPersonModificationPermissionLevel);
		aCustomerPersonDetailOTO.setCustomerPersonDeletionPermissionLevel(aCustomerPersonDeletionPermissionLevel);
		aCustomerPersonDetailOTO.setIsActiveModificationPermissionLevel(aIsActiveModificationPermissionLevel);
		aCustomerPersonDetailOTO.setIsMainModificationPermissionLevel(aIsMainModificationPermissionLevel);
		aCustomerPersonDetailOTO.setSecretaryCustomerPersonModificationPermissionLevel(aSecretaryCustomerPersonModificationPermissionLevel);
		aCustomerPersonDetailOTO.setConsentModificationPermissionLevel(aConsentModificationPermissionLevel);

		aCustomerPersonDetailOTO.setCustomerPersonBaseDataViewingPermissionLevel(aCustomerPersonBaseDataViewingPermissionLevel);
		aCustomerPersonDetailOTO.setCustomerPersonInterestDataViewingPermissionLevel(aCustomerPersonInterestDataViewingPermissionLevel);
		aCustomerPersonDetailOTO.setCustomerPersonCareDataViewingPermissionLevel(aCustomerPersonCareDataViewingPermissionLevel);
		aCustomerPersonDetailOTO.setCustomerPersonContactConsentDataViewingPermissionLevel(
				aCustomerPersonContactConsentDataViewingPermissionLevel);

		aCustomerPersonDetailOTO.setNewCustomerPerson(false);
		aCustomerPersonDetailOTO.setAvailableEmailSupportTypeList(aAvailableEmailSupportTypeList);
		aCustomerPersonDetailOTO.setFieldDescriptorList(aFieldDescriptorList);

		return aCustomerPersonDetailOTO;
	}

	/**
	 * Fills {@link BCiCustomerPersonDetailOTO}
	 *
	 * @param aCustomerPersonDetailOTO TO to fill
	 * @param aCustomerEO Customer EO
	 * @param aIsMain Indicates whether the customer person is the main one
	 * @param aIsWizard Indicates whether the data is for wizard or not
	 * @param aConsentToPersonalDataProcessingOTO Consent to personal data processing
	 * @param aCustomerPersonInterestGroupList List of groups with customer person interests
	 * @param aOwnerInfo owner info
	 * @param aResponsiblePersonList List of responsible persons
	 * @param aCustomerPersonCreationPermissionLevel customer person creation permission level
	 * @param aCustomerPersonModificationPermissionLevel Permission level
	 * @param aCustomerPersonDeletionPermissionLevel Permission level
	 * @param aIsActiveModificationPermissionLevel Permission level
	 * @param aIsMainModificationPermissionLevel Permission level
	 * @param aSecretaryCustomerPersonModificationPermissionLevel permission level
	 * @param aConsentModificationPermissionLevel Permission level
	 * @param aCustomerPersonBaseDataViewingPermissionLevel permission level
	 * @param aCustomerPersonInterestDataViewingPermissionLevel permission level
	 * @param aCustomerPersonCareDataViewingPermissionLevel permission level
	 * @param aCustomerPersonContactConsentDataViewingPermissionLevel permission level
	 * @param aAvailableEmailSupportTypeList The list of available email support types
	 * @param aFieldDescriptorList The list of field descriptors
	 * @return Filled TO
	 */
	public BCigdCustomerPersonDetailOTO fillCustomerPersonDetailOTOForNewCustomerPerson(
			BCigdCustomerPersonDetailOTO aCustomerPersonDetailOTO,
			BCcCustomerEO aCustomerEO,
			boolean aIsMain,
			boolean aIsWizard,
			BCiConsentToPersonalDataProcessingOTO aConsentToPersonalDataProcessingOTO,
			List<BCiCustomerPersonInterestGroupOTO> aCustomerPersonInterestGroupList,
			String aOwnerInfo,
			List<BCiUserKeyValueOTO> aResponsiblePersonList,
			BCnPermissionLevel aCustomerPersonCreationPermissionLevel,
			BCnPermissionLevel aCustomerPersonModificationPermissionLevel,
			BCnPermissionLevel aCustomerPersonDeletionPermissionLevel,
			BCnPermissionLevel aIsActiveModificationPermissionLevel,
			BCnPermissionLevel aIsMainModificationPermissionLevel,
			BCnPermissionLevel aSecretaryCustomerPersonModificationPermissionLevel,
			BCnPermissionLevel aConsentModificationPermissionLevel,
			BCnPermissionLevel aCustomerPersonBaseDataViewingPermissionLevel,
			BCnPermissionLevel aCustomerPersonInterestDataViewingPermissionLevel,
			BCnPermissionLevel aCustomerPersonCareDataViewingPermissionLevel,
			BCnPermissionLevel aCustomerPersonContactConsentDataViewingPermissionLevel,
			List<BCnEmailSupportType> aAvailableEmailSupportTypeList,
			List<BCiFieldDescriptorOTO> aFieldDescriptorList) {

		fillCustomerPersonInfoOTOForNewCustomerPerson(aCustomerPersonDetailOTO, aCustomerEO, aIsMain);

		aCustomerPersonDetailOTO.setComment(null);
		aCustomerPersonDetailOTO.setSecretaryCustomerPerson(null);
		aCustomerPersonDetailOTO.setConsentToPersonalDataProcessing(aConsentToPersonalDataProcessingOTO);
		aCustomerPersonDetailOTO.setCustomerPersonInterestGroupList(aCustomerPersonInterestGroupList);

		aCustomerPersonDetailOTO.setOwnerInfo(aOwnerInfo);
		aCustomerPersonDetailOTO.setResponsiblePersonList(aResponsiblePersonList);

		aCustomerPersonDetailOTO.setIsCustomerPersonReferenced(false);

		aCustomerPersonDetailOTO.setChangeTimestamp(null);

		aCustomerPersonDetailOTO.setCustomerPersonCreationPermissionLevel(aCustomerPersonCreationPermissionLevel);
		aCustomerPersonDetailOTO.setCustomerPersonModificationPermissionLevel(aCustomerPersonModificationPermissionLevel);
		aCustomerPersonDetailOTO.setCustomerPersonDeletionPermissionLevel(aCustomerPersonDeletionPermissionLevel);
		aCustomerPersonDetailOTO.setIsActiveModificationPermissionLevel(aIsActiveModificationPermissionLevel);
		aCustomerPersonDetailOTO.setIsMainModificationPermissionLevel(aIsMainModificationPermissionLevel);
		aCustomerPersonDetailOTO.setSecretaryCustomerPersonModificationPermissionLevel(aSecretaryCustomerPersonModificationPermissionLevel);
		aCustomerPersonDetailOTO.setConsentModificationPermissionLevel(aConsentModificationPermissionLevel);

		aCustomerPersonDetailOTO.setCustomerPersonBaseDataViewingPermissionLevel(aCustomerPersonBaseDataViewingPermissionLevel);
		aCustomerPersonDetailOTO.setCustomerPersonInterestDataViewingPermissionLevel(aCustomerPersonInterestDataViewingPermissionLevel);
		aCustomerPersonDetailOTO.setCustomerPersonCareDataViewingPermissionLevel(aCustomerPersonCareDataViewingPermissionLevel);
		aCustomerPersonDetailOTO.setCustomerPersonContactConsentDataViewingPermissionLevel(
				aCustomerPersonContactConsentDataViewingPermissionLevel);

		aCustomerPersonDetailOTO.setNewCustomerPerson(true);
		aCustomerPersonDetailOTO.setAvailableEmailSupportTypeList(aAvailableEmailSupportTypeList);
		aCustomerPersonDetailOTO.setFieldDescriptorList(aFieldDescriptorList);

		aCustomerPersonDetailOTO.setWizard(aIsWizard);

		return aCustomerPersonDetailOTO;
	}

	/**
	 * Fills {@link BCiConsentToPersonalDataProcessingOTO}
	 *
	 * @param aConsentToPersonalDataProcessingOTO TO to fill
	 * @param aConsentToPersonalDataProcessingEO Source data
	 * @return Filled TO
	 */
	public BCigdConsentToPersonalDataProcessingOTO fillConsentToPersonalDataProcessingOTO(
			BCigdConsentToPersonalDataProcessingOTO aConsentToPersonalDataProcessingOTO,
			BCcConsentToPersonalDataProcessingEO aConsentToPersonalDataProcessingEO) {

		aConsentToPersonalDataProcessingOTO.setIsPhoneNotAllowed(
				aConsentToPersonalDataProcessingEO == null || aConsentToPersonalDataProcessingEO.isPhoneNotAllowed());
		aConsentToPersonalDataProcessingOTO.setIsMobileNotAllowed(
				aConsentToPersonalDataProcessingEO == null || aConsentToPersonalDataProcessingEO.isMobileNotAllowed());
		aConsentToPersonalDataProcessingOTO.setIsEmailNotAllowed(
				aConsentToPersonalDataProcessingEO == null || aConsentToPersonalDataProcessingEO.isEmailNotAllowed());
		aConsentToPersonalDataProcessingOTO.setIsPostNotAllowed(
				aConsentToPersonalDataProcessingEO == null || aConsentToPersonalDataProcessingEO.isPostNotAllowed());
		aConsentToPersonalDataProcessingOTO.setIsMarketResearchNotAllowed(
				aConsentToPersonalDataProcessingEO == null || aConsentToPersonalDataProcessingEO.isMarketResearchNotAllowed());

		aConsentToPersonalDataProcessingOTO.setIsUndeliverableAddress(
				aConsentToPersonalDataProcessingEO != null && aConsentToPersonalDataProcessingEO.isUndeliverableAddress());
		aConsentToPersonalDataProcessingOTO.setIsIncorrectAddress(
				aConsentToPersonalDataProcessingEO != null && aConsentToPersonalDataProcessingEO.isIncorrectAddress());
		aConsentToPersonalDataProcessingOTO.setIsCustomerPersonDeceased(
				aConsentToPersonalDataProcessingEO != null && aConsentToPersonalDataProcessingEO.isCustomerPersonDeceased());

		return aConsentToPersonalDataProcessingOTO;
	}

	/**
	 * Fills {@link BCiCustomerPersonInterestGroupOTO}
	 *
	 * @param aCustomerPersonInterestGroupOTO TO to fill
	 * @param aCustomerInterestGroupEO Source data
	 * @param aCustomerPersonInterestList List of customer person interests
	 * @return Filled TO
	 */
	public BCigdCustomerPersonInterestGroupOTO fillCustomerPersonInterestGroupOTO(
			BCigdCustomerPersonInterestGroupOTO aCustomerPersonInterestGroupOTO,
			BCcCustomerInterestGroupEO aCustomerInterestGroupEO,
			List<BCiCustomerPersonInterestOTO> aCustomerPersonInterestList) {

		aCustomerPersonInterestGroupOTO.setGroupName(aCustomerInterestGroupEO.getCustomerInterestGroupName());
		aCustomerPersonInterestGroupOTO.setCustomerPersonInterestList(aCustomerPersonInterestList);

		return aCustomerPersonInterestGroupOTO;
	}

	/**
	 * Fills {@link BCiCustomerPersonInterestOTO}
	 *
	 * @param aCustomerPersonInterestOTO TO to fill
	 * @param aCustomerInterestEO Source data
	 * @param aSelected Indicates whether the option is selected for the customer person
	 * @return Filled TO
	 */
	public BCigdCustomerPersonInterestOTO fillCustomerPersonInterestOTO(
			BCigdCustomerPersonInterestOTO aCustomerPersonInterestOTO,
			BCcCustomerInterestEO aCustomerInterestEO,
			boolean aSelected) {

		aCustomerPersonInterestOTO.setCustomerPersonInterestId(aCustomerInterestEO.getCustomerInterestId());
		aCustomerPersonInterestOTO.setInterestName(aCustomerInterestEO.getCustomerInterestName());
		aCustomerPersonInterestOTO.setSelected(aSelected);

		return aCustomerPersonInterestOTO;
	}

	/**
	 * Fills {@link BCigdCustomerPersonInvalidationOTO}
	 *
	 * @param aCustomerPersonInvalidationOTO OTO to fill
	 * @param aDeleted id deleted?
	 * @param aMessageOTO message OTO
	 * @return filled OTO
	 */
	public BCiCustomerPersonInvalidationOTO fillCustomerPersonInvalidationOTO(
			BCigdCustomerPersonInvalidationOTO aCustomerPersonInvalidationOTO,
			boolean aDeleted,
			BCiMessageOTO aMessageOTO) {

		aCustomerPersonInvalidationOTO.setDeleted(aDeleted);
		aCustomerPersonInvalidationOTO.setMessageOTO(aMessageOTO);
		return aCustomerPersonInvalidationOTO;
	}

	/**
	 * Fills {@link BCiEmailSupportEmailDataOTO}
	 *
	 * @param aEmailDataOTO OTO to fill
	 * @param aCustomerPersonEO customer person EO
	 * @param aSessionUser session user
	 * @param aCurrentTimeMillis [optional] current time milliseconds
	 * @return filled OTTO
	 */
	public BCigdEmailSupportEmailDataOTO fillEmailSupportEmailDataOTO(
			BCigdEmailSupportEmailDataOTO aEmailDataOTO,
			BCcCustomerPersonEO aCustomerPersonEO,
			BCiSessionUser aSessionUser,
			Long aCurrentTimeMillis) {

		return fillEmailSupportEmailDataOTO(
				aEmailDataOTO,
				aSessionUser.getUserId(),
				aSessionUser.getCurrentUserRole(),
				BCnEmailSupportLinkDataType.CUSTOMER_PERSON,
				aCustomerPersonEO.getCustomerPersonId(),
				aCustomerPersonEO.getEmail(),
				BCsCommonUtils.resolveDisplayName(aCustomerPersonEO.getFirstName(), aCustomerPersonEO.getLastName()),
				BCsCommonUtils.resolveStreetAndNumber(aCustomerPersonEO.getStreet(), aCustomerPersonEO.getStreetNumber()),
				BCsCommonUtils.resolveZipAndCity(aCustomerPersonEO.getZip(), aCustomerPersonEO.getCity()),
				aCurrentTimeMillis);
	}

	/**
	 * Fills {@link BCiEmailSupportEmailDataOTO}
	 *
	 * @param aEmailDataOTO OTO to fill
	 * @param aCustomerPersonOptInEmailEO customer person opt-in EO
	 * @param aSessionUser session user
	 * @return filled OTTO
	 */
	public BCigdEmailSupportEmailDataOTO fillEmailSupportEmailDataOTO(
			BCigdEmailSupportEmailDataOTO aEmailDataOTO,
			BCcCustomerPersonOptInEmailEO aCustomerPersonOptInEmailEO,
			BCiSessionUser aSessionUser) {

		BCcCustomerPersonEO customerPersonEO = aCustomerPersonOptInEmailEO.getCustomerPerson();
		return fillEmailSupportEmailDataOTO(
				aEmailDataOTO,
				aSessionUser.getUserId(),
				aSessionUser.getCurrentUserRole(),
				BCnEmailSupportLinkDataType.CUSTOMER_PERSON,
				customerPersonEO.getCustomerPersonId(),
				customerPersonEO.getEmail(),
				BCsCommonUtils.resolveDisplayName(customerPersonEO.getFirstName(), customerPersonEO.getLastName()),
				BCsCommonUtils.resolveStreetAndNumber(customerPersonEO.getStreet(), customerPersonEO.getStreetNumber()),
				BCsCommonUtils.resolveZipAndCity(customerPersonEO.getZip(), customerPersonEO.getCity()),
				aCustomerPersonOptInEmailEO.getSentAt().getTime());
	}

	private BCigdEmailSupportEmailDataOTO fillEmailSupportEmailDataOTO(
			BCigdEmailSupportEmailDataOTO aEmailDataOTO,
			BCcDataId aUserId,
			BCnUserRole aUserRole,
			BCnEmailSupportLinkDataType aLinkDataType,
			BCcDataId aDataId,
			String aEmail,
			String aRecipientName,
			String aStreetAndNumber,
			String aZipAndCity,
			Long aMillis) {

		long millis = aMillis == null ? System.currentTimeMillis() : aMillis;

		aEmailDataOTO.setTo(aEmail);
		aEmailDataOTO.setCc(null);
		aEmailDataOTO.setFrom(null);
		aEmailDataOTO.setSentAt(new Date(millis));
		/* HPTASK simon.kohout 19.08.2020 14:51 we might have to change email logic - the mandant should no longer be relevant.... */
		aEmailDataOTO.setMandant(BCnMandant.PEUGEOT);
		aEmailDataOTO.setUserId(aUserId);
		aEmailDataOTO.setUserRole(aUserRole);
		aEmailDataOTO.setLinkDataType(aLinkDataType);
		aEmailDataOTO.setEntityDataId(aDataId);
		aEmailDataOTO.setSentByUserId(aUserId);
		aEmailDataOTO.setRecipientName(aRecipientName);
		aEmailDataOTO.setStreetAndNumber(aStreetAndNumber);
		aEmailDataOTO.setZipAndCity(aZipAndCity);

		return aEmailDataOTO;
	}

	/**
	 * Fills {@link BCiCustomerDocumentItemOTO}
	 *
	 * @param aCustomerDocumentBrowseViewOTO TO to fill
	 * @param aCustomerDocumentItemList Browse data for the "data" document
	 * @param aCustomerDocumentCount total count
	 * @param aCustomerDocumentCreationPermissionLevel Document creation permission level
	 * @param aCustomerDocumentListExportPermissionLevel Document list export permission level
	 * @return Filled TO
	 */
	public BCigdCustomerDocumentBrowseViewOTO fillCustomerDocumentBrowseViewOTO(
			BCigdCustomerDocumentBrowseViewOTO aCustomerDocumentBrowseViewOTO,
			List<BCiCustomerDocumentItemOTO> aCustomerDocumentItemList,
			Long aCustomerDocumentCount, BCnPermissionLevel aCustomerDocumentCreationPermissionLevel,
			BCnPermissionLevel aCustomerDocumentListExportPermissionLevel) {

		documentTOHelper.fillDataDocumentBrowseViewOTO(
				aCustomerDocumentBrowseViewOTO,
				aCustomerDocumentItemList,
				aCustomerDocumentCount,
				aCustomerDocumentCreationPermissionLevel,
				aCustomerDocumentListExportPermissionLevel);

		return aCustomerDocumentBrowseViewOTO;
	}

	/**
	 * Fills {@link BCiCustomerDocumentDetailOTO}
	 *
	 * @param aCustomerDocumentDetailOTO TO to fill
	 * @param aCustomerDocumentEO Data document EO
	 * @param aCustomerDocumentModificationPermissionLevel Permission level
	 * @param aCustomerDocumentDeletionPermissionLevel Permission level
	 * @param aCustomerDocumentInternalityModificationPermissionLevel Permission level
	 * @return Filled TO
	 */
	public BCigdCustomerDocumentDetailOTO fillCustomerDocumentDetailOTO(
			BCigdCustomerDocumentDetailOTO aCustomerDocumentDetailOTO,
			BCcCustomerDocumentEO aCustomerDocumentEO,
			BCnPermissionLevel aCustomerDocumentModificationPermissionLevel,
			BCnPermissionLevel aCustomerDocumentDeletionPermissionLevel,
			BCnPermissionLevel aCustomerDocumentInternalityModificationPermissionLevel) {

		documentTOHelper.fillDataDocumentDetailOTO(
				aCustomerDocumentDetailOTO,
				aCustomerDocumentEO,
				aCustomerDocumentModificationPermissionLevel,
				aCustomerDocumentDeletionPermissionLevel);

		aCustomerDocumentDetailOTO.setIsInternal(aCustomerDocumentEO.isInternal());
		aCustomerDocumentDetailOTO.setCustomerDocumentInternalityModificationPermissionLevel(
				aCustomerDocumentInternalityModificationPermissionLevel);

		return aCustomerDocumentDetailOTO;
	}

	/**
	 * Fills {@link BCiCustomerDocumentDetailOTO}
	 *
	 * @param aCustomerDocumentDetailOTO TO to fill
	 * @param aCustomerDocumentModificationPermissionLevel Permission level
	 * @param aCustomerDocumentDeletionPermissionLevel Permission level
	 * @param aCustomerDocumentInternalityModificationPermissionLevel Permission level
	 * @return Filled TO
	 */
	public BCigdCustomerDocumentDetailOTO fillCustomerDocumentDetailOTOForNewCustomerDocument(
			BCigdCustomerDocumentDetailOTO aCustomerDocumentDetailOTO,
			BCnPermissionLevel aCustomerDocumentModificationPermissionLevel,
			BCnPermissionLevel aCustomerDocumentDeletionPermissionLevel,
			BCnPermissionLevel aCustomerDocumentInternalityModificationPermissionLevel) {

		documentTOHelper.fillDataDocumentDetailOTOForNewDataDocument(
				aCustomerDocumentDetailOTO,
				aCustomerDocumentModificationPermissionLevel,
				aCustomerDocumentDeletionPermissionLevel);

		aCustomerDocumentDetailOTO.setIsInternal(false);
		aCustomerDocumentDetailOTO.setCustomerDocumentInternalityModificationPermissionLevel(
				aCustomerDocumentInternalityModificationPermissionLevel);

		return aCustomerDocumentDetailOTO;
	}

	/**
	 * Fills {@link BCiCustomerRrdiNumberRelationBrowseViewOTO}
	 *
	 * @param aCustomerRrdiNumberRelationBrowseViewOTO TO to fill
	 * @param aCustomerRrdiNumberRelationItemList data
	 * @param aCustomerRrdiNumberRelationCount total count
	 * @param aCustomerRrdiNumberRelationCreationPermissionLevel permission level
	 * @param aCustomerRrdiNumberRelationListExportPermissionLevel permission level
	 * @return Filled TO
	 */
	public BCigdCustomerRrdiNumberRelationBrowseViewOTO fillCustomerRrdiNumberRelationBrowseViewOTO(
			BCigdCustomerRrdiNumberRelationBrowseViewOTO aCustomerRrdiNumberRelationBrowseViewOTO,
			List<BCiCustomerRrdiNumberRelationItemOTO> aCustomerRrdiNumberRelationItemList,
			Long aCustomerRrdiNumberRelationCount,
			BCnPermissionLevel aCustomerRrdiNumberRelationCreationPermissionLevel,
			BCnPermissionLevel aCustomerRrdiNumberRelationListExportPermissionLevel) {

		fillBaseDataList(aCustomerRrdiNumberRelationBrowseViewOTO, aCustomerRrdiNumberRelationItemList, aCustomerRrdiNumberRelationCount);

		aCustomerRrdiNumberRelationBrowseViewOTO.setCustomerRrdiNumberRelationCreationPermissionLevel(
				aCustomerRrdiNumberRelationCreationPermissionLevel);
		aCustomerRrdiNumberRelationBrowseViewOTO.setCustomerRrdiNumberRelationListExportPermissionLevel(
				aCustomerRrdiNumberRelationListExportPermissionLevel);

		return aCustomerRrdiNumberRelationBrowseViewOTO;
	}

	/**
	 * Fills {@link BCiCustomerRrdiNumberRelationDetailOTO}
	 *
	 * @param aCustomerRrdiNumberRelationDetailOTO TO to fill
	 * @param aCustomerRrdiNumberEO customer rrdi number EO
	 * @param aArcadActorEO arcad actor EO
	 * @param aIsRrdiNumberShared is rrdi number shared
	 * @param aMarketFieldPermissionLevel market field permission level
	 * @param aMandantFieldPermissionLevel mandant field permission level
	 * @param aViewLinkedCustomerPermissionLevel the permission level for showing the linked customer
	 * @param aViewSharedCustomerRrdiNumberWarningPermissionLevel the permission level for showing a warning
	 * @param aCustomerRrdiNumberRelationDeactivationPermissionLevel customer rrdi number relation deactivation permission level
	 * @return filled TO
	 */
	public BCigdCustomerRrdiNumberRelationDetailOTO fillCustomerRrdiNumberRelationDetailOTO(
			BCigdCustomerRrdiNumberRelationDetailOTO aCustomerRrdiNumberRelationDetailOTO,
			BCcCustomerRrdiNumberEO aCustomerRrdiNumberEO,
			BCcArcadActorEO aArcadActorEO,
			boolean aIsRrdiNumberShared,
			BCnPermissionLevel aMarketFieldPermissionLevel,
			BCnPermissionLevel aMandantFieldPermissionLevel,
			BCnPermissionLevel aViewLinkedCustomerPermissionLevel,
			BCnPermissionLevel aViewSharedCustomerRrdiNumberWarningPermissionLevel,
			BCnPermissionLevel aCustomerRrdiNumberRelationDeactivationPermissionLevel) {

		fillMarketMandantContextAwareOTO(
				aCustomerRrdiNumberRelationDetailOTO,
				aCustomerRrdiNumberEO.getMarket(),
				aCustomerRrdiNumberEO.getMandant(),
				aMarketFieldPermissionLevel,
				aMandantFieldPermissionLevel);

		fillCustomerRrdiNumberRelationDetailOTO(aCustomerRrdiNumberRelationDetailOTO, aArcadActorEO);

		BCcCustomerEO customerEO = aCustomerRrdiNumberEO.getCustomer();

		aCustomerRrdiNumberRelationDetailOTO.setCustomerRrdiNumberId(aCustomerRrdiNumberEO.getCustomerRrdiNumberId());
		aCustomerRrdiNumberRelationDetailOTO.setCustomerId(customerEO.getCustomerId());
		aCustomerRrdiNumberRelationDetailOTO.setRrdiNumber(aCustomerRrdiNumberEO.getRrdiNumber());
		aCustomerRrdiNumberRelationDetailOTO.setActive(aCustomerRrdiNumberEO.isActive());
		aCustomerRrdiNumberRelationDetailOTO.setCreatedAt(aCustomerRrdiNumberEO.getCreatedAt());

		aCustomerRrdiNumberRelationDetailOTO.setLinkedCustomerId(null);
		aCustomerRrdiNumberRelationDetailOTO.setMessage(null);
		aCustomerRrdiNumberRelationDetailOTO.setRrdiNumberShared(aIsRrdiNumberShared);
		aCustomerRrdiNumberRelationDetailOTO.setChangeTimestamp(aCustomerRrdiNumberEO.getChangeTimestamp());

		aCustomerRrdiNumberRelationDetailOTO.setViewLinkedCustomerPermissionLevel(aViewLinkedCustomerPermissionLevel);
		aCustomerRrdiNumberRelationDetailOTO.setViewSharedCustomerRrdiNumberWarningPermissionLevel(
				aViewSharedCustomerRrdiNumberWarningPermissionLevel);
		aCustomerRrdiNumberRelationDetailOTO.setCustomerRrdiNumberRelationDeactivationPermissionLevel(
				aCustomerRrdiNumberRelationDeactivationPermissionLevel);

		return aCustomerRrdiNumberRelationDetailOTO;
	}

	/**
	 * Fills {@link BCiCustomerRrdiNumberRelationDetailOTO}
	 *
	 * @param aCustomerRrdiNumberRelationDetailOTO TO to fill
	 * @param aCustomerEO linked customer
	 * @param aMandantEO mandant EO
	 * @param aArcadActorEO arcad actor EO
	 * @param aRrdiNumber RRDI number
	 * @param aLinkedCustomerId the identifier of the linked customer
	 * @param aMessage a warning message
	 * @param aIsRrdiNumberShared is rrdi number shared
	 * @param aMarketFieldPermissionLevel market field permission level
	 * @param aMandantFieldPermissionLevel mandant field permission level
	 * @param aViewLinkedCustomerPermissionLevel view linked customer permission level
	 * @param aViewSharedCustomerRrdiNumberWarningPermissionLevel the permission level for showing a warning
	 * @param aCustomerRrdiNumberRelationDeactivationPermissionLevel customer rrdi number relation deactivation permission level
	 * @return filled TO
	 */
	public BCigdCustomerRrdiNumberRelationDetailOTO fillCustomerRrdiNumberRelationDetailOTOForNewRelation(
			BCigdCustomerRrdiNumberRelationDetailOTO aCustomerRrdiNumberRelationDetailOTO,
			BCcCustomerEO aCustomerEO,
			BCcMandantEO aMandantEO,
			BCcArcadActorEO aArcadActorEO,
			String aRrdiNumber,
			BCcDataId aLinkedCustomerId,
			String aMessage,
			boolean aIsRrdiNumberShared,
			BCnPermissionLevel aMarketFieldPermissionLevel,
			BCnPermissionLevel aMandantFieldPermissionLevel,
			BCnPermissionLevel aViewLinkedCustomerPermissionLevel,
			BCnPermissionLevel aViewSharedCustomerRrdiNumberWarningPermissionLevel,
			BCnPermissionLevel aCustomerRrdiNumberRelationDeactivationPermissionLevel) {

		fillMarketMandantContextAwareOTO(
				aCustomerRrdiNumberRelationDetailOTO,
				aCustomerEO.getMarket(),
				aMandantEO,
				aMarketFieldPermissionLevel,
				aMandantFieldPermissionLevel);

		fillCustomerRrdiNumberRelationDetailOTO(aCustomerRrdiNumberRelationDetailOTO, aArcadActorEO);

		aCustomerRrdiNumberRelationDetailOTO.setCustomerRrdiNumberId(null);
		aCustomerRrdiNumberRelationDetailOTO.setCustomerId(aCustomerEO.getCustomerId());
		aCustomerRrdiNumberRelationDetailOTO.setRrdiNumber(aRrdiNumber);
		aCustomerRrdiNumberRelationDetailOTO.setActive(true);
		aCustomerRrdiNumberRelationDetailOTO.setCreatedAt(BCsDateTimeUtils.createCurrentDate());

		aCustomerRrdiNumberRelationDetailOTO.setLinkedCustomerId(aLinkedCustomerId);
		aCustomerRrdiNumberRelationDetailOTO.setMessage(aMessage);
		aCustomerRrdiNumberRelationDetailOTO.setRrdiNumberShared(aIsRrdiNumberShared);
		aCustomerRrdiNumberRelationDetailOTO.setChangeTimestamp(null);

		aCustomerRrdiNumberRelationDetailOTO.setViewLinkedCustomerPermissionLevel(aViewLinkedCustomerPermissionLevel);
		aCustomerRrdiNumberRelationDetailOTO.setViewSharedCustomerRrdiNumberWarningPermissionLevel(
				aViewSharedCustomerRrdiNumberWarningPermissionLevel);
		aCustomerRrdiNumberRelationDetailOTO.setCustomerRrdiNumberRelationDeactivationPermissionLevel(
				aCustomerRrdiNumberRelationDeactivationPermissionLevel);

		return aCustomerRrdiNumberRelationDetailOTO;
	}

	private void fillCustomerRrdiNumberRelationDetailOTO(
			BCigdCustomerRrdiNumberRelationDetailOTO aCustomerRrdiNumberRelationDetailOTO,
			BCcArcadActorEO aArcadActorEO) {

		aCustomerRrdiNumberRelationDetailOTO.setFiscalCode(aArcadActorEO == null ? null : aArcadActorEO.getCodeFiscal());
		aCustomerRrdiNumberRelationDetailOTO.setCommercialName(aArcadActorEO == null ? null : aArcadActorEO.getNomCommercial());
		aCustomerRrdiNumberRelationDetailOTO.setShortName(aArcadActorEO == null ? null : aArcadActorEO.getMotDirecteur());
		aCustomerRrdiNumberRelationDetailOTO.setStreet(aArcadActorEO == null ? null : aArcadActorEO.getRuePrinc());
		aCustomerRrdiNumberRelationDetailOTO.setCity(aArcadActorEO == null ? null : aArcadActorEO.getVillePrinc());
		aCustomerRrdiNumberRelationDetailOTO.setZip(aArcadActorEO == null ? null : aArcadActorEO.getCodePostalPrinc());
		aCustomerRrdiNumberRelationDetailOTO.setRrdiTerminatedAt(aArcadActorEO == null ? null : aArcadActorEO.getDateRes());
	}

	/**
	 * Fills {@link BCiCustomerRrdiNumberKeyValueOTO}
	 *
	 * @param aCustomerRrdiNumberKeyValueOTO TO to fill
	 * @param aKey key
	 * @param aValue value
	 * @param aRrdiNumberUsed is rrdi number used
	 * @return filled TO
	 */
	public BCigdCustomerRrdiNumberKeyValueOTO fillCustomerRrdiNumberKeyValueOTO(
			BCigdCustomerRrdiNumberKeyValueOTO aCustomerRrdiNumberKeyValueOTO,
			String aKey,
			String aValue,
			boolean aRrdiNumberUsed) {
		fillKeyValueOTO(aCustomerRrdiNumberKeyValueOTO, aKey, aValue);

		aCustomerRrdiNumberKeyValueOTO.setRrdiNumberUsed(aRrdiNumberUsed);

		return aCustomerRrdiNumberKeyValueOTO;
	}

	/**
	 * Fills {@link BCiCustomerReportDataOTO}
	 *
	 * @param aCustomerReportDataOTO TO to fill
	 * @param aTemplateMarketEO template market
	 * @param aLanguageEO language
	 * @param aCustomerEO leaser customer
	 * @param aOwnerUserEO owner user
	 * @param aReportFormattingLocale report formatting locale
	 * @param aCurrentDate current date
	 * @param aContainsCustomerSubsidiaries contains customer subsidiaries
	 * @param aContainsProtocols contains protocols
	 * @param aContainsBenefit contains benefit
	 * @param aContainsBonuses contains bonuses
	 * @param aProtocolFilterValidSince protocol filter valid since
	 * @param aProtocolFilterValidUntil protocol filter valid until
	 * @param aIsValidityPeriodFilterUsedForCarModels is validity period filter used foer car models
	 * @param aCustomerPersonList customer person list
	 * @param aCustomerDvlaCodeList customer dvla code list
	 * @param aCustomerProtocolList customer protocol list
	 * @return Filled TO
	 */
	public BCigdCustomerReportDataOTO fillCustomerReportDataOTO(
			BCigdCustomerReportDataOTO aCustomerReportDataOTO,
			BCcMarketEO aTemplateMarketEO,
			BCcLanguageEO aLanguageEO,
			BCcCustomerEO aCustomerEO,
			BCcUserEO aOwnerUserEO,
			Locale aReportFormattingLocale,
			String aCurrentDate,
			Boolean aContainsCustomerSubsidiaries,
			Boolean aContainsProtocols,
			Boolean aContainsBenefit,
			Boolean aContainsBonuses,
			Date aProtocolFilterValidSince,
			Date aProtocolFilterValidUntil,
			Boolean aIsValidityPeriodFilterUsedForCarModels,
			List<BCiCustomerPersonReportItemOTO> aCustomerPersonList,
			List<String> aCustomerDvlaCodeList,
			List<BCiCustomerProtocolReportItemOTO> aCustomerProtocolList) {

		BCcMarketEO marketEO = aCustomerEO.getMarket();
		fillCommonLocalizedReportDataOTO(aCustomerReportDataOTO, aTemplateMarketEO, marketEO, aLanguageEO);

		BCcCustomerPersonEO mainCustomerPersonEO = aCustomerEO.getMainCustomerPerson();

		aCustomerReportDataOTO.setCustomerLegalName(aCustomerEO.getCustomerLegalName());
		aCustomerReportDataOTO.setCustomerNationalIdent(aCustomerEO.getCustomerNationalIdent());
		aCustomerReportDataOTO.setStreet(aCustomerEO.getStreet());
		aCustomerReportDataOTO.setStreetNumber(aCustomerEO.getStreetNumber());
		aCustomerReportDataOTO.setZip(aCustomerEO.getZip());
		aCustomerReportDataOTO.setCity(aCustomerEO.getCity());
		aCustomerReportDataOTO.setCountry(aCustomerEO.getCountry() == null ? null : aCustomerEO.getCountry().getCountryName());
		aCustomerReportDataOTO.setCustomerAddress1(aCustomerEO.getCustomerAddress1());
		aCustomerReportDataOTO.setCustomerAddress2(aCustomerEO.getCustomerAddress2());
		aCustomerReportDataOTO.setPhone(aCustomerEO.getPhone());
		aCustomerReportDataOTO.setWww(aCustomerEO.getWww());
		aCustomerReportDataOTO.setCurrentDate(aCurrentDate);

		String ownerUserName = aOwnerUserEO == null
				? StringUtils.EMPTY
				: BCsCommonUtils.resolveDisplayName(aOwnerUserEO.getFirstName(), aOwnerUserEO.getLastName(), null);

		aCustomerReportDataOTO.setMainCustomerPersonSalutation(getValueOrDefault(
				mainCustomerPersonEO,
				aCustomerPersonEO -> aCustomerPersonEO.getTitle() != null
						? aCustomerPersonEO.getTitle()
						: (aCustomerPersonEO.getSalutation() != null ? aCustomerPersonEO.getSalutation().getSalutationName() : StringUtils.EMPTY),
				StringUtils.EMPTY));
		aCustomerReportDataOTO.setMainCustomerPersonFirstName(getValueOrDefault(
				mainCustomerPersonEO,
				BCcCustomerPersonEO::getFirstName,
				StringUtils.EMPTY));
		aCustomerReportDataOTO.setMainCustomerPersonLastName(getValueOrDefault(
				mainCustomerPersonEO,
				BCcCustomerPersonEO::getLastName,
				StringUtils.EMPTY));
		aCustomerReportDataOTO.setMainCustomerPersonEmail(getValueOrDefault(
				mainCustomerPersonEO,
				BCcCustomerPersonEO::getEmail,
				StringUtils.EMPTY));
		aCustomerReportDataOTO.setMainCustomerPersonPhone(getValueOrDefault(
				mainCustomerPersonEO,
				BCcCustomerPersonEO::getBusinessPhone,
				StringUtils.EMPTY));
		aCustomerReportDataOTO.setMainCustomerPersonFax(getValueOrDefault(
				mainCustomerPersonEO,
				BCcCustomerPersonEO::getFax,
				StringUtils.EMPTY));
		aCustomerReportDataOTO.setMainCustomerPersonJobName(getValueOrDefault(
				mainCustomerPersonEO,
				BCcCustomerPersonEO::getJobName,
				StringUtils.EMPTY));
		aCustomerReportDataOTO.setOwnerUserName(ownerUserName);
		aCustomerReportDataOTO.setOwnerUserPhone(getValueOrDefault(
				aOwnerUserEO,
				BCcUserEO::getEffectivePhone,
				StringUtils.EMPTY));
		aCustomerReportDataOTO.setOwnerUserEmail(getValueOrDefault(
				aOwnerUserEO,
				BCcUserEO::getEffectiveEmail,
				StringUtils.EMPTY));
		aCustomerReportDataOTO.setContainsCustomerSubsidiaries(aContainsCustomerSubsidiaries);
		aCustomerReportDataOTO.setContainsProtocols(aContainsProtocols);
		aCustomerReportDataOTO.setContainsBenefit(aContainsBenefit);
		aCustomerReportDataOTO.setContainsBonuses(aContainsBonuses);
		aCustomerReportDataOTO.setProtocolFilterValidSinceValue(aProtocolFilterValidSince == null ? null
				: BCsCommonUtils.formatShortDate(aProtocolFilterValidSince, BCsLocaleContextHolder.getTimeZone(), aReportFormattingLocale));
		aCustomerReportDataOTO.setProtocolFilterValidUntilValue(aProtocolFilterValidUntil == null ? null
				: BCsCommonUtils.formatShortDate(aProtocolFilterValidUntil, BCsLocaleContextHolder.getTimeZone(), aReportFormattingLocale));
		aCustomerReportDataOTO.setIsValidityPeriodFilterUsedForCarModels(aIsValidityPeriodFilterUsedForCarModels);
		aCustomerReportDataOTO.setCustomerPersonList(aCustomerPersonList);
		aCustomerReportDataOTO.setCustomerDvlaCodeList(aCustomerDvlaCodeList);
		aCustomerReportDataOTO.setCustomerProtocolList(aCustomerProtocolList);

		return aCustomerReportDataOTO;
	}

	/**
	 * Fills {@link BCiCustomerPersonReportItemOTO}
	 *
	 * @param aCustomerPersonReportItemOTO TO to fill
	 * @param aCustomerPersonEO customer person EO
	 * @return Filled TO
	 */
	public BCigdCustomerPersonReportItemOTO fillCustomerPersonReportItemOTO(
			BCigdCustomerPersonReportItemOTO aCustomerPersonReportItemOTO,
			BCcCustomerPersonEO aCustomerPersonEO) {

		aCustomerPersonReportItemOTO.setSalutation(aCustomerPersonEO.getTitle() != null
				? aCustomerPersonEO.getTitle()
				: (aCustomerPersonEO.getSalutation() != null ? aCustomerPersonEO.getSalutation().getSalutationName() : ""));
		aCustomerPersonReportItemOTO.setFirstName(aCustomerPersonEO.getFirstName());
		aCustomerPersonReportItemOTO.setLastName(aCustomerPersonEO.getLastName());
		aCustomerPersonReportItemOTO.setEmail(aCustomerPersonEO.getEmail());
		aCustomerPersonReportItemOTO.setPhone(aCustomerPersonEO.getBusinessPhone());
		aCustomerPersonReportItemOTO.setFax(aCustomerPersonEO.getFax());
		aCustomerPersonReportItemOTO.setJobName(aCustomerPersonEO.getJobName());

		return aCustomerPersonReportItemOTO;
	}

	/**
	 * Fills {@link BCiCustomerProtocolReportItemOTO}
	 *
	 * @param aCustomerProtocolReportItemOTO TO to fill
	 * @param aProtocolEO protocol EO
	 * @param aReportLocale the report locale
	 * @param aReportFormattingLocale the report formatting locale
	 * @return Filled TO
	 */
	public BCigdCustomerProtocolReportItemOTO fillCustomerProtocolReportItemOTO(
			BCigdCustomerProtocolReportItemOTO aCustomerProtocolReportItemOTO,
			BCcProtocolEO aProtocolEO,
			Locale aReportLocale,
			Locale aReportFormattingLocale) {

		String promoCodes = aProtocolEO.getProtocolPromoCodeCollection().stream()
				.map(BCcProtocolPromoCodeEO::getPromoCode)
				.map(BCcPromoCodeEO::getPromoCode)
				.sorted()
				.collect(Collectors.joining(", "));

		BCcProtocolTypeEO protocolTypeEO = aProtocolEO.getProtocolBaseCondition().getProtocolType();
		BCnProtocolLevel protocolLevel = protocolTypeEO.getProtocolLevel();
		BCnProtocolSalesType protocolSalesType = protocolTypeEO.getProtocolSalesType();

		BCnMandant mandant = aProtocolEO.getMandant().getMandant();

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
		aCustomerProtocolReportItemOTO.setMandantName(BCsLocalizator.getText(mandant.getLocalizationKey(), aReportLocale));
		aCustomerProtocolReportItemOTO.setProtocolCode(aProtocolEO.getProtocolCode());
		aCustomerProtocolReportItemOTO.setPromoCode(promoCodes);
		aCustomerProtocolReportItemOTO.setProtocolLevel(BCsLocalizator.getText(protocolLevel.getLocalizationKey(), aReportLocale));
		aCustomerProtocolReportItemOTO.setProtocolSalesType(BCsLocalizator.getText(protocolSalesType.getLocalizationKey(), aReportLocale));
		aCustomerProtocolReportItemOTO.setValidSinceValue(BCsCommonUtils.formatShortDate(
				aProtocolEO.getValidSince(),
				BCsLocaleContextHolder.getTimeZone(),
				aReportFormattingLocale));
		aCustomerProtocolReportItemOTO.setValidUntilValue(BCsCommonUtils.formatShortDate(
				aProtocolEO.getValidUntil(),
				BCsLocaleContextHolder.getTimeZone(),
				aReportFormattingLocale));
		aCustomerProtocolReportItemOTO.setBackColor(backColor);
		aCustomerProtocolReportItemOTO.setForeColor(foreColor);

		return aCustomerProtocolReportItemOTO;
	}

	/**
	 * Fills {@link BCiCustomerSubsidiaryReportItemOTO}
	 *
	 * @param aCustomerSubsidiaryReportItemOTO TO to fill
	 * @param aCustomerRelationEO customer relation EO
	 * @param aReportFormattingLocale the report formatting locale
	 * @return Filled TO
	 */
	public BCigdCustomerSubsidiaryReportItemOTO fillCustomerSubsidiaryReportItemOTO(
			BCigdCustomerSubsidiaryReportItemOTO aCustomerSubsidiaryReportItemOTO,
			BCcCustomerRelationEO aCustomerRelationEO,
			Locale aReportFormattingLocale) {

		BCcCustomerEO customerEO = aCustomerRelationEO.getSlaveCustomer();

		aCustomerSubsidiaryReportItemOTO.setCustomerLegalName(customerEO.getCustomerLegalName());
		aCustomerSubsidiaryReportItemOTO.setCustomerNationalIdent(customerEO.getCustomerNationalIdent());
		aCustomerSubsidiaryReportItemOTO.setZip(customerEO.getZip());
		aCustomerSubsidiaryReportItemOTO.setStreet(customerEO.getStreet());
		aCustomerSubsidiaryReportItemOTO.setStreetNumber(customerEO.getStreetNumber());
		aCustomerSubsidiaryReportItemOTO.setCity(customerEO.getCity());
		aCustomerSubsidiaryReportItemOTO.setCustomerRelationValidSince(BCsCommonUtils.formatShortDate(
				aCustomerRelationEO.getValidSince(),
				BCsLocaleContextHolder.getTimeZone(),
				aReportFormattingLocale));

		return aCustomerSubsidiaryReportItemOTO;
	}

	/**
	 * Fills {@link BCiCustomerSubsidiaryReportItemOTO}
	 *
	 * @param aCustomerSubsidiaryReportItemOTO TO to fill
	 * @param aProtocolCustomerSubsidiaryAccessEO protocol subsidiary access
	 * @return filled TO
	 */
	public BCigdCustomerSubsidiaryReportItemOTO fillCustomerSubsidiaryReportItemOTO(
			BCigdCustomerSubsidiaryReportItemOTO aCustomerSubsidiaryReportItemOTO,
			BCcProtocolCustomerSubsidiaryAccessEO aProtocolCustomerSubsidiaryAccessEO) {

		BCcCustomerEO customerEO = aProtocolCustomerSubsidiaryAccessEO.getCustomer();

		aCustomerSubsidiaryReportItemOTO.setCustomerLegalName(customerEO.getCustomerLegalName());
		aCustomerSubsidiaryReportItemOTO.setCustomerNationalIdent(customerEO.getCustomerNationalIdent());
		aCustomerSubsidiaryReportItemOTO.setZip(customerEO.getZip());
		aCustomerSubsidiaryReportItemOTO.setStreet(customerEO.getStreet());
		aCustomerSubsidiaryReportItemOTO.setStreetNumber(customerEO.getStreetNumber());
		aCustomerSubsidiaryReportItemOTO.setCity(customerEO.getCity());
		aCustomerSubsidiaryReportItemOTO.setCustomerRelationValidSince(null);

		return aCustomerSubsidiaryReportItemOTO;
	}

	/**
	 * Fills {@link BCiCustomerSubsidiaryReportDataOTO}
	 *
	 * @param aCustomerSubsidiaryReportDataOTO TO to fill
	 * @param aTemplateMarketEO template market
	 * @param aLanguageEO language
	 * @param aCustomerEO customer EO
	 * @param aSubsidiaryList subsidiary list
	 * @return Filled TO
	 */
	public BCigdCustomerSubsidiaryReportDataOTO fillCustomerSubsidiaryReportDataOTO(
			BCigdCustomerSubsidiaryReportDataOTO aCustomerSubsidiaryReportDataOTO,
			BCcMarketEO aTemplateMarketEO,
			BCcLanguageEO aLanguageEO,
			BCcCustomerEO aCustomerEO,
			List<BCiCustomerSubsidiaryReportItemOTO> aSubsidiaryList) {

		BCcMarketEO marketEO = aCustomerEO.getMarket();
		fillCommonLocalizedReportDataOTO(aCustomerSubsidiaryReportDataOTO, aTemplateMarketEO, marketEO, aLanguageEO);

		aCustomerSubsidiaryReportDataOTO.setCustomerLegalName(aCustomerEO.getCustomerLegalName());
		aCustomerSubsidiaryReportDataOTO.setCustomerNationalIdent(aCustomerEO.getCustomerNationalIdent());
		aCustomerSubsidiaryReportDataOTO.setSubsidiaryList(aSubsidiaryList);

		return aCustomerSubsidiaryReportDataOTO;
	}

	/**
	 * Fills {@link BCiCustomerSubsidiaryReportDataOTO}
	 *
	 * @param aCustomerSubsidiaryReportDataOTO TO to fill
	 * @param aTemplateMarketEO template market
	 * @param aLanguageEO language
	 * @param aProtocolEO protocol EO
	 * @param aSubsidiaryList subsidiary list
	 * @return Filled TO
	 */
	public BCigdCustomerSubsidiaryReportDataOTO fillCustomerSubsidiaryReportDataOTO(
			BCigdCustomerSubsidiaryReportDataOTO aCustomerSubsidiaryReportDataOTO,
			BCcMarketEO aTemplateMarketEO,
			BCcLanguageEO aLanguageEO,
			BCcProtocolEO aProtocolEO,
			List<BCiCustomerSubsidiaryReportItemOTO> aSubsidiaryList) {

		BCcCustomerEO customerEO = aProtocolEO.getCustomer();

		BCcMarketEO marketEO = customerEO.getMarket();
		fillCommonLocalizedReportDataOTO(aCustomerSubsidiaryReportDataOTO, aTemplateMarketEO, marketEO, aLanguageEO);

		aCustomerSubsidiaryReportDataOTO.setCustomerLegalName(customerEO.getCustomerLegalName());
		aCustomerSubsidiaryReportDataOTO.setCustomerNationalIdent(customerEO.getCustomerNationalIdent());
		aCustomerSubsidiaryReportDataOTO.setSubsidiaryList(aSubsidiaryList);

		return aCustomerSubsidiaryReportDataOTO;
	}

	/**
	 * Fills {@link BCiCustomerReportValidationResultOTO}
	 *
	 * @param aCustomerReportValidationResultOTO TO to fill
	 * @param aLanguageEO language
	 * @param aLanguageList language list
	 * @return Filled TO
	 */
	public BCigdCustomerReportValidationResultOTO fillCustomerReportValidationResultOTO(
			BCigdCustomerReportValidationResultOTO aCustomerReportValidationResultOTO,
			BCcLanguageEO aLanguageEO,
			List<BCiKeyValueOTO<BCcDataId, String>> aLanguageList) {

		BCiKeyValueOTO<BCcDataId, String> languageKeyValueOTO = aLanguageEO != null ? fillKeyValueOTO(
				new BCcgdKeyValueOTO<>(), aLanguageEO.getLanguageId(), aLanguageEO.getLanguageName()) : null;

		aCustomerReportValidationResultOTO.setLanguage(languageKeyValueOTO);
		aCustomerReportValidationResultOTO.setAvailableLanguageList(aLanguageList);

		return aCustomerReportValidationResultOTO;
	}
}
