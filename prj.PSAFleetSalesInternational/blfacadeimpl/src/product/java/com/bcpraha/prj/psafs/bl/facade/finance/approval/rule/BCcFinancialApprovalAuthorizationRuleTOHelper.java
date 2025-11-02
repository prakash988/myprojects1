package com.bcpraha.prj.psafs.bl.facade.finance.approval.rule;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCcgdKeyValueOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.BCiMessageOTO;
import com.bcpraha.common.common.BCigdKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.common.grid.BCiGridFieldDefinitionOTO;
import com.bcpraha.common.common.grid.BCigdGridFieldDefinitionOTO;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.util.common.BCsBeanUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.common.util.filter.BCnComparisonOperator;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarUtilizationType;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalAuthorizationRuleOperator;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalAuthorizationRuleRestrictionType;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalAuthorizationRuleState;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalAuthorizationRuleType;
import com.bcpraha.prj.psafs.bl.common.system.BCnDistanceUnitType;
import com.bcpraha.prj.psafs.bl.common.to.finance.approval.authorization.rule.BCiFinancialApprovalAuthorizationRuleFlatItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.finance.approval.authorization.rule.BCiFinancialApprovalAuthorizationRuleItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.finance.approval.authorization.rule.BCiFinancialApprovalAuthorizationRuleMandantRestrictionCellValueOTO;
import com.bcpraha.prj.psafs.bl.common.to.finance.approval.authorization.rule.BCiFinancialApprovalAuthorizationRuleMandantRestrictionFlatCellValueOTO;
import com.bcpraha.prj.psafs.bl.common.to.finance.approval.authorization.rule.BCigdFinancialApprovalAuthorizationRuleItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.finance.approval.authorization.rule.BCigdFinancialApprovalAuthorizationRuleMandantRestrictionCellValueOTO;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonTOHelper;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCiFinancialApprovalAuthorizationRuleBigDecimalRestrictionITO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCiFinancialApprovalAuthorizationRuleBigDecimalRestrictionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCiFinancialApprovalAuthorizationRuleBooleanRestrictionITO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCiFinancialApprovalAuthorizationRuleBooleanRestrictionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCiFinancialApprovalAuthorizationRuleBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCiFinancialApprovalAuthorizationRuleBuybackRestrictionsOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCiFinancialApprovalAuthorizationRuleCommonRestrictionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCiFinancialApprovalAuthorizationRuleComparableRestrictionITO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCiFinancialApprovalAuthorizationRuleComparableRestrictionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCiFinancialApprovalAuthorizationRuleDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCiFinancialApprovalAuthorizationRuleGcrvMandantRestrictionITO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCiFinancialApprovalAuthorizationRuleGcrvMandantRestrictionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCiFinancialApprovalAuthorizationRuleGcrvRestrictionsOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCiFinancialApprovalAuthorizationRuleGridConfigurationOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCiFinancialApprovalAuthorizationRuleIntegerRestrictionITO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCiFinancialApprovalAuthorizationRuleIntegerRestrictionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCiFinancialApprovalAuthorizationRuleMandantRestrictionFieldDefinitionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCiFinancialApprovalAuthorizationRuleMandantRestrictionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCiFinancialApprovalAuthorizationRuleModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCiFinancialApprovalAuthorizationRuleOverlappingRestrictionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCiFinancialApprovalAuthorizationRuleValidationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCiFinancialApprovalAuthorizationRuleVolumeMandantRestrictionITO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCiFinancialApprovalAuthorizationRuleVolumeMandantRestrictionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCiFinancialApprovalAuthorizationRuleVolumeRestrictionsOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCigdFinancialApprovalAuthorizationRuleBigDecimalRestrictionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCigdFinancialApprovalAuthorizationRuleBooleanRestrictionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCigdFinancialApprovalAuthorizationRuleBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCigdFinancialApprovalAuthorizationRuleBuybackRestrictionsOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCigdFinancialApprovalAuthorizationRuleCommonRestrictionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCigdFinancialApprovalAuthorizationRuleComparableRestrictionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCigdFinancialApprovalAuthorizationRuleDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCigdFinancialApprovalAuthorizationRuleGcrvMandantRestrictionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCigdFinancialApprovalAuthorizationRuleGcrvRestrictionsOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCigdFinancialApprovalAuthorizationRuleGridConfigurationOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCigdFinancialApprovalAuthorizationRuleIntegerRestrictionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCigdFinancialApprovalAuthorizationRuleMandantRestrictionFieldDefinitionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCigdFinancialApprovalAuthorizationRuleMandantRestrictionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCigdFinancialApprovalAuthorizationRuleModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCigdFinancialApprovalAuthorizationRuleOverlappingRestrictionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCigdFinancialApprovalAuthorizationRuleValidationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCigdFinancialApprovalAuthorizationRuleVolumeMandantRestrictionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCigdFinancialApprovalAuthorizationRuleVolumeRestrictionsOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCnFinancialApprovalAuthorizationRuleGcrvMandantRestrictionType;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalAuthorizationRuleEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalAuthorizationRuleMandantRestrictionEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalAuthorizationRuleRestrictionEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalAuthorizationRuleVersionEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalCustomerCategoryEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcCurrencyEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalAuthorizationRuleTOHelper}
 * </p>
 * <p>
 * Description: financial approval authorization rule TO helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 29.06.2022 14:57
 */
@Service
public class BCcFinancialApprovalAuthorizationRuleTOHelper extends BCcCommonTOHelper {

	/**
	 * Fills {@link BCiFinancialApprovalAuthorizationRuleBrowseViewOTO}
	 *
	 * @param aFinancialApprovalAuthorizationRuleBrowseViewOTO OTO to fill
	 * @param aFinancialApprovalAuthorizationRuleItemList the financial approval item list
	 * @param aFinancialApprovalAuthorizationRuleItemCount the financial approval total count
	 * @param aFinancialApprovalAuthorizationRuleCreationPermissionLevel permission
	 * @param aFinancialApprovalAuthorizationRuleListExportPermissionLevel permission
	 * @return filled OTO
	 */
	public BCigdFinancialApprovalAuthorizationRuleBrowseViewOTO fillFinancialApprovalAuthorizationRuleBrowseViewOTO(
			BCigdFinancialApprovalAuthorizationRuleBrowseViewOTO aFinancialApprovalAuthorizationRuleBrowseViewOTO,
			List<BCiFinancialApprovalAuthorizationRuleItemOTO> aFinancialApprovalAuthorizationRuleItemList,
			Long aFinancialApprovalAuthorizationRuleItemCount,
			BCnPermissionLevel aFinancialApprovalAuthorizationRuleCreationPermissionLevel,
			BCnPermissionLevel aFinancialApprovalAuthorizationRuleListExportPermissionLevel) {

		fillBaseDataList(aFinancialApprovalAuthorizationRuleBrowseViewOTO, aFinancialApprovalAuthorizationRuleItemList,
				aFinancialApprovalAuthorizationRuleItemCount);
		aFinancialApprovalAuthorizationRuleBrowseViewOTO.setFinancialApprovalAuthorizationRuleCreationPermissionLevel(
				aFinancialApprovalAuthorizationRuleCreationPermissionLevel);
		aFinancialApprovalAuthorizationRuleBrowseViewOTO.setFinancialApprovalAuthorizationRuleListExportPermissionLevel(
				aFinancialApprovalAuthorizationRuleListExportPermissionLevel);

		return aFinancialApprovalAuthorizationRuleBrowseViewOTO;
	}

