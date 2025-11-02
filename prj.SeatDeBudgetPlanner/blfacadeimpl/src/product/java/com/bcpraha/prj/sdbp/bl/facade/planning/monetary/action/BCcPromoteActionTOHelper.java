package com.bcpraha.prj.sdbp.bl.facade.planning.monetary.action;

import java.math.BigDecimal;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCcgdKeyValueOTO;
import com.bcpraha.common.common.BCiFieldDescriptorOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.BCigdKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdbp.bl.common.car.BCnCarBrand;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnDataSourceType;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionCarBrand;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionSalesType;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionSectionDocumentType;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionSectionState;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionVersionState;
import com.bcpraha.prj.sdbp.bl.common.to.planning.monetary.action.BCiPromoteActionItemOTO;
import com.bcpraha.prj.sdbp.bl.common.to.planning.monetary.action.BCiPromoteActionVersionItemOTO;
import com.bcpraha.prj.sdbp.bl.common.to.planning.monetary.action.BCiTocTextBlockItemOTO;
import com.bcpraha.prj.sdbp.bl.core.planning.monetary.action.BCiPromoteActionPlannedData;
import com.bcpraha.prj.sdbp.bl.facade.common.BCcCommonTOHelper;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCiAvailableCarModelItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCiAvailableCustomerCategoryItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCiAvailableVolumeBasisVersionOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCiChangedPromoteActionDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCiNewPromoteActionVersionBaseDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCiPromoteActionBaseDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCiPromoteActionBrowseViewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCiPromoteActionConditionOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCiPromoteActionDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCiPromoteActionDetailOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCiPromoteActionTypeGroupItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCiPromoteActionTypeItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCiPromoteActionVersionBaseDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCiPromoteActionVersionBrowseViewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCiPromoteActionVersionInfoItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCiPromoteActionVersionOverviewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCiPublishedPromoteActionOverviewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCigdAvailableCarModelItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCigdAvailableCustomerCategoryItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCigdAvailableVolumeBasisVersionOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCigdChangedPromoteActionDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCigdExternalActionKeyValueOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCigdNewPromoteActionVersionBaseDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCigdPromoteActionBaseDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCigdPromoteActionBrowseViewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCigdPromoteActionConditionOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCigdPromoteActionDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCigdPromoteActionDetailOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCigdPromoteActionTypeGroupItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCigdPromoteActionTypeItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCigdPromoteActionVersionBaseDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCigdPromoteActionVersionBrowseViewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCigdPromoteActionVersionInfoItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCigdPromoteActionVersionModificationResultOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCigdPromoteActionVersionOverviewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCigdPublishedPromoteActionOverviewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.plan.BCiPromoteActionApprovalItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.plan.BCiPromoteActionBudgetPlanCarBrandDataItemITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.plan.BCiPromoteActionBudgetPlanCarModelDataItemITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.plan.BCiPromoteActionBudgetPlanCustomerCategoryDataItemITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.plan.BCiPromoteActionBudgetPlanDataITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.plan.BCiPromoteActionPlanDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.plan.BCiPromoteActionPlanModificationResultOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.plan.BCigdPromoteActionApprovalItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.plan.BCigdPromoteActionBudgetPlanCarBrandDataItemITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.plan.BCigdPromoteActionBudgetPlanCarModelDataItemITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.plan.BCigdPromoteActionBudgetPlanCustomerCategoryDataItemITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.plan.BCigdPromoteActionBudgetPlanDataITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.plan.BCigdPromoteActionPlanDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.plan.BCigdPromoteActionPlanModificationResultOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.report.BCiPromoteActionBudgetPlanCarBrandTemplateReportItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.report.BCiPromoteActionBudgetPlanCarModelTemplateReportItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.report.BCiPromoteActionBudgetPlanCustomerCategoryTemplateReportItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.report.BCiPromoteActionBudgetPlanTemplateReportDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.report.BCiPromoteActionTocDocumentReportDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.report.BCiPromoteActionTocDocumentReportItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.report.BCigdPromoteActionBudgetPlanCarBrandTemplateReportItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.report.BCigdPromoteActionBudgetPlanCarModelTemplateReportItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.report.BCigdPromoteActionBudgetPlanCustomerCategoryTemplateReportItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.report.BCigdPromoteActionBudgetPlanTemplateReportDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.report.BCigdPromoteActionTocDocumentReportDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.report.BCigdPromoteActionTocDocumentReportItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.toc.BCiPromoteActionAvailableTocTextBlockBrowseViewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.toc.BCiPromoteActionTocDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.toc.BCiPromoteActionTocTextBlockItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.toc.BCigdPromoteActionAvailableTocTextBlockBrowseViewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.toc.BCigdPromoteActionTocDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.toc.BCigdPromoteActionTocTextBlockItemOTO;
import com.bcpraha.prj.sdbp.dal.eo.budget.baseline.BCcBaselineBudgetEO;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcExternalNadinActionDefinitionEO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcEffectiveCustomerCategoryStructureEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcPlanningInstrumentVersionEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcPlanningYearEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionExternalActionEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionSectionApprovalEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionSectionDocumentEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionSectionEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionTypeEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionTypeGroupEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionVersionEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcTocTextBlockEO;
import com.bcpraha.prj.sdbp.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCcPromoteActionTOHelper}
 * </p>
 * <p>
 * Description: Promote Action TO Helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 19.07.2019 15:40
 */
@Service
public class BCcPromoteActionTOHelper extends BCcCommonTOHelper {

	/**
	 * Fills {@link BCiPromoteActionBrowseViewOTO}
	 *
	 * @param aPromoteActionBrowseViewOTO TO to fill
	 * @param aPromoteActionItemList promote action item list
	 * @param aPromoteActionItemCount promote action item count
	 * @param aPromoteActionCreationPermissionLevel promote action creation permission level
	 * @param aPromoteActionCopyingPermissionLevel promote action copying permission level
	 * @param aPromoteActionExportListPermissionLevel promote action export list permission level
	 * @return the filled TO
	 */
	public BCigdPromoteActionBrowseViewOTO fillPromoteActionBrowseViewOTO(
			BCigdPromoteActionBrowseViewOTO aPromoteActionBrowseViewOTO,
			List<BCiPromoteActionItemOTO> aPromoteActionItemList,
			Long aPromoteActionItemCount,
			BCnPermissionLevel aPromoteActionCreationPermissionLevel,
			BCnPermissionLevel aPromoteActionCopyingPermissionLevel,
			BCnPermissionLevel aPromoteActionExportListPermissionLevel) {

		fillBaseDataList(aPromoteActionBrowseViewOTO, aPromoteActionItemList, aPromoteActionItemCount);

		aPromoteActionBrowseViewOTO.setPromoteActionCreationPermissionLevel(aPromoteActionCreationPermissionLevel);
		aPromoteActionBrowseViewOTO.setPromoteActionCopyingPermissionLevel(aPromoteActionCopyingPermissionLevel);
		aPromoteActionBrowseViewOTO.setPromoteActionExportListPermissionLevel(aPromoteActionExportListPermissionLevel);

		return aPromoteActionBrowseViewOTO;
	}

	/**
	 * Fills {@link BCiPublishedPromoteActionOverviewOTO}
	 *
	 * @param aPublishedPromoteActionOverviewOTO TO to fill
	 * @param aPublishedSince published since
	 * @param aPublishedUntil published until
	 * @param aPromoteActionCount promote action count
	 * @param aViewPromoteActionListPermissionLevel permission level
	 * @return the filled TO
	 */
	public BCigdPublishedPromoteActionOverviewOTO fillPublishedPromoteActionOverviewOTO(
			BCigdPublishedPromoteActionOverviewOTO aPublishedPromoteActionOverviewOTO,
			Date aPublishedSince,
			Date aPublishedUntil,
			Integer aPromoteActionCount,
			BCnPermissionLevel aViewPromoteActionListPermissionLevel) {

		aPublishedPromoteActionOverviewOTO.setPublishedSince(aPublishedSince);
		aPublishedPromoteActionOverviewOTO.setPublishedUntil(aPublishedUntil);
		aPublishedPromoteActionOverviewOTO.setPromoteActionCount(aPromoteActionCount);
		aPublishedPromoteActionOverviewOTO.setViewPromoteActionListPermissionLevel(aViewPromoteActionListPermissionLevel);

		return aPublishedPromoteActionOverviewOTO;
	}

	/**
	 * Fills {@link BCiPromoteActionVersionBrowseViewOTO}
	 *
	 * @param aPromoteActionVersionBrowseViewOTO TO to fill
	 * @param aPromoteActionVersionItemList promote action version item list
	 * @param aPromoteActionVersionItemCount promote action version item count
	 * @param aPromoteActionVersionExportListPermissionLevel promote action version export list permission level
	 * @return the filled TO
	 */
	public BCigdPromoteActionVersionBrowseViewOTO fillPromoteActionPlanningVersionBrowseViewOTO(
			BCigdPromoteActionVersionBrowseViewOTO aPromoteActionVersionBrowseViewOTO,
			List<BCiPromoteActionVersionItemOTO> aPromoteActionVersionItemList,
			Long aPromoteActionVersionItemCount,
			BCnPermissionLevel aPromoteActionVersionExportListPermissionLevel) {

		fillBaseDataList(
				aPromoteActionVersionBrowseViewOTO,
				aPromoteActionVersionItemList,
				aPromoteActionVersionItemCount);

		aPromoteActionVersionBrowseViewOTO.setPromoteActionVersionExportListPermissionLevel(
				aPromoteActionVersionExportListPermissionLevel);

		return aPromoteActionVersionBrowseViewOTO;
	}

	/**
	 * Fills {@link BCiPromoteActionVersionOverviewOTO}
	 *
	 * @param aPromoteActionApprovalOverviewOTO OTO to fill
	 * @param aBudgetPendingApprovalCount pending budget approval count
	 * @param aTocPendingApprovalCount pending toc approval count
	 * @param aBudgetPendingApprovalTotalCount pending budget approval total count
	 * @param aTocPendingApprovalTotalCount pending toc approval total count
	 * @param aViewPromoteActionVersionListPermissionLevel permission level
	 * @return filled OTO
	 */
	public BCigdPromoteActionVersionOverviewOTO fillPromoteActionVersionOverviewOTO(
			BCigdPromoteActionVersionOverviewOTO aPromoteActionApprovalOverviewOTO,
			Integer aBudgetPendingApprovalCount,
			Integer aTocPendingApprovalCount,
			Integer aBudgetPendingApprovalTotalCount,
			Integer aTocPendingApprovalTotalCount,
			BCnPermissionLevel aViewPromoteActionVersionListPermissionLevel) {

		aPromoteActionApprovalOverviewOTO.setBudgetPendingApprovalCount(aBudgetPendingApprovalCount);
		aPromoteActionApprovalOverviewOTO.setTocPendingApprovalCount(aTocPendingApprovalCount);
		aPromoteActionApprovalOverviewOTO.setBudgetPendingApprovalTotalCount(aBudgetPendingApprovalTotalCount);
		aPromoteActionApprovalOverviewOTO.setTocPendingApprovalTotalCount(aTocPendingApprovalTotalCount);
		aPromoteActionApprovalOverviewOTO.setViewPromoteActionVersionListPermissionLevel(aViewPromoteActionVersionListPermissionLevel);

		return aPromoteActionApprovalOverviewOTO;
	}

	/**
	 * Fills {@link BCiPromoteActionVersionInfoItemOTO}
	 *
	 * @param aPromoteActionVersionInfoItemOTO OTO to fill
	 * @param aPromoteActionVersionEO promote action version
	 * @param aIsSelected is selected
	 * @param aPromoteActionPlannedData promote action planned data resolver
	 * @return the filled TO
	 */
	public BCigdPromoteActionVersionInfoItemOTO fillPromoteActionVersionInfoItemOTO(
			BCigdPromoteActionVersionInfoItemOTO aPromoteActionVersionInfoItemOTO,
			BCcPromoteActionVersionEO aPromoteActionVersionEO,
			boolean aIsSelected,
			BCiPromoteActionPlannedData aPromoteActionPlannedData) {

		BCcUserEO changedByUserEO = aPromoteActionVersionEO.getStateChangedBy();

		aPromoteActionVersionInfoItemOTO.setPromoteActionVersionId(aPromoteActionVersionEO.getPromoteActionVersionId());
		aPromoteActionVersionInfoItemOTO.setSelected(aIsSelected);
		aPromoteActionVersionInfoItemOTO.setVersionNumber(aPromoteActionVersionEO.getVersionNumber());
		aPromoteActionVersionInfoItemOTO.setPromoteActionVersionState(aPromoteActionVersionEO.getPromoteActionVersionState());
		aPromoteActionVersionInfoItemOTO.setChangedByUserName(resolveDisplayName(changedByUserEO));
		aPromoteActionVersionInfoItemOTO.setChangeAt(aPromoteActionVersionEO.getStateChangedAt());
		aPromoteActionVersionInfoItemOTO.setPublishedSince(aPromoteActionVersionEO.getPublishedAt());
		aPromoteActionVersionInfoItemOTO.setPublishedUntil(resolvePromoteActionVersionPublishedUntil(aPromoteActionVersionEO));

		aPromoteActionVersionInfoItemOTO.setPlannedVolumeValue(aPromoteActionPlannedData.getPlannedVolumeValue());
		aPromoteActionVersionInfoItemOTO.setPlannedBudget(aPromoteActionPlannedData.getPlannedBudget());
		aPromoteActionVersionInfoItemOTO.setPlannedBudgetPerCar(aPromoteActionPlannedData.getPlannedBudgetPerCar());

		return aPromoteActionVersionInfoItemOTO;
	}

