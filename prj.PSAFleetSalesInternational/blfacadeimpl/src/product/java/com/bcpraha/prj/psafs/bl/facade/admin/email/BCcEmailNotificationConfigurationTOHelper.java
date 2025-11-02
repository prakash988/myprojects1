package com.bcpraha.prj.psafs.bl.facade.admin.email;

import java.util.List;

import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCcgdKeyValueOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.system.BCnEmailNotificationEventGroupType;
import com.bcpraha.prj.psafs.bl.common.system.BCnEmailNotificationEventType;
import com.bcpraha.prj.psafs.bl.common.to.admin.email.BCiEmailNotificationConfigurationItemOTO;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonTOHelper;
import com.bcpraha.prj.psafs.bl.facade.to.admin.email.BCiEmailNotificationConfigurationDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.email.BCiEmailNotificationEventGroupOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.email.BCiEmailNotificationEventItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.email.BCiEmailNotificationUserOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.email.BCigdEmailNotificationConfigurationBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.email.BCigdEmailNotificationConfigurationDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.email.BCigdEmailNotificationEventGroupOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.email.BCigdEmailNotificationEventItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.email.BCigdEmailNotificationUserOTO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcEmailNotificationConfigurationEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCcEmailNotificationConfigurationTOHelper}
 * </p>
 * <p>
 * Description: Email Notification Configuration TO Helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 6/9/2023 3:50 PM
 */
@Service
public class BCcEmailNotificationConfigurationTOHelper extends BCcCommonTOHelper {

	/**
	 * Fills {@link BCigdEmailNotificationConfigurationBrowseViewOTO}
	 *
	 * @param aEmailNotificationConfigurationBrowseViewOTO TO to fill
	 * @param aEmailTemplateConfigurationItemList email template configuration item list
	 * @param aEmailNotificationConfigurationItemCount email template configuration item count
	 * @param aEmailNotificationConfigurationListExportPermissionLevel email template configuration list export permission level
	 * @param aEmailNotificationConfigurationCreationPermissionLevel email template configuration creation permission level
	 * @return filled TO
	 */
	public BCigdEmailNotificationConfigurationBrowseViewOTO fillEmailNotificationConfigurationBrowseViewOTO(
			BCigdEmailNotificationConfigurationBrowseViewOTO aEmailNotificationConfigurationBrowseViewOTO,
			List<BCiEmailNotificationConfigurationItemOTO> aEmailTemplateConfigurationItemList,
			Long aEmailNotificationConfigurationItemCount,
			BCnPermissionLevel aEmailNotificationConfigurationListExportPermissionLevel,
			BCnPermissionLevel aEmailNotificationConfigurationCreationPermissionLevel) {

		fillBaseDataList(
				aEmailNotificationConfigurationBrowseViewOTO,
				aEmailTemplateConfigurationItemList,
				aEmailNotificationConfigurationItemCount);

		aEmailNotificationConfigurationBrowseViewOTO.setEmailNotificationConfigurationListExportPermissionLevel(
				aEmailNotificationConfigurationListExportPermissionLevel);
		aEmailNotificationConfigurationBrowseViewOTO.setEmailNotificationConfigurationCreationPermissionLevel(
				aEmailNotificationConfigurationCreationPermissionLevel);

		return aEmailNotificationConfigurationBrowseViewOTO;
	}