	/**
	 * Fills {@link BCiFinancialApprovalAuthorizationRuleDetailOTO}
	 *
	 * @param aFinancialApprovalAuthorizationRuleDetailOTO OTO to fill
	 * @param aAuthorizationRuleType authorization rule type
	 * @param aCurrencyEO currency
	 * @param aVolumeRestrictions volume restrictions
	 * @param aGcrvRestrictions gcrv restrictions
	 * @param aBuybackRestrictions buyback restrictions
	 * @param aFinancialApprovalAuthorizationRuleModificationPermissionLevel permission level
	 * @param aFinancialApprovalAuthorizationRuleDeletionPermissionLevel permission level
	 * @return filled OTO
	 */
	public BCigdFinancialApprovalAuthorizationRuleDetailOTO fillFinancialApprovalAuthorizationRuleDetailOTOForNew(
			BCigdFinancialApprovalAuthorizationRuleDetailOTO aFinancialApprovalAuthorizationRuleDetailOTO,
			BCnFinancialApprovalAuthorizationRuleType aAuthorizationRuleType,
			BCcCurrencyEO aCurrencyEO,
			BCiFinancialApprovalAuthorizationRuleVolumeRestrictionsOTO aVolumeRestrictions,
			BCiFinancialApprovalAuthorizationRuleGcrvRestrictionsOTO aGcrvRestrictions,
			BCiFinancialApprovalAuthorizationRuleBuybackRestrictionsOTO aBuybackRestrictions,
			BCnPermissionLevel aFinancialApprovalAuthorizationRuleModificationPermissionLevel,
			BCnPermissionLevel aFinancialApprovalAuthorizationRuleDeletionPermissionLevel) {

		aFinancialApprovalAuthorizationRuleDetailOTO.setFinancialApprovalAuthorizationRuleId(null);
		aFinancialApprovalAuthorizationRuleDetailOTO.setFinancialApprovalCustomerCategory(null);
		aFinancialApprovalAuthorizationRuleDetailOTO.setAuthorizationRuleType(aAuthorizationRuleType);
		aFinancialApprovalAuthorizationRuleDetailOTO.setAuthorizationRuleName(null);
		aFinancialApprovalAuthorizationRuleDetailOTO.setAuthorizationRuleState(BCnFinancialApprovalAuthorizationRuleState.ACTIVE);
		aFinancialApprovalAuthorizationRuleDetailOTO.setFinancingType(null);
		aFinancialApprovalAuthorizationRuleDetailOTO.setDescription(null);
		aFinancialApprovalAuthorizationRuleDetailOTO.setMarketList(null);
		aFinancialApprovalAuthorizationRuleDetailOTO.setVolumeRestrictions(aVolumeRestrictions);
		aFinancialApprovalAuthorizationRuleDetailOTO.setGcrvRestrictions(aGcrvRestrictions);
		aFinancialApprovalAuthorizationRuleDetailOTO.setBuybackRestrictions(aBuybackRestrictions);
		aFinancialApprovalAuthorizationRuleDetailOTO.setOverlappingRestrictionList(null);

		aFinancialApprovalAuthorizationRuleDetailOTO.setDistanceUnitType(BCnDistanceUnitType.KM);
		aFinancialApprovalAuthorizationRuleDetailOTO.setCurrencySymbol(aCurrencyEO.getCurrencySymbol());

		aFinancialApprovalAuthorizationRuleDetailOTO.setFinancialApprovalAuthorizationRuleModificationPermissionLevel(
				aFinancialApprovalAuthorizationRuleModificationPermissionLevel);
		aFinancialApprovalAuthorizationRuleDetailOTO.setFinancialApprovalAuthorizationRuleDeletionPermissionLevel(
				aFinancialApprovalAuthorizationRuleDeletionPermissionLevel);
		aFinancialApprovalAuthorizationRuleDetailOTO.setChangeTimestamp(null);

		return aFinancialApprovalAuthorizationRuleDetailOTO;
	}

	/**
	 * Fills {@link BCiFinancialApprovalAuthorizationRuleDetailOTO}
	 *
	 * @param aFinancialApprovalAuthorizationRuleDetailOTO OTO to fill
	 * @param aFinancialApprovalAuthorizationRuleEO financial approval authorization rule
	 * @param aMarketList market list
	 * @param aCurrencyEO currency
	 * @param aVolumeRestrictions volume restrictions
	 * @param aGcrvRestrictions gcrv restrictions
	 * @param aBuybackRestrictions buyback restrictions
	 * @param aOverlappingRestrictionList overlapping restriction list
	 * @param aFinancialApprovalAuthorizationRuleModificationPermissionLevel permission level
	 * @param aFinancialApprovalAuthorizationRuleDeletionPermissionLevel permission level
	 * @return filled OTO
	 */
	public BCigdFinancialApprovalAuthorizationRuleDetailOTO fillFinancialApprovalAuthorizationRuleDetailOTO(
			BCigdFinancialApprovalAuthorizationRuleDetailOTO aFinancialApprovalAuthorizationRuleDetailOTO,
			BCcFinancialApprovalAuthorizationRuleEO aFinancialApprovalAuthorizationRuleEO,
			List<BCiKeyValueOTO<BCcDataId, String>> aMarketList,
			BCcCurrencyEO aCurrencyEO,
			BCiFinancialApprovalAuthorizationRuleVolumeRestrictionsOTO aVolumeRestrictions,
			BCiFinancialApprovalAuthorizationRuleGcrvRestrictionsOTO aGcrvRestrictions,
			BCiFinancialApprovalAuthorizationRuleBuybackRestrictionsOTO aBuybackRestrictions,
			List<BCiFinancialApprovalAuthorizationRuleOverlappingRestrictionOTO> aOverlappingRestrictionList,
			BCnPermissionLevel aFinancialApprovalAuthorizationRuleModificationPermissionLevel,
			BCnPermissionLevel aFinancialApprovalAuthorizationRuleDeletionPermissionLevel) {

		BCcFinancialApprovalCustomerCategoryEO financialApprovalCustomerCategoryEO = aFinancialApprovalAuthorizationRuleEO.getFinancialApprovalCustomerCategory();

		BCigdKeyValueOTO<BCcDataId, String> financialApprovalCustomerCategoryOTO = fillKeyValueOTO(
				new BCcgdKeyValueOTO<>(),
				financialApprovalCustomerCategoryEO.getFinancialApprovalCustomerCategoryId(),
				financialApprovalCustomerCategoryEO.getCustomerCategoryName());

		BCcFinancialApprovalAuthorizationRuleVersionEO currentFinancialApprovalAuthorizationRuleVersionEO = aFinancialApprovalAuthorizationRuleEO.getCurrentFinancialApprovalAuthorizationRuleVersion();

		aFinancialApprovalAuthorizationRuleDetailOTO.setFinancialApprovalAuthorizationRuleId(aFinancialApprovalAuthorizationRuleEO.getFinancialApprovalAuthorizationRuleId());
		aFinancialApprovalAuthorizationRuleDetailOTO.setFinancialApprovalCustomerCategory(financialApprovalCustomerCategoryOTO);
		aFinancialApprovalAuthorizationRuleDetailOTO.setAuthorizationRuleType(aFinancialApprovalAuthorizationRuleEO.getAuthorizationRuleType());
		aFinancialApprovalAuthorizationRuleDetailOTO.setAuthorizationRuleName(aFinancialApprovalAuthorizationRuleEO.getAuthorizationRuleName());
		aFinancialApprovalAuthorizationRuleDetailOTO.setAuthorizationRuleState(currentFinancialApprovalAuthorizationRuleVersionEO.getAuthorizationRuleState());
		aFinancialApprovalAuthorizationRuleDetailOTO.setFinancingType(currentFinancialApprovalAuthorizationRuleVersionEO.getFinancingType());
		aFinancialApprovalAuthorizationRuleDetailOTO.setDescription(currentFinancialApprovalAuthorizationRuleVersionEO.getDescription());
		aFinancialApprovalAuthorizationRuleDetailOTO.setMarketList(aMarketList);
		aFinancialApprovalAuthorizationRuleDetailOTO.setVolumeRestrictions(aVolumeRestrictions);
		aFinancialApprovalAuthorizationRuleDetailOTO.setGcrvRestrictions(aGcrvRestrictions);
		aFinancialApprovalAuthorizationRuleDetailOTO.setBuybackRestrictions(aBuybackRestrictions);
		aFinancialApprovalAuthorizationRuleDetailOTO.setOverlappingRestrictionList(aOverlappingRestrictionList);

		aFinancialApprovalAuthorizationRuleDetailOTO.setDistanceUnitType(BCnDistanceUnitType.KM);
		aFinancialApprovalAuthorizationRuleDetailOTO.setCurrencySymbol(aCurrencyEO.getCurrencySymbol());

		aFinancialApprovalAuthorizationRuleDetailOTO.setFinancialApprovalAuthorizationRuleModificationPermissionLevel(
				aFinancialApprovalAuthorizationRuleModificationPermissionLevel);
		aFinancialApprovalAuthorizationRuleDetailOTO.setFinancialApprovalAuthorizationRuleDeletionPermissionLevel(
				aFinancialApprovalAuthorizationRuleDeletionPermissionLevel);
		aFinancialApprovalAuthorizationRuleDetailOTO.setChangeTimestamp(aFinancialApprovalAuthorizationRuleEO.getChangeTimestamp());

		return aFinancialApprovalAuthorizationRuleDetailOTO;
	}

