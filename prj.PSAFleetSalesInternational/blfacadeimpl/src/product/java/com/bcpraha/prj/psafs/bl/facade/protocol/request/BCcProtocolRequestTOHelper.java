package com.bcpraha.prj.psafs.bl.facade.protocol.request;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCcgdKeyValueOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.BCiMessageOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.type.BCcEntityDependentDataId;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelDefinitionType;
import com.bcpraha.prj.psafs.bl.common.context.BCsLocaleContextHolder;
import com.bcpraha.prj.psafs.bl.common.grid.BCnProtocolRequestGridViewType;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnDiscountType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolFinancingType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestCarModelState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnScoringKpiType;
import com.bcpraha.prj.psafs.bl.common.to.protocol.request.BCiProtocolRequestCarModelFlatItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.request.BCiProtocolRequestCarModelItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.request.BCiProtocolRequestItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.request.BCigdProtocolRequestCarModelItemOTO;
import com.bcpraha.prj.psafs.bl.common.util.BCsLocalizedEnumUtils;
import com.bcpraha.prj.psafs.bl.facade.protocol.common.BCcProtocolCommonTOHelper;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiSkippableMessageOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.base.BCiProtocolBenefitOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.base.BCiProtocolPromoCodeOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.discount.BCnProtocolCarModelSelectionType;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.opportunity.BCiOpportunityDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCcgdProtocolRequestContactPersonItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCcgdProtocolRequestDealerInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCcgdProtocolRequestStateItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestAssignmentModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestAssignmentOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestCarModelBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestCarModelDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestCarModelModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestCarModelStateSwitchingResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestCarModelSystemInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestCarModelVersionAssignmentCommitResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestCarPoolCarBrandItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestCarPoolDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestCarPoolItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestContactPersonItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestCreationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestDealerInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestFinancingDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestOverviewItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestOverviewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestProtocolDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestResponsibilityOverviewItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestResponsibilityOverviewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestScoringAdoptionResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestSolicitationCarPoolTotalCountDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestSolicitationDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestSolicitationScoringDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestSolicitationScoringInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestStateItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestStateModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestValidSinceDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestViewDescriptorOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCigdProtocolRequestAssignmentModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCigdProtocolRequestAssignmentOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCigdProtocolRequestBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCigdProtocolRequestCarModelBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCigdProtocolRequestCarModelDefinitionModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCigdProtocolRequestCarModelDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCigdProtocolRequestCarModelModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCigdProtocolRequestCarModelStateSwitchingResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCigdProtocolRequestCarModelSystemInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCigdProtocolRequestCarModelVersionAssignmentCommitResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCigdProtocolRequestCarPoolCarBrandItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCigdProtocolRequestCarPoolDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCigdProtocolRequestCarPoolItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCigdProtocolRequestContactPersonItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCigdProtocolRequestCreationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCigdProtocolRequestDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCigdProtocolRequestDealerInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCigdProtocolRequestDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCigdProtocolRequestFinancingDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCigdProtocolRequestOverviewItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCigdProtocolRequestOverviewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCigdProtocolRequestProtocolDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCigdProtocolRequestResponsibilityOverviewItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCigdProtocolRequestResponsibilityOverviewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCigdProtocolRequestScoringAdoptionResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCigdProtocolRequestSolicitationCarPoolTotalCountDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCigdProtocolRequestSolicitationDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCigdProtocolRequestSolicitationScoringDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCigdProtocolRequestSolicitationScoringInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCigdProtocolRequestStateItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCigdProtocolRequestStateModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCigdProtocolRequestValidSinceDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCigdProtocolRequestViewDescriptorOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCnProtocolRequestCarModelConflictSolutionType;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCnProtocolRequestModifiedDataType;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiOwnerAssignmentFilterOTO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarBrandEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcPromoCodeEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolPromoCodeEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestCarPoolEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestContactPersonEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestSolicitationEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestSolicitationScoringKpiValueEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolSolicitationEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolTypeEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcScoringGroupProtocolTypeEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcScoringKpiValueEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcCurrencyEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCcProtocolRequestTOHelper}
 * </p>
 * <p>
 * Description: protocol request TO helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 11/20/2020 9:43 AM
 */
@Service
public class BCcProtocolRequestTOHelper extends BCcProtocolCommonTOHelper {

	/**
	 * @param aProtocolRequestBrowseViewOTO OTO to fill
	 * @param aProtocolRequestItemList protocol request item list
	 * @param aProtocolRequestCount protocol request count
	 * @param aUserEO responsible user
	 * @param aProtocolRequestListExportPermissionLevel the permission level
	 * @return filled OTO
	 */
	public BCigdProtocolRequestBrowseViewOTO fillProtocolRequestBrowseViewOTO(
			BCigdProtocolRequestBrowseViewOTO aProtocolRequestBrowseViewOTO,
			List<BCiProtocolRequestItemOTO> aProtocolRequestItemList,
			Long aProtocolRequestCount,
			BCcUserEO aUserEO, BCnPermissionLevel aProtocolRequestListExportPermissionLevel) {

		fillBaseDataList(aProtocolRequestBrowseViewOTO, aProtocolRequestItemList, aProtocolRequestCount);

		aProtocolRequestBrowseViewOTO.setResponsibleUser(createUserOTO(aUserEO));
		aProtocolRequestBrowseViewOTO.setProtocolRequestListExportPermissionLevel(aProtocolRequestListExportPermissionLevel);

		return aProtocolRequestBrowseViewOTO;
	}

	/**
	 * Fills {@link BCiProtocolRequestOverviewItemOTO}
	 *
	 * @param aProtocolRequestOverviewItemOTO TO to fill
	 * @param aProtocolRequestState request state
	 * @param aProtocolRequestCount request count
	 * @param aGridViewType grid view type
	 * @return Filled OTO
	 */
	public BCigdProtocolRequestOverviewItemOTO fillProtocolRequestOverviewItemOTO(
			BCigdProtocolRequestOverviewItemOTO aProtocolRequestOverviewItemOTO,
			BCnProtocolRequestState aProtocolRequestState,
			Integer aProtocolRequestCount,
			BCnProtocolRequestGridViewType aGridViewType) {

		aProtocolRequestOverviewItemOTO.setState(aProtocolRequestState);
		aProtocolRequestOverviewItemOTO.setCount(aProtocolRequestCount);
		aProtocolRequestOverviewItemOTO.setGridViewType(aGridViewType);

		return aProtocolRequestOverviewItemOTO;
	}

	/**
	 * Fills {@link BCiProtocolRequestOverviewOTO}
	 *
	 * @param aProtocolRequestOverviewOTO TO to fill
	 * @param aOwnerAssignmentFilterOTO owner assignment filter OTO
	 * @param aOneDayOldProtocolRequestsOverviewItemOTO request item
	 * @param aTwoDaysOldProtocolRequestsOverviewItemOTO request item
	 * @param aThreeDaysOldProtocolRequestsOverviewItemOTO request item
	 * @param aMoreDaysOldProtocolRequestsOverviewItemOTO request item
	 * @param aProtocolRequestStatusOverviewList request item list
	 * @param aProtocolRequestListViewingPermissionLevel permission
	 * @return Filled TO
	 */
	public BCigdProtocolRequestOverviewOTO fillProtocolRequestOverviewOTO(
			BCigdProtocolRequestOverviewOTO aProtocolRequestOverviewOTO,
			BCiOwnerAssignmentFilterOTO aOwnerAssignmentFilterOTO,
			BCiProtocolRequestOverviewItemOTO aOneDayOldProtocolRequestsOverviewItemOTO,
			BCiProtocolRequestOverviewItemOTO aTwoDaysOldProtocolRequestsOverviewItemOTO,
			BCiProtocolRequestOverviewItemOTO aThreeDaysOldProtocolRequestsOverviewItemOTO,
			BCiProtocolRequestOverviewItemOTO aMoreDaysOldProtocolRequestsOverviewItemOTO,
			List<BCiProtocolRequestOverviewItemOTO> aProtocolRequestStatusOverviewList,
			BCnPermissionLevel aProtocolRequestListViewingPermissionLevel) {

		aProtocolRequestOverviewOTO.setOwnerAssignmentFilter(aOwnerAssignmentFilterOTO);
		aProtocolRequestOverviewOTO.setOneDayOldProtocolRequests(aOneDayOldProtocolRequestsOverviewItemOTO);
		aProtocolRequestOverviewOTO.setTwoDaysOldProtocolRequests(aTwoDaysOldProtocolRequestsOverviewItemOTO);
		aProtocolRequestOverviewOTO.setThreeDaysOldProtocolRequests(aThreeDaysOldProtocolRequestsOverviewItemOTO);
		aProtocolRequestOverviewOTO.setMoreDaysOldProtocolRequests(aMoreDaysOldProtocolRequestsOverviewItemOTO);
		aProtocolRequestOverviewOTO.setProtocolRequestStatusOverviewList(aProtocolRequestStatusOverviewList);

		aProtocolRequestOverviewOTO.setViewProtocolRequestListPermissionLevel(aProtocolRequestListViewingPermissionLevel);

		return aProtocolRequestOverviewOTO;
	}

	/**
	 * Fills {@link BCiProtocolRequestResponsibilityOverviewItemOTO}
	 *
	 * @param aProtocolRequestResponsibilityOverviewItemOTO TO to fill
	 * @param aProtocolRequestCount request count
	 * @param aGridViewType grid view type
	 * @return Filled OTO
	 */
	public BCigdProtocolRequestResponsibilityOverviewItemOTO fillProtocolRequestResponsibilityOverviewItemOTO(
			BCigdProtocolRequestResponsibilityOverviewItemOTO aProtocolRequestResponsibilityOverviewItemOTO,
			Integer aProtocolRequestCount,
			BCnProtocolRequestGridViewType aGridViewType) {

		aProtocolRequestResponsibilityOverviewItemOTO.setCount(aProtocolRequestCount);
		aProtocolRequestResponsibilityOverviewItemOTO.setGridViewType(aGridViewType);

		return aProtocolRequestResponsibilityOverviewItemOTO;
	}

	/**
	 * Fills {@link BCiProtocolRequestResponsibilityOverviewOTO}
	 *
	 * @param aProtocolRequestResponsibilityOverviewOTO TO to fill
	 * @param aUserEO user EO
	 * @param aOneDayOldProtocolRequestsOverviewItemOTO request item
	 * @param aTwoDaysOldProtocolRequestsOverviewItemOTO request item
	 * @param aThreeDaysOldProtocolRequestsOverviewItemOTO request item
	 * @param aMoreDaysOldProtocolRequestsOverviewItemOTO request item
	 * @param aProtocolRequestListViewingPermissionLevel permission
	 * @return Filled TO
	 */
	public BCigdProtocolRequestResponsibilityOverviewOTO fillProtocolRequestResponsibilityOverviewOTO(
			BCigdProtocolRequestResponsibilityOverviewOTO aProtocolRequestResponsibilityOverviewOTO,
			BCcUserEO aUserEO,
			BCiProtocolRequestResponsibilityOverviewItemOTO aOneDayOldProtocolRequestsOverviewItemOTO,
			BCiProtocolRequestResponsibilityOverviewItemOTO aTwoDaysOldProtocolRequestsOverviewItemOTO,
			BCiProtocolRequestResponsibilityOverviewItemOTO aThreeDaysOldProtocolRequestsOverviewItemOTO,
			BCiProtocolRequestResponsibilityOverviewItemOTO aMoreDaysOldProtocolRequestsOverviewItemOTO,
			BCnPermissionLevel aProtocolRequestListViewingPermissionLevel) {

		aProtocolRequestResponsibilityOverviewOTO.setResponsibleUser(createUserOTO(aUserEO));
		aProtocolRequestResponsibilityOverviewOTO.setOneDayOldProtocolRequests(aOneDayOldProtocolRequestsOverviewItemOTO);
		aProtocolRequestResponsibilityOverviewOTO.setTwoDaysOldProtocolRequests(aTwoDaysOldProtocolRequestsOverviewItemOTO);
		aProtocolRequestResponsibilityOverviewOTO.setThreeDaysOldProtocolRequests(aThreeDaysOldProtocolRequestsOverviewItemOTO);
		aProtocolRequestResponsibilityOverviewOTO.setMoreDaysOldProtocolRequests(aMoreDaysOldProtocolRequestsOverviewItemOTO);

		aProtocolRequestResponsibilityOverviewOTO.setViewProtocolRequestListPermissionLevel(aProtocolRequestListViewingPermissionLevel);

		return aProtocolRequestResponsibilityOverviewOTO;
	}

