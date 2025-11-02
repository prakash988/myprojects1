package com.bcpraha.prj.psafs.bl.common.system;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;

/**
 * <p>
 * Title: {@link BCnModuleType}
 * </p>
 * <p>
 * Description: Enum represents module types the application has. For each module there are usually
 * two types - one for detail and one for browse.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.krcmar
 * @version $Rev: 367 $
 * @date 15.10.2013 14:27:24
 */
@PlEnum(generateFields = true)
public enum BCnModuleType implements BCiLocalizedEnumItem, BCiPersistentItem<String> {

	UNKNOWN("U", "Unknown", null);

	private final String text;
	private final String itemCode;
	private final BCiResourceKey localizationKey;

	BCnModuleType(final String aItemCode, final String aText, final BCiResourceKey aLocalizationKey) {
		this.text = aText;
		this.itemCode = aItemCode;
		this.localizationKey = aLocalizationKey;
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

	@Override
	public String getName() {
		return name();
	}

	/**
	 * @param aItemCode type identifier
	 * @return type corresponding to given identifier
	 */
	public static BCnModuleType findItem(String aItemCode) {
		for (BCnModuleType module : values()) {
			if (module.itemCode.equals(aItemCode)) {
				return module;
			}
		}
		return null;
	}

}
