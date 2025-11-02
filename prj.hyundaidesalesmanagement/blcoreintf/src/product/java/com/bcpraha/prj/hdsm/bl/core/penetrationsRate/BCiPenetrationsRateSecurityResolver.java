package com.bcpraha.prj.hdsm.bl.core.penetrationsRate;

import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.hdsm.bl.core.common.BCiCommonSecurityResolver;
import com.bcpraha.prj.hdsm.bl.core.session.BCiSessionBenutzer;

/**
 * <p>
 * Title: {@link BCiPenetrationsRateSecurityResolver}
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
 * @author radka.kolembusova
 * @date 22.06.2023
 */
public interface BCiPenetrationsRateSecurityResolver extends BCiCommonSecurityResolver<BCnPenetrationsRateSecurityAction> {
	/**
	 * Resolves permission level for PenetrationsRate
	 *
	 * @param aSessionBenutzer Session benutzer
	 * @return permission level for view forecast
	 */
	BCnPermissionLevel resolvePenetrationsRateViewingPermissionLevel(BCiSessionBenutzer aSessionBenutzer);
}
