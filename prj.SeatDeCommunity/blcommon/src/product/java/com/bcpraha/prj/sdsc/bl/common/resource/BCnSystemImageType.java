package com.bcpraha.prj.sdsc.bl.common.resource;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.prj.sdsc.bl.common.BCsCommonUtils;

/**
 * <p>
 * Title: {@link BCnSystemImageType}
 * </p>
 * <p>
 * Description: System image type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 365 $
 * @date 29.11.2016 15:20:06
 */

public enum BCnSystemImageType implements BCiPersistentItem<String> {

	MALE_DEFAULT_IMAGE("M", "Male"),
	FEMALE_DEFAULT_IMAGE("F", "Female"),
	TROPHY_DEFAULT_IMAGE("T", "Trophy");

	private final String itemCode;
	private final String text;

	BCnSystemImageType(String aItemCode, String aText) {
		itemCode = aItemCode;
		text = aText;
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
	public static BCnSystemImageType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnSystemImageType.values(), aItemCode);
	}

}
