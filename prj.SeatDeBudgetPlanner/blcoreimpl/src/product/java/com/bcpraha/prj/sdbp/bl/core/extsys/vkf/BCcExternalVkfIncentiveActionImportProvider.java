package com.bcpraha.prj.sdbp.bl.core.extsys.vkf;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.datatype.BCcDateRange;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.prj.sdbp.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnPlanningMonth;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnValueContextType;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionSectionType;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCsPromoteActionUtils;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.extsys.BCnExternalApplicationState;
import com.bcpraha.prj.sdbp.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.sdbp.dal.dao.BCiDaoManager;
import com.bcpraha.prj.sdbp.dal.dao.car.BCiCarDAO;
import com.bcpraha.prj.sdbp.dal.dao.planning.BCiPlanningDAO;
import com.bcpraha.prj.sdbp.dal.dao.planning.monetary.BCiPromoteActionDAO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcPlanningSheetCommonValueEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionBudgetPlanItemEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionSectionEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionVersionEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.extsys.BCcExternalBankActionEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.extsys.BCcExternalIncentiveActionEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.extsys.BCcExternalVkfIncentiveActionEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.volume.BCcPlanningSheetVolumeValueEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.volume.BCcVolumePlanningSheetEO;

/**
 * <p>
 * Title: {@link BCcExternalVkfIncentiveActionImportProvider}
 * </p>
 * <p>
 * Description: External VKF incentive action import provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 16.06.2020 11:11
 */
