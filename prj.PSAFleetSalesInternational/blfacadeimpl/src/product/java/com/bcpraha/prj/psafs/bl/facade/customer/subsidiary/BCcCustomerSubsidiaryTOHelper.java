package com.bcpraha.prj.psafs.bl.facade.customer.subsidiary;

import java.util.Date;
import java.util.List;

import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCiCustomerSubsidiaryItemOTO;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonTOHelper;
import com.bcpraha.prj.psafs.bl.facade.to.customer.subsidiary.BCiCustomerSubsidiaryBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.subsidiary.BCiCustomerSubsidiaryCreationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.subsidiary.BCiCustomerSubsidiaryDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.subsidiary.BCiCustomerSubsidiaryImportDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.subsidiary.BCiCustomerSubsidiaryImportErrorTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.subsidiary.BCiCustomerSubsidiaryImportItemTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.subsidiary.BCiCustomerSubsidiaryImportResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.subsidiary.BCiCustomerSubsidiaryKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.subsidiary.BCigdCustomerSubsidiaryBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.subsidiary.BCigdCustomerSubsidiaryCreationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.subsidiary.BCigdCustomerSubsidiaryDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.subsidiary.BCigdCustomerSubsidiaryImportDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.subsidiary.BCigdCustomerSubsidiaryImportErrorTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.subsidiary.BCigdCustomerSubsidiaryImportItemTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.subsidiary.BCigdCustomerSubsidiaryImportReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.subsidiary.BCigdCustomerSubsidiaryImportResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.subsidiary.BCigdCustomerSubsidiaryKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.subsidiary.BCnCustomerSubsidiaryImportErrorType;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerRelationEO;

/**
 * <p>
 * Title: {@link BCcCustomerSubsidiaryTOHelper}
 * </p>
 * <p>
 * Description: Customer subsidiary TO helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 08.02.2022 13:46
 */
@Service
public class BCcCustomerSubsidiaryTOHelper extends BCcCommonTOHelper {

	/**
	 * Fills {@link BCiCustomerSubsidiaryBrowseViewOTO}
	 *
	 * @param aCustomerSubsidiaryBrowseViewOTO customer selection browse view OTO
	 * @param aCustomerSubsidiaryItemList customer selection browse data
	 * @param aCustomerSubsidiaryItemCount total count
	 * @param aCustomerSubsidiaryCreationPermissionLevel customer selection creation permission level
	 * @param aCustomerSubsidiaryListExportPermissionLevel customer selection list export permission
	 * 		level
	 * @param aCustomerSubsidiaryDataImportTemplateGenerationPermissionLevel permission level
	 * @param aCustomerSubsidiaryDataImportingPermissionLevel permission level
	 * @return filled customer selection OTO
	 */
	public BCigdCustomerSubsidiaryBrowseViewOTO fillCustomerSubsidiaryBrowseViewOTO(
			BCigdCustomerSubsidiaryBrowseViewOTO aCustomerSubsidiaryBrowseViewOTO,
			List<BCiCustomerSubsidiaryItemOTO> aCustomerSubsidiaryItemList,
			Long aCustomerSubsidiaryItemCount,
			BCnPermissionLevel aCustomerSubsidiaryCreationPermissionLevel,
			BCnPermissionLevel aCustomerSubsidiaryListExportPermissionLevel,
			BCnPermissionLevel aCustomerSubsidiaryDataImportTemplateGenerationPermissionLevel,
			BCnPermissionLevel aCustomerSubsidiaryDataImportingPermissionLevel) {

		fillBaseDataList(aCustomerSubsidiaryBrowseViewOTO, aCustomerSubsidiaryItemList, aCustomerSubsidiaryItemCount);

		aCustomerSubsidiaryBrowseViewOTO.setCustomerSubsidiaryCreationPermissionLevel(aCustomerSubsidiaryCreationPermissionLevel);
		aCustomerSubsidiaryBrowseViewOTO.setCustomerSubsidiaryListExportPermissionLevel(aCustomerSubsidiaryListExportPermissionLevel);
		aCustomerSubsidiaryBrowseViewOTO.setCustomerSubsidiaryDataImportTemplateGenerationPermissionLevel(
				aCustomerSubsidiaryDataImportTemplateGenerationPermissionLevel);
		aCustomerSubsidiaryBrowseViewOTO.setCustomerSubsidiaryDataImportingPermissionLevel(aCustomerSubsidiaryDataImportingPermissionLevel);

		return aCustomerSubsidiaryBrowseViewOTO;
	}

