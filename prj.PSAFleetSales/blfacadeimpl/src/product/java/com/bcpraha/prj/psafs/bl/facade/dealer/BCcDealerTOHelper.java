package com.bcpraha.prj.psafs.bl.facade.dealer;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCcgdKeyValueOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.system.BCnSalesAreaType;
import com.bcpraha.prj.psafs.bl.common.to.dealer.BCiDealerDocumentItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.dealer.BCiDealerItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.dealer.BCiDealerPersonItemOTO;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonTOHelper;
import com.bcpraha.prj.psafs.bl.facade.resource.BCcDocumentTOHelper;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiOtherMandantDataLinksOTO;
import com.bcpraha.prj.psafs.bl.facade.to.dealer.BCiDealerBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.dealer.BCiDealerCareDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.dealer.BCiDealerDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.dealer.BCiDealerInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.dealer.BCiDealerPersonDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.dealer.BCiDealerPersonInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.dealer.BCigdDealerBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.dealer.BCigdDealerCareDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.dealer.BCigdDealerDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.dealer.BCigdDealerDocumentBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.dealer.BCigdDealerInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.dealer.BCigdDealerPersonBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.dealer.BCigdDealerPersonDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.dealer.BCigdDealerPersonInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.resource.BCiDataDocumentDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.resource.BCigdDataDocumentDetailOTO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerDocumentEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerPersonEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcUsedCarDealerTypeEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcExternalSsoUserEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcJobEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSalesAreaEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSalutationEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCcDealerTOHelper}
 * </p>
 * <p>
 * Description: Dealer TO helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev$
 * @date 4.2.2013 17:44:50
 */
@Service
public class BCcDealerTOHelper extends BCcCommonTOHelper {

	@Autowired
	private BCcDocumentTOHelper documentTOHelper;

	/**
	 * Fills {@link BCiDealerBrowseViewOTO}
	 *
	 * @param aDealerBrowseViewOTO TO to fill
	 * @param aDealerList List of dealer items
	 * @param aTotalCount total count
	 * @param aDealerListExportPermissionLevel permission level
	 * @return Filled TO
	 */
	public BCigdDealerBrowseViewOTO fillDealerBrowseViewOTO(
			BCigdDealerBrowseViewOTO aDealerBrowseViewOTO,
			List<BCiDealerItemOTO> aDealerList,
			Long aTotalCount,
			BCnPermissionLevel aDealerListExportPermissionLevel) {

		fillBaseDataList(aDealerBrowseViewOTO, aDealerList, aTotalCount);
		aDealerBrowseViewOTO.setDealerListExportPermissionLevel(aDealerListExportPermissionLevel);

		return aDealerBrowseViewOTO;
	}

