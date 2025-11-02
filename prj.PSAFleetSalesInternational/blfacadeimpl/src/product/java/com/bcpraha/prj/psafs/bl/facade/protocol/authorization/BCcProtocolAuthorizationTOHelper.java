package com.bcpraha.prj.psafs.bl.facade.protocol.authorization;

import java.math.BigDecimal;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.common.grid.BCiGridFieldDefinitionOTO;
import com.bcpraha.common.common.grid.BCigdGridFieldDefinitionOTO;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.util.common.BCsBeanUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.protocol.BCiProtocolAuthorizationPromoCodeFieldDefinition;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolAuthorizationLevel;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolAuthorizationRestrictionValueType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolAuthorizationType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBehavior;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiRecordPositionInResultSetOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.authorization.BCiProtocolAuthorizationCarModelFlatItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.authorization.BCiProtocolAuthorizationCarModelItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.authorization.BCiProtocolAuthorizationInconsistencyItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.authorization.BCiProtocolAuthorizationRestrictionCellValueOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.authorization.BCiProtocolAuthorizationRestrictionFlatCellValueOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.authorization.BCiProtocolAuthorizationRestrictionHistoryItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.authorization.BCigdProtocolAuthorizationCarModelItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.authorization.BCigdProtocolAuthorizationRestrictionCellValueOTO;
import com.bcpraha.prj.psafs.bl.facade.protocol.common.BCcProtocolCommonTOHelper;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCiProtocolAuthorizationCarModelBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCiProtocolAuthorizationCarModelGridConfigurationOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCiProtocolAuthorizationCarModelItemITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCiProtocolAuthorizationCarModelTemplateReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCiProtocolAuthorizationDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCiProtocolAuthorizationDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCiProtocolAuthorizationFilterOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCiProtocolAuthorizationInconsistencyBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCiProtocolAuthorizationPromoCodeGroupFieldDefinitionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCiProtocolAuthorizationPromoCodeTemplateReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCiProtocolAuthorizationRestrictionConflictOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCiProtocolAuthorizationRestrictionDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCiProtocolAuthorizationRestrictionHistoryBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCiProtocolAuthorizationRestrictionItemITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCiProtocolAuthorizationRestrictionModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCiProtocolAuthorizationRestrictionSearchResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCiProtocolAuthorizationRestrictionTemplateReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCiProtocolAuthorizationTemplateReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCigdProtocolAuthorizationCarModelBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCigdProtocolAuthorizationCarModelGridConfigurationOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCigdProtocolAuthorizationCarModelItemITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCigdProtocolAuthorizationCarModelTemplateReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCigdProtocolAuthorizationDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCigdProtocolAuthorizationDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCigdProtocolAuthorizationFilterOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCigdProtocolAuthorizationInconsistencyBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCigdProtocolAuthorizationPromoCodeGroupFieldDefinitionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCigdProtocolAuthorizationPromoCodeTemplateReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCigdProtocolAuthorizationRestrictionConflictOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCigdProtocolAuthorizationRestrictionDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCigdProtocolAuthorizationRestrictionHistoryBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCigdProtocolAuthorizationRestrictionItemITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCigdProtocolAuthorizationRestrictionModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCigdProtocolAuthorizationRestrictionSearchResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCigdProtocolAuthorizationRestrictionTemplateReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCigdProtocolAuthorizationTemplateReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCnProtocolAuthorizationExportType;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCnProtocolAuthorizationProtocolLevel;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCnProtocolAuthorizationRestrictionType;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarLineEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarUtilizationEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcPromoCodeEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolAuthorizationCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolAuthorizationEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolAuthorizationRestrictionEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;

/**
 * <p>
 * Title: {@link BCcProtocolAuthorizationTOHelper}
 * </p>
 * <p>
 * Description: Protocol authorization TO helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 10/12/2021 9:59 AM
 */
@Service
public class BCcProtocolAuthorizationTOHelper extends BCcProtocolCommonTOHelper {

	/**
	 * Fills {@link BCiProtocolAuthorizationDataOTO}
	 *
	 * @param aProtocolAuthorizationDataOTO OTO to fill
	 * @param aProtocolAuthorizationEO protocol authorization EO
	 * @param aProtocolAuthorizationFilterOTO filter OTO
	 * @param aConflictCount conflict count
	 * @param aEmptyDiscountCount empty discount count
	 * @param aImportErrorCount import error count
	 * @param aProtocolAuthorizationDataExportPermissionLevel permission level
	 * @param aProtocolAuthorizationDataImportPermissionLevel permission level
	 * @param aProtocolAuthorizationInconsistencyListViewingPermissionLevel permission level
	 * @return filled OTO
	 */
	public BCigdProtocolAuthorizationDataOTO fillProtocolAuthorizationDataOTO(
			BCigdProtocolAuthorizationDataOTO aProtocolAuthorizationDataOTO,
			BCcProtocolAuthorizationEO aProtocolAuthorizationEO,
			BCiProtocolAuthorizationFilterOTO aProtocolAuthorizationFilterOTO,
			Integer aConflictCount,
			Integer aEmptyDiscountCount,
			Integer aImportErrorCount,
			BCnPermissionLevel aProtocolAuthorizationDataExportPermissionLevel,
			BCnPermissionLevel aProtocolAuthorizationDataImportPermissionLevel,
			BCnPermissionLevel aProtocolAuthorizationInconsistencyListViewingPermissionLevel) {

		fillProtocolAuthorizationDataOTO(
				aProtocolAuthorizationDataOTO,
				aProtocolAuthorizationEO.getProtocolAuthorizationId(),
				aProtocolAuthorizationFilterOTO,
				aConflictCount,
				aEmptyDiscountCount,
				aImportErrorCount,
				resolveDisplayName(aProtocolAuthorizationEO.getCreatedBy()),
				aProtocolAuthorizationEO.getCreatedAt(),
				resolveDisplayName(aProtocolAuthorizationEO.getChangedBy()),
				aProtocolAuthorizationEO.getChangedAt(),
				aProtocolAuthorizationDataExportPermissionLevel,
				aProtocolAuthorizationDataImportPermissionLevel,
				aProtocolAuthorizationInconsistencyListViewingPermissionLevel);

		return aProtocolAuthorizationDataOTO;
	}

