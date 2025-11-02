package com.bcpraha.prj.psafs.bl.facade.protocol;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.stream.Collectors;

import org.apache.commons.lang3.tuple.Pair;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCcgdKeyValueOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.BCiMessageOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.enums.BCnMessageType;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.util.datatype.BCcDateRange;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.BCsCommonConsts;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeType;
import com.bcpraha.prj.psafs.bl.common.common.BCnDataLifecycleState;
import com.bcpraha.prj.psafs.bl.common.context.BCsLocaleContextHolder;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerCareUserRole;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnDiscountType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBuybackType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolDealerAccessType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolFinancingType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolLevel;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolResponsibleUserGroup;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolSalesType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolState;
import com.bcpraha.prj.psafs.bl.common.system.BCnDataOriginType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.to.protocol.BCiProtocolHistoryItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.BCiProtocolItemOTO;
import com.bcpraha.prj.psafs.bl.core.protocol.BCiProtocolBusinessRuleValidationResult;
import com.bcpraha.prj.psafs.bl.facade.protocol.common.BCcProtocolCommonTOHelper;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCnCustomerMarketDependentCareType;
import com.bcpraha.prj.psafs.bl.facade.to.dealer.BCigdDealerInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.extsys.BCiExternalSystemDataExportStatisticsOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.BCiProtocolBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.BCiProtocolBusinessRuleMessageOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.BCiProtocolCarModelOverlappingReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.BCiProtocolCarModelOverlappingReportOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.BCiProtocolDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.BCiProtocolHistoryBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.BCiProtocolKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.BCiProtocolOverlappingFixConfigurationOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.BCiProtocolOverlappingFixReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.BCiProtocolOverlappingFixReportOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.BCiProtocolOverviewItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.BCiProtocolOverviewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.BCiProtocolStateModificationDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.BCiProtocolStateModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.BCigdProtocolBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.BCigdProtocolBusinessRuleMessageOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.BCigdProtocolCarModelOverlappingReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.BCigdProtocolCarModelOverlappingReportOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.BCigdProtocolDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.BCigdProtocolHistoryBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.BCigdProtocolKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.BCigdProtocolOverlappingFixConfigurationOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.BCigdProtocolOverlappingFixReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.BCigdProtocolOverlappingFixReportOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.BCigdProtocolOverviewItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.BCigdProtocolOverviewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.BCigdProtocolStateModificationDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.BCigdProtocolStateModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.base.BCcgdProtocolPromoCodeOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.base.BCiProtocolBaseDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.base.BCiProtocolBenefitOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.base.BCiProtocolCreationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.base.BCiProtocolModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.base.BCiProtocolPaymentTermOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.base.BCiProtocolPromoCodeOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.base.BCiProtocolStateOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.base.BCiProtocolValidationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.base.BCigdProtocolBaseDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.base.BCigdProtocolBenefitOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.base.BCigdProtocolCreationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.base.BCigdProtocolModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.base.BCigdProtocolPaymentTermOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.base.BCigdProtocolPromoCodeOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.base.BCigdProtocolStateOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.base.BCigdProtocolValidationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.base.BCnProtocolModificationStep;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.dealer.BCiProtocolDealerAccessDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.dealer.BCiProtocolDealerAccessItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.dealer.BCigdProtocolDealerAccessDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.dealer.BCigdProtocolDealerAccessItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.leaser.BCiProtocolLeaserDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.leaser.BCiProtocolLeaserItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.leaser.BCigdProtocolLeaserDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.leaser.BCigdProtocolLeaserItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.opportunity.BCiOpportunityDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.report.BCiProtocolBenefitReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.report.BCiProtocolBuybackReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.report.BCiProtocolCarModelDiscountReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.report.BCiProtocolCarModelOptionReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.report.BCiProtocolCarModelReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.report.BCiProtocolCarModelVersionReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.report.BCiProtocolCarModelVersionReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.report.BCiProtocolDealerReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.report.BCiProtocolLeaserReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.report.BCiProtocolReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.report.BCiProtocolReportInfoItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.report.BCigdProtocolBenefitReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.report.BCigdProtocolBuybackReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.report.BCigdProtocolCarModelDiscountReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.report.BCigdProtocolCarModelOptionReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.report.BCigdProtocolCarModelReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.report.BCigdProtocolCarModelVersionReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.report.BCigdProtocolCarModelVersionReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.report.BCigdProtocolDealerReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.report.BCigdProtocolLeaserReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.report.BCigdProtocolReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.report.BCigdProtocolReportInfoItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.report.BCnProtocolReportProtocolStateColor;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.report.BCnProtocolReportState;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestOverviewItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestViewDescriptorOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiAreaAssigmentOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiMandantKeyValueOTO;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoConsts;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelAttributeEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelVersionEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCapReferenceEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarModelOptionEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarModelVersionEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerClassificationEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerLeaserEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerPaymentTermEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcPromoCodeEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBenefitEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolCarModelOptionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolDealerAccessEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolLeaserEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolPromoCodeEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolTypeEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcBenefitEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcCurrencyEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcLanguageEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcPaymentTermLeadTimeEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcPaymentTermLeadTimeTypeEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiBenefitAssignmentEO;

/**
 * <p>
 * Title: {@link BCcProtocolTOHelper}
 * </p>
 * <p>
 * Description: protocol TO Helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 8/26/2020 8:34 AM
 */
@Service
public class BCcProtocolTOHelper extends BCcProtocolCommonTOHelper {

	/**
	 * Fills {@link BCiProtocolBrowseViewOTO}
	 *
	 * @param aProtocolBrowseViewOTO protocol browse view OTO
	 * @param aProtocolItemList protocol browse data
	 * @param aTotalCount total count
	 * @param aProtocolCreationProblemList protocol creation problem list
	 * @param aProtocolCreationPermissionLevel permission level
	 * @param aCustomerProtocolMassCreationProblemList customer protocol mass creation problem list
	 * @param aCustomerProtocolMassCreationPermissionLevel permission level
	 * @param aProtocolSolicitationCreationPermissionLevel permission level
	 * @param aProtocolListExportPermissionLevel permission level
	 * @param aProtocolCarModelOverlappingReportGenerationPermissionLevel permission level
	 * @return filled protocol OTO
	 */
	public BCigdProtocolBrowseViewOTO fillProtocolBrowseViewOTO(
			BCigdProtocolBrowseViewOTO aProtocolBrowseViewOTO,
			List<BCiProtocolItemOTO> aProtocolItemList,
			Long aTotalCount,
			List<String> aProtocolCreationProblemList,
			BCnPermissionLevel aProtocolCreationPermissionLevel,
			List<String> aCustomerProtocolMassCreationProblemList,
			BCnPermissionLevel aCustomerProtocolMassCreationPermissionLevel,
			BCnPermissionLevel aProtocolSolicitationCreationPermissionLevel,
			BCnPermissionLevel aProtocolListExportPermissionLevel,
			BCnPermissionLevel aProtocolCarModelOverlappingReportGenerationPermissionLevel) {

		fillBaseDataList(aProtocolBrowseViewOTO, aProtocolItemList, aTotalCount);

		aProtocolBrowseViewOTO.setProtocolCreationProblemList(aProtocolCreationProblemList);
		aProtocolBrowseViewOTO.setProtocolCreationPermissionLevel(aProtocolCreationPermissionLevel);
		aProtocolBrowseViewOTO.setCustomerProtocolMassCreationProblemList(aCustomerProtocolMassCreationProblemList);
		aProtocolBrowseViewOTO.setCustomerProtocolMassCreationPermissionLevel(aCustomerProtocolMassCreationPermissionLevel);
		aProtocolBrowseViewOTO.setProtocolSolicitationCreationPermissionLevel(aProtocolSolicitationCreationPermissionLevel);
		aProtocolBrowseViewOTO.setProtocolListExportPermissionLevel(aProtocolListExportPermissionLevel);
		aProtocolBrowseViewOTO.setProtocolCarModelOverlappingReportGenerationPermissionLevel(
				aProtocolCarModelOverlappingReportGenerationPermissionLevel);

		return aProtocolBrowseViewOTO;
	}

	/**
	 * Fills {@link BCiProtocolRequestOverviewItemOTO}
	 *
	 * @param aProtocolOverviewItemOTO TO to fill
	 * @param aProtocolState protocol state
	 * @param aResponsibleUserGroup responsible user group
	 * @param aProtocolCount protocol count
	 * @return filled TO
	 */
	public BCigdProtocolOverviewItemOTO fillProtocolOverviewItemOTO(
			BCigdProtocolOverviewItemOTO aProtocolOverviewItemOTO,
			BCnProtocolState aProtocolState,
			BCnProtocolResponsibleUserGroup aResponsibleUserGroup,
			Integer aProtocolCount) {

		aProtocolOverviewItemOTO.setState(aProtocolState);
		aProtocolOverviewItemOTO.setResponsibleUserGroup(aResponsibleUserGroup);
		aProtocolOverviewItemOTO.setProtocolCount(aProtocolCount);

		return aProtocolOverviewItemOTO;
	}

	/**
	 * Fills {@link BCiProtocolOverviewOTO}
	 *
	 * @param aProtocolOverviewOTO TO to fill
	 * @param aCustomerCareUserRole customer user care type
	 * @param aUserOTO user OTO
	 * @param aProtocolOverviewStateList state list
	 * @param aProtocolOverviewResponsibleUserGroupList group list
	 * @param aCustomerCareUserRoleFilterModificationPermissionLevel permission
	 * @param aProtocolRequestListViewingPermissionLevel permission
	 * @return Filled TO
	 */
	public BCigdProtocolOverviewOTO fillProtocolOverviewOTO(
			BCigdProtocolOverviewOTO aProtocolOverviewOTO,
			BCnCustomerCareUserRole aCustomerCareUserRole,
			BCiKeyValueOTO<BCcDataId, String> aUserOTO,
			List<BCiProtocolOverviewItemOTO> aProtocolOverviewStateList,
			List<BCiProtocolOverviewItemOTO> aProtocolOverviewResponsibleUserGroupList,
			BCnPermissionLevel aCustomerCareUserRoleFilterModificationPermissionLevel,
			BCnPermissionLevel aProtocolRequestListViewingPermissionLevel) {

		aProtocolOverviewOTO.setCustomerCareUserRole(aCustomerCareUserRole);
		aProtocolOverviewOTO.setOwnerUser(aUserOTO);
		aProtocolOverviewOTO.setStateList(aProtocolOverviewStateList);
		aProtocolOverviewOTO.setResponsibleUserGroupList(aProtocolOverviewResponsibleUserGroupList);
		aProtocolOverviewOTO.setCustomerCareUserRoleFilterModificationPermissionLevel(aCustomerCareUserRoleFilterModificationPermissionLevel);
		aProtocolOverviewOTO.setViewProtocolListPermissionLevel(aProtocolRequestListViewingPermissionLevel);

		return aProtocolOverviewOTO;
	}

	/**
	 * Fills {@link BCiProtocolKeyValueOTO}
	 *
	 * @param aProtocolKeyValueOTO TO to fill
	 * @param aProtocolEO the name of the protocol
	 * @return Filled TO
	 */
	public BCigdProtocolKeyValueOTO fillProtocolKeyValueOTO(BCigdProtocolKeyValueOTO aProtocolKeyValueOTO, BCcProtocolEO aProtocolEO) {

		fillKeyValueOTO(aProtocolKeyValueOTO, aProtocolEO.getProtocolId(), aProtocolEO.getProtocolCode());
		aProtocolKeyValueOTO.setProtocolState(aProtocolEO.getProtocolState());
		aProtocolKeyValueOTO.setProtocolTypeName(aProtocolEO.getProtocolBaseCondition().getProtocolType().getProtocolTypeName());

		return aProtocolKeyValueOTO;
	}

