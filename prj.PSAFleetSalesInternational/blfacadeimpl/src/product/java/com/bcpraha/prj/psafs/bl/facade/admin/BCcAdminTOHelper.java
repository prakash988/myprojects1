package com.bcpraha.prj.psafs.bl.facade.admin;

import java.math.BigDecimal;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCcgdKeyValueOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.common.to.admin.BCiCustomerInterestItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.admin.BCiUserItemOTO;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonTOHelper;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCcgdUserKamDistrictKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiAdminManagementPermissionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCustomerInterestBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCustomerInterestDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiUserBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiUserDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiUserKamDistrictKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiUserRoleOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiUserSalesAreaOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCigdAdminManagementPermissionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCigdCustomerInterestBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCigdCustomerInterestDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCigdUserBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCigdUserDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCigdUserKamDistrictKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCigdUserRoleOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCigdUserSalesAreaOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.report.BCiUserLoginStatisticsReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.report.BCiUserLoginStatisticsReportFilterITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.report.BCiUserLoginStatisticsReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.report.BCigdUserLoginStatisticsReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.report.BCigdUserLoginStatisticsReportItemOTO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerInterestEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerInterestGroupEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcKamDistrictEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSalesAreaEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserRoleDefinitionEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserRoleEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserRolePropertiesEO;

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
	 * @param aUserListExportPermissionLevel ...
	 * @return filled TO
	 */
	public BCigdUserBrowseViewOTO fillUserBrowseViewOTO(
			BCigdUserBrowseViewOTO aUserBrowseViewOTO,
			List<BCiUserItemOTO> aUserDataList,
			Long aUserItemCount,
			BCnPermissionLevel aUserListExportPermissionLevel) {

		fillBaseDataList(aUserBrowseViewOTO, aUserDataList, aUserItemCount);

		aUserBrowseViewOTO.setUserListExportPermissionLevel(aUserListExportPermissionLevel);

		return aUserBrowseViewOTO;

	}

	/**
	 * Fills {@link BCiUserDetailOTO}
	 *
	 * @param aUserDetailOTO TO to fill
	 * @param aUserEO source EO
	 * @param aUserRoleList user role list
	 * @param aUserModificationPermissionLevel permission level
	 * @return filled TO
	 */
	public BCigdUserDetailOTO fillUserDetailOTO(
			BCigdUserDetailOTO aUserDetailOTO,
			BCcUserEO aUserEO,
			List<BCiUserRoleOTO> aUserRoleList,
			BCnPermissionLevel aUserModificationPermissionLevel) {

		aUserDetailOTO.setUserId(aUserEO.getUserId());
		aUserDetailOTO.setLoginName(aUserEO.getUsername());
		aUserDetailOTO.setExternalUserIdent(aUserEO.getExternalUserIdent());
		aUserDetailOTO.setLastName(aUserEO.getLastName());
		aUserDetailOTO.setFirstName(aUserEO.getFirstName());
		aUserDetailOTO.setEmail(aUserEO.getEffectiveEmail());
		aUserDetailOTO.setPhone(aUserEO.getEffectivePhone());
		aUserDetailOTO.setIsActive(aUserEO.isActive());

		aUserDetailOTO.setUserRoleList(aUserRoleList);

		aUserDetailOTO.setChangeTimestamp(aUserEO.getChangeTimestamp());

		aUserDetailOTO.setUserModificationPermissionLevel(aUserModificationPermissionLevel);

		return aUserDetailOTO;
	}

	/**
	 * Fills {@link BCiUserRoleOTO}
	 *
	 * @param aUserRoleOTO TO to fill
	 * @param aUserRoleEO user role EO
	 * @param aText text
	 * @param aUserSalesAreaList user sales area list
	 * @param aKamDistrictSupported kam district supported
	 * @param aKamDistrictList kam district list
	 * @param aIsConfidentialDataAccessibleFieldPermissionLevel confidential access field permission level
	 * @return filled TO
	 */
	public BCigdUserRoleOTO fillUserRoleOTO(
			BCigdUserRoleOTO aUserRoleOTO,
			BCcUserRoleEO aUserRoleEO,
			String aText,
			List<BCiUserSalesAreaOTO> aUserSalesAreaList,
			boolean aKamDistrictSupported,
			List<BCcKamDistrictEO> aKamDistrictList,
			BCnPermissionLevel aIsConfidentialDataAccessibleFieldPermissionLevel) {

		BCcMarketEO marketEO = aUserRoleEO.getMarket();
		BCcUserRoleDefinitionEO userRoleDefinitionEO = aUserRoleEO.getUserRoleDefinition();
		List<BCiUserKamDistrictKeyValueOTO> kamDistrictList = aKamDistrictList.stream()
				.map(e -> fillUserKamDistrictKeyValueOTO(new BCcgdUserKamDistrictKeyValueOTO(), e, false))
				.collect(Collectors.toList());

		aUserRoleOTO.setUserRoleId(aUserRoleEO.getUserRoleId());
		aUserRoleOTO.setMarketName(marketEO.getMarketName());
		aUserRoleOTO.setUserRole(userRoleDefinitionEO.getUserRole());
		aUserRoleOTO.setText(aText);
		aUserRoleOTO.setConfidentialDataAccessible(aUserRoleEO.isConfidentialDataAccessible());
		aUserRoleOTO.setUserSalesAreaList(aUserSalesAreaList);
		aUserRoleOTO.setKamDistrictSupported(aKamDistrictSupported);
		aUserRoleOTO.setKamDistrictList(kamDistrictList);

		aUserRoleOTO.setIsConfidentialDataAccessibleFieldPermissionLevel(aIsConfidentialDataAccessibleFieldPermissionLevel);

		return aUserRoleOTO;
	}

	/**
	 * @param aUserSalesAreaOTO user sales area OTO
	 * @param aMandantEO mandant EO
	 * @param aUserRolePropertiesEO user role properties
	 * @param aSalesAreaList sales area list
	 * @return filled user sales area OTO
	 */
	public BCigdUserSalesAreaOTO fillUserSalesAreaOTO(
			BCigdUserSalesAreaOTO aUserSalesAreaOTO,
			BCcMandantEO aMandantEO,
			BCcUserRolePropertiesEO aUserRolePropertiesEO,
			List<BCcSalesAreaEO> aSalesAreaList) {

		List<BCiKeyValueOTO<BCcDataId, String>> salesAreaList = aSalesAreaList.stream()
				.map(e -> fillKeyValueOTO(new BCcgdKeyValueOTO<>(), e.getSalesAreaId(), resolveSalesAreaName(e, false)))
				.collect(Collectors.toList());

		boolean isLkam = aUserRolePropertiesEO != null && aUserRolePropertiesEO.isLkam();
		aUserSalesAreaOTO.setMandantId(aMandantEO.getMandantId());
		aUserSalesAreaOTO.setMandant(aMandantEO.getMandant());
		aUserSalesAreaOTO.setLkam(isLkam);
		aUserSalesAreaOTO.setSalesAreaList(salesAreaList);

		return aUserSalesAreaOTO;
	}

	/**
	 * Fills user kam district kye value OTO
	 *
	 * @param aUserKamDistrictKeyValueOTO TO to fill
	 * @param aKamDistrictEO kam district
	 * @param aIsAssignedToOtherUser is assigned to other user
	 * @return filled OTO
	 */
	public BCigdUserKamDistrictKeyValueOTO fillUserKamDistrictKeyValueOTO(
			BCigdUserKamDistrictKeyValueOTO aUserKamDistrictKeyValueOTO,
			BCcKamDistrictEO aKamDistrictEO,
			boolean aIsAssignedToOtherUser) {
		fillLibraryItemOTO(aUserKamDistrictKeyValueOTO, aKamDistrictEO);
		aUserKamDistrictKeyValueOTO.setAssignedToOtherUser(aIsAssignedToOtherUser);

		return aUserKamDistrictKeyValueOTO;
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

}