	private Date resolvePromoteActionVersionPublishedUntil(BCcPromoteActionVersionEO aPromoteActionVersionEO) {
		if (BCnPromoteActionVersionState.PREVIOUSLY_PUBLISHED.equals(aPromoteActionVersionEO.getPromoteActionVersionState())) {
			return aPromoteActionVersionEO.getStateChangedAt();
		}
		return null;
	}

	/**
	 * Fills {@link BCiPromoteActionVersionInfoItemOTO}
	 *
	 * @param aPromoteActionVersionInfoItemOTO OTO to fill
	 * @param aCurrentUser current user
	 * @param aPromoteActionEO promote action ec
	 * @param aChangedAt changing date
	 * @return the filled TO
	 */
	public BCigdPromoteActionVersionInfoItemOTO fillPromoteActionVersionInfoItemOTOForNewVersion(
			BCigdPromoteActionVersionInfoItemOTO aPromoteActionVersionInfoItemOTO,
			BCcUserEO aCurrentUser,
			BCcPromoteActionEO aPromoteActionEO,
			Date aChangedAt) {

		int versionNumber = 0;
		if (aPromoteActionEO != null) {
			versionNumber = aPromoteActionEO.getPromoteActionVersionCollection().stream()
					.mapToInt(BCcPromoteActionVersionEO::getVersionNumber)
					.max()
					.orElse(0);
		}
		versionNumber++;

		aPromoteActionVersionInfoItemOTO.setPromoteActionVersionId(null);
		aPromoteActionVersionInfoItemOTO.setSelected(true);
		aPromoteActionVersionInfoItemOTO.setVersionNumber(versionNumber);
		aPromoteActionVersionInfoItemOTO.setPromoteActionVersionState(BCnPromoteActionVersionState.NOT_PUBLISHED);
		aPromoteActionVersionInfoItemOTO.setChangedByUserName(resolveDisplayName(aCurrentUser));
		aPromoteActionVersionInfoItemOTO.setChangeAt(aChangedAt);
		aPromoteActionVersionInfoItemOTO.setPublishedSince(null);
		aPromoteActionVersionInfoItemOTO.setPublishedUntil(null);

		aPromoteActionVersionInfoItemOTO.setPlannedVolumeValue(null);
		aPromoteActionVersionInfoItemOTO.setPlannedBudget(null);
		aPromoteActionVersionInfoItemOTO.setPlannedBudgetPerCar(null);

		return aPromoteActionVersionInfoItemOTO;
	}

	/**
	 * Fills {@link BCiPromoteActionDetailOTO}
	 *
	 * @param aPromoteActionDetailOTO OTO to fill
	 * @param aPromoteActionEO promote action
	 * @param aSelectedPromoteActionVersionEO selected promote action version EO
	 * @param aPromoteActionVersionInfoItemList promote action version info item list
	 * @param aPromoteActionDeletionPermissionLevel promote action deletion permission level
	 * @param aViewPromoteActionDataPermissionLevel view promote action base data permission level
	 * @param aViewPromoteActionPlanDataPermissionLevel view promote action plan data permission level
	 * @param aViewPromoteActionTocDataPermissionLevel permission
	 * @param aViewExternalIncentiveActionListPermissionLevel view external incentive action list permission level
	 * @param aViewExternalBankActionListPermissionLevel view external bank action permission level
	 * @param aViewPromoteActionStatisticsDataPermissionLevel view promote action statistics data permission level
	 * @param aViewPromoteActionDocumentListPermissionLevel view promote action document list permission level
	 * @return the filled TO
	 */
	public BCigdPromoteActionDetailOTO fillPromoteActionDetailOTO(
			BCigdPromoteActionDetailOTO aPromoteActionDetailOTO,
			BCcPromoteActionEO aPromoteActionEO,
			BCcPromoteActionVersionEO aSelectedPromoteActionVersionEO,
			List<BCiPromoteActionVersionInfoItemOTO> aPromoteActionVersionInfoItemList,
			BCnPermissionLevel aPromoteActionDeletionPermissionLevel,
			BCnPermissionLevel aViewPromoteActionDataPermissionLevel,
			BCnPermissionLevel aViewPromoteActionPlanDataPermissionLevel,
			BCnPermissionLevel aViewPromoteActionTocDataPermissionLevel,
			BCnPermissionLevel aViewExternalIncentiveActionListPermissionLevel,
			BCnPermissionLevel aViewExternalBankActionListPermissionLevel,
			BCnPermissionLevel aViewPromoteActionStatisticsDataPermissionLevel,
			BCnPermissionLevel aViewPromoteActionDocumentListPermissionLevel) {

		BCcPromoteActionTypeEO promoteActionTypeEO = aPromoteActionEO.getPromoteActionType();
		BCcPromoteActionTypeGroupEO promoteActionTypeGroupEO = promoteActionTypeEO.getPromoteActionTypeGroup();

		aPromoteActionDetailOTO.setPromoteActionId(aPromoteActionEO.getPromoteActionId());
		aPromoteActionDetailOTO.setPromoteActionCode(aPromoteActionEO.getPromoteActionCode());
		aPromoteActionDetailOTO.setPromoteActionName(aPromoteActionEO.getPromoteActionName());
		aPromoteActionDetailOTO.setPromoteActionTypeName(promoteActionTypeEO.getPromoteActionTypeName());
		aPromoteActionDetailOTO.setPromoteActionTypeGroupName(promoteActionTypeGroupEO.getPromoteActionTypeGroupName());
		aPromoteActionDetailOTO.setDataSourceType(aPromoteActionEO.getDataSourceType());
		aPromoteActionDetailOTO.setSalesType(aPromoteActionEO.getSalesType());
		aPromoteActionDetailOTO.setPlanningYear(aPromoteActionEO.getPlanningYear().getYear());

		aPromoteActionDetailOTO.setSelectedPromoteActionVersionId(aSelectedPromoteActionVersionEO.getPromoteActionVersionId());
		aPromoteActionDetailOTO.setPromoteActionVersionInfoList(aPromoteActionVersionInfoItemList);

		aPromoteActionDetailOTO.setChangeTimestamp(aPromoteActionEO.getChangeTimestamp());

		aPromoteActionDetailOTO.setPromoteActionDeletionPermissionLevel(aPromoteActionDeletionPermissionLevel);

		aPromoteActionDetailOTO.setViewPromoteActionDataPermissionLevel(aViewPromoteActionDataPermissionLevel);
		aPromoteActionDetailOTO.setViewPromoteActionPlanDataPermissionLevel(aViewPromoteActionPlanDataPermissionLevel);
		aPromoteActionDetailOTO.setViewPromoteActionPlanTocDataPermissionLevel(aViewPromoteActionTocDataPermissionLevel);
		aPromoteActionDetailOTO.setViewExternalIncentiveActionListPermissionLevel(aViewExternalIncentiveActionListPermissionLevel);
		aPromoteActionDetailOTO.setViewExternalBankActionListPermissionLevel(aViewExternalBankActionListPermissionLevel);
		aPromoteActionDetailOTO.setViewPromoteActionStatisticsDataPermissionLevel(aViewPromoteActionStatisticsDataPermissionLevel);
		aPromoteActionDetailOTO.setViewPromoteActionDocumentListPermissionLevel(aViewPromoteActionDocumentListPermissionLevel);

		return aPromoteActionDetailOTO;
	}

	/**
	 * Fills {@link BCiPromoteActionDetailOTO}
	 *
	 * @param aPromoteActionDetailOTO OTO to fill
	 * @param aSourcePromoteActionEO promote action EO or null
	 * @param aPromoteActionVersionInfoItemList promote action version info item list
	 * @param aPromoteActionDeletionPermissionLevel promote action deletion permission level
	 * @param aViewPromoteActionDataPermissionLevel view promote action data permission level
	 * @param aViewPromoteActionPlanVersionDataPermissionLevel view promote action plan version data permission level
	 * @param aViewPromoteActionTocDataPermissionLevel permision level
	 * @param aViewExternalBankActionListPermissionLevel view external bank action list permission level
	 * @param aViewExternalIncentiveActionListPermissionLevel view external incentive action list permission level
	 * @param aViewPromoteActionStatisticsDataPermissionLevel view promote action statistics data permission level
	 * @param aViewPromoteActionDocumentListPermissionLevel view promote action document list permission level
	 * @return the filled TO
	 */
	public BCigdPromoteActionDetailOTO fillPromoteActionDetailOTOForNewPromoteAction(
			BCigdPromoteActionDetailOTO aPromoteActionDetailOTO,
			BCcPromoteActionEO aSourcePromoteActionEO,
			List<BCiPromoteActionVersionInfoItemOTO> aPromoteActionVersionInfoItemList,
			BCnPermissionLevel aPromoteActionDeletionPermissionLevel,
			BCnPermissionLevel aViewPromoteActionDataPermissionLevel,
			BCnPermissionLevel aViewPromoteActionPlanVersionDataPermissionLevel,
			BCnPermissionLevel aViewPromoteActionTocDataPermissionLevel,
			BCnPermissionLevel aViewExternalBankActionListPermissionLevel,
			BCnPermissionLevel aViewExternalIncentiveActionListPermissionLevel,
			BCnPermissionLevel aViewPromoteActionStatisticsDataPermissionLevel,
			BCnPermissionLevel aViewPromoteActionDocumentListPermissionLevel) {

		aPromoteActionDetailOTO.setPromoteActionId(null);
		aPromoteActionDetailOTO.setPromoteActionCode(null);
		aPromoteActionDetailOTO.setPromoteActionName(null);
		aPromoteActionDetailOTO.setPlanningYear(null);

		aPromoteActionDetailOTO.setPromoteActionTypeName(getValueOrNull(
				aSourcePromoteActionEO,
				e -> e.getPromoteActionType().getPromoteActionTypeName()));
		aPromoteActionDetailOTO.setPromoteActionTypeGroupName(getValueOrNull(
				aSourcePromoteActionEO,
				e -> e.getPromoteActionType().getPromoteActionTypeGroup().getPromoteActionTypeGroupName()));
		aPromoteActionDetailOTO.setDataSourceType(getValueOrNull(aSourcePromoteActionEO, BCcPromoteActionEO::getDataSourceType));
		aPromoteActionDetailOTO.setSalesType(getValueOrNull(aSourcePromoteActionEO, BCcPromoteActionEO::getSalesType));

		aPromoteActionDetailOTO.setSelectedPromoteActionVersionId(null);
		aPromoteActionDetailOTO.setPromoteActionVersionInfoList(aPromoteActionVersionInfoItemList);

		aPromoteActionDetailOTO.setChangeTimestamp(null);

		aPromoteActionDetailOTO.setPromoteActionDeletionPermissionLevel(aPromoteActionDeletionPermissionLevel);

		aPromoteActionDetailOTO.setViewPromoteActionDataPermissionLevel(aViewPromoteActionDataPermissionLevel);
		aPromoteActionDetailOTO.setViewPromoteActionPlanDataPermissionLevel(aViewPromoteActionPlanVersionDataPermissionLevel);
		aPromoteActionDetailOTO.setViewPromoteActionPlanTocDataPermissionLevel(aViewPromoteActionTocDataPermissionLevel);
		aPromoteActionDetailOTO.setViewExternalIncentiveActionListPermissionLevel(aViewExternalIncentiveActionListPermissionLevel);
		aPromoteActionDetailOTO.setViewExternalBankActionListPermissionLevel(aViewExternalBankActionListPermissionLevel);
		aPromoteActionDetailOTO.setViewPromoteActionStatisticsDataPermissionLevel(aViewPromoteActionStatisticsDataPermissionLevel);
		aPromoteActionDetailOTO.setViewPromoteActionDocumentListPermissionLevel(aViewPromoteActionDocumentListPermissionLevel);

		return aPromoteActionDetailOTO;
	}

