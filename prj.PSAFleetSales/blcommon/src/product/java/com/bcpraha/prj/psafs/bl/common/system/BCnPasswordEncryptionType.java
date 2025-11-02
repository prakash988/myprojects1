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

	LEGACY("L", "Legacy", true),
	ARGON2("J", "Argon2", false);

	private final String text;
	private final String itemCode;
	private final boolean isCustomerUserSupported;

	BCnPasswordEncryptionType(
			final String aItemCode,
			final String aText,
			boolean aIsCustomerUserSupported) {
		this.text = aText;
		this.itemCode = aItemCode;
		this.isCustomerUserSupported = aIsCustomerUserSupported;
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
	 * @return is customer user supported
	 */
	public boolean isCustomerUserSupported() {
		return isCustomerUserSupported;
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
