package com.bcpraha.prj.sdbp.bl.core.system;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.prj.sdbp.bl.common.BCsCommonUtils;

/**
 * <p>
 * Title: {@link BCnTransactionContext}
 * </p>
 * <p>
 * Description: transaction context
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 4/15/2021 12:19 PM
 */
public enum BCnTransactionContext implements BCiPersistentItem<String> {

	BUDGET_ANALYSIS("BA", "Budget analysis"),
	BUDGET_ANALYSIS_AVAILABLE_PROMOTE_ACTION_LIST("BAAPAL", "Budget analysis avilable promote action list"),
	CAR_LIST("CL", "Car list"),
	PROMOTE_ACTION_TOC_TEXT_BLOCK("PATTB", "Promote action toc text block"),
	CUSTOMER_CATEGORY_STRUCTURE("CCS", "Customer category structure");

	private final String itemCode;
	private final String text;

	BCnTransactionContext(String aItemCode, String aText) {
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
	public static BCnTransactionContext findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnTransactionContext.values(), aItemCode);
	}
}
