package com.bcpraha.prj.psafs.bl.facade.finance.approval;

import java.math.BigDecimal;
import java.time.Duration;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCcgdKeyValueOTO;
import com.bcpraha.common.common.BCiFieldDescriptorOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.BCiMessageOTO;
import com.bcpraha.common.common.BCigdKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarUtilizationType;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalAuthorizationGroupType;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalAuthorizationState;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalState;
import com.bcpraha.prj.psafs.bl.common.grid.BCnFinancialApprovalGridViewType;
import com.bcpraha.prj.psafs.bl.common.system.BCnDataOriginType;
import com.bcpraha.prj.psafs.bl.common.to.finance.approval.BCiAvailableFinancialApprovalItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.finance.approval.BCiFinancialApprovalItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.finance.approval.authorization.BCiFinancialApprovalAuthorizationFlatItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.finance.approval.request.BCiFinancialApprovalRequestItemOTO;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonTOHelper;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiSkippableMessageOTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCigdMarketMandantContextAwareOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.BCiFinancialApprovalBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.BCiFinancialApprovalCreationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.BCiFinancialApprovalCustomerSelectionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.BCiFinancialApprovalDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.BCiFinancialApprovalOverviewItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.BCiFinancialApprovalOverviewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.BCiFinancialApprovalStateModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.BCigdAvailableFinancialApprovalBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.BCigdFinancialApprovalBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.BCigdFinancialApprovalCreationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.BCigdFinancialApprovalCustomerSelectionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.BCigdFinancialApprovalDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.BCigdFinancialApprovalOverviewItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.BCigdFinancialApprovalOverviewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.BCigdFinancialApprovalStateModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.BCcgdFinancialApprovalAuthorizationBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.BCiFinancialApprovalAuthorizationBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.BCiFinancialApprovalAuthorizationItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.BCigdFinancialApprovalAuthorizationBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.BCigdFinancialApprovalAuthorizationItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.base.BCiAvailableFinancialApprovalCarSegmentOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.base.BCiFinancialApprovalBaseDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.base.BCiFinancialApprovalCommonBaseDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.base.BCiFinancialApprovalDocumentOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.base.BCiFinancialApprovalValidationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.base.BCigdAvailableFinancialApprovalCarSegmentOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.base.BCigdFinancialApprovalBaseDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.base.BCigdFinancialApprovalCommonBaseDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.base.BCigdFinancialApprovalDocumentOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.base.BCigdFinancialApprovalValidationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.report.BCiFinancialApprovalReportAuthorizationItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.report.BCiFinancialApprovalReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.report.BCiFinancialApprovalReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.report.BCigdFinancialApprovalReportAuthorizationItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.report.BCigdFinancialApprovalReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.report.BCigdFinancialApprovalReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.request.BCiFinancialApprovalRequestBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.request.BCiFinancialApprovalRequestDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.request.BCiFinancialApprovalRequestMessageOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.request.BCigdFinancialApprovalRequestBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.request.BCigdFinancialApprovalRequestDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.request.BCigdFinancialApprovalRequestMessageOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCcgdMandantKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCigdMandantKeyValueOTO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalAuthorizationEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalAuthorizationGroupEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalAuthorizationRankingGroupEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalCarSegmentEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalCustomerCategoryEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalDocumentEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalDocumentTypeEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalRequestEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalRequestMessageDocumentEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalRequestMessageEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalRequestTypeEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalTypeEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalTypeVersionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProfitabilityStudyEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestEO;
import com.bcpraha.prj.psafs.dal.eo.resource.BCcDocumentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcCurrencyEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcPaymentTermLeadTimeEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcPaymentTermLeadTimeTypeEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalTOHelper}
 * </p>
 * <p>
 * Description: Financial Approval TO Helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 20.04.2022 15:41
 */
@Service
public class BCcFinancialApprovalTOHelper extends BCcCommonTOHelper {

	/**
	 * Fills {@link BCiFinancialApprovalBrowseViewOTO}
	 *
	 * @param aFinancialApprovalBrowseViewOTO OTO to fill
	 * @param aFinancialApprovalItemList the financial approval item list
	 * @param aFinancialApprovalItemCount the financial approval total count
	 * @param aFinancialApprovalCreationPermissionLevel permission
	 * @param aFinancialApprovalListExportPermissionLevel permission
	 * @param aFinancialApprovalReportGenerationPermissionLevel permission
	 * @return filled OTO
	 */
	public BCigdFinancialApprovalBrowseViewOTO fillFinancialApprovalBrowseViewOTO(
			BCigdFinancialApprovalBrowseViewOTO aFinancialApprovalBrowseViewOTO,
			List<BCiFinancialApprovalItemOTO> aFinancialApprovalItemList,
			Long aFinancialApprovalItemCount,
			BCnPermissionLevel aFinancialApprovalCreationPermissionLevel,
			BCnPermissionLevel aFinancialApprovalListExportPermissionLevel,
			BCnPermissionLevel aFinancialApprovalReportGenerationPermissionLevel) {

		fillBaseDataList(aFinancialApprovalBrowseViewOTO, aFinancialApprovalItemList, aFinancialApprovalItemCount);
		aFinancialApprovalBrowseViewOTO.setFinancialApprovalCreationPermissionLevel(aFinancialApprovalCreationPermissionLevel);
		aFinancialApprovalBrowseViewOTO.setFinancialApprovalListExportPermissionLevel(aFinancialApprovalListExportPermissionLevel);
		aFinancialApprovalBrowseViewOTO.setFinancialApprovalReportGenerationPermissionLevel(
				aFinancialApprovalReportGenerationPermissionLevel);

		return aFinancialApprovalBrowseViewOTO;
	}

	/**
	 * Fills available financial approval browse view OTO
	 *
	 * @param aAvailableFinancialApprovalBrowseViewOTO available financial approval browse view OTO
	 * @param aAvailableFinancialApprovalItemList available financial approval item list
	 * @param aAvailableFinancialApprovalItemCount available financial approval item count
	 * @return filled OTO
	 */
	public BCigdAvailableFinancialApprovalBrowseViewOTO fillAvailableFinancialApprovalBrowseViewOTO(
			BCigdAvailableFinancialApprovalBrowseViewOTO aAvailableFinancialApprovalBrowseViewOTO,
			List<BCiAvailableFinancialApprovalItemOTO> aAvailableFinancialApprovalItemList,
			Long aAvailableFinancialApprovalItemCount) {

		aAvailableFinancialApprovalBrowseViewOTO.setData(aAvailableFinancialApprovalItemList);
		aAvailableFinancialApprovalBrowseViewOTO.setTotalCount(aAvailableFinancialApprovalItemCount);

		return aAvailableFinancialApprovalBrowseViewOTO;
	}

	/**
	 * Fills {@link BCiFinancialApprovalReportDataOTO}
	 *
	 * @param aFinancialApprovalReportDataOTO TO to fill
	 * @param aReportItemList report item list
	 * @return filled TO
	 */
	public BCigdFinancialApprovalReportDataOTO fillFinancialApprovalReportDataOTO(
			BCigdFinancialApprovalReportDataOTO aFinancialApprovalReportDataOTO,
			List<BCiFinancialApprovalReportItemOTO> aReportItemList) {

		aFinancialApprovalReportDataOTO.setFinancialApprovalReportItemList(aReportItemList);

		return aFinancialApprovalReportDataOTO;
	}

