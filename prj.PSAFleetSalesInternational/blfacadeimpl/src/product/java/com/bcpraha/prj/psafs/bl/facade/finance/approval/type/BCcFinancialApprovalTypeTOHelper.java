package com.bcpraha.prj.psafs.bl.facade.finance.approval.type;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCcgdKeyValueOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.BCigdKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalAuthorizationLevel;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalAuthorizationType;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalTypeState;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;
import com.bcpraha.prj.psafs.bl.common.to.finance.approval.type.BCiFinancialApprovalTypeAuthorizationUserItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.finance.approval.type.BCiFinancialApprovalTypeItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.finance.approval.type.authorization.BCiFinancialApprovalTypeAuthorizationFlatItemOTO;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonTOHelper;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCiFinancialApprovalAuthorizationRuleDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.type.BCcgdFinancialApprovalTypeAuthorizationBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.type.BCcgdFinancialApprovalTypeAuthorizationRestrictionItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.type.BCiFinancialApprovalTypeAuthorizationBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.type.BCiFinancialApprovalTypeAuthorizationItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.type.BCiFinancialApprovalTypeAuthorizationModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.type.BCiFinancialApprovalTypeAuthorizationRestrictionItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.type.BCiFinancialApprovalTypeAuthorizationUserBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.type.BCiFinancialApprovalTypeBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.type.BCiFinancialApprovalTypeDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.type.BCigdFinancialApprovalTypeAuthorizationBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.type.BCigdFinancialApprovalTypeAuthorizationDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.type.BCigdFinancialApprovalTypeAuthorizationItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.type.BCigdFinancialApprovalTypeAuthorizationModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.type.BCigdFinancialApprovalTypeAuthorizationRestrictionItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.type.BCigdFinancialApprovalTypeAuthorizationUserBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.type.BCigdFinancialApprovalTypeBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.type.BCigdFinancialApprovalTypeDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.type.BCnFinancialApprovalTypeAuthorizationMarketRestrictionType;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalAuthorizationGroupEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalCustomerCategoryEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalTypeAuthorizationEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalTypeAuthorizationMarketRestrictionEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalTypeAuthorizationRestrictionEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalTypeAuthorizationTransactionEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalTypeEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalTypeVersionEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcTransactionEO;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalTypeTOHelper}
 * </p>
 * <p>
 * Description: Financial Approval Type TO Helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 24.04.2022 10:03
 */
@Service
public class BCcFinancialApprovalTypeTOHelper extends BCcCommonTOHelper {

	/**
	 * Fills {@link BCiFinancialApprovalTypeBrowseViewOTO}
	 *
	 * @param aFinancialApprovalTypeBrowseViewOTO OTO to fill
	 * @param aFinancialApprovalTypeItemList The financial approval type item list
	 * @param aFinancialApprovalTypeItemCount the financial approval type total count
	 * @param aFinancialApprovalInternationalTypeCreationPermissionLevel permission
	 * @param aFinancialApprovalTypeListExportPermissionLevel permission
	 * @return filled OTO
	 */
	public BCigdFinancialApprovalTypeBrowseViewOTO fillFinancialApprovalTypeBrowseViewOTO(
			BCigdFinancialApprovalTypeBrowseViewOTO aFinancialApprovalTypeBrowseViewOTO,
			List<BCiFinancialApprovalTypeItemOTO> aFinancialApprovalTypeItemList,
			Long aFinancialApprovalTypeItemCount,
			BCnPermissionLevel aFinancialApprovalInternationalTypeCreationPermissionLevel,
			BCnPermissionLevel aFinancialApprovalTypeListExportPermissionLevel) {

		fillBaseDataList(
				aFinancialApprovalTypeBrowseViewOTO,
				aFinancialApprovalTypeItemList,
				aFinancialApprovalTypeItemCount);

		aFinancialApprovalTypeBrowseViewOTO.setFinancialApprovalInternationalTypeCreationPermissionLevel(
				aFinancialApprovalInternationalTypeCreationPermissionLevel);
		aFinancialApprovalTypeBrowseViewOTO.setFinancialApprovalTypeListExportPermissionLevel(
				aFinancialApprovalTypeListExportPermissionLevel);

		return aFinancialApprovalTypeBrowseViewOTO;
	}

