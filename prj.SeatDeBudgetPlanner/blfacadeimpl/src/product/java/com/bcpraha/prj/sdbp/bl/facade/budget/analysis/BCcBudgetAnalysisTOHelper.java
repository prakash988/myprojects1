package com.bcpraha.prj.sdbp.bl.facade.budget.analysis;

import java.math.BigDecimal;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCcgdKeyValueOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.BCigdKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdbp.bl.common.budget.BCnBudgetAnalysisGroupingType;
import com.bcpraha.prj.sdbp.bl.common.budget.BCnBudgetAnalysisKpiType;
import com.bcpraha.prj.sdbp.bl.common.budget.BCnBudgetAnalysisMonetaryBasisType;
import com.bcpraha.prj.sdbp.bl.common.budget.BCnBudgetAnalysisPromoteActionVersionSelectionType;
import com.bcpraha.prj.sdbp.bl.common.budget.BCnBudgetAnalysisType;
import com.bcpraha.prj.sdbp.bl.common.i18n.BCrgSDBPBundle;
import com.bcpraha.prj.sdbp.bl.common.to.budget.analysis.BCiBudgetAnalysisItemOTO;
import com.bcpraha.prj.sdbp.bl.common.to.planning.monetary.action.BCiPromoteActionItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.common.BCcCommonTOHelper;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.analysis.BCcgdBudgetAnalysisPromoteActionTypeBudgetGroupOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.analysis.BCiBudgetAnalysisBrowseViewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.analysis.BCiBudgetAnalysisChartValueOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.analysis.BCiBudgetAnalysisDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.analysis.BCiBudgetAnalysisDetailOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.analysis.BCiBudgetAnalysisGroupingTypeOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.analysis.BCiBudgetAnalysisMonetaryBasisTypeOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.analysis.BCiBudgetAnalysisOverviewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.analysis.BCiBudgetAnalysisPromoteActionItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.analysis.BCiBudgetAnalysisPromoteActionModificationResultOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.analysis.BCiBudgetAnalysisPromoteActionTypeBudgetGroupOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.analysis.BCiBudgetAnalysisVolumeBasisVersionOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.analysis.BCigdBudgetAnalysisAvailablePromoteActionBrowseViewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.analysis.BCigdBudgetAnalysisBrowseViewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.analysis.BCigdBudgetAnalysisChartValueOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.analysis.BCigdBudgetAnalysisDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.analysis.BCigdBudgetAnalysisDetailOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.analysis.BCigdBudgetAnalysisGroupingTypeOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.analysis.BCigdBudgetAnalysisMonetaryBasisTypeOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.analysis.BCigdBudgetAnalysisOverviewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.analysis.BCigdBudgetAnalysisPromoteActionItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.analysis.BCigdBudgetAnalysisPromoteActionModificationResultOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.analysis.BCigdBudgetAnalysisPromoteActionTypeBudgetGroupOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.analysis.BCigdBudgetAnalysisVolumeBasisVersionOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.analysis.BCnBudgetAnalysisTargetType;
import com.bcpraha.prj.sdbp.dal.eo.budget.analysis.BCcBudgetAnalysisCarModelEO;
import com.bcpraha.prj.sdbp.dal.eo.budget.analysis.BCcBudgetAnalysisCustomerCategoryEO;
import com.bcpraha.prj.sdbp.dal.eo.budget.analysis.BCcBudgetAnalysisEO;
import com.bcpraha.prj.sdbp.dal.eo.budget.analysis.BCcBudgetAnalysisPromoteActionTypeBudgetGroupEO;
import com.bcpraha.prj.sdbp.dal.eo.budget.baseline.BCcBaselineBudgetEO;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcCustomerCategoryEO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcCustomerCategoryStructureEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcPlanningInstrumentVersionEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcPlanningSheetEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcPlanningYearEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionTypeBudgetGroupEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionVersionEO;
import com.bcpraha.prj.sdbp.dal.eo.system.BCcTransactionEO;

/**
 * <p>
 * Title: {@link BCcBudgetAnalysisTOHelper}
 * </p>
 * <p>
 * Description: Budget Analysis TO Helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 22.03.2021 10:54
 */
@Service
public class BCcBudgetAnalysisTOHelper extends BCcCommonTOHelper {

	/**
	 * Fills {@link BCiBudgetAnalysisBrowseViewOTO}
	 *
	 * @param aBudgetAnalysisBrowseViewOTO TO to fill
	 * @param aBudgetAnalysisItemList budget analysis item list
	 * @param aCount total count
	 * @param aBudgetAnalysisCreationPermissionLevel creation permission level
	 * @param aBudgetAnalysisCopyingPermissionLevel copying permission level
	 * @param aBudgetAnalysisListExportPermissionLevel list export permission level
	 * @return filled TO
	 */
	public BCigdBudgetAnalysisBrowseViewOTO fillBudgetAnalysisBrowseViewOTO(
			BCigdBudgetAnalysisBrowseViewOTO aBudgetAnalysisBrowseViewOTO,
			List<BCiBudgetAnalysisItemOTO> aBudgetAnalysisItemList,
			Long aCount,
			BCnPermissionLevel aBudgetAnalysisCreationPermissionLevel,
			BCnPermissionLevel aBudgetAnalysisCopyingPermissionLevel,
			BCnPermissionLevel aBudgetAnalysisListExportPermissionLevel) {

		aBudgetAnalysisBrowseViewOTO.setData(aBudgetAnalysisItemList);
		aBudgetAnalysisBrowseViewOTO.setTotalCount(aCount);
		aBudgetAnalysisBrowseViewOTO.setBudgetAnalysisCreationPermissionLevel(aBudgetAnalysisCreationPermissionLevel);
		aBudgetAnalysisBrowseViewOTO.setBudgetAnalysisCopyingPermissionLevel(aBudgetAnalysisCopyingPermissionLevel);
		aBudgetAnalysisBrowseViewOTO.setBudgetAnalysisExportListPermissionLevel(aBudgetAnalysisListExportPermissionLevel);

		return aBudgetAnalysisBrowseViewOTO;
	}