	/**
	 * Fills {@link BCiCustomerSubsidiaryDetailOTO}
	 *
	 * @param aCustomerSubsidiaryDetailOTO TO to fill
	 * @param aCustomerRelationEO customer relation EO
	 * @param aSubsidiaryOTO The aSubsidiaryOTO
	 * @param aValidUntilFieldPermissionLevel Permission level
	 * @param aCustomerSubsidiaryModificationPermissionLevel Permission level
	 * @param aCustomerSubsidiaryDeletionPermissionLevel Permission level
	 * @return Filled TO
	 */
	public BCigdCustomerSubsidiaryDetailOTO fillCustomerSubsidiaryDetailOTO(
			BCigdCustomerSubsidiaryDetailOTO aCustomerSubsidiaryDetailOTO,
			BCcCustomerRelationEO aCustomerRelationEO,
			BCiCustomerSubsidiaryKeyValueOTO aSubsidiaryOTO,
			BCnPermissionLevel aValidUntilFieldPermissionLevel,
			BCnPermissionLevel aCustomerSubsidiaryModificationPermissionLevel,
			BCnPermissionLevel aCustomerSubsidiaryDeletionPermissionLevel) {

		aCustomerSubsidiaryDetailOTO.setCustomerRelationId(aCustomerRelationEO.getCustomerRelationId());
		aCustomerSubsidiaryDetailOTO.setCustomerId(aCustomerRelationEO.getSlaveCustomer().getCustomerId());

		aCustomerSubsidiaryDetailOTO.setSubsidiary(aSubsidiaryOTO);
		aCustomerSubsidiaryDetailOTO.setValidSince(aCustomerRelationEO.getValidSince());
		aCustomerSubsidiaryDetailOTO.setValidUntil(aCustomerRelationEO.getValidUntil());

		aCustomerSubsidiaryDetailOTO.setChangeTimestamp(aCustomerRelationEO.getChangeTimestamp());

		aCustomerSubsidiaryDetailOTO.setViewValidUntilPermissionLevel(aValidUntilFieldPermissionLevel);
		aCustomerSubsidiaryDetailOTO.setCustomerSubsidiaryModificationPermissionLevel(aCustomerSubsidiaryModificationPermissionLevel);
		aCustomerSubsidiaryDetailOTO.setCustomerSubsidiaryDeletionPermissionLevel(aCustomerSubsidiaryDeletionPermissionLevel);

		return aCustomerSubsidiaryDetailOTO;
	}

	/**
	 * Fills {@link BCiCustomerSubsidiaryDetailOTO}
	 *
	 * @param aCustomerSubsidiaryDetailOTO TO to fill
	 * @param aCustomerId The identifier of the customer
	 * @param aValidSince valid since
	 * @param aValidUntil valid until
	 * @param aViewValidUntilPermissionLevel Permission level
	 * @param aCustomerSubsidiaryModificationPermissionLevel Permission level
	 * @param aCustomerSubsidiaryDeletionPermissionLevel Permission level
	 * @return Filled TO
	 */
	public BCigdCustomerSubsidiaryDetailOTO fillCustomerSubsidiaryDetailForNewOTO(
			BCigdCustomerSubsidiaryDetailOTO aCustomerSubsidiaryDetailOTO,
			BCcDataId aCustomerId,
			Date aValidSince,
			Date aValidUntil,
			BCnPermissionLevel aViewValidUntilPermissionLevel,
			BCnPermissionLevel aCustomerSubsidiaryModificationPermissionLevel,
			BCnPermissionLevel aCustomerSubsidiaryDeletionPermissionLevel) {

		aCustomerSubsidiaryDetailOTO.setCustomerRelationId(null);
		aCustomerSubsidiaryDetailOTO.setCustomerId(aCustomerId);

		aCustomerSubsidiaryDetailOTO.setSubsidiary(null);
		aCustomerSubsidiaryDetailOTO.setValidSince(aValidSince);
		aCustomerSubsidiaryDetailOTO.setValidUntil(aValidUntil);

		aCustomerSubsidiaryDetailOTO.setChangeTimestamp(null);

		aCustomerSubsidiaryDetailOTO.setViewValidUntilPermissionLevel(aViewValidUntilPermissionLevel);
		aCustomerSubsidiaryDetailOTO.setCustomerSubsidiaryModificationPermissionLevel(aCustomerSubsidiaryModificationPermissionLevel);
		aCustomerSubsidiaryDetailOTO.setCustomerSubsidiaryDeletionPermissionLevel(aCustomerSubsidiaryDeletionPermissionLevel);

		return aCustomerSubsidiaryDetailOTO;
	}

