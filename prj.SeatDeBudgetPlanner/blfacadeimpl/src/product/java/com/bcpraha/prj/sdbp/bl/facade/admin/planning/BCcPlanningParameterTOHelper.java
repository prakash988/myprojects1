package com.bcpraha.prj.sdbp.bl.facade.admin.planning;

import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCcgdKeyValueOTO;
import com.bcpraha.common.common.BCiFieldDescriptorOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.BCigdKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdbp.bl.common.BCsCommonConsts;
import com.bcpraha.prj.sdbp.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdbp.bl.common.planning.parameter.BCnPlanningParameterDiscriminator;
import com.bcpraha.prj.sdbp.bl.common.to.admin.planning.BCiCorrectionPlanningParameterItemOTO;
import com.bcpraha.prj.sdbp.bl.common.to.admin.planning.BCiStockPlanningParameterItemOTO;
import com.bcpraha.prj.sdbp.bl.common.to.admin.planning.BCiTransportPlanningParameterItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.common.BCcCommonTOHelper;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.BCiCorrectionPlanningParameterBrowseViewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.BCiCorrectionPlanningParameterCarModelConditionOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.BCiCorrectionPlanningParameterDetailOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.BCiCorrectionPlanningParameterHistoryItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.BCiPlanningParameterManagementOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.BCiPlanningParameterOperationResultOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.BCiPlanningParametersStatisticsOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.BCiStockPlanningParameterBrowseViewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.BCiStockPlanningParameterDetailOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.BCiStockPlanningParameterHistoryItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.BCiTransportPlanningParameterBrowseViewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.BCiTransportPlanningParameterDetailOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.BCiTransportPlanningParameterHistoryItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.BCigdCorrectionPlanningParameterBrowseViewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.BCigdCorrectionPlanningParameterCarModelConditionOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.BCigdCorrectionPlanningParameterDetailOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.BCigdCorrectionPlanningParameterHistoryItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.BCigdNadinActionKeyValueOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.BCigdPlanningParameterManagementOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.BCigdPlanningParameterOperationResultOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.BCigdPlanningParametersStatisticsOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.BCigdStockPlanningParameterBrowseViewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.BCigdStockPlanningParameterDetailOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.BCigdStockPlanningParameterHistoryItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.BCigdTransportPlanningParameterBrowseViewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.BCigdTransportPlanningParameterDetailOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.BCigdTransportPlanningParameterHistoryItemOTO;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcExternalNadinActionDefinitionEO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcCustomerCategoryEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.parameter.BCcCorrectionPlanningParameterCarModelEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.parameter.BCcCorrectionPlanningParameterCarModelHistoryEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.parameter.BCcCorrectionPlanningParameterCustomerCategoryHistoryEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.parameter.BCcCorrectionPlanningParameterEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.parameter.BCcCorrectionPlanningParameterHistoryEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.parameter.BCcCorrectionPlanningParameterNadinActionHistoryEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.parameter.BCcCorrectionPlanningParameterPrCodeHistoryEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.parameter.BCcStockPlanningParameterCarModelEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.parameter.BCcStockPlanningParameterEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.parameter.BCcStockPlanningParameterHistoryEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.parameter.BCcTransportPlanningParameterCarModelEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.parameter.BCcTransportPlanningParameterEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.parameter.BCcTransportPlanningParameterHistoryEO;
import com.bcpraha.prj.sdbp.dal.eo.system.BCcTransshipPointEO;

/**
 * <p>
 * Title: {@link BCcPlanningParameterTOHelper}
 * </p>
 * <p>
 * Description: Planning TO helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 13.05.2021 13:33
 */
@Service
public class BCcPlanningParameterTOHelper extends BCcCommonTOHelper {

	/**
	 * Fills {@link BCiPlanningParameterManagementOTO}
	 *
	 * @param aPlanningParameterManagementOTO TO to fill
	 * @param aViewTransportPlanningParameterListPermissionLevel permission
	 * @param aViewStockPlanningParameterListPermissionLevel permission
	 * @param aViewCorrectionPlanningParameterListPermissionLevel permission
	 * @param aViewPlanningParametersStatisticsPermissionLevel permission
	 * @return Filled TO
	 */
	public BCigdPlanningParameterManagementOTO fillPlanningParameterManagementOTO(
			BCigdPlanningParameterManagementOTO aPlanningParameterManagementOTO,
			BCnPermissionLevel aViewTransportPlanningParameterListPermissionLevel,
			BCnPermissionLevel aViewStockPlanningParameterListPermissionLevel,
			BCnPermissionLevel aViewCorrectionPlanningParameterListPermissionLevel,
			BCnPermissionLevel aViewPlanningParametersStatisticsPermissionLevel) {

		aPlanningParameterManagementOTO.setViewTransportPlanningParameterListPermissionLevel(aViewTransportPlanningParameterListPermissionLevel);
		aPlanningParameterManagementOTO.setViewStockPlanningParameterListPermissionLevel(aViewStockPlanningParameterListPermissionLevel);
		aPlanningParameterManagementOTO.setViewCorrectionPlanningParameterListPermissionLevel(
				aViewCorrectionPlanningParameterListPermissionLevel);
		aPlanningParameterManagementOTO.setViewPlanningParametersStatistics(aViewPlanningParametersStatisticsPermissionLevel);

		return aPlanningParameterManagementOTO;
	}

	/**
	 * Fills {@link BCiPlanningParameterOperationResultOTO}
	 *
	 * @param aPlanningParameterOperationResultOTO TO to fill
	 * @param aIsSuccess is success
	 * @param aPlanningParameterId planning parameter id
	 * @param aIsDependentDataRecalculationNecessary is update necessary
	 * @param aDuplicatedPlanningParameterList duplicated parameter list
	 * @return filled TO
	 */
	public BCigdPlanningParameterOperationResultOTO fillPlanningParameterOperationResultOTO(
			BCigdPlanningParameterOperationResultOTO aPlanningParameterOperationResultOTO,
			boolean aIsSuccess,
			BCcDataId aPlanningParameterId,
			boolean aIsDependentDataRecalculationNecessary,
			List<String> aDuplicatedPlanningParameterList) {

		aPlanningParameterOperationResultOTO.setSuccess(aIsSuccess);
		aPlanningParameterOperationResultOTO.setPlanningParameterId(aPlanningParameterId);
		aPlanningParameterOperationResultOTO.setDependentDataRecalculationNecessary(aIsDependentDataRecalculationNecessary);
		aPlanningParameterOperationResultOTO.setDuplicatedPlanningParameterList(aDuplicatedPlanningParameterList);

		return aPlanningParameterOperationResultOTO;
	}