	/**
	 * Fills {@link BCiProtocolAuthorizationDataOTO}
	 *
	 * @param aProtocolAuthorizationDataOTO OTO to fill
	 * @param aProtocolAuthorizationId authorization id
	 * @param aProtocolAuthorizationFilterOTO filter OTO
	 * @param aConflictCount conflict count
	 * @param aEmptyDiscountCount empty discount count
	 * @param aImportErrorCount import error count
	 * @param aCreatedByUserName created by user name
	 * @param aCreatedAt created at
	 * @param aChangedByUserName changed by user name
	 * @param aChangedAt changed at
	 * @param aProtocolAuthorizationDataExportPermissionLevel permission level
	 * @param aProtocolAuthorizationDataImportPermissionLevel permission level
	 * @param aProtocolAuthorizationInconsistencyListViewingPermissionLevel permission level
	 * @return filled OTO
	 */
	public BCigdProtocolAuthorizationDataOTO fillProtocolAuthorizationDataOTO(
			BCigdProtocolAuthorizationDataOTO aProtocolAuthorizationDataOTO,
			BCcDataId aProtocolAuthorizationId,
			BCiProtocolAuthorizationFilterOTO aProtocolAuthorizationFilterOTO,
			Integer aConflictCount,
			Integer aEmptyDiscountCount,
			Integer aImportErrorCount,
			String aCreatedByUserName,
			Date aCreatedAt,
			String aChangedByUserName,
			Date aChangedAt,
			BCnPermissionLevel aProtocolAuthorizationDataExportPermissionLevel,
			BCnPermissionLevel aProtocolAuthorizationDataImportPermissionLevel,
			BCnPermissionLevel aProtocolAuthorizationInconsistencyListViewingPermissionLevel) {

		aProtocolAuthorizationDataOTO.setProtocolAuthorizationId(aProtocolAuthorizationId);
		aProtocolAuthorizationDataOTO.setProtocolAuthorizationFilter(aProtocolAuthorizationFilterOTO);
		aProtocolAuthorizationDataOTO.setConflictCount(aConflictCount);
		aProtocolAuthorizationDataOTO.setEmptyDiscountCount(aEmptyDiscountCount);
		aProtocolAuthorizationDataOTO.setImportErrorCount(aImportErrorCount);
		aProtocolAuthorizationDataOTO.setCreatedByUserName(aCreatedByUserName);
		aProtocolAuthorizationDataOTO.setCreatedAt(aCreatedAt);
		aProtocolAuthorizationDataOTO.setChangedByUserName(aChangedByUserName);
		aProtocolAuthorizationDataOTO.setChangedAt(aChangedAt);
		aProtocolAuthorizationDataOTO.setProtocolAuthorizationExportPermissionLevel(aProtocolAuthorizationDataExportPermissionLevel);
		aProtocolAuthorizationDataOTO.setProtocolAuthorizationImportPermissionLevel(aProtocolAuthorizationDataImportPermissionLevel);
		aProtocolAuthorizationDataOTO.setProtocolAuthorizationInconsistencyListViewingPermissionLevel(
				aProtocolAuthorizationInconsistencyListViewingPermissionLevel);

		return aProtocolAuthorizationDataOTO;
	}

	/**
	 * @param aProtocolAuthorizationFilterOTO TO to fill
	 * @param aProtocolAuthorizationEO protocol authorization EO
	 * @param aProtocolLevel protocol level
	 * @param aRestrictionType restriction type
	 * @param aIsOnlyActivePromoCodes is only active promo codes
	 * @param aIsUnusedPromoCodesIncluded unused promo codes are also included
	 * @param aIsProtocolBaseConditionFilterActive base condition filter active
	 * @param aProtocolBaseConditionReferenceDate reference date
	 * @param aExportType export type
	 * @param aMarketFieldPermissionLevel permission level
	 * @param aMandantFieldPermissionLevel permission level
	 * @param aProtocolBaseConditionReferenceDateFieldPermissionLevel permission level
	 * @return filled TO
	 */
	public BCigdProtocolAuthorizationFilterOTO fillProtocolAuthorizationFilterOTO(
			BCigdProtocolAuthorizationFilterOTO aProtocolAuthorizationFilterOTO,
			BCcProtocolAuthorizationEO aProtocolAuthorizationEO,
			BCnProtocolAuthorizationProtocolLevel aProtocolLevel,
			BCnProtocolAuthorizationRestrictionType aRestrictionType,
			boolean aIsOnlyActivePromoCodes,
			boolean aIsUnusedPromoCodesIncluded,
			boolean aIsProtocolBaseConditionFilterActive,
			Date aProtocolBaseConditionReferenceDate,
			BCnProtocolAuthorizationExportType aExportType,
			BCnPermissionLevel aMarketFieldPermissionLevel,
			BCnPermissionLevel aMandantFieldPermissionLevel,
			BCnPermissionLevel aProtocolBaseConditionReferenceDateFieldPermissionLevel) {

		fillProtocolAuthorizationFilterOTO(
				aProtocolAuthorizationFilterOTO,
				aProtocolAuthorizationEO.getMarket(),
				aProtocolAuthorizationEO.getMandant(),
				aProtocolAuthorizationEO.getProtocolAuthorizationType(),
				aProtocolAuthorizationEO.getProtocolAuthorizationLevel(),
				aProtocolAuthorizationEO.getProtocolBehavior(),
				aProtocolLevel,
				aRestrictionType,
				aIsOnlyActivePromoCodes,
				aIsUnusedPromoCodesIncluded,
				aIsProtocolBaseConditionFilterActive,
				aProtocolBaseConditionReferenceDate,
				aExportType,
				aMarketFieldPermissionLevel, aMandantFieldPermissionLevel, aProtocolBaseConditionReferenceDateFieldPermissionLevel);

		return aProtocolAuthorizationFilterOTO;

	}

	/**
	 * @param aProtocolAuthorizationFilterOTO TO to fill
	 * @param aMarketEO market
	 * @param aMandantEO mandant
	 * @param aProtocolAuthorizationType authorization type
	 * @param aProtocolAuthorizationLevel protocol authorization level
	 * @param aProtocolBehavior protocol behavior
	 * @param aProtocolLevel protocol level
	 * @param aRestrictionType restriction type
	 * @param aIsOnlyActivePromoCodes is only active promo codes
	 * @param aIsUnusedPromoCodesIncluded unused promo codes are also included
	 * @param aIsProtocolBaseConditionFilterActive base condition filter active
	 * @param aProtocolBaseConditionReferenceDate reference date
	 * @param aExportType export type
	 * @param aMarketFieldPermissionLevel permission level
	 * @param aMandantFieldPermissionLevel permission level
	 * @param aProtocolBaseConditionReferenceDateFieldPermissionLevel permission level
	 * @return filled TO
	 */
	public BCigdProtocolAuthorizationFilterOTO fillProtocolAuthorizationFilterOTO(
			BCigdProtocolAuthorizationFilterOTO aProtocolAuthorizationFilterOTO,
			BCcMarketEO aMarketEO,
			BCcMandantEO aMandantEO,
			BCnProtocolAuthorizationType aProtocolAuthorizationType,
			BCnProtocolAuthorizationLevel aProtocolAuthorizationLevel,
			BCnProtocolBehavior aProtocolBehavior,
			BCnProtocolAuthorizationProtocolLevel aProtocolLevel,
			BCnProtocolAuthorizationRestrictionType aRestrictionType,
			boolean aIsOnlyActivePromoCodes,
			boolean aIsUnusedPromoCodesIncluded,
			boolean aIsProtocolBaseConditionFilterActive,
			Date aProtocolBaseConditionReferenceDate,
			BCnProtocolAuthorizationExportType aExportType,
			BCnPermissionLevel aMarketFieldPermissionLevel,
			BCnPermissionLevel aMandantFieldPermissionLevel,
			BCnPermissionLevel aProtocolBaseConditionReferenceDateFieldPermissionLevel) {

		fillMarketMandantContextAwareOTO(
				aProtocolAuthorizationFilterOTO,
				aMarketEO,
				aMandantEO,
				aMarketFieldPermissionLevel,
				aMandantFieldPermissionLevel);

		aProtocolAuthorizationFilterOTO.setProtocolAuthorizationType(aProtocolAuthorizationType);
		aProtocolAuthorizationFilterOTO.setProtocolAuthorizationLevel(aProtocolAuthorizationLevel);
		aProtocolAuthorizationFilterOTO.setProtocolBehavior(aProtocolBehavior);
		aProtocolAuthorizationFilterOTO.setProtocolLevel(aProtocolLevel);
		aProtocolAuthorizationFilterOTO.setRestrictionType(aRestrictionType);
		aProtocolAuthorizationFilterOTO.setOnlyActivePromoCodes(aIsOnlyActivePromoCodes);
		aProtocolAuthorizationFilterOTO.setUnusedPromoCodesIncluded(aIsUnusedPromoCodesIncluded);
		aProtocolAuthorizationFilterOTO.setProtocolBaseConditionFilterActive(aIsProtocolBaseConditionFilterActive);
		aProtocolAuthorizationFilterOTO.setProtocolBaseConditionReferenceDate(aProtocolBaseConditionReferenceDate);
		aProtocolAuthorizationFilterOTO.setCurrencySymbol(aMarketEO == null ? null : aMarketEO.getCurrency().getCurrencySymbol());
		aProtocolAuthorizationFilterOTO.setExportType(aExportType);

		aProtocolAuthorizationFilterOTO.setProtocolBaseConditionReferenceDateFieldPermissionLevel(
				aProtocolBaseConditionReferenceDateFieldPermissionLevel);

		return aProtocolAuthorizationFilterOTO;
	}