	/**
	 * Fills {@link BCiDealerInfoOTO}
	 *
	 * @param aDealerInfoOTO TO to fill
	 * @param aDealerEO Source data
	 * @param aSalesAreaResponsibleKamUserEO Source data
	 * @param aSalesAreaResponsibleB2bUserEO Source data
	 * @param aViewUsedCarDealerTypeNamePermissionLevel the permission level
	 * @return Filled TO
	 */
	public BCigdDealerInfoOTO fillDealerInfoOTO(
			BCigdDealerInfoOTO aDealerInfoOTO,
			BCcDealerEO aDealerEO,
			BCcUserEO aSalesAreaResponsibleKamUserEO,
			BCcUserEO aSalesAreaResponsibleB2bUserEO,
			BCnPermissionLevel aViewUsedCarDealerTypeNamePermissionLevel) {

		BCcDealerEO mainDealerEO = aDealerEO.getMainDealer();
		BCcSalesAreaEO kamSalesAreaEO = aDealerEO.getFinalKamSalesArea();
		BCcSalesAreaEO salesAreaEO = aDealerEO.getFinalSalesArea();
		BCcUsedCarDealerTypeEO usedCarDealerTypeEO = aDealerEO.getUsedCarDealerType();

		String streetAndNumber = BCsCommonUtils.resolveStreetAndNumber(aDealerEO.getStreet(), aDealerEO.getStreetNumber());
		String zipAndCity = BCsCommonUtils.resolveZipAndCity(aDealerEO.getZip(), aDealerEO.getCity());

		String dealerNameAndNumber = BCsCommonUtils.resolveDealerNameAndNumber(aDealerEO.getDealerName(), aDealerEO.getDealerNumber());
		BCiKeyValueOTO<BCcDataId, String> dealerOTO = fillKeyValueOTO(
				new BCcgdKeyValueOTO<>(),
				aDealerEO.getDealerId(),
				dealerNameAndNumber);

		BCiKeyValueOTO<BCcDataId, String> mainDealerOTO;
		if (mainDealerEO == null) {
			mainDealerOTO = null;
		}
		else {
			String mainDealerNameAndNumber = BCsCommonUtils.resolveDealerNameAndNumber(
					mainDealerEO.getDealerName(),
					mainDealerEO.getDealerNumber());
			mainDealerOTO = fillKeyValueOTO(new BCcgdKeyValueOTO<>(), mainDealerEO.getDealerId(), mainDealerNameAndNumber);
		}

		BCiKeyValueOTO<BCcDataId, String> kamSalesArea = createLibraryItemOTO(kamSalesAreaEO);
		BCiKeyValueOTO<BCcDataId, String> salesArea = createLibraryItemOTO(salesAreaEO);

		aDealerInfoOTO.setDealerId(aDealerEO.getDealerId());
		aDealerInfoOTO.setDealer(dealerOTO);
		aDealerInfoOTO.setMainDealer(mainDealerOTO);
		aDealerInfoOTO.setActive(aDealerEO.isActive());
		aDealerInfoOTO.setMandantDealer(aDealerEO.isMandantDealer());
		aDealerInfoOTO.setDealerNumber(aDealerEO.getDealerNumber());
		aDealerInfoOTO.setDealerName(aDealerEO.getDealerName());
		aDealerInfoOTO.setStreet(aDealerEO.getStreet());
		aDealerInfoOTO.setStreetNumber(aDealerEO.getStreetNumber());
		aDealerInfoOTO.setStreetAndNumber(streetAndNumber);
		aDealerInfoOTO.setCity(aDealerEO.getCity());
		aDealerInfoOTO.setZip(aDealerEO.getZip());
		aDealerInfoOTO.setZipAndCity(zipAndCity);
		aDealerInfoOTO.setPhone(aDealerEO.getPhone());
		aDealerInfoOTO.setFax(aDealerEO.getFax());
		aDealerInfoOTO.setMobile(aDealerEO.getMobile());
		aDealerInfoOTO.setEmail(aDealerEO.getEmail());
		aDealerInfoOTO.setWww(aDealerEO.getWww());
		aDealerInfoOTO.setKamSalesArea(kamSalesArea);
		aDealerInfoOTO.setKamSalesAreaName(kamSalesAreaEO == null ? null : kamSalesAreaEO.getSalesAreaName());
		aDealerInfoOTO.setSalesArea(salesArea);
		aDealerInfoOTO.setSalesAreaName(salesAreaEO == null ? null : salesAreaEO.getSalesAreaName());
		aDealerInfoOTO.setResponsibleSalesAreaKamUserId(aSalesAreaResponsibleKamUserEO == null ? null
				: aSalesAreaResponsibleKamUserEO.getUserId());
		aDealerInfoOTO.setResponsibleSalesAreaKamUserName(resolveDisplayName(aSalesAreaResponsibleKamUserEO));
		aDealerInfoOTO.setResponsibleSalesAreaB2bUserId(aSalesAreaResponsibleB2bUserEO == null ? null
				: aSalesAreaResponsibleB2bUserEO.getUserId());
		aDealerInfoOTO.setResponsibleSalesAreaB2bUserName(resolveDisplayName(aSalesAreaResponsibleB2bUserEO));
		aDealerInfoOTO.setUsedCarDealerTypeName(usedCarDealerTypeEO == null ? null : usedCarDealerTypeEO.getUsedCarDealerTypeName());

		aDealerInfoOTO.setViewUsedCarDealerTypeNamePermissionLevel(aViewUsedCarDealerTypeNamePermissionLevel);

		return aDealerInfoOTO;
	}