	/**
	 * Fills {@link BCiTransportPlanningParameterBrowseViewOTO}
	 *
	 * @param aTransportPlanningParameterBrowseViewOTO OTO to fill
	 * @param aTransportPlanningParameterList the list of the transport planning parameter items
	 * @param aTransportPlanningParameterCount the number of the transport planning parameter items
	 * @param aTransportPlanningParameterListExportPermissionLevel permission level
	 * @param aTransportPlanningParameterCreationPermissionLevel permission level
	 * @return filled OTO
	 */
	public BCigdTransportPlanningParameterBrowseViewOTO fillTransportPlanningParameterBrowseViewOTO(
			BCigdTransportPlanningParameterBrowseViewOTO aTransportPlanningParameterBrowseViewOTO,
			List<BCiTransportPlanningParameterItemOTO> aTransportPlanningParameterList,
			Long aTransportPlanningParameterCount,
			BCnPermissionLevel aTransportPlanningParameterListExportPermissionLevel,
			BCnPermissionLevel aTransportPlanningParameterCreationPermissionLevel) {

		fillBaseDataList(aTransportPlanningParameterBrowseViewOTO, aTransportPlanningParameterList, aTransportPlanningParameterCount);
		aTransportPlanningParameterBrowseViewOTO.setTransportPlanningParameterListExportPermissionLevel(
				aTransportPlanningParameterListExportPermissionLevel);
		aTransportPlanningParameterBrowseViewOTO.setTransportPlanningParameterCreationPermissionLevel(
				aTransportPlanningParameterCreationPermissionLevel);

		return aTransportPlanningParameterBrowseViewOTO;
	}

	/**
	 * Fills {@link BCiTransportPlanningParameterDetailOTO}
	 *
	 * @param aTransportPlanningParameterDetailOTO TO to fill
	 * @param aTransportPlanningParameterEO transport planning parameter EO
	 * @param aFieldDescriptorList field descriptor list
	 * @param aCarModelListFieldPermissionLevel field permission
	 * @param aTransshipPointFieldPermissionLevel field permission
	 * @param aValidSinceFieldPermissionLevel field permission
	 * @param aValidUntilFieldPermissionLevel field permission
	 * @param aActiveFieldPermissionLevel field permission
	 * @param aTransportPlanningParameterCreationPermissionLevel permission level
	 * @param aTransportPlanningParameterModificationPermissionLevel permission level
	 * @param aTransportPlanningParameterDeletionPermissionLevel permission level
	 * @return filled TO
	 */
	public BCigdTransportPlanningParameterDetailOTO fillTransportPlanningParameterDetailOTO(
			BCigdTransportPlanningParameterDetailOTO aTransportPlanningParameterDetailOTO,
			BCcTransportPlanningParameterEO aTransportPlanningParameterEO,
			List<BCiFieldDescriptorOTO> aFieldDescriptorList,
			BCnPermissionLevel aCarModelListFieldPermissionLevel,
			BCnPermissionLevel aTransshipPointFieldPermissionLevel,
			BCnPermissionLevel aValidSinceFieldPermissionLevel,
			BCnPermissionLevel aValidUntilFieldPermissionLevel,
			BCnPermissionLevel aActiveFieldPermissionLevel,
			BCnPermissionLevel aTransportPlanningParameterCreationPermissionLevel,
			BCnPermissionLevel aTransportPlanningParameterModificationPermissionLevel,
			BCnPermissionLevel aTransportPlanningParameterDeletionPermissionLevel) {

		BCcTransshipPointEO transshipPointEO = aTransportPlanningParameterEO.getTransshipPoint();

		BCiKeyValueOTO<BCcDataId, String> transshipPointOTO =
				transshipPointEO != null ? fillTransshipPointKeyValueOTO(new BCcgdKeyValueOTO<>(), transshipPointEO) : null;

		List<BCiKeyValueOTO<BCcDataId, String>> carModelList = aTransportPlanningParameterEO.getTransportPlanningParameterCarModelCollection().stream()
				.map(BCcTransportPlanningParameterCarModelEO::getCarModel)
				.map(e -> fillCarModelKeyValueOTO(new BCcgdKeyValueOTO<>(), e))
				.collect(Collectors.toList());

		aTransportPlanningParameterDetailOTO.setTransportPlanningParameterId(aTransportPlanningParameterEO.getTransportPlanningParameterId());
		aTransportPlanningParameterDetailOTO.setChangeTimestamp(aTransportPlanningParameterEO.getChangeTimestamp());
		aTransportPlanningParameterDetailOTO.setTransportPlanningParameterCode(
				aTransportPlanningParameterEO.getTransportPlanningParameterCode());
		aTransportPlanningParameterDetailOTO.setTransshipPoint(transshipPointOTO);
		aTransportPlanningParameterDetailOTO.setCarModelList(carModelList);
		aTransportPlanningParameterDetailOTO.setValidSince(aTransportPlanningParameterEO.getValidSince());
		aTransportPlanningParameterDetailOTO.setValidUntil(aTransportPlanningParameterEO.getValidUntil());
		aTransportPlanningParameterDetailOTO.setTransitInDays(aTransportPlanningParameterEO.getTransitInDays());
		aTransportPlanningParameterDetailOTO.setTransshipInDays(aTransportPlanningParameterEO.getTransshipInDays());
		aTransportPlanningParameterDetailOTO.setTransitToDealerInDays(aTransportPlanningParameterEO.getTransitToDealerInDays());
		aTransportPlanningParameterDetailOTO.setActive(aTransportPlanningParameterEO.isActive());

		aTransportPlanningParameterDetailOTO.setFieldDescriptorList(aFieldDescriptorList);

		aTransportPlanningParameterDetailOTO.setCarModelListFieldPermissionLevel(aCarModelListFieldPermissionLevel);
		aTransportPlanningParameterDetailOTO.setTransshipPointFieldPermissionLevel(aTransshipPointFieldPermissionLevel);
		aTransportPlanningParameterDetailOTO.setValidSinceFieldPermissionLevel(aValidSinceFieldPermissionLevel);
		aTransportPlanningParameterDetailOTO.setValidUntilFieldPermissionLevel(aValidUntilFieldPermissionLevel);
		aTransportPlanningParameterDetailOTO.setActiveFieldPermissionLevel(aActiveFieldPermissionLevel);

		aTransportPlanningParameterDetailOTO.setTransportPlanningParameterCreationPermissionLevel(
				aTransportPlanningParameterCreationPermissionLevel);
		aTransportPlanningParameterDetailOTO.setTransportPlanningParameterModificationPermissionLevel(
				aTransportPlanningParameterModificationPermissionLevel);
		aTransportPlanningParameterDetailOTO.setTransportPlanningParameterDeletionPermissionLevel(
				aTransportPlanningParameterDeletionPermissionLevel);

		return aTransportPlanningParameterDetailOTO;
	}

