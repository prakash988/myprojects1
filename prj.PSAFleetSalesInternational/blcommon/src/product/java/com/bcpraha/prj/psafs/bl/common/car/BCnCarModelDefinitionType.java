package com.bcpraha.prj.psafs.bl.common.car;

import java.util.Arrays;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandantType;

/**
 * <p>
 * Title: {@link BCnCarModelDefinitionType}
 * </p>
 * <p>
 * Description: Car model definition type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 04.01.2023 14:45
 */
@PlEnum(generateConstants = true)
public enum BCnCarModelDefinitionType implements BCiPersistentItem<String> {
	PSA("P", "PSA", BCnMandantType.PSA),
	FCA("F", "FCA", BCnMandantType.FCA);

	private final String itemCode;
	private final String text;
	private final BCnMandantType mandantType;

	BCnCarModelDefinitionType(String aItemCode, String aText, BCnMandantType aMandantType) {
		itemCode = aItemCode;
		text = aText;
		mandantType = aMandantType;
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
	public static BCnCarModelDefinitionType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnCarModelDefinitionType.values(), aItemCode);
	}

	/**
	 * @param aMandantType mandant type
	 * @return car model definition type
	 */
	public static BCnCarModelDefinitionType resolveCarModelDefinitionType(BCnMandantType aMandantType) {
		BCnCarModelDefinitionType carModelDefinitionType = Arrays.stream(values()).filter(e -> BCsObjectUtils.objectsEqual(
				e.mandantType,
				aMandantType)).findFirst().orElse(null);
		return carModelDefinitionType;
	}

	/**
	 * @param aMandant mandant
	 * @return car model definition type
	 */
	public static BCnCarModelDefinitionType resolveCarModelDefinitionType(BCnMandant aMandant) {
		return resolveCarModelDefinitionType(aMandant.getMandantType());
	}
}
