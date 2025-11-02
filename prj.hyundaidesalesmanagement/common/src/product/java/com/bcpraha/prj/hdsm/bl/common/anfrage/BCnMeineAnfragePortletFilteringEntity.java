package com.bcpraha.prj.hdsm.bl.common.anfrage;

import static com.bcpraha.common.resmng.i18n.BCsResourceManagementUtils.createDummyResourceKey;

import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.resmng.i18n.BCsResourceManagementUtils;
import com.bcpraha.prj.hdsm.bl.common.i18n.BCrgHDSMBundle;

/**
 * <p>
 * Title: {@link BCnMeineAnfragePortletFilteringEntity}
 * </p>
 * <p>
 * Description: Anfrage Portlet Filtering Entity Enum
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth.valappil
 * @date 24-05-2023 09:11
 */
@PlEnum(generateConstants = true)
public enum BCnMeineAnfragePortletFilteringEntity implements BCiLocalizedEnumItem {


	SYS_ADM(
			1,
			"System administrator",
			BCrgHDSMBundle.SYSTEM_ENUM_USERROLE_SYSTEMADMINISTRATOR),
	DEALER(
			2,
			"Dealer",
			BCrgHDSMBundle.SYSTEM_ENUM_USERROLE_HAENDLER),
	REGION_DIRECTOR(
			3,
			"Regional director",
			BCrgHDSMBundle.SYSTEM_ENUM_USERROLE_REGIONALDIRECTOR),
	DISTRICT_DIRECTOR(
			4,
			"District director",
			BCrgHDSMBundle.SYSTEM_ENUM_USERROLE_DISTRICTDIRECTOR),
	INTERNAL_DEPARTMENTS_READ_ONLY(
			5,
			"ID read only",
			BCrgHDSMBundle.SYSTEM_ENUM_USERROLE_INTERNALDEPARTMENTREADONLY),
	INTERNAL_DEPARTMENTS_ADMIN(
			6,
			"ID administrator",
			BCrgHDSMBundle.SYSTEM_ENUM_USERROLE_INTERNALDEPARTMENTADMIN),
	INTERNAL_DEPARTMENTS_PRAEMIEN(7,
			"ID Prämien",
			BCsResourceManagementUtils.createDummyResourceKey("$$Innendienst_Prämien##"));


	private final int code;
	private final String text;
	private final BCiResourceKey localizationKey;

	BCnMeineAnfragePortletFilteringEntity(int code, String aText, BCiResourceKey aLocalizationKey) {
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
	public static BCnMeineAnfragePortletFilteringEntity findItem(int aCode) {
		for (BCnMeineAnfragePortletFilteringEntity item : values()) {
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
	public static BCnMeineAnfragePortletFilteringEntity findItem(String aItemCode) {
		for (BCnMeineAnfragePortletFilteringEntity item : values()) {
			if (item.name().equals(aItemCode)) {
				return item;
			}
		}
		return null;
	}

}