	/**
	 * Fills {@link BCiEmailNotificationConfigurationDetailOTO}
	 *
	 * @param aEmailNotificationConfigurationDetailOTO TO to fill
	 * @param aEmailNotificationConfigurationEO email notification configuration EO
	 * @param aEmailNotificationEventGroupList email notification event group list
	 * @param aMarketFieldPermissionLevel permission level
	 * @param aEmailNotificationConfigurationModificationPermissionLevel permission level
	 * @param aEmailNotificationConfigurationDeletionPermissionLevel permission level
	 * @return filled TO
	 */
	public BCigdEmailNotificationConfigurationDetailOTO fillEmailNotificationConfigurationDetailOTO(
			BCigdEmailNotificationConfigurationDetailOTO aEmailNotificationConfigurationDetailOTO,
			BCcEmailNotificationConfigurationEO aEmailNotificationConfigurationEO,
			List<BCiEmailNotificationEventGroupOTO> aEmailNotificationEventGroupList,
			BCnPermissionLevel aMarketFieldPermissionLevel,
			BCnPermissionLevel aEmailNotificationConfigurationModificationPermissionLevel,
			BCnPermissionLevel aEmailNotificationConfigurationDeletionPermissionLevel) {

		fillMarketContextAwareOTO(
				aEmailNotificationConfigurationDetailOTO,
				aEmailNotificationConfigurationEO.getMarket(),
				aMarketFieldPermissionLevel);

		BCcUserEO userEO = aEmailNotificationConfigurationEO.getUser();
		String email;
		BCiKeyValueOTO<BCcDataId, String> userKeyValue;
		if (userEO != null) {
			email = userEO.getEffectiveEmail();
			userKeyValue = fillKeyValueOTO(
					new BCcgdKeyValueOTO<>(),
					userEO.getUserId(),
					BCsCommonUtils.resolveDisplayName(userEO.getFirstName(), userEO.getLastName()));
		}
		else {
			email = aEmailNotificationConfigurationEO.getEmail();
			userKeyValue = null;
		}

		aEmailNotificationConfigurationDetailOTO.setEmailNotificationConfigurationId(aEmailNotificationConfigurationEO.getEmailNotificationConfigurationId());
		aEmailNotificationConfigurationDetailOTO.setUser(userKeyValue);
		aEmailNotificationConfigurationDetailOTO.setEmail(email);
		aEmailNotificationConfigurationDetailOTO.setComment(aEmailNotificationConfigurationEO.getComment());
		aEmailNotificationConfigurationDetailOTO.setEmailNotificationEventGroupList(aEmailNotificationEventGroupList);

		aEmailNotificationConfigurationDetailOTO.setChangeTimestamp(aEmailNotificationConfigurationEO.getChangeTimestamp());

		aEmailNotificationConfigurationDetailOTO.setEmailNotificationConfigurationModificationPermissionLevel(aEmailNotificationConfigurationModificationPermissionLevel);
		aEmailNotificationConfigurationDetailOTO.setEmailNotificationConfigurationDeletionPermissionLevel(aEmailNotificationConfigurationDeletionPermissionLevel);

		return aEmailNotificationConfigurationDetailOTO;
	}

	/**
	 * Fills {@link BCiEmailNotificationConfigurationDetailOTO}
	 *
	 * @param aEmailNotificationConfigurationDetailOTO TO to fill
	 * @param aMarketEO market EO
	 * @param aEmailNotificationEventGroupList email notification event group list
	 * @param aMarketFieldPermissionLevel permission level
	 * @param aEmailNotificationConfigurationModificationPermissionLevel permission level
	 * @param aEmailNotificationConfigurationDeletionPermissionLevel permission level
	 * @return filled TO
	 */
	public BCigdEmailNotificationConfigurationDetailOTO fillEmailNotificationConfigurationDetailOTOForNew(
			BCigdEmailNotificationConfigurationDetailOTO aEmailNotificationConfigurationDetailOTO,
			BCcMarketEO aMarketEO,
			List<BCiEmailNotificationEventGroupOTO> aEmailNotificationEventGroupList,
			BCnPermissionLevel aMarketFieldPermissionLevel,
			BCnPermissionLevel aEmailNotificationConfigurationModificationPermissionLevel,
			BCnPermissionLevel aEmailNotificationConfigurationDeletionPermissionLevel) {

		fillMarketContextAwareOTO(
				aEmailNotificationConfigurationDetailOTO,
				aMarketEO,
				aMarketFieldPermissionLevel);

		aEmailNotificationConfigurationDetailOTO.setEmailNotificationConfigurationId(null);
		aEmailNotificationConfigurationDetailOTO.setUser(null);
		aEmailNotificationConfigurationDetailOTO.setEmail(null);
		aEmailNotificationConfigurationDetailOTO.setComment(null);
		aEmailNotificationConfigurationDetailOTO.setEmailNotificationEventGroupList(aEmailNotificationEventGroupList);

		aEmailNotificationConfigurationDetailOTO.setChangeTimestamp(null);

		aEmailNotificationConfigurationDetailOTO.setEmailNotificationConfigurationModificationPermissionLevel(aEmailNotificationConfigurationModificationPermissionLevel);
		aEmailNotificationConfigurationDetailOTO.setEmailNotificationConfigurationDeletionPermissionLevel(aEmailNotificationConfigurationDeletionPermissionLevel);

		return aEmailNotificationConfigurationDetailOTO;
	}