	/**
	 * Fills {@link BCiTransportPlanningParameterDetailOTO}
	 *
	 * @param aTransportPlanningParameterDetailOTO TO to fill
	 * @param aSourceTransportPlanningParameterEO source EO
	 * @param aFieldDescriptorList field descriptor list
	 * @param aCarModelListFieldPermissionLevel field permission
	 * @param aTransshipPointFieldPermissionLevel field permission
	 * @param aValidSinceFieldPermissionLevel field permission
	 * @param aValidUntilFieldPermissionLevel field permission
	 * @param aActiveFieldPermissionLevel field permission
	 * @param aTransportPlanningParameterCreationPermissionLevel permission level
	 * @param aTransportPlanningParameterModificationPermissionLevel permission level
	 * @param aTransportPlanningParameterDeletionPermissionLevel permission level
	 * @return filled TO
	 */
	public BCigdTransportPlanningParameterDetailOTO fillTransportPlanningParameterDetailOTOForNew(
			BCigdTransportPlanningParameterDetailOTO aTransportPlanningParameterDetailOTO,
			BCcTransportPlanningParameterEO aSourceTransportPlanningParameterEO,
			List<BCiFieldDescriptorOTO> aFieldDescriptorList,
			BCnPermissionLevel aCarModelListFieldPermissionLevel,
			BCnPermissionLevel aTransshipPointFieldPermissionLevel,
			BCnPermissionLevel aValidSinceFieldPermissionLevel,
			BCnPermissionLevel aValidUntilFieldPermissionLevel,
			BCnPermissionLevel aActiveFieldPermissionLevel,
			BCnPermissionLevel aTransportPlanningParameterCreationPermissionLevel,
			BCnPermissionLevel aTransportPlanningParameterModificationPermissionLevel,
			BCnPermissionLevel aTransportPlanningParameterDeletionPermissionLevel) {

		if (aSourceTransportPlanningParameterEO != null) {
			BCcTransshipPointEO transshipPointEO = aSourceTransportPlanningParameterEO.getTransshipPoint();

			BCiKeyValueOTO<BCcDataId, String> transshipPointOTO =
					transshipPointEO != null ? fillTransshipPointKeyValueOTO(new BCcgdKeyValueOTO<>(), transshipPointEO) : null;

			List<BCiKeyValueOTO<BCcDataId, String>> carModelList =
					aSourceTransportPlanningParameterEO.getTransportPlanningParameterCarModelCollection().stream()
							.map(BCcTransportPlanningParameterCarModelEO::getCarModel)
							.map(e -> fillCarModelKeyValueOTO(new BCcgdKeyValueOTO<>(), e))
							.collect(Collectors.toList());

			aTransportPlanningParameterDetailOTO.setTransshipPoint(transshipPointOTO);
			aTransportPlanningParameterDetailOTO.setCarModelList(carModelList);
			aTransportPlanningParameterDetailOTO.setValidSince(aSourceTransportPlanningParameterEO.getValidSince());
			aTransportPlanningParameterDetailOTO.setValidUntil(aSourceTransportPlanningParameterEO.getValidUntil());
			aTransportPlanningParameterDetailOTO.setTransitInDays(aSourceTransportPlanningParameterEO.getTransitInDays());
			aTransportPlanningParameterDetailOTO.setTransshipInDays(aSourceTransportPlanningParameterEO.getTransshipInDays());
			aTransportPlanningParameterDetailOTO.setTransitToDealerInDays(aSourceTransportPlanningParameterEO.getTransitToDealerInDays());
			aTransportPlanningParameterDetailOTO.setActive(aSourceTransportPlanningParameterEO.isActive());
		}
		else {
			aTransportPlanningParameterDetailOTO.setTransshipPoint(null);
			aTransportPlanningParameterDetailOTO.setCarModelList(Collections.emptyList());
			aTransportPlanningParameterDetailOTO.setValidSince(null);
			aTransportPlanningParameterDetailOTO.setValidUntil(null);
			aTransportPlanningParameterDetailOTO.setTransitInDays(null);
			aTransportPlanningParameterDetailOTO.setTransshipInDays(null);
			aTransportPlanningParameterDetailOTO.setTransitToDealerInDays(null);
			aTransportPlanningParameterDetailOTO.setActive(true);
		}

		aTransportPlanningParameterDetailOTO.setTransportPlanningParameterId(null);
		aTransportPlanningParameterDetailOTO.setTransportPlanningParameterCode(null);
		aTransportPlanningParameterDetailOTO.setChangeTimestamp(null);

		aTransportPlanningParameterDetailOTO.setFieldDescriptorList(aFieldDescriptorList);

		aTransportPlanningParameterDetailOTO.setCarModelListFieldPermissionLevel(aCarModelListFieldPermissionLevel);
		aTransportPlanningParameterDetailOTO.setTransshipPointFieldPermissionLevel(aTransshipPointFieldPermissionLevel);
		aTransportPlanningParameterDetailOTO.setValidSinceFieldPermissionLevel(aValidSinceFieldPermissionLevel);
		aTransportPlanningParameterDetailOTO.setValidUntilFieldPermissionLevel(aValidUntilFieldPermissionLevel);
		aTransportPlanningParameterDetailOTO.setActiveFieldPermissionLevel(aActiveFieldPermissionLevel);

		aTransportPlanningParameterDetailOTO.setTransportPlanningParameterCreationPermissionLevel(
				aTransportPlanningParameterCreationPermissionLevel);
		aTransportPlanningParameterDetailOTO.setTransportPlanningParameterModificationPermissionLevel(
				aTransportPlanningParameterModificationPermissionLevel);
		aTransportPlanningParameterDetailOTO.setTransportPlanningParameterDeletionPermissionLevel(
				aTransportPlanningParameterDeletionPermissionLevel);

		return aTransportPlanningParameterDetailOTO;
	}

	/**
	 * {@link BCiTransportPlanningParameterHistoryItemOTO}
	 *
	 * @param aTransportPlanningParameterHistoryItemOTO TO to fill
	 * @param aTransportPlanningParameterHistoryEO transport planning parameter history
	 * @return fill OTO
	 */
	public BCigdTransportPlanningParameterHistoryItemOTO fillTransportPlanningParameterHistoryItemOTO(
			BCigdTransportPlanningParameterHistoryItemOTO aTransportPlanningParameterHistoryItemOTO,
			BCcTransportPlanningParameterHistoryEO aTransportPlanningParameterHistoryEO) {

		BCcTransshipPointEO transshipPointEO = aTransportPlanningParameterHistoryEO.getTransshipPoint();
		String carModelCodes = aTransportPlanningParameterHistoryEO.getTransportPlanningParameterCarModelHistoryCollection().stream()
				.map(e -> e.getCarModel().getCarModelCode())
				.collect(Collectors.joining(", "));

		aTransportPlanningParameterHistoryItemOTO.setTransportPlanningParameterHistoryId(aTransportPlanningParameterHistoryEO.getTransportPlanningParameterHistoryId());
		aTransportPlanningParameterHistoryItemOTO.setCarModelCodes(carModelCodes);
		aTransportPlanningParameterHistoryItemOTO.setTransshipPointName(transshipPointEO != null
				? transshipPointEO.getTransshipPointName()
				: null);
		aTransportPlanningParameterHistoryItemOTO.setValidSince(aTransportPlanningParameterHistoryEO.getValidSince());
		aTransportPlanningParameterHistoryItemOTO.setValidUntil(aTransportPlanningParameterHistoryEO.getValidUntil());
		aTransportPlanningParameterHistoryItemOTO.setTransitInDays(aTransportPlanningParameterHistoryEO.getTransitInDays());
		aTransportPlanningParameterHistoryItemOTO.setTransshipInDays(aTransportPlanningParameterHistoryEO.getTransshipInDays());
		aTransportPlanningParameterHistoryItemOTO.setTransitToDealerInDays(aTransportPlanningParameterHistoryEO.getTransitToDealerInDays());
		aTransportPlanningParameterHistoryItemOTO.setActive(aTransportPlanningParameterHistoryEO.isActive());
		aTransportPlanningParameterHistoryItemOTO.setChangedByUserName(resolveDisplayName(aTransportPlanningParameterHistoryEO.getChangedBy()));
		aTransportPlanningParameterHistoryItemOTO.setChangedAt(aTransportPlanningParameterHistoryEO.getChangedAt());

		return aTransportPlanningParameterHistoryItemOTO;
	}