	/**
	 * Fills {@link BCiPromoteActionDataOTO}
	 *
	 * @param aPromoteActionDataOTO TO to fill
	 * @param aPromoteActionBaseDataOTO action base data
	 * @param aPromoteActionVersionBaseDataOTO version base data
	 * @param aPromoteActionCopyingPermissionLevel permission level
	 * @param aPromoteActionVersionCreationPermissionLevel permission level
	 * @param aPromoteActionVersionCopyingPermissionLevel permission level
	 * @param aPromoteActionVersionModificationPermissionLevel permission level
	 * @return Filled TO
	 */
	public BCigdPromoteActionDataOTO fillPromoteActionDataOTO(
			BCigdPromoteActionDataOTO aPromoteActionDataOTO,
			BCiPromoteActionBaseDataOTO aPromoteActionBaseDataOTO,
			BCiPromoteActionVersionBaseDataOTO aPromoteActionVersionBaseDataOTO,
			BCnPermissionLevel aPromoteActionCopyingPermissionLevel,
			BCnPermissionLevel aPromoteActionVersionCreationPermissionLevel,
			BCnPermissionLevel aPromoteActionVersionCopyingPermissionLevel,
			BCnPermissionLevel aPromoteActionVersionModificationPermissionLevel) {

		aPromoteActionDataOTO.setPromoteActionBaseData(aPromoteActionBaseDataOTO);
		aPromoteActionDataOTO.setPromoteActionVersionBaseData(aPromoteActionVersionBaseDataOTO);

		aPromoteActionDataOTO.setPromoteActionCopyingPermissionLevel(aPromoteActionCopyingPermissionLevel);
		aPromoteActionDataOTO.setPromoteActionVersionCreationPermissionLevel(aPromoteActionVersionCreationPermissionLevel);
		aPromoteActionDataOTO.setPromoteActionVersionCopyingPermissionLevel(aPromoteActionVersionCopyingPermissionLevel);
		aPromoteActionDataOTO.setPromoteActionVersionModificationPermissionLevel(aPromoteActionVersionModificationPermissionLevel);

		return aPromoteActionDataOTO;
	}

	/**
	 * Fills {@link BCiPromoteActionVersionBaseDataOTO}
	 *
	 * @param aPromoteActionVersionBaseDataOTO TO to fill
	 * @param aPromoteActionVersionEO promote action version EO
	 * @param aVolumeBasisVersionOTO forecast input resolver
	 * @param aCarModelCondition car model condition
	 * @param aCustomerCategoryCondition customer category condition
	 * @param aExternalActionCondition external action condition
	 * @param aValidTimePeriodModificationPermissionLevel permission level
	 * @param aVolumeBasisVersionModificationPermissionLevel permission level
	 * @return filled TO
	 */
	public BCigdPromoteActionVersionBaseDataOTO fillPromoteActionVersionBaseDataOTO(
			BCigdPromoteActionVersionBaseDataOTO aPromoteActionVersionBaseDataOTO,
			BCcPromoteActionVersionEO aPromoteActionVersionEO,
			BCiKeyValueOTO<BCcDataId, String> aVolumeBasisVersionOTO,
			BCiPromoteActionConditionOTO aCarModelCondition,
			BCiPromoteActionConditionOTO aCustomerCategoryCondition,
			BCiPromoteActionConditionOTO aExternalActionCondition,
			BCnPermissionLevel aValidTimePeriodModificationPermissionLevel,
			BCnPermissionLevel aVolumeBasisVersionModificationPermissionLevel) {

		aPromoteActionVersionBaseDataOTO.setPromoteActionVersionId(aPromoteActionVersionEO.getPromoteActionVersionId());
		aPromoteActionVersionBaseDataOTO.setChangeTimestamp(aPromoteActionVersionEO.getChangeTimestamp());
		aPromoteActionVersionBaseDataOTO.setVersionNumber(aPromoteActionVersionEO.getVersionNumber());
		aPromoteActionVersionBaseDataOTO.setValidSince(aPromoteActionVersionEO.getValidSince());
		aPromoteActionVersionBaseDataOTO.setValidUntil(aPromoteActionVersionEO.getValidUntil());
		aPromoteActionVersionBaseDataOTO.setVolumeBasisVersion(aVolumeBasisVersionOTO);
		aPromoteActionVersionBaseDataOTO.setCarModelCondition(aCarModelCondition);
		aPromoteActionVersionBaseDataOTO.setCustomerCategoryCondition(aCustomerCategoryCondition);
		aPromoteActionVersionBaseDataOTO.setExternalActionCondition(aExternalActionCondition);

		aPromoteActionVersionBaseDataOTO.setValidTimePeriodModificationPermissionLevel(aValidTimePeriodModificationPermissionLevel);
		aPromoteActionVersionBaseDataOTO.setVolumeBasisVersionModificationPermissionLevel(aVolumeBasisVersionModificationPermissionLevel);

		return aPromoteActionVersionBaseDataOTO;
	}

	/**
	 * Fills {@link BCiPromoteActionVersionBaseDataOTO}
	 *
	 * @param aPromoteActionVersionBaseDataOTO TO to fill
	 * @param aSourcePromoteActionVersionEO promote action version EO
	 * @param aVolumeBasisVersionOTO forecast input resolver
	 * @param aCarModelCondition car model condition
	 * @param aCustomerCategoryCondition customer category condition
	 * @param aExternalActionCondition external action condition
	 * @param aValidTimePeriodModificationPermissionLevel permission level
	 * @param aVolumeBasisVersionModificationPermissionLevel permission level
	 * @return filled TO
	 */
	public BCigdPromoteActionVersionBaseDataOTO fillPromoteActionVersionBaseDataOTOForNewPromoteAction(
			BCigdPromoteActionVersionBaseDataOTO aPromoteActionVersionBaseDataOTO,
			BCcPromoteActionVersionEO aSourcePromoteActionVersionEO,
			BCiKeyValueOTO<BCcDataId, String> aVolumeBasisVersionOTO,
			BCiPromoteActionConditionOTO aCarModelCondition,
			BCiPromoteActionConditionOTO aCustomerCategoryCondition,
			BCiPromoteActionConditionOTO aExternalActionCondition,
			BCnPermissionLevel aValidTimePeriodModificationPermissionLevel,
			BCnPermissionLevel aVolumeBasisVersionModificationPermissionLevel) {

		BCiKeyValueOTO<BCcDataId, String> volumeBasisVersionOTO = null;
		Date validSince = null;
		Date validUntil = null;

		if (aSourcePromoteActionVersionEO != null) {
			volumeBasisVersionOTO = aVolumeBasisVersionOTO;

			validSince = aSourcePromoteActionVersionEO.getValidSince();
			validUntil = aSourcePromoteActionVersionEO.getValidUntil();
		}

		aPromoteActionVersionBaseDataOTO.setPromoteActionVersionId(null);
		aPromoteActionVersionBaseDataOTO.setChangeTimestamp(null);
		aPromoteActionVersionBaseDataOTO.setVersionNumber(1);
		aPromoteActionVersionBaseDataOTO.setValidSince(validSince);
		aPromoteActionVersionBaseDataOTO.setValidUntil(validUntil);

		aPromoteActionVersionBaseDataOTO.setVolumeBasisVersion(volumeBasisVersionOTO);
		aPromoteActionVersionBaseDataOTO.setCarModelCondition(aCarModelCondition);
		aPromoteActionVersionBaseDataOTO.setCustomerCategoryCondition(aCustomerCategoryCondition);
		aPromoteActionVersionBaseDataOTO.setExternalActionCondition(aExternalActionCondition);

		aPromoteActionVersionBaseDataOTO.setValidTimePeriodModificationPermissionLevel(aValidTimePeriodModificationPermissionLevel);
		aPromoteActionVersionBaseDataOTO.setVolumeBasisVersionModificationPermissionLevel(aVolumeBasisVersionModificationPermissionLevel);

		return aPromoteActionVersionBaseDataOTO;
	}

	/**
	 * Fills {@link BCiPromoteActionVersionBaseDataOTO}
	 *
	 * @param aPromoteActionVersionBaseDataOTO TO to fill
	 * @param aPromoteActionVersionEO promote action version EO
	 * @param aCarModelCondition car model condition
	 * @param aCustomerCategoryCondition customer category condition
	 * @param aExternalActionCondition external action condition
	 * @param aValidTimePeriodModificationPermissionLevel permission level
	 * @param aVolumeBasisVersionModificationPermissionLevel permission level
	 * @return filled TO
	 */
	public BCigdPromoteActionVersionBaseDataOTO fillPromoteActionVersionBaseDataOTOForChangedPromoteAction(
			BCigdPromoteActionVersionBaseDataOTO aPromoteActionVersionBaseDataOTO,
			BCcPromoteActionVersionEO aPromoteActionVersionEO,
			BCiPromoteActionConditionOTO aCarModelCondition,
			BCiPromoteActionConditionOTO aCustomerCategoryCondition,
			BCiPromoteActionConditionOTO aExternalActionCondition,
			BCnPermissionLevel aValidTimePeriodModificationPermissionLevel,
			BCnPermissionLevel aVolumeBasisVersionModificationPermissionLevel) {

		aPromoteActionVersionBaseDataOTO.setPromoteActionVersionId(aPromoteActionVersionEO.getPromoteActionVersionId());
		aPromoteActionVersionBaseDataOTO.setChangeTimestamp(aPromoteActionVersionEO.getChangeTimestamp());
		aPromoteActionVersionBaseDataOTO.setVersionNumber(aPromoteActionVersionEO.getVersionNumber());
		aPromoteActionVersionBaseDataOTO.setValidSince(null);
		aPromoteActionVersionBaseDataOTO.setValidUntil(null);
		aPromoteActionVersionBaseDataOTO.setVolumeBasisVersion(null);
		aPromoteActionVersionBaseDataOTO.setCarModelCondition(aCarModelCondition);
		aPromoteActionVersionBaseDataOTO.setCustomerCategoryCondition(aCustomerCategoryCondition);
		aPromoteActionVersionBaseDataOTO.setExternalActionCondition(aExternalActionCondition);

		aPromoteActionVersionBaseDataOTO.setValidTimePeriodModificationPermissionLevel(aValidTimePeriodModificationPermissionLevel);
		aPromoteActionVersionBaseDataOTO.setVolumeBasisVersionModificationPermissionLevel(aVolumeBasisVersionModificationPermissionLevel);

		return aPromoteActionVersionBaseDataOTO;
	}

	/**
	 * Fills {@link BCiChangedPromoteActionDataOTO}
	 *
	 * @param aChangedPromoteActionDataOTO OTO to fill
	 * @param aPromoteActionTypeEO promote action type
	 * @param aPromoteActionVersionBaseData promote action version base data
	 * @param aDataSourceTypeModificationPermissionLevel data source type modification permission level
	 * @param aSaleTypeModificationPermissionLevel sales type modification permission level
	 * @return filled OTO
	 */
	public BCigdChangedPromoteActionDataOTO fillChangedPromoteActionDataOTO(
			BCigdChangedPromoteActionDataOTO aChangedPromoteActionDataOTO,
			BCcPromoteActionTypeEO aPromoteActionTypeEO,
			BCiPromoteActionVersionBaseDataOTO aPromoteActionVersionBaseData,
			BCnPermissionLevel aDataSourceTypeModificationPermissionLevel,
			BCnPermissionLevel aSaleTypeModificationPermissionLevel) {

		aChangedPromoteActionDataOTO.setDataSourceType(aPromoteActionTypeEO.getDefaultDataSourceType());
		aChangedPromoteActionDataOTO.setSalesType(aPromoteActionTypeEO.getDefaultSalesType());
		aChangedPromoteActionDataOTO.setPromoteActionVersionBaseData(aPromoteActionVersionBaseData);
		aChangedPromoteActionDataOTO.setDataSourceTypeModificationPermissionLevel(aDataSourceTypeModificationPermissionLevel);
		aChangedPromoteActionDataOTO.setSaleTypeModificationPermissionLevel(aSaleTypeModificationPermissionLevel);

		return aChangedPromoteActionDataOTO;
	}

