package com.bcpraha.prj.psafs.bl.common.protocol;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;

/**
 * <p>
 * Title: {@link BCnScoringGroupCarModelState}
 * </p>
 * <p>
 * Description: Car model scoring group state
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 15.11.2023 9:39
 */
@PlEnum(generateConstants = true)
public enum BCnScoringGroupCarModelState implements BCiPersistentItem<String> {

	ACTIVE("A", "Active"),
	NEW("N", "New"),
	OUTDATED("O", "Outdated");

	private final String itemCode;
	private final String text;

	BCnScoringGroupCarModelState(String aItemCode, String aText) {
		itemCode = aItemCode;
		text = aText;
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

	/**
	 * Finds item according to the code
	 *
	 * @param aItemCode Internal code
	 * @return type by item code
	 */
	public static BCnScoringGroupCarModelState findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnScoringGroupCarModelState.values(), aItemCode);
	}
}
