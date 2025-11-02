package com.bcpraha.prj.psafs.bl.common.bonus;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;

/**
 * <p>
 * Title: {@link BCnBonusExclusionConditionType}
 * </p>
 * <p>
 * Description: bonus exclusion condition type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 09.08.2021 12:00
 */
@PlEnum(generateConstants = true)
public enum BCnBonusExclusionConditionType implements BCiPersistentItem<String> {

	CUSTOMER_SUBSIDIARY("S", "Customer subsidiary"),
	LEASER("L", "Leaser"),
	CUSTOMER("T", "Customer"),
	CAR_MODEL("C", "Car model"),
	UTILIZATION("U", "Utilization");

	private final String itemCode;
	private final String text;

	BCnBonusExclusionConditionType(String aItemCode, String aText) {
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
	public static BCnBonusExclusionConditionType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnBonusExclusionConditionType.values(), aItemCode);
	}

}
