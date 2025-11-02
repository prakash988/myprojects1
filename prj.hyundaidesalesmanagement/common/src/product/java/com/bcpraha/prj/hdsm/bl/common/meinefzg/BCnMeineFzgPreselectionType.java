package com.bcpraha.prj.hdsm.bl.common.meinefzg;

import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.hdsm.bl.common.grid.BCnMeineFzgGridViewType;
import com.bcpraha.prj.hdsm.bl.common.i18n.BCrgHDSMBundle;

/**
 * <p>
 * Title: {@link BCnMeineFzgPreselectionType}
 * </p>
 * <p>
 * Description: Preselection type for portlet of Meine Fahrzeuge module
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Stefan Felber
 * @date 30.10.2019 13:04:54
 */
@PlEnum(generateConstants = true)
public enum BCnMeineFzgPreselectionType implements BCiLocalizedEnumItem {

	MEINE_OFFENEN_BESTELLUNGEN(1, true,"Meine offenen Bestellungen", BCrgHDSMBundle.MEINE_OFFENEN_BESTELLUNGEN, BCnMeineFzgGridViewType.MEINE_OFFENEN_BESTELLUNGEN),
	MEINE_LAGERBESTAND(2, true,"Mein Lagerbestand (unzugelassen)", BCrgHDSMBundle.MEIN_LAGERBESTAND__UNZUGELASSEN_, BCnMeineFzgGridViewType.MEINE_LAGERBESTAND),
	MEINE_LAGERBESTAND_LESS(3, false,"<= 90 Tage", BCrgHDSMBundle.___90_TAGE, BCnMeineFzgGridViewType.MEINE_LAGERBESTAND_LESS),
	MEINE_LAGERBESTAND_IN_BETWEEN(4, false,"91 - 180 Tage", BCrgHDSMBundle._91___180_TAGE, BCnMeineFzgGridViewType.MEINE_LAGERBESTAND_IN_BETWEEN),
	MEINE_LAGERBESTAND_GREATER(5, false,"> 180 Tage", BCrgHDSMBundle.__180_TAGE, BCnMeineFzgGridViewType.MEINE_LAGERBESTAND_GREATER),
	MEINE_VFW(10, true,"Meine Vorführwagen", BCrgHDSMBundle.MEINE_VORFUHRWAGEN, BCnMeineFzgGridViewType.MEINE_VFW),
	MEINE_VFW_LESS(11, false,"<= 90 Tage", BCrgHDSMBundle.___90_TAGE, BCnMeineFzgGridViewType.MEINE_VFW_LESS),
	MEINE_VFW_IN_BETWEEN(12, false,"91 - 180 Tage", BCrgHDSMBundle._91___180_TAGE, BCnMeineFzgGridViewType.MEINE_VFW_IN_BETWEEN),
	MEINE_VFW_GREATER(13, false,"> 180 Tage", BCrgHDSMBundle.__180_TAGE, BCnMeineFzgGridViewType.MEINE_VFW_GREATER),
	BESTAND_GESAMT(20, true,"Bestand ges. > 90 Tage (ab Händlerankunft)", BCrgHDSMBundle.BESTAND_GES____90_TAGE__AB_HANDLERANKUNFT_, BCnMeineFzgGridViewType.BESTAND_GESAMT),
	MEINE_RETAILS(21, true,"Meine Retails (aktuelles Jahr)", BCrgHDSMBundle.MEINE_RETAILS__AKTUELLES_JAHR_, BCnMeineFzgGridViewType.MEINE_RETAILS);

	private final int code;
	private final String text;
	private final boolean isMain;
	private final BCiResourceKey localizationKey;
	private final BCnMeineFzgGridViewType gridViewType;

	BCnMeineFzgPreselectionType(int code, boolean isMain, String aText, BCiResourceKey aLocalizationKey, BCnMeineFzgGridViewType aGridViewType) {
		this.code = code;
		this.isMain = isMain;
		text = aText;
		localizationKey = aLocalizationKey;
		gridViewType = aGridViewType;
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
	 * @return the main
	 */
	public boolean isMain() {
		return isMain;
	}

	@Override
	public BCiResourceKey getLocalizationKey() {
		return localizationKey;
	}

	/**
	 * @return the gridViewType
	 */
	public BCnMeineFzgGridViewType getGridViewType() {
		return gridViewType;
	}

	/**
	 * Finds item according to the code
	 *
	 * @param aCode Internal code
	 * @return type by item code
	 */
	public static BCnMeineFzgPreselectionType findItem(int aCode) {
		for (BCnMeineFzgPreselectionType item : values()) {
			if (item.code == aCode) {
				return item;
			}
		}
		return null;
	}

}
