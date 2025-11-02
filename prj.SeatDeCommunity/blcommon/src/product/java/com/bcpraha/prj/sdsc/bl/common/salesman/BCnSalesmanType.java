package com.bcpraha.prj.sdsc.bl.common.salesman;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.sdsc.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdsc.bl.common.i18n.BCrgSDSCBundle;

/**
 * <p>
 * Title: {@link BCnSalesmanType}
 * </p>
 * <p>
 * Description: Salesman registration type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2010 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @date 13.12.2010 16:35:06
 * @version $Rev: 2834 $
 */
public enum BCnSalesmanType implements BCiLocalizedEnumItem, BCiPersistentItem<String> {

	PRIVATE("R", "PRIVATE", BCrgSDSCBundle.ENUM_SALESMAN_TYPE_PRIVATE),
	BUSINESS("W", "BUSINESS", BCrgSDSCBundle.ENUM_SALESMAN_TYPE_BUSINESS),
	USED_CARS("U", "USED_CARS", BCrgSDSCBundle.ENUM_SALESMAN_TYPE_PRIVATE1);

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;

	BCnSalesmanType(String aItemCode, String aText, BCiResourceKey aLocalizationKey) {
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
	public static BCnSalesmanType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnSalesmanType.values(), aItemCode);
	}

}
