package com.bcpraha.prj.psafs.bl.common.car;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.common.resmng.i18n.BCsResourceManagementUtils;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnCarBonusApplicationPaymentType}
 * </p>
 * <p>
 * Description: Car bonus application payment type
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
public enum BCnCarBonusApplicationPaymentType implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	CUSTOMER_CONTRACT(
			"C",
			"Customer contract",
			BCrgPSAFSBundle.CAR_ENUM_CARBONUSAPPLICATIONPAYMENTTYPE_CUSTOMERCONTRACT),
	ADVERTISING_SUBSIDY(
			"A",
			"Advertising subsidy",
			BCrgPSAFSBundle.CAR_ENUM_CARBONUSAPPLICATIONPAYMENTTYPE_ADVERTISINGSUBSIDY),
	UNKNOWN(
			"U",
			"Unknown",
			BCsResourceManagementUtils.createDummyResourceKey(
					"$$car.enum.carbonusapplicationpaymenttype.unknown||uc|Unknown##"));

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;

	BCnCarBonusApplicationPaymentType(String aItemCode, String aText, BCiResourceKey aResourceKey) {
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
	public static BCnCarBonusApplicationPaymentType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnCarBonusApplicationPaymentType.values(), aItemCode);
	}

}
