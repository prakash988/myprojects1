package com.bcpraha.prj.hdsm.bl.common.bluelinkaktivierungsrate;

import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.hdsm.bl.common.i18n.BCrgHDSMBundle;

/**
 * <p>
 * Title: {@link BCnBluelinkAktivierungsratePortletFilteringEntity}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author radka.kolembusova
 * @date 22.06.2023
 */

@PlEnum(generateConstants = true)
public enum BCnBluelinkAktivierungsratePortletFilteringEntity implements BCiLocalizedEnumItem {

	HAENDLERNETZ_GESAMT(1,"Händlernetz gesamt", BCrgHDSMBundle.HANDLERNETZ_GESAMT),
	REGION(2,"Region", BCrgHDSMBundle.REGION),
	DISTRIKT(3,"Distrikt", BCrgHDSMBundle.DISTRIKT),
	HAENDLER(5,"Händler", BCrgHDSMBundle.HANDLER);

	private final int code;
	private final String text;
	private final BCiResourceKey localizationKey;

	BCnBluelinkAktivierungsratePortletFilteringEntity(int code, String aText, BCiResourceKey aLocalizationKey) {
		this.code = code;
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

	/**
	 * @return the code
	 */
	public int getCode() {
		return code;
	}

	/**
	 * Finds item according to the code
	 *
	 * @param aCode Internal code
	 * @return type by item code
	 */
	public static BCnBluelinkAktivierungsratePortletFilteringEntity findItem(int aCode) {
		for (BCnBluelinkAktivierungsratePortletFilteringEntity item : values()) {
			if (item.code == aCode) {
				return item;
			}
		}
		return null;
	}


	/**
	 * Finds item according to the code
	 *
	 * @param aItemCode Internal code
	 * @return type by item code
	 */
	public static BCnBluelinkAktivierungsratePortletFilteringEntity findItem(String aItemCode) {
		for (BCnBluelinkAktivierungsratePortletFilteringEntity item : values()) {
			if (item.name().equals(aItemCode)) {
				return item;
			}
		}
		return null;
	}

}