	/**
	 * Fills {@link BCiProtocolRequestCreationResultOTO}
	 *
	 * @param aProtocolRequestCreationResultOTO TO to fill
	 * @param aIsValidSinceNeeded flag
	 * @param aMinimalValidSince min valid since
	 * @param aMaximalValidSince max valid since
	 * @param aProtocolRequestViewDescriptorOTO view descriptor for new request
	 * @return filled OTO
	 */
	public BCigdProtocolRequestCreationResultOTO fillProtocolRequestCreationResultOTO(
			BCigdProtocolRequestCreationResultOTO aProtocolRequestCreationResultOTO,
			boolean aIsValidSinceNeeded,
			Date aMinimalValidSince,
			Date aMaximalValidSince,
			BCiProtocolRequestViewDescriptorOTO aProtocolRequestViewDescriptorOTO) {

		aProtocolRequestCreationResultOTO.setValidSinceNeeded(aIsValidSinceNeeded);
		aProtocolRequestCreationResultOTO.setMinimalValidSince(aMinimalValidSince);
		aProtocolRequestCreationResultOTO.setMaximalValidSince(aMaximalValidSince);
		aProtocolRequestCreationResultOTO.setProtocolRequestViewDescriptor(aProtocolRequestViewDescriptorOTO);

		return aProtocolRequestCreationResultOTO;
	}

	/**
	 * Fills {@link BCiProtocolRequestViewDescriptorOTO}
	 *
	 * @param aProtocolRequestViewDescriptorOTO OTO to fill
	 * @param aProtocolRequestEO the protocol request EO
	 * @param aIsExtendedTitle title should be extended (HH:MM)
	 * @return Filled OTO
	 */
	public BCigdProtocolRequestViewDescriptorOTO fillProtocolRequestViewDescriptorOTO(
			BCigdProtocolRequestViewDescriptorOTO aProtocolRequestViewDescriptorOTO,
			BCcProtocolRequestEO aProtocolRequestEO,
			boolean aIsExtendedTitle) {

		String title = BCsLocalizator.getText(aProtocolRequestEO.getProtocolRequestType().getLocalizationKey());

		String createdAtValue;
		if (aIsExtendedTitle) {
			createdAtValue = BCsCommonUtils.formatShortDateAndTime(
					aProtocolRequestEO.getCreatedAt(),
					BCsLocaleContextHolder.getTimeZone(),
					BCsLocaleContextHolder.getLocale());
		}
		else {
			createdAtValue = BCsCommonUtils.formatShortDate(
					aProtocolRequestEO.getCreatedAt(),
					BCsLocaleContextHolder.getTimeZone(),
					BCsLocaleContextHolder.getLocale());
		}

		title = title + " " + createdAtValue;

		Object value = BCcEntityDependentDataId.resolveDataIdValue(aProtocolRequestEO.getProtocolRequestId());
		String protocolRequestIdent = "protocolRequest" + value;

		aProtocolRequestViewDescriptorOTO.setProtocolRequestId(aProtocolRequestEO.getProtocolRequestId());
		aProtocolRequestViewDescriptorOTO.setProtocolRequestIdent(protocolRequestIdent);
		aProtocolRequestViewDescriptorOTO.setTitle(title);
		aProtocolRequestViewDescriptorOTO.setProtocolRequestType(aProtocolRequestEO.getProtocolRequestType());

		return aProtocolRequestViewDescriptorOTO;
	}

	/**
	 * Fills {@link BCiProtocolRequestDataOTO}
	 *
	 * @param aProtocolRequestDataOTO OTO to fill
	 * @param aProtocolRequestEO protocol request EO
	 * @param aProtocolRequestFinancingDataOTO financing data OTO
	 * @param aProtocolRequestScoringDataOTO protocol request scoring data OTO
	 * @param aProtocolRequestDeletionPermissionLevel protocol request deletion permission level
	 * @param aProtocolRequestStateModificationPermissionLevel the permission level
	 * @param aProtocolRequestResponsibleUserFieldPermissionLevel the permission level
	 * @param aProtocolRequestResponsibleUserGroupFieldPermissionLevel the permission level
	 * @param aProtocolRequestAssignmentModificationPermissionLevel the permission level
	 * @param aViewProtocolRequestDealerInfoPermissionLevel the permission level
	 * @param aViewProtocolRequestScoringDataPermissionLevel the permission level
	 * @param aViewProtocolRequestProtocolDataPermissionLevel the permission level
	 * @param aViewProtocolRequestCarModelListPermissionLevel the permission level
	 * @param aViewProfitabilityStudyDataPermissionLevel the permission level
	 * @param aViewProtocolRequestSolicitationDataPermissionLevel the permission level
	 * @return Filled OTO
	 */
	public BCigdProtocolRequestDataOTO fillProtocolRequestDataOTO(
			BCigdProtocolRequestDataOTO aProtocolRequestDataOTO,
			BCcProtocolRequestEO aProtocolRequestEO,
			BCiProtocolRequestFinancingDataOTO aProtocolRequestFinancingDataOTO,
			BCiProtocolRequestSolicitationScoringDataOTO aProtocolRequestScoringDataOTO,
			BCnPermissionLevel aProtocolRequestDeletionPermissionLevel,
			BCnPermissionLevel aProtocolRequestStateModificationPermissionLevel,
			BCnPermissionLevel aProtocolRequestResponsibleUserFieldPermissionLevel,
			BCnPermissionLevel aProtocolRequestResponsibleUserGroupFieldPermissionLevel,
			BCnPermissionLevel aProtocolRequestAssignmentModificationPermissionLevel,
			BCnPermissionLevel aViewProtocolRequestDealerInfoPermissionLevel,
			BCnPermissionLevel aViewProtocolRequestScoringDataPermissionLevel,
			BCnPermissionLevel aViewProtocolRequestProtocolDataPermissionLevel,
			BCnPermissionLevel aViewProtocolRequestCarModelListPermissionLevel,
			BCnPermissionLevel aViewProfitabilityStudyDataPermissionLevel,
			BCnPermissionLevel aViewProtocolRequestSolicitationDataPermissionLevel) {

		BCcProtocolBaseConditionEO protocolBaseConditionEO = aProtocolRequestEO.getProtocolBaseCondition();
		BCcProtocolTypeEO protocolTypeEO = protocolBaseConditionEO.getProtocolType();

		BCcProtocolEO protocolEO = aProtocolRequestEO.getProtocol();
		String promoCodes = protocolEO.getProtocolPromoCodeCollection().stream()
				.map(aProtocolPromoCodeEO -> aProtocolPromoCodeEO.getPromoCode().getPromoCode())
				.sorted()
				.collect(Collectors.joining(", "));

		Date validSince = protocolBaseConditionEO.getValidSince();
		Date validUntil = protocolBaseConditionEO.getValidUntil();

		TimeZone timeZone = BCsLocaleContextHolder.getTimeZone();
		Locale locale = BCsLocaleContextHolder.getLocale();

		String formattedSince = BCsCommonUtils.formatShortDate(validSince, timeZone, locale);
		String formattedUntil = BCsCommonUtils.formatShortDate(validUntil, timeZone, locale);
		String validityPeriod = formattedSince + " - " + formattedUntil;

		BCiProtocolRequestDealerInfoOTO dealerInfoOTO;
		if (BCnPermissionLevel.HIDDEN.equals(aViewProtocolRequestDealerInfoPermissionLevel)) {
			dealerInfoOTO = null;
		}
		else {
			dealerInfoOTO = fillProtocolRequestDealerInfoOTO(new BCcgdProtocolRequestDealerInfoOTO(), aProtocolRequestEO.getDealer());
		}

		Map<BCnProtocolRequestModifiedDataType, Boolean> protocolRequestModifiedDataMap = new HashMap<>();
		Arrays.stream(BCnProtocolRequestModifiedDataType.values()).forEach(e -> {
			boolean dataChanged = false;
			if (BCnProtocolRequestModifiedDataType.PROTOCOL_DATA.equals(e)) {
				dataChanged = aProtocolRequestEO.isProtocolDataChanged();
			}
			else if (BCnProtocolRequestModifiedDataType.PROTOCOL_CAR_MODEL_DATA.equals(e)) {
				dataChanged = aProtocolRequestEO.isProtocolCarModelDataChanged();
			}
			else if (BCnProtocolRequestModifiedDataType.PROFITABILITY_STUDY_DATA.equals(e)) {
				dataChanged = aProtocolRequestEO.getCurrentProfitabilityStudy() != null || aProtocolRequestEO.getCurrentFinancialApproval() != null;
			}
			protocolRequestModifiedDataMap.put(e, dataChanged);
		});

		aProtocolRequestDataOTO.setProtocolRequestId(aProtocolRequestEO.getProtocolRequestId());
		aProtocolRequestDataOTO.setProtocolRequestCode(aProtocolRequestEO.getProtocolRequestCode());
		aProtocolRequestDataOTO.setProtocolRequestType(aProtocolRequestEO.getProtocolRequestType());
		aProtocolRequestDataOTO.setCreatedByUserName(resolveDisplayName(aProtocolRequestEO.getCreatedBy()));
		aProtocolRequestDataOTO.setCreatedAt(aProtocolRequestEO.getCreatedAt());
		aProtocolRequestDataOTO.setChangedByUserName(resolveDisplayName(aProtocolRequestEO.getChangedBy()));
		aProtocolRequestDataOTO.setChangedAt(aProtocolRequestEO.getChangedAt());
		aProtocolRequestDataOTO.setProtocolTypeName(protocolTypeEO.getProtocolTypeName());
		aProtocolRequestDataOTO.setValidityPeriod(validityPeriod);
		aProtocolRequestDataOTO.setPromoCodes(promoCodes);
		aProtocolRequestDataOTO.setProtocolBuybackType(protocolTypeEO.getProtocolBuybackType());

		aProtocolRequestDataOTO.setProtocolRequestState(aProtocolRequestEO.getProtocolRequestState());
		aProtocolRequestDataOTO.setResponsibleUser(createUserOTO(aProtocolRequestEO.getResponsibleUser()));
		aProtocolRequestDataOTO.setResponsibleUserGroup(aProtocolRequestEO.getResponsibleUserGroup());
		aProtocolRequestDataOTO.setComment(aProtocolRequestEO.getComment());
		aProtocolRequestDataOTO.setProtocolRequestFinancingData(aProtocolRequestFinancingDataOTO);
		aProtocolRequestDataOTO.setDealerInfo(dealerInfoOTO);
		aProtocolRequestDataOTO.setProtocolRequestScoringData(aProtocolRequestScoringDataOTO);

		aProtocolRequestDataOTO.setCarModelSetInconsistencyWarning(Boolean.TRUE.equals(aProtocolRequestEO.getCarModelSetInconsistent()));
		aProtocolRequestDataOTO.setProtocolRequestModifiedDataMap(protocolRequestModifiedDataMap);

		aProtocolRequestDataOTO.setChangeTimestamp(aProtocolRequestEO.getChangeTimestamp());

		aProtocolRequestDataOTO.setProtocolRequestDeletionPermissionLevel(aProtocolRequestDeletionPermissionLevel);

		aProtocolRequestDataOTO.setProtocolRequestStateModificationPermissionLevel(aProtocolRequestStateModificationPermissionLevel);
		aProtocolRequestDataOTO.setProtocolRequestResponsibleUserFieldPermissionLevel(aProtocolRequestResponsibleUserFieldPermissionLevel);
		aProtocolRequestDataOTO.setProtocolRequestResponsibleUserGroupFieldPermissionLevel(
				aProtocolRequestResponsibleUserGroupFieldPermissionLevel);
		aProtocolRequestDataOTO.setProtocolRequestAssignmentModificationPermissionLevel(aProtocolRequestAssignmentModificationPermissionLevel);
		aProtocolRequestDataOTO.setViewProtocolRequestDealerInfoPermissionLevel(aViewProtocolRequestDealerInfoPermissionLevel);
		aProtocolRequestDataOTO.setViewProtocolRequestScoringDataPermissionLevel(aViewProtocolRequestScoringDataPermissionLevel);

		aProtocolRequestDataOTO.setViewProtocolRequestProtocolDataViewingPermissionLevel(aViewProtocolRequestProtocolDataPermissionLevel);
		aProtocolRequestDataOTO.setViewProtocolRequestCarModelListPermissionLevel(aViewProtocolRequestCarModelListPermissionLevel);
		aProtocolRequestDataOTO.setViewProfitabilityStudyDataPermissionLevel(aViewProfitabilityStudyDataPermissionLevel);
		aProtocolRequestDataOTO.setViewProtocolRequestSolicitationDataPermissionLevel(aViewProtocolRequestSolicitationDataPermissionLevel);

		return aProtocolRequestDataOTO;
	}

