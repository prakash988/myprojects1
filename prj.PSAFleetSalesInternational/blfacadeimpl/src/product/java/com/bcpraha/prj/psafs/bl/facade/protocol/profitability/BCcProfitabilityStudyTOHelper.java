package com.bcpraha.prj.psafs.bl.facade.protocol.profitability;

import java.text.NumberFormat;
import java.util.Date;
import java.util.List;

import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.BCiMessageOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.context.BCsLocaleContextHolder;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProfitabilityStudyState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolProfitabilityStudyState;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonTOHelper;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.profitability.BCiProfitabilityStudyAutomaticCreationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.profitability.BCiProfitabilityStudyCarModelDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.profitability.BCiProfitabilityStudyDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.profitability.BCiProfitabilityStudyInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.profitability.BCiProfitabilityStudyItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.profitability.BCiProfitabilityStudyManualCreationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.profitability.BCiProfitabilityStudyMessageItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.profitability.BCigdProfitabilityStudyAutomaticCreationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.profitability.BCigdProfitabilityStudyCarModelDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.profitability.BCigdProfitabilityStudyDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.profitability.BCigdProfitabilityStudyInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.profitability.BCigdProfitabilityStudyItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.profitability.BCigdProfitabilityStudyManualCreationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.profitability.BCigdProfitabilityStudyMessageItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.profitability.BCnProtocolFinancialApprovalState;
import com.bcpraha.prj.psafs.dal.eo.car.BCiCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProfitabilityStudyCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProfitabilityStudyEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProfitabilityStudyMessageEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolTypeEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcCurrencyEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;

/**
 * <p>
 * Title: {@link BCcProfitabilityStudyTOHelper}
 * </p>
 * <p>
 * Description: Profitability study helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 25.06.2021 17:55
 */
@Service
public class BCcProfitabilityStudyTOHelper extends BCcCommonTOHelper {