	/**
	 * Fills {@link BCiCustomerSubsidiaryKeyValueOTO}
	 *
	 * @param aCustomerSubsidiaryKeyValueOTO TO to fill
	 * @param aCustomerEO customer EO
	 * @param aMasterCustomerEO master customer
	 * @param aSlaveCustomerEO slave customer
	 * @return filled TO
	 */
	public BCigdCustomerSubsidiaryKeyValueOTO fillCustomerSubsidiaryKeyValueOTO(
			BCigdCustomerSubsidiaryKeyValueOTO aCustomerSubsidiaryKeyValueOTO,
			BCcCustomerEO aCustomerEO,
			BCcCustomerEO aMasterCustomerEO,
			BCcCustomerEO aSlaveCustomerEO) {

		super.fillCommonCustomerKeyValueOTO(aCustomerSubsidiaryKeyValueOTO, aCustomerEO);
		aCustomerSubsidiaryKeyValueOTO.setMasterCustomerCode(aMasterCustomerEO != null ? aMasterCustomerEO.getCustomerCode() : null);
		aCustomerSubsidiaryKeyValueOTO.setMasterCustomerLegalName(aMasterCustomerEO != null ? aMasterCustomerEO.getCustomerLegalName() : null);
		aCustomerSubsidiaryKeyValueOTO.setSlaveCustomerCode(aSlaveCustomerEO != null ? aSlaveCustomerEO.getCustomerCode() : null);
		aCustomerSubsidiaryKeyValueOTO.setSlaveCustomerLegalName(aSlaveCustomerEO != null ? aSlaveCustomerEO.getCustomerLegalName() : null);
		aCustomerSubsidiaryKeyValueOTO.setSelectable(aMasterCustomerEO == null && aSlaveCustomerEO == null);

		return aCustomerSubsidiaryKeyValueOTO;
	}

	/**
	 * Fills {@link BCiCustomerSubsidiaryImportDataITO}
	 *
	 * @param aCustomerSubsidiaryImportDataITO ITO to fill
	 * @param aCustomerNationalIdent ...
	 * @param aCustomerSubsidiaryImportItemTOList ...
	 * @return Filled ITO
	 */
	public BCigdCustomerSubsidiaryImportDataITO fillCustomerSubsidiaryImportDataITO(
			BCigdCustomerSubsidiaryImportDataITO aCustomerSubsidiaryImportDataITO,
			String aCustomerNationalIdent,
			List<BCiCustomerSubsidiaryImportItemTO> aCustomerSubsidiaryImportItemTOList) {

		aCustomerSubsidiaryImportDataITO.setCustomerNationalIdent(aCustomerNationalIdent);
		aCustomerSubsidiaryImportDataITO.setCustomerSubsidiaryList(aCustomerSubsidiaryImportItemTOList);

		return aCustomerSubsidiaryImportDataITO;
	}

