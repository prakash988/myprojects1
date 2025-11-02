package com.bcpraha.prj.psafs.bl.common.car;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnCarBonusApplicationFaultType}
 * </p>
 * <p>
 * Description: Car bonus application fault type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 186 $
 * @date 13.3.2019 17:48:06
 */
@PlEnum(generateConstants = true)
public enum BCnCarBonusApplicationFaultType implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	SALES_CONTRACT_DATE(
			"S",
			"Invalid sales contract date",
			BCrgPSAFSBundle.CAR_ENUM_CARBONUSAPPLICATIONFAULTTYPE_SALESCONTRACTDATE),
	LCDV_CODE(
			"L",
			"Invalid LCDV code",
			BCrgPSAFSBundle.CAR_ENUM_CARBONUSAPPLICATIONFAULTTYPE_LCDVCODE),
	CUSTOMER_CONTRACT_USAGE_TYPE(
			"U",
			"Invalid customer contract usage type",
			BCrgPSAFSBundle.CAR_ENUM_CARBONUSAPPLICATIONFAULTTYPE_CUSTOMERCONTRACTUSAGE),
	BANK_PRODUCT(
			"B",
			"Invalid bank product",
			BCrgPSAFSBundle.CAR_ENUM_CARBONUSAPPLICATIONFAULTTYPE_BANKPRODUCT);

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;

	BCnCarBonusApplicationFaultType(String aItemCode, String aText, BCiResourceKey aResourceKey) {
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
	public static BCnCarBonusApplicationFaultType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnCarBonusApplicationFaultType.values(), aItemCode);
	}

}
