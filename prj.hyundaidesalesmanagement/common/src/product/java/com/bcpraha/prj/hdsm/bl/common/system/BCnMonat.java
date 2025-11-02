package com.bcpraha.prj.hdsm.bl.common.system;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.hdsm.bl.common.BCiSortedEnumItem;
import com.bcpraha.prj.hdsm.bl.common.BCsCommonUtils;
import com.bcpraha.prj.hdsm.bl.common.i18n.BCrgHDSMBundle;

/**
 * <p>
 * Title: {@link BCnMonat}
 * </p>
 * <p>
 * Description: Monat type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 2/22/2019 3:42 PM
 */
@PlEnum(generateConstants = true)
public enum BCnMonat implements BCiPersistentItem<String>, BCiLocalizedEnumItem, BCiSortedEnumItem {

	JANUAR(1, "Januar", "Januar", BCrgHDSMBundle.SYSTEM_ENUM_MONAT_JANUAR, 1),
	FEBRUAR(2, "Februar", "Februar", BCrgHDSMBundle.SYSTEM_ENUM_MONAT_FEBRUAR, 2),
	MAERZ(3, "Maerz", "März", BCrgHDSMBundle.SYSTEM_ENUM_MONAT_MAERZ, 3),
	APRIL(4,"April", "April", BCrgHDSMBundle.SYSTEM_ENUM_MONAT_APRIL, 4),
	MAI(5,"Mai", "Mai", BCrgHDSMBundle.SYSTEM_ENUM_MONAT_MAI, 5),
	JUNI(6,"Juni", "Juni", BCrgHDSMBundle.SYSTEM_ENUM_MONAT_JUNI, 6),
	JULI(7,"Juli", "Juli", BCrgHDSMBundle.SYSTEM_ENUM_MONAT_JULI, 7),
	AUGUST(8,"August", "August", BCrgHDSMBundle.SYSTEM_ENUM_MONAT_AUGUST, 8),
	SEPTEMBER(9,"September", "September", BCrgHDSMBundle.SYSTEM_ENUM_MONAT_SEPTEMBER, 9),
	OKTOBER(10,"Oktober", "Oktober", BCrgHDSMBundle.SYSTEM_ENUM_MONAT_OKTOBER, 10),
	NOVEMBER(11,"November", "November", BCrgHDSMBundle.SYSTEM_ENUM_MONAT_NOVEMBER, 11),
	DEZEMBER(12,"Dezember", "Dezember", BCrgHDSMBundle.SYSTEM_ENUM_MONAT_DEZEMBER, 12);

	private final int idMonat;
	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;
	private final int sortIndex;

	BCnMonat(int aIdMonat, String aItemCode, String aText, BCiResourceKey aLocalizationKey, int aSortIndex) {
		itemCode = aItemCode;
		text = aText;
		localizationKey = aLocalizationKey;
		idMonat = aIdMonat;
		sortIndex = aSortIndex;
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
	public String getItemCode() {
		return itemCode;
	}

	@Override
	public BCiResourceKey getLocalizationKey() {
		return localizationKey;
	}

	/**
	 * @return the idMonat
	 */
	public int getIdMonat() {
		return idMonat;
	}

	/**
	 * @return the sortIndex
	 */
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
	public static BCnMonat findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnMonat.values(), aItemCode);
	}

	/**
	 * Find Monat by monat idMonat
	 *
	 * @param aIdMonat id of monat (1-12)
	 * @return BCnMonat object
	 */
	public static BCnMonat findItemByMonatId(int aIdMonat) {
		for (BCnMonat monat : BCnMonat.values()) {
			if (monat.getIdMonat() == aIdMonat) {
				return monat;
			}
		}
		return null;
	}

}