	/**
	 * Fills {@link BCiDealerDetailOTO}
	 *
	 * @param aDealerDetailOTO TO to fill
	 * @param aDealerEO Source data
	 * @param aSalesAreaResponsibleKamUserEO Source data
	 * @param aSalesAreaResponsibleB2bUserEO Source data
	 * @param aOtherMandantDealerLinksOTO the list of links to the dealer data of the other mandant
	 * @param aDealerModificationPermissionLevel Permission level
	 * @param aViewDealerContactListPermissionLevel Permission level
	 * @param aViewDealerPersonListPermissionLevel Permission level
	 * @param aViewDealerDocumentListPermissionLevel Permission level
	 * @param aViewDealerCareDataPermissionLevel Permission level
	 * @param aViewUsedCarDealerTypeNamePermissionLevel Permission level
	 * @return Filled TO
	 */
	public BCigdDealerDetailOTO fillDealerDetailOTO(
			BCigdDealerDetailOTO aDealerDetailOTO,
			BCcDealerEO aDealerEO,
			BCcUserEO aSalesAreaResponsibleKamUserEO,
			BCcUserEO aSalesAreaResponsibleB2bUserEO,
			BCiOtherMandantDataLinksOTO<BCiDealerInfoOTO> aOtherMandantDealerLinksOTO,
			BCnPermissionLevel aDealerModificationPermissionLevel,
			BCnPermissionLevel aViewDealerContactListPermissionLevel,
			BCnPermissionLevel aViewDealerPersonListPermissionLevel,
			BCnPermissionLevel aViewDealerDocumentListPermissionLevel,
			BCnPermissionLevel aViewDealerCareDataPermissionLevel,
			BCnPermissionLevel aViewUsedCarDealerTypeNamePermissionLevel) {

		fillDealerInfoOTO(
				aDealerDetailOTO,
				aDealerEO,
				aSalesAreaResponsibleKamUserEO,
				aSalesAreaResponsibleB2bUserEO,
				aViewUsedCarDealerTypeNamePermissionLevel);

		aDealerDetailOTO.setOtherMandantDealerLinks(aOtherMandantDealerLinksOTO);
		aDealerDetailOTO.setChangeTimestamp(aDealerEO.getChangeTimestamp());

		aDealerDetailOTO.setDealerModificationPermissionLevel(aDealerModificationPermissionLevel);
		aDealerDetailOTO.setViewDealerContactListPermissionLevel(aViewDealerContactListPermissionLevel);
		aDealerDetailOTO.setViewDealerPersonListPermissionLevel(aViewDealerPersonListPermissionLevel);
		aDealerDetailOTO.setViewDealerDocumentListPermissionLevel(aViewDealerDocumentListPermissionLevel);
		aDealerDetailOTO.setViewDealerCareDataPermissionLevel(aViewDealerCareDataPermissionLevel);

		return aDealerDetailOTO;
	}

	/**
	 * Fills {@link BCiDealerCareDataOTO}
	 *
	 * @param aDealerCareDataOTO TO to fill
	 * @param aDealerEO Source data
	 * @param aSalesAreaResponsibleKamUserEO Source data
	 * @param aSalesAreaResponsibleB2bUserEO Source data
	 * @param aDealerCareDataModificationPermissionLevel Permission level
	 * @param aKamSalesAreaGenerationReportPermissionLevel Permission level
	 * @return Filled TO
	 */
	public BCigdDealerCareDataOTO fillDealerCareDataOTO(
			BCigdDealerCareDataOTO aDealerCareDataOTO,
			BCcDealerEO aDealerEO,
			BCcUserEO aSalesAreaResponsibleKamUserEO,
			BCcUserEO aSalesAreaResponsibleB2bUserEO,
			BCnPermissionLevel aDealerCareDataModificationPermissionLevel,
			BCnPermissionLevel aKamSalesAreaGenerationReportPermissionLevel) {

		BCcSalesAreaEO preferredSalesAreaEO = aDealerEO.getPreferredSalesArea();

		BCcSalesAreaEO kamSalesAreaEO = aDealerEO.getKamSalesArea();
		BCcSalesAreaEO preferredKamSalesAreaEO = aDealerEO.getPreferredKamSalesArea();

		BCiKeyValueOTO<BCcDataId, String> salesAreaOTO = createLibraryItemOTO(aDealerEO.getSalesArea());
		BCiKeyValueOTO<BCcDataId, String> preferredSalesAreaOTO = createLibraryItemOTO(preferredSalesAreaEO);
		BCiKeyValueOTO<BCcDataId, String> kamSalesAreaOTO = createLibraryItemOTO(kamSalesAreaEO);
		BCiKeyValueOTO<BCcDataId, String> preferredKamSalesAreaOTO = createLibraryItemOTO(preferredKamSalesAreaEO);

		BCnSalesAreaType salesAreaType = preferredSalesAreaEO == null ? BCnSalesAreaType.DEFAULT : BCnSalesAreaType.MANUALLY;
		BCnSalesAreaType kamSalesAreaType = preferredKamSalesAreaEO == null ? BCnSalesAreaType.DEFAULT : BCnSalesAreaType.MANUALLY;

		aDealerCareDataOTO.setDealerId(aDealerEO.getDealerId());
		aDealerCareDataOTO.setSalesArea(salesAreaOTO);
		aDealerCareDataOTO.setPreferredSalesArea(preferredSalesAreaOTO);
		aDealerCareDataOTO.setSalesAreaType(salesAreaType);
		aDealerCareDataOTO.setKamSalesArea(kamSalesAreaOTO);
		aDealerCareDataOTO.setPreferredKamSalesArea(preferredKamSalesAreaOTO);
		aDealerCareDataOTO.setKamSalesAreaType(kamSalesAreaType);
		aDealerCareDataOTO.setResponsibleSalesAreaKamUserName(resolveDisplayName(aSalesAreaResponsibleKamUserEO));
		aDealerCareDataOTO.setResponsibleSalesAreaB2bUserName(resolveDisplayName(aSalesAreaResponsibleB2bUserEO));
		aDealerCareDataOTO.setChangeTimestamp(aDealerEO.getChangeTimestamp());

		aDealerCareDataOTO.setDealerCareDataModificationPermissionLevel(aDealerCareDataModificationPermissionLevel);
		aDealerCareDataOTO.setKamSalesAreaGenerationReportPermissionLevel(aKamSalesAreaGenerationReportPermissionLevel);

		return aDealerCareDataOTO;
	}

