package com.bcpraha.prj.psafs.bl.common.finance;

import java.util.Arrays;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.i18n.BCrBCBundle;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnFinancialApprovalEmailNotificationConfidentialType}
 * </p>
 * <p>
 * Description: Financial approval email notification confidential type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 09.01.2024 8:29
 */
@PlEnum(generateConstants = true)
public enum BCnFinancialApprovalEmailNotificationConfidentialType implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	ALL("A", "All", BCrgPSAFSBundle.COMMON_ITEM_ALL, null),
	YES("Y", "Yes", BCrBCBundle.COMMON_COMMON_YES_TEXT, true),
	NO("N", "No", BCrBCBundle.COMMON_COMMON_NO_TEXT, false);

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;
	private final Boolean isConfidential;

	BCnFinancialApprovalEmailNotificationConfidentialType(
			String aItemCode,
			String aText,
			BCiResourceKey aLocalizationKey,
			Boolean aIsConfidential) {
		itemCode = aItemCode;
		text = aText;
		localizationKey = aLocalizationKey;
		isConfidential = aIsConfidential;
	}

	@Override
	public String getItemCode() {
		return itemCode;
	}

	@Override
	public BCiResourceKey getLocalizationKey() {
		return localizationKey;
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
	 * @return is Confidential
	 */
	public Boolean getIsConfidential() {
		return isConfidential;
	}

	/**
	 * Finds item according to the "confidential" value
	 *
	 * @param aIsConfidential the confidential value
	 * @return type by item code
	 */
	public static BCnFinancialApprovalEmailNotificationConfidentialType findItem(Boolean aIsConfidential) {
		return Arrays.stream(BCnFinancialApprovalEmailNotificationConfidentialType.values())
				.filter(e -> BCsObjectUtils.objectsEqual(aIsConfidential, e.getIsConfidential()))
				.findFirst()
				.orElseThrow(() -> new IllegalStateException("The confidential type can't be find!"));
	}

	/**
	 * Finds item according to the code
	 *
	 * @param aItemCode Internal code
	 * @return type by item code
	 */
	public static BCnFinancialApprovalEmailNotificationConfidentialType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnFinancialApprovalEmailNotificationConfidentialType.values(), aItemCode);
	}
}