	/**
	 * Fills {@link BCiFinancialApprovalReportItemOTO}
	 *
	 * @param aFinancialApprovalReportItemOTO TO to fill
	 * @param aFinancialApprovalEO financial approval EO
	 * @param aOwnerUserEO owner user EO
	 * @param aFinancialApprovalUrl financial approval url
	 * @param aFinancialApprovalCarSegmentNameList proposed segment name list
	 * @param aAuthorizationItemList authorization item list
	 * @return filled TO
	 */
	public BCigdFinancialApprovalReportItemOTO fillFinancialApprovalReportItemOTO(
			BCigdFinancialApprovalReportItemOTO aFinancialApprovalReportItemOTO,
			BCcFinancialApprovalEO aFinancialApprovalEO,
			BCcUserEO aOwnerUserEO,
			String aFinancialApprovalUrl,
			List<String> aFinancialApprovalCarSegmentNameList,
			List<BCiFinancialApprovalReportAuthorizationItemOTO> aAuthorizationItemList) {

		BCcProtocolEO protocolEO = aFinancialApprovalEO.getProtocol();
		BCcCustomerEO customerEO = protocolEO == null ? aFinancialApprovalEO.getCustomer() : protocolEO.getCustomer();
		BCcFinancialApprovalCustomerCategoryEO financialApprovalCustomerCategoryEO = aFinancialApprovalEO.getFinancialApprovalCustomerCategory();

		BCcMarketEO marketEO = aFinancialApprovalEO.getMarket();
		BCcMandantEO mandantEO = aFinancialApprovalEO.getMandant();
		BCcCurrencyEO currencyEO = aFinancialApprovalEO.getCurrency();

		BCcUserEO responsibleUserEO = aFinancialApprovalEO.getResponsibleUser();

		BCcFinancialApprovalTypeVersionEO financialApprovalTypeVersionEO = aFinancialApprovalEO.getFinancialApprovalTypeVersion();
		BCcFinancialApprovalTypeEO financialApprovalTypeEO =
				financialApprovalTypeVersionEO == null ? null : financialApprovalTypeVersionEO.getFinancialApprovalType();

		String authorizationRuleNames = resolveFinancialApprovalAuthorizationRuleNames(aFinancialApprovalEO);

		aFinancialApprovalReportItemOTO.setFinancialApprovalCode(aFinancialApprovalEO.getFinancialApprovalCode());
		aFinancialApprovalReportItemOTO.setFinancialApprovalUrl(aFinancialApprovalUrl);
		aFinancialApprovalReportItemOTO.setCreatedAt(aFinancialApprovalEO.getCreatedAt());
		aFinancialApprovalReportItemOTO.setMarketName(marketEO == null ? null : marketEO.getMarketName());
		aFinancialApprovalReportItemOTO.setMandantName(
				mandantEO != null ? mandantEO.getMandantName() : aFinancialApprovalEO.getExternalMarketMandantCode());
		aFinancialApprovalReportItemOTO.setConfidential(aFinancialApprovalEO.isConfidential());

		aFinancialApprovalReportItemOTO.setFinancialApprovalState(aFinancialApprovalEO.getFinancialApprovalState());
		aFinancialApprovalReportItemOTO.setProtocolCode(protocolEO == null ? null : protocolEO.getProtocolCode());
		aFinancialApprovalReportItemOTO.setProtocolOwnerName(resolveDisplayName(aOwnerUserEO));

		aFinancialApprovalReportItemOTO.setRequesterName(resolveDisplayName(responsibleUserEO));
		aFinancialApprovalReportItemOTO.setRequesterCompanyDepartment(null); /* HPTASK vojtech.foret 11.08.2022 12:16  */
		aFinancialApprovalReportItemOTO.setRequesterTelephone(responsibleUserEO.getEffectivePhone());
		aFinancialApprovalReportItemOTO.setRequesterSite(null); /* HPTASK vojtech.foret 11.08.2022 12:16  */

		BCcProfitabilityStudyEO profitabilityStudyEO = aFinancialApprovalEO.getProfitabilityStudy();

		aFinancialApprovalReportItemOTO.setProfitabilityStudyCode(aFinancialApprovalEO.getProfitabilityStudyCode());
		aFinancialApprovalReportItemOTO.setProfitabilityStudyCreateAt(getValueOrNull(
				profitabilityStudyEO,
				BCcProfitabilityStudyEO::getCreatedAt));
		aFinancialApprovalReportItemOTO.setTotalCarCount(aFinancialApprovalEO.getTotalCarCount());
		aFinancialApprovalReportItemOTO.setRequestedTotalCarCount(aFinancialApprovalEO.getRequestedTotalCarCount());
		aFinancialApprovalReportItemOTO.setIceCarCount(aFinancialApprovalEO.getIceCarCount());
		aFinancialApprovalReportItemOTO.setBevPercentage(aFinancialApprovalEO.getBevPercentage());
		aFinancialApprovalReportItemOTO.setBevCarCount(aFinancialApprovalEO.getBevCarCount());
		aFinancialApprovalReportItemOTO.setPhevPercentage(aFinancialApprovalEO.getPhevPercentage());
		aFinancialApprovalReportItemOTO.setPhevCarCount(aFinancialApprovalEO.getPhevCarCount());
		aFinancialApprovalReportItemOTO.setGrossProfitPerCar(aFinancialApprovalEO.getGrossProfitPerCar());
		aFinancialApprovalReportItemOTO.setGrossProfitGap(aFinancialApprovalEO.getGrossProfitGap());
		aFinancialApprovalReportItemOTO.setProfitRatio(aFinancialApprovalEO.getGrossProfitRatio());
		aFinancialApprovalReportItemOTO.setCo2Ice(aFinancialApprovalEO.getCo2Ice());
		aFinancialApprovalReportItemOTO.setExchangeRate(aFinancialApprovalEO.getExchangeRate());

		aFinancialApprovalReportItemOTO.setMarketType(aFinancialApprovalEO.getMarketType());
		aFinancialApprovalReportItemOTO.setSalesType(aFinancialApprovalEO.getSalesType());

		aFinancialApprovalReportItemOTO.setCustomerName(customerEO == null ? null : customerEO.getCustomerLegalName());
		aFinancialApprovalReportItemOTO.setCustomerCode(customerEO == null ? null : customerEO.getCustomerCode());
		aFinancialApprovalReportItemOTO.setCustomerNationalIdent(customerEO == null ? null : customerEO.getCustomerNationalIdent());
		aFinancialApprovalReportItemOTO.setFinancialApprovalCustomerCategoryName(
				financialApprovalCustomerCategoryEO == null ? null : financialApprovalCustomerCategoryEO.getCustomerCategoryName());
		aFinancialApprovalReportItemOTO.setFinancialApprovalTypeName(getValueOrNull(
				financialApprovalTypeEO,
				BCcFinancialApprovalTypeEO::getFinancialApprovalTypeName));
		aFinancialApprovalReportItemOTO.setFinancialApprovalAuthorizationRuleNames(authorizationRuleNames);
		aFinancialApprovalReportItemOTO.setCarUtilizationType(aFinancialApprovalEO.getCarUtilizationType());

		aFinancialApprovalReportItemOTO.setFinancingType(aFinancialApprovalEO.getFinancingType());
		aFinancialApprovalReportItemOTO.setAdditionalF2mMargin(aFinancialApprovalEO.getAdditionalF2mMargin());
		aFinancialApprovalReportItemOTO.setBuybackType(aFinancialApprovalEO.getBuybackType());
		aFinancialApprovalReportItemOTO.setMaximalMileage(aFinancialApprovalEO.getMaximalMileage());
		aFinancialApprovalReportItemOTO.setMinimalRetention(aFinancialApprovalEO.getMinimalRetentionInMonths());

		aFinancialApprovalReportItemOTO.setScheduledDeliverySince(aFinancialApprovalEO.getScheduledDeliverySince());
		aFinancialApprovalReportItemOTO.setScheduledDeliveryUntil(aFinancialApprovalEO.getScheduledDeliveryUntil());
		aFinancialApprovalReportItemOTO.setEnvisagedReturnSince(aFinancialApprovalEO.getEnvisagedReturnSince());
		aFinancialApprovalReportItemOTO.setEnvisagedReturnUntil(aFinancialApprovalEO.getEnvisagedReturnUntil());

		aFinancialApprovalReportItemOTO.setAverageMonthlyHoldingCost(aFinancialApprovalEO.getAverageMonthlyHoldingCost());
		aFinancialApprovalReportItemOTO.setIsLatePaymentPenalty(aFinancialApprovalEO.isLatePaymentPenalty());
		aFinancialApprovalReportItemOTO.setIsPaymentTerms(aFinancialApprovalEO.isPaymentTerms());
		aFinancialApprovalReportItemOTO.setPaymentTermLeadTimeInDays(aFinancialApprovalEO.getPaymentTermLeadTimeInDays());
		aFinancialApprovalReportItemOTO.setPriceGuaranteeInMonths(aFinancialApprovalEO.getPriceGuaranteeInMonths());
		aFinancialApprovalReportItemOTO.setDiscountGuaranteeInMonths(aFinancialApprovalEO.getDiscountGuaranteeInMonths());
		aFinancialApprovalReportItemOTO.setIsForcedInternationalValidation(aFinancialApprovalEO.isForcedInternationalValidation());
		aFinancialApprovalReportItemOTO.setIsInternationalValidation(aFinancialApprovalEO.isInternationalValidation());
		aFinancialApprovalReportItemOTO.setIsInternationalCorporateAccount(aFinancialApprovalEO.isInternationalCorporateCustomer());
		aFinancialApprovalReportItemOTO.setIsInternationalLtrAccount(aFinancialApprovalEO.isInternationalLongTermLeaser());
		aFinancialApprovalReportItemOTO.setIsDeliveredFromInventory(aFinancialApprovalEO.isDeliveredFromInventory());
		aFinancialApprovalReportItemOTO.setIsDecreaseOfCars(aFinancialApprovalEO.isDecreaseOfCars());
		aFinancialApprovalReportItemOTO.setTotalCustomerInventory(aFinancialApprovalEO.getTotalCustomerInventory());
		aFinancialApprovalReportItemOTO.setBrandShareRatio(aFinancialApprovalEO.getSharePerBrandInPercentage());
		aFinancialApprovalReportItemOTO.setComments(aFinancialApprovalEO.getComment());

		aFinancialApprovalReportItemOTO.setCurrencySymbol(currencyEO.getCurrencySymbol());
		aFinancialApprovalReportItemOTO.setDistanceUnitType(marketEO == null ? null : marketEO.getDistanceUnitType());
		aFinancialApprovalReportItemOTO.setZipAndCity(
				customerEO == null ? null : BCsCommonUtils.resolveZipAndCity(customerEO.getZip(), customerEO.getCity()));

		aFinancialApprovalReportItemOTO.setFinancialApprovalCarSegmentNameList(aFinancialApprovalCarSegmentNameList);
		aFinancialApprovalReportItemOTO.setFinancialApprovalReportAuthorizationItemList(aAuthorizationItemList);

		return aFinancialApprovalReportItemOTO;
	}

	/**
	 * Fills {@link BCiFinancialApprovalReportAuthorizationItemOTO}
	 *
	 * @param aFinancialApprovalReportAuthorizationItemOTO OTO to fill
	 * @param aFinancialApprovalAuthorizationEO financial approval authorization EO
	 * @return filled TO
	 */
	public BCigdFinancialApprovalReportAuthorizationItemOTO fillFinancialApprovalReportAuthorizationItemOTO(
			BCigdFinancialApprovalReportAuthorizationItemOTO aFinancialApprovalReportAuthorizationItemOTO,
			BCcFinancialApprovalAuthorizationEO aFinancialApprovalAuthorizationEO) {

		BCcFinancialApprovalAuthorizationGroupEO financialApprovalAuthorizationGroupEO = aFinancialApprovalAuthorizationEO.getFinancialApprovalAuthorizationGroup();
		BCcFinancialApprovalAuthorizationRankingGroupEO financialApprovalAuthorizationRankingGroupEO = aFinancialApprovalAuthorizationEO.getFinancialApprovalAuthorizationRankingGroup();
		BCnFinancialApprovalAuthorizationState authorizationState = aFinancialApprovalAuthorizationEO.getAuthorizationState();

		BCcUserEO userEO = null;
		if (BCnFinancialApprovalAuthorizationState.ACCEPTED.equals(authorizationState)
				|| BCnFinancialApprovalAuthorizationState.REFUSED.equals(authorizationState)) {
			userEO = aFinancialApprovalAuthorizationEO.getChangedBy();
		}

		Duration timeToConfirm = null;
		if (aFinancialApprovalAuthorizationEO.getChangedAt() != null
				&& financialApprovalAuthorizationRankingGroupEO.getValidationStartedAt() != null
				&& (BCnFinancialApprovalAuthorizationState.ACCEPTED.equals(authorizationState)
				|| BCnFinancialApprovalAuthorizationState.REFUSED.equals(authorizationState)
				|| BCnFinancialApprovalAuthorizationState.EXPIRED.equals(authorizationState))) {
			timeToConfirm = Duration.between(
					financialApprovalAuthorizationRankingGroupEO.getValidationStartedAt().toInstant(),
					aFinancialApprovalAuthorizationEO.getChangedAt().toInstant());
		}

		aFinancialApprovalReportAuthorizationItemOTO.setAuthorizationGroupName(financialApprovalAuthorizationGroupEO.getAuthorizationGroupName());
		aFinancialApprovalReportAuthorizationItemOTO.setFirstName(userEO == null ? null : userEO.getFirstName());
		aFinancialApprovalReportAuthorizationItemOTO.setLastName(userEO == null ? null : userEO.getLastName());
		aFinancialApprovalReportAuthorizationItemOTO.setUserCode(userEO == null ? null : userEO.getUserIdent());
		aFinancialApprovalReportAuthorizationItemOTO.setAuthorizationLevel(financialApprovalAuthorizationGroupEO.getAuthorizationLevel());
		aFinancialApprovalReportAuthorizationItemOTO.setAuthorizationType(aFinancialApprovalAuthorizationEO.getAuthorizationType());
		aFinancialApprovalReportAuthorizationItemOTO.setValidationStartDate(financialApprovalAuthorizationRankingGroupEO.getValidationStartedAt());
		aFinancialApprovalReportAuthorizationItemOTO.setTimeToConfirm(timeToConfirm);
		aFinancialApprovalReportAuthorizationItemOTO.setAuthorizationState(authorizationState);
		aFinancialApprovalReportAuthorizationItemOTO.setComment(aFinancialApprovalAuthorizationEO.getComment());

		return aFinancialApprovalReportAuthorizationItemOTO;
	}

	/**
	 * Fills {@link BCiFinancialApprovalCustomerSelectionOTO}
	 *
	 * @param aFinancialApprovalCustomerSelectionOTO TO to fill
	 * @param aSimplifiedCustomerCreationPermissionLevel permission
	 * @return filled TO
	 */
	public BCigdFinancialApprovalCustomerSelectionOTO fillFinancialApprovalCustomerSelectionOTO(
			BCigdFinancialApprovalCustomerSelectionOTO aFinancialApprovalCustomerSelectionOTO,
			BCnPermissionLevel aSimplifiedCustomerCreationPermissionLevel) {

		aFinancialApprovalCustomerSelectionOTO.setCustomer(null);
		aFinancialApprovalCustomerSelectionOTO.setSimplifiedCustomerCreationPermissionLevel(aSimplifiedCustomerCreationPermissionLevel);

		return aFinancialApprovalCustomerSelectionOTO;
	}

