package com.bcpraha.prj.hdsm.bl.common.anfrage;

import static com.bcpraha.common.resmng.i18n.BCsResourceManagementUtils.createDummyResourceKey;

import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCcResourceKey;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.common.resmng.i18n.BCsResourceManagementUtils;
import com.bcpraha.prj.hdsm.bl.common.grid.BCnAnfrageGridViewType;
import com.bcpraha.prj.hdsm.bl.common.i18n.BCrgHDSMBundle;

/**
 * <p>
 * Title: {@link BCnMeineAnfragePreselectionType}
 * </p>
 * <p>
 * Description: Anfrage Preselection Type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth.valappil
 * @date 24-05-2023 09:19
 */
@PlEnum(generateConstants = true)
public enum BCnMeineAnfragePreselectionType implements BCiLocalizedEnumItem {

	VON_MEINER_ROLLE_ERSTELLT(1, true,true,"Von meiner Rolle erstellt (offen)",createDummyResourceKey("$$Von meiner Rolle erstellt (offen)##"), BCnAnfrageGridViewType.VON_MEINER_ROLLE_ERSTELLT),
	ZU_BEARBEITEN_VON(2, true,false,"Zu bearbeiten von", createDummyResourceKey("$$Zu bearbeiten von##"), BCnAnfrageGridViewType.ZU_BEARBEITEN_VON),
	ZU_BEARBEITEN_VON_MEINER_ROLLE(3, false,true,"meiner Rolle",createDummyResourceKey("$$Zu bearbeiten von meiner Rolle##"), BCnAnfrageGridViewType.ZU_BEARBEITEN_VON_MEINER_ROLLE),
	ZU_BEARBEITEN_VON_MEINER_HANDLER(4, false,true,"Rolle Händler",createDummyResourceKey("$$Zu bearbeiten von meiner Händler##"), BCnAnfrageGridViewType.ZU_BEARBEITEN_VON_ROLLE_HAENDLER),
	LESEBESTATIGUNG_OFFEN_FUR(10, true,false,"Lesebestätigung offen für", 	createDummyResourceKey("$$Lesebestätigung offen für##"), BCnAnfrageGridViewType.LESEBESTAETIGUNG_OFFEN_FUR),
	LESEBESTATIGUNG_OFFEN_FUR_ROLLE(11, false,true,"meine Rolle", 	createDummyResourceKey("$$Lesebestätigung offen für meine Rolle##"), BCnAnfrageGridViewType.LESEBESTAETIGUNG_OFFEN_FUR_MEINE_ROLLE),
	LESEBESTATIGUNG_OFFEN_FUR_ROLLE_HANDLER(12, false,true,"Rolle Händler",	createDummyResourceKey("$$Lesebestätigung offen für meine Rolle Händler## "), BCnAnfrageGridViewType.LESEBESTAETIGUNG_OFFEN_FUR_ROLLE_HAENDLER),
	VON_MIR_UMZUSETZEN(13, true,true,"Von mir umzusetzen",	createDummyResourceKey("$$Von mir umzusetzen## "), BCnAnfrageGridViewType.VON_MIR_UMZUSETZEN),
	VON_MIR_FREIZUGEBEN(14, true,true,"Von mir freizugeben ", 	createDummyResourceKey("$$Von mir freizugeben##"), BCnAnfrageGridViewType.VON_MIR_FREIZUGEBEN);


	private final int code;
	private final String text;
	private final boolean isMain;
	private final boolean isWithValue;
	private final BCiResourceKey localizationKey;
	private final BCnAnfrageGridViewType gridViewType;

	BCnMeineAnfragePreselectionType(int code, boolean isMain,boolean isWithValue, String aText, BCiResourceKey aLocalizationKey, BCnAnfrageGridViewType aGridViewType) {
		this.code = code;
		this.isMain = isMain;
		this.isWithValue = isWithValue;
		text = aText;
		localizationKey = aLocalizationKey;
		gridViewType = aGridViewType;
	}

	@Override
	public String getText() {
		return text;
	}

	@Override
	public String getName() {
		return name();
	}

	/**
	 * @return the main
	 */
	public boolean isMain() {
		return isMain;
	}

	/**
	 * @return the main
	 */
	public boolean isWithValue() {
		return isWithValue;
	}

	@Override
	public BCiResourceKey getLocalizationKey() {
		return localizationKey;
	}

	/**
	 * @return the gridViewType
	 */
	public BCnAnfrageGridViewType getGridViewType() {
		return gridViewType;
	}

	/**
	 * Finds item according to the code
	 *
	 * @param aCode Internal code
	 * @return type by item code
	 */
	public static BCnMeineAnfragePreselectionType findItem(int aCode) {
		for (BCnMeineAnfragePreselectionType item : values()) {
			if (item.code == aCode) {
				return item;
			}
		}
		return null;
	}

}