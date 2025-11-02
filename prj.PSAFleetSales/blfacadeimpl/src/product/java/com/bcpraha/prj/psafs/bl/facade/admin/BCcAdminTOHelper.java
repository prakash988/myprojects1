package com.bcpraha.prj.psafs.bl.facade.admin;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.List;

import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.system.BCnSalesAreaResponsibilityType;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.common.to.admin.BCiCustomerContractConditionItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.admin.BCiCustomerInterestItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.admin.BCiUserItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.extsys.BCiExternalSystemLogItemOTO;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonTOHelper;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCcgdUserRoleOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCcgdUserSalesAreaOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiAdminManagementPermissionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCustomerContractConditionBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCustomerInterestBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCustomerInterestDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiMandantUserInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiUserBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiUserDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiUserRoleOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiUserSalesAreaOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCigdAdminManagementPermissionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCigdCustomerContractConditionBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCigdCustomerInterestBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCigdCustomerInterestDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCigdMandantUserInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCigdUserBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCigdUserDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCigdUserRoleOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCigdUserSalesAreaOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.report.BCiUserLoginStatisticsReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.report.BCiUserLoginStatisticsReportFilterITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.report.BCiUserLoginStatisticsReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.report.BCigdUserLoginStatisticsReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.report.BCigdUserLoginStatisticsReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.extsys.BCiExternalSystemLogBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.extsys.BCigdExternalSystemLogBrowseViewOTO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerInterestEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerInterestGroupEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSalesAreaEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserRoleDefinitionEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserRoleEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserSalesAreaEO;

/**
 * <p>
 * Title: {@link BCcAdminTOHelper}
 * </p>
 * <p>
 * Description: Admin TO Helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Simon Kohout
 * @version $Rev$
 * @date 3. 12. 2013 15:24:17
 */

@Service
public class BCcAdminTOHelper extends BCcCommonTOHelper {

	/**
	 * Fills {@link BCiAdminManagementPermissionOTO}
	 *
	 * @param aAdminManagementPermissionOTO OTO to fill
	 * @param aViewUserBrowsePermissionLevel permission level
	 * @param aViewCustomerInterestBrowse permission level
	 * @return filled OTO
	 */
	public BCigdAdminManagementPermissionOTO fillAdminManagementPermissionOTO(
			BCigdAdminManagementPermissionOTO aAdminManagementPermissionOTO,
			BCnPermissionLevel aViewUserBrowsePermissionLevel,
			BCnPermissionLevel aViewCustomerInterestBrowse) {

		aAdminManagementPermissionOTO.setViewUserBrowsePermissionLevel(aViewUserBrowsePermissionLevel);
		aAdminManagementPermissionOTO.setViewCustomerInterestBrowsePermissionLevel(aViewCustomerInterestBrowse);

		return aAdminManagementPermissionOTO;
	}

	/**
	 * Fills {@link BCiUserBrowseViewOTO}
	 *
	 * @param aUserBrowseViewOTO TO to fill
	 * @param aUserDataList data of the user list
	 * @param aUserItemCount count
	 * @param aUserCreationPermissionLevel permission level
	 * @param aUserListExportPermissionLevel ...
	 * @return filled TO
	 */
	public BCigdUserBrowseViewOTO fillUserBrowseViewOTO(
			BCigdUserBrowseViewOTO aUserBrowseViewOTO,
			List<BCiUserItemOTO> aUserDataList,
			Long aUserItemCount, BCnPermissionLevel aUserCreationPermissionLevel,
			BCnPermissionLevel aUserListExportPermissionLevel) {

		fillBaseDataList(aUserBrowseViewOTO, aUserDataList, aUserItemCount);

		aUserBrowseViewOTO.setUserCreationPermissionLevel(aUserCreationPermissionLevel);
		aUserBrowseViewOTO.setUserListExportPermissionLevel(aUserListExportPermissionLevel);

		return aUserBrowseViewOTO;

	}

