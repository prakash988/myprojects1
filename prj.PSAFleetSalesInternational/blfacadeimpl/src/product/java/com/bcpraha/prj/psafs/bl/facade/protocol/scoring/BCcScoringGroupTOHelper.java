package com.bcpraha.prj.psafs.bl.facade.protocol.scoring;

import java.math.BigDecimal;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCiMessageOTO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.common.grid.BCiGridFieldDefinitionOTO;
import com.bcpraha.common.common.grid.BCigdGridFieldDefinitionOTO;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.util.common.BCsBeanUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;
import com.bcpraha.prj.psafs.bl.common.protocol.BCiScoringGroupCarModelFieldDefinition;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnScoringGroupPromoCodeSelectionType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnScoringGroupState;
import com.bcpraha.prj.psafs.bl.common.to.protocol.scoring.BCiScoringGroupCarModelItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.scoring.BCiScoringGroupItemOTO;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonTOHelper;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiSkippableMessageOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.BCiAvailableProtocolTypeItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.BCiScoringGroupBaseDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.BCiScoringGroupBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.BCiScoringGroupCarModelBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.BCiScoringGroupDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.BCiScoringGroupHistoryDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.BCiScoringGroupHistoryItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.BCiScoringGroupPromoCodeSelectionTypeItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.BCiScoringGroupProtocolTypeHistoryDescriptionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.BCiScoringGroupProtocolTypeItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.BCiScoringGroupProtocolTypeModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.BCiScoringGroupValidationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.BCigdAvailableProtocolTypeItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.BCigdScoringGroupBaseDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.BCigdScoringGroupBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.BCigdScoringGroupCarModelBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.BCigdScoringGroupCarModelGridConfigurationOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.BCigdScoringGroupDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.BCigdScoringGroupHistoryDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.BCigdScoringGroupHistoryItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.BCigdScoringGroupModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.BCigdScoringGroupPromoCodeSelectionTypeItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.BCigdScoringGroupProtocolTypeHistoryDescriptionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.BCigdScoringGroupProtocolTypeItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.BCigdScoringGroupProtocolTypeModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.BCigdScoringGroupValidationResultOTO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelSetEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcPromoCodeEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionPromoCodeEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolTypeEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcScoringGroupEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcScoringGroupHistoryEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcScoringGroupProtocolTypeEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;

/**
 * <p>
 * Title: {@link BCcScoringGroupTOHelper}
 * </p>
 * <p>
 * Description: Scoring group TO helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 25.07.2023 15:25
 */
@Service
public class BCcScoringGroupTOHelper extends BCcCommonTOHelper {

	/**
	 * Fills {@link BCiScoringGroupBrowseViewOTO}
	 *
	 * @param aScoringGroupBrowseViewOTO scoring group browse view OTO
	 * @param aScoringGroupItemList scoring group browse data
	 * @param aTotalCount total count
	 * @param aScoringGroupCreationPermissionLevel permission level
	 * @param aScoringGroupListExportPermissionLevel permission level
	 * @return filled promo code group OTO
	 */
	public BCigdScoringGroupBrowseViewOTO fillScoringGroupBrowseViewOTO(
			BCigdScoringGroupBrowseViewOTO aScoringGroupBrowseViewOTO,
			List<BCiScoringGroupItemOTO> aScoringGroupItemList,
			Long aTotalCount,
			BCnPermissionLevel aScoringGroupCreationPermissionLevel,
			BCnPermissionLevel aScoringGroupListExportPermissionLevel) {

		fillBaseDataList(aScoringGroupBrowseViewOTO, aScoringGroupItemList, aTotalCount);

		aScoringGroupBrowseViewOTO.setScoringGroupCreationPermissionLevel(aScoringGroupCreationPermissionLevel);
		aScoringGroupBrowseViewOTO.setScoringGroupListExportPermissionLevel(aScoringGroupListExportPermissionLevel);

		return aScoringGroupBrowseViewOTO;
	}

