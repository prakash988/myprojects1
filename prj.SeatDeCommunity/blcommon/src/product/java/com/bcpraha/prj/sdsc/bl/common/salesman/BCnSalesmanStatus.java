package com.bcpraha.prj.sdsc.bl.common.salesman;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.sdsc.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdsc.bl.common.i18n.BCrgSDSCBundle;

/**
 * <p>
 * Title: {@link BCnSalesmanStatus}
 * </p>
 * <p>
 * Description: Salesman competition status
 * </p>
 * <p>
 * Copyright: Copyright (c) 2010 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @date 16.12.2010 17:59:23
 * @version $Rev: 2834 $
 */
public enum BCnSalesmanStatus implements BCiLocalizedEnumItem, BCiPersistentItem<String> {
	NEUTRAL("N", "Neutral", BCrgSDSCBundle.ENUM_SALESMAN_STATUS_NEUTRAL),
	SILVER("S", "Silver", BCrgSDSCBundle.ENUM_SALESMAN_STATUS_SILVER),
	GOLD("G", "Gold", BCrgSDSCBundle.ENUM_SALESMAN_STATUS_GOLD),
	PLATINUM("P", "Platinum", BCrgSDSCBundle.ENUM_SALESMAN_STATUS_PLATINUM);

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;

	/**
	 * Constructs {@link BCnSalesmanStatus}
	 * 
	 * @param aItemCode Item code
	 * @param aText Text
	 * @param aLocalizationKey the key of the localization
	 */
	BCnSalesmanStatus(String aItemCode, String aText, BCiResourceKey aLocalizationKey) {
		itemCode = aItemCode;
		text = aText;
		localizationKey = aLocalizationKey;
	}

	@Override
	public String getText() {
		return text;
	}

	@Override
	public String getName() {
		return name();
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
	public static BCnSalesmanStatus findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnSalesmanStatus.values(), aItemCode);
	}

}
