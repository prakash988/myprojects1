package com.bcpraha.prj.sdsc.bl.facade.participation;

import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.common.salesman.BCnSalesmanType;
import com.bcpraha.prj.sdsc.bl.common.to.participation.BCiUserItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.common.BCcCommonTOHelper;
import com.bcpraha.prj.sdsc.bl.facade.to.participation.BCiTocContextDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.participation.BCiTocUserAgreementOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.participation.BCiTocUserSummaryOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.participation.BCiUserBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.participation.BCigdTocContextDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.participation.BCigdTocDealerAgreementOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.participation.BCigdTocUserAgreementOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.participation.BCigdTocUserSummaryOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.participation.BCigdUserBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.participation.report.BCiUserReportDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.participation.report.BCiUserReportItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.participation.report.BCigdUserReportDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.participation.report.BCigdUserReportItemOTO;
import com.bcpraha.prj.sdsc.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.sdsc.dal.eo.participation.BCcAgreementEO;
import com.bcpraha.prj.sdsc.dal.eo.participation.BCcDealerAgreementEO;
import com.bcpraha.prj.sdsc.dal.eo.participation.BCcUserAgreementEO;
import com.bcpraha.prj.sdsc.dal.eo.salesman.BCcSalesmanEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcDistrictEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcExternalDwhUserEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcExternalGsDealerEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcExternalGsDealerSalesTargetEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcRegionEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcUserSessionEO;

/**
 * <p>
 * Title: {@link BCcParticipationTOHelper}
 * </p>
 * <p>
 * Description: Participation TO helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 15.01.2019 16:36
 */
@Service
public class BCcParticipationTOHelper extends BCcCommonTOHelper {

	/**
	 * Fills {@link BCiTocContextDataOTO}
	 *
	 * @param aTocContextDataOTO TO to fill
	 * @param aAgreementEO agreement
	 * @return filled TO
	 */
	public BCigdTocContextDataOTO fillTocContextDataOTO(BCigdTocContextDataOTO aTocContextDataOTO, BCcAgreementEO aAgreementEO) {

		aTocContextDataOTO.setTocCode(aAgreementEO != null ? aAgreementEO.getAgreementCode() : null);

		return aTocContextDataOTO;
	}

	/**
	 * Fills {@link BCiTocUserAgreementOTO}
	 *
	 * @param aTocUserAgreementOTO TO to fill
	 * @param aUserEO user EO
	 * @param aExternalDwhUserEO external dwh user EO
	 * @param aSalesmanEO salesman EO
	 * @param aAgreementEO agreement EO
	 * @param aUserAgreementEO user agreement
	 * @param aAvailableSalesmanTypeList available salesman type list
	 * @param aSeatSalesmanNumberFieldViewingPermissionLevel permission level
	 * @param aSalesmanTypeModificationPermissionLevel permission level
	 * @param aSalesmanRegistrationPermissionLevel permission level
	 * @param aTocAcceptancePermissionLevel permission level
	 * @param aTocRejectionPermissionLevel permission level
	 * @return filled TO
	 */
	public BCigdTocUserAgreementOTO fillTocUserAgreementOTO(
			BCigdTocUserAgreementOTO aTocUserAgreementOTO,
			BCcUserEO aUserEO,
			BCcExternalDwhUserEO aExternalDwhUserEO,
			BCcSalesmanEO aSalesmanEO,
			BCcAgreementEO aAgreementEO,
			BCcUserAgreementEO aUserAgreementEO,
			List<BCnSalesmanType> aAvailableSalesmanTypeList,
			BCnPermissionLevel aSeatSalesmanNumberFieldViewingPermissionLevel,
			BCnPermissionLevel aSalesmanTypeModificationPermissionLevel,
			BCnPermissionLevel aSalesmanRegistrationPermissionLevel,
			BCnPermissionLevel aTocAcceptancePermissionLevel,
			BCnPermissionLevel aTocRejectionPermissionLevel) {

		aTocUserAgreementOTO.setDisplayName(resolveDisplayName(aUserEO, false, false));
		aTocUserAgreementOTO.setChangeTimestamp(aUserEO.getChangeTimestamp());
		aTocUserAgreementOTO.setSaleCompetitionEmail(aUserEO.getSalesCompetitionEmail());
		aTocUserAgreementOTO.setAgreementId(aAgreementEO != null ? aAgreementEO.getAgreementId() : null);
		aTocUserAgreementOTO.setTocAccepted(aUserAgreementEO != null);
		aTocUserAgreementOTO.setSeatSalesmanNumber(aExternalDwhUserEO != null ? aExternalDwhUserEO.getSalesmanNumber() : null);
		aTocUserAgreementOTO.setSalesmanType(aSalesmanEO != null ? aSalesmanEO.getSalesmanType() : null);
		aTocUserAgreementOTO.setAvailableSalesmanTypeList(aAvailableSalesmanTypeList);

		aTocUserAgreementOTO.setSeatSalesmanNumberFieldViewingPermissionLevel(aSeatSalesmanNumberFieldViewingPermissionLevel);
		aTocUserAgreementOTO.setSalesmanTypeModificationPermissionLevel(aSalesmanTypeModificationPermissionLevel);
		aTocUserAgreementOTO.setSalesmanRegistrationPermissionLevel(aSalesmanRegistrationPermissionLevel);
		aTocUserAgreementOTO.setTocAcceptancePermissionLevel(aTocAcceptancePermissionLevel);
		aTocUserAgreementOTO.setTocRejectionPermissionLevel(aTocRejectionPermissionLevel);

		return aTocUserAgreementOTO;
	}

