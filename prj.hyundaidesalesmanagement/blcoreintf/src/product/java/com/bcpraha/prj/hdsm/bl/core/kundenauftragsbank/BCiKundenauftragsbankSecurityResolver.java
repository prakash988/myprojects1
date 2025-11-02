package com.bcpraha.prj.hdsm.bl.core.kundenauftragsbank;

import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.hdsm.bl.core.common.BCiCommonSecurityResolver;
import com.bcpraha.prj.hdsm.bl.core.retailforecast.BCnRetailForecastSecurityAction;
import com.bcpraha.prj.hdsm.bl.core.session.BCiSessionBenutzer;

/**
 * <p>
 * Title: {@link BCiKundenauftragsbankSecurityResolver}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vaclav.pustejovsky
 * @date 26.10.2022 11:42
 */
public interface BCiKundenauftragsbankSecurityResolver extends BCiCommonSecurityResolver<BCnKundenauftragsbankSecurityAction> {
	/**
	 * Resolves permission level for Kundenauftragsbank
	 *
	 * @param aSessionBenutzer Session benutzer
	 * @return permission level for view forecast
	 */
	BCnPermissionLevel resolveKundenauftragsbankViewingPermissionLevel(BCiSessionBenutzer aSessionBenutzer);
}
