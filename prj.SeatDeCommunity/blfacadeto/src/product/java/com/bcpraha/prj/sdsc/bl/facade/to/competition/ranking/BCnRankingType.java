package com.bcpraha.prj.sdsc.bl.facade.to.competition.ranking;

import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.sdsc.bl.common.i18n.BCrgSDSCBundle;

/**
 * <p>
 * Title: {@link BCnRankingType}
 * </p>
 * <p>
 * Description: The ranking type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 4.1.2019 12:40
 */
@PlEnum(generateConstants = true)
public enum BCnRankingType implements BCiLocalizedEnumItem {

	SALESMAN(
			"Salesman",
			BCrgSDSCBundle.COMPETITION_RANKING_ENUM_RANKINGTYPE_SALESMAN),
	DISTRICT(
			"District",
			BCrgSDSCBundle.COMPETITION_RANKING_ENUM_RANKINGTYPE_DISTRICT),
	REGION("Region", BCrgSDSCBundle.COMPETITION_RANKING_ENUM_RANKINGTYPE_REGION);

	private final String text;
	private final BCiResourceKey localizationKey;

	BCnRankingType(String aText, BCiResourceKey aLocalizationKey) {
		text = aText;
		localizationKey = aLocalizationKey;
	}

	/**
	 * @return localization key.
	 */
	@Override
	public BCiResourceKey getLocalizationKey() {
		return localizationKey;
	}

	/**
	 * @return basic (short) text describing an enum type.
	 */
	@Override
	public String getText() {
		return text;
	}

	@Override
	public String getName() {
		return name();
	}
}