	/**
	 * Fills {@link BCiTocUserSummaryOTO}
	 *
	 * @param aTocUserSummaryOTO TO to fill
	 * @param aUserEO the user
	 * @param aExternalDwhUserEO the external user
	 * @param aSalesmanEO the salesman
	 * @param aUserAgreementEO the user agreement
	 * @param aSeatSalesmanNumberFieldViewingPermissionLevel permission level
	 * @param aSalesmanTypeFieldViewingPermissionLevel permission level
	 * @param aSaleCompetitionEmailModificationPermissionLevel permission level
	 * @param aTocRejectionPermissionLevel permission level
	 * @return filled TO
	 */
	public BCigdTocUserSummaryOTO fillTocUserSummaryOTO(
			BCigdTocUserSummaryOTO aTocUserSummaryOTO,
			BCcUserEO aUserEO,
			BCcExternalDwhUserEO aExternalDwhUserEO,
			BCcSalesmanEO aSalesmanEO,
			BCcUserAgreementEO aUserAgreementEO,
			BCnPermissionLevel aSeatSalesmanNumberFieldViewingPermissionLevel,
			BCnPermissionLevel aSalesmanTypeFieldViewingPermissionLevel,
			BCnPermissionLevel aSaleCompetitionEmailModificationPermissionLevel,
			BCnPermissionLevel aTocRejectionPermissionLevel) {

		aTocUserSummaryOTO.setDisplayName(resolveDisplayName(aUserEO, false, false));
		aTocUserSummaryOTO.setChangeTimestamp(aUserEO.getChangeTimestamp());
		aTocUserSummaryOTO.setSaleCompetitionEmail(aUserEO.getSalesCompetitionEmail());
		aTocUserSummaryOTO.setTocAccepted(aUserAgreementEO != null);
		aTocUserSummaryOTO.setTocAcceptanceDate(aUserAgreementEO != null ? aUserAgreementEO.getAcceptanceDate() : null);
		aTocUserSummaryOTO.setSeatSalesmanNumber(aExternalDwhUserEO != null ? aExternalDwhUserEO.getSalesmanNumber() : null);
		aTocUserSummaryOTO.setSalesmanType(aSalesmanEO != null ? aSalesmanEO.getSalesmanType() : null);

		aTocUserSummaryOTO.setSeatSalesmanNumberFieldViewingPermissionLevel(aSeatSalesmanNumberFieldViewingPermissionLevel);
		aTocUserSummaryOTO.setSalesmanTypeFieldViewingPermissionLevel(aSalesmanTypeFieldViewingPermissionLevel);
		aTocUserSummaryOTO.setSaleCompetitionEmailModificationPermissionLevel(aSaleCompetitionEmailModificationPermissionLevel);
		aTocUserSummaryOTO.setTocRejectionPermissionLevel(aTocRejectionPermissionLevel);

		return aTocUserSummaryOTO;
	}