	/**
	 * Fills {@link BCiProtocolRequestSolicitationScoringInfoOTO}
	 *
	 * @param aProtocolRequestSolicitationScoringInfoOTO TO to fill
	 * @param aProtocolRequestSolicitationEO protocol solicitation EO
	 * @param aScoringGroupProtocolTypeEO scoring level
	 * @param aProtocolRequestViewingPermissionLevel protocol request viewing permission level
	 * @return filled TO
	 */
	public BCigdProtocolRequestSolicitationScoringInfoOTO fillProtocolRequestSolicitationScoringInfoOTO(
			BCigdProtocolRequestSolicitationScoringInfoOTO aProtocolRequestSolicitationScoringInfoOTO,
			BCcProtocolRequestSolicitationEO aProtocolRequestSolicitationEO,
			BCcScoringGroupProtocolTypeEO aScoringGroupProtocolTypeEO,
			BCnPermissionLevel aProtocolRequestViewingPermissionLevel) {

		List<BigDecimal> pointList = new ArrayList<>();
		BigDecimal totalPoints = BigDecimal.ZERO;

		Map<BCnScoringKpiType, BigDecimal> pointMap = aProtocolRequestSolicitationEO.getProtocolRequestSolicitationScoringKpiValueCollection().stream().map(
				BCcProtocolRequestSolicitationScoringKpiValueEO::getScoringKpiValue).collect(
				Collectors.toMap(e -> e.getScoringKpiVersion().getScoringKpi().getScoringKpiType(), BCcScoringKpiValueEO::getPoints));

		for (BCnScoringKpiType scoringKpiType : BCnScoringKpiType.values()) {
			BigDecimal points = pointMap.getOrDefault(scoringKpiType, BigDecimal.ZERO);
			totalPoints = BCsCommonUtils.sumBigDecimals(totalPoints, points);
			pointList.add(points);
		}

		aProtocolRequestSolicitationScoringInfoOTO.setProtocolId(aProtocolRequestSolicitationEO.getProtocol().getProtocolId());
		aProtocolRequestSolicitationScoringInfoOTO.setProtocolRequestId(aProtocolRequestSolicitationEO.getProtocolRequestId());
		aProtocolRequestSolicitationScoringInfoOTO.setProtocolRequestCode(aProtocolRequestSolicitationEO.getProtocolRequestCode());
		aProtocolRequestSolicitationScoringInfoOTO.setPointList(pointList);
		aProtocolRequestSolicitationScoringInfoOTO.setTotalPointCount(totalPoints);
		aProtocolRequestSolicitationScoringInfoOTO.setScoringLevel(
				aScoringGroupProtocolTypeEO != null ? aScoringGroupProtocolTypeEO.getScoringLevel() : null);

		aProtocolRequestSolicitationScoringInfoOTO.setProtocolRequestViewingPermissionLevel(aProtocolRequestViewingPermissionLevel);

		return aProtocolRequestSolicitationScoringInfoOTO;
	}

	/**
	 * Fills {@link BCiProtocolRequestSolicitationScoringDataOTO}
	 *
	 * @param aProtocolRequestSolicitationScoringDataOTO protocol request solicitation scoring data OTO
	 * @param aCustomerReferenceProtocolRequestSolicitationScoringInfoOTO customer reference protocol request solicitation scoring info OTO
	 * @param aProtocolRequestSolicitationScoringInfoOTO protocol request solicitation scoring info OTO
	 * @param aProtocolRequestSolicitationScoringAdoptionPermissionLevel permission level
	 * @return filled TO
	 */
	public BCigdProtocolRequestSolicitationScoringDataOTO fillProtocolRequestSolicitationScoringDataOTO(
			BCigdProtocolRequestSolicitationScoringDataOTO aProtocolRequestSolicitationScoringDataOTO,
			BCiProtocolRequestSolicitationScoringInfoOTO aCustomerReferenceProtocolRequestSolicitationScoringInfoOTO,
			BCiProtocolRequestSolicitationScoringInfoOTO aProtocolRequestSolicitationScoringInfoOTO,
			BCnPermissionLevel aProtocolRequestSolicitationScoringAdoptionPermissionLevel) {

		aProtocolRequestSolicitationScoringDataOTO.setCustomerReferenceProtocolRequestSolicitationScoringInfo(
				aCustomerReferenceProtocolRequestSolicitationScoringInfoOTO);
		aProtocolRequestSolicitationScoringDataOTO.setProtocolRequestSolicitationScoringInfo(
				aProtocolRequestSolicitationScoringInfoOTO);
		aProtocolRequestSolicitationScoringDataOTO.setProtocolRequestSolicitationScoringAdoptionPermissionLevel(
				aProtocolRequestSolicitationScoringAdoptionPermissionLevel);

		return aProtocolRequestSolicitationScoringDataOTO;
	}

	/**
	 * Fills {@link BCiProtocolRequestScoringAdoptionResultOTO}
	 *
	 * @param aProtocolRequestScoringAdoptionResultOTO TO to fill
	 * @param aIsSuccess is success
	 * @param aMessageOTO message OTO
	 * @param aProtocolRequestEO protocol request
	 * @return Filled TO
	 */
	public BCigdProtocolRequestScoringAdoptionResultOTO fillProtocolRequestScoringAdoptionResultOTO(
			BCigdProtocolRequestScoringAdoptionResultOTO aProtocolRequestScoringAdoptionResultOTO,
			boolean aIsSuccess,
			BCiMessageOTO aMessageOTO,
			BCcProtocolRequestEO aProtocolRequestEO) {

		fillModificationResultOTO(aProtocolRequestScoringAdoptionResultOTO, aIsSuccess, aMessageOTO);
		aProtocolRequestScoringAdoptionResultOTO.setProtocolId(aProtocolRequestEO.getProtocol().getProtocolId());
		aProtocolRequestScoringAdoptionResultOTO.setProtocolRequestId(aProtocolRequestEO.getProtocolRequestId());

		return aProtocolRequestScoringAdoptionResultOTO;
	}

	/**
	 * Fils {@link BCiProtocolRequestFinancingDataOTO}
	 *
	 * @param aProtocolRequestFinancingDataOTO TO to fill
	 * @param aProtocolRequestEO protocol request EO
	 * @param aProtocolRequestFinancingTypeModificationPermissionLevel permission
	 * @return Filled OTO
	 */
	public BCigdProtocolRequestFinancingDataOTO fillProtocolRequestFinancingDataOTO(
			BCigdProtocolRequestFinancingDataOTO aProtocolRequestFinancingDataOTO,
			BCcProtocolRequestEO aProtocolRequestEO,
			BCnPermissionLevel aProtocolRequestFinancingTypeModificationPermissionLevel) {

		aProtocolRequestFinancingDataOTO.setFinancingModeName(null);
		aProtocolRequestFinancingDataOTO.setProtocolFinancingType(aProtocolRequestEO.getProtocol().getProtocolFinancingType());
		aProtocolRequestFinancingDataOTO.setProtocolFinancingTypeWarning(false);
		aProtocolRequestFinancingDataOTO.setProtocolRequestFinancingTypeModificationPermissionLevel(
				aProtocolRequestFinancingTypeModificationPermissionLevel);

		return aProtocolRequestFinancingDataOTO;
	}

	/**
	 * Fils {@link BCiProtocolRequestFinancingDataOTO}
	 *
	 * @param aProtocolRequestFinancingDataOTO TO to fill
	 * @param aProtocolRequestEO protocol request EO
	 * @param aProtocolRequestFinancingTypeModificationPermissionLevel permission
	 * @return Filled OTO
	 */
	public BCigdProtocolRequestFinancingDataOTO fillProtocolRequestFinancingDataOTO(
			BCigdProtocolRequestFinancingDataOTO aProtocolRequestFinancingDataOTO,
			BCcProtocolRequestSolicitationEO aProtocolRequestEO,
			BCnPermissionLevel aProtocolRequestFinancingTypeModificationPermissionLevel) {

		BCcProtocolEO protocolEO = aProtocolRequestEO.getProtocol();
		boolean showWarning = !BCnProtocolFinancingType.CAN_BE_F2M_PROTOCOL.equals(protocolEO.getProtocolFinancingType())
				&& !BCsObjectUtils.objectsEqual(protocolEO.getProtocolFinancingType(), aProtocolRequestEO.getSolicitationProtocolFinancingType());

		aProtocolRequestFinancingDataOTO.setFinancingModeName(aProtocolRequestEO.getFinancingModeName());
		aProtocolRequestFinancingDataOTO.setProtocolFinancingType(aProtocolRequestEO.getSolicitationProtocolFinancingType());
		aProtocolRequestFinancingDataOTO.setProtocolFinancingTypeWarning(showWarning);
		aProtocolRequestFinancingDataOTO.setProtocolRequestFinancingTypeModificationPermissionLevel(
				aProtocolRequestFinancingTypeModificationPermissionLevel);

		return aProtocolRequestFinancingDataOTO;
	}

