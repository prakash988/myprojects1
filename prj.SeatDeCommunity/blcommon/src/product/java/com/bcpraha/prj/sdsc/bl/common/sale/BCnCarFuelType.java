package com.bcpraha.prj.sdsc.bl.common.sale;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.prj.sdsc.bl.common.BCsCommonUtils;

/**
 * <p>
 * Title: {@link BCnCarFuelType}
 * </p>
 * <p>
 * Description: The car fuel type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 675 $
 * @date 21.10.2014 9:49:06
 */
@PlEnum(generateConstants = true)
public enum BCnCarFuelType implements BCiPersistentItem<String> {

	PETROL("B", "Petrol"),
	DIESEL("D", "Diesel"),
	GAS("G", "Gas"),
	ELECTRIC("E", "Electric"),
	HYBRID("H", "Electrical,Petrol");

	private final String itemCode;
	private final String text;

	BCnCarFuelType(String aItemCode, String aText) {
		itemCode = aItemCode;
		text = aText;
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
	public static BCnCarFuelType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnCarFuelType.values(), aItemCode);
	}

}