	/**
	 * Fills {@link BCiStockPlanningParameterBrowseViewOTO}
	 *
	 * @param aStockPlanningParameterBrowseViewOTO OTO to fill
	 * @param aStockPlanningParameterList the list of the stock planning parameter items
	 * @param aStockPlanningParameterCount the number of the stock planning parameter items
	 * @param aStockPlanningParameterListExportPermissionLevel permission level
	 * @param aStockPlanningParameterCreationPermissionLevel permission level
	 * @return filled OTO
	 */
	public BCigdStockPlanningParameterBrowseViewOTO fillStockPlanningParameterBrowseViewOTO(
			BCigdStockPlanningParameterBrowseViewOTO aStockPlanningParameterBrowseViewOTO,
			List<BCiStockPlanningParameterItemOTO> aStockPlanningParameterList,
			Long aStockPlanningParameterCount,
			BCnPermissionLevel aStockPlanningParameterListExportPermissionLevel,
			BCnPermissionLevel aStockPlanningParameterCreationPermissionLevel) {

		fillBaseDataList(aStockPlanningParameterBrowseViewOTO, aStockPlanningParameterList, aStockPlanningParameterCount);
		aStockPlanningParameterBrowseViewOTO.setStockPlanningParameterListExportPermissionLevel(
				aStockPlanningParameterListExportPermissionLevel);
		aStockPlanningParameterBrowseViewOTO.setStockPlanningParameterCreationPermissionLevel(
				aStockPlanningParameterCreationPermissionLevel);

		return aStockPlanningParameterBrowseViewOTO;
	}

	/**
	 * Fills {@link BCiStockPlanningParameterDetailOTO}
	 *
	 * @param aStockPlanningParameterDetailOTO OTO to fill
	 * @param aStockPlanningParameterEO stock planning parameter EO
	 * @param aFieldDescriptorList field descriptor list
	 * @param aCustomerCategoryList customer category leaf id set
	 * @param aCarModelListFieldPermissionLevel field permission
	 * @param aCustomerCategoryListFieldPermissionLevel field permission
	 * @param aValidSinceFieldPermissionLevel field permission
	 * @param aValidUntilFieldPermissionLevel field permission
	 * @param aActiveFieldPermissionLevel field permission
	 * @param aStockPlanningParameterCreationPermissionLevel stock planning parameter creation permission level
	 * @param aStockPlanningParameterModificationPermissionLevel stock planning parameter modification permission level
	 * @param aStockPlanningParameterDeletionPermissionLevel stock planning parameter deletion permission level
	 * @return filled TO
	 */
	public BCigdStockPlanningParameterDetailOTO fillStockPlanningParameterDetailOTO(
			BCigdStockPlanningParameterDetailOTO aStockPlanningParameterDetailOTO,
			BCcStockPlanningParameterEO aStockPlanningParameterEO,
			List<BCiFieldDescriptorOTO> aFieldDescriptorList,
			List<BCiKeyValueOTO<BCcDataId, String>> aCustomerCategoryList,
			BCnPermissionLevel aCarModelListFieldPermissionLevel,
			BCnPermissionLevel aCustomerCategoryListFieldPermissionLevel,
			BCnPermissionLevel aValidSinceFieldPermissionLevel,
			BCnPermissionLevel aValidUntilFieldPermissionLevel,
			BCnPermissionLevel aActiveFieldPermissionLevel,
			BCnPermissionLevel aStockPlanningParameterCreationPermissionLevel,
			BCnPermissionLevel aStockPlanningParameterModificationPermissionLevel,
			BCnPermissionLevel aStockPlanningParameterDeletionPermissionLevel) {

		List<BCiKeyValueOTO<BCcDataId, String>> carModelList = aStockPlanningParameterEO.getStockPlanningParameterCarModelCollection().stream()
				.map(BCcStockPlanningParameterCarModelEO::getCarModel)
				.map(e -> fillCarModelKeyValueOTO(new BCcgdKeyValueOTO<>(), e))
				.collect(Collectors.toList());

		aStockPlanningParameterDetailOTO.setStockPlanningParameterId(aStockPlanningParameterEO.getStockPlanningParameterId());
		aStockPlanningParameterDetailOTO.setStockPlanningParameterCode(aStockPlanningParameterEO.getStockPlanningParameterCode());
		aStockPlanningParameterDetailOTO.setStockInDays(aStockPlanningParameterEO.getStockInDays());
		aStockPlanningParameterDetailOTO.setValidSince(aStockPlanningParameterEO.getValidSince());
		aStockPlanningParameterDetailOTO.setValidUntil(aStockPlanningParameterEO.getValidUntil());
		aStockPlanningParameterDetailOTO.setActive(aStockPlanningParameterEO.isActive());
		aStockPlanningParameterDetailOTO.setChangeTimestamp(aStockPlanningParameterEO.getChangeTimestamp());

		aStockPlanningParameterDetailOTO.setCarModelList(carModelList);
		aStockPlanningParameterDetailOTO.setCustomerCategoryList(aCustomerCategoryList);

		aStockPlanningParameterDetailOTO.setFieldDescriptorList(aFieldDescriptorList);

		aStockPlanningParameterDetailOTO.setCarModelListFieldPermissionLevel(aCarModelListFieldPermissionLevel);
		aStockPlanningParameterDetailOTO.setCustomerCategoryListFieldPermissionLevel(aCustomerCategoryListFieldPermissionLevel);
		aStockPlanningParameterDetailOTO.setValidSinceFieldPermissionLevel(aValidSinceFieldPermissionLevel);
		aStockPlanningParameterDetailOTO.setValidUntilFieldPermissionLevel(aValidUntilFieldPermissionLevel);
		aStockPlanningParameterDetailOTO.setActiveFieldPermissionLevel(aActiveFieldPermissionLevel);

		aStockPlanningParameterDetailOTO.setStockPlanningParameterCreationPermissionLevel(aStockPlanningParameterCreationPermissionLevel);
		aStockPlanningParameterDetailOTO.setStockPlanningParameterModificationPermissionLevel(aStockPlanningParameterModificationPermissionLevel);
		aStockPlanningParameterDetailOTO.setStockPlanningParameterDeletionPermissionLevel(aStockPlanningParameterDeletionPermissionLevel);

		return aStockPlanningParameterDetailOTO;
	}

