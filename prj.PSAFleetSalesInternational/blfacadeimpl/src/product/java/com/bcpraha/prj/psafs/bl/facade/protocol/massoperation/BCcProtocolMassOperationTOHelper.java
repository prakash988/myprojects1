package com.bcpraha.prj.psafs.bl.facade.protocol.massoperation;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.BCiMessageOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolDealerAccessType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolMassModificationCarModelDiscountBasisType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolMassModificationCarModelUpdateRule;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolMassOperationType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolState;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.to.protocol.massoperation.BCiAvailableProtocolMassModificationProtocolFlatItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.massoperation.BCiProtocolCreationDescriptorItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.massoperation.BCiProtocolMassModificationCarModelFlatItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.massoperation.BCiProtocolMassOperationItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.massoperation.BCiProtocolModificationDescriptorCarModelItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.massoperation.BCiProtocolModificationDescriptorItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.massoperation.BCiProtocolOperationDescriptorItemOTO;
import com.bcpraha.prj.psafs.bl.core.protocol.BCiProtocolCoreService;
import com.bcpraha.prj.psafs.bl.facade.protocol.common.BCcProtocolCommonTOHelper;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiSkippableMessageOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCcgdProtocolMassModificationCarModelBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCcgdProtocolMassModificationCarModelDiscountBasisTypeCellValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCcgdProtocolMassModificationCarModelDiscountCellValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCcgdProtocolMassModificationCarModelItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCcgdProtocolMassModificationCarModelModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCcgdProtocolMassModificationCarModelUpdateRuleCellValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCcgdProtocolMassModificationLeaserKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiAvailableProtocolMassModificationProtocolItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiAvailableProtocolMassModificationTypeOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolCreationDescriptorBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolCreationImportItemITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassCreationForCustomerCreationDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassCreationForCustomerDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassCreationForCustomerDefinitionDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassCreationForCustomerDefinitionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassCreationForCustomerDefinitionValidationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassCreationForCustomerMandantItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassCreationImportDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassCreationImportReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassModificationAddLeasersDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassModificationCarModelBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassModificationCarModelDiscountBasisTypeCellValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassModificationCarModelDiscountCellValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassModificationCarModelItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassModificationCarModelModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassModificationCarModelUpdateRuleCellValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassModificationCreationDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassModificationInternalCommentDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassModificationLeaserKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassModificationProtocolUpdateDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassModificationProtocolValidityUpdateDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassOperationActionPermissionsOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassOperationBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassOperationDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassOperationExecutionDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassOperationExecutionResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassOperationModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassOperationProcessInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolModificationDescriptorBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolModificationDescriptorCarModelBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolOperationDescriptorBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCigdAvailableProtocolMassModificationProtocolBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCigdAvailableProtocolMassModificationProtocolItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCigdAvailableProtocolMassModificationTypeOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCigdProtocolCommonDescriptorBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCigdProtocolCreationDescriptorBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCigdProtocolCreationImportItemITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCigdProtocolMassCreationForCustomerCreationDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCigdProtocolMassCreationForCustomerDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCigdProtocolMassCreationForCustomerDefinitionDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCigdProtocolMassCreationForCustomerDefinitionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCigdProtocolMassCreationForCustomerDefinitionValidationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCigdProtocolMassCreationForCustomerMandantItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCigdProtocolMassCreationImportDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCigdProtocolMassCreationImportReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCigdProtocolMassModificationAddLeasersDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCigdProtocolMassModificationCarModelDiscountReferenceDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCigdProtocolMassModificationCreationDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCigdProtocolMassModificationInternalCommentDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCigdProtocolMassModificationLeaserKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCigdProtocolMassModificationProtocolUpdateDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCigdProtocolMassModificationProtocolValidityUpdateDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCigdProtocolMassOperationActionPermissionsOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCigdProtocolMassOperationBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCigdProtocolMassOperationDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCigdProtocolMassOperationExecutionDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCigdProtocolMassOperationExecutionResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCigdProtocolMassOperationModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCigdProtocolMassOperationProcessInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCigdProtocolModificationDescriptorBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCigdProtocolModificationDescriptorCarModelBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCigdProtocolOperationDescriptorBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCnProtocolMassModificationProtocolInvalidReason;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCnProtocolMassOperationExecutionMode;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcCustomerProtocolMassCreationEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolAddLeaserMassModificationEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolMassModificationCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolMassOperationEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolModificationDescriptorEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolUpdateMassModificationEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolValidityUpdateMassModificationEO;

/**
 * <p>
 * Title: {@link BCcProtocolMassOperationTOHelper}
 * </p>
 * <p>
 * Description: Protocol mass operation TO helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 13.06.2023 11:26
 */
@Service
public class BCcProtocolMassOperationTOHelper extends BCcProtocolCommonTOHelper {

	/**
	 * Fills {@link BCiProtocolMassOperationBrowseViewOTO}
	 *
	 * @param aProtocolMassOperationBrowseViewOTO TO to fill
	 * @param aProtocolOperationDescriptorItemList protocol operation descriptor item list
	 * @param aProtocolMassOperationItemCount protocol mass operation item count
	 * @param aProtocolOperationDescriptorListViewingPermissionLevel permission
	 * @param aProtocolMassOperationListExportPermissionLevel protocol mass operation list export permission level
	 * @param aProtocolMassModificationCreationPermissionLevel the permssion level
	 * @return filled TO
	 */
	public BCigdProtocolMassOperationBrowseViewOTO fillProtocolMassOperationBrowseViewOTO(
			BCigdProtocolMassOperationBrowseViewOTO aProtocolMassOperationBrowseViewOTO,
			List<BCiProtocolMassOperationItemOTO> aProtocolOperationDescriptorItemList,
			Long aProtocolMassOperationItemCount,
			BCnPermissionLevel aProtocolOperationDescriptorListViewingPermissionLevel,
			BCnPermissionLevel aProtocolMassOperationListExportPermissionLevel,
			BCnPermissionLevel aProtocolMassModificationCreationPermissionLevel) {

		fillBaseDataList(aProtocolMassOperationBrowseViewOTO, aProtocolOperationDescriptorItemList, aProtocolMassOperationItemCount);

		aProtocolMassOperationBrowseViewOTO.setViewProtocolOperationDescriptorListPermissionLevel(
				aProtocolOperationDescriptorListViewingPermissionLevel);
		aProtocolMassOperationBrowseViewOTO.setProtocolMassOperationListExportPermissionLevel(aProtocolMassOperationListExportPermissionLevel);
		aProtocolMassOperationBrowseViewOTO.setProtocolMassModificationCreationPermissionLevel(aProtocolMassModificationCreationPermissionLevel);

		return aProtocolMassOperationBrowseViewOTO;
	}

	/**
	 * Fills {@link BCiProtocolCreationDescriptorBrowseViewOTO}
	 *
	 * @param aProtocolCreationDescriptorBrowseViewOTO TO to fill
	 * @param aProtocolCreationDescriptorItemList protocol creation descriptor item list
	 * @param aProtocolCreationDescriptorItemCount protocol creation descriptor item count
	 * @param aProtocolMassOperationEO protocol mass operation EO
	 * @param aProtocolMassOperationProcessInfoOTO process info
	 * @param aProtocolMassOperationActionPermissionsOTO action permissions
	 * @param aProtocolCreationDescriptorListExportPermissionLevel
	 * @return filled TO
	 */
	public BCigdProtocolCreationDescriptorBrowseViewOTO fillProtocolCreationDescriptorBrowseViewOTO(
			BCigdProtocolCreationDescriptorBrowseViewOTO aProtocolCreationDescriptorBrowseViewOTO,
			List<BCiProtocolCreationDescriptorItemOTO> aProtocolCreationDescriptorItemList,
			Long aProtocolCreationDescriptorItemCount,
			BCcProtocolMassOperationEO aProtocolMassOperationEO,
			BCiProtocolMassOperationProcessInfoOTO aProtocolMassOperationProcessInfoOTO,
			BCiProtocolMassOperationActionPermissionsOTO aProtocolMassOperationActionPermissionsOTO,
			BCnPermissionLevel aProtocolCreationDescriptorListExportPermissionLevel) {

		BCcDataId documentId = null;
		BCcDataId protocolMassOperationId = null;
		Long changeTimeStamp = null;

		if (aProtocolMassOperationEO != null) {
			if (aProtocolMassOperationEO.getDocument() != null) {
				documentId = aProtocolMassOperationEO.getDocument().getDocumentId();
			}
			changeTimeStamp = aProtocolMassOperationEO.getChangeTimestamp();
			protocolMassOperationId = aProtocolMassOperationEO.getProtocolMassOperationId();
		}

		fillProtocolCommonDescriptorBrowseViewOTO(
				aProtocolCreationDescriptorBrowseViewOTO,
				aProtocolCreationDescriptorItemList,
				aProtocolCreationDescriptorItemCount,
				aProtocolMassOperationProcessInfoOTO,
				aProtocolMassOperationActionPermissionsOTO,
				BCnPermissionLevel.ENABLED);

		aProtocolCreationDescriptorBrowseViewOTO.setProtocolMassOperationId(protocolMassOperationId);
		aProtocolCreationDescriptorBrowseViewOTO.setProtocolMassOperationDocumentId(documentId);
		aProtocolCreationDescriptorBrowseViewOTO.setChangeTimestamp(changeTimeStamp);

		return aProtocolCreationDescriptorBrowseViewOTO;
	}