	/**
	 * Fills {@link BCiProtocolDetailOTO}
	 *
	 * @param aProtocolDetailOTO TO to fill
	 * @param aProtocolEO Source data
	 * @param aMainCustomerPersonName calculated main customer person name
	 * @param aOwnerUserEO calculated owner
	 * @param aProtocolRequestList the list of protocol requests
	 * @param aMessageList the list of messages
	 * @param aExternalSystemDataExportStatisticsOTO external system data export statistics OTO
	 * @param aMarketFieldPermissionLevel market field permission level
	 * @param aMandantFieldPermissionLevel mandant field permission level
	 * @param aPhoneFieldPermissionLevel the field permission level
	 * @param aMainCustomerPersonNameFieldPermissionLevel the field permission level
	 * @param aViewCustomerPermissionLevel the permission level
	 * @param aProtocolStateModificationPermissionLevel the permission level
	 * @param aProtocolDeletionPermissionLevel the permission level
	 * @param aViewProtocolBaseDataPermissionLevel the permission level
	 * @param aViewProtocolDiscountDataPermissionLevel the permission level
	 * @param aViewProtocolDealerAccessDataPermissionLevel the permission level
	 * @param aViewProtocolLeaserDataPermissionLevel the permission level
	 * @param aViewProtocolProtocolHistoryListPermissionLevel the permission level
	 * @param aViewProtocolBonusPaymentListPermissionLevel the permission level
	 * @return filled OTO
	 */
	public BCigdProtocolDetailOTO fillProtocolDetailOTO(
			BCigdProtocolDetailOTO aProtocolDetailOTO,
			BCcProtocolEO aProtocolEO,
			String aMainCustomerPersonName,
			BCcUserEO aOwnerUserEO,
			List<BCiProtocolRequestViewDescriptorOTO> aProtocolRequestList,
			List<BCiMessageOTO> aMessageList,
			BCiExternalSystemDataExportStatisticsOTO aExternalSystemDataExportStatisticsOTO,
			BCnPermissionLevel aMarketFieldPermissionLevel,
			BCnPermissionLevel aMandantFieldPermissionLevel,
			BCnPermissionLevel aPhoneFieldPermissionLevel,
			BCnPermissionLevel aMainCustomerPersonNameFieldPermissionLevel,
			BCnPermissionLevel aViewCustomerPermissionLevel,
			BCnPermissionLevel aProtocolStateModificationPermissionLevel,
			BCnPermissionLevel aProtocolDeletionPermissionLevel,
			BCnPermissionLevel aViewProtocolBaseDataPermissionLevel,
			BCnPermissionLevel aViewProtocolDiscountDataPermissionLevel,
			BCnPermissionLevel aViewProtocolDealerAccessDataPermissionLevel,
			BCnPermissionLevel aViewProtocolLeaserDataPermissionLevel,
			BCnPermissionLevel aViewProtocolProtocolHistoryListPermissionLevel,
			BCnPermissionLevel aViewProtocolBonusPaymentListPermissionLevel) {

		fillMarketMandantContextAwareOTO(
				aProtocolDetailOTO,
				aProtocolEO.getProtocolBaseCondition().getProtocolType(),
				aMarketFieldPermissionLevel,
				aMandantFieldPermissionLevel);
		fillDataOriginTypeAwareOTO(aProtocolDetailOTO, aProtocolEO);
		fillExternalSystemDataExportAwareOTO(aProtocolDetailOTO, aExternalSystemDataExportStatisticsOTO);

		BCcProtocolBaseConditionEO protocolBaseConditionEO = aProtocolEO.getProtocolBaseCondition();
		BCcProtocolTypeEO protocolTypeEO = protocolBaseConditionEO.getProtocolType();

		String promoCodes = aProtocolEO.getProtocolPromoCodeCollection().stream()
				.map(BCcProtocolPromoCodeEO::getPromoCode)
				.map(BCcPromoCodeEO::getPromoCode)
				.sorted()
				.collect(Collectors.joining(", "));

		BCcCustomerEO customerEO = aProtocolEO.getCustomer();
		BCcCustomerClassificationEO customerClassificationEO = customerEO.getCustomerClassification();
		BCnCustomerMarketDependentCareType customerCareType = BCnCustomerMarketDependentCareType.resolveCustomerMarketDependentCareType(
				customerEO.getCustomerCareType(),
				customerEO.getMarket().isInternationalMarket());

		aProtocolDetailOTO.setProtocolId(aProtocolEO.getProtocolId());
		aProtocolDetailOTO.setProtocolCode(aProtocolEO.getProtocolCode());
		aProtocolDetailOTO.setProtocolTypeName(protocolTypeEO.getProtocolTypeName());
		aProtocolDetailOTO.setPromoCodes(promoCodes);
		aProtocolDetailOTO.setProtocolLevel(protocolTypeEO.getProtocolLevel());
		aProtocolDetailOTO.setSalesType(protocolTypeEO.getProtocolSalesType());
		aProtocolDetailOTO.setProtocolState(aProtocolEO.getProtocolState());
		aProtocolDetailOTO.setResponsibleUserGroup(aProtocolEO.getResponsibleUserGroup());
		aProtocolDetailOTO.setConfidential(aProtocolEO.isConfidential());
		aProtocolDetailOTO.setCustomerId(customerEO.getCustomerId());
		aProtocolDetailOTO.setCustomerCode(customerEO.getCustomerCode());
		aProtocolDetailOTO.setCustomerNationalIdent(customerEO.getCustomerNationalIdent());
		aProtocolDetailOTO.setCustomerLegalName(customerEO.getCustomerLegalName());
		aProtocolDetailOTO.setStreetAndNumber(BCsCommonUtils.resolveStreetAndNumber(customerEO.getStreet(), customerEO.getStreetNumber()));
		aProtocolDetailOTO.setZipAndCity(BCsCommonUtils.resolveZipAndCity(customerEO.getZip(), customerEO.getCity()));
		aProtocolDetailOTO.setPhone(BCnPermissionLevel.ENABLED.equals(aPhoneFieldPermissionLevel) ? customerEO.getPhone() : null);
		aProtocolDetailOTO.setCustomerType(customerEO.getCustomerType());
		aProtocolDetailOTO.setCustomerRelationType(customerEO.getCustomerRelationType());
		aProtocolDetailOTO.setMainCustomerPersonName(BCnPermissionLevel.ENABLED.equals(aMainCustomerPersonNameFieldPermissionLevel)
				? aMainCustomerPersonName
				: null);
		aProtocolDetailOTO.setOwnerInfo(resolveDisplayName(aOwnerUserEO));
		aProtocolDetailOTO.setCustomerCareType(customerCareType);
		aProtocolDetailOTO.setCustomerClassificationName(
				customerClassificationEO == null ? null : customerClassificationEO.getCustomerClassificationName());

		aProtocolDetailOTO.setChangeTimestamp(aProtocolEO.getChangeTimestamp());

		aProtocolDetailOTO.setProtocolRequestList(aProtocolRequestList);
		aProtocolDetailOTO.setMessageList(aMessageList);

		aProtocolDetailOTO.setPhoneFieldPermissionLevel(aPhoneFieldPermissionLevel);
		aProtocolDetailOTO.setMainCustomerPersonNameFieldPermissionLevel(aMainCustomerPersonNameFieldPermissionLevel);
		aProtocolDetailOTO.setViewCustomerPermissionLevel(aViewCustomerPermissionLevel);

		aProtocolDetailOTO.setProtocolStateModificationPermissionLevel(aProtocolStateModificationPermissionLevel);
		aProtocolDetailOTO.setProtocolDeletionPermissionLevel(aProtocolDeletionPermissionLevel);
		aProtocolDetailOTO.setViewProtocolBaseDataPermissionLevel(aViewProtocolBaseDataPermissionLevel);
		aProtocolDetailOTO.setViewProtocolDiscountDataPermissionLevel(aViewProtocolDiscountDataPermissionLevel);
		aProtocolDetailOTO.setViewProtocolDealerAccessDataPermissionLevel(aViewProtocolDealerAccessDataPermissionLevel);
		aProtocolDetailOTO.setViewProtocolLeaserDataPermissionLevel(aViewProtocolLeaserDataPermissionLevel);
		aProtocolDetailOTO.setViewProtocolProtocolHistoryListPermissionLevel(aViewProtocolProtocolHistoryListPermissionLevel);
		aProtocolDetailOTO.setViewProtocolBonusPaymentListPermissionLevel(aViewProtocolBonusPaymentListPermissionLevel);

		return aProtocolDetailOTO;
	}

	/**
	 * Fills {@link BCiProtocolDetailOTO} for new protocol
	 *
	 * @param aProtocolDetailOTO TO to fill
	 * @param aCustomerEO Source data
	 * @param aMainCustomerPersonName calculated main customer person name
	 * @param aOwnerInfo calculated owner
	 * @param aMarketFieldPermissionLevel market field permission level
	 * @param aMandantFieldPermissionLevel mandant field permission level
	 * @param aPhoneFieldPermissionLevel the field permission level
	 * @param aMainCustomerPersonNameFieldPermissionLevel the field permission level
	 * @param aViewCustomerPermissionLevel the permission level
	 * @return filled OTO
	 */
	public BCigdProtocolDetailOTO fillProtocolDetailOTOForNew(
			BCigdProtocolDetailOTO aProtocolDetailOTO,
			BCcCustomerEO aCustomerEO,
			String aMainCustomerPersonName,
			String aOwnerInfo,
			BCnPermissionLevel aMarketFieldPermissionLevel,
			BCnPermissionLevel aMandantFieldPermissionLevel,
			BCnPermissionLevel aPhoneFieldPermissionLevel,
			BCnPermissionLevel aMainCustomerPersonNameFieldPermissionLevel,
			BCnPermissionLevel aViewCustomerPermissionLevel) {

		fillMarketMandantContextAwareOTO(
				aProtocolDetailOTO,
				aCustomerEO.getMarket(),
				null,
				aMarketFieldPermissionLevel,
				aMandantFieldPermissionLevel);
		fillDataOriginTypeAwareOTO(aProtocolDetailOTO, BCnDataOriginType.APPLICATION);
		fillExternalSystemDataExportAwareOTO(aProtocolDetailOTO, null);

		BCcCustomerClassificationEO customerClassificationEO = aCustomerEO.getCustomerClassification();
		BCnCustomerMarketDependentCareType customerCareType = BCnCustomerMarketDependentCareType.resolveCustomerMarketDependentCareType(
				aCustomerEO.getCustomerCareType(),
				aCustomerEO.getMarket().isInternationalMarket());

		aProtocolDetailOTO.setProtocolId(null);
		aProtocolDetailOTO.setProtocolCode(null);
		aProtocolDetailOTO.setProtocolTypeName(null);
		aProtocolDetailOTO.setPromoCodes(null);
		aProtocolDetailOTO.setProtocolLevel(null);
		aProtocolDetailOTO.setSalesType(null);
		aProtocolDetailOTO.setProtocolState(null);
		aProtocolDetailOTO.setResponsibleUserGroup(null);
		aProtocolDetailOTO.setConfidential(false);
		aProtocolDetailOTO.setCustomerId(aCustomerEO.getCustomerId());
		aProtocolDetailOTO.setCustomerCode(aCustomerEO.getCustomerCode());
		aProtocolDetailOTO.setCustomerNationalIdent(aCustomerEO.getCustomerNationalIdent());
		aProtocolDetailOTO.setCustomerLegalName(aCustomerEO.getCustomerLegalName());
		aProtocolDetailOTO.setStreetAndNumber(
				BCsCommonUtils.resolveStreetAndNumber(aCustomerEO.getStreet(), aCustomerEO.getStreetNumber()));
		aProtocolDetailOTO.setZipAndCity(
				BCsCommonUtils.resolveZipAndCity(aCustomerEO.getZip(), aCustomerEO.getCity()));
		aProtocolDetailOTO.setPhone(BCnPermissionLevel.ENABLED.equals(aPhoneFieldPermissionLevel) ? aCustomerEO.getPhone() : null);
		aProtocolDetailOTO.setCustomerType(aCustomerEO.getCustomerType());
		aProtocolDetailOTO.setCustomerRelationType(aCustomerEO.getCustomerRelationType());
		aProtocolDetailOTO.setMainCustomerPersonName(BCnPermissionLevel.ENABLED.equals(aMainCustomerPersonNameFieldPermissionLevel)
				? aMainCustomerPersonName
				: null);
		aProtocolDetailOTO.setOwnerInfo(aOwnerInfo);
		aProtocolDetailOTO.setCustomerCareType(customerCareType);
		aProtocolDetailOTO.setCustomerClassificationName(
				customerClassificationEO == null ? null : customerClassificationEO.getCustomerClassificationName());

		aProtocolDetailOTO.setChangeTimestamp(null);

		aProtocolDetailOTO.setProtocolRequestList(Collections.emptyList());
		aProtocolDetailOTO.setMessageList(Collections.emptyList());

		aProtocolDetailOTO.setPhoneFieldPermissionLevel(aPhoneFieldPermissionLevel);
		aProtocolDetailOTO.setMainCustomerPersonNameFieldPermissionLevel(aMainCustomerPersonNameFieldPermissionLevel);
		aProtocolDetailOTO.setViewCustomerPermissionLevel(aViewCustomerPermissionLevel);

		aProtocolDetailOTO.setProtocolStateModificationPermissionLevel(BCnPermissionLevel.HIDDEN);
		aProtocolDetailOTO.setProtocolDeletionPermissionLevel(BCnPermissionLevel.HIDDEN);
		aProtocolDetailOTO.setViewProtocolBaseDataPermissionLevel(BCnPermissionLevel.ENABLED);
		aProtocolDetailOTO.setViewProtocolDiscountDataPermissionLevel(BCnPermissionLevel.HIDDEN);
		aProtocolDetailOTO.setViewProtocolDealerAccessDataPermissionLevel(BCnPermissionLevel.HIDDEN);
		aProtocolDetailOTO.setViewProtocolLeaserDataPermissionLevel(BCnPermissionLevel.HIDDEN);
		aProtocolDetailOTO.setViewProtocolProtocolHistoryListPermissionLevel(BCnPermissionLevel.HIDDEN);
		aProtocolDetailOTO.setViewProtocolBonusPaymentListPermissionLevel(BCnPermissionLevel.HIDDEN);

		return aProtocolDetailOTO;
	}

	/**
	 * Fills {@link BCiProtocolBaseDataOTO}
	 *
	 * @param aProtocolBaseDataOTO TO to fill
	 * @param aProtocolEO Source data
	 * @param aProtocolOwnerAreaOTO the protocol owner area
	 * @param aProtocolBenefitList the list of protocol benefits
	 * @param aProtocolPaymentTermOTO the protocol payment term
	 * @param aMarketFieldPermissionLevel the permission level
	 * @param aMandantFieldPermissionLevel the permission level
	 * @param aProtocolOwnerAreaPermissionLevel the permission level
	 * @param aValidSinceFieldPermissionLevel the permission level
	 * @param aValidUntilFieldPermissionLevel the permission level
	 * @param aProtocolTypeFieldPermissionLevel the permission level
	 * @param aPromoCodeFieldPermissionLevel the permission level
	 * @param aPromoCodeDeletionPermissionLevel the permission level
	 * @param aProtocolStatePermissionLevel the permission level
	 * @param aResponsibleUserGroupPermissionLevel the permission level
	 * @param aProtocolFinancingTypeFieldPermissionLevel the permission level
	 * @param aTcoCodePermissionLevel the permission level
	 * @param aCashCcbCodePermissionLevel the permission level
	 * @param aLeaserCcbCodePermissionLevel the permission level
	 * @param aIsSentToCustomerFlagPermissionLevel the permission level
	 * @param aIsSignedFlagPermissionLevel the permission level
	 * @param aCommentPermissionLevel the permission level
	 * @param aInternalCommentPermissionLevel the permission level
	 * @param aIsConfidentialFieldPermissionLevel the permission level
	 * @param aProtocolBenefitListPermissionLevel the permission level
	 * @param aProtocolRequestCreationPermissionLevel the permission level
	 * @param aProtocolCancellationRequestCreationPermissionLevel the permission level
	 * @param aProtocolBaseDataModificationPermissionLevel the permission level
	 * @param aForceValidationRequired the force validation flag
	 * @param aMinimalValidSince the minimal valid since value
	 * @param aMaximalValidSince the maximal valid since value
	 * @param aAvailableResponsibleUserGroupList the available responsible user groups
	 * @param aOpportunityDataOTO opportunity data
	 * @return filled OTO
	 */
	public BCigdProtocolBaseDataOTO fillProtocolBaseDataOTO(
			BCigdProtocolBaseDataOTO aProtocolBaseDataOTO,
			BCcProtocolEO aProtocolEO,
			BCiAreaAssigmentOTO aProtocolOwnerAreaOTO,
			List<BCiProtocolBenefitOTO> aProtocolBenefitList,
			BCiProtocolPaymentTermOTO aProtocolPaymentTermOTO,
			BCnPermissionLevel aMarketFieldPermissionLevel,
			BCnPermissionLevel aMandantFieldPermissionLevel,
			BCnPermissionLevel aProtocolOwnerAreaPermissionLevel,
			BCnPermissionLevel aValidSinceFieldPermissionLevel,
			BCnPermissionLevel aValidUntilFieldPermissionLevel,
			BCnPermissionLevel aProtocolTypeFieldPermissionLevel,
			BCnPermissionLevel aPromoCodeFieldPermissionLevel,
			BCnPermissionLevel aPromoCodeDeletionPermissionLevel,
			BCnPermissionLevel aProtocolStatePermissionLevel,
			BCnPermissionLevel aResponsibleUserGroupPermissionLevel,
			BCnPermissionLevel aProtocolFinancingTypeFieldPermissionLevel,
			BCnPermissionLevel aTcoCodePermissionLevel,
			BCnPermissionLevel aCashCcbCodePermissionLevel,
			BCnPermissionLevel aLeaserCcbCodePermissionLevel,
			BCnPermissionLevel aIsSentToCustomerFlagPermissionLevel,
			BCnPermissionLevel aIsSignedFlagPermissionLevel,
			BCnPermissionLevel aCommentPermissionLevel,
			BCnPermissionLevel aInternalCommentPermissionLevel,
			BCnPermissionLevel aIsConfidentialFieldPermissionLevel,
			BCnPermissionLevel aProtocolBenefitListPermissionLevel,
			BCnPermissionLevel aProtocolRequestCreationPermissionLevel,
			BCnPermissionLevel aProtocolCancellationRequestCreationPermissionLevel,
			BCnPermissionLevel aProtocolBaseDataModificationPermissionLevel,
			boolean aForceValidationRequired,
			Date aMinimalValidSince,
			Date aMaximalValidSince,
			List<BCnProtocolResponsibleUserGroup> aAvailableResponsibleUserGroupList,
			BCiOpportunityDataOTO aOpportunityDataOTO) {

		BCcProtocolBaseConditionEO protocolBaseConditionEO = aProtocolEO.getProtocolBaseCondition();
		BCcProtocolTypeEO protocolTypeEO = protocolBaseConditionEO.getProtocolType();
		BCcMarketEO marketEO = protocolTypeEO.getMarket();

		BCiKeyValueOTO<BCcDataId, String> protocolTypeOTO = createLibraryItemOTO(protocolTypeEO);

		List<BCiProtocolPromoCodeOTO> promoCodeList = aProtocolEO.getProtocolPromoCodeCollection().stream()
				.map(BCcProtocolPromoCodeEO::getPromoCode)
				.sorted(Comparator.comparing(BCcPromoCodeEO::getPromoCode))
				.map(e -> fillProtocolPromoCodeOTO(new BCcgdProtocolPromoCodeOTO(), aProtocolEO, e, aPromoCodeDeletionPermissionLevel))
				.collect(Collectors.toList());

		fillMarketMandantContextAwareOTO(aProtocolBaseDataOTO, protocolTypeEO, aMarketFieldPermissionLevel, aMandantFieldPermissionLevel);
		fillOpportunityAwareOTO(aProtocolBaseDataOTO, aOpportunityDataOTO);

		aProtocolBaseDataOTO.setProtocolId(aProtocolEO.getProtocolId());
		aProtocolBaseDataOTO.setCustomerId(aProtocolEO.getCustomer().getCustomerId());
		aProtocolBaseDataOTO.setProtocolBaseConditionId(aProtocolEO.getProtocolBaseCondition().getProtocolBaseConditionId());
		aProtocolBaseDataOTO.setProtocolCode(aProtocolEO.getProtocolCode());
		aProtocolBaseDataOTO.setProtocolOwnerArea(aProtocolOwnerAreaOTO);
		aProtocolBaseDataOTO.setValidSince(aProtocolEO.getValidSince());
		aProtocolBaseDataOTO.setValidUntil(aProtocolEO.getValidUntil());
		aProtocolBaseDataOTO.setProtocolType(protocolTypeOTO);
		aProtocolBaseDataOTO.setPromoCodeList(promoCodeList);
		aProtocolBaseDataOTO.setProtocolLevel(protocolTypeEO.getProtocolLevel());
		aProtocolBaseDataOTO.setSalesType(protocolTypeEO.getProtocolSalesType());
		aProtocolBaseDataOTO.setBuybackType(protocolTypeEO.getProtocolBuybackType());
		aProtocolBaseDataOTO.setProtocolState(aProtocolEO.getProtocolState());
		aProtocolBaseDataOTO.setResponsibleUserGroup(aProtocolEO.getResponsibleUserGroup());
		aProtocolBaseDataOTO.setProtocolFinancingType(aProtocolEO.getProtocolFinancingType());
		aProtocolBaseDataOTO.setTcoCode(aProtocolEO.getTcoCode() != null
				? fillKeyValueOTO(new BCcgdKeyValueOTO<>(), aProtocolEO.getTcoCode(), aProtocolEO.getTcoCode())
				: null);
		aProtocolBaseDataOTO.setCashCcbCode(aProtocolEO.getCashCcbCode() != null
				? fillKeyValueOTO(new BCcgdKeyValueOTO<>(), aProtocolEO.getCashCcbCode(), aProtocolEO.getCashCcbCode())
				: null);
		aProtocolBaseDataOTO.setLeaserCcbCode(aProtocolEO.getLeaserCcbCode() != null
				? fillKeyValueOTO(new BCcgdKeyValueOTO<>(), aProtocolEO.getLeaserCcbCode(), aProtocolEO.getLeaserCcbCode())
				: null);
		aProtocolBaseDataOTO.setSentToCustomer(aProtocolEO.isSentToCustomer());
		aProtocolBaseDataOTO.setSigned(aProtocolEO.isSigned());
		aProtocolBaseDataOTO.setComment(aProtocolEO.getComment());
		aProtocolBaseDataOTO.setInternalComment(aProtocolEO.getInternalComment());
		aProtocolBaseDataOTO.setConfidential(aProtocolEO.isConfidential());
		aProtocolBaseDataOTO.setDistanceUnitType(marketEO.getDistanceUnitType());
		aProtocolBaseDataOTO.setProtocolBenefitList(aProtocolBenefitList);
		aProtocolBaseDataOTO.setProtocolPaymentTerm(aProtocolPaymentTermOTO);

		aProtocolBaseDataOTO.setCreatedByUserName(resolveDisplayName(aProtocolEO.getCreatedBy()));
		aProtocolBaseDataOTO.setCreatedAt(aProtocolEO.getCreatedAt());
		aProtocolBaseDataOTO.setChangedByUserName(resolveDisplayName(aProtocolEO.getChangedBy()));
		aProtocolBaseDataOTO.setChangedAt(aProtocolEO.getChangedAt());

		aProtocolBaseDataOTO.setChangeTimestamp(aProtocolEO.getChangeTimestamp());

		fillProtocolBaseDataPermissions(
				aProtocolBaseDataOTO,
				aProtocolOwnerAreaPermissionLevel,
				aValidSinceFieldPermissionLevel,
				aValidUntilFieldPermissionLevel,
				aProtocolTypeFieldPermissionLevel,
				aPromoCodeFieldPermissionLevel,
				aPromoCodeDeletionPermissionLevel,
				aProtocolStatePermissionLevel,
				aResponsibleUserGroupPermissionLevel,
				aProtocolFinancingTypeFieldPermissionLevel,
				aTcoCodePermissionLevel,
				aCashCcbCodePermissionLevel,
				aLeaserCcbCodePermissionLevel,
				aIsSentToCustomerFlagPermissionLevel,
				aIsSignedFlagPermissionLevel,
				aCommentPermissionLevel,
				aInternalCommentPermissionLevel,
				aIsConfidentialFieldPermissionLevel,
				aProtocolBenefitListPermissionLevel,
				aProtocolRequestCreationPermissionLevel,
				aProtocolCancellationRequestCreationPermissionLevel,
				aProtocolBaseDataModificationPermissionLevel);

		aProtocolBaseDataOTO.setForceValidationRequired(aForceValidationRequired);
		aProtocolBaseDataOTO.setMinimalValidSince(aMinimalValidSince);
		aProtocolBaseDataOTO.setMaximalValidSince(aMaximalValidSince);
		aProtocolBaseDataOTO.setAvailableResponsibleUserGroupList(aAvailableResponsibleUserGroupList);

		return aProtocolBaseDataOTO;
	}