	/**
	 * Fills {@link BCiProtocolRequestDealerInfoOTO}
	 *
	 * @param aProtocolRequestDealerInfoOTO OTO to fill
	 * @param aDealerEO the source data
	 * @return filled OTO
	 */
	public BCigdProtocolRequestDealerInfoOTO fillProtocolRequestDealerInfoOTO(
			BCigdProtocolRequestDealerInfoOTO aProtocolRequestDealerInfoOTO,
			BCcDealerEO aDealerEO) {

		aProtocolRequestDealerInfoOTO.setDealerNumber(aDealerEO.getDealerNumber());
		aProtocolRequestDealerInfoOTO.setDealerName(aDealerEO.getDealerName());
		aProtocolRequestDealerInfoOTO.setCity(aDealerEO.getCity());

		return aProtocolRequestDealerInfoOTO;
	}

	/**
	 * Fills {@link BCiProtocolRequestContactPersonItemOTO}
	 *
	 * @param aProtocolRequestContactPersonItemOTO OTO to fill
	 * @param aProtocolRequestContactPersonEO protocol request contact person
	 * @return filled OTO
	 */
	public BCigdProtocolRequestContactPersonItemOTO fillProtocolRequestContactPersonItemOTO(
			BCigdProtocolRequestContactPersonItemOTO aProtocolRequestContactPersonItemOTO,
			BCcProtocolRequestContactPersonEO aProtocolRequestContactPersonEO) {

		String name = BCsCommonUtils.resolveDisplayName(
				aProtocolRequestContactPersonEO.getFirstName(),
				aProtocolRequestContactPersonEO.getLastName());

		aProtocolRequestContactPersonItemOTO.setContactPersonId(aProtocolRequestContactPersonEO.getProtocolRequestDealerPersonId());
		aProtocolRequestContactPersonItemOTO.setSalutation(aProtocolRequestContactPersonEO.getSalutation());
		aProtocolRequestContactPersonItemOTO.setName(name);
		aProtocolRequestContactPersonItemOTO.setJobName(aProtocolRequestContactPersonEO.getJobName());
		aProtocolRequestContactPersonItemOTO.setPhone(aProtocolRequestContactPersonEO.getPhone());
		aProtocolRequestContactPersonItemOTO.setMobile(aProtocolRequestContactPersonEO.getMobile());
		aProtocolRequestContactPersonItemOTO.setEmail(aProtocolRequestContactPersonEO.getEmail());

		return aProtocolRequestContactPersonItemOTO;
	}

	/**
	 * Fills {@link BCiProtocolRequestCarPoolDataOTO}
	 *
	 * @param aProtocolRequestCarPoolDataOTO OTO to fill
	 * @param aCarBrandList car brand list
	 * @param aTotalItemOTO total item OTO
	 * @param aCarPoolTotalCountDataOTO total count data
	 * @return filled OTO
	 */
	public BCigdProtocolRequestCarPoolDataOTO fillProtocolRequestCarPoolDataOTO(
			BCigdProtocolRequestCarPoolDataOTO aProtocolRequestCarPoolDataOTO,
			List<BCiProtocolRequestCarPoolCarBrandItemOTO> aCarBrandList,
			BCiProtocolRequestCarPoolItemOTO aTotalItemOTO,
			BCiProtocolRequestSolicitationCarPoolTotalCountDataOTO aCarPoolTotalCountDataOTO) {

		aProtocolRequestCarPoolDataOTO.setCarBrandList(aCarBrandList);
		aProtocolRequestCarPoolDataOTO.setTotalItem(aTotalItemOTO);
		aProtocolRequestCarPoolDataOTO.setCarPoolTotalCountData(aCarPoolTotalCountDataOTO);

		return aProtocolRequestCarPoolDataOTO;
	}

	/**
	 * Fills {@link BCiProtocolRequestSolicitationCarPoolTotalCountDataOTO}
	 *
	 * @param aProtocolRequestSolicitationCarPoolTotalCountDataOTO TO to fill
	 * @param aProtocolRequestSolicitationEO protocol request solicitation EO
	 * @param aCarPoolTotalCountModificationPermissionLevel permission level
	 * @return filled TO
	 */
	public BCigdProtocolRequestSolicitationCarPoolTotalCountDataOTO fillProtocolRequestSolicitationCarPoolTotalCountDataOTO(
			BCigdProtocolRequestSolicitationCarPoolTotalCountDataOTO aProtocolRequestSolicitationCarPoolTotalCountDataOTO,
			BCcProtocolRequestSolicitationEO aProtocolRequestSolicitationEO,
			BCnPermissionLevel aCarPoolTotalCountModificationPermissionLevel) {

		aProtocolRequestSolicitationCarPoolTotalCountDataOTO.setCarPoolTotalCount(aProtocolRequestSolicitationEO.getCarPoolTotalCount());
		aProtocolRequestSolicitationCarPoolTotalCountDataOTO.setOriginalCarPoolTotalCount(aProtocolRequestSolicitationEO.getOriginalCarPoolTotalCount());
		aProtocolRequestSolicitationCarPoolTotalCountDataOTO.setProtocolRequestSolicitationCarPoolTotalCountModificationPermissionLevel(
				aCarPoolTotalCountModificationPermissionLevel);

		return aProtocolRequestSolicitationCarPoolTotalCountDataOTO;
	}

	/**
	 * Fills {@link BCiProtocolRequestCarPoolCarBrandItemOTO}
	 *
	 * @param aProtocolRequestCarPoolCarBrandItemOTO OTO to fill
	 * @param aProtocolRequestCarPoolEO protocol request car pool EO
	 * @return filled OTO
	 */
	public BCigdProtocolRequestCarPoolCarBrandItemOTO fillProtocolRequestCarPoolCarBrandItemOTO(
			BCigdProtocolRequestCarPoolCarBrandItemOTO aProtocolRequestCarPoolCarBrandItemOTO,
			BCcProtocolRequestCarPoolEO aProtocolRequestCarPoolEO) {

		BCcCarBrandEO carBrandEO = aProtocolRequestCarPoolEO.getCarBrand();

		fillProtocolRequestCarPoolItemOTO(aProtocolRequestCarPoolCarBrandItemOTO, aProtocolRequestCarPoolEO);

		aProtocolRequestCarPoolCarBrandItemOTO.setBrandName(
				carBrandEO != null ? carBrandEO.getCarBrandName() : aProtocolRequestCarPoolEO.getCarBrandName());
		return aProtocolRequestCarPoolCarBrandItemOTO;
	}

	/**
	 * Fills {@link BCiProtocolRequestCarPoolCarBrandItemOTO}
	 *
	 * @param aProtocolRequestCarPoolCarBrandItemOTO OTO to fill
	 * @param aPassangerCarCount passanger count
	 * @param aCommercialCarCount commercial car count
	 * @param aTotalCarCount total car count
	 * @param aCarBrandEO car brand
	 * @return filled OTO
	 */
	public BCigdProtocolRequestCarPoolCarBrandItemOTO fillProtocolRequestCarPoolCarBrandItemOTO(
			BCigdProtocolRequestCarPoolCarBrandItemOTO aProtocolRequestCarPoolCarBrandItemOTO,
			Integer aPassangerCarCount,
			Integer aCommercialCarCount,
			Integer aTotalCarCount,
			BCcCarBrandEO aCarBrandEO) {

		fillProtocolRequestCarPoolItemOTO(aProtocolRequestCarPoolCarBrandItemOTO, aPassangerCarCount, aCommercialCarCount, aTotalCarCount);

		aProtocolRequestCarPoolCarBrandItemOTO.setBrandName(
				aCarBrandEO != null
						? aCarBrandEO.getCarBrandName()
						: BCsLocalizator.getText(BCrgPSAFSBundle.CUSTOMER_FACADE_PROFILE_OTHERBRANDSSEGMENTVALUE));
		return aProtocolRequestCarPoolCarBrandItemOTO;
	}

	/**
	 * Fills {@link BCiProtocolRequestCarPoolItemOTO}
	 *
	 * @param aProtocolRequestCarPoolItemOTO OTO to fill
	 * @param aProtocolRequestCarPoolEO protocol request car pool
	 * @return filled OTO
	 */
	public BCigdProtocolRequestCarPoolItemOTO fillProtocolRequestCarPoolItemOTO(
			BCigdProtocolRequestCarPoolItemOTO aProtocolRequestCarPoolItemOTO,
			BCcProtocolRequestCarPoolEO aProtocolRequestCarPoolEO) {

		fillProtocolRequestCarPoolItemOTO(
				aProtocolRequestCarPoolItemOTO,
				aProtocolRequestCarPoolEO.getPassengerCarCount(),
				aProtocolRequestCarPoolEO.getCommercialCarCount(),
				aProtocolRequestCarPoolEO.getTotalCarCount());

		return aProtocolRequestCarPoolItemOTO;
	}

	/**
	 * Fills {@link BCiProtocolRequestCarPoolItemOTO}
	 *
	 * @param aProtocolRequestCarPoolItemOTO OTO to fill
	 * @param aPassangerCarCount passanger count
	 * @param aCommercialCarCount commercial car count
	 * @param aTotalCarCount total car count
	 * @return filled OTO
	 */
	public BCigdProtocolRequestCarPoolItemOTO fillProtocolRequestCarPoolItemOTO(
			BCigdProtocolRequestCarPoolItemOTO aProtocolRequestCarPoolItemOTO,
			Integer aPassangerCarCount,
			Integer aCommercialCarCount,
			Integer aTotalCarCount) {

		aProtocolRequestCarPoolItemOTO.setPassengerCarCount(BCsCommonUtils.coalesce(aPassangerCarCount, 0));
		aProtocolRequestCarPoolItemOTO.setCommercialCarCount(BCsCommonUtils.coalesce(aCommercialCarCount, 0));
		aProtocolRequestCarPoolItemOTO.setTotalCarCount(BCsCommonUtils.coalesce(aTotalCarCount, 0));

		return aProtocolRequestCarPoolItemOTO;
	}

	/**
	 * Fills {@link BCiProtocolRequestDetailOTO}
	 *
	 * @param aProtocolRequestDetailOTO OTO to fill
	 * @param aProtocolRequestEO protocol request EO
	 * @param aProtocolRequestStateList the list of protocol request states
	 * @param aOpportunityDataOTO opportunity data
	 * @return Filled OTO
	 */
	public BCigdProtocolRequestDetailOTO fillProtocolRequestDetailOTO(
			BCigdProtocolRequestDetailOTO aProtocolRequestDetailOTO,
			BCcProtocolRequestEO aProtocolRequestEO,
			List<BCiProtocolRequestStateItemOTO> aProtocolRequestStateList,
			BCiOpportunityDataOTO aOpportunityDataOTO) {

		fillOpportunityAwareOTO(aProtocolRequestDetailOTO, aOpportunityDataOTO);

		aProtocolRequestDetailOTO.setProtocolRequestId(aProtocolRequestEO.getProtocolRequestId());
		aProtocolRequestDetailOTO.setValidSince(aProtocolRequestEO.getValidSince());
		aProtocolRequestDetailOTO.setProtocolRequestState(fillProtocolRequestStateItemOTO(
				new BCcgdProtocolRequestStateItemOTO(),
				aProtocolRequestEO.getProtocolRequestState(),
				null));
		aProtocolRequestDetailOTO.setResponsibleUserGroup(aProtocolRequestEO.getResponsibleUserGroup());
		aProtocolRequestDetailOTO.setComment(aProtocolRequestEO.getComment());

		aProtocolRequestDetailOTO.setChangeTimestamp(aProtocolRequestEO.getChangeTimestamp());

		aProtocolRequestDetailOTO.setAvailableProtocolRequestStateList(aProtocolRequestStateList);

		return aProtocolRequestDetailOTO;
	}

