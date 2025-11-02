package com.bcpraha.prj.psafs.bl.facade.system;

import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.common.to.system.BCiExternalBankProductItemOTO;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonTOHelper;
import com.bcpraha.prj.psafs.bl.facade.resource.BCcDocumentTOHelper;
import com.bcpraha.prj.psafs.bl.facade.to.resource.BCcgdImageOTO;
import com.bcpraha.prj.psafs.bl.facade.to.resource.BCiImageOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiFinancingTypeOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiSalesAreaOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiSystemContactPersonOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiSystemMessageOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiUserKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCigdExternalBankProductBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCigdExternalBankProductOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCigdFinancingTypeOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCigdSalesAreaOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCigdSystemContactPersonOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCigdSystemMessageOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCigdUserKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.report.BCiKamSalesAreaReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.report.BCiKamSalesAreaReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.report.BCigdKamSalesAreaReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.report.BCigdKamSalesAreaReportItemOTO;
import com.bcpraha.prj.psafs.dal.eo.resource.BCcDocumentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcExternalBankProductEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcFinancingTypeEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSalesAreaEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSystemContactPersonEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSystemMessageEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCcSystemTOHelper}
 * </p>
 * <p>
 * Description: System TO helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 78 $
 * @date 4.2.2013 17:44:50
 */
@Service
public class BCcSystemTOHelper extends BCcCommonTOHelper {

	@Autowired
	private BCcDocumentTOHelper documentTOHelper;

	/**
	 * Fills {@link BCiSalesAreaOTO}
	 *
	 * @param aSalesAreaOTO TO to fill
	 * @param aSalesAreaEO Source data
	 * @param aSalesAreaResponsibleKamUserEO Source data
	 * @param aSalesAreaResponsibleB2bUserEO Source data
	 * @return TO to fill
	 */
	public BCigdSalesAreaOTO fillSalesAreaOTO(
			BCigdSalesAreaOTO aSalesAreaOTO,
			BCcSalesAreaEO aSalesAreaEO,
			BCcUserEO aSalesAreaResponsibleKamUserEO,
			BCcUserEO aSalesAreaResponsibleB2bUserEO) {

		fillKeyValueOTO(aSalesAreaOTO, aSalesAreaEO.getSalesAreaId(), aSalesAreaEO.getSalesAreaName());
		aSalesAreaOTO.setResponsibleKamUserId(aSalesAreaResponsibleKamUserEO == null ? null : aSalesAreaResponsibleKamUserEO.getUserId());
		aSalesAreaOTO.setResponsibleKamUserName(resolveDisplayName(aSalesAreaResponsibleKamUserEO));
		aSalesAreaOTO.setResponsibleB2bUserId(aSalesAreaResponsibleB2bUserEO == null ? null : aSalesAreaResponsibleB2bUserEO.getUserId());
		aSalesAreaOTO.setResponsibleB2bUserName(resolveDisplayName(aSalesAreaResponsibleB2bUserEO));

		return aSalesAreaOTO;
	}

	/**
	 * Fills {@link BCiUserKeyValueOTO}
	 *
	 * @param aUserKeyValueOTO TO to fill
	 * @param aUserEO User EO
	 * @param aUserRole User role
	 * @param aIncludeUserRole Indicates whether the user role is part of the dispaly name
	 * @return Filled TO
	 */
	public BCigdUserKeyValueOTO fillUserKeyValueOTO(
			BCigdUserKeyValueOTO aUserKeyValueOTO,
			BCcUserEO aUserEO,
			BCnUserRole aUserRole,
			boolean aIncludeUserRole) {

		String displayName = resolveDisplayName(aUserEO);
		displayName = displayName + " (" + BCsLocalizator.getText(aUserRole.getLocalizationKey()) + ")";

		fillKeyValueOTO(aUserKeyValueOTO, aUserEO.getUserId(), displayName);

		aUserKeyValueOTO.setFirstName(aUserEO.getFirstName());
		aUserKeyValueOTO.setLastName(aUserEO.getLastName());
		aUserKeyValueOTO.setUserRole(aUserRole);

		return aUserKeyValueOTO;
	}