	/**
	 * Fills {@link BCiProtocolBaseDataOTO} for new protocol
	 *
	 * @param aProtocolBaseDataOTO TO to fill
	 * @param aCustomerEO Source data
	 * @param aMandantEO Source data
	 * @param aProtocolOwnerAreaOTO the protocol owner area
	 * @param aProtocolFinancingType the financing type
	 * @param aProtocolPaymentTermOTO the protocol payment term
	 * @param aMarketFieldPermissionLevel the permission level
	 * @param aMandantFieldPermissionLevel the permission level
	 * @param aProtocolOwnerAreaPermissionLevel the permission level
	 * @param aValidSinceFieldPermissionLevel the permission level
	 * @param aValidUntilFieldPermissionLevel the permission level
	 * @param aProtocolTypeFieldPermissionLevel the permission level
	 * @param aPromoCodeFieldPermissionLevel the permission level
	 * @param aPromoCodeDeletionPermissionLevel the permission level
	 * @param aProtocolStatePermissionLevel the permission level
	 * @param aResponsibleUserGroupPermissionLevel the permission level
	 * @param aProtocolFinancingTypeFieldPermissionLevel the permission level
	 * @param aTcoCodePermissionLevel the permission level
	 * @param aCashCcbCodePermissionLevel the permission level
	 * @param aLeaserCcbCodePermissionLevel the permission level
	 * @param aIsSentToCustomerFlagPermissionLevel the permission level
	 * @param aIsSignedFlagPermissionLevel the permission level
	 * @param aCommentPermissionLevel the permission level
	 * @param aInternalCommentPermissionLevel the permission level
	 * @param aIsConfidentialFieldPermissionLevel the permission level
	 * @param aProtocolBenefitListPermissionLevel the permission level
	 * @param aProtocolRequestCreationPermissionLevel the permission level
	 * @param aProtocolCancellationRequestCreationPermissionLevel the permission level
	 * @param aProtocolBaseDataModificationPermissionLevel the permission level
	 * @param aMinimalValidSince the minimal valid since value
	 * @param aMaximalValidSince the maximal valid since value
	 * @param aAvailableResponsibleUserGroupList the available responsible user groups
	 * @param aOpportunityDataOTO opportunity data OTO
	 * @return filled OTO
	 */
	public BCigdProtocolBaseDataOTO fillProtocolBaseDataOTOForNew(
			BCigdProtocolBaseDataOTO aProtocolBaseDataOTO,
			BCcCustomerEO aCustomerEO,
			BCcMandantEO aMandantEO,
			BCiAreaAssigmentOTO aProtocolOwnerAreaOTO,
			BCnProtocolFinancingType aProtocolFinancingType,
			BCiProtocolPaymentTermOTO aProtocolPaymentTermOTO,
			BCnPermissionLevel aMarketFieldPermissionLevel,
			BCnPermissionLevel aMandantFieldPermissionLevel,
			BCnPermissionLevel aProtocolOwnerAreaPermissionLevel,
			BCnPermissionLevel aValidSinceFieldPermissionLevel,
			BCnPermissionLevel aValidUntilFieldPermissionLevel,
			BCnPermissionLevel aProtocolTypeFieldPermissionLevel,
			BCnPermissionLevel aPromoCodeFieldPermissionLevel,
			BCnPermissionLevel aPromoCodeDeletionPermissionLevel,
			BCnPermissionLevel aProtocolStatePermissionLevel,
			BCnPermissionLevel aResponsibleUserGroupPermissionLevel,
			BCnPermissionLevel aProtocolFinancingTypeFieldPermissionLevel,
			BCnPermissionLevel aTcoCodePermissionLevel,
			BCnPermissionLevel aCashCcbCodePermissionLevel,
			BCnPermissionLevel aLeaserCcbCodePermissionLevel,
			BCnPermissionLevel aIsSentToCustomerFlagPermissionLevel,
			BCnPermissionLevel aIsSignedFlagPermissionLevel,
			BCnPermissionLevel aCommentPermissionLevel,
			BCnPermissionLevel aInternalCommentPermissionLevel,
			BCnPermissionLevel aIsConfidentialFieldPermissionLevel,
			BCnPermissionLevel aProtocolBenefitListPermissionLevel,
			BCnPermissionLevel aProtocolRequestCreationPermissionLevel,
			BCnPermissionLevel aProtocolCancellationRequestCreationPermissionLevel,
			BCnPermissionLevel aProtocolBaseDataModificationPermissionLevel,
			Date aMinimalValidSince,
			Date aMaximalValidSince,
			List<BCnProtocolResponsibleUserGroup> aAvailableResponsibleUserGroupList,
			BCiOpportunityDataOTO aOpportunityDataOTO) {

		fillMarketMandantContextAwareOTO(
				aProtocolBaseDataOTO,
				aCustomerEO.getMarket(),
				aMandantEO,
				aMarketFieldPermissionLevel,
				aMandantFieldPermissionLevel);
		fillOpportunityAwareOTO(aProtocolBaseDataOTO, aOpportunityDataOTO);

		aProtocolBaseDataOTO.setProtocolId(null);
		aProtocolBaseDataOTO.setCustomerId(aCustomerEO.getCustomerId());
		aProtocolBaseDataOTO.setProtocolBaseConditionId(null);
		aProtocolBaseDataOTO.setProtocolCode(null);
		aProtocolBaseDataOTO.setProtocolOwnerArea(aProtocolOwnerAreaOTO);
		aProtocolBaseDataOTO.setValidSince(null);
		aProtocolBaseDataOTO.setValidUntil(null);
		aProtocolBaseDataOTO.setProtocolType(null);
		aProtocolBaseDataOTO.setPromoCodeList(Collections.emptyList());
		aProtocolBaseDataOTO.setProtocolLevel(null);
		aProtocolBaseDataOTO.setSalesType(null);
		aProtocolBaseDataOTO.setBuybackType(null);
		aProtocolBaseDataOTO.setProtocolState(null);
		aProtocolBaseDataOTO.setResponsibleUserGroup(null);
		aProtocolBaseDataOTO.setProtocolFinancingType(aProtocolFinancingType);
		aProtocolBaseDataOTO.setTcoCode(null);
		aProtocolBaseDataOTO.setCashCcbCode(null);
		aProtocolBaseDataOTO.setLeaserCcbCode(null);
		aProtocolBaseDataOTO.setSentToCustomer(false);
		aProtocolBaseDataOTO.setSigned(false);
		aProtocolBaseDataOTO.setComment(null);
		aProtocolBaseDataOTO.setInternalComment(null);
		aProtocolBaseDataOTO.setConfidential(false);
		aProtocolBaseDataOTO.setDistanceUnitType(aCustomerEO.getMarket().getDistanceUnitType());
		aProtocolBaseDataOTO.setProtocolBenefitList(Collections.emptyList());
		aProtocolBaseDataOTO.setProtocolPaymentTerm(aProtocolPaymentTermOTO);

		aProtocolBaseDataOTO.setCreatedByUserName(null);
		aProtocolBaseDataOTO.setCreatedAt(null);
		aProtocolBaseDataOTO.setChangedByUserName(null);
		aProtocolBaseDataOTO.setChangedAt(null);

		aProtocolBaseDataOTO.setChangeTimestamp(null);

		fillProtocolBaseDataPermissions(
				aProtocolBaseDataOTO,
				aProtocolOwnerAreaPermissionLevel,
				aValidSinceFieldPermissionLevel,
				aValidUntilFieldPermissionLevel,
				aProtocolTypeFieldPermissionLevel,
				aPromoCodeFieldPermissionLevel,
				aPromoCodeDeletionPermissionLevel,
				aProtocolStatePermissionLevel,
				aResponsibleUserGroupPermissionLevel,
				aProtocolFinancingTypeFieldPermissionLevel,
				aTcoCodePermissionLevel,
				aCashCcbCodePermissionLevel,
				aLeaserCcbCodePermissionLevel,
				aIsSentToCustomerFlagPermissionLevel,
				aIsSignedFlagPermissionLevel,
				aCommentPermissionLevel,
				aInternalCommentPermissionLevel,
				aIsConfidentialFieldPermissionLevel,
				aProtocolBenefitListPermissionLevel,
				aProtocolRequestCreationPermissionLevel,
				aProtocolCancellationRequestCreationPermissionLevel,
				aProtocolBaseDataModificationPermissionLevel);

		aProtocolBaseDataOTO.setForceValidationRequired(false);
		aProtocolBaseDataOTO.setMinimalValidSince(aMinimalValidSince);
		aProtocolBaseDataOTO.setMaximalValidSince(aMaximalValidSince);
		aProtocolBaseDataOTO.setAvailableResponsibleUserGroupList(aAvailableResponsibleUserGroupList);

		return aProtocolBaseDataOTO;
	}