	/**
	 * Fills {@link BCiProfitabilityStudyDataOTO}
	 *
	 * @param aProfitabilityStudyDataOTO OTO to fill
	 * @param aCurrentProfitabilityStudy the profitability study info OTO
	 * @param aProtocolProfitabilityStudyState the profitability study state
	 * @param aExpiredAt expired at
	 * @param aProfitabilityStudyList profitability study list
	 * @param aFinancialApprovalEO financial approval
	 * @param aProfitabilityStudyDataViewingPermissionLevel permission level
	 * @param aProfitabilityStudyCreationPermissionLevel profitability study creation permission level
	 * @param aProfitabilityStudyManualCreationPermissionLevel profitability study creation permission level
	 * @param aProfitabilityStudyAutomaticCreationPermissionLevel profitability study creation permission level
	 * @param aProfitabilityStudyDataUpdateSchedulingPermissionLevel profitability study data update scheduling permission level
	 * @param aExternalProfitabilityStudyViewingPermissionLevel external profitability study viewing permission level
	 * @param aProfitabilityStudyMessageListViewingPermissionLevel profitability study message list viewing permission level
	 * @param aProtocolFinancialApprovalStateFieldViewingPermissionLevel permission
	 * @param aFinancialApprovalCreationPermissionLevel financial approval creation permission level
	 * @param aFinancialApprovalViewingPermissionLevel permission
	 * @return filled OTO
	 */
	public BCigdProfitabilityStudyDataOTO fillProfitabilityStudyDataOTO(
			BCigdProfitabilityStudyDataOTO aProfitabilityStudyDataOTO,
			BCiProfitabilityStudyInfoOTO aCurrentProfitabilityStudy,
			BCnProtocolProfitabilityStudyState aProtocolProfitabilityStudyState,
			Date aExpiredAt,
			List<BCiProfitabilityStudyItemOTO> aProfitabilityStudyList,
			BCcFinancialApprovalEO aFinancialApprovalEO,
			BCnPermissionLevel aProfitabilityStudyDataViewingPermissionLevel,
			BCnPermissionLevel aProfitabilityStudyCreationPermissionLevel,
			BCnPermissionLevel aProfitabilityStudyManualCreationPermissionLevel,
			BCnPermissionLevel aProfitabilityStudyAutomaticCreationPermissionLevel,
			BCnPermissionLevel aProfitabilityStudyDataUpdateSchedulingPermissionLevel,
			BCnPermissionLevel aExternalProfitabilityStudyViewingPermissionLevel,
			BCnPermissionLevel aProfitabilityStudyMessageListViewingPermissionLevel,
			BCnPermissionLevel aProtocolFinancialApprovalStateFieldViewingPermissionLevel,
			BCnPermissionLevel aFinancialApprovalCreationPermissionLevel,
			BCnPermissionLevel aFinancialApprovalViewingPermissionLevel) {

		BCnProtocolFinancialApprovalState financialApprovalState;
		if (aFinancialApprovalEO != null) {
			if (BCnFinancialApprovalState.APPROVED.equals(aFinancialApprovalEO.getFinancialApprovalState())
					|| BCnFinancialApprovalState.WON.equals(aFinancialApprovalEO.getFinancialApprovalState())
					|| BCnFinancialApprovalState.LOST.equals(aFinancialApprovalEO.getFinancialApprovalState())) {
				financialApprovalState = BCnProtocolFinancialApprovalState.APPROVED;
			}
			else if (BCnFinancialApprovalState.REJECTED.equals(aFinancialApprovalEO.getFinancialApprovalState())) {
				financialApprovalState = BCnProtocolFinancialApprovalState.REJECTED;
			}
			else {
				financialApprovalState = BCnProtocolFinancialApprovalState.IN_PROCESS;
			}
		}
		else {
			financialApprovalState = BCnProtocolFinancialApprovalState.NONE;
		}

		aProfitabilityStudyDataOTO.setCurrentProfitabilityStudy(aCurrentProfitabilityStudy);
		aProfitabilityStudyDataOTO.setProtocolProfitabilityStudyState(aProtocolProfitabilityStudyState);
		aProfitabilityStudyDataOTO.setProtocolStudyExpiredAt(aExpiredAt);
		aProfitabilityStudyDataOTO.setProfitabilityStudyList(aProfitabilityStudyList);
		aProfitabilityStudyDataOTO.setFinancialApprovalId(aFinancialApprovalEO != null ? aFinancialApprovalEO.getFinancialApprovalId() : null);
		aProfitabilityStudyDataOTO.setProtocolFinancialApprovalState(financialApprovalState);

		aProfitabilityStudyDataOTO.setViewProfitabilityStudyDataPermissionLevel(aProfitabilityStudyDataViewingPermissionLevel);
		aProfitabilityStudyDataOTO.setProfitabilityStudyCreationPermissionLevel(aProfitabilityStudyCreationPermissionLevel);
		aProfitabilityStudyDataOTO.setProfitabilityStudyManualCreationPermissionLevel(aProfitabilityStudyManualCreationPermissionLevel);
		aProfitabilityStudyDataOTO.setProfitabilityStudyAutomaticCreationPermissionLevel(aProfitabilityStudyAutomaticCreationPermissionLevel);
		aProfitabilityStudyDataOTO.setProfitabilityStudyDataUpdateSchedulingPermissionLevel(
				aProfitabilityStudyDataUpdateSchedulingPermissionLevel);
		aProfitabilityStudyDataOTO.setExternalProfitabilityStudyViewingPermissionLevel(aExternalProfitabilityStudyViewingPermissionLevel);
		aProfitabilityStudyDataOTO.setProfitabilityStudyMessageListViewingPermissionLevel(aProfitabilityStudyMessageListViewingPermissionLevel);
		aProfitabilityStudyDataOTO.setProtocolFinancialApprovalStateFieldViewingPermissionLevel(
				aProtocolFinancialApprovalStateFieldViewingPermissionLevel);
		aProfitabilityStudyDataOTO.setFinancialApprovalCreationPermissionLevel(aFinancialApprovalCreationPermissionLevel);
		aProfitabilityStudyDataOTO.setFinancialApprovalViewingPermissionLevel(aFinancialApprovalViewingPermissionLevel);

		return aProfitabilityStudyDataOTO;
	}