	/**
	 * Fills {@link BCiFinancingTypeOTO}
	 *
	 * @param aFinancingTypeOTO TO to fill
	 * @param aFinancingTypeEO Source data
	 * @return filled TO
	 */
	public BCigdFinancingTypeOTO fillFinancingTypeOTO(BCigdFinancingTypeOTO aFinancingTypeOTO, BCcFinancingTypeEO aFinancingTypeEO) {

		fillKeyValueOTO(aFinancingTypeOTO, aFinancingTypeEO.getFinancingTypeId(), aFinancingTypeEO.getFinancingTypeName());
		aFinancingTypeOTO.setCash(!aFinancingTypeEO.isFinancingProviderNecessary());
		aFinancingTypeOTO.setLeasing(aFinancingTypeEO.isLeasing());

		return aFinancingTypeOTO;
	}

	/**
	 * Fills {@link BCiSystemMessageOTO}
	 *
	 * @param aSystemMessageOTO TO to fill
	 * @param aSystemMessageEO Source data
	 * @return Filled TO
	 */
	public BCigdSystemMessageOTO fillSystemMessageOTO(BCigdSystemMessageOTO aSystemMessageOTO, BCcSystemMessageEO aSystemMessageEO) {

		aSystemMessageOTO.setSystemMessageId(aSystemMessageEO.getSystemMessageId());
		aSystemMessageOTO.setSystemMessageCode(aSystemMessageEO.getSystemMessageCode());
		aSystemMessageOTO.setSystemMessageType(aSystemMessageEO.getSystemMessageType());

		return aSystemMessageOTO;
	}

	/**
	 * Fills {@link BCiSystemContactPersonOTO}
	 *
	 * @param aSystemContactPersonOTO TO to fill
	 * @param aSystemContactPersonEO System contact person EO
	 * @return Filled TO
	 */
	public BCigdSystemContactPersonOTO fillSystemContactPersonOTO(
			BCigdSystemContactPersonOTO aSystemContactPersonOTO,
			BCcSystemContactPersonEO aSystemContactPersonEO) {

		String firstName = aSystemContactPersonEO.getFirstName();
		String lastName = aSystemContactPersonEO.getLastName();
		String displayName = BCsCommonUtils.resolveDisplayName(firstName, lastName);
		BCcDocumentEO photoEO = aSystemContactPersonEO.getPhoto();

		BCiImageOTO photoOTO = photoEO == null ? null : documentTOHelper.fillImageOTO(new BCcgdImageOTO(), displayName, displayName, photoEO);

		aSystemContactPersonOTO.setDisplayName(displayName);
		aSystemContactPersonOTO.setFirstName(firstName);
		aSystemContactPersonOTO.setLastName(lastName);
		aSystemContactPersonOTO.setJobName(aSystemContactPersonEO.getJobName());
		aSystemContactPersonOTO.setPhone(aSystemContactPersonEO.getBusinessPhone());
		aSystemContactPersonOTO.setEmail(aSystemContactPersonEO.getEmail());
		aSystemContactPersonOTO.setFax(aSystemContactPersonEO.getFax());
		aSystemContactPersonOTO.setPhoto(photoOTO);

		return aSystemContactPersonOTO;
	}

	/**
	 * Fills {@link BCiKamSalesAreaReportItemOTO}
	 *
	 * @param aKamSalesAreaReportItemOTO TO to fill
	 * @param aZipAssignmentRule zip assignment list
	 * @param aSalesAreaEO sales area EO
	 * @return Filled TO
	 */
	public BCigdKamSalesAreaReportItemOTO fillKamSalesAreaReportItemOTO(
			BCigdKamSalesAreaReportItemOTO aKamSalesAreaReportItemOTO,
			String aZipAssignmentRule,
			BCcSalesAreaEO aSalesAreaEO) {

		aKamSalesAreaReportItemOTO.setSalesAreaName(aSalesAreaEO.getSalesAreaName());
		aKamSalesAreaReportItemOTO.setZipAssignmentRule(aZipAssignmentRule);

		return aKamSalesAreaReportItemOTO;
	}