	/**
	 * Fills {@link BCiFinancialApprovalDetailOTO}
	 *
	 * @param aFinancialApprovalDetailOTO OTO to fill
	 * @param aFinancialApprovalEO financial approval
	 * @param aExternalProfitabilityStudyUrl external profitability study URL
	 * @param aMarketFieldPermissionLevel market field permission level
	 * @param aMandantFieldPermissionLevel mandant field permission level
	 * @param aCustomerViewingPermissionLevel customer viewing permission level
	 * @param aProtocolViewingPermissionLevel protocol viewing permission level
	 * @param aProtocolRequestViewingPermissionLevel protocol request viewing permission level
	 * @param aExternalProfitabilityStudyViewingPermissionLevel external profitability study viewing permission level
	 * @param aFinancialApprovalDeletionPermissionLevel financial approval deletion permission level
	 * @param aFinancialApprovalStateModificationPermissionLevel financial approval state modification permission level
	 * @param aFinancialApprovalBaseDataViewingPermissionLevel financial approval base data viewing permission level
	 * @param aFinancialApprovalAuthorizationListViewingPermissionLevel permission
	 * @param aFinancialApprovalRequestListViewingPermissionLevel financial approval request list viewing permission level
	 * @return filled OTO
	 */
	public BCigdFinancialApprovalDetailOTO fillFinancialApprovalDetailOTO(
			BCigdFinancialApprovalDetailOTO aFinancialApprovalDetailOTO,
			BCcFinancialApprovalEO aFinancialApprovalEO,
			String aExternalProfitabilityStudyUrl,
			BCnPermissionLevel aMarketFieldPermissionLevel,
			BCnPermissionLevel aMandantFieldPermissionLevel,
			BCnPermissionLevel aCustomerViewingPermissionLevel,
			BCnPermissionLevel aProtocolViewingPermissionLevel,
			BCnPermissionLevel aProtocolRequestViewingPermissionLevel,
			BCnPermissionLevel aExternalProfitabilityStudyViewingPermissionLevel,
			BCnPermissionLevel aFinancialApprovalDeletionPermissionLevel,
			BCnPermissionLevel aFinancialApprovalStateModificationPermissionLevel,
			BCnPermissionLevel aFinancialApprovalBaseDataViewingPermissionLevel,
			BCnPermissionLevel aFinancialApprovalAuthorizationListViewingPermissionLevel,
			BCnPermissionLevel aFinancialApprovalRequestListViewingPermissionLevel) {

		BCcCustomerEO customerEO = aFinancialApprovalEO.getCustomer();
		BCcProfitabilityStudyEO profitabilityStudyEO = aFinancialApprovalEO.getProfitabilityStudy();
		BCcProtocolEO protocolEO = aFinancialApprovalEO.getProtocol();
		BCcProtocolRequestEO protocolRequestEO = aFinancialApprovalEO.getProtocolRequest();

		fillMarketMandantContextAwareOTO(
				aFinancialApprovalDetailOTO,
				aFinancialApprovalEO,
				aFinancialApprovalEO.getMarket(),
				aFinancialApprovalEO.getMandant(),
				aMarketFieldPermissionLevel,
				aMandantFieldPermissionLevel);

		fillDataOriginTypeAwareOTO(aFinancialApprovalDetailOTO, aFinancialApprovalEO);

		BCcFinancialApprovalTypeVersionEO financialApprovalTypeVersionEO = aFinancialApprovalEO.getFinancialApprovalTypeVersion();
		BCcFinancialApprovalTypeEO financialApprovalTypeEO =
				financialApprovalTypeVersionEO == null ? null : financialApprovalTypeVersionEO.getFinancialApprovalType();

		String authorizationRuleNames = resolveFinancialApprovalAuthorizationRuleNames(aFinancialApprovalEO);

		aFinancialApprovalDetailOTO.setFinancialApprovalId(aFinancialApprovalEO.getFinancialApprovalId());
		aFinancialApprovalDetailOTO.setState(aFinancialApprovalEO.getFinancialApprovalState());
		aFinancialApprovalDetailOTO.setCancellationReason(aFinancialApprovalEO.getCancellationReason());
		aFinancialApprovalDetailOTO.setFinancialApprovalTypeName(getValueOrNull(
				financialApprovalTypeEO,
				BCcFinancialApprovalTypeEO::getFinancialApprovalTypeName));
		aFinancialApprovalDetailOTO.setResponsibleUserName(resolveDisplayName(aFinancialApprovalEO.getResponsibleUser()));
		aFinancialApprovalDetailOTO.setConfidential(aFinancialApprovalEO.isConfidential());
		aFinancialApprovalDetailOTO.setCustomerCategoryName(aFinancialApprovalEO.getFinancialApprovalCustomerCategory() != null
				? aFinancialApprovalEO.getFinancialApprovalCustomerCategory().getCustomerCategoryName()
				: null);
		aFinancialApprovalDetailOTO.setCarUtilizationType(aFinancialApprovalEO.getCarUtilizationType());
		aFinancialApprovalDetailOTO.setFinancialApprovalAuthorizationRuleNames(authorizationRuleNames);
		aFinancialApprovalDetailOTO.setCustomerId(customerEO.getCustomerId());
		aFinancialApprovalDetailOTO.setCustomerCode(customerEO.getCustomerCode());
		aFinancialApprovalDetailOTO.setCustomerNationalIdent(customerEO.getCustomerNationalIdent());
		aFinancialApprovalDetailOTO.setCustomerLegalName(customerEO.getCustomerLegalName());
		aFinancialApprovalDetailOTO.setStreetAndNumber(BCsCommonUtils.resolveStreetAndNumber(
				customerEO.getStreet(), customerEO.getStreetNumber()));
		aFinancialApprovalDetailOTO.setZipAndCity(BCsCommonUtils.resolveZipAndCity(customerEO.getZip(), customerEO.getCity()));
		aFinancialApprovalDetailOTO.setProtocolId(protocolEO != null ? protocolEO.getProtocolId() : null);
		aFinancialApprovalDetailOTO.setProtocolCode(protocolEO != null ? protocolEO.getProtocolCode() : null);
		aFinancialApprovalDetailOTO.setProtocolRequestId(protocolRequestEO != null ? protocolRequestEO.getProtocolRequestId() : null);
		aFinancialApprovalDetailOTO.setProtocolRequestCode(protocolRequestEO != null ? protocolRequestEO.getProtocolRequestCode() : null);
		aFinancialApprovalDetailOTO.setProfitabilityStudyId(
				profitabilityStudyEO != null ? profitabilityStudyEO.getProfitabilityStudyId() : null);
		aFinancialApprovalDetailOTO.setProfitabilityStudyCode(aFinancialApprovalEO.getProfitabilityStudyCode());
		aFinancialApprovalDetailOTO.setExternalProfitabilityStudyUrl(aExternalProfitabilityStudyUrl);
		aFinancialApprovalDetailOTO.setProfitabilityStudyCreatedAt(profitabilityStudyEO != null ? profitabilityStudyEO.getCreatedAt() : null);

		aFinancialApprovalDetailOTO.setCreatedByUserName(resolveDisplayName(aFinancialApprovalEO.getCreatedBy()));
		aFinancialApprovalDetailOTO.setCreatedAt(aFinancialApprovalEO.getCreatedAt());
		aFinancialApprovalDetailOTO.setChangedByUserName(resolveDisplayName(aFinancialApprovalEO.getChangedBy()));
		aFinancialApprovalDetailOTO.setChangedAt(aFinancialApprovalEO.getChangedAt());

		aFinancialApprovalDetailOTO.setFinancialApprovalDeletionPermissionLevel(aFinancialApprovalDeletionPermissionLevel);
		aFinancialApprovalDetailOTO.setFinancialApprovalStateModificationPermissionLevel(aFinancialApprovalStateModificationPermissionLevel);
		aFinancialApprovalDetailOTO.setCustomerViewingPermissionLevel(aCustomerViewingPermissionLevel);
		aFinancialApprovalDetailOTO.setProtocolViewingPermissionLevel(aProtocolViewingPermissionLevel);
		aFinancialApprovalDetailOTO.setProtocolRequestViewingPermissionLevel(aProtocolRequestViewingPermissionLevel);
		aFinancialApprovalDetailOTO.setExternalProfitabilityStudyViewingPermissionLevel(aExternalProfitabilityStudyViewingPermissionLevel);
		aFinancialApprovalDetailOTO.setViewFinancialApprovalBaseDataPermissionLevel(aFinancialApprovalBaseDataViewingPermissionLevel);
		aFinancialApprovalDetailOTO.setViewFinancialApprovalAuthorizationListPermissionLevel(
				aFinancialApprovalAuthorizationListViewingPermissionLevel);
		aFinancialApprovalDetailOTO.setViewFinancialApprovalRequestListPermissionLevel(aFinancialApprovalRequestListViewingPermissionLevel);

		aFinancialApprovalDetailOTO.setChangeTimestamp(aFinancialApprovalEO.getChangeTimestamp());

		return aFinancialApprovalDetailOTO;
	}

	private String resolveFinancialApprovalAuthorizationRuleNames(BCcFinancialApprovalEO aFinancialApprovalEO) {
		String authorizationRuleNames = aFinancialApprovalEO.getFinancialApprovalAuthorizationRuleRelationCollection().stream()
				.filter(e -> e.getFinancialApprovalAuthorizationRuleVersion() != null)
				.filter(e -> e.getFinancialApprovalAuthorizationRuleVersion().getFinancialApprovalAuthorizationRule() != null)
				.filter(e -> e.getFinancialApprovalAuthorizationRuleVersion().getFinancialApprovalAuthorizationRule().getAuthorizationRuleName()
						!= null)
				.map(e -> e.getFinancialApprovalAuthorizationRuleVersion().getFinancialApprovalAuthorizationRule().getAuthorizationRuleName())
				.collect(Collectors.joining(","));
		return authorizationRuleNames;
	}