	/**
	 * Fills {@link BCiScoringGroupDetailOTO}
	 *
	 * @param aScoringGroupDetailOTO TO to fill
	 * @param aScoringGroupEO Source data
	 * @param aMarketFieldPermissionLevel Permission level
	 * @param aMandantFieldPermissionLevel Permission level
	 * @param aScoringGroupBaseDataViewingPermissionLevel Permission level
	 * @param aScoringGroupCarModelListViewingPermissionLevel permission level
	 * @param aScoringGroupHistoryDataViewingPermissionLevel permission level
	 * @param aScoringGroupStateModificationPermissionLevel Permission level
	 * @param aScoringGroupDeletionPermissionLevel Permission level
	 * @return Filled TO
	 */
	public BCigdScoringGroupDetailOTO fillScoringGroupDetailOTO(
			BCigdScoringGroupDetailOTO aScoringGroupDetailOTO,
			BCcScoringGroupEO aScoringGroupEO,
			BCnPermissionLevel aMarketFieldPermissionLevel,
			BCnPermissionLevel aMandantFieldPermissionLevel,
			BCnPermissionLevel aScoringGroupBaseDataViewingPermissionLevel,
			BCnPermissionLevel aScoringGroupCarModelListViewingPermissionLevel,
			BCnPermissionLevel aScoringGroupHistoryDataViewingPermissionLevel,
			BCnPermissionLevel aScoringGroupStateModificationPermissionLevel,
			BCnPermissionLevel aScoringGroupDeletionPermissionLevel) {

		fillMarketMandantContextAwareOTO(
				aScoringGroupDetailOTO, aScoringGroupEO, aMarketFieldPermissionLevel, aMandantFieldPermissionLevel);

		BCcCarModelSetEO carModelSetEO = aScoringGroupEO.getCarModelSet();

		aScoringGroupDetailOTO.setScoringGroupId(aScoringGroupEO.getScoringGroupId());
		aScoringGroupDetailOTO.setScoringGroupCode(aScoringGroupEO.getScoringGroupCode());
		aScoringGroupDetailOTO.setScoringGroupName(aScoringGroupEO.getScoringGroupName());
		aScoringGroupDetailOTO.setCarModelSetName(carModelSetEO.getCarModelSetName());
		aScoringGroupDetailOTO.setState(aScoringGroupEO.getState());
		aScoringGroupDetailOTO.setCreatedAt(aScoringGroupEO.getCreatedAt());
		aScoringGroupDetailOTO.setCreatedByUserName(resolveDisplayName(aScoringGroupEO.getCreatedBy()));
		aScoringGroupDetailOTO.setChangedAt(aScoringGroupEO.getChangedAt());
		aScoringGroupDetailOTO.setChangedByUserName(resolveDisplayName(aScoringGroupEO.getChangedBy()));

		aScoringGroupDetailOTO.setChangeTimestamp(aScoringGroupEO.getChangeTimestamp());

		aScoringGroupDetailOTO.setViewScoringGroupBaseDataPermissionLevel(aScoringGroupBaseDataViewingPermissionLevel);
		aScoringGroupDetailOTO.setViewScoringGroupCarModelListPermissionLevel(aScoringGroupCarModelListViewingPermissionLevel);
		aScoringGroupDetailOTO.setViewScoringGroupHistoryDataPermissionLevel(aScoringGroupHistoryDataViewingPermissionLevel);
		aScoringGroupDetailOTO.setScoringGroupStateModificationPermissionLevel(aScoringGroupStateModificationPermissionLevel);
		aScoringGroupDetailOTO.setScoringGroupDeletionPermissionLevel(aScoringGroupDeletionPermissionLevel);

		return aScoringGroupDetailOTO;
	}

	/**
	 * Fills {@link BCiScoringGroupDetailOTO}
	 *
	 * @param aScoringGroupDetailOTO TO to fill
	 * @param aMarketEO market
	 * @param aMandantEO mandant
	 * @param aMarketFieldPermissionLevel Permission level
	 * @param aMandantFieldPermissionLevel Permission level
	 * @param aScoringGroupBaseDataViewingPermissionLevel Permission level
	 * @param aScoringGroupCarModelListViewingPermissionLevel Permission level
	 * @param aScoringGroupHistoryDataViewingPermissionLevel Permission level
	 * @param aScoringGroupStateModificationPermissionLevel Permission level
	 * @param aScoringGroupDeletionPermissionLevel Permission level
	 * @return Filled TO
	 */
	public BCigdScoringGroupDetailOTO fillScoringGroupDetailOTOForNew(
			BCigdScoringGroupDetailOTO aScoringGroupDetailOTO,
			BCcMarketEO aMarketEO,
			BCcMandantEO aMandantEO,
			BCnPermissionLevel aMarketFieldPermissionLevel,
			BCnPermissionLevel aMandantFieldPermissionLevel,
			BCnPermissionLevel aScoringGroupBaseDataViewingPermissionLevel,
			BCnPermissionLevel aScoringGroupCarModelListViewingPermissionLevel,
			BCnPermissionLevel aScoringGroupHistoryDataViewingPermissionLevel,
			BCnPermissionLevel aScoringGroupStateModificationPermissionLevel,
			BCnPermissionLevel aScoringGroupDeletionPermissionLevel) {

		fillMarketMandantContextAwareOTO(
				aScoringGroupDetailOTO,
				aMarketEO,
				aMandantEO,
				aMarketFieldPermissionLevel,
				aMandantFieldPermissionLevel);

		aScoringGroupDetailOTO.setScoringGroupId(null);
		aScoringGroupDetailOTO.setScoringGroupCode(null);
		aScoringGroupDetailOTO.setScoringGroupName(null);
		aScoringGroupDetailOTO.setCarModelSetName(null);
		aScoringGroupDetailOTO.setState(null);
		aScoringGroupDetailOTO.setCreatedAt(null);
		aScoringGroupDetailOTO.setCreatedByUserName(null);
		aScoringGroupDetailOTO.setChangedAt(null);
		aScoringGroupDetailOTO.setChangedByUserName(null);

		aScoringGroupDetailOTO.setChangeTimestamp(null);

		aScoringGroupDetailOTO.setViewScoringGroupBaseDataPermissionLevel(aScoringGroupBaseDataViewingPermissionLevel);
		aScoringGroupDetailOTO.setViewScoringGroupCarModelListPermissionLevel(aScoringGroupCarModelListViewingPermissionLevel);
		aScoringGroupDetailOTO.setViewScoringGroupHistoryDataPermissionLevel(aScoringGroupHistoryDataViewingPermissionLevel);
		aScoringGroupDetailOTO.setScoringGroupStateModificationPermissionLevel(aScoringGroupStateModificationPermissionLevel);
		aScoringGroupDetailOTO.setScoringGroupDeletionPermissionLevel(aScoringGroupDeletionPermissionLevel);

		return aScoringGroupDetailOTO;
	}

