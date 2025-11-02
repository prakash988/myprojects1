package com.bcpraha.prj.psafs.bl.facade.protocol.solicitation;

import java.math.BigDecimal;
import java.time.temporal.ChronoUnit;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Component;

import com.bcpraha.common.common.BCiMessageOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.util.common.BCsBeanUtils;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.BCsCommonConsts;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;
import com.bcpraha.prj.psafs.bl.common.protocol.BCiProtocolSolicitationAnalysisScoringLevelFieldDefinition;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolSolicitationAnalysisFieldType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolSolicitationAnalysisTreeItemType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnScoringGroupCarModelState;
import com.bcpraha.prj.psafs.bl.common.to.protocol.solicitation.analysis.BCiProtocolSolicitationAnalysisCarModelFlatItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.solicitation.analysis.BCiProtocolSolicitationAnalysisCarModelItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.solicitation.analysis.BCiProtocolSolicitationAnalysisCellValueOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.solicitation.analysis.BCiProtocolSolicitationAnalysisCommonItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.solicitation.analysis.BCiProtocolSolicitationAnalysisCurrentDiscountFlatCellValueOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.solicitation.analysis.BCiProtocolSolicitationAnalysisDataFlatCellValueOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.solicitation.analysis.BCiProtocolSolicitationAnalysisManualSolicitationCellValueOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.solicitation.analysis.BCiProtocolSolicitationAnalysisNewDiscountCellValueOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.solicitation.analysis.BCiProtocolSolicitationAnalysisNewDiscountFlatCellValueOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.solicitation.analysis.BCiProtocolSolicitationAnalysisTreeItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.solicitation.analysis.BCigdProtocolSolicitationAnalysisCarModelItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.solicitation.analysis.BCigdProtocolSolicitationAnalysisCellValueOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.solicitation.analysis.BCigdProtocolSolicitationAnalysisCommonItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.solicitation.analysis.BCigdProtocolSolicitationAnalysisManualSolicitationCellValueOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.solicitation.analysis.BCigdProtocolSolicitationAnalysisNewDiscountCellValueOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.solicitation.analysis.BCigdProtocolSolicitationAnalysisTreeItemOTO;
import com.bcpraha.prj.psafs.bl.facade.protocol.common.BCcProtocolCommonTOHelper;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.analysis.BCiProtocolSolicitationAnalysisCarModelBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.analysis.BCiProtocolSolicitationAnalysisCarModelGridConfigurationOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.analysis.BCiProtocolSolicitationAnalysisFilterOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.analysis.BCiProtocolSolicitationAnalysisGridFieldDefinitionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.analysis.BCiProtocolSolicitationAnalysisGroupFieldDefinitionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.analysis.BCiProtocolSolicitationAnalysisScoringLevelGroupFieldDefinitionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.analysis.BCiProtocolSolicitationAnalysisTreeDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.analysis.BCiScoringGroupChangeRequestCarModelModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.analysis.BCiScoringGroupChangeRequestExecutionDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.analysis.BCigdProtocolSolicitationAnalysisCarModelBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.analysis.BCigdProtocolSolicitationAnalysisCarModelGridConfigurationOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.analysis.BCigdProtocolSolicitationAnalysisFilterOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.analysis.BCigdProtocolSolicitationAnalysisGridFieldDefinitionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.analysis.BCigdProtocolSolicitationAnalysisGroupFieldDefinitionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.analysis.BCigdProtocolSolicitationAnalysisScoringLevelGroupFieldDefinitionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.analysis.BCigdProtocolSolicitationAnalysisTreeDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.analysis.BCigdScoringGroupChangeRequestCarModelModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.analysis.BCigdScoringGroupChangeRequestExecutionDataOTO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolSolicitationAnalysisKpiEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcScoringGroupChangeRequestEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcScoringGroupEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcScoringGroupProtocolBaseConditionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcScoringGroupProtocolTypeEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;

/**
 * <p>
 * Title: {@link BCcProtocolSolicitationAnalysisTOHelper}
 * </p>
 * <p>
 * Description: Protocol solicitation analysis TO helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 09.11.2023 9:52
 */
@Component
public class BCcProtocolSolicitationAnalysisTOHelper extends BCcProtocolCommonTOHelper {