	/**
	 * Fills {@link BCiFinancialApprovalTypeDetailOTO}
	 *
	 * @param aFinancialApprovalTypeDetailOTO OTO to fill
	 * @param aFinancialApprovalTypeEO financial approval type
	 * @param aMarketFieldPermissionLevel market field permission level
	 * @param aMandantFieldPermissionLevel mandant field permission level
	 * @param aFinancialApprovalTypeNameFieldPermissionLevel field permission level
	 * @param aFinancialApprovalTypeCarUtilizationFieldPermissionLevel field permission level
	 * @param aFinancialApprovalTypeCustomerCategoryFieldPermissionLevel field permission level
	 * @param aViewNationalAuthorizationListPermissionLevel permission level
	 * @param aViewInternationalAuthorizationListPermissionLevel permission level
	 * @param aFinancialApprovalNationalTypeCreationPermissionLevel permission level
	 * @param aFinancialApprovalTypeModificationPermissionLevel permission level
	 * @param aFinancialApprovalTypeDeletionPermissionLevel financial approval type deletion permission level
	 * @return filled OTO
	 */
	public BCigdFinancialApprovalTypeDetailOTO fillFinancialApprovalTypeDetailOTO(
			BCigdFinancialApprovalTypeDetailOTO aFinancialApprovalTypeDetailOTO,
			BCcFinancialApprovalTypeEO aFinancialApprovalTypeEO,
			BCnPermissionLevel aMarketFieldPermissionLevel,
			BCnPermissionLevel aMandantFieldPermissionLevel,
			BCnPermissionLevel aFinancialApprovalTypeNameFieldPermissionLevel,
			BCnPermissionLevel aFinancialApprovalTypeCarUtilizationFieldPermissionLevel,
			BCnPermissionLevel aFinancialApprovalTypeCustomerCategoryFieldPermissionLevel,
			BCnPermissionLevel aViewNationalAuthorizationListPermissionLevel,
			BCnPermissionLevel aViewInternationalAuthorizationListPermissionLevel,
			BCnPermissionLevel aFinancialApprovalNationalTypeCreationPermissionLevel,
			BCnPermissionLevel aFinancialApprovalTypeModificationPermissionLevel,
			BCnPermissionLevel aFinancialApprovalTypeDeletionPermissionLevel) {

		fillMarketMandantContextAwareOTO(
				aFinancialApprovalTypeDetailOTO,
				aFinancialApprovalTypeEO,
				aMarketFieldPermissionLevel,
				aMandantFieldPermissionLevel);

		List<BCiKeyValueOTO<BCcDataId, String>> financialApprovalCustomerCategoryList = aFinancialApprovalTypeEO.getFinancialApprovalTypeCustomerCategoryCollection()
				.stream()
				.map(e -> fillFinancialApprovalCustomerCategoryKeyValueOTO(
						new BCcgdKeyValueOTO<>(),
						e.getFinancialApprovalCustomerCategory()))
				.collect(Collectors.toList());

		BCcFinancialApprovalTypeVersionEO approvalTypeVersionEO = aFinancialApprovalTypeEO.getCurrentFinancialApprovalTypeVersion();

		aFinancialApprovalTypeDetailOTO.setFinancialApprovalTypeId(aFinancialApprovalTypeEO.getFinancialApprovalTypeId());
		aFinancialApprovalTypeDetailOTO.setTransactionId(null);
		aFinancialApprovalTypeDetailOTO.setFinancialApprovalTypeCode(aFinancialApprovalTypeEO.getFinancialApprovalTypeCode());
		aFinancialApprovalTypeDetailOTO.setFinancialApprovalTypeName(aFinancialApprovalTypeEO.getFinancialApprovalTypeName());
		aFinancialApprovalTypeDetailOTO.setFinancialApprovalTypeState(approvalTypeVersionEO.getFinancialApprovalTypeState());
		aFinancialApprovalTypeDetailOTO.setCarUtilizationType(aFinancialApprovalTypeEO.getCarUtilizationType());
		aFinancialApprovalTypeDetailOTO.setCreatedByUserName(resolveDisplayName(aFinancialApprovalTypeEO.getCreatedBy()));
		aFinancialApprovalTypeDetailOTO.setCreatedAt(aFinancialApprovalTypeEO.getCreatedAt());
		aFinancialApprovalTypeDetailOTO.setChangedByUserName(resolveDisplayName(aFinancialApprovalTypeEO.getChangedBy()));
		aFinancialApprovalTypeDetailOTO.setChangedAt(aFinancialApprovalTypeEO.getChangedAt());

		aFinancialApprovalTypeDetailOTO.setFinancialApprovalCustomerCategoryList(financialApprovalCustomerCategoryList);

		aFinancialApprovalTypeDetailOTO.setFinancialApprovalTypeNameFieldPermissionLevel(aFinancialApprovalTypeNameFieldPermissionLevel);
		aFinancialApprovalTypeDetailOTO.setCarUtilizationTypeFieldPermissionLevel(aFinancialApprovalTypeCarUtilizationFieldPermissionLevel);
		aFinancialApprovalTypeDetailOTO.setFinancialApprovalCustomerCategoryFieldPermissionLevel(
				aFinancialApprovalTypeCustomerCategoryFieldPermissionLevel);
		aFinancialApprovalTypeDetailOTO.setViewFinancialApprovalTypeNationalAuthorizationListPermissionLevel(
				aViewNationalAuthorizationListPermissionLevel);
		aFinancialApprovalTypeDetailOTO.setViewFinancialApprovalTypeInternationalAuthorizationListPermissionLevel(
				aViewInternationalAuthorizationListPermissionLevel);
		aFinancialApprovalTypeDetailOTO.setFinancialApprovalNationalTypeCreationPermissionLevel(
				aFinancialApprovalNationalTypeCreationPermissionLevel);
		aFinancialApprovalTypeDetailOTO.setFinancialApprovalTypeModificationPermissionLevel(aFinancialApprovalTypeModificationPermissionLevel);
		aFinancialApprovalTypeDetailOTO.setFinancialApprovalTypeDeletionPermissionLevel(
				aFinancialApprovalTypeDeletionPermissionLevel);

		aFinancialApprovalTypeDetailOTO.setChangeTimestamp(aFinancialApprovalTypeEO.getChangeTimestamp());

		return aFinancialApprovalTypeDetailOTO;
	}

