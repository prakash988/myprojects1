package com.bcpraha.prj.psafs.bl.common.system;

import java.util.Arrays;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnDealerBusinessType}
 * </p>
 * <p>
 * Description: The dealer business type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 20.11.2023 11:59
 */
@PlEnum(generateConstants = true, generateFields = true)
public enum BCnDealerBusinessType implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	NEW_CARS("N", "VN", BCrgPSAFSBundle.SYSTEM_ENUM_DEALERBUSINESSTYPE_NEWCARS, "VN"),
	COMMERCIAL_CARS("C", "VL", BCrgPSAFSBundle.SYSTEM_ENUM_DEALERBUSINESSTYPE_COMMERCIALCARS, "VL");

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;
	private final String externalArcadCode;

	BCnDealerBusinessType(
			String aItemCode,
			String aText,
			BCiResourceKey aLocalizationKey, String aExternalArcadCode) {
		itemCode = aItemCode;
		text = aText;
		localizationKey = aLocalizationKey;
		externalArcadCode = aExternalArcadCode;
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
	 * @return arcad code
	 */
	public String getExternalArcadCode() {
		return externalArcadCode;
	}

	/**
	 * Finds item according to the code
	 *
	 * @param aItemCode Internal code
	 * @return type by item code
	 */
	public static BCnDealerBusinessType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnDealerBusinessType.values(), aItemCode);
	}

	/**
	 * @param aArcadCode arcad code
	 * @return business type
	 */
	public static BCnDealerBusinessType resolveDealerBusinessTypeForExternalArcadCode(String aArcadCode) {
		BCnDealerBusinessType dealerBusinessType = Arrays.stream(BCnDealerBusinessType.values())
				.filter(e -> BCsObjectUtils.objectsEqual(aArcadCode, e.externalArcadCode))
				.findFirst().orElse(null);
		return dealerBusinessType;
	}
}