package com.bcpraha.prj.psafs.bl.common.car;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnCarModelAttributeType}
 * </p>
 * <p>
 * Description: Car model attribute type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 186 $
 * @date 15.5.2018 21:22:06
 */
@PlEnum(generateConstants = true)
public enum BCnCarModelAttributeType implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	CAR_LINE("L", "Car line", BCrgPSAFSBundle.CAR_ENUM_CARMODELATTRIBUTETYPE_CARLINE),
	BODY("B", "Body", BCrgPSAFSBundle.CAR_ENUM_CARMODELATTRIBUTETYPE_BODY),
	DESIGN("D", "Design", BCrgPSAFSBundle.CAR_ENUM_CARMODELATTRIBUTETYPE_DESIGN),
	ENGINE("E", "Engine", BCrgPSAFSBundle.CAR_ENUM_CARMODELATTRIBUTETYPE_ENGINE),
	GEAR_BOX("G", "Gear box", BCrgPSAFSBundle.CAR_ENUM_CARMODELATTRIBUTETYPE_GEARBOX),
	COUNTRY("O", "Country", BCrgPSAFSBundle.CAR_ENUM_CARMODELATTRIBUTETYPE_COUNTRY),
	CUSTOMER_SEGMENT("C", "Customer segment", BCrgPSAFSBundle.CAR_ENUM_CARMODELATTRIBUTETYPE_CUSTOMERSEGMENT),
	MODEL_YEAR("M", "Model year", BCrgPSAFSBundle.CAR_ENUM_CARMODELATTRIBUTETYPE_MODELYEAR),
	FUEL("F", "Fuel", BCrgPSAFSBundle.CAR_ENUM_CARMODELATTRIBUTETYPE_FUEL),
	UTILIZATION("U", "Utilization", BCrgPSAFSBundle.CAR_ENUM_CARMODELATTRIBUTETYPE_UTILIZATION);

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;

	BCnCarModelAttributeType(String aItemCode, String aText, BCiResourceKey aResourceKey) {
		itemCode = aItemCode;
		text = aText;
		localizationKey = aResourceKey;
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
	public static BCnCarModelAttributeType findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnCarModelAttributeType.values(), aItemCode);
	}

}