	/**
	 * Fills {@link BCiUserDetailOTO}
	 *
	 * @param aUserDetailOTO TO to fill
	 * @param aUserEO source EO
	 * @param aCreatedByUserEO created by user EO
	 * @param aChangedByUserEO changed by user EO
	 * @param aMandantUserList List of users for mandants
	 * @param aUserModificationPermissionLevel permission level
	 * @param aUserDeletionPermissionLevel permission level
	 * @param aUserMergingPermissionLevel permission level
	 * @return filled TO
	 */
	public BCigdUserDetailOTO fillUserDetailOTO(
			BCigdUserDetailOTO aUserDetailOTO,
			BCcUserEO aUserEO,
			BCcUserEO aCreatedByUserEO,
			BCcUserEO aChangedByUserEO,
			List<BCiMandantUserInfoOTO> aMandantUserList,
			BCnPermissionLevel aUserModificationPermissionLevel,
			BCnPermissionLevel aUserDeletionPermissionLevel,
			BCnPermissionLevel aUserMergingPermissionLevel) {

		// Prepare userSalesAreaList and userRoleList
		List<BCiUserSalesAreaOTO> userSalesAreaList = new ArrayList<>();
		List<BCiUserRoleOTO> userRoleList = new ArrayList<>();

		HashMap<BCnMandant, BCnUserRole> userRoleMap = new HashMap<>();
		Collection<BCcUserRoleEO> userRoleCollection = aUserEO.getUserRoleCollection();
		for (BCcUserRoleEO userRoleEO : userRoleCollection) {
			BCiUserRoleOTO userRoleOTO = fillUserRoleOTO(new BCcgdUserRoleOTO(), userRoleEO);
			userRoleList.add(userRoleOTO);

			userRoleMap.put(userRoleEO.getMandant().getMandant(), userRoleEO.getUserRoleDefinition().getUserRole());
		}

		for (BCcUserSalesAreaEO userSalesAreaEO : aUserEO.getUserSalesAreaCollection()) {
			BCnSalesAreaResponsibilityType salesAreaResponsibilityType = userSalesAreaEO.getResponsibilityType();
			BCcMandantEO mandantEO = userSalesAreaEO.getMandant();
			BCnUserRole userRole = userRoleMap.get(mandantEO.getMandant());

			BCnSalesAreaResponsibilityType userResponsibilityType = BCnSalesAreaResponsibilityType.forUserRole(userRole);
			if (BCsObjectUtils.objectsEqual(salesAreaResponsibilityType, userResponsibilityType)) {
				userSalesAreaList.add(fillUserSalesAreaOTO(new BCcgdUserSalesAreaOTO(), userSalesAreaEO));
			}
		}

		aUserDetailOTO.setUserId(aUserEO.getUserId());
		aUserDetailOTO.setLoginName(aUserEO.getLoginName());
		aUserDetailOTO.setLastName(aUserEO.getLastName());
		aUserDetailOTO.setFirstName(aUserEO.getFirstName());
		aUserDetailOTO.setEmail(aUserEO.getEmail());
		aUserDetailOTO.setPhone(aUserEO.getPhone());
		aUserDetailOTO.setIsActive(aUserEO.isActive());
		aUserDetailOTO.setCreatedByUserName(resolveDisplayName(aCreatedByUserEO));
		aUserDetailOTO.setCreatedAt(aUserEO.getCreateDate());
		aUserDetailOTO.setChangedByUserName(resolveDisplayName(aChangedByUserEO));
		aUserDetailOTO.setChangedAt(aUserEO.getChangeDate());

		aUserDetailOTO.setUserSalesAreaList(userSalesAreaList);
		aUserDetailOTO.setUserRoleList(userRoleList);
		aUserDetailOTO.setMandantUserList(aMandantUserList);

		aUserDetailOTO.setChangeTimestamp(aUserEO.getChangeTimestamp());

		aUserDetailOTO.setUserModificationPermissionLevel(aUserModificationPermissionLevel);
		aUserDetailOTO.setUserDeletionPermissionLevel(aUserDeletionPermissionLevel);
		aUserDetailOTO.setUserMergingPermissionLevel(aUserMergingPermissionLevel);

		return aUserDetailOTO;
	}

	/**
	 * Fills {@link BCiUserRoleOTO}
	 *
	 * @param aUserRoleOTO TO to fill
	 * @param aUserRoleEO user role EO
	 * @return filled TO
	 */
	public BCigdUserRoleOTO fillUserRoleOTO(BCigdUserRoleOTO aUserRoleOTO, BCcUserRoleEO aUserRoleEO) {

		BCcMandantEO mandantEO = aUserRoleEO.getMandant();
		BCcUserRoleDefinitionEO userRoleDefinitionEO = aUserRoleEO.getUserRoleDefinition();

		aUserRoleOTO.setMandant(mandantEO.getMandant());
		aUserRoleOTO.setUserRole(userRoleDefinitionEO.getUserRole());

		return aUserRoleOTO;
	}

