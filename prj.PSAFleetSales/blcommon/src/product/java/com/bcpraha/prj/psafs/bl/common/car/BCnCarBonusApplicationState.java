package com.bcpraha.prj.psafs.bl.common.car;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnCarBonusApplicationState}
 * </p>
 * <p>
 * Description: Car bonus application state
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 186 $
 * @date 13.3.2014 16:24:06
 */
@PlEnum(generateConstants = true)
public enum BCnCarBonusApplicationState implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	APPLIED("A", "Applied", BCrgPSAFSBundle.CAR_ENUM_CARBONUSAPPLICATIONSTATE_APPLIED),
	INCOMPLETE(
			"I",
			"Incomplete",
			BCrgPSAFSBundle.CAR_ENUM_CARBONUSAPPLICATIONSTATE_INCOMPLETE),
	FAULTY("E", "Faulty", BCrgPSAFSBundle.CAR_ENUM_CARBONUSAPPLICATIONSTATE_FAULTY),
	/* HPTASK roman.kunovsky 18.07.2018 8:40 rename the resource key */
	PREPARED_FOR_ESSOR("R", "Prepared for ESSOR", BCrgPSAFSBundle.CAR_ENUM_CARBONUSAPPLICATIONSTATE_PREPARED),
	PREPARED_FOR_PROFLEETS("F", "Prepared for Profleets", BCrgPSAFSBundle.CAR_ENUM_CARBONUSAPPLICATIONSTATE_PREPAREDFORPROFLEETS),
	/* HPTASK roman.kunovsky 18.07.2018 8:40 rename the resource key */
	TRANSMITTED_TO_ESSOR("T", "Transmitted fo ESSOR", BCrgPSAFSBundle.CAR_ENUM_CARBONUSAPPLICATIONSTATE_TRANSMITTED),
	TRANSMITTED_TO_PROFLEETS("L", "Transmitted fo Profleets", BCrgPSAFSBundle.CAR_ENUM_CARBONUSAPPLICATIONSTATE_TRANSMITTEDTOPROFLEETS),
	PAID("P", "Paid", BCrgPSAFSBundle.CAR_ENUM_CARBONUSAPPLICATIONSTATE_PAID),
	DELETED("D", "Deleted", BCrgPSAFSBundle.CAR_ENUM_CARBONUSAPPLICATIONSTATE_DELETED);

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;

	BCnCarBonusApplicationState(String aItemCode, String aText, BCiResourceKey aResourceKey) {
		itemCode = aItemCode;
		text = aText;
		localizationKey = aResourceKey;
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
	 * Finds item according to the code
	 *
	 * @param aItemCode Internal code
	 * @return type by item code
	 */
	public static BCnCarBonusApplicationState findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnCarBonusApplicationState.values(), aItemCode);
	}

}