	/**
	 * Fills {@link BCiFinancialApprovalAuthorizationRuleVolumeRestrictionsOTO}
	 *
	 * @param aFinancialApprovalAuthorizationRuleVolumeRestrictionsOTO OTO to fill
	 * @param aPassengerCarMandantRestrictionList passenger car mandant restriction list
	 * @param aCommercialCarMandantRestrictionList commercial car mandant restriction list
	 * @return filled OTO
	 */
	public BCigdFinancialApprovalAuthorizationRuleVolumeRestrictionsOTO fillFinancialApprovalAuthorizationRuleVolumeRestrictionsOTO(
			BCigdFinancialApprovalAuthorizationRuleVolumeRestrictionsOTO aFinancialApprovalAuthorizationRuleVolumeRestrictionsOTO,
			List<BCiFinancialApprovalAuthorizationRuleVolumeMandantRestrictionOTO> aPassengerCarMandantRestrictionList,
			List<BCiFinancialApprovalAuthorizationRuleVolumeMandantRestrictionOTO> aCommercialCarMandantRestrictionList) {

		aFinancialApprovalAuthorizationRuleVolumeRestrictionsOTO.setPassengerCarMandantRestrictionList(aPassengerCarMandantRestrictionList);
		aFinancialApprovalAuthorizationRuleVolumeRestrictionsOTO.setCommercialCarMandantRestrictionList(aCommercialCarMandantRestrictionList);

		return aFinancialApprovalAuthorizationRuleVolumeRestrictionsOTO;
	}

	/**
	 * Fills {@link BCiFinancialApprovalAuthorizationRuleVolumeMandantRestrictionOTO}
	 *
	 * @param aFinancialApprovalAuthorizationRuleVolumeMandantRestrictionOTO OTO to fill
	 * @param aMandantEO mandant id
	 * @param aFieldIdent field ident
	 * @param aAvailableOperatorList available operators
	 * @param aFinancialApprovalAuthorizationRuleMandantRestrictionEO mandant restriction EO
	 * @return filled OTO
	 */
	public BCigdFinancialApprovalAuthorizationRuleVolumeMandantRestrictionOTO fillFinancialApprovalAuthorizationRuleVolumeMandantRestrictionOTO(
			BCigdFinancialApprovalAuthorizationRuleVolumeMandantRestrictionOTO aFinancialApprovalAuthorizationRuleVolumeMandantRestrictionOTO,
			BCcMandantEO aMandantEO,
			String aFieldIdent,
			List<BCnComparisonOperator> aAvailableOperatorList,
			BCcFinancialApprovalAuthorizationRuleMandantRestrictionEO aFinancialApprovalAuthorizationRuleMandantRestrictionEO) {

		BCcFinancialApprovalAuthorizationRuleRestrictionEO financialApprovalAuthorizationRuleRestrictionEO =
				aFinancialApprovalAuthorizationRuleMandantRestrictionEO != null
						? aFinancialApprovalAuthorizationRuleMandantRestrictionEO.getFinancialApprovalAuthorizationRuleRestrictionCollection().stream().filter(
						e -> BCnFinancialApprovalAuthorizationRuleRestrictionType.TOTAL_CAR_COUNT.equals(
								e.getRestrictionType())).findFirst().orElse(null)
						: null;

		fillFinancialApprovalAuthorizationRuleMandantRestrictionOTO(
				aFinancialApprovalAuthorizationRuleVolumeMandantRestrictionOTO,
				aMandantEO,
				aFieldIdent,
				aFinancialApprovalAuthorizationRuleMandantRestrictionEO != null);

		fillFinancialApprovalAuthorizationRuleIntegerRestrictionOTO(
				aFinancialApprovalAuthorizationRuleVolumeMandantRestrictionOTO,
				financialApprovalAuthorizationRuleRestrictionEO != null,
				getValueOrNull(
						financialApprovalAuthorizationRuleRestrictionEO,
						BCcFinancialApprovalAuthorizationRuleRestrictionEO::getIntegerValue), getValueOrNull(
						financialApprovalAuthorizationRuleRestrictionEO,
						e -> e.getOperator().getOperator()),
				aAvailableOperatorList);

		return aFinancialApprovalAuthorizationRuleVolumeMandantRestrictionOTO;
	}

	/**
	 * Fills {@link BCiFinancialApprovalAuthorizationRuleVolumeMandantRestrictionOTO}
	 *
	 * @param aFinancialApprovalAuthorizationRuleVolumeMandantRestrictionOTO OTO to fill
	 * @param aMandantEO mandant id
	 * @param aFieldIdent field ident
	 * @param aAvailableOperatorList available operator list
	 * @param aFinancialApprovalAuthorizationRuleVolumeMandantRestrictionITO ITO
	 * @return filled OTO
	 */
	public BCigdFinancialApprovalAuthorizationRuleVolumeMandantRestrictionOTO fillFinancialApprovalAuthorizationRuleVolumeMandantRestrictionOTO(
			BCigdFinancialApprovalAuthorizationRuleVolumeMandantRestrictionOTO aFinancialApprovalAuthorizationRuleVolumeMandantRestrictionOTO,
			BCcMandantEO aMandantEO,
			String aFieldIdent,
			List<BCnComparisonOperator> aAvailableOperatorList,
			BCiFinancialApprovalAuthorizationRuleVolumeMandantRestrictionITO aFinancialApprovalAuthorizationRuleVolumeMandantRestrictionITO) {

		fillFinancialApprovalAuthorizationRuleMandantRestrictionOTO(
				aFinancialApprovalAuthorizationRuleVolumeMandantRestrictionOTO,
				aMandantEO,
				aFieldIdent,
				aFinancialApprovalAuthorizationRuleVolumeMandantRestrictionITO != null);

		fillFinancialApprovalAuthorizationRuleIntegerRestrictionOTO(
				aFinancialApprovalAuthorizationRuleVolumeMandantRestrictionOTO,
				aFinancialApprovalAuthorizationRuleVolumeMandantRestrictionITO != null,
				getValueOrNull(
						aFinancialApprovalAuthorizationRuleVolumeMandantRestrictionITO,
						BCiFinancialApprovalAuthorizationRuleVolumeMandantRestrictionITO::getValue), getValueOrNull(
						aFinancialApprovalAuthorizationRuleVolumeMandantRestrictionITO,
						BCiFinancialApprovalAuthorizationRuleComparableRestrictionITO::getOperator),
				aAvailableOperatorList);

		return aFinancialApprovalAuthorizationRuleVolumeMandantRestrictionOTO;
	}

	/**
	 * Fills {@link BCiFinancialApprovalAuthorizationRuleIntegerRestrictionOTO}
	 *
	 * @param aFinancialApprovalAuthorizationRuleIntegerRestrictionOTO OTO to fill
	 * @param aRestrictionActive restriction active
	 * @param aValue value
	 * @param aOperator operator
	 * @param aAvailableOperatorList available operator list
	 * @return filled OTO
	 */
	public BCigdFinancialApprovalAuthorizationRuleIntegerRestrictionOTO fillFinancialApprovalAuthorizationRuleIntegerRestrictionOTO(
			BCigdFinancialApprovalAuthorizationRuleIntegerRestrictionOTO aFinancialApprovalAuthorizationRuleIntegerRestrictionOTO,
			boolean aRestrictionActive,
			Integer aValue,
			BCnComparisonOperator aOperator,
			List<BCnComparisonOperator> aAvailableOperatorList) {

		fillFinancialApprovalAuthorizationRuleComparableRestrictionOTO(
				aFinancialApprovalAuthorizationRuleIntegerRestrictionOTO,
				aRestrictionActive,
				aValue,
				aOperator,
				aAvailableOperatorList);

		return aFinancialApprovalAuthorizationRuleIntegerRestrictionOTO;
	}

	/**
	 * Fills {@link BCiFinancialApprovalAuthorizationRuleIntegerRestrictionOTO}
	 *
	 * @param aFinancialApprovalAuthorizationRuleIntegerRestrictionOTO OTO to fill
	 * @param aAvailableOperatorList available operator list
	 * @param aRestrictionEO restriction EO
	 * @return filled OTO
	 */
	public BCigdFinancialApprovalAuthorizationRuleIntegerRestrictionOTO fillFinancialApprovalAuthorizationRuleIntegerRestrictionOTO(
			BCigdFinancialApprovalAuthorizationRuleIntegerRestrictionOTO aFinancialApprovalAuthorizationRuleIntegerRestrictionOTO,
			List<BCnComparisonOperator> aAvailableOperatorList,
			BCcFinancialApprovalAuthorizationRuleRestrictionEO aRestrictionEO) {

		fillFinancialApprovalAuthorizationRuleComparableRestrictionOTO(
				aFinancialApprovalAuthorizationRuleIntegerRestrictionOTO,
				aRestrictionEO != null,
				aRestrictionEO != null ? aRestrictionEO.getIntegerValue() : null,
				aRestrictionEO != null ? aRestrictionEO.getOperator().getOperator() : null,
				aAvailableOperatorList);

		return aFinancialApprovalAuthorizationRuleIntegerRestrictionOTO;
	}