	/**
	 * Fills {@link BCiStockPlanningParameterDetailOTO}
	 *
	 * @param aStockPlanningParameterDetailOTO TO to fill
	 * @param aSourceStockPlanningParameterEO Source EO
	 * @param aFieldDescriptorList field descriptor list
	 * @param aCustomerCategoryList leaf id set
	 * @param aCarModelListFieldPermissionLevel field permission
	 * @param aCustomerCategoryListFieldPermissionLevel field permission
	 * @param aValidSinceFieldPermissionLevel field permission
	 * @param aValidUntilFieldPermissionLevel field permission
	 * @param aActiveFieldPermissionLevel field permission
	 * @param aStockPlanningParameterCreationPermissionLevel stock planning parameter modification permission level
	 * @param aStockPlanningParameterModificationPermissionLevel stock planning parameter modification permission level
	 * @param aStockPlanningParameterDeletionPermissionLevel stock planning parameter deletion permission level
	 * @return filled TO
	 */
	public BCigdStockPlanningParameterDetailOTO fillStockPlanningParameterDetailOTOForNew(
			BCigdStockPlanningParameterDetailOTO aStockPlanningParameterDetailOTO,
			BCcStockPlanningParameterEO aSourceStockPlanningParameterEO,
			List<BCiFieldDescriptorOTO> aFieldDescriptorList,
			List<BCiKeyValueOTO<BCcDataId, String>> aCustomerCategoryList,
			BCnPermissionLevel aCarModelListFieldPermissionLevel,
			BCnPermissionLevel aCustomerCategoryListFieldPermissionLevel,
			BCnPermissionLevel aValidSinceFieldPermissionLevel,
			BCnPermissionLevel aValidUntilFieldPermissionLevel,
			BCnPermissionLevel aActiveFieldPermissionLevel,
			BCnPermissionLevel aStockPlanningParameterCreationPermissionLevel,
			BCnPermissionLevel aStockPlanningParameterModificationPermissionLevel,
			BCnPermissionLevel aStockPlanningParameterDeletionPermissionLevel) {

		if (aSourceStockPlanningParameterEO != null) {
			List<BCiKeyValueOTO<BCcDataId, String>> carModelList =
					aSourceStockPlanningParameterEO.getStockPlanningParameterCarModelCollection().stream()
							.map(BCcStockPlanningParameterCarModelEO::getCarModel)
							.map(e -> fillCarModelKeyValueOTO(new BCcgdKeyValueOTO<>(), e))
							.collect(Collectors.toList());

			aStockPlanningParameterDetailOTO.setStockInDays(aSourceStockPlanningParameterEO.getStockInDays());
			aStockPlanningParameterDetailOTO.setValidSince(aSourceStockPlanningParameterEO.getValidSince());
			aStockPlanningParameterDetailOTO.setValidUntil(aSourceStockPlanningParameterEO.getValidUntil());
			aStockPlanningParameterDetailOTO.setActive(aSourceStockPlanningParameterEO.isActive());

			aStockPlanningParameterDetailOTO.setCarModelList(carModelList);
			aStockPlanningParameterDetailOTO.setCustomerCategoryList(aCustomerCategoryList);
		}
		else {
			aStockPlanningParameterDetailOTO.setStockInDays(null);
			aStockPlanningParameterDetailOTO.setValidSince(null);
			aStockPlanningParameterDetailOTO.setValidUntil(null);
			aStockPlanningParameterDetailOTO.setActive(true);

			aStockPlanningParameterDetailOTO.setCarModelList(Collections.emptyList());
			aStockPlanningParameterDetailOTO.setCustomerCategoryList(Collections.emptyList());
		}

		aStockPlanningParameterDetailOTO.setStockPlanningParameterId(null);
		aStockPlanningParameterDetailOTO.setStockPlanningParameterCode(null);
		aStockPlanningParameterDetailOTO.setChangeTimestamp(null);

		aStockPlanningParameterDetailOTO.setFieldDescriptorList(aFieldDescriptorList);

		aStockPlanningParameterDetailOTO.setCarModelListFieldPermissionLevel(aCarModelListFieldPermissionLevel);
		aStockPlanningParameterDetailOTO.setCustomerCategoryListFieldPermissionLevel(aCustomerCategoryListFieldPermissionLevel);
		aStockPlanningParameterDetailOTO.setValidSinceFieldPermissionLevel(aValidSinceFieldPermissionLevel);
		aStockPlanningParameterDetailOTO.setValidUntilFieldPermissionLevel(aValidUntilFieldPermissionLevel);
		aStockPlanningParameterDetailOTO.setActiveFieldPermissionLevel(aActiveFieldPermissionLevel);

		aStockPlanningParameterDetailOTO.setStockPlanningParameterCreationPermissionLevel(aStockPlanningParameterCreationPermissionLevel);
		aStockPlanningParameterDetailOTO.setStockPlanningParameterModificationPermissionLevel(
				aStockPlanningParameterModificationPermissionLevel);
		aStockPlanningParameterDetailOTO.setStockPlanningParameterDeletionPermissionLevel(aStockPlanningParameterDeletionPermissionLevel);

		return aStockPlanningParameterDetailOTO;
	}

	/**
	 * {@link BCiStockPlanningParameterHistoryItemOTO}
	 *
	 * @param aStockPlanningParameterHistoryItemOTO TO to fill
	 * @param aStockPlanningParameterHistoryEO stock planning parameter history
	 * @return fill OTO
	 */
	public BCigdStockPlanningParameterHistoryItemOTO fillStockPlanningParameterHistoryItemOTO(
			BCigdStockPlanningParameterHistoryItemOTO aStockPlanningParameterHistoryItemOTO,
			BCcStockPlanningParameterHistoryEO aStockPlanningParameterHistoryEO) {

		String carModelCodes = aStockPlanningParameterHistoryEO.getStockPlanningParameterCarModelHistoryCollection().stream()
				.map(e -> e.getCarModel().getCarModelCode())
				.collect(Collectors.joining(", "));

		String customerCategoryCodes = aStockPlanningParameterHistoryEO.getStockPlanningParameterCustomerCategoryHistoryCollection().stream()
				.map(e -> e.getCustomerCategory().getCustomerCategoryName())
				.collect(Collectors.joining(", "));

		aStockPlanningParameterHistoryItemOTO.setStockPlanningParameterHistoryId(aStockPlanningParameterHistoryEO.getStockPlanningParameterHistoryId());
		aStockPlanningParameterHistoryItemOTO.setCarModelCodes(carModelCodes);
		aStockPlanningParameterHistoryItemOTO.setCustomerCategoryCodes(customerCategoryCodes);
		aStockPlanningParameterHistoryItemOTO.setValidSince(aStockPlanningParameterHistoryEO.getValidSince());
		aStockPlanningParameterHistoryItemOTO.setValidUntil(aStockPlanningParameterHistoryEO.getValidUntil());
		aStockPlanningParameterHistoryItemOTO.setStockInDays(aStockPlanningParameterHistoryEO.getStockInDays());
		aStockPlanningParameterHistoryItemOTO.setActive(aStockPlanningParameterHistoryEO.isActive());
		aStockPlanningParameterHistoryItemOTO.setChangedByUserName(resolveDisplayName(aStockPlanningParameterHistoryEO.getChangedBy()));
		aStockPlanningParameterHistoryItemOTO.setChangedAt(aStockPlanningParameterHistoryEO.getChangedAt());

		return aStockPlanningParameterHistoryItemOTO;
	}

	/**
	 * Fills {@link BCiCorrectionPlanningParameterBrowseViewOTO}
	 *
	 * @param aCorrectionPlanningParameterBrowseViewOTO OTO to fill
	 * @param aCorrectionPlanningParameterList the list of the correction planning parameter items
	 * @param aCorrectionPlanningParameterCount the number of the correction planning parameter items
	 * @param aCorrectionPlanningParameterListExportPermissionLevel permission level
	 * @param aCorrectionPlanningParameterCreationPermissionLevel permission level
	 * @return filled OTO
	 */
	public BCigdCorrectionPlanningParameterBrowseViewOTO fillCorrectionPlanningParameterBrowseViewOTO(
			BCigdCorrectionPlanningParameterBrowseViewOTO aCorrectionPlanningParameterBrowseViewOTO,
			List<BCiCorrectionPlanningParameterItemOTO> aCorrectionPlanningParameterList,
			Long aCorrectionPlanningParameterCount,
			BCnPermissionLevel aCorrectionPlanningParameterListExportPermissionLevel,
			BCnPermissionLevel aCorrectionPlanningParameterCreationPermissionLevel) {

		fillBaseDataList(aCorrectionPlanningParameterBrowseViewOTO, aCorrectionPlanningParameterList, aCorrectionPlanningParameterCount);
		aCorrectionPlanningParameterBrowseViewOTO.setCorrectionPlanningParameterListExportPermissionLevel(
				aCorrectionPlanningParameterListExportPermissionLevel);
		aCorrectionPlanningParameterBrowseViewOTO.setCorrectionPlanningParameterCreationPermissionLevel(
				aCorrectionPlanningParameterCreationPermissionLevel);

		return aCorrectionPlanningParameterBrowseViewOTO;
	}

