package com.bcpraha.prj.sdbp.bl.facade.budget.baseline;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCcgdKeyValueOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdbp.bl.common.to.budget.baseline.BCiBaselineBudgetItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.common.BCcCommonTOHelper;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.baseline.BCcgdBaselineBudgetCarModelItemITO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.baseline.BCcgdBaselineBudgetCustomerCategoryItemITO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.baseline.BCcgdBaselineBudgetPlanDataITO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.baseline.BCiBaselineBudgetBrowseViewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.baseline.BCiBaselineBudgetCarModelItemITO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.baseline.BCiBaselineBudgetCarModelItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.baseline.BCiBaselineBudgetCustomerCategoryItemITO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.baseline.BCiBaselineBudgetCustomerCategoryItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.baseline.BCiBaselineBudgetDetailOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.baseline.BCiBaselineBudgetOverviewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.baseline.BCiBaselineBudgetPlanDataITO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.baseline.BCiBaselineBudgetPlanDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.baseline.BCiBaselineBudgetPlanTemplateReportDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.baseline.BCigdBaselineBudgetBrowseViewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.baseline.BCigdBaselineBudgetCarModelItemITO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.baseline.BCigdBaselineBudgetCarModelItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.baseline.BCigdBaselineBudgetCustomerCategoryItemITO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.baseline.BCigdBaselineBudgetCustomerCategoryItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.baseline.BCigdBaselineBudgetDetailOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.baseline.BCigdBaselineBudgetOverviewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.baseline.BCigdBaselineBudgetPlanDataITO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.baseline.BCigdBaselineBudgetPlanDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.baseline.BCigdBaselineBudgetPlanTemplateReportDataOTO;
import com.bcpraha.prj.sdbp.dal.eo.budget.baseline.BCcBaselineBudgetEO;
import com.bcpraha.prj.sdbp.dal.eo.budget.baseline.BCcBaselineBudgetItemEO;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcPlanningYearEO;
import com.bcpraha.prj.sdbp.dal.eo.resource.BCcDocumentEO;

/**
 * <p>
 * Title: {@link BCcBaselineBudgetTOHelper}
 * </p>
 * <p>
 * Description: Baseline budget TO helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 24.1.2021 17:33
 */
@Service
public class BCcBaselineBudgetTOHelper extends BCcCommonTOHelper {

	/**
	 * Fills {@link BCiBaselineBudgetBrowseViewOTO}
	 *
	 * @param aBaselineBudgetBrowseViewOTO OTO to fill
	 * @param aBaselineBudgetList data
	 * @param aTotalCount total count
	 * @param aBaselineBudgetCreationPermissionLevel creation permission level
	 * @param aBaselineBudgetListExportPermissionLevel export permission level
	 * @return filled OTO
	 */
	public BCigdBaselineBudgetBrowseViewOTO fillBaselineBudgetBrowseViewOTO(
			BCigdBaselineBudgetBrowseViewOTO aBaselineBudgetBrowseViewOTO,
			List<BCiBaselineBudgetItemOTO> aBaselineBudgetList,
			Long aTotalCount,
			BCnPermissionLevel aBaselineBudgetCreationPermissionLevel,
			BCnPermissionLevel aBaselineBudgetListExportPermissionLevel) {

		fillBaseDataList(aBaselineBudgetBrowseViewOTO, aBaselineBudgetList, aTotalCount);
		aBaselineBudgetBrowseViewOTO.setBaselineBudgetCreationPermissionLevel(aBaselineBudgetCreationPermissionLevel);
		aBaselineBudgetBrowseViewOTO.setBaselineBudgetExportListPermissionLevel(aBaselineBudgetListExportPermissionLevel);

		return aBaselineBudgetBrowseViewOTO;
	}

