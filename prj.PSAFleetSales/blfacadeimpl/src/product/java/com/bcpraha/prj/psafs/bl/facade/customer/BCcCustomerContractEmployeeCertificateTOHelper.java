package com.bcpraha.prj.psafs.bl.facade.customer;

import java.util.List;

import org.springframework.stereotype.Service;

import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCiCustomerContractEmployeeCertificateItemOTO;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonTOHelper;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractEmployeeCertificateBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractEmployeeCertificateDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiNewCustomerContractEmployeeCertificateForModificationOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCigdCustomerContractEmployeeCertificateBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCigdCustomerContractEmployeeCertificateDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCigdNewCustomerContractEmployeeCertificateForModificationOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.report.BCiCustomerContractEmployeeCertificateReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.report.BCigdCustomerContractEmployeeCertificateReportDataOTO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerUserEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractEmployeeCertificateEO;

/**
 * <p>
 * Title: {@link BCcCustomerContractEmployeeCertificateTOHelper}
 * </p>
 * <p>
 * Description: Customer contract employee certificate TO helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2015 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 4.12.2015 11:08:58
 */
@Service
public class BCcCustomerContractEmployeeCertificateTOHelper extends BCcCommonTOHelper {

	/**
	 * Fills {@link BCiCustomerContractEmployeeCertificateBrowseViewOTO}
	 *
	 * @param aCustomerContractEmployeeCertificateBrowseViewOTO TO to fill
	 * @param aCustomerContractEmployeeCertificateItemList item list
	 * @param aCustomerContractEmployeeCertificateItemCount item count
	 * @param aCustomerContractEmployeeCertificateCreationPermissionLevel permission level
	 * @param aCustomerContractEmployeeCertificateListExportPermissionLevel permission level
	 * @return Filled TO
	 */
	public BCigdCustomerContractEmployeeCertificateBrowseViewOTO fillCustomerContractEmployeeCertificateBrowseViewOTO(
			BCigdCustomerContractEmployeeCertificateBrowseViewOTO aCustomerContractEmployeeCertificateBrowseViewOTO,
			List<BCiCustomerContractEmployeeCertificateItemOTO> aCustomerContractEmployeeCertificateItemList,
			Long aCustomerContractEmployeeCertificateItemCount,
			BCnPermissionLevel aCustomerContractEmployeeCertificateCreationPermissionLevel,
			BCnPermissionLevel aCustomerContractEmployeeCertificateListExportPermissionLevel) {

		fillBaseDataList(
				aCustomerContractEmployeeCertificateBrowseViewOTO,
				aCustomerContractEmployeeCertificateItemList,
				aCustomerContractEmployeeCertificateItemCount);

		aCustomerContractEmployeeCertificateBrowseViewOTO.setCustomerContractEmployeeCertificateCreationPermissionLevel(
				aCustomerContractEmployeeCertificateCreationPermissionLevel);
		aCustomerContractEmployeeCertificateBrowseViewOTO.setCustomerContractEmployeeCertificateListExportPermissionLevel(
				aCustomerContractEmployeeCertificateListExportPermissionLevel);

		return aCustomerContractEmployeeCertificateBrowseViewOTO;
	}

	/**
	 * Fills {@link BCiCustomerContractEmployeeCertificateDetailOTO}
	 *
	 * @param aCustomerContractEmployeeCertificateDetailOTO TO to fill
	 * @param aCustomerContractEmployeeCertificateEO customer contract employee certificate EO
	 * @param aCustomerContractEmployeeCertificateModificationPermissionLevel modification permission
	 * @param aCustomerContractEmployeeCertificateDeletionPermissionLevel deletion permission
	 * @return Filled TO
	 */
	public BCigdCustomerContractEmployeeCertificateDetailOTO fillCustomerContractEmployeeCertificateDetailOTO(
			BCigdCustomerContractEmployeeCertificateDetailOTO aCustomerContractEmployeeCertificateDetailOTO,
			BCcCustomerContractEmployeeCertificateEO aCustomerContractEmployeeCertificateEO,
			BCnPermissionLevel aCustomerContractEmployeeCertificateModificationPermissionLevel,
			BCnPermissionLevel aCustomerContractEmployeeCertificateDeletionPermissionLevel) {

		aCustomerContractEmployeeCertificateDetailOTO.setCustomerContractEmployeeCertificateId(aCustomerContractEmployeeCertificateEO.getCustomerContractEmployeeCertificateId());
		aCustomerContractEmployeeCertificateDetailOTO.setCertificateNumber(aCustomerContractEmployeeCertificateEO.getCertificateNumber());
		aCustomerContractEmployeeCertificateDetailOTO.setValidUntil(aCustomerContractEmployeeCertificateEO.getValidUntil());
		aCustomerContractEmployeeCertificateDetailOTO.setIsUsed(aCustomerContractEmployeeCertificateEO.isUsed());

		aCustomerContractEmployeeCertificateDetailOTO.setFirstName(aCustomerContractEmployeeCertificateEO.getFirstName());
		aCustomerContractEmployeeCertificateDetailOTO.setLastName(aCustomerContractEmployeeCertificateEO.getLastName());
		aCustomerContractEmployeeCertificateDetailOTO.setStreet(aCustomerContractEmployeeCertificateEO.getStreet());
		aCustomerContractEmployeeCertificateDetailOTO.setStreetNumber(aCustomerContractEmployeeCertificateEO.getStreetNumber());
		aCustomerContractEmployeeCertificateDetailOTO.setCity(aCustomerContractEmployeeCertificateEO.getCity());
		aCustomerContractEmployeeCertificateDetailOTO.setZip(aCustomerContractEmployeeCertificateEO.getZip());

		aCustomerContractEmployeeCertificateDetailOTO.setChangeTimestamp(aCustomerContractEmployeeCertificateEO.getChangeTimestamp());

		aCustomerContractEmployeeCertificateDetailOTO.setCustomerContractEmployeeCertificateDeletionPermissionLevel(
				aCustomerContractEmployeeCertificateDeletionPermissionLevel);
		aCustomerContractEmployeeCertificateDetailOTO.setCustomerContractEmployeeCertificateModificationPermissionLevel(
				aCustomerContractEmployeeCertificateModificationPermissionLevel);

		return aCustomerContractEmployeeCertificateDetailOTO;
	}