	/**
	 * Fills {@link BCiProtocolAuthorizationCarModelBrowseViewOTO}
	 *
	 * @param aProtocolAuthorizationCarModelBrowseViewOTO protocol authorization car model browse view OTO
	 * @param aProtocolAuthorizationCarModelItemList protocol authorization car model browse data
	 * @param aTotalCount total count
	 * @param aTotalProtocolAuthorizationCarModelItemOTO total item
	 * @param aProtocolAuthorizationCarModelListExportPermissionLevel permission level
	 * @return filled protocol authorization car model browse view OTO
	 */
	public BCigdProtocolAuthorizationCarModelBrowseViewOTO fillProtocolAuthorizationCarModelBrowseViewOTO(
			BCigdProtocolAuthorizationCarModelBrowseViewOTO aProtocolAuthorizationCarModelBrowseViewOTO,
			List<BCiProtocolAuthorizationCarModelItemOTO> aProtocolAuthorizationCarModelItemList,
			Long aTotalCount,
			BCiProtocolAuthorizationCarModelItemOTO aTotalProtocolAuthorizationCarModelItemOTO,
			BCnPermissionLevel aProtocolAuthorizationCarModelListExportPermissionLevel) {

		fillBaseDataList(aProtocolAuthorizationCarModelBrowseViewOTO, aProtocolAuthorizationCarModelItemList, aTotalCount);
		aProtocolAuthorizationCarModelBrowseViewOTO.setSummaryItem(aTotalProtocolAuthorizationCarModelItemOTO);

		aProtocolAuthorizationCarModelBrowseViewOTO.setProtocolAuthorizationCarModelListExportPermissionLevel(
				aProtocolAuthorizationCarModelListExportPermissionLevel);

		return aProtocolAuthorizationCarModelBrowseViewOTO;
	}

	/**
	 * Fills {@link BCiProtocolAuthorizationCarModelItemOTO}
	 *
	 * @param aProtocolAuthorizationCarModelItemOTO OTO to fill
	 * @param aProtocolAuthorizationCarModelFlatItemOTO the source data
	 * @param aRestrictionValueMap the discount value map
	 * @return Filled OTO
	 */
	public BCigdProtocolAuthorizationCarModelItemOTO fillProtocolAuthorizationCarModelItemOTO(
			BCigdProtocolAuthorizationCarModelItemOTO aProtocolAuthorizationCarModelItemOTO,
			BCiProtocolAuthorizationCarModelFlatItemOTO aProtocolAuthorizationCarModelFlatItemOTO,
			Map<String, BCiProtocolAuthorizationRestrictionCellValueOTO> aRestrictionValueMap) {

		Collection<BCiProtocolAuthorizationRestrictionCellValueOTO> restrictionValueList = aRestrictionValueMap.values();

		boolean isEmptyDiscount = false;
		boolean isConflict = false;
		boolean isImportError = false;

		for (BCiProtocolAuthorizationRestrictionCellValueOTO discountCellValueOTO : restrictionValueList) {
			isEmptyDiscount = isEmptyDiscount || discountCellValueOTO.getValue() == null;
			isConflict = isConflict || discountCellValueOTO.isConflict();
			isImportError = isImportError || discountCellValueOTO.isImportError();

			if (isEmptyDiscount && isConflict && isImportError) {
				break;
			}
		}

		aProtocolAuthorizationCarModelItemOTO.setProtocolAuthorizationCarModelId(aProtocolAuthorizationCarModelFlatItemOTO.getProtocolAuthorizationCarModelId());
		aProtocolAuthorizationCarModelItemOTO.setCarModelCode(aProtocolAuthorizationCarModelFlatItemOTO.getCarModelCode());
		aProtocolAuthorizationCarModelItemOTO.setCarLineCode(aProtocolAuthorizationCarModelFlatItemOTO.getCarLineCode());
		aProtocolAuthorizationCarModelItemOTO.setCarModelName(aProtocolAuthorizationCarModelFlatItemOTO.getCarModelName());
		aProtocolAuthorizationCarModelItemOTO.setCarLineName(aProtocolAuthorizationCarModelFlatItemOTO.getCarLineName());
		aProtocolAuthorizationCarModelItemOTO.setCarUtilization(aProtocolAuthorizationCarModelFlatItemOTO.getCarUtilization());
		aProtocolAuthorizationCarModelItemOTO.setEmptyDiscount(isEmptyDiscount);
		aProtocolAuthorizationCarModelItemOTO.setConflict(isConflict);
		aProtocolAuthorizationCarModelItemOTO.setImportError(isImportError);
		aProtocolAuthorizationCarModelItemOTO.setRestrictionValueMap(aRestrictionValueMap);

		return aProtocolAuthorizationCarModelItemOTO;

	}

	/**
	 * Fills {{@link BCiProtocolAuthorizationRestrictionCellValueOTO}
	 *
	 * @param aProtocolAuthorizationRestrictionCellValueOTO OTO to fill
	 * @param aProtocolAuthorizationRestrictionFlatCellValueOTO the source data
	 * @param aProtocolAuthorizationRestrictionViewingPermissionLevel permission level
	 * @param aProtocolAuthorizationRestrictionModificationPermissionLevel the permission level of the modification
	 * @return filled OTO
	 */
	public BCigdProtocolAuthorizationRestrictionCellValueOTO fillProtocolAuthorizationRestrictionCellValueOTO(
			BCigdProtocolAuthorizationRestrictionCellValueOTO aProtocolAuthorizationRestrictionCellValueOTO,
			BCiProtocolAuthorizationRestrictionFlatCellValueOTO aProtocolAuthorizationRestrictionFlatCellValueOTO,
			BCnPermissionLevel aProtocolAuthorizationRestrictionViewingPermissionLevel,
			BCnPermissionLevel aProtocolAuthorizationRestrictionModificationPermissionLevel) {

		fillProtocolAuthorizationRestrictionCellValueOTO(
				aProtocolAuthorizationRestrictionCellValueOTO,
				aProtocolAuthorizationRestrictionFlatCellValueOTO.getProtocolAuthorizationRestrictionId(),
				aProtocolAuthorizationRestrictionFlatCellValueOTO.getRestrictionValueType(),
				aProtocolAuthorizationRestrictionFlatCellValueOTO.getRestrictionValue(),
				aProtocolAuthorizationRestrictionFlatCellValueOTO.isConflict(),
				aProtocolAuthorizationRestrictionFlatCellValueOTO.isImportError(),
				aProtocolAuthorizationRestrictionFlatCellValueOTO.getChangeDate(),
				aProtocolAuthorizationRestrictionViewingPermissionLevel,
				aProtocolAuthorizationRestrictionModificationPermissionLevel);

		return aProtocolAuthorizationRestrictionCellValueOTO;
	}