	/**
	 * Fills {@link BCiFinancialApprovalAuthorizationRuleIntegerRestrictionOTO}
	 *
	 * @param aFinancialApprovalAuthorizationRuleIntegerRestrictionOTO OTO to fill
	 * @param aAvailableOperatorList available operator list
	 * @param aFinancialApprovalAuthorizationRuleIntegerRestrictionITO restriction ITO
	 * @return filled OTO
	 */
	public BCigdFinancialApprovalAuthorizationRuleIntegerRestrictionOTO fillFinancialApprovalAuthorizationRuleIntegerRestrictionOTO(
			BCigdFinancialApprovalAuthorizationRuleIntegerRestrictionOTO aFinancialApprovalAuthorizationRuleIntegerRestrictionOTO,
			List<BCnComparisonOperator> aAvailableOperatorList,
			BCiFinancialApprovalAuthorizationRuleIntegerRestrictionITO aFinancialApprovalAuthorizationRuleIntegerRestrictionITO) {

		fillFinancialApprovalAuthorizationRuleComparableRestrictionOTO(
				aFinancialApprovalAuthorizationRuleIntegerRestrictionOTO,
				aFinancialApprovalAuthorizationRuleIntegerRestrictionITO != null,
				aFinancialApprovalAuthorizationRuleIntegerRestrictionITO != null
						? aFinancialApprovalAuthorizationRuleIntegerRestrictionITO.getValue()
						: null, aFinancialApprovalAuthorizationRuleIntegerRestrictionITO != null
						? aFinancialApprovalAuthorizationRuleIntegerRestrictionITO.getOperator()
						: null,
				aAvailableOperatorList);

		return aFinancialApprovalAuthorizationRuleIntegerRestrictionOTO;
	}

	/**
	 * Fills {@link BCiFinancialApprovalAuthorizationRuleComparableRestrictionOTO}
	 *
	 * @param <T> value type
	 * @param aFinancialApprovalAuthorizationRuleComparableRestrictionOTO OTO to fill
	 * @param aRestrictionActive restriction active
	 * @param aValue value
	 * @param aOperator operator
	 * @param aAvailableOperatorList available operator list
	 * @return filled OTO
	 */
	public <T> BCigdFinancialApprovalAuthorizationRuleComparableRestrictionOTO<T> fillFinancialApprovalAuthorizationRuleComparableRestrictionOTO(
			BCigdFinancialApprovalAuthorizationRuleComparableRestrictionOTO<T> aFinancialApprovalAuthorizationRuleComparableRestrictionOTO,
			boolean aRestrictionActive,
			T aValue,
			BCnComparisonOperator aOperator,
			List<BCnComparisonOperator> aAvailableOperatorList) {

		fillFinancialApprovalAuthorizationRuleCommonRestrictionOTO(
				aFinancialApprovalAuthorizationRuleComparableRestrictionOTO,
				aRestrictionActive);
		aFinancialApprovalAuthorizationRuleComparableRestrictionOTO.setValue(aValue);

		BCnComparisonOperator operator = aOperator;
		if (aOperator == null && !aRestrictionActive && aAvailableOperatorList != null && !aAvailableOperatorList.isEmpty()) {
			operator = aAvailableOperatorList.get(0);
		}

		aFinancialApprovalAuthorizationRuleComparableRestrictionOTO.setOperator(operator);
		aFinancialApprovalAuthorizationRuleComparableRestrictionOTO.setAvailableOperatorList(aAvailableOperatorList);

		return aFinancialApprovalAuthorizationRuleComparableRestrictionOTO;
	}

	/**
	 * Fills {@link BCiFinancialApprovalAuthorizationRuleCommonRestrictionOTO}
	 *
	 * @param aFinancialApprovalAuthorizationRuleCommonRestrictionOTO OTO to fill
	 * @param aRestrictionActive restriction active
	 * @return filled OTO
	 */
	public BCigdFinancialApprovalAuthorizationRuleCommonRestrictionOTO fillFinancialApprovalAuthorizationRuleCommonRestrictionOTO(
			BCigdFinancialApprovalAuthorizationRuleCommonRestrictionOTO aFinancialApprovalAuthorizationRuleCommonRestrictionOTO,
			boolean aRestrictionActive) {

		aFinancialApprovalAuthorizationRuleCommonRestrictionOTO.setRestrictionActive(aRestrictionActive);

		return aFinancialApprovalAuthorizationRuleCommonRestrictionOTO;
	}

	/**
	 * Fills {@link BCiFinancialApprovalAuthorizationRuleMandantRestrictionOTO}
	 *
	 * @param aFinancialApprovalAuthorizationRuleMandantRestrictionOTO OTO to fill
	 * @param aMandantEO mandant eo
	 * @param aFieldIdent field ident
	 * @param aRestrictionActive restriction active
	 * @return filled OTO
	 */
	public BCigdFinancialApprovalAuthorizationRuleMandantRestrictionOTO fillFinancialApprovalAuthorizationRuleMandantRestrictionOTO(
			BCigdFinancialApprovalAuthorizationRuleMandantRestrictionOTO aFinancialApprovalAuthorizationRuleMandantRestrictionOTO,
			BCcMandantEO aMandantEO,
			String aFieldIdent,
			boolean aRestrictionActive) {

		fillFinancialApprovalAuthorizationRuleCommonRestrictionOTO(
				aFinancialApprovalAuthorizationRuleMandantRestrictionOTO,
				aRestrictionActive);

		aFinancialApprovalAuthorizationRuleMandantRestrictionOTO.setMandantId(aMandantEO.getMandantId());
		aFinancialApprovalAuthorizationRuleMandantRestrictionOTO.setMandantName(aMandantEO.getMandantName());
		aFinancialApprovalAuthorizationRuleMandantRestrictionOTO.setFieldIdent(aFieldIdent);

		return aFinancialApprovalAuthorizationRuleMandantRestrictionOTO;
	}

	/**
	 * Fills {@link BCiFinancialApprovalAuthorizationRuleGcrvRestrictionsOTO}
	 *
	 * @param aFinancialApprovalAuthorizationRuleGcrvRestrictionsOTO OTO to fill
	 * @param aGcrvAmountRestriction gcrv amount restriction
	 * @param aGcrvPercentageRestriction gcrv percentage restriction
	 * @param aGcrvGapRestriction gcrv gap restriction
	 * @param aPassengerCarMandantRestrictionList passenger car mandant restriction list
	 * @param aCommercialCarMandantRestrictionList commercial car mandant restriction list
	 * @return filled OTO
	 */
	public BCigdFinancialApprovalAuthorizationRuleGcrvRestrictionsOTO fillFinancialApprovalAuthorizationRuleGcrvRestrictionsOTO(
			BCigdFinancialApprovalAuthorizationRuleGcrvRestrictionsOTO aFinancialApprovalAuthorizationRuleGcrvRestrictionsOTO,
			BCiFinancialApprovalAuthorizationRuleBigDecimalRestrictionOTO aGcrvAmountRestriction,
			BCiFinancialApprovalAuthorizationRuleBigDecimalRestrictionOTO aGcrvPercentageRestriction,
			BCiFinancialApprovalAuthorizationRuleBigDecimalRestrictionOTO aGcrvGapRestriction,
			List<BCiFinancialApprovalAuthorizationRuleGcrvMandantRestrictionOTO> aPassengerCarMandantRestrictionList,
			List<BCiFinancialApprovalAuthorizationRuleGcrvMandantRestrictionOTO> aCommercialCarMandantRestrictionList) {

		aFinancialApprovalAuthorizationRuleGcrvRestrictionsOTO.setGcrvAmountRestriction(aGcrvAmountRestriction);
		aFinancialApprovalAuthorizationRuleGcrvRestrictionsOTO.setGcrvPercentageRestriction(aGcrvPercentageRestriction);
		aFinancialApprovalAuthorizationRuleGcrvRestrictionsOTO.setGcrvGapRestriction(aGcrvGapRestriction);
		aFinancialApprovalAuthorizationRuleGcrvRestrictionsOTO.setPassengerCarMandantRestrictionList(aPassengerCarMandantRestrictionList);
		aFinancialApprovalAuthorizationRuleGcrvRestrictionsOTO.setCommercialCarMandantRestrictionList(aCommercialCarMandantRestrictionList);

		return aFinancialApprovalAuthorizationRuleGcrvRestrictionsOTO;
	}