	/**
	 * Fills {@link BCiProtocolSolicitationAnalysisFilterOTO}
	 *
	 * @param aProtocolSolicitationAnalysisFilterOTO TO to fill
	 * @param aMarketEO market
	 * @param aMandantEO mandant EO
	 * @param aScoringGroupEO scoring group EO
	 * @param aScoringGroupChangeRequestEO scoring group change erquest EO
	 * @param aExecutedScoringGroupChangeRequestEO executed scoring group change request EO
	 * @param aFollowupProtocolBaseConditionValidSince followup protocol base condition valid since
	 * @param aMarketFieldPermissionLevel field permission
	 * @param aMandantFieldPermissionLevel field permission
	 * @param aScoringGroupChangeRequestViewingPermissionLevel permission
	 * @param aScoringGroupChangeRequestCreationPermissionLevel permission
	 * @param aScoringGroupChangeRequestExecutionPermissionLevel permission
	 * @param aScoringGroupChangeRequestCancellationPermissionLevel permission
	 * @param aProtocolSolicitationAnalysisTreeDataViewingPermissionLevel permission
	 * @return filled TO
	 */
	public BCigdProtocolSolicitationAnalysisFilterOTO fillProtocolSolicitationAnalysisFilterOTO(
			BCigdProtocolSolicitationAnalysisFilterOTO aProtocolSolicitationAnalysisFilterOTO,
			BCcMarketEO aMarketEO,
			BCcMandantEO aMandantEO,
			BCcScoringGroupEO aScoringGroupEO,
			BCcScoringGroupChangeRequestEO aScoringGroupChangeRequestEO,
			BCcScoringGroupChangeRequestEO aExecutedScoringGroupChangeRequestEO,
			Date aFollowupProtocolBaseConditionValidSince, BCnPermissionLevel aMarketFieldPermissionLevel,
			BCnPermissionLevel aMandantFieldPermissionLevel,
			BCnPermissionLevel aScoringGroupChangeRequestViewingPermissionLevel,
			BCnPermissionLevel aScoringGroupChangeRequestCreationPermissionLevel,
			BCnPermissionLevel aScoringGroupChangeRequestExecutionPermissionLevel,
			BCnPermissionLevel aScoringGroupChangeRequestCancellationPermissionLevel,
			BCnPermissionLevel aProtocolSolicitationAnalysisTreeDataViewingPermissionLevel) {

		fillMarketMandantContextAwareOTO(
				aProtocolSolicitationAnalysisFilterOTO,
				aMarketEO,
				aMandantEO,
				aMarketFieldPermissionLevel,
				aMandantFieldPermissionLevel);

		Integer currentBaseConditionsActiveInDays = null;
		boolean isCurrentBaseConditionsActiveInDaysWarning = false;

		String carModelSetName = null;
		if (aScoringGroupEO != null) {
			carModelSetName = aScoringGroupEO.getCarModelSet().getCarModelSetName();

			BCcScoringGroupProtocolTypeEO scoringGroupProtocolTypeEO = aScoringGroupEO.getScoringGroupProtocolTypeCollection().stream().findFirst().orElse(
					null);
			if (scoringGroupProtocolTypeEO != null) {
				Date currentDate = BCsDateTimeUtils.createCurrentDate();
				Date maxValidSince = scoringGroupProtocolTypeEO.getScoringGroupProtocolBaseConditionCollection().stream()
						.map(BCcScoringGroupProtocolBaseConditionEO::getProtocolBaseCondition)
						.map(BCcProtocolBaseConditionEO::getValidSince)
						.filter(e -> currentDate.compareTo(e) >= 0)
						.max(Comparator.naturalOrder())
						.orElse(null);
				Integer analysisPeriodInDays = aScoringGroupEO.getProtocolSolicitationAnalysisKpiCollection().stream().map(
						BCcProtocolSolicitationAnalysisKpiEO::getAnalysisPeriodInDays).max(
						Comparator.naturalOrder()).orElse(null);
				if (maxValidSince != null) {
					currentBaseConditionsActiveInDays = Math.toIntExact(ChronoUnit.DAYS.between(
							BCsCommonUtils.resolveLocalDate(maxValidSince),
							BCsCommonUtils.resolveLocalDate(currentDate)));

					if (analysisPeriodInDays != null && analysisPeriodInDays > currentBaseConditionsActiveInDays) {
						isCurrentBaseConditionsActiveInDaysWarning = true;
					}
				}
			}
		}
		boolean isCurrentScoringGroupAlreadySplittedWarning = false;
		String scoringGroupSplittedByUserName = null;
		Date scoringGroupSplittedAt = null;
		Date followupProtocolBaseConditionValidSince = null;
		if (aExecutedScoringGroupChangeRequestEO != null) {
			isCurrentScoringGroupAlreadySplittedWarning = true;
			scoringGroupSplittedByUserName = resolveDisplayName(aExecutedScoringGroupChangeRequestEO.getChangedBy());
			scoringGroupSplittedAt = aExecutedScoringGroupChangeRequestEO.getChangedAt();
			followupProtocolBaseConditionValidSince = aFollowupProtocolBaseConditionValidSince;
		}

		aProtocolSolicitationAnalysisFilterOTO.setScoringGroup(createLibraryItemOTO(aScoringGroupEO));
		aProtocolSolicitationAnalysisFilterOTO.setCarModelSetName(carModelSetName);
		aProtocolSolicitationAnalysisFilterOTO.setScoringGroupChangeRequestId(
				aScoringGroupChangeRequestEO != null ? aScoringGroupChangeRequestEO.getScoringGroupChangeRequestId() : null);
		aProtocolSolicitationAnalysisFilterOTO.setScoringGroupChangeRequestChangeTimestamp(
				aScoringGroupChangeRequestEO != null ? aScoringGroupChangeRequestEO.getChangeTimestamp() : null);

		aProtocolSolicitationAnalysisFilterOTO.setCurrentBaseConditionsActiveInDays(currentBaseConditionsActiveInDays);
		aProtocolSolicitationAnalysisFilterOTO.setCurrentBaseConditionsActiveInDaysWarning(isCurrentBaseConditionsActiveInDaysWarning);

		aProtocolSolicitationAnalysisFilterOTO.setScoringGroupSplittedByUserName(scoringGroupSplittedByUserName);
		aProtocolSolicitationAnalysisFilterOTO.setScoringGroupSplittedAt(scoringGroupSplittedAt);
		aProtocolSolicitationAnalysisFilterOTO.setFollowupProtocolBaseConditionValidSince(followupProtocolBaseConditionValidSince);
		aProtocolSolicitationAnalysisFilterOTO.setCurrentScoringGroupAlreadySplittedWarning(isCurrentScoringGroupAlreadySplittedWarning);

		aProtocolSolicitationAnalysisFilterOTO.setScoringGroupChangeRequestViewingPermissionLevel(
				aScoringGroupChangeRequestViewingPermissionLevel);
		aProtocolSolicitationAnalysisFilterOTO.setScoringGroupChangeRequestCreationPermissionLevel(
				aScoringGroupChangeRequestCreationPermissionLevel);
		aProtocolSolicitationAnalysisFilterOTO.setScoringGroupChangeRequestExecutionPermissionLevel(
				aScoringGroupChangeRequestExecutionPermissionLevel);
		aProtocolSolicitationAnalysisFilterOTO.setScoringGroupChangeRequestCancellationPermissionLevel(
				aScoringGroupChangeRequestCancellationPermissionLevel);
		aProtocolSolicitationAnalysisFilterOTO.setProtocolSolicitationAnalysisTreeDataViewingPermissionLevel(
				aProtocolSolicitationAnalysisTreeDataViewingPermissionLevel);

		return aProtocolSolicitationAnalysisFilterOTO;
	}

