package com.bcpraha.prj.sdsc.bl.common.competition;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.sdsc.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdsc.bl.common.i18n.BCrgSDSCBundle;

/**
 * <p>
 * Title: {@link BCnLotteryPrizeParameterType}
 * </p>
 * <p>
 * Description: Types of lottery prize parameters
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 2672 $
 * @date 5.10.2017 12:10:06
 */
@PlEnum(generateConstants = true)
public enum BCnLotteryPrizeParameterType implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	EDIT("E", "Edit", BCrgSDSCBundle.ENUM_LOTTERYPRIZEPARAMETERTYPE_EDIT),
	OPTION("O", "Option", BCrgSDSCBundle.ENUM_LOTTERYPRIZEPARAMETERTYPE_OPTION);

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;

	BCnLotteryPrizeParameterType(String aItemCode, String aText, BCiResourceKey aLocalizationKey) {
		itemCode = aItemCode;
		text = aText;
		localizationKey = aLocalizationKey;
	}

	@Override
	public String getItemCode() {
		return itemCode;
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
	public BCiResourceKey getLocalizationKey() {
		return localizationKey;
	}

	/**
	 * Finds item according to the code
	 *
	 * @param aItemCode Internal code
	 * @return type by code
	 */
	public static BCnLotteryPrizeParameterType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnLotteryPrizeParameterType.values(), aItemCode);
	}

}
