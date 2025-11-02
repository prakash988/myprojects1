package com.bcpraha.prj.psafs.bl.core.system;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;

/**
 * <p>
 * Title: {@link BCnTransactionContext}
 * </p>
 * <p>
 * Description: The transaction context
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 10/19/2020 3:59 AM
 */
public enum BCnTransactionContext implements BCiPersistentItem<String> {

	PROTOCOL_CAR_MODEL_LIST("WCML", "Protocol car model list"),
	PROTOCOL_CAR_MODEL_OPTION_ASSIGNMENT_LIST("WCMOAL", "Protocol car model option assingment list"),
	PROTOCOL_REQUEST_CAR_MODEL_OPTION_ASSIGNMENT_LIST("WRCMOAL", "Protocol request car model option assingment list"),
	PROTOCOL_CAR_MODEL_VERSION_ASSIGNMENT_LIST("WCMVAL", "Protocol car model version assingment list"),
	PROTOCOL_REQUEST_CAR_MODEL_VERSION_ASSIGNMENT_LIST("WRCMVAL", "Protocol request car model version assingment list"),
	PROTOCOL_BASE_CONDITION_CAR_MODEL_LIST("PBCCML", "Protocol base condition car model list"),
	PROTOCOL_SOLICITATION("PS", "Protocol solicitation"),
	PROTOCOL_MODIFICATION_DESCRIPTOR("PMD", "Protocol modification descriptor"),
	PROTOCOL_MASS_MODIFICATION_CAR_MODEL("PMDCM", "Protocol mass modification car model"),
	AVAILABLE_PROTOCOL_MASS_MODIFICATION_PROTOCOL("APMMP", "Available protocol mass modification protocol"),
	BONUS_PAYMENT_EXPORT_SELECTION_LIST("BPL", "Bonus payment export selection list"),
	FINANCIAL_APPROVAL_TYPE("FAT", "Financial approval type");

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
