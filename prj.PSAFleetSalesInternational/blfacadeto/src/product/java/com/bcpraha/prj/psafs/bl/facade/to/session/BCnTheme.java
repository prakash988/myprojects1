package com.bcpraha.prj.psafs.bl.facade.to.session;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;

/**
 * <p>
 * Title: {@link BCnTheme}
 * </p>
 * <p>
 * Description: The theme definition
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 11.08.2020 13:29
 */
@PlEnum(generateConstants = true, generateFields = true)
public enum BCnTheme implements BCiPersistentItem<String> {

	PSA("S", "PSA", "psa", null),
	PEUGEOT("P", "Peugeot", "peugeot", BCnMandant.PEUGEOT),
	CITROEN("C", "Citroen", "citroen", BCnMandant.CITROEN),
	DS("D", "DS", "ds", BCnMandant.DS),
	OPEL("O", "Opel", "opel", BCnMandant.OPEL),
	VAUXHALL("V", "Vauxhall", "vauxhall", BCnMandant.VAUXHALL);

	private final String itemCode;
	private final String text;
	private final String themeCode;
	private final BCnMandant mandant;

	BCnTheme(String aItemCode, String aText, String aThemeCode, BCnMandant aMandant) {
		itemCode = aItemCode;
		text = aText;
		themeCode = aThemeCode;
		mandant = aMandant;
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
	 * @return the themeCode
	 */
	public String getThemeCode() {
		return themeCode;
	}

	/**
	 * @return the mandant
	 */
	public BCnMandant getMandant() {
		return mandant;
	}

	/**
	 * Finds item according to the associated mandant
	 *
	 * @param aMandant mandant
	 * @return the found theme or null
	 */
	public static BCnTheme findTheme(BCnMandant aMandant) {

		for (BCnTheme item : values()) {
			if (BCsObjectUtils.objectsEqual(aMandant, item.getMandant())) {
				return item;
			}
		}
		return null;
	}

}
