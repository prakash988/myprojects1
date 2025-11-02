package com.bcpraha.prj.psafs.bl.common.protocol;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnProtocolDealerAccessType}
 * </p>
 * <p>
 * Description: Protocol dealer access type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 246 $
 * @date 22.9.2020 22:02:06
 */
@PlEnum(generateConstants = true)
public enum BCnProtocolDealerAccessType implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	/* @formatter:off */
	 ACCESSIBLE_FOR_ALL_DEALERS("A", "Accessible for all dealers", BCrgPSAFSBundle.CUSTOMER_ENUM_CUSTOMERDEALERACCESSTYPE_ACCESSIBLEFORDEALERS),
	 NOT_ACCESSIBLE("N", "Not accessible", BCrgPSAFSBundle.CUSTOMER_ENUM_CUSTOMERDEALERACCESSTYPE_NOTACCESSIBLE),
	 ACCESSIBLE_FOR_PARTICULAR_DEALERS("D", "Accessible for particular dealers", BCrgPSAFSBundle.CUSTOMER_ENUM_CUSTOMERDEALERACCESSTYPE_ACCESSIBLE);
	/* @formatter:on */

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;

	BCnProtocolDealerAccessType(String aItemCode, String aText, BCiResourceKey aLocalizationKey) {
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
	public static BCnProtocolDealerAccessType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnProtocolDealerAccessType.values(), aItemCode);
	}

}
