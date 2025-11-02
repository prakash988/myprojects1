package com.bcpraha.prj.psafs.bl.facade.protocol.carmodel;

import java.util.List;

import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCiMessageOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiBooleanCellValueOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiIntegerCellValueOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.carmodel.BCiCarModelVersionAssignmentFlatItemOTO;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonTOHelper;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.carmodel.BCiCarModelVersionAssignmentBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.carmodel.BCiCarModelVersionAssignmentCommitResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.carmodel.BCiCarModelVersionAssignmentDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.carmodel.BCiCarModelVersionAssignmentItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.carmodel.BCiCarModelVersionAssignmentModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.carmodel.BCiCarModelVersionAssignmentSummaryDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.carmodel.BCigdCarModelVersionAssignmentBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.carmodel.BCigdCarModelVersionAssignmentCommitResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.carmodel.BCigdCarModelVersionAssignmentDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.carmodel.BCigdCarModelVersionAssignmentItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.carmodel.BCigdCarModelVersionAssignmentModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.carmodel.BCigdCarModelVersionAssignmentSummaryDataOTO;
import com.bcpraha.prj.psafs.dal.eo.car.BCiCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarLineEO;

/**
 * <p>
 * Title: {@link BCcCarModelVersionAssignmentTOHelper}
 * </p>
 * <p>
 * Description: car model version assignment TO helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 12/3/2021 12:29 AM
 */
@Service
public class BCcCarModelVersionAssignmentTOHelper extends BCcCommonTOHelper {

	/**
	 * Fills {@link BCiCarModelVersionAssignmentDetailOTO}
	 *
	 * @param aCarModelVersionAssignmentDetailOTO OTO to fill
	 * @param aCarModelVersionAssignmentTransactionId car model version assignment transaction id
	 * @param aCarModelEO car model
	 * @param aCarModelVersionCount version count
	 * @param aCarModelCount estimated car model count
	 * @param aExternalCarLineEO car line
	 * @param aSummaryData summary data
	 * @param aViewCarModelVersionAssignmentListPermissionLevel view car model version assignment list permission level
	 * @param aCarModelVersionAssignmentModificationPermissionLevel car model version assignment modification permission level
	 * @return filled OTO
	 */
	public BCigdCarModelVersionAssignmentDetailOTO fillCarModelVersionAssignmentDetailOTO(
			BCigdCarModelVersionAssignmentDetailOTO aCarModelVersionAssignmentDetailOTO,
			BCcDataId aCarModelVersionAssignmentTransactionId,
			BCiCarModelEO aCarModelEO,
			Integer aCarModelVersionCount,
			Integer aCarModelCount,
			BCcExternalCarLineEO aExternalCarLineEO,
			BCiCarModelVersionAssignmentSummaryDataOTO aSummaryData,
			BCnPermissionLevel aViewCarModelVersionAssignmentListPermissionLevel,
			BCnPermissionLevel aCarModelVersionAssignmentModificationPermissionLevel) {

		aCarModelVersionAssignmentDetailOTO.setCarModelVersionAssignmentTransactionId(aCarModelVersionAssignmentTransactionId);
		aCarModelVersionAssignmentDetailOTO.setCarModelCode(aCarModelEO.getCarModelCode());
		aCarModelVersionAssignmentDetailOTO.setCarModelName(aCarModelEO.getCarModelName());
		aCarModelVersionAssignmentDetailOTO.setCarModelDefinitionType(aCarModelEO.getCarModelDefinitionType());
		aCarModelVersionAssignmentDetailOTO.setCarModelVersionCount(aCarModelVersionCount);
		aCarModelVersionAssignmentDetailOTO.setCarCount(aCarModelCount);
		aCarModelVersionAssignmentDetailOTO.setCarLineName(aExternalCarLineEO != null ? aExternalCarLineEO.getCarLineName() : null);
		aCarModelVersionAssignmentDetailOTO.setSummaryData(aSummaryData);
		aCarModelVersionAssignmentDetailOTO.setViewCarModelVersionAssignmentListPermissionLevel(
				aViewCarModelVersionAssignmentListPermissionLevel);
		aCarModelVersionAssignmentDetailOTO.setCarModelVersionAssignmentModificationPermissionLevel(
				aCarModelVersionAssignmentModificationPermissionLevel);

		return aCarModelVersionAssignmentDetailOTO;
	}

	/**
	 * Fills {@link BCiCarModelVersionAssignmentSummaryDataOTO}
	 *
	 * @param aCarModelVersionAssignmentSummaryDataOTO OTO to fill
	 * @param aSelectedCarModelVersionCount selected car model version count
	 * @return filled OTO
	 */
	public BCigdCarModelVersionAssignmentSummaryDataOTO fillCarModelVersionAssignmentSummaryDataOTO(
			BCigdCarModelVersionAssignmentSummaryDataOTO aCarModelVersionAssignmentSummaryDataOTO,
			Integer aSelectedCarModelVersionCount) {

		aCarModelVersionAssignmentSummaryDataOTO.setSelectedCarModelVersionCount(aSelectedCarModelVersionCount);

		return aCarModelVersionAssignmentSummaryDataOTO;
	}

