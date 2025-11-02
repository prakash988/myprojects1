package com.bcpraha.prj.psafs.bl.facade.admin.email;

import java.util.List;

import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCcgdKeyValueOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.admin.email.BCiEmailTemplateConfigurationItemOTO;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonTOHelper;
import com.bcpraha.prj.psafs.bl.facade.to.admin.email.BCiEmailTemplateConfigurationBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.email.BCiEmailTemplateConfigurationDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.email.BCigdEmailTemplateConfigurationBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.email.BCigdEmailTemplateConfigurationDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiLanguageKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCigdLanguageKeyValueOTO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcEmailTemplateConfigurationEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcLanguageEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;

/**
 * <p>
 * Title: {@link BCcEmailTemplateConfigurationTOHelper}
 * </p>
 * <p>
 * Description: Financial Approval Email Configuration TO Helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 20.09.2022 9:08
 */
@Service
public class BCcEmailTemplateConfigurationTOHelper extends BCcCommonTOHelper {

	/**
	 * Fills {@link BCiEmailTemplateConfigurationBrowseViewOTO}
	 *
	 * @param aEmailTemplateConfigurationBrowseViewOTO TO to fill
	 * @param aEmailTemplateConfigurationItemList email template configuration item list
	 * @param aEmailTemplateConfigurationItemCount email template configuration item count
	 * @param aEmailTemplateConfigurationListExportPermissionLevel email template configuration list export permission level
	 * @param aEmailTemplateConfigurationCreationPermissionLevel email template configuration creation permission level
	 * @return filled TO
	 */
	public BCigdEmailTemplateConfigurationBrowseViewOTO fillEmailTemplateConfigurationBrowseViewOTO(
			BCigdEmailTemplateConfigurationBrowseViewOTO aEmailTemplateConfigurationBrowseViewOTO,
			List<BCiEmailTemplateConfigurationItemOTO> aEmailTemplateConfigurationItemList,
			Long aEmailTemplateConfigurationItemCount,
			BCnPermissionLevel aEmailTemplateConfigurationListExportPermissionLevel,
			BCnPermissionLevel aEmailTemplateConfigurationCreationPermissionLevel) {

		fillBaseDataList(
				aEmailTemplateConfigurationBrowseViewOTO,
				aEmailTemplateConfigurationItemList,
				aEmailTemplateConfigurationItemCount);

		aEmailTemplateConfigurationBrowseViewOTO.setEmailTemplateConfigurationListExportPermissionLevel(
				aEmailTemplateConfigurationListExportPermissionLevel);

		aEmailTemplateConfigurationBrowseViewOTO.setEmailTemplateConfigurationCreationPermissionLevel(
				aEmailTemplateConfigurationCreationPermissionLevel);

		return aEmailTemplateConfigurationBrowseViewOTO;
	}