	/**
	 * Fills {@link BCiScoringGroupBaseDataOTO}
	 *
	 * @param aScoringGroupBaseDataOTO TO to fill
	 * @param aScoringGroupEO Source data
	 * @param aProtocolTypeList protocol type list
	 * @param aPromoCodeSelectionTypeList selection type list
	 * @param aMinimalValidSince minimal valid since
	 * @param aMaximalValidSince maximal valid since
	 * @param aMinimalValidUntil minimal valid until
	 * @param aMaximalValidUntil maximal valid until
	 * @param aMaximalProtocolTypeCount maximal protocol type count
	 * @param aMarketFieldPermissionLevel Permission level
	 * @param aMandantFieldPermissionLevel Permission level
	 * @param aValidSinceFieldPermissionLevel Permission level
	 * @param aValidUntilFieldPermissionLevel permission level
	 * @param aProtocolTypeListFieldPermissionLevel Permission level
	 * @param aCarModelSetFieldPermissionLevel Permission level
	 * @param aIsAutomaticScoringAllowedFieldPermissionLevel Permission level
	 * @param aScoringGroupBaseDataModificationPermissionLevel Permission level
	 * @return Filled TO
	 */
	public BCigdScoringGroupBaseDataOTO fillScoringGroupBaseDataOTO(
			BCigdScoringGroupBaseDataOTO aScoringGroupBaseDataOTO,
			BCcScoringGroupEO aScoringGroupEO,
			List<BCiScoringGroupProtocolTypeItemOTO> aProtocolTypeList,
			List<BCiScoringGroupPromoCodeSelectionTypeItemOTO> aPromoCodeSelectionTypeList,
			Date aMinimalValidSince,
			Date aMaximalValidSince,
			Date aMinimalValidUntil,
			Date aMaximalValidUntil,
			Integer aMaximalProtocolTypeCount,
			BCnPermissionLevel aMarketFieldPermissionLevel,
			BCnPermissionLevel aMandantFieldPermissionLevel,
			BCnPermissionLevel aValidSinceFieldPermissionLevel,
			BCnPermissionLevel aValidUntilFieldPermissionLevel,
			BCnPermissionLevel aProtocolTypeListFieldPermissionLevel,
			BCnPermissionLevel aCarModelSetFieldPermissionLevel,
			BCnPermissionLevel aIsAutomaticScoringAllowedFieldPermissionLevel,
			BCnPermissionLevel aScoringGroupBaseDataModificationPermissionLevel) {

		fillMarketMandantContextAwareOTO(
				aScoringGroupBaseDataOTO, aScoringGroupEO, aMarketFieldPermissionLevel, aMandantFieldPermissionLevel);

		aScoringGroupBaseDataOTO.setScoringGroupId(aScoringGroupEO.getScoringGroupId());
		aScoringGroupBaseDataOTO.setScoringGroupCode(aScoringGroupEO.getScoringGroupCode());
		aScoringGroupBaseDataOTO.setScoringGroupName(aScoringGroupEO.getScoringGroupName());
		aScoringGroupBaseDataOTO.setCarModelSet(createLibraryItemOTO(aScoringGroupEO.getCarModelSet()));
		aScoringGroupBaseDataOTO.setValidSince(aScoringGroupEO.getValidSince());
		aScoringGroupBaseDataOTO.setValidUntil(aScoringGroupEO.getValidUntil());
		aScoringGroupBaseDataOTO.setScoringGroupState(aScoringGroupEO.getState());
		aScoringGroupBaseDataOTO.setSolicitationOrder(aScoringGroupEO.getSolicitationOrder());
		aScoringGroupBaseDataOTO.setAutomaticScoringAllowed(aScoringGroupEO.isAutomaticScoringAllowed());
		aScoringGroupBaseDataOTO.setAutomaticProtocolApprovalForDefaultLevelAllowed(aScoringGroupEO.isAutomaticProtocolApprovalForDefaultLevelAllowed());
		aScoringGroupBaseDataOTO.setMinForcedManualSolicitationScoringPointThreshold(aScoringGroupEO.getMinForcedManualSolicitationScoringPointThreshold());
		aScoringGroupBaseDataOTO.setPromoCodeSelectionTypeList(aPromoCodeSelectionTypeList);
		aScoringGroupBaseDataOTO.setDefaultProtocolValidityType(aScoringGroupEO.getDefaultProtocolValidityType());

		aScoringGroupBaseDataOTO.setProtocolTypeList(aProtocolTypeList);

		aScoringGroupBaseDataOTO.setMinimalValidSince(aMinimalValidSince);
		aScoringGroupBaseDataOTO.setMaximalValidSince(aMaximalValidSince);
		aScoringGroupBaseDataOTO.setMinimalValidUntil(aMinimalValidUntil);
		aScoringGroupBaseDataOTO.setMaximalValidUntil(aMaximalValidUntil);
		aScoringGroupBaseDataOTO.setMaximalProtocolTypeCount(aMaximalProtocolTypeCount);

		aScoringGroupBaseDataOTO.setChangeTimestamp(aScoringGroupEO.getChangeTimestamp());

		aScoringGroupBaseDataOTO.setValidSinceFieldPermissionLevel(aValidSinceFieldPermissionLevel);
		aScoringGroupBaseDataOTO.setValidUntilFieldPermissionLevel(aValidUntilFieldPermissionLevel);
		aScoringGroupBaseDataOTO.setProtocolTypeListFieldPermissionLevel(aProtocolTypeListFieldPermissionLevel);
		aScoringGroupBaseDataOTO.setCarModelSetFieldPermissionLevel(aCarModelSetFieldPermissionLevel);
		aScoringGroupBaseDataOTO.setIsAutomaticScoringAllowedFieldPermissionLevel(aIsAutomaticScoringAllowedFieldPermissionLevel);
		aScoringGroupBaseDataOTO.setScoringGroupBaseDataModificationPermissionLevel(aScoringGroupBaseDataModificationPermissionLevel);

		return aScoringGroupBaseDataOTO;
	}