	/**
	 * Fills {@link BCiBudgetAnalysisOverviewOTO}
	 *
	 * @param aBudgetAnalysisOverviewOTO OTO to fill
	 * @param aPrivateAnalyseCount private analyse count
	 * @param aSharedAnalyseCount shared analyse count
	 * @param aViewBudgetAnalysisListPermissionLevel view budget analysis list permission level
	 * @return filled OTO
	 */
	public BCigdBudgetAnalysisOverviewOTO fillBudgetAnalysisOverviewOTO(
			BCigdBudgetAnalysisOverviewOTO aBudgetAnalysisOverviewOTO,
			Integer aPrivateAnalyseCount,
			Integer aSharedAnalyseCount,
			BCnPermissionLevel aViewBudgetAnalysisListPermissionLevel) {

		aBudgetAnalysisOverviewOTO.setPrivateAnalyseCount(aPrivateAnalyseCount);
		aBudgetAnalysisOverviewOTO.setSharedAnalyseCount(aSharedAnalyseCount);
		aBudgetAnalysisOverviewOTO.setViewBudgetAnalysisListPermissionLevel(aViewBudgetAnalysisListPermissionLevel);

		return aBudgetAnalysisOverviewOTO;
	}

	/**
	 * Fills {@link BCiBudgetAnalysisPromoteActionItemOTO}
	 *
	 * @param aBudgetAnalysisPromoteActionItemOTO TO to fill
	 * @param aPromoteActionEO promote action
	 * @param aPromoteActionVersionEO promote action version EO
	 * @param aVolumeBasisVersionOTO volume basis version
	 * @param aIsSelected is selected
	 * @param aIsValidPeriodWarning is valid period warning
	 * @param aPromoteActionTypeBudgetGroupName promote action type budget group name
	 * @param aPromoteActionVersionModificationPermissionLevel permission level
	 * @return filled TO
	 */
	public BCigdBudgetAnalysisPromoteActionItemOTO fillBudgetAnalysisPromoteActionItemOTO(
			BCigdBudgetAnalysisPromoteActionItemOTO aBudgetAnalysisPromoteActionItemOTO,
			BCcPromoteActionEO aPromoteActionEO,
			BCcPromoteActionVersionEO aPromoteActionVersionEO,
			BCiBudgetAnalysisVolumeBasisVersionOTO aVolumeBasisVersionOTO,
			boolean aIsSelected,
			boolean aIsValidPeriodWarning,
			String aPromoteActionTypeBudgetGroupName,
			BCnPermissionLevel aPromoteActionVersionModificationPermissionLevel) {

		BCigdKeyValueOTO<BCcDataId, String> promoteActionVersionOTO = aPromoteActionVersionEO == null ? null
				: fillKeyValueOTO(
						new BCcgdKeyValueOTO<>(),
						aPromoteActionVersionEO.getPromoteActionVersionId(),
						aPromoteActionVersionEO.getVersionNumber().toString());

		aBudgetAnalysisPromoteActionItemOTO.setPromoteActionId(aPromoteActionEO.getPromoteActionId());
		aBudgetAnalysisPromoteActionItemOTO.setPromoteActionCode(aPromoteActionEO.getPromoteActionCode());
		aBudgetAnalysisPromoteActionItemOTO.setPromoteActionName(aPromoteActionEO.getPromoteActionName());
		aBudgetAnalysisPromoteActionItemOTO.setPromoteActionTypeBudgetGroupName(aPromoteActionTypeBudgetGroupName);
		aBudgetAnalysisPromoteActionItemOTO.setSalesType(aPromoteActionEO.getSalesType());
		aBudgetAnalysisPromoteActionItemOTO.setDataSourceType(aPromoteActionEO.getDataSourceType());
		aBudgetAnalysisPromoteActionItemOTO.setVolumeBasisVersion(aVolumeBasisVersionOTO != null ? aVolumeBasisVersionOTO.getText() : null);
		aBudgetAnalysisPromoteActionItemOTO.setVolumeBasisVersionTooltip(
				aVolumeBasisVersionOTO != null ? aVolumeBasisVersionOTO.getTooltip() : null);

		aBudgetAnalysisPromoteActionItemOTO.setPromoteActionVersion(promoteActionVersionOTO);
		aBudgetAnalysisPromoteActionItemOTO.setSelected(aIsSelected);
		aBudgetAnalysisPromoteActionItemOTO.setValidPeriodWarning(aIsValidPeriodWarning);
		aBudgetAnalysisPromoteActionItemOTO.setValidSince(aPromoteActionVersionEO != null ? aPromoteActionVersionEO.getValidSince() : null);
		aBudgetAnalysisPromoteActionItemOTO.setValidUntil(aPromoteActionVersionEO != null ? aPromoteActionVersionEO.getValidUntil() : null);
		aBudgetAnalysisPromoteActionItemOTO.setPromoteActionVersionModificationPermissionLevel(aPromoteActionVersionModificationPermissionLevel);

		return aBudgetAnalysisPromoteActionItemOTO;
	}

	/**
	 * Fills {@link BCiBudgetAnalysisPromoteActionModificationResultOTO}
	 *
	 * @param aBudgetAnalysisPromoteActionModificationResultOTO OTO to fill
	 * @param aBudgetAnalysisPromoteActionItemOTO budget analysis promote action item OTO
	 * @return filled OTO
	 */
	public BCigdBudgetAnalysisPromoteActionModificationResultOTO fillBudgetAnalysisPromoteActionModificationResultOTO(
			BCigdBudgetAnalysisPromoteActionModificationResultOTO aBudgetAnalysisPromoteActionModificationResultOTO,
			BCiBudgetAnalysisPromoteActionItemOTO aBudgetAnalysisPromoteActionItemOTO) {

		aBudgetAnalysisPromoteActionModificationResultOTO.setCurrentPromoteActionItem(aBudgetAnalysisPromoteActionItemOTO);

		return aBudgetAnalysisPromoteActionModificationResultOTO;
	}