	/**
	 * Fills {@link BCiFinancialApprovalAuthorizationRuleBigDecimalRestrictionOTO}
	 *
	 * @param aFinancialApprovalAuthorizationRuleBigDecimalRestrictionOTO OTO to fill
	 * @param aAvailableOperatorList available operator list
	 * @param aFinancialApprovalAuthorizationRuleRestrictionEO restriction eo
	 * @param aMinValue min value
	 * @param aMaxValue max value
	 * @return filled OTO
	 */
	public BCigdFinancialApprovalAuthorizationRuleBigDecimalRestrictionOTO fillFinancialApprovalAuthorizationRuleBigDecimalRestrictionOTO(
			BCigdFinancialApprovalAuthorizationRuleBigDecimalRestrictionOTO aFinancialApprovalAuthorizationRuleBigDecimalRestrictionOTO,
			List<BCnComparisonOperator> aAvailableOperatorList,
			BCcFinancialApprovalAuthorizationRuleRestrictionEO aFinancialApprovalAuthorizationRuleRestrictionEO,
			BigDecimal aMinValue,
			BigDecimal aMaxValue) {

		fillFinancialApprovalAuthorizationRuleBigDecimalRestrictionOTO(
				aFinancialApprovalAuthorizationRuleBigDecimalRestrictionOTO,
				aFinancialApprovalAuthorizationRuleRestrictionEO != null,
				aFinancialApprovalAuthorizationRuleRestrictionEO != null
						? aFinancialApprovalAuthorizationRuleRestrictionEO.getDecimalValue()
						: null,
				aMinValue,
				aMaxValue,
				aFinancialApprovalAuthorizationRuleRestrictionEO != null
						? aFinancialApprovalAuthorizationRuleRestrictionEO.getOperator().getOperator()
						: null,
				aAvailableOperatorList);

		return aFinancialApprovalAuthorizationRuleBigDecimalRestrictionOTO;
	}

	/**
	 * Fills {@link BCiFinancialApprovalAuthorizationRuleBigDecimalRestrictionOTO}
	 *
	 * @param aFinancialApprovalAuthorizationRuleBigDecimalRestrictionOTO OTO to fill
	 * @param aAvailableOperatorList available operator list
	 * @param aFinancialApprovalAuthorizationRuleBigDecimalRestrictionITO ITO
	 * @param aMinValue min value
	 * @param aMaxValue max value
	 * @return filled OTO
	 */
	public BCigdFinancialApprovalAuthorizationRuleBigDecimalRestrictionOTO fillFinancialApprovalAuthorizationRuleBigDecimalRestrictionOTO(
			BCigdFinancialApprovalAuthorizationRuleBigDecimalRestrictionOTO aFinancialApprovalAuthorizationRuleBigDecimalRestrictionOTO,
			List<BCnComparisonOperator> aAvailableOperatorList,
			BCiFinancialApprovalAuthorizationRuleBigDecimalRestrictionITO aFinancialApprovalAuthorizationRuleBigDecimalRestrictionITO,
			BigDecimal aMinValue, BigDecimal aMaxValue) {

		fillFinancialApprovalAuthorizationRuleBigDecimalRestrictionOTO(
				aFinancialApprovalAuthorizationRuleBigDecimalRestrictionOTO,
				aFinancialApprovalAuthorizationRuleBigDecimalRestrictionITO != null,
				aFinancialApprovalAuthorizationRuleBigDecimalRestrictionITO != null
						? aFinancialApprovalAuthorizationRuleBigDecimalRestrictionITO.getValue()
						: null,
				aMinValue,
				aMaxValue,
				aFinancialApprovalAuthorizationRuleBigDecimalRestrictionITO != null
						? aFinancialApprovalAuthorizationRuleBigDecimalRestrictionITO.getOperator()
						: null,
				aAvailableOperatorList);

		return aFinancialApprovalAuthorizationRuleBigDecimalRestrictionOTO;
	}

	/**
	 * Fills {@link BCiFinancialApprovalAuthorizationRuleBigDecimalRestrictionOTO}
	 *
	 * @param aFinancialApprovalAuthorizationRuleBigDecimalRestrictionOTO OTO to fill
	 * @param aRestrictionActive restriction active
	 * @param aValue value
	 * @param aMinValue min value
	 * @param aMaxValue max value
	 * @param aOperator operator
	 * @param aAvailableOperatorList available operator list
	 * @return filled OTO
	 */
	public BCigdFinancialApprovalAuthorizationRuleBigDecimalRestrictionOTO fillFinancialApprovalAuthorizationRuleBigDecimalRestrictionOTO(
			BCigdFinancialApprovalAuthorizationRuleBigDecimalRestrictionOTO aFinancialApprovalAuthorizationRuleBigDecimalRestrictionOTO,
			boolean aRestrictionActive,
			BigDecimal aValue,
			BigDecimal aMinValue,
			BigDecimal aMaxValue,
			BCnComparisonOperator aOperator,
			List<BCnComparisonOperator> aAvailableOperatorList) {

		fillFinancialApprovalAuthorizationRuleComparableRestrictionOTO(
				aFinancialApprovalAuthorizationRuleBigDecimalRestrictionOTO,
				aRestrictionActive,
				aValue,
				aOperator,
				aAvailableOperatorList);

		aFinancialApprovalAuthorizationRuleBigDecimalRestrictionOTO.setMinValue(aMinValue);
		aFinancialApprovalAuthorizationRuleBigDecimalRestrictionOTO.setMaxValue(aMaxValue);

		return aFinancialApprovalAuthorizationRuleBigDecimalRestrictionOTO;
	}

	/**
	 * Fills {@link BCiFinancialApprovalAuthorizationRuleGcrvMandantRestrictionOTO}
	 *
	 * @param aFinancialApprovalAuthorizationRuleGcrvMandantRestrictionOTO OTO to fill
	 * @param aMandantEO mandant eo
	 * @param aFieldIdent field ident
	 * @param aFinancialApprovalAuthorizationRuleMandantRestrictionEO restriction EO
	 * @param aAvailableRestrictionTypeList available restriction type list
	 * @return filled OTO
	 */
	public BCigdFinancialApprovalAuthorizationRuleGcrvMandantRestrictionOTO fillFinancialApprovalAuthorizationRuleGcrvMandantRestrictionOTO(
			BCigdFinancialApprovalAuthorizationRuleGcrvMandantRestrictionOTO aFinancialApprovalAuthorizationRuleGcrvMandantRestrictionOTO,
			BCcMandantEO aMandantEO,
			String aFieldIdent,
			BCcFinancialApprovalAuthorizationRuleMandantRestrictionEO aFinancialApprovalAuthorizationRuleMandantRestrictionEO,
			List<BCnFinancialApprovalAuthorizationRuleGcrvMandantRestrictionType> aAvailableRestrictionTypeList) {

		BCcFinancialApprovalAuthorizationRuleRestrictionEO financialApprovalAuthorizationRuleRestrictionEO =
				aFinancialApprovalAuthorizationRuleMandantRestrictionEO != null
						? aFinancialApprovalAuthorizationRuleMandantRestrictionEO.getFinancialApprovalAuthorizationRuleRestrictionCollection().stream()
						.filter(e -> BCnFinancialApprovalAuthorizationRuleRestrictionType.CAR_MODEL.equals(e.getRestrictionType()))
						.findFirst()
						.orElse(null)
						: null;

		fillFinancialApprovalAuthorizationRuleMandantRestrictionOTO(
				aFinancialApprovalAuthorizationRuleGcrvMandantRestrictionOTO,
				aMandantEO,
				aFieldIdent,
				aFinancialApprovalAuthorizationRuleMandantRestrictionEO != null);

		BCnFinancialApprovalAuthorizationRuleGcrvMandantRestrictionType gcrvMandantRestrictionType = resolveGcrvMandantRestrictionType(
				financialApprovalAuthorizationRuleRestrictionEO != null ? financialApprovalAuthorizationRuleRestrictionEO.getOperator() : null);

		aFinancialApprovalAuthorizationRuleGcrvMandantRestrictionOTO.setRestrictionType(gcrvMandantRestrictionType);
		aFinancialApprovalAuthorizationRuleGcrvMandantRestrictionOTO.setRestrictionDescription(
				financialApprovalAuthorizationRuleRestrictionEO != null
						? financialApprovalAuthorizationRuleRestrictionEO.getStringValue()
						: null);
		aFinancialApprovalAuthorizationRuleGcrvMandantRestrictionOTO.setAvailableRestrictionTypeList(aAvailableRestrictionTypeList);

		return aFinancialApprovalAuthorizationRuleGcrvMandantRestrictionOTO;
	}

