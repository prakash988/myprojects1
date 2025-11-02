package com.bcpraha.prj.sdsc.bl.common.competition;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.prj.sdsc.bl.common.BCsCommonUtils;

/**
 * <p>Title: {@link BCnTrophyType}</p>
 * <p>Description: Types of trophy</p>
 * <p>Copyright: Copyright (c) 2011 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 2672 $
 * @date 26.1.2011 22:15:06
 */

@PlEnum(generateConstants = true)
public enum BCnTrophyType implements BCiPersistentItem<String> {

	CAR("C", "Car"),
	MULTIPLIER("M", "Multiplier"),
	INCREMENT("I", "Increment"),
	COMPARATIVE("0", "Comparative"),
	AGREEMENT("A", "Agreement"),
	REPLICA("R", "Replica"),
	CUSTOM("U", "Custom");

	private final String itemCode;
	private final String text;

	BCnTrophyType(String aItemCode, String aText) {
		itemCode = aItemCode;
		text = aText;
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

	/**
	 * Finds item according to the code
	 *
	 * @param aItemCode Internal code
	 * @return Registration type by code
	 */
	public static BCnTrophyType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnTrophyType.values(), aItemCode);
	}

}
