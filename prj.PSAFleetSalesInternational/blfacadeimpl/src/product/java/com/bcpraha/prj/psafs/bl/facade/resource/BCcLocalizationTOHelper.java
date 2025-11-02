package com.bcpraha.prj.psafs.bl.facade.resource;

import java.util.List;

import org.springframework.stereotype.Service;

import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonTOHelper;
import com.bcpraha.prj.psafs.bl.facade.to.resource.localization.BCiLocalizationDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.resource.localization.BCiLocalizedValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.resource.localization.BCigdLocalizationDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.resource.localization.BCigdLocalizedValueOTO;
import com.bcpraha.prj.psafs.dal.eo.resource.BCcResourceKeyEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcLanguageEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcLocaleEO;

/**
 * <p>
 * Title: {@link BCcLocalizationTOHelper}
 * </p>
 * <p>
 * Description: Localization TO helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 30.05.2023 12:20
 */
@Service
public class BCcLocalizationTOHelper extends BCcCommonTOHelper {

	/**
	 * Fills {@link BCiLocalizationDetailOTO}
	 *
	 * @param aLocalizationDetailOTO TO to fill
	 * @param aResourceKeyEO resource key EO
	 * @param aLocalizedValueList localized value list
	 * @param aLocalizationModificationPermissionLevel modification permission level
	 * @return filled TO
	 */
	public BCigdLocalizationDetailOTO fillLocalizationDetailOTO(
			BCigdLocalizationDetailOTO aLocalizationDetailOTO,
			BCcResourceKeyEO aResourceKeyEO,
			String aDefaultValue,
			List<BCiLocalizedValueOTO> aLocalizedValueList,
			BCnPermissionLevel aLocalizationModificationPermissionLevel) {

		aLocalizationDetailOTO.setResourceKeyId(aResourceKeyEO.getResourceKeyId());
		aLocalizationDetailOTO.setDefaultValue(aDefaultValue);
		aLocalizationDetailOTO.setLocalizedValueList(aLocalizedValueList);
		aLocalizationDetailOTO.setLocalizationModificationPermissionLevel(aLocalizationModificationPermissionLevel);

		return aLocalizationDetailOTO;
	}

	/**
	 * Fills {@link BCiLocalizedValueOTO}
	 *
	 * @param aLocalizedValueOTO TO to fill
	 * @param aLocaleEO locale EO
	 * @param aValue value
	 * @return filled TO
	 */
	public BCigdLocalizedValueOTO fillLocalizedValueOTO(BCigdLocalizedValueOTO aLocalizedValueOTO, BCcLocaleEO aLocaleEO, String aValue) {

		BCcLanguageEO languageEO = aLocaleEO.getLanguage();

		aLocalizedValueOTO.setLocaleId(aLocaleEO.getLocaleId());
		aLocalizedValueOTO.setLanguageId(languageEO.getLanguageId());
		aLocalizedValueOTO.setLanguageName(languageEO.getLanguageName());
		aLocalizedValueOTO.setLanguageIso2Code(languageEO.getIso2Code());
		aLocalizedValueOTO.setValue(aValue);

		return aLocalizedValueOTO;
	}

}