	private BCigdProtocolBaseDataOTO fillProtocolBaseDataPermissions(
			BCigdProtocolBaseDataOTO aProtocolBaseDataOTO,
			BCnPermissionLevel aProtocolOwnerAreaPermissionLevel,
			BCnPermissionLevel aValidSinceFieldPermissionLevel,
			BCnPermissionLevel aValidUntilFieldPermissionLevel,
			BCnPermissionLevel aProtocolTypeFieldPermissionLevel,
			BCnPermissionLevel aPromoCodeFieldPermissionLevel,
			BCnPermissionLevel aPromoCodeDeletionPermissionLevel,
			BCnPermissionLevel aProtocolStatePermissionLevel,
			BCnPermissionLevel aResponsibleUserGroupPermissionLevel,
			BCnPermissionLevel aProtocolFinancingTypeFieldPermissionLevel,
			BCnPermissionLevel aTcoCodePermissionLevel,
			BCnPermissionLevel aCashCcbCodePermissionLevel,
			BCnPermissionLevel aLeaserCcbCodePermissionLevel,
			BCnPermissionLevel aIsSentToCustomerFlagPermissionLevel,
			BCnPermissionLevel aIsSignedFlagPermissionLevel,
			BCnPermissionLevel aCommentPermissionLevel,
			BCnPermissionLevel aInternalCommentPermissionLevel,
			BCnPermissionLevel aIsConfidentialFieldPermissionLevel,
			BCnPermissionLevel aProtocolBenefitListPermissionLevel,
			BCnPermissionLevel aProtocolRequestCreationPermissionLevel,
			BCnPermissionLevel aProtocolCancellationRequestCreationPermissionLevel,
			BCnPermissionLevel aProtocolBaseDataModificationPermissionLevel) {

		aProtocolBaseDataOTO.setProtocolOwnerAreaFieldPermissionLevel(aProtocolOwnerAreaPermissionLevel);
		aProtocolBaseDataOTO.setValidSinceFieldPermissionLevel(aValidSinceFieldPermissionLevel);
		aProtocolBaseDataOTO.setValidUntilFieldPermissionLevel(aValidUntilFieldPermissionLevel);
		aProtocolBaseDataOTO.setProtocolTypeFieldPermissionLevel(aProtocolTypeFieldPermissionLevel);
		aProtocolBaseDataOTO.setPromoCodeFieldPermissionLevel(aPromoCodeFieldPermissionLevel);
		aProtocolBaseDataOTO.setPromoCodeDeletionPermissionLevel(aPromoCodeDeletionPermissionLevel);
		aProtocolBaseDataOTO.setProtocolStatePermissionLevel(aProtocolStatePermissionLevel);
		aProtocolBaseDataOTO.setResponsibleUserGroupPermissionLevel(aResponsibleUserGroupPermissionLevel);
		aProtocolBaseDataOTO.setProtocolFinancingTypePermissionLevel(aProtocolFinancingTypeFieldPermissionLevel);
		aProtocolBaseDataOTO.setTcoCodePermissionLevel(aTcoCodePermissionLevel);
		aProtocolBaseDataOTO.setCashCcbCodePermissionLevel(aCashCcbCodePermissionLevel);
		aProtocolBaseDataOTO.setLeaserCcbCodePermissionLevel(aLeaserCcbCodePermissionLevel);
		aProtocolBaseDataOTO.setIsSentToCustomerFlagPermissionLevel(aIsSentToCustomerFlagPermissionLevel);
		aProtocolBaseDataOTO.setIsSignedFlagPermissionLevel(aIsSignedFlagPermissionLevel);
		aProtocolBaseDataOTO.setCommentPermissionLevel(aCommentPermissionLevel);
		aProtocolBaseDataOTO.setInternalCommentPermissionLevel(aInternalCommentPermissionLevel);
		aProtocolBaseDataOTO.setIsConfidentialFlagPermissionLevel(aIsConfidentialFieldPermissionLevel);
		aProtocolBaseDataOTO.setProtocolBenefitListPermissionLevel(aProtocolBenefitListPermissionLevel);

		aProtocolBaseDataOTO.setProtocolRequestCreationPermissionLevel(aProtocolRequestCreationPermissionLevel);
		aProtocolBaseDataOTO.setProtocolCancellationRequestCreationPermissionLevel(aProtocolCancellationRequestCreationPermissionLevel);
		aProtocolBaseDataOTO.setProtocolBaseDataModificationPermissionLevel(aProtocolBaseDataModificationPermissionLevel);

		return aProtocolBaseDataOTO;
	}

	/**
	 * Fills {@link BCiProtocolPromoCodeOTO}
	 *
	 * @param aProtocolPromoCodeOTO OTO to fill
	 * @param aProtocolEO protocol EO
	 * @param aPromoCodeEO promo code EO
	 * @param aPromoCodeDeletionPermissionLevel promo code deletion permission level
	 * @return filled OTO
	 */
	public BCigdProtocolPromoCodeOTO fillProtocolPromoCodeOTO(
			BCigdProtocolPromoCodeOTO aProtocolPromoCodeOTO,
			BCcProtocolEO aProtocolEO,
			BCcPromoCodeEO aPromoCodeEO,
			BCnPermissionLevel aPromoCodeDeletionPermissionLevel) {

		fillProtocolPromoCodeOTO(
				aProtocolPromoCodeOTO,
				aProtocolEO != null ? aProtocolEO.getValidSince() : null,
				aProtocolEO != null ? aProtocolEO.getValidUntil() : null,
				aPromoCodeEO,
				aPromoCodeDeletionPermissionLevel);

		return aProtocolPromoCodeOTO;
	}

	/**
	 * Fills {@link BCiProtocolPromoCodeOTO}
	 *
	 * @param aProtocolPromoCodeOTO OTO to fill
	 * @param aProtocolValidSince protocol valid since
	 * @param aProtocolValidUntil protocol valid until
	 * @param aPromoCodeEO promo code EO
	 * @param aPromoCodeDeletionPermissionLevel promo code deletion permission level
	 * @return filled OTO
	 */
	public BCigdProtocolPromoCodeOTO fillProtocolPromoCodeOTO(
			BCigdProtocolPromoCodeOTO aProtocolPromoCodeOTO,
			Date aProtocolValidSince,
			Date aProtocolValidUntil,
			BCcPromoCodeEO aPromoCodeEO,
			BCnPermissionLevel aPromoCodeDeletionPermissionLevel) {

		Date validSince =
				aProtocolValidSince == null ? null : BCsCommonUtils.resolveMaxValue(aProtocolValidSince, aPromoCodeEO.getValidSince());
		Date validUntil =
				aProtocolValidUntil == null ? null : BCsCommonUtils.resolveMinValue(aProtocolValidUntil, aPromoCodeEO.getValidUntil());
		boolean validSinceWarning = aProtocolValidSince != null && aProtocolValidSince.before(aPromoCodeEO.getValidSince());
		boolean validUntilWarning = aProtocolValidUntil != null && aProtocolValidUntil.after(aPromoCodeEO.getValidUntil());
		boolean showPromoCodeValidity = validSince != null && validUntil != null && (validSinceWarning || validUntilWarning);

		fillPromoCodeKeyValue(aProtocolPromoCodeOTO, aPromoCodeEO);

		aProtocolPromoCodeOTO.setValidSince(validSince);
		aProtocolPromoCodeOTO.setValidSinceWarning(validSinceWarning);
		aProtocolPromoCodeOTO.setValidUntil(validUntil);
		aProtocolPromoCodeOTO.setValidUntilWarning(validUntilWarning);
		aProtocolPromoCodeOTO.setShowPromoCodeValidity(showPromoCodeValidity);

		aProtocolPromoCodeOTO.setPromoCodeDeletionPermissionLevel(aPromoCodeDeletionPermissionLevel);

		return aProtocolPromoCodeOTO;
	}

	/**
	 * Fills {@link BCiProtocolStateOTO}
	 *
	 * @param aProtocolStateOTO TO to fill
	 * @param aProtocolState Protocol state
	 * @param aAvailableResponsibleUserGroupList The list of available responsible user groups
	 * @param aDefaultResponsibleUserGroup Default responsible user group
	 * @return Filled TO
	 */
	public BCigdProtocolStateOTO fillProtocolStateOTO(
			BCigdProtocolStateOTO aProtocolStateOTO,
			BCnProtocolState aProtocolState,
			List<BCnProtocolResponsibleUserGroup> aAvailableResponsibleUserGroupList,
			BCnProtocolResponsibleUserGroup aDefaultResponsibleUserGroup) {

		boolean highlighted = BCnProtocolState.ACTIVE.equals(aProtocolState);

		aProtocolStateOTO.setProtocolState(aProtocolState);
		aProtocolStateOTO.setAvailableResponsibleUserGroupList(aAvailableResponsibleUserGroupList);
		aProtocolStateOTO.setDefaultResponsibleUserGroup(aDefaultResponsibleUserGroup);
		aProtocolStateOTO.setHighlighted(highlighted);

		return aProtocolStateOTO;
	}

	/**
	 * Fills {@link BCiProtocolBenefitOTO}
	 *
	 * @param aProtocolBenefitOTO TO to fill
	 * @param aBenefitAssignmentEO Protocol benefit EO
	 * @return Filled TO
	 */
	public BCigdProtocolBenefitOTO fillProtocolBenefitOTO(
			BCigdProtocolBenefitOTO aProtocolBenefitOTO,
			BCiBenefitAssignmentEO aBenefitAssignmentEO) {

		BCcBenefitEO benefitEO = aBenefitAssignmentEO.getBenefit();

		fillProtocolBenefitOTO(aProtocolBenefitOTO, benefitEO, aBenefitAssignmentEO.getBenefitName(), aBenefitAssignmentEO.getDescription());

		return aProtocolBenefitOTO;
	}

	/**
	 * *Fills {@link BCiProtocolBenefitOTO}
	 *
	 * @param aProtocolBenefitOTO TO to fill
	 * @param aBenefitEO benefit
	 * @param aBenefitName benefit name
	 * @param aDescription description
	 * @return Filled TO
	 */
	public BCigdProtocolBenefitOTO fillProtocolBenefitOTO(
			BCigdProtocolBenefitOTO aProtocolBenefitOTO,
			BCcBenefitEO aBenefitEO,
			String aBenefitName,
			String aDescription) {

		aProtocolBenefitOTO.setBenefitId(aBenefitEO == null ? null : aBenefitEO.getBenefitId());
		aProtocolBenefitOTO.setBenefitName(aBenefitEO == null ? aBenefitName : aBenefitEO.getBenefitName());
		aProtocolBenefitOTO.setDescription(aDescription);

		return aProtocolBenefitOTO;
	}

	/**
	 * Fills {@link BCiProtocolBenefitOTO}
	 *
	 * @param aProtocolBenefitOTO TO to fill
	 * @param aBenefitEO Benefit EO
	 * @return Filled TO
	 */
	public BCigdProtocolBenefitOTO fillProtocolBenefitOTO(
			BCigdProtocolBenefitOTO aProtocolBenefitOTO,
			BCcBenefitEO aBenefitEO) {

		aProtocolBenefitOTO.setBenefitId(aBenefitEO.getBenefitId());
		aProtocolBenefitOTO.setBenefitName(aBenefitEO.getBenefitName());
		aProtocolBenefitOTO.setDescription(aBenefitEO.getDefaultDescription());

		return aProtocolBenefitOTO;
	}

	/**
	 * Fills {@link BCiProtocolPaymentTermOTO}
	 *
	 * @param aProtocolPaymentTermOTO OTO to fill
	 * @param aCustomerPaymentTermEO customer payment term EO
	 * @return filled OTO
	 */
	public BCigdProtocolPaymentTermOTO fillProtocolPaymentTermOTO(
			BCigdProtocolPaymentTermOTO aProtocolPaymentTermOTO,
			BCcCustomerPaymentTermEO aCustomerPaymentTermEO) {

		BCcPaymentTermLeadTimeEO paymentTermLeadTimeEO = aCustomerPaymentTermEO.getPaymentTermLeadTime();
		BCcPaymentTermLeadTimeTypeEO paymentTermLeadTimeTypeEO = aCustomerPaymentTermEO.getPaymentTermLeadTimeType();

		aProtocolPaymentTermOTO.setPaymentTermLeadTimeType(BCsLocalizator.getText(paymentTermLeadTimeTypeEO.getDatabaseResourceKey()));
		aProtocolPaymentTermOTO.setPaymentTermLeadTime(paymentTermLeadTimeEO == null ? null : paymentTermLeadTimeEO.getLeadTimeInDays());
		aProtocolPaymentTermOTO.setValidSince(aCustomerPaymentTermEO.getValidSince());

		return aProtocolPaymentTermOTO;
	}

	/**
	 * Fills {@link BCiProtocolValidationResultOTO}
	 *
	 * @param aProtocolValidationResultOTO TO to fill
	 * @param aSuccess Indicates successful validation
	 * @param aMessage Error/Warning message
	 * @param aProtocolBaseConditionEO protocol base condition EO
	 * @param aProtocolOwnerAreaOTO protocol owner area
	 * @param aMinimalValidSince the minimal valid since value
	 * @param aMaximalValidSince the maximal valid since value
	 * @param aProtocolStateOTO protocol state OTO
	 * @param aIsConfidential is confidential
	 * @param aTcoCode tco code
	 * @param aCashCcbCode ccb code
	 * @param aLeaserCcbCode leaser ccb code
	 * @param aOpportunityDataOTO opportunity data OTO
	 * @param aIsConfidentialFieldPermissionLevel field permission level
	 * @param aTcoCodePermissionLevel field permission
	 * @param aCashCcbCodePermissionLevel field permission
	 * @param aLeaserCcbCodePermissionLevel field permission
	 * @return Filled TO
	 */
	public BCigdProtocolValidationResultOTO fillProtocolValidationResultOTO(
			BCigdProtocolValidationResultOTO aProtocolValidationResultOTO,
			boolean aSuccess,
			String aMessage,
			BCcProtocolBaseConditionEO aProtocolBaseConditionEO,
			BCiAreaAssigmentOTO aProtocolOwnerAreaOTO,
			Date aMinimalValidSince,
			Date aMaximalValidSince,
			BCiProtocolStateOTO aProtocolStateOTO,
			boolean aIsConfidential,
			String aTcoCode,
			String aCashCcbCode,
			String aLeaserCcbCode,
			BCiOpportunityDataOTO aOpportunityDataOTO,
			BCnPermissionLevel aIsConfidentialFieldPermissionLevel,
			BCnPermissionLevel aTcoCodePermissionLevel,
			BCnPermissionLevel aCashCcbCodePermissionLevel,
			BCnPermissionLevel aLeaserCcbCodePermissionLevel) {

		fillOpportunityAwareOTO(aProtocolValidationResultOTO, aOpportunityDataOTO);

		aProtocolValidationResultOTO.setSuccess(aSuccess);
		aProtocolValidationResultOTO.setMessage(aMessage);

		aProtocolValidationResultOTO.setProtocolBaseConditionId(
				aProtocolBaseConditionEO != null ? aProtocolBaseConditionEO.getProtocolBaseConditionId() : null);
		aProtocolValidationResultOTO.setProtocolOwnerArea(aProtocolOwnerAreaOTO);
		aProtocolValidationResultOTO.setMinimalValidSince(aMinimalValidSince);
		aProtocolValidationResultOTO.setMaximalValidSince(aMaximalValidSince);
		aProtocolValidationResultOTO.setProtocolState(aProtocolStateOTO);
		aProtocolValidationResultOTO.setConfidential(aIsConfidential);
		aProtocolValidationResultOTO.setTcoCode(aTcoCode != null
				? fillKeyValueOTO(new BCcgdKeyValueOTO<>(), aTcoCode, aTcoCode)
				: null);
		aProtocolValidationResultOTO.setCashCcbCode(aCashCcbCode != null
				? fillKeyValueOTO(new BCcgdKeyValueOTO<>(), aCashCcbCode, aCashCcbCode)
				: null);
		aProtocolValidationResultOTO.setLeaserCcbCode(aLeaserCcbCode != null
				? fillKeyValueOTO(new BCcgdKeyValueOTO<>(), aLeaserCcbCode, aLeaserCcbCode)
				: null);

		aProtocolValidationResultOTO.setIsConfidentialFlagPermissionLevel(aIsConfidentialFieldPermissionLevel);
		aProtocolValidationResultOTO.setTcoCodePermissionLevel(aTcoCodePermissionLevel);
		aProtocolValidationResultOTO.setCashCcbCodePermissionLevel(aCashCcbCodePermissionLevel);
		aProtocolValidationResultOTO.setLeaserCcbCodePermissionLevel(aLeaserCcbCodePermissionLevel);

		return aProtocolValidationResultOTO;
	}

	/**
	 * Fills {@link BCiProtocolCreationResultOTO}
	 *
	 * @param aProtocolCreationResultOTO OTO to fill
	 * @param aProtocolId the identifier of the protocol
	 * @param aTransactionId the identifier of the transaction
	 * @param aNextStep the next step after protocol creation
	 * @return Filled OTO
	 */
	public BCigdProtocolCreationResultOTO fillProtocolCreationResultOTO(
			BCigdProtocolCreationResultOTO aProtocolCreationResultOTO,
			BCcDataId aProtocolId,
			BCcDataId aTransactionId,
			BCnProtocolModificationStep aNextStep) {

		aProtocolCreationResultOTO.setProtocolId(aProtocolId);
		aProtocolCreationResultOTO.setTransactionId(aTransactionId);
		aProtocolCreationResultOTO.setNextStep(aNextStep);

		return aProtocolCreationResultOTO;
	}

