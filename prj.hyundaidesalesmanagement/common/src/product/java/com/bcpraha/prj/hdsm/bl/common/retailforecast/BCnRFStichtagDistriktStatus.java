package com.bcpraha.prj.hdsm.bl.common.retailforecast;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.resmng.i18n.BCsResourceManagementUtils;
import com.bcpraha.prj.hdsm.bl.common.i18n.BCrgHDSMBundle;

/**
 * <p>
 * Title: {@link BCnRFStichtagDistriktStatus}
 * </p>
 * <p>
 *  Description: Enum for status of Stichtag distrikt. The ItemCode corresponds to
 *  RF_STICHTAG_DISTRIKT.STATUS
 * Description: BCnRFStichtagDistriktStatus
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 06.10.2020 8:22
 */
@PlEnum(generateConstants = true)
public enum BCnRFStichtagDistriktStatus implements BCiPersistentItem<String>, BCiLocalizedEnumItem {
	/* @formatter:off */
	IN_BEARBEITUNG("in Bearbeitung", "B",BCrgHDSMBundle.RFSTICHTAGDISTRIKTSATUS_INBEARBEITUNG), // in Bearbeitung
	DL_ABGEGEBEN("DL abgegeben", "D",BCrgHDSMBundle.RFSTICHTAGDISTRIKTSATUS_DLABGEGEBEN), // DL abgegeben (DL confirmed and sent to RL)
	RL_ABGEGEBEN("RL abgegeben", "R",BCrgHDSMBundle.RFSTICHTAGDISTRIKTSATUS_RLABGEGEBEN), // RL abgegeben (RL confirmed and sent to Admin)
	ABGESCHLOSSEN("Abgeschlossen", "A",BCrgHDSMBundle.RFSTICHTAGDISTRIKTSATUS_ABGESCHLOSSEN); // Abgeschlossen (Admin confirmed and closed Stichtag)
	/* @formatter:on */

	private final String text;
	private final String itemCode;
	private final BCiResourceKey localizationKey;

	BCnRFStichtagDistriktStatus(final String aText, final String aItemCode, BCiResourceKey aLocalizationKey) {
		this.text = aText;
		this.itemCode = aItemCode;
		localizationKey = aLocalizationKey;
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
	public String getName() {
		return name();
	}

	/**
	 * @param aItemCode type identifier
	 * @return type corresponding to given identifier
	 */
	public static BCnRFStichtagDistriktStatus findItem(String aItemCode) {
		for (BCnRFStichtagDistriktStatus evaluationNodeType : values()) {
			if (evaluationNodeType.itemCode.equals(aItemCode)) {
				return evaluationNodeType;
			}
		}
		return null;
	}

	@Override
	public BCiResourceKey getLocalizationKey() {
		return localizationKey;
	}
}