	private BCnFinancialApprovalAuthorizationRuleGcrvMandantRestrictionType resolveGcrvMandantRestrictionType(
			BCnFinancialApprovalAuthorizationRuleOperator aOperator) {

		if (aOperator == null) {
			return BCnFinancialApprovalAuthorizationRuleGcrvMandantRestrictionType.ALL;
		}
		if (BCnFinancialApprovalAuthorizationRuleOperator.INCLUDE.equals(aOperator)) {
			return BCnFinancialApprovalAuthorizationRuleGcrvMandantRestrictionType.INCLUDE;
		}
		if (BCnFinancialApprovalAuthorizationRuleOperator.EXCLUDE.equals(aOperator)) {
			return BCnFinancialApprovalAuthorizationRuleGcrvMandantRestrictionType.EXCLUDE;
		}
		throw new IllegalArgumentException("Unsupported operator ! [" + aOperator + "]");
	}

	/**
	 * Fills {@link BCiFinancialApprovalAuthorizationRuleGcrvMandantRestrictionOTO}
	 *
	 * @param aFinancialApprovalAuthorizationRuleGcrvMandantRestrictionOTO OTO to fill
	 * @param aMandantEO mandant eo
	 * @param aFieldIdent field ident
	 * @param aGcrvMandantRestrictionITO ITO
	 * @param aAvailableRestrictionTypeList available restriction type list
	 * @return filled OTO
	 */
	public BCigdFinancialApprovalAuthorizationRuleGcrvMandantRestrictionOTO fillFinancialApprovalAuthorizationRuleGcrvMandantRestrictionOTO(
			BCigdFinancialApprovalAuthorizationRuleGcrvMandantRestrictionOTO aFinancialApprovalAuthorizationRuleGcrvMandantRestrictionOTO,
			BCcMandantEO aMandantEO,
			String aFieldIdent,
			BCiFinancialApprovalAuthorizationRuleGcrvMandantRestrictionITO aGcrvMandantRestrictionITO,
			List<BCnFinancialApprovalAuthorizationRuleGcrvMandantRestrictionType> aAvailableRestrictionTypeList) {

		fillFinancialApprovalAuthorizationRuleMandantRestrictionOTO(
				aFinancialApprovalAuthorizationRuleGcrvMandantRestrictionOTO,
				aMandantEO,
				aFieldIdent,
				aGcrvMandantRestrictionITO != null);

		aFinancialApprovalAuthorizationRuleGcrvMandantRestrictionOTO.setRestrictionType(
				aGcrvMandantRestrictionITO == null ? null : aGcrvMandantRestrictionITO.getRestrictionType());
		aFinancialApprovalAuthorizationRuleGcrvMandantRestrictionOTO.setRestrictionDescription(
				aGcrvMandantRestrictionITO == null ? null : aGcrvMandantRestrictionITO.getRestrictionDescription());
		aFinancialApprovalAuthorizationRuleGcrvMandantRestrictionOTO.setAvailableRestrictionTypeList(aAvailableRestrictionTypeList);

		return aFinancialApprovalAuthorizationRuleGcrvMandantRestrictionOTO;
	}

	/**
	 * Fills {@link BCiFinancialApprovalAuthorizationRuleBuybackRestrictionsOTO}
	 *
	 * @param aFinancialApprovalAuthorizationRuleBuybackRestrictionsOTO OTO to fill
	 * @param aBuyback buyback
	 * @param aMinimalRetentionInMonths minimal retention in months
	 * @param aMaximalMileage maximal mileage
	 * @param aTotalCarCount total car count
	 * @param aIceCarCount ice car count
	 * @param aLevCarCount lev car count
	 * @param aPassengerCarMandantRestrictionList passenger car mandant restriction list
	 * @param aCommercialCarMandantRestrictionList commercial car mandant restriction list
	 * @return filled OTO
	 */
	public BCigdFinancialApprovalAuthorizationRuleBuybackRestrictionsOTO fillFinancialApprovalAuthorizationRuleBuybackRestrictionsOTO(
			BCigdFinancialApprovalAuthorizationRuleBuybackRestrictionsOTO aFinancialApprovalAuthorizationRuleBuybackRestrictionsOTO,
			BCiFinancialApprovalAuthorizationRuleBooleanRestrictionOTO aBuyback,
			BCiFinancialApprovalAuthorizationRuleIntegerRestrictionOTO aMinimalRetentionInMonths,
			BCiFinancialApprovalAuthorizationRuleIntegerRestrictionOTO aMaximalMileage,
			BCiFinancialApprovalAuthorizationRuleIntegerRestrictionOTO aTotalCarCount,
			BCiFinancialApprovalAuthorizationRuleIntegerRestrictionOTO aIceCarCount,
			BCiFinancialApprovalAuthorizationRuleIntegerRestrictionOTO aLevCarCount,
			List<BCiFinancialApprovalAuthorizationRuleMandantRestrictionOTO> aPassengerCarMandantRestrictionList,
			List<BCiFinancialApprovalAuthorizationRuleMandantRestrictionOTO> aCommercialCarMandantRestrictionList) {

		aFinancialApprovalAuthorizationRuleBuybackRestrictionsOTO.setBuyback(aBuyback);
		aFinancialApprovalAuthorizationRuleBuybackRestrictionsOTO.setMinimalRetentionInMonths(aMinimalRetentionInMonths);
		aFinancialApprovalAuthorizationRuleBuybackRestrictionsOTO.setMaximalMileage(aMaximalMileage);
		aFinancialApprovalAuthorizationRuleBuybackRestrictionsOTO.setTotalCarCount(aTotalCarCount);
		aFinancialApprovalAuthorizationRuleBuybackRestrictionsOTO.setIceCarCount(aIceCarCount);
		aFinancialApprovalAuthorizationRuleBuybackRestrictionsOTO.setLevCarCount(aLevCarCount);
		aFinancialApprovalAuthorizationRuleBuybackRestrictionsOTO.setPassengerCarMandantRestrictionList(aPassengerCarMandantRestrictionList);
		aFinancialApprovalAuthorizationRuleBuybackRestrictionsOTO.setCommercialCarMandantRestrictionList(aCommercialCarMandantRestrictionList);

		return aFinancialApprovalAuthorizationRuleBuybackRestrictionsOTO;
	}

	/**
	 * Fills {@link BCiFinancialApprovalAuthorizationRuleBooleanRestrictionOTO}
	 *
	 * @param aFinancialApprovalAuthorizationRuleBooleanRestrictionOTO OTO to fill
	 * @param aRestrictionEO restriction EO
	 * @return filled OTO
	 */
	public BCigdFinancialApprovalAuthorizationRuleBooleanRestrictionOTO fillFinancialApprovalAuthorizationRuleBooleanRestrictionOTO(
			BCigdFinancialApprovalAuthorizationRuleBooleanRestrictionOTO aFinancialApprovalAuthorizationRuleBooleanRestrictionOTO,
			BCcFinancialApprovalAuthorizationRuleRestrictionEO aRestrictionEO) {

		aFinancialApprovalAuthorizationRuleBooleanRestrictionOTO.setValue(aRestrictionEO != null ? aRestrictionEO.getLogicalValue() : false);

		fillFinancialApprovalAuthorizationRuleCommonRestrictionOTO(
				aFinancialApprovalAuthorizationRuleBooleanRestrictionOTO,
				aRestrictionEO != null);

		return aFinancialApprovalAuthorizationRuleBooleanRestrictionOTO;
	}

