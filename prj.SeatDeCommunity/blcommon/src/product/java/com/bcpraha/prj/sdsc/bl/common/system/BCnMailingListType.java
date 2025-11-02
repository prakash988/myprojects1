package com.bcpraha.prj.sdsc.bl.common.system;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.prj.sdsc.bl.common.BCsCommonUtils;

/**
 * <p>
 * Title: {@link BCnMailingListType}
 * </p>
 * <p>
 * Description: Mailing list type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author sergio.kriz
 * @date 3/20/2019 2:36 PM
 */
public enum BCnMailingListType implements BCiPersistentItem<String> {

	COMMUNITY_NOTIFICATION("COMMUNITY_NOTIFICATION", "Community notification report");

	private final String itemCode;
	private final String text;

	/**
	 * Constructs {@link BCnMailingListType}
	 *
	 * @param aItemCode item code
	 * @param aText text
	 */
	BCnMailingListType(String aItemCode, String aText) {
		itemCode = aItemCode;
		text = aText;
	}

	/**
	 * Finds item according to the code
	 *
	 * @param aItemCode Internal code
	 * @return type by item code
	 */
	public static BCnMailingListType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnMailingListType.values(), aItemCode);
	}

	@Override
	public String getItemCode() {
		return itemCode;
	}

	@Override
	public String getText() {
		return text;
	}

	@Override
	public String getName() {
		return name();
	}

}