	/**
	 * Fills {@link BCiProtocolModificationResultOTO}
	 *
	 * @param aProtocolModificationResultOTO OTO to fill
	 * @param aTransactionId the identifier of the transaction
	 * @param aIsSuccess is success
	 * @param aNextStep the next step after protocol creation
	 * @param aMessageList the message
	 * @param aBusinessRuleMessageList business rule message list
	 * @return Filled OTO
	 */
	public BCigdProtocolModificationResultOTO fillProtocolModificationResultOTO(
			BCigdProtocolModificationResultOTO aProtocolModificationResultOTO,
			BCcDataId aTransactionId,
			boolean aIsSuccess,
			BCnProtocolModificationStep aNextStep,
			List<BCiMessageOTO> aMessageList,
			List<BCiProtocolBusinessRuleMessageOTO> aBusinessRuleMessageList) {

		aMessageList.sort(Comparator.comparing(BCiMessageOTO::getMessageType));

		aProtocolModificationResultOTO.setTransactionId(aTransactionId);
		aProtocolModificationResultOTO.setSuccess(aIsSuccess);
		aProtocolModificationResultOTO.setNextStep(aNextStep);
		aProtocolModificationResultOTO.setMessageList(aMessageList);
		aProtocolModificationResultOTO.setBusinessRuleMessageList(aBusinessRuleMessageList);

		return aProtocolModificationResultOTO;
	}

	/**
	 * Fills {@link BCiProtocolStateModificationDataOTO}
	 *
	 * @param aProtocolStateModificationDataOTO TO to fill
	 * @param aProtocolEO protocol EO
	 * @param aProtocolStatePermissionLevel permission level
	 * @param aResponsibleUserGroupPermissionLevel permission level
	 * @param aInternalCommentPermissionLevel permission level
	 * @param aAvailableResponsibleUserGroupList available data
	 * @param aOpportunityDataOTO opportunity data OTO
	 * @return Filled TO
	 */
	public BCigdProtocolStateModificationDataOTO fillProtocolStateModificationDataOTO(
			BCigdProtocolStateModificationDataOTO aProtocolStateModificationDataOTO,
			BCcProtocolEO aProtocolEO,
			BCnPermissionLevel aProtocolStatePermissionLevel,
			BCnPermissionLevel aResponsibleUserGroupPermissionLevel,
			BCnPermissionLevel aInternalCommentPermissionLevel,
			List<BCnProtocolResponsibleUserGroup> aAvailableResponsibleUserGroupList,
			BCiOpportunityDataOTO aOpportunityDataOTO) {

		fillOpportunityAwareOTO(aProtocolStateModificationDataOTO, aOpportunityDataOTO);

		aProtocolStateModificationDataOTO.setProtocolId(aProtocolEO.getProtocolId());
		aProtocolStateModificationDataOTO.setChangeTimestamp(aProtocolEO.getChangeTimestamp());
		aProtocolStateModificationDataOTO.setProtocolState(aProtocolEO.getProtocolState());
		aProtocolStateModificationDataOTO.setResponsibleUserGroup(aProtocolEO.getResponsibleUserGroup());
		aProtocolStateModificationDataOTO.setInternalComment(aProtocolEO.getInternalComment());

		aProtocolStateModificationDataOTO.setProtocolStatePermissionLevel(aProtocolStatePermissionLevel);
		aProtocolStateModificationDataOTO.setResponsibleUserGroupPermissionLevel(aResponsibleUserGroupPermissionLevel);
		aProtocolStateModificationDataOTO.setInternalCommentPermissionLevel(aInternalCommentPermissionLevel);
		aProtocolStateModificationDataOTO.setAvailableResponsibleUserGroupList(aAvailableResponsibleUserGroupList);

		return aProtocolStateModificationDataOTO;
	}

	/**
	 * Fills {@link BCiProtocolStateModificationResultOTO}
	 *
	 * @param aProtocolStateModificationResultOTO TO to fill
	 * @param aIsSuccess is success
	 * @param aBusinessRuleMessageList business rule message list
	 * @return filled TO
	 */
	public BCigdProtocolStateModificationResultOTO fillProtocolStateModificationResultOTO(
			BCigdProtocolStateModificationResultOTO aProtocolStateModificationResultOTO,
			boolean aIsSuccess,
			List<BCiProtocolBusinessRuleMessageOTO> aBusinessRuleMessageList) {
		aProtocolStateModificationResultOTO.setSuccess(aIsSuccess);
		aProtocolStateModificationResultOTO.setMessage(null);
		aProtocolStateModificationResultOTO.setBusinessRuleMessageList(aBusinessRuleMessageList);

		return aProtocolStateModificationResultOTO;
	}

	/**
	 * Fills {@link BCiProtocolBusinessRuleMessageOTO}
	 *
	 * @param aProtocolBusinessRuleMessageOTO TO to fill
	 * @param aProtocolBusinessRuleValidationResult protocol business rule validation result
	 * @return filled OTO
	 */
	public BCigdProtocolBusinessRuleMessageOTO fillProtocolBusinessRuleMessageOTO(
			BCigdProtocolBusinessRuleMessageOTO aProtocolBusinessRuleMessageOTO,
			BCiProtocolBusinessRuleValidationResult aProtocolBusinessRuleValidationResult) {

		aProtocolBusinessRuleMessageOTO.setRuleType(aProtocolBusinessRuleValidationResult.getRuleType());
		aProtocolBusinessRuleMessageOTO.setMessageType(BCnMessageType.WARNING);
		aProtocolBusinessRuleMessageOTO.setSkippable(aProtocolBusinessRuleValidationResult.isSkippable());
		aProtocolBusinessRuleMessageOTO.setText(aProtocolBusinessRuleValidationResult.getMessage());

		return aProtocolBusinessRuleMessageOTO;
	}

	/**
	 * Fills {@link BCiProtocolDealerAccessDataOTO}
	 *
	 * @param aProtocolDealerAccessDataOTO TO to fill
	 * @param aProtocolEO Source data
	 * @param aDealerList List of selected dealers
	 * @param aAvailableProtocolDealerAccessTypeList the list of available protocol dealer access types
	 * @param aProtocolDealerAccessDataModificationPermissionLevel The permission level
	 * @param aOpportunityDataOTO opportunity data
	 * @return Filled TO
	 */
	public BCigdProtocolDealerAccessDataOTO fillProtocolDealerAccessDataOTO(
			BCigdProtocolDealerAccessDataOTO aProtocolDealerAccessDataOTO,
			BCcProtocolEO aProtocolEO,
			List<BCiProtocolDealerAccessItemOTO> aDealerList,
			List<BCnProtocolDealerAccessType> aAvailableProtocolDealerAccessTypeList,
			BCnPermissionLevel aProtocolDealerAccessDataModificationPermissionLevel,
			BCiOpportunityDataOTO aOpportunityDataOTO) {

		fillOpportunityAwareOTO(aProtocolDealerAccessDataOTO, aOpportunityDataOTO);

		aProtocolDealerAccessDataOTO.setProtocolId(aProtocolEO.getProtocolId());
		aProtocolDealerAccessDataOTO.setProtocolDealerAccessType(aProtocolEO.getProtocolDealerAccessType());
		aProtocolDealerAccessDataOTO.setDealerList(aDealerList);
		aProtocolDealerAccessDataOTO.setChangeTimestamp(aProtocolEO.getChangeTimestamp());

		aProtocolDealerAccessDataOTO.setAvailableProtocolDealerAccessType(aAvailableProtocolDealerAccessTypeList);

		aProtocolDealerAccessDataOTO.setProtocolDealerAccessDataModificationPermissionLevel(aProtocolDealerAccessDataModificationPermissionLevel);
		return aProtocolDealerAccessDataOTO;
	}

	/**
	 * Fills {@link BCiProtocolDealerAccessItemOTO}
	 *
	 * @param aProtocolDealerAccessItemOTO TO to fill
	 * @param aDealerInfoFiller dealer info filler
	 * @param aProtocolDealerAccessEO Source data
	 * @param aMinimalValidSince min valid since
	 * @param aMaximalValidUntil max valid until
	 * @param aIsDefaultValidityPeriod is default period
	 * @param aState the protocol dealerAccess state
	 * @param aDealerAccessDeactivationPermissionLevel the permission level
	 * @param aDealerAccessRemovalPermissionLevel the permission level
	 * @return Filled OTO
	 */
	public BCigdProtocolDealerAccessItemOTO fillProtocolDealerAccessItemOTO(
			BCigdProtocolDealerAccessItemOTO aProtocolDealerAccessItemOTO,
			Consumer<BCigdDealerInfoOTO> aDealerInfoFiller,
			BCcProtocolDealerAccessEO aProtocolDealerAccessEO,
			Date aMinimalValidSince,
			Date aMaximalValidUntil,
			boolean aIsDefaultValidityPeriod,
			BCnDataLifecycleState aState,
			BCnPermissionLevel aDealerAccessDeactivationPermissionLevel,
			BCnPermissionLevel aDealerAccessRemovalPermissionLevel) {

		fillProtocolDealerAccessItemOTO(
				aProtocolDealerAccessItemOTO,
				aDealerInfoFiller,
				aProtocolDealerAccessEO.getEffectiveValidSince(),
				aProtocolDealerAccessEO.getEffectiveValidUntil(),
				aMinimalValidSince,
				aMaximalValidUntil,
				aIsDefaultValidityPeriod,
				aState,
				aDealerAccessDeactivationPermissionLevel,
				aDealerAccessRemovalPermissionLevel);

		return aProtocolDealerAccessItemOTO;
	}

	/**
	 * Fills {@link BCiProtocolDealerAccessItemOTO}
	 *
	 * @param aProtocolDealerAccessItemOTO TO to fill
	 * @param aDealerInfoFiller dealer info filler
	 * @param aValidSince the "valid since"
	 * @param aValidUntil the "valid until"
	 * @param aMinimalValidSince minimal valid since
	 * @param aMaximalValidUntil maximal valid until
	 * @param aIsDefaultValidityPeriod is default validity period
	 * @param aState the state
	 * @param aDealerAccessDeactivationPermissionLevel the permission level
	 * @param aDealerAccessRemovalPermissionLevel the permission level
	 * @return Filled OTO
	 */
	public BCigdProtocolDealerAccessItemOTO fillProtocolDealerAccessItemOTO(
			BCigdProtocolDealerAccessItemOTO aProtocolDealerAccessItemOTO,
			Consumer<BCigdDealerInfoOTO> aDealerInfoFiller,
			Date aValidSince,
			Date aValidUntil,
			Date aMinimalValidSince,
			Date aMaximalValidUntil,
			boolean aIsDefaultValidityPeriod,
			BCnDataLifecycleState aState,
			BCnPermissionLevel aDealerAccessDeactivationPermissionLevel,
			BCnPermissionLevel aDealerAccessRemovalPermissionLevel) {

		aDealerInfoFiller.accept(aProtocolDealerAccessItemOTO);

		if (BCnDataLifecycleState.DELETED.equals(aState)) {
			aProtocolDealerAccessItemOTO.setValidSince(null);
			aProtocolDealerAccessItemOTO.setValidUntil(null);
		}
		else {
			aProtocolDealerAccessItemOTO.setValidSince(aValidSince);
			aProtocolDealerAccessItemOTO.setValidUntil(aValidUntil);
		}

		aProtocolDealerAccessItemOTO.setMinimalValidSince(aMinimalValidSince);
		aProtocolDealerAccessItemOTO.setMaximalValidUntil(aMaximalValidUntil);
		aProtocolDealerAccessItemOTO.setDefaultValidityPeriod(aIsDefaultValidityPeriod);
		aProtocolDealerAccessItemOTO.setState(aState);

		aProtocolDealerAccessItemOTO.setDealerAccessDeactivationPermissionLevel(aDealerAccessDeactivationPermissionLevel);
		aProtocolDealerAccessItemOTO.setDealerAccessRemovalPermissionLevel(aDealerAccessRemovalPermissionLevel);

		return aProtocolDealerAccessItemOTO;
	}

	/**
	 * Fills {@link BCiProtocolLeaserDataOTO}
	 *
	 * @param aProtocolLeaserDataOTO TO to fill
	 * @param aProtocolEO Source data
	 * @param aLeaserList List of selected leasers
	 * @param aProtocolLeaserTcoCodeFieldPermission field permission
	 * @param aProtocolLeaserDataModificationPermissionLevel The permission level
	 * @param aProtocolLeaserAddingPermissionLevel The permission level
	 * @return Filled TO
	 */
	public BCigdProtocolLeaserDataOTO fillProtocolLeaserDataOTO(
			BCigdProtocolLeaserDataOTO aProtocolLeaserDataOTO,
			BCcProtocolEO aProtocolEO,
			List<BCiProtocolLeaserItemOTO> aLeaserList,
			BCnPermissionLevel aProtocolLeaserTcoCodeFieldPermission,
			BCnPermissionLevel aProtocolLeaserDataModificationPermissionLevel,
			BCnPermissionLevel aProtocolLeaserAddingPermissionLevel) {

		aProtocolLeaserDataOTO.setProtocolId(aProtocolEO.getProtocolId());
		aProtocolLeaserDataOTO.setLeaserMandatory(aProtocolEO.isLeaserMandatory());
		aProtocolLeaserDataOTO.setLeaserList(aLeaserList);
		aProtocolLeaserDataOTO.setMaximalValidUntil(aProtocolEO.getValidUntil());
		aProtocolLeaserDataOTO.setChangeTimestamp(aProtocolEO.getChangeTimestamp());

		aProtocolLeaserDataOTO.setProtocolLeaserTcoCodeFieldPermissionLevel(aProtocolLeaserTcoCodeFieldPermission);

		aProtocolLeaserDataOTO.setProtocolLeaserDataModificationPermissionLevel(aProtocolLeaserDataModificationPermissionLevel);
		aProtocolLeaserDataOTO.setProtocolLeaserAddingPermissionLevel(aProtocolLeaserAddingPermissionLevel);
		return aProtocolLeaserDataOTO;
	}

	/**
	 * Fills {@link BCiProtocolLeaserItemOTO}
	 *
	 * @param aProtocolLeaserItemOTO TO to fill
	 * @param aProtocolLeaserEO Source data
	 * @param aMinimalValidSince min valid since
	 * @param aMaximalValidUntil max valid until
	 * @param aIsDefaultValidityPeriod is default period
	 * @param aState the protocol leaser state
	 * @param aTcoCode tco code
	 * @param aLeaserDeactivationPermissionLevel the permission level
	 * @param aLeaserRemovalPermissionLevel the permission level
	 * @return Filled OTO
	 */
	public BCigdProtocolLeaserItemOTO fillProtocolLeaserItemOTO(
			BCigdProtocolLeaserItemOTO aProtocolLeaserItemOTO,
			BCcProtocolLeaserEO aProtocolLeaserEO,
			Date aMinimalValidSince,
			Date aMaximalValidUntil,
			boolean aIsDefaultValidityPeriod,
			BCnDataLifecycleState aState,
			String aTcoCode, BCnPermissionLevel aLeaserDeactivationPermissionLevel,
			BCnPermissionLevel aLeaserRemovalPermissionLevel) {

		BCcCustomerLeaserEO customerLeaserEO = aProtocolLeaserEO.getCustomerLeaser();

		fillProtocolLeaserItemOTO(
				aProtocolLeaserItemOTO,
				customerLeaserEO.getLeaserCustomer(),
				aProtocolLeaserEO.getEffectiveValidSince(),
				aProtocolLeaserEO.getEffectiveValidUntil(),
				aMinimalValidSince,
				aMaximalValidUntil,
				aIsDefaultValidityPeriod,
				aState,
				aTcoCode,
				aLeaserDeactivationPermissionLevel,
				aLeaserRemovalPermissionLevel);

		return aProtocolLeaserItemOTO;
	}