	/**
	 * Fills{@link BCiNewPromoteActionVersionBaseDataOTO}
	 *
	 * @param aNewPromoteActionVersionBaseDataOTO OTO to fill
	 * @param aSourcePromoteActionVersionEO promote action version
	 * @param aPromoteActionVersionNumber promote action version number
	 * @param aPromoteActionVersionInfoItemList promote action version info item OTO
	 * @param aVolumeBasisVersionOTO forecast input resolver
	 * @param aCarModelCondition car model condition
	 * @param aCustomerCategoryCondition customer category condition
	 * @param aExternalActionCondition external action condition
	 * @param aValidTimePeriodModificationPermissionLevel permission level
	 * @param aVolumeBasisVersionModificationPermissionLevel permission level
	 * @param aPlanningYearModificationPermissionLevel permission level
	 * @param aPromoteActionCarBrandModificationPermissionLevel permission level
	 * @param aPromoteActionTypeModificationPermissionLevel permission level
	 * @param aDataSourceTypeModificationPermissionLevel permission level
	 * @param aSaleTypeModificationPermissionLevel permission level
	 * @return filled OTO
	 */
	public BCigdNewPromoteActionVersionBaseDataOTO fillNewPromoteActionVersionBaseDataOTO(
			BCigdNewPromoteActionVersionBaseDataOTO aNewPromoteActionVersionBaseDataOTO,
			BCcPromoteActionVersionEO aSourcePromoteActionVersionEO,
			Integer aPromoteActionVersionNumber,
			List<BCiPromoteActionVersionInfoItemOTO> aPromoteActionVersionInfoItemList,
			BCiKeyValueOTO<BCcDataId, String> aVolumeBasisVersionOTO,
			BCiPromoteActionConditionOTO aCarModelCondition,
			BCiPromoteActionConditionOTO aCustomerCategoryCondition,
			BCiPromoteActionConditionOTO aExternalActionCondition,
			BCnPermissionLevel aValidTimePeriodModificationPermissionLevel,
			BCnPermissionLevel aVolumeBasisVersionModificationPermissionLevel,
			BCnPermissionLevel aPlanningYearModificationPermissionLevel,
			BCnPermissionLevel aPromoteActionCarBrandModificationPermissionLevel,
			BCnPermissionLevel aPromoteActionTypeModificationPermissionLevel,
			BCnPermissionLevel aDataSourceTypeModificationPermissionLevel,
			BCnPermissionLevel aSaleTypeModificationPermissionLevel) {

		Date validSince = null;
		Date validUntil = null;
		BCiKeyValueOTO<BCcDataId, String> volumeBasisVersionOTO = null;
		if (aSourcePromoteActionVersionEO != null) {

			volumeBasisVersionOTO = aVolumeBasisVersionOTO;

			validSince = aSourcePromoteActionVersionEO.getValidSince();
			validUntil = aSourcePromoteActionVersionEO.getValidUntil();
		}

		aNewPromoteActionVersionBaseDataOTO.setPromoteActionVersionId(null);
		aNewPromoteActionVersionBaseDataOTO.setPromoteActionVersionInfoList(aPromoteActionVersionInfoItemList);
		aNewPromoteActionVersionBaseDataOTO.setVersionNumber(aPromoteActionVersionNumber);
		aNewPromoteActionVersionBaseDataOTO.setValidSince(validSince);
		aNewPromoteActionVersionBaseDataOTO.setValidUntil(validUntil);
		aNewPromoteActionVersionBaseDataOTO.setVolumeBasisVersion(volumeBasisVersionOTO);
		aNewPromoteActionVersionBaseDataOTO.setCarModelCondition(aCarModelCondition);
		aNewPromoteActionVersionBaseDataOTO.setCustomerCategoryCondition(aCustomerCategoryCondition);
		aNewPromoteActionVersionBaseDataOTO.setExternalActionCondition(aExternalActionCondition);
		aNewPromoteActionVersionBaseDataOTO.setValidTimePeriodModificationPermissionLevel(aValidTimePeriodModificationPermissionLevel);
		aNewPromoteActionVersionBaseDataOTO.setVolumeBasisVersionModificationPermissionLevel(aVolumeBasisVersionModificationPermissionLevel);
		aNewPromoteActionVersionBaseDataOTO.setChangeTimestamp(null);
		aNewPromoteActionVersionBaseDataOTO.setPlanningYearModificationPermissionLevel(aPlanningYearModificationPermissionLevel);
		aNewPromoteActionVersionBaseDataOTO.setPromoteActionCarBrandModificationPermissionLevel(
				aPromoteActionCarBrandModificationPermissionLevel);
		aNewPromoteActionVersionBaseDataOTO.setPromoteActionTypeModificationPermissionLevel(aPromoteActionTypeModificationPermissionLevel);
		aNewPromoteActionVersionBaseDataOTO.setDataSourceTypeModificationPermissionLevel(aDataSourceTypeModificationPermissionLevel);
		aNewPromoteActionVersionBaseDataOTO.setSaleTypeModificationPermissionLevel(aSaleTypeModificationPermissionLevel);

		return aNewPromoteActionVersionBaseDataOTO;
	}

	/**
	 * Fills {@link BCigdPromoteActionVersionModificationResultOTO}
	 *
	 * @param aPromoteActionVersionModificationResultOTO TO to fill
	 * @param aIsSuccess is success
	 * @param aIsResetOfPromoteActionPlanRequired is reset required
	 * @return filled TO
	 */
	public BCigdPromoteActionVersionModificationResultOTO fillPromoteActionVersionModificationResultOTO(
			BCigdPromoteActionVersionModificationResultOTO aPromoteActionVersionModificationResultOTO,
			boolean aIsSuccess,
			boolean aIsResetOfPromoteActionPlanRequired) {
		aPromoteActionVersionModificationResultOTO.setSuccess(aIsSuccess);
		aPromoteActionVersionModificationResultOTO.setResetOfPromoteActionPlanRequired(aIsResetOfPromoteActionPlanRequired);

		return aPromoteActionVersionModificationResultOTO;
	}

	/**
	 * Fills {@link BCiAvailableVolumeBasisVersionOTO}
	 *
	 * @param aAvailableVolumeBasisVersionOTO TO to fill
	 * @param aVolumeBasisVersionEO volume basis version EO
	 * @param aVolumeBasisVersionFiller filler
	 * @param aTotalCount the total count
	 * @param aTradeCount the trade count
	 * @return Filled TO
	 */
	public BCigdAvailableVolumeBasisVersionOTO fillAvailableVolumeBasisVersionOTO(
			BCigdAvailableVolumeBasisVersionOTO aAvailableVolumeBasisVersionOTO,
			BCcPlanningInstrumentVersionEO aVolumeBasisVersionEO,
			Consumer<BCigdKeyValueOTO<BCcDataId, String>> aVolumeBasisVersionFiller,
			Integer aTotalCount,
			Integer aTradeCount) {

		aVolumeBasisVersionFiller.accept(aAvailableVolumeBasisVersionOTO);
		aAvailableVolumeBasisVersionOTO.setTotalCount(aTotalCount);
		aAvailableVolumeBasisVersionOTO.setTradeCount(aTradeCount);

		return aAvailableVolumeBasisVersionOTO;
	}

	/**
	 * Fills {@link BCiPromoteActionBaseDataOTO}
	 *
	 * @param aPromoteActionBaseDataOTO OTO to fill
	 * @param aPromoteActionEO promote action
	 * @param aPromoteActionTypeGroupItemMap promote action type group map
	 * @param aAvailableDataSourceTypeList available data source type list
	 * @param aAvailableSalesTypeList available sales type list
	 * @param aFieldDescriptorList field descriptor list
	 * @param aPlanningYearModificationPermissionLevel permission level
	 * @param aPromoteActionCarBrandModificationPermissionLevel permission level
	 * @param aBaselineBudgetModificationPermissionLevel permission level
	 * @param aPromoteActionTypeModificationPermissionLevel permission level
	 * @param aDataSourceModificationPermissionLevel permission level
	 * @param aSaleTypeModificationPermissionLevel permission level
	 * @return the filled TO
	 */
	public BCigdPromoteActionBaseDataOTO fillPromoteActionBaseDataOTO(
			BCigdPromoteActionBaseDataOTO aPromoteActionBaseDataOTO,
			BCcPromoteActionEO aPromoteActionEO,
			Map<Boolean, List<BCiPromoteActionTypeGroupItemOTO>> aPromoteActionTypeGroupItemMap,
			List<BCnDataSourceType> aAvailableDataSourceTypeList,
			List<BCnPromoteActionSalesType> aAvailableSalesTypeList,
			List<BCiFieldDescriptorOTO> aFieldDescriptorList,
			BCnPermissionLevel aPlanningYearModificationPermissionLevel,
			BCnPermissionLevel aPromoteActionCarBrandModificationPermissionLevel,
			BCnPermissionLevel aBaselineBudgetModificationPermissionLevel,
			BCnPermissionLevel aPromoteActionTypeModificationPermissionLevel,
			BCnPermissionLevel aDataSourceModificationPermissionLevel,
			BCnPermissionLevel aSaleTypeModificationPermissionLevel) {

		BCcPlanningYearEO planningYearEO = aPromoteActionEO.getPlanningYear();
		BCigdKeyValueOTO<BCcDataId, Integer> planningYear = fillKeyValueOTO(
				new BCcgdKeyValueOTO<>(),
				planningYearEO.getPlanningYearId(),
				planningYearEO.getYear());

		BCiKeyValueOTO<BCcDataId, String> baselineBudgetOTO =
				aPromoteActionEO.getBaselineBudget() != null ? fillBaselineBudgetKeyValueOTO(
						new BCcgdKeyValueOTO<>(),
						aPromoteActionEO.getBaselineBudget()) : null;

		aPromoteActionBaseDataOTO.setPromoteActionId(aPromoteActionEO.getPromoteActionId());
		aPromoteActionBaseDataOTO.setChangeTimestamp(aPromoteActionEO.getChangeTimestamp());
		aPromoteActionBaseDataOTO.setPromoteActionName(aPromoteActionEO.getPromoteActionName());
		aPromoteActionBaseDataOTO.setPlanningYear(planningYear);
		aPromoteActionBaseDataOTO.setPromoteActionCarBrand(aPromoteActionEO.getPromoteActionCarBrand());
		aPromoteActionBaseDataOTO.setBaselineBudget(baselineBudgetOTO);
		aPromoteActionBaseDataOTO.setPromoteActionTypeId(aPromoteActionEO.getPromoteActionType().getPromoteActionTypeId());

		List<BCiPromoteActionTypeGroupItemOTO> availableCarRelatedPromoteActionTypeGroupList = aPromoteActionTypeGroupItemMap.get(true);
		List<BCiPromoteActionTypeGroupItemOTO> availableCarUnrelatedPromoteActionTypeGroupList = aPromoteActionTypeGroupItemMap.get(false);

		aPromoteActionBaseDataOTO.setAvailableCarRelatedPromoteActionTypeGroupList(availableCarRelatedPromoteActionTypeGroupList);
		aPromoteActionBaseDataOTO.setAvailableCarUnrelatedPromoteActionTypeGroupList(availableCarUnrelatedPromoteActionTypeGroupList);

		aPromoteActionBaseDataOTO.setDataSourceType(aPromoteActionEO.getDataSourceType());
		aPromoteActionBaseDataOTO.setAvailableDataSourceTypeList(aAvailableDataSourceTypeList);
		aPromoteActionBaseDataOTO.setSalesType(aPromoteActionEO.getSalesType());
		aPromoteActionBaseDataOTO.setAvailableSalesTypeList(aAvailableSalesTypeList);
		aPromoteActionBaseDataOTO.setFieldDescriptorList(aFieldDescriptorList);

		aPromoteActionBaseDataOTO.setPlanningYearModificationPermissionLevel(aPlanningYearModificationPermissionLevel);
		aPromoteActionBaseDataOTO.setPromoteActionCarBrandModificationPermissionLevel(aPromoteActionCarBrandModificationPermissionLevel);
		aPromoteActionBaseDataOTO.setBaselineBudgetModificationPermissionLevel(aBaselineBudgetModificationPermissionLevel);
		aPromoteActionBaseDataOTO.setPromoteActionTypeModificationPermissionLevel(aPromoteActionTypeModificationPermissionLevel);
		aPromoteActionBaseDataOTO.setDataSourceTypeModificationPermissionLevel(aDataSourceModificationPermissionLevel);
		aPromoteActionBaseDataOTO.setSaleTypeModificationPermissionLevel(aSaleTypeModificationPermissionLevel);

		return aPromoteActionBaseDataOTO;
	}