	private <T extends BCigdProtocolCommonDescriptorBrowseViewOTO<S>, S extends BCiOutputDataObject> T fillProtocolCommonDescriptorBrowseViewOTO(
			T aProtocolCommonDescriptorBrowseViewOTO,
			List<S> aData,
			Long aTotalCount,
			BCiProtocolMassOperationProcessInfoOTO aProtocolMassOperationProcessInfoOTO,
			BCiProtocolMassOperationActionPermissionsOTO aProtocolMassOperationActionPermissionsOTO,
			BCnPermissionLevel aProtocolDescriptorListExportPermissionLevel) {

		fillBaseDataList(
				aProtocolCommonDescriptorBrowseViewOTO,
				aData,
				aTotalCount);
		aProtocolCommonDescriptorBrowseViewOTO.setProcessInfo(aProtocolMassOperationProcessInfoOTO);
		aProtocolCommonDescriptorBrowseViewOTO.setActionPermissions(aProtocolMassOperationActionPermissionsOTO);
		aProtocolCommonDescriptorBrowseViewOTO.setProtocolDescriptorListExportPermissionLevel(aProtocolDescriptorListExportPermissionLevel);

		return aProtocolCommonDescriptorBrowseViewOTO;
	}

	/**
	 * Fills {@link BCiProtocolMassOperationProcessInfoOTO}
	 *
	 * @param aProtocolMassOperationProcessInfoOTO TO to fill
	 * @param aProtocolMassOperationProcessInfo protocol mass operation process info
	 * @return filled TO
	 */
	public BCigdProtocolMassOperationProcessInfoOTO fillProtocolMassOperationProcessInfoOTO(
			BCigdProtocolMassOperationProcessInfoOTO aProtocolMassOperationProcessInfoOTO,
			BCiProtocolCoreService.BCiProtocolMassOperationProcessInfo aProtocolMassOperationProcessInfo) {

		getValueOrNull(aProtocolMassOperationProcessInfo, BCiProtocolCoreService.BCiProtocolMassOperationProcessInfo::getProcessType);
		aProtocolMassOperationProcessInfoOTO.setProcessType(getValueOrNull(
				aProtocolMassOperationProcessInfo,
				BCiProtocolCoreService.BCiProtocolMassOperationProcessInfo::getProcessType));
		aProtocolMassOperationProcessInfoOTO.setInProcessDescriptorCount(getValueOrNull(
				aProtocolMassOperationProcessInfo,
				BCiProtocolCoreService.BCiProtocolMassOperationProcessInfo::getInProcessDescriptorCount));
		aProtocolMassOperationProcessInfoOTO.setTotalDescriptorCount(getValueOrNull(
				aProtocolMassOperationProcessInfo,
				BCiProtocolCoreService.BCiProtocolMassOperationProcessInfo::getTotalDescriptorCount));

		return aProtocolMassOperationProcessInfoOTO;
	}

	/**
	 * Fills {@link BCiProtocolMassCreationImportReportDataOTO}
	 *
	 * @param aProtocolMassCreationImportReportDataOTO TO to fill
	 * @param aProtocolBaseConditionEO protocol base condition
	 * @param aIsProtocolAccountingFieldsSupported is protocol accounting fields supported
	 * @param aDealerAccessTypeList dealer access type
	 * @param aDefaultProtocolValidSince default valid since
	 * @param aDefaultProtocolValidUntil default valid until
	 * @return filled TO
	 */
	public BCigdProtocolMassCreationImportReportDataOTO fillProtocolMassCreationImportReportDataOTO(
			BCigdProtocolMassCreationImportReportDataOTO aProtocolMassCreationImportReportDataOTO,
			BCcProtocolBaseConditionEO aProtocolBaseConditionEO,
			boolean aIsProtocolAccountingFieldsSupported,
			List<BCnProtocolDealerAccessType> aDealerAccessTypeList, Date aDefaultProtocolValidSince, Date aDefaultProtocolValidUntil) {

		List<String> promoCodeList = aProtocolBaseConditionEO.getProtocolBaseConditionPromoCodeCollection().stream()
				.map(protocolBaseConditionPromoCode -> protocolBaseConditionPromoCode.getPromoCode().getPromoCode())
				.collect(Collectors.toList());

		aProtocolMassCreationImportReportDataOTO.setProtocolBaseConditionId(aProtocolBaseConditionEO.getProtocolBaseConditionId());
		aProtocolMassCreationImportReportDataOTO.setProtocolBaseConditionCode(aProtocolBaseConditionEO.getProtocolBaseConditionCode());
		aProtocolMassCreationImportReportDataOTO.setProtocolBaseConditionName(aProtocolBaseConditionEO.getProtocolBaseConditionName());
		aProtocolMassCreationImportReportDataOTO.setMarketName(aProtocolBaseConditionEO.getMarket().getMarketName());
		aProtocolMassCreationImportReportDataOTO.setMandant(aProtocolBaseConditionEO.getMandant().getMandant());
		aProtocolMassCreationImportReportDataOTO.setProtocolTypeName(aProtocolBaseConditionEO.getProtocolType().getProtocolTypeName());
		aProtocolMassCreationImportReportDataOTO.setValidSince(aProtocolBaseConditionEO.getValidSince());
		aProtocolMassCreationImportReportDataOTO.setValidUntil(aProtocolBaseConditionEO.getValidUntil());
		aProtocolMassCreationImportReportDataOTO.setProtocolLevel(aProtocolBaseConditionEO.getProtocolType().getProtocolLevel());
		aProtocolMassCreationImportReportDataOTO.setProtocolSalesType(aProtocolBaseConditionEO.getProtocolType().getProtocolSalesType());
		aProtocolMassCreationImportReportDataOTO.setPromoCodeList(promoCodeList);
		aProtocolMassCreationImportReportDataOTO.setAvailableProtocolDealerAccessTypeList(aDealerAccessTypeList);
		aProtocolMassCreationImportReportDataOTO.setProtocolAccountingFieldsSupported(aIsProtocolAccountingFieldsSupported);
		aProtocolMassCreationImportReportDataOTO.setDefaultProtocolValidSince(aDefaultProtocolValidSince);
		aProtocolMassCreationImportReportDataOTO.setDefaultProtocolValidUntil(aDefaultProtocolValidUntil);

		return aProtocolMassCreationImportReportDataOTO;
	}

	/**
	 * Fills {@link BCiProtocolMassCreationImportDataITO}
	 *
	 * @param aProtocolMassCreationImportDataITO TO to fill
	 * @param aProtocolBaseConditionId protocol base condition id
	 * @param aImportItemList import item list
	 * @return filled TO
	 */
	public BCigdProtocolMassCreationImportDataITO fillProtocolMassCreationImportDataITO(
			BCigdProtocolMassCreationImportDataITO aProtocolMassCreationImportDataITO,
			BCcDataId aProtocolBaseConditionId,
			List<BCiProtocolCreationImportItemITO> aImportItemList) {

		aProtocolMassCreationImportDataITO.setProtocolBaseConditionId(aProtocolBaseConditionId);
		aProtocolMassCreationImportDataITO.setImportItemList(aImportItemList);

		return aProtocolMassCreationImportDataITO;
	}

	/**
	 * Fills {@link BCiProtocolCreationImportItemITO}
	 *
	 * @param aProtocolCreationImportItemITO TO to fill
	 * @param aCustomerNationalIdent Customer national id
	 * @param aCustomerName Customer name
	 * @param aPromoCodeList Promo code list
	 * @param aTcoCode tco code
	 * @param aCashCcbCode ccb code
	 * @param aLeaserCcbCode leaser ccb code
	 * @param aOwnerAreaName assignment area name
	 * @param aValidSince valid since
	 * @param aValidUntil valid until
	 * @param aProtocolState protocol state
	 * @param aDealerAccessType dealer access type
	 * @param aDealerRrdiCodeList dealer rrdi code list
	 * @param aCustomerLeaserNationalIdentList customer leaser national id list
	 * @return filled TO
	 */
	public BCigdProtocolCreationImportItemITO fillProtocolCreationImportItemITO(
			BCigdProtocolCreationImportItemITO aProtocolCreationImportItemITO,
			String aCustomerNationalIdent,
			String aCustomerName,
			List<String> aPromoCodeList,
			String aTcoCode,
			String aCashCcbCode,
			String aLeaserCcbCode,
			String aOwnerAreaName,
			Date aValidSince,
			Date aValidUntil,
			BCnProtocolState aProtocolState,
			BCnProtocolDealerAccessType aDealerAccessType,
			List<String> aDealerRrdiCodeList,
			List<String> aCustomerLeaserNationalIdentList) {

		aProtocolCreationImportItemITO.setCustomerNationalIdent(aCustomerNationalIdent);
		aProtocolCreationImportItemITO.setCustomerName(aCustomerName);
		aProtocolCreationImportItemITO.setPromoCodeList(aPromoCodeList);
		aProtocolCreationImportItemITO.setTcoCode(aTcoCode);
		aProtocolCreationImportItemITO.setCashCcbCode(aCashCcbCode);
		aProtocolCreationImportItemITO.setLeaserCcbCode(aLeaserCcbCode);
		aProtocolCreationImportItemITO.setOwnerAreaName(aOwnerAreaName);
		aProtocolCreationImportItemITO.setValidSince(aValidSince);
		aProtocolCreationImportItemITO.setValidUntil(aValidUntil);
		aProtocolCreationImportItemITO.setProtocolState(aProtocolState);
		aProtocolCreationImportItemITO.setDealerAccessType(aDealerAccessType);
		aProtocolCreationImportItemITO.setDealerRrdiCodeList(aDealerRrdiCodeList);
		aProtocolCreationImportItemITO.setLeaserCustomerNationalIdentList(aCustomerLeaserNationalIdentList);

		return aProtocolCreationImportItemITO;
	}