	/**
	 * Fills {@link BCiProtocolLeaserItemOTO}
	 *
	 * @param aProtocolLeaserItemOTO TO to fill
	 * @param aLeaserCustomerEO Source data
	 * @param aValidSince the "valid since"
	 * @param aValidUntil the "valid until"
	 * @param aMinimalValidSince minimal valid since
	 * @param aMaximalValidUntil maximal valid until
	 * @param aIsDefaultValidityPeriod is default validity period
	 * @param aState the state
	 * @param aTcoCode tco code
	 * @param aLeaserDeactivationPermissionLevel the permission level
	 * @param aLeaserRemovalPermissionLevel the permission level
	 * @return Filled OTO
	 */
	public BCigdProtocolLeaserItemOTO fillProtocolLeaserItemOTO(
			BCigdProtocolLeaserItemOTO aProtocolLeaserItemOTO,
			BCcCustomerEO aLeaserCustomerEO,
			Date aValidSince,
			Date aValidUntil,
			Date aMinimalValidSince,
			Date aMaximalValidUntil,
			boolean aIsDefaultValidityPeriod,
			BCnDataLifecycleState aState,
			String aTcoCode,
			BCnPermissionLevel aLeaserDeactivationPermissionLevel,
			BCnPermissionLevel aLeaserRemovalPermissionLevel) {

		if (BCnDataLifecycleState.DELETED.equals(aState)) {
			aProtocolLeaserItemOTO.setValidSince(null);
			aProtocolLeaserItemOTO.setValidUntil(null);
		}
		else {
			aProtocolLeaserItemOTO.setValidSince(aValidSince);
			aProtocolLeaserItemOTO.setValidUntil(aValidUntil);
		}

		aProtocolLeaserItemOTO.setLeaserId(aLeaserCustomerEO.getCustomerId());
		aProtocolLeaserItemOTO.setLeaserNationalIdent(aLeaserCustomerEO.getCustomerNationalIdent());
		aProtocolLeaserItemOTO.setLeaserLegalName(aLeaserCustomerEO.getCustomerLegalName());
		aProtocolLeaserItemOTO.setMinimalValidSince(aMinimalValidSince);
		aProtocolLeaserItemOTO.setMaximalValidUntil(aMaximalValidUntil);
		aProtocolLeaserItemOTO.setDefaultValidityPeriod(aIsDefaultValidityPeriod);
		aProtocolLeaserItemOTO.setState(aState);
		aProtocolLeaserItemOTO.setTcoCode(aTcoCode);

		aProtocolLeaserItemOTO.setLeaserDeactivationPermissionLevel(aLeaserDeactivationPermissionLevel);
		aProtocolLeaserItemOTO.setLeaserRemovalPermissionLevel(aLeaserRemovalPermissionLevel);

		return aProtocolLeaserItemOTO;
	}

	/**
	 * Fills {@link BCiProtocolHistoryBrowseViewOTO}
	 *
	 * @param aProtocolHistoryBrowseViewOTO protocol history browse view OTO
	 * @param aProtocolHistoryList protocol history browse data
	 * @param aTotalCount total count
	 * @param aProtocolHistoryListExportPermissionLevel the permission level
	 * @param aViewProtocolRequestListPermissionLevel the permission level
	 * @param aViewFinancialApprovalListPermissionLevel the permission level
	 * @return filled protocol history OTO
	 */
	public BCigdProtocolHistoryBrowseViewOTO fillProtocolHistoryBrowseViewOTO(
			BCigdProtocolHistoryBrowseViewOTO aProtocolHistoryBrowseViewOTO,
			List<BCiProtocolHistoryItemOTO> aProtocolHistoryList,
			Long aTotalCount,
			BCnPermissionLevel aProtocolHistoryListExportPermissionLevel,
			BCnPermissionLevel aViewProtocolRequestListPermissionLevel,
			BCnPermissionLevel aViewFinancialApprovalListPermissionLevel) {

		fillBaseDataList(aProtocolHistoryBrowseViewOTO, aProtocolHistoryList, aTotalCount);

		aProtocolHistoryBrowseViewOTO.setProtocolHistoryListExportPermissionLevel(aProtocolHistoryListExportPermissionLevel);
		aProtocolHistoryBrowseViewOTO.setViewProtocolRequestListPermissionLevel(aViewProtocolRequestListPermissionLevel);
		aProtocolHistoryBrowseViewOTO.setViewFinancialApprovalListPermissionLevel(aViewFinancialApprovalListPermissionLevel);

		return aProtocolHistoryBrowseViewOTO;
	}

	/**
	 * Fills {@link BCiProtocolReportInfoItemOTO}
	 *
	 * @param aProtocolReportInfoItemOTO TO to fill
	 * @param aProtocolEO protocol EO
	 * @param aProtocolValidityRange the protocol validity range
	 * @param aProtocolReportState protocol report state
	 * @param aIsSelected is selected
	 * @return filled OTO
	 */
	public BCigdProtocolReportInfoItemOTO fillProtocolReportInfoItemOTO(
			BCigdProtocolReportInfoItemOTO aProtocolReportInfoItemOTO,
			BCcProtocolEO aProtocolEO,
			BCcDateRange aProtocolValidityRange,
			BCnProtocolReportState aProtocolReportState,
			Boolean aIsSelected) {

		BCcProtocolTypeEO protocolTypeEO = aProtocolEO.getProtocolBaseCondition().getProtocolType();
		BCnProtocolState protocolState = aProtocolEO.getProtocolState();

		BCnProtocolReportProtocolStateColor protocolStateColor;
		if (!protocolState.isOpen()) {
			protocolStateColor = BCnProtocolReportProtocolStateColor.RED;
		}
		else if (BCnProtocolState.RELEASED.equals(protocolState) || BCnProtocolState.ACTIVE.equals(protocolState)) {
			protocolStateColor = BCnProtocolReportProtocolStateColor.GREEN;
		}
		else {
			protocolStateColor = BCnProtocolReportProtocolStateColor.YELLOW;
		}

		aProtocolReportInfoItemOTO.setProtocolId(aProtocolEO.getProtocolId());
		aProtocolReportInfoItemOTO.setSelected(Boolean.TRUE.equals(aIsSelected));
		aProtocolReportInfoItemOTO.setProtocolCode(aProtocolEO.getProtocolCode());
		aProtocolReportInfoItemOTO.setMandant(protocolTypeEO.getMarketMandant().getMandant().getMandant());
		aProtocolReportInfoItemOTO.setProtocolTypeName(protocolTypeEO.getProtocolTypeName());
		aProtocolReportInfoItemOTO.setProtocolState(protocolState);
		aProtocolReportInfoItemOTO.setProtocolStateColor(protocolStateColor);
		aProtocolReportInfoItemOTO.setValidSince(aProtocolValidityRange.getStartDate());
		aProtocolReportInfoItemOTO.setValidUntil(aProtocolValidityRange.getEndDate());
		aProtocolReportInfoItemOTO.setProtocolReportState(aProtocolReportState);

		return aProtocolReportInfoItemOTO;
	}

	/**
	 * Fills {@link BCiProtocolReportDataOTO}
	 *
	 * @param aProtocolReportDataOTO TO to fill
	 * @param aTemplateMarketEO the template market
	 * @param aLanguageEO language
	 * @param aReportLocale the report locale
	 * @param aReportFormattingLocale the report formatting locale
	 * @param aProtocolEO protocol EO
	 * @param aProtocolValidityRange validity range
	 * @param aLeaserCustomerEO leaser customer EO
	 * @param aOwnerUserEO user EO
	 * @param aCurrentDate current date
	 * @param aCurrentUserEO current user
	 * @param aPromoCodes promo codes
	 * @param aIsDiscountWithOptions is discount with options
	 * @param aIsValidityPeriodFilterUsedForCarModels excluded car model exists
	 * @param aFilterValidSince filter valid since
	 * @param aFilterValidUntil filter valid until
	 * @param aProtocolCarModelList car model list
	 * @param aProtocolDealerList dealer list
	 * @param aProtocolBuybackList buyback list
	 * @param aProtocolLeaserList leaser list
	 * @param aProtocolBenefitList benefit list
	 * @param aProtocolCarModelDiscountList protocol car model discount list
	 * @return Filled OTO
	 */
	public BCigdProtocolReportDataOTO fillProtocolReportDataOTO(
			BCigdProtocolReportDataOTO aProtocolReportDataOTO,
			BCcMarketEO aTemplateMarketEO,
			BCcLanguageEO aLanguageEO,
			Locale aReportLocale,
			Locale aReportFormattingLocale,
			BCcProtocolEO aProtocolEO,
			BCcDateRange aProtocolValidityRange,
			BCcCustomerEO aLeaserCustomerEO,
			BCcUserEO aOwnerUserEO,
			Date aCurrentDate,
			BCcUserEO aCurrentUserEO,
			String aPromoCodes,
			Boolean aIsDiscountWithOptions,
			Boolean aIsValidityPeriodFilterUsedForCarModels,
			Date aFilterValidSince,
			Date aFilterValidUntil,
			List<BCiProtocolCarModelReportItemOTO> aProtocolCarModelList,
			List<BCiProtocolDealerReportItemOTO> aProtocolDealerList,
			List<BCiProtocolBuybackReportItemOTO> aProtocolBuybackList,
			List<BCiProtocolLeaserReportItemOTO> aProtocolLeaserList,
			List<BCiProtocolBenefitReportItemOTO> aProtocolBenefitList,
			List<BCiProtocolCarModelDiscountReportItemOTO> aProtocolCarModelDiscountList) {

		BCcCustomerEO customerEO = aProtocolEO.getCustomer();
		BCcProtocolTypeEO protocolType = aProtocolEO.getProtocolBaseCondition().getProtocolType();
		BCcMandantEO mandantEO = protocolType.getMarketMandant().getMandant();
		BCnMandant mandant = mandantEO.getMandant();

		String backColor = null;
		boolean isColorSet = false;

		if (BCnMandant.PEUGEOT.equals(mandant)) {
			backColor = BCsCommonConsts.PEUGEOT_COLOR;
			isColorSet = true;
		}
		else if (BCnMandant.CITROEN.equals(mandant)) {
			backColor = BCsCommonConsts.CITROEN_COLOR;
			isColorSet = true;
		}
		else if (BCnMandant.DS.equals(mandant)) {
			backColor = BCsCommonConsts.DS_COLOR;
			isColorSet = true;
		}
		else if (BCnMandant.OPEL.equals(mandant)) {
			backColor = BCsCommonConsts.OPEL_COLOR;
			isColorSet = true;
		}

		String protocolOwnerEmail = aOwnerUserEO != null ? aOwnerUserEO.getEmail() : null;
		String protocolOwnerPhone = aOwnerUserEO != null ? aOwnerUserEO.getPhone() : null;

		ArrayList<String> protocolReportSectionList = new ArrayList<>();
		if (aProtocolEO.getComment() != null) {
			protocolReportSectionList.add(BCnProtocolReportSection.COMMENT.name());
		}

		if (BCnProtocolSalesType.DIRECT.equals(protocolType.getProtocolSalesType())) {
			protocolReportSectionList.add(BCnProtocolReportSection.ORDERED_NSC.name());
		}
		else if (BCnProtocolSalesType.INDIRECT.equals(protocolType.getProtocolSalesType())) {
			protocolReportSectionList.add(BCnProtocolReportSection.ORDERED_BRAND.name());
		}

		if (!BCnProtocolBuybackType.NO_BUYBACK.equals(protocolType.getProtocolBuybackType())) {
			protocolReportSectionList.add(BCnProtocolReportSection.BUY_BACK.name());
		}

		if (BCnProtocolLevel.NATIONAL.equals(protocolType.getProtocolLevel())) {
			protocolReportSectionList.add(BCnProtocolReportSection.NATIONAL_PROTOCOL.name());
		}
		else if (BCnProtocolLevel.LOCAL.equals(protocolType.getProtocolLevel())) {
			protocolReportSectionList.add(BCnProtocolReportSection.LOCAL_PROTOCOL.name());
		}

		BCcMarketEO marketEO = customerEO.getMarket();

		String marketPreposition = "";
		if (marketEO.getMarketCode().equals("GB")) {
			marketPreposition = "the";
		}

		fillCommonLocalizedReportDataOTO(aProtocolReportDataOTO, aTemplateMarketEO, marketEO, aLanguageEO);

		aProtocolReportDataOTO.setCurrentDate(BCsCommonUtils.formatDateTime(
				aCurrentDate,
				"dd/MM/yyyy",
				BCsLocaleContextHolder.getTimeZone(),
				aReportFormattingLocale));
		aProtocolReportDataOTO.setCurrentUserName(BCsCommonUtils.resolveDisplayName(
				aCurrentUserEO.getFirstName(),
				aCurrentUserEO.getLastName()));
		aProtocolReportDataOTO.setOrderedNscSectionText(
				marketPreposition + " " + BCsCommonUtils.coalesce(marketEO.getNscName(), marketEO.getMarketName()));
		aProtocolReportDataOTO.setMandantName(BCsLocalizator.getText(mandant.getLocalizationKey(), aReportLocale));
		aProtocolReportDataOTO.setCustomerLegalName(customerEO.getCustomerLegalName());
		aProtocolReportDataOTO.setCustomerNationalIdent(customerEO.getCustomerNationalIdent());
		aProtocolReportDataOTO.setCustomerNationalIdentType(
				marketEO.getCustomerNationalIdentName() == null ? "NIF" : marketEO.getCustomerNationalIdentName());
		aProtocolReportDataOTO.setStreetNumber(customerEO.getStreetNumber());
		aProtocolReportDataOTO.setStreet(customerEO.getStreet());
		aProtocolReportDataOTO.setCity(customerEO.getCity());
		aProtocolReportDataOTO.setZip(customerEO.getZip());
		aProtocolReportDataOTO.setLeaserName(aLeaserCustomerEO != null ? aLeaserCustomerEO.getCustomerLegalName() : null);

		aProtocolReportDataOTO.setProtocolCode(aProtocolEO.getProtocolCode());
		aProtocolReportDataOTO.setValidSinceValue(BCsCommonUtils.formatShortDate(
				aProtocolValidityRange.getStartDate(),
				BCsLocaleContextHolder.getTimeZone(),
				aReportFormattingLocale));
		aProtocolReportDataOTO.setValidUntilValue(BCsCommonUtils.formatShortDate(
				aProtocolValidityRange.getEndDate(),
				BCsLocaleContextHolder.getTimeZone(),
				aReportFormattingLocale));
		aProtocolReportDataOTO.setProtocolOwnerName(resolveDisplayName(aOwnerUserEO));
		aProtocolReportDataOTO.setProtocolOwnerEmail(protocolOwnerEmail);
		aProtocolReportDataOTO.setProtocolOwnerPhone(protocolOwnerPhone);
		aProtocolReportDataOTO.setProtocolComment(aProtocolEO.getComment());

		aProtocolReportDataOTO.setIsColorSet(isColorSet);
		aProtocolReportDataOTO.setForeColor("#FFFFFF");
		aProtocolReportDataOTO.setBackColor(backColor);

		aProtocolReportDataOTO.setSalesType(BCsLocalizator.getText(protocolType.getProtocolSalesType().getLocalizationKey(), aReportLocale));
		aProtocolReportDataOTO.setPromoCodes(aPromoCodes);

		aProtocolReportDataOTO.setIsDiscountWithOptions(aIsDiscountWithOptions);
		aProtocolReportDataOTO.setExcludedCarModelExists(aIsValidityPeriodFilterUsedForCarModels);
		aProtocolReportDataOTO.setFilterValidSinceValue(aFilterValidSince == null ? null : BCsCommonUtils.formatDateTime(
				aFilterValidSince,
				"dd/MM/yyyy",
				BCsLocaleContextHolder.getTimeZone(),
				aReportFormattingLocale));
		aProtocolReportDataOTO.setFilterValidUntilValue(aFilterValidUntil == null ? null : BCsCommonUtils.formatDateTime(
				aFilterValidUntil,
				"dd/MM/yyyy",
				BCsLocaleContextHolder.getTimeZone(),
				aReportFormattingLocale));

		aProtocolReportDataOTO.setProtocolReportSectionList(protocolReportSectionList);

		aProtocolReportDataOTO.setProtocolCarModelList(aProtocolCarModelList);
		aProtocolReportDataOTO.setProtocolDealerList(aProtocolDealerList);
		aProtocolReportDataOTO.setProtocolBuybackList(aProtocolBuybackList);
		aProtocolReportDataOTO.setProtocolLeaserList(aProtocolLeaserList);
		aProtocolReportDataOTO.setProtocolBenefitList(aProtocolBenefitList);
		aProtocolReportDataOTO.setProtocolCarModelDiscountList(aProtocolCarModelDiscountList);

		return aProtocolReportDataOTO;
	}

