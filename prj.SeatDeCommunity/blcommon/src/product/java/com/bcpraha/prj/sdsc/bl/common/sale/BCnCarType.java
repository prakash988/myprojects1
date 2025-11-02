package com.bcpraha.prj.sdsc.bl.common.sale;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.sdsc.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdsc.bl.common.i18n.BCrgSDSCBundle;

/**
 * <p>
 * Title: {@link BCnCarType}
 * </p>
 * <p>
 * Description: Types of car
 * </p>
 * <p>
 * Copyright: Copyright (c) 2010 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @date 13.12.2010 16:35:06
 * @version $Rev: 2834 $
 */
public enum BCnCarType implements BCiLocalizedEnumItem, BCiPersistentItem<String> {

	NEW_CAR("N", "New car", BCrgSDSCBundle.ENUM_CARTYPE_NEW),
	USED_CAR("U", "Used car", BCrgSDSCBundle.ENUM_CARTYPE_USED);

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;

	BCnCarType(String aItemCode, String aText, BCiResourceKey aLocalizationKey) {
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
	 * @return Registration type by code
	 */
	public static BCnCarType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnCarType.values(), aItemCode);
	}

}