	/**
	 * Fills {@link BCiFinancialApprovalDetailOTO}
	 *
	 * @param aFinancialApprovalDetailOTO OTO to fill
	 * @param aCustomerEO the customer
	 * @param aProtocolEO the protocol
	 * @param aProtocolRequestEO the protocol request
	 * @param aOriginType origin type
	 * @param aProfitabilityStudyEO profitability study
	 * @param aExternalProfitabilityStudyUrl external profitability study url
	 * @param aMarketFieldPermissionLevel market field permission level
	 * @param aMandantFieldPermissionLevel mandant field permission level
	 * @param aCustomerViewingPermissionLevel customer viewing permission level
	 * @param aProtocolViewingPermissionLevel protocol viewing permission level
	 * @param aProtocolRequestViewingPermissionLevel protocol request viewing permission level
	 * @param aExternalProfitabilityStudyViewingPermissionLevel external profitability study viewing permission level
	 * @param aFinancialApprovalDeletionPermissionLevel financial approval deletion permission level
	 * @param aFinancialApprovalStateModificationPermissionLevel financial approval state modification permission level
	 * @param aFinancialApprovalBaseDataViewingPermissionLevel financial approval base data viewing permission level
	 * @param aFinancialApprovalAuthorizationListViewingPermissionLevel permission
	 * @param aFinancialApprovalRequestListViewingPermissionLevel financial approval request list viewing permission level
	 * @return filled OTO
	 */
	public BCigdFinancialApprovalDetailOTO fillFinancialApprovalDetailOTOForNew(
			BCigdFinancialApprovalDetailOTO aFinancialApprovalDetailOTO,
			BCcCustomerEO aCustomerEO,
			BCcProtocolEO aProtocolEO,
			BCcProtocolRequestEO aProtocolRequestEO,
			BCnDataOriginType aOriginType,
			BCcProfitabilityStudyEO aProfitabilityStudyEO,
			String aExternalProfitabilityStudyUrl,
			BCnPermissionLevel aMarketFieldPermissionLevel,
			BCnPermissionLevel aMandantFieldPermissionLevel,
			BCnPermissionLevel aCustomerViewingPermissionLevel,
			BCnPermissionLevel aProtocolViewingPermissionLevel,
			BCnPermissionLevel aProtocolRequestViewingPermissionLevel,
			BCnPermissionLevel aExternalProfitabilityStudyViewingPermissionLevel,
			BCnPermissionLevel aFinancialApprovalDeletionPermissionLevel,
			BCnPermissionLevel aFinancialApprovalStateModificationPermissionLevel,
			BCnPermissionLevel aFinancialApprovalBaseDataViewingPermissionLevel,
			BCnPermissionLevel aFinancialApprovalAuthorizationListViewingPermissionLevel,
			BCnPermissionLevel aFinancialApprovalRequestListViewingPermissionLevel) {

		fillMarketMandantContextAwareOTO(
				aFinancialApprovalDetailOTO,
				aCustomerEO.getMarket(),
				null,
				aMarketFieldPermissionLevel,
				aMandantFieldPermissionLevel);
		fillDataOriginTypeAwareOTO(aFinancialApprovalDetailOTO, aOriginType);

		aFinancialApprovalDetailOTO.setFinancialApprovalId(null);
		aFinancialApprovalDetailOTO.setChangeTimestamp(null);
		aFinancialApprovalDetailOTO.setState(BCnFinancialApprovalState.IN_PROCESS);
		aFinancialApprovalDetailOTO.setCancellationReason(null);
		aFinancialApprovalDetailOTO.setFinancialApprovalTypeName(null);
		aFinancialApprovalDetailOTO.setConfidential(aProtocolEO != null && aProtocolEO.isConfidential());
		aFinancialApprovalDetailOTO.setResponsibleUserName(null);
		aFinancialApprovalDetailOTO.setCustomerCategoryName(null);
		aFinancialApprovalDetailOTO.setCarUtilizationType(null);
		aFinancialApprovalDetailOTO.setFinancialApprovalAuthorizationRuleNames(null);

		aFinancialApprovalDetailOTO.setCustomerId(aCustomerEO.getCustomerId());
		aFinancialApprovalDetailOTO.setCustomerCode(aCustomerEO.getCustomerCode());
		aFinancialApprovalDetailOTO.setCustomerNationalIdent(aCustomerEO.getCustomerNationalIdent());
		aFinancialApprovalDetailOTO.setCustomerLegalName(aCustomerEO.getCustomerLegalName());
		aFinancialApprovalDetailOTO.setStreetAndNumber(
				BCsCommonUtils.resolveStreetAndNumber(aCustomerEO.getStreet(), aCustomerEO.getStreetNumber()));
		aFinancialApprovalDetailOTO.setZipAndCity(
				BCsCommonUtils.resolveZipAndCity(aCustomerEO.getZip(), aCustomerEO.getCity()));
		aFinancialApprovalDetailOTO.setProtocolId(aProtocolEO != null ? aProtocolEO.getProtocolId() : null);
		aFinancialApprovalDetailOTO.setProtocolCode(aProtocolEO != null ? aProtocolEO.getProtocolCode() : null);
		aFinancialApprovalDetailOTO.setProtocolRequestId(aProtocolRequestEO != null ? aProtocolRequestEO.getProtocolRequestId() : null);
		aFinancialApprovalDetailOTO.setProtocolRequestCode(aProtocolRequestEO != null ? aProtocolRequestEO.getProtocolRequestCode() : null);
		aFinancialApprovalDetailOTO.setProfitabilityStudyId(
				aProfitabilityStudyEO != null ? aProfitabilityStudyEO.getProfitabilityStudyId() : null);
		aFinancialApprovalDetailOTO.setProfitabilityStudyCode(
				aProfitabilityStudyEO != null ? aProfitabilityStudyEO.getProfitabilityStudyCode() : null);
		aFinancialApprovalDetailOTO.setExternalProfitabilityStudyUrl(aExternalProfitabilityStudyUrl);
		aFinancialApprovalDetailOTO.setProfitabilityStudyCreatedAt(
				aProfitabilityStudyEO != null ? aProfitabilityStudyEO.getCreatedAt() : null);

		aFinancialApprovalDetailOTO.setCreatedByUserName(null);
		aFinancialApprovalDetailOTO.setCreatedAt(null);
		aFinancialApprovalDetailOTO.setChangedByUserName(null);
		aFinancialApprovalDetailOTO.setChangedAt(null);

		aFinancialApprovalDetailOTO.setFinancialApprovalDeletionPermissionLevel(aFinancialApprovalDeletionPermissionLevel);
		aFinancialApprovalDetailOTO.setFinancialApprovalStateModificationPermissionLevel(aFinancialApprovalStateModificationPermissionLevel);
		aFinancialApprovalDetailOTO.setCustomerViewingPermissionLevel(aCustomerViewingPermissionLevel);
		aFinancialApprovalDetailOTO.setProtocolViewingPermissionLevel(aProtocolViewingPermissionLevel);
		aFinancialApprovalDetailOTO.setProtocolRequestViewingPermissionLevel(aProtocolRequestViewingPermissionLevel);
		aFinancialApprovalDetailOTO.setExternalProfitabilityStudyViewingPermissionLevel(aExternalProfitabilityStudyViewingPermissionLevel);
		aFinancialApprovalDetailOTO.setViewFinancialApprovalBaseDataPermissionLevel(aFinancialApprovalBaseDataViewingPermissionLevel);
		aFinancialApprovalDetailOTO.setViewFinancialApprovalAuthorizationListPermissionLevel(
				aFinancialApprovalAuthorizationListViewingPermissionLevel);
		aFinancialApprovalDetailOTO.setViewFinancialApprovalRequestListPermissionLevel(aFinancialApprovalRequestListViewingPermissionLevel);

		return aFinancialApprovalDetailOTO;
	}

	/**
	 * Fills {@link BCiFinancialApprovalCommonBaseDataOTO}
	 *
	 * @param aFinancialApprovalCommonBaseDataOTO OTO to fill
	 * @param aIsDefault is default
	 * @param aMarketEO market
	 * @param aMandantEO mandant
	 * @param aFinancialApprovalEO financial approval
	 * @param aExchangeCurrencyEO exchange currency
	 * @param aFinancialApprovalCarSegmentList financial approval car segment list
	 * @param aMarketFieldPermissionLevel market field permission level
	 * @param aMandantFieldPermissionLevel mandant field permission level
	 * @return filled OTO
	 */
	public BCigdFinancialApprovalCommonBaseDataOTO fillFinancialApprovalCommonBaseDataOTO(
			BCigdFinancialApprovalCommonBaseDataOTO aFinancialApprovalCommonBaseDataOTO,
			boolean aIsDefault,
			BCcMarketEO aMarketEO,
			BCcMandantEO aMandantEO,
			BCcFinancialApprovalEO aFinancialApprovalEO,
			BCcCurrencyEO aExchangeCurrencyEO,
			List<BCcFinancialApprovalCarSegmentEO> aFinancialApprovalCarSegmentList,
			BCnPermissionLevel aMarketFieldPermissionLevel,
			BCnPermissionLevel aMandantFieldPermissionLevel) {

		fillMarketMandantContextAwareOTO(
				aFinancialApprovalCommonBaseDataOTO,
				aFinancialApprovalEO,
				aMarketEO,
				aMandantEO,
				aMarketFieldPermissionLevel,
				aMandantFieldPermissionLevel);

		BCcFinancialApprovalCustomerCategoryEO financialApprovalCustomerCategoryEO = aFinancialApprovalEO.getFinancialApprovalCustomerCategory();
		BCiKeyValueOTO<BCcDataId, String> financialApprovalCustomerCategory = financialApprovalCustomerCategoryEO != null
				? fillKeyValueOTO(
				new BCcgdKeyValueOTO<>(),
				financialApprovalCustomerCategoryEO.getFinancialApprovalCustomerCategoryId(),
				financialApprovalCustomerCategoryEO.getCustomerCategoryName())
				: null;

		List<BCiKeyValueOTO<BCcDataId, String>> financialApprovalCarSegmentList = aFinancialApprovalCarSegmentList.stream().map(e -> fillKeyValueOTO(
				new BCcgdKeyValueOTO<>(),
				e.getFinancialApprovalCarSegmentId(),
				e.getCarSegmentName())).collect(
				Collectors.toList());

		BCcPaymentTermLeadTimeTypeEO paymentTermLeadTimeTypeEO = aFinancialApprovalEO.getPaymentTermLeadTimeType();
		BCiKeyValueOTO<BCcDataId, String> paymentTermLeadTimeType = paymentTermLeadTimeTypeEO != null
				? fillKeyValueOTO(
				new BCcgdKeyValueOTO<>(),
				paymentTermLeadTimeTypeEO.getPaymentTermLeadTimeTypeId(),
				BCsLocalizator.getText(paymentTermLeadTimeTypeEO.getDatabaseResourceKey()))
				: null;

		BCcPaymentTermLeadTimeEO paymentTermLeadTimeEO = aFinancialApprovalEO.getPaymentTermLeadTime();
		BCiKeyValueOTO<BCcDataId, Integer> paymentTermLeadTime = paymentTermLeadTimeEO != null
				? fillKeyValueOTO(
				new BCcgdKeyValueOTO<>(),
				paymentTermLeadTimeEO.getPaymentTermLeadTimeId(),
				paymentTermLeadTimeEO.getLeadTimeInDays())
				: null;

		BCcCurrencyEO currencyEO = aFinancialApprovalEO.getCurrency();

		aFinancialApprovalCommonBaseDataOTO.setFinancialApprovalState(aFinancialApprovalEO.getFinancialApprovalState());
		aFinancialApprovalCommonBaseDataOTO.setResponsibleUser(createUserOTO(aFinancialApprovalEO.getResponsibleUser()));
		aFinancialApprovalCommonBaseDataOTO.setProfitabilityStudyCode(aFinancialApprovalEO.getProfitabilityStudyCode());
		aFinancialApprovalCommonBaseDataOTO.setConfidential(aFinancialApprovalEO.isConfidential());
		aFinancialApprovalCommonBaseDataOTO.setTotalCarCount(aFinancialApprovalEO.getTotalCarCount());
		aFinancialApprovalCommonBaseDataOTO.setRequestedTotalCarCount(aFinancialApprovalEO.getRequestedTotalCarCount());
		aFinancialApprovalCommonBaseDataOTO.setIceCarCount(aFinancialApprovalEO.getIceCarCount());
		aFinancialApprovalCommonBaseDataOTO.setBevPercentage(aFinancialApprovalEO.getBevPercentage());
		aFinancialApprovalCommonBaseDataOTO.setBevCarCount(aFinancialApprovalEO.getBevCarCount());
		aFinancialApprovalCommonBaseDataOTO.setPhevPercentage(aFinancialApprovalEO.getPhevPercentage());
		aFinancialApprovalCommonBaseDataOTO.setPhevCarCount(aFinancialApprovalEO.getPhevCarCount());
		aFinancialApprovalCommonBaseDataOTO.setGrossProfitPerCar(aFinancialApprovalEO.getGrossProfitPerCar());
		aFinancialApprovalCommonBaseDataOTO.setGrossProfitRatio(aFinancialApprovalEO.getGrossProfitRatio());
		aFinancialApprovalCommonBaseDataOTO.setGrossProfitGap(aFinancialApprovalEO.getGrossProfitGap());
		aFinancialApprovalCommonBaseDataOTO.setCo2Ice(aFinancialApprovalEO.getCo2Ice());
		aFinancialApprovalCommonBaseDataOTO.setFinancialApprovalCustomerCategory(financialApprovalCustomerCategory);
		aFinancialApprovalCommonBaseDataOTO.setSalesType(aFinancialApprovalEO.getSalesType());
		aFinancialApprovalCommonBaseDataOTO.setFinancingType(aFinancialApprovalEO.getFinancingType());
		aFinancialApprovalCommonBaseDataOTO.setAdditionalF2mMargin(aFinancialApprovalEO.getAdditionalF2mMargin());
		aFinancialApprovalCommonBaseDataOTO.setIsForcedInternationalValidation(aFinancialApprovalEO.isForcedInternationalValidation());
		aFinancialApprovalCommonBaseDataOTO.setPaymentTermLeadTimeType(paymentTermLeadTimeType);
		aFinancialApprovalCommonBaseDataOTO.setPaymentTermLeadTime(paymentTermLeadTime);
		aFinancialApprovalCommonBaseDataOTO.setPaymentTermLeadTimeTypeName(aFinancialApprovalEO.getPaymentTermLeadTimeTypeName());
		aFinancialApprovalCommonBaseDataOTO.setPaymentTermLeadTimeInDays(aFinancialApprovalEO.getPaymentTermLeadTimeInDays());
		aFinancialApprovalCommonBaseDataOTO.setPriceGuaranteeInMonths(aFinancialApprovalEO.getPriceGuaranteeInMonths());
		aFinancialApprovalCommonBaseDataOTO.setDiscountGuaranteeInMonths(aFinancialApprovalEO.getDiscountGuaranteeInMonths());
		aFinancialApprovalCommonBaseDataOTO.setScheduledDeliverySince(aFinancialApprovalEO.getScheduledDeliverySince());
		aFinancialApprovalCommonBaseDataOTO.setScheduledDeliveryUntil(aFinancialApprovalEO.getScheduledDeliveryUntil());
		aFinancialApprovalCommonBaseDataOTO.setIsInternationalCorporateCustomer(aIsDefault
				? null
				: aFinancialApprovalEO.isInternationalCorporateCustomer());
		aFinancialApprovalCommonBaseDataOTO.setIsInternationalLongTermLeaser(aIsDefault
				? null
				: aFinancialApprovalEO.isInternationalLongTermLeaser());
		aFinancialApprovalCommonBaseDataOTO.setFinancialApprovalCarSegmentList(financialApprovalCarSegmentList);
		aFinancialApprovalCommonBaseDataOTO.setExchangeRate(aFinancialApprovalEO.getExchangeRate());
		aFinancialApprovalCommonBaseDataOTO.setBuybackType(aFinancialApprovalEO.getBuybackType());
		aFinancialApprovalCommonBaseDataOTO.setAverageMonthlyHoldingCost(aFinancialApprovalEO.getAverageMonthlyHoldingCost());
		aFinancialApprovalCommonBaseDataOTO.setEnvisagedReturnSince(aFinancialApprovalEO.getEnvisagedReturnSince());
		aFinancialApprovalCommonBaseDataOTO.setEnvisagedReturnUntil(aFinancialApprovalEO.getEnvisagedReturnUntil());
		aFinancialApprovalCommonBaseDataOTO.setMaximalMileage(aFinancialApprovalEO.getMaximalMileage());
		aFinancialApprovalCommonBaseDataOTO.setMinimalRetentionInMonths(aFinancialApprovalEO.getMinimalRetentionInMonths());
		aFinancialApprovalCommonBaseDataOTO.setIsLatePaymentPenalty(aIsDefault
				? null
				: aFinancialApprovalEO.isLatePaymentPenalty());
		aFinancialApprovalCommonBaseDataOTO.setIsPaymentTerms(aIsDefault
				? null
				: aFinancialApprovalEO.isPaymentTerms());
		aFinancialApprovalCommonBaseDataOTO.setMarketType(aFinancialApprovalEO.getMarketType());
		aFinancialApprovalCommonBaseDataOTO.setIsDeliveredFromInventory(aIsDefault
				? null
				: aFinancialApprovalEO.isDeliveredFromInventory());
		aFinancialApprovalCommonBaseDataOTO.setIsDecreaseOfCars(aIsDefault
				? null
				: aFinancialApprovalEO.isDecreaseOfCars());
		aFinancialApprovalCommonBaseDataOTO.setTotalCustomerInventory(aFinancialApprovalEO.getTotalCustomerInventory());
		aFinancialApprovalCommonBaseDataOTO.setSharePerBrandInPercentage(aFinancialApprovalEO.getSharePerBrandInPercentage());
		aFinancialApprovalCommonBaseDataOTO.setComment(aFinancialApprovalEO.getComment());
		aFinancialApprovalCommonBaseDataOTO.setCurrencySymbol(currencyEO.getCurrencySymbol());
		aFinancialApprovalCommonBaseDataOTO.setExchangeCurrencySymbol(
				aExchangeCurrencyEO != null ? aExchangeCurrencyEO.getCurrencySymbol() : null);
		aFinancialApprovalCommonBaseDataOTO.setDistanceUnitType(aMarketEO.getDistanceUnitType());

		return aFinancialApprovalCommonBaseDataOTO;
	}