	/**
	 * Fills {@link BCiCorrectionPlanningParameterDetailOTO}
	 *
	 * @param aCorrectionPlanningParameterDetailOTO OTO to fill
	 * @param aCorrectionPlanningParameterEO correction planning parameter EO
	 * @param aFieldDescriptorList field descriptor list
	 * @param aNadinActionList nadin action list
	 * @param aPrCodeList pr code list
	 * @param aCustomerCategoryList customer category leaf id set
	 * @param aCarModelConditionOTO car model condition OTO
	 * @param aCorrectionPlanningParameterCreationPermissionLevel creation permission level
	 * @param aCorrectionPlanningParameterModificationPermissionLevel modification permission level
	 * @param aCorrectionPlanningParameterDeletionPermissionLevel deletion permission level
	 * @return filled OTO
	 */
	public BCigdCorrectionPlanningParameterDetailOTO fillCorrectionPlanningParameterDetailOTO(
			BCigdCorrectionPlanningParameterDetailOTO aCorrectionPlanningParameterDetailOTO,
			BCcCorrectionPlanningParameterEO aCorrectionPlanningParameterEO,
			List<BCiFieldDescriptorOTO> aFieldDescriptorList,
			List<BCiKeyValueOTO<BCcDataId, String>> aNadinActionList,
			List<String> aPrCodeList,
			List<BCiKeyValueOTO<BCcDataId, String>> aCustomerCategoryList,
			BCiCorrectionPlanningParameterCarModelConditionOTO aCarModelConditionOTO,
			BCnPermissionLevel aCorrectionPlanningParameterCreationPermissionLevel,
			BCnPermissionLevel aCorrectionPlanningParameterModificationPermissionLevel,
			BCnPermissionLevel aCorrectionPlanningParameterDeletionPermissionLevel) {

		aCorrectionPlanningParameterDetailOTO.setCorrectionPlanningParameterId(aCorrectionPlanningParameterEO.getCorrectionPlanningParameterId());
		aCorrectionPlanningParameterDetailOTO.setCorrectionPlanningParameterCode(aCorrectionPlanningParameterEO.getCorrectionPlanningParameterCode());
		aCorrectionPlanningParameterDetailOTO.setCorrectionInDays(aCorrectionPlanningParameterEO.getCorrectionInDays());
		aCorrectionPlanningParameterDetailOTO.setValidSince(aCorrectionPlanningParameterEO.getValidSince());
		aCorrectionPlanningParameterDetailOTO.setValidUntil(aCorrectionPlanningParameterEO.getValidUntil());
		aCorrectionPlanningParameterDetailOTO.setActive(aCorrectionPlanningParameterEO.isActive());
		aCorrectionPlanningParameterDetailOTO.setDescription(aCorrectionPlanningParameterEO.getDescription());
		aCorrectionPlanningParameterDetailOTO.setChangeTimestamp(aCorrectionPlanningParameterEO.getChangeTimestamp());

		aCorrectionPlanningParameterDetailOTO.setParameterDiscriminator(aCorrectionPlanningParameterEO.getPlanningParameterDiscriminator());
		aCorrectionPlanningParameterDetailOTO.setParameterType(aCorrectionPlanningParameterEO.getPlanningParameterType());
		aCorrectionPlanningParameterDetailOTO.setNadinActionList(aNadinActionList);
		aCorrectionPlanningParameterDetailOTO.setPrCodeList(aPrCodeList);
		aCorrectionPlanningParameterDetailOTO.setCustomerCategoryList(aCustomerCategoryList);
		aCorrectionPlanningParameterDetailOTO.setCarModelCondition(aCarModelConditionOTO);

		aCorrectionPlanningParameterDetailOTO.setFieldDescriptorList(aFieldDescriptorList);

		aCorrectionPlanningParameterDetailOTO.setCorrectionPlanningParameterCreationPermissionLevel(
				aCorrectionPlanningParameterCreationPermissionLevel);
		aCorrectionPlanningParameterDetailOTO.setCorrectionPlanningParameterModificationPermissionLevel(
				aCorrectionPlanningParameterModificationPermissionLevel);
		aCorrectionPlanningParameterDetailOTO.setCorrectionPlanningParameterDeletionPermissionLevel(
				aCorrectionPlanningParameterDeletionPermissionLevel);

		return aCorrectionPlanningParameterDetailOTO;
	}

	/**
	 * Fills {@link BCiCorrectionPlanningParameterCarModelConditionOTO}
	 *
	 * @param aCorrectionPlanningParameterCarModelConditionOTO OTO to fill
	 * @param aCorrectionPlanningParameterEO correction planning parameter EO
	 * @return filled OTO
	 */
	public BCigdCorrectionPlanningParameterCarModelConditionOTO fillCorrectionPlanningParameterCarModelConditionOTO(
			BCigdCorrectionPlanningParameterCarModelConditionOTO aCorrectionPlanningParameterCarModelConditionOTO,
			BCcCorrectionPlanningParameterEO aCorrectionPlanningParameterEO) {

		Collection<BCcCorrectionPlanningParameterCarModelEO> correctionPlanningParameterCarModelCollection = aCorrectionPlanningParameterEO.getCorrectionPlanningParameterCarModelCollection();
		List<String> includedCarModelPatternList = correctionPlanningParameterCarModelCollection.stream()
				.filter(BCcCorrectionPlanningParameterCarModelEO::isIncluded)
				.map(carModelEO -> resolveCarModelPattern(carModelEO.getCarModelCode(), carModelEO.getCarModelExtensionCode()))
				.collect(Collectors.toList());
		List<String> excludedCarModelPatternList = correctionPlanningParameterCarModelCollection.stream()
				.filter(a -> !a.isIncluded())
				.map(carModelEO -> resolveCarModelPattern(carModelEO.getCarModelCode(), carModelEO.getCarModelExtensionCode()))
				.collect(Collectors.toList());

		aCorrectionPlanningParameterCarModelConditionOTO.setIncludedCarModelPatternList(includedCarModelPatternList);
		aCorrectionPlanningParameterCarModelConditionOTO.setExcludedCarModelPatternList(excludedCarModelPatternList);

		return aCorrectionPlanningParameterCarModelConditionOTO;
	}

	private String resolveCarModelPattern(String aCarModelCode, String aCarModelExtensionCode) {
		return aCarModelCode.replace(
				BCsCommonConsts.CORRECTION_PLANNING_PARAMETER_CAR_MODEL_SPACE_DATABASE_CHAR,
				BCsCommonConsts.CORRECTION_PLANNING_PARAMETER_CAR_MODEL_SPACE_CHAR)
				+ BCsCommonConsts.CORRECTION_PLANNING_PARAMETER_CAR_MODEL_DELIMITER
				+ aCarModelExtensionCode.replace(
				BCsCommonConsts.CORRECTION_PLANNING_PARAMETER_CAR_MODEL_SPACE_DATABASE_CHAR,
				BCsCommonConsts.CORRECTION_PLANNING_PARAMETER_CAR_MODEL_SPACE_CHAR);
	}

