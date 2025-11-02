package com.bcpraha.prj.psafs.bl.facade.customer;

import java.util.List;

import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCiCustomerUserEmailDataOTO;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCiCustomerUserItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCigdCustomerUserEmailDataOTO;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonTOHelper;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerUserBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerUserDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdCustomerUserBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdCustomerUserDetailOTO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerUserEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSalutationEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCcCustomerUserTOHelper}
 * </p>
 * <p>
 * Description: Customer user TO helper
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
 * @date 6.12.2015 11:08:58
 */
@Service
public class BCcCustomerUserTOHelper extends BCcCommonTOHelper {

	/**
	 * Fills {@link BCiCustomerUserBrowseViewOTO}
	 *
	 * @param aCustomerUserBrowseViewOTO customer user browse view OTO
	 * @param aCustomerUserBrowseData customer user browse data
	 * @param aCustomerUserCount customer user count
	 * @param aCustomerUserCreationPermissionLevel customer creation permission level
	 * @param aCustomerUserListExportPermissionLevel customer list export permission level
	 * @return filled customer user OTO
	 */

	public BCigdCustomerUserBrowseViewOTO fillCustomerUserBrowseViewOTO(
			BCigdCustomerUserBrowseViewOTO aCustomerUserBrowseViewOTO,
			List<BCiCustomerUserItemOTO> aCustomerUserBrowseData,
			Long aCustomerUserCount, BCnPermissionLevel aCustomerUserCreationPermissionLevel,
			BCnPermissionLevel aCustomerUserListExportPermissionLevel) {

		fillBaseDataList(aCustomerUserBrowseViewOTO, aCustomerUserBrowseData, aCustomerUserCount);

		aCustomerUserBrowseViewOTO.setCustomerUserCreationPermissionLevel(aCustomerUserCreationPermissionLevel);
		aCustomerUserBrowseViewOTO.setCustomerUserListExportPermissionLevel(aCustomerUserListExportPermissionLevel);

		return aCustomerUserBrowseViewOTO;
	}

