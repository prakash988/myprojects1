package com.bcpraha.prj.sdbp.bl.facade.to.session;

import java.util.Set;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.prj.sdbp.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdbp.bl.common.system.BCnMandant;

/**
 * <p>
 * Title: {@link BCnTheme}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author petr.darbujan
 * @date 06.09.2021 16:46
 */
@PlEnum(generateConstants = true, generateFields = true)
public enum BCnTheme implements BCiPersistentItem<String> {

	SEAT("S", "SEAT", "seat", null),
	CUPRA("C", "CUPRA", "cupra", null),
	AUDI("A", "AUDI", "audi", Set.of(BCnMandant.AUDI)),
	VW("V", "VW", "vw", Set.of(BCnMandant.VW_PKW, BCnMandant.VW_NFZ)),
	SEAT_CUPRA("SC", "SEAT_CUPRA", "seat_cupra", Set.of(BCnMandant.SEAT));

	private final String itemCode;
	private final String text;
	private final String themeCode;
	private final Set<BCnMandant> mandantSet;

	BCnTheme(String aItemCode, String aText, String aThemeCode, Set<BCnMandant> aMandantSet) {
		itemCode = aItemCode;
		text = aText;
		themeCode = aThemeCode;
		mandantSet = aMandantSet;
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
	 * @return the mandant set
	 */
	public Set<BCnMandant> getMandantSet() {
		return mandantSet;
	}

	/**
	 * Finds item according to the code
	 *
	 * @param aItemCode Internal code
	 * @return type by item code
	 */
	public static BCnTheme findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnTheme.values(), aItemCode);
	}

	/**
	 * Finds item in the item array
	 *
	 * @param aText Code for the item
	 * @return Found item or <code>null</code>
	 */
	public static BCnTheme findItemByText(String aText) {
		for (BCnTheme item : BCnTheme.values()) {
			if (BCsObjectUtils.objectsEqual(aText, item.getText())) {
				return item;
			}
		}
		return null;
	}

	/**
	 * Finds item according to the associated mandant
	 *
	 * @param aMandant mandant
	 * @return the found theme or null
	 */
	public static BCnTheme findTheme(BCnMandant aMandant) {

		for (BCnTheme item : values()) {
			Set<BCnMandant> mandantSet = item.getMandantSet();
			if (mandantSet != null && mandantSet.contains(aMandant)) {
				return item;
			}
		}
		return null;
	}

}