	/**
	 * Fills {@link BCiProtocolSolicitationAnalysisCarModelBrowseViewOTO}
	 *
	 * @param aProtocolSolicitationAnalysisCarModelBrowseViewOTO OTO to fill
	 * @param aItemList items
	 * @param aItemCount count
	 * @param aProtocolSolicitationAnalysisCarModelListExportPermissionLevel permission level
	 * @return filled TO
	 */
	public BCigdProtocolSolicitationAnalysisCarModelBrowseViewOTO fillProtocolSolicitationAnalysisCarModelBrowseViewOTO(
			BCigdProtocolSolicitationAnalysisCarModelBrowseViewOTO aProtocolSolicitationAnalysisCarModelBrowseViewOTO,
			List<BCiProtocolSolicitationAnalysisCarModelItemOTO> aItemList,
			Long aItemCount,
			BCnPermissionLevel aProtocolSolicitationAnalysisCarModelListExportPermissionLevel) {

		fillBaseDataList(aProtocolSolicitationAnalysisCarModelBrowseViewOTO, aItemList, aItemCount);

		aProtocolSolicitationAnalysisCarModelBrowseViewOTO.setProtocolSolicitationAnalysisCarModelListExportPermissionLevel(
				aProtocolSolicitationAnalysisCarModelListExportPermissionLevel);

		return aProtocolSolicitationAnalysisCarModelBrowseViewOTO;
	}

	/**
	 * Fills {@link BCiProtocolSolicitationAnalysisCarModelGridConfigurationOTO}
	 *
	 * @param aProtocolSolicitationAnalysisCarModelGridConfigurationOTO OTO to fill
	 * @param aGridConfigurationOTO grid configuration OTO
	 * @param aScoringLevelGroupFieldDefinitionList scoring level group field definition list
	 * @return filled TO
	 */
	public BCigdProtocolSolicitationAnalysisCarModelGridConfigurationOTO fillProtocolSolicitationAnalysisCarModelGridConfigurationOTO(
			BCigdProtocolSolicitationAnalysisCarModelGridConfigurationOTO aProtocolSolicitationAnalysisCarModelGridConfigurationOTO,
			BCiGridConfigurationOTO aGridConfigurationOTO,
			List<BCiProtocolSolicitationAnalysisScoringLevelGroupFieldDefinitionOTO> aScoringLevelGroupFieldDefinitionList) {

		BCsBeanUtils.copyObjectProperties(aProtocolSolicitationAnalysisCarModelGridConfigurationOTO, aGridConfigurationOTO);
		aProtocolSolicitationAnalysisCarModelGridConfigurationOTO.setScoringLevelGroupFieldDefinitionList(aScoringLevelGroupFieldDefinitionList);

		return aProtocolSolicitationAnalysisCarModelGridConfigurationOTO;
	}

	/**
	 * Fills {@link BCiProtocolSolicitationAnalysisScoringLevelGroupFieldDefinitionOTO}
	 *
	 * @param aProtocolSolicitationAnalysisScoringLevelGroupFieldDefinitionOTO OTO to fill
	 * @param aScoringLevel group name
	 * @param aGroupFieldDefinitionList group field definition list
	 * @return filled TO
	 */
	public BCigdProtocolSolicitationAnalysisScoringLevelGroupFieldDefinitionOTO fillProtocolSolicitationAnalysisScoringLevelGroupFieldDefinitionOTO(
			BCigdProtocolSolicitationAnalysisScoringLevelGroupFieldDefinitionOTO aProtocolSolicitationAnalysisScoringLevelGroupFieldDefinitionOTO,
			Integer aScoringLevel,
			List<BCiProtocolSolicitationAnalysisGroupFieldDefinitionOTO> aGroupFieldDefinitionList) {

		aProtocolSolicitationAnalysisScoringLevelGroupFieldDefinitionOTO.setScoringLevel(aScoringLevel);
		aProtocolSolicitationAnalysisScoringLevelGroupFieldDefinitionOTO.setGroupFieldDefinitionList(aGroupFieldDefinitionList);

		return aProtocolSolicitationAnalysisScoringLevelGroupFieldDefinitionOTO;
	}