	/**
	 * Fills {@link BCiBudgetAnalysisDetailOTO}
	 *
	 * @param aBudgetAnalysisDetailOTO TO to fill
	 * @param aBudgetAnalysisEO budget analysis EO
	 * @param aSourceMonetaryBasisTypeOTO monetary basis type OTO
	 * @param aSourceVolumeBasisVersionOTO volume basis version OTO
	 * @param aTargetMonetaryBasisTypeOTO monetary basis type OTO
	 * @param aTargetVolumeBasisVersionOTO volume basis version OTO
	 * @param aPromoteActionTypeBudgetGroupList group list
	 * @param aBudgetAnalysisPromoteActionList budget analysis promote action item OTO list
	 * @param aBudgetAnalysisGroupingTypeOTO grouping type OTO
	 * @param aBudgetAnalysisDataOTO budget analysis data OTO
	 * @param aPromoteActionTypeBudgetGroupFieldPermissionLevel permission level
	 * @param aBudgetAnalysisCalculationPermissionLevel calculation permission level
	 * @param aBudgetAnalysisCopyingPermissionLevel copying permission level
	 * @param aBudgetAnalysisModificationPermissionLevel modification permission level
	 * @param aBudgetAnalysisDeletionPermissionLevel deletion permission level
	 * @return filled TO
	 */
	public BCigdBudgetAnalysisDetailOTO fillBudgetAnalysisDetailOTO(
			BCigdBudgetAnalysisDetailOTO aBudgetAnalysisDetailOTO,
			BCcBudgetAnalysisEO aBudgetAnalysisEO,
			BCiBudgetAnalysisMonetaryBasisTypeOTO aSourceMonetaryBasisTypeOTO,
			BCiBudgetAnalysisVolumeBasisVersionOTO aSourceVolumeBasisVersionOTO,
			BCiBudgetAnalysisMonetaryBasisTypeOTO aTargetMonetaryBasisTypeOTO,
			BCiBudgetAnalysisVolumeBasisVersionOTO aTargetVolumeBasisVersionOTO,
			List<BCcPromoteActionTypeBudgetGroupEO> aPromoteActionTypeBudgetGroupList,
			List<BCiBudgetAnalysisPromoteActionItemOTO> aBudgetAnalysisPromoteActionList,
			BCiBudgetAnalysisGroupingTypeOTO aBudgetAnalysisGroupingTypeOTO,
			BCiBudgetAnalysisDataOTO aBudgetAnalysisDataOTO,
			BCnPermissionLevel aPromoteActionTypeBudgetGroupFieldPermissionLevel,
			BCnPermissionLevel aBudgetAnalysisCalculationPermissionLevel,
			BCnPermissionLevel aBudgetAnalysisCopyingPermissionLevel,
			BCnPermissionLevel aBudgetAnalysisModificationPermissionLevel,
			BCnPermissionLevel aBudgetAnalysisDeletionPermissionLevel) {

		BCcPlanningYearEO planningYearEO = aBudgetAnalysisEO.getPlanningYear();
		BCiKeyValueOTO<BCcDataId, Integer> planningYearOTO = fillKeyValueOTO(
				new BCcgdKeyValueOTO<>(),
				planningYearEO.getPlanningYearId(),
				planningYearEO.getYear());

		BCcBaselineBudgetEO sourceBaselineBudgetEO = aBudgetAnalysisEO.getSourceBaselineBudget();
		BCigdKeyValueOTO<BCcDataId, String> sourceBaselineBudgetOTO = sourceBaselineBudgetEO != null ? fillBudgetBaselineKeyValueOTO(
				new BCcgdKeyValueOTO<>(),
				sourceBaselineBudgetEO) : null;

		BCcBaselineBudgetEO targetBaselineBudgetEO = aBudgetAnalysisEO.getTargetBaselineBudget();
		BCigdKeyValueOTO<BCcDataId, String> targetBaselineBudgetOTO = targetBaselineBudgetEO != null ? fillBudgetBaselineKeyValueOTO(
				new BCcgdKeyValueOTO<>(),
				targetBaselineBudgetEO) : null;

		List<BCiBudgetAnalysisPromoteActionTypeBudgetGroupOTO> promoteActionTypeBudgetGroupList = resolveBudgetAnalysisPromoteActionTypeBudgetGroupList(
				aPromoteActionTypeBudgetGroupList,
				aBudgetAnalysisEO.getBudgetAnalysisPromoteActionTypeBudgetGroupCollection());

		List<BCiKeyValueOTO<BCcDataId, String>> carModelList = aBudgetAnalysisEO.getBudgetAnalysisCarModelCollection().stream()
				.map(BCcBudgetAnalysisCarModelEO::getCarModel)
				.sorted(Comparator.comparing(BCcCarModelEO::getCarModelName))
				.map(e -> fillKeyValueOTO(new BCcgdKeyValueOTO<>(), e.getCarModelId(), e.getCarModelName()))
				.collect(Collectors.toList());
		List<BCiKeyValueOTO<BCcDataId, String>> customerCategoryList = aBudgetAnalysisEO.getBudgetAnalysisCustomerCategoryCollection().stream()
				.map(BCcBudgetAnalysisCustomerCategoryEO::getCustomerCategory)
				.sorted(Comparator.comparing(BCcCustomerCategoryEO::getCustomerCategoryName))
				.map(e -> fillCustomerCategoryKeyValueOTO(new BCcgdKeyValueOTO<>(), e, false))
				.collect(Collectors.toList());

		aBudgetAnalysisDetailOTO.setTransactionId(null);
		aBudgetAnalysisDetailOTO.setBudgetAnalysisId(aBudgetAnalysisEO.getBudgetAnalysisId());
		aBudgetAnalysisDetailOTO.setChangeTimestamp(aBudgetAnalysisEO.getChangeTimestamp());
		aBudgetAnalysisDetailOTO.setBudgetAnalysisType(aBudgetAnalysisEO.getBudgetAnalysisType());
		aBudgetAnalysisDetailOTO.setPlanningYear(planningYearOTO);
		aBudgetAnalysisDetailOTO.setCarBrand(aBudgetAnalysisEO.getCarBrand());
		aBudgetAnalysisDetailOTO.setBudgetAnalysisName(aBudgetAnalysisEO.getBudgetAnalysisName());
		aBudgetAnalysisDetailOTO.setValidSince(aBudgetAnalysisEO.getValidSince());
		aBudgetAnalysisDetailOTO.setValidUntil(aBudgetAnalysisEO.getValidUntil());
		aBudgetAnalysisDetailOTO.setVisibilityType(aBudgetAnalysisEO.getVisibilityType());
		aBudgetAnalysisDetailOTO.setPromoteActionTypeBudgetGroupList(promoteActionTypeBudgetGroupList);

		aBudgetAnalysisDetailOTO.setSourceMonetaryBasisType(aSourceMonetaryBasisTypeOTO);
		aBudgetAnalysisDetailOTO.setSourceBaselineBudget(sourceBaselineBudgetOTO);
		aBudgetAnalysisDetailOTO.setSourceVolumeBasisVersion(aSourceVolumeBasisVersionOTO);
		aBudgetAnalysisDetailOTO.setSourceDataSourceType(aBudgetAnalysisEO.getSourceDataSourceType());
		aBudgetAnalysisDetailOTO.setSourcePenetrationPercentage(aBudgetAnalysisEO.getSourcePenetrationPercentage());

		aBudgetAnalysisDetailOTO.setTargetMonetaryBasisType(aTargetMonetaryBasisTypeOTO);
		aBudgetAnalysisDetailOTO.setTargetBaselineBudget(targetBaselineBudgetOTO);
		aBudgetAnalysisDetailOTO.setTargetVolumeBasisVersion(aTargetVolumeBasisVersionOTO);
		aBudgetAnalysisDetailOTO.setTargetDataSourceType(aBudgetAnalysisEO.getTargetDataSourceType());
		aBudgetAnalysisDetailOTO.setTargetPenetrationPercentage(aBudgetAnalysisEO.getTargetPenetrationPercentage());

		aBudgetAnalysisDetailOTO.setCarModelList(carModelList);
		aBudgetAnalysisDetailOTO.setCustomerCategoryList(customerCategoryList);
		aBudgetAnalysisDetailOTO.setGroupingType(aBudgetAnalysisGroupingTypeOTO);
		aBudgetAnalysisDetailOTO.setKpiType(aBudgetAnalysisEO.getKpiType());
		aBudgetAnalysisDetailOTO.setPromoteActionVersionSelectionType(aBudgetAnalysisEO.getPromoteActionVersionSelectionType());

		aBudgetAnalysisDetailOTO.setCreatedByUserName(resolveDisplayName(aBudgetAnalysisEO.getCreatedBy()));
		aBudgetAnalysisDetailOTO.setCreatedAt(aBudgetAnalysisEO.getCreatedAt());
		aBudgetAnalysisDetailOTO.setChangedByUserName(resolveDisplayName(aBudgetAnalysisEO.getChangedBy()));
		aBudgetAnalysisDetailOTO.setChangedAt(aBudgetAnalysisEO.getChangedAt());

		aBudgetAnalysisDetailOTO.setPromoteActionList(aBudgetAnalysisPromoteActionList);
		aBudgetAnalysisDetailOTO.setBudgetAnalysisData(aBudgetAnalysisDataOTO);

		aBudgetAnalysisDetailOTO.setPromoteActionTypeBudgetGroupFieldPermissionLevel(aPromoteActionTypeBudgetGroupFieldPermissionLevel);
		aBudgetAnalysisDetailOTO.setBudgetAnalysisCalculationPermissionLevel(aBudgetAnalysisCalculationPermissionLevel);
		aBudgetAnalysisDetailOTO.setBudgetAnalysisCopyingPermissionLevel(aBudgetAnalysisCopyingPermissionLevel);
		aBudgetAnalysisDetailOTO.setBudgetAnalysisModificationPermissionLevel(aBudgetAnalysisModificationPermissionLevel);
		aBudgetAnalysisDetailOTO.setBudgetAnalysisDeletionPermissionLevel(aBudgetAnalysisDeletionPermissionLevel);

		return aBudgetAnalysisDetailOTO;
	}

