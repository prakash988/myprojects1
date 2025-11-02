package com.bcpraha.prj.psafs.bl.common.car;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnCarBonusApplicationBuyBackType}
 * </p>
 * <p>
 * Description: Car bonus application buy back type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 186 $
 * @date 13.3.2014 16:24:06
 */
@PlEnum(generateConstants = true)
public enum BCnCarBonusApplicationBuyBackType implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	/* @formatter:off */
	CONTRACTING_PARTY("C", "Contracting party", BCrgPSAFSBundle.CAR_ENUM_CARBONUSAPPLICATIONBUYBACKTYPE_CONTRACTINGPARTY),
	OTHER("O", "Other", BCrgPSAFSBundle.CAR_ENUM_CARBONUSAPPLICATIONBUYBACKTYPE_OTHER);
	/* @formatter:on */

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;

	BCnCarBonusApplicationBuyBackType(String aItemCode, String aText, BCiResourceKey aResourceKey) {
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
	public static BCnCarBonusApplicationBuyBackType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnCarBonusApplicationBuyBackType.values(), aItemCode);
	}

}