	/**
	 * Fills {@link BCiProtocolRequestStateItemOTO}
	 *
	 * @param aProtocolRequestStateItemOTO TO to fill
	 * @param aProtocolRequestState protocol request state
	 * @param aMessage message
	 * @return filled TO
	 */
	public BCigdProtocolRequestStateItemOTO fillProtocolRequestStateItemOTO(
			BCigdProtocolRequestStateItemOTO aProtocolRequestStateItemOTO,
			BCnProtocolRequestState aProtocolRequestState,
			String aMessage) {

		BCsLocalizedEnumUtils.fillLocalizedEnumOTO(aProtocolRequestStateItemOTO, aProtocolRequestState);
		aProtocolRequestStateItemOTO.setMessage(aMessage);
		return aProtocolRequestStateItemOTO;
	}

	/**
	 * Fills {@link BCiProtocolRequestStateModificationResultOTO}
	 *
	 * @param aProtocolRequestStateModificationResultOTO TO to fill
	 * @param aIsSuccess is success
	 * @param aMessageOTO message OTO
	 * @param aSkippableMessageList message list
	 * @return filled TO
	 */
	public BCigdProtocolRequestStateModificationResultOTO fillProtocolRequestStateModificationResultOTO(
			BCigdProtocolRequestStateModificationResultOTO aProtocolRequestStateModificationResultOTO,
			boolean aIsSuccess,
			BCiMessageOTO aMessageOTO,
			List<BCiSkippableMessageOTO> aSkippableMessageList) {

		fillModificationResultOTO(aProtocolRequestStateModificationResultOTO, aIsSuccess, aMessageOTO);
		aProtocolRequestStateModificationResultOTO.setSkippableMessageList(aSkippableMessageList);

		return aProtocolRequestStateModificationResultOTO;
	}

	/**
	 * Fills {@link BCiProtocolRequestAssignmentOTO}
	 *
	 * @param aProtocolRequestAssignmentOTO TO to fill
	 * @param aProtocolRequestEO protocol request EO
	 * @return Filled TO
	 */
	public BCigdProtocolRequestAssignmentOTO fillProtocolRequestAssignmentOTO(
			BCigdProtocolRequestAssignmentOTO aProtocolRequestAssignmentOTO,
			BCcProtocolRequestEO aProtocolRequestEO) {

		BCcProtocolEO protocolEO = aProtocolRequestEO.getProtocol();

		List<BCiKeyValueOTO<BCcDataId, String>> promoCodeList = protocolEO.getProtocolPromoCodeCollection().stream()
				.map(BCcProtocolPromoCodeEO::getPromoCode)
				.sorted(Comparator.comparing(BCcPromoCodeEO::getPromoCode))
				.map(e -> fillPromoCodeKeyValue(new BCcgdKeyValueOTO<>(), e))
				.collect(Collectors.toList());
		BCiKeyValueOTO<BCcDataId, String> protocolTypeOTO = createLibraryItemOTO(protocolEO.getProtocolBaseCondition().getProtocolType());

		aProtocolRequestAssignmentOTO.setProtocolRequestId(aProtocolRequestEO.getProtocolRequestId());
		aProtocolRequestAssignmentOTO.setChangeTimestamp(aProtocolRequestEO.getChangeTimestamp());
		aProtocolRequestAssignmentOTO.setProtocolType(protocolTypeOTO);
		aProtocolRequestAssignmentOTO.setPromoCodeList(promoCodeList);

		return aProtocolRequestAssignmentOTO;
	}

	/**
	 * Fills {@link BCiProtocolRequestAssignmentModificationResultOTO}
	 *
	 * @param aProtocolRequestAssignmentModificationResultOTO TO to fill
	 * @param aIsSuccess is success
	 * @param aMessageOTO message OTO
	 * @param aProtocolRequestEO protocol request
	 * @return Filled TO
	 */
	public BCigdProtocolRequestAssignmentModificationResultOTO fillProtocolRequestAssignmentModificationResultOTO(
			BCigdProtocolRequestAssignmentModificationResultOTO aProtocolRequestAssignmentModificationResultOTO,
			boolean aIsSuccess,
			BCiMessageOTO aMessageOTO,
			BCcProtocolRequestEO aProtocolRequestEO) {

		fillModificationResultOTO(aProtocolRequestAssignmentModificationResultOTO, aIsSuccess, aMessageOTO);
		aProtocolRequestAssignmentModificationResultOTO.setProtocolId(aProtocolRequestEO.getProtocol().getProtocolId());
		aProtocolRequestAssignmentModificationResultOTO.setProtocolRequestId(aProtocolRequestEO.getProtocolRequestId());

		return aProtocolRequestAssignmentModificationResultOTO;
	}

	/**
	 * Fills {@link BCiProtocolRequestProtocolDataOTO}
	 *
	 * @param aProtocolRequestProtocolDataOTO TO to fill
	 * @param aProtocolRequestEO protocol request EO
	 * @param aCurrentProtocolPromoCodeList current promo codes
	 * @param aProtocolPromoCodeList promo codes
	 * @param aCurrentProtocolBenefitList current benefits
	 * @param aProtocolBenefitList benefits
	 * @param aMinimalValidSince min valid sice
	 * @param aMaximalValidSince max valid since
	 * @param aPromoCodeDeletionPermissionLevel permission
	 * @param aProtocolRequestProtocolDataModificationPermissionLevel permission
	 * @return Filled TO
	 */
	public BCigdProtocolRequestProtocolDataOTO fillProtocolRequestProtocolDataOTO(
			BCigdProtocolRequestProtocolDataOTO aProtocolRequestProtocolDataOTO,
			BCcProtocolRequestEO aProtocolRequestEO,
			List<BCiProtocolPromoCodeOTO> aCurrentProtocolPromoCodeList,
			List<BCiProtocolPromoCodeOTO> aProtocolPromoCodeList,
			List<BCiProtocolBenefitOTO> aCurrentProtocolBenefitList,
			List<BCiProtocolBenefitOTO> aProtocolBenefitList,
			Date aMinimalValidSince,
			Date aMaximalValidSince,
			BCnPermissionLevel aPromoCodeDeletionPermissionLevel,
			BCnPermissionLevel aProtocolRequestProtocolDataModificationPermissionLevel) {

		aProtocolRequestProtocolDataOTO.setProtocolRequestId(aProtocolRequestEO.getProtocolRequestId());
		aProtocolRequestProtocolDataOTO.setChangeTimestamp(aProtocolRequestEO.getChangeTimestamp());
		aProtocolRequestProtocolDataOTO.setCurrentValidSince(aProtocolRequestEO.getCurrentProtocolValidSince());
		aProtocolRequestProtocolDataOTO.setCurrentValidUntil(aProtocolRequestEO.getCurrentProtocolValidUntil());
		aProtocolRequestProtocolDataOTO.setCurrentPromoCodeList(aCurrentProtocolPromoCodeList);
		aProtocolRequestProtocolDataOTO.setCurrentComment(aProtocolRequestEO.getCurrentProtocolComment());
		aProtocolRequestProtocolDataOTO.setCurrentProtocolBenefitList(aCurrentProtocolBenefitList);

		aProtocolRequestProtocolDataOTO.setValidSince(aProtocolRequestEO.getProtocolValidSince());
		aProtocolRequestProtocolDataOTO.setValidUntil(aProtocolRequestEO.getProtocolValidUntil());
		aProtocolRequestProtocolDataOTO.setPromoCodeList(aProtocolPromoCodeList);
		aProtocolRequestProtocolDataOTO.setComment(aProtocolRequestEO.getProtocolComment());
		aProtocolRequestProtocolDataOTO.setProtocolBenefitList(aProtocolBenefitList);

		aProtocolRequestProtocolDataOTO.setMinimalValidSince(aMinimalValidSince);
		aProtocolRequestProtocolDataOTO.setMaximalValidSince(aMaximalValidSince);

		aProtocolRequestProtocolDataOTO.setPromoCodeDeletionPermissionLevel(aPromoCodeDeletionPermissionLevel);

		aProtocolRequestProtocolDataOTO.setProtocolRequestProtocolDataModificationPermissionLevel(
				aProtocolRequestProtocolDataModificationPermissionLevel);

		return aProtocolRequestProtocolDataOTO;
	}

	/**
	 * Fills {@link BCiProtocolRequestCarModelBrowseViewOTO}
	 *
	 * @param aProtocolRequestCarModelBrowseViewOTO protocol browse view OTO
	 * @param aProtocolRequestCarModelItemList protocol browse data
	 * @param aTotalCount total count
	 * @param aProtocolRequestValidSinceDataOTO valid since data
	 * @param aCarModelSelectionType protocol car model selection type
	 * @param aCarModelDefinitionType car model definition type
	 * @param aProtocolRequestCarModelListExportPermissionLevel protocol request car model list export permission level
	 * @param aProtocolRequestCarModelBulkApprovalPermissionLevel permission level
	 * @param aProtocolRequestCarModelBulkRejectionPermissionLevel permission level
	 * @param aCarModelAddingPermissionLevel car model adding permission level
	 * @param aCarModelListAddingPermissionLevel car model list adding permission leve
	 * @param aCarModelCreationPermissionLevel car model creation permission level
	 * @return filled protocol OTO
	 */
	public BCigdProtocolRequestCarModelBrowseViewOTO fillProtocolRequestCarModelBrowseViewOTO(
			BCigdProtocolRequestCarModelBrowseViewOTO aProtocolRequestCarModelBrowseViewOTO,
			List<BCiProtocolRequestCarModelItemOTO> aProtocolRequestCarModelItemList,
			Long aTotalCount,
			BCiProtocolRequestValidSinceDataOTO aProtocolRequestValidSinceDataOTO,
			BCnProtocolCarModelSelectionType aCarModelSelectionType,
			BCnCarModelDefinitionType aCarModelDefinitionType,
			BCnPermissionLevel aProtocolRequestCarModelListExportPermissionLevel,
			BCnPermissionLevel aProtocolRequestCarModelBulkApprovalPermissionLevel,
			BCnPermissionLevel aProtocolRequestCarModelBulkRejectionPermissionLevel,
			BCnPermissionLevel aCarModelAddingPermissionLevel,
			BCnPermissionLevel aCarModelListAddingPermissionLevel,
			BCnPermissionLevel aCarModelCreationPermissionLevel) {

		fillBaseDataList(aProtocolRequestCarModelBrowseViewOTO, aProtocolRequestCarModelItemList, aTotalCount);

		aProtocolRequestCarModelBrowseViewOTO.setValidSinceData(aProtocolRequestValidSinceDataOTO);
		aProtocolRequestCarModelBrowseViewOTO.setCarModelSelectionType(aCarModelSelectionType);
		aProtocolRequestCarModelBrowseViewOTO.setCarModelDefinitionType(aCarModelDefinitionType);

		aProtocolRequestCarModelBrowseViewOTO.setProtocolRequestCarModelListExportPermissionLevel(
				aProtocolRequestCarModelListExportPermissionLevel);
		aProtocolRequestCarModelBrowseViewOTO.setProtocolRequestCarModelBulkApprovalPermissionLevel(
				aProtocolRequestCarModelBulkApprovalPermissionLevel);
		aProtocolRequestCarModelBrowseViewOTO.setProtocolRequestCarModelBulkRejectionPermissionLevel(
				aProtocolRequestCarModelBulkRejectionPermissionLevel);
		aProtocolRequestCarModelBrowseViewOTO.setCarModelAddingPermissionLevel(aCarModelAddingPermissionLevel);
		aProtocolRequestCarModelBrowseViewOTO.setCarModelListAddingPermissionLevel(aCarModelListAddingPermissionLevel);
		aProtocolRequestCarModelBrowseViewOTO.setCarModelCreationPermissionLevel(aCarModelCreationPermissionLevel);

		return aProtocolRequestCarModelBrowseViewOTO;
	}

