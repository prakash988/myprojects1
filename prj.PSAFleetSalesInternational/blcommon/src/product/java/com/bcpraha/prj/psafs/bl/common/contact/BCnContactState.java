package com.bcpraha.prj.psafs.bl.common.contact;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnContactState}
 * </p>
 * <p>
 * Description: Contact state type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @date 3.2.2013 20:24:06
 * @version $Rev$
 */
@PlEnum(generateConstants = true)
public enum BCnContactState implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	/* @formatter:off */
	PLANNED("P", "Planned", BCrgPSAFSBundle.CONTACT_ENUM_CONTACTSTATE_PLANNED),
	CLOSED("C", "Closed", BCrgPSAFSBundle.CONTACT_ENUM_CONTACTSTATE_CLOSED);
	/* @formatter:on */

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;

	BCnContactState(String aItemCode, String aText, BCiResourceKey aResourceKey) {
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

	/**
	 * Finds item according to the code
	 * 
	 * @param aItemCode Internal code
	 * @return type by item code
	 */
	public static BCnContactState findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnContactState.values(), aItemCode);
	}

	@Override
	public BCiResourceKey getLocalizationKey() {
		return localizationKey;
	}

}