	private List<BCiBudgetAnalysisPromoteActionTypeBudgetGroupOTO> resolveBudgetAnalysisPromoteActionTypeBudgetGroupList(
			List<BCcPromoteActionTypeBudgetGroupEO> aPromoteActionTypeBudgetGroupList,
			Collection<BCcBudgetAnalysisPromoteActionTypeBudgetGroupEO> aBudgetAnalysisPromoteActionTypeBudgetGroupCollection) {

		Set<BCcPromoteActionTypeBudgetGroupEO> promoteActionTypeBudgetGroupSet;
		if (aBudgetAnalysisPromoteActionTypeBudgetGroupCollection == null) {
			promoteActionTypeBudgetGroupSet = new HashSet<>();
		}
		else {
			promoteActionTypeBudgetGroupSet = aBudgetAnalysisPromoteActionTypeBudgetGroupCollection.stream().map(
					BCcBudgetAnalysisPromoteActionTypeBudgetGroupEO::getPromoteActionTypeBudgetGroup)
					.collect(Collectors.toSet());
		}

		List<BCiBudgetAnalysisPromoteActionTypeBudgetGroupOTO> budgetAnalysisPromoteActionTypeBudgetGroupList = Stream.of(
				aPromoteActionTypeBudgetGroupList.stream(),
				promoteActionTypeBudgetGroupSet.stream())
				.flatMap(Function.identity())
				.distinct()
				.sorted(Comparator.comparing(BCcPromoteActionTypeBudgetGroupEO::getSortOrder))
				.map(e -> {
					BCigdBudgetAnalysisPromoteActionTypeBudgetGroupOTO budgetAnalysisPromoteActionTypeBudgetGroupOTO = new BCcgdBudgetAnalysisPromoteActionTypeBudgetGroupOTO();
					fillKeyValueOTO(
							budgetAnalysisPromoteActionTypeBudgetGroupOTO,
							e.getPromoteActionTypeBudgetGroupId(),
							e.getPromoteActionTypeBudgetGroupName());

					budgetAnalysisPromoteActionTypeBudgetGroupOTO.setSelected(promoteActionTypeBudgetGroupSet.contains(e));
					return budgetAnalysisPromoteActionTypeBudgetGroupOTO;
				}).collect(Collectors.toList());

		return budgetAnalysisPromoteActionTypeBudgetGroupList;
	}

