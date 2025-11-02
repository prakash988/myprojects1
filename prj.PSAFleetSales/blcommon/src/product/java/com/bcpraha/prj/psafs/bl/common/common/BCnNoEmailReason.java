package com.bcpraha.prj.psafs.bl.common.common;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnNoEmailReason}
 * </p>
 * <p>
 * Description: Reason why the email was not given
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @date 24.2.2014 11:24:06
 * @version $Rev: 246 $
 */
@PlEnum(generateConstants = true)
public enum BCnNoEmailReason implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	/* @formatter:off */
	 NO_EMAIL_EXISTS("N", "No email exists", BCrgPSAFSBundle.COMMON_ENUM_NOEMAILREASON_NOEMAILEXISTS), 
	 NO_EMAIL_WAS_GIVEN("G", "No email was given", BCrgPSAFSBundle.COMMON_ENUM_NOEMAILREASON_NOEMAILWASGIVEN); 
	/* @formatter:on */
	
	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;

	BCnNoEmailReason(String aItemCode, String aText, BCiResourceKey aLocalizationKey) {
		itemCode = aItemCode;
		text = aText;
		localizationKey = aLocalizationKey;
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
	public static BCnNoEmailReason findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnNoEmailReason.values(), aItemCode);
	}

}