	/**
	 * Fills {@link BCiPromoteActionBaseDataOTO}
	 *
	 * @param aPromoteActionBaseDataOTO OTO to fill
	 * @param aSourcePromoteActionEO promote action EO or null
	 * @param aPromoteActionTypeEO promote action type eo
	 * @param aPromoteActionTypeGroupItemMap promote action type group item map
	 * @param aAvailableDataSourceTypeList available data source type list
	 * @param aAvailableSalesTypeList available sales type list
	 * @param aFieldDescriptorList filed descriptor list
	 * @param aPlanningYearModificationPermissionLevel permission level
	 * @param aPromoteActionCarBrandModificationPermissionLevel permission level
	 * @param aBaselineBudgetModificationPermissionLevel permission level
	 * @param aPromoteActionTypeModificationPermissionLevel permission level
	 * @param aDataSourceModificationPermissionLevel permission level
	 * @param aSaleTypeModificationPermissionLevel permission level
	 * @return the filled TO
	 */
	public BCigdPromoteActionBaseDataOTO fillPromoteActionBaseDataOTOForNewPromoteAction(
			BCigdPromoteActionBaseDataOTO aPromoteActionBaseDataOTO,
			BCcPromoteActionEO aSourcePromoteActionEO,
			BCcPromoteActionTypeEO aPromoteActionTypeEO,
			Map<Boolean, List<BCiPromoteActionTypeGroupItemOTO>> aPromoteActionTypeGroupItemMap,
			List<BCnDataSourceType> aAvailableDataSourceTypeList,
			List<BCnPromoteActionSalesType> aAvailableSalesTypeList,
			List<BCiFieldDescriptorOTO> aFieldDescriptorList,
			BCnPermissionLevel aPlanningYearModificationPermissionLevel,
			BCnPermissionLevel aPromoteActionCarBrandModificationPermissionLevel,
			BCnPermissionLevel aBaselineBudgetModificationPermissionLevel,
			BCnPermissionLevel aPromoteActionTypeModificationPermissionLevel,
			BCnPermissionLevel aDataSourceModificationPermissionLevel,
			BCnPermissionLevel aSaleTypeModificationPermissionLevel) {

		BCnDataSourceType dataSourceType;
		BCnPromoteActionSalesType salesType;
		BCiKeyValueOTO<BCcDataId, Integer> planningYear;
		BCnPromoteActionCarBrand promoteActionCarBrand;
		BCiKeyValueOTO<BCcDataId, String> baselineBudgetOTO;

		if (aSourcePromoteActionEO != null) {
			dataSourceType = aSourcePromoteActionEO.getDataSourceType();
			salesType = aSourcePromoteActionEO.getSalesType();

			BCcPlanningYearEO planningYearEO = aSourcePromoteActionEO.getPlanningYear();
			planningYear = fillKeyValueOTO(
					new BCcgdKeyValueOTO<>(),
					planningYearEO.getPlanningYearId(),
					planningYearEO.getYear());
			promoteActionCarBrand = aSourcePromoteActionEO.getPromoteActionCarBrand();
			baselineBudgetOTO = aSourcePromoteActionEO.getBaselineBudget() != null ? fillBaselineBudgetKeyValueOTO(
					new BCcgdKeyValueOTO<>(),
					aSourcePromoteActionEO.getBaselineBudget()) : null;
		}
		else {
			dataSourceType = aPromoteActionTypeEO.getDefaultDataSourceType();
			salesType = aPromoteActionTypeEO.getDefaultSalesType();
			planningYear = null;
			promoteActionCarBrand = null;
			baselineBudgetOTO = null;
		}

		aPromoteActionBaseDataOTO.setPromoteActionId(null);
		aPromoteActionBaseDataOTO.setPromoteActionName(null);
		aPromoteActionBaseDataOTO.setChangeTimestamp(null);

		aPromoteActionBaseDataOTO.setPromoteActionTypeId(aPromoteActionTypeEO.getPromoteActionTypeId());
		aPromoteActionBaseDataOTO.setDataSourceType(dataSourceType);
		aPromoteActionBaseDataOTO.setSalesType(salesType);
		aPromoteActionBaseDataOTO.setPlanningYear(planningYear);
		aPromoteActionBaseDataOTO.setPromoteActionCarBrand(promoteActionCarBrand);
		aPromoteActionBaseDataOTO.setBaselineBudget(baselineBudgetOTO);

		aPromoteActionBaseDataOTO.setAvailableDataSourceTypeList(aAvailableDataSourceTypeList);
		aPromoteActionBaseDataOTO.setAvailableSalesTypeList(aAvailableSalesTypeList);
		aPromoteActionBaseDataOTO.setFieldDescriptorList(aFieldDescriptorList);

		List<BCiPromoteActionTypeGroupItemOTO> availableCarRelatedPromoteActionTypeGroupList = aPromoteActionTypeGroupItemMap.get(true);
		List<BCiPromoteActionTypeGroupItemOTO> availableCarUnrelatedPromoteActionTypeGroupList = aPromoteActionTypeGroupItemMap.get(false);

		aPromoteActionBaseDataOTO.setAvailableCarRelatedPromoteActionTypeGroupList(availableCarRelatedPromoteActionTypeGroupList);
		aPromoteActionBaseDataOTO.setAvailableCarUnrelatedPromoteActionTypeGroupList(availableCarUnrelatedPromoteActionTypeGroupList);

		aPromoteActionBaseDataOTO.setPlanningYearModificationPermissionLevel(aPlanningYearModificationPermissionLevel);
		aPromoteActionBaseDataOTO.setPromoteActionCarBrandModificationPermissionLevel(aPromoteActionCarBrandModificationPermissionLevel);
		aPromoteActionBaseDataOTO.setBaselineBudgetModificationPermissionLevel(aBaselineBudgetModificationPermissionLevel);
		aPromoteActionBaseDataOTO.setPromoteActionTypeModificationPermissionLevel(aPromoteActionTypeModificationPermissionLevel);
		aPromoteActionBaseDataOTO.setDataSourceTypeModificationPermissionLevel(aDataSourceModificationPermissionLevel);
		aPromoteActionBaseDataOTO.setSaleTypeModificationPermissionLevel(aSaleTypeModificationPermissionLevel);

		return aPromoteActionBaseDataOTO;
	}

	/**
	 * Fills {@link BCiPromoteActionTypeGroupItemOTO}
	 *
	 * @param aPromoteActionTypeGroupItemOTO OTO to fill
	 * @param aPromoteActionTypeGroupEO promote action type group EO
	 * @param aPromoteActionTypeItemList type item list
	 * @return the filled OTO
	 */
	public BCigdPromoteActionTypeGroupItemOTO fillPromoteActionTypeGroupItemOTO(
			BCigdPromoteActionTypeGroupItemOTO aPromoteActionTypeGroupItemOTO,
			BCcPromoteActionTypeGroupEO aPromoteActionTypeGroupEO,
			List<BCiPromoteActionTypeItemOTO> aPromoteActionTypeItemList) {

		aPromoteActionTypeGroupItemOTO.setPromoteActionGroupCode(aPromoteActionTypeGroupEO.getPromoteActionTypeGroupCode());
		aPromoteActionTypeGroupItemOTO.setPromoteActionGroupName(aPromoteActionTypeGroupEO.getPromoteActionTypeGroupName());
		aPromoteActionTypeGroupItemOTO.setPromoteActionTypeList(aPromoteActionTypeItemList);

		return aPromoteActionTypeGroupItemOTO;
	}

	/**
	 * Fills {@link BCiPromoteActionTypeItemOTO}
	 *
	 * @param aPromoteActionTypeItemOTO OTO to fill
	 * @param aPromoteActionTypeEO promote action type eo
	 * @return filled OTO
	 */
	public BCigdPromoteActionTypeItemOTO fillPromoteActionTypeItemOTO(
			BCigdPromoteActionTypeItemOTO aPromoteActionTypeItemOTO,
			BCcPromoteActionTypeEO aPromoteActionTypeEO) {

		aPromoteActionTypeItemOTO.setPromoteActionTypeId(aPromoteActionTypeEO.getPromoteActionTypeId());
		aPromoteActionTypeItemOTO.setPromoteActionTypeName(aPromoteActionTypeEO.getPromoteActionTypeName());

		return aPromoteActionTypeItemOTO;
	}

	/**
	 * Fills{@link BCiPromoteActionConditionOTO}
	 *
	 * @param aPromoteActionCarModelConditionOTO OTO to fill
	 * @param aCarModelList car model list
	 * @param aPromoteActionConditionModificationPermissionLevel permission level
	 * @return filled OTO
	 */
	public BCigdPromoteActionConditionOTO fillPromoteActionCarModelConditionOTO(
			BCigdPromoteActionConditionOTO aPromoteActionCarModelConditionOTO,
			List<BCcCarModelEO> aCarModelList,
			BCnPermissionLevel aPromoteActionConditionModificationPermissionLevel) {

		boolean carModelConditionActive = false;
		List<BCiKeyValueOTO<BCcDataId, String>> carModelConditionItemList = aCarModelList.stream()
				.map(carModel -> fillKeyValueOTO(new BCcgdKeyValueOTO<>(), carModel.getCarModelId(), carModel.getCarModelName()))
				.collect(Collectors.toList());
		if (!aCarModelList.isEmpty()) {
			carModelConditionActive = true;
		}

		BCigdPromoteActionConditionOTO carModelCondition = fillPromoteActionConditionOTO(
				aPromoteActionCarModelConditionOTO,
				carModelConditionActive,
				true,
				carModelConditionItemList,
				aPromoteActionConditionModificationPermissionLevel);

		return carModelCondition;
	}

	/**
	 * Fills{@link BCiPromoteActionConditionOTO}
	 *
	 * @param aPromoteActionCarModelConditionOTO OTO ti fill
	 * @param aEffectiveCustomerCategoryStructureList effective customer category structure list
	 * @param aPromoteActionConditionModificationPermissionLevel permission level
	 * @return filled OTO
	 */
	public BCigdPromoteActionConditionOTO fillPromoteActionCustomerCategoryConditionOTO(
			BCigdPromoteActionConditionOTO aPromoteActionCarModelConditionOTO,
			List<BCcEffectiveCustomerCategoryStructureEO> aEffectiveCustomerCategoryStructureList,
			BCnPermissionLevel aPromoteActionConditionModificationPermissionLevel) {

		boolean customerCategoryConditionActive = false;
		List<BCiKeyValueOTO<BCcDataId, String>> customerCategoryConditionItemList = aEffectiveCustomerCategoryStructureList.stream()
				.map(customerCategory -> fillCustomerCategoryKeyValueOTO(
						new BCcgdKeyValueOTO<>(), customerCategory, false))
				.collect(Collectors.toList());
		if (!aEffectiveCustomerCategoryStructureList.isEmpty()) {
			customerCategoryConditionActive = true;
		}

		BCigdPromoteActionConditionOTO customerCategoryCondition = fillPromoteActionConditionOTO(
				aPromoteActionCarModelConditionOTO,
				customerCategoryConditionActive,
				true,
				customerCategoryConditionItemList,
				aPromoteActionConditionModificationPermissionLevel);

		return customerCategoryCondition;
	}

	/**
	 * Fills{@link BCiPromoteActionConditionOTO}
	 *
	 * @param aPromoteActionCarModelConditionOTO OTO ti fill
	 * @param aPromoteActionVersionEO promote action version
	 * @param aPromoteActionConditionModificationPermissionLevel permission level
	 * @return car model condition
	 */
	public BCigdPromoteActionConditionOTO fillPromoteActionExternalActionConditionOTO(
			BCigdPromoteActionConditionOTO aPromoteActionCarModelConditionOTO,
			BCcPromoteActionVersionEO aPromoteActionVersionEO,
			BCnPermissionLevel aPromoteActionConditionModificationPermissionLevel) {

		List<BCiKeyValueOTO<BCcDataId, String>> externalActionConditionItemList = aPromoteActionVersionEO.getPromoteActionExternalActionCollection().stream()
				.map(BCcPromoteActionExternalActionEO::getNadinActionDefinition)
				.map(e -> this.fillKeyValueOTO(
						new BCcgdKeyValueOTO<>(),
						e.getNadinActionDefinitionId(),
						e.getNadinActionCode()))
				.collect(Collectors.toList());

		BCigdPromoteActionConditionOTO externalActionCondition = fillPromoteActionConditionOTO(
				aPromoteActionCarModelConditionOTO,
				!externalActionConditionItemList.isEmpty(),
				false,
				externalActionConditionItemList,
				aPromoteActionConditionModificationPermissionLevel);

		return externalActionCondition;
	}

	/**
	 * Fills {@link BCiPromoteActionConditionOTO}
	 *
	 * @param aPromoteActionConditionOTO OTO to fill
	 * @param aIsConditionActive is condition active
	 * @param aIsConditionMandatory is condition mandatory
	 * @param aConditionItemList condition item list
	 * @param aConditionModificationPermissionLevel permission level
	 * @return the filled OTO
	 */
	public BCigdPromoteActionConditionOTO fillPromoteActionConditionOTO(
			BCigdPromoteActionConditionOTO aPromoteActionConditionOTO,
			boolean aIsConditionActive,
			boolean aIsConditionMandatory,
			List<BCiKeyValueOTO<BCcDataId, String>> aConditionItemList,
			BCnPermissionLevel aConditionModificationPermissionLevel) {

		aPromoteActionConditionOTO.setConditionActive(aIsConditionActive);
		aPromoteActionConditionOTO.setMandatory(aIsConditionMandatory);
		aPromoteActionConditionOTO.setConditionItemList(aConditionItemList);
		aPromoteActionConditionOTO.setConditionModificationPermissionLevel(aConditionModificationPermissionLevel);

		return aPromoteActionConditionOTO;
	}

