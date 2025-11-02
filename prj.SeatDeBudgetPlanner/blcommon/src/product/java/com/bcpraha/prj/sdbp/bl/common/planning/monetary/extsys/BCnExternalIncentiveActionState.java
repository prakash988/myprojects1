package com.bcpraha.prj.sdbp.bl.common.planning.monetary.extsys;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.sdbp.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdbp.bl.common.i18n.BCrgSDBPBundle;

/**
 * <p>
 * Title: {@link BCnExternalIncentiveActionState}
 * </p>
 * <p>
 * Description: External incentive action state
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 07.04.2020 15:37
 */
public enum BCnExternalIncentiveActionState implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	NEW_INACTIVE(
			"D",
			"New inactive",
			BCrgSDBPBundle.EXTSYS_ENUM_EXTERNALINCENTIVEACTIONSTATE_NEW_INACTIVE),
	NEW_ACTIVE(
			"N",
			"New active",
			BCrgSDBPBundle.EXTSYS_ENUM_EXTERNALINCENTIVEACTIONSTATE_NEW_ACTIVE),
	FREE_FOR_NEW_APPLICATIONS(
			"F",
			"Free for new applications",
			BCrgSDBPBundle.EXTSYS_ENUM_EXTERNALINCENTIVEACTIONSTATE_FREE_FOR_NEW_APPLI),
	FREE_FOR_BOOKING(
			"B",
			"Free for booking",
			BCrgSDBPBundle.EXTSYS_ENUM_EXTERNALINCENTIVEACTIONSTATE_FREE_FOR_BOOKING),
	CLOSED_FOR_NEW_APPLICATIONS(
			"A",
			"Closed for new applications",
			BCrgSDBPBundle.EXTSYS_ENUM_EXTERNALINCENTIVEACTIONSTATE_CLOSED_FOR_NEW_APP),
	CLOSED(
			"C",
			"Closed",
			BCrgSDBPBundle.EXTSYS_ENUM_EXTERNALINCENTIVEACTIONSTATE_CLOSED),
	DELETED(
			"X",
			"Deleted",
			BCrgSDBPBundle.EXTSYS_ENUM_EXTERNALINCENTIVEACTIONSTATE_DELETED);

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;

	BCnExternalIncentiveActionState(String aItemCode, String aText, BCiResourceKey aLocalizationKey) {
		itemCode = aItemCode;
		text = aText;
		localizationKey = aLocalizationKey;
	}

	@Override
	public String getItemCode() {
		return itemCode;
	}

	@Override
	public BCiResourceKey getLocalizationKey() {
		return localizationKey;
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
	 * Finds item according to the code
	 *
	 * @param aItemCode Internal code
	 * @return type by item code
	 */
	public static BCnExternalIncentiveActionState findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnExternalIncentiveActionState.values(), aItemCode);
	}

}