	/**
	 * Fills {{@link BCiProtocolAuthorizationRestrictionCellValueOTO}
	 *
	 * @param aProtocolAuthorizationRestrictionCellValueOTO OTO to fill
	 * @param aProtocolAuthorizationRestrictionId the identifier of the protocol authorization restriction
	 * @param aRestrictionValueType the restriction value type
	 * @param aDiscount the discount value
	 * @param aIsConflict the "conflict" flag
	 * @param aIsImportError the "import error" flag
	 * @param aChangeDate the change date
	 * @param aProtocolAuthorizationRestrictionViewingPermissionLevel permission level
	 * @param aProtocolAuthorizationRestrictionModificationPermissionLevel the permission level of the modification
	 * @return filled OTO
	 */
	public BCigdProtocolAuthorizationRestrictionCellValueOTO fillProtocolAuthorizationRestrictionCellValueOTO(
			BCigdProtocolAuthorizationRestrictionCellValueOTO aProtocolAuthorizationRestrictionCellValueOTO,
			BCcDataId aProtocolAuthorizationRestrictionId,
			BCnProtocolAuthorizationRestrictionValueType aRestrictionValueType,
			BigDecimal aDiscount,
			boolean aIsConflict,
			boolean aIsImportError,
			Date aChangeDate,
			BCnPermissionLevel aProtocolAuthorizationRestrictionViewingPermissionLevel,
			BCnPermissionLevel aProtocolAuthorizationRestrictionModificationPermissionLevel) {

		fillBigDecimalCellValueOTO(
				aProtocolAuthorizationRestrictionCellValueOTO,
				aDiscount,
				null,
				false,
				null,
				null,
				aChangeDate,
				aProtocolAuthorizationRestrictionModificationPermissionLevel);

		aProtocolAuthorizationRestrictionCellValueOTO.setProtocolAuthorizationRestrictionId(aProtocolAuthorizationRestrictionId);
		aProtocolAuthorizationRestrictionCellValueOTO.setRestrictionValueType(aRestrictionValueType);
		aProtocolAuthorizationRestrictionCellValueOTO.setConflict(aIsConflict);
		aProtocolAuthorizationRestrictionCellValueOTO.setImportError(aIsImportError);
		aProtocolAuthorizationRestrictionCellValueOTO.setViewProtocolAuthorizationRestriction(
				aProtocolAuthorizationRestrictionModificationPermissionLevel);

		return aProtocolAuthorizationRestrictionCellValueOTO;
	}

	/**
	 * Fills {@link BCiProtocolAuthorizationCarModelGridConfigurationOTO}
	 *
	 * @param aProtocolAuthorizationCarModelGridConfigurationOTO OTO to fill
	 * @param aGridConfigurationOTO the original grid configuration
	 * @param aPromoCodeGroupFieldDefinitionList the list of promo code group field definitions
	 * @return Filled OTO
	 */
	public BCigdProtocolAuthorizationCarModelGridConfigurationOTO fillProtocolAuthorizationCarModelGridConfigurationOTO(
			BCigdProtocolAuthorizationCarModelGridConfigurationOTO aProtocolAuthorizationCarModelGridConfigurationOTO,
			BCiGridConfigurationOTO aGridConfigurationOTO,
			List<BCiProtocolAuthorizationPromoCodeGroupFieldDefinitionOTO> aPromoCodeGroupFieldDefinitionList) {

		BCsBeanUtils.copyObjectProperties(aProtocolAuthorizationCarModelGridConfigurationOTO, aGridConfigurationOTO);
		aProtocolAuthorizationCarModelGridConfigurationOTO.setPromoCodeGroupFieldDefinitionList(aPromoCodeGroupFieldDefinitionList);

		return aProtocolAuthorizationCarModelGridConfigurationOTO;
	}

	/**
	 * Fills {@link BCiProtocolAuthorizationPromoCodeGroupFieldDefinitionOTO}
	 *
	 * @param aProtocolAuthorizationPromoCodeGroupFieldDefinitionOTO OTO to fill
	 * @param aPromoCodeEO the promo code EO
	 * @param aFieldDefinitionList the list of field definitions
	 * @return filled OTO
	 */
	public BCigdProtocolAuthorizationPromoCodeGroupFieldDefinitionOTO fillProtocolAuthorizationPromoCodeGroupFieldDefinitionOTO(
			BCigdProtocolAuthorizationPromoCodeGroupFieldDefinitionOTO aProtocolAuthorizationPromoCodeGroupFieldDefinitionOTO,
			BCcPromoCodeEO aPromoCodeEO,
			List<BCiGridFieldDefinitionOTO> aFieldDefinitionList) {

		aProtocolAuthorizationPromoCodeGroupFieldDefinitionOTO.setPromoCode(aPromoCodeEO.getPromoCode());
		aProtocolAuthorizationPromoCodeGroupFieldDefinitionOTO.setFieldDefinitionList(aFieldDefinitionList);

		return aProtocolAuthorizationPromoCodeGroupFieldDefinitionOTO;
	}

	/**
	 * Fills {@link BCiGridFieldDefinitionOTO}
	 *
	 * @param aGridFieldDefinitionOTO TO to fill
	 * @param aPromoCodeFieldDefinition Source data
	 * @return Filled TO
	 */
	public BCigdGridFieldDefinitionOTO fillProtocolAuthorizationPromoCodeGridFieldDefinitionOTO(
			BCigdGridFieldDefinitionOTO aGridFieldDefinitionOTO,
			BCiProtocolAuthorizationPromoCodeFieldDefinition aPromoCodeFieldDefinition) {

		BCnProtocolAuthorizationRestrictionValueType restrictionValueType = aPromoCodeFieldDefinition.getRestrictionValueType();

		aGridFieldDefinitionOTO.setSystemName(aPromoCodeFieldDefinition.getFieldIdent());
		aGridFieldDefinitionOTO.setDisplayName(BCsLocalizator.getText(restrictionValueType.getLocalizationKey()));
		aGridFieldDefinitionOTO.setDataType(BigDecimal.class.getSimpleName());
		aGridFieldDefinitionOTO.setTooltip(null);
		aGridFieldDefinitionOTO.setWidth(100);
		aGridFieldDefinitionOTO.setFilterable(true);
		aGridFieldDefinitionOTO.setHideable(true);
		aGridFieldDefinitionOTO.setSortable(false);

		return aGridFieldDefinitionOTO;
	}