	/**
	 * Fills {@link BCiAvailableCustomerCategoryItemOTO}
	 *
	 * @param aAvailableCustomerCategoryDataOTO TO to fill
	 * @param aCustomerCategoryId customer category id
	 * @param aCustomerCategoryName customer category name
	 * @param aIsSelectable is selectable
	 * @param aAvailableCustomerCategoryList children list
	 * @return filled TO
	 */
	public BCigdAvailableCustomerCategoryItemOTO fillAvailableCustomerCategoryItemOTO(
			BCigdAvailableCustomerCategoryItemOTO aAvailableCustomerCategoryDataOTO,
			BCcDataId aCustomerCategoryId,
			String aCustomerCategoryName,
			boolean aIsSelectable,
			List<BCiAvailableCustomerCategoryItemOTO> aAvailableCustomerCategoryList) {

		aAvailableCustomerCategoryDataOTO.setCustomerCategoryId(aCustomerCategoryId);
		aAvailableCustomerCategoryDataOTO.setCustomerCategoryName(aCustomerCategoryName);
		aAvailableCustomerCategoryDataOTO.setSelectable(aIsSelectable);
		aAvailableCustomerCategoryDataOTO.setChildrenList(aAvailableCustomerCategoryList);
		return aAvailableCustomerCategoryDataOTO;
	}

	/**
	 * Fills {@link BCiAvailableCarModelItemOTO}
	 *
	 * @param aAvailableCarModelItemOTO TO to fill
	 * @param aCarModelEO the car model
	 * @return filled OTO
	 */
	public BCigdAvailableCarModelItemOTO fillAvailableCarModelItemOTO(
			BCigdAvailableCarModelItemOTO aAvailableCarModelItemOTO,
			BCcCarModelEO aCarModelEO) {

		aAvailableCarModelItemOTO.setItemIdentifier(aCarModelEO.getCarModelId());
		aAvailableCarModelItemOTO.setItemName(aCarModelEO.getCarModelName());
		aAvailableCarModelItemOTO.setCarModel(true);
		aAvailableCarModelItemOTO.setChildrenList(Collections.emptyList());
		return aAvailableCarModelItemOTO;
	}

	/**
	 * Fills External action key value OTO
	 *
	 * @param aExternalActionKeyValueOTO OTO
	 * @param aExternalNadinActionDefinitionEO external nadin action definition EO
	 * @return filled OTO
	 */
	public BCigdExternalActionKeyValueOTO fillExternalActionKeyValueOTO(
			BCigdExternalActionKeyValueOTO aExternalActionKeyValueOTO,
			BCcExternalNadinActionDefinitionEO aExternalNadinActionDefinitionEO) {

		aExternalActionKeyValueOTO.setId(aExternalNadinActionDefinitionEO.getNadinActionDefinitionId());
		aExternalActionKeyValueOTO.setText(aExternalNadinActionDefinitionEO.getNadinActionCode());
		aExternalActionKeyValueOTO.setExternalActionDefinitionCreated(true);

		return aExternalActionKeyValueOTO;
	}

	/**
	 * Fills External action key value OTO
	 *
	 * @param aExternalActionKeyValueOTO OTO
	 * @param aItemId item id
	 * @param aExternalActionCode code
	 * @return filled OTO
	 */
	public BCigdExternalActionKeyValueOTO fillExternalActionKeyValueOTO(
			BCigdExternalActionKeyValueOTO aExternalActionKeyValueOTO,
			BCcDataId aItemId,
			String aExternalActionCode) {

		aExternalActionKeyValueOTO.setId(aItemId);
		aExternalActionKeyValueOTO.setText(aExternalActionCode);
		aExternalActionKeyValueOTO.setExternalActionDefinitionCreated(false);

		return aExternalActionKeyValueOTO;
	}

	/**
	 * Fills {@link BCiAvailableCarModelItemOTO}
	 *
	 * @param aAvailableCarModelItemOTO TO to fill
	 * @param aCarBrand the car model
	 * @param aChildrenList children list
	 * @return filled OTO
	 */
	public BCigdAvailableCarModelItemOTO fillAvailableCarModelItemOTO(
			BCigdAvailableCarModelItemOTO aAvailableCarModelItemOTO,
			BCnCarBrand aCarBrand,
			List<BCiAvailableCarModelItemOTO> aChildrenList) {

		aAvailableCarModelItemOTO.setItemIdentifier(new BCcDataId(aCarBrand.getItemCode()));
		aAvailableCarModelItemOTO.setItemName(BCsLocalizator.getText(aCarBrand.getLocalizationKey()));
		aAvailableCarModelItemOTO.setCarModel(false);
		aAvailableCarModelItemOTO.setChildrenList(aChildrenList);
		return aAvailableCarModelItemOTO;
	}

	/**
	 * Fills {@link BCiPromoteActionBudgetPlanTemplateReportDataOTO}
	 *
	 * @param aPromoteActionBudgetPlanTemplateReportDataOTO OTO to fill
	 * @param aPromoteActionVersionEO promote action version
	 * @param aVatRate vat rate
	 * @param aCustomerCategoryReportItemList customer category report item list
	 * @return filled OTO
	 */
	public BCigdPromoteActionBudgetPlanTemplateReportDataOTO fillPromoteActionBudgetPlanTemplateReportDataOTO(
			BCigdPromoteActionBudgetPlanTemplateReportDataOTO aPromoteActionBudgetPlanTemplateReportDataOTO,
			BCcPromoteActionVersionEO aPromoteActionVersionEO,
			BigDecimal aVatRate,
			List<BCiPromoteActionBudgetPlanCustomerCategoryTemplateReportItemOTO> aCustomerCategoryReportItemList) {

		BCcPromoteActionEO promoteActionEO = aPromoteActionVersionEO.getPromoteAction();
		aPromoteActionBudgetPlanTemplateReportDataOTO.setPromoteActionName(promoteActionEO.getPromoteActionName());
		aPromoteActionBudgetPlanTemplateReportDataOTO.setPromoteActionVersionNumber(aPromoteActionVersionEO.getVersionNumber());

		aPromoteActionBudgetPlanTemplateReportDataOTO.setDataSourceType(promoteActionEO.getDataSourceType());
		aPromoteActionBudgetPlanTemplateReportDataOTO.setVatRate(aVatRate);
		aPromoteActionBudgetPlanTemplateReportDataOTO.setCustomerCategoryReportItemList(aCustomerCategoryReportItemList);

		return aPromoteActionBudgetPlanTemplateReportDataOTO;
	}

	/**
	 * Fills {@link BCiPromoteActionBudgetPlanCustomerCategoryTemplateReportItemOTO}
	 *
	 * @param aPromoteActionPlanCustomerCategoryTemplateReportItemOTO OTO to fill
	 * @param aCustomerCategoryCode customer category code
	 * @param aCustomerCategoryName customer category name
	 * @param aCarBrandReportItemList car brand report item list
	 * @return filled TO
	 */
	public BCigdPromoteActionBudgetPlanCustomerCategoryTemplateReportItemOTO fillPromoteActionBudgetPlanCustomerCategoryTemplateReportItemOTO(
			BCigdPromoteActionBudgetPlanCustomerCategoryTemplateReportItemOTO aPromoteActionPlanCustomerCategoryTemplateReportItemOTO,
			String aCustomerCategoryCode,
			String aCustomerCategoryName,
			List<BCiPromoteActionBudgetPlanCarBrandTemplateReportItemOTO> aCarBrandReportItemList) {

		aPromoteActionPlanCustomerCategoryTemplateReportItemOTO.setCustomerCategoryCode(aCustomerCategoryCode);
		aPromoteActionPlanCustomerCategoryTemplateReportItemOTO.setCustomerCategoryName(aCustomerCategoryName);
		aPromoteActionPlanCustomerCategoryTemplateReportItemOTO.setCarBrandReportItemList(aCarBrandReportItemList);

		return aPromoteActionPlanCustomerCategoryTemplateReportItemOTO;
	}

	/**
	 * Fills {@link BCiPromoteActionBudgetPlanCarBrandTemplateReportItemOTO}
	 *
	 * @param aPromoteActionPlanCarBrandTemplateReportItemOTO OTO to fill
	 * @param aCarBrand car brand
	 * @param aCarModelReportItemList a car model report item list
	 * @return filled TO
	 */
	public BCigdPromoteActionBudgetPlanCarBrandTemplateReportItemOTO fillPromoteActionBudgetPlanCarBrandTemplateReportItemOTO(
			BCigdPromoteActionBudgetPlanCarBrandTemplateReportItemOTO aPromoteActionPlanCarBrandTemplateReportItemOTO,
			BCnCarBrand aCarBrand,
			List<BCiPromoteActionBudgetPlanCarModelTemplateReportItemOTO> aCarModelReportItemList) {

		aPromoteActionPlanCarBrandTemplateReportItemOTO.setCarBrand(aCarBrand);
		aPromoteActionPlanCarBrandTemplateReportItemOTO.setCarModelReportItemList(aCarModelReportItemList);

		return aPromoteActionPlanCarBrandTemplateReportItemOTO;
	}

	/**
	 * Fills {@link BCiPromoteActionBudgetPlanCarModelTemplateReportItemOTO}
	 *
	 * @param aPromoteActionPlanCarModelTemplateReportItemOTO OTO to fill
	 * @param aCarModelEO the car model
	 * @param aVolumeValue volume value
	 * @param aAverageUpe average upe
	 * @return filled TO
	 */
	public BCigdPromoteActionBudgetPlanCarModelTemplateReportItemOTO fillPromoteActionBudgetPlanCarModelTemplateReportItemOTO(
			BCigdPromoteActionBudgetPlanCarModelTemplateReportItemOTO aPromoteActionPlanCarModelTemplateReportItemOTO,
			BCcCarModelEO aCarModelEO,
			Integer aVolumeValue,
			BigDecimal aAverageUpe) {

		aPromoteActionPlanCarModelTemplateReportItemOTO.setCarModelCode(aCarModelEO.getCarModelCode());
		aPromoteActionPlanCarModelTemplateReportItemOTO.setCarModelName(aCarModelEO.getCarModelName());
		aPromoteActionPlanCarModelTemplateReportItemOTO.setVolumeValue(aVolumeValue);
		aPromoteActionPlanCarModelTemplateReportItemOTO.setAverageUpe(aAverageUpe);

		return aPromoteActionPlanCarModelTemplateReportItemOTO;
	}

	/**
	 * Fills {@link BCiPromoteActionBudgetPlanDataITO}
	 *
	 * @param aPromoteActionPlanDataITO ITO to fill
	 * @param aDataSourceType data source type
	 * @param aCustomerCategoryDataItemList customer category data item list
	 * @return filled TO
	 */
	public BCigdPromoteActionBudgetPlanDataITO fillPromoteActionBudgetPlanDataITO(
			BCigdPromoteActionBudgetPlanDataITO aPromoteActionPlanDataITO,
			BCnDataSourceType aDataSourceType,
			List<BCiPromoteActionBudgetPlanCustomerCategoryDataItemITO> aCustomerCategoryDataItemList) {

		aPromoteActionPlanDataITO.setDataSourceType(aDataSourceType);
		aPromoteActionPlanDataITO.setCustomerCategoryDataItemList(aCustomerCategoryDataItemList);

		return aPromoteActionPlanDataITO;
	}

	/**
	 * Fills {@link BCiPromoteActionBudgetPlanCustomerCategoryDataItemITO}
	 *
	 * @param aPromoteActionPlanCustomerCategoryDataItemITO ITO to fill
	 * @param aCustomerCategoryCode customer category code
	 * @param aCarBrandDataItemList car brand data item list
	 * @return filled TO
	 */
	public BCigdPromoteActionBudgetPlanCustomerCategoryDataItemITO fillPromoteActionBudgetPlanCustomerCategoryDataItemITO(
			BCigdPromoteActionBudgetPlanCustomerCategoryDataItemITO aPromoteActionPlanCustomerCategoryDataItemITO,
			String aCustomerCategoryCode,
			List<BCiPromoteActionBudgetPlanCarBrandDataItemITO> aCarBrandDataItemList) {

		aPromoteActionPlanCustomerCategoryDataItemITO.setCustomerCategoryCode(aCustomerCategoryCode);
		aPromoteActionPlanCustomerCategoryDataItemITO.setCarBrandDataItemList(aCarBrandDataItemList);

		return aPromoteActionPlanCustomerCategoryDataItemITO;
	}

	/**
	 * Fills {@link BCiPromoteActionBudgetPlanCarBrandDataItemITO}
	 *
	 * @param aPromoteActionPlanCarBrandDataItemITO ITO to fill
	 * @param aCarBrand car brand
	 * @param aCarModelDataItemList a car model data item list
	 * @return filled TO
	 */
	public BCigdPromoteActionBudgetPlanCarBrandDataItemITO fillPromoteActionBudgetPlanCarBrandDataItemITO(
			BCigdPromoteActionBudgetPlanCarBrandDataItemITO aPromoteActionPlanCarBrandDataItemITO,
			BCnCarBrand aCarBrand,
			List<BCiPromoteActionBudgetPlanCarModelDataItemITO> aCarModelDataItemList) {

		aPromoteActionPlanCarBrandDataItemITO.setCarBrand(aCarBrand);
		aPromoteActionPlanCarBrandDataItemITO.setCarModelDataItemList(aCarModelDataItemList);

		return aPromoteActionPlanCarBrandDataItemITO;
	}