	/**
	 * Fills {@link BCiBudgetAnalysisDetailOTO}
	 *
	 * @param aBudgetAnalysisDetailOTO TO to fill
	 * @param aTransactionEO transaction EO
	 * @param aBudgetAnalysisType budget analysis type
	 * @param aPromoteActionTypeBudgetGroupList group list
	 * @param aPromoteActionTypeBudgetGroupFieldPermissionLevel permission
	 * @param aBudgetAnalysisCalculationPermissionLevel calculation permission level
	 * @param aBudgetAnalysisCopyingPermissionLevel copying permission level
	 * @param aBudgetAnalysisModificationPermissionLevel modification permission level
	 * @param aBudgetAnalysisDeletionPermissionLevel deletion permission level
	 * @return filled TO
	 */
	public BCigdBudgetAnalysisDetailOTO fillBudgetAnalysisDetailOTOForNew(
			BCigdBudgetAnalysisDetailOTO aBudgetAnalysisDetailOTO,
			BCcTransactionEO aTransactionEO,
			BCnBudgetAnalysisType aBudgetAnalysisType,
			List<BCcPromoteActionTypeBudgetGroupEO> aPromoteActionTypeBudgetGroupList,
			BCnPermissionLevel aPromoteActionTypeBudgetGroupFieldPermissionLevel,
			BCnPermissionLevel aBudgetAnalysisCalculationPermissionLevel,
			BCnPermissionLevel aBudgetAnalysisCopyingPermissionLevel,
			BCnPermissionLevel aBudgetAnalysisModificationPermissionLevel,
			BCnPermissionLevel aBudgetAnalysisDeletionPermissionLevel) {

		List<BCiBudgetAnalysisPromoteActionTypeBudgetGroupOTO> budgetAnalysisPromoteActionTypeBudgetGroupList = resolveBudgetAnalysisPromoteActionTypeBudgetGroupList(
				aPromoteActionTypeBudgetGroupList,
				Collections.emptyList());

		aBudgetAnalysisDetailOTO.setTransactionId(aTransactionEO.getTransactionId());
		aBudgetAnalysisDetailOTO.setBudgetAnalysisId(null);
		aBudgetAnalysisDetailOTO.setBudgetAnalysisType(aBudgetAnalysisType);
		aBudgetAnalysisDetailOTO.setChangeTimestamp(null);
		aBudgetAnalysisDetailOTO.setPlanningYear(null);
		aBudgetAnalysisDetailOTO.setCarBrand(null);
		aBudgetAnalysisDetailOTO.setBudgetAnalysisName(null);
		aBudgetAnalysisDetailOTO.setValidSince(null);
		aBudgetAnalysisDetailOTO.setValidUntil(null);
		aBudgetAnalysisDetailOTO.setVisibilityType(null);
		aBudgetAnalysisDetailOTO.setPromoteActionTypeBudgetGroupList(budgetAnalysisPromoteActionTypeBudgetGroupList);

		aBudgetAnalysisDetailOTO.setSourceMonetaryBasisType(null);
		aBudgetAnalysisDetailOTO.setSourceBaselineBudget(null);
		aBudgetAnalysisDetailOTO.setSourceVolumeBasisVersion(null);
		aBudgetAnalysisDetailOTO.setSourceDataSourceType(null);
		aBudgetAnalysisDetailOTO.setSourcePenetrationPercentage(null);

		aBudgetAnalysisDetailOTO.setTargetMonetaryBasisType(null);
		aBudgetAnalysisDetailOTO.setTargetBaselineBudget(null);
		aBudgetAnalysisDetailOTO.setTargetVolumeBasisVersion(null);
		aBudgetAnalysisDetailOTO.setTargetDataSourceType(null);
		aBudgetAnalysisDetailOTO.setTargetPenetrationPercentage(null);

		aBudgetAnalysisDetailOTO.setCarModelList(null);
		aBudgetAnalysisDetailOTO.setCustomerCategoryList(null);
		aBudgetAnalysisDetailOTO.setGroupingType(null);
		aBudgetAnalysisDetailOTO.setKpiType(null);
		aBudgetAnalysisDetailOTO.setPromoteActionVersionSelectionType(BCnBudgetAnalysisPromoteActionVersionSelectionType.LAST);

		aBudgetAnalysisDetailOTO.setPromoteActionList(Collections.emptyList());
		aBudgetAnalysisDetailOTO.setBudgetAnalysisData(null);

		aBudgetAnalysisDetailOTO.setCreatedByUserName(resolveDisplayName(null));
		aBudgetAnalysisDetailOTO.setCreatedAt(null);
		aBudgetAnalysisDetailOTO.setChangedByUserName(null);
		aBudgetAnalysisDetailOTO.setChangedAt(null);
		aBudgetAnalysisDetailOTO.setChangeTimestamp(null);

		aBudgetAnalysisDetailOTO.setPromoteActionTypeBudgetGroupFieldPermissionLevel(aPromoteActionTypeBudgetGroupFieldPermissionLevel);
		aBudgetAnalysisDetailOTO.setBudgetAnalysisCalculationPermissionLevel(aBudgetAnalysisCalculationPermissionLevel);
		aBudgetAnalysisDetailOTO.setBudgetAnalysisCopyingPermissionLevel(aBudgetAnalysisCopyingPermissionLevel);
		aBudgetAnalysisDetailOTO.setBudgetAnalysisModificationPermissionLevel(aBudgetAnalysisModificationPermissionLevel);
		aBudgetAnalysisDetailOTO.setBudgetAnalysisDeletionPermissionLevel(aBudgetAnalysisDeletionPermissionLevel);

		return aBudgetAnalysisDetailOTO;
	}