	private BCigdMarketMandantContextAwareOTO fillMarketMandantContextAwareOTO(
			BCigdMarketMandantContextAwareOTO aMarketMandantContextAwareOTO,
			BCcFinancialApprovalEO aFinancialApprovalEO,
			BCcMarketEO aMarketEO,
			BCcMandantEO aMandantEO,
			BCnPermissionLevel aMarketFieldPermissionLevel,
			BCnPermissionLevel aMandantFieldPermissionLevel) {

		BCnDataOriginType originType = aFinancialApprovalEO.getOriginType();
		if (originType == null || !originType.isMigration() || aMandantEO != null
				|| StringUtils.isEmpty(aFinancialApprovalEO.getExternalMarketMandantCode())) {
			fillMarketMandantContextAwareOTO(
					aMarketMandantContextAwareOTO,
					aMarketEO,
					aMandantEO,
					aMarketFieldPermissionLevel,
					aMandantFieldPermissionLevel);
			return aMarketMandantContextAwareOTO;
		}

		fillMarketContextAwareOTO(aMarketMandantContextAwareOTO, aMarketEO, aMarketFieldPermissionLevel);

		BCigdMandantKeyValueOTO mandantKeyValueOTO = new BCcgdMandantKeyValueOTO();
		fillKeyValueOTO(mandantKeyValueOTO, null, aFinancialApprovalEO.getExternalMarketMandantCode());
		mandantKeyValueOTO.setMandantCode(aFinancialApprovalEO.getExternalMarketMandantCode());

		aMarketMandantContextAwareOTO.setMandant(mandantKeyValueOTO);
		aMarketMandantContextAwareOTO.setMandantCode(aFinancialApprovalEO.getExternalMarketMandantCode());
		aMarketMandantContextAwareOTO.setMandantFieldPermissionLevel(aMandantFieldPermissionLevel);

		return aMarketMandantContextAwareOTO;
	}

	/**
	 * Fills {@link BCiFinancialApprovalBaseDataOTO}
	 *
	 * @param aFinancialApprovalBaseDataOTO OTO to fill
	 * @param aIsDefault is default
	 * @param aMarketEO market
	 * @param aMandantEO mandant
	 * @param aCustomerId customer id
	 * @param aProtocolId protocol id
	 * @param aProtocolRequestId protocol request id
	 * @param aProfitabilityStudyId profitability study id
	 * @param aFinancialApprovalEO financial approval
	 * @param aFinancialApprovalProperties financial approval properties
	 * @param aExchangeCurrencyEO exchange currency
	 * @param aIsDelayedProfitabilityStudyDocumentWarning isDelayedProfitabilityStudyDocumentWarning
	 * @param aTooltipMap tooltip map
	 * @param aFieldDescriptorList field descriptor list
	 * @param aFinancialApprovalCarSegmentList financial approval car segment list
	 * @param aFinancialApprovalDocumentList financial approval document list
	 * @param aMarketFieldPermissionLevel market field permission level
	 * @param aMandantFieldPermissionLevel mandant field permission level
	 * @param aProfitabilityStudyCodeFieldPermissionLevel field permission
	 * @param aIsConfidentialFieldPermissionLevel field permission
	 * @param aTotalCarCountFieldPermissionLevel field permission
	 * @param aRequestedTotalCarCountFieldPermissionLevel field permission
	 * @param aBevFieldPermissionLevel field permission
	 * @param aPhevFieldPermissionLevel field permission
	 * @param aGrossProfitPerCarFieldPermissionLevel field permission
	 * @param aGrossProfitRatioFieldPermissionLevel field permission
	 * @param aGrossProfitGapFieldPermissionLevel field permission
	 * @param aExchangeRateFieldPermissionLevel field permission
	 * @param aCustomerCategoryFieldPermissionLevel field permission
	 * @param aSalesTypeFieldPermissionLevel field permission
	 * @param aFinancingTypeFieldPermissionLevel field permission
	 * @param aF2mMarginFieldPermissionLevel field permission
	 * @param aBuybackTypeFieldPermissionLevel field permission
	 * @param aAverageMonthlyHoldingCostFieldPermissionLevel field permission
	 * @param aEnvisagedReturnFieldPermissionLevel field permission
	 * @param aMaximalMileageFieldPermissionLevel field permission
	 * @param aMinimalRetentionInMonthsFieldPermissionLevel field permission
	 * @param aFinancialApprovalPropertiesFieldPermissionLevel field permission
	 * @param aIsPaymentTermsFieldPermissionLevel field permission
	 * @param aPaymentTermLeadTimeTypeFieldPermissionLevel field permission
	 * @param aPaymentTermLeadTimeFieldPermissionLevel field permission
	 * @param aPaymentTermLeadTimeTypeNameFieldPermissionLevel field permission
	 * @param aPaymentTermLeadTimeInDaysFieldPermissionLevel field permission
	 * @param aFinancialApprovalBaseDataModificationPermissionLevel financial approval base data modification permission level
	 * @return filled OTO
	 */
	public BCigdFinancialApprovalBaseDataOTO fillFinancialApprovalBaseDataOTO(
			BCigdFinancialApprovalBaseDataOTO aFinancialApprovalBaseDataOTO,
			boolean aIsDefault, BCcMarketEO aMarketEO,
			BCcMandantEO aMandantEO,
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId,
			BCcDataId aProfitabilityStudyId,
			BCcFinancialApprovalEO aFinancialApprovalEO,
			String aFinancialApprovalProperties,
			BCcCurrencyEO aExchangeCurrencyEO,
			boolean aIsDelayedProfitabilityStudyDocumentWarning,
			Map<String, String> aTooltipMap,
			List<BCiFieldDescriptorOTO> aFieldDescriptorList,
			List<BCcFinancialApprovalCarSegmentEO> aFinancialApprovalCarSegmentList,
			List<BCiFinancialApprovalDocumentOTO> aFinancialApprovalDocumentList,
			BCnPermissionLevel aMarketFieldPermissionLevel,
			BCnPermissionLevel aMandantFieldPermissionLevel,
			BCnPermissionLevel aProfitabilityStudyCodeFieldPermissionLevel,
			BCnPermissionLevel aIsConfidentialFieldPermissionLevel,
			BCnPermissionLevel aTotalCarCountFieldPermissionLevel,
			BCnPermissionLevel aRequestedTotalCarCountFieldPermissionLevel,
			BCnPermissionLevel aBevFieldPermissionLevel,
			BCnPermissionLevel aPhevFieldPermissionLevel,
			BCnPermissionLevel aGrossProfitPerCarFieldPermissionLevel,
			BCnPermissionLevel aGrossProfitRatioFieldPermissionLevel,
			BCnPermissionLevel aGrossProfitGapFieldPermissionLevel,
			BCnPermissionLevel aExchangeRateFieldPermissionLevel,
			BCnPermissionLevel aCustomerCategoryFieldPermissionLevel,
			BCnPermissionLevel aSalesTypeFieldPermissionLevel,
			BCnPermissionLevel aFinancingTypeFieldPermissionLevel,
			BCnPermissionLevel aF2mMarginFieldPermissionLevel,
			BCnPermissionLevel aBuybackTypeFieldPermissionLevel,
			BCnPermissionLevel aAverageMonthlyHoldingCostFieldPermissionLevel,
			BCnPermissionLevel aEnvisagedReturnFieldPermissionLevel,
			BCnPermissionLevel aMaximalMileageFieldPermissionLevel,
			BCnPermissionLevel aMinimalRetentionInMonthsFieldPermissionLevel,
			BCnPermissionLevel aFinancialApprovalPropertiesFieldPermissionLevel,
			BCnPermissionLevel aIsPaymentTermsFieldPermissionLevel,
			BCnPermissionLevel aPaymentTermLeadTimeTypeFieldPermissionLevel,
			BCnPermissionLevel aPaymentTermLeadTimeFieldPermissionLevel,
			BCnPermissionLevel aPaymentTermLeadTimeTypeNameFieldPermissionLevel,
			BCnPermissionLevel aPaymentTermLeadTimeInDaysFieldPermissionLevel,
			BCnPermissionLevel aFinancialApprovalBaseDataModificationPermissionLevel) {

		fillFinancialApprovalCommonBaseDataOTO(
				aFinancialApprovalBaseDataOTO,
				aIsDefault,
				aMarketEO,
				aMandantEO,
				aFinancialApprovalEO,
				aExchangeCurrencyEO,
				aFinancialApprovalCarSegmentList,
				aMarketFieldPermissionLevel, aMandantFieldPermissionLevel);

		aFinancialApprovalBaseDataOTO.setCustomerId(aCustomerId);
		aFinancialApprovalBaseDataOTO.setProtocolId(aProtocolId);
		aFinancialApprovalBaseDataOTO.setProtocolRequestId(aProtocolRequestId);
		aFinancialApprovalBaseDataOTO.setProfitabilityStudyId(aProfitabilityStudyId);
		aFinancialApprovalBaseDataOTO.setFinancialApprovalProperties(aFinancialApprovalProperties);

		aFinancialApprovalBaseDataOTO.setTooltipMap(aTooltipMap);
		aFinancialApprovalBaseDataOTO.setFieldDescriptorList(aFieldDescriptorList);

		aFinancialApprovalBaseDataOTO.setDelayedProfitabilityStudyDocumentWarning(aIsDelayedProfitabilityStudyDocumentWarning);
		aFinancialApprovalBaseDataOTO.setDocumentList(aFinancialApprovalDocumentList);

		aFinancialApprovalBaseDataOTO.setProfitabilityStudyCodeFieldPermissionLevel(aProfitabilityStudyCodeFieldPermissionLevel);
		aFinancialApprovalBaseDataOTO.setIsConfidentialFieldPermissionLevel(aIsConfidentialFieldPermissionLevel);
		aFinancialApprovalBaseDataOTO.setTotalCarCountFieldPermissionLevel(aTotalCarCountFieldPermissionLevel);
		aFinancialApprovalBaseDataOTO.setRequestedTotalCarCountFieldPermissionLevel(aRequestedTotalCarCountFieldPermissionLevel);
		aFinancialApprovalBaseDataOTO.setBevPercentageFieldPermissionLevel(aBevFieldPermissionLevel);
		aFinancialApprovalBaseDataOTO.setPhevPercentageFieldPermissionLevel(aPhevFieldPermissionLevel);
		aFinancialApprovalBaseDataOTO.setGrossProfitPerCarFieldPermissionLevel(aGrossProfitPerCarFieldPermissionLevel);
		aFinancialApprovalBaseDataOTO.setGrossProfitRatioFieldPermissionLevel(aGrossProfitRatioFieldPermissionLevel);
		aFinancialApprovalBaseDataOTO.setGrossProfitGapFieldPermissionLevel(aGrossProfitGapFieldPermissionLevel);
		aFinancialApprovalBaseDataOTO.setExchangeRateFieldPermissionLevel(aExchangeRateFieldPermissionLevel);
		aFinancialApprovalBaseDataOTO.setCustomerCategoryFieldPermissionLevel(aCustomerCategoryFieldPermissionLevel);
		aFinancialApprovalBaseDataOTO.setSalesTypeFieldPermissionLevel(aSalesTypeFieldPermissionLevel);
		aFinancialApprovalBaseDataOTO.setFinancingTypeFieldPermissionLevel(aFinancingTypeFieldPermissionLevel);
		aFinancialApprovalBaseDataOTO.setAdditionalF2mMarginFieldPermissionLevel(aF2mMarginFieldPermissionLevel);
		aFinancialApprovalBaseDataOTO.setBuybackTypeFieldPermissionLevel(aBuybackTypeFieldPermissionLevel);
		aFinancialApprovalBaseDataOTO.setAverageMonthlyHoldingCostFieldPermissionLevel(aAverageMonthlyHoldingCostFieldPermissionLevel);
		aFinancialApprovalBaseDataOTO.setEnvisagedReturnFieldPermissionLevel(aEnvisagedReturnFieldPermissionLevel);
		aFinancialApprovalBaseDataOTO.setMaximalMileageFieldPermissionLevel(aMaximalMileageFieldPermissionLevel);
		aFinancialApprovalBaseDataOTO.setMinimalRetentionInMonthsFieldPermissionLevel(aMinimalRetentionInMonthsFieldPermissionLevel);
		aFinancialApprovalBaseDataOTO.setIsPaymentTermsFieldPermissionLevel(aIsPaymentTermsFieldPermissionLevel);
		aFinancialApprovalBaseDataOTO.setPaymentTermLeadTimeTypeFieldPermissionLevel(aPaymentTermLeadTimeTypeFieldPermissionLevel);
		aFinancialApprovalBaseDataOTO.setPaymentTermLeadTimeFieldPermissionLevel(aPaymentTermLeadTimeFieldPermissionLevel);
		aFinancialApprovalBaseDataOTO.setPaymentTermLeadTimeTypeNameFieldPermissionLevel(aPaymentTermLeadTimeTypeNameFieldPermissionLevel);
		aFinancialApprovalBaseDataOTO.setPaymentTermLeadTimeInDaysFieldPermissionLevel(aPaymentTermLeadTimeInDaysFieldPermissionLevel);
		aFinancialApprovalBaseDataOTO.setFinancialApprovalPropertiesFieldPermissionLevel(aFinancialApprovalPropertiesFieldPermissionLevel);

		aFinancialApprovalBaseDataOTO.setFinancialApprovalBaseDataModificationPermissionLevel(
				aFinancialApprovalBaseDataModificationPermissionLevel);

		aFinancialApprovalBaseDataOTO.setChangeTimestamp(aFinancialApprovalEO.getChangeTimestamp());

		return aFinancialApprovalBaseDataOTO;
	}

