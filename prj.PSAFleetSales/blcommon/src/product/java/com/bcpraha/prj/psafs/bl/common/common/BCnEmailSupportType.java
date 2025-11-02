package com.bcpraha.prj.psafs.bl.common.common;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnEmailSupportType}
 * </p>
 * <p>
 * Description: The email support type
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
public enum BCnEmailSupportType implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	/* @formatter:off */
	 NO_CONSENT("N", "No consent to email processing", BCrgPSAFSBundle.COMMON_ENUM_EMAILSUPPORTTYPE_NOCONSENT), 
	 REQUEST_FOR_SUPPORT_VIA_EMAIL("R", "The request for support via email", BCrgPSAFSBundle.COMMON_ENUM_EMAILSUPPORTTYPE_REQUESTFORSUPPORTVIAEMAIL), 
	 SUPPORT_VIA_EMAIL_CONFIRMED("C", "The support via email has been confirmed", BCrgPSAFSBundle.COMMON_ENUM_EMAILSUPPORTTYPE_SUPPORTVIAEMAILCONFIRMED); 
	/* @formatter:on */
	
	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;

	BCnEmailSupportType(String aItemCode, String aText, BCiResourceKey aLocalizationKey) {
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
	public static BCnEmailSupportType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnEmailSupportType.values(), aItemCode);
	}

}