	/**
	 * Fills {@link BCiCarModelVersionAssignmentBrowseViewOTO}
	 *
	 * @param aCarModelVersionAssignmentBrowseViewOTO OTO to fill
	 * @param aCarModelVersionAssignmentItemList car model version assignment flat item
	 * @param aSummaryCarModelVersionAssignmentItemOTO summary item
	 * @param aCarModelVersionAssignmentCount car model version assignment count
	 * @param aCarModelVersionListExportPermissionLevel car model version list export permission level
	 * @return filled OTO
	 */
	public BCigdCarModelVersionAssignmentBrowseViewOTO fillCarModelVersionAssignmentBrowseViewOTO(
			BCigdCarModelVersionAssignmentBrowseViewOTO aCarModelVersionAssignmentBrowseViewOTO,
			List<BCiCarModelVersionAssignmentItemOTO> aCarModelVersionAssignmentItemList,
			BCiCarModelVersionAssignmentItemOTO aSummaryCarModelVersionAssignmentItemOTO,
			Long aCarModelVersionAssignmentCount,
			BCnPermissionLevel aCarModelVersionListExportPermissionLevel) {

		fillBaseDataList(aCarModelVersionAssignmentBrowseViewOTO, aCarModelVersionAssignmentItemList, aCarModelVersionAssignmentCount);
		aCarModelVersionAssignmentBrowseViewOTO.setCarModelVersionListExportPermissionLevel(aCarModelVersionListExportPermissionLevel);
		aCarModelVersionAssignmentBrowseViewOTO.setSummaryItem(aSummaryCarModelVersionAssignmentItemOTO);

		return aCarModelVersionAssignmentBrowseViewOTO;
	}

	/**
	 * Fills {@link BCiCarModelVersionAssignmentItemOTO}
	 *
	 * @param aCarModelVersionAssignmentItemOTO OTO to fill
	 * @param aCarModelVersionAssignmentFlatItemOTO car model version assignment flat item
	 * @param aIsSelected is selected
	 * @param aCarCount car count
	 * @return filled OTO
	 */
	public BCigdCarModelVersionAssignmentItemOTO fillCarModelVersionAssignmentItemOTO(
			BCigdCarModelVersionAssignmentItemOTO aCarModelVersionAssignmentItemOTO,
			BCiCarModelVersionAssignmentFlatItemOTO aCarModelVersionAssignmentFlatItemOTO,
			BCiBooleanCellValueOTO aIsSelected,
			BCiIntegerCellValueOTO aCarCount) {

		aCarModelVersionAssignmentItemOTO.setCarModelVersionId(aCarModelVersionAssignmentFlatItemOTO.getCarModelVersionId());
		aCarModelVersionAssignmentItemOTO.setCarModelVersionCode(aCarModelVersionAssignmentFlatItemOTO.getCarModelVersionCode());
		aCarModelVersionAssignmentItemOTO.setCarModelVersionName(aCarModelVersionAssignmentFlatItemOTO.getCarModelVersionName());
		aCarModelVersionAssignmentItemOTO.setState(aCarModelVersionAssignmentFlatItemOTO.getState());
		aCarModelVersionAssignmentItemOTO.setSignificant(aCarModelVersionAssignmentFlatItemOTO.getSignificant());
		aCarModelVersionAssignmentItemOTO.setCarLineCode(aCarModelVersionAssignmentFlatItemOTO.getCarLineCode());
		aCarModelVersionAssignmentItemOTO.setCarLineName(null);
		aCarModelVersionAssignmentItemOTO.setCarBodyCode(aCarModelVersionAssignmentFlatItemOTO.getCarBodyCode());
		aCarModelVersionAssignmentItemOTO.setCarDesignCode(aCarModelVersionAssignmentFlatItemOTO.getCarDesignCode());
		aCarModelVersionAssignmentItemOTO.setCarEngineCode(aCarModelVersionAssignmentFlatItemOTO.getCarEngineCode());
		aCarModelVersionAssignmentItemOTO.setCarGearBoxCode(aCarModelVersionAssignmentFlatItemOTO.getCarGearBoxCode());
		aCarModelVersionAssignmentItemOTO.setCountryCode(aCarModelVersionAssignmentFlatItemOTO.getCountryCode());
		aCarModelVersionAssignmentItemOTO.setCustomerSegmentCode(aCarModelVersionAssignmentFlatItemOTO.getCustomerSegmentCode());
		aCarModelVersionAssignmentItemOTO.setCarModelYearCode(aCarModelVersionAssignmentFlatItemOTO.getCarModelYearCode());
		aCarModelVersionAssignmentItemOTO.setCarModelYearVersionCode(aCarModelVersionAssignmentFlatItemOTO.getCarModelYearVersionCode());
		aCarModelVersionAssignmentItemOTO.setCarUtilizationCode(aCarModelVersionAssignmentFlatItemOTO.getCarUtilizationCode());
		aCarModelVersionAssignmentItemOTO.setCarFuelTypeCode(aCarModelVersionAssignmentFlatItemOTO.getCarFuelTypeCode());
		aCarModelVersionAssignmentItemOTO.setCarTaxCode(aCarModelVersionAssignmentFlatItemOTO.getCarTaxCode());
		aCarModelVersionAssignmentItemOTO.setCommercialCarModelCode(aCarModelVersionAssignmentFlatItemOTO.getCommercialCarModelCode());
		aCarModelVersionAssignmentItemOTO.setCommercialCarModelVersionCode(aCarModelVersionAssignmentFlatItemOTO.getCommercialCarModelVersionCode());
		aCarModelVersionAssignmentItemOTO.setLogisticCarModelVersionCode(aCarModelVersionAssignmentFlatItemOTO.getLogisticCarModelVersionCode());
		aCarModelVersionAssignmentItemOTO.setCarModelSerieCode(aCarModelVersionAssignmentFlatItemOTO.getCarModelSerieCode());
		aCarModelVersionAssignmentItemOTO.setCarModelSpecialSerieCode(aCarModelVersionAssignmentFlatItemOTO.getCarModelSpecialSerieCode());
		aCarModelVersionAssignmentItemOTO.setIsSelected(aIsSelected);
		aCarModelVersionAssignmentItemOTO.setCarCount(aCarCount);
		aCarModelVersionAssignmentItemOTO.setProfitabilityStudyOptionCount(aCarModelVersionAssignmentFlatItemOTO.getProfitabilityStudyOptionCount());
		aCarModelVersionAssignmentItemOTO.setProfitabilityStudyOptionCodes(aCarModelVersionAssignmentFlatItemOTO.getProfitabilityStudyOptionCodes());
		aCarModelVersionAssignmentItemOTO.setChangeTimestamp(
				aCarModelVersionAssignmentFlatItemOTO.getChangeDate() != null
						? aCarModelVersionAssignmentFlatItemOTO.getChangeDate().getTime()
						: null);

		return aCarModelVersionAssignmentItemOTO;
	}

