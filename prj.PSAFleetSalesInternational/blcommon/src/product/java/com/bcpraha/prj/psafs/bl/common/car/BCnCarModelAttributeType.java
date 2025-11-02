package com.bcpraha.prj.psafs.bl.common.car;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.common.util.BCsObjectUtils;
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

	CAR_LINE(
			"L",
			"Car line",
			BCrgPSAFSBundle.CAR_ENUM_CARMODELATTRIBUTETYPE_CARLINE,
			BCnCarModelDefinitionType.PSA,
			BCnCarModelDefinitionType.FCA),
	BODY("B", "Body", BCrgPSAFSBundle.CAR_ENUM_CARMODELATTRIBUTETYPE_BODY,
			BCnCarModelDefinitionType.PSA,
			BCnCarModelDefinitionType.FCA),
	DESIGN("D", "Design", BCrgPSAFSBundle.CAR_ENUM_CARMODELATTRIBUTETYPE_DESIGN, BCnCarModelDefinitionType.PSA),
	ENGINE("E", "Engine", BCrgPSAFSBundle.CAR_ENUM_CARMODELATTRIBUTETYPE_ENGINE,
			BCnCarModelDefinitionType.PSA,
			BCnCarModelDefinitionType.FCA),
	GEAR_BOX("G", "Gear box", BCrgPSAFSBundle.CAR_ENUM_CARMODELATTRIBUTETYPE_GEARBOX,
			BCnCarModelDefinitionType.PSA,
			BCnCarModelDefinitionType.FCA),
	COUNTRY("O", "Country", BCrgPSAFSBundle.CAR_ENUM_CARMODELATTRIBUTETYPE_COUNTRY, BCnCarModelDefinitionType.PSA),
	CUSTOMER_SEGMENT("C", "Customer segment", BCrgPSAFSBundle.CAR_ENUM_CARMODELATTRIBUTETYPE_CUSTOMERSEGMENT, BCnCarModelDefinitionType.PSA),
	MODEL_YEAR("M", "Model year", BCrgPSAFSBundle.CAR_ENUM_CARMODELATTRIBUTETYPE_MODELYEAR, BCnCarModelDefinitionType.PSA),
	FUEL("F", "Fuel", BCrgPSAFSBundle.CAR_ENUM_CARMODELATTRIBUTETYPE_FUEL,
			BCnCarModelDefinitionType.PSA,
			BCnCarModelDefinitionType.FCA),
	UTILIZATION("U", "Utilization", BCrgPSAFSBundle.CAR_ENUM_CARMODELATTRIBUTETYPE_UTILIZATION,
			BCnCarModelDefinitionType.PSA,
			BCnCarModelDefinitionType.FCA),
	COMMERCIAL_CAR_MODEL(
			"X",
			"Commercial car model",
			BCrgPSAFSBundle.CAR_ENUM_CARMODELATTRIBUTETYPE_COMMERCIALCARMODEL,
			BCnCarModelDefinitionType.FCA),
	COMMERCIAL_CAR_MODEL_VERSION(
			"V",
			"Commercial car model version",
			BCrgPSAFSBundle.CAR_ENUM_CARMODELATTRIBUTETYPE_COMMERCIALCARMODELVERSION, BCnCarModelDefinitionType.FCA),
	LOGISTIC_CAR_MODEL_VERSION(
			"Y",
			"Logistic car model version",
			BCrgPSAFSBundle.CAR_ENUM_CARMODELATTRIBUTETYPE_LOGISTICCARMODELVERSION,
			BCnCarModelDefinitionType.FCA),
	SERIE(
			"S",
			"Serie",
			BCrgPSAFSBundle.CAR_ENUM_CARMODELATTRIBUTETYPE_SERIE,
			BCnCarModelDefinitionType.FCA),
	SPECIAL_SERIE(
			"P",
			"Special serie",
			BCrgPSAFSBundle.CAR_ENUM_CARMODELATTRIBUTETYPE_SPECIALSERIE,
			BCnCarModelDefinitionType.FCA);

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;
	private final BCnCarModelDefinitionType[] supportedCarModelDefinitionTypes;

	BCnCarModelAttributeType(
			String aItemCode,
			String aText,
			BCiResourceKey aResourceKey,
			BCnCarModelDefinitionType... aSupportedCarModelDefinitionTypes) {
		itemCode = aItemCode;
		text = aText;
		localizationKey = aResourceKey;
		supportedCarModelDefinitionTypes = aSupportedCarModelDefinitionTypes;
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

	/**
	 * Checks if definition type is supported
	 *
	 * @param aCarModelDefinitionType car model definition type
	 * @return true if attribut is supported for given definition type
	 */
	public boolean resolveIsSupportedCarModelAttribute(BCnCarModelDefinitionType aCarModelDefinitionType) {
		if (this.supportedCarModelDefinitionTypes == null) {
			return false;
		}
		for (BCnCarModelDefinitionType carModelDefinitionType : supportedCarModelDefinitionTypes) {
			if (BCsObjectUtils.objectsEqual(aCarModelDefinitionType, carModelDefinitionType)) {
				return true;
			}
		}
		return false;
	}

}