	/**
	 * Fills {@link BCiFinancialApprovalTypeDetailOTO}
	 *
	 * @param aFinancialApprovalTypeDetailOTO OTO to fill
	 * @param aSourceFinancialApprovalTypeEO financial approval type
	 * @param aMarketEO market
	 * @param aTransactionEO transaction
	 * @param aFinancialApprovalTypeName type name
	 * @param aMarketFieldPermissionLevel market field permission level
	 * @param aMandantFieldPermissionLevel mandant field permission level
	 * @param aFinancialApprovalTypeNameFieldPermissionLevel field permission level
	 * @param aFinancialApprovalTypeCarUtilizationFieldPermissionLevel field permission level
	 * @param aFinancialApprovalTypeCustomerCategoryFieldPermissionLevel field permission level
	 * @param aViewNationalAuthorizationListPermissionLevel permission level
	 * @param aViewInternationalAuthorizationListPermissionLevel permission level
	 * @param aFinancialApprovalNationalTypeCreationPermissionLevel permission level
	 * @param aFinancialApprovalTypeModificationPermissionLevel permission level
	 * @param aFinancialApprovalTypeDeletionPermissionLevel financial approval type deletion permission level
	 * @return filled OTO
	 */
	public BCigdFinancialApprovalTypeDetailOTO fillFinancialApprovalTypeDetailOTOForNew(
			BCigdFinancialApprovalTypeDetailOTO aFinancialApprovalTypeDetailOTO,
			BCcFinancialApprovalTypeEO aSourceFinancialApprovalTypeEO,
			BCcMarketEO aMarketEO,
			BCcTransactionEO aTransactionEO,
			String aFinancialApprovalTypeName,
			BCnPermissionLevel aMarketFieldPermissionLevel,
			BCnPermissionLevel aMandantFieldPermissionLevel,
			BCnPermissionLevel aFinancialApprovalTypeNameFieldPermissionLevel,
			BCnPermissionLevel aFinancialApprovalTypeCarUtilizationFieldPermissionLevel,
			BCnPermissionLevel aFinancialApprovalTypeCustomerCategoryFieldPermissionLevel,
			BCnPermissionLevel aViewNationalAuthorizationListPermissionLevel,
			BCnPermissionLevel aViewInternationalAuthorizationListPermissionLevel,
			BCnPermissionLevel aFinancialApprovalNationalTypeCreationPermissionLevel,
			BCnPermissionLevel aFinancialApprovalTypeModificationPermissionLevel,
			BCnPermissionLevel aFinancialApprovalTypeDeletionPermissionLevel) {

		fillMarketMandantContextAwareOTO(
				aFinancialApprovalTypeDetailOTO,
				aMarketEO,
				aSourceFinancialApprovalTypeEO != null ? aSourceFinancialApprovalTypeEO.getMandant() : null,
				aMarketFieldPermissionLevel,
				aMandantFieldPermissionLevel);

		List<BCiKeyValueOTO<BCcDataId, String>> financialApprovalCustomerCategoryList = aSourceFinancialApprovalTypeEO == null
				? Collections.emptyList()
				: aSourceFinancialApprovalTypeEO.getFinancialApprovalTypeCustomerCategoryCollection()
						.stream()
						.map(e -> fillFinancialApprovalCustomerCategoryKeyValueOTO(
								new BCcgdKeyValueOTO<>(),
								e.getFinancialApprovalCustomerCategory()))
						.collect(Collectors.toList());

		aFinancialApprovalTypeDetailOTO.setFinancialApprovalTypeId(null);
		aFinancialApprovalTypeDetailOTO.setTransactionId(aTransactionEO.getTransactionId());
		aFinancialApprovalTypeDetailOTO.setFinancialApprovalTypeCode(null);
		aFinancialApprovalTypeDetailOTO.setFinancialApprovalTypeName(aFinancialApprovalTypeName);
		aFinancialApprovalTypeDetailOTO.setFinancialApprovalTypeState(BCnFinancialApprovalTypeState.ACTIVE);
		aFinancialApprovalTypeDetailOTO.setCarUtilizationType(getValueOrNull(
				aSourceFinancialApprovalTypeEO,
				BCcFinancialApprovalTypeEO::getCarUtilizationType));
		aFinancialApprovalTypeDetailOTO.setCreatedByUserName(null);
		aFinancialApprovalTypeDetailOTO.setCreatedAt(null);
		aFinancialApprovalTypeDetailOTO.setChangedByUserName(null);
		aFinancialApprovalTypeDetailOTO.setChangedAt(null);
		aFinancialApprovalTypeDetailOTO.setFinancialApprovalCustomerCategoryList(financialApprovalCustomerCategoryList);

		aFinancialApprovalTypeDetailOTO.setFinancialApprovalTypeNameFieldPermissionLevel(aFinancialApprovalTypeNameFieldPermissionLevel);
		aFinancialApprovalTypeDetailOTO.setCarUtilizationTypeFieldPermissionLevel(aFinancialApprovalTypeCarUtilizationFieldPermissionLevel);
		aFinancialApprovalTypeDetailOTO.setFinancialApprovalCustomerCategoryFieldPermissionLevel(
				aFinancialApprovalTypeCustomerCategoryFieldPermissionLevel);
		aFinancialApprovalTypeDetailOTO.setViewFinancialApprovalTypeNationalAuthorizationListPermissionLevel(
				aViewNationalAuthorizationListPermissionLevel);
		aFinancialApprovalTypeDetailOTO.setViewFinancialApprovalTypeInternationalAuthorizationListPermissionLevel(
				aViewInternationalAuthorizationListPermissionLevel);
		aFinancialApprovalTypeDetailOTO.setFinancialApprovalNationalTypeCreationPermissionLevel(
				aFinancialApprovalNationalTypeCreationPermissionLevel);
		aFinancialApprovalTypeDetailOTO.setFinancialApprovalTypeModificationPermissionLevel(aFinancialApprovalTypeModificationPermissionLevel);
		aFinancialApprovalTypeDetailOTO.setFinancialApprovalTypeDeletionPermissionLevel(
				aFinancialApprovalTypeDeletionPermissionLevel);

		aFinancialApprovalTypeDetailOTO.setChangeTimestamp(null);

		return aFinancialApprovalTypeDetailOTO;
	}