	/**
	 * Fills {@link BCiBaselineBudgetOverviewOTO}
	 *
	 * @param aBaselineBudgetOverviewOTO OTO to fill
	 * @param aTotalCount total count
	 * @param aFixedMarketingBudgetCount fixed marketing budget count
	 * @param aVariableMarketingBudgetCount variable marketing budget count
	 * @param aViewBaselineBudgetListPermissionLevel view baseline budget list permission level
	 * @return filled OTO
	 */
	public BCigdBaselineBudgetOverviewOTO fillBaselineBudgetOverviewOTO(
			BCigdBaselineBudgetOverviewOTO aBaselineBudgetOverviewOTO,
			Integer aTotalCount,
			Integer aFixedMarketingBudgetCount,
			Integer aVariableMarketingBudgetCount,
			BCnPermissionLevel aViewBaselineBudgetListPermissionLevel) {

		aBaselineBudgetOverviewOTO.setTotalCount(aTotalCount);
		aBaselineBudgetOverviewOTO.setFixedMarketingBudgetCount(aFixedMarketingBudgetCount);
		aBaselineBudgetOverviewOTO.setVariableMarketingBudgetCount(aVariableMarketingBudgetCount);
		aBaselineBudgetOverviewOTO.setViewBaselineBudgetListPermissionLevel(aViewBaselineBudgetListPermissionLevel);

		return aBaselineBudgetOverviewOTO;
	}

	/**
	 * Fills {@link BCiBaselineBudgetCarModelItemITO}
	 *
	 * @param aBaselineBudgetCarModelItemITO TO to fill
	 * @param aCarModelCode car model code
	 * @param aUpe upe
	 * @param aBudget budget
	 * @param aLeasingRate leasing rate
	 * @param aFinancingRate financing rate
	 * @param aServiceRate service rate
	 * @param aMaintenanceRate maintenance rate
	 * @return filled TO
	 */
	public BCigdBaselineBudgetCarModelItemITO fillBaselineBudgetCarModelItemITO(
			BCcgdBaselineBudgetCarModelItemITO aBaselineBudgetCarModelItemITO,
			String aCarModelCode,
			BigDecimal aUpe,
			BigDecimal aBudget,
			BigDecimal aLeasingRate,
			BigDecimal aFinancingRate,
			BigDecimal aServiceRate,
			BigDecimal aMaintenanceRate) {

		aBaselineBudgetCarModelItemITO.setCarModelCode(aCarModelCode);
		aBaselineBudgetCarModelItemITO.setUpe(aUpe);
		aBaselineBudgetCarModelItemITO.setBudget(aBudget);
		aBaselineBudgetCarModelItemITO.setLeasingRate(aLeasingRate);
		aBaselineBudgetCarModelItemITO.setFinancingRate(aFinancingRate);
		aBaselineBudgetCarModelItemITO.setServiceRate(aServiceRate);
		aBaselineBudgetCarModelItemITO.setMaintenanceRate(aMaintenanceRate);

		return aBaselineBudgetCarModelItemITO;
	}

	/**
	 * Fills {@link BCiBaselineBudgetCarModelItemOTO}
	 *
	 * @param aBaselineBudgetCarModelItemOTO OTO to fill
	 * @param aCarModelEO car model EO
	 * @param aBaselineBudgetItemEO baseline budget item EO
	 * @return filled OTO
	 */
	public BCigdBaselineBudgetCarModelItemOTO fillBaselineBudgetCarModelItemOTO(
			BCigdBaselineBudgetCarModelItemOTO aBaselineBudgetCarModelItemOTO,
			BCcCarModelEO aCarModelEO,
			BCcBaselineBudgetItemEO aBaselineBudgetItemEO) {

		aBaselineBudgetCarModelItemOTO.setCarModelName(aCarModelEO.getCarModelName());
		aBaselineBudgetCarModelItemOTO.setCarModelCode(aCarModelEO.getCarModelCode());
		aBaselineBudgetCarModelItemOTO.setCarBrand(aCarModelEO.getCarBrand());
		aBaselineBudgetCarModelItemOTO.setUpe(aBaselineBudgetItemEO == null ? null : aBaselineBudgetItemEO.getUpe());
		aBaselineBudgetCarModelItemOTO.setBudget(aBaselineBudgetItemEO == null ? null : aBaselineBudgetItemEO.getBudget());
		aBaselineBudgetCarModelItemOTO.setLeasingRate(aBaselineBudgetItemEO == null ? null : aBaselineBudgetItemEO.getLeasingRate());
		aBaselineBudgetCarModelItemOTO.setFinancingRate(aBaselineBudgetItemEO == null ? null : aBaselineBudgetItemEO.getFinancingRate());
		aBaselineBudgetCarModelItemOTO.setServiceRate(aBaselineBudgetItemEO == null ? null : aBaselineBudgetItemEO.getServiceRate());
		aBaselineBudgetCarModelItemOTO.setMaintenanceRate(aBaselineBudgetItemEO == null ? null : aBaselineBudgetItemEO.getMaintenanceRate());

		return aBaselineBudgetCarModelItemOTO;
	}