	/**
	 * Fills {@link BCiPromoteActionBudgetPlanCarModelDataItemITO}
	 *
	 * @param aPromoteActionPlanCarModelDataItemITO ITO to fill
	 * @param aCarModelCode car model code
	 * @param aAverageUpe average upe
	 * @param aTotalVolumeValue total volume value
	 * @param aVolumeValue volume value
	 * @param aBudgetPerCar budget per car
	 * @param aBudgetPerCarRate budget per car rate/percentage
	 * @param aPlannedVolumeValue planned volume value
	 * @param aPlannedVolumeRate planned volume rate/percentage
	 * @return filled TO
	 */
	public BCigdPromoteActionBudgetPlanCarModelDataItemITO fillPromoteActionBudgetPlanCarModelDataItemITO(
			BCigdPromoteActionBudgetPlanCarModelDataItemITO aPromoteActionPlanCarModelDataItemITO,
			String aCarModelCode,
			BigDecimal aAverageUpe,
			Integer aTotalVolumeValue,
			Integer aVolumeValue,
			BigDecimal aBudgetPerCar,
			BigDecimal aBudgetPerCarRate,
			Integer aPlannedVolumeValue,
			BigDecimal aPlannedVolumeRate) {

		aPromoteActionPlanCarModelDataItemITO.setCarModelCode(aCarModelCode);
		aPromoteActionPlanCarModelDataItemITO.setAverageUpe(aAverageUpe);
		aPromoteActionPlanCarModelDataItemITO.setVolumeValue(aVolumeValue);
		aPromoteActionPlanCarModelDataItemITO.setTotalVolumeValue(aTotalVolumeValue);
		aPromoteActionPlanCarModelDataItemITO.setPlannedBudgetPerCar(aBudgetPerCar);
		aPromoteActionPlanCarModelDataItemITO.setPlannedBudgetPerCarRate(aBudgetPerCarRate);
		aPromoteActionPlanCarModelDataItemITO.setPlannedVolumeValue(aPlannedVolumeValue);
		aPromoteActionPlanCarModelDataItemITO.setPlannedVolumeValueRate(aPlannedVolumeRate);

		return aPromoteActionPlanCarModelDataItemITO;
	}

	/**
	 * Fills {@link BCiPromoteActionPlanDataOTO}
	 *
	 * @param aPromoteActionPlanDataOTO OTO to fill
	 * @param aPromoteActionVersionEO PromoteActionVersion EO
	 * @param aBudgetPromoteActionSectionEO budget promote action section eo
	 * @param aTocPromoteActionSectionEO toc promote action section eo
	 * @param aBudgetPromoteActionApprovalList budget approval list
	 * @param aTocPromoteActionApprovalList toc approval list
	 * @param aAvailableBudgetSectionStateList budget promote action section state list
	 * @param aAvailableTocSectionStateList toc promote action section state list
	 * @param aBudgetSectionDataViewingPermissionLevel permission level
	 * @param aBudgetPlanTemplateGenerationPermissionLevel permission level
	 * @param aBudgetPlanDocumentModificationPermissionLevel permission level
	 * @param aSimplePlanBudgetModificationPermissionLevel permission level
	 * @param aSimplePlanVolumeValueModificationPermissionLevel permission level
	 * @param aTocSectionDataViewingPermissionLevel permission level
	 * @param aTocInternalDocumentModificationPermissionLevel permission level
	 * @param aTocDealerDocumentModificationPermissionLevel permission level
	 * @param aTocCustomerDocumentModificationPermissionLevel permission level
	 * @param aPromoteActionPlanDataModificationPermissionLevel permission level
	 * @return filled OTO
	 */
	public BCigdPromoteActionPlanDataOTO fillPromoteActionPromoteActionPlanDataOTO(
			BCigdPromoteActionPlanDataOTO aPromoteActionPlanDataOTO,
			BCcPromoteActionVersionEO aPromoteActionVersionEO,
			BCcPromoteActionSectionEO aBudgetPromoteActionSectionEO,
			BCcPromoteActionSectionEO aTocPromoteActionSectionEO,
			List<BCiPromoteActionApprovalItemOTO> aBudgetPromoteActionApprovalList,
			List<BCiPromoteActionApprovalItemOTO> aTocPromoteActionApprovalList,
			List<BCnPromoteActionSectionState> aAvailableBudgetSectionStateList,
			List<BCnPromoteActionSectionState> aAvailableTocSectionStateList,
			BCnPermissionLevel aBudgetSectionDataViewingPermissionLevel,
			BCnPermissionLevel aBudgetPlanTemplateGenerationPermissionLevel,
			BCnPermissionLevel aBudgetPlanDocumentModificationPermissionLevel,
			BCnPermissionLevel aSimplePlanBudgetModificationPermissionLevel,
			BCnPermissionLevel aSimplePlanVolumeValueModificationPermissionLevel,
			BCnPermissionLevel aTocSectionDataViewingPermissionLevel,
			BCnPermissionLevel aTocInternalDocumentModificationPermissionLevel,
			BCnPermissionLevel aTocDealerDocumentModificationPermissionLevel,
			BCnPermissionLevel aTocCustomerDocumentModificationPermissionLevel,
			BCnPermissionLevel aPromoteActionPlanDataModificationPermissionLevel) {

		aPromoteActionPlanDataOTO.setPromoteActionVersionId(aPromoteActionVersionEO.getPromoteActionVersionId());
		aPromoteActionPlanDataOTO.setChangeTimestamp(aPromoteActionVersionEO.getChangeTimestamp());
		aPromoteActionPlanDataOTO.setVersionNumber(aPromoteActionVersionEO.getVersionNumber());
		aPromoteActionPlanDataOTO.setPromoteActionVersionState(aPromoteActionVersionEO.getPromoteActionVersionState());

		// Budget

		Optional<BCcPromoteActionSectionEO> optionalBudgetPromoteActionSectionEO = Optional.ofNullable(aBudgetPromoteActionSectionEO);
		Optional<BCcPromoteActionSectionDocumentEO> optionalBudgetPlanDocumentEO = optionalBudgetPromoteActionSectionEO.map(e -> e.getPromoteActionSectionDocument(
				BCnPromoteActionSectionDocumentType.BUDGET_PLAN));

		aPromoteActionPlanDataOTO.setBudgetSectionState(getValueOrNull(
				aBudgetPromoteActionSectionEO,
				BCcPromoteActionSectionEO::getPromoteActionSectionState));
		aPromoteActionPlanDataOTO.setBudgetPlanDocument(optionalBudgetPlanDocumentEO
				.map(e -> createDocumentDescriptionOTO(e.getDocument()))
				.orElse(null));
		aPromoteActionPlanDataOTO.setBudgetPlanDocumentChangedByUserName(optionalBudgetPlanDocumentEO
				.map(BCcPromoteActionSectionDocumentEO::getChangedBy)
				.map(e -> resolveDisplayName(e, false))
				.orElse(null));
		aPromoteActionPlanDataOTO.setBudgetPlanDocumentChangedAt(optionalBudgetPlanDocumentEO
				.map(BCcPromoteActionSectionDocumentEO::getChangedAt)
				.orElse(null));
		aPromoteActionPlanDataOTO.setSimplePlanVolumeValue(optionalBudgetPromoteActionSectionEO
				.map(BCcPromoteActionSectionEO::getPlannedVolumeValue)
				.orElse(null));
		aPromoteActionPlanDataOTO.setSimplePlanBudget(optionalBudgetPromoteActionSectionEO
				.map(BCcPromoteActionSectionEO::getPlannedBudget)
				.orElse(null));

		aPromoteActionPlanDataOTO.setBudgetSectionApprovalList(aBudgetPromoteActionApprovalList);
		aPromoteActionPlanDataOTO.setAvailableBudgetSectionStateList(aAvailableBudgetSectionStateList);

		// TOC
		Optional<BCcPromoteActionSectionEO> optionalTocPromoteActionSectionEO = Optional.ofNullable(aTocPromoteActionSectionEO);
		Optional<BCcPromoteActionSectionDocumentEO> optionalInternalPromotePlanDocumentEO = optionalTocPromoteActionSectionEO.map(e -> e.getPromoteActionSectionDocument(
				BCnPromoteActionSectionDocumentType.INTERNAL));
		Optional<BCcPromoteActionSectionDocumentEO> optionalDealerPromotePlanDocumentEO = optionalTocPromoteActionSectionEO.map(e -> e.getPromoteActionSectionDocument(
				BCnPromoteActionSectionDocumentType.DEALER));
		Optional<BCcPromoteActionSectionDocumentEO> optionalCustomerPromotePlanDocumentEO = optionalTocPromoteActionSectionEO.map(e -> e.getPromoteActionSectionDocument(
				BCnPromoteActionSectionDocumentType.CUSTOMER));

		aPromoteActionPlanDataOTO.setTocSectionState(getValueOrNull(
				aTocPromoteActionSectionEO,
				BCcPromoteActionSectionEO::getPromoteActionSectionState));

		aPromoteActionPlanDataOTO.setTocInternalDocument(optionalInternalPromotePlanDocumentEO
				.map(e -> createDocumentDescriptionOTO(e.getDocument()))
				.orElse(null));
		aPromoteActionPlanDataOTO.setTocInternalDocumentChangedByUserName(optionalInternalPromotePlanDocumentEO
				.map(BCcPromoteActionSectionDocumentEO::getChangedBy)
				.map(e -> resolveDisplayName(e, false))
				.orElse(null));
		aPromoteActionPlanDataOTO.setTocInternalDocumentChangedAt(optionalInternalPromotePlanDocumentEO
				.map(BCcPromoteActionSectionDocumentEO::getChangedAt)
				.orElse(null));

		aPromoteActionPlanDataOTO.setTocDealerDocument(optionalDealerPromotePlanDocumentEO
				.map(e -> createDocumentDescriptionOTO(e.getDocument()))
				.orElse(null));
		aPromoteActionPlanDataOTO.setTocDealerDocumentChangedByUserName(optionalDealerPromotePlanDocumentEO
				.map(BCcPromoteActionSectionDocumentEO::getChangedBy)
				.map(e -> resolveDisplayName(e, false))
				.orElse(null));
		aPromoteActionPlanDataOTO.setTocDealerDocumentChangedAt(optionalDealerPromotePlanDocumentEO
				.map(BCcPromoteActionSectionDocumentEO::getChangedAt)
				.orElse(null));

		aPromoteActionPlanDataOTO.setTocCustomerDocument(optionalCustomerPromotePlanDocumentEO
				.map(e -> createDocumentDescriptionOTO(e.getDocument()))
				.orElse(null));
		aPromoteActionPlanDataOTO.setTocCustomerDocumentChangedByUserName(optionalCustomerPromotePlanDocumentEO
				.map(BCcPromoteActionSectionDocumentEO::getChangedBy)
				.map(e -> resolveDisplayName(e, false))
				.orElse(null));
		aPromoteActionPlanDataOTO.setTocCustomerDocumentChangedAt(optionalCustomerPromotePlanDocumentEO
				.map(BCcPromoteActionSectionDocumentEO::getChangedAt)
				.orElse(null));

		aPromoteActionPlanDataOTO.setTocSectionApprovalList(aTocPromoteActionApprovalList);
		aPromoteActionPlanDataOTO.setAvailableTocSectionStateList(aAvailableTocSectionStateList);

		// Permissions
		aPromoteActionPlanDataOTO.setBudgetSectionDataViewingPermissionLevel(aBudgetSectionDataViewingPermissionLevel);
		aPromoteActionPlanDataOTO.setBudgetPlanTemplateGenerationPermissionLevel(aBudgetPlanTemplateGenerationPermissionLevel);
		aPromoteActionPlanDataOTO.setBudgetPlanDocumentModificationPermissionLevel(aBudgetPlanDocumentModificationPermissionLevel);
		aPromoteActionPlanDataOTO.setSimplePlanBudgetModificationPermissionLevel(aSimplePlanBudgetModificationPermissionLevel);
		aPromoteActionPlanDataOTO.setSimplePlanVolumeValueModificationPermissionLevel(aSimplePlanVolumeValueModificationPermissionLevel);
		aPromoteActionPlanDataOTO.setTocSectionDataViewingPermissionLevel(aTocSectionDataViewingPermissionLevel);
		aPromoteActionPlanDataOTO.setTocInternalDocumentModificationPermissionLevel(aTocInternalDocumentModificationPermissionLevel);
		aPromoteActionPlanDataOTO.setTocDealerDocumentModificationPermissionLevel(aTocDealerDocumentModificationPermissionLevel);
		aPromoteActionPlanDataOTO.setTocCustomerDocumentModificationPermissionLevel(aTocCustomerDocumentModificationPermissionLevel);
		aPromoteActionPlanDataOTO.setPromoteActionPlanDataModificationPermissionLevel(aPromoteActionPlanDataModificationPermissionLevel);

		return aPromoteActionPlanDataOTO;
	}