	/**
	 * Fills {@link BCiKeyValueOTO}
	 *
	 * @param aFinancialApprovalCustomerCategoryKeyValueOTO TO to fill
	 * @param aFinancialApprovalCustomerCategoryEO financial approval customer category
	 * @return Filled TO
	 */
	public BCigdKeyValueOTO<BCcDataId, String> fillFinancialApprovalCustomerCategoryKeyValueOTO(
			BCigdKeyValueOTO<BCcDataId, String> aFinancialApprovalCustomerCategoryKeyValueOTO,
			BCcFinancialApprovalCustomerCategoryEO aFinancialApprovalCustomerCategoryEO) {

		BCcDataId financialApprovalCustomerCategoryId = aFinancialApprovalCustomerCategoryEO.getFinancialApprovalCustomerCategoryId();
		String customerCategoryName = aFinancialApprovalCustomerCategoryEO.getCustomerCategoryName();

		fillKeyValueOTO(aFinancialApprovalCustomerCategoryKeyValueOTO, financialApprovalCustomerCategoryId, customerCategoryName);

		return aFinancialApprovalCustomerCategoryKeyValueOTO;
	}

	/* Financial Approval Type Authorization */

	/**
	 * Fills {@link BCiFinancialApprovalTypeAuthorizationBrowseViewOTO}
	 *
	 * @param aFinancialApprovalTypeAuthorizationBrowseViewOTO TO to fill
	 * @param aFinancialApprovalTypeAuthorizationItemList item list
	 * @param aFinancialApprovalTypeAuthorizationItemCount item count
	 * @param aFinancialApprovalTypeAuthorizationCreationPermissionLevel permission
	 * @param aFinancialApprovalTypeAuthorizationListExportPermissionLevel permission
	 * @return filled TO
	 */
	public BCigdFinancialApprovalTypeAuthorizationBrowseViewOTO fillFinancialApprovalTypeAuthorizationBrowseViewOTO(
			BCcgdFinancialApprovalTypeAuthorizationBrowseViewOTO aFinancialApprovalTypeAuthorizationBrowseViewOTO,
			List<BCiFinancialApprovalTypeAuthorizationItemOTO> aFinancialApprovalTypeAuthorizationItemList,
			Long aFinancialApprovalTypeAuthorizationItemCount,
			BCnPermissionLevel aFinancialApprovalTypeAuthorizationCreationPermissionLevel,
			BCnPermissionLevel aFinancialApprovalTypeAuthorizationListExportPermissionLevel) {

		fillBaseDataList(
				aFinancialApprovalTypeAuthorizationBrowseViewOTO,
				aFinancialApprovalTypeAuthorizationItemList,
				aFinancialApprovalTypeAuthorizationItemCount);

		aFinancialApprovalTypeAuthorizationBrowseViewOTO.setFinancialApprovalTypeAuthorizationCreationPermissionLevel(
				aFinancialApprovalTypeAuthorizationCreationPermissionLevel);
		aFinancialApprovalTypeAuthorizationBrowseViewOTO.setFinancialApprovalTypeAuthorizationListExportPermissionLevel(
				aFinancialApprovalTypeAuthorizationListExportPermissionLevel);

		return aFinancialApprovalTypeAuthorizationBrowseViewOTO;
	}

	/**
	 * Fills {@link BCiFinancialApprovalTypeAuthorizationItemOTO}
	 *
	 * @param aFinancialApprovalTypeAuthorizationItemOTO TO to fill
	 * @param aFinancialApprovalTypeAuthorizationFlatItemOTO financial approval type authorization flat item OTO
	 * @param aFinancialApprovalTypeAuthorizationId financial approval type authorization ID
	 * @param aFinancialApprovalTypeAuthorizationModificationPermissionLevel financial approval type authorization modification permission level
	 * @param aFinancialApprovalTypeAuthorizationDeletionPermissionLevel financial approval type authorization deletion permission level
	 * @param aFinancialApprovalTypeAuthorizationUserListViewingPermissionLevel permission level
	 * @return filled TO
	 */
	public BCigdFinancialApprovalTypeAuthorizationItemOTO fillFinancialApprovalTypeAuthorizationItemOTO(
			BCigdFinancialApprovalTypeAuthorizationItemOTO aFinancialApprovalTypeAuthorizationItemOTO,
			BCiFinancialApprovalTypeAuthorizationFlatItemOTO aFinancialApprovalTypeAuthorizationFlatItemOTO,
			BCcDataId aFinancialApprovalTypeAuthorizationId,
			BCnPermissionLevel aFinancialApprovalTypeAuthorizationModificationPermissionLevel,
			BCnPermissionLevel aFinancialApprovalTypeAuthorizationDeletionPermissionLevel,
			BCnPermissionLevel aFinancialApprovalTypeAuthorizationUserListViewingPermissionLevel) {

		aFinancialApprovalTypeAuthorizationItemOTO.setFinancialApprovalTypeAuthorizationId(aFinancialApprovalTypeAuthorizationId);
		aFinancialApprovalTypeAuthorizationItemOTO.setAuthorizationGroupName(aFinancialApprovalTypeAuthorizationFlatItemOTO.getAuthorizationGroupName());
		aFinancialApprovalTypeAuthorizationItemOTO.setRanking(aFinancialApprovalTypeAuthorizationFlatItemOTO.getRanking());
		aFinancialApprovalTypeAuthorizationItemOTO.setAuthorizationLevel(aFinancialApprovalTypeAuthorizationFlatItemOTO.getAuthorizationLevel());
		aFinancialApprovalTypeAuthorizationItemOTO.setAuthorizationType(aFinancialApprovalTypeAuthorizationFlatItemOTO.getAuthorizationType());
		aFinancialApprovalTypeAuthorizationItemOTO.setIsBuyback(aFinancialApprovalTypeAuthorizationFlatItemOTO.getIsBuyback());
		aFinancialApprovalTypeAuthorizationItemOTO.setIsF2M(aFinancialApprovalTypeAuthorizationFlatItemOTO.getIsF2M());
		aFinancialApprovalTypeAuthorizationItemOTO.setIsMandatory(aFinancialApprovalTypeAuthorizationFlatItemOTO.getIsMandatory());
		aFinancialApprovalTypeAuthorizationItemOTO.setIsVolumeRestriction(aFinancialApprovalTypeAuthorizationFlatItemOTO.getIsVolumeRestriction());
		aFinancialApprovalTypeAuthorizationItemOTO.setIsMarginRestriction(aFinancialApprovalTypeAuthorizationFlatItemOTO.getIsMarginRestriction());
		aFinancialApprovalTypeAuthorizationItemOTO.setIncludedMarketCodes(aFinancialApprovalTypeAuthorizationFlatItemOTO.getIncludedMarketCodes());
		aFinancialApprovalTypeAuthorizationItemOTO.setExcludedMarketCodes(aFinancialApprovalTypeAuthorizationFlatItemOTO.getExcludedMarketCodes());

		aFinancialApprovalTypeAuthorizationItemOTO.setFinancialApprovalTypeAuthorizationModificationPermissionLevel(
				aFinancialApprovalTypeAuthorizationModificationPermissionLevel);
		aFinancialApprovalTypeAuthorizationItemOTO.setFinancialApprovalTypeAuthorizationDeletionPermissionLevel(
				aFinancialApprovalTypeAuthorizationDeletionPermissionLevel);
		aFinancialApprovalTypeAuthorizationItemOTO.setFinancialApprovalTypeAuthorizationUserListViewingPermissionLevel(
				aFinancialApprovalTypeAuthorizationUserListViewingPermissionLevel);

		return aFinancialApprovalTypeAuthorizationItemOTO;
	}