	/**
	 * Fills {@link BCiFinancialApprovalDocumentOTO}
	 *
	 * @param aFinancialApprovalDocumentOTO TO to fill
	 * @param aFinancialApprovalDocumentEO document EO
	 * @param aFinancialApprovalDocumentModificationPermissionLevel modification permission level
	 * @return filled TO
	 */
	public BCigdFinancialApprovalDocumentOTO fillFinancialApprovalDocumentOTO(
			BCigdFinancialApprovalDocumentOTO aFinancialApprovalDocumentOTO,
			BCcFinancialApprovalDocumentEO aFinancialApprovalDocumentEO,
			BCnPermissionLevel aFinancialApprovalDocumentModificationPermissionLevel) {

		BCcDocumentEO documentEO = aFinancialApprovalDocumentEO.getDocument();
		BCcFinancialApprovalDocumentTypeEO financialApprovalDocumentTypeEO = aFinancialApprovalDocumentEO.getFinancialApprovalDocumentType();

		fillFinancialApprovalDocumentOTO(
				aFinancialApprovalDocumentOTO,
				documentEO,
				financialApprovalDocumentTypeEO,
				aFinancialApprovalDocumentEO.getCreatedBy(),
				aFinancialApprovalDocumentEO.getCreatedAt(),
				aFinancialApprovalDocumentModificationPermissionLevel);

		return aFinancialApprovalDocumentOTO;
	}

	/**
	 * Fills {@link BCiFinancialApprovalDocumentOTO}
	 *
	 * @param aFinancialApprovalDocumentOTO TO to fill
	 * @param aDocumentEO document
	 * @param aFinancialApprovalDocumentTypeEO document type
	 * @param aUserEO user
	 * @param aCreatedAt created at
	 * @param aModificationPermissionLevel modification permission level
	 * @return filled OTO
	 */
	public BCigdFinancialApprovalDocumentOTO fillFinancialApprovalDocumentOTO(
			BCigdFinancialApprovalDocumentOTO aFinancialApprovalDocumentOTO,
			BCcDocumentEO aDocumentEO,
			BCcFinancialApprovalDocumentTypeEO aFinancialApprovalDocumentTypeEO,
			BCcUserEO aUserEO,
			Date aCreatedAt,
			BCnPermissionLevel aModificationPermissionLevel) {

		aFinancialApprovalDocumentOTO.setDocumentId(aDocumentEO.getDocumentId());
		aFinancialApprovalDocumentOTO.setFinancialApprovalDocumentType(fillKeyValueOTO(
				new BCcgdKeyValueOTO<>(),
				aFinancialApprovalDocumentTypeEO.getFinancialApprovalDocumentTypeId(),
				aFinancialApprovalDocumentTypeEO.getDocumentTypeName()));
		aFinancialApprovalDocumentOTO.setFileName(aDocumentEO.getDocumentName());
		aFinancialApprovalDocumentOTO.setCreatedAt(aCreatedAt);
		aFinancialApprovalDocumentOTO.setCreatedByUserName(resolveDisplayName(aUserEO));
		aFinancialApprovalDocumentOTO.setModificationPermissionLevel(aModificationPermissionLevel);

		return aFinancialApprovalDocumentOTO;
	}

	/**
	 * Fills {@link BCiFinancialApprovalValidationResultOTO}
	 *
	 * @param aFinancialApprovalValidationResultOTO TO to fill
	 * @param aRequestedTotalCarCount requested total car count
	 * @param aIceCarCount ice car count
	 * @param aBevPercentage bev percentage
	 * @param aBevCarCount bev car count
	 * @param aPhevPercentage phev percentage
	 * @param aPhevCarCount phev car count
	 * @param aAdditionalF2mMargin f2m margin
	 * @param aAverageMonthlyHoldingCost average monthly holding cost
	 * @param aEnvisagedReturnSince envisage return since
	 * @param aEnvisagedReturnUntil envisage return until
	 * @param aMaximalMileage maximal mileage
	 * @param aMinimalRetentionInMonths minimal retention in months
	 * @param aAdditionalF2mMarginFieldPermissionLevel field permission
	 * @param aAverageMonthlyHoldingCostFieldPermissionLevel field permission
	 * @param aEnvisagedReturnFieldPermissionLevel field permission
	 * @param aMaximalMileageFieldPermissionLevel field permission
	 * @param aMinimalRetentionInMonthsFieldPermissionLevel field permission
	 * @return Filled TO
	 */
	public BCigdFinancialApprovalValidationResultOTO fillFinancialApprovalValidationResultOTO(
			BCigdFinancialApprovalValidationResultOTO aFinancialApprovalValidationResultOTO,
			Integer aRequestedTotalCarCount,
			Integer aIceCarCount,
			BigDecimal aBevPercentage,
			Integer aBevCarCount,
			BigDecimal aPhevPercentage,
			Integer aPhevCarCount,
			BigDecimal aAdditionalF2mMargin,
			BigDecimal aAverageMonthlyHoldingCost,
			Date aEnvisagedReturnSince,
			Date aEnvisagedReturnUntil,
			Integer aMaximalMileage,
			Integer aMinimalRetentionInMonths,
			BCnPermissionLevel aAdditionalF2mMarginFieldPermissionLevel,
			BCnPermissionLevel aAverageMonthlyHoldingCostFieldPermissionLevel,
			BCnPermissionLevel aEnvisagedReturnFieldPermissionLevel,
			BCnPermissionLevel aMaximalMileageFieldPermissionLevel,
			BCnPermissionLevel aMinimalRetentionInMonthsFieldPermissionLevel) {

		aFinancialApprovalValidationResultOTO.setRequestedTotalCarCount(aRequestedTotalCarCount);
		aFinancialApprovalValidationResultOTO.setIceCarCount(aIceCarCount);
		aFinancialApprovalValidationResultOTO.setBevPercentage(aBevPercentage);
		aFinancialApprovalValidationResultOTO.setBevCarCount(aBevCarCount);
		aFinancialApprovalValidationResultOTO.setPhevPercentage(aPhevPercentage);
		aFinancialApprovalValidationResultOTO.setPhevCarCount(aPhevCarCount);
		aFinancialApprovalValidationResultOTO.setAdditionalF2mMargin(aAdditionalF2mMargin);
		aFinancialApprovalValidationResultOTO.setAverageMonthlyHoldingCost(aAverageMonthlyHoldingCost);
		aFinancialApprovalValidationResultOTO.setEnvisagedReturnSince(aEnvisagedReturnSince);
		aFinancialApprovalValidationResultOTO.setEnvisagedReturnUntil(aEnvisagedReturnUntil);
		aFinancialApprovalValidationResultOTO.setMaximalMileage(aMaximalMileage);
		aFinancialApprovalValidationResultOTO.setMinimalRetentionInMonths(aMinimalRetentionInMonths);

		aFinancialApprovalValidationResultOTO.setAdditionalF2mMarginFieldPermissionLevel(aAdditionalF2mMarginFieldPermissionLevel);
		aFinancialApprovalValidationResultOTO.setAverageMonthlyHoldingCostFieldPermissionLevel(aAverageMonthlyHoldingCostFieldPermissionLevel);
		aFinancialApprovalValidationResultOTO.setEnvisagedReturnFieldPermissionLevel(aEnvisagedReturnFieldPermissionLevel);
		aFinancialApprovalValidationResultOTO.setMaximalMileageFieldPermissionLevel(aMaximalMileageFieldPermissionLevel);
		aFinancialApprovalValidationResultOTO.setMinimalRetentionInMonthsFieldPermissionLevel(aMinimalRetentionInMonthsFieldPermissionLevel);

		return aFinancialApprovalValidationResultOTO;
	}