	/**
	 * Fills {@link BCiProtocolOperationDescriptorBrowseViewOTO}
	 *
	 * @param aProtocolOperationDescriptorBrowseViewOTO TO to fill
	 * @param aProtocolMassOperationEO protocol mass operation EO
	 * @param aProtocolOperationDescriptorItemList protocol operation descriptor item list
	 * @param aProtocolOperationDescriptorItemCount protocol operation descriptor item count
	 * @param aProtocolOperationDescriptorListExportPermissionLevel protocol operation descriptor list export permission level
	 * @return filled TO
	 */
	public BCigdProtocolOperationDescriptorBrowseViewOTO fillProtocolOperationDescriptorBrowseViewOTO(
			BCigdProtocolOperationDescriptorBrowseViewOTO aProtocolOperationDescriptorBrowseViewOTO,
			BCcProtocolMassOperationEO aProtocolMassOperationEO,
			List<BCiProtocolOperationDescriptorItemOTO> aProtocolOperationDescriptorItemList,
			Long aProtocolOperationDescriptorItemCount,
			BCnPermissionLevel aProtocolOperationDescriptorListExportPermissionLevel) {

		fillBaseDataList(
				aProtocolOperationDescriptorBrowseViewOTO,
				aProtocolOperationDescriptorItemList,
				aProtocolOperationDescriptorItemCount);

		aProtocolOperationDescriptorBrowseViewOTO.setOperationStateChangedByUserName(resolveDisplayName(aProtocolMassOperationEO.getOperationStateChangedBy()));
		aProtocolOperationDescriptorBrowseViewOTO.setOperationStateChangedAt(aProtocolMassOperationEO.getOperationStateChangedAt());
		aProtocolOperationDescriptorBrowseViewOTO.setCreatedByUserName(resolveDisplayName(aProtocolMassOperationEO.getCreatedBy()));
		aProtocolOperationDescriptorBrowseViewOTO.setCreatedAt(aProtocolMassOperationEO.getCreatedAt());

		aProtocolOperationDescriptorBrowseViewOTO.setProtocolOperationDescriptorListExportPermissionLevel(
				aProtocolOperationDescriptorListExportPermissionLevel);

		return aProtocolOperationDescriptorBrowseViewOTO;
	}

	/**
	 * Fills {@link BCiProtocolMassOperationExecutionResultOTO}
	 *
	 * @param aProtocolMassOperationExecutionResultOTO TO to fill
	 * @param aSuccess result state
	 * @param aIsForcedExecutionPossible is forced execution possible
	 * @param aMessageOTO message
	 * @param aSkippableMessageList skippable message
	 * @return filled TO
	 */
	public BCigdProtocolMassOperationExecutionResultOTO fillProtocolMassOperationExecutionResultOTO(
			BCigdProtocolMassOperationExecutionResultOTO aProtocolMassOperationExecutionResultOTO,
			boolean aSuccess,
			boolean aIsForcedExecutionPossible,
			BCiMessageOTO aMessageOTO,
			List<BCiSkippableMessageOTO> aSkippableMessageList) {

		fillModificationResultOTO(aProtocolMassOperationExecutionResultOTO, aSuccess, aMessageOTO);

		aProtocolMassOperationExecutionResultOTO.setForceExecutionPossible(aIsForcedExecutionPossible);
		aProtocolMassOperationExecutionResultOTO.setSkippableMessageList(aSkippableMessageList);

		return aProtocolMassOperationExecutionResultOTO;
	}

	/* Protocol mass modification */

	/**
	 * Fills {@link BCiProtocolMassOperationExecutionDataOTO}
	 *
	 * @param aProtocolMassOperationExecutionDataOTO TO to fill
	 * @param aProtocolMassOperationEO protocol mass operation
	 * @param aExecutionMode execution mode
	 * @param aAvailableExecutionModeList available/enabled execution mode list
	 * @return filled TO
	 */
	public BCigdProtocolMassOperationExecutionDataOTO fillProtocolMassOperationExecutionDataOTO(
			BCigdProtocolMassOperationExecutionDataOTO aProtocolMassOperationExecutionDataOTO,
			BCcProtocolMassOperationEO aProtocolMassOperationEO,
			BCnProtocolMassOperationExecutionMode aExecutionMode,
			List<BCnProtocolMassOperationExecutionMode> aAvailableExecutionModeList) {

		aProtocolMassOperationExecutionDataOTO.setProtocolMassOperationId(aProtocolMassOperationEO.getProtocolMassOperationId());
		aProtocolMassOperationExecutionDataOTO.setChangeTimestamp(aProtocolMassOperationEO.getChangeTimestamp());

		aProtocolMassOperationExecutionDataOTO.setExecutionMode(aExecutionMode);
		aProtocolMassOperationExecutionDataOTO.setAvailableExecutionModeList(aAvailableExecutionModeList);

		return aProtocolMassOperationExecutionDataOTO;
	}

	/**
	 * Fills {@link BCiProtocolMassOperationDetailOTO}
	 *
	 * @param aProtocolMassModificationDetailOTO OTO to fill
	 * @param aProtocolMassOperationEO the source data
	 * @param aProtocolMassCreationForCustomerDataOTO protocol mass creation for customer data
	 * @param aProtocolMassModificationProtocolUpdateDataOTO protocolMassModification protocol update data
	 * @param aProtocolMassModificationAddLeasersDataOTO protocolMassModification add leasers data
	 * @param aProtocolMassModificationProtocolValidityUpdateDataOTO protocolMassModification protocol validity update data
	 * @param aProtocolMassOperationProcessInfoOTO process info
	 * @param aProtocolCreationDescriptorListViewingPermissionLevel permission level
	 * @param aProtocolModificationDescriptorListViewingPermissionLevel permission level
	 * @return Filled OTO
	 */
	public BCigdProtocolMassOperationDetailOTO fillProtocolMassModificationDetailOTO(
			BCigdProtocolMassOperationDetailOTO aProtocolMassModificationDetailOTO,
			BCcProtocolMassOperationEO aProtocolMassOperationEO,
			BCiProtocolMassCreationForCustomerDataOTO aProtocolMassCreationForCustomerDataOTO,
			BCiProtocolMassModificationProtocolUpdateDataOTO aProtocolMassModificationProtocolUpdateDataOTO,
			BCiProtocolMassModificationAddLeasersDataOTO aProtocolMassModificationAddLeasersDataOTO,
			BCiProtocolMassModificationProtocolValidityUpdateDataOTO aProtocolMassModificationProtocolValidityUpdateDataOTO,
			BCiProtocolMassOperationProcessInfoOTO aProtocolMassOperationProcessInfoOTO,
			BCnPermissionLevel aProtocolCreationDescriptorListViewingPermissionLevel,
			BCnPermissionLevel aProtocolModificationDescriptorListViewingPermissionLevel) {

		aProtocolMassModificationDetailOTO.setProtocolMassOperationId(aProtocolMassOperationEO.getProtocolMassOperationId());
		aProtocolMassModificationDetailOTO.setOperationName(aProtocolMassOperationEO.getOperationName());
		aProtocolMassModificationDetailOTO.setOperationState(aProtocolMassOperationEO.getOperationState());
		aProtocolMassModificationDetailOTO.setOperationType(aProtocolMassOperationEO.getOperationType());
		aProtocolMassModificationDetailOTO.setCreatedByUserName(resolveDisplayName(aProtocolMassOperationEO.getCreatedBy()));
		aProtocolMassModificationDetailOTO.setCreatedAt(aProtocolMassOperationEO.getCreatedAt());
		aProtocolMassModificationDetailOTO.setChangedByUserName(resolveDisplayName(aProtocolMassOperationEO.getChangedBy()));
		aProtocolMassModificationDetailOTO.setChangedAt(aProtocolMassOperationEO.getChangedAt());
		aProtocolMassModificationDetailOTO.setExecutedByUserName(resolveDisplayName(aProtocolMassOperationEO.getExecutedBy()));
		aProtocolMassModificationDetailOTO.setExecutedAt(aProtocolMassOperationEO.getExecutedAt());

		aProtocolMassModificationDetailOTO.setCreationForCustomerData(aProtocolMassCreationForCustomerDataOTO);
		aProtocolMassModificationDetailOTO.setProtocolUpdateData(aProtocolMassModificationProtocolUpdateDataOTO);
		aProtocolMassModificationDetailOTO.setAddLeasersData(aProtocolMassModificationAddLeasersDataOTO);
		aProtocolMassModificationDetailOTO.setProtocolValidityUpdateData(aProtocolMassModificationProtocolValidityUpdateDataOTO);
		aProtocolMassModificationDetailOTO.setProcessInfo(aProtocolMassOperationProcessInfoOTO);

		aProtocolMassModificationDetailOTO.setChangeTimestamp(aProtocolMassOperationEO.getChangeTimestamp());

		aProtocolMassModificationDetailOTO.setViewProtocolCreationDescriptorListPermissionLevel(
				aProtocolCreationDescriptorListViewingPermissionLevel);
		aProtocolMassModificationDetailOTO.setViewProtocolModificationDescriptorListPermissionLevel(
				aProtocolModificationDescriptorListViewingPermissionLevel);

		return aProtocolMassModificationDetailOTO;
	}