	/**
	 * Fills {@link BCiFinancialApprovalAuthorizationRuleDetailOTO}
	 *
	 * @param aFinancialApprovalTypeAuthorizationDetailOTO TO to fill
	 * @param aFinancialApprovalTypeAuthorizationEO authorization EO
	 * @param aGlobalRestrictionSupported global restriction supported
	 * @param aMandatoryFieldPermissionLevel field permission
	 * @param aMarketRestrictionFieldPermissionLevel field permission
	 * @param aRestrictionFieldPermissionLevel field permission
	 * @param aFinancialApprovalTypeAuthorizationModificationPermissionLevel field permission
	 * @param aFinancialApprovalTypeAuthorizationDeletionPermissionLevel field permission
	 * @return filled TO
	 */
	public BCigdFinancialApprovalTypeAuthorizationDetailOTO fillFinancialApprovalTypeAuthorizationDetailOTO(
			BCigdFinancialApprovalTypeAuthorizationDetailOTO aFinancialApprovalTypeAuthorizationDetailOTO,
			BCcFinancialApprovalTypeAuthorizationEO aFinancialApprovalTypeAuthorizationEO,
			boolean aGlobalRestrictionSupported,
			BCnPermissionLevel aMandatoryFieldPermissionLevel,
			BCnPermissionLevel aMarketRestrictionFieldPermissionLevel,
			BCnPermissionLevel aRestrictionFieldPermissionLevel,
			BCnPermissionLevel aFinancialApprovalTypeAuthorizationModificationPermissionLevel,
			BCnPermissionLevel aFinancialApprovalTypeAuthorizationDeletionPermissionLevel) {

		fillFinancialApprovalTypeAuthorizationDetailOTO(
				aFinancialApprovalTypeAuthorizationDetailOTO,
				aFinancialApprovalTypeAuthorizationEO.getFinancialApprovalTypeAuthorizationId(),
				aFinancialApprovalTypeAuthorizationEO.getChangeTimestamp(),
				aFinancialApprovalTypeAuthorizationEO.getRanking(),
				aFinancialApprovalTypeAuthorizationEO.getAuthorizationType(),
				aFinancialApprovalTypeAuthorizationEO.getAuthorizationLevel(),
				aFinancialApprovalTypeAuthorizationEO.isBuyback(),
				aFinancialApprovalTypeAuthorizationEO.isF2m(),
				aFinancialApprovalTypeAuthorizationEO.isMandatory(),
				aGlobalRestrictionSupported,
				aFinancialApprovalTypeAuthorizationEO.getFinancialApprovalAuthorizationGroup(),
				aFinancialApprovalTypeAuthorizationEO.getFinancialApprovalTypeAuthorizationMarketRestrictionCollection(),
				aFinancialApprovalTypeAuthorizationEO.getFinancialApprovalTypeAuthorizationRestrictionCollection(),
				aMandatoryFieldPermissionLevel,
				aMarketRestrictionFieldPermissionLevel,
				aRestrictionFieldPermissionLevel,
				aFinancialApprovalTypeAuthorizationModificationPermissionLevel,
				aFinancialApprovalTypeAuthorizationDeletionPermissionLevel);
		return aFinancialApprovalTypeAuthorizationDetailOTO;
	}