	/**
	 * Fills {@link BCiBaselineBudgetCustomerCategoryItemITO}
	 *
	 * @param aBaselineBudgetCustomerCategoryItemITO TO to fill
	 * @param aCustomerCategoryCode customer category code
	 * @param aCarModelItemList car model item list
	 * @return filled TO
	 */
	public BCigdBaselineBudgetCustomerCategoryItemITO fillBaselineBudgetCustomerCategoryItemITO(
			BCcgdBaselineBudgetCustomerCategoryItemITO aBaselineBudgetCustomerCategoryItemITO,
			String aCustomerCategoryCode,
			List<BCiBaselineBudgetCarModelItemITO> aCarModelItemList) {

		aBaselineBudgetCustomerCategoryItemITO.setCustomerCategoryCode(aCustomerCategoryCode);
		aBaselineBudgetCustomerCategoryItemITO.setCarModelItemList(aCarModelItemList);

		return aBaselineBudgetCustomerCategoryItemITO;
	}

	/**
	 * Fills {@link BCigdBaselineBudgetCustomerCategoryItemOTO}
	 *
	 * @param aBaselineBudgetCustomerCategoryItemOTO OTO to fill
	 * @param aCustomerCategoryName the customer category name
	 * @param aCustomerCategoryCode the customer category code
	 * @param aBaselineBudgetCarModelItemList baseline budget car model item list
	 * @return filled OTO
	 */
	public BCigdBaselineBudgetCustomerCategoryItemOTO fillBaselineBudgetCustomerCategoryItemOTO(
			BCigdBaselineBudgetCustomerCategoryItemOTO aBaselineBudgetCustomerCategoryItemOTO,
			String aCustomerCategoryName,
			String aCustomerCategoryCode,
			List<BCiBaselineBudgetCarModelItemOTO> aBaselineBudgetCarModelItemList) {

		aBaselineBudgetCustomerCategoryItemOTO.setCustomerCategoryName(aCustomerCategoryName);
		aBaselineBudgetCustomerCategoryItemOTO.setCustomerCategoryCode(aCustomerCategoryCode);
		aBaselineBudgetCustomerCategoryItemOTO.setCarModelItemList(aBaselineBudgetCarModelItemList);

		return aBaselineBudgetCustomerCategoryItemOTO;
	}

	/**
	 * Fills {@link BCiBaselineBudgetPlanDataITO}
	 *
	 * @param aBaselineBudgetPlanDataITO TO to fill
	 * @param aCustomerCategoryItemList customer category item list
	 * @return filled TO
	 */
	public BCigdBaselineBudgetPlanDataITO fillBaselineBudgetPlanDataITO(
			BCcgdBaselineBudgetPlanDataITO aBaselineBudgetPlanDataITO,
			List<BCiBaselineBudgetCustomerCategoryItemITO> aCustomerCategoryItemList) {

		aBaselineBudgetPlanDataITO.setCustomerCategoryItemList(aCustomerCategoryItemList);

		return aBaselineBudgetPlanDataITO;
	}