	/**
	 * Fills {@link BCiScoringGroupPromoCodeSelectionTypeItemOTO}
	 *
	 * @param aPromoCodeSelectionTypeItemOTO TO to fill
	 * @param aIsSelected is selected
	 * @param aPromoCodeSelectionType selection type
	 * @param aFieldPermissionLevel field permission level
	 * @return filled TO
	 */
	public BCigdScoringGroupPromoCodeSelectionTypeItemOTO fillScoringGroupPromoCodeSelectionTypeItemOTO(
			BCigdScoringGroupPromoCodeSelectionTypeItemOTO aPromoCodeSelectionTypeItemOTO,
			boolean aIsSelected,
			BCnScoringGroupPromoCodeSelectionType aPromoCodeSelectionType,
			BCnPermissionLevel aFieldPermissionLevel) {

		aPromoCodeSelectionTypeItemOTO.setSelected(aIsSelected);
		aPromoCodeSelectionTypeItemOTO.setPromoCodeSelectionType(aPromoCodeSelectionType);
		aPromoCodeSelectionTypeItemOTO.setFieldPermissionLevel(aFieldPermissionLevel);

		return aPromoCodeSelectionTypeItemOTO;
	}

	/**
	 * Fills {@link BCiScoringGroupBaseDataOTO}
	 *
	 * @param aScoringGroupBaseDataOTO TO to fill
	 * @param aMarketEO market
	 * @param aMandantEO mandant
	 * @param aIsAutomaticScoringAllowed is automatic scoring allowed
	 * @param aPromoCodeSelectionTypeList selection type list
	 * @param aMinimalValidSince minimal valid since
	 * @param aMaximalValidSince maximal valid since
	 * @param aMinimalValidUntil minimal valid until
	 * @param aMaximalValidUntil maximal valid until
	 * @param aMaximalProtocolTypeCount maximal protocol type count
	 * @param aMarketFieldPermissionLevel Permission level
	 * @param aMandantFieldPermissionLevel Permission level
	 * @param aValidSinceFieldPermissionLevel Permission level
	 * @param aValidUntilFieldPermissionLevel permission level
	 * @param aProtocolTypeListFieldPermissionLevel Permission level
	 * @param aCarModelSetFieldPermissionLevel Permission level
	 * @param aIsAutomaticScoringAllowedFieldPermissionLevel Permission level
	 * @param aScoringGroupBaseDataModificationPermissionLevel Permission level
	 * @return Filled TO
	 */
	public BCigdScoringGroupBaseDataOTO fillScoringGroupBaseDataOTOForNew(
			BCigdScoringGroupBaseDataOTO aScoringGroupBaseDataOTO,
			BCcMarketEO aMarketEO,
			BCcMandantEO aMandantEO,
			boolean aIsAutomaticScoringAllowed,
			List<BCiScoringGroupPromoCodeSelectionTypeItemOTO> aPromoCodeSelectionTypeList,
			Date aMinimalValidSince,
			Date aMaximalValidSince,
			Date aMinimalValidUntil,
			Date aMaximalValidUntil,
			Integer aMaximalProtocolTypeCount,
			BCnPermissionLevel aMarketFieldPermissionLevel,
			BCnPermissionLevel aMandantFieldPermissionLevel,
			BCnPermissionLevel aValidSinceFieldPermissionLevel,
			BCnPermissionLevel aValidUntilFieldPermissionLevel,
			BCnPermissionLevel aProtocolTypeListFieldPermissionLevel,
			BCnPermissionLevel aCarModelSetFieldPermissionLevel,
			BCnPermissionLevel aIsAutomaticScoringAllowedFieldPermissionLevel,
			BCnPermissionLevel aScoringGroupBaseDataModificationPermissionLevel) {

		fillMarketMandantContextAwareOTO(
				aScoringGroupBaseDataOTO,
				aMarketEO,
				aMandantEO,
				aMarketFieldPermissionLevel,
				aMandantFieldPermissionLevel);

		aScoringGroupBaseDataOTO.setScoringGroupId(null);
		aScoringGroupBaseDataOTO.setScoringGroupCode(null);
		aScoringGroupBaseDataOTO.setScoringGroupName(null);
		aScoringGroupBaseDataOTO.setCarModelSet(null);
		aScoringGroupBaseDataOTO.setValidSince(null);
		aScoringGroupBaseDataOTO.setValidUntil(null);
		aScoringGroupBaseDataOTO.setScoringGroupState(BCnScoringGroupState.IN_PROCESS);
		aScoringGroupBaseDataOTO.setSolicitationOrder(null);
		aScoringGroupBaseDataOTO.setAutomaticScoringAllowed(aIsAutomaticScoringAllowed);
		aScoringGroupBaseDataOTO.setAutomaticProtocolApprovalForDefaultLevelAllowed(aIsAutomaticScoringAllowed);
		aScoringGroupBaseDataOTO.setMinForcedManualSolicitationScoringPointThreshold(null);
		aScoringGroupBaseDataOTO.setPromoCodeSelectionTypeList(aPromoCodeSelectionTypeList);
		aScoringGroupBaseDataOTO.setDefaultProtocolValidityType(null);
		aScoringGroupBaseDataOTO.setProtocolTypeList(Collections.emptyList());

		aScoringGroupBaseDataOTO.setMinimalValidSince(aMinimalValidSince);
		aScoringGroupBaseDataOTO.setMaximalValidSince(aMaximalValidSince);
		aScoringGroupBaseDataOTO.setMinimalValidUntil(aMinimalValidUntil);
		aScoringGroupBaseDataOTO.setMaximalValidUntil(aMaximalValidUntil);
		aScoringGroupBaseDataOTO.setMaximalProtocolTypeCount(aMaximalProtocolTypeCount);

		aScoringGroupBaseDataOTO.setChangeTimestamp(null);

		aScoringGroupBaseDataOTO.setValidSinceFieldPermissionLevel(aValidSinceFieldPermissionLevel);
		aScoringGroupBaseDataOTO.setValidUntilFieldPermissionLevel(aValidUntilFieldPermissionLevel);
		aScoringGroupBaseDataOTO.setProtocolTypeListFieldPermissionLevel(aProtocolTypeListFieldPermissionLevel);
		aScoringGroupBaseDataOTO.setCarModelSetFieldPermissionLevel(aCarModelSetFieldPermissionLevel);
		aScoringGroupBaseDataOTO.setIsAutomaticScoringAllowedFieldPermissionLevel(aIsAutomaticScoringAllowedFieldPermissionLevel);
		aScoringGroupBaseDataOTO.setScoringGroupBaseDataModificationPermissionLevel(aScoringGroupBaseDataModificationPermissionLevel);

		return aScoringGroupBaseDataOTO;
	}