	/**
	 * Fills {@link BCiFinancialApprovalAuthorizationRuleBooleanRestrictionOTO}
	 *
	 * @param aFinancialApprovalAuthorizationRuleBooleanRestrictionOTO OTO to fill
	 * @param aFinancialApprovalAuthorizationRuleBooleanRestrictionITO restriction ITO
	 * @return filled OTO
	 */
	public BCigdFinancialApprovalAuthorizationRuleBooleanRestrictionOTO fillFinancialApprovalAuthorizationRuleBooleanRestrictionOTO(
			BCigdFinancialApprovalAuthorizationRuleBooleanRestrictionOTO aFinancialApprovalAuthorizationRuleBooleanRestrictionOTO,
			BCiFinancialApprovalAuthorizationRuleBooleanRestrictionITO aFinancialApprovalAuthorizationRuleBooleanRestrictionITO) {

		aFinancialApprovalAuthorizationRuleBooleanRestrictionOTO.setValue(aFinancialApprovalAuthorizationRuleBooleanRestrictionITO != null
				&& aFinancialApprovalAuthorizationRuleBooleanRestrictionITO.getValue());

		fillFinancialApprovalAuthorizationRuleCommonRestrictionOTO(
				aFinancialApprovalAuthorizationRuleBooleanRestrictionOTO,
				aFinancialApprovalAuthorizationRuleBooleanRestrictionITO != null);

		return aFinancialApprovalAuthorizationRuleBooleanRestrictionOTO;
	}

	/**
	 * Fills {@link BCiFinancialApprovalAuthorizationRuleOverlappingRestrictionOTO}
	 *
	 * @param aFinancialApprovalAuthorizationRuleOverlappingRestrictionOTO OTO to fill
	 * @param aFieldIdent field ident
	 * @param aOverlappingAuthorizationRuleNameList name list
	 * @return filled OTO
	 */
	public BCigdFinancialApprovalAuthorizationRuleOverlappingRestrictionOTO fillFinancialApprovalAuthorizationRuleOverlappingRestrictionOTO(
			BCigdFinancialApprovalAuthorizationRuleOverlappingRestrictionOTO aFinancialApprovalAuthorizationRuleOverlappingRestrictionOTO,
			String aFieldIdent,
			List<String> aOverlappingAuthorizationRuleNameList) {

		aFinancialApprovalAuthorizationRuleOverlappingRestrictionOTO.setFieldIdent(aFieldIdent);
		aFinancialApprovalAuthorizationRuleOverlappingRestrictionOTO.setOverlappingAuthorizationRuleNames(String.join(
				"<br>",
				aOverlappingAuthorizationRuleNameList));

		return aFinancialApprovalAuthorizationRuleOverlappingRestrictionOTO;
	}

	/**
	 * Fills {@link BCiFinancialApprovalAuthorizationRuleValidationResultOTO}
	 *
	 * @param aFinancialApprovalAuthorizationRuleValidationResultOTO OTO to fill
	 * @param aVolumeRestrictions volume restrictions
	 * @param aGcrvRestrictions gcrv restrictions
	 * @param aBuybackRestrictions buyback restrictions
	 * @return filled OTO
	 */
	public BCigdFinancialApprovalAuthorizationRuleValidationResultOTO fillFinancialApprovalAuthorizationRuleValidationResultOTO(
			BCigdFinancialApprovalAuthorizationRuleValidationResultOTO aFinancialApprovalAuthorizationRuleValidationResultOTO,
			BCiFinancialApprovalAuthorizationRuleVolumeRestrictionsOTO aVolumeRestrictions,
			BCiFinancialApprovalAuthorizationRuleGcrvRestrictionsOTO aGcrvRestrictions,
			BCiFinancialApprovalAuthorizationRuleBuybackRestrictionsOTO aBuybackRestrictions) {

		aFinancialApprovalAuthorizationRuleValidationResultOTO.setVolumeRestrictions(aVolumeRestrictions);
		aFinancialApprovalAuthorizationRuleValidationResultOTO.setGcrvRestrictions(aGcrvRestrictions);
		aFinancialApprovalAuthorizationRuleValidationResultOTO.setBuybackRestrictions(aBuybackRestrictions);

		return aFinancialApprovalAuthorizationRuleValidationResultOTO;
	}

	/**
	 * Fills {@link BCiFinancialApprovalAuthorizationRuleModificationResultOTO}
	 *
	 * @param aFinancialApprovalAuthorizationRuleModificationResultOTO TO to fill
	 * @param aFinancialApprovalAuthorizationRuleEO rule EO
	 * @param aOverlappingRestrictionList overlapping restrictions
	 * @param aIsSuccess is success
	 * @param aMessageOTO message
	 * @return file TO
	 */
	public BCigdFinancialApprovalAuthorizationRuleModificationResultOTO fillFinancialApprovalAuthorizationRuleModificationResultOTO(
			BCigdFinancialApprovalAuthorizationRuleModificationResultOTO aFinancialApprovalAuthorizationRuleModificationResultOTO,
			BCcFinancialApprovalAuthorizationRuleEO aFinancialApprovalAuthorizationRuleEO,
			List<BCiFinancialApprovalAuthorizationRuleOverlappingRestrictionOTO> aOverlappingRestrictionList,
			boolean aIsSuccess,
			BCiMessageOTO aMessageOTO) {

		fillModificationResultOTO(aFinancialApprovalAuthorizationRuleModificationResultOTO, aIsSuccess, aMessageOTO);
		aFinancialApprovalAuthorizationRuleModificationResultOTO.setFinancialApprovalAuthorizationRuleId(aFinancialApprovalAuthorizationRuleEO.getFinancialApprovalAuthorizationRuleId());
		aFinancialApprovalAuthorizationRuleModificationResultOTO.setOverlappingRestrictionList(aOverlappingRestrictionList);

		return aFinancialApprovalAuthorizationRuleModificationResultOTO;
	}

	/**
	 * Fills {@link BCiFinancialApprovalAuthorizationRuleItemOTO}
	 *
	 * @param aFinancialApprovalAuthorizationRuleItemOTO TO to fill
	 * @param aFinancialApprovalAuthorizationRuleFlatItemOTO flat item OTO
	 * @param aRestrictionValueMap restriction value map
	 * @return file TO
	 */
	public BCigdFinancialApprovalAuthorizationRuleItemOTO fillFinancialApprovalAuthorizationRuleItemOTO(
			BCigdFinancialApprovalAuthorizationRuleItemOTO aFinancialApprovalAuthorizationRuleItemOTO,
			BCiFinancialApprovalAuthorizationRuleFlatItemOTO aFinancialApprovalAuthorizationRuleFlatItemOTO,
			Map<String, BCiFinancialApprovalAuthorizationRuleMandantRestrictionCellValueOTO> aRestrictionValueMap) {

		aFinancialApprovalAuthorizationRuleItemOTO.setFinancialApprovalAuthorizationRuleId(aFinancialApprovalAuthorizationRuleFlatItemOTO.getFinancialApprovalAuthorizationRuleId());
		aFinancialApprovalAuthorizationRuleItemOTO.setAuthorizationRuleName(aFinancialApprovalAuthorizationRuleFlatItemOTO.getAuthorizationRuleName());
		aFinancialApprovalAuthorizationRuleItemOTO.setAuthorizationRuleType(aFinancialApprovalAuthorizationRuleFlatItemOTO.getAuthorizationRuleType());
		aFinancialApprovalAuthorizationRuleItemOTO.setAuthorizationRuleState(aFinancialApprovalAuthorizationRuleFlatItemOTO.getAuthorizationRuleState());
		aFinancialApprovalAuthorizationRuleItemOTO.setCustomerCategoryName(aFinancialApprovalAuthorizationRuleFlatItemOTO.getCustomerCategoryName());
		aFinancialApprovalAuthorizationRuleItemOTO.setFinancingType(aFinancialApprovalAuthorizationRuleFlatItemOTO.getFinancingType());
		aFinancialApprovalAuthorizationRuleItemOTO.setMarketCodes(aFinancialApprovalAuthorizationRuleFlatItemOTO.getMarketCodes());
		aFinancialApprovalAuthorizationRuleItemOTO.setDescription(aFinancialApprovalAuthorizationRuleFlatItemOTO.getDescription());
		aFinancialApprovalAuthorizationRuleItemOTO.setRestrictionValueMap(aRestrictionValueMap);

		return aFinancialApprovalAuthorizationRuleItemOTO;
	}