	/**
	 * Fills {@link BCiBaselineBudgetPlanDataOTO}
	 *
	 * @param aBaselineBudgetPlanDataOTO OTO to fill
	 * @param aBaselineBudgetCustomerCategoryItemList baseline budget customer category item list
	 * @return filled OTO
	 */
	public BCigdBaselineBudgetPlanDataOTO fillBaselineBudgetPlanDataOTO(
			BCigdBaselineBudgetPlanDataOTO aBaselineBudgetPlanDataOTO,
			List<BCiBaselineBudgetCustomerCategoryItemOTO> aBaselineBudgetCustomerCategoryItemList) {

		aBaselineBudgetPlanDataOTO.setCustomerCategoryItemList(aBaselineBudgetCustomerCategoryItemList);

		return aBaselineBudgetPlanDataOTO;
	}

	/**
	 * Fills {@link BCiBaselineBudgetPlanTemplateReportDataOTO}
	 *
	 * @param aBaselineBudgetPlanTemplateReportDataOTO OTO to fill
	 * @param aBaselineBudgetEO the source data
	 * @param aBaselineBudgetCustomerCategoryItemList baseline budget customer category item list
	 * @return filled OTO
	 */
	public BCigdBaselineBudgetPlanTemplateReportDataOTO fillBaselineBudgetPlanTemplateReportDataOTO(
			BCigdBaselineBudgetPlanTemplateReportDataOTO aBaselineBudgetPlanTemplateReportDataOTO,
			BCcBaselineBudgetEO aBaselineBudgetEO,
			List<BCiBaselineBudgetCustomerCategoryItemOTO> aBaselineBudgetCustomerCategoryItemList) {

		fillBaselineBudgetPlanDataOTO(aBaselineBudgetPlanTemplateReportDataOTO, aBaselineBudgetCustomerCategoryItemList);

		aBaselineBudgetPlanTemplateReportDataOTO.setBaselineBudgetName(aBaselineBudgetEO.getBaselineBudgetName());
		aBaselineBudgetPlanTemplateReportDataOTO.setVersionNumber(aBaselineBudgetEO.getVersionNumber());

		return aBaselineBudgetPlanTemplateReportDataOTO;
	}

