package com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.statistics;

import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.sdbp.bl.common.i18n.BCrgSDBPBundle;

/**
 * <p>
 * Title: {@link BCnPromoteActionStatisticsGroupingType}
 * </p>
 * <p>
 * Description: Promote action statistics grouping type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 06.08.2019 13:49
 */
@PlEnum(generateConstants = true)
public enum BCnPromoteActionStatisticsGroupingType implements BCiLocalizedEnumItem {

	MODEL(
			"Model",
			BCrgSDBPBundle.PLANNING_MONETARY_ENUM_PROMOTEACTIONSTATISTICSGROUPINGTYPE_),
	CUSTOMER_CATEGORY(
			"Customer category",
			BCrgSDBPBundle.PLANNING_MONETARY_ENUM_PROMOTEACTIONSTATISTICSGROUPINGTYPE_1);

	private final String text;
	private final BCiResourceKey localizationKey;

	BCnPromoteActionStatisticsGroupingType(String aText, BCiResourceKey aLocalizationKey) {
		text = aText;
		localizationKey = aLocalizationKey;
	}

	@Override
	public BCiResourceKey getLocalizationKey() {
		return localizationKey;
	}

	@Override
	public String getText() {
		return text;
	}

	@Override
	public String getName() {
		return name();
	}
}
