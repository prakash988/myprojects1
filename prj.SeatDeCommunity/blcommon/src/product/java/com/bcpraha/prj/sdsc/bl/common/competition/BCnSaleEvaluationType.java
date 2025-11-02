package com.bcpraha.prj.sdsc.bl.common.competition;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.prj.sdsc.bl.common.BCsCommonUtils;

/**
 * <p>Title: {@link BCnSaleEvaluationType}</p>
 * <p>Description: Types of sale evaluation</p>
 * <p>Copyright: Copyright (c) 2010 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 2672 $
 * @date 13.12.2010 16:35:06
 */
public enum BCnSaleEvaluationType implements BCiPersistentItem<String> {

	ALL("A", "All"),
	PRIVATE("R", "Private"),
	BUSINESS("W", "Business"),
	USED_CARS("U", "Used cars");

	private final String itemCode;
	private final String text;

	BCnSaleEvaluationType(String aItemCode, String aText) {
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
	 * @return item type by code
	 */
	public static BCnSaleEvaluationType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnSaleEvaluationType.values(), aItemCode);
	}

}
