package com.bcpraha.prj.psafs.bl.common.system;

import com.bcpraha.common.common.enums.BCiPersistentItem;

/**
 * <p>
 * Title: {@link BCnPasswordEncryptionType}
 * </p>
 * <p>
 * Description: Enum represents password encryption type.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev: 367 $
 * @date 05.05.2020 13:37:24
 */
public enum BCnPasswordEncryptionType implements BCiPersistentItem<String> {

	LEGACY("L", "Legacy"),
	ARGON2("J", "Argon2");

	private final String text;
	private final String itemCode;

	BCnPasswordEncryptionType(
			final String aItemCode,
			final String aText) {
		this.text = aText;
		this.itemCode = aItemCode;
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
	public String getName() {
		return name();
	}

	/**
	 * @param aItemCode type identifier
	 * @return type corresponding to given identifier
	 */
	public static BCnPasswordEncryptionType findItem(String aItemCode) {
		for (BCnPasswordEncryptionType module : values()) {
			if (module.itemCode.equals(aItemCode)) {
				return module;
			}
		}
		return null;
	}

}