	/**
	 * Fills {@link BCiScoringGroupProtocolTypeItemOTO}
	 *
	 * @param aScoringGroupProtocolTypeItemOTO TO to fill
	 * @param aScoringGroupProtocolTypeEO Source data
	 * @param aPromoCodeList promo code list
	 * @return Filled TO
	 */
	public BCigdScoringGroupProtocolTypeItemOTO fillScoringGroupProtocolTypeItemOTO(
			BCigdScoringGroupProtocolTypeItemOTO aScoringGroupProtocolTypeItemOTO,
			BCcScoringGroupProtocolTypeEO aScoringGroupProtocolTypeEO,
			List<BCcPromoCodeEO> aPromoCodeList) {

		BCcProtocolTypeEO protocolTypeEO = aScoringGroupProtocolTypeEO.getProtocolType();

		return fillScoringGroupProtocolTypeItemOTO(
				aScoringGroupProtocolTypeItemOTO,
				protocolTypeEO,
				aPromoCodeList,
				aScoringGroupProtocolTypeEO.getPointsFrom(),
				aScoringGroupProtocolTypeEO.getScoringLevel());
	}

	/**
	 * Fills {@link BCiScoringGroupProtocolTypeItemOTO}
	 *
	 * @param aScoringGroupProtocolTypeItemOTO TO to fill
	 * @param aProtocolTypeEO protocol type EO
	 * @param aPromoCodeList protocol base condition EO
	 * @param aPointsFrom points from
	 * @param aScoringLevel scoring level
	 * @return Filled TO
	 */
	public BCigdScoringGroupProtocolTypeItemOTO fillScoringGroupProtocolTypeItemOTO(
			BCigdScoringGroupProtocolTypeItemOTO aScoringGroupProtocolTypeItemOTO,
			BCcProtocolTypeEO aProtocolTypeEO,
			List<BCcPromoCodeEO> aPromoCodeList,
			BigDecimal aPointsFrom,
			Integer aScoringLevel) {

		String promoCodes =
				aPromoCodeList == null ? null : aPromoCodeList.stream()
						.map(BCcPromoCodeEO::getPromoCode)
						.collect(Collectors.joining(", "));

		aScoringGroupProtocolTypeItemOTO.setProtocolTypeId(aProtocolTypeEO.getProtocolTypeId());
		aScoringGroupProtocolTypeItemOTO.setProtocolTypeCode(aProtocolTypeEO.getProtocolTypeCode());
		aScoringGroupProtocolTypeItemOTO.setProtocolTypeName(aProtocolTypeEO.getProtocolTypeName());
		aScoringGroupProtocolTypeItemOTO.setPromoCodes(promoCodes);
		aScoringGroupProtocolTypeItemOTO.setPointsFrom(aPointsFrom);
		aScoringGroupProtocolTypeItemOTO.setScoringLevel(aScoringLevel);

		return aScoringGroupProtocolTypeItemOTO;
	}

	/**
	 * Fills(@{@link BCiScoringGroupCarModelBrowseViewOTO})
	 *
	 * @param aScoringGroupCarModelBrowseViewOTO ScoringGroupCarModelBrowseViewOTO
	 * @param aReferenceDate ReferenceDate
	 * @param aScoringGroupEO ScoringGroupEO
	 * @param aScoringGroupCarModelItemList ScoringGroupCarModelItemList
	 * @param aScoringGroupCarModelItemCount ScoringGroupCarModelItemCount
	 * @param aScoringGroupCarModelListExportPermissionLevel ScoringGroupCarModelListExportPermissionLevel
	 * @return BCiScoringGroupCarModelBrowseViewOTO
	 */
	public BCiScoringGroupCarModelBrowseViewOTO fillScoringGroupCarModelBrowseViewOTO(
			BCigdScoringGroupCarModelBrowseViewOTO aScoringGroupCarModelBrowseViewOTO,
			Date aReferenceDate,
			BCcScoringGroupEO aScoringGroupEO,
			List<BCiScoringGroupCarModelItemOTO> aScoringGroupCarModelItemList,
			Long aScoringGroupCarModelItemCount,
			BCnPermissionLevel aScoringGroupCarModelListExportPermissionLevel) {

		fillBaseDataList(aScoringGroupCarModelBrowseViewOTO, aScoringGroupCarModelItemList, aScoringGroupCarModelItemCount);
		aScoringGroupCarModelBrowseViewOTO.setReferenceDate(aReferenceDate);
		aScoringGroupCarModelBrowseViewOTO.setMinimalReferenceDate(aScoringGroupEO.getValidSince());
		aScoringGroupCarModelBrowseViewOTO.setMaximalReferenceDate(aScoringGroupEO.getValidUntil());
		aScoringGroupCarModelBrowseViewOTO.setScoringGroupCarModelListExportPermissionLevel(aScoringGroupCarModelListExportPermissionLevel);
		return aScoringGroupCarModelBrowseViewOTO;
	}