	/**
	 * Fills {@link BCiProfitabilityStudyInfoOTO}
	 *
	 * @param aProfitabilityStudyInfoOTO OTO to fill
	 * @param aProfitabilityStudyEO the profitability study
	 * @param aExternalProfitabilityStudyUrl external profitability study url
	 * @return filled OTO
	 */
	public BCigdProfitabilityStudyInfoOTO fillProfitabilityStudyInfoOTO(
			BCigdProfitabilityStudyInfoOTO aProfitabilityStudyInfoOTO,
			BCcProfitabilityStudyEO aProfitabilityStudyEO,
			String aExternalProfitabilityStudyUrl) {

		String exchangeRate = null;
		if (aProfitabilityStudyEO.getExchangeRate() != null) {
			NumberFormat numberFormat = NumberFormat.getInstance(BCsLocaleContextHolder.getFormattingLocale());
			numberFormat.setMaximumFractionDigits(2);
			exchangeRate = numberFormat.format(aProfitabilityStudyEO.getExchangeRate());
		}

		/* HPTASK simon.kohout 30.07.2021 9:55 create new field for this */
		Date profitabilityDate = null;
		if (BCnProfitabilityStudyState.VALIDATED.equals(aProfitabilityStudyEO.getState())) {
			profitabilityDate = aProfitabilityStudyEO.getChangedAt();
		}

		BCcProtocolEO protocolEO = aProfitabilityStudyEO.getProtocol();
		BCcProtocolTypeEO protocolTypeEO = protocolEO.getProtocolBaseCondition().getProtocolType();

		aProfitabilityStudyInfoOTO.setProfitabilityStudyId(aProfitabilityStudyEO.getProfitabilityStudyId());
		aProfitabilityStudyInfoOTO.setState(aProfitabilityStudyEO.getState());
		aProfitabilityStudyInfoOTO.setProfitabilityStudyCode(aProfitabilityStudyEO.getProfitabilityStudyCode());
		aProfitabilityStudyInfoOTO.setExternalProfitabilityStudyUrl(aExternalProfitabilityStudyUrl);

		aProfitabilityStudyInfoOTO.setProfitabilityDate(profitabilityDate);

		BCiKeyValueOTO<BCcDataId, String> dealSheetKeyValueOTO = createDocumentDescriptionOTO(
				aProfitabilityStudyEO.getDealSheetDocument(),
				false);

		aProfitabilityStudyInfoOTO.setValidSince(aProfitabilityStudyEO.getValidSince());
		aProfitabilityStudyInfoOTO.setValidUntil(aProfitabilityStudyEO.getValidUntil());
		aProfitabilityStudyInfoOTO.setDealSheetDocument(dealSheetKeyValueOTO);
		aProfitabilityStudyInfoOTO.setAnnualPotentialCarCount(aProfitabilityStudyEO.getAnnualPotentialCarCount());
		aProfitabilityStudyInfoOTO.setEstimatedRbcvPercentage(aProfitabilityStudyEO.getEstimatedRbcvPercentage());
		aProfitabilityStudyInfoOTO.setEstimatedRbcvPerCar(aProfitabilityStudyEO.getEstimatedRbcvPerCarAmount());
		aProfitabilityStudyInfoOTO.setTargetedRbcvAmount(aProfitabilityStudyEO.getTargetedRbcvAmount());
		aProfitabilityStudyInfoOTO.setExchangeCurrency(exchangeRate);
		aProfitabilityStudyInfoOTO.setCurrencySymbol(
				aProfitabilityStudyEO.getCurrency() != null ? aProfitabilityStudyEO.getCurrency().getCurrencySymbol() : null);
		aProfitabilityStudyInfoOTO.setVolumeBonusConsidered(aProfitabilityStudyEO.isVolumeBonusConsidered());
		aProfitabilityStudyInfoOTO.setSpecialBonusConsidered(aProfitabilityStudyEO.isSpecialBonusConsidered());
		aProfitabilityStudyInfoOTO.setRangeBonusConsidered(aProfitabilityStudyEO.isRangeBonusConsidered());
		/* HPTASK simon.kohout 03.02.2022 18:02  */
		aProfitabilityStudyInfoOTO.setFinancingType(protocolEO.getProtocolFinancingType());
		aProfitabilityStudyInfoOTO.setProtocolBuybackType(protocolTypeEO.getProtocolBuybackType());
		aProfitabilityStudyInfoOTO.setBuybackProvisionPercentage(aProfitabilityStudyEO.getBuybackProvisionPercentage());
		aProfitabilityStudyInfoOTO.setBuybackProvisionAmount(aProfitabilityStudyEO.getBuybackProvisionAmount());

		aProfitabilityStudyInfoOTO.setChangeTimestamp(aProfitabilityStudyEO.getChangeTimestamp());

		return aProfitabilityStudyInfoOTO;
	}

