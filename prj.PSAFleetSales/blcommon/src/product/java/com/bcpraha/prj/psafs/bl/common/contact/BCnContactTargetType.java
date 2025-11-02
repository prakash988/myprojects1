package com.bcpraha.prj.psafs.bl.common.contact;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnContactTargetType}
 * </p>
 * <p>
 * Description: Contact target type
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
public enum BCnContactTargetType implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	/* @formatter:off */
	DEALER("D", "Dealer", BCrgPSAFSBundle.CONTACT_ENUM_CONTACTTARGETTYPE_DEALER), 
	CUSTOMER("C", "Customer", BCrgPSAFSBundle.CONTACT_ENUM_CONTACTTARGETTYPE_CUSTOMER); 
	/* @formatter:on */

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;

	BCnContactTargetType(String aItemCode, String aText, BCiResourceKey aResourceKey) {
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
	public static BCnContactTargetType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnContactTargetType.values(), aItemCode);
	}

	/**
	 * {@inheritDoc}
	 * 
	 * @see com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem#getLocalizationKey()
	 */
	@Override
	public BCiResourceKey getLocalizationKey() {
		return localizationKey;
	}

}