	/**
	 * Fills {@link BCiCarModelVersionAssignmentModificationResultOTO}
	 *
	 * @param aCarModelVersionAssignmentModificationResultOTO OTO to fill
	 * @param aIsSuccess is success
	 * @param aMessageOTO message
	 * @param aCurrentCarModelVersionAssignmentItemOTO current car model version assignment item
	 * @param aSummaryDataOTO summary data
	 * @param aSummaryItemOTO summary item
	 * @return filled OTO
	 */
	public BCigdCarModelVersionAssignmentModificationResultOTO fillCarModelVersionAssignmentModificationResultOTO(
			BCigdCarModelVersionAssignmentModificationResultOTO aCarModelVersionAssignmentModificationResultOTO,
			boolean aIsSuccess,
			BCiMessageOTO aMessageOTO,
			BCiCarModelVersionAssignmentItemOTO aCurrentCarModelVersionAssignmentItemOTO,
			BCiCarModelVersionAssignmentSummaryDataOTO aSummaryDataOTO,
			BCiCarModelVersionAssignmentItemOTO aSummaryItemOTO) {

		aCarModelVersionAssignmentModificationResultOTO.setSuccess(aIsSuccess);
		aCarModelVersionAssignmentModificationResultOTO.setMessage(aMessageOTO);

		aCarModelVersionAssignmentModificationResultOTO.setCurrentCarModelVersionAssignmentItem(aCurrentCarModelVersionAssignmentItemOTO);
		aCarModelVersionAssignmentModificationResultOTO.setSummaryData(aSummaryDataOTO);
		aCarModelVersionAssignmentModificationResultOTO.setSummaryItem(aSummaryItemOTO);
		return aCarModelVersionAssignmentModificationResultOTO;
	}

	/**
	 * Fills {@link BCiCarModelVersionAssignmentCommitResultOTO}
	 *
	 * @param aCarModelVersionAssignmentCommitResultOTO TO to fill
	 * @param aIsSuccess is success
	 * @param aIsForceUpdatePossible is force update possible
	 * @param aMessageOTO message OTO
	 * @param aModificationResultOTO modification result OTO
	 * @param <T> modification result type
	 * @param <S> commit result type
	 * @return Filled OTO
	 */
	public <T extends BCiOutputDataObject, S extends BCigdCarModelVersionAssignmentCommitResultOTO<T>> S fillCarModelVersionAssignmentCommitResultOTO(
			S aCarModelVersionAssignmentCommitResultOTO,
			boolean aIsSuccess,
			boolean aIsForceUpdatePossible,
			BCiMessageOTO aMessageOTO,
			T aModificationResultOTO) {

		fillModificationResultOTO(aCarModelVersionAssignmentCommitResultOTO, aIsSuccess, aMessageOTO);
		aCarModelVersionAssignmentCommitResultOTO.setForceUpdatePossible(aIsForceUpdatePossible);
		aCarModelVersionAssignmentCommitResultOTO.setModificationResult(aModificationResultOTO);

		return aCarModelVersionAssignmentCommitResultOTO;
	}

}
