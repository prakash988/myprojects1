package com.bcpraha.prj.sdsc.bl.common.system;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.prj.sdsc.bl.common.BCsCommonUtils;

/**
 * <p>
 * Title: {@link BCnEmailNotificationType}
 * </p>
 * <p>
 * Description: Mandant type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @date 3.2.2013 16:06:06
 * @version $Rev: 365 $
 */
@PlEnum(generateConstants = true)
public enum BCnEmailNotificationType implements BCiPersistentItem<String> {

	/* @formatter:off */
	NONE("N", "None"),
	DAILY("D", "Daily"),
	WEEKLY("W", "Weekly"),
	MONTHLY("M", "Monthly");
	/* @formatter:on */

	private final String itemCode;
	private final String text;

	BCnEmailNotificationType(String aItemCode, String aText) {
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
	public static BCnEmailNotificationType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnEmailNotificationType.values(), aItemCode);
	}

}