	/**
	 * Fills {@link BCiCustomerSubsidiaryImportDataITO}
	 *
	 * @param aCustomerSubsidiaryImportReportDataOTO TO to fill
	 * @param aCustomerEO customer EO
	 * @param aErrorDataSupported error data supported
	 * @param aCustomerSubsidiaryImportList customer subsidiary import list
	 * @return filled TO
	 */
	public BCigdCustomerSubsidiaryImportReportDataOTO fillCustomerSubsidiaryImportReportDataOTO(
			BCigdCustomerSubsidiaryImportReportDataOTO aCustomerSubsidiaryImportReportDataOTO,
			BCcCustomerEO aCustomerEO,
			boolean aErrorDataSupported,
			List<BCiCustomerSubsidiaryImportItemTO> aCustomerSubsidiaryImportList) {

		aCustomerSubsidiaryImportReportDataOTO.setCustomerCode(aCustomerEO.getCustomerCode());
		aCustomerSubsidiaryImportReportDataOTO.setCustomerNationalIdent(aCustomerEO.getCustomerNationalIdent());
		aCustomerSubsidiaryImportReportDataOTO.setCustomerLegalName(aCustomerEO.getCustomerLegalName());
		aCustomerSubsidiaryImportReportDataOTO.setErrorDataSupported(aErrorDataSupported);
		aCustomerSubsidiaryImportReportDataOTO.setImportDate(BCsDateTimeUtils.createCurrentDate());

		aCustomerSubsidiaryImportReportDataOTO.setCustomerSubsidiaryList(aCustomerSubsidiaryImportList);

		return aCustomerSubsidiaryImportReportDataOTO;
	}

	/**
	 * Fills {@link BCiCustomerSubsidiaryImportItemTO}
	 *
	 * @param aCustomerSubsidiaryImportItemTO TO to fill
	 * @param aCustomerNationalIdent ...
	 * @param aCustomerVatIdent ...
	 * @param aCustomerLegalName ...
	 * @param aStreet ...
	 * @param aStreetNumber ...
	 * @param aCustomerAddress1 ...
	 * @param aZip ...
	 * @param aCity ...
	 * @param aPhone ...
	 * @param aWww ...
	 * @param aContactPersonFirstName ...
	 * @param aContactPersonLastName ...
	 * @param aContactPersonPhone ...
	 * @param aContactPersonEmail ...
	 * @param aValidSince ...
	 * @param aValidSinceValue ...
	 * @param aValidUntil ...
	 * @param aValidUntilValue ...
	 * @param aCustomerSubsidiaryImportErrorTO ...
	 * @return Filled TO
	 */
	public BCigdCustomerSubsidiaryImportItemTO fillCustomerSubsidiaryImportItemTO(
			BCigdCustomerSubsidiaryImportItemTO aCustomerSubsidiaryImportItemTO,
			String aCustomerNationalIdent,
			String aCustomerVatIdent, String aCustomerLegalName,
			String aStreet,
			String aStreetNumber,
			String aCustomerAddress1,
			String aZip,
			String aCity,
			String aPhone,
			String aWww,
			String aContactPersonFirstName,
			String aContactPersonLastName,
			String aContactPersonPhone,
			String aContactPersonEmail,
			Date aValidSince,
			String aValidSinceValue,
			Date aValidUntil,
			String aValidUntilValue,
			BCiCustomerSubsidiaryImportErrorTO aCustomerSubsidiaryImportErrorTO) {

		aCustomerSubsidiaryImportItemTO.setCustomerNationalIdent(aCustomerNationalIdent);
		aCustomerSubsidiaryImportItemTO.setCustomerVatIdent(aCustomerVatIdent);
		aCustomerSubsidiaryImportItemTO.setCustomerLegalName(aCustomerLegalName);
		aCustomerSubsidiaryImportItemTO.setStreet(aStreet);
		aCustomerSubsidiaryImportItemTO.setStreetNumber(aStreetNumber);
		aCustomerSubsidiaryImportItemTO.setCustomerAddress1(aCustomerAddress1);
		aCustomerSubsidiaryImportItemTO.setCity(aCity);
		aCustomerSubsidiaryImportItemTO.setZip(aZip);
		aCustomerSubsidiaryImportItemTO.setPhone(aPhone);
		aCustomerSubsidiaryImportItemTO.setWww(aWww);
		aCustomerSubsidiaryImportItemTO.setContactPersonFirstName(aContactPersonFirstName);
		aCustomerSubsidiaryImportItemTO.setContactPersonLastName(aContactPersonLastName);
		aCustomerSubsidiaryImportItemTO.setContactPersonPhone(aContactPersonPhone);
		aCustomerSubsidiaryImportItemTO.setContactPersonEmail(aContactPersonEmail);
		aCustomerSubsidiaryImportItemTO.setValidSince(aValidSince);
		aCustomerSubsidiaryImportItemTO.setValidSinceValue(aValidSinceValue);
		aCustomerSubsidiaryImportItemTO.setValidUntil(aValidUntil);
		aCustomerSubsidiaryImportItemTO.setValidUntilValue(aValidUntilValue);
		aCustomerSubsidiaryImportItemTO.setCustomerSubsidiaryImportError(aCustomerSubsidiaryImportErrorTO);

		return aCustomerSubsidiaryImportItemTO;
	}