	/**
	 * Fills {@link BCiProtocolSolicitationAnalysisGroupFieldDefinitionOTO}
	 *
	 * @param aProtocolSolicitationAnalysisGroupFieldDefinitionOTO OTO to fill
	 * @param aProtocolSolicitationAnalysisFieldType protocol solicitation analysis field type
	 * @param aAnalysisPeriodInDays analysis period in days
	 * @param aFieldDefinitionList field definition list
	 * @return filled TO
	 */
	public BCigdProtocolSolicitationAnalysisGroupFieldDefinitionOTO fillProtocolSolicitationAnalysisGroupFieldDefinitionOTO(
			BCigdProtocolSolicitationAnalysisGroupFieldDefinitionOTO aProtocolSolicitationAnalysisGroupFieldDefinitionOTO,
			BCnProtocolSolicitationAnalysisFieldType aProtocolSolicitationAnalysisFieldType,
			Integer aAnalysisPeriodInDays,
			List<BCiProtocolSolicitationAnalysisGridFieldDefinitionOTO> aFieldDefinitionList) {

		String groupName = resolveProtocolSolicitationAnalysisGroupFieldName(aProtocolSolicitationAnalysisFieldType, aAnalysisPeriodInDays);

		aProtocolSolicitationAnalysisGroupFieldDefinitionOTO.setGroupName(groupName);
		aProtocolSolicitationAnalysisGroupFieldDefinitionOTO.setFieldDefinitionList(aFieldDefinitionList);

		return aProtocolSolicitationAnalysisGroupFieldDefinitionOTO;
	}