	/**
	 * Fills {{@link BCiFinancialApprovalAuthorizationRuleMandantRestrictionCellValueOTO}
	 *
	 * @param aFinancialApprovalAuthorizationRuleMandantRestrictionCellValueOTO OTO to fill
	 * @param aFinancialApprovalAuthorizationRuleMandantRestrictionId the identifier of the financial approval authorization rule mandant restriction
	 * @param aCarUtilizationType the car utilization type
	 * @param aValue boolean value
	 * @param aIsExtendedValueSupported is extended value supported
	 * @param aExtendedValue extended value
	 * @param aIsConflict the "conflict" flag
	 * @param aConflictInfo the conflict info
	 * @param aChangeDate the change date
	 * @param aModificationPermissionLevel the permission level of the modification
	 * @return filled OTO
	 */
	public BCigdFinancialApprovalAuthorizationRuleMandantRestrictionCellValueOTO fillFinancialApprovalAuthorizationRuleMandantRestrictionCellValueOTO(
			BCigdFinancialApprovalAuthorizationRuleMandantRestrictionCellValueOTO aFinancialApprovalAuthorizationRuleMandantRestrictionCellValueOTO,
			BCcDataId aFinancialApprovalAuthorizationRuleMandantRestrictionId,
			BCnCarUtilizationType aCarUtilizationType,
			Boolean aValue,
			boolean aIsExtendedValueSupported,
			String aExtendedValue,
			boolean aIsConflict,
			String aConflictInfo,
			Date aChangeDate,
			BCnPermissionLevel aModificationPermissionLevel) {

		fillCellValueOTO(
				aFinancialApprovalAuthorizationRuleMandantRestrictionCellValueOTO,
				aValue,
				null,
				false,
				aChangeDate,
				aModificationPermissionLevel);

		aFinancialApprovalAuthorizationRuleMandantRestrictionCellValueOTO.setFinancialApprovalAuthorizationRuleMandantRestrictionId(
				aFinancialApprovalAuthorizationRuleMandantRestrictionId);
		aFinancialApprovalAuthorizationRuleMandantRestrictionCellValueOTO.setCarUtilizationType(aCarUtilizationType);

		aFinancialApprovalAuthorizationRuleMandantRestrictionCellValueOTO.setExtendedValueSupported(aIsExtendedValueSupported);
		aFinancialApprovalAuthorizationRuleMandantRestrictionCellValueOTO.setExtendedValue(aExtendedValue);
		aFinancialApprovalAuthorizationRuleMandantRestrictionCellValueOTO.setConflict(aIsConflict);
		aFinancialApprovalAuthorizationRuleMandantRestrictionCellValueOTO.setConflictInfo(aConflictInfo);

		return aFinancialApprovalAuthorizationRuleMandantRestrictionCellValueOTO;
	}

	/**
	 * Fills {{@link BCiFinancialApprovalAuthorizationRuleMandantRestrictionCellValueOTO}
	 *
	 * @param aFinancialApprovalAuthorizationRuleMandantRestrictionCellValueOTO OTO to fill
	 * @param aFinancialApprovalAuthorizationRuleMandantRestrictionFlatCellValueOTO the source data
	 * @param aExtendedValue extended value
	 * @param aIsConflict is conflict
	 * @param aConflictInfo conflict info
	 * @param aModificationPermissionLevel the permission level of the modification
	 * @return filled OTO
	 */
	public BCigdFinancialApprovalAuthorizationRuleMandantRestrictionCellValueOTO fillFinancialApprovalAuthorizationRuleMandantRestrictionCellValueOTO(
			BCigdFinancialApprovalAuthorizationRuleMandantRestrictionCellValueOTO aFinancialApprovalAuthorizationRuleMandantRestrictionCellValueOTO,
			BCiFinancialApprovalAuthorizationRuleMandantRestrictionFlatCellValueOTO aFinancialApprovalAuthorizationRuleMandantRestrictionFlatCellValueOTO,
			String aExtendedValue,
			boolean aIsConflict,
			String aConflictInfo,
			BCnPermissionLevel aModificationPermissionLevel) {

		fillFinancialApprovalAuthorizationRuleMandantRestrictionCellValueOTO(
				aFinancialApprovalAuthorizationRuleMandantRestrictionCellValueOTO,
				aFinancialApprovalAuthorizationRuleMandantRestrictionFlatCellValueOTO.getFinancialApprovalAuthorizationRuleMandantRestrictionId(),
				aFinancialApprovalAuthorizationRuleMandantRestrictionFlatCellValueOTO.getCarUtilizationType(),
				true,
				aFinancialApprovalAuthorizationRuleMandantRestrictionFlatCellValueOTO.isExtendedValueSupported(),
				aExtendedValue,
				aIsConflict,
				aConflictInfo,
				aFinancialApprovalAuthorizationRuleMandantRestrictionFlatCellValueOTO.getChangeDate(),
				aModificationPermissionLevel);

		return aFinancialApprovalAuthorizationRuleMandantRestrictionCellValueOTO;
	}

	/**
	 * Fills {@link BCiGridFieldDefinitionOTO}
	 *
	 * @param aGridFieldDefinitionOTO TO to fill
	 * @param aFieldIdent field ident
	 * @param aMandantEO mandant eo
	 * @return Filled TO
	 */
	public BCigdGridFieldDefinitionOTO fillFinancialApprovalAuthorizationRuleMandantGridFieldDefinitionOTO(
			BCigdGridFieldDefinitionOTO aGridFieldDefinitionOTO,
			String aFieldIdent,
			BCcMandantEO aMandantEO) {

		aGridFieldDefinitionOTO.setSystemName(aFieldIdent);
		aGridFieldDefinitionOTO.setDisplayName(BCsLocalizator.getText(aMandantEO.getMandant().getLocalizationKey()));
		aGridFieldDefinitionOTO.setDataType(Boolean.class.getSimpleName());
		aGridFieldDefinitionOTO.setTooltip(null);
		aGridFieldDefinitionOTO.setWidth(100);
		aGridFieldDefinitionOTO.setFilterable(true);
		aGridFieldDefinitionOTO.setHideable(true);
		aGridFieldDefinitionOTO.setSortable(false);

		return aGridFieldDefinitionOTO;
	}

	/**
	 * Fills {@link BCiFinancialApprovalAuthorizationRuleMandantRestrictionFieldDefinitionOTO}
	 *
	 * @param aFinancialApprovalAuthorizationRuleMandantRestrictionFielDefinitionOTO OTO to fill
	 * @param aCarUtilizationType car utilization type
	 * @param aFieldDefinitionList the list of field definitions
	 * @return filled OTO
	 */
	public BCigdFinancialApprovalAuthorizationRuleMandantRestrictionFieldDefinitionOTO fillFinancialApprovalAuthorizationRuleMandantRestrictionFieldDefinitionOTO(
			BCigdFinancialApprovalAuthorizationRuleMandantRestrictionFieldDefinitionOTO aFinancialApprovalAuthorizationRuleMandantRestrictionFielDefinitionOTO,
			BCnCarUtilizationType aCarUtilizationType,
			List<BCiGridFieldDefinitionOTO> aFieldDefinitionList) {

		aFinancialApprovalAuthorizationRuleMandantRestrictionFielDefinitionOTO.setCarUtilizationType(aCarUtilizationType);
		aFinancialApprovalAuthorizationRuleMandantRestrictionFielDefinitionOTO.setFieldDefinitionList(aFieldDefinitionList);

		return aFinancialApprovalAuthorizationRuleMandantRestrictionFielDefinitionOTO;
	}

	/**
	 * Fills {@link BCiFinancialApprovalAuthorizationRuleGridConfigurationOTO}
	 *
	 * @param aFinancialApprovalAuthorizationRuleGridConfigurationOTO TO to fill
	 * @param aGridConfigurationOTO the original grid configuration
	 * @param aMandantRestrictionFieldDefinitionList mandant restriction field definition list
	 * @return file TO
	 */
	public BCigdFinancialApprovalAuthorizationRuleGridConfigurationOTO fillFinancialApprovalAuthorizationRuleGridConfigurationOTO(
			BCigdFinancialApprovalAuthorizationRuleGridConfigurationOTO aFinancialApprovalAuthorizationRuleGridConfigurationOTO,
			BCiGridConfigurationOTO aGridConfigurationOTO,
			List<BCiFinancialApprovalAuthorizationRuleMandantRestrictionFieldDefinitionOTO> aMandantRestrictionFieldDefinitionList) {

		BCsBeanUtils.copyObjectProperties(aFinancialApprovalAuthorizationRuleGridConfigurationOTO, aGridConfigurationOTO);
		aFinancialApprovalAuthorizationRuleGridConfigurationOTO.setMandantRestrictionFieldDefinitionList(aMandantRestrictionFieldDefinitionList);

		return aFinancialApprovalAuthorizationRuleGridConfigurationOTO;
	}
}