	/**
	 * Fills {@link BCiProtocolRequestCarModelItemOTO}
	 *
	 * @param aProtocolRequestCarModelItemOTO OTO to fill
	 * @param aProtocolRequestCarModelFlatItemOTO Source data ("flat" item)
	 * @param aRequestedCarCountWarning the warning flag
	 * @param aCurrencySymbol the currency symbol
	 * @param aCarModelReplacingPermissionLevel permission
	 * @param aCarModelModificationPermissionLevel car model modification permission level
	 * @param aProtocolRequestCarModelVersionAssignmentDataViewingPermissionLevel permission level
	 * @param aProtocolRequestCarModelVersionAssignmentModificationPermissionLevel permission level
	 * @param aProtocolRequestCarModelOptionAssignmentDataViewingPermissionLevel permission level
	 * @param aProtocolRequestCarModelOptionAssignmentModificationPermissionLevel permission level
	 * @param aProtocolRequestCarModelProfitabilityStudyDataViewingPermission permission level
	 * @param aProtocolRequestCarModelModificationPermissionLevel protocol request car model modification permission level
	 * @param aProtocolRequestCarModelStateSwitchingPermissionLevel permission level
	 * @param aProtocolRequestCarModelResettingPermissionLevel protocol request car model resetting permission level
	 * @return filled OTO
	 */
	public BCigdProtocolRequestCarModelItemOTO fillProtocolRequestCarModelItemOTO(
			BCigdProtocolRequestCarModelItemOTO aProtocolRequestCarModelItemOTO,
			BCiProtocolRequestCarModelFlatItemOTO aProtocolRequestCarModelFlatItemOTO,
			boolean aRequestedCarCountWarning,
			String aCurrencySymbol,
			BCnPermissionLevel aCarModelReplacingPermissionLevel,
			BCnPermissionLevel aCarModelModificationPermissionLevel,
			BCnPermissionLevel aProtocolRequestCarModelVersionAssignmentDataViewingPermissionLevel,
			BCnPermissionLevel aProtocolRequestCarModelVersionAssignmentModificationPermissionLevel,
			BCnPermissionLevel aProtocolRequestCarModelOptionAssignmentDataViewingPermissionLevel,
			BCnPermissionLevel aProtocolRequestCarModelOptionAssignmentModificationPermissionLevel,
			BCnPermissionLevel aProtocolRequestCarModelProfitabilityStudyDataViewingPermission,
			BCnPermissionLevel aProtocolRequestCarModelModificationPermissionLevel,
			BCnPermissionLevel aProtocolRequestCarModelStateSwitchingPermissionLevel,
			BCnPermissionLevel aProtocolRequestCarModelResettingPermissionLevel) {

		Date changeDate = aProtocolRequestCarModelFlatItemOTO.getChangeDate();

		aProtocolRequestCarModelItemOTO.setProtocolRequestCarModelId(aProtocolRequestCarModelFlatItemOTO.getProtocolRequestCarModelId());
		aProtocolRequestCarModelItemOTO.setProtocolRequestId(aProtocolRequestCarModelFlatItemOTO.getProtocolRequestId());
		aProtocolRequestCarModelItemOTO.setProtocolRequestCarModelCode(aProtocolRequestCarModelFlatItemOTO.getProtocolRequestCarModelCode());

		aProtocolRequestCarModelItemOTO.setCarModelCode(aProtocolRequestCarModelFlatItemOTO.getCarModelCode());
		aProtocolRequestCarModelItemOTO.setCarModelName(aProtocolRequestCarModelFlatItemOTO.getCarModelName());
		/* HPTASK roman.kunovsky 07.12.2020 11:13 PSAFSI-351  */
		aProtocolRequestCarModelItemOTO.setCarModelWarning(false);
		aProtocolRequestCarModelItemOTO.setCurrentCarCount(aProtocolRequestCarModelFlatItemOTO.getCurrentCarCount());
		aProtocolRequestCarModelItemOTO.setCurrentDiscount(aProtocolRequestCarModelFlatItemOTO.getCurrentDiscount());
		aProtocolRequestCarModelItemOTO.setOriginalValidSince(aProtocolRequestCarModelFlatItemOTO.getOriginalValidSince());
		aProtocolRequestCarModelItemOTO.setOriginalValidUntil(aProtocolRequestCarModelFlatItemOTO.getOriginalValidUntil());
		aProtocolRequestCarModelItemOTO.setValidSince(aProtocolRequestCarModelFlatItemOTO.getValidSince());
		aProtocolRequestCarModelItemOTO.setValidUntil(aProtocolRequestCarModelFlatItemOTO.getValidUntil());
		/* HPTASK roman.kunovsky 07.12.2020 11:13 PSAFSI-351  */
		aProtocolRequestCarModelItemOTO.setValidUntilWarning(false);
		aProtocolRequestCarModelItemOTO.setTransformType(aProtocolRequestCarModelFlatItemOTO.getTransformType());
		aProtocolRequestCarModelItemOTO.setOriginalRequestedCarCount(aProtocolRequestCarModelFlatItemOTO.getOriginalRequestedCarCount());
		aProtocolRequestCarModelItemOTO.setOriginalRequestedDiscount(aProtocolRequestCarModelFlatItemOTO.getOriginalRequestedDiscount());
		aProtocolRequestCarModelItemOTO.setRequestedCarCount(aProtocolRequestCarModelFlatItemOTO.getRequestedCarCount());
		aProtocolRequestCarModelItemOTO.setRequestedCarCountWarning(aRequestedCarCountWarning);
		aProtocolRequestCarModelItemOTO.setRequestedDiscountType(aProtocolRequestCarModelFlatItemOTO.getRequestedDiscountType());
		aProtocolRequestCarModelItemOTO.setRequestedDiscount(aProtocolRequestCarModelFlatItemOTO.getRequestedDiscount());
		aProtocolRequestCarModelItemOTO.setRequestedDiscountAmount(aProtocolRequestCarModelFlatItemOTO.getRequestedDiscountAmount());
		aProtocolRequestCarModelItemOTO.setDefaultDiscount(aProtocolRequestCarModelFlatItemOTO.getDefaultDiscount());
		/* HPTASK roman.kunovsky 07.12.2020 11:13 PSAFSI-351  */
		aProtocolRequestCarModelItemOTO.setDefaultDiscountWarning(false);
		aProtocolRequestCarModelItemOTO.setRequestedDealerRestMargin(aProtocolRequestCarModelFlatItemOTO.getRequestedDealerRestMargin());
		aProtocolRequestCarModelItemOTO.setRequestedDealerRestMarginAmount(aProtocolRequestCarModelFlatItemOTO.getRequestedDealerRestMarginAmount());
		aProtocolRequestCarModelItemOTO.setComment(aProtocolRequestCarModelFlatItemOTO.getComment());
		aProtocolRequestCarModelItemOTO.setIsFleetSalesInconsistency(aProtocolRequestCarModelFlatItemOTO.getIsFleetSalesInconsistency());
		aProtocolRequestCarModelItemOTO.setIsProfleetsInconsistency(aProtocolRequestCarModelFlatItemOTO.getIsProfleetsInconsistency());
		/* HPTASK simon.kohout 12.01.2022 10:21 should be filled from aProtocolRequestCarModelFlatItemOTO */
		aProtocolRequestCarModelItemOTO.setProfitabilityStudyCarModelExists(BCnPermissionLevel.ENABLED.equals(
				aProtocolRequestCarModelProfitabilityStudyDataViewingPermission));
		aProtocolRequestCarModelItemOTO.setEstimatedRbcvPercentage(aProtocolRequestCarModelFlatItemOTO.getEstimatedRbcvPercentage());
		aProtocolRequestCarModelItemOTO.setEstimatedRbcvPerCar(aProtocolRequestCarModelFlatItemOTO.getEstimatedRbcvPerCar());
		aProtocolRequestCarModelItemOTO.setCurrencySymbol(aCurrencySymbol);
		aProtocolRequestCarModelItemOTO.setProfitabilityStudyCurrencySymbol(aProtocolRequestCarModelFlatItemOTO.getProfitabilityStudyCurrencySymbol());
		aProtocolRequestCarModelItemOTO.setCarModelVersionCount(aProtocolRequestCarModelFlatItemOTO.getCarModelVersionCount());
		aProtocolRequestCarModelItemOTO.setProtocolRequestCarModelVersionCount(aProtocolRequestCarModelFlatItemOTO.getProtocolRequestCarModelVersionCount());
		aProtocolRequestCarModelItemOTO.setCarModelOptionCount(aProtocolRequestCarModelFlatItemOTO.getCarModelOptionCount());
		aProtocolRequestCarModelItemOTO.setProtocolRequestCarModelOptionCount(aProtocolRequestCarModelFlatItemOTO.getProtocolRequestCarModelOptionCount());

		aProtocolRequestCarModelItemOTO.setState(aProtocolRequestCarModelFlatItemOTO.getState());
		aProtocolRequestCarModelItemOTO.setChangeTimestamp(changeDate == null ? null : changeDate.getTime());

		aProtocolRequestCarModelItemOTO.setCarModelReplacingPermissionLevel(aCarModelReplacingPermissionLevel);
		aProtocolRequestCarModelItemOTO.setCarModelModificationPermissionLevel(aCarModelModificationPermissionLevel);
		aProtocolRequestCarModelItemOTO.setCarModelVersionAssignmentViewingPermissionLevel(
				aProtocolRequestCarModelVersionAssignmentDataViewingPermissionLevel);
		aProtocolRequestCarModelItemOTO.setCarModelVersionAssignmentModificationPermissionLevel(
				aProtocolRequestCarModelVersionAssignmentModificationPermissionLevel);
		aProtocolRequestCarModelItemOTO.setCarModelOptionAssignmentViewingPermissionLevel(
				aProtocolRequestCarModelOptionAssignmentDataViewingPermissionLevel);
		aProtocolRequestCarModelItemOTO.setCarModelOptionAssignmentModificationPermissionLevel(
				aProtocolRequestCarModelOptionAssignmentModificationPermissionLevel);
		aProtocolRequestCarModelItemOTO.setProtocolRequestCarModelProfitabilityStudyDataViewingPermissionLevel(
				aProtocolRequestCarModelProfitabilityStudyDataViewingPermission);
		aProtocolRequestCarModelItemOTO.setProtocolRequestCarModelModificationPermissionLevel(
				aProtocolRequestCarModelModificationPermissionLevel);
		aProtocolRequestCarModelItemOTO.setProtocolRequestCarModelStateSwitchingPermissionLevel(
				aProtocolRequestCarModelStateSwitchingPermissionLevel);
		aProtocolRequestCarModelItemOTO.setProtocolRequestCarModelResettingPermissionLevel(aProtocolRequestCarModelResettingPermissionLevel);

		return aProtocolRequestCarModelItemOTO;
	}