	/**
	 * Fills {@link BCiProtocolAuthorizationTemplateReportDataOTO}
	 *
	 * @param aProtocolAuthorizationTemplateReportDataOTO OTO to fill
	 * @param aProtocolAuthorizationEO protocol authorization eo
	 * @param aRestrictionType restriction type
	 * @param aTotalTemplateReportItemOTO total template report item OTO
	 * @param aPromoCodeList promo code list
	 * @param aProtocolAuthorizationCarModelTemplateReportItemList the protocol authorization car model template report item list
	 * @return Filled OTO
	 */
	public BCigdProtocolAuthorizationTemplateReportDataOTO fillProtocolAuthorizationTemplateReportDataOTO(
			BCigdProtocolAuthorizationTemplateReportDataOTO aProtocolAuthorizationTemplateReportDataOTO,
			BCcProtocolAuthorizationEO aProtocolAuthorizationEO,
			BCnProtocolAuthorizationRestrictionType aRestrictionType,
			BCiProtocolAuthorizationCarModelTemplateReportItemOTO aTotalTemplateReportItemOTO,
			List<BCiProtocolAuthorizationPromoCodeTemplateReportItemOTO> aPromoCodeList,
			List<BCiProtocolAuthorizationCarModelTemplateReportItemOTO> aProtocolAuthorizationCarModelTemplateReportItemList) {

		aProtocolAuthorizationTemplateReportDataOTO.setMarketCode(aProtocolAuthorizationEO.getMarket().getMarketCode());
		aProtocolAuthorizationTemplateReportDataOTO.setMarketName(aProtocolAuthorizationEO.getMarket().getMarketName());
		aProtocolAuthorizationTemplateReportDataOTO.setMandant(aProtocolAuthorizationEO.getMandant().getMandant());
		aProtocolAuthorizationTemplateReportDataOTO.setProtocolAuthorizationLevel(aProtocolAuthorizationEO.getProtocolAuthorizationLevel());
		aProtocolAuthorizationTemplateReportDataOTO.setProtocolBehavior(aProtocolAuthorizationEO.getProtocolBehavior());
		aProtocolAuthorizationTemplateReportDataOTO.setProtocolAuthorizationType(aProtocolAuthorizationEO.getProtocolAuthorizationType());
		aProtocolAuthorizationTemplateReportDataOTO.setCurrencySymbol(aProtocolAuthorizationEO.getMarket().getCurrency().getCurrencySymbol());
		aProtocolAuthorizationTemplateReportDataOTO.setRestrictionType(aRestrictionType);
		aProtocolAuthorizationTemplateReportDataOTO.setTotalTemplateReportItemOTO(aTotalTemplateReportItemOTO);
		aProtocolAuthorizationTemplateReportDataOTO.setPromoCodeList(aPromoCodeList);
		aProtocolAuthorizationTemplateReportDataOTO.setProtocolAuthorizationCarModelTemplateReportItemList(
				aProtocolAuthorizationCarModelTemplateReportItemList);

		return aProtocolAuthorizationTemplateReportDataOTO;
	}

	/**
	 * Fills {@link BCiProtocolAuthorizationPromoCodeTemplateReportItemOTO}
	 *
	 * @param aProtocolAuthorizationPromoCodeTemplateReportItemOTO OTO to fill
	 * @param aPromoCodeEO promo code eo
	 * @param aValidSince formatted valid since
	 * @param aValidUntil formatted valid until
	 * @param aIsSimilar is similar
	 * @return Filled OTO
	 */
	public BCigdProtocolAuthorizationPromoCodeTemplateReportItemOTO fillProtocolAuthorizationPromoCodeTemplateReportItemOTO(
			BCigdProtocolAuthorizationPromoCodeTemplateReportItemOTO aProtocolAuthorizationPromoCodeTemplateReportItemOTO,
			BCcPromoCodeEO aPromoCodeEO,
			String aValidSince,
			String aValidUntil,
			boolean aIsSimilar) {

		aProtocolAuthorizationPromoCodeTemplateReportItemOTO.setPromoCodeId(aPromoCodeEO.getPromoCodeId());
		aProtocolAuthorizationPromoCodeTemplateReportItemOTO.setPromoCode(aPromoCodeEO.getPromoCode());
		aProtocolAuthorizationPromoCodeTemplateReportItemOTO.setValidSince(aValidSince);
		aProtocolAuthorizationPromoCodeTemplateReportItemOTO.setValidUntil(aValidUntil);
		aProtocolAuthorizationPromoCodeTemplateReportItemOTO.setSimilar(aIsSimilar);

		return aProtocolAuthorizationPromoCodeTemplateReportItemOTO;
	}

	/**
	 * Fills {@link BCiProtocolAuthorizationCarModelTemplateReportItemOTO}
	 *
	 * @param aProtocolAuthorizationCarModelTemplateReportItemOTO OTO to fill
	 * @param aProtocolAuthorizationCarModelFlatItemOTO the source data
	 * @param aDiscountValueList the discount value list
	 * @return Filled OTO
	 */
	public BCigdProtocolAuthorizationCarModelTemplateReportItemOTO fillProtocolAuthorizationCarModelTemplateReportItemOTO(
			BCigdProtocolAuthorizationCarModelTemplateReportItemOTO aProtocolAuthorizationCarModelTemplateReportItemOTO,
			BCiProtocolAuthorizationCarModelFlatItemOTO aProtocolAuthorizationCarModelFlatItemOTO,
			List<BCiProtocolAuthorizationRestrictionTemplateReportItemOTO> aDiscountValueList) {

		aProtocolAuthorizationCarModelTemplateReportItemOTO.setProtocolAuthorizationCarModelId(aProtocolAuthorizationCarModelFlatItemOTO.getProtocolAuthorizationCarModelId());
		aProtocolAuthorizationCarModelTemplateReportItemOTO.setCarModelCode(aProtocolAuthorizationCarModelFlatItemOTO.getCarModelCode());
		aProtocolAuthorizationCarModelTemplateReportItemOTO.setCarModelName(aProtocolAuthorizationCarModelFlatItemOTO.getCarModelName());
		aProtocolAuthorizationCarModelTemplateReportItemOTO.setCarLineName(aProtocolAuthorizationCarModelFlatItemOTO.getCarLineName());
		aProtocolAuthorizationCarModelTemplateReportItemOTO.setCarLineCode(aProtocolAuthorizationCarModelFlatItemOTO.getCarLineCode());
		aProtocolAuthorizationCarModelTemplateReportItemOTO.setCarUtilization(aProtocolAuthorizationCarModelFlatItemOTO.getCarUtilization());
		aProtocolAuthorizationCarModelTemplateReportItemOTO.setRestrictionValueList(aDiscountValueList);

		return aProtocolAuthorizationCarModelTemplateReportItemOTO;
	}

	/**
	 * Fills {{@link BCiProtocolAuthorizationRestrictionTemplateReportItemOTO}
	 *
	 * @param aProtocolAuthorizationRestrictionTemplateReportItemOTO OTO to fill
	 * @param aRestrictionValueType the restriction value type
	 * @param aPromoCodeId the identifier of the promo code
	 * @param aValue the restriction value
	 * @return filled OTO
	 */
	public BCigdProtocolAuthorizationRestrictionTemplateReportItemOTO fillProtocolAuthorizationRestrictionTemplateReportItemOTO(
			BCigdProtocolAuthorizationRestrictionTemplateReportItemOTO aProtocolAuthorizationRestrictionTemplateReportItemOTO,
			BCnProtocolAuthorizationRestrictionValueType aRestrictionValueType,
			BigDecimal aValue,
			BCcDataId aPromoCodeId) {

		aProtocolAuthorizationRestrictionTemplateReportItemOTO.setRestrictionValueType(aRestrictionValueType);
		aProtocolAuthorizationRestrictionTemplateReportItemOTO.setRestrictionValue(aValue);
		aProtocolAuthorizationRestrictionTemplateReportItemOTO.setPromoCodeId(aPromoCodeId);
		return aProtocolAuthorizationRestrictionTemplateReportItemOTO;
	}

