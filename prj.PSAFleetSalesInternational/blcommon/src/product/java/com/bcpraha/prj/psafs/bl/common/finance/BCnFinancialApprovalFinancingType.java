package com.bcpraha.prj.psafs.bl.common.finance;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnFinancialApprovalFinancingType}
 * </p>
 * <p>
 * Description: Protocol financing type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 246 $
 * @date 05.11.2021 9:45:06
 */
@PlEnum(generateConstants = true)
public enum BCnFinancialApprovalFinancingType implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	CASH("C", "Cash", BCrgPSAFSBundle.FINANCE_ENUM_FINANCIALAPPROVALFINANCINGTYPE_CASH),
	F2M("F", "F2M", BCrgPSAFSBundle.FINANCE_ENUM_FINANCIALAPPROVALFINANCINGTYPE_F2M),
	ALL("A", "All", BCrgPSAFSBundle.FINANCE_ENUM_FINANCIALAPPROVALFINANCINGTYPE_ALL);

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;

	BCnFinancialApprovalFinancingType(String aItemCode, String aText, BCiResourceKey aLocalizationKey) {
		itemCode = aItemCode;
		text = aText;
		localizationKey = aLocalizationKey;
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

	@Override
	public BCiResourceKey getLocalizationKey() {
		return localizationKey;
	}

	/**
	 * Finds item according to the code
	 *
	 * @param aItemCode Internal code
	 * @return type by item code
	 */
	public static BCnFinancialApprovalFinancingType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnFinancialApprovalFinancingType.values(), aItemCode);
	}

}