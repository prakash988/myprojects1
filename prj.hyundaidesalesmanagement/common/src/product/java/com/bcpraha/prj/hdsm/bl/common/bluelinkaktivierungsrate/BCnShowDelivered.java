package com.bcpraha.prj.hdsm.bl.common.bluelinkaktivierungsrate;

import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.common.resmng.i18n.BCsResourceManagementUtils;
import com.bcpraha.prj.hdsm.bl.common.i18n.BCrgHDSMBundle;

/**
 * <p>
 * Title: {@link BCnShowDelivered}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author radka.kolembusova
 * @date 12.07.2023 14:28
 */
@PlEnum(generateConstants = true)
public enum BCnShowDelivered implements BCiLocalizedEnumItem {

	/* @formatter:off */
	SHOW_ONLY_DELIVERED(1, "Nur angelieferte Fahrzeuge",
			BCrgHDSMBundle.NUR_ANGELIEFERTE_FAHRZEUGE),
	SHOW_ALL(2, "Alle Fahrzeuge",
			BCrgHDSMBundle.ALLE_FAHRZEUGE);
	private final int code;
	private final String text;
	private final BCiResourceKey localizationKey;

	BCnShowDelivered(int aCode, String aText, BCiResourceKey aLocalizationKey) {
		this.code = aCode;
		text = aText;
		localizationKey = aLocalizationKey;
	}

	/**
	 * Finds item according to the code
	 *
	 * @param aCode Internal code
	 * @return type by item code
	 */
	public static BCnShowDelivered findItem(int aCode) {
		for (BCnShowDelivered item : values()) {
			if (item.code == aCode) {
				return item;
			}
		}
		return null;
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
}
