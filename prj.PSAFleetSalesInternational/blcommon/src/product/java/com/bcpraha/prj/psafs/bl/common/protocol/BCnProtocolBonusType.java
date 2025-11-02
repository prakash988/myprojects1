package com.bcpraha.prj.psafs.bl.common.protocol;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;

/**
 * <p>
 * Title: {@link BCnProtocolBonusType}
 * </p>
 * <p>
 * Description: Protocol bonus type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2015 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @date 23.10.2015 10:04:06
 * @version $Rev: 246 $
 */
@PlEnum(generateConstants = true)
public enum BCnProtocolBonusType implements BCiPersistentItem<String> {

	/* @formatter:off */
	DISCOUNT_DEPENDENT_BONUS("D", "Discount dependent bonus"), 
	CAR_COUNT_DEPENDENT_BONUS("C", "Car count dependent bonus");
	/* @formatter:on */
	
	private final String itemCode;
	private final String text;

	BCnProtocolBonusType(String aItemCode, String aText) {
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
	public static BCnProtocolBonusType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnProtocolBonusType.values(), aItemCode);
	}

}