	/**
	 * Fills {@link BCiProtocolMassModificationProtocolValidityUpdateDataOTO}
	 *
	 * @param aProtocolMassModificationProtocolValidityUpdateDataOTO TO to fill
	 * @param aProtocolValidityUpdateMassModificationEO protocol validity update mass operation
	 * @param aMinimalValidUntil minimal valid until
	 * @param aMaximalValidUntil maximal valid until
	 * @param aValidUntilFieldPermissionLevel valid until field permission level
	 * @return filled TO
	 */
	public BCigdProtocolMassModificationProtocolValidityUpdateDataOTO fillProtocolMassModificationProtocolValidityUpdateDataOTO(
			BCigdProtocolMassModificationProtocolValidityUpdateDataOTO aProtocolMassModificationProtocolValidityUpdateDataOTO,
			BCcProtocolValidityUpdateMassModificationEO aProtocolValidityUpdateMassModificationEO,
			Date aMinimalValidUntil,
			Date aMaximalValidUntil,
			BCnPermissionLevel aValidUntilFieldPermissionLevel) {

		aProtocolMassModificationProtocolValidityUpdateDataOTO.setValidUntil(aProtocolValidityUpdateMassModificationEO.getValidUntil());
		aProtocolMassModificationProtocolValidityUpdateDataOTO.setMinimalValidUntil(aMinimalValidUntil);
		aProtocolMassModificationProtocolValidityUpdateDataOTO.setMaximalValidUntil(aMaximalValidUntil);
		aProtocolMassModificationProtocolValidityUpdateDataOTO.setValidUntilFieldPermissionLevel(aValidUntilFieldPermissionLevel);

		return aProtocolMassModificationProtocolValidityUpdateDataOTO;
	}

	/**
	 * Fills {@link BCiProtocolMassModificationAddLeasersDataOTO}
	 *
	 * @param aProtocolMassModificationAddLeasersDataOTO TO to fill
	 * @param aProtocolAddLeaserMassModificationEO protocol add leaser mass modification EO
	 * @param aMinimalValidSince minimal valid since
	 * @param aMaximalValidSince maximal valid since
	 * @param aMinimalValidUntil minimal valid until
	 * @param aMaximalValidUntil maximal valid until
	 * @param aValidSinceFieldPermissionLevel valid since field permission level
	 * @param aValidUntilFieldPermissionLevel valid until field permission level
	 * @param aLeaserListFieldPermissionLevel leaser list permission level
	 * @return filled TO
	 */
	public BCigdProtocolMassModificationAddLeasersDataOTO fillProtocolMassModificationAddLeasersDataOTO(
			BCigdProtocolMassModificationAddLeasersDataOTO aProtocolMassModificationAddLeasersDataOTO,
			BCcProtocolAddLeaserMassModificationEO aProtocolAddLeaserMassModificationEO,
			Date aMinimalValidSince,
			Date aMaximalValidSince,
			Date aMinimalValidUntil,
			Date aMaximalValidUntil,
			BCnPermissionLevel aValidSinceFieldPermissionLevel,
			BCnPermissionLevel aValidUntilFieldPermissionLevel,
			BCnPermissionLevel aLeaserListFieldPermissionLevel) {

		List<BCiProtocolMassModificationLeaserKeyValueOTO> leaserList = aProtocolAddLeaserMassModificationEO.getProtocolMassModificationLeaserCollection().stream()
				.map(leaser -> fillProtocolMassModificationLeaserKeyValueOTO(
						new BCcgdProtocolMassModificationLeaserKeyValueOTO(),
						leaser.getLeaserCustomer()))
				.collect(Collectors.toList());

		aProtocolMassModificationAddLeasersDataOTO.setValidSince(aProtocolAddLeaserMassModificationEO.getValidSince());
		aProtocolMassModificationAddLeasersDataOTO.setValidUntil(aProtocolAddLeaserMassModificationEO.getValidUntil());
		aProtocolMassModificationAddLeasersDataOTO.setLeaserList(leaserList);

		aProtocolMassModificationAddLeasersDataOTO.setMinimalValidSince(aMinimalValidSince);
		aProtocolMassModificationAddLeasersDataOTO.setMaximalValidSince(aMaximalValidSince);
		aProtocolMassModificationAddLeasersDataOTO.setMinimalValidUntil(aMinimalValidUntil);
		aProtocolMassModificationAddLeasersDataOTO.setMaximalValidUntil(aMaximalValidUntil);

		aProtocolMassModificationAddLeasersDataOTO.setValidSinceFieldPermissionLevel(aValidSinceFieldPermissionLevel);
		aProtocolMassModificationAddLeasersDataOTO.setValidUntilFieldPermissionLevel(aValidUntilFieldPermissionLevel);
		aProtocolMassModificationAddLeasersDataOTO.setLeaserListFieldPermissionLevel(aLeaserListFieldPermissionLevel);

		return aProtocolMassModificationAddLeasersDataOTO;
	}

	/**
	 * Fills {@link BCiProtocolMassModificationLeaserKeyValueOTO}
	 *
	 * @param aProtocolMassModificationLeaserKeyValueOTO TO to fill
	 * @param aLeaserCustomerEO leaser customer EO
	 * @return filled TO
	 */
	public BCigdProtocolMassModificationLeaserKeyValueOTO fillProtocolMassModificationLeaserKeyValueOTO(
			BCigdProtocolMassModificationLeaserKeyValueOTO aProtocolMassModificationLeaserKeyValueOTO,
			BCcCustomerEO aLeaserCustomerEO) {

		fillKeyValueOTO(
				aProtocolMassModificationLeaserKeyValueOTO,
				aLeaserCustomerEO.getCustomerId(),
				aLeaserCustomerEO.getCustomerLegalName());

		aProtocolMassModificationLeaserKeyValueOTO.setCustomerCode(aLeaserCustomerEO.getCustomerCode());

		return aProtocolMassModificationLeaserKeyValueOTO;
	}

	/**
	 * Fills {@link BCigdProtocolMassCreationForCustomerDataOTO}
	 *
	 * @param aProtocolMassCreationForCustomerDataOTO TO to fill
	 * @param aCustomerProtocolMassCreationEO customer protocol mass creation
	 * @return filled OTO
	 */
	public BCigdProtocolMassCreationForCustomerDataOTO fillProtocolMassCreationForCustomerDataOTO(
			BCigdProtocolMassCreationForCustomerDataOTO aProtocolMassCreationForCustomerDataOTO,
			BCcCustomerProtocolMassCreationEO aCustomerProtocolMassCreationEO) {

		BCcCustomerEO customerEO = aCustomerProtocolMassCreationEO.getCustomer();

		aProtocolMassCreationForCustomerDataOTO.setCustomerId(customerEO.getCustomerId());
		aProtocolMassCreationForCustomerDataOTO.setCustomerCode(customerEO.getCustomerCode());
		aProtocolMassCreationForCustomerDataOTO.setCustomerNationalIdent(customerEO.getCustomerNationalIdent());
		aProtocolMassCreationForCustomerDataOTO.setCustomerLegalName(customerEO.getCustomerLegalName());
		aProtocolMassCreationForCustomerDataOTO.setValidSince(aCustomerProtocolMassCreationEO.getValidSince());
		aProtocolMassCreationForCustomerDataOTO.setValidUntil(aCustomerProtocolMassCreationEO.getValidUntil());

		return aProtocolMassCreationForCustomerDataOTO;
	}

	/**
	 * Fills {@link BCiProtocolMassModificationProtocolUpdateDataOTO}
	 *
	 * @param aProtocolMassModificationProtocolUpdateDataOTO TO to fill
	 * @param aProtocolUpdateMassModificationEO protocol update mass modification EO
	 * @param aMinimalValidSince minimal valid since
	 * @param aMaximalValidSince maximal valid since
	 * @param aValidSinceFieldPermissionLevel the permission level
	 * @return filled TO
	 */
	public BCigdProtocolMassModificationProtocolUpdateDataOTO fillProtocolMassModificationProtocolUpdateDataOTO(
			BCigdProtocolMassModificationProtocolUpdateDataOTO aProtocolMassModificationProtocolUpdateDataOTO,
			BCcProtocolUpdateMassModificationEO aProtocolUpdateMassModificationEO,
			Date aMinimalValidSince,
			Date aMaximalValidSince,
			BCnPermissionLevel aValidSinceFieldPermissionLevel) {

		BCcProtocolBaseConditionEO protocolBaseConditionEO = aProtocolUpdateMassModificationEO.getProtocolBaseCondition();

		aProtocolMassModificationProtocolUpdateDataOTO.setProtocolBaseConditionId(protocolBaseConditionEO.getProtocolBaseConditionId());
		aProtocolMassModificationProtocolUpdateDataOTO.setProtocolBaseConditionCode(protocolBaseConditionEO.getProtocolBaseConditionCode());
		aProtocolMassModificationProtocolUpdateDataOTO.setProtocolBaseConditionName(protocolBaseConditionEO.getProtocolBaseConditionName());
		aProtocolMassModificationProtocolUpdateDataOTO.setProtocolBaseConditionState(protocolBaseConditionEO.getState());
		aProtocolMassModificationProtocolUpdateDataOTO.setProtocolTypeName(protocolBaseConditionEO.getProtocolType().getProtocolTypeName());

		aProtocolMassModificationProtocolUpdateDataOTO.setValidSince(aProtocolUpdateMassModificationEO.getValidSince());
		aProtocolMassModificationProtocolUpdateDataOTO.setOriginalValidSince(aProtocolUpdateMassModificationEO.getOriginalValidSince());

		aProtocolMassModificationProtocolUpdateDataOTO.setMinimalValidSince(aMinimalValidSince);
		aProtocolMassModificationProtocolUpdateDataOTO.setMaximalValidSince(aMaximalValidSince);

		aProtocolMassModificationProtocolUpdateDataOTO.setValidSinceFieldPermissionLevel(aValidSinceFieldPermissionLevel);

		return aProtocolMassModificationProtocolUpdateDataOTO;
	}

