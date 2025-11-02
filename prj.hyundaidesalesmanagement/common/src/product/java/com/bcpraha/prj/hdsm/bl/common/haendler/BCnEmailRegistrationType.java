package com.bcpraha.prj.hdsm.bl.common.haendler;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.prj.hdsm.bl.common.BCsCommonUtils;

/**
 * <p>
 * Title: {@link BCnEmailRegistrationType}
 * </p>
 * <p>
 * Description: BCnEmailRegistrationType
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 07.08.2020 14:20
 */
public enum BCnEmailRegistrationType implements BCiPersistentItem<String> {
	HDL_E_BENACHRICHTIGUNG("HDL_E_BENACHRICHTIGUNG", "Email-Benachrichtigung");

	private final String itemCode;
	private final String text;

	BCnEmailRegistrationType(String aItemCode, String aText) {
		itemCode = aItemCode;
		text = aText;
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

	/**
	 * @return Bezeichnung
	 */
	public String getBezeichnung() {
		return text;
	}

	/**
	 * Finds item according to the code
	 *
	 * @param aItemCode Internal code
	 * @return type by item code
	 */
	public static BCnEmailRegistrationType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(values(), aItemCode);
	}
}