	/**
	 * Fills {@link BCiBudgetAnalysisDetailOTO}
	 *
	 * @param aBudgetAnalysisDetailOTO TO to fill
	 * @param aTransactionEO transaction EO
	 * @param aSourceBudgetAnalysisEO source budget analysis
	 * @param aSourceMonetaryBasisTypeOTO monetary basis type OTO
	 * @param aSourceVolumeBasisVersionOTO volume basis version OTO
	 * @param aTargetMonetaryBasisTypeOTO monetary basis type OTO
	 * @param aTargetVolumeBasisVersionOTO volume basis version OTO
	 * @param aPromoteActionTypeBudgetGroupList group list
	 * @param aBudgetAnalysisPromoteActionList budget analysis promote action item OTO list
	 * @param aBudgetAnalysisGroupingTypeOTO grouping type OTO
	 * @param aBudgetAnalysisDataOTO budget analysis data OTO
	 * @param aPromoteActionTypeBudgetGroupFieldPermissionLevel field permission
	 * @param aBudgetAnalysisCalculationPermissionLevel calculation permission level
	 * @param aBudgetAnalysisCopyingPermissionLevel copying permission level
	 * @param aBudgetAnalysisModificationPermissionLevel modification permission level
	 * @param aBudgetAnalysisDeletionPermissionLevel deletion permission level
	 * @return filled TO
	 */
	public BCigdBudgetAnalysisDetailOTO fillBudgetAnalysisDetailOTOForNew(
			BCigdBudgetAnalysisDetailOTO aBudgetAnalysisDetailOTO,
			BCcTransactionEO aTransactionEO,
			BCcBudgetAnalysisEO aSourceBudgetAnalysisEO,
			BCiBudgetAnalysisMonetaryBasisTypeOTO aSourceMonetaryBasisTypeOTO,
			BCiBudgetAnalysisVolumeBasisVersionOTO aSourceVolumeBasisVersionOTO,
			BCiBudgetAnalysisMonetaryBasisTypeOTO aTargetMonetaryBasisTypeOTO,
			BCiBudgetAnalysisVolumeBasisVersionOTO aTargetVolumeBasisVersionOTO,
			List<BCcPromoteActionTypeBudgetGroupEO> aPromoteActionTypeBudgetGroupList,
			List<BCiBudgetAnalysisPromoteActionItemOTO> aBudgetAnalysisPromoteActionList,
			BCiBudgetAnalysisGroupingTypeOTO aBudgetAnalysisGroupingTypeOTO,
			BCiBudgetAnalysisDataOTO aBudgetAnalysisDataOTO,
			BCnPermissionLevel aPromoteActionTypeBudgetGroupFieldPermissionLevel,
			BCnPermissionLevel aBudgetAnalysisCalculationPermissionLevel,
			BCnPermissionLevel aBudgetAnalysisCopyingPermissionLevel,
			BCnPermissionLevel aBudgetAnalysisModificationPermissionLevel,
			BCnPermissionLevel aBudgetAnalysisDeletionPermissionLevel) {

		BCcPlanningYearEO planningYearEO = aSourceBudgetAnalysisEO.getPlanningYear();
		BCiKeyValueOTO<BCcDataId, Integer> planningYearOTO = fillKeyValueOTO(
				new BCcgdKeyValueOTO<>(),
				planningYearEO.getPlanningYearId(),
				planningYearEO.getYear());

		BCcBaselineBudgetEO sourceBaselineBudgetEO = aSourceBudgetAnalysisEO.getSourceBaselineBudget();
		BCigdKeyValueOTO<BCcDataId, String> sourceBaselineBudgetOTO = sourceBaselineBudgetEO != null ? fillBudgetBaselineKeyValueOTO(
				new BCcgdKeyValueOTO<>(),
				sourceBaselineBudgetEO) : null;

		BCcBaselineBudgetEO targetBaselineBudgetEO = aSourceBudgetAnalysisEO.getTargetBaselineBudget();
		BCigdKeyValueOTO<BCcDataId, String> targetBaselineBudgetOTO = targetBaselineBudgetEO != null ? fillBudgetBaselineKeyValueOTO(
				new BCcgdKeyValueOTO<>(),
				targetBaselineBudgetEO) : null;

		List<BCiBudgetAnalysisPromoteActionTypeBudgetGroupOTO> promoteActionTypeBudgetGroupList = resolveBudgetAnalysisPromoteActionTypeBudgetGroupList(
				aPromoteActionTypeBudgetGroupList,
				aSourceBudgetAnalysisEO.getBudgetAnalysisPromoteActionTypeBudgetGroupCollection());

		List<BCiKeyValueOTO<BCcDataId, String>> carModelList = aSourceBudgetAnalysisEO.getBudgetAnalysisCarModelCollection().stream()
				.map(BCcBudgetAnalysisCarModelEO::getCarModel)
				.sorted(Comparator.comparing(BCcCarModelEO::getCarModelName))
				.map(e -> fillKeyValueOTO(new BCcgdKeyValueOTO<>(), e.getCarModelId(), e.getCarModelName()))
				.collect(Collectors.toList());
		List<BCiKeyValueOTO<BCcDataId, String>> customerCategoryList = aSourceBudgetAnalysisEO.getBudgetAnalysisCustomerCategoryCollection().stream()
				.map(BCcBudgetAnalysisCustomerCategoryEO::getCustomerCategory)
				.sorted(Comparator.comparing(BCcCustomerCategoryEO::getCustomerCategoryName))
				.map(e -> fillCustomerCategoryKeyValueOTO(new BCcgdKeyValueOTO<>(), e, false))
				.collect(Collectors.toList());

		aBudgetAnalysisDetailOTO.setTransactionId(aTransactionEO.getTransactionId());
		aBudgetAnalysisDetailOTO.setBudgetAnalysisId(null);
		aBudgetAnalysisDetailOTO.setBudgetAnalysisType(aSourceBudgetAnalysisEO.getBudgetAnalysisType());
		aBudgetAnalysisDetailOTO.setChangeTimestamp(null);
		aBudgetAnalysisDetailOTO.setPlanningYear(planningYearOTO);
		aBudgetAnalysisDetailOTO.setCarBrand(aSourceBudgetAnalysisEO.getCarBrand());
		aBudgetAnalysisDetailOTO.setBudgetAnalysisName(null);
		aBudgetAnalysisDetailOTO.setValidSince(aSourceBudgetAnalysisEO.getValidSince());
		aBudgetAnalysisDetailOTO.setValidUntil(aSourceBudgetAnalysisEO.getValidUntil());
		aBudgetAnalysisDetailOTO.setVisibilityType(aSourceBudgetAnalysisEO.getVisibilityType());
		aBudgetAnalysisDetailOTO.setPromoteActionTypeBudgetGroupList(promoteActionTypeBudgetGroupList);

		aBudgetAnalysisDetailOTO.setSourceMonetaryBasisType(aSourceMonetaryBasisTypeOTO);
		aBudgetAnalysisDetailOTO.setSourceBaselineBudget(sourceBaselineBudgetOTO);
		aBudgetAnalysisDetailOTO.setSourceVolumeBasisVersion(aSourceVolumeBasisVersionOTO);
		aBudgetAnalysisDetailOTO.setSourceDataSourceType(aSourceBudgetAnalysisEO.getSourceDataSourceType());
		aBudgetAnalysisDetailOTO.setSourcePenetrationPercentage(aSourceBudgetAnalysisEO.getSourcePenetrationPercentage());

		aBudgetAnalysisDetailOTO.setTargetMonetaryBasisType(aTargetMonetaryBasisTypeOTO);
		aBudgetAnalysisDetailOTO.setTargetBaselineBudget(targetBaselineBudgetOTO);
		aBudgetAnalysisDetailOTO.setTargetVolumeBasisVersion(aTargetVolumeBasisVersionOTO);
		aBudgetAnalysisDetailOTO.setTargetDataSourceType(aSourceBudgetAnalysisEO.getTargetDataSourceType());
		aBudgetAnalysisDetailOTO.setTargetPenetrationPercentage(aSourceBudgetAnalysisEO.getTargetPenetrationPercentage());

		aBudgetAnalysisDetailOTO.setCarModelList(carModelList);
		aBudgetAnalysisDetailOTO.setCustomerCategoryList(customerCategoryList);
		aBudgetAnalysisDetailOTO.setGroupingType(aBudgetAnalysisGroupingTypeOTO);
		aBudgetAnalysisDetailOTO.setKpiType(aSourceBudgetAnalysisEO.getKpiType());
		aBudgetAnalysisDetailOTO.setPromoteActionVersionSelectionType(aSourceBudgetAnalysisEO.getPromoteActionVersionSelectionType());

		aBudgetAnalysisDetailOTO.setCreatedByUserName(null);
		aBudgetAnalysisDetailOTO.setCreatedAt(null);
		aBudgetAnalysisDetailOTO.setChangedByUserName(null);
		aBudgetAnalysisDetailOTO.setChangedAt(null);

		aBudgetAnalysisDetailOTO.setPromoteActionList(aBudgetAnalysisPromoteActionList);
		aBudgetAnalysisDetailOTO.setBudgetAnalysisData(aBudgetAnalysisDataOTO);

		aBudgetAnalysisDetailOTO.setPromoteActionTypeBudgetGroupFieldPermissionLevel(aPromoteActionTypeBudgetGroupFieldPermissionLevel);
		aBudgetAnalysisDetailOTO.setBudgetAnalysisCalculationPermissionLevel(aBudgetAnalysisCalculationPermissionLevel);
		aBudgetAnalysisDetailOTO.setBudgetAnalysisCopyingPermissionLevel(aBudgetAnalysisCopyingPermissionLevel);
		aBudgetAnalysisDetailOTO.setBudgetAnalysisModificationPermissionLevel(aBudgetAnalysisModificationPermissionLevel);
		aBudgetAnalysisDetailOTO.setBudgetAnalysisDeletionPermissionLevel(aBudgetAnalysisDeletionPermissionLevel);

		return aBudgetAnalysisDetailOTO;
	}