	/**
	 * Fills {@link BCiProtocolCarModelReportItemOTO}
	 *
	 * @param aProtocolCarModelReportItemOTO TO to fill
	 * @param aProtocolCarModelEO protocol car model EO
	 * @param aValidityRange validity range
	 * @param aReportFormattingLocale the report formatting locale
	 * @return Filled TO
	 */
	public BCigdProtocolCarModelReportItemOTO fillProtocolCarModelReportItemOTO(
			BCigdProtocolCarModelReportItemOTO aProtocolCarModelReportItemOTO,
			BCcProtocolCarModelEO aProtocolCarModelEO,
			BCcDateRange aValidityRange,
			Locale aReportFormattingLocale) {

		BCcCarModelEO carModelEO = aProtocolCarModelEO.getProtocolBaseConditionCarModel().getCarModel();

		aProtocolCarModelReportItemOTO.setCarModelName(carModelEO.getCarModelName());
		aProtocolCarModelReportItemOTO.setDiscount(aProtocolCarModelEO.getDiscount());
		aProtocolCarModelReportItemOTO.setCarCount(aProtocolCarModelEO.getCarCount());
		aProtocolCarModelReportItemOTO.setValidSinceValue(BCsCommonUtils.formatShortDate(
				aValidityRange.getStartDate(),
				BCsLocaleContextHolder.getTimeZone(),
				aReportFormattingLocale));
		aProtocolCarModelReportItemOTO.setValidUntilValue(BCsCommonUtils.formatShortDate(
				aValidityRange.getEndDate(),
				BCsLocaleContextHolder.getTimeZone(),
				aReportFormattingLocale));
		aProtocolCarModelReportItemOTO.setWithOptions(BCnDiscountType.DISCOUNT_WITH_OPTIONS.equals(aProtocolCarModelEO.getDiscountType()));

		return aProtocolCarModelReportItemOTO;
	}

	/**
	 * Fills {@link BCiProtocolDealerReportItemOTO}
	 *
	 * @param aProtocolDealerReportItemOTO TO to fill
	 * @param aProtocolDealerAccessEO protocol dealer access EO
	 * @param aReportFormattingLocale the report formatting locale
	 * @return Filled TO
	 */
	public BCigdProtocolDealerReportItemOTO fillProtocolDealerReportItemOTO(
			BCigdProtocolDealerReportItemOTO aProtocolDealerReportItemOTO,
			BCcProtocolDealerAccessEO aProtocolDealerAccessEO,
			Locale aReportFormattingLocale) {

		BCcDealerEO dealerEO = aProtocolDealerAccessEO.getDealer();

		aProtocolDealerReportItemOTO.setDealerNumber(dealerEO.getDealerNumber());
		aProtocolDealerReportItemOTO.setDealerName(dealerEO.getDealerName());
		aProtocolDealerReportItemOTO.setCity(dealerEO.getCity());
		aProtocolDealerReportItemOTO.setZip(dealerEO.getZip());
		aProtocolDealerReportItemOTO.setValidSinceValue(BCsCommonUtils.formatShortDate(
				aProtocolDealerAccessEO.getEffectiveValidSince(),
				BCsLocaleContextHolder.getTimeZone(),
				aReportFormattingLocale));
		aProtocolDealerReportItemOTO.setValidUntilValue(BCsCommonUtils.formatShortDate(
				aProtocolDealerAccessEO.getEffectiveValidUntil(),
				BCsLocaleContextHolder.getTimeZone(),
				aReportFormattingLocale));

		return aProtocolDealerReportItemOTO;
	}

	/**
	 * Fills {@link BCiProtocolBuybackReportItemOTO}
	 *
	 * @param aProtocolBuybackReportItemOTO TO to fill
	 * @param aCarModelDescription car model description
	 * @param aMinimalRetentionInMonths minimal retention in months
	 * @param aMaximalMileage maximal mileage
	 * @return Filled TO
	 */
	public BCigdProtocolBuybackReportItemOTO fillProtocolBuybackReportItemOTO(
			BCigdProtocolBuybackReportItemOTO aProtocolBuybackReportItemOTO,
			String aCarModelDescription,
			Integer aMinimalRetentionInMonths,
			Integer aMaximalMileage) {

		aProtocolBuybackReportItemOTO.setCarModelDescription(aCarModelDescription);
		aProtocolBuybackReportItemOTO.setMinimalRetentionInMonths(aMinimalRetentionInMonths);
		aProtocolBuybackReportItemOTO.setMaximalMileage(aMaximalMileage);

		return aProtocolBuybackReportItemOTO;
	}

	/**
	 * Fills {@link BCiProtocolLeaserReportItemOTO}
	 *
	 * @param aProtocolLeaserReportItemOTO TO to fill
	 * @param aProtocolLeaserEO protocol leaser EO
	 * @param aReportFormattingLocale preferred locale
	 * @return Filled TO
	 */
	public BCigdProtocolLeaserReportItemOTO fillProtocolLeaserReportItemOTO(
			BCigdProtocolLeaserReportItemOTO aProtocolLeaserReportItemOTO,
			BCcProtocolLeaserEO aProtocolLeaserEO,
			Locale aReportFormattingLocale) {

		BCcCustomerEO customerEO = aProtocolLeaserEO.getCustomerLeaser().getLeaserCustomer();

		aProtocolLeaserReportItemOTO.setLeaserName(customerEO.getCustomerLegalName());
		aProtocolLeaserReportItemOTO.setValidSinceValue(BCsCommonUtils.formatShortDate(
				aProtocolLeaserEO.getEffectiveValidSince(),
				BCsLocaleContextHolder.getTimeZone(),
				aReportFormattingLocale));
		aProtocolLeaserReportItemOTO.setValidUntilValue(BCsCommonUtils.formatShortDate(
				aProtocolLeaserEO.getEffectiveValidUntil(),
				BCsLocaleContextHolder.getTimeZone(),
				aReportFormattingLocale));

		return aProtocolLeaserReportItemOTO;
	}

	/**
	 * Fills {@link BCiProtocolBenefitReportItemOTO}
	 *
	 * @param aProtocolBenefitReportItemOTO TO to fill
	 * @param aProtocolBenefitEO protocol benefit EO
	 * @return Filled TO
	 */
	public BCigdProtocolBenefitReportItemOTO fillProtocolBenefitReportItemOTO(
			BCigdProtocolBenefitReportItemOTO aProtocolBenefitReportItemOTO,
			BCcProtocolBenefitEO aProtocolBenefitEO) {

		aProtocolBenefitReportItemOTO.setBenefitName(
				aProtocolBenefitEO.getBenefit() == null ? aProtocolBenefitEO.getBenefitName() : aProtocolBenefitEO.getBenefit().getBenefitName());
		aProtocolBenefitReportItemOTO.setDescription(aProtocolBenefitEO.getDescription());

		return aProtocolBenefitReportItemOTO;
	}

	/**
	 * Fills {@link BCiProtocolCarModelDiscountReportItemOTO}
	 *
	 * @param aProtocolCarModelDiscountReportItemOTO TO to fill
	 * @param aProtocolCarModelEO protocol car model EO
	 * @param aDiscount discount
	 * @param aIsDiscountWithOptions is discount with options
	 * @param aProtocolCarModelOptionList protocol car model option report item list
	 * @return Filled TO
	 */
	public BCigdProtocolCarModelDiscountReportItemOTO fillProtocolCarModelDiscountReportItemOTO(
			BCigdProtocolCarModelDiscountReportItemOTO aProtocolCarModelDiscountReportItemOTO,
			BCcProtocolCarModelEO aProtocolCarModelEO,
			BigDecimal aDiscount,
			Boolean aIsDiscountWithOptions,
			List<BCiProtocolCarModelOptionReportItemOTO> aProtocolCarModelOptionList) {

		BCcCarModelEO carModelEO = aProtocolCarModelEO.getProtocolBaseConditionCarModel().getCarModel();

		aProtocolCarModelDiscountReportItemOTO.setCarModelName(carModelEO.getCarModelName());
		aProtocolCarModelDiscountReportItemOTO.setDiscount(aDiscount);
		aProtocolCarModelDiscountReportItemOTO.setIsDiscountWithOptions(aIsDiscountWithOptions);
		aProtocolCarModelDiscountReportItemOTO.setProtocolCarModelOptionList(aProtocolCarModelOptionList);

		return aProtocolCarModelDiscountReportItemOTO;
	}

	/**
	 * Fills {@link BCiProtocolCarModelOptionReportItemOTO}
	 *
	 * @param aProtocolCarModelOptionReportItemOTO TO to fill
	 * @param aProtocolCarModelOptionEO protocol car model option EO
	 * @return Filled TO
	 */
	public BCigdProtocolCarModelOptionReportItemOTO fillProtocolCarModelOptionReportItemOTO(
			BCigdProtocolCarModelOptionReportItemOTO aProtocolCarModelOptionReportItemOTO,
			BCcProtocolCarModelOptionEO aProtocolCarModelOptionEO) {

		BCcExternalCarModelOptionEO externalCarModelOptionEO = aProtocolCarModelOptionEO.getCarModelOption().getExternalCarModelOption();

		BCcProtocolEO protocolEO = aProtocolCarModelOptionEO.getProtocolCarModel().getProtocol();

		aProtocolCarModelOptionReportItemOTO.setCarModelOptionCode(externalCarModelOptionEO.getCarModelOptionCode());
		aProtocolCarModelOptionReportItemOTO.setCarModelOptionName(externalCarModelOptionEO.getCarModelOptionName());
		aProtocolCarModelOptionReportItemOTO.setEffectiveDiscountValue(aProtocolCarModelOptionEO.getDiscount() != null
				? aProtocolCarModelOptionEO.getDiscount()
				: aProtocolCarModelOptionEO.getDiscountAmount());
		aProtocolCarModelOptionReportItemOTO.setDiscount(aProtocolCarModelOptionEO.getDiscount());
		aProtocolCarModelOptionReportItemOTO.setDiscountAmount(aProtocolCarModelOptionEO.getDiscountAmount());
		aProtocolCarModelOptionReportItemOTO.setSymbol(aProtocolCarModelOptionEO.getDiscount() != null
				? "%"
				: protocolEO.getMarket().getCurrency().getCurrencySymbol());

		return aProtocolCarModelOptionReportItemOTO;
	}

	/**
	 * Fills {@link BCiProtocolCarModelVersionReportDataOTO}
	 *
	 * @param aProtocolCarModelVersionReportDataOTO OTO to fill
	 * @param aCustomerEO customer
	 * @param aProtocolCarModelVersionList protocol car model version list
	 * @return filled OTO
	 */
	public BCigdProtocolCarModelVersionReportDataOTO fillProtocolCarModelVersionReportDataOTO(
			BCigdProtocolCarModelVersionReportDataOTO aProtocolCarModelVersionReportDataOTO,
			BCcCustomerEO aCustomerEO,
			List<BCiProtocolCarModelVersionReportItemOTO> aProtocolCarModelVersionList) {

		BCcCurrencyEO currencyEO = aCustomerEO.getMarket().getCurrency();

		aProtocolCarModelVersionReportDataOTO.setCustomerCode(aCustomerEO.getCustomerCode());
		aProtocolCarModelVersionReportDataOTO.setCurrencySymbol(currencyEO.getCurrencySymbol());
		aProtocolCarModelVersionReportDataOTO.setProtocolCarModelVersionList(aProtocolCarModelVersionList);

		return aProtocolCarModelVersionReportDataOTO;
	}

	/**
	 * Fills {@link BCiProtocolCarModelVersionReportItemOTO}
	 *
	 * @param aProtocolCarModelVersionReportItemOTO OTO to fill
	 * @param aProtocolCarModelEO protocol car model version EO
	 * @param aCarModelVersionEO car model version EO
	 * @return filled OTO
	 */
	public BCigdProtocolCarModelVersionReportItemOTO fillProtocolCarModelVersionReportItemOTO(
			BCigdProtocolCarModelVersionReportItemOTO aProtocolCarModelVersionReportItemOTO,
			BCcProtocolCarModelEO aProtocolCarModelEO,
			BCcCarModelVersionEO aCarModelVersionEO) {

		BCcProtocolEO protocolEO = aProtocolCarModelEO.getProtocol();
		BCcCustomerEO customerEO = protocolEO.getCustomer();

		BCcProtocolBaseConditionEO protocolBaseConditionEO = protocolEO.getProtocolBaseCondition();
		BCcProtocolTypeEO protocolTypeEO = protocolBaseConditionEO.getProtocolType();

		BCcProtocolBaseConditionCarModelEO protocolBaseConditionCarModelEO = aProtocolCarModelEO.getProtocolBaseConditionCarModel();
		BCcCarModelEO carModelEO = protocolBaseConditionCarModelEO.getCarModel();

		BCcExternalCarModelVersionEO externalCarModelVersionEO = aCarModelVersionEO.getExternalCarModelVersion();
		BCcExternalCapReferenceEO externalCapReferenceEO = externalCarModelVersionEO.getExternalCapReference();

		BCnDiscountType discountType = aProtocolCarModelEO.getDiscountType();

		BigDecimal carModelOptionDiscount = BCnDiscountType.DISCOUNT_WITHOUT_OPTIONS.equals(discountType)
				? BigDecimal.ZERO
				: aProtocolCarModelEO.getDiscount();
		boolean manualCarModelOptionDiscountExist = !aProtocolCarModelEO.getProtocolCarModelOptionCollection().isEmpty();

		List<BCcProtocolCarModelOptionEO> protocolCarModelOptionList = aProtocolCarModelEO.getProtocolCarModelOptionCollection().stream()
				.filter(e -> BCsCommonDaoConsts.METALLIC_COLOR_OPTION_CODE.equals(e.getCarModelOption().getExternalCarModelOption().getCarModelOptionCode()))
				.collect(Collectors.toList());

		BigDecimal metallicPaintDiscount = protocolCarModelOptionList.stream()
				.map(BCcProtocolCarModelOptionEO::getDiscount)
				.filter(Objects::nonNull)
				.findAny()
				.orElse(null);

		BigDecimal metallicPaintDiscountAmount = protocolCarModelOptionList.stream()
				.map(BCcProtocolCarModelOptionEO::getDiscountAmount)
				.filter(Objects::nonNull)
				.findAny()
				.orElse(null);

		aProtocolCarModelVersionReportItemOTO.setCustomerCode(customerEO.getCustomerCode());
		aProtocolCarModelVersionReportItemOTO.setCustomerLegalName(customerEO.getCustomerLegalName());
		aProtocolCarModelVersionReportItemOTO.setProtocolCode(protocolEO.getProtocolCode());
		aProtocolCarModelVersionReportItemOTO.setMandant(protocolEO.getMandant().getMandant());
		aProtocolCarModelVersionReportItemOTO.setProtocolValidSince(protocolEO.getValidSince());
		aProtocolCarModelVersionReportItemOTO.setProtocolValidUntil(protocolEO.getValidUntil());
		aProtocolCarModelVersionReportItemOTO.setProtocolLevel(protocolTypeEO.getProtocolLevel());
		aProtocolCarModelVersionReportItemOTO.setSalesType(protocolTypeEO.getProtocolSalesType());
		aProtocolCarModelVersionReportItemOTO.setCarModelCode(carModelEO.getCarModelCode());
		aProtocolCarModelVersionReportItemOTO.setCarModelName(carModelEO.getCarModelName());
		aProtocolCarModelVersionReportItemOTO.setValidSince(aProtocolCarModelEO.getValidSince());
		aProtocolCarModelVersionReportItemOTO.setValidUntil(aProtocolCarModelEO.getValidUntil());
		aProtocolCarModelVersionReportItemOTO.setDiscountAmount(null);
		aProtocolCarModelVersionReportItemOTO.setDiscount(aProtocolCarModelEO.getDiscount());
		aProtocolCarModelVersionReportItemOTO.setCarModelVersionName(externalCarModelVersionEO.getCarModelVersionName());
		aProtocolCarModelVersionReportItemOTO.setCarModelVersionCode(externalCarModelVersionEO.getCarModelVersionCode());
		aProtocolCarModelVersionReportItemOTO.setMetallicPaintDiscount(metallicPaintDiscount);
		aProtocolCarModelVersionReportItemOTO.setMetallicPaintDiscountAmount(metallicPaintDiscountAmount);
		aProtocolCarModelVersionReportItemOTO.setCarModelOptionDiscount(carModelOptionDiscount);
		aProtocolCarModelVersionReportItemOTO.setManualCarModelOptionDiscountExist(manualCarModelOptionDiscountExist);
		aProtocolCarModelVersionReportItemOTO.setCapIdent(getValueOrNull(externalCapReferenceEO, BCcExternalCapReferenceEO::getCapIdent));
		aProtocolCarModelVersionReportItemOTO.setCapCode(getValueOrNull(externalCapReferenceEO, BCcExternalCapReferenceEO::getCapCode));
		aProtocolCarModelVersionReportItemOTO.setCapReferenceEffectiveDate(externalCarModelVersionEO.getExternalCapReferenceEffectiveDate());
		aProtocolCarModelVersionReportItemOTO.setCapModelDescription(getValueOrNull(
				externalCapReferenceEO,
				BCcExternalCapReferenceEO::getCapModelDescription));
		aProtocolCarModelVersionReportItemOTO.setDerivativeDescription(getValueOrNull(
				externalCapReferenceEO,
				BCcExternalCapReferenceEO::getDerivativeDescription));
		aProtocolCarModelVersionReportItemOTO.setLatestCarModelYear(getValueOrNull(
				externalCapReferenceEO,
				BCcExternalCapReferenceEO::getLatestCarModelYear));

		return aProtocolCarModelVersionReportItemOTO;
	}