	/**
	 * Fills {{@link BCiProtocolAuthorizationDataITO}
	 *
	 * @param aProtocolAuthorizationDataITO ITO to fill
	 * @param aMarketCode market code
	 * @param aMandant the discount value
	 * @param aProtocolAuthorizationLevel the discount value type
	 * @param aProtocolBehavior protocol behavior
	 * @param aProtocolAuthorizationCarModelItemList protocol authorization car model item list
	 * @return filled ITO
	 */
	public BCigdProtocolAuthorizationDataITO fillProtocolAuthorizationDataITO(
			BCigdProtocolAuthorizationDataITO aProtocolAuthorizationDataITO,
			String aMarketCode,
			BCnMandant aMandant,
			BCnProtocolAuthorizationLevel aProtocolAuthorizationLevel,
			BCnProtocolBehavior aProtocolBehavior,
			List<BCiProtocolAuthorizationCarModelItemITO> aProtocolAuthorizationCarModelItemList) {

		aProtocolAuthorizationDataITO.setMarketCode(aMarketCode);
		aProtocolAuthorizationDataITO.setMandant(aMandant);
		aProtocolAuthorizationDataITO.setProtocolAuthorizationLevel(aProtocolAuthorizationLevel);
		aProtocolAuthorizationDataITO.setProtocolBehavior(aProtocolBehavior);
		aProtocolAuthorizationDataITO.setProtocolAuthorizationCarModelItemList(aProtocolAuthorizationCarModelItemList);
		return aProtocolAuthorizationDataITO;
	}

	/**
	 * Fills {{@link BCiProtocolAuthorizationCarModelItemITO}
	 *
	 * @param aProtocolAuthorizationCarModelItemITO ITO to fill
	 * @param aProtocolAuthorizationCarModelId protocol authorization car model id
	 * @param aCarModelIdentification car model identification
	 * @param aRestrictionValueList restriction value list
	 * @return filled ITO
	 */
	public BCigdProtocolAuthorizationCarModelItemITO fillProtocolAuthorizationCarModelItemITO(
			BCigdProtocolAuthorizationCarModelItemITO aProtocolAuthorizationCarModelItemITO,
			BCcDataId aProtocolAuthorizationCarModelId,
			String aCarModelIdentification,
			List<BCiProtocolAuthorizationRestrictionItemITO> aRestrictionValueList) {

		aProtocolAuthorizationCarModelItemITO.setProtocolAuthorizationCarModelId(aProtocolAuthorizationCarModelId);
		aProtocolAuthorizationCarModelItemITO.setCarModelIdentification(aCarModelIdentification);
		aProtocolAuthorizationCarModelItemITO.setRestrictionValueList(aRestrictionValueList);
		return aProtocolAuthorizationCarModelItemITO;
	}

	/**
	 * Fills {{@link BCiProtocolAuthorizationRestrictionItemITO}
	 *
	 * @param aProtocolAuthorizationRestrictionItemITO ITO to fill
	 * @param aPromoCodeId identifier of the promo code
	 * @param aRestrictionValueType the restriction value type
	 * @param aRestrictionValue the restriction value
	 * @return filled ITO
	 */
	public BCigdProtocolAuthorizationRestrictionItemITO fillProtocolAuthorizationRestrictionItemITO(
			BCigdProtocolAuthorizationRestrictionItemITO aProtocolAuthorizationRestrictionItemITO,
			BCcDataId aPromoCodeId,
			BCnProtocolAuthorizationRestrictionValueType aRestrictionValueType,
			BigDecimal aRestrictionValue) {

		aProtocolAuthorizationRestrictionItemITO.setPromoCodeId(aPromoCodeId);
		aProtocolAuthorizationRestrictionItemITO.setRestrictionValueType(aRestrictionValueType);
		aProtocolAuthorizationRestrictionItemITO.setRestrictionValue(aRestrictionValue);
		return aProtocolAuthorizationRestrictionItemITO;
	}

	/**
	 * Fills {@link BCiProtocolAuthorizationRestrictionDetailOTO}
	 *
	 * @param aProtocolAuthorizationRestrictionDetailOTO TO to fill
	 * @param aProtocolAuthorizationRestrictionEO Source data
	 * @param aExternalCarLineResolver the external car line resolver
	 * @param aMinimalDiscountValue minimal discount value
	 * @param aMaximalDiscountValue maximal discount value
	 * @param aProtocolAuthorizationRestrictionConflictList protocol authorization discount conflict list
	 * @param aCarModelCodeFieldPermissionLevel permission level
	 * @param aCarModelNameFieldPermissionLevel permission level
	 * @param aCarLineNameFieldPermissionLevel permission level
	 * @param aCarUtilizationFieldPermissionLevel permission level
	 * @param aProtocolAuthorizationRestrictionModificationPermissionLevel permission level
	 * @param aViewProtocolAuthorizationRestrictionHistoryListPermissionLevel permission level
	 * @return Filled TO
	 */
	public BCigdProtocolAuthorizationRestrictionDetailOTO fillProtocolAuthorizationRestrictionDetailOTO(
			BCigdProtocolAuthorizationRestrictionDetailOTO aProtocolAuthorizationRestrictionDetailOTO,
			BCcProtocolAuthorizationRestrictionEO aProtocolAuthorizationRestrictionEO,
			Function<BCcCarModelEO, BCcExternalCarLineEO> aExternalCarLineResolver,
			BigDecimal aMinimalDiscountValue,
			BigDecimal aMaximalDiscountValue,
			List<BCiProtocolAuthorizationRestrictionConflictOTO> aProtocolAuthorizationRestrictionConflictList,
			BCnPermissionLevel aCarModelCodeFieldPermissionLevel,
			BCnPermissionLevel aCarModelNameFieldPermissionLevel,
			BCnPermissionLevel aCarLineNameFieldPermissionLevel,
			BCnPermissionLevel aCarUtilizationFieldPermissionLevel,
			BCnPermissionLevel aProtocolAuthorizationRestrictionModificationPermissionLevel,
			BCnPermissionLevel aViewProtocolAuthorizationRestrictionHistoryListPermissionLevel) {

		fillProtocolAuthorizationRestrictionDetailOTO(
				aProtocolAuthorizationRestrictionDetailOTO,
				aProtocolAuthorizationRestrictionEO.getProtocolAuthorizationRestrictionId(),
				aProtocolAuthorizationRestrictionEO.getProtocolAuthorizationCarModel(),
				aProtocolAuthorizationRestrictionEO.getPromoCode(),
				aProtocolAuthorizationRestrictionEO.getRestrictionValueType(),
				aProtocolAuthorizationRestrictionEO.getRestrictionValue(),
				aProtocolAuthorizationRestrictionEO.getChangeTimestamp(),
				aExternalCarLineResolver,
				aMinimalDiscountValue,
				aMaximalDiscountValue,
				aProtocolAuthorizationRestrictionConflictList,
				aCarModelCodeFieldPermissionLevel,
				aCarModelNameFieldPermissionLevel,
				aCarLineNameFieldPermissionLevel,
				aCarUtilizationFieldPermissionLevel,
				aProtocolAuthorizationRestrictionModificationPermissionLevel,
				aViewProtocolAuthorizationRestrictionHistoryListPermissionLevel);

		return aProtocolAuthorizationRestrictionDetailOTO;
	}