	/**
	 * Fills {@link BCiBudgetAnalysisChartValueOTO}
	 *
	 * @param aBudgetAnalysisChartValueOTO TO to fill
	 * @param aLabel label
	 * @param aSourceValue value
	 * @param aTargetValue value
	 * @return filled TO
	 */
	public BCigdBudgetAnalysisChartValueOTO fillBudgetAnalysisChartValueOTO(
			BCigdBudgetAnalysisChartValueOTO aBudgetAnalysisChartValueOTO,
			String aLabel,
			BigDecimal aSourceValue,
			BigDecimal aTargetValue) {

		aBudgetAnalysisChartValueOTO.setLabel(aLabel);
		aBudgetAnalysisChartValueOTO.setSourceValue(aSourceValue);
		aBudgetAnalysisChartValueOTO.setTargetValue(aTargetValue);

		return aBudgetAnalysisChartValueOTO;
	}

	/**
	 * Fills {@link BCiBudgetAnalysisDataOTO}
	 *
	 * @param aBudgetAnalysisDataOTO TO to fill
	 * @param aType type
	 * @param aValueType value type
	 * @param aTargetType reference value type
	 * @param aTotalValue total value
	 * @param aValueList value list
	 * @return filled TO
	 */
	public BCigdBudgetAnalysisDataOTO fillBudgetAnalysisDataOTO(
			BCigdBudgetAnalysisDataOTO aBudgetAnalysisDataOTO,
			BCnBudgetAnalysisGroupingType aType,
			BCnBudgetAnalysisKpiType aValueType,
			BCnBudgetAnalysisTargetType aTargetType,
			BCiBudgetAnalysisChartValueOTO aTotalValue,
			List<BCiBudgetAnalysisChartValueOTO> aValueList) {

		aBudgetAnalysisDataOTO.setTargetType(aTargetType);
		aBudgetAnalysisDataOTO.setTotalValue(aTotalValue);
		aBudgetAnalysisDataOTO.setValueList(aValueList);

		return aBudgetAnalysisDataOTO;

	}