	/**
	 * Fills {@link BCiDealerBrowseViewOTO}
	 *
	 * @param aDealerPersonBrowseViewOTO TO to fill
	 * @param aDealerPersonItemList List of dealer's person items
	 * @param aDealerPersonCount count
	 * @param aDealerPersonsModificationPermissionLevel permission level
	 * @param aDealerPersonListExportPermissionLevel permission level
	 * @return Filled TO
	 */
	public BCigdDealerPersonBrowseViewOTO fillDealerPersonBrowseViewOTO(
			BCigdDealerPersonBrowseViewOTO aDealerPersonBrowseViewOTO,
			List<BCiDealerPersonItemOTO> aDealerPersonItemList,
			Long aDealerPersonCount, BCnPermissionLevel aDealerPersonsModificationPermissionLevel,
			BCnPermissionLevel aDealerPersonListExportPermissionLevel) {

		fillBaseDataList(aDealerPersonBrowseViewOTO, aDealerPersonItemList, aDealerPersonCount);

		aDealerPersonBrowseViewOTO.setDealerPersonsModificationPermissionLevel(aDealerPersonsModificationPermissionLevel);
		aDealerPersonBrowseViewOTO.setDealerPersonListExportPermissionLevel(aDealerPersonListExportPermissionLevel);

		return aDealerPersonBrowseViewOTO;
	}

	/**
	 * Fills {@link BCiDealerPersonInfoOTO}
	 *
	 * @param aDealerPersonInfoOTO TO to fill
	 * @param aDealerPersonEO Source data
	 * @return Filled TO
	 */
	public BCigdDealerPersonInfoOTO fillDealerPersonInfoOTO(
			BCigdDealerPersonInfoOTO aDealerPersonInfoOTO,
			BCcDealerPersonEO aDealerPersonEO) {

		BCcSalutationEO salutationEO = aDealerPersonEO.getSalutation();
		BCcJobEO jobEO = aDealerPersonEO.getJob();

		BCiKeyValueOTO<BCcDataId, String> salutationOTO = createLibraryItemOTO(salutationEO);
		BCiKeyValueOTO<BCcDataId, String> jobOTO = createLibraryItemOTO(jobEO);
		BCcExternalSsoUserEO ssoUserEO = aDealerPersonEO.getExternalSsoUser();

		aDealerPersonInfoOTO.setDealerPersonId(aDealerPersonEO.getDealerPersonId());
		aDealerPersonInfoOTO.setSalutation(salutationOTO);
		aDealerPersonInfoOTO.setFirstName(aDealerPersonEO.getFirstName());
		aDealerPersonInfoOTO.setLastName(aDealerPersonEO.getLastName());
		aDealerPersonInfoOTO.setEmail(aDealerPersonEO.getEmail());
		aDealerPersonInfoOTO.setPhone(aDealerPersonEO.getPhone());
		aDealerPersonInfoOTO.setMobile(aDealerPersonEO.getMobile());
		aDealerPersonInfoOTO.setJob(jobOTO);
		aDealerPersonInfoOTO.setActive(aDealerPersonEO.isActive());
		aDealerPersonInfoOTO.setSsoUserIdent(ssoUserEO == null ? null : ssoUserEO.getUserIdent());

		return aDealerPersonInfoOTO;
	}