	/**
	 * Fills {@link BCiEmailTemplateConfigurationDetailOTO}
	 *
	 * @param aEmailTemplateConfigurationDetailOTO OTO to fill
	 * @param aEmailTemplateConfigurationEO the source data
	 * @param aEmailTemplateConfigurationModificationPermissionLevel the permission level
	 * @param aEmailTemplateConfigurationDeletionPermissionLevel the permission level
	 * @return filled OTO
	 */
	public BCigdEmailTemplateConfigurationDetailOTO fillEmailTemplateConfigurationDetailOTO(
			BCigdEmailTemplateConfigurationDetailOTO aEmailTemplateConfigurationDetailOTO,
			BCcEmailTemplateConfigurationEO aEmailTemplateConfigurationEO,
			BCnPermissionLevel aEmailTemplateConfigurationModificationPermissionLevel,
			BCnPermissionLevel aEmailTemplateConfigurationDeletionPermissionLevel) {

		BCiKeyValueOTO<BCcDataId, String> marketOTO = createNullableKeyValueOTO(
				aEmailTemplateConfigurationEO.getMarket(),
				BCcMarketEO::getMarketId,
				BCcMarketEO::getMarketName);

		BCcLanguageEO languageEO = aEmailTemplateConfigurationEO.getLanguage();
		BCiKeyValueOTO<BCcDataId, String> languageOTO = fillKeyValueOTO(
				new BCcgdKeyValueOTO<>(),
				languageEO.getLanguageId(),
				languageEO.getLanguageName());

		aEmailTemplateConfigurationDetailOTO.setEmailTemplateConfigurationId(
				aEmailTemplateConfigurationEO.getEmailTemplateConfigurationId());
		aEmailTemplateConfigurationDetailOTO.setEmailTemplateContext(aEmailTemplateConfigurationEO.getEmailTemplateType().getContext());
		aEmailTemplateConfigurationDetailOTO.setEmailTemplateType(aEmailTemplateConfigurationEO.getEmailTemplateType());
		aEmailTemplateConfigurationDetailOTO.setMarket(marketOTO);
		aEmailTemplateConfigurationDetailOTO.setLanguage(languageOTO);
		aEmailTemplateConfigurationDetailOTO.setSubject(aEmailTemplateConfigurationEO.getSubject());
		aEmailTemplateConfigurationDetailOTO.setBody(aEmailTemplateConfigurationEO.getBody());
		aEmailTemplateConfigurationDetailOTO.setCreatedByUserName(resolveDisplayName(aEmailTemplateConfigurationEO.getCreatedBy()));
		aEmailTemplateConfigurationDetailOTO.setCreatedAt(aEmailTemplateConfigurationEO.getCreatedAt());
		aEmailTemplateConfigurationDetailOTO.setChangedByUserName(resolveDisplayName(aEmailTemplateConfigurationEO.getChangedBy()));
		aEmailTemplateConfigurationDetailOTO.setChangedAt(aEmailTemplateConfigurationEO.getChangedAt());

		aEmailTemplateConfigurationDetailOTO.setChangeTimestamp(aEmailTemplateConfigurationEO.getChangeTimestamp());

		aEmailTemplateConfigurationDetailOTO.setEmailTemplateConfigurationModificationPermissionLevel(
				aEmailTemplateConfigurationModificationPermissionLevel);
		aEmailTemplateConfigurationDetailOTO.setEmailTemplateConfigurationDeletionPermissionLevel(
				aEmailTemplateConfigurationDeletionPermissionLevel);

		return aEmailTemplateConfigurationDetailOTO;
	}

	/**
	 * Fills {@link BCiEmailTemplateConfigurationDetailOTO}
	 *
	 * @param aEmailTemplateConfigurationDetailOTO OTO to fill
	 * @param aEmailTemplateConfigurationModificationPermissionLevel the permission level
	 * @param aEmailTemplateConfigurationDeletionPermissionLevel the permission level
	 * @return filled OTO
	 */
	public BCigdEmailTemplateConfigurationDetailOTO fillEmailTemplateConfigurationDetailOTOForNew(
			BCigdEmailTemplateConfigurationDetailOTO aEmailTemplateConfigurationDetailOTO,
			BCnPermissionLevel aEmailTemplateConfigurationModificationPermissionLevel,
			BCnPermissionLevel aEmailTemplateConfigurationDeletionPermissionLevel) {

		aEmailTemplateConfigurationDetailOTO.setEmailTemplateConfigurationId(null);
		aEmailTemplateConfigurationDetailOTO.setEmailTemplateContext(null);
		aEmailTemplateConfigurationDetailOTO.setEmailTemplateType(null);
		aEmailTemplateConfigurationDetailOTO.setMarket(createAllItemKeyValueOTO());
		aEmailTemplateConfigurationDetailOTO.setLanguage(null);
		aEmailTemplateConfigurationDetailOTO.setSubject(null);
		aEmailTemplateConfigurationDetailOTO.setBody(null);
		aEmailTemplateConfigurationDetailOTO.setCreatedByUserName(null);
		aEmailTemplateConfigurationDetailOTO.setCreatedAt(null);
		aEmailTemplateConfigurationDetailOTO.setChangedByUserName(null);
		aEmailTemplateConfigurationDetailOTO.setChangedAt(null);

		aEmailTemplateConfigurationDetailOTO.setChangeTimestamp(null);

		aEmailTemplateConfigurationDetailOTO.setEmailTemplateConfigurationModificationPermissionLevel(
				aEmailTemplateConfigurationModificationPermissionLevel);
		aEmailTemplateConfigurationDetailOTO.setEmailTemplateConfigurationDeletionPermissionLevel(
				aEmailTemplateConfigurationDeletionPermissionLevel);

		return aEmailTemplateConfigurationDetailOTO;
	}

}
