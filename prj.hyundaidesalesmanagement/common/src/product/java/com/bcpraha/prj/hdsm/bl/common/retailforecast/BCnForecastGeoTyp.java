package com.bcpraha.prj.hdsm.bl.common.retailforecast;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.resmng.i18n.BCsResourceManagementUtils;
import com.bcpraha.prj.hdsm.bl.common.BCiSortedEnumItem;
import com.bcpraha.prj.hdsm.bl.common.BCsCommonUtils;
import com.bcpraha.prj.hdsm.bl.common.i18n.BCrgHDSMBundle;
import com.bcpraha.prj.hdsm.bl.common.meinefzg.BCnMeineFzgPortletFilteringEntity;
import com.bcpraha.prj.hdsm.bl.common.system.BCnMandant;

/**
 * <p>
 * Title: {@link BCnForecastGeoTyp}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vaclav.pustejovsky
 * @date 25.11.2020 11:03
 */

@PlEnum(generateConstants = true)
public enum BCnForecastGeoTyp implements BCiLocalizedEnumItem {

	HAENDLERNETZ_GESAMT(1,"Händlernetz gesamt", BCrgHDSMBundle.HANDLERNETZ_GESAMT),
	REGION(2,"Region", BCrgHDSMBundle.REGION),
	DISTRIKT(3,"Distrikt", BCrgHDSMBundle.DISTRIKT);

	private final int code;
	private final String text;
	private final BCiResourceKey localizationKey;

	BCnForecastGeoTyp(int code, String aText, BCiResourceKey aLocalizationKey) {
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
	public static BCnForecastGeoTyp findItem(int aCode) {
		for (BCnForecastGeoTyp item : values()) {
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
	public static BCnForecastGeoTyp findItem(String aItemCode) {
		for (BCnForecastGeoTyp item : values()) {
			if (item.name().equals(aItemCode)) {
				return item;
			}
		}
		return null;
	}

}