	/**
	 * Fills {@link BCiProfitabilityStudyItemOTO}
	 *
	 * @param aProfitabilityStudyItemOTO OTO to fill
	 * @param aProfitabilityStudyEO the profitability study
	 * @param aExternalProfitabilityStudyUrl external profitability study url
	 * @return filled OTO
	 */
	public BCigdProfitabilityStudyItemOTO fillProfitabilityStudyItemOTO(
			BCigdProfitabilityStudyItemOTO aProfitabilityStudyItemOTO,
			BCcProfitabilityStudyEO aProfitabilityStudyEO,
			String aExternalProfitabilityStudyUrl) {

		fillProfitabilityStudyInfoOTO(aProfitabilityStudyItemOTO, aProfitabilityStudyEO, aExternalProfitabilityStudyUrl);

		aProfitabilityStudyItemOTO.setCarModelCount(aProfitabilityStudyEO.getProfitabilityStudyCarModelCollection().size());
		aProfitabilityStudyItemOTO.setCreatedAt(aProfitabilityStudyEO.getCreatedAt());
		aProfitabilityStudyItemOTO.setCreatedByUserName(resolveDisplayName(aProfitabilityStudyEO.getCreatedBy()));

		return aProfitabilityStudyItemOTO;
	}

	/**
	 * Fills {@link BCiProfitabilityStudyManualCreationResultOTO}
	 *
	 * @param aProfitabilityStudyManualCreationResultOTO OTO to fill
	 * @param aIsSuccess is success
	 * @param aIsForceCreationPossible is force creation possible
	 * @param aExternalProfitabilityStudyUrl url
	 * @param aConfirmationMessageList warning list
	 * @param aMessageOTO message OTO
	 * @return filled TO
	 */
	public BCigdProfitabilityStudyManualCreationResultOTO fillProfitabilityStudyManualCreationResultOTO(
			BCigdProfitabilityStudyManualCreationResultOTO aProfitabilityStudyManualCreationResultOTO,
			boolean aIsSuccess,
			boolean aIsForceCreationPossible,
			String aExternalProfitabilityStudyUrl,
			List<BCiMessageOTO> aConfirmationMessageList,
			BCiMessageOTO aMessageOTO) {

		aProfitabilityStudyManualCreationResultOTO.setSuccess(aIsSuccess);
		aProfitabilityStudyManualCreationResultOTO.setForceCreationPossible(aIsForceCreationPossible);
		aProfitabilityStudyManualCreationResultOTO.setExternalProfitabilityStudyUrl(aExternalProfitabilityStudyUrl);
		aProfitabilityStudyManualCreationResultOTO.setConfirmationMessageList(aConfirmationMessageList);
		aProfitabilityStudyManualCreationResultOTO.setMessage(aMessageOTO);

		return aProfitabilityStudyManualCreationResultOTO;
	}

	/**
	 * Fills {@link BCiProfitabilityStudyAutomaticCreationResultOTO}
	 *
	 * @param aProfitabilityStudyAutomaticCreationResultOTO OTO to fill
	 * @param aIsSuccess is success
	 * @param aIsForceCreationPossible is force creation possible
	 * @param aIsManualCreationRequired is manual creation required
	 * @param aConfirmationMessageList warning list
	 * @param aMessageOTO message OTO
	 * @return filled TO
	 */
	public BCigdProfitabilityStudyAutomaticCreationResultOTO fillProfitabilityStudyAutomaticCreationResultOTO(
			BCigdProfitabilityStudyAutomaticCreationResultOTO aProfitabilityStudyAutomaticCreationResultOTO,
			boolean aIsSuccess,
			boolean aIsForceCreationPossible,
			boolean aIsManualCreationRequired,
			List<BCiMessageOTO> aConfirmationMessageList,
			BCiMessageOTO aMessageOTO) {

		aProfitabilityStudyAutomaticCreationResultOTO.setSuccess(aIsSuccess);
		aProfitabilityStudyAutomaticCreationResultOTO.setForceCreationPossible(aIsForceCreationPossible);
		aProfitabilityStudyAutomaticCreationResultOTO.setManualCreationRequired(aIsManualCreationRequired);
		aProfitabilityStudyAutomaticCreationResultOTO.setConfirmationMessageList(aConfirmationMessageList);
		aProfitabilityStudyAutomaticCreationResultOTO.setMessage(aMessageOTO);

		return aProfitabilityStudyAutomaticCreationResultOTO;
	}

