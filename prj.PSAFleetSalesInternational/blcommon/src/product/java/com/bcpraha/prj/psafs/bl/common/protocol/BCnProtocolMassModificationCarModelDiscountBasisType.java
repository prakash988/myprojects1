package com.bcpraha.prj.psafs.bl.common.protocol;

import java.math.BigDecimal;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnProtocolMassModificationCarModelDiscountBasisType}
 * </p>
 * <p>
 * Description: The protocol mass modification discount basis type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 03.05.2024 10:34
 */
@PlEnum(generateConstants = true)
public enum BCnProtocolMassModificationCarModelDiscountBasisType implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	PROTOCOL_BASE_CONDITION(
			"P",
			"Protocol base condition value",
			BigDecimal.valueOf(0),
			BigDecimal.valueOf(100),
			BCrgPSAFSBundle.ENUM_PROTOCOL_PROTOCOLMASSMODIFICATIONDISCOUNTBASISTYPE_PRO),
	CURRENT(
			"C",
			"Current value",
			BigDecimal.valueOf(-100),
			BigDecimal.valueOf(100),
			BCrgPSAFSBundle.ENUM_PROTOCOL_PROTOCOLMASSMODIFICATIONDISCOUNTBASISTYPE_CUR),
	ABSOLUTE(
			"A",
			"Absolute value",
			BigDecimal.valueOf(0),
			BigDecimal.valueOf(100),
			BCrgPSAFSBundle.ENUM_PROTOCOL_PROTOCOLMASSMODIFICATIONDISCOUNTBASISTYPE_ABS);

	private final String itemCode;
	private final String text;
	private final BigDecimal minimalValue;
	private final BigDecimal maximalValue;
	private final BCiResourceKey localizationKey;

	BCnProtocolMassModificationCarModelDiscountBasisType(
			String aItemCode,
			String aText,
			BigDecimal aMinimalValue,
			BigDecimal aMaximalValue,
			BCiResourceKey aLocalizationKey) {
		itemCode = aItemCode;
		text = aText;
		minimalValue = aMinimalValue;
		maximalValue = aMaximalValue;
		localizationKey = aLocalizationKey;
	}

	@Override
	public String getItemCode() {
		return itemCode;
	}

	@Override
	public String getName() {
		return name();
	}

	@Override
	public String getText() {
		return text;
	}

	/**
	 * @return the minimalValue
	 */
	public BigDecimal getMinimalValue() {
		return minimalValue;
	}

	/**
	 * @return the maximalValue
	 */
	public BigDecimal getMaximalValue() {
		return maximalValue;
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
	public static BCnProtocolMassModificationCarModelDiscountBasisType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnProtocolMassModificationCarModelDiscountBasisType.values(), aItemCode);
	}

}