	/**
	 * Fills {@link BCiCorrectionPlanningParameterDetailOTO}
	 *
	 * @param aCorrectionPlanningParameterDetailOTO OTO to fill
	 * @param aSourceCorrectionPlanningParameterEO Source EO
	 * @param aFieldDescriptorList field descriptor list
	 * @param aNadinActionList nadin action list
	 * @param aPrCodeList pr code list
	 * @param aCustomerCategoryList customer category leaf id set
	 * @param aCarModelConditionOTO car model condition OTO
	 * @param aCorrectionPlanningParameterCreationPermissionLevel creation permission level
	 * @param aCorrectionPlanningParameterModificationPermissionLevel modification permission level
	 * @param aCorrectionPlanningParameterDeletionPermissionLevel deletion permission level
	 * @return filled OTO
	 */
	public BCiCorrectionPlanningParameterDetailOTO fillCorrectionPlanningParameterDetailOTOForNew(
			BCigdCorrectionPlanningParameterDetailOTO aCorrectionPlanningParameterDetailOTO,
			BCcCorrectionPlanningParameterEO aSourceCorrectionPlanningParameterEO,
			List<BCiFieldDescriptorOTO> aFieldDescriptorList,
			List<BCiKeyValueOTO<BCcDataId, String>> aNadinActionList,
			List<String> aPrCodeList,
			List<BCiKeyValueOTO<BCcDataId, String>> aCustomerCategoryList,
			BCiCorrectionPlanningParameterCarModelConditionOTO aCarModelConditionOTO,
			BCnPermissionLevel aCorrectionPlanningParameterCreationPermissionLevel,
			BCnPermissionLevel aCorrectionPlanningParameterModificationPermissionLevel,
			BCnPermissionLevel aCorrectionPlanningParameterDeletionPermissionLevel) {

		if (aSourceCorrectionPlanningParameterEO != null) {

			aCorrectionPlanningParameterDetailOTO.setCorrectionInDays(aSourceCorrectionPlanningParameterEO.getCorrectionInDays());
			aCorrectionPlanningParameterDetailOTO.setValidSince(aSourceCorrectionPlanningParameterEO.getValidSince());
			aCorrectionPlanningParameterDetailOTO.setValidUntil(aSourceCorrectionPlanningParameterEO.getValidUntil());
			aCorrectionPlanningParameterDetailOTO.setActive(aSourceCorrectionPlanningParameterEO.isActive());
			aCorrectionPlanningParameterDetailOTO.setDescription(aSourceCorrectionPlanningParameterEO.getDescription());

			aCorrectionPlanningParameterDetailOTO.setParameterDiscriminator(aSourceCorrectionPlanningParameterEO.getPlanningParameterDiscriminator());
			aCorrectionPlanningParameterDetailOTO.setParameterType(aSourceCorrectionPlanningParameterEO.getPlanningParameterType());
		}
		else {
			aCorrectionPlanningParameterDetailOTO.setCorrectionInDays(null);
			aCorrectionPlanningParameterDetailOTO.setValidSince(null);
			aCorrectionPlanningParameterDetailOTO.setValidUntil(null);
			aCorrectionPlanningParameterDetailOTO.setActive(true);
			aCorrectionPlanningParameterDetailOTO.setDescription(null);

			aCorrectionPlanningParameterDetailOTO.setParameterDiscriminator(null);
			aCorrectionPlanningParameterDetailOTO.setParameterType(null);
		}

		aCorrectionPlanningParameterDetailOTO.setCorrectionPlanningParameterId(null);
		aCorrectionPlanningParameterDetailOTO.setCorrectionPlanningParameterCode(null);
		aCorrectionPlanningParameterDetailOTO.setChangeTimestamp(null);

		aCorrectionPlanningParameterDetailOTO.setFieldDescriptorList(aFieldDescriptorList);
		aCorrectionPlanningParameterDetailOTO.setNadinActionList(aNadinActionList);
		aCorrectionPlanningParameterDetailOTO.setPrCodeList(aPrCodeList);
		aCorrectionPlanningParameterDetailOTO.setCustomerCategoryList(aCustomerCategoryList);
		aCorrectionPlanningParameterDetailOTO.setCarModelCondition(aCarModelConditionOTO);

		aCorrectionPlanningParameterDetailOTO.setCorrectionPlanningParameterCreationPermissionLevel(
				aCorrectionPlanningParameterCreationPermissionLevel);
		aCorrectionPlanningParameterDetailOTO.setCorrectionPlanningParameterModificationPermissionLevel(
				aCorrectionPlanningParameterModificationPermissionLevel);
		aCorrectionPlanningParameterDetailOTO.setCorrectionPlanningParameterDeletionPermissionLevel(
				aCorrectionPlanningParameterDeletionPermissionLevel);

		return aCorrectionPlanningParameterDetailOTO;
	}

	/**
	 * Fills {@link BCiCorrectionPlanningParameterHistoryItemOTO}
	 *
	 * @param aCorrectionPlanningParameterHistoryItemOTO OTO to fill
	 * @param aPlanningParameterHistoryEO planning parameter history EO
	 * @return filled TO
	 */
	public BCigdCorrectionPlanningParameterHistoryItemOTO fillCorrectionPlanningParameterHistoryItemOTO(
			BCigdCorrectionPlanningParameterHistoryItemOTO aCorrectionPlanningParameterHistoryItemOTO,
			BCcCorrectionPlanningParameterHistoryEO aPlanningParameterHistoryEO) {

		String discriminatorCodes;
		if (BCnPlanningParameterDiscriminator.NADIN_ACTION.equals(aPlanningParameterHistoryEO.getPlanningParameterDiscriminator())) {
			discriminatorCodes = aPlanningParameterHistoryEO.getCorrectionPlanningParameterNadinActionHistoryCollection().stream()
					.map(BCcCorrectionPlanningParameterNadinActionHistoryEO::getExternalNadinActionDefinition)
					.map(BCcExternalNadinActionDefinitionEO::getNadinActionCode)
					.collect(Collectors.joining(", "));
		}
		else if (BCnPlanningParameterDiscriminator.PR_CODE.equals(aPlanningParameterHistoryEO.getPlanningParameterDiscriminator())) {
			discriminatorCodes = aPlanningParameterHistoryEO.getCorrectionPlanningParameterPrCodeHistoryCollection().stream()
					.map(BCcCorrectionPlanningParameterPrCodeHistoryEO::getPrCode)
					.collect(Collectors.joining(", "));
		}
		else if (BCnPlanningParameterDiscriminator.CUSTOMER_CATEGORY.equals(aPlanningParameterHistoryEO.getPlanningParameterDiscriminator())) {
			discriminatorCodes = aPlanningParameterHistoryEO.getCorrectionPlanningParameterCustomerCategoryHistoryCollection().stream()
					.map(BCcCorrectionPlanningParameterCustomerCategoryHistoryEO::getCustomerCategory)
					.map(BCcCustomerCategoryEO::getCustomerCategoryName)
					.collect(Collectors.joining(", "));
		}
		else if (BCnPlanningParameterDiscriminator.CAR_MODEL.equals(aPlanningParameterHistoryEO.getPlanningParameterDiscriminator())) {
			Collection<BCcCorrectionPlanningParameterCarModelHistoryEO> carModelHistoryCollection = aPlanningParameterHistoryEO.getCorrectionPlanningParameterCarModelHistoryCollection();
			discriminatorCodes = carModelHistoryCollection.stream()
					.sorted(Comparator.comparing(BCcCorrectionPlanningParameterCarModelHistoryEO::isIncluded).reversed())
					.map(carModelHistoryEO -> (carModelHistoryEO.isIncluded() ? "+" : "-")
							+ resolveCarModelPattern(
							carModelHistoryEO.getCarModelCode(),
							carModelHistoryEO.getCarModelExtensionCode()))
					.collect(Collectors.joining(", "));
		}
		else {
			throw new IllegalStateException("Unknown planning parameter discriminator");
		}

		aCorrectionPlanningParameterHistoryItemOTO.setCorrectionPlanningParameterHistoryId(aPlanningParameterHistoryEO.getCorrectionPlanningParameterHistoryId());
		aCorrectionPlanningParameterHistoryItemOTO.setParameterType(aPlanningParameterHistoryEO.getPlanningParameterType());
		aCorrectionPlanningParameterHistoryItemOTO.setCorrectionInDays(aPlanningParameterHistoryEO.getCorrectionInDays());
		aCorrectionPlanningParameterHistoryItemOTO.setDescription(aPlanningParameterHistoryEO.getDescription());
		aCorrectionPlanningParameterHistoryItemOTO.setActive(aPlanningParameterHistoryEO.isActive());
		aCorrectionPlanningParameterHistoryItemOTO.setParameterDiscriminator(aPlanningParameterHistoryEO.getPlanningParameterDiscriminator());
		aCorrectionPlanningParameterHistoryItemOTO.setValidSince(aPlanningParameterHistoryEO.getValidSince());
		aCorrectionPlanningParameterHistoryItemOTO.setValidUntil(aPlanningParameterHistoryEO.getValidUntil());
		aCorrectionPlanningParameterHistoryItemOTO.setDiscriminatorCodes(discriminatorCodes);
		aCorrectionPlanningParameterHistoryItemOTO.setChangedAt(aPlanningParameterHistoryEO.getChangedAt());
		aCorrectionPlanningParameterHistoryItemOTO.setChangedByUserName(resolveDisplayName(aPlanningParameterHistoryEO.getChangedBy()));

		return aCorrectionPlanningParameterHistoryItemOTO;
	}