	/**
	 * Fills {@link BCiProtocolMassModificationCreationDataOTO}
	 *
	 * @param aProtocolMassModificationCreationDataOTO TO to fill
	 * @param aProtocolBaseConditionId protocol base condition id
	 * @param aAvailableProtocolMassModificationTypeOTOList list of TO for available protocol mass modification type
	 * @return filled TO
	 */
	public BCigdProtocolMassModificationCreationDataOTO fillProtocolMassModificationCreationDataOTO(
			BCigdProtocolMassModificationCreationDataOTO aProtocolMassModificationCreationDataOTO,
			BCcDataId aProtocolBaseConditionId,
			List<BCiAvailableProtocolMassModificationTypeOTO> aAvailableProtocolMassModificationTypeOTOList) {

		boolean isOneAvailableModificationType = aAvailableProtocolMassModificationTypeOTOList.size() == 1;

		aProtocolMassModificationCreationDataOTO.setProtocolBaseConditionId(aProtocolBaseConditionId);
		aProtocolMassModificationCreationDataOTO.setConfirmationRequired(!isOneAvailableModificationType);
		aProtocolMassModificationCreationDataOTO.setModificationType(isOneAvailableModificationType
				? aAvailableProtocolMassModificationTypeOTOList.get(0)
				: null);

		aProtocolMassModificationCreationDataOTO.setAvailableModificationTypeList(aAvailableProtocolMassModificationTypeOTOList);

		return aProtocolMassModificationCreationDataOTO;
	}

	/**
	 * Fills {@link BCiAvailableProtocolMassModificationTypeOTO}
	 *
	 * @param aAvailableProtocolMassModificationTypeOTO TO to fill
	 * @param aModificationType protocol mass operation type
	 * @return filled TO
	 */
	public BCigdAvailableProtocolMassModificationTypeOTO fillAvailableProtocolMassModificationTypeOTO(
			BCigdAvailableProtocolMassModificationTypeOTO aAvailableProtocolMassModificationTypeOTO,
			BCnProtocolMassOperationType aModificationType) {

		aAvailableProtocolMassModificationTypeOTO.setDescription(BCsLocalizator.getText(aModificationType.getDescriptionLocalizationKey()));
		aAvailableProtocolMassModificationTypeOTO.setModificationType(aModificationType);

		return aAvailableProtocolMassModificationTypeOTO;
	}

	/**
	 * {@link BCiProtocolMassOperationModificationResultOTO}
	 *
	 * @param aProtocolMassOperationModificationResultOTO TO to fill
	 * @param aProtocolMassModificationDetailOTO detail
	 * @param aProtocolMassOperationActionPermissionsOTO detail OTO
	 * @return Filled TO
	 */
	public BCigdProtocolMassOperationModificationResultOTO fillProtocolMassOperationModificationResultOTO(
			BCigdProtocolMassOperationModificationResultOTO aProtocolMassOperationModificationResultOTO,
			BCiProtocolMassOperationDetailOTO aProtocolMassModificationDetailOTO,
			BCiProtocolMassOperationActionPermissionsOTO aProtocolMassOperationActionPermissionsOTO) {

		aProtocolMassOperationModificationResultOTO.setDetail(aProtocolMassModificationDetailOTO);
		aProtocolMassOperationModificationResultOTO.setActionPermissions(aProtocolMassOperationActionPermissionsOTO);

		return aProtocolMassOperationModificationResultOTO;
	}

	/**
	 * Fills {@link BCiProtocolMassOperationActionPermissionsOTO}
	 *
	 * @param aProtocolMassOperationActionPermissionsOTO TO to fill
	 * @param aProtocolMassOperationDeletionPermissionLevel permission level
	 * @param aProtocolMassOperationAsReadyForExecutionMarkingPermissionLevel permission level
	 * @param aProtocolMassOperationAsReadyForExecutionUnmarkingPermissionLevel permission level
	 * @param aProtocolMassOperationRejectionPermissionLevel permission level
	 * @param aProtocolMassOperationExecutionPermissionLevel permission level
	 * @param aProtocolMassCreationDataImportPermissionLevel permission level
	 * @param aProtocolMassCreationDataImportTemplateGenerationPermissionLevel permission level
	 * @param aProtocolMassOperationListViewingPermissionLevel permission level
	 * @param aScheduledProtocolMassOperationExecutionCancelingPermissionLevel permission level
	 * @param aProtocolMassModificationInternalCommentViewingPermissionLevel permission level
	 * @param aProtocolModificationDescriptorSelectionModificationPermissionLevel permission level
	 * @param aProtocolModificationDescriptorsCreationPermissionLevel permission level
	 * @param aProtocolModificationDescriptorsDeletionPermissionLevel permission level
	 * @param aProtocolMassModificationCarModelListViewingPermissionLevel permission level
	 * @param aProtocolModificationDescriptorCarModelListViewingPermissionLevel permission level
	 * @return Filled TO
	 */
	public BCigdProtocolMassOperationActionPermissionsOTO fillProtocolMassOperationActionPermissionsOTO(
			BCigdProtocolMassOperationActionPermissionsOTO aProtocolMassOperationActionPermissionsOTO,
			BCnPermissionLevel aProtocolMassOperationDeletionPermissionLevel,
			BCnPermissionLevel aProtocolMassOperationAsReadyForExecutionMarkingPermissionLevel,
			BCnPermissionLevel aProtocolMassOperationAsReadyForExecutionUnmarkingPermissionLevel,
			BCnPermissionLevel aProtocolMassOperationRejectionPermissionLevel,
			BCnPermissionLevel aProtocolMassOperationExecutionPermissionLevel,
			BCnPermissionLevel aProtocolMassCreationDataImportPermissionLevel,
			BCnPermissionLevel aProtocolMassCreationDataImportTemplateGenerationPermissionLevel,
			BCnPermissionLevel aProtocolMassOperationListViewingPermissionLevel,
			BCnPermissionLevel aScheduledProtocolMassOperationExecutionCancelingPermissionLevel,
			BCnPermissionLevel aProtocolMassModificationInternalCommentViewingPermissionLevel,
			BCnPermissionLevel aProtocolModificationDescriptorSelectionModificationPermissionLevel,
			BCnPermissionLevel aProtocolModificationDescriptorsCreationPermissionLevel,
			BCnPermissionLevel aProtocolModificationDescriptorsDeletionPermissionLevel,
			BCnPermissionLevel aProtocolMassModificationCarModelListViewingPermissionLevel,
			BCnPermissionLevel aProtocolModificationDescriptorCarModelListViewingPermissionLevel) {

		aProtocolMassOperationActionPermissionsOTO.setProtocolMassOperationDeletionPermissionLevel(
				aProtocolMassOperationDeletionPermissionLevel);
		aProtocolMassOperationActionPermissionsOTO.setProtocolMassOperationAsReadyForExecutionMarkingPermissionLevel(
				aProtocolMassOperationAsReadyForExecutionMarkingPermissionLevel);
		aProtocolMassOperationActionPermissionsOTO.setProtocolMassOperationAsReadyForExecutionUnmarkingPermissionLevel(
				aProtocolMassOperationAsReadyForExecutionUnmarkingPermissionLevel);
		aProtocolMassOperationActionPermissionsOTO.setProtocolMassOperationRejectionPermissionLevel(
				aProtocolMassOperationDeletionPermissionLevel);

		aProtocolMassOperationActionPermissionsOTO.setProtocolMassCreationDataImportPermissionLevel(
				aProtocolMassCreationDataImportTemplateGenerationPermissionLevel);
		aProtocolMassOperationActionPermissionsOTO.setProtocolMassCreationDataImportTemplateGenerationPermissionLevel(
				aProtocolMassCreationDataImportTemplateGenerationPermissionLevel);
		aProtocolMassOperationActionPermissionsOTO.setProtocolMassOperationListViewingPermissionLevel(
				aProtocolMassModificationCarModelListViewingPermissionLevel);

		aProtocolMassOperationActionPermissionsOTO.setProtocolMassOperationExecutionPermissionLevel(
				aProtocolMassOperationExecutionPermissionLevel);
		aProtocolMassOperationActionPermissionsOTO.setScheduledProtocolMassOperationExecutionCancelingPermissionLevel(
				aScheduledProtocolMassOperationExecutionCancelingPermissionLevel);
		aProtocolMassOperationActionPermissionsOTO.setProtocolMassModificationInternalCommentViewingPermissionLevel(
				aProtocolMassModificationInternalCommentViewingPermissionLevel);
		aProtocolMassOperationActionPermissionsOTO.setProtocolModificationDescriptorsCreationPermissionLevel(
				aProtocolModificationDescriptorsCreationPermissionLevel);
		aProtocolMassOperationActionPermissionsOTO.setProtocolModificationDescriptorsDeletionPermissionLevel(
				aProtocolModificationDescriptorsDeletionPermissionLevel);
		aProtocolMassOperationActionPermissionsOTO.setProtocolMassModificationCarModelListViewingPermissionLevel(
				aProtocolMassModificationCarModelListViewingPermissionLevel);
		aProtocolMassOperationActionPermissionsOTO.setProtocolModificationDescriptorSelectionModificationPermissionLevel(
				aProtocolModificationDescriptorSelectionModificationPermissionLevel);
		aProtocolMassOperationActionPermissionsOTO.setProtocolModificationDescriptorCarModelListViewingPermissionLevel(
				aProtocolModificationDescriptorCarModelListViewingPermissionLevel);

		return aProtocolMassOperationActionPermissionsOTO;
	}