	/**
	 * @param aTocDealerAgreementOTO TO to fill
	 * @param aDealerEO the dealer
	 * @param aAgreementEO agreement EO
	 * @param aDealerAgreementEO the dealer agreement
	 * @param aTocDealerAcceptancePermissionLevel permission level
	 * @param aTocDealerRejectionPermissionLevel permission level
	 * @return filled TO
	 */
	public BCigdTocDealerAgreementOTO fillTocDealerAgreementOTO(
			BCigdTocDealerAgreementOTO aTocDealerAgreementOTO,
			BCcDealerEO aDealerEO,
			BCcAgreementEO aAgreementEO,
			BCcDealerAgreementEO aDealerAgreementEO,
			BCnPermissionLevel aTocDealerAcceptancePermissionLevel,
			BCnPermissionLevel aTocDealerRejectionPermissionLevel) {

		aTocDealerAgreementOTO.setAgreementId(aAgreementEO != null ? aAgreementEO.getAgreementId() : null);
		aTocDealerAgreementOTO.setDealerNumber(aDealerEO != null ? aDealerEO.getDealerNumber() : null);
		aTocDealerAgreementOTO.setDealerName(aDealerEO != null ? aDealerEO.getDealerName() : null);
		aTocDealerAgreementOTO.setTocAccepted(aDealerAgreementEO != null);
		aTocDealerAgreementOTO.setTocAcceptanceDate(aDealerAgreementEO != null ? aDealerAgreementEO.getAcceptanceDate() : null);
		aTocDealerAgreementOTO.setChangeTimestamp(aDealerEO != null ? aDealerEO.getChangeTimestamp() : null);

		String userName = resolveDisplayName(aDealerAgreementEO != null ? aDealerAgreementEO.getAcceptedByUser() : null, true);
		aTocDealerAgreementOTO.setTocAcceptedByUserName(userName);

		aTocDealerAgreementOTO.setDealerTocAcceptancePermissionLevel(aTocDealerAcceptancePermissionLevel);
		aTocDealerAgreementOTO.setDealerTocRejectionPermissionLevel(aTocDealerRejectionPermissionLevel);

		return aTocDealerAgreementOTO;
	}