	/**
	 * Fills {@link BCiFinancialApprovalCreationResultOTO}
	 *
	 * @param aFinancialApprovalCreationResultOTO TO to fill
	 * @param aSuccess success
	 * @param aFinancialApprovalId financial approval id
	 * @param aProfitabilityStudyDocument deal sheet documnent tOTO
	 * @param aSkippableMessageList skippable message list
	 * @return filled OTO
	 */
	public BCigdFinancialApprovalCreationResultOTO fillFinancialApprovalCreationResultOTO(
			BCigdFinancialApprovalCreationResultOTO aFinancialApprovalCreationResultOTO,
			boolean aSuccess,
			BCcDataId aFinancialApprovalId,
			BCiFinancialApprovalDocumentOTO aProfitabilityStudyDocument,
			List<BCiSkippableMessageOTO> aSkippableMessageList) {

		aFinancialApprovalCreationResultOTO.setSuccess(aSuccess);
		aFinancialApprovalCreationResultOTO.setFinancialApprovalId(aFinancialApprovalId);
		aFinancialApprovalCreationResultOTO.setProfitabilityStudyDocument(aProfitabilityStudyDocument);
		aFinancialApprovalCreationResultOTO.setSkippableMessageList(aSkippableMessageList);

		return aFinancialApprovalCreationResultOTO;
	}

	/**
	 * Fills {@link BCiFinancialApprovalStateModificationResultOTO}
	 *
	 * @param aFinancialApprovalStateModificationResultOTO TO to fill
	 * @param aSuccess success
	 * @param aMessageOTO message OTO
	 * @param aIsManualInternationalFlagNeeded is international flag needed
	 * @return filled TO
	 */
	public BCigdFinancialApprovalStateModificationResultOTO fillFinancialApprovalStateModificationResultOTO(
			BCigdFinancialApprovalStateModificationResultOTO aFinancialApprovalStateModificationResultOTO,
			Boolean aSuccess,
			BCiMessageOTO aMessageOTO,
			Boolean aIsManualInternationalFlagNeeded) {

		fillModificationResultOTO(
				aFinancialApprovalStateModificationResultOTO,
				aSuccess,
				aMessageOTO);

		aFinancialApprovalStateModificationResultOTO.setIsManualInternationalFlagNeeded(aIsManualInternationalFlagNeeded);

		return aFinancialApprovalStateModificationResultOTO;
	}

	/**
	 * Fills {@link BCiFinancialApprovalAuthorizationBrowseViewOTO}
	 *
	 * @param aFinancialApprovalAuthorizationBrowseViewOTO TO to fill
	 * @param aFinancialApprovalAuthorizationItemList item list
	 * @param aFinancialApprovalAuthorizationItemCount item count
	 * @param aFinancialApprovalAuthorizationListExportPermissionLevel permission
	 * @return filled TO
	 */
	public BCigdFinancialApprovalAuthorizationBrowseViewOTO fillFinancialApprovalAuthorizationBrowseViewOTO(
			BCcgdFinancialApprovalAuthorizationBrowseViewOTO aFinancialApprovalAuthorizationBrowseViewOTO,
			List<BCiFinancialApprovalAuthorizationItemOTO> aFinancialApprovalAuthorizationItemList,
			Long aFinancialApprovalAuthorizationItemCount,
			BCnPermissionLevel aFinancialApprovalAuthorizationListExportPermissionLevel) {

		fillBaseDataList(
				aFinancialApprovalAuthorizationBrowseViewOTO,
				aFinancialApprovalAuthorizationItemList,
				aFinancialApprovalAuthorizationItemCount);
		aFinancialApprovalAuthorizationBrowseViewOTO.setFinancialApprovalAuthorizationListExportPermissionLevel(
				aFinancialApprovalAuthorizationListExportPermissionLevel);

		return aFinancialApprovalAuthorizationBrowseViewOTO;
	}

	/**
	 * Fills {@link BCiFinancialApprovalAuthorizationItemOTO}
	 *
	 * @param aFinancialApprovalAuthorizationItemOTO TO to fill
	 * @param aFinancialApprovalAuthorizationFlatItemOTO the financial approval authorization flat item oto
	 * @param aFinancialApprovalAuthorizationStateModificationPermissionLevel the a financial approval authorization state modification permission level
	 * @return filled TO
	 */
	public BCigdFinancialApprovalAuthorizationItemOTO fillFinancialApprovalAuthorizationItemOTO(
			BCigdFinancialApprovalAuthorizationItemOTO aFinancialApprovalAuthorizationItemOTO,
			BCiFinancialApprovalAuthorizationFlatItemOTO aFinancialApprovalAuthorizationFlatItemOTO,
			BCnPermissionLevel aFinancialApprovalAuthorizationStateModificationPermissionLevel) {

		aFinancialApprovalAuthorizationItemOTO.setFinancialApprovalAuthorizationId(aFinancialApprovalAuthorizationFlatItemOTO.getFinancialApprovalAuthorizationId());
		aFinancialApprovalAuthorizationItemOTO.setRanking(aFinancialApprovalAuthorizationFlatItemOTO.getRanking());
		aFinancialApprovalAuthorizationItemOTO.setAuthorizationGroupId(aFinancialApprovalAuthorizationFlatItemOTO.getAuthorizationGroupId());
		aFinancialApprovalAuthorizationItemOTO.setAuthorizationGroupName(aFinancialApprovalAuthorizationFlatItemOTO.getAuthorizationGroupName());
		aFinancialApprovalAuthorizationItemOTO.setAuthorizationLevel(aFinancialApprovalAuthorizationFlatItemOTO.getAuthorizationLevel());
		aFinancialApprovalAuthorizationItemOTO.setAuthorizationType(aFinancialApprovalAuthorizationFlatItemOTO.getAuthorizationType());
		aFinancialApprovalAuthorizationItemOTO.setAuthorizationState(aFinancialApprovalAuthorizationFlatItemOTO.getAuthorizationState());
		aFinancialApprovalAuthorizationItemOTO.setChangedByUserName(aFinancialApprovalAuthorizationFlatItemOTO.getChangedByUserName());
		aFinancialApprovalAuthorizationItemOTO.setChangedAt(aFinancialApprovalAuthorizationFlatItemOTO.getChangedAt());
		aFinancialApprovalAuthorizationItemOTO.setComment(aFinancialApprovalAuthorizationFlatItemOTO.getComment());

		aFinancialApprovalAuthorizationItemOTO.setFinancialApprovalAuthorizationStateModificationPermissionLevel(
				aFinancialApprovalAuthorizationStateModificationPermissionLevel);

		return aFinancialApprovalAuthorizationItemOTO;
	}

	/**
	 * Fills {@link BCiFinancialApprovalRequestBrowseViewOTO}
	 *
	 * @param aFinancialApprovalRequestBrowseViewOTO TO to fill
	 * @param aFinancialApprovalRequestItemList list
	 * @param aFinancialApprovalRequestItemCount count
	 * @param aFinancialApprovalRequestListExportPermissionLevel permission level
	 * @param aFinancialApprovalRequestCreationPermissionLevel permission level
	 * @return filled TO
	 */
	public BCigdFinancialApprovalRequestBrowseViewOTO fillFinancialApprovalRequestBrowseViewOTO(
			BCigdFinancialApprovalRequestBrowseViewOTO aFinancialApprovalRequestBrowseViewOTO,
			List<BCiFinancialApprovalRequestItemOTO> aFinancialApprovalRequestItemList,
			Long aFinancialApprovalRequestItemCount,
			BCnPermissionLevel aFinancialApprovalRequestListExportPermissionLevel,
			BCnPermissionLevel aFinancialApprovalRequestCreationPermissionLevel) {

		fillBaseDataList(aFinancialApprovalRequestBrowseViewOTO, aFinancialApprovalRequestItemList, aFinancialApprovalRequestItemCount);
		aFinancialApprovalRequestBrowseViewOTO.setFinancialApprovalRequestListExportPermissionLevel(
				aFinancialApprovalRequestListExportPermissionLevel);
		aFinancialApprovalRequestBrowseViewOTO.setFinancialApprovalRequestCreationPermissionLevel(
				aFinancialApprovalRequestCreationPermissionLevel);

		return aFinancialApprovalRequestBrowseViewOTO;
	}

	/**
	 * Fills {@link BCiFinancialApprovalRequestDetailOTO}
	 *
	 * @param aFinancialApprovalRequestDetailOTO TO to fill
	 * @param aFinancialApprovalRequestEO financial approval request EO
	 * @param aLatestFinancialApprovalRequestMessageEO latest financial approval request message EO
	 * @param aCreatorFinancialApprovalAuthorizationGroupEO creator financial approval authorization group EO
	 * @param aFinancialApprovalAuthorizationGroupList financial approval  authorization group list
	 * @param aFinancialApprovalRequestMessageList financial approval request message list
	 * @param aFinancialApprovalRequestMessageCreationPermissionLevel financial approval request message creation permission level
	 * @return filled TO
	 */
	public BCigdFinancialApprovalRequestDetailOTO fillFinancialApprovalRequestDetailOTO(
			BCigdFinancialApprovalRequestDetailOTO aFinancialApprovalRequestDetailOTO,
			BCcFinancialApprovalRequestEO aFinancialApprovalRequestEO,
			BCcFinancialApprovalRequestMessageEO aLatestFinancialApprovalRequestMessageEO,
			BCcFinancialApprovalAuthorizationGroupEO aCreatorFinancialApprovalAuthorizationGroupEO,
			List<BCiKeyValueOTO<BCcDataId, String>> aFinancialApprovalAuthorizationGroupList,
			List<BCiFinancialApprovalRequestMessageOTO> aFinancialApprovalRequestMessageList,
			BCnPermissionLevel aFinancialApprovalRequestMessageCreationPermissionLevel) {

		BCcFinancialApprovalRequestTypeEO financialApprovalRequestTypeEO = aFinancialApprovalRequestEO.getFinancialApprovalRequestType();
		BCiKeyValueOTO<BCcDataId, String> financialApprovalRequestTypeOTO = fillKeyValueOTO(
				new BCcgdKeyValueOTO<>(),
				financialApprovalRequestTypeEO.getFinancialApprovalRequestTypeId(),
				financialApprovalRequestTypeEO.getRequestTypeName());

		aFinancialApprovalRequestDetailOTO.setFinancialApprovalRequestId(aFinancialApprovalRequestEO.getFinancialApprovalRequestId());
		aFinancialApprovalRequestDetailOTO.setFinancialApprovalRequestType(financialApprovalRequestTypeOTO);
		aFinancialApprovalRequestDetailOTO.setSubject(aFinancialApprovalRequestEO.getSubject());
		aFinancialApprovalRequestDetailOTO.setCreatedByUserName(resolveUserName(
				aFinancialApprovalRequestEO.getCreatedBy(),
				aCreatorFinancialApprovalAuthorizationGroupEO));
		aFinancialApprovalRequestDetailOTO.setCreatedAt(aFinancialApprovalRequestEO.getCreatedAt());
		aFinancialApprovalRequestDetailOTO.setChangedByUserName(resolveDisplayName(aLatestFinancialApprovalRequestMessageEO.getCreatedBy()));
		aFinancialApprovalRequestDetailOTO.setChangedAt(aLatestFinancialApprovalRequestMessageEO.getCreatedAt());

		aFinancialApprovalRequestDetailOTO.setFinancialApprovalAuthorizationGroupList(aFinancialApprovalAuthorizationGroupList);
		aFinancialApprovalRequestDetailOTO.setFinancialApprovalRequestMessageList(aFinancialApprovalRequestMessageList);

		aFinancialApprovalRequestDetailOTO.setFinancialApprovalRequestMessageCreationPermissionLevel(
				aFinancialApprovalRequestMessageCreationPermissionLevel);
		aFinancialApprovalRequestDetailOTO.setChangeTimestamp(aFinancialApprovalRequestEO.getChangeTimestamp());
		return aFinancialApprovalRequestDetailOTO;
	}