	/**
	 * Fills {@link BCiUserSalesAreaOTO}
	 *
	 * @param aUserSalesAreaOTO TO to fill
	 * @param aUserSalesAreaEO user salesarea EO
	 * @return filled TO
	 */
	public BCigdUserSalesAreaOTO fillUserSalesAreaOTO(BCigdUserSalesAreaOTO aUserSalesAreaOTO, BCcUserSalesAreaEO aUserSalesAreaEO) {

		BCcMandantEO mandantEO = aUserSalesAreaEO.getMandant();
		BCcSalesAreaEO salesAreaEO = aUserSalesAreaEO.getSalesArea();

		BCiKeyValueOTO<BCcDataId, String> salesAreaKeyValue = createLibraryItemOTO(salesAreaEO);

		aUserSalesAreaOTO.setMandant(mandantEO.getMandant());
		aUserSalesAreaOTO.setSalesArea(salesAreaKeyValue);
		return aUserSalesAreaOTO;
	}

	/**
	 * Fills {@link BCiMandantUserInfoOTO}
	 *
	 * @param aMandantUserInfoOTO TO to fill
	 * @param aUserIdent User ident
	 * @param aMandant mandant
	 * @param aCustomerEO aCustomer EO
	 * @param aDealerEO dealer EO
	 * @return filled TO
	 */
	public BCigdMandantUserInfoOTO fillMandantUserInfoOTO(
			BCigdMandantUserInfoOTO aMandantUserInfoOTO,
			String aUserIdent,
			BCnMandant aMandant,
			BCcCustomerEO aCustomerEO,
			BCcDealerEO aDealerEO) {

		if (aCustomerEO != null) {
			aMandantUserInfoOTO.setCustomerNameAndNumber(BCsCommonUtils.resolveCustomerNameAndNumber(
					aCustomerEO.getCustomerName(),
					aCustomerEO.getBusinessCustomerNumber()));
		}
		else {
			aMandantUserInfoOTO.setCustomerNameAndNumber(null);
		}

		if (aDealerEO != null) {
			aMandantUserInfoOTO.setDealerNameAndNumber(BCsCommonUtils.resolveDealerNameAndNumber(
					aDealerEO.getDealerName(),
					aDealerEO.getDealerNumber()));
		}
		else {
			aMandantUserInfoOTO.setDealerNameAndNumber(null);
		}
		aMandantUserInfoOTO.setSsoUserIdent(aUserIdent);
		aMandantUserInfoOTO.setMandant(aMandant);

		return aMandantUserInfoOTO;
	}

	/**
	 * Fills {@link BCiCustomerInterestBrowseViewOTO}
	 *
	 * @param aCustomerInterestBrowseViewOTO TO to fill
	 * @param aDataList data of the user list
	 * @param aTotalCount total count
	 * @param aCustomerInterestListExportPermissionLevel permission level
	 * @param aCustomerInterestCreationPermissionLevel permission level
	 * @return filled TO
	 */
	public BCigdCustomerInterestBrowseViewOTO fillCustomerInterestBrowseViewOTO(
			BCigdCustomerInterestBrowseViewOTO aCustomerInterestBrowseViewOTO,
			List<BCiCustomerInterestItemOTO> aDataList,
			Long aTotalCount, BCnPermissionLevel aCustomerInterestListExportPermissionLevel,
			BCnPermissionLevel aCustomerInterestCreationPermissionLevel) {

		fillBaseDataList(aCustomerInterestBrowseViewOTO, aDataList, aTotalCount);

		aCustomerInterestBrowseViewOTO.setCustomerInterestCreationPermissionLevel(aCustomerInterestCreationPermissionLevel);
		aCustomerInterestBrowseViewOTO.setCustomerInterestListExportPermissionLevel(aCustomerInterestListExportPermissionLevel);

		return aCustomerInterestBrowseViewOTO;
	}

