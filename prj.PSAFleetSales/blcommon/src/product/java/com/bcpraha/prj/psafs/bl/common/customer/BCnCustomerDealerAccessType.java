package com.bcpraha.prj.psafs.bl.common.customer;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnCustomerDealerAccessType}
 * </p>
 * <p>
 * Description: Customer dealer access type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @date 3.2.2013 20:24:06
 * @version $Rev: 246 $
 */
@PlEnum(generateConstants = true)
public enum BCnCustomerDealerAccessType implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	/* @formatter:off */
	 ACCESSIBLE_FOR_ALL_DEALERS("A", "Accessible for all dealers", BCrgPSAFSBundle.CUSTOMER_ENUM_CUSTOMERDEALERACCESSTYPE_ACCESSIBLE), 
	 NOT_ACCESSIBLE("N", "Not accessible", BCrgPSAFSBundle.CUSTOMER_ENUM_CUSTOMERDEALERACCESSTYPE_NOTACCESSIBLE), 
	 ACCESSIBLE_FOR_PARTICULAR_DEALERS("D", "Accessible for particular dealers", BCrgPSAFSBundle.CUSTOMER_ENUM_CUSTOMERDEALERACCESSTYPE_ACCESSIBLEFORDEALERS); 
	/* @formatter:on */
	
	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;

	BCnCustomerDealerAccessType(String aItemCode, String aText, BCiResourceKey aLocalizationKey) {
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
	public static BCnCustomerDealerAccessType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnCustomerDealerAccessType.values(), aItemCode);
	}

}