	/**
	 * Fills {@link BCiProtocolAuthorizationRestrictionDetailOTO}
	 *
	 * @param aProtocolAuthorizationRestrictionDetailOTO TO to fill
	 * @param aProtocolAuthorizationRestrictionId identifier of the protocol authorization discount id
	 * @param aProtocolAuthorizationCarModelEO protocol authorization car model EO
	 * @param aPromoCodeEO promo code EO
	 * @param aRestrictionValueType restriction value type
	 * @param aValue restriction value
	 * @param aChangeTimestamp change timestamp
	 * @param aExternalCarLineResolver the external car line resolver
	 * @param aMinimalRestrictionValue minimal restriction value
	 * @param aMaximalRestrictionValue maximal restriction value
	 * @param aProtocolAuthorizationRestrictionConflictList protocol authorization discount conflict list
	 * @param aCarModelCodeFieldPermissionLevel permission level
	 * @param aCarModelNameFieldPermissionLevel permission level
	 * @param aCarLineNameFieldPermissionLevel permission level
	 * @param aCarUtilizationFieldPermissionLevel permission level
	 * @param aProtocolAuthorizationRestrictionModificationPermissionLevel permission level
	 * @param aViewProtocolAuthorizationRestrictionHistoryListPermissionLevel permission level
	 * @return Filled TO
	 */
	public BCigdProtocolAuthorizationRestrictionDetailOTO fillProtocolAuthorizationRestrictionDetailOTO(
			BCigdProtocolAuthorizationRestrictionDetailOTO aProtocolAuthorizationRestrictionDetailOTO,
			BCcDataId aProtocolAuthorizationRestrictionId,
			BCcProtocolAuthorizationCarModelEO aProtocolAuthorizationCarModelEO,
			BCcPromoCodeEO aPromoCodeEO,
			BCnProtocolAuthorizationRestrictionValueType aRestrictionValueType,
			BigDecimal aValue,
			Long aChangeTimestamp,
			Function<BCcCarModelEO, BCcExternalCarLineEO> aExternalCarLineResolver,
			BigDecimal aMinimalRestrictionValue,
			BigDecimal aMaximalRestrictionValue,
			List<BCiProtocolAuthorizationRestrictionConflictOTO> aProtocolAuthorizationRestrictionConflictList,
			BCnPermissionLevel aCarModelCodeFieldPermissionLevel,
			BCnPermissionLevel aCarModelNameFieldPermissionLevel,
			BCnPermissionLevel aCarLineNameFieldPermissionLevel,
			BCnPermissionLevel aCarUtilizationFieldPermissionLevel,
			BCnPermissionLevel aProtocolAuthorizationRestrictionModificationPermissionLevel,
			BCnPermissionLevel aViewProtocolAuthorizationRestrictionHistoryListPermissionLevel) {

		BCcCarModelEO carModelEO = aProtocolAuthorizationCarModelEO.getCarModel();
		BCcExternalCarLineEO externalCarLineEO;
		if (carModelEO != null && aExternalCarLineResolver != null) {
			externalCarLineEO = aExternalCarLineResolver.apply(carModelEO);
		}
		else {
			externalCarLineEO = aProtocolAuthorizationCarModelEO.getExternalCarLine();
		}
		BCcExternalCarUtilizationEO externalCarUtilizationEO = aProtocolAuthorizationCarModelEO.getExternalCarUtilization();

		BCcProtocolAuthorizationEO protocolAuthorizationEO = aProtocolAuthorizationCarModelEO.getProtocolAuthorization();
		BCcMarketEO marketEO = protocolAuthorizationEO.getMarket();

		aProtocolAuthorizationRestrictionDetailOTO.setProtocolAuthorizationRestrictionId(aProtocolAuthorizationRestrictionId);
		aProtocolAuthorizationRestrictionDetailOTO.setMandant(protocolAuthorizationEO.getMandant().getMandant());
		aProtocolAuthorizationRestrictionDetailOTO.setProtocolAuthorizationLevel(protocolAuthorizationEO.getProtocolAuthorizationLevel());
		aProtocolAuthorizationRestrictionDetailOTO.setProtocolBehavior(protocolAuthorizationEO.getProtocolBehavior());
		aProtocolAuthorizationRestrictionDetailOTO.setPromoCode(aPromoCodeEO.getPromoCode());
		aProtocolAuthorizationRestrictionDetailOTO.setCarModelCode(carModelEO != null ? carModelEO.getCarModelCode() : null);
		aProtocolAuthorizationRestrictionDetailOTO.setCarModelName(carModelEO != null ? carModelEO.getCarModelName() : null);
		aProtocolAuthorizationRestrictionDetailOTO.setCarLineName(externalCarLineEO != null ? externalCarLineEO.getCarLineName() : null);
		aProtocolAuthorizationRestrictionDetailOTO.setCarUtilization(
				externalCarUtilizationEO != null ? externalCarUtilizationEO.getCarUtilizationCode() : null);
		aProtocolAuthorizationRestrictionDetailOTO.setRestrictionValueType(aRestrictionValueType);
		aProtocolAuthorizationRestrictionDetailOTO.setRestrictionValue(aValue);
		aProtocolAuthorizationRestrictionDetailOTO.setCurrencySymbol(marketEO.getCurrency().getCurrencySymbol());
		aProtocolAuthorizationRestrictionDetailOTO.setChangeTimestamp(aChangeTimestamp);

		aProtocolAuthorizationRestrictionDetailOTO.setMinimalRestrictionValue(aMinimalRestrictionValue);
		aProtocolAuthorizationRestrictionDetailOTO.setMaximalRestrictionValue(aMaximalRestrictionValue);

		aProtocolAuthorizationRestrictionDetailOTO.setProtocolAuthorizationRestrictionConflictList(aProtocolAuthorizationRestrictionConflictList);

		aProtocolAuthorizationRestrictionDetailOTO.setCarModelCodeFieldPermissionLevel(aCarModelCodeFieldPermissionLevel);
		aProtocolAuthorizationRestrictionDetailOTO.setCarModelNameFieldPermissionLevel(aCarModelNameFieldPermissionLevel);
		aProtocolAuthorizationRestrictionDetailOTO.setCarLineNameFieldPermissionLevel(aCarLineNameFieldPermissionLevel);
		aProtocolAuthorizationRestrictionDetailOTO.setCarUtilizationFieldPermissionLevel(aCarUtilizationFieldPermissionLevel);

		aProtocolAuthorizationRestrictionDetailOTO.setProtocolAuthorizationRestrictionModificationPermissionLevel(
				aProtocolAuthorizationRestrictionModificationPermissionLevel);
		aProtocolAuthorizationRestrictionDetailOTO.setViewProtocolAuthorizationRestrictionHistoryListPermissionLevel(
				aViewProtocolAuthorizationRestrictionHistoryListPermissionLevel);

		return aProtocolAuthorizationRestrictionDetailOTO;
	}