	/**
	 * Fills {@link BCiUserReportItemOTO}
	 *
	 * @param aUserReportItemOTO OTO to fill.
	 * @param aUserEO the user EO.
	 * @param aExternalDwhUserEO external dwh user EO.
	 * @param aSalesmanEO salesman EO.
	 * @param aUserAgreementEO salesman Agreement EO.
	 * @param aSalesmanCompetitionParticipationDateMap salesman competition participation date map.
	 * @param aLastUserLoginSession last user login session.
	 * @param aCurrentYear current year.
	 * @return Filled TO.
	 */
	public BCigdUserReportItemOTO fillUserReportItemOTO(
			BCigdUserReportItemOTO aUserReportItemOTO,
			BCcUserEO aUserEO,
			BCcExternalDwhUserEO aExternalDwhUserEO,
			BCcSalesmanEO aSalesmanEO,
			BCcUserAgreementEO aUserAgreementEO,
			Map<BCcDataId, Date> aSalesmanCompetitionParticipationDateMap,
			BCcUserSessionEO aLastUserLoginSession,
			Integer aCurrentYear) {

		BCcDealerEO dealerEO = aSalesmanEO == null ? null : aSalesmanEO.getDealer();
		BCcDistrictEO districtEO = dealerEO == null ? null : dealerEO.getDistrict();
		BCcRegionEO regionEO = districtEO == null ? null : districtEO.getRegion();

		Integer annualSalesTarget = null;
		if (dealerEO != null) {
			BCcExternalGsDealerEO externalDealerEO = dealerEO.getExternalDealer();
			if (externalDealerEO != null) {
				Collection<BCcExternalGsDealerSalesTargetEO> dealerSalesTargetCollection = externalDealerEO.getDealerSalesTargetCollection();
				for (BCcExternalGsDealerSalesTargetEO externalGsDealerSalesTargetEO : dealerSalesTargetCollection) {
					if (BCsObjectUtils.objectsEqual(aCurrentYear, externalGsDealerSalesTargetEO.getYear())) {
						annualSalesTarget = externalGsDealerSalesTargetEO.getAnnualSalesTarget();
						break;
					}
				}
			}
		}

		aUserReportItemOTO.setSalutationType(aUserEO.getSalutationType());
		aUserReportItemOTO.setPortalUserId(aUserEO.getPortalUserId());
		aUserReportItemOTO.setFirstName(aUserEO.getFirstName());
		aUserReportItemOTO.setLastName(aUserEO.getLastName());
		aUserReportItemOTO.setEmail(aUserEO.getSalesCompetitionEmail());
		aUserReportItemOTO.setSalesmanNumber(aExternalDwhUserEO == null ? null : aExternalDwhUserEO.getSalesmanNumber());
		aUserReportItemOTO.setSalesmanType(aSalesmanEO == null ? null : aSalesmanEO.getSalesmanType());
		aUserReportItemOTO.setSalesmanStatus(aSalesmanEO == null ? null : aSalesmanEO.getSalesmanStatus());
		aUserReportItemOTO.setDealerNumber(dealerEO == null ? null : dealerEO.getDealerNumber());
		aUserReportItemOTO.setDealerName(dealerEO == null ? null : dealerEO.getDealerName());
		aUserReportItemOTO.setStreet(dealerEO == null ? null : dealerEO.getStreet());
		aUserReportItemOTO.setCity(dealerEO == null ? null : dealerEO.getCity());
		aUserReportItemOTO.setZip(dealerEO == null ? null : dealerEO.getZip());
		aUserReportItemOTO.setDistrictName(districtEO == null ? null : districtEO.getDistrictName());
		aUserReportItemOTO.setRegionName(regionEO == null ? null : regionEO.getRegionName());
		aUserReportItemOTO.setIsADealer(dealerEO == null ? null : dealerEO.getIsADealer());
		aUserReportItemOTO.setAnnualSalesTarget(annualSalesTarget);
		aUserReportItemOTO.setRegistrationDate(aSalesmanEO == null ? null : aSalesmanEO.getCreateDate());
		aUserReportItemOTO.setLastAgreementAcceptanceDate(aUserAgreementEO == null ? null : aUserAgreementEO.getAcceptanceDate());
		aUserReportItemOTO.setLastLoginDate(aLastUserLoginSession == null ? null : aLastUserLoginSession.getLoginDate());
		aUserReportItemOTO.setSalesmanCompetitionParticipationDateMap(aSalesmanCompetitionParticipationDateMap);

		return aUserReportItemOTO;
	}

	/**
	 * Fills {@link BCiUserReportDataOTO}
	 *
	 * @param aUserReportDataOTO OTO to fill.
	 * @param aReportItemList user list.
	 * @param aCompetitionList competition list.
	 * @return filled TO.
	 */
	public BCigdUserReportDataOTO fillUserReportDataOTO(
			BCigdUserReportDataOTO aUserReportDataOTO,
			List<BCiUserReportItemOTO> aReportItemList,
			List<BCiKeyValueOTO<BCcDataId, String>> aCompetitionList) {

		aUserReportDataOTO.setReportItemList(aReportItemList);
		aUserReportDataOTO.setCompetitionList(aCompetitionList);

		return aUserReportDataOTO;
	}

	/**
	 * Fills {@link BCiUserBrowseViewOTO}
	 *
	 * @param aUserBrowseViewOTO TO to fill
	 * @param aUserItemList the list of user item OTO
	 * @param aTotalCount the total count
	 * @param aUserListExportPermissionLevel permission level
	 * @return filled TO
	 */
	public BCiUserBrowseViewOTO fillUserBrowseViewOTO(
			BCigdUserBrowseViewOTO aUserBrowseViewOTO,
			List<BCiUserItemOTO> aUserItemList,
			Long aTotalCount, BCnPermissionLevel aUserListExportPermissionLevel) {
		fillBaseDataList(aUserBrowseViewOTO, aUserItemList, aTotalCount);
		aUserBrowseViewOTO.setUserListExportPermissionLevel(aUserListExportPermissionLevel);

		return aUserBrowseViewOTO;
	}
}