	/**
	 * Fills {@link BCiBudgetAnalysisMonetaryBasisTypeOTO}
	 *
	 * @param aBudgetAnalysisMonetaryBasisTypeOTO TO to fill
	 * @param aMonetaryBasisType monetary basis type
	 * @param aBudgetAnalysisType budget analysis type
	 * @param aBaselineBudgetFieldPermissionLevel baseline budget field permission level
	 * @param aPenetrationPercentageFieldPermissionLevel penetration percentage field permission
	 * @param aVolumeBasisVersionFieldPermissionLevel volume basis version field permission level
	 * @return Filled OTO
	 */
	public BCigdBudgetAnalysisMonetaryBasisTypeOTO fillBudgetAnalysisMonetaryBasisTypeOTO(
			BCigdBudgetAnalysisMonetaryBasisTypeOTO aBudgetAnalysisMonetaryBasisTypeOTO,
			BCnBudgetAnalysisMonetaryBasisType aMonetaryBasisType,
			BCnBudgetAnalysisType aBudgetAnalysisType,
			BCnPermissionLevel aBaselineBudgetFieldPermissionLevel,
			BCnPermissionLevel aPenetrationPercentageFieldPermissionLevel,
			BCnPermissionLevel aVolumeBasisVersionFieldPermissionLevel) {

		fillLocalizedEnumOTO(aBudgetAnalysisMonetaryBasisTypeOTO, aMonetaryBasisType);

		aBudgetAnalysisMonetaryBasisTypeOTO.setText(BCsLocalizator.getText(aMonetaryBasisType.getLocalizationKey(aBudgetAnalysisType)));
		aBudgetAnalysisMonetaryBasisTypeOTO.setBaselineBudgetFieldPermissionLevel(aBaselineBudgetFieldPermissionLevel);
		aBudgetAnalysisMonetaryBasisTypeOTO.setPenetrationPercentageFieldPermissionLevel(aPenetrationPercentageFieldPermissionLevel);
		aBudgetAnalysisMonetaryBasisTypeOTO.setVolumeBasisVersionFieldPermissionLevel(aVolumeBasisVersionFieldPermissionLevel);

		return aBudgetAnalysisMonetaryBasisTypeOTO;
	}

	/**
	 * Fills {@link BCiBudgetAnalysisGroupingTypeOTO}
	 *
	 * @param aBudgetAnalysisGroupingTypeOTO fill TO
	 * @param aGroupingType grouping type
	 * @param aCarModelFieldPermissionLevel car model field permission level
	 * @param aCustomerCategoryPermissionLevel customer category permission level
	 * @return Filled TO
	 */
	public BCigdBudgetAnalysisGroupingTypeOTO fillBudgetAnalysisGroupingTypeOTO(
			BCigdBudgetAnalysisGroupingTypeOTO aBudgetAnalysisGroupingTypeOTO,
			BCnBudgetAnalysisGroupingType aGroupingType,
			BCnPermissionLevel aCarModelFieldPermissionLevel,
			BCnPermissionLevel aCustomerCategoryPermissionLevel) {

		fillLocalizedEnumOTO(aBudgetAnalysisGroupingTypeOTO, aGroupingType);
		aBudgetAnalysisGroupingTypeOTO.setCarModelFieldPermissionLevel(aCarModelFieldPermissionLevel);
		aBudgetAnalysisGroupingTypeOTO.setCustomerCategoryPermissionLevel(aCustomerCategoryPermissionLevel);

		return aBudgetAnalysisGroupingTypeOTO;
	}

	/**
	 * Fills {@link BCiKeyValueOTO}
	 *
	 * @param aKeyValueOTO TO to fill
	 * @param aBaselineBudgetEO baseline budget
	 * @return filled OTO
	 */
	public BCigdKeyValueOTO<BCcDataId, String> fillBudgetBaselineKeyValueOTO(
			BCigdKeyValueOTO<BCcDataId, String> aKeyValueOTO,
			BCcBaselineBudgetEO aBaselineBudgetEO) {

		fillKeyValueOTO(
				aKeyValueOTO,
				aBaselineBudgetEO.getBaselineBudgetId(),
				aBaselineBudgetEO.getBaselineBudgetName() + " (" + aBaselineBudgetEO.getVersionNumber() + ")");

		return aKeyValueOTO;
	}

	/**
	 * Fills {@link BCiBudgetAnalysisVolumeBasisVersionOTO}
	 *
	 * @param aBudgetAnalysisVolumeBasisVersionOTO TO to fill
	 * @param aVolumeBasisVersionEO volume basis version EO
	 * @param aVolumeBasisVersionFiller filler
	 * @return Filled TO
	 */
	public BCigdBudgetAnalysisVolumeBasisVersionOTO fillBudgetAnalysisVolumeBasisVersionOTO(
			BCigdBudgetAnalysisVolumeBasisVersionOTO aBudgetAnalysisVolumeBasisVersionOTO,
			BCcPlanningInstrumentVersionEO aVolumeBasisVersionEO,
			Consumer<BCigdKeyValueOTO<BCcDataId, String>> aVolumeBasisVersionFiller) {

		String customerStructureName = aVolumeBasisVersionEO.getPlanningSheetCollection().stream()
				.map(BCcPlanningSheetEO::getCustomerCategoryStructure)
				.filter(Objects::nonNull).map(BCcCustomerCategoryStructureEO::getCustomerCategoryStructureName)
				.findAny()
				.orElse(null);

		aVolumeBasisVersionFiller.accept(aBudgetAnalysisVolumeBasisVersionOTO);

		String tooltip = aBudgetAnalysisVolumeBasisVersionOTO.getText();
		if (customerStructureName != null) {
			tooltip = BCsLocalizator.getText(
					BCrgSDBPBundle.FACADE_BUDGET_ANALYSIS_CUSTOMERSTRUCTUREINFO,
					aBudgetAnalysisVolumeBasisVersionOTO.getText(),
					customerStructureName);
			aBudgetAnalysisVolumeBasisVersionOTO.setText(aBudgetAnalysisVolumeBasisVersionOTO.getText() + " (" + customerStructureName + ")");
		}
		aBudgetAnalysisVolumeBasisVersionOTO.setCustomerCategoryStructureName(customerStructureName);
		aBudgetAnalysisVolumeBasisVersionOTO.setTooltip(tooltip);

		return aBudgetAnalysisVolumeBasisVersionOTO;
	}

	/**
	 * @param aBudgetAnalysisAvailablePromoteActionBrowseViewOTO OTO to fill
	 * @param aData data
	 * @param aTotalCount total count
	 * @return filled OTO
	 */
	public BCigdBudgetAnalysisAvailablePromoteActionBrowseViewOTO fillBudgetAnalysisAvailablePromoteActionBrowseViewOTO(
			BCigdBudgetAnalysisAvailablePromoteActionBrowseViewOTO aBudgetAnalysisAvailablePromoteActionBrowseViewOTO,
			List<BCiPromoteActionItemOTO> aData,
			Long aTotalCount) {

		aBudgetAnalysisAvailablePromoteActionBrowseViewOTO.setData(aData);
		aBudgetAnalysisAvailablePromoteActionBrowseViewOTO.setTotalCount(aTotalCount);

		return aBudgetAnalysisAvailablePromoteActionBrowseViewOTO;
	}
}