	/**
	 * Fills {@link BCiNewCustomerContractEmployeeCertificateForModificationOTO}
	 *
	 * @param aNewCustomerContractEmployeeCertificateForModificationOTO TO to fill
	 * @param aCustomerContractEO Customer contract EO
	 * @return Filled TO
	 */
	public BCigdNewCustomerContractEmployeeCertificateForModificationOTO fillNewCustomerContractEmployeeCertificateForModification(
			BCigdNewCustomerContractEmployeeCertificateForModificationOTO aNewCustomerContractEmployeeCertificateForModificationOTO,
			BCcCustomerContractEO aCustomerContractEO) {

		int currentEmployCertificateCount = aCustomerContractEO.getCustomerContractEmployeeCertificateCollection().size();

		aNewCustomerContractEmployeeCertificateForModificationOTO.setCurrentEmployCertificateCount(currentEmployCertificateCount);
		aNewCustomerContractEmployeeCertificateForModificationOTO.setMaximalEmployCertificateCount(aCustomerContractEO.getMaxEmployeeCertificates());

		return aNewCustomerContractEmployeeCertificateForModificationOTO;
	}

	/**
	 * Fills {@link BCiCustomerContractEmployeeCertificateReportDataOTO}
	 *
	 * @param aCustomerContractEmployeeCertificateReportDataOTO TO to fill
	 * @param aCustomerUserEO customer user EO
	 * @param aCustomerContractEmployeeCertificateEO Source data
	 * @return Filled TO
	 */
	public BCigdCustomerContractEmployeeCertificateReportDataOTO fillCustomerContractEmployeeCertificateReportDataOTO(
			BCigdCustomerContractEmployeeCertificateReportDataOTO aCustomerContractEmployeeCertificateReportDataOTO,
			BCcCustomerUserEO aCustomerUserEO,
			BCcCustomerContractEmployeeCertificateEO aCustomerContractEmployeeCertificateEO) {

		BCcCustomerContractEO customerContractEO = aCustomerContractEmployeeCertificateEO.getCustomerContract();
		BCcCustomerEO customerEO = customerContractEO.getCustomer();

		aCustomerContractEmployeeCertificateReportDataOTO.setBusinessCustomerNumber(customerEO.getBusinessCustomerNumber());
		aCustomerContractEmployeeCertificateReportDataOTO.setCustomerName(customerEO.getCustomerName());

		if (aCustomerUserEO != null) {
			aCustomerContractEmployeeCertificateReportDataOTO.setCustomerPhone(aCustomerUserEO.getBusinessPhone());
			aCustomerContractEmployeeCertificateReportDataOTO.setCustomerFax(aCustomerUserEO.getFax());
		}
		else {
			aCustomerContractEmployeeCertificateReportDataOTO.setCustomerPhone(customerEO.getPhone());
			aCustomerContractEmployeeCertificateReportDataOTO.setCustomerFax(customerEO.getFax());
		}

		aCustomerContractEmployeeCertificateReportDataOTO.setCustomerStreetAndNumber(BCsCommonUtils.resolveStreetAndNumber(
				customerEO.getStreet(),
				customerEO.getStreetNumber()));
		aCustomerContractEmployeeCertificateReportDataOTO.setCustomerZipAndCity(BCsCommonUtils.resolveZipAndCity(
				customerEO.getZip(),
				customerEO.getCity()));

		aCustomerContractEmployeeCertificateReportDataOTO.setEmployeeCerticateNumber(aCustomerContractEmployeeCertificateEO.getCertificateNumber());
		aCustomerContractEmployeeCertificateReportDataOTO.setGeneratedAt(aCustomerContractEmployeeCertificateEO.getGeneratedAt());
		aCustomerContractEmployeeCertificateReportDataOTO.setGeneratedByUserName(resolveDisplayName(aCustomerContractEmployeeCertificateEO.getGeneratedBy()));
		aCustomerContractEmployeeCertificateReportDataOTO.setValidUntil(aCustomerContractEmployeeCertificateEO.getValidUntil());

		aCustomerContractEmployeeCertificateReportDataOTO.setEmployeeName(BCsCommonUtils.resolveDisplayName(
				aCustomerContractEmployeeCertificateEO.getFirstName(),
				aCustomerContractEmployeeCertificateEO.getLastName()));
		aCustomerContractEmployeeCertificateReportDataOTO.setEmployeeStreetAndNumber(BCsCommonUtils.resolveStreetAndNumber(
				aCustomerContractEmployeeCertificateEO.getStreet(),
				aCustomerContractEmployeeCertificateEO.getStreetNumber()));
		aCustomerContractEmployeeCertificateReportDataOTO.setEmployeeZipAndCity(BCsCommonUtils.resolveZipAndCity(
				aCustomerContractEmployeeCertificateEO.getZip(),
				aCustomerContractEmployeeCertificateEO.getCity()));

		aCustomerContractEmployeeCertificateReportDataOTO.setCurrentDate(BCsDateTimeUtils.createCurrentDate());

		return aCustomerContractEmployeeCertificateReportDataOTO;
	}
}
