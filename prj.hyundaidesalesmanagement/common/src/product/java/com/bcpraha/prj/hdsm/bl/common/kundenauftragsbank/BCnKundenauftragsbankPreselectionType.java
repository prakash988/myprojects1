package com.bcpraha.prj.hdsm.bl.common.kundenauftragsbank;

import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.common.resmng.i18n.BCsResourceManagementUtils;
import com.bcpraha.prj.hdsm.bl.common.i18n.BCrgHDSMBundle;

/**
 * <p>
 * Title: {@link BCnKundenauftragsbankPreselectionType}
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
 * @date 30.11.2022 8:37
 */

@PlEnum(generateConstants = true)
public enum BCnKundenauftragsbankPreselectionType implements BCiLocalizedEnumItem {

	ENDKUNDENZULASSUNGSZIEL(1, false,"Endkundenzulassungsziel", BCrgHDSMBundle.Ø_ENDKUNDENZULASSUNGSZIEL, false),
	KUNDENAUFTRAGSREICHWEITE(2, false,"KUNDENAUFTRAGSREICHWEITE", BCrgHDSMBundle.KUNDENAUFTRAGSREICHWEITE, true),
	NW_IN_PRODUKTION(3, false,"NW_IN_PRODUKTION", BCrgHDSMBundle.NW_IN_PRODUKTION, false),
	NW_IM_TRANSIT(4, false,"NW_IM_TRANSIT", BCrgHDSMBundle.NW_IM_TRANSIT, false),
	NW_IM_HMD_LAGER(5, false,"NW_IM_HMD_LAGER", BCrgHDSMBundle.NW_IM_HMD_LAGER, false),
	NW_IM_HAENDLERBESTAND_FAKTURIERT(6, false,"NW_IM_HAENDLERBESTAND_FAKTURIERT", BCrgHDSMBundle.NW_HANDLERBESTAND__FAKTURIERT_, false),
	NW_IM_HAENDLERBESTAND_FAKTURIERT_BESTAETIGT(9, false,"NW_IM_HAENDLERBESTAND_FAKTURIERT_BESTAETIGT", BCrgHDSMBundle.NW_HANDLERBESTAND__FAKTURIERT_UND_BESTATIGT_, false),
	VFW_IM_HAENDLERBESTAND(7, false,"VFW_IM_HAENDLERBESTAND", BCrgHDSMBundle.VFW_IM_HANDLERBESTAND, true),
	KUNDENAUFTRAGSBANK_TOTAL(8, true,"KUNDENAUFTRAGSBANK_TOTAL", BCrgHDSMBundle.KUNDENAUFTRAGSBANK_TOTAL, false);

	private final int code;
	private final String text;
	private final boolean isBold;
	private final BCiResourceKey localizationKey;

	private final boolean addLineAfter;

	BCnKundenauftragsbankPreselectionType(int code, boolean isBold, String aText, BCiResourceKey aLocalizationKey, boolean aAddLineAfter) {
		this.code = code;
		this.isBold = isBold;
		text = aText;
		localizationKey = aLocalizationKey;
		addLineAfter = aAddLineAfter;
	}

	@Override
	public String getText() {
		return text;
	}

	@Override
	public String getName() {
		return name();
	}

	/**
	 * @return the bold
	 */
	public boolean isBold() {
		return isBold;
	}

	public boolean addLineAfter() {
		return addLineAfter;
	}

	@Override
	public BCiResourceKey getLocalizationKey() {
		return localizationKey;
	}

	/**
	 * Finds item according to the code
	 *
	 * @param aCode Internal code
	 * @return type by item code
	 */
	public static BCnKundenauftragsbankPreselectionType findItem(int aCode) {
		for (BCnKundenauftragsbankPreselectionType item : values()) {
			if (item.code == aCode) {
				return item;
			}
		}
		return null;
	}

}

