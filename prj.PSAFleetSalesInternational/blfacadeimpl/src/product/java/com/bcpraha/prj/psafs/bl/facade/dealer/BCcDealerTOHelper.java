package com.bcpraha.prj.psafs.bl.facade.dealer;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCcgdKeyValueOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.to.dealer.BCiDealerDocumentItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.dealer.BCiDealerItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.dealer.BCiDealerPersonItemOTO;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonTOHelper;
import com.bcpraha.prj.psafs.bl.facade.resource.BCcDocumentTOHelper;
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
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiSalesAreaAssigmentOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCnSalesAreaAssigmentType;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerDocumentEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerPersonEO;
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
	 * @param aResponsibleZoneManagerUserEO Source data
	 * @param aSalesAreaOTO the sales area OTO
	 * @param aMarketFieldPermissionLevel market field permission level
	 * @param aMandantFieldPermissionLevel mandant field permission level
	 * @return Filled TO
	 */
	public BCigdDealerInfoOTO fillDealerInfoOTO(
			BCigdDealerInfoOTO aDealerInfoOTO,
			BCcDealerEO aDealerEO,
			BCcUserEO aResponsibleZoneManagerUserEO,
			BCiKeyValueOTO<BCcDataId, String> aSalesAreaOTO,
			BCnPermissionLevel aMarketFieldPermissionLevel,
			BCnPermissionLevel aMandantFieldPermissionLevel) {

		fillMarketMandantContextAwareOTO(aDealerInfoOTO, aDealerEO, aMarketFieldPermissionLevel, aMandantFieldPermissionLevel);

		BCcDealerEO mainDealerEO = aDealerEO.getMainDealer();
		BCcSalesAreaEO salesAreaEO = aDealerEO.getFinalSalesArea();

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

		aDealerInfoOTO.setDealerId(aDealerEO.getDealerId());
		aDealerInfoOTO.setDealer(dealerOTO);
		aDealerInfoOTO.setMainDealer(mainDealerOTO);
		aDealerInfoOTO.setActive(aDealerEO.isActive());
		aDealerInfoOTO.setMandantDealer(false);
		aDealerInfoOTO.setDealerNumber(aDealerEO.getDealerNumber());
		aDealerInfoOTO.setWebDacNumber(aDealerEO.getWebDacNumber());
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
		aDealerInfoOTO.setSalesArea(aSalesAreaOTO);
		aDealerInfoOTO.setSalesAreaName(resolveSalesAreaName(salesAreaEO, false));
		aDealerInfoOTO.setResponsibleZoneManagerUserId(aResponsibleZoneManagerUserEO == null ? null
				: aResponsibleZoneManagerUserEO.getUserId());
		aDealerInfoOTO.setResponsibleZoneManagerUserName(resolveDisplayName(aResponsibleZoneManagerUserEO));
		aDealerInfoOTO.setUsedCarDealerTypeName(null);

		aDealerInfoOTO.setViewUsedCarDealerTypeNamePermissionLevel(BCnPermissionLevel.HIDDEN);

		return aDealerInfoOTO;
	}

	/**
	 * Fills {@link BCiDealerDetailOTO}
	 *
	 * @param aDealerDetailOTO TO to fill
	 * @param aDealerEO Source data
	 * @param aResponsibleZoneManagerUserEO Source data
	 * @param aSalesAreaOTO the sales area OTO
	 * @param aIsScoringToolSupported Scoring Tool
	 * @param aViewDealerContactListPermissionLevel Permission level
	 * @param aViewDealerPersonListPermissionLevel Permission level
	 * @param aViewDealerDocumentListPermissionLevel Permission level
	 * @param aViewDealerCareDataPermissionLevel Permission level
	 * @param aMarketFieldPermissionLevel Permission level
	 * @param aMandantFieldPermissionLevel Permission level
	 * @return Filled TO
	 */
	public BCigdDealerDetailOTO fillDealerDetailOTO(
			BCigdDealerDetailOTO aDealerDetailOTO,
			BCcDealerEO aDealerEO,
			BCcUserEO aResponsibleZoneManagerUserEO,
			BCiKeyValueOTO<BCcDataId, String> aSalesAreaOTO,
			Boolean aIsScoringToolSupported,
			BCnPermissionLevel aViewDealerContactListPermissionLevel,
			BCnPermissionLevel aViewDealerPersonListPermissionLevel,
			BCnPermissionLevel aViewDealerDocumentListPermissionLevel,
			BCnPermissionLevel aViewDealerCareDataPermissionLevel,
			BCnPermissionLevel aMarketFieldPermissionLevel,
			BCnPermissionLevel aMandantFieldPermissionLevel) {

		fillDealerInfoOTO(
				aDealerDetailOTO,
				aDealerEO,
				aResponsibleZoneManagerUserEO,
				aSalesAreaOTO,
				aMarketFieldPermissionLevel,
				aMandantFieldPermissionLevel);

		aDealerDetailOTO.setIsScoringToolSupported(aIsScoringToolSupported);

		aDealerDetailOTO.setChangeTimestamp(aDealerEO.getChangeTimestamp());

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
	 * @param aSalesAreaOTO assigment OTO
	 * @param aPreferredSalesAreaOTO assigment OTO
	 * @param aResponsibleZoneManagerUserEO Source data
	 * @param aIsScoringToolSupportedFieldPermissionLevel Permission level
	 * @param aDealerCareDataModificationPermissionLevel Permission level
	 * @return Filled TO
	 */
	public BCigdDealerCareDataOTO fillDealerCareDataOTO(
			BCigdDealerCareDataOTO aDealerCareDataOTO,
			BCcDealerEO aDealerEO,
			BCiSalesAreaAssigmentOTO aSalesAreaOTO,
			BCiSalesAreaAssigmentOTO aPreferredSalesAreaOTO,
			BCcUserEO aResponsibleZoneManagerUserEO,
			BCnPermissionLevel aIsScoringToolSupportedFieldPermissionLevel,
			BCnPermissionLevel aDealerCareDataModificationPermissionLevel) {

		BCcSalesAreaEO preferredSalesAreaEO = aDealerEO.getPreferredSalesArea();

		BCnSalesAreaAssigmentType salesAreaTypeAssigmentType =
				preferredSalesAreaEO == null ? BCnSalesAreaAssigmentType.DEFAULT : BCnSalesAreaAssigmentType.MANUALLY;

		aDealerCareDataOTO.setDealerId(aDealerEO.getDealerId());
		aDealerCareDataOTO.setSalesArea(aSalesAreaOTO);
		aDealerCareDataOTO.setPreferredSalesArea(aPreferredSalesAreaOTO);
		aDealerCareDataOTO.setSalesAreaAssigmentType(salesAreaTypeAssigmentType);
		aDealerCareDataOTO.setResponsibleZoneManagerUserName(resolveDisplayName(aResponsibleZoneManagerUserEO));
		aDealerCareDataOTO.setIsScoringToolSupported(aDealerEO.isScoringToolSupported());
		aDealerCareDataOTO.setChangeTimestamp(aDealerEO.getChangeTimestamp());

		aDealerCareDataOTO.setIsScoringToolSupportedFieldPermissionLevel(aIsScoringToolSupportedFieldPermissionLevel);
		aDealerCareDataOTO.setDealerCareDataModificationPermissionLevel(aDealerCareDataModificationPermissionLevel);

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
		BCcUserEO userEO = aDealerPersonEO.getUser();

		aDealerPersonInfoOTO.setDealerPersonId(aDealerPersonEO.getDealerPersonId());
		aDealerPersonInfoOTO.setSalutation(salutationOTO);
		aDealerPersonInfoOTO.setFirstName(aDealerPersonEO.getFirstName());
		aDealerPersonInfoOTO.setLastName(aDealerPersonEO.getLastName());
		aDealerPersonInfoOTO.setEmail(aDealerPersonEO.getEmail());
		aDealerPersonInfoOTO.setPhone(aDealerPersonEO.getPhone());
		aDealerPersonInfoOTO.setMobile(aDealerPersonEO.getMobile());
		aDealerPersonInfoOTO.setJob(jobOTO);
		aDealerPersonInfoOTO.setActive(aDealerPersonEO.isActive());
		aDealerPersonInfoOTO.setSsoUserIdent(userEO == null ? null : userEO.getUserIdent());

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
