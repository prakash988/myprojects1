package com.bcpraha.prj.hdsm.bl.common.anfrage;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.common.resmng.i18n.BCsResourceManagementUtils;

/**
 * <p>
 * Title: {@link BCnAnfrageStatus}
 * </p>
 * <p>
 * Description: Anfrage Status
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Prakash Gangappa
 * @date 17-05-2023 15:19
 */
@PlEnum(generateConstants = true, generateFields = true)
public enum BCnAnfrageStatus implements BCiLocalizedEnumItem, BCiPersistentItem<String> {

	/* @formatter:off */
	IN_BEARBEITUNG("In Bearbeitung", BCsResourceManagementUtils.createDummyResourceKey("$$In Bearbeitung##"), "N"),
	ABGELEHNT("Abgelehnt", BCsResourceManagementUtils.createDummyResourceKey("$$Abgelehnt##"), "A"),
	GELOESCHT("Geloescht", BCsResourceManagementUtils.createDummyResourceKey("$$Gelöscht##"), "L"),
	FERTIG_ZUR_FREIGABE("Fertig zur Freigabe",BCsResourceManagementUtils.createDummyResourceKey("$$Fertig zur Freigabe##"), "W"),
	FREIGEGEBEN("Freigegeben", BCsResourceManagementUtils.createDummyResourceKey("$$Freigegeben##"), "F"),
	UMGESETZT("Umgesetzt/Erledigt", BCsResourceManagementUtils.createDummyResourceKey("$$Umgesetzt/Erledigt##"), "U");
	/* @formatter:on */

	private final String text;
	private final String itemCode;
	private final BCiResourceKey localizationKey;

	BCnAnfrageStatus(final String aText, final BCiResourceKey aLocalizationKey, final String aItemCode) {
		this.text = aText;
		this.itemCode = aItemCode;
		this.localizationKey = aLocalizationKey;
	}

	/**
	 * @param aItemCode type identifier
	 * @return type corresponding to given identifier
	 */
	public static BCnAnfrageStatus findItem(String aItemCode) {
		for (BCnAnfrageStatus status : values()) {
			if (status.itemCode.equals(aItemCode)) {
				return status;
			}
		}
		return null;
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

	@Override
	public String getName() {
		return name();
	}
}