	/**
	 * Fills {@link BCiCustomerUserDetailOTO}
	 *
	 * @param aCustomerUserDetailOTO TO to fill
	 * @param aCustomerUserEO the source data
	 * @param aCustomerUserRole The customer user role
	 * @param aMaximalCustomerUserCount the maximal number of customer users
	 * @param aCurrentCustomerUserCount the current number of customer users
	 * @param aCustomerUserModificationPermissionLevel the permission level
	 * @param aCustomerUserDeletionPermissionLevel the permission level
	 * @param aCustomerUserPasswordSendingPermissionLevel the permission level
	 * @param aIsActiveModificationPermissionLevel the permission level
	 * @return filled TO
	 */
	public BCigdCustomerUserDetailOTO fillCustomerUserDetailOTO(
			BCigdCustomerUserDetailOTO aCustomerUserDetailOTO,
			BCcCustomerUserEO aCustomerUserEO,
			BCnUserRole aCustomerUserRole,
			Integer aMaximalCustomerUserCount,
			Integer aCurrentCustomerUserCount,
			BCnPermissionLevel aCustomerUserModificationPermissionLevel,
			BCnPermissionLevel aCustomerUserDeletionPermissionLevel,
			BCnPermissionLevel aCustomerUserPasswordSendingPermissionLevel,
			BCnPermissionLevel aIsActiveModificationPermissionLevel) {

		BCcUserEO userEO = aCustomerUserEO.getUser();
		BCcCustomerEO customerEO = aCustomerUserEO.getCustomer();

		BCiKeyValueOTO<BCcDataId, String> salutationOTO = createLibraryItemOTO(aCustomerUserEO.getSalutation());
		String passwordSentByUserName = resolveDisplayName(aCustomerUserEO.getPasswordSentBy());

		aCustomerUserDetailOTO.setCustomerUserId(aCustomerUserEO.getCustomerUserId());
		aCustomerUserDetailOTO.setCustomerId(customerEO.getCustomerId());
		aCustomerUserDetailOTO.setFirstName(userEO.getFirstName());
		aCustomerUserDetailOTO.setLastName(userEO.getLastName());
		aCustomerUserDetailOTO.setSalutation(salutationOTO);
		aCustomerUserDetailOTO.setJobName(aCustomerUserEO.getJobName());
		aCustomerUserDetailOTO.setStreet(aCustomerUserEO.getStreet());
		aCustomerUserDetailOTO.setStreetNumber(aCustomerUserEO.getStreetNumber());
		aCustomerUserDetailOTO.setCity(aCustomerUserEO.getCity());
		aCustomerUserDetailOTO.setZip(aCustomerUserEO.getZip());
		aCustomerUserDetailOTO.setEmail(userEO.getEmail());
		aCustomerUserDetailOTO.setBusinessPhone(aCustomerUserEO.getBusinessPhone());
		aCustomerUserDetailOTO.setFax(aCustomerUserEO.getFax());
		aCustomerUserDetailOTO.setUserRole(aCustomerUserRole);
		aCustomerUserDetailOTO.setIsActive(userEO.isActive());
		aCustomerUserDetailOTO.setPasswordSentByUserName(passwordSentByUserName);
		aCustomerUserDetailOTO.setPasswordSentAt(aCustomerUserEO.getPasswordSentAt());
		aCustomerUserDetailOTO.setFirstLoginDate(aCustomerUserEO.getFirstLoginDate());

		aCustomerUserDetailOTO.setChangeTimestamp(aCustomerUserEO.getChangeTimestamp());

		aCustomerUserDetailOTO.setMaximalCustomerUserCount(aMaximalCustomerUserCount);
		aCustomerUserDetailOTO.setCurrentCustomerUserCount(aCurrentCustomerUserCount);

		aCustomerUserDetailOTO.setCustomerUserModificationPermissionLevel(aCustomerUserModificationPermissionLevel);
		aCustomerUserDetailOTO.setCustomerUserDeletionPermissionLevel(aCustomerUserDeletionPermissionLevel);
		aCustomerUserDetailOTO.setCustomerUserPasswordSendingPermissionLevel(aCustomerUserPasswordSendingPermissionLevel);

		aCustomerUserDetailOTO.setIsActiveModificationPermissionLevel(aIsActiveModificationPermissionLevel);

		return aCustomerUserDetailOTO;
	}