@Service
public class BCcExternalVkfIncentiveActionImportProvider extends BCcExternalVkfCommonActionImportProvider
		implements BCiExternalVkfIncentiveActionImportProvider {

	private static final Set<BCnExternalApplicationState> VALID_EXTERNAL_APPLICATION_STATE_SET = Set.of(
			BCnExternalApplicationState.NEW,
			BCnExternalApplicationState.VALID,
			BCnExternalApplicationState.BOOKED,
			BCnExternalApplicationState.EXPORTED);

	@Override
	public void beforeExternalActionImport(BCiSessionUser aSessionUser, BCcPromoteActionEO aPromoteActionEO) {
		BCiPromoteActionDAO promoteActionDAO = getDaoManager().getPromoteActionDAO();

		List<BCcExternalBankActionEO> externalBankActionList = new ArrayList<>(aPromoteActionEO.getExternalBankActionCollection());
		for (BCcExternalBankActionEO externalBankActionEO : externalBankActionList) {
			promoteActionDAO.deleteExternalBankAction(externalBankActionEO);
		}

	}

	@Override
	public void importExternalActionData(BCiSessionUser aSessionUser, BCcPromoteActionEO aPromoteActionEO) {

		BCiPromoteActionDAO promoteActionDAO = getDaoManager().getPromoteActionDAO();

		Map<String, BCcExternalIncentiveActionEO> externalIncentiveActionMap = aPromoteActionEO.getExternalIncentiveActionCollection().stream()
				.collect(Collectors.toMap(BCcExternalIncentiveActionEO::getActionCode, e -> e));
		List<BCcExternalVkfIncentiveActionEO> externalVkfIncentiveActionList = promoteActionDAO.getExternalVkfIncentiveActionList(
				aPromoteActionEO.getPromoteActionId());

		for (BCcExternalVkfIncentiveActionEO externalVkfIncentiveActionEO : externalVkfIncentiveActionList) {
			BCcExternalIncentiveActionEO externalIncentiveActionEO = externalIncentiveActionMap.remove(externalVkfIncentiveActionEO.getActionCode());
			if (externalIncentiveActionEO == null) {
				externalIncentiveActionEO = new BCcExternalIncentiveActionEO();
				externalIncentiveActionEO.setPromoteAction(aPromoteActionEO);
			}

			Map<BCnExternalApplicationState, Long> externalVkfIncentiveApplicationCountMap = promoteActionDAO.getExternalVkfIncentiveApplicationCountMap(
					externalVkfIncentiveActionEO.getVkfIncentiveActionIdent());
			Map<BCnExternalApplicationState, BigDecimal> externalVkfIncentiveApplicationAmountSumMap = promoteActionDAO.getExternalVkfIncentiveApplicationAmountSumMap(
					externalVkfIncentiveActionEO.getVkfIncentiveActionIdent());

			externalIncentiveActionEO.setYear(externalVkfIncentiveActionEO.getYear());
			externalIncentiveActionEO.setActionCode(externalVkfIncentiveActionEO.getActionCode());
			externalIncentiveActionEO.setActionName(externalVkfIncentiveActionEO.getActionName());
			externalIncentiveActionEO.setValidSince(externalVkfIncentiveActionEO.getValidSince());
			externalIncentiveActionEO.setValidUntil(externalVkfIncentiveActionEO.getValidUntil());
			externalIncentiveActionEO.setActionState(externalVkfIncentiveActionEO.getActionState());
			externalIncentiveActionEO.setAccountName(externalIncentiveActionEO.getActionName());
			externalIncentiveActionEO.setBudgetName(externalVkfIncentiveActionEO.getBudgetName());

			externalIncentiveActionEO.setNewApplicationCount(resolveApplicationCount(
					externalVkfIncentiveApplicationCountMap,
					BCnExternalApplicationState.NEW));
			externalIncentiveActionEO.setNewApplicationAmount(resolveApplicationAmount(
					externalVkfIncentiveApplicationAmountSumMap,
					BCnExternalApplicationState.NEW));

			externalIncentiveActionEO.setExportedApplicationCount(resolveApplicationCount(
					externalVkfIncentiveApplicationCountMap,
					BCnExternalApplicationState.EXPORTED));
			externalIncentiveActionEO.setExportedApplicationAmount(resolveApplicationAmount(
					externalVkfIncentiveApplicationAmountSumMap,
					BCnExternalApplicationState.EXPORTED));

			externalIncentiveActionEO.setBookedApplicationCount(resolveApplicationCount(
					externalVkfIncentiveApplicationCountMap,
					BCnExternalApplicationState.BOOKED));
			externalIncentiveActionEO.setBookedApplicationAmount(resolveApplicationAmount(
					externalVkfIncentiveApplicationAmountSumMap,
					BCnExternalApplicationState.BOOKED));

			externalIncentiveActionEO.setDeclinedApplicationCount(resolveApplicationCount(
					externalVkfIncentiveApplicationCountMap,
					BCnExternalApplicationState.DECLINED));
			externalIncentiveActionEO.setDeclinedApplicationAmount(resolveApplicationAmount(
					externalVkfIncentiveApplicationAmountSumMap,
					BCnExternalApplicationState.DECLINED));

			if (externalIncentiveActionEO.getExternalIncentiveActionId() == null) {
				promoteActionDAO.insertExternalIncentiveAction(externalIncentiveActionEO);
			}
		}

		for (BCcExternalIncentiveActionEO externalIncentiveActionEO : externalIncentiveActionMap.values()) {
			promoteActionDAO.deleteExternalIncentiveAction(externalIncentiveActionEO);
		}

	}

	@Override
	protected void updateCarUnrelatedPromoteActionBudgetData(BCcPromoteActionVersionEO aPromoteActionVersionEO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCarDAO carDAO = daoManager.getCarDAO();

		BCcPromoteActionSectionEO promoteActionSectionEO = aPromoteActionVersionEO.getPromoteActionSection(BCnPromoteActionSectionType.BUDGET);

		int actualVolumeValue = BCsCommonUtils.coalesce(carDAO.getExternalVkfCarApplicationDealerCount(
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				aPromoteActionVersionEO.getPromoteActionId(),
				VALID_EXTERNAL_APPLICATION_STATE_SET), 0L).intValue();
		BigDecimal actualBudget = carDAO.getExternalVkfCarApplicationAmountSum(
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				aPromoteActionVersionEO.getPromoteActionId(),
				null,
				null,
				VALID_EXTERNAL_APPLICATION_STATE_SET,
				null);

		promoteActionSectionEO.setActualVolumeValue(actualVolumeValue);
		promoteActionSectionEO.setActualBudget(actualBudget);

	}

	@Override
	protected BCcPromoteActionAnalysisItemData resolvePromoteActionAnalysisData(
			BCcPromoteActionVersionEO aPromoteActionVersionEO,
			Set<BCcDataId> aExternalActionIdSet,
			BCcPromoteActionBudgetPlanItemEO aPromoteActionBudgetPlanItemEO,
			BCcDataId aCarModelId,
			BCcDataId aCustomerCategoryId,
			Set<String> aCustomerCategoryCodeSet,
			Set<String> aNadinActionCodeSet,
			BCcExternalVkfCarDateRestrictions aCarDateRestrictions) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCarDAO carDAO = daoManager.getCarDAO();
		BCiPlanningDAO planningDAO = daoManager.getPlanningDAO();

		/* Actual values */

		Long actualVolumeValue = carDAO.getExternalVkfCarCount(
				aCarDateRestrictions.getAkStartDate(),
				aCarDateRestrictions.getAkEndDate(),
				aCarDateRestrictions.getAeStartDate(),
				aCarDateRestrictions.getAeEndDate(),
				aCarDateRestrictions.getInvoiceStartDate(),
				aCarDateRestrictions.getInvoiceEndDate(),
				aCarModelId,
				aCustomerCategoryCodeSet,
				null);
		Long actualCarCount = carDAO.getExternalVkfCarApplicationCount(
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				aCarModelId,
				aCustomerCategoryCodeSet,
				null,
				aPromoteActionVersionEO.getPromoteActionId(),
				VALID_EXTERNAL_APPLICATION_STATE_SET,
				true,
				null);
		BigDecimal actualUpeSum = carDAO.getExternalVkfCarApplicationUpeSum(
				null,
				null,
				null,
				null,
				null,
				null,
				aCarModelId,
				aCustomerCategoryCodeSet,
				null,
				aPromoteActionVersionEO.getPromoteActionId(),
				VALID_EXTERNAL_APPLICATION_STATE_SET,
				true,
				null);
		Long actualUpeCount = carDAO.getExternalVkfCarApplicationUpeCount(
				null,
				null,
				null,
				null,
				null,
				null,
				aCarModelId,
				aCustomerCategoryCodeSet,
				null,
				aPromoteActionVersionEO.getPromoteActionId(),
				VALID_EXTERNAL_APPLICATION_STATE_SET,
				true,
				null);

		int incentiveApplicationWithoutAmountCount = BCsCommonUtils.coalesce(carDAO.getExternalVkfCarApplicationCount(
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				aCarModelId,
				aCustomerCategoryCodeSet,
				null,
				aPromoteActionVersionEO.getPromoteActionId(),
				VALID_EXTERNAL_APPLICATION_STATE_SET,
				true,
				false), 0L).intValue();
		BigDecimal completeApplicationAmount = carDAO.getExternalVkfCarApplicationAmountSum(
				null,
				null,
				null,
				null,
				null,
				null,
				aCarModelId,
				aCustomerCategoryCodeSet,
				null,
				aPromoteActionVersionEO.getPromoteActionId(),
				null,
				null,
				VALID_EXTERNAL_APPLICATION_STATE_SET,
				true);

		BigDecimal actualAmount;
		if (incentiveApplicationWithoutAmountCount > 0) {
			BigDecimal plannedAmount = null;
			if (aPromoteActionBudgetPlanItemEO != null && aPromoteActionBudgetPlanItemEO.getPlannedBudgetPerCar() != null) {
				plannedAmount = BCsCommonUtils.multiplyBigDecimals(
						aPromoteActionBudgetPlanItemEO.getPlannedBudgetPerCar(),
						incentiveApplicationWithoutAmountCount,
						2);
			}
			actualAmount = BCsCommonUtils.sumBigDecimals(completeApplicationAmount, plannedAmount);
		}
		else {
			actualAmount = completeApplicationAmount;
		}

		/* Forecast */

		Long forecastCarCount;
		BigDecimal forecastAmount;
		BigDecimal forecastUpeSum;
		if (aNadinActionCodeSet == null || aNadinActionCodeSet.isEmpty()) {
			forecastCarCount = null;
			forecastAmount = null;
			forecastUpeSum = null;
		}
		else {
			forecastCarCount = carDAO.getExternalVkfCarApplicationCount(
					aCarDateRestrictions.getAkStartDate(),
					aCarDateRestrictions.getAkEndDate(),
					null,
					aCarDateRestrictions.getAeStartDate(),
					aCarDateRestrictions.getAeEndDate(),
					null,
					aCarDateRestrictions.getInvoiceStartDate(),
					aCarDateRestrictions.getInvoiceEndDate(),
					null,
					aCarModelId,
					aCustomerCategoryCodeSet,
					aNadinActionCodeSet,
					aPromoteActionVersionEO.getPromoteActionId(),
					VALID_EXTERNAL_APPLICATION_STATE_SET,
					false,
					null);

			forecastUpeSum = carDAO.getExternalVkfCarApplicationUpeSum(
					aCarDateRestrictions.getAkStartDate(),
					aCarDateRestrictions.getAkEndDate(),
					aCarDateRestrictions.getAeStartDate(),
					aCarDateRestrictions.getAeEndDate(),
					aCarDateRestrictions.getInvoiceStartDate(),
					aCarDateRestrictions.getInvoiceEndDate(),
					aCarModelId,
					aCustomerCategoryCodeSet,
					aNadinActionCodeSet,
					aPromoteActionVersionEO.getPromoteActionId(),
					VALID_EXTERNAL_APPLICATION_STATE_SET,
					false,
					null);

			forecastAmount = aPromoteActionBudgetPlanItemEO != null ? BCsCommonUtils.multiplyBigDecimals(
					aPromoteActionBudgetPlanItemEO.getPlannedBudgetPerCar(),
					BCsCommonUtils.coalesce(forecastCarCount, 0L).intValue(),
					2) : null;
		}

		int year = BCsDateTimeUtils.createYearOfDate(
				aPromoteActionVersionEO.getValidSince(),
				LocaleContextHolder.getTimeZone(),
				LocaleContextHolder.getLocale());

		BCcVolumePlanningSheetEO volumePlanningSheet = aPromoteActionVersionEO.getVolumePlanningSheet();
		List<BCcPlanningSheetVolumeValueEO> planningSheetVolumeValueList = planningDAO.getPlanningSheetVolumeValueList(
				volumePlanningSheet.getPlanningSheetId(),
				BCnValueContextType.PLANNED_DATA,
				null,
				aCustomerCategoryId,
				aCarModelId);
		Map<BCnPlanningMonth, BCcPlanningSheetVolumeValueEO> volumeValueMap = planningSheetVolumeValueList.stream()
				.collect(Collectors.toMap(
						BCcPlanningSheetCommonValueEO::getMonth,
						e -> e));

		Date actualDataReferenceStartMonthDate = BCsDateTimeUtils.resolveStartOfMonth(
				aPromoteActionVersionEO.getActualDataReferenceDate(),
				LocaleContextHolder.getTimeZone(),
				LocaleContextHolder.getLocale());

		List<BCnPlanningMonth> monthList = resolveMonthList(
				aPromoteActionVersionEO.getValidSince(),
				aPromoteActionVersionEO.getValidUntil());

		BCnPlanningMonth firstMonth = monthList.get(0);
		BCnPlanningMonth lastMonth = monthList.get(monthList.size() - 1);

		boolean unassignedActualCarsCalculated = false;

		Map<BCnPlanningMonth, BCcPromoteActionAnalysisItemMonthlyData> monthlyDataMap = new HashMap<>();
		for (BCnPlanningMonth month : monthList) {

			BCcDateRange monthDateRange = BCsCommonUtils.resolveMonthDateRange(month.getMonth(), year);
			BCcExternalVkfCarDateRestrictions monthDateRestrictions = resolveCarDateRestrictions(
					aPromoteActionVersionEO,
					monthDateRange.getStartDate(),
					monthDateRange.getEndDate());

			BCcPlanningSheetVolumeValueEO planningSheetVolumeValueEO = volumeValueMap.get(month);
			Integer monthlyTotalVolumeValue = planningSheetVolumeValueEO == null ? null : planningSheetVolumeValueEO.getValue();

			Long monthlyActualCarCount = carDAO.getExternalVkfCarApplicationCount(
					monthDateRestrictions.getAkStartDate(),
					monthDateRestrictions.getAkEndDate(),
					null,
					monthDateRestrictions.getAeStartDate(),
					monthDateRestrictions.getAeEndDate(),
					null,
					monthDateRestrictions.getInvoiceStartDate(),
					monthDateRestrictions.getInvoiceEndDate(),
					null,
					aCarModelId,
					aCustomerCategoryCodeSet,
					null,
					aPromoteActionVersionEO.getPromoteActionId(),
					VALID_EXTERNAL_APPLICATION_STATE_SET,
					true,
					null);

			if (!unassignedActualCarsCalculated && (actualDataReferenceStartMonthDate.equals(monthDateRange.getStartDate())
					|| month.equals(lastMonth))) {

				unassignedActualCarsCalculated = true;

				Long unassignedActualCarCount = carDAO.getExternalVkfCarApplicationCount(
						null,
						null,
						monthDateRestrictions.getAkStartDate() != null ? true : null,
						null,
						null,
						monthDateRestrictions.getAeStartDate() != null ? true : null,
						null,
						null,
						monthDateRestrictions.getInvoiceStartDate() != null ? true : null,
						aCarModelId,
						aCustomerCategoryCodeSet,
						null,
						aPromoteActionVersionEO.getPromoteActionId(),
						VALID_EXTERNAL_APPLICATION_STATE_SET,
						true,
						null);

				monthlyActualCarCount = BCsCommonUtils.sumIntegers(monthlyActualCarCount, unassignedActualCarCount);
			}

			if (month.equals(firstMonth)) {

				Date akEndDate = normalizeValidUntil(monthDateRestrictions.getAkStartDate(), -1);
				Date aeEndDate = normalizeValidUntil(monthDateRestrictions.getAeStartDate(), -1);
				Date invoiceEndDate = normalizeValidUntil(monthDateRestrictions.getInvoiceStartDate(), -1);

				Long outOfBoundActualCarCount = carDAO.getExternalVkfCarApplicationCount(
						null,
						akEndDate,
						null,
						null,
						aeEndDate,
						null,
						null,
						invoiceEndDate,
						null,
						aCarModelId,
						aCustomerCategoryCodeSet,
						null,
						aPromoteActionVersionEO.getPromoteActionId(),
						VALID_EXTERNAL_APPLICATION_STATE_SET,
						true,
						null);

				monthlyActualCarCount = BCsCommonUtils.sumIntegers(monthlyActualCarCount, outOfBoundActualCarCount);
			}

			if (month.equals(lastMonth)) {

				Date akStartDate = normalizeValidSince(monthDateRestrictions.getAkEndDate(), 1);
				Date aeStartDate = normalizeValidSince(monthDateRestrictions.getAeEndDate(), 1);
				Date invoiceStartDate = normalizeValidSince(monthDateRestrictions.getInvoiceEndDate(), 1);

				Long outOfBoundActualCarCount = carDAO.getExternalVkfCarApplicationCount(
						akStartDate,
						null,
						null,
						aeStartDate,
						null,
						null,
						invoiceStartDate,
						null,
						null,
						aCarModelId,
						aCustomerCategoryCodeSet,
						null,
						aPromoteActionVersionEO.getPromoteActionId(),
						VALID_EXTERNAL_APPLICATION_STATE_SET,
						true,
						null);

				monthlyActualCarCount = BCsCommonUtils.sumIntegers(monthlyActualCarCount, outOfBoundActualCarCount);
			}


			BCcPromoteActionAnalysisItemMonthlyData promoteActionAnalysisItemMonthlyData = fillPromoteActionAnalysisItemMonthlyData(
					new BCcPromoteActionAnalysisItemMonthlyData(),
					monthlyTotalVolumeValue,
					monthlyActualCarCount.intValue());

			monthlyDataMap.put(month, promoteActionAnalysisItemMonthlyData);
		}

		BigDecimal elapsedPortion = BCsPromoteActionUtils.resolvePromoteActionElapsedPortion(
				aPromoteActionVersionEO.getActualDataReferenceDate(),
				aPromoteActionVersionEO.getValidSince(),
				aPromoteActionVersionEO.getValidUntil());

		BCcPromoteActionAnalysisItemData promoteActionBudgetActualItemData = fillPromoteActionAnalysisItemData(
				new BCcPromoteActionAnalysisItemData(),
				aCarModelId,
				aCustomerCategoryId,
				elapsedPortion,
				aPromoteActionBudgetPlanItemEO == null ? BigDecimal.ZERO : aPromoteActionBudgetPlanItemEO.getTotalVolumeValueRate(),
				actualVolumeValue,
				actualCarCount,
				actualAmount,
				actualUpeCount,
				actualUpeSum,
				aPromoteActionBudgetPlanItemEO == null ? BigDecimal.ZERO : aPromoteActionBudgetPlanItemEO.getUpe(),
				forecastCarCount,
				forecastAmount,
				forecastUpeSum,
				monthlyDataMap);
		return promoteActionBudgetActualItemData;
	}

	@Override
	protected Set<BCcDataId> resolveExternalActionIdSet(BCcPromoteActionVersionEO aPromoteActionVersionEO) {

		Set<BCcDataId> externalActionIdSet = aPromoteActionVersionEO.getPromoteAction().getExternalIncentiveActionCollection().stream()
				.map(BCcExternalIncentiveActionEO::getExternalIncentiveActionId)
				.collect(Collectors.toSet());

		return externalActionIdSet;
	}

	private Integer resolveApplicationCount(
			Map<BCnExternalApplicationState, Long> aExternalVkfIncentiveApplicationCountMap,
			BCnExternalApplicationState aApplicationState) {

		Long applicationCount = aExternalVkfIncentiveApplicationCountMap.get(aApplicationState);
		if (applicationCount == null) {
			return null;
		}
		return applicationCount.intValue();
	}

	private BigDecimal resolveApplicationAmount(
			Map<BCnExternalApplicationState, BigDecimal> aExternalVkfIncentiveApplicationAmountSumMap,
			BCnExternalApplicationState aApplicationState) {
		BigDecimal applicationAmount = aExternalVkfIncentiveApplicationAmountSumMap.get(aApplicationState);
		return applicationAmount;
	}



}