	/**
	 * Fills {@link BCiCustomerInterestDetailOTO}
	 *
	 * @param aCustomerInterestDetailOTO OTO to fill
	 * @param aCustomerInterestEO customer interest EO
	 * @param aCustomerInterestModificationPermissionLevel customer interest modification permission
	 * 		level
	 * @param aCustomerInterestDeletionPermissionLevel customer interest deletion permission level
	 * @param aCustomerInterestTypeModificationPermissionLevel customer interest type permission level
	 * @return filled OTO
	 */
	public BCigdCustomerInterestDetailOTO fillCustomerInterestDetailOTO(
			BCigdCustomerInterestDetailOTO aCustomerInterestDetailOTO,
			BCcCustomerInterestEO aCustomerInterestEO,
			BCnPermissionLevel aCustomerInterestModificationPermissionLevel,
			BCnPermissionLevel aCustomerInterestDeletionPermissionLevel,
			BCnPermissionLevel aCustomerInterestTypeModificationPermissionLevel) {

		BCcCustomerInterestGroupEO customerInterestGroupEO = aCustomerInterestEO.getCustomerInterestGroup();
		BCiKeyValueOTO<BCcDataId, String> customerInterestGroup = createLibraryItemOTO(customerInterestGroupEO);

		aCustomerInterestDetailOTO.setActive(aCustomerInterestEO.isActive());
		aCustomerInterestDetailOTO.setChangeTimestamp(aCustomerInterestEO.getChangeTimestamp());
		aCustomerInterestDetailOTO.setCustomerInterestGroup(customerInterestGroup);
		aCustomerInterestDetailOTO.setCustomerInterestId(aCustomerInterestEO.getCustomerInterestId());
		aCustomerInterestDetailOTO.setCustomerInterestName(aCustomerInterestEO.getCustomerInterestName());
		aCustomerInterestDetailOTO.setCustomerInterestType(customerInterestGroupEO.getCustomerInterestType());

		aCustomerInterestDetailOTO.setCustomerInterestModificationPermissionLevel(aCustomerInterestModificationPermissionLevel);
		aCustomerInterestDetailOTO.setCustomerInterestDeletionPermissionLevel(aCustomerInterestDeletionPermissionLevel);

		aCustomerInterestDetailOTO.setCustomerInterestTypeModificationPermissionLevel(aCustomerInterestTypeModificationPermissionLevel);

		return aCustomerInterestDetailOTO;
	}

	/**
	 * Fills {@link BCiExternalSystemLogBrowseViewOTO}
	 *
	 * @param aExternalSystemLogBrowseViewOTO TO to fill
	 * @param aExternalSystemItemList item list
	 * @param aExternalSystemItemCount item count
	 * @param aExternalSystemId external system id
	 * @param aExternalSystemLogListExportPermissionLevel permission level
	 * @return filled TO
	 */
	public BCigdExternalSystemLogBrowseViewOTO fillExternalSystemLogBrowseViewOTO(
			BCigdExternalSystemLogBrowseViewOTO aExternalSystemLogBrowseViewOTO,
			List<BCiExternalSystemLogItemOTO> aExternalSystemItemList,
			Long aExternalSystemItemCount, BCcDataId aExternalSystemId,
			BCnPermissionLevel aExternalSystemLogListExportPermissionLevel) {

		fillBaseDataList(aExternalSystemLogBrowseViewOTO, aExternalSystemItemList, aExternalSystemItemCount);
		aExternalSystemLogBrowseViewOTO.setExternalSystemLogListExportPermissionLevel(aExternalSystemLogListExportPermissionLevel);
		aExternalSystemLogBrowseViewOTO.setExternalSystemId(aExternalSystemId);

		return aExternalSystemLogBrowseViewOTO;

	}

	/**
	 * Fills {@link BCiUserLoginStatisticsReportDataOTO}
	 *
	 * @param aUserLoginStatisticsReportDataOTO TO to fill
	 * @param aUserLoginStatisticsReportFilterITO Report filter data
	 * @param aUserLoginStatisticsItemList Array of user login statistics items
	 * @param aCurrentDate Current date
	 * @return Filled TO
	 */
	public BCigdUserLoginStatisticsReportDataOTO fillUserLoginStatisticsReportDataOTO(
			BCigdUserLoginStatisticsReportDataOTO aUserLoginStatisticsReportDataOTO,
			BCiUserLoginStatisticsReportFilterITO aUserLoginStatisticsReportFilterITO,
			List<BCiUserLoginStatisticsReportItemOTO> aUserLoginStatisticsItemList,
			Date aCurrentDate) {

		BCnUserRole userRole = aUserLoginStatisticsReportFilterITO.getUserRole();

		aUserLoginStatisticsReportDataOTO.setActiveUsersOnly(aUserLoginStatisticsReportFilterITO.getOnlyActiveUsers());
		aUserLoginStatisticsReportDataOTO.setAtLeastOneAction(aUserLoginStatisticsReportFilterITO.getAtLeastOneAction());
		aUserLoginStatisticsReportDataOTO.setCurrentDate(aCurrentDate);
		aUserLoginStatisticsReportDataOTO.setDateFrom(aUserLoginStatisticsReportFilterITO.getDateFrom());
		aUserLoginStatisticsReportDataOTO.setDateTo(aUserLoginStatisticsReportFilterITO.getDateTo());
		aUserLoginStatisticsReportDataOTO.setUserRoleGroup(userRole == null ? null : BCsLocalizator.getText(userRole.getLocalizationKey()));
		aUserLoginStatisticsReportDataOTO.setUserLoginStatisticsItemList(aUserLoginStatisticsItemList);

		return aUserLoginStatisticsReportDataOTO;
	}

