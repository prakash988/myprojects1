package com.bcpraha.prj.psafs.bl.common.car;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnCarBonusApplicationFinancingType}
 * </p>
 * <p>
 * Description: Car bonus application financing type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 186 $
 * @date 15.12.2018 20:58:06
 */
@PlEnum(generateConstants = true)
public enum BCnCarBonusApplicationFinancingType implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	NONE("N", "None", BCrgPSAFSBundle.CAR_ENUM_CARBONUSAPPLICATIONFINANCINGTYPE_NONE),
	BANK_PRODUCT("B", "PSA Bank product", BCrgPSAFSBundle.CAR_ENUM_CARBONUSAPPLICATIONFINANCINGTYPE_BANKPRODUCT),
	FINANCING_PROVIDER("F", "Financing provider", BCrgPSAFSBundle.CAR_ENUM_CARBONUSAPPLICATIONFINANCINGTYPE_FINANCINGPROVIDER),
	OTHER("O", "Other", BCrgPSAFSBundle.CAR_ENUM_CARBONUSAPPLICATIONFINANCINGTYPE_OTHER);

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;

	BCnCarBonusApplicationFinancingType(String aItemCode, String aText, BCiResourceKey aResourceKey) {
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
	public static BCnCarBonusApplicationFinancingType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnCarBonusApplicationFinancingType.values(), aItemCode);
	}

}
