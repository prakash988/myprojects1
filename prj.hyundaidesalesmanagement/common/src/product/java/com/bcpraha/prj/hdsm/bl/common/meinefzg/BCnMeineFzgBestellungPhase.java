package com.bcpraha.prj.hdsm.bl.common.meinefzg;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.resmng.i18n.BCsResourceManagementUtils;
import com.bcpraha.prj.hdsm.bl.common.BCiSortedEnumItem;
import com.bcpraha.prj.hdsm.bl.common.BCsCommonUtils;
import com.bcpraha.prj.hdsm.bl.common.i18n.BCrgHDSMBundle;

/**
 * <p>
 * Title: {@link BCnMeineFzgBestellungPhase}
 * </p>
 * <p>
 * Description: Bestellung phases for Meine fahrzeuge module
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Stefan Felber
 * @date 11.12.2019 06:05:39
 */
@PlEnum(generateConstants = true)
public enum BCnMeineFzgBestellungPhase implements BCiLocalizedEnumItem, BCiPersistentItem<String>, BCiSortedEnumItem {

	BESTELLT("B", "Bestellt", BCrgHDSMBundle.BESTELLT, 1),
	FAKTURIERT("F", "Fakturiert", BCrgHDSMBundle.FAKTURIERT, 2),
	ZUGELASSEN("Z", "Zugelassen", BCrgHDSMBundle.ZUGELASSEN, 3),
	STORNIERT("S", "Storniert", BCrgHDSMBundle.STORNIERT, 4);

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;
	private final int sortIndex;

	BCnMeineFzgBestellungPhase(String aItemCode, String aText, final BCiResourceKey aLocalizationKey, final int aSortIndex) {
		this.itemCode = aItemCode;
		this.text = aText;
		this.localizationKey = aLocalizationKey;
		this.sortIndex = aSortIndex;
	}

	@Override
	public String getItemCode() {
		return itemCode;
	}

	@Override
	public String getText() {
		return text;
	}

	@Override
	public String getName() {
		return name();
	}

	@Override
	public BCiResourceKey getLocalizationKey() {
		return localizationKey;
	}

	@Override
	public int getSortIndex() {
		return sortIndex;
	}

	/**
	 * Finds item according to the code
	 *
	 * @param aItemCode Internal code
	 * @return type by item code
	 */
	public static BCnMeineFzgBestellungPhase findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnMeineFzgBestellungPhase.values(), aItemCode);
	}

}
