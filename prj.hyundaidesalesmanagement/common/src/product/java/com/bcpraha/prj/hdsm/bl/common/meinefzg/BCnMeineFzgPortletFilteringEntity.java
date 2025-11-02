package com.bcpraha.prj.hdsm.bl.common.meinefzg;

import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.hdsm.bl.common.i18n.BCrgHDSMBundle;

/**
 * <p>
 * Title: {@link BCnMeineFzgPortletFilteringEntity}
 * </p>
 * <p>
 * Description: Enum for filtering entities in  Meine Fahrzeuge portlet.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Stefan Felber
 * @date 30.10.2019 11:27:43
 */
@PlEnum(generateConstants = true)
public enum BCnMeineFzgPortletFilteringEntity implements BCiLocalizedEnumItem {

	HAENDLERNETZ_GESAMT(1,"Händlernetz gesamt", BCrgHDSMBundle.HANDLERNETZ_GESAMT),
  REGION(2,"Region", BCrgHDSMBundle.REGION),
	DISTRIKT(3,"Distrikt", BCrgHDSMBundle.DISTRIKT),
	HAENDLER_GRUPPE(4,"Händlergruppe", BCrgHDSMBundle.HANDLERGRUPPE),
	HAENDLER(5,"Händler", BCrgHDSMBundle.HANDLER);

	private final int code;
	private final String text;
	private final BCiResourceKey localizationKey;

	BCnMeineFzgPortletFilteringEntity(int code, String aText, BCiResourceKey aLocalizationKey) {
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
	public static BCnMeineFzgPortletFilteringEntity findItem(int aCode) {
		for (BCnMeineFzgPortletFilteringEntity item : values()) {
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
	public static BCnMeineFzgPortletFilteringEntity findItem(String aItemCode) {
		for (BCnMeineFzgPortletFilteringEntity item : values()) {
			if (item.name().equals(aItemCode)) {
				return item;
			}
		}
		return null;
	}

}