	/**
	 * Fills Nadin action key value OTO
	 *
	 * @param aNadinActionKeyValueOTO OTO
	 * @param aExternalNadinActionDefinitionEO nadin nadin action definition EO
	 * @return filled OTO
	 */
	public BCigdNadinActionKeyValueOTO fillNadinActionKeyValueOTO(
			BCigdNadinActionKeyValueOTO aNadinActionKeyValueOTO,
			BCcExternalNadinActionDefinitionEO aExternalNadinActionDefinitionEO) {

		aNadinActionKeyValueOTO.setId(aExternalNadinActionDefinitionEO.getNadinActionDefinitionId());
		aNadinActionKeyValueOTO.setText(aExternalNadinActionDefinitionEO.getNadinActionCode());
		aNadinActionKeyValueOTO.setExternalActionDefinitionCreated(true);

		return aNadinActionKeyValueOTO;
	}

	/**
	 * Fills Nadin action key value OTO
	 *
	 * @param aNadinActionKeyValueOTO OTO
	 * @param aItemId item id
	 * @param aNadinActionCode code
	 * @return filled OTO
	 */
	public BCigdNadinActionKeyValueOTO fillNadinActionKeyValueOTO(
			BCigdNadinActionKeyValueOTO aNadinActionKeyValueOTO,
			BCcDataId aItemId,
			String aNadinActionCode) {

		aNadinActionKeyValueOTO.setId(aItemId);
		aNadinActionKeyValueOTO.setText(aNadinActionCode);
		aNadinActionKeyValueOTO.setExternalActionDefinitionCreated(false);

		return aNadinActionKeyValueOTO;
	}

	/**
	 * Fills {@link BCiKeyValueOTO}
	 *
	 * @param aKeyValueOTO key value OTO
	 * @param aCarModelEO car model
	 * @return filled TO
	 */
	public BCigdKeyValueOTO<BCcDataId, String> fillCarModelKeyValueOTO(
			BCigdKeyValueOTO<BCcDataId, String> aKeyValueOTO,
			BCcCarModelEO aCarModelEO) {

		fillKeyValueOTO(
				aKeyValueOTO,
				aCarModelEO.getCarModelId(),
				BCsCommonUtils.resolveCarModelCode(aCarModelEO.getCarBrand(), aCarModelEO.getCarModelCode()));

		return aKeyValueOTO;
	}

	/**
	 * Fills {@link BCiKeyValueOTO}
	 *
	 * @param aKeyValueOTO key value OTO
	 * @param aTransshipPointEO transship point
	 * @return filled TO
	 */
	public BCigdKeyValueOTO<BCcDataId, String> fillTransshipPointKeyValueOTO(
			BCigdKeyValueOTO<BCcDataId, String> aKeyValueOTO,
			BCcTransshipPointEO aTransshipPointEO) {

		fillKeyValueOTO(
				aKeyValueOTO,
				aTransshipPointEO.getTransshipPointId(),
				aTransshipPointEO.getTransshipPointName());

		return aKeyValueOTO;
	}

	/**
	 * Fills {@link BCiPlanningParametersStatisticsOTO}
	 *
	 * @param aPlanningParametersStatisticsOTO TO to fill
	 * @param aTransportPlanningParameterEO Default Transport Planning Parameter
	 * @param aDefaultTransportPlanningParameterCarCount Default Transport Planning Parameter Car Count
	 * @param aStockPlanningParameterEO Default Stock Planning Parameter
	 * @param aDefaultStockPlanningParameterCarCount Default Stock Planning Parameter Car Count
	 * @return filled TO
	 */
	public BCigdPlanningParametersStatisticsOTO fillPlanningParametersStatistics(
			BCigdPlanningParametersStatisticsOTO aPlanningParametersStatisticsOTO,
			BCcTransportPlanningParameterEO aTransportPlanningParameterEO,
			Long aDefaultTransportPlanningParameterCarCount,
			BCcStockPlanningParameterEO aStockPlanningParameterEO,
			Long aDefaultStockPlanningParameterCarCount) {

		aPlanningParametersStatisticsOTO.setDefaultTransportPlanningParameterId(aTransportPlanningParameterEO.getTransportPlanningParameterId());
		aPlanningParametersStatisticsOTO.setDefaultTransportPlanningParameterCode(aTransportPlanningParameterEO.getTransportPlanningParameterCode());
		aPlanningParametersStatisticsOTO.setDefaultTransportPlanningParameterCarCount(BCsCommonUtils.coalesce(
				aDefaultTransportPlanningParameterCarCount,
				0L).intValue());
		aPlanningParametersStatisticsOTO.setDefaultStockPlanningParameterId(aStockPlanningParameterEO.getStockPlanningParameterId());
		aPlanningParametersStatisticsOTO.setDefaultStockPlanningParameterCode(aStockPlanningParameterEO.getStockPlanningParameterCode());
		aPlanningParametersStatisticsOTO.setDefaultStockPlanningParameterCarCount(BCsCommonUtils.coalesce(
				aDefaultStockPlanningParameterCarCount,
				0L).intValue());

		return aPlanningParametersStatisticsOTO;
	}
}
