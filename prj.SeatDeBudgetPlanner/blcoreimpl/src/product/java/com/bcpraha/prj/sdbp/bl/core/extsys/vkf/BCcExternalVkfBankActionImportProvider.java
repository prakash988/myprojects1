package com.bcpraha.prj.sdbp.bl.core.extsys.vkf;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collection;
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
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCsPromoteActionUtils;
import com.bcpraha.prj.sdbp.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.sdbp.dal.dao.BCiDaoManager;
import com.bcpraha.prj.sdbp.dal.dao.car.BCiCarDAO;
import com.bcpraha.prj.sdbp.dal.dao.planning.BCiPlanningDAO;
import com.bcpraha.prj.sdbp.dal.dao.planning.monetary.BCiExternalVkfBankActionStatistics;
import com.bcpraha.prj.sdbp.dal.dao.planning.monetary.BCiPromoteActionDAO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcPlanningSheetCommonValueEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionBudgetPlanItemEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionVersionEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.extsys.BCcExternalBankActionEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.extsys.BCcExternalIncentiveActionEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.extsys.BCcExternalVkfBankActionGroupEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.volume.BCcPlanningSheetVolumeValueEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.volume.BCcVolumePlanningSheetEO;

/**
 * <p>
 * Title: {@link BCcExternalVkfBankActionImportProvider}
 * </p>
 * <p>
 * Description: External VKF bank import provider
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
public class BCcExternalVkfBankActionImportProvider extends BCcExternalVkfCommonActionImportProvider
		implements BCiExternalVkfBankActionImportProvider {

	@Override
	public void beforeExternalActionImport(BCiSessionUser aSessionUser, BCcPromoteActionEO aPromoteActionEO) {
		BCiPromoteActionDAO promoteActionDAO = getDaoManager().getPromoteActionDAO();

		List<BCcExternalIncentiveActionEO> externalIncentiveActionList = new ArrayList<>(aPromoteActionEO.getExternalIncentiveActionCollection());
		for (BCcExternalIncentiveActionEO externalIncentiveActionEO : externalIncentiveActionList) {
			promoteActionDAO.deleteExternalIncentiveAction(externalIncentiveActionEO);
		}
	}

	@Override
	public void importExternalActionData(BCiSessionUser aSessionUser, BCcPromoteActionEO aPromoteActionEO) {

		BCiPromoteActionDAO promoteActionDAO = getDaoManager().getPromoteActionDAO();
		Collection<BCcExternalBankActionEO> externalBankActionCollection = aPromoteActionEO.getExternalBankActionCollection();

		List<BCcExternalVkfBankActionGroupEO> externalVkfBankActionGroupList = promoteActionDAO.getExternalVkfBankActionGroupList(
				aPromoteActionEO.getPromoteActionId());
		Map<Long, BCiExternalVkfBankActionStatistics> externalVkfBankActionStatisticsMap = promoteActionDAO.getExternalVkfBankActionStatisticsMap(
				aPromoteActionEO.getPromoteActionId());

		Map<Long, BCcExternalBankActionEO> externalBankActionMap = externalBankActionCollection.stream()
				.collect(Collectors.toMap(BCcExternalBankActionEO::getVkfBankActionGroupIdent, e -> e));

		for (BCcExternalVkfBankActionGroupEO externalVkfBankActionGroupEO : externalVkfBankActionGroupList) {
			Long vkfBankActionGroupIdent = externalVkfBankActionGroupEO.getVkfBankActionGroupIdent();

			BCcExternalBankActionEO externalBankActionEO = externalBankActionMap.remove(vkfBankActionGroupIdent);
			if (externalBankActionEO == null) {
				externalBankActionEO = new BCcExternalBankActionEO();
				externalBankActionEO.setPromoteAction(aPromoteActionEO);
				externalBankActionEO.setVkfBankActionGroupIdent(vkfBankActionGroupIdent);
			}

			BCiExternalVkfBankActionStatistics externalVkfBankActionStatistics = externalVkfBankActionStatisticsMap.get(
					vkfBankActionGroupIdent);

			externalBankActionEO.setActionName(externalVkfBankActionGroupEO.getActionGroupName());
			externalBankActionEO.setValidSince(externalVkfBankActionGroupEO.getValidSince());
			externalBankActionEO.setValidUntil(externalVkfBankActionGroupEO.getValidUntil());
			externalBankActionEO.setResponsibleUserRoleName(externalVkfBankActionGroupEO.getResponsibleUserRoleName());
			externalBankActionEO.setInvoiceRecipientUserRoleName(externalVkfBankActionGroupEO.getInvoiceRecipientUserRoleName());
			externalBankActionEO.setInvoiceIssuerName(externalVkfBankActionGroupEO.getInvoiceIssuerName());
			externalBankActionEO.setCreatedByUserName(externalVkfBankActionGroupEO.getCreatedByUserName());
			externalBankActionEO.setCreatedAt(externalVkfBankActionGroupEO.getCreatedAt());

			externalBankActionEO.setAmount(externalVkfBankActionStatistics != null ? externalVkfBankActionStatistics.getAmountSum() : null);
			externalBankActionEO.setCarCount(externalVkfBankActionStatistics != null ? externalVkfBankActionStatistics.getCarCount() : null);

			if (externalBankActionEO.getExternalBankActionId() == null) {
				promoteActionDAO.insertExternalBankAction(externalBankActionEO);
			}
		}

		for (BCcExternalBankActionEO externalBankActionEO : externalBankActionMap.values()) {
			promoteActionDAO.deleteExternalBankAction(externalBankActionEO);
		}
	}

	@Override
	protected void updateCarUnrelatedPromoteActionBudgetData(BCcPromoteActionVersionEO aPromoteActionVersionEO) {
		throw new UnsupportedOperationException("Car unrelated promote action is not supported!");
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
		Long actualCarCount = carDAO.getExternalVkfCarBankSubventionCount(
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
				true,
				null);
		BigDecimal actualUpeSum = carDAO.getExternalVkfCarBankSubventionUpeSum(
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
				true,
				null);
		Long actualUpeCount = carDAO.getExternalVkfCarBankSubventionUpeCount(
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
				true,
				null);

		int incentiveApplicationWithoutAmountCount = BCsCommonUtils.coalesce(carDAO.getExternalVkfCarBankSubventionCount(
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
				true,
				false), 0L).intValue();
		BigDecimal completeSubventionAmount = carDAO.getExternalVkfCarBankSubventionAmountSum(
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
				true);

		BigDecimal actualAmount;
		if (incentiveApplicationWithoutAmountCount > 0) {
			BigDecimal calculatedAmount = null;
			if (aPromoteActionBudgetPlanItemEO != null && aPromoteActionBudgetPlanItemEO.getPlannedBudgetPerCar() != null) {
				calculatedAmount = BCsCommonUtils.multiplyBigDecimals(
						aPromoteActionBudgetPlanItemEO.getPlannedBudgetPerCar(),
						incentiveApplicationWithoutAmountCount,
						2);
			}

			actualAmount = BCsCommonUtils.sumBigDecimals(completeSubventionAmount, calculatedAmount);
		}
		else {
			actualAmount = completeSubventionAmount;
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
			forecastCarCount = carDAO.getExternalVkfCarBankSubventionCount(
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
					false,
					null);
			forecastUpeSum = carDAO.getExternalVkfCarBankSubventionUpeSum(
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

		Map<BCnPlanningMonth, BCcPromoteActionAnalysisItemMonthlyData> monthlyDataMap = new HashMap<>();
		for (BCnPlanningMonth month : resolveMonthList(aPromoteActionVersionEO.getValidSince(), aPromoteActionVersionEO.getValidUntil())) {

			BCcDateRange monthDateRange = BCsCommonUtils.resolveMonthDateRange(month.getMonth(), year);
			BCcExternalVkfCarDateRestrictions monthDateRestrictions = resolveCarDateRestrictions(
					aPromoteActionVersionEO,
					monthDateRange.getStartDate(),
					monthDateRange.getEndDate());

			BCcPlanningSheetVolumeValueEO planningSheetVolumeValueEO = volumeValueMap.get(month);
			Integer monthlyTotalVolumeValue = planningSheetVolumeValueEO == null ? null : planningSheetVolumeValueEO.getValue();

			Long monthlyActualCarCount = carDAO.getExternalVkfCarBankSubventionCount(
					monthDateRestrictions.getAkStartDate(),
					monthDateRestrictions.getAkEndDate(),
					monthDateRestrictions.getAeStartDate(),
					monthDateRestrictions.getAeEndDate(),
					monthDateRestrictions.getInvoiceStartDate(),
					monthDateRestrictions.getInvoiceEndDate(),
					aCarModelId,
					aCustomerCategoryCodeSet,
					null,
					aPromoteActionVersionEO.getPromoteActionId(),
					true,
					null);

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

		Set<BCcDataId> externalActionIdSet = aPromoteActionVersionEO.getPromoteAction().getExternalBankActionCollection().stream()
				.map(BCcExternalBankActionEO::getExternalBankActionId).collect(Collectors.toSet());
		return externalActionIdSet;
	}
}