	/**
	 * Fills {@link BCiFinancialApprovalAuthorizationRuleDetailOTO}
	 *
	 * @param aFinancialApprovalTypeAuthorizationDetailOTO TO to fill
	 * @param aAuthorizationLevel authorization level
	 * @param aGlobalRestrictionSupported global volume restriction supported
	 * @param aMandatoryFieldPermissionLevel field permission
	 * @param aMarketRestrictionFieldPermissionLevel field permission
	 * @param aRestrictionFieldPermissionLevel field permission
	 * @param aFinancialApprovalTypeAuthorizationModificationPermissionLevel field permission
	 * @param aFinancialApprovalTypeAuthorizationDeletionPermissionLevel field permission
	 * @return filled TO
	 */
	public BCigdFinancialApprovalTypeAuthorizationDetailOTO fillFinancialApprovalTypeAuthorizationDetailOTOForNew(
			BCigdFinancialApprovalTypeAuthorizationDetailOTO aFinancialApprovalTypeAuthorizationDetailOTO,
			BCnFinancialApprovalAuthorizationLevel aAuthorizationLevel,
			boolean aGlobalRestrictionSupported,
			BCnPermissionLevel aMandatoryFieldPermissionLevel,
			BCnPermissionLevel aMarketRestrictionFieldPermissionLevel,
			BCnPermissionLevel aRestrictionFieldPermissionLevel,
			BCnPermissionLevel aFinancialApprovalTypeAuthorizationModificationPermissionLevel,
			BCnPermissionLevel aFinancialApprovalTypeAuthorizationDeletionPermissionLevel) {

		fillFinancialApprovalTypeAuthorizationDetailOTO(
				aFinancialApprovalTypeAuthorizationDetailOTO,
				null,
				null,
				null,
				null,
				aAuthorizationLevel,
				false,
				false,
				false,
				aGlobalRestrictionSupported,
				null,
				Collections.emptyList(),
				Collections.emptyList(),
				aMandatoryFieldPermissionLevel,
				aMarketRestrictionFieldPermissionLevel,
				aRestrictionFieldPermissionLevel,
				aFinancialApprovalTypeAuthorizationModificationPermissionLevel,
				aFinancialApprovalTypeAuthorizationDeletionPermissionLevel);
		return aFinancialApprovalTypeAuthorizationDetailOTO;
	}

	/**
	 * Fills {@link BCiFinancialApprovalAuthorizationRuleDetailOTO}
	 *
	 * @param aFinancialApprovalTypeAuthorizationDetailOTO TO to fill
	 * @param aFinancialApprovalTypeAuthorizationId id
	 * @param aFinancialApprovalTypeAuthorizationTransactionEO authorization EO
	 * @param aGlobalRestrictionSupported global volume restriction supported
	 * @param aMandatoryFieldPermissionLevel field permission
	 * @param aMarketRestrictionFieldPermissionLevel field permission
	 * @param aRestrictionFieldPermissionLevel field permission
	 * @param aFinancialApprovalTypeAuthorizationModificationPermissionLevel field permission
	 * @param aFinancialApprovalTypeAuthorizationDeletionPermissionLevel field permission
	 * @return filled TO
	 */
	public BCigdFinancialApprovalTypeAuthorizationDetailOTO fillFinancialApprovalTypeAuthorizationDetailOTO(
			BCigdFinancialApprovalTypeAuthorizationDetailOTO aFinancialApprovalTypeAuthorizationDetailOTO,
			BCcDataId aFinancialApprovalTypeAuthorizationId,
			BCcFinancialApprovalTypeAuthorizationTransactionEO aFinancialApprovalTypeAuthorizationTransactionEO,
			boolean aGlobalRestrictionSupported,
			BCnPermissionLevel aMandatoryFieldPermissionLevel,
			BCnPermissionLevel aMarketRestrictionFieldPermissionLevel,
			BCnPermissionLevel aRestrictionFieldPermissionLevel,
			BCnPermissionLevel aFinancialApprovalTypeAuthorizationModificationPermissionLevel,
			BCnPermissionLevel aFinancialApprovalTypeAuthorizationDeletionPermissionLevel) {

		fillFinancialApprovalTypeAuthorizationDetailOTO(
				aFinancialApprovalTypeAuthorizationDetailOTO,
				aFinancialApprovalTypeAuthorizationId,
				aFinancialApprovalTypeAuthorizationTransactionEO.getOriginalChangeTimestamp(),
				aFinancialApprovalTypeAuthorizationTransactionEO.getRanking(),
				aFinancialApprovalTypeAuthorizationTransactionEO.getAuthorizationType(),
				aFinancialApprovalTypeAuthorizationTransactionEO.getAuthorizationLevel(),
				Boolean.TRUE.equals(aFinancialApprovalTypeAuthorizationTransactionEO.getBuyback()),
				Boolean.TRUE.equals(aFinancialApprovalTypeAuthorizationTransactionEO.getF2m()),
				Boolean.TRUE.equals(aFinancialApprovalTypeAuthorizationTransactionEO.getMandatory()),
				aGlobalRestrictionSupported,
				aFinancialApprovalTypeAuthorizationTransactionEO.getFinancialApprovalAuthorizationGroup(),
				aFinancialApprovalTypeAuthorizationTransactionEO.getFinancialApprovalTypeAuthorizationMarketRestrictionCollection(),
				aFinancialApprovalTypeAuthorizationTransactionEO.getFinancialApprovalTypeAuthorizationRestrictionCollection(),
				aMandatoryFieldPermissionLevel,
				aMarketRestrictionFieldPermissionLevel,
				aRestrictionFieldPermissionLevel,
				aFinancialApprovalTypeAuthorizationModificationPermissionLevel,
				aFinancialApprovalTypeAuthorizationDeletionPermissionLevel);
		return aFinancialApprovalTypeAuthorizationDetailOTO;
	}

