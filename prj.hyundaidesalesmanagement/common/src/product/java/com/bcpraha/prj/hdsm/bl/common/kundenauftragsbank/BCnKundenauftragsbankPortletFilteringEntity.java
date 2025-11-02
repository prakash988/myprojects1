package com.bcpraha.prj.hdsm.bl.common.kundenauftragsbank;

import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.hdsm.bl.common.i18n.BCrgHDSMBundle;

/**
 * <p>
 * Title: {@link BCnKundenauftragsbankPortletFilteringEntity}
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
 * @author vaclav.pustejovsky
 * @date 29.11.2022 9:49
 */

@PlEnum(generateConstants = true)
public enum BCnKundenauftragsbankPortletFilteringEntity implements BCiLocalizedEnumItem {

	HAENDLERNETZ_GESAMT(1,"Händlernetz gesamt", BCrgHDSMBundle.HANDLERNETZ_GESAMT),
	REGION(2,"Region", BCrgHDSMBundle.REGION),
	DISTRIKT(3,"Distrikt", BCrgHDSMBundle.DISTRIKT),
	HAENDLER(5,"Händler", BCrgHDSMBundle.HANDLER);

	private final int code;
	private final String text;
	private final BCiResourceKey localizationKey;

	BCnKundenauftragsbankPortletFilteringEntity(int code, String aText, BCiResourceKey aLocalizationKey) {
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
	public static BCnKundenauftragsbankPortletFilteringEntity findItem(int aCode) {
		for (BCnKundenauftragsbankPortletFilteringEntity item : values()) {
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
	public static BCnKundenauftragsbankPortletFilteringEntity findItem(String aItemCode) {
		for (BCnKundenauftragsbankPortletFilteringEntity item : values()) {
			if (item.name().equals(aItemCode)) {
				return item;
			}
		}
		return null;
	}

}
