package com.bcpraha.prj.psafs.bl.common.system;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;

/**
 * <p>
 * Title: {@link BCnFinancingProviderContext}
 * </p>
 * <p>
 * Description: The financing provider context
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 15. 12. 2018 22:00:58
 */
@PlEnum(generateConstants = true)
public enum BCnFinancingProviderContext implements BCiPersistentItem<String> {

	CUSTOMER("C", "Customer"),
	CAR_BONUS_APPLICATION("A", "car bonus application");

	private final String itemCode;
	private final String text;

	BCnFinancingProviderContext(String aItemCode, String aText) {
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
	public static BCnFinancingProviderContext findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnFinancingProviderContext.values(), aItemCode);
	}

}