	/**
	 * Fills {@link BCiPromoteActionApprovalItemOTO}
	 *
	 * @param aPromoteActionApprovalItemOTO OTO to fill
	 * @param aPromoteActionSectionApprovalEO promote action section approved eo
	 * @param aApprovalStateModificationPermissionLevel permission level
	 * @return filled OTO
	 */
	public BCigdPromoteActionApprovalItemOTO fillPromoteActionApprovalItemOTO(
			BCigdPromoteActionApprovalItemOTO aPromoteActionApprovalItemOTO,
			BCcPromoteActionSectionApprovalEO aPromoteActionSectionApprovalEO,
			BCnPermissionLevel aApprovalStateModificationPermissionLevel) {

		aPromoteActionApprovalItemOTO.setPromoteActionSectionApprovalId(aPromoteActionSectionApprovalEO.getPromoteActionSectionApprovalId());
		aPromoteActionApprovalItemOTO.setChangeTimestamp(aPromoteActionSectionApprovalEO.getChangeTimestamp());
		aPromoteActionApprovalItemOTO.setPromoteActionApprovalState(aPromoteActionSectionApprovalEO.getApprovalState());
		aPromoteActionApprovalItemOTO.setUserRole(aPromoteActionSectionApprovalEO.getUserRoleDefinition().getUserRole());
		aPromoteActionApprovalItemOTO.setChangeByUserName(resolveDisplayName(aPromoteActionSectionApprovalEO.getChangedBy()));
		aPromoteActionApprovalItemOTO.setChangeAt(aPromoteActionSectionApprovalEO.getChangedAt());
		aPromoteActionApprovalItemOTO.setApprovedInVersionNumber(getValueOrNull(
				aPromoteActionSectionApprovalEO.getApprovedInPromoteActionVersion(),
				BCcPromoteActionVersionEO::getVersionNumber));
		aPromoteActionApprovalItemOTO.setPromoteActionApprovalStateModificationPermissionLevel(aApprovalStateModificationPermissionLevel);

		return aPromoteActionApprovalItemOTO;
	}

	/**
	 * Fills {@link BCiPromoteActionPlanModificationResultOTO}
	 *
	 * @param aPromoteActionPlanModificationResultOTO OTO to fill
	 * @param aIsSuccess is success
	 * @param aIsResetOfAllPromoteActionApprovalsRequired is reset of all promoted action approval required
	 * @return filled OTO
	 */
	public BCigdPromoteActionPlanModificationResultOTO fillPromoteActionPlanModificationResultOTO(
			BCigdPromoteActionPlanModificationResultOTO aPromoteActionPlanModificationResultOTO,
			boolean aIsSuccess,
			boolean aIsResetOfAllPromoteActionApprovalsRequired) {

		aPromoteActionPlanModificationResultOTO.setSuccess(aIsSuccess);
		aPromoteActionPlanModificationResultOTO.setResetOfAllPromoteActionApprovalsRequired(aIsResetOfAllPromoteActionApprovalsRequired);

		return aPromoteActionPlanModificationResultOTO;
	}

	/**
	 * Fills {@link BCiKeyValueOTO}
	 *
	 * @param aKeyValueOTO TO to fill
	 * @param aBaselineBudgetEO baseline budget
	 * @return filled OTO
	 */
	public BCigdKeyValueOTO<BCcDataId, String> fillBaselineBudgetKeyValueOTO(
			BCigdKeyValueOTO<BCcDataId, String> aKeyValueOTO,
			BCcBaselineBudgetEO aBaselineBudgetEO) {

		fillKeyValueOTO(
				aKeyValueOTO,
				aBaselineBudgetEO.getBaselineBudgetId(),
				aBaselineBudgetEO.getBaselineBudgetName() + " " + aBaselineBudgetEO.getVersionNumber());

		return aKeyValueOTO;
	}

	/**
	 * Fills {@link BCiPromoteActionTocDataOTO}
	 *
	 * @param aPromoteActionTocDataOTO TO to fill
	 * @param aPromoteActionVersionEO promote action version EO
	 * @param aPromoteActionTocTextBlockItemOTOList promote action toc text block item oto list
	 * @param aPromoteActionTocDataModificationPermissionLevel promote action toc modification permission level
	 * @param aPromoteActionTocDealerDocumentGenerationPermissionLevel promote action toc dealer document generation permission level
	 * @param aPromoteActionTocCustomerDocumentGenerationPermissionLevel promote action toc customer document generation permission level
	 * @param aPromoteActionTocInternalDocumentGenerationPermissionLevel promote action toc internal document generation permission level
	 * @return filled TO
	 */
	public BCigdPromoteActionTocDataOTO fillPromoteActionTocDataOTO(
			BCigdPromoteActionTocDataOTO aPromoteActionTocDataOTO,
			BCcPromoteActionVersionEO aPromoteActionVersionEO,
			List<BCiPromoteActionTocTextBlockItemOTO> aPromoteActionTocTextBlockItemOTOList,
			BCnPermissionLevel aPromoteActionTocDataModificationPermissionLevel,
			BCnPermissionLevel aPromoteActionTocDealerDocumentGenerationPermissionLevel,
			BCnPermissionLevel aPromoteActionTocCustomerDocumentGenerationPermissionLevel,
			BCnPermissionLevel aPromoteActionTocInternalDocumentGenerationPermissionLevel) {

		aPromoteActionTocDataOTO.setPromoteActionVersionId(aPromoteActionVersionEO.getPromoteActionVersionId());
		aPromoteActionTocDataOTO.setTocDescription(aPromoteActionVersionEO.getTocDescription());
		aPromoteActionTocDataOTO.setChangeTimestamp(aPromoteActionVersionEO.getChangeTimestamp());
		aPromoteActionTocDataOTO.setTocTextBlockList(aPromoteActionTocTextBlockItemOTOList);

		aPromoteActionTocDataOTO.setPromoteActionTocDataModificationPermissionLevel(aPromoteActionTocDataModificationPermissionLevel);
		aPromoteActionTocDataOTO.setPromoteActionTocDealerDocumentGenerationPermissionLevel(
				aPromoteActionTocDealerDocumentGenerationPermissionLevel);
		aPromoteActionTocDataOTO.setPromoteActionTocCustomerDocumentGenerationPermissionLevel(
				aPromoteActionTocCustomerDocumentGenerationPermissionLevel);
		aPromoteActionTocDataOTO.setPromoteActionTocInternalDocumentGenerationPermissionLevel(
				aPromoteActionTocInternalDocumentGenerationPermissionLevel);

		return aPromoteActionTocDataOTO;
	}

	/**
	 * Fills {@link BCiTocTextBlockItemOTO}
	 *
	 * @param aPromoteActionTocTextBlockItemOTO TO to fill
	 * @param aTocTextBlockEO toc text block eo
	 * @return filled TO
	 */
	public BCigdPromoteActionTocTextBlockItemOTO fillPromoteActionTocTextBlockItemOTO(
			BCigdPromoteActionTocTextBlockItemOTO aPromoteActionTocTextBlockItemOTO,
			BCcTocTextBlockEO aTocTextBlockEO) {

		aPromoteActionTocTextBlockItemOTO.setTocTextBlockId(aTocTextBlockEO.getTocTextBlockId());
		aPromoteActionTocTextBlockItemOTO.setTocTextBlockCode(aTocTextBlockEO.getTocTextBlockCode());
		aPromoteActionTocTextBlockItemOTO.setKeyword(aTocTextBlockEO.getKeyword());
		aPromoteActionTocTextBlockItemOTO.setTocCategoryName(aTocTextBlockEO.getTocCategory().getCategoryName());
		aPromoteActionTocTextBlockItemOTO.setActive(aTocTextBlockEO.isActive());
		aPromoteActionTocTextBlockItemOTO.setForInternal(aTocTextBlockEO.isForInternal());
		aPromoteActionTocTextBlockItemOTO.setForCustomer(aTocTextBlockEO.isForCustomer());
		aPromoteActionTocTextBlockItemOTO.setForDealer(aTocTextBlockEO.isForDealer());
		aPromoteActionTocTextBlockItemOTO.setFormattedText(aTocTextBlockEO.getFormattedText());

		aPromoteActionTocTextBlockItemOTO.setCreatedByUserName(resolveDisplayName(aTocTextBlockEO.getCreatedBy()));
		aPromoteActionTocTextBlockItemOTO.setCreatedAt(aTocTextBlockEO.getCreatedAt());
		aPromoteActionTocTextBlockItemOTO.setChangedByUserName(resolveDisplayName(aTocTextBlockEO.getChangedBy()));
		aPromoteActionTocTextBlockItemOTO.setChangedAt(aTocTextBlockEO.getChangedAt());

		return aPromoteActionTocTextBlockItemOTO;
	}

	/**
	 * Fills {@link BCiPromoteActionAvailableTocTextBlockBrowseViewOTO}
	 *
	 * @param aPromoteActionAvailableTocTextBlockBrowseViewOTO TO to fill
	 * @param aTocTextBlockItemList toc text block item list
	 * @param aTocTextBlockItemCount toc text block item count
	 * @return filled TO
	 */
	public BCigdPromoteActionAvailableTocTextBlockBrowseViewOTO fillPromoteActionAvailableTocTextBlockBrowseViewOTO(
			BCigdPromoteActionAvailableTocTextBlockBrowseViewOTO aPromoteActionAvailableTocTextBlockBrowseViewOTO,
			List<BCiTocTextBlockItemOTO> aTocTextBlockItemList,
			Long aTocTextBlockItemCount) {

		fillBaseDataList(aPromoteActionAvailableTocTextBlockBrowseViewOTO, aTocTextBlockItemList, aTocTextBlockItemCount);

		return aPromoteActionAvailableTocTextBlockBrowseViewOTO;
	}

	/**
	 * Fills {@link BCiPromoteActionTocDocumentReportDataOTO}
	 *
	 * @param aPromoteActionTocDocumentReportDataOTO TO to fill
	 * @param aDocumentType document type
	 * @param aPromoteActionVersionEO promote action version eo
	 * @param aReportItemList report item list
	 * @return filled TO
	 */
	public BCigdPromoteActionTocDocumentReportDataOTO fillPromoteActionTocDocumentReportDataOTO(
			BCigdPromoteActionTocDocumentReportDataOTO aPromoteActionTocDocumentReportDataOTO,
			BCnPromoteActionSectionDocumentType aDocumentType,
			BCcPromoteActionVersionEO aPromoteActionVersionEO,
			List<BCiPromoteActionTocDocumentReportItemOTO> aReportItemList) {

		BCcPromoteActionEO promoteActionEO = aPromoteActionVersionEO.getPromoteAction();

		aPromoteActionTocDocumentReportDataOTO.setDocumentType(aDocumentType);
		aPromoteActionTocDocumentReportDataOTO.setPromoteActionName(promoteActionEO.getPromoteActionName());
		aPromoteActionTocDocumentReportDataOTO.setPromoteActionCarBrand(promoteActionEO.getPromoteActionCarBrand());
		aPromoteActionTocDocumentReportDataOTO.setDescription(aPromoteActionVersionEO.getTocDescription());
		aPromoteActionTocDocumentReportDataOTO.setPromoteActionVersionValidSince(aPromoteActionVersionEO.getValidSince());
		aPromoteActionTocDocumentReportDataOTO.setPromoteActionVersionValidUntil(aPromoteActionVersionEO.getValidUntil());
		aPromoteActionTocDocumentReportDataOTO.setPromoteActionVersionNumber(aPromoteActionVersionEO.getVersionNumber());
		aPromoteActionTocDocumentReportDataOTO.setChangedAt(aPromoteActionVersionEO.getStateChangedAt());
		aPromoteActionTocDocumentReportDataOTO.setItemList(aReportItemList);

		return aPromoteActionTocDocumentReportDataOTO;
	}

	/**
	 * Fills {@link BCiPromoteActionTocDocumentReportItemOTO}
	 *
	 * @param aPromoteActionTocDocumentReportItemOTO TO to fill
	 * @param aTocTextBlockEO toc text block eo
	 * @return filled TO
	 */
	public BCigdPromoteActionTocDocumentReportItemOTO fillPromoteActionTocDocumentReportItemOTO(
			BCigdPromoteActionTocDocumentReportItemOTO aPromoteActionTocDocumentReportItemOTO,
			BCcTocTextBlockEO aTocTextBlockEO) {

		aPromoteActionTocDocumentReportItemOTO.setCategoryName(aTocTextBlockEO.getTocCategory().getCategoryName());
		aPromoteActionTocDocumentReportItemOTO.setFormattedText(aTocTextBlockEO.getFormattedText());

		return aPromoteActionTocDocumentReportItemOTO;
	}
}