	/**
	 * Fills {@link BCiFinancialApprovalAuthorizationRuleDetailOTO}
	 *
	 * @param aFinancialApprovalTypeAuthorizationDetailOTO TO to fill
	 * @param aFinancialApprovalTypeAuthorizationId financial approval type authorization id
	 * @param aChangeTimestamp change timestamp
	 * @param aRanking ranking
	 * @param aAuthorizationType authorization type
	 * @param aAuthorizationLevel authorization level
	 * @param aIsBuyback is buyback
	 * @param aIsFm2 is f2m flag
	 * @param aIsMandatory is mandatory flag
	 * @param aGlobalRestrictionSupported volume restriction supported
	 * @param aFinancialApprovalAuthorizationGroupEO authorization group
	 * @param aFinancialApprovalTypeAuthorizationMarketRestrictionCollection restrictions
	 * @param aFinancialApprovalTypeAuthorizationRestrictionCollection restrictions
	 * @param aMandatoryFieldPermissionLevel field permission
	 * @param aMarketRestrictionFieldPermissionLevel field permission
	 * @param aRestrictionFieldPermissionLevel field permission
	 * @param aFinancialApprovalTypeAuthorizationModificationPermissionLevel field permission
	 * @param aFinancialApprovalTypeAuthorizationDeletionPermissionLevel field permission
	 * @return Filled TO
	 */
	private BCigdFinancialApprovalTypeAuthorizationDetailOTO fillFinancialApprovalTypeAuthorizationDetailOTO(
			BCigdFinancialApprovalTypeAuthorizationDetailOTO aFinancialApprovalTypeAuthorizationDetailOTO,
			BCcDataId aFinancialApprovalTypeAuthorizationId,
			Long aChangeTimestamp,
			Integer aRanking,
			BCnFinancialApprovalAuthorizationType aAuthorizationType,
			BCnFinancialApprovalAuthorizationLevel aAuthorizationLevel,
			boolean aIsBuyback,
			boolean aIsFm2,
			boolean aIsMandatory,
			boolean aGlobalRestrictionSupported,
			BCcFinancialApprovalAuthorizationGroupEO aFinancialApprovalAuthorizationGroupEO,
			Collection<BCcFinancialApprovalTypeAuthorizationMarketRestrictionEO> aFinancialApprovalTypeAuthorizationMarketRestrictionCollection,
			Collection<BCcFinancialApprovalTypeAuthorizationRestrictionEO> aFinancialApprovalTypeAuthorizationRestrictionCollection,
			BCnPermissionLevel aMandatoryFieldPermissionLevel,
			BCnPermissionLevel aMarketRestrictionFieldPermissionLevel,
			BCnPermissionLevel aRestrictionFieldPermissionLevel,
			BCnPermissionLevel aFinancialApprovalTypeAuthorizationModificationPermissionLevel,
			BCnPermissionLevel aFinancialApprovalTypeAuthorizationDeletionPermissionLevel) {

		BCigdKeyValueOTO<BCcDataId, String> financialApprovalAuthorizationGroupKeyValueOTO =
				aFinancialApprovalAuthorizationGroupEO != null ? fillKeyValueOTO(
						new BCcgdKeyValueOTO<>(),
						aFinancialApprovalAuthorizationGroupEO.getFinancialApprovalAuthorizationGroupId(),
						aFinancialApprovalAuthorizationGroupEO.getAuthorizationGroupName()) : null;

		BCnFinancialApprovalTypeAuthorizationMarketRestrictionType marketRestrictionType = BCnFinancialApprovalTypeAuthorizationMarketRestrictionType.IGNORE;
		List<BCiKeyValueOTO<BCcDataId, String>> marketRestrictionList = new ArrayList<>();
		if (!aFinancialApprovalTypeAuthorizationMarketRestrictionCollection.isEmpty()) {
			for (BCcFinancialApprovalTypeAuthorizationMarketRestrictionEO financialApprovalTypeAuthorizationMarketRestrictionEO : aFinancialApprovalTypeAuthorizationMarketRestrictionCollection) {
				marketRestrictionType = financialApprovalTypeAuthorizationMarketRestrictionEO.isIncluded()
						? BCnFinancialApprovalTypeAuthorizationMarketRestrictionType.INCLUDE
						: BCnFinancialApprovalTypeAuthorizationMarketRestrictionType.EXCLUDE;

				BCcMarketEO marketEO = financialApprovalTypeAuthorizationMarketRestrictionEO.getMarket();
				marketRestrictionList.add(fillKeyValueOTO(
						new BCcgdKeyValueOTO<>(),
						marketEO.getMarketId(),
						marketEO.getMarketName()));
			}
		}
		else if (BCnPermissionLevel.HIDDEN.equals(aMarketRestrictionFieldPermissionLevel)) {
			marketRestrictionType = null;
		}

		List<BCiFinancialApprovalTypeAuthorizationRestrictionItemOTO> restrictionList = aFinancialApprovalTypeAuthorizationRestrictionCollection.stream()
				.map(e -> fillFinancialApprovalTypeAuthorizationRestrictionItemOTO(
						new BCcgdFinancialApprovalTypeAuthorizationRestrictionItemOTO(),
						e.getMarket(),
						e.getVolumeThreshold(),
						e.getMarginThreshold()))
				.sorted(Comparator.comparing(
						BCiFinancialApprovalTypeAuthorizationRestrictionItemOTO::getMarketName,
						Comparator.nullsFirst(Comparator.naturalOrder())))
				.collect(Collectors.toList());

		if (aGlobalRestrictionSupported && (restrictionList.isEmpty() || restrictionList.get(0).getMarketId() != null)) {
			restrictionList.add(
					0,
					fillFinancialApprovalTypeAuthorizationRestrictionItemOTO(
							new BCcgdFinancialApprovalTypeAuthorizationRestrictionItemOTO(),
							null,
							null,
							null));
		}

		aFinancialApprovalTypeAuthorizationDetailOTO.setFinancialApprovalTypeAuthorizationId(aFinancialApprovalTypeAuthorizationId);
		aFinancialApprovalTypeAuthorizationDetailOTO.setChangeTimestamp(aChangeTimestamp);
		aFinancialApprovalTypeAuthorizationDetailOTO.setAuthorizationGroup(financialApprovalAuthorizationGroupKeyValueOTO);
		aFinancialApprovalTypeAuthorizationDetailOTO.setRanking(aRanking);
		aFinancialApprovalTypeAuthorizationDetailOTO.setAuthorizationLevel(aAuthorizationLevel);
		aFinancialApprovalTypeAuthorizationDetailOTO.setAuthorizationType(aAuthorizationType);
		aFinancialApprovalTypeAuthorizationDetailOTO.setBuyback(aIsBuyback);
		aFinancialApprovalTypeAuthorizationDetailOTO.setF2m(aIsFm2);
		aFinancialApprovalTypeAuthorizationDetailOTO.setMandatory(aIsMandatory);

		aFinancialApprovalTypeAuthorizationDetailOTO.setMarketRestrictionType(marketRestrictionType);
		aFinancialApprovalTypeAuthorizationDetailOTO.setMarketRestrictionList(marketRestrictionList);
		aFinancialApprovalTypeAuthorizationDetailOTO.setRestrictionList(restrictionList);

		aFinancialApprovalTypeAuthorizationDetailOTO.setMandatoryFieldPermissionLevel(aMandatoryFieldPermissionLevel);
		aFinancialApprovalTypeAuthorizationDetailOTO.setMarketRestrictionFieldPermissionLevel(aMarketRestrictionFieldPermissionLevel);
		aFinancialApprovalTypeAuthorizationDetailOTO.setRestrictionFieldPermissionLevel(aRestrictionFieldPermissionLevel);

		aFinancialApprovalTypeAuthorizationDetailOTO.setFinancialApprovalTypeAuthorizationModificationPermissionLevel(
				aFinancialApprovalTypeAuthorizationModificationPermissionLevel);
		aFinancialApprovalTypeAuthorizationDetailOTO.setFinancialApprovalTypeAuthorizationDeletionPermissionLevel(
				aFinancialApprovalTypeAuthorizationDeletionPermissionLevel);

		return aFinancialApprovalTypeAuthorizationDetailOTO;
	}