	/**
	 * Fills {@link BCiProtocolMassModificationInternalCommentDataOTO}
	 *
	 * @param aProtocolMassModificationInternalCommentDataOTO TO to fill
	 * @param aProtocolUpdateMassModificationEO protocol update mass modification EO
	 * @param aProtocolMassModificationInternalCommentModificationPermissionLevel permission level
	 * @return Filled TO
	 */
	public BCigdProtocolMassModificationInternalCommentDataOTO fillProtocolMassModificationInternalCommentDataOTO(
			BCigdProtocolMassModificationInternalCommentDataOTO aProtocolMassModificationInternalCommentDataOTO,
			BCcProtocolUpdateMassModificationEO aProtocolUpdateMassModificationEO,
			BCnPermissionLevel aProtocolMassModificationInternalCommentModificationPermissionLevel) {

		aProtocolMassModificationInternalCommentDataOTO.setProtocolMassOperationId(aProtocolUpdateMassModificationEO.getProtocolMassOperationId());
		aProtocolMassModificationInternalCommentDataOTO.setInternalComment(aProtocolUpdateMassModificationEO.getInternalComment());
		aProtocolMassModificationInternalCommentDataOTO.setChangeTimestamp(aProtocolUpdateMassModificationEO.getChangeTimestamp());
		aProtocolMassModificationInternalCommentDataOTO.setProtocolMassModificationInternalCommentModificationPermissionLevel(
				aProtocolMassModificationInternalCommentModificationPermissionLevel);

		return aProtocolMassModificationInternalCommentDataOTO;
	}

	/**
	 * Fills {@link BCiProtocolModificationDescriptorBrowseViewOTO}
	 *
	 * @param aProtocolModificationDescriptorBrowseViewOTO TO to fill
	 * @param aProtocolModificationDescriptorItemList protocol modification descriptor item list
	 * @param aProtocolModificationDescriptorItemCount protocol modification descriptor item count
	 * @param aProtocolMassOperationProcessInfoOTO Protocol Mass Operation Process Info TO to fill
	 * @param aProtocolMassOperationActionPermissionsOTO permissions
	 * @param aProtocolModificationDescriptorListExportPermissionLevel permission level
	 * @return filled TO
	 */
	public BCigdProtocolModificationDescriptorBrowseViewOTO fillProtocolModificationDescriptorBrowseViewOTO(
			BCigdProtocolModificationDescriptorBrowseViewOTO aProtocolModificationDescriptorBrowseViewOTO,
			List<BCiProtocolModificationDescriptorItemOTO> aProtocolModificationDescriptorItemList,
			Long aProtocolModificationDescriptorItemCount,
			BCiProtocolMassOperationProcessInfoOTO aProtocolMassOperationProcessInfoOTO,
			BCiProtocolMassOperationActionPermissionsOTO aProtocolMassOperationActionPermissionsOTO,
			BCnPermissionLevel aProtocolModificationDescriptorListExportPermissionLevel) {

		fillProtocolCommonDescriptorBrowseViewOTO(
				aProtocolModificationDescriptorBrowseViewOTO,
				aProtocolModificationDescriptorItemList,
				aProtocolModificationDescriptorItemCount,
				aProtocolMassOperationProcessInfoOTO,
				aProtocolMassOperationActionPermissionsOTO,
				aProtocolModificationDescriptorListExportPermissionLevel);

		return aProtocolModificationDescriptorBrowseViewOTO;
	}

	/**
	 * Fills Available Protocol Mass Modification Protocol Browse View OTO
	 *
	 * @param aAvailableProtocolMassModificationProtocolBrowseViewOTO OTO
	 * @param aTransactionId ID
	 * @param aData data
	 * @param aTotalCount count
	 * @return Filled Available Protocol Mass Modification Protocol Browse View OTO
	 */
	public BCigdAvailableProtocolMassModificationProtocolBrowseViewOTO fillAvailableProtocolMassModificationProtocolBrowseViewOTO(
			BCigdAvailableProtocolMassModificationProtocolBrowseViewOTO aAvailableProtocolMassModificationProtocolBrowseViewOTO,
			BCcDataId aTransactionId,
			List<BCiAvailableProtocolMassModificationProtocolItemOTO> aData,
			Long aTotalCount) {

		aAvailableProtocolMassModificationProtocolBrowseViewOTO.setTransactionId(aTransactionId);
		aAvailableProtocolMassModificationProtocolBrowseViewOTO.setData(aData);
		aAvailableProtocolMassModificationProtocolBrowseViewOTO.setTotalCount(aTotalCount);

		return aAvailableProtocolMassModificationProtocolBrowseViewOTO;
	}

	/**
	 * Fills {@link BCiAvailableProtocolMassModificationProtocolItemOTO}
	 *
	 * @param aAvailableProtocolMassModificationProtocolFlatItemOTO TO to fill
	 * @param aAvailableProtocolMassModificationProtocolItemOTO flat TO
	 * @param aIsSelectable is selectable
	 * @param aProtocolMassModificationProtocolInvalidReasonList invalid reasons
	 * @return filled TO
	 */
	public BCigdAvailableProtocolMassModificationProtocolItemOTO fillAvailableProtocolMassModificationProtocolItemOTO(
			BCigdAvailableProtocolMassModificationProtocolItemOTO aAvailableProtocolMassModificationProtocolItemOTO,
			BCiAvailableProtocolMassModificationProtocolFlatItemOTO aAvailableProtocolMassModificationProtocolFlatItemOTO,
			boolean aIsSelectable,
			List<BCnProtocolMassModificationProtocolInvalidReason> aProtocolMassModificationProtocolInvalidReasonList) {

		String invalidReasons = aProtocolMassModificationProtocolInvalidReasonList.stream().map(e -> BCsLocalizator.getText(e.getLocalizationKey())).collect(
				Collectors.joining(
						","));

		aAvailableProtocolMassModificationProtocolItemOTO.setProtocolId(aAvailableProtocolMassModificationProtocolFlatItemOTO.getProtocolId());
		aAvailableProtocolMassModificationProtocolItemOTO.setMandant(aAvailableProtocolMassModificationProtocolFlatItemOTO.getMandant());
		aAvailableProtocolMassModificationProtocolItemOTO.setConfidential(aAvailableProtocolMassModificationProtocolFlatItemOTO.isConfidential());
		aAvailableProtocolMassModificationProtocolItemOTO.setCustomerId(aAvailableProtocolMassModificationProtocolFlatItemOTO.getCustomerId());
		aAvailableProtocolMassModificationProtocolItemOTO.setCustomerCode(aAvailableProtocolMassModificationProtocolFlatItemOTO.getCustomerCode());
		aAvailableProtocolMassModificationProtocolItemOTO.setCustomerNationalIdent(aAvailableProtocolMassModificationProtocolFlatItemOTO.getCustomerNationalIdent());
		aAvailableProtocolMassModificationProtocolItemOTO.setCustomerLegalName(aAvailableProtocolMassModificationProtocolFlatItemOTO.getCustomerLegalName());
		aAvailableProtocolMassModificationProtocolItemOTO.setProtocolCode(aAvailableProtocolMassModificationProtocolFlatItemOTO.getProtocolCode());
		aAvailableProtocolMassModificationProtocolItemOTO.setProtocolTypeName(aAvailableProtocolMassModificationProtocolFlatItemOTO.getProtocolTypeName());
		aAvailableProtocolMassModificationProtocolItemOTO.setProtocolLevel(aAvailableProtocolMassModificationProtocolFlatItemOTO.getProtocolLevel());
		aAvailableProtocolMassModificationProtocolItemOTO.setProtocolSalesType(aAvailableProtocolMassModificationProtocolFlatItemOTO.getProtocolSalesType());
		aAvailableProtocolMassModificationProtocolItemOTO.setPromoCodes(aAvailableProtocolMassModificationProtocolFlatItemOTO.getPromoCodes());
		aAvailableProtocolMassModificationProtocolItemOTO.setOwnerUserName(aAvailableProtocolMassModificationProtocolFlatItemOTO.getOwnerUserName());
		aAvailableProtocolMassModificationProtocolItemOTO.setValidSince(aAvailableProtocolMassModificationProtocolFlatItemOTO.getValidSince());
		aAvailableProtocolMassModificationProtocolItemOTO.setValidUntil(aAvailableProtocolMassModificationProtocolFlatItemOTO.getValidUntil());
		aAvailableProtocolMassModificationProtocolItemOTO.setProtocolState(aAvailableProtocolMassModificationProtocolFlatItemOTO.getProtocolState());
		aAvailableProtocolMassModificationProtocolItemOTO.setChangedByUserName(aAvailableProtocolMassModificationProtocolFlatItemOTO.getChangedByUserName());
		aAvailableProtocolMassModificationProtocolItemOTO.setChangedAt(aAvailableProtocolMassModificationProtocolFlatItemOTO.getChangedAt());
		aAvailableProtocolMassModificationProtocolItemOTO.setIsSelected(aAvailableProtocolMassModificationProtocolFlatItemOTO.getIsSelected());
		aAvailableProtocolMassModificationProtocolItemOTO.setSelectable(aIsSelectable);
		aAvailableProtocolMassModificationProtocolItemOTO.setInvalidReasons(invalidReasons);

		return aAvailableProtocolMassModificationProtocolItemOTO;
	}