	/**
	 * Fills {@link BCiUserLoginStatisticsReportItemOTO}
	 *
	 * @param aUserLoginStatisticsReportItemOTO TO to fill
	 * @param aUserEO User EO
	 * @param aDealerList Dealer list
	 * @param aMandant Mandant
	 * @param aTotalLoginCount The number of user logins
	 * @param aTotalLoginTimeMillis The total time of activities [millisecond]
	 * @param aLastLoginDate The last login date
	 * @return Filled TO
	 */
	public BCigdUserLoginStatisticsReportItemOTO fillUserLoginStatisticsReportItemOTO(
			BCigdUserLoginStatisticsReportItemOTO aUserLoginStatisticsReportItemOTO,
			BCcUserEO aUserEO,
			List<BCcDealerEO> aDealerList,
			BCnMandant aMandant,
			Long aTotalLoginCount,
			Long aTotalLoginTimeMillis,
			Date aLastLoginDate) {

		BCnUserRole userRole = null;

		Collection<BCcUserRoleEO> userRoleCollection = aUserEO.getUserRoleCollection();
		for (BCcUserRoleEO userRoleEO : userRoleCollection) {
			if (BCsObjectUtils.objectsEqual(userRoleEO.getMandant().getMandant(), aMandant)) {
				userRole = userRoleEO.getUserRoleDefinition().getUserRole();
				break;
			}
		}

		StringBuilder dealerNameBuilder = new StringBuilder();
		StringBuilder dealerNrBuilder = new StringBuilder();
		boolean fst = true;
		for (BCcDealerEO dealerEO : aDealerList) {
			if (!fst) {
				dealerNameBuilder.append(", ");
				dealerNrBuilder.append(", ");
			}
			fst = false;
			dealerNameBuilder.append(dealerEO.getDealerName());
			dealerNrBuilder.append(dealerEO.getDealerNumber());
		}

		aUserLoginStatisticsReportItemOTO.setUserName(resolveDisplayName(aUserEO));
		aUserLoginStatisticsReportItemOTO.setUserRoleGroup(userRole == null ? null : BCsLocalizator.getText(userRole.getLocalizationKey()));
		aUserLoginStatisticsReportItemOTO.setDealerNumber(dealerNrBuilder.length() == 0 ? null : dealerNrBuilder.toString());
		aUserLoginStatisticsReportItemOTO.setDealerName(dealerNameBuilder.length() == 0 ? null : dealerNameBuilder.toString());
		aUserLoginStatisticsReportItemOTO.setTotalLoginCount(aTotalLoginCount == null ? null : aTotalLoginCount.intValue());
		aUserLoginStatisticsReportItemOTO.setTotalLoginTime(aTotalLoginTimeMillis == null ? null : BigDecimal.valueOf(
				aTotalLoginTimeMillis.doubleValue() / (double) BCsDateTimeUtils.MILLISECONDS_PER_HOUR));
		aUserLoginStatisticsReportItemOTO.setLastLoginDate(aLastLoginDate);

		return aUserLoginStatisticsReportItemOTO;
	}

	/**
	 * Fills {@link BCiCustomerContractConditionBrowseViewOTO}
	 *
	 * @param aCustomerContractConditionBrowseViewOTO TO to fill
	 * @param aDataList data of the user list
	 * @param aTotalCount total count
	 * @param aCustomerContractConditionListExportPermissionLevel permission level
	 * @return filled TO
	 */
	public BCigdCustomerContractConditionBrowseViewOTO fillCustomerContractConditionBrowseViewOTO(
			BCigdCustomerContractConditionBrowseViewOTO aCustomerContractConditionBrowseViewOTO,
			List<BCiCustomerContractConditionItemOTO> aDataList,
			Long aTotalCount, BCnPermissionLevel aCustomerContractConditionListExportPermissionLevel) {

		fillBaseDataList(aCustomerContractConditionBrowseViewOTO, aDataList, aTotalCount);

		aCustomerContractConditionBrowseViewOTO.setCustomerContractConditionListExportPermissionLevel(
				aCustomerContractConditionListExportPermissionLevel);

		return aCustomerContractConditionBrowseViewOTO;
	}
}