	/**
	 * Fills {@link BCiKeyValueOTO}
	 *
	 * @param aKeyValueOTO key value OTO
	 * @param aFinancialApprovalAuthorizationGroupEO financial approval authrozaion group EO
	 * @param aFinancialApprovalEO financial approval EO
	 * @return filled TO
	 */
	public BCiKeyValueOTO<BCcDataId, String> fillFinancialApprovalAuthorizationGroupKeyValueOTO(
			BCigdKeyValueOTO<BCcDataId, String> aKeyValueOTO,
			BCcFinancialApprovalAuthorizationGroupEO aFinancialApprovalAuthorizationGroupEO, BCcFinancialApprovalEO aFinancialApprovalEO) {

		String text;
		if (BCnFinancialApprovalAuthorizationGroupType.FINANCIAL_APPROVAL_CREATOR.equals(aFinancialApprovalAuthorizationGroupEO.getAuthorizationGroupType())) {
			text = resolveDisplayName(aFinancialApprovalEO.getCreatedBy());
		}
		else {
			text = aFinancialApprovalAuthorizationGroupEO.getAuthorizationGroupName();
		}

		fillKeyValueOTO(aKeyValueOTO, aFinancialApprovalAuthorizationGroupEO.getFinancialApprovalAuthorizationGroupId(), text);

		return aKeyValueOTO;
	}

	/**
	 * Fills {@link BCiFinancialApprovalRequestMessageOTO}
	 *
	 * @param aFinancialApprovalRequestMessageOTO TO to fill
	 * @param aFinancialApprovalRequestMessageEO financial approval request message EO
	 * @return filled TO
	 */
	public BCigdFinancialApprovalRequestMessageOTO fillFinancialApprovalRequestMessageOTO(
			BCigdFinancialApprovalRequestMessageOTO aFinancialApprovalRequestMessageOTO,
			BCcFinancialApprovalRequestMessageEO aFinancialApprovalRequestMessageEO) {

		List<BCiKeyValueOTO<BCcDataId, String>> documentList = aFinancialApprovalRequestMessageEO.getFinancialApprovalRequestMessageDocumentCollection().stream()
				.map(BCcFinancialApprovalRequestMessageDocumentEO::getDocument)
				.map(e -> createDocumentDescriptionOTO(e, true))
				.collect(Collectors.toList());

		aFinancialApprovalRequestMessageOTO.setFinancialApprovalRequestMessageId(aFinancialApprovalRequestMessageEO.getFinancialApprovalRequestMessageId());
		aFinancialApprovalRequestMessageOTO.setCreatedByUserName(resolveUserName(
				aFinancialApprovalRequestMessageEO.getCreatedBy(),
				aFinancialApprovalRequestMessageEO.getCreatedByAuthorizationGroup()));
		aFinancialApprovalRequestMessageOTO.setCreatedAt(aFinancialApprovalRequestMessageEO.getCreatedAt());
		aFinancialApprovalRequestMessageOTO.setMessage(aFinancialApprovalRequestMessageEO.getMessage());
		aFinancialApprovalRequestMessageOTO.setDocumentList(documentList);
		aFinancialApprovalRequestMessageOTO.setChangeTimestamp(aFinancialApprovalRequestMessageEO.getChangeTimestamp());

		return aFinancialApprovalRequestMessageOTO;
	}

	private String resolveUserName(BCcUserEO aUserEO, BCcFinancialApprovalAuthorizationGroupEO aFinancialApprovalAuthorizationGroupEO) {
		String userName = resolveDisplayName(aUserEO);
		if (userName == null) {
			return null;
		}
		if (aFinancialApprovalAuthorizationGroupEO != null && !BCnFinancialApprovalAuthorizationGroupType.FINANCIAL_APPROVAL_CREATOR.equals(
				aFinancialApprovalAuthorizationGroupEO.getAuthorizationGroupType())) {
			userName += " (" + aFinancialApprovalAuthorizationGroupEO.getAuthorizationGroupName() + ")";
		}
		return userName;
	}

	/**
	 * Fills {@link BCiFinancialApprovalRequestDetailOTO}
	 *
	 * @param aFinancialApprovalRequestDetailOTO TO to fill
	 * @param aFinancialApprovalEO financial approval EO
	 * @param aFinancialApprovalAuthorizationGroupEO financial approval authorization group EO
	 * @param aCreatedBy created by
	 * @param aCreatedAt created at
	 * @param aFinancialApprovalRequestMessageCreationPermissionLevel permission level
	 * @return filled TO
	 */
	public BCigdFinancialApprovalRequestDetailOTO fillFinancialApprovalRequestDetailForNew(
			BCigdFinancialApprovalRequestDetailOTO aFinancialApprovalRequestDetailOTO,
			BCcFinancialApprovalEO aFinancialApprovalEO,
			BCcFinancialApprovalAuthorizationGroupEO aFinancialApprovalAuthorizationGroupEO,
			BCcUserEO aCreatedBy,
			Date aCreatedAt,
			BCnPermissionLevel aFinancialApprovalRequestMessageCreationPermissionLevel) {

		String createdBy = resolveDisplayName(aCreatedBy);

		String authorizationGroupName = aFinancialApprovalAuthorizationGroupEO.getAuthorizationGroupName();

		aFinancialApprovalRequestDetailOTO.setFinancialApprovalRequestId(null);
		aFinancialApprovalRequestDetailOTO.setFinancialApprovalRequestType(null);
		aFinancialApprovalRequestDetailOTO.setSubject(null);
		aFinancialApprovalRequestDetailOTO.setCreatedByUserName(createdBy + " (" + authorizationGroupName + ")");
		aFinancialApprovalRequestDetailOTO.setCreatedAt(aCreatedAt);
		aFinancialApprovalRequestDetailOTO.setChangedByUserName(null);
		aFinancialApprovalRequestDetailOTO.setChangedAt(null);

		aFinancialApprovalRequestDetailOTO.setFinancialApprovalAuthorizationGroupList(null);
		aFinancialApprovalRequestDetailOTO.setFinancialApprovalRequestMessageList(null);

		aFinancialApprovalRequestDetailOTO.setFinancialApprovalRequestMessageCreationPermissionLevel(
				aFinancialApprovalRequestMessageCreationPermissionLevel);
		aFinancialApprovalRequestDetailOTO.setChangeTimestamp(aFinancialApprovalEO.getChangeTimestamp());
		return aFinancialApprovalRequestDetailOTO;
	}

	/**
	 * Fills {@link BCiAvailableFinancialApprovalCarSegmentOTO}
	 *
	 * @param aAvailableFinancialApprovalCarSegmentOTO TO to fill
	 * @param aFinancialApprovalCarSegmentEO segment EO
	 * @return filled TO
	 */
	public BCigdAvailableFinancialApprovalCarSegmentOTO fillAvailableFinancialApprovalCarSegmentOTO(
			BCigdAvailableFinancialApprovalCarSegmentOTO aAvailableFinancialApprovalCarSegmentOTO,
			BCcFinancialApprovalCarSegmentEO aFinancialApprovalCarSegmentEO) {

		aAvailableFinancialApprovalCarSegmentOTO.setItemIdentifier(aFinancialApprovalCarSegmentEO.getFinancialApprovalCarSegmentId());
		aAvailableFinancialApprovalCarSegmentOTO.setItemName(aFinancialApprovalCarSegmentEO.getCarSegmentName());
		aAvailableFinancialApprovalCarSegmentOTO.setSelectable(true);
		aAvailableFinancialApprovalCarSegmentOTO.setLeaf(true);
		aAvailableFinancialApprovalCarSegmentOTO.setChildrenList(Collections.emptyList());

		return aAvailableFinancialApprovalCarSegmentOTO;
	}

	/**
	 * Fills {@link BCiAvailableFinancialApprovalCarSegmentOTO}
	 *
	 * @param aAvailableFinancialApprovalCarSegmentOTO TO to fill
	 * @param aCarUtilizationType utilization type
	 * @param aChildrenList children list
	 * @return filled TO
	 */
	public BCigdAvailableFinancialApprovalCarSegmentOTO fillAvailableFinancialApprovalCarSegmentOTO(
			BCigdAvailableFinancialApprovalCarSegmentOTO aAvailableFinancialApprovalCarSegmentOTO,
			BCnCarUtilizationType aCarUtilizationType,
			List<BCiAvailableFinancialApprovalCarSegmentOTO> aChildrenList) {

		aAvailableFinancialApprovalCarSegmentOTO.setItemIdentifier(new BCcDataId(aCarUtilizationType.getItemCode()));
		aAvailableFinancialApprovalCarSegmentOTO.setItemName(BCsLocalizator.getText(aCarUtilizationType.getLocalizationKey()));
		aAvailableFinancialApprovalCarSegmentOTO.setSelectable(true);
		aAvailableFinancialApprovalCarSegmentOTO.setLeaf(false);
		aAvailableFinancialApprovalCarSegmentOTO.setChildrenList(aChildrenList);

		return aAvailableFinancialApprovalCarSegmentOTO;
	}

	/**
	 * Fills {@link BCiFinancialApprovalOverviewOTO}
	 *
	 * @param aFinancialApprovalOverviewOTO TO to fill
	 * @param aAuthorizationGroup group
	 * @param aPendingAuthorizationsOTO pending authorizations
	 * @param aFinancialApprovalListViewingPermissionLevel permission level
	 * @return filled TO
	 */
	public BCigdFinancialApprovalOverviewOTO fillFinancialApprovalOverviewOTO(
			BCigdFinancialApprovalOverviewOTO aFinancialApprovalOverviewOTO,
			BCiKeyValueOTO<BCcDataId, String> aAuthorizationGroup,
			BCiFinancialApprovalOverviewItemOTO aPendingAuthorizationsOTO,
			BCnPermissionLevel aFinancialApprovalListViewingPermissionLevel) {

		aFinancialApprovalOverviewOTO.setPendingAuthorizations(aPendingAuthorizationsOTO);
		aFinancialApprovalOverviewOTO.setAuthorizationGroup(aAuthorizationGroup);
		aFinancialApprovalOverviewOTO.setViewFinancialApprovalListPermissionLevel(aFinancialApprovalListViewingPermissionLevel);

		return aFinancialApprovalOverviewOTO;
	}

	/**
	 * Fills {@link BCiFinancialApprovalOverviewItemOTO}
	 *
	 * @param aFinancialApprovalOverviewItemOTO TO to fill
	 * @param aCount count
	 * @param aGridViewType grid view type
	 * @return filled TO
	 */
	public BCigdFinancialApprovalOverviewItemOTO fillFinancialApprovalOverviewItemOTO(
			BCigdFinancialApprovalOverviewItemOTO aFinancialApprovalOverviewItemOTO,
			Long aCount,
			BCnFinancialApprovalGridViewType aGridViewType) {

		aFinancialApprovalOverviewItemOTO.setCount(BCsCommonUtils.coalesce(aCount, 0L).intValue());
		aFinancialApprovalOverviewItemOTO.setGridViewType(aGridViewType);

		return aFinancialApprovalOverviewItemOTO;
	}
}
