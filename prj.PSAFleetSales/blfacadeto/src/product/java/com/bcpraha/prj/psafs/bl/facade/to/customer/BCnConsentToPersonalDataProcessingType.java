package com.bcpraha.prj.psafs.bl.facade.to.customer;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnConsentToPersonalDataProcessingType}
 * </p>
 * <p>
 * Description: Consent to personal data processing type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author roman.kunovsky
 * @date 31. 7. 2014 15:44:29
 * @version $Rev$
 */
@PlEnum(generateConstants = true)
public enum BCnConsentToPersonalDataProcessingType implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	/* @formatter:off */
	UNKNOWN("U", "Unknown", BCrgPSAFSBundle.CUSTOMER_ENUM_CONSENTTOPERSONALDATAPROCESSING_UNKNOWN1),
	GIVEN("G", "Given", BCrgPSAFSBundle.CUSTOMER_ENUM_CONSENTTOPERSONALDATAPROCESSING_GIVEN),
	WITHDRAWN("W", "Withdrawn", BCrgPSAFSBundle.CUSTOMER_ENUM_CONSENTTOPERSONALDATAPROCESSING_WITHDRAWN);
	/* @formatter:on */

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;

	BCnConsentToPersonalDataProcessingType(String aItemCode, String aText, BCiResourceKey aResourceKey) {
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
	public static BCnConsentToPersonalDataProcessingType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnConsentToPersonalDataProcessingType.values(), aItemCode);
	}

	@Override
	public BCiResourceKey getLocalizationKey() {
		return localizationKey;
	}

}