	/**
	 * Fills(@{@link BCiScoringGroupHistoryDataOTO})
	 *
	 * @param aScoringGroupHistoryDataOTO OTO to fill
	 * @param aScoringGroupHistoryList scoring group history EO
	 * @param aProtocolTypeHistoryDescriptionList protocol type name value map
	 * @return Filled TO
	 */
	public BCigdScoringGroupHistoryDataOTO fillScoringGroupHistoryDataOTO(
			BCigdScoringGroupHistoryDataOTO aScoringGroupHistoryDataOTO,
			List<BCiScoringGroupHistoryItemOTO> aScoringGroupHistoryList,
			List<BCiScoringGroupProtocolTypeHistoryDescriptionOTO> aProtocolTypeHistoryDescriptionList) {

		aScoringGroupHistoryDataOTO.setScoringGroupHistoryList(aScoringGroupHistoryList);
		aScoringGroupHistoryDataOTO.setProtocolTypeHistoryDescriptionList(aProtocolTypeHistoryDescriptionList);
		return aScoringGroupHistoryDataOTO;
	}

	/**
	 * Fills(@{@link BCiScoringGroupHistoryItemOTO})
	 *
	 * @param aScoringGroupHistoryItemOTO OTO to fill
	 * @param aScoringGroupHistoryEO scoring group history EO
	 * @param aProtocolTypeNameValueMap protocol type name value map
	 * @param aProtocolTypePointsFromValueMap protocol type points from value map
	 * @return filled TO
	 */
	public BCigdScoringGroupHistoryItemOTO fillScoringGroupHistoryItemOTO(
			BCigdScoringGroupHistoryItemOTO aScoringGroupHistoryItemOTO,
			BCcScoringGroupHistoryEO aScoringGroupHistoryEO,
			Map<String, String> aProtocolTypeNameValueMap,
			Map<String, BigDecimal> aProtocolTypePointsFromValueMap) {

		BCcCarModelSetEO carModelSetEO = aScoringGroupHistoryEO.getCarModelSet();
		aScoringGroupHistoryItemOTO.setScoringGroupHistoryId(aScoringGroupHistoryEO.getScoringGroupHistoryId());
		aScoringGroupHistoryItemOTO.setScoringGroupName(aScoringGroupHistoryEO.getScoringGroupName());
		aScoringGroupHistoryItemOTO.setCarModelSetCode(carModelSetEO.getCarModelSetCode());
		aScoringGroupHistoryItemOTO.setCarModelSetName(carModelSetEO.getCarModelSetName());
		aScoringGroupHistoryItemOTO.setValidSince(aScoringGroupHistoryEO.getValidSince());
		aScoringGroupHistoryItemOTO.setValidUntil(aScoringGroupHistoryEO.getValidUntil());
		aScoringGroupHistoryItemOTO.setScoringGroupState(aScoringGroupHistoryEO.getState());
		aScoringGroupHistoryItemOTO.setSolicitationOrder(aScoringGroupHistoryEO.getSolicitationOrder());
		aScoringGroupHistoryItemOTO.setAutomaticScoringAllowed(aScoringGroupHistoryEO.isAutomaticScoringAllowed());
		aScoringGroupHistoryItemOTO.setAutomaticProtocolApprovalForDefaultLevelAllowed(aScoringGroupHistoryEO.isAutomaticProtocolApprovalForDefaultLevelAllowed());
		aScoringGroupHistoryItemOTO.setMinForcedManualSolicitationScoringPointThreshold(aScoringGroupHistoryEO.getMinForcedManualSolicitationScoringPointThreshold());
		aScoringGroupHistoryItemOTO.setPromoCodeSelectionType(aScoringGroupHistoryEO.getPromoCodeSelectionType());
		aScoringGroupHistoryItemOTO.setDefaultProtocolValidityType(aScoringGroupHistoryEO.getDefaultProtocolValidityType());
		aScoringGroupHistoryItemOTO.setChangedAt(aScoringGroupHistoryEO.getChangedAt());
		aScoringGroupHistoryItemOTO.setChangedByUserName(resolveDisplayName(aScoringGroupHistoryEO.getChangedBy()));

		aScoringGroupHistoryItemOTO.setProtocolTypeNameValueMap(aProtocolTypeNameValueMap);
		aScoringGroupHistoryItemOTO.setProtocolTypePointsFromValueMap(aProtocolTypePointsFromValueMap);
		return aScoringGroupHistoryItemOTO;
	}

	/**
	 * Fills(@{@link BCiScoringGroupProtocolTypeHistoryDescriptionOTO})
	 *
	 * @param aScoringGroupProtocolTypeHistoryDescriptionOTO OTO to fill
	 * @param aScoringLevel scoring level
	 * @param aProtocolTypeNameFieldCode protocol type name field code
	 * @param aPointsFromFieldCode points from field code
	 * @return filled TO
	 */
	public BCigdScoringGroupProtocolTypeHistoryDescriptionOTO fillScoringGroupProtocolTypeHistoryDescriptionOTO(
			BCigdScoringGroupProtocolTypeHistoryDescriptionOTO aScoringGroupProtocolTypeHistoryDescriptionOTO,
			Integer aScoringLevel,
			String aProtocolTypeNameFieldCode,
			String aPointsFromFieldCode) {

		aScoringGroupProtocolTypeHistoryDescriptionOTO.setScoringLevel(aScoringLevel);
		aScoringGroupProtocolTypeHistoryDescriptionOTO.setProtocolTypeNameFieldCode(aProtocolTypeNameFieldCode);
		aScoringGroupProtocolTypeHistoryDescriptionOTO.setPointsFromFieldCode(aPointsFromFieldCode);

		return aScoringGroupProtocolTypeHistoryDescriptionOTO;
	}