	/**
	 * Fills Protocol Mass Modification Car Model Rule Browse View OTO
	 *
	 * @param aProtocolMassModificationCarModelBrowseViewOTO Protocol Mass Modification Car Model Rule Browse View OTO to fill
	 * @param aDataList item list
	 * @param aTotalCount total item count
	 * @param aProtocolMassModificationCarModelListExportPermissionLevel permission level
	 * @param aProtocolMassModificationCarModelModificationPermissionLevel permission level
	 * @return Filled Protocol Mass Modification Car Model Rule Browse View OTO
	 */
	public BCiProtocolMassModificationCarModelBrowseViewOTO fillProtocolMassModificationCarModelBrowseViewOTO(
			BCcgdProtocolMassModificationCarModelBrowseViewOTO aProtocolMassModificationCarModelBrowseViewOTO,
			List<BCiProtocolMassModificationCarModelItemOTO> aDataList,
			Long aTotalCount,
			BCnPermissionLevel aProtocolMassModificationCarModelListExportPermissionLevel,
			BCnPermissionLevel aProtocolMassModificationCarModelModificationPermissionLevel) {

		aProtocolMassModificationCarModelBrowseViewOTO.setData(aDataList);
		aProtocolMassModificationCarModelBrowseViewOTO.setTotalCount(aTotalCount);

		aProtocolMassModificationCarModelBrowseViewOTO.setProtocolMassModificationCarModelListExportPermissionLevel(
				aProtocolMassModificationCarModelListExportPermissionLevel);
		aProtocolMassModificationCarModelBrowseViewOTO.setProtocolMassModificationCarModelModificationPermissionLevel(
				aProtocolMassModificationCarModelModificationPermissionLevel);

		return aProtocolMassModificationCarModelBrowseViewOTO;
	}

	/**
	 * Fills {@link BCiProtocolMassModificationCarModelItemOTO}
	 *
	 * @param aProtocolMassModificationCarModelItemOTO TO to fill
	 * @param aProtocolMassModificationCarModelRuleFlatItemOTO protocol mass modification car model rule flat item OTO
	 * @param aCarModelUpdateRuleOTO car model update rule OTO
	 * @param aDiscountBasisTypeOTO discount basis type OTO
	 * @param aDiscountOTO discount OTO
	 * @param aProtocolMassModificationCarModelDiscountReferenceDataViewingPermissionLevel permission level
	 * @return filled OTO
	 */
	public BCiProtocolMassModificationCarModelItemOTO fillProtocolMassModificationCarModelItemOTO(
			BCcgdProtocolMassModificationCarModelItemOTO aProtocolMassModificationCarModelItemOTO,
			BCiProtocolMassModificationCarModelFlatItemOTO aProtocolMassModificationCarModelRuleFlatItemOTO,
			BCiProtocolMassModificationCarModelUpdateRuleCellValueOTO aCarModelUpdateRuleOTO,
			BCiProtocolMassModificationCarModelDiscountBasisTypeCellValueOTO aDiscountBasisTypeOTO,
			BCiProtocolMassModificationCarModelDiscountCellValueOTO aDiscountOTO,
			BCnPermissionLevel aProtocolMassModificationCarModelDiscountReferenceDataViewingPermissionLevel) {

		aProtocolMassModificationCarModelItemOTO.setProtocolMassModificationCarModelId(
				aProtocolMassModificationCarModelRuleFlatItemOTO.getProtocolMassModificationCarModelId());
		aProtocolMassModificationCarModelItemOTO.setCarModelCode(aProtocolMassModificationCarModelRuleFlatItemOTO.getCarModelCode());
		aProtocolMassModificationCarModelItemOTO.setCarModelName(aProtocolMassModificationCarModelRuleFlatItemOTO.getCarModelName());
		aProtocolMassModificationCarModelItemOTO.setCarModelUpdateRule(aCarModelUpdateRuleOTO);
		aProtocolMassModificationCarModelItemOTO.setDiscountBasisType(aDiscountBasisTypeOTO);
		aProtocolMassModificationCarModelItemOTO.setDiscount(aDiscountOTO);

		aProtocolMassModificationCarModelItemOTO.setProtocolMassModificationCarModelDiscountReferenceDataViewingPermissionLevel(
				aProtocolMassModificationCarModelDiscountReferenceDataViewingPermissionLevel);

		return aProtocolMassModificationCarModelItemOTO;
	}

	/**
	 * Fills {@link BCiProtocolMassModificationCarModelUpdateRuleCellValueOTO}
	 *
	 * @param aCellValueOTO TO to fill
	 * @param aValue the value
	 * @param aTooltip the tool tip
	 * @param aDirty the dirty flag
	 * @param aAvailableValueList the available value list
	 * @param aChangeDate the change timestamp
	 * @param aModificationPermissionLevel the permission level
	 * @return filled OTO
	 */
	public BCiProtocolMassModificationCarModelUpdateRuleCellValueOTO fillProtocolMassModificationCarModelUpdateRuleCellValueOTO(
			BCcgdProtocolMassModificationCarModelUpdateRuleCellValueOTO aCellValueOTO,
			BCnProtocolMassModificationCarModelUpdateRule aValue,
			String aTooltip,
			boolean aDirty,
			List<BCnProtocolMassModificationCarModelUpdateRule> aAvailableValueList,
			Date aChangeDate,
			BCnPermissionLevel aModificationPermissionLevel) {

		fillCellValueOTO(aCellValueOTO, aValue, aTooltip, aDirty, aChangeDate, aModificationPermissionLevel);

		aCellValueOTO.setAvailableValueList(aAvailableValueList);

		return aCellValueOTO;
	}

	/**
	 * Fills {@link BCiProtocolMassModificationCarModelDiscountBasisTypeCellValueOTO}
	 *
	 * @param aCellValueOTO TO to fill
	 * @param aValue the value
	 * @param aTooltip the tool tip
	 * @param aDirty the dirty flag
	 * @param aAvailableValueList the available value list
	 * @param aChangeDate the change timestamp
	 * @param aModificationPermissionLevel the permission level
	 * @return filled OTO
	 */
	public BCiProtocolMassModificationCarModelDiscountBasisTypeCellValueOTO fillProtocolMassModificationCarModelDiscountBasisTypeCellValueOTO(
			BCcgdProtocolMassModificationCarModelDiscountBasisTypeCellValueOTO aCellValueOTO,
			BCnProtocolMassModificationCarModelDiscountBasisType aValue,
			String aTooltip,
			boolean aDirty,
			List<BCnProtocolMassModificationCarModelDiscountBasisType> aAvailableValueList,
			Date aChangeDate,
			BCnPermissionLevel aModificationPermissionLevel) {

		fillCellValueOTO(aCellValueOTO, aValue, aTooltip, aDirty, aChangeDate, aModificationPermissionLevel);

		aCellValueOTO.setAvailableValueList(aAvailableValueList);

		return aCellValueOTO;
	}

	/**
	 * Fills {@link BCiProtocolMassModificationCarModelDiscountCellValueOTO}
	 *
	 * @param aCellValueOTO TO to fill
	 * @param aValue the value
	 * @param aTooltip the tool tip
	 * @param aDirty the dirty flag
	 * @param aMinValue the min value
	 * @param aMaxValue the max value
	 * @param aMandatory the mandatory flag
	 * @param aChangeDate the change timestamp
	 * @param aModificationPermissionLevel the permission level
	 * @return filled OTO
	 */
	public BCiProtocolMassModificationCarModelDiscountCellValueOTO fillProtocolMassModificationCarModelDiscountCellValueOTO(
			BCcgdProtocolMassModificationCarModelDiscountCellValueOTO aCellValueOTO,
			BigDecimal aValue,
			String aTooltip,
			boolean aDirty,
			BigDecimal aMinValue,
			BigDecimal aMaxValue,
			boolean aMandatory,
			Date aChangeDate,
			BCnPermissionLevel aModificationPermissionLevel) {

		fillCellValueOTO(aCellValueOTO, aValue, aTooltip, aDirty, aChangeDate, aModificationPermissionLevel);

		aCellValueOTO.setMinValue(aMinValue);
		aCellValueOTO.setMaxValue(aMaxValue);
		aCellValueOTO.setMandatory(aMandatory);

		return aCellValueOTO;
	}

	/**
	 * Fills {@link BCiProtocolMassModificationCarModelModificationResultOTO}
	 *
	 * @param aProtocolMassModificationCarModelModificationResultOTO TO to fill
	 * @param aProtocolMassModificationCarModelItemOTO protocol mass modification car model item OTO
	 * @return filled OTO
	 */
	public BCiProtocolMassModificationCarModelModificationResultOTO fillProtocolMassModificationCarModelModificationResultOTO(
			BCcgdProtocolMassModificationCarModelModificationResultOTO aProtocolMassModificationCarModelModificationResultOTO,
			BCiProtocolMassModificationCarModelItemOTO aProtocolMassModificationCarModelItemOTO) {

		aProtocolMassModificationCarModelModificationResultOTO.setCurrentItem(aProtocolMassModificationCarModelItemOTO);

		return aProtocolMassModificationCarModelModificationResultOTO;
	}

	/**
	 * Fills {@link BCigdProtocolMassModificationCarModelDiscountReferenceDataOTO}
	 *
	 * @param aProtocolMassModificationCarModelDiscountReferenceDataOTO TO to fil
	 * @param aProtocolMassModificationCarModelEO protocol mass modification car model EO
	 * @param aProtocolMassModificationCarModelDiscountReferenceDataModificationPermissionLevel permission level
	 * @return filled TO
	 */
	public BCigdProtocolMassModificationCarModelDiscountReferenceDataOTO fillProtocolMassModificationCarModelDiscountReferenceDataOTO(
			BCigdProtocolMassModificationCarModelDiscountReferenceDataOTO aProtocolMassModificationCarModelDiscountReferenceDataOTO,
			BCcProtocolMassModificationCarModelEO aProtocolMassModificationCarModelEO,
			BCnPermissionLevel aProtocolMassModificationCarModelDiscountReferenceDataModificationPermissionLevel) {

		aProtocolMassModificationCarModelDiscountReferenceDataOTO.setProtocolMassModificationCarModelId(aProtocolMassModificationCarModelEO.getProtocolMassModificationCarModelId());
		aProtocolMassModificationCarModelDiscountReferenceDataOTO.setCarModelCode(aProtocolMassModificationCarModelEO.getCarModel().getCarModelCode());
		aProtocolMassModificationCarModelDiscountReferenceDataOTO.setCarModelName(aProtocolMassModificationCarModelEO.getCarModel().getCarModelName());

		aProtocolMassModificationCarModelDiscountReferenceDataOTO.setProtocolMassModificationCarModelDiscountReferenceDataModificationPermissionLevel(
				aProtocolMassModificationCarModelDiscountReferenceDataModificationPermissionLevel);

		return aProtocolMassModificationCarModelDiscountReferenceDataOTO;
	}