	/**
	 * Fills {@link BCiProtocolOverlappingFixConfigurationOTO}
	 *
	 * @param aProtocolOverlappingFixConfigurationOTO TO to fill
	 * @param aMarketEO market
	 * @param aMandantKeyValueOTO mandant
	 * @param aAvailableMandantKeyValueList available mandant key value list
	 * @return filled TO
	 */
	public BCigdProtocolOverlappingFixConfigurationOTO fillProtocolOverlappingFixConfigurationOTO(
			BCigdProtocolOverlappingFixConfigurationOTO aProtocolOverlappingFixConfigurationOTO,
			BCcMarketEO aMarketEO,
			BCiMandantKeyValueOTO aMandantKeyValueOTO,
			List<BCiMandantKeyValueOTO> aAvailableMandantKeyValueList) {

		aProtocolOverlappingFixConfigurationOTO.setMandant(aMandantKeyValueOTO);
		aProtocolOverlappingFixConfigurationOTO.setMarketId(aMarketEO != null ? aMarketEO.getMarketId() : null);
		aProtocolOverlappingFixConfigurationOTO.setCustomer(null);
		aProtocolOverlappingFixConfigurationOTO.setAvailableMandantList(aAvailableMandantKeyValueList);

		return aProtocolOverlappingFixConfigurationOTO;
	}

	/**
	 * Fills {@link BCiProtocolOverlappingFixReportOTO}
	 *
	 * @param aProtocolOverlappingFixReportOTO TO to fill
	 * @param aMarketMandantEO market mandant
	 * @param aProtocolOverlappingFixReportItemList protocol overlapping fix report item list
	 * @return filled TO
	 */
	public BCigdProtocolOverlappingFixReportOTO fillProtocolOverlappingFixReportOTO(
			BCigdProtocolOverlappingFixReportOTO aProtocolOverlappingFixReportOTO,
			BCcMarketMandantEO aMarketMandantEO,
			List<BCiProtocolOverlappingFixReportItemOTO> aProtocolOverlappingFixReportItemList) {

		aProtocolOverlappingFixReportOTO.setMandant(aMarketMandantEO.getMandant().getMandant());
		aProtocolOverlappingFixReportOTO.setResultList(aProtocolOverlappingFixReportItemList);

		return aProtocolOverlappingFixReportOTO;
	}

	/**
	 * Fills {@link BCiProtocolOverlappingFixReportItemOTO}
	 *
	 * @param aProtocolOverlappingFixReportItemOTO TO to fill
	 * @param aProtocolEO protocol EO
	 * @param aOriginalProtocolState original protocol state
	 * @param aOriginalValidSince original valid since
	 * @param aOriginalValidUntil original valid until
	 * @return filled TO
	 */
	public BCigdProtocolOverlappingFixReportItemOTO fillProtocolOverlappingFixReportItemOTO(
			BCigdProtocolOverlappingFixReportItemOTO aProtocolOverlappingFixReportItemOTO,
			BCcProtocolEO aProtocolEO,
			BCnProtocolState aOriginalProtocolState,
			Date aOriginalValidSince,
			Date aOriginalValidUntil) {

		BCcCustomerEO customerEO = aProtocolEO.getCustomer();

		String promoCodes = aProtocolEO.getProtocolPromoCodeCollection().stream().map(e -> e.getPromoCode().getPromoCode()).collect(Collectors.joining(
				","));

		aProtocolOverlappingFixReportItemOTO.setCustomerCode(customerEO.getCustomerCode());
		aProtocolOverlappingFixReportItemOTO.setCustomerNationalIdent(customerEO.getCustomerNationalIdent());
		aProtocolOverlappingFixReportItemOTO.setCustomerLegalName(customerEO.getCustomerLegalName());

		aProtocolOverlappingFixReportItemOTO.setProtocolCode(aProtocolEO.getProtocolCode());
		aProtocolOverlappingFixReportItemOTO.setPromoCodes(promoCodes);
		aProtocolOverlappingFixReportItemOTO.setProtocolState(aProtocolEO.getProtocolState());
		aProtocolOverlappingFixReportItemOTO.setValidSince(aProtocolEO.getValidSince());
		aProtocolOverlappingFixReportItemOTO.setValidUntil(aProtocolEO.getValidUntil());

		aProtocolOverlappingFixReportItemOTO.setOriginalProtocolState(aOriginalProtocolState);
		aProtocolOverlappingFixReportItemOTO.setOriginalValidSince(aOriginalValidSince);
		aProtocolOverlappingFixReportItemOTO.setOriginalValidUntil(aOriginalValidUntil);

		return aProtocolOverlappingFixReportItemOTO;
	}

	/**
	 * Fills {@link BCiProtocolCarModelOverlappingReportOTO}
	 *
	 * @param aProtocolCarModelOverlappingReportOTO TO to fill
	 * @param aReportList report list
	 * @return filled TO
	 */
	public BCigdProtocolCarModelOverlappingReportOTO fillProtocolCarModelOverlappingReportOTO(
			BCigdProtocolCarModelOverlappingReportOTO aProtocolCarModelOverlappingReportOTO,
			List<BCiProtocolCarModelOverlappingReportItemOTO> aReportList) {

		aProtocolCarModelOverlappingReportOTO.setReportItemList(aReportList);

		return aProtocolCarModelOverlappingReportOTO;
	}

	/**
	 * Fills {@link BCiProtocolCarModelOverlappingReportItemOTO}
	 *
	 * @param aProtocolCarModelOverlappingReportItemOTO TO to fill
	 * @param aProtocolEO protocol EO
	 * @param aCarModelEO car model EO
	 * @param aValidSince valid since
	 * @param aValidUntil valid until
	 * @return filled TO
	 */
	public BCigdProtocolCarModelOverlappingReportItemOTO fillProtocolCarModelOverlappingReportItemOTO(
			BCigdProtocolCarModelOverlappingReportItemOTO aProtocolCarModelOverlappingReportItemOTO,
			BCcProtocolEO aProtocolEO,
			BCcCarModelEO aCarModelEO,
			Date aValidSince,
			Date aValidUntil) {

		BCcCustomerEO customerEO = aProtocolEO.getCustomer();
		BCcMarketMandantEO marketMandantEO = aProtocolEO.getMarketMandant();
		Map<BCnCarModelAttributeType, List<BCcCarModelAttributeEO>> carModelAttributeMap = aCarModelEO.getCarModelAttributeCollection()
				.stream().collect(Collectors.groupingBy(BCcCarModelAttributeEO::getAttributeType));

		Pair<Boolean, String> carLineAttribute = resolveProtocolCarModelAttributeValue(
				carModelAttributeMap,
				BCnCarModelAttributeType.CAR_LINE);
		Pair<Boolean, String> bodyAttribute = resolveProtocolCarModelAttributeValue(
				carModelAttributeMap,
				BCnCarModelAttributeType.BODY);
		Pair<Boolean, String> designAttribute = resolveProtocolCarModelAttributeValue(
				carModelAttributeMap,
				BCnCarModelAttributeType.DESIGN);
		Pair<Boolean, String> engineAttribute = resolveProtocolCarModelAttributeValue(
				carModelAttributeMap,
				BCnCarModelAttributeType.ENGINE);
		Pair<Boolean, String> geraBoxAttribute = resolveProtocolCarModelAttributeValue(
				carModelAttributeMap,
				BCnCarModelAttributeType.GEAR_BOX);
		Pair<Boolean, String> countryAttribute = resolveProtocolCarModelAttributeValue(
				carModelAttributeMap,
				BCnCarModelAttributeType.COUNTRY);
		Pair<Boolean, String> customerSegmentAttribute = resolveProtocolCarModelAttributeValue(
				carModelAttributeMap,
				BCnCarModelAttributeType.CUSTOMER_SEGMENT);
		Pair<Boolean, String> modelYearAttribute = resolveProtocolCarModelAttributeValue(
				carModelAttributeMap,
				BCnCarModelAttributeType.MODEL_YEAR);
		Pair<Boolean, String> fuelAttribute = resolveProtocolCarModelAttributeValue(
				carModelAttributeMap,
				BCnCarModelAttributeType.FUEL);
		Pair<Boolean, String> utilizationAttribute = resolveProtocolCarModelAttributeValue(
				carModelAttributeMap,
				BCnCarModelAttributeType.UTILIZATION);

		aProtocolCarModelOverlappingReportItemOTO.setCustomerCode(customerEO.getCustomerCode());
		aProtocolCarModelOverlappingReportItemOTO.setCustomerNationalIdent(customerEO.getCustomerNationalIdent());
		aProtocolCarModelOverlappingReportItemOTO.setCustomerLegalName(customerEO.getCustomerLegalName());
		aProtocolCarModelOverlappingReportItemOTO.setMarketName(marketMandantEO.getMarket().getMarketName());
		aProtocolCarModelOverlappingReportItemOTO.setMandant(marketMandantEO.getMandant().getMandant());
		aProtocolCarModelOverlappingReportItemOTO.setProtocolCode(aProtocolEO.getProtocolCode());
		aProtocolCarModelOverlappingReportItemOTO.setProtocolState(aProtocolEO.getProtocolState());
		aProtocolCarModelOverlappingReportItemOTO.setValidSince(aValidSince);
		aProtocolCarModelOverlappingReportItemOTO.setValidUntil(aValidUntil);

		aProtocolCarModelOverlappingReportItemOTO.setCarModelCode(aCarModelEO.getCarModelCode());
		aProtocolCarModelOverlappingReportItemOTO.setCarModelName(aCarModelEO.getCarModelName());
		aProtocolCarModelOverlappingReportItemOTO.setCarLineCode(carLineAttribute.getValue());
		aProtocolCarModelOverlappingReportItemOTO.setIsCarBodyConditionIncluded(bodyAttribute.getKey());
		aProtocolCarModelOverlappingReportItemOTO.setCarBodyCondition(bodyAttribute.getValue());
		aProtocolCarModelOverlappingReportItemOTO.setIsCarDesignConditionIncluded(designAttribute.getKey());
		aProtocolCarModelOverlappingReportItemOTO.setCarDesignCondition(designAttribute.getValue());
		aProtocolCarModelOverlappingReportItemOTO.setIsCarEngineConditionIncluded(engineAttribute.getKey());
		aProtocolCarModelOverlappingReportItemOTO.setCarEngineCondition(engineAttribute.getValue());
		aProtocolCarModelOverlappingReportItemOTO.setIsCarGearBoxConditionIncluded(geraBoxAttribute.getKey());
		aProtocolCarModelOverlappingReportItemOTO.setCarGearBoxCondition(geraBoxAttribute.getValue());
		aProtocolCarModelOverlappingReportItemOTO.setIsCountryConditionIncluded(countryAttribute.getKey());
		aProtocolCarModelOverlappingReportItemOTO.setCountryCondition(countryAttribute.getValue());
		aProtocolCarModelOverlappingReportItemOTO.setIsCustomerSegmentConditionIncluded(customerSegmentAttribute.getKey());
		aProtocolCarModelOverlappingReportItemOTO.setCustomerSegmentCondition(customerSegmentAttribute.getValue());
		aProtocolCarModelOverlappingReportItemOTO.setIsCarModelYearConditionIncluded(modelYearAttribute.getKey());
		aProtocolCarModelOverlappingReportItemOTO.setCarModelYearCondition(modelYearAttribute.getValue());
		aProtocolCarModelOverlappingReportItemOTO.setIsCarFuelTypeConditionIncluded(fuelAttribute.getKey());
		aProtocolCarModelOverlappingReportItemOTO.setCarFuelTypeCondition(fuelAttribute.getValue());
		aProtocolCarModelOverlappingReportItemOTO.setIsCarUtilizationTypeConditionIncluded(utilizationAttribute.getKey());
		aProtocolCarModelOverlappingReportItemOTO.setCarUtilizationCondition(utilizationAttribute.getValue());

		return aProtocolCarModelOverlappingReportItemOTO;
	}

	private Pair<Boolean, String> resolveProtocolCarModelAttributeValue(
			Map<BCnCarModelAttributeType, List<BCcCarModelAttributeEO>> aCarModelAttributeTypeListMap,
			BCnCarModelAttributeType aCarModelAttributeType) {

		List<BCcCarModelAttributeEO> carModelAttributeList = aCarModelAttributeTypeListMap.get(aCarModelAttributeType);
		if (carModelAttributeList == null || carModelAttributeList.isEmpty()) {
			return Pair.of(null, null);
		}
		BCcCarModelAttributeEO carModelAttributeEO = carModelAttributeList.get(0);
		String attributeValue = carModelAttributeList.stream().map(BCcCarModelAttributeEO::getValue).collect(Collectors.joining(","));

		return Pair.of(carModelAttributeEO.isIncluded(), attributeValue);
	}

	private enum BCnProtocolReportSection {
		ORDERED_BRAND,
		ORDERED_NSC,
		NATIONAL_PROTOCOL,
		LOCAL_PROTOCOL,
		BUY_BACK,
		COMMENT
	}

}