	/**
	 * Fills {@link BCiEmailNotificationEventGroupOTO}
	 *
	 * @param aEmailNotificationEventGroupOTO TO to fill
	 * @param aEmailNotificationEventGroupType email notification event group type
	 * @param aEmailNotificationEventItemList email notification event item list
	 * @return filled TO
	 */
	public BCigdEmailNotificationEventGroupOTO fillEmailNotificationEventGroupOTO(
			BCigdEmailNotificationEventGroupOTO aEmailNotificationEventGroupOTO,
			BCnEmailNotificationEventGroupType aEmailNotificationEventGroupType,
			List<BCiEmailNotificationEventItemOTO> aEmailNotificationEventItemList) {

		aEmailNotificationEventGroupOTO.setEmailNotificationEventGroupName(aEmailNotificationEventGroupType.name());
		aEmailNotificationEventGroupOTO.setEmailNotificationEventItemList(aEmailNotificationEventItemList);

		return aEmailNotificationEventGroupOTO;
	}

	/**
	 * Fills {@link BCiEmailNotificationEventItemOTO}
	 *
	 * @param aEmailNotificationEventItemOTO TO to fill
	 * @param aEmailNotificationEventType email notification event type
	 * @param aIsSelected is selected
	 * @param aEmailNotificationEventFieldPermissionLevel permission level
	 * @return filled TO
	 */
	public BCigdEmailNotificationEventItemOTO fillEmailNotificationEventItemOTO(
			BCigdEmailNotificationEventItemOTO aEmailNotificationEventItemOTO,
			BCnEmailNotificationEventType aEmailNotificationEventType,
			boolean aIsSelected,
			BCnPermissionLevel aEmailNotificationEventFieldPermissionLevel) {

		aEmailNotificationEventItemOTO.setEventType(aEmailNotificationEventType);
		aEmailNotificationEventItemOTO.setSelected(aIsSelected);
		aEmailNotificationEventItemOTO.setEmailNotificationEventFieldPermissionLevel(aEmailNotificationEventFieldPermissionLevel);

		return aEmailNotificationEventItemOTO;
	}

	/**
	 * Fills {@link BCiEmailNotificationUserOTO}
	 *
	 * @param aEmailNotificationUserOTO TO to fill
	 * @param aUserEO user
	 * @return filled TO
	 */
	public BCigdEmailNotificationUserOTO fillEmailNotificationUserOTO(
			BCigdEmailNotificationUserOTO aEmailNotificationUserOTO,
			BCcUserEO aUserEO) {

		fillKeyValueOTO(
				aEmailNotificationUserOTO,
				aUserEO.getUserId(),
				BCsCommonUtils.resolveDisplayName(aUserEO.getFirstName(), aUserEO.getLastName()));

		aEmailNotificationUserOTO.setEmail(aUserEO.getEffectiveEmail());

		return aEmailNotificationUserOTO;
	}
}
