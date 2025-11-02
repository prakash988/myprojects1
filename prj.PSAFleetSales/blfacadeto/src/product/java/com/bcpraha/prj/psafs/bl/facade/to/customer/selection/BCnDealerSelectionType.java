package com.bcpraha.prj.psafs.bl.facade.to.customer.selection;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnDealerSelectionType}
 * </p>
 * <p>
 * Description: Customer interest type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @date 11.8.2014 14:14:06
 * @version $Rev: 243 $
 */
@PlEnum(generateConstants = true)
public enum BCnDealerSelectionType implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	/* @formatter:off */
	MANDANT_DEALERS("M", "Mandant dealers", BCrgPSAFSBundle.CUSTOMER_ENUM_DEALERSELECTIONTYPE_MANDANTDEALERS), 
	ALL_DEALERS("A", "All dealers ", BCrgPSAFSBundle.CUSTOMER_ENUM_DEALERSELECTIONTYPE_ALLDEALERS), 
	SELECTED_DEALERS("S", "Selected dealers ", BCrgPSAFSBundle.CUSTOMER_ENUM_DEALERSELECTIONTYPE_SELECTEDDEALERS); 
	/* @formatter:on */

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;

	BCnDealerSelectionType(String aItemCode, String aText, BCiResourceKey aLocalizationKey) {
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
	public static BCnDealerSelectionType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnDealerSelectionType.values(), aItemCode);
	}

}
