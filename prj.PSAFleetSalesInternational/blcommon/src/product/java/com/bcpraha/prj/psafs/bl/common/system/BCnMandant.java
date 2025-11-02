package com.bcpraha.prj.psafs.bl.common.system;

import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnMandant}
 * </p>
 * <p>
 * Description: Mandant type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev$
 * @date 3.2.2013 16:06:06
 */

@PlEnum(generateConstants = true, generateFields = true)
public enum BCnMandant implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	PEUGEOT("P", "Peugeot", BCrgPSAFSBundle.SYSTEM_ENUM_MANDANT_FLEETSALES_P, BCnMandantType.PSA),
	CITROEN("C", "Citroen", BCrgPSAFSBundle.SYSTEM_ENUM_MANDANT_FLEETSALES_C, BCnMandantType.PSA),
	DS("D", "DS", BCrgPSAFSBundle.SYSTEM_ENUM_MANDANT_FLEETSALES_D, BCnMandantType.PSA),
	OPEL("O", "Opel", BCrgPSAFSBundle.SYSTEM_ENUM_MANDANT_FLEETSALES_O, BCnMandantType.PSA),
	VAUXHALL("V", "Vauxhall", BCrgPSAFSBundle.SYSTEM_ENUM_MANDANT_FLEETSALES_V, BCnMandantType.PSA),
	FIAT("F", "Fiat", BCrgPSAFSBundle.SYSTEM_ENUM_MANDANT_FLEETSALES_FIAT, BCnMandantType.FCA),
	FIAT_PRO("FP", "Fiat PRO", BCrgPSAFSBundle.SYSTEM_ENUM_MANDANT_FLEETSALES_FIATPRO, BCnMandantType.FCA),
	ABARTH("A", "Abarth", BCrgPSAFSBundle.SYSTEM_ENUM_MANDANT_FLEETSALES_ABARTH, BCnMandantType.FCA),
	JEEP("J", "Jeep", BCrgPSAFSBundle.SYSTEM_ENUM_MANDANT_FLEETSALES_JEEP, BCnMandantType.FCA),
	/* HPTASK roman.kunovsky 03.10.2022 18:18 PSAFSI-2050 Delete the resouce keys */
//	CHRYSLER("CH", "Chrysler", BCrgPSAFSBundle.SYSTEM_ENUM_MANDANT_FLEETSALES_CHRYSLER),
	ALFA_ROMEO("AR", "Alfa Romeo", BCrgPSAFSBundle.SYSTEM_ENUM_MANDANT_FLEETSALES_ALFAROMEO, BCnMandantType.FCA),
	//	DODGE("DO", "Dodge", BCrgPSAFSBundle.SYSTEM_ENUM_MANDANT_FLEETSALES_DODGE),
	LANCIA("L", "Lancia", BCrgPSAFSBundle.SYSTEM_ENUM_MANDANT_FLEETSALES_LANCIA, BCnMandantType.FCA);

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;
	private final BCnMandantType mandantType;

	BCnMandant(
			String aItemCode,
			String aText,
			BCiResourceKey aLocalizationKey,
			BCnMandantType aMandantType) {
		itemCode = aItemCode;
		text = aText;
		localizationKey = aLocalizationKey;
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

	@Override
	public BCiResourceKey getLocalizationKey() {
		return localizationKey;
	}

	/**
	 * @return the type of mandant
	 */
	public BCnMandantType getMandantType() {
		return mandantType;
	}

	/**
	 * Resolves mandants for mandant type
	 *
	 * @param aMandantType mandant type
	 * @return mandant set
	 */
	public Set<BCnMandant> getMandantSet(BCnMandantType aMandantType) {
		Set<BCnMandant> mandantSet = Stream.of(BCnMandant.values())
				.filter(e -> BCsObjectUtils.objectsEqual(e.getMandantType(), aMandantType))
				.collect(Collectors.toSet());
		return mandantSet;
	}

	/**
	 * Finds item according to the code
	 *
	 * @param aItemCode Internal code
	 * @return type by item code
	 */
	public static BCnMandant findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnMandant.values(), aItemCode);
	}

}