	/**
	 * Fills {@link BCiDealerPersonDetailOTO}
	 *
	 * @param aDealerPersonDetailOTO TO to fill
	 * @param aDealerPersonEO Source data
	 * @param aDealerPersonModificationPermissionLevel Permission level
	 * @return Filled TO
	 */
	public BCigdDealerPersonDetailOTO fillDealerPersonDetailOTO(
			BCigdDealerPersonDetailOTO aDealerPersonDetailOTO,
			BCcDealerPersonEO aDealerPersonEO,
			BCnPermissionLevel aDealerPersonModificationPermissionLevel) {

		this.fillDealerPersonInfoOTO(aDealerPersonDetailOTO, aDealerPersonEO);

		aDealerPersonDetailOTO.setChangeTimestamp(aDealerPersonEO.getChangeTimestamp());

		aDealerPersonDetailOTO.setDealerPersonModificationPermissionLevel(aDealerPersonModificationPermissionLevel);
		return aDealerPersonDetailOTO;
	}

	/**
	 * Fills {@link BCiDealerDocumentItemOTO}
	 *
	 * @param aDealerDocumentBrowseViewOTO TO to fill
	 * @param aDealerDocumentItemList Browse data for the "data" document
	 * @param aDealerDocumentItemCount count
	 * @param aDealerDocumentCreationPermissionLevel Document creation permission level
	 * @param aDealerDocumentListExportPermissionLevel Document list export permission level
	 * @return Filled TO
	 */
	public BCigdDealerDocumentBrowseViewOTO fillDealerDocumentBrowseViewOTO(
			BCigdDealerDocumentBrowseViewOTO aDealerDocumentBrowseViewOTO,
			List<BCiDealerDocumentItemOTO> aDealerDocumentItemList,
			Long aDealerDocumentItemCount,
			BCnPermissionLevel aDealerDocumentCreationPermissionLevel,
			BCnPermissionLevel aDealerDocumentListExportPermissionLevel) {

		documentTOHelper.fillDataDocumentBrowseViewOTO(
				aDealerDocumentBrowseViewOTO,
				aDealerDocumentItemList,
				aDealerDocumentItemCount,
				aDealerDocumentCreationPermissionLevel,
				aDealerDocumentListExportPermissionLevel);

		return aDealerDocumentBrowseViewOTO;
	}

	/**
	 * Fills {@link BCiDataDocumentDetailOTO}
	 *
	 * @param aDealerDocumentDetailOTO TO to fill
	 * @param aDealerDocumentEO Data document EO
	 * @param aDealerDocumentModificationPermissionLevel Permission level
	 * @param aDealerDocumentDeletionPermissionLevel Permission level
	 * @return Filled TO
	 */
	public BCigdDataDocumentDetailOTO fillDealerDocumentDetailOTO(
			BCigdDataDocumentDetailOTO aDealerDocumentDetailOTO,
			BCcDealerDocumentEO aDealerDocumentEO,
			BCnPermissionLevel aDealerDocumentModificationPermissionLevel,
			BCnPermissionLevel aDealerDocumentDeletionPermissionLevel) {

		documentTOHelper.fillDataDocumentDetailOTO(
				aDealerDocumentDetailOTO,
				aDealerDocumentEO,
				aDealerDocumentModificationPermissionLevel,
				aDealerDocumentDeletionPermissionLevel);

		return aDealerDocumentDetailOTO;
	}

	/**
	 * Fills {@link BCiDataDocumentDetailOTO}
	 *
	 * @param aDealerDocumentDetailOTO TO to fill
	 * @param aDealerDocumentModificationPermissionLevel Permission level
	 * @param aDealerDocumentDeletionPermissionLevel Permission level
	 * @return Filled TO
	 */
	public BCigdDataDocumentDetailOTO fillDealerDocumentDetailOTOForNewDealerDocument(
			BCigdDataDocumentDetailOTO aDealerDocumentDetailOTO,
			BCnPermissionLevel aDealerDocumentModificationPermissionLevel,
			BCnPermissionLevel aDealerDocumentDeletionPermissionLevel) {

		documentTOHelper.fillDataDocumentDetailOTOForNewDataDocument(
				aDealerDocumentDetailOTO,
				aDealerDocumentModificationPermissionLevel,
				aDealerDocumentDeletionPermissionLevel);

		return aDealerDocumentDetailOTO;
	}

}