	/**
	 * Fills {@link BCiProtocolAuthorizationRestrictionModificationResultOTO}
	 *
	 * @param aProtocolAuthorizationRestrictionModificationResultOTO TO to fill
	 * @param aSuccess success
	 * @param aConflictList conflict list
	 * @param aProtocolAuthorizationDataOTO protocol authorization data
	 * @param aProtocolAuthorizationCarModelItemOTO protocol authorization car model item
	 * @param aChangeTimestamp the change timestamp
	 * @return Filled TO
	 */
	public BCigdProtocolAuthorizationRestrictionModificationResultOTO fillProtocolAuthorizationRestrictionModificationResultOTO(
			BCigdProtocolAuthorizationRestrictionModificationResultOTO aProtocolAuthorizationRestrictionModificationResultOTO,
			boolean aSuccess,
			List<BCiProtocolAuthorizationRestrictionConflictOTO> aConflictList,
			BCiProtocolAuthorizationDataOTO aProtocolAuthorizationDataOTO,
			BCiProtocolAuthorizationCarModelItemOTO aProtocolAuthorizationCarModelItemOTO,
			Long aChangeTimestamp) {

		aProtocolAuthorizationRestrictionModificationResultOTO.setSuccess(aSuccess);
		aProtocolAuthorizationRestrictionModificationResultOTO.setConflictList(aConflictList);
		aProtocolAuthorizationRestrictionModificationResultOTO.setProtocolAuthorizationData(aProtocolAuthorizationDataOTO);
		aProtocolAuthorizationRestrictionModificationResultOTO.setCurrentProtocolAuthorizationCarModelItem(aProtocolAuthorizationCarModelItemOTO);
		aProtocolAuthorizationRestrictionModificationResultOTO.setChangeTimestamp(aChangeTimestamp);

		return aProtocolAuthorizationRestrictionModificationResultOTO;
	}

	/**
	 * Fills {@link BCiProtocolAuthorizationRestrictionConflictOTO}
	 *
	 * @param aProtocolAuthorizationRestrictionConflictOTO TO to fill
	 * @param aProtocolAuthorizationRestrictionEO protocol authorization restriction EO
	 * @return filled TO
	 */
	public BCigdProtocolAuthorizationRestrictionConflictOTO fillProtocolAuthorizationRestrictionConflict(
			BCigdProtocolAuthorizationRestrictionConflictOTO aProtocolAuthorizationRestrictionConflictOTO,
			BCcProtocolAuthorizationRestrictionEO aProtocolAuthorizationRestrictionEO) {

		BCcProtocolAuthorizationCarModelEO protocolAuthorizationCarModelEO = aProtocolAuthorizationRestrictionEO.getProtocolAuthorizationCarModel();
		String currencySymbol = protocolAuthorizationCarModelEO.getProtocolAuthorization().getMarket().getCurrency().getCurrencySymbol();

		aProtocolAuthorizationRestrictionConflictOTO.setProtocolAuthorizationLevel(
				protocolAuthorizationCarModelEO.getProtocolAuthorization().getProtocolAuthorizationLevel());
		aProtocolAuthorizationRestrictionConflictOTO.setRestrictionValueType(aProtocolAuthorizationRestrictionEO.getRestrictionValueType());
		aProtocolAuthorizationRestrictionConflictOTO.setMaximalRestrictionValue(aProtocolAuthorizationRestrictionEO.getRestrictionValue());
		aProtocolAuthorizationRestrictionConflictOTO.setCurrencySymbol(currencySymbol);

		return aProtocolAuthorizationRestrictionConflictOTO;
	}

	/**
	 * Fills {@link BCiProtocolAuthorizationRestrictionHistoryBrowseViewOTO}
	 *
	 * @param aProtocolAuthorizationRestrictionHistoryBrowseViewOTO TO to fill
	 * @param aProtocolAuthorizationRestrictionHistoryItemList protocol authorization restriction history data
	 * @param aTotalCount total count
	 * @param aProtocolAuthorizationRestrictionHistoryListExportPermissionLevel permission level
	 * @return Filled TO
	 */
	public BCigdProtocolAuthorizationRestrictionHistoryBrowseViewOTO fillProtocolAuthorizationRestrictionHistoryBrowseViewOTO(
			BCigdProtocolAuthorizationRestrictionHistoryBrowseViewOTO aProtocolAuthorizationRestrictionHistoryBrowseViewOTO,
			List<BCiProtocolAuthorizationRestrictionHistoryItemOTO> aProtocolAuthorizationRestrictionHistoryItemList,
			Long aTotalCount,
			BCnPermissionLevel aProtocolAuthorizationRestrictionHistoryListExportPermissionLevel) {

		fillBaseDataList(aProtocolAuthorizationRestrictionHistoryBrowseViewOTO, aProtocolAuthorizationRestrictionHistoryItemList, aTotalCount);

		aProtocolAuthorizationRestrictionHistoryBrowseViewOTO.setProtocolAuthorizationRestrictionHistoryListExportPermissionLevel(
				aProtocolAuthorizationRestrictionHistoryListExportPermissionLevel);

		return aProtocolAuthorizationRestrictionHistoryBrowseViewOTO;
	}

	/**
	 * Fills {@link BCiProtocolAuthorizationInconsistencyBrowseViewOTO}
	 *
	 * @param aProtocolAuthorizationInconsistencyBrowseViewOTO TO to fill
	 * @param aProtocolAuthorizationInconsistencyItemList protocol authorization inconsistency data
	 * @param aTotalCount total count
	 * @param aProtocolAuthorizationInconsistencyListExportPermissionLevel permission level
	 * @return Filled TO
	 */
	public BCigdProtocolAuthorizationInconsistencyBrowseViewOTO fillProtocolAuthorizationInconsistencyBrowseViewOTO(
			BCigdProtocolAuthorizationInconsistencyBrowseViewOTO aProtocolAuthorizationInconsistencyBrowseViewOTO,
			List<BCiProtocolAuthorizationInconsistencyItemOTO> aProtocolAuthorizationInconsistencyItemList,
			Long aTotalCount,
			BCnPermissionLevel aProtocolAuthorizationInconsistencyListExportPermissionLevel) {

		fillBaseDataList(aProtocolAuthorizationInconsistencyBrowseViewOTO, aProtocolAuthorizationInconsistencyItemList, aTotalCount);

		aProtocolAuthorizationInconsistencyBrowseViewOTO.setProtocolAuthorizationInconsistencyListExportPermissionLevel(
				aProtocolAuthorizationInconsistencyListExportPermissionLevel);

		return aProtocolAuthorizationInconsistencyBrowseViewOTO;
	}

	/**
	 * Fills {@link BCiProtocolAuthorizationRestrictionSearchResultOTO}
	 *
	 * @param aProtocolAuthorizationRestrictionSearchResultOTO TO to fill
	 * @param aProtocolAuthorizationRestrictionId protocol authorization discount id
	 * @param aProtocolAuthorizationPromoCodeFieldDefinition field definition
	 * @param aRecordPositionInResultSet total record position i result set
	 * @return Filled TO
	 */
	public BCigdProtocolAuthorizationRestrictionSearchResultOTO fillProtocolAuthorizationRestrictionSearchResultOTO(
			BCigdProtocolAuthorizationRestrictionSearchResultOTO aProtocolAuthorizationRestrictionSearchResultOTO,
			BCcDataId aProtocolAuthorizationRestrictionId,
			BCiProtocolAuthorizationPromoCodeFieldDefinition aProtocolAuthorizationPromoCodeFieldDefinition,
			BCiRecordPositionInResultSetOTO aRecordPositionInResultSet) {

		aProtocolAuthorizationRestrictionSearchResultOTO.setProtocolAuthorizationRestrictionId(aProtocolAuthorizationRestrictionId);
		aProtocolAuthorizationRestrictionSearchResultOTO.setFieldIdent(aProtocolAuthorizationPromoCodeFieldDefinition.getFieldIdent());
		aProtocolAuthorizationRestrictionSearchResultOTO.setRestrictionValueType(aProtocolAuthorizationPromoCodeFieldDefinition.getRestrictionValueType());
		aProtocolAuthorizationRestrictionSearchResultOTO.setRecordPositionInResultSet(aRecordPositionInResultSet);

		return aProtocolAuthorizationRestrictionSearchResultOTO;
	}
}