	/**
	 * Fills {@link BCiBaselineBudgetDetailOTO}
	 *
	 * @param aBaselineBudgetDetailOTO OTO to fill
	 * @param aBaselineBudgetEO baseline budget document EO
	 * @param aBaselineBudgetPlanDataOTO plan data OTO
	 * @param aBaselineBudgetVersionCreationPermissionLevel version creation permission level
	 * @param aBaselineBudgetVersionCopyingPermissionLevel version copying permission level
	 * @param aBaselineBudgetModificationPermissionLevel modification permission level
	 * @param aBaselineBudgetDeletionPermissionLevel deletion permission level
	 * @param aBaselineBudgetPlanTemplateGenerationPermissionLevel template generation permission level
	 * @param aBaselineBudgetPlanningYearModificationPermissionLevel planning year modification permission level
	 * @param aBaselineBudgetCarBrandModificationPermissionLevel car brand modification permission level
	 * @param aBaselineBudgetNameModificationPermissionLevel name modification permission level
	 * @param aBaselineBudgetDescriptionModificationPermissionLevel description modification permission level
	 * @param aBaselineBudgetPlanDocumentModificationPermissionLevel plan document modification permission level
	 * @return filled OTO
	 */
	public BCigdBaselineBudgetDetailOTO fillBaselineBudgetDetailOTO(
			BCigdBaselineBudgetDetailOTO aBaselineBudgetDetailOTO,
			BCcBaselineBudgetEO aBaselineBudgetEO,
			BCiBaselineBudgetPlanDataOTO aBaselineBudgetPlanDataOTO,
			BCnPermissionLevel aBaselineBudgetVersionCreationPermissionLevel,
			BCnPermissionLevel aBaselineBudgetVersionCopyingPermissionLevel,
			BCnPermissionLevel aBaselineBudgetModificationPermissionLevel,
			BCnPermissionLevel aBaselineBudgetDeletionPermissionLevel,
			BCnPermissionLevel aBaselineBudgetPlanTemplateGenerationPermissionLevel,
			BCnPermissionLevel aBaselineBudgetPlanningYearModificationPermissionLevel,
			BCnPermissionLevel aBaselineBudgetCarBrandModificationPermissionLevel,
			BCnPermissionLevel aBaselineBudgetNameModificationPermissionLevel,
			BCnPermissionLevel aBaselineBudgetDescriptionModificationPermissionLevel,
			BCnPermissionLevel aBaselineBudgetPlanDocumentModificationPermissionLevel) {

		BCcPlanningYearEO planningYearEO = aBaselineBudgetEO.getPlanningYear();
		BCiKeyValueOTO<BCcDataId, Integer> planningYearOTO = fillKeyValueOTO(
				new BCcgdKeyValueOTO<>(),
				planningYearEO.getPlanningYearId(),
				planningYearEO.getYear());

		BCiKeyValueOTO<BCcDataId, String> baselineBudgetPlanDocumentOTO = createDocumentDescriptionOTO(aBaselineBudgetEO.getDocument());

		aBaselineBudgetDetailOTO.setBaselineBudgetId(aBaselineBudgetEO.getBaselineBudgetId());
		aBaselineBudgetDetailOTO.setPlanningYear(planningYearOTO);
		aBaselineBudgetDetailOTO.setCarBrand(aBaselineBudgetEO.getCarBrand());
		aBaselineBudgetDetailOTO.setBaselineBudgetName(aBaselineBudgetEO.getBaselineBudgetName());
		aBaselineBudgetDetailOTO.setVersionNumber(aBaselineBudgetEO.getVersionNumber());
		aBaselineBudgetDetailOTO.setDescription(aBaselineBudgetEO.getDescription());
		aBaselineBudgetDetailOTO.setBaselineBudgetPlanDocument(baselineBudgetPlanDocumentOTO);
		aBaselineBudgetDetailOTO.setBaselineBudgetPlanData(aBaselineBudgetPlanDataOTO);

		aBaselineBudgetDetailOTO.setCreatedByUserName(resolveDisplayName(aBaselineBudgetEO.getCreatedBy()));
		aBaselineBudgetDetailOTO.setCreatedAt(aBaselineBudgetEO.getCreatedAt());
		aBaselineBudgetDetailOTO.setChangedByUserName(resolveDisplayName(aBaselineBudgetEO.getChangedBy()));
		aBaselineBudgetDetailOTO.setChangedAt(aBaselineBudgetEO.getChangedAt());

		aBaselineBudgetDetailOTO.setChangeTimestamp(aBaselineBudgetEO.getChangeTimestamp());

		fillBaselineBudgetDetailOTOPermissions(
				aBaselineBudgetDetailOTO,
				aBaselineBudgetVersionCreationPermissionLevel,
				aBaselineBudgetVersionCopyingPermissionLevel,
				aBaselineBudgetModificationPermissionLevel,
				aBaselineBudgetDeletionPermissionLevel,
				aBaselineBudgetPlanTemplateGenerationPermissionLevel,
				aBaselineBudgetPlanningYearModificationPermissionLevel,
				aBaselineBudgetCarBrandModificationPermissionLevel,
				aBaselineBudgetNameModificationPermissionLevel,
				aBaselineBudgetDescriptionModificationPermissionLevel,
				aBaselineBudgetPlanDocumentModificationPermissionLevel);

		return aBaselineBudgetDetailOTO;
	}