	/**
	 * Fills(@{@link BCiScoringGroupProtocolTypeModificationResultOTO})
	 *
	 * @param aScoringGroupProtocolTypeModificationResultOTO TO to fill
	 * @param aCarModelSetEO car model set EO
	 * @param aValidSince valid since
	 * @param aValidUntil valid until
	 * @param aSuccess success
	 * @param aMessageOTO message OTO
	 * @param aMinimalValidSince minimal valid since
	 * @param aMaximalValidSince maximal valid since
	 * @param aMinimalValidUntil minimal valid until
	 * @param aMaximalValidUntil maximal valid until
	 * @param aMaximalProtocolTypeCount maximal protocol type count
	 * @param aPromoCodeSelectionTypeList promo code selection type list
	 * @param aProtocolTypeList protocol type list
	 * @param aValidUntilFieldPermissionLevel field permission
	 * @param aProtocolTypeListFieldPermissionLevel field permission
	 * @return Filled TO
	 */
	public BCigdScoringGroupProtocolTypeModificationResultOTO fillScoringGroupProtocolTypeModificationResultOTO(
			BCigdScoringGroupProtocolTypeModificationResultOTO aScoringGroupProtocolTypeModificationResultOTO,
			BCcCarModelSetEO aCarModelSetEO,
			Date aValidSince,
			Date aValidUntil,
			boolean aSuccess,
			BCiMessageOTO aMessageOTO,
			Date aMinimalValidSince,
			Date aMaximalValidSince,
			Date aMinimalValidUntil,
			Date aMaximalValidUntil,
			Integer aMaximalProtocolTypeCount, List<BCiScoringGroupPromoCodeSelectionTypeItemOTO> aPromoCodeSelectionTypeList,
			List<BCiScoringGroupProtocolTypeItemOTO> aProtocolTypeList,
			BCnPermissionLevel aValidUntilFieldPermissionLevel,
			BCnPermissionLevel aProtocolTypeListFieldPermissionLevel) {

		fillScoringGroupValidationResultOTO(
				aScoringGroupProtocolTypeModificationResultOTO,
				aMessageOTO,
				aMinimalValidSince,
				aMaximalValidSince,
				aMinimalValidUntil,
				aMaximalValidUntil,
				aMaximalProtocolTypeCount,
				aPromoCodeSelectionTypeList,
				aProtocolTypeList,
				aValidUntilFieldPermissionLevel,
				aProtocolTypeListFieldPermissionLevel);

		aScoringGroupProtocolTypeModificationResultOTO.setCarModelSet(createLibraryItemOTO(aCarModelSetEO));
		aScoringGroupProtocolTypeModificationResultOTO.setValidSince(aValidSince);
		aScoringGroupProtocolTypeModificationResultOTO.setValidUntil(aValidUntil);

		aScoringGroupProtocolTypeModificationResultOTO.setSuccess(aSuccess);

		return aScoringGroupProtocolTypeModificationResultOTO;
	}

	/**
	 * Fills(@{@link BCiScoringGroupValidationResultOTO})
	 *
	 * @param aScoringGroupValidationResultOTO TO to fill
	 * @param aMessageOTO message OTO
	 * @param aMinimalValidSince minimal valid since
	 * @param aMaximalValidSince maximal valid since
	 * @param aMinimalValidUntil minimal valid until
	 * @param aMaximalValidUntil maximal valid until
	 * @param aMaximalProtocolTypeCount maximal protocol type count
	 * @param aPromoCodeSelectionTypeList promo code selection type list
	 * @param aProtocolTypeList protocol type list
	 * @param aValidUntilFieldPermissionLevel field permission
	 * @param aProtocolTypeListFieldPermissionLevel field permission
	 * @return Filled TO
	 */
	public BCigdScoringGroupValidationResultOTO fillScoringGroupValidationResultOTO(
			BCigdScoringGroupValidationResultOTO aScoringGroupValidationResultOTO,
			BCiMessageOTO aMessageOTO,
			Date aMinimalValidSince,
			Date aMaximalValidSince,
			Date aMinimalValidUntil,
			Date aMaximalValidUntil,
			Integer aMaximalProtocolTypeCount, List<BCiScoringGroupPromoCodeSelectionTypeItemOTO> aPromoCodeSelectionTypeList,
			List<BCiScoringGroupProtocolTypeItemOTO> aProtocolTypeList,
			BCnPermissionLevel aValidUntilFieldPermissionLevel,
			BCnPermissionLevel aProtocolTypeListFieldPermissionLevel) {

		aScoringGroupValidationResultOTO.setMessage(aMessageOTO);
		aScoringGroupValidationResultOTO.setMinimalValidSince(aMinimalValidSince);
		aScoringGroupValidationResultOTO.setMaximalValidSince(aMaximalValidSince);
		aScoringGroupValidationResultOTO.setMinimalValidUntil(aMinimalValidUntil);
		aScoringGroupValidationResultOTO.setMaximalValidUntil(aMaximalValidUntil);
		aScoringGroupValidationResultOTO.setMaximalProtocolTypeCount(aMaximalProtocolTypeCount);
		aScoringGroupValidationResultOTO.setPromoCodeSelectionTypeList(aPromoCodeSelectionTypeList);
		aScoringGroupValidationResultOTO.setProtocolTypeList(aProtocolTypeList);

		aScoringGroupValidationResultOTO.setValidUntilFieldPermissionLevel(aValidUntilFieldPermissionLevel);
		aScoringGroupValidationResultOTO.setProtocolTypeListFieldPermissionLevel(aProtocolTypeListFieldPermissionLevel);

		return aScoringGroupValidationResultOTO;
	}