	/**
	 * Fills {@link BCiCustomerUserDetailOTO}
	 *
	 * @param aCustomerUserDetailOTO TO to fill
	 * @param aCustomerUserRole The customer user role
	 * @param aMaximalCustomerUserCount the maximal number of customer users
	 * @param aCurrentCustomerUserCount the current number of customer users
	 * @param aCustomerUserModificationPermissionLevel the permission level
	 * @param aCustomerUserDeletionPermissionLevel the permission level
	 * @param aCustomerUserPasswordSendingPermissionLevel the permission level
	 * @param aIsActiveModificationPermissionLevel the permission level
	 * @return filled TO
	 */
	public BCigdCustomerUserDetailOTO fillCustomerUserDetailOTOForNewCustomerUser(
			BCigdCustomerUserDetailOTO aCustomerUserDetailOTO,
			BCnUserRole aCustomerUserRole,
			Integer aMaximalCustomerUserCount,
			Integer aCurrentCustomerUserCount,
			BCnPermissionLevel aCustomerUserModificationPermissionLevel,
			BCnPermissionLevel aCustomerUserDeletionPermissionLevel,
			BCnPermissionLevel aCustomerUserPasswordSendingPermissionLevel,
			BCnPermissionLevel aIsActiveModificationPermissionLevel) {

		aCustomerUserDetailOTO.setCustomerUserId(null);
		aCustomerUserDetailOTO.setCustomerId(null);
		aCustomerUserDetailOTO.setFirstName(null);
		aCustomerUserDetailOTO.setLastName(null);
		aCustomerUserDetailOTO.setSalutation(null);
		aCustomerUserDetailOTO.setJobName(null);
		aCustomerUserDetailOTO.setStreet(null);
		aCustomerUserDetailOTO.setStreetNumber(null);
		aCustomerUserDetailOTO.setCity(null);
		aCustomerUserDetailOTO.setZip(null);
		aCustomerUserDetailOTO.setEmail(null);
		aCustomerUserDetailOTO.setBusinessPhone(null);
		aCustomerUserDetailOTO.setFax(null);
		aCustomerUserDetailOTO.setUserRole(aCustomerUserRole);
		aCustomerUserDetailOTO.setIsActive(true);
		aCustomerUserDetailOTO.setPasswordSentByUserName(null);
		aCustomerUserDetailOTO.setPasswordSentAt(null);
		aCustomerUserDetailOTO.setFirstLoginDate(null);

		aCustomerUserDetailOTO.setChangeTimestamp(null);

		aCustomerUserDetailOTO.setMaximalCustomerUserCount(aMaximalCustomerUserCount);
		aCustomerUserDetailOTO.setCurrentCustomerUserCount(aCurrentCustomerUserCount);

		aCustomerUserDetailOTO.setCustomerUserModificationPermissionLevel(aCustomerUserModificationPermissionLevel);
		aCustomerUserDetailOTO.setCustomerUserDeletionPermissionLevel(aCustomerUserDeletionPermissionLevel);
		aCustomerUserDetailOTO.setCustomerUserPasswordSendingPermissionLevel(aCustomerUserPasswordSendingPermissionLevel);

		aCustomerUserDetailOTO.setIsActiveModificationPermissionLevel(aIsActiveModificationPermissionLevel);

		return aCustomerUserDetailOTO;
	}

	/**
	 * Fills {@link BCiCustomerUserEmailDataOTO}
	 *
	 * @param aCustomerUserEmailDataOTO TO to fill
	 * @param aCustomerUserEO The customer user
	 * @param aSalesAreaResponsibleKamUserEO the KAM user
	 * @param aNewPassword the new password
	 * @param aCurrentUserName the name of the current user
	 * @return filled TO
	 */
	public BCigdCustomerUserEmailDataOTO fillCustomerUserEmailDataOTO(
			BCigdCustomerUserEmailDataOTO aCustomerUserEmailDataOTO,
			BCcCustomerUserEO aCustomerUserEO,
			BCcUserEO aSalesAreaResponsibleKamUserEO,
			String aNewPassword,
			String aCurrentUserName) {

		BCcCustomerEO customerEO = aCustomerUserEO.getCustomer();
		BCcUserEO userEO = aCustomerUserEO.getUser();
		BCcSalutationEO salutationEO = aCustomerUserEO.getSalutation();

		String customerUserName = resolveDisplayName(userEO);

		aCustomerUserEmailDataOTO.setTo(userEO.getEmail());
		aCustomerUserEmailDataOTO.setMandant(customerEO.getMandant().getMandant());
		aCustomerUserEmailDataOTO.setSentAt(BCsDateTimeUtils.createCurrentDate());
		aCustomerUserEmailDataOTO.setSentByUserName(aCurrentUserName);

		aCustomerUserEmailDataOTO.setBusinessCustomerNumber(customerEO.getBusinessCustomerNumber());
		aCustomerUserEmailDataOTO.setCustomerUserSalutation(salutationEO.getSalutationName());
		aCustomerUserEmailDataOTO.setCustomerUserName(customerUserName);
		aCustomerUserEmailDataOTO.setCustomerUserPassword(aNewPassword);

		aCustomerUserEmailDataOTO.setResponsibleSalesAreaKamUserName(resolveDisplayName(aSalesAreaResponsibleKamUserEO));
		aCustomerUserEmailDataOTO.setResponsibleSalesAreaKamUserPhone(aSalesAreaResponsibleKamUserEO == null ? null
				: aSalesAreaResponsibleKamUserEO.getPhone());

		return aCustomerUserEmailDataOTO;
	}

}