	/**
	 * Fills {@link BCiProfitabilityStudyMessageItemOTO}
	 *
	 * @param aProfitabilityStudyMessageItemOTO profitability study message item OTO
	 * @param aProfitabilityStudyMessageEO the profitability study message
	 * @param aText text
	 * @return filled profitability study message item OTO
	 */
	public BCigdProfitabilityStudyMessageItemOTO fillProfitabilityStudyMessageItemOTO(
			BCigdProfitabilityStudyMessageItemOTO aProfitabilityStudyMessageItemOTO,
			BCcProfitabilityStudyMessageEO aProfitabilityStudyMessageEO,
			String aText) {

		aProfitabilityStudyMessageItemOTO.setProfitabilityStudyMessageId(aProfitabilityStudyMessageEO.getProfitabilityStudyMessageId());
		aProfitabilityStudyMessageItemOTO.setMessageCode(aProfitabilityStudyMessageEO.getMessageCode());
		aProfitabilityStudyMessageItemOTO.setMessageType(aProfitabilityStudyMessageEO.getMessageType());
		aProfitabilityStudyMessageItemOTO.setText(aText);

		return aProfitabilityStudyMessageItemOTO;
	}

	/**
	 * Fills {@link BCiProfitabilityStudyCarModelDetailOTO}
	 *
	 * @param aProfitabilityStudyCarModelDetailOTO profitability study car model detail OTO
	 * @param aProfitabilityStudyCarModelEO the profitability study car model EO
	 * @param aCarModelEO car model EO
	 * @param aProtocolEO protocol EO
	 * @return filled profitability study car model detail OTO
	 */
	public BCigdProfitabilityStudyCarModelDetailOTO fillProfitabilityStudyCarModelDetailOTO(
			BCigdProfitabilityStudyCarModelDetailOTO aProfitabilityStudyCarModelDetailOTO,
			BCcProfitabilityStudyCarModelEO aProfitabilityStudyCarModelEO,
			BCiCarModelEO aCarModelEO,
			BCcProtocolEO aProtocolEO) {

		BCcCurrencyEO currencyEO;
		if (aProfitabilityStudyCarModelEO != null) {
			currencyEO = aProfitabilityStudyCarModelEO.getProfitabilityStudy().getCurrency();
		}
		else {
			currencyEO = aProtocolEO.getMarket().getCurrency();
		}
		BCcMarketEO marketEO = aProtocolEO.getMarket();

		aProfitabilityStudyCarModelDetailOTO.setProfitabilityStudyCarModelId(
				aProfitabilityStudyCarModelEO != null ? aProfitabilityStudyCarModelEO.getProfitabilityStudyCarModelId() : null);
		aProfitabilityStudyCarModelDetailOTO.setCarModelCode(aCarModelEO.getCarModelCode());
		aProfitabilityStudyCarModelDetailOTO.setCarModelName(aCarModelEO.getCarModelName());
		aProfitabilityStudyCarModelDetailOTO.setCurrencySymbol(currencyEO.getCurrencySymbol());
		aProfitabilityStudyCarModelDetailOTO.setDistanceUnitType(marketEO.getDistanceUnitType());
		aProfitabilityStudyCarModelDetailOTO.setEstimatedRbcvPerCarPercentage(
				aProfitabilityStudyCarModelEO != null ? aProfitabilityStudyCarModelEO.getEstimatedRbcvPerCarPercentage() : null);
		aProfitabilityStudyCarModelDetailOTO.setEstimatedRbcvPerCarAmount(
				aProfitabilityStudyCarModelEO != null ? aProfitabilityStudyCarModelEO.getEstimatedRbcvPerCarAmount() : null);
		aProfitabilityStudyCarModelDetailOTO.setTargetedRbcvPerCarAmount(
				aProfitabilityStudyCarModelEO != null ? aProfitabilityStudyCarModelEO.getTargetedRbcvPerCarAmount() : null);
		aProfitabilityStudyCarModelDetailOTO.setF2mRestMargin(
				aProfitabilityStudyCarModelEO != null ? aProfitabilityStudyCarModelEO.getF2mRestMargin() : null);
		aProfitabilityStudyCarModelDetailOTO.setF2mRestMarginAmount(
				aProfitabilityStudyCarModelEO != null ? aProfitabilityStudyCarModelEO.getF2mRestMarginAmount() : null);
		aProfitabilityStudyCarModelDetailOTO.setMinimalRetentionInMonths(
				aProfitabilityStudyCarModelEO != null ? aProfitabilityStudyCarModelEO.getMinimalRetentionInMonths() : null);
		aProfitabilityStudyCarModelDetailOTO.setMaximalMileage(
				aProfitabilityStudyCarModelEO != null ? aProfitabilityStudyCarModelEO.getMaximalMileage() : null);
		aProfitabilityStudyCarModelDetailOTO.setResidualValuePercentage(
				aProfitabilityStudyCarModelEO != null ? aProfitabilityStudyCarModelEO.getResidualValuePercentage() : null);
		aProfitabilityStudyCarModelDetailOTO.setSpecificDegradation(
				aProfitabilityStudyCarModelEO != null ? aProfitabilityStudyCarModelEO.getSpecificDegradationPercentage() : null);
		aProfitabilityStudyCarModelDetailOTO.setOriginallyForecastedPrice(
				aProfitabilityStudyCarModelEO != null ? aProfitabilityStudyCarModelEO.getOriginallyForecastedPrice() : null);
		aProfitabilityStudyCarModelDetailOTO.setProvisionAmount(
				aProfitabilityStudyCarModelEO != null ? aProfitabilityStudyCarModelEO.getProvisionAmount() : null);
		aProfitabilityStudyCarModelDetailOTO.setProvisionPercentage(
				aProfitabilityStudyCarModelEO != null ? aProfitabilityStudyCarModelEO.getProvisionPercentage() : null);
		aProfitabilityStudyCarModelDetailOTO.setSubsidingOfFinancingRate(
				aProfitabilityStudyCarModelEO != null ? aProfitabilityStudyCarModelEO.getSubsidingOfFinancingRate() : null);
		aProfitabilityStudyCarModelDetailOTO.setServiceContractMaintenanceAmount(
				aProfitabilityStudyCarModelEO != null ? aProfitabilityStudyCarModelEO.getServiceContractMaintenanceAmount() : null);
		aProfitabilityStudyCarModelDetailOTO.setWarrantyConditionsAmount(
				aProfitabilityStudyCarModelEO != null ? aProfitabilityStudyCarModelEO.getWarrantyConditionsAmount() : null);
		aProfitabilityStudyCarModelDetailOTO.setOtherSubsidiaryBonusPercentage(
				aProfitabilityStudyCarModelEO != null ? aProfitabilityStudyCarModelEO.getOtherSubsidiaryBonusPercentage() : null);
		aProfitabilityStudyCarModelDetailOTO.setOtherSubsidiaryBonusAmount(
				aProfitabilityStudyCarModelEO != null ? aProfitabilityStudyCarModelEO.getOtherSubsidiaryBonusAmount() : null);
		aProfitabilityStudyCarModelDetailOTO.setPerformancePrimePercentage(
				aProfitabilityStudyCarModelEO != null ? aProfitabilityStudyCarModelEO.getPerformancePrimePercentage() : null);
		aProfitabilityStudyCarModelDetailOTO.setPerformancePrimeAmount(
				aProfitabilityStudyCarModelEO != null ? aProfitabilityStudyCarModelEO.getPerformancePrimeAmount() : null);
		aProfitabilityStudyCarModelDetailOTO.setTransportationCost(
				aProfitabilityStudyCarModelEO != null ? aProfitabilityStudyCarModelEO.getTransportationCost() : null);
		aProfitabilityStudyCarModelDetailOTO.setVariedPrice(
				aProfitabilityStudyCarModelEO != null ? aProfitabilityStudyCarModelEO.getVariedPrice() : null);
		aProfitabilityStudyCarModelDetailOTO.setVariedPriceDiscount(
				aProfitabilityStudyCarModelEO != null ? aProfitabilityStudyCarModelEO.getVariedPriceDiscount() : null);
		aProfitabilityStudyCarModelDetailOTO.setVariedPriceDiscountAmount(
				aProfitabilityStudyCarModelEO != null ? aProfitabilityStudyCarModelEO.getVariedPriceDiscountAmount() : null);

		return aProfitabilityStudyCarModelDetailOTO;
	}
}