	/**
	 * Fills {@link BCigdFinancialApprovalTypeAuthorizationRestrictionItemOTO}
	 *
	 * @param aFinancialApprovalTypeAuthorizationVolumeRestrictionItemOTO TO to fill
	 * @param aMarketEO market EO
	 * @param aVolumeThreshold volume threshold
	 * @param aMarginThreshold margin threshold
	 * @return filled TO
	 */
	public BCigdFinancialApprovalTypeAuthorizationRestrictionItemOTO fillFinancialApprovalTypeAuthorizationRestrictionItemOTO(
			BCigdFinancialApprovalTypeAuthorizationRestrictionItemOTO aFinancialApprovalTypeAuthorizationVolumeRestrictionItemOTO,
			BCcMarketEO aMarketEO,
			Integer aVolumeThreshold,
			BigDecimal aMarginThreshold) {

		aFinancialApprovalTypeAuthorizationVolumeRestrictionItemOTO.setMarketId(getValueOrNull(aMarketEO, BCcMarketEO::getMarketId));
		aFinancialApprovalTypeAuthorizationVolumeRestrictionItemOTO.setMarketName(getValueOrDefault(aMarketEO, BCcMarketEO::getMarketName,
				BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_FINANCIALAPROVALTYPE_GLOBALVOLUMERESTRICTION)));
		aFinancialApprovalTypeAuthorizationVolumeRestrictionItemOTO.setVolumeThreshold(aVolumeThreshold);
		aFinancialApprovalTypeAuthorizationVolumeRestrictionItemOTO.setMarginThreshold(aMarginThreshold);

		return aFinancialApprovalTypeAuthorizationVolumeRestrictionItemOTO;
	}

	/**
	 * Fills {@link BCiFinancialApprovalTypeAuthorizationModificationResultOTO}
	 *
	 * @param aFinancialApprovalTypeAuthorizationModificationResultOTO TO to fill
	 * @param aFinancialApprovalTypeAuthorizationItemOTO item OTO
	 * @return filled TO
	 */
	public BCigdFinancialApprovalTypeAuthorizationModificationResultOTO fillFinancialApprovalTypeAuthorizationModificationResultOTO(
			BCigdFinancialApprovalTypeAuthorizationModificationResultOTO aFinancialApprovalTypeAuthorizationModificationResultOTO,
			BCiFinancialApprovalTypeAuthorizationItemOTO aFinancialApprovalTypeAuthorizationItemOTO) {
		aFinancialApprovalTypeAuthorizationModificationResultOTO.setCurrentFinancialApprovalTypeAuthorizationItem(
				aFinancialApprovalTypeAuthorizationItemOTO);
		return aFinancialApprovalTypeAuthorizationModificationResultOTO;
	}

	/**
	 * Fills {@link BCiFinancialApprovalTypeAuthorizationUserBrowseViewOTO}
	 *
	 * @param aFinancialApprovalTypeAuthorizationUserBrowseViewOTO TO to fill
	 * @param aFinancialApprovalTypeAuthorizationUserItemList item list
	 * @param aFinancialApprovalTypeAuthorizationUserItemCount item count
	 * @param aAuthorizationGroupName authorization group name
	 * @return filled TO
	 */
	public BCigdFinancialApprovalTypeAuthorizationUserBrowseViewOTO fillFinancialApprovalTypeAuthorizationUserBrowseViewOTO(
			BCigdFinancialApprovalTypeAuthorizationUserBrowseViewOTO aFinancialApprovalTypeAuthorizationUserBrowseViewOTO,
			List<BCiFinancialApprovalTypeAuthorizationUserItemOTO> aFinancialApprovalTypeAuthorizationUserItemList,
			Long aFinancialApprovalTypeAuthorizationUserItemCount,
			String aAuthorizationGroupName) {

		fillBaseDataList(
				aFinancialApprovalTypeAuthorizationUserBrowseViewOTO,
				aFinancialApprovalTypeAuthorizationUserItemList,
				aFinancialApprovalTypeAuthorizationUserItemCount);

		aFinancialApprovalTypeAuthorizationUserBrowseViewOTO.setAuthorizationGroupName(aAuthorizationGroupName);

		return aFinancialApprovalTypeAuthorizationUserBrowseViewOTO;
	}
}