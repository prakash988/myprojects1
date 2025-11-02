package com.bcpraha.prj.hdsm.bl.common.meinefzg;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.hdsm.bl.common.BCiSortedEnumItem;
import com.bcpraha.prj.hdsm.bl.common.BCsCommonUtils;
import com.bcpraha.prj.hdsm.bl.common.i18n.BCrgHDSMBundle;

/**
 * <p>
 * Title: {@link BCnMeineFzgTagenInterval}
 * </p>
 * <p>
 * Description: Tagen interval for Meine fahrzeuge module
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Stefan Felber
 * @date 10.12.2019 09:46:44
 */
@PlEnum(generateConstants = true)
public enum BCnMeineFzgTagenInterval implements BCiLocalizedEnumItem, BCiPersistentItem<String>, BCiSortedEnumItem {

	LESS_EQUAL_THAN_90_TAGE("<= 90 Tage", "<= 90 Tage", BCrgHDSMBundle.___90_TAGE, 1),
	BETWEEN_91_TO_180_TAGE("91-180 Tage", "91-180 Tage", BCrgHDSMBundle._91___180_TAGE, 2),
	GREATER_THAN_180_TAGE("> 180 Tage", "> 180 Tage", BCrgHDSMBundle.__180_TAGE, 3);

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;
	private final int sortIndex;

	BCnMeineFzgTagenInterval(String aItemCode, String aText, final BCiResourceKey aLocalizationKey, final int aSortIndex) {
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
	public static BCnMeineFzgTagenInterval findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnMeineFzgTagenInterval.values(), aItemCode);
	}

}
