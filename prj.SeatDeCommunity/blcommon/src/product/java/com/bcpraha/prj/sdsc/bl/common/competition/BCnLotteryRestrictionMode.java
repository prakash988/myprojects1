package com.bcpraha.prj.sdsc.bl.common.competition;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.sdsc.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdsc.bl.common.i18n.BCrgSDSCBundle;

/**
 * <p>
 * Title: {@link BCnLotteryRestrictionMode}
 * </p>
 * <p>
 * Description: Modes of lottery restrictions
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
 * @date 20.12.2017 13:30:06
 */
@PlEnum(generateConstants = true)
public enum BCnLotteryRestrictionMode implements BCiLocalizedEnumItem, BCiPersistentItem<String> {

	NO_PLAYING("P", "No playing", BCrgSDSCBundle.ENUM_LOTTERYRESTRICTIONMODE_NOPLAYING),
	NO_WIN("W", "No win", BCrgSDSCBundle.ENUM_LOTTERYRESTRICTIONMODE_NOWIN);

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;

	BCnLotteryRestrictionMode(String aItemCode, String aText, BCiResourceKey aLocalizationKey) {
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
	 * @return the item type by code
	 */
	public static BCnLotteryRestrictionMode findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnLotteryRestrictionMode.values(), aItemCode);
	}

}