	/**
	 * Fills {@link BCiProtocolRequestValidSinceDataOTO}
	 *
	 * @param aProtocolRequestValidSinceDataOTO TO to fill
	 * @param aProtocolRequestEO protocol request EO
	 * @param aMinimalValidSince minimal valid since
	 * @param aMaximalValidSince maximal valid since
	 * @param aProtocolRequestValidSinceModificationPermissionLevel permission level
	 * @return filled TO
	 */
	public BCigdProtocolRequestValidSinceDataOTO fillProtocolRequestValidSinceDataOTO(
			BCigdProtocolRequestValidSinceDataOTO aProtocolRequestValidSinceDataOTO,
			BCcProtocolRequestEO aProtocolRequestEO,
			Date aMinimalValidSince,
			Date aMaximalValidSince,
			BCnPermissionLevel aProtocolRequestValidSinceModificationPermissionLevel) {

		aProtocolRequestValidSinceDataOTO.setProtocolRequestId(aProtocolRequestEO.getProtocolRequestId());
		aProtocolRequestValidSinceDataOTO.setChangeTimestamp(aProtocolRequestEO.getChangeTimestamp());
		aProtocolRequestValidSinceDataOTO.setValidSince(aProtocolRequestEO.getValidSince());
		aProtocolRequestValidSinceDataOTO.setOriginalValidSince(aProtocolRequestEO.getOriginalValidSince());

		aProtocolRequestValidSinceDataOTO.setMinimalValidSince(aMinimalValidSince);
		aProtocolRequestValidSinceDataOTO.setMaximalValidSince(aMaximalValidSince);

		aProtocolRequestValidSinceDataOTO.setProtocolRequestValidSinceModificationPermissionLevel(
				aProtocolRequestValidSinceModificationPermissionLevel);

		return aProtocolRequestValidSinceDataOTO;
	}

	/**
	 * Fills {@link BCiProtocolRequestCarModelModificationResultOTO}
	 *
	 * @param aProtocolRequestCarModelModificationResultOTO TO to fill
	 * @param aProtocolRequestDataOTO protocol request data OTO
	 * @param aProtocolRequestValidSinceDataOTO the protocol request valid since data
	 * @param aCurrentProtocolRequestCarModelItemOTO current protocol car model item
	 * @param aMessageOTO message
	 * @param aProtocolRequestCarModelBulkApprovalPermissionLevel permission
	 * @param aProtocolRequestCarModelBulkRejectionPermissionLevel permission
	 * @return filled TO
	 */
	public BCigdProtocolRequestCarModelModificationResultOTO fillProtocolRequestCarModelModificationResultOTO(
			BCigdProtocolRequestCarModelModificationResultOTO aProtocolRequestCarModelModificationResultOTO,
			BCiProtocolRequestDataOTO aProtocolRequestDataOTO,
			BCiProtocolRequestValidSinceDataOTO aProtocolRequestValidSinceDataOTO,
			BCiProtocolRequestCarModelItemOTO aCurrentProtocolRequestCarModelItemOTO,
			BCiMessageOTO aMessageOTO,
			BCnPermissionLevel aProtocolRequestCarModelBulkApprovalPermissionLevel,
			BCnPermissionLevel aProtocolRequestCarModelBulkRejectionPermissionLevel) {

		aProtocolRequestCarModelModificationResultOTO.setCurrentProtocolRequestCarModelItem(aCurrentProtocolRequestCarModelItemOTO);
		aProtocolRequestCarModelModificationResultOTO.setProtocolRequestData(aProtocolRequestDataOTO);
		aProtocolRequestCarModelModificationResultOTO.setValidSinceData(aProtocolRequestValidSinceDataOTO);
		aProtocolRequestCarModelModificationResultOTO.setMessage(aMessageOTO);
		aProtocolRequestCarModelModificationResultOTO.setProtocolRequestCarModelBulkApprovalPermissionLevel(
				aProtocolRequestCarModelBulkApprovalPermissionLevel);
		aProtocolRequestCarModelModificationResultOTO.setProtocolRequestCarModelBulkRejectionPermissionLevel(
				aProtocolRequestCarModelBulkRejectionPermissionLevel);

		return aProtocolRequestCarModelModificationResultOTO;
	}

	/**
	 * Fills {@link BCigdProtocolRequestCarModelDefinitionModificationResultOTO}
	 *
	 * @param aProtocolRequestCarModelModificationResultOTO TO to fill
	 * @param aIsSuccess is success
	 * @param aIsCarModelDefinitionReduced is car model definition reduced
	 * @param aProtocolRequestDataOTO protocol request data OTO
	 * @param aProtocolRequestValidSinceDataOTO the protocol request valid since data
	 * @param aCurrentProtocolRequestCarModelItemOTO current protocol car model item
	 * @param aMessageOTO message OTO
	 * @param aProtocolRequestCarModelBulkApprovingPermissionLevel permission
	 * @param aProtocolRequestCarModelBulkRejectingPermissionLevel permission
	 * @return filled TO
	 */
	public BCigdProtocolRequestCarModelDefinitionModificationResultOTO fillProtocolRequestCarModelDefinitionModificationResultOTO(
			BCigdProtocolRequestCarModelDefinitionModificationResultOTO aProtocolRequestCarModelModificationResultOTO,
			boolean aIsSuccess,
			boolean aIsCarModelDefinitionReduced,
			BCiProtocolRequestDataOTO aProtocolRequestDataOTO,
			BCiProtocolRequestValidSinceDataOTO aProtocolRequestValidSinceDataOTO,
			BCiProtocolRequestCarModelItemOTO aCurrentProtocolRequestCarModelItemOTO,
			BCiMessageOTO aMessageOTO,
			BCnPermissionLevel aProtocolRequestCarModelBulkApprovingPermissionLevel,
			BCnPermissionLevel aProtocolRequestCarModelBulkRejectingPermissionLevel) {

		fillProtocolRequestCarModelModificationResultOTO(
				aProtocolRequestCarModelModificationResultOTO,
				aProtocolRequestDataOTO,
				aProtocolRequestValidSinceDataOTO,
				aCurrentProtocolRequestCarModelItemOTO,
				aMessageOTO,
				aProtocolRequestCarModelBulkApprovingPermissionLevel,
				aProtocolRequestCarModelBulkRejectingPermissionLevel);

		aProtocolRequestCarModelModificationResultOTO.setSuccess(aIsSuccess);
		aProtocolRequestCarModelModificationResultOTO.setCarModelDefinitionReduced(aIsCarModelDefinitionReduced);

		return aProtocolRequestCarModelModificationResultOTO;
	}

	/**
	 * Fills {@link BCiProtocolRequestCarModelVersionAssignmentCommitResultOTO}
	 *
	 * @param aProtocolRequestCarModelVersionAssignmentCommitResultOTO OTO to fill
	 * @param aIsSuccess is success
	 * @param aIsForceUpdatePossible is force update possible
	 * @param aMessageOTO message OTO
	 * @param aProtocolRequestCarModelModificationResultOTO modification result OTO
	 * @return Filled TO
	 */
	public BCigdProtocolRequestCarModelVersionAssignmentCommitResultOTO fillProtocolRequestCarModelVersionAssignmentCommitResultOTO(
			BCigdProtocolRequestCarModelVersionAssignmentCommitResultOTO aProtocolRequestCarModelVersionAssignmentCommitResultOTO,
			boolean aIsSuccess,
			boolean aIsForceUpdatePossible,
			BCiMessageOTO aMessageOTO,
			BCiProtocolRequestCarModelModificationResultOTO aProtocolRequestCarModelModificationResultOTO) {

		fillModificationResultOTO(aProtocolRequestCarModelVersionAssignmentCommitResultOTO, aIsSuccess, aMessageOTO);
		aProtocolRequestCarModelVersionAssignmentCommitResultOTO.setForceUpdatePossible(aIsForceUpdatePossible);
		aProtocolRequestCarModelVersionAssignmentCommitResultOTO.setModificationResult(aProtocolRequestCarModelModificationResultOTO);

		return aProtocolRequestCarModelVersionAssignmentCommitResultOTO;
	}

