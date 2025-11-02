package com.bcpraha.prj.hdsm.bl.common;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.common.resmng.i18n.BCsResourceManagementUtils;
import com.bcpraha.prj.hdsm.bl.common.i18n.BCrgHDSMBundle;

/**
 * <p>
 * Title: {@link BCnAnfragePhase}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Prakash Gangappa
 * @date 29-05-2023 10:39
 */@PlEnum(generateConstants = true)
public enum BCnAnfragePhase  implements BCiLocalizedEnumItem, BCiPersistentItem<String>, BCiSortedEnumItem {

	VON_MEINER_ROLLE_ERSTELLT("E", "Von meiner Rolle erstellt (offen)", BCsResourceManagementUtils.createDummyResourceKey("Von meiner Rolle erstellt (offen)"), 1),
//	ZU_BEARBEITEN_VON("F", "Zu bearbeiten von meiner Rolle", BCsResourceManagementUtils.createDummyResourceKey("Zu bearbeiten von meiner Rolle"), 2),
	ZU_BEARBEITEN_VON_MEINER_ROLLE("F", "Zu bearbeiten von meiner Rolle", BCsResourceManagementUtils.createDummyResourceKey("Zu bearbeiten von meiner Rolle"), 2),
	ZU_BEARBEITEN_VON_ROLLE_HAENDLER("F", "Zu bearbeiten von Rolle Händler", BCsResourceManagementUtils.createDummyResourceKey("Zu bearbeiten von Rolle Händler"), 3),
	LESEBESTAETIGUNG_OFFEN_FUR("F", "Lesebestätigung offen für ", BCsResourceManagementUtils.createDummyResourceKey("Lesebestätigung offen für "), 4),
	LESEBESTATIGUNG_OFFEN_FUR_ROLLE("F", "Lesebestätigung offen für meine Rolle ", BCsResourceManagementUtils.createDummyResourceKey("Lesebestätigung offen für meine Rolle"), 6),
	LESEBESTATIGUNG_OFFEN_FUR_ROLLE_HANDLER("F", "Lesebestätigung offen für Rolle Händler", BCsResourceManagementUtils.createDummyResourceKey("Lesebestätigung offen für Rolle Händler"), 7),

	VON_MIR_UMZUSETZEN("F", "Von mir umzusetzen", BCsResourceManagementUtils.createDummyResourceKey("Von mir umzusetzen"), 8),
	VON_MIR_FREIZUGEBEN("F", "Von mir friezugeben", BCsResourceManagementUtils.createDummyResourceKey("Von mir friezugeben"), 9);
	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;
	private final int sortIndex;

	BCnAnfragePhase(String aItemCode, String aText, final BCiResourceKey aLocalizationKey, final int aSortIndex) {
		this.itemCode = aItemCode;
		this.text = aText;
		this.localizationKey = aLocalizationKey;
		this.sortIndex = aSortIndex;
	}

	@Override
	public String getItemCode() {
		return itemCode;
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
	public BCiResourceKey getLocalizationKey() {
		return localizationKey;
	}

	@Override
	public int getSortIndex() {
		return sortIndex;
	}

	/**
	 * Finds item according to the code
	 *
	 * @param aItemCode Internal code
	 * @return type by item code
	 */
	public static BCnAnfragePhase findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnAnfragePhase.values(), aItemCode);
	}

}