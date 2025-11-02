package com.bcpraha.prj.hdsm.bl.common.anfrage;

import com.bcpraha.common.common.enums.BCiEnumItem;
import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;

/**
 * <p>
 * Title: {@link BCnAnfrageEmailNotificationType}
 * </p>
 * <p>
 * Description: Type of the email notification that should be done after the Anfrage changes
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth.valappil
 * @date 22-08-2023 10:25
 */
@PlEnum(generateConstants = true)
public enum BCnAnfrageEmailNotificationType  implements BCiEnumItem, BCiPersistentItem<String> {

	/* @formatter:off */
	FREIGABE("Notification Freigabe", "F"),
	ABLEHNUNG("Notification Ablehnung", "A"),
	GELOESCHT("Notification Geloescht", "G"),
	UMGESETZT("Notification Umgesetzt", "U"),
	FS_AG("Notification FS-AG", "S");
	/* @formatter:on */

	private final String text;
	private final String itemCode;

	/**
	 * @param aText text
	 */
	 BCnAnfrageEmailNotificationType(final String aText, final String aItemCode) {
		this.text = aText;
		this.itemCode = aItemCode;
	}

	@Override
	public String getText() {
		return text;
	}

	@Override
	public String getName() {
		return name();
	}

	@Override
	public String getItemCode() {
		return itemCode;
	}

	/**
	 * @param aItemCode type identifier
	 * @return type corresponding to given identifier
	 */
	public static BCnAnfrageEmailNotificationType findItem(String aItemCode) {
		for (BCnAnfrageEmailNotificationType anfrageNotificationType : values()) {
			if (anfrageNotificationType.itemCode.equals(aItemCode)) {
				return anfrageNotificationType;
			}
		}
		return null;
	}
}