	/**
	 * Fills {@link BCiProtocolRequestCarModelDetailOTO}
	 *
	 * @param aProtocolRequestCarModelDetailOTO OTO to fill
	 * @param aProtocolRequestCarModelEO protocol request car model EO
	 * @param aCarModelEO car model EO
	 * @param aFollowupCarModelEO followup car model
	 * @param aRequestedCarCount the requested car count
	 * @param aRequestedCarCountWarning the warning for the requested car count
	 * @param aRequestedDiscount the requested car discount
	 * @param aDefaultDiscount default discount
	 * @param aRequestedDiscountType the requested discoun type
	 * @param aRequestDealerRestMargin request dealer rest margin
	 * @param aRequestDealerRestMarginAmount request dealer rest margin amount
	 * @param aComment the comment
	 * @param aValidSince the valid since
	 * @param aMinimalValidSince he min valid since
	 * @param aMaximalValidSince the max valid since
	 * @param aIsValidSinceManual is valid since manual
	 * @param aValidUntil the valid until
	 * @param aMinimalValidUntil the min valid until
	 * @param aMaximalValidUntil the max valid until
	 * @param aValidUntilWarning valid until warning
	 * @param aState the state
	 * @param aSystemInfoOTO the system info OTO
	 * @param aCarCountRequired the flag
	 * @param aAvailableStateList the list of available states
	 * @param aFollowupCarModelPermissionLevel the permission level
	 * @param aCarCountPermissionLevel the permission level
	 * @param aDiscountPermissionLevel the permission level
	 * @param aDiscountTypePermissionLevel the permission level
	 * @param aOriginalRequestedCarCountPermissionLevel the permission level
	 * @param aOriginalRequestedDiscountPermissionLevel the permission level
	 * @param aDealerRestMarginPermissionLevel the permission level
	 * @param aDealerRestMarginAmountPermissionLevel the permission level
	 * @param aValidSinceModificationPermissionLevel the permission level
	 * @param aValidUntilModificationPermissionLevel the permission level
	 * @return filled OTO
	 */
	public BCigdProtocolRequestCarModelDetailOTO fillProtocolRequestCarModelDetailOTO(
			BCigdProtocolRequestCarModelDetailOTO aProtocolRequestCarModelDetailOTO,
			BCcProtocolRequestCarModelEO aProtocolRequestCarModelEO,
			BCcCarModelEO aCarModelEO,
			BCcCarModelEO aFollowupCarModelEO,
			Integer aRequestedCarCount,
			boolean aRequestedCarCountWarning,
			BigDecimal aRequestedDiscount,
			BigDecimal aDefaultDiscount,
			BCnDiscountType aRequestedDiscountType,
			BigDecimal aRequestDealerRestMargin,
			BigDecimal aRequestDealerRestMarginAmount,
			String aComment,
			Date aValidSince,
			Date aMinimalValidSince,
			Date aMaximalValidSince,
			boolean aIsValidSinceManual,
			Date aValidUntil,
			Date aMinimalValidUntil,
			Date aMaximalValidUntil,
			boolean aValidUntilWarning,
			BCnProtocolRequestCarModelState aState,
			BCiProtocolRequestCarModelSystemInfoOTO aSystemInfoOTO,
			boolean aCarCountRequired,
			List<BCnProtocolRequestCarModelState> aAvailableStateList,
			BCnPermissionLevel aFollowupCarModelPermissionLevel,
			BCnPermissionLevel aCarCountPermissionLevel,
			BCnPermissionLevel aDiscountPermissionLevel,
			BCnPermissionLevel aDiscountTypePermissionLevel,
			BCnPermissionLevel aOriginalRequestedCarCountPermissionLevel,
			BCnPermissionLevel aOriginalRequestedDiscountPermissionLevel,
			BCnPermissionLevel aDealerRestMarginPermissionLevel,
			BCnPermissionLevel aDealerRestMarginAmountPermissionLevel,
			BCnPermissionLevel aValidSinceModificationPermissionLevel,
			BCnPermissionLevel aValidUntilModificationPermissionLevel) {

		BCcProtocolEO protocolEO = aProtocolRequestCarModelEO.getProtocolRequest().getProtocol();
		BCcCurrencyEO currencyEO = protocolEO.getMarket().getCurrency();

		aProtocolRequestCarModelDetailOTO.setProtocolRequestCarModelId(aProtocolRequestCarModelEO.getProtocolRequestCarModelId());
		aProtocolRequestCarModelDetailOTO.setCarModelCode(aCarModelEO.getCarModelCode());
		aProtocolRequestCarModelDetailOTO.setFollowupCarModelCode(aFollowupCarModelEO != null ? aFollowupCarModelEO.getCarModelCode() : null);
		aProtocolRequestCarModelDetailOTO.setFollowupCarModelName(aFollowupCarModelEO != null ? aFollowupCarModelEO.getCarModelName() : null);
		aProtocolRequestCarModelDetailOTO.setCarModelName(aCarModelEO.getCarModelName());
		aProtocolRequestCarModelDetailOTO.setCurrentCarCount(aProtocolRequestCarModelEO.getCurrentCarCount());
		aProtocolRequestCarModelDetailOTO.setCurrentDiscount(aProtocolRequestCarModelEO.getCurrentDiscount());
		aProtocolRequestCarModelDetailOTO.setCurrentDealerRestMargin(aProtocolRequestCarModelEO.getCurrentDealerRestMargin());
		aProtocolRequestCarModelDetailOTO.setCurrentDealerRestMarginAmount(aProtocolRequestCarModelEO.getCurrentDealerRestMarginAmount());
		aProtocolRequestCarModelDetailOTO.setCarModelVersionDataChanged(aProtocolRequestCarModelEO.isCarModelVersionDataChanged());
		aProtocolRequestCarModelDetailOTO.setCarModelOptionDataChanged(aProtocolRequestCarModelEO.isCarModelOptionDataChanged());
		aProtocolRequestCarModelDetailOTO.setRequestedCarCount(aRequestedCarCount);
		aProtocolRequestCarModelDetailOTO.setRequestedCarCountWarning(aRequestedCarCountWarning);
		aProtocolRequestCarModelDetailOTO.setOriginalRequestedCarCount(aProtocolRequestCarModelEO.getOriginalRequestedCarCount());
		aProtocolRequestCarModelDetailOTO.setOriginalRequestedDiscount(aProtocolRequestCarModelEO.getOriginalRequestedDiscount());
		aProtocolRequestCarModelDetailOTO.setRequestedDiscount(aRequestedDiscount);
		aProtocolRequestCarModelDetailOTO.setRequestedDiscountType(aRequestedDiscountType);
		aProtocolRequestCarModelDetailOTO.setRequestedDealerRestMargin(aRequestDealerRestMargin);
		aProtocolRequestCarModelDetailOTO.setRequestedDealerRestMarginAmount(aRequestDealerRestMarginAmount);
		aProtocolRequestCarModelDetailOTO.setDefaultDiscount(aDefaultDiscount);
		aProtocolRequestCarModelDetailOTO.setComment(aComment);
		aProtocolRequestCarModelDetailOTO.setValidSince(aValidSince);
		aProtocolRequestCarModelDetailOTO.setValidSinceManual(aIsValidSinceManual);
		aProtocolRequestCarModelDetailOTO.setMinimalValidSince(aMinimalValidSince);
		aProtocolRequestCarModelDetailOTO.setMaximalValidSince(aMaximalValidSince);
		aProtocolRequestCarModelDetailOTO.setValidUntil(aValidUntil);
		aProtocolRequestCarModelDetailOTO.setMinimalValidUntil(aMinimalValidUntil);
		aProtocolRequestCarModelDetailOTO.setMaximalValidUntil(aMaximalValidUntil);
		aProtocolRequestCarModelDetailOTO.setValidUntilWarning(aValidUntilWarning);
		aProtocolRequestCarModelDetailOTO.setSystemInfo(aSystemInfoOTO);
		aProtocolRequestCarModelDetailOTO.setCurrentState(aProtocolRequestCarModelEO.getState());
		aProtocolRequestCarModelDetailOTO.setState(aState);
		aProtocolRequestCarModelDetailOTO.setChangeTimestamp(aProtocolRequestCarModelEO.getChangeTimestamp());
		aProtocolRequestCarModelDetailOTO.setCarCountRequired(aCarCountRequired);
		aProtocolRequestCarModelDetailOTO.setCurrencySymbol(currencyEO.getCurrencySymbol());
		aProtocolRequestCarModelDetailOTO.setAvailableStateList(aAvailableStateList);

		aProtocolRequestCarModelDetailOTO.setFollowupCarModelPermissionLevel(aFollowupCarModelPermissionLevel);
		aProtocolRequestCarModelDetailOTO.setOriginalRequestedDiscountPermissionLevel(aOriginalRequestedDiscountPermissionLevel);
		aProtocolRequestCarModelDetailOTO.setCarCountPermissionLevel(aCarCountPermissionLevel);
		aProtocolRequestCarModelDetailOTO.setDiscountPermissionLevel(aDiscountPermissionLevel);
		aProtocolRequestCarModelDetailOTO.setDiscountTypePermissionLevel(aDiscountTypePermissionLevel);
		aProtocolRequestCarModelDetailOTO.setDealerRestMarginPermissionLevel(aDealerRestMarginPermissionLevel);
		aProtocolRequestCarModelDetailOTO.setDealerRestMarginAmountPermissionLevel(aDealerRestMarginAmountPermissionLevel);
		aProtocolRequestCarModelDetailOTO.setOriginalRequestedCarCountPermissionLevel(aOriginalRequestedCarCountPermissionLevel);
		aProtocolRequestCarModelDetailOTO.setOriginalRequestedDiscountPermissionLevel(aOriginalRequestedDiscountPermissionLevel);
		aProtocolRequestCarModelDetailOTO.setValidSincePermissionLevel(aValidSinceModificationPermissionLevel);
		aProtocolRequestCarModelDetailOTO.setValidUntilPermissionLevel(aValidUntilModificationPermissionLevel);

		return aProtocolRequestCarModelDetailOTO;
	}

	/**
	 * Fills {@link BCiProtocolRequestCarModelSystemInfoOTO}
	 *
	 * @param aProtocolRequestCarModelSystemInfoOTO TO to fill
	 * @param aInfoMessageList info message list
	 * @param aConflictSolutionType conflict solution type
	 * @param aConflictMessageList conflict message list
	 * @param aSystemInfoWarning system info warning
	 * @param aConflictSolutionTypePermissionLevel permission level
	 * @return filled TO
	 */
	public BCigdProtocolRequestCarModelSystemInfoOTO fillProtocolRequestCarModelSystemInfoOTO(
			BCigdProtocolRequestCarModelSystemInfoOTO aProtocolRequestCarModelSystemInfoOTO,
			List<String> aInfoMessageList,
			BCnProtocolRequestCarModelConflictSolutionType aConflictSolutionType,
			List<String> aConflictMessageList,
			boolean aSystemInfoWarning,
			BCnPermissionLevel aConflictSolutionTypePermissionLevel) {

		aProtocolRequestCarModelSystemInfoOTO.setInfoMessageList(aInfoMessageList);
		aProtocolRequestCarModelSystemInfoOTO.setConflictSolutionType(aConflictSolutionType);
		aProtocolRequestCarModelSystemInfoOTO.setConflictMessageList(aConflictMessageList);
		aProtocolRequestCarModelSystemInfoOTO.setSystemInfoWarning(aSystemInfoWarning);
		aProtocolRequestCarModelSystemInfoOTO.setConflictSolutionTypePermissionLevel(aConflictSolutionTypePermissionLevel);

		return aProtocolRequestCarModelSystemInfoOTO;
	}

	/**
	 * Fills {@link BCiProtocolRequestCarModelStateSwitchingResultOTO}
	 *
	 * @param aProtocolRequestCarModelStateSwitchingResultOTO TO to fill
	 * @param aIsSuccess is success
	 * @param aProtocolRequestCarModelModificationResultOTO modification result
	 * @return filled TO
	 */
	public BCigdProtocolRequestCarModelStateSwitchingResultOTO fillProtocolRequestCarModelStateSwitchingResultOTO(
			BCigdProtocolRequestCarModelStateSwitchingResultOTO aProtocolRequestCarModelStateSwitchingResultOTO,
			boolean aIsSuccess,
			BCiProtocolRequestCarModelModificationResultOTO aProtocolRequestCarModelModificationResultOTO) {

		aProtocolRequestCarModelStateSwitchingResultOTO.setSuccess(aIsSuccess);
		aProtocolRequestCarModelStateSwitchingResultOTO.setModificationResult(aProtocolRequestCarModelModificationResultOTO);
		return aProtocolRequestCarModelStateSwitchingResultOTO;
	}

	/**
	 * Fills {@link BCiProtocolRequestSolicitationDataOTO}
	 *
	 * @param aProtocolRequestSolicitationDataOTO TO to fill
	 * @param aCarPoolDataOTO car pool data
	 * @param aExternalCarPoolData external car pool data
	 * @param aProtocolRequestEO protocol request EO
	 * @return filled TO
	 */
	public BCigdProtocolRequestSolicitationDataOTO fillProtocolRequestSolicitationDataOTO(
			BCigdProtocolRequestSolicitationDataOTO aProtocolRequestSolicitationDataOTO,
			BCiProtocolRequestCarPoolDataOTO aCarPoolDataOTO,
			BCiProtocolRequestCarPoolDataOTO aExternalCarPoolData,
			BCcProtocolRequestSolicitationEO aProtocolRequestEO) {

		List<BCiProtocolRequestContactPersonItemOTO> contactPersonList = aProtocolRequestEO.getProtocolRequestContactPersonCollection().stream()
				.map(aProtocolRequestContactPersonEO -> fillProtocolRequestContactPersonItemOTO(
						new BCcgdProtocolRequestContactPersonItemOTO(),
						aProtocolRequestContactPersonEO))
				.collect(Collectors.toList());

		BCcProtocolSolicitationEO protocolSolicitationEO = aProtocolRequestEO.getProtocolSolicitation();
		List<BCiKeyValueOTO<BCcDataId, String>> documentList = Collections.emptyList();
		String comment = null;
		if (protocolSolicitationEO != null) {
			documentList = protocolSolicitationEO.getProtocolSolicitationDocumentCollection().stream()
					.map(e -> createDocumentDescriptionOTO(e.getDocument(), false))
					.collect(Collectors.toList());
			comment = protocolSolicitationEO.getComment();
		}

		aProtocolRequestSolicitationDataOTO.setContactPersonList(contactPersonList);
		aProtocolRequestSolicitationDataOTO.setCarPoolData(aCarPoolDataOTO);
		aProtocolRequestSolicitationDataOTO.setExternalCarPoolData(aExternalCarPoolData);
		aProtocolRequestSolicitationDataOTO.setComment(comment);
		aProtocolRequestSolicitationDataOTO.setDocumentList(documentList);

		return aProtocolRequestSolicitationDataOTO;
	}

}