	/**
	 * Fills {@link BCiBaselineBudgetDetailOTO}
	 *
	 * @param aBaselineBudgetDetailOTO TO to fill
	 * @param aSourceBaselineBudgetEO source baseline budget EO
	 * @param aVersionNumber version number
	 * @param aBaselineBudgetPlanDocumentEO the baseline budget document EO
	 * @param aBaselineBudgetPlanDataOTO baseline budget plan data OTO
	 * @param aBaselineBudgetVersionCreationPermissionLevel Permission level
	 * @param aBaselineBudgetVersionCopyingPermissionLevel Permission level
	 * @param aBaselineBudgetModificationPermissionLevel Permission level
	 * @param aBaselineBudgetDeletionPermissionLevel Permission level
	 * @param aBaselineBudgetPlanTemplateGenerationPermissionLevel Permission level
	 * @param aBaselineBudgetPlanningYearModificationPermissionLevel Permission level
	 * @param aBaselineBudgetCarBrandModificationPermissionLevel Permission level
	 * @param aBaselineBudgetNameModificationPermissionLevel Permission level
	 * @param aBaselineBudgetDescriptionModificationPermissionLevel Permission level
	 * @param aBaselineBudgetPlanDocumentModificationPermissionLevel Permission level
	 * @return Filled TO
	 */
	public BCigdBaselineBudgetDetailOTO fillBaselineBudgetDetailOTOForNewBaselineBudget(
			BCigdBaselineBudgetDetailOTO aBaselineBudgetDetailOTO,
			BCcBaselineBudgetEO aSourceBaselineBudgetEO,
			int aVersionNumber,
			BCcDocumentEO aBaselineBudgetPlanDocumentEO,
			BCiBaselineBudgetPlanDataOTO aBaselineBudgetPlanDataOTO,
			BCnPermissionLevel aBaselineBudgetVersionCreationPermissionLevel,
			BCnPermissionLevel aBaselineBudgetVersionCopyingPermissionLevel,
			BCnPermissionLevel aBaselineBudgetModificationPermissionLevel,
			BCnPermissionLevel aBaselineBudgetDeletionPermissionLevel,
			BCnPermissionLevel aBaselineBudgetPlanTemplateGenerationPermissionLevel,
			BCnPermissionLevel aBaselineBudgetPlanningYearModificationPermissionLevel,
			BCnPermissionLevel aBaselineBudgetCarBrandModificationPermissionLevel,
			BCnPermissionLevel aBaselineBudgetNameModificationPermissionLevel,
			BCnPermissionLevel aBaselineBudgetDescriptionModificationPermissionLevel,
			BCnPermissionLevel aBaselineBudgetPlanDocumentModificationPermissionLevel) {

		BCiKeyValueOTO<BCcDataId, String> baselineBudgetPlanDocumentOTO = createDocumentDescriptionOTO(aBaselineBudgetPlanDocumentEO);

		aBaselineBudgetDetailOTO.setBaselineBudgetId(null);

		if (aSourceBaselineBudgetEO != null) {
			BCcPlanningYearEO planningYearEO = aSourceBaselineBudgetEO.getPlanningYear();
			aBaselineBudgetDetailOTO.setPlanningYear(fillKeyValueOTO(
					new BCcgdKeyValueOTO<>(),
					planningYearEO.getPlanningYearId(),
					planningYearEO.getYear()));
			aBaselineBudgetDetailOTO.setCarBrand(aSourceBaselineBudgetEO.getCarBrand());
			aBaselineBudgetDetailOTO.setBaselineBudgetName(aSourceBaselineBudgetEO.getBaselineBudgetName());
			aBaselineBudgetDetailOTO.setDescription(aSourceBaselineBudgetEO.getDescription());
		}
		else {
			aBaselineBudgetDetailOTO.setPlanningYear(null);
			aBaselineBudgetDetailOTO.setCarBrand(null);
			aBaselineBudgetDetailOTO.setBaselineBudgetName(null);
			aBaselineBudgetDetailOTO.setDescription(null);
		}

		aBaselineBudgetDetailOTO.setVersionNumber(aVersionNumber);
		aBaselineBudgetDetailOTO.setBaselineBudgetPlanDocument(baselineBudgetPlanDocumentOTO);
		aBaselineBudgetDetailOTO.setBaselineBudgetPlanData(aBaselineBudgetPlanDataOTO);

		aBaselineBudgetDetailOTO.setCreatedByUserName(null);
		aBaselineBudgetDetailOTO.setCreatedAt(null);
		aBaselineBudgetDetailOTO.setChangedByUserName(null);
		aBaselineBudgetDetailOTO.setChangedAt(null);

		aBaselineBudgetDetailOTO.setChangeTimestamp(null);

		fillBaselineBudgetDetailOTOPermissions(
				aBaselineBudgetDetailOTO,
				aBaselineBudgetVersionCreationPermissionLevel,
				aBaselineBudgetVersionCopyingPermissionLevel,
				aBaselineBudgetModificationPermissionLevel,
				aBaselineBudgetDeletionPermissionLevel,
				aBaselineBudgetPlanTemplateGenerationPermissionLevel,
				aBaselineBudgetPlanningYearModificationPermissionLevel,
				aBaselineBudgetCarBrandModificationPermissionLevel,
				aBaselineBudgetNameModificationPermissionLevel,
				aBaselineBudgetDescriptionModificationPermissionLevel,
				aBaselineBudgetPlanDocumentModificationPermissionLevel);

		return aBaselineBudgetDetailOTO;
	}

