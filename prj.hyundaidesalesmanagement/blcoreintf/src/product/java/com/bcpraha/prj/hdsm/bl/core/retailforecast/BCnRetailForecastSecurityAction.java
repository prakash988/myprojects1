package com.bcpraha.prj.hdsm.bl.core.retailforecast;

import com.bcpraha.common.spring.common.security.BCiSecurityAction;

/**
 * <p>
 * Title: {@link BCnRetailForecastSecurityAction}
 * </p>
 * <p>
 * Description: BCnRetailForecastSecurityAction
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 05.10.2020 10:30
 */
public enum BCnRetailForecastSecurityAction implements BCiSecurityAction {
	VIEW_VERTRIEBKANAL_LIST,
	MODIFY_VERTRIEBKANAL_LIST,
	VIEW_FORECAST_LIST,
	MODIFY_FORECAST_LIST,
	ABGABE_DLV,
	ZURUECK_DLV,
	ABGABE_RL,
	ZURUECK_RL,
	ABSCHLIESSEN,
	VIEW_RF_LIMIT_ZIEL_LIST,
	MODIFY_RF_LIMIT_ZIEL_LIST
}