	/**
	 * Fills {@link BCiProtocolModificationDescriptorCarModelBrowseViewOTO}
	 *
	 * @param aBrowseViewOTO browse view oto
	 * @param aItemList item list
	 * @param aItemCount item count
	 * @param aProtocolModificationDescriptorEO descriptor
	 * @param aProtocolModificationDescriptorCarModelListExportPermissionLevel permission level
	 * @return filled BCiProtocolModificationDescriptorCarModelBrowseViewOTO
	 */
	public BCiProtocolModificationDescriptorCarModelBrowseViewOTO fillProtocolModificationDescriptorCarModelBrowseViewOTO(
			BCigdProtocolModificationDescriptorCarModelBrowseViewOTO aBrowseViewOTO,
			List<BCiProtocolModificationDescriptorCarModelItemOTO> aItemList,
			Long aItemCount,
			BCcProtocolModificationDescriptorEO aProtocolModificationDescriptorEO,
			BCnPermissionLevel aProtocolModificationDescriptorCarModelListExportPermissionLevel) {

		fillBaseDataList(aBrowseViewOTO, aItemList, aItemCount);

		aBrowseViewOTO.setProtocolCode(aProtocolModificationDescriptorEO.getProtocol().getProtocolCode());
		aBrowseViewOTO.setProtocolModificationDescriptorCarModelListExportPermissionLevel(
				aProtocolModificationDescriptorCarModelListExportPermissionLevel);

		return aBrowseViewOTO;
	}

	/**
	 * Fills {@link BCiProtocolMassCreationForCustomerCreationDataOTO}
	 *
	 * @param aProtocolMassCreationForCustomerCreationDataOTO TO to fill
	 * @param aCustomerId identifier of the customer
	 * @param aValidSince valid since
	 * @param aValidUntil valid until
	 * @param aMinimalValidSince minimal valid since
	 * @param aMaximalValidSince maximal valid until
	 * @param aMandantList mandant list
	 * @return filled OTO
	 */
	public BCigdProtocolMassCreationForCustomerCreationDataOTO fillProtocolMassCreationForCustomerCreationDataOTO(
			BCigdProtocolMassCreationForCustomerCreationDataOTO aProtocolMassCreationForCustomerCreationDataOTO,
			BCcDataId aCustomerId,
			Date aValidSince,
			Date aValidUntil,
			Date aMinimalValidSince,
			Date aMaximalValidSince,
			List<BCiProtocolMassCreationForCustomerMandantItemOTO> aMandantList) {

		fillProtocolMassCreationForCustomerDefinitionOTO(
				aProtocolMassCreationForCustomerCreationDataOTO,
				aValidSince,
				aValidUntil,
				aMinimalValidSince,
				aMaximalValidSince,
				aMandantList);

		aProtocolMassCreationForCustomerCreationDataOTO.setCustomerId(aCustomerId);

		return aProtocolMassCreationForCustomerCreationDataOTO;
	}

	/**
	 * Fills {@link BCiProtocolMassCreationForCustomerDefinitionOTO}
	 *
	 * @param aProtocolMassCreationForCustomerDefinitionOTO TO to fill
	 * @param aValidSince valid since
	 * @param aValidUntil valid until
	 * @param aMinimalValidSince minimal valid since
	 * @param aMaximalValidSince maximal valid until
	 * @param aMandantList mandant list
	 * @return filled OTO
	 */
	public BCigdProtocolMassCreationForCustomerDefinitionOTO fillProtocolMassCreationForCustomerDefinitionOTO(
			BCigdProtocolMassCreationForCustomerDefinitionOTO aProtocolMassCreationForCustomerDefinitionOTO,
			Date aValidSince,
			Date aValidUntil,
			Date aMinimalValidSince,
			Date aMaximalValidSince,
			List<BCiProtocolMassCreationForCustomerMandantItemOTO> aMandantList) {

		aProtocolMassCreationForCustomerDefinitionOTO.setValidSince(aValidSince);
		aProtocolMassCreationForCustomerDefinitionOTO.setValidUntil(aValidUntil);
		aProtocolMassCreationForCustomerDefinitionOTO.setMinimalValidSince(aMinimalValidSince);
		aProtocolMassCreationForCustomerDefinitionOTO.setMaximalValidSince(aMaximalValidSince);
		aProtocolMassCreationForCustomerDefinitionOTO.setMandantList(aMandantList);

		return aProtocolMassCreationForCustomerDefinitionOTO;
	}

	/**
	 * Fills {@link BCiProtocolMassCreationForCustomerMandantItemOTO}
	 *
	 * @param aProtocolMassCreationForCustomerMandantItemOTO TO to fill
	 * @param aMandantId valid since
	 * @param aMandant valid until
	 * @param aProtocolType minimal valid since
	 * @param aPromoCodeList maximal valid until
	 * @return filled OTO
	 */
	public BCigdProtocolMassCreationForCustomerMandantItemOTO fillProtocolMassCreationForCustomerMandantItemOTO(
			BCigdProtocolMassCreationForCustomerMandantItemOTO aProtocolMassCreationForCustomerMandantItemOTO,
			BCcDataId aMandantId,
			BCnMandant aMandant,
			BCiKeyValueOTO<BCcDataId, String> aProtocolType,
			List<BCiKeyValueOTO<BCcDataId, String>> aPromoCodeList) {

		aProtocolMassCreationForCustomerMandantItemOTO.setMandantId(aMandantId);
		aProtocolMassCreationForCustomerMandantItemOTO.setMandant(aMandant);
		aProtocolMassCreationForCustomerMandantItemOTO.setProtocolType(aProtocolType);
		aProtocolMassCreationForCustomerMandantItemOTO.setPromoCodeList(aPromoCodeList);

		return aProtocolMassCreationForCustomerMandantItemOTO;
	}

	/**
	 * Fills {@link BCiProtocolMassCreationForCustomerDefinitionValidationResultOTO}
	 *
	 * @param aProtocolMassCreationForCustomerDefinitionValidationResultOTO TO to fill
	 * @param aValidSince valid since
	 * @param aValidUntil valid until
	 * @param aMinimalValidSince minimal valid since
	 * @param aMaximalValidSince maximal valid until
	 * @param aMandantList mandant list
	 * @return filled OTO
	 */
	public BCigdProtocolMassCreationForCustomerDefinitionValidationResultOTO fillProtocolMassCreationForCustomerDefinitionValidationResultOTO(
			BCigdProtocolMassCreationForCustomerDefinitionValidationResultOTO aProtocolMassCreationForCustomerDefinitionValidationResultOTO,
			Date aValidSince,
			Date aValidUntil,
			Date aMinimalValidSince,
			Date aMaximalValidSince,
			List<BCiProtocolMassCreationForCustomerMandantItemOTO> aMandantList) {

		fillProtocolMassCreationForCustomerDefinitionOTO(
				aProtocolMassCreationForCustomerDefinitionValidationResultOTO,
				aValidSince,
				aValidUntil,
				aMinimalValidSince,
				aMaximalValidSince,
				aMandantList);

		return aProtocolMassCreationForCustomerDefinitionValidationResultOTO;
	}

	/**
	 * Fills {@link BCiProtocolMassCreationForCustomerDefinitionDataOTO}
	 *
	 * @param aProtocolMassCreationForCustomerDefinitionDataOTO TO to fill
	 * @param aCustomerProtocolMassCreationEO customer protocol mass creation EO
	 * @param aMinimalValidSince minimal valid since
	 * @param aMaximalValidSince maximal valid until
	 * @param aMandantList mandant list
	 * @param aProtocolMassCreationForCustomerDefinitionModificationPermissionLevel permission level
	 * @return filled OTO
	 */
	public BCigdProtocolMassCreationForCustomerDefinitionDataOTO fillProtocolMassCreationForCustomerDefinitionDataOTO(
			BCigdProtocolMassCreationForCustomerDefinitionDataOTO aProtocolMassCreationForCustomerDefinitionDataOTO,
			BCcCustomerProtocolMassCreationEO aCustomerProtocolMassCreationEO,
			Date aMinimalValidSince,
			Date aMaximalValidSince,
			List<BCiProtocolMassCreationForCustomerMandantItemOTO> aMandantList,
			BCnPermissionLevel aProtocolMassCreationForCustomerDefinitionModificationPermissionLevel) {

		aProtocolMassCreationForCustomerDefinitionDataOTO.setProtocolMassOperationId(aCustomerProtocolMassCreationEO.getProtocolMassOperationId());
		aProtocolMassCreationForCustomerDefinitionDataOTO.setProtocolMassCreationForCustomerDefinitionModificationPermissionLevel(
				aProtocolMassCreationForCustomerDefinitionModificationPermissionLevel);

		fillProtocolMassCreationForCustomerDefinitionOTO(
				aProtocolMassCreationForCustomerDefinitionDataOTO,
				aCustomerProtocolMassCreationEO.getValidSince(),
				aCustomerProtocolMassCreationEO.getValidUntil(),
				aMinimalValidSince,
				aMaximalValidSince,
				aMandantList);

		return aProtocolMassCreationForCustomerDefinitionDataOTO;
	}
}