	private String resolveProtocolSolicitationAnalysisGroupFieldName(
			BCnProtocolSolicitationAnalysisFieldType aProtocolSolicitationAnalysisFieldType,
			Integer aAnalysisPeriodInDays) {

		if (BCnProtocolSolicitationAnalysisFieldType.CURRENT_DISCOUNT.equals(aProtocolSolicitationAnalysisFieldType)) {
			return null;
		}
		else if (BCnProtocolSolicitationAnalysisFieldType.NEW_DISCOUNT.equals(aProtocolSolicitationAnalysisFieldType)) {
			return BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_PROTOCOLSOLICITATION_NEWDISCOUNTGROUP);
		}
		else if (
				(BCnProtocolSolicitationAnalysisFieldType.MANUAL_SOLICITATION_RATIO.equals(aProtocolSolicitationAnalysisFieldType)
						|| BCnProtocolSolicitationAnalysisFieldType.AVERAGE_REQUESTED_DISCOUNT.equals(aProtocolSolicitationAnalysisFieldType)
						|| BCnProtocolSolicitationAnalysisFieldType.AVERAGE_APPROVED_DISCOUNT.equals(aProtocolSolicitationAnalysisFieldType))
						&& aAnalysisPeriodInDays != null) {
			return BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_PROTOCOLSOLICITATION_KPIGROUP, aAnalysisPeriodInDays);
		}
		else {
			throw new IllegalStateException(
					"Unknown group name for BCnProtocolSolicitationAnalysisFieldType [" + aProtocolSolicitationAnalysisFieldType
							+ "] and analysisPeriodInDays [" + aAnalysisPeriodInDays);
		}
	}

	/**
	 * Fills {@link BCiProtocolSolicitationAnalysisGridFieldDefinitionOTO}
	 *
	 * @param aProtocolSolicitationAnalysisGridFieldDefinitionOTO OTO to fill
	 * @param aFieldDefinition field definition
	 * @return filled TO
	 */
	public BCigdProtocolSolicitationAnalysisGridFieldDefinitionOTO fillProtocolSolicitationAnalysisGridFieldDefinitionOTO(
			BCigdProtocolSolicitationAnalysisGridFieldDefinitionOTO aProtocolSolicitationAnalysisGridFieldDefinitionOTO,
			BCiProtocolSolicitationAnalysisScoringLevelFieldDefinition aFieldDefinition) {

		BCnProtocolSolicitationAnalysisFieldType analysisFieldType = aFieldDefinition.getAnalysisFieldType();

		int width;
		switch (analysisFieldType) {
		case CURRENT_DISCOUNT:
		case AVERAGE_REQUESTED_DISCOUNT:
		case AVERAGE_APPROVED_DISCOUNT:
		case NEW_DISCOUNT:
			width = 130;
			break;
		case MANUAL_SOLICITATION_RATIO:
			width = 160;
			break;
		default:
			throw new IllegalStateException("Unexpected value: " + analysisFieldType);
		}

		aProtocolSolicitationAnalysisGridFieldDefinitionOTO.setFieldType(analysisFieldType);
		aProtocolSolicitationAnalysisGridFieldDefinitionOTO.setSystemName(aFieldDefinition.getFieldIdent());
		aProtocolSolicitationAnalysisGridFieldDefinitionOTO.setDisplayName(BCsLocalizator.getText(analysisFieldType.getLocalizationKey()));
		aProtocolSolicitationAnalysisGridFieldDefinitionOTO.setDataType(BigDecimal.class.getSimpleName());
		aProtocolSolicitationAnalysisGridFieldDefinitionOTO.setTooltip(null);
		aProtocolSolicitationAnalysisGridFieldDefinitionOTO.setWidth(width);
		aProtocolSolicitationAnalysisGridFieldDefinitionOTO.setFilterable(true);
		aProtocolSolicitationAnalysisGridFieldDefinitionOTO.setHideable(true);
		aProtocolSolicitationAnalysisGridFieldDefinitionOTO.setSortable(false);

		return aProtocolSolicitationAnalysisGridFieldDefinitionOTO;
	}

	/**
	 * Fills {@link BCiProtocolSolicitationAnalysisCellValueOTO}
	 *
	 * @param aProtocolSolicitationAnalysisCellValueOTO OTO to fill
	 * @param aAnalysisFieldType analysis field type
	 * @param aDiscount discount
	 * @param aIsDirty is dirty
	 * @param aMinValue minimal value
	 * @param aMaxValue maximal value
	 * @param aChangeDate change date
	 * @param aModificationPermissionLevel modification permission level
	 * @return filled TO
	 */
	public BCigdProtocolSolicitationAnalysisCellValueOTO fillProtocolSolicitationAnalysisCellValueOTO(
			BCigdProtocolSolicitationAnalysisCellValueOTO aProtocolSolicitationAnalysisCellValueOTO,
			BCnProtocolSolicitationAnalysisFieldType aAnalysisFieldType,
			BigDecimal aDiscount,
			boolean aIsDirty,
			BigDecimal aMinValue,
			BigDecimal aMaxValue,
			Date aChangeDate,
			BCnPermissionLevel aModificationPermissionLevel) {

		fillBigDecimalCellValueOTO(
				aProtocolSolicitationAnalysisCellValueOTO,
				aDiscount,
				null,
				aIsDirty,
				aMinValue,
				aMaxValue,
				aChangeDate,
				aModificationPermissionLevel);

		aProtocolSolicitationAnalysisCellValueOTO.setFieldType(aAnalysisFieldType);

		return aProtocolSolicitationAnalysisCellValueOTO;
	}

	/**
	 * Fills {@link BCiProtocolSolicitationAnalysisCellValueOTO}
	 *
	 * @param aProtocolSolicitationAnalysisCellValueOTO OTO to fill
	 * @param aAnalysisFieldType analysis field type
	 * @param aDiscount discount
	 * @param aModificationPermissionLevel modification permission level
	 * @return filled TO
	 */
	public BCigdProtocolSolicitationAnalysisCellValueOTO fillProtocolSolicitationAnalysisCellValueOTO(
			BCigdProtocolSolicitationAnalysisCellValueOTO aProtocolSolicitationAnalysisCellValueOTO,
			BCnProtocolSolicitationAnalysisFieldType aAnalysisFieldType,
			BigDecimal aDiscount,
			BCnPermissionLevel aModificationPermissionLevel) {

		fillProtocolSolicitationAnalysisCellValueOTO(
				aProtocolSolicitationAnalysisCellValueOTO,
				aAnalysisFieldType,
				aDiscount,
				false,
				null,
				null,
				null,
				aModificationPermissionLevel);

		return aProtocolSolicitationAnalysisCellValueOTO;
	}

	/**
	 * Fills {@link BCiProtocolSolicitationAnalysisManualSolicitationCellValueOTO}
	 *
	 * @param aProtocolSolicitationAnalysisManualSolicitationCellValueOTO OTO to fill
	 * @param aAnalysisFieldType analysis field type
	 * @param aAnalysisDataFlatCellValueOTO protocol solicitation analysis data flat cell value OTO
	 * @param aModificationPermissionLevel modification permission level
	 * @return filled TO
	 */
	public BCigdProtocolSolicitationAnalysisManualSolicitationCellValueOTO fillProtocolSolicitationAnalysisManualSolicitationCellValueOTO(
			BCigdProtocolSolicitationAnalysisManualSolicitationCellValueOTO aProtocolSolicitationAnalysisManualSolicitationCellValueOTO,
			BCnProtocolSolicitationAnalysisFieldType aAnalysisFieldType,
			BCiProtocolSolicitationAnalysisDataFlatCellValueOTO aAnalysisDataFlatCellValueOTO,
			BCnPermissionLevel aModificationPermissionLevel) {

		fillProtocolSolicitationAnalysisCellValueOTO(
				aProtocolSolicitationAnalysisManualSolicitationCellValueOTO,
				aAnalysisFieldType,
				aAnalysisDataFlatCellValueOTO != null ? aAnalysisDataFlatCellValueOTO.getManualProtocolSolicitationCountRatio() : null,
				aModificationPermissionLevel);

		aProtocolSolicitationAnalysisManualSolicitationCellValueOTO.setManualProtocolSolicitationCount(
				aAnalysisDataFlatCellValueOTO != null ? aAnalysisDataFlatCellValueOTO.getManualProtocolSolicitationCount() : null);
		aProtocolSolicitationAnalysisManualSolicitationCellValueOTO.setProtocolSolicitationCount(
				aAnalysisDataFlatCellValueOTO != null ? aAnalysisDataFlatCellValueOTO.getProtocolSolicitationCount() : null);

		return aProtocolSolicitationAnalysisManualSolicitationCellValueOTO;
	}

	/**
	 * Fills {@link BCiProtocolSolicitationAnalysisNewDiscountCellValueOTO}
	 *
	 * @param aProtocolSolicitationAnalysisNewDiscountCellValueOTO OTO to fill
	 * @param aAnalysisFieldType analysis field type
	 * @param aNewDiscountFlatCellValueOTO new discount flat cell value OTO
	 * @param aScoringGroupTypeId scoring group type id
	 * @param aModificationPermissionLevel modification permission level
	 * @return filled TO
	 */
	public BCigdProtocolSolicitationAnalysisNewDiscountCellValueOTO fillProtocolSolicitationAnalysisNewDiscountCellValueOTO(
			BCigdProtocolSolicitationAnalysisNewDiscountCellValueOTO aProtocolSolicitationAnalysisNewDiscountCellValueOTO,
			BCnProtocolSolicitationAnalysisFieldType aAnalysisFieldType,
			BCiProtocolSolicitationAnalysisNewDiscountFlatCellValueOTO aNewDiscountFlatCellValueOTO,
			BCcDataId aScoringGroupTypeId,
			BCnPermissionLevel aModificationPermissionLevel) {

		fillProtocolSolicitationAnalysisCellValueOTO(
				aProtocolSolicitationAnalysisNewDiscountCellValueOTO,
				aAnalysisFieldType,
				aNewDiscountFlatCellValueOTO.getDiscount(),
				!BCsCommonUtils.bigDecimalsEqual(
						aNewDiscountFlatCellValueOTO.getDiscount(),
						aNewDiscountFlatCellValueOTO.getOriginalDiscount()),
				new BigDecimal(BCsCommonConsts.MINIMAL_PROTOCOL_DISCOUNT),
				new BigDecimal(BCsCommonConsts.MAXIMAL_PROTOCOL_DISCOUNT),
				aNewDiscountFlatCellValueOTO.getChangeDate(),
				aModificationPermissionLevel);

		aProtocolSolicitationAnalysisNewDiscountCellValueOTO.setScoringGroupProtocolTypeId(aScoringGroupTypeId);

		return aProtocolSolicitationAnalysisNewDiscountCellValueOTO;
	}

	/**
	 * Fills {@link BCiProtocolSolicitationAnalysisNewDiscountCellValueOTO}
	 *
	 * @param aProtocolSolicitationAnalysisNewDiscountCellValueOTO OTO to fill
	 * @param aAnalysisFieldType analysis field type
	 * @param aCurrentDiscountFlatCellValueOTO current value
	 * @param aScoringGroupTypeId scoring group type id
	 * @param aModificationPermissionLevel modification permission level
	 * @return filled TO
	 */
	public BCigdProtocolSolicitationAnalysisNewDiscountCellValueOTO fillProtocolSolicitationAnalysisNewDiscountCellValueOTO(
			BCigdProtocolSolicitationAnalysisNewDiscountCellValueOTO aProtocolSolicitationAnalysisNewDiscountCellValueOTO,
			BCnProtocolSolicitationAnalysisFieldType aAnalysisFieldType,
			BCiProtocolSolicitationAnalysisCurrentDiscountFlatCellValueOTO aCurrentDiscountFlatCellValueOTO,
			BCcDataId aScoringGroupTypeId,
			BCnPermissionLevel aModificationPermissionLevel) {

		fillProtocolSolicitationAnalysisCellValueOTO(
				aProtocolSolicitationAnalysisNewDiscountCellValueOTO,
				aAnalysisFieldType,
				aCurrentDiscountFlatCellValueOTO != null ? aCurrentDiscountFlatCellValueOTO.getDefaultDiscount() : null,
				false,
				new BigDecimal(BCsCommonConsts.MINIMAL_PROTOCOL_DISCOUNT),
				new BigDecimal(BCsCommonConsts.MAXIMAL_PROTOCOL_DISCOUNT),
				null,
				aModificationPermissionLevel);

		aProtocolSolicitationAnalysisNewDiscountCellValueOTO.setScoringGroupProtocolTypeId(aScoringGroupTypeId);

		return aProtocolSolicitationAnalysisNewDiscountCellValueOTO;
	}

	/**
	 * Fills {@link BCiProtocolSolicitationAnalysisCarModelItemOTO}
	 *
	 * @param aProtocolSolicitationAnalysisCarModelItemOTO OTO to fill
	 * @param aProtocolSolicitationAnalysisCarModelFlatItemOTO flat item OTO
	 * @param aCarModelState car model state
	 * @param aAnalysisCurrentDiscountValueMap current discount value map
	 * @param aAnalysisManualSolicitationValueMap manual solicitation value map
	 * @param aAnalysisAverageRequestedDiscountValueMap average requested discount value map
	 * @param aAnalysisAverageApprovedDiscountValueMap average approved discount value map
	 * @param aAnalysisNewDiscountValueMap new discount value map
	 * @return filled TO
	 */
	public BCigdProtocolSolicitationAnalysisCarModelItemOTO fillProtocolSolicitationAnalysisCarModelItemOTO(
			BCigdProtocolSolicitationAnalysisCarModelItemOTO aProtocolSolicitationAnalysisCarModelItemOTO,
			BCiProtocolSolicitationAnalysisCarModelFlatItemOTO aProtocolSolicitationAnalysisCarModelFlatItemOTO,
			BCnScoringGroupCarModelState aCarModelState,
			Map<String, BCiProtocolSolicitationAnalysisCellValueOTO> aAnalysisCurrentDiscountValueMap,
			Map<String, BCiProtocolSolicitationAnalysisManualSolicitationCellValueOTO> aAnalysisManualSolicitationValueMap,
			Map<String, BCiProtocolSolicitationAnalysisCellValueOTO> aAnalysisAverageRequestedDiscountValueMap,
			Map<String, BCiProtocolSolicitationAnalysisCellValueOTO> aAnalysisAverageApprovedDiscountValueMap,
			Map<String, BCiProtocolSolicitationAnalysisNewDiscountCellValueOTO> aAnalysisNewDiscountValueMap) {

		fillProtocolSolicitationAnalysisCommonItemOTO(
				aProtocolSolicitationAnalysisCarModelItemOTO,
				aAnalysisCurrentDiscountValueMap,
				aAnalysisManualSolicitationValueMap,
				aAnalysisAverageRequestedDiscountValueMap,
				aAnalysisAverageApprovedDiscountValueMap);

		aProtocolSolicitationAnalysisCarModelItemOTO.setCarModelId(aProtocolSolicitationAnalysisCarModelFlatItemOTO.getCarModelId());
		aProtocolSolicitationAnalysisCarModelItemOTO.setSortOrder(aProtocolSolicitationAnalysisCarModelFlatItemOTO.getSortOrder());
		aProtocolSolicitationAnalysisCarModelItemOTO.setCarModelCode(aProtocolSolicitationAnalysisCarModelFlatItemOTO.getCarModelCode());
		aProtocolSolicitationAnalysisCarModelItemOTO.setCarModelName(aProtocolSolicitationAnalysisCarModelFlatItemOTO.getCarModelName());
		aProtocolSolicitationAnalysisCarModelItemOTO.setCarModelState(aCarModelState);
		aProtocolSolicitationAnalysisCarModelItemOTO.setAnalysisNewDiscountValueMap(aAnalysisNewDiscountValueMap);

		return aProtocolSolicitationAnalysisCarModelItemOTO;
	}

	/**
	 * Fills {@link BCiProtocolSolicitationAnalysisCommonItemOTO}
	 *
	 * @param aProtocolSolicitationAnalysisCommonItemOTO OTO to fill
	 * @param aAnalysisCurrentDiscountValueMap current discount value map
	 * @param aAnalysisManualSolicitationValueMap manual solicitation value map
	 * @param aAnalysisAverageRequestedDiscountValueMap average requested discount value map
	 * @param aAnalysisAverageApprovedDiscountValueMap average approved discount value map
	 * @return filled TO
	 */
	public BCigdProtocolSolicitationAnalysisCommonItemOTO fillProtocolSolicitationAnalysisCommonItemOTO(
			BCigdProtocolSolicitationAnalysisCommonItemOTO aProtocolSolicitationAnalysisCommonItemOTO,
			Map<String, BCiProtocolSolicitationAnalysisCellValueOTO> aAnalysisCurrentDiscountValueMap,
			Map<String, BCiProtocolSolicitationAnalysisManualSolicitationCellValueOTO> aAnalysisManualSolicitationValueMap,
			Map<String, BCiProtocolSolicitationAnalysisCellValueOTO> aAnalysisAverageRequestedDiscountValueMap,
			Map<String, BCiProtocolSolicitationAnalysisCellValueOTO> aAnalysisAverageApprovedDiscountValueMap) {

		aProtocolSolicitationAnalysisCommonItemOTO.setAnalysisCurrentDiscountValueMap(aAnalysisCurrentDiscountValueMap);
		aProtocolSolicitationAnalysisCommonItemOTO.setAnalysisManualSolicitationValueMap(aAnalysisManualSolicitationValueMap);
		aProtocolSolicitationAnalysisCommonItemOTO.setAnalysisAverageRequestedDiscountValueMap(aAnalysisAverageRequestedDiscountValueMap);
		aProtocolSolicitationAnalysisCommonItemOTO.setAnalysisAverageApprovedDiscountValueMap(aAnalysisAverageApprovedDiscountValueMap);

		return aProtocolSolicitationAnalysisCommonItemOTO;
	}

	/**
	 * Fills {@link BCiProtocolSolicitationAnalysisTreeItemOTO}
	 *
	 * @param aProtocolSolicitationAnalysisTreeItemOTO OTO to fill
	 * @param aItemId item id
	 * @param aItemName item name
	 * @param aItemType item type
	 * @param aCarModelId car model name
	 * @param aCarModelCode car model code
	 * @param aLeaf leaf
	 * @param aExpanded expanded
	 * @param aAnalysisCurrentDiscountValueMap current discount value map
	 * @param aAnalysisManualSolicitationValueMap manual solicitation value map
	 * @param aAnalysisAverageRequestedDiscountValueMap average requested discount value map
	 * @param aAnalysisAverageApprovedDiscountValueMap average approved discount value map
	 * @return filled TO
	 */
	public BCigdProtocolSolicitationAnalysisTreeItemOTO fillProtocolSolicitationAnalysisTreeItemOTO(
			BCigdProtocolSolicitationAnalysisTreeItemOTO aProtocolSolicitationAnalysisTreeItemOTO,
			BCcDataId aItemId,
			String aItemName,
			BCnProtocolSolicitationAnalysisTreeItemType aItemType,
			BCcDataId aCarModelId,
			String aCarModelCode,
			Boolean aLeaf,
			Boolean aExpanded,
			Map<String, BCiProtocolSolicitationAnalysisCellValueOTO> aAnalysisCurrentDiscountValueMap,
			Map<String, BCiProtocolSolicitationAnalysisManualSolicitationCellValueOTO> aAnalysisManualSolicitationValueMap,
			Map<String, BCiProtocolSolicitationAnalysisCellValueOTO> aAnalysisAverageRequestedDiscountValueMap,
			Map<String, BCiProtocolSolicitationAnalysisCellValueOTO> aAnalysisAverageApprovedDiscountValueMap) {

		fillTreeItemOTO(aProtocolSolicitationAnalysisTreeItemOTO, null, aLeaf, aExpanded);

		fillProtocolSolicitationAnalysisCommonItemOTO(
				aProtocolSolicitationAnalysisTreeItemOTO,
				aAnalysisCurrentDiscountValueMap,
				aAnalysisManualSolicitationValueMap,
				aAnalysisAverageRequestedDiscountValueMap,
				aAnalysisAverageApprovedDiscountValueMap);

		aProtocolSolicitationAnalysisTreeItemOTO.setItemId(aItemId);
		aProtocolSolicitationAnalysisTreeItemOTO.setItemName(aItemName);
		aProtocolSolicitationAnalysisTreeItemOTO.setItemType(aItemType);
		aProtocolSolicitationAnalysisTreeItemOTO.setCarModelId(aCarModelId);
		aProtocolSolicitationAnalysisTreeItemOTO.setCarModelCode(aCarModelCode);

		return aProtocolSolicitationAnalysisTreeItemOTO;
	}

	/**
	 * Fills {@link BCiProtocolSolicitationAnalysisTreeDataOTO}
	 *
	 * @param aProtocolSolicitationAnalysisTreeDataOTO OTO to fill
	 * @param aGridConfiguration grid configuration
	 * @param aData data
	 * @return filled TO
	 */
	public BCigdProtocolSolicitationAnalysisTreeDataOTO fillProtocolSolicitationAnalysisTreeDataOTO(
			BCigdProtocolSolicitationAnalysisTreeDataOTO aProtocolSolicitationAnalysisTreeDataOTO,
			BCiProtocolSolicitationAnalysisCarModelGridConfigurationOTO aGridConfiguration,
			List<BCiProtocolSolicitationAnalysisTreeItemOTO> aData) {

		aProtocolSolicitationAnalysisTreeDataOTO.setGridConfiguration(aGridConfiguration);
		aProtocolSolicitationAnalysisTreeDataOTO.setData(aData);

		return aProtocolSolicitationAnalysisTreeDataOTO;
	}

	/**
	 * Fills {@link BCiScoringGroupChangeRequestExecutionDataOTO}
	 *
	 * @param aScoringGroupChangeRequestExecutionDataOTO TO to fill
	 * @param aScoringGroupChangeRequestEO scoring group change request EO
	 * @param aValidSince valid since
	 * @param aMinimalValidSince min valid since
	 * @param aMaximalValidSince max valid since
	 * @param aValidUntil valid until
	 * @param aMinimalValidUntil min valid until
	 * @param aMaximalValidUntil max valid until
	 * @return filled TO
	 */
	public BCigdScoringGroupChangeRequestExecutionDataOTO fillScoringGroupChangeRequestExecutionDataOTO(
			BCigdScoringGroupChangeRequestExecutionDataOTO aScoringGroupChangeRequestExecutionDataOTO,
			BCcScoringGroupChangeRequestEO aScoringGroupChangeRequestEO,
			Date aValidSince,
			Date aMinimalValidSince,
			Date aMaximalValidSince,
			Date aValidUntil,
			Date aMinimalValidUntil,
			Date aMaximalValidUntil) {

		aScoringGroupChangeRequestExecutionDataOTO.setScoringGroupChangeRequestId(aScoringGroupChangeRequestEO.getScoringGroupChangeRequestId());
		aScoringGroupChangeRequestExecutionDataOTO.setValidSince(aValidSince);
		aScoringGroupChangeRequestExecutionDataOTO.setValidUntil(aValidUntil);

		aScoringGroupChangeRequestExecutionDataOTO.setMinimalValidSince(aMinimalValidSince);
		aScoringGroupChangeRequestExecutionDataOTO.setMaximalValidSince(aMaximalValidSince);
		aScoringGroupChangeRequestExecutionDataOTO.setMinimalValidUntil(aMinimalValidUntil);
		aScoringGroupChangeRequestExecutionDataOTO.setMaximalValidUntil(aMaximalValidUntil);

		return aScoringGroupChangeRequestExecutionDataOTO;

	}

	/**
	 * Fills {@link BCiScoringGroupChangeRequestCarModelModificationResultOTO}
	 *
	 * @param aScoringGroupChangeRequestCarModelModificationResultOTO OTO to fill
	 * @param aProtocolSolicitationAnalysisCarModelItemOTO protocol solicitation analysis car model item OTO
	 * @param aScoringGroupChangeRequestExecutionPermissionLevel scoring group change request executing permission level
	 * @param aSuccess whether the modification was successful
	 * @param aMessage modification message
	 * @return filled TO
	 */
	public BCigdScoringGroupChangeRequestCarModelModificationResultOTO fillScoringGroupChangeRequestCarModelModificationResultOTO(
			BCigdScoringGroupChangeRequestCarModelModificationResultOTO aScoringGroupChangeRequestCarModelModificationResultOTO,
			BCiProtocolSolicitationAnalysisCarModelItemOTO aProtocolSolicitationAnalysisCarModelItemOTO,
			BCnPermissionLevel aScoringGroupChangeRequestExecutionPermissionLevel,
			boolean aSuccess,
			BCiMessageOTO aMessage) {

		aScoringGroupChangeRequestCarModelModificationResultOTO.setCurrentItem(aProtocolSolicitationAnalysisCarModelItemOTO);
		fillModificationResultOTO(aScoringGroupChangeRequestCarModelModificationResultOTO, aSuccess, aMessage);
		aScoringGroupChangeRequestCarModelModificationResultOTO.setScoringGroupChangeRequestExecutionPermissionLevel(
				aScoringGroupChangeRequestExecutionPermissionLevel);

		return aScoringGroupChangeRequestCarModelModificationResultOTO;
	}

}