	/**
	 * Fills {@link BCiCustomerSubsidiaryImportErrorTO}
	 *
	 * @param aCustomerSubsidiaryImportErrorTO ITO to fill
	 * @param aErrorTypeList ...
	 * @param aFieldNameList ...
	 * @return Filled ITO
	 */
	public BCigdCustomerSubsidiaryImportErrorTO fillCustomerSubsidiaryImportErrorTO(
			BCigdCustomerSubsidiaryImportErrorTO aCustomerSubsidiaryImportErrorTO,
			List<BCnCustomerSubsidiaryImportErrorType> aErrorTypeList,
			List<String> aFieldNameList) {

		aCustomerSubsidiaryImportErrorTO.setErrorTypeList(aErrorTypeList);
		aCustomerSubsidiaryImportErrorTO.setFieldNameList(aFieldNameList);

		return aCustomerSubsidiaryImportErrorTO;
	}

	/**
	 * Fills {@link BCiCustomerSubsidiaryImportResultOTO}
	 *
	 * @param aCustomerSubsidiaryImportResultOTO TO to fill
	 * @param aIsSuccess is success
	 * @param aDocumentId document id
	 * @param aErrorList error list
	 * @return filled TO
	 */
	public BCigdCustomerSubsidiaryImportResultOTO fillCustomerSubsidiaryImportResultOTO(
			BCigdCustomerSubsidiaryImportResultOTO aCustomerSubsidiaryImportResultOTO,
			boolean aIsSuccess,
			BCcDataId aDocumentId, List<String> aErrorList) {

		aCustomerSubsidiaryImportResultOTO.setSuccess(aIsSuccess);
		aCustomerSubsidiaryImportResultOTO.setDocumentId(aDocumentId);
		aCustomerSubsidiaryImportResultOTO.setErrorList(aErrorList);

		return aCustomerSubsidiaryImportResultOTO;
	}

	/**
	 * Fills {@link BCiCustomerSubsidiaryCreationResultOTO}
	 *
	 * @param aCustomerSubsidiaryCreationResultOTO TO to fill
	 * @param aCustomerRelationEO customer relation EO
	 * @param aIsPossibleToReuseCustomerPaymentTerm is possible to reuse customer payment term
	 * @return filled TO
	 */
	public BCigdCustomerSubsidiaryCreationResultOTO fillCustomerSubsidiaryCreationResultOTO(
			BCigdCustomerSubsidiaryCreationResultOTO aCustomerSubsidiaryCreationResultOTO,
			BCcCustomerRelationEO aCustomerRelationEO,
			boolean aIsPossibleToReuseCustomerPaymentTerm) {

		aCustomerSubsidiaryCreationResultOTO.setCustomerRelationId(
				aCustomerRelationEO != null ? aCustomerRelationEO.getCustomerRelationId() : null);
		aCustomerSubsidiaryCreationResultOTO.setPossibleToReuseCustomerPaymentTerm(aIsPossibleToReuseCustomerPaymentTerm);

		return aCustomerSubsidiaryCreationResultOTO;
	}

}