	/**
	 * Fills {@link BCiKamSalesAreaReportDataOTO}
	 *
	 * @param aKamSalesAreaReportDataOTO TO to fill
	 * @param aKamSalesAreaList kam sales area
	 * @param aMandant mandant
	 * @param aCurrentDate current date
	 * @return Filled TO
	 */
	public BCigdKamSalesAreaReportDataOTO fillKamSalesAreaReportDataOTO(
			BCigdKamSalesAreaReportDataOTO aKamSalesAreaReportDataOTO,
			List<BCiKamSalesAreaReportItemOTO> aKamSalesAreaList,
			BCnMandant aMandant,
			Date aCurrentDate) {

		aKamSalesAreaReportDataOTO.setSalesAreaList(aKamSalesAreaList);
		aKamSalesAreaReportDataOTO.setCurrentDate(aCurrentDate);
		aKamSalesAreaReportDataOTO.setMandantCode(aMandant.getItemCode());

		return aKamSalesAreaReportDataOTO;
	}

	/**
	 * Fills {@link BCigdExternalBankProductOTO}
	 *
	 * @param aExternalBankProductOTO OTO to fill
	 * @param aExternalBankProductEO external bank product EO
	 * @return Filled OTO
	 */
	public BCigdExternalBankProductOTO fillExternalBankProductOTO(
			BCigdExternalBankProductOTO aExternalBankProductOTO,
			BCcExternalBankProductEO aExternalBankProductEO) {

		aExternalBankProductOTO.setExternalBankProductId(aExternalBankProductEO.getExternalBankProductId());
		aExternalBankProductOTO.setBankProductNumber(aExternalBankProductEO.getBankProductNumber());
		aExternalBankProductOTO.setCampaignName(aExternalBankProductEO.getCampaignName());
		aExternalBankProductOTO.setBankProductName(aExternalBankProductEO.getBankProductName());
		aExternalBankProductOTO.setCustomerContractUsageTypes(aExternalBankProductEO.getCustomerContractUsageTypes());
		aExternalBankProductOTO.setVin(aExternalBankProductEO.getVin());
		aExternalBankProductOTO.setAmount(aExternalBankProductEO.getAmount());
		aExternalBankProductOTO.setInvoiceDate(aExternalBankProductEO.getInvoiceDate());

		return aExternalBankProductOTO;
	}

	/**
	 * Fills {@link BCigdExternalBankProductBrowseViewOTO}
	 *
	 * @param aExternalBankProductBrowseViewOTO OTO to fill
	 * @param aExternalBankProductItemList item list
	 * @param aExternalBankProductItemCount item count
	 * @param aExternalBankProductListExportPermissionLevel ...
	 * @return filled OTO
	 */
	public BCigdExternalBankProductBrowseViewOTO fillExternalBankProductBrowseViewOTO(
			BCigdExternalBankProductBrowseViewOTO aExternalBankProductBrowseViewOTO,
			List<BCiExternalBankProductItemOTO> aExternalBankProductItemList,
			Long aExternalBankProductItemCount,
			BCnPermissionLevel aExternalBankProductListExportPermissionLevel) {

		fillBaseDataList(aExternalBankProductBrowseViewOTO, aExternalBankProductItemList, aExternalBankProductItemCount);

		aExternalBankProductBrowseViewOTO.setExternalBankProductListExportPermissionLevel(aExternalBankProductListExportPermissionLevel);

		return aExternalBankProductBrowseViewOTO;
	}
}