	/**
	 * Fills(@{@link BCiAvailableProtocolTypeItemOTO})
	 *
	 * @param aAvailableProtocolTypeItemOTO TO to fill
	 * @param aProtocolBaseConditionEO protocol bae condition
	 * @return Filled TO
	 */
	public BCigdAvailableProtocolTypeItemOTO fillAvailableProtocolTypeItemOTO(
			BCigdAvailableProtocolTypeItemOTO aAvailableProtocolTypeItemOTO,
			BCcProtocolBaseConditionEO aProtocolBaseConditionEO) {

		String promoCodes = aProtocolBaseConditionEO.getProtocolBaseConditionPromoCodeCollection().stream()
				.map(BCcProtocolBaseConditionPromoCodeEO::getPromoCode)
				.map(BCcPromoCodeEO::getPromoCode)
				.collect(Collectors.joining(","));

		aAvailableProtocolTypeItemOTO.setProtocolTypeName(aProtocolBaseConditionEO.getProtocolType().getProtocolTypeName());
		aAvailableProtocolTypeItemOTO.setPromoCodes(promoCodes);
		aAvailableProtocolTypeItemOTO.setCarModelSetName(
				aProtocolBaseConditionEO.getCarModelSet() == null ? null : aProtocolBaseConditionEO.getCarModelSet().getCarModelSetName());
		aAvailableProtocolTypeItemOTO.setValidSince(aProtocolBaseConditionEO.getValidSince());
		aAvailableProtocolTypeItemOTO.setValidUntil(aProtocolBaseConditionEO.getValidUntil());
		aAvailableProtocolTypeItemOTO.setProtocolBaseConditionId(aProtocolBaseConditionEO.getProtocolBaseConditionId());
		aAvailableProtocolTypeItemOTO.setProtocolBaseConditionName(aProtocolBaseConditionEO.getProtocolBaseConditionName());
		aAvailableProtocolTypeItemOTO.setProtocolBaseConditionState(aProtocolBaseConditionEO.getState());
		return aAvailableProtocolTypeItemOTO;
	}

	/**
	 * Fills {@link BCigdScoringGroupModificationResultOTO}
	 *
	 * @param aScoringGroupModificationResultOTO TO to fill
	 * @param aIsSuccess is success
	 * @param aScoringGroupEO scoring group EO
	 * @param aSkippableMessageList skippable messages
	 * @return Filled TO
	 */
	public BCigdScoringGroupModificationResultOTO fillScoringGroupModificationResultOTO(
			BCigdScoringGroupModificationResultOTO aScoringGroupModificationResultOTO,
			boolean aIsSuccess,
			BCcScoringGroupEO aScoringGroupEO,
			List<BCiSkippableMessageOTO> aSkippableMessageList) {

		aScoringGroupModificationResultOTO.setSuccess(aIsSuccess);
		aScoringGroupModificationResultOTO.setScoringGroupId(aScoringGroupEO.getScoringGroupId());
		aScoringGroupModificationResultOTO.setSkippableMessageList(aSkippableMessageList);

		return aScoringGroupModificationResultOTO;
	}

	/**
	 * Fills(@{@link BCigdGridFieldDefinitionOTO})
	 *
	 * @param aGridFieldDefinitionOTO GridFieldDefinitionOTO
	 * @param aScoringGroupCarModelFieldDefinition ScoringGroupCarModelFieldDefinition
	 * @return BCigdGridFieldDefinitionOTO
	 */
	public BCigdGridFieldDefinitionOTO fillScoringGroupCarModelGridFieldDefinitionOTO(
			BCigdGridFieldDefinitionOTO aGridFieldDefinitionOTO,
			BCiScoringGroupCarModelFieldDefinition aScoringGroupCarModelFieldDefinition) {

		aGridFieldDefinitionOTO.setSystemName(aScoringGroupCarModelFieldDefinition.getFieldIndent());
		aGridFieldDefinitionOTO.setDisplayName(BCsLocalizator.getText(
				BCrgPSAFSBundle.FACADE_SCORINGGROUP_CARMODELBROWSEDSCIOUNTCOLUMN,
				aScoringGroupCarModelFieldDefinition.getScoringLevel()));
		aGridFieldDefinitionOTO.setDataType(BigDecimal.class.getSimpleName());
		aGridFieldDefinitionOTO.setTooltip(null);
		aGridFieldDefinitionOTO.setWidth(160);
		aGridFieldDefinitionOTO.setFilterable(true);
		aGridFieldDefinitionOTO.setHideable(true);
		aGridFieldDefinitionOTO.setSortable(false);
		return aGridFieldDefinitionOTO;
	}

	/**
	 * Fills(@{@link BCigdScoringGroupCarModelGridConfigurationOTO})
	 *
	 * @param aScoringGroupCarModelGridConfigurationOTO ScoringGroupCarModelGridConfigurationOTO
	 * @param aGridConfigurationOTO GridConfigurationOTO
	 * @param aGridFieldDefinitionOTOList GridFieldDefinitionOTOList
	 * @return BCigdScoringGroupCarModelGridConfigurationOTO
	 */
	public BCigdScoringGroupCarModelGridConfigurationOTO fillScoringGroupCarModelGridConfigurationOTO(
			BCigdScoringGroupCarModelGridConfigurationOTO aScoringGroupCarModelGridConfigurationOTO,
			BCiGridConfigurationOTO aGridConfigurationOTO,
			List<BCiGridFieldDefinitionOTO> aGridFieldDefinitionOTOList) {

		BCsBeanUtils.copyObjectProperties(aScoringGroupCarModelGridConfigurationOTO, aGridConfigurationOTO);
		aScoringGroupCarModelGridConfigurationOTO.setFieldDefinitionList(aGridFieldDefinitionOTOList);
		return aScoringGroupCarModelGridConfigurationOTO;
	}

}