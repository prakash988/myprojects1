package com.bcpraha.prj.sdsc.bl.common.competition;

import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.sdsc.bl.common.i18n.BCrgSDSCBundle;

/**
 * <p>Title: {@link BCnTrophyState}</p>
 * <p>Description: Salesman trophy state</p>
 * <p>Copyright: Copyright (c) 2011 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 1523 $
 * @date 14.9.2011 10:18:53
 */

@PlEnum(generateConstants = true)
public enum BCnTrophyState implements BCiLocalizedEnumItem {

	COMING_SOON("Comming soon", BCrgSDSCBundle.ENUM_TROPHYSTATE_COMINGSOON),
	NEW("New", BCrgSDSCBundle.ENUM_TROPHYSTATE_NEW),
	RUNNING("Running", BCrgSDSCBundle.ENUM_TROPHYSTATE_RUNNING),
	CLOSED("Closed", BCrgSDSCBundle.ENUM_TROPHYSTATE_CLOSED);

	private final String text;
	private final BCiResourceKey localizationKey;

	/**
	 * @param aText text
	 * @param aLocalizationKey localization key
	 */
	BCnTrophyState(String aText, BCiResourceKey aLocalizationKey) {
		text = aText;
		localizationKey = aLocalizationKey;
	}

	@Override
	public String getName() {
		return name();
	}

	@Override
	public String getText() {
		return text;
	}

	@Override
	public BCiResourceKey getLocalizationKey() {
		return localizationKey;
	}
}
