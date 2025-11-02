package com.bcpraha.prj.psafs.bl.common.util;

import com.bcpraha.common.common.BCcgdLocalizedEnumOTO;
import com.bcpraha.common.common.BCiLocalizedEnumOTO;
import com.bcpraha.common.common.BCigdLocalizedEnumOTO;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;

/**
 * <p>
 * Title: {@link BCsLocalizedEnumUtils}
 * </p>
 * <p>
 * Description: Utils for localized enums
 * </p>
 * <p>
 * Copyright: Copyright (c) 2011 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.krcmar
 * @version $Rev:$
 * @date 12.12.2011 11:09:58
 */
public class BCsLocalizedEnumUtils {

	/**
	 * @param aEnum enum object
	 * @return initialized {@link BCiLocalizedEnumOTO}
	 */
	public static BCiLocalizedEnumOTO initializeLocalizedEnumOTO(final BCiLocalizedEnumItem aEnum) {
		return fillLocalizedEnumOTO(new BCcgdLocalizedEnumOTO(), aEnum);
	}

	/**
	 * @param aLocalizedEnumOTO TO to fill
	 * @param aEnum enum
	 * @return filled enum OTO
	 */
	public static BCigdLocalizedEnumOTO fillLocalizedEnumOTO(BCigdLocalizedEnumOTO aLocalizedEnumOTO, BCiLocalizedEnumItem aEnum) {
		aLocalizedEnumOTO.setId(aEnum.toString());
		aLocalizedEnumOTO.setText(BCsLocalizator.getText(aEnum.getLocalizationKey()));

		return aLocalizedEnumOTO;
	}
}