	private void fillBaselineBudgetDetailOTOPermissions(
			BCigdBaselineBudgetDetailOTO aBaselineBudgetDetailOTO,
			BCnPermissionLevel aBaselineBudgetVersionCreationPermissionLevel,
			BCnPermissionLevel aBaselineBudgetVersionCopyingPermissionLevel,
			BCnPermissionLevel aBaselineBudgetModificationPermissionLevel,
			BCnPermissionLevel aBaselineBudgetDeletionPermissionLevel,
			BCnPermissionLevel aBaselineBudgetPlanTemplateGenerationPermissionLevel,
			BCnPermissionLevel aBaselineBudgetPlanningYearModificationPermissionLevel,
			BCnPermissionLevel aBaselineBudgetCarBrandModificationPermissionLevel,
			BCnPermissionLevel aBaselineBudgetNameModificationPermissionLevel,
			BCnPermissionLevel aBaselineBudgetDescriptionModificationPermissionLevel,
			BCnPermissionLevel aBaselineBudgetPlanDocumentModificationPermissionLevel) {

		aBaselineBudgetDetailOTO.setBaselineBudgetVersionCreationPermissionLevel(aBaselineBudgetVersionCreationPermissionLevel);
		aBaselineBudgetDetailOTO.setBaselineBudgetVersionCopyingPermissionLevel(aBaselineBudgetVersionCopyingPermissionLevel);
		aBaselineBudgetDetailOTO.setBaselineBudgetModificationPermissionLevel(aBaselineBudgetModificationPermissionLevel);
		aBaselineBudgetDetailOTO.setBaselineBudgetDeletionPermissionLevel(aBaselineBudgetDeletionPermissionLevel);
		aBaselineBudgetDetailOTO.setBaselineBudgetPlanTemplateGenerationPermissionLevel(aBaselineBudgetPlanTemplateGenerationPermissionLevel);

		aBaselineBudgetDetailOTO.setBaselineBudgetPlanningYearModificationPermissionLevel(aBaselineBudgetPlanningYearModificationPermissionLevel);
		aBaselineBudgetDetailOTO.setBaselineBudgetCarBrandModificationPermissionLevel(aBaselineBudgetCarBrandModificationPermissionLevel);
		aBaselineBudgetDetailOTO.setBaselineBudgetNameModificationPermissionLevel(aBaselineBudgetNameModificationPermissionLevel);
		aBaselineBudgetDetailOTO.setBaselineBudgetDescriptionModificationPermissionLevel(aBaselineBudgetDescriptionModificationPermissionLevel);
		aBaselineBudgetDetailOTO.setBaselineBudgetPlanDocumentModificationPermissionLevel(aBaselineBudgetPlanDocumentModificationPermissionLevel);

	}

}
