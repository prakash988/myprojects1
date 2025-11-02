package com.bcpraha.prj.hdsm.bl.core.anfrage;

import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.hdsm.bl.core.common.BCiCommonSecurityResolver;
import com.bcpraha.prj.hdsm.bl.core.session.BCiSessionBenutzer;

/**
 * <p>
 * Title: {@link BCiKulanzquoteSecurityResolver}
 * </p>
 * <p>
 * Description: Kulanzquote Security Action Resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth.valappil
 * @date 29-05-2023 09:18
 */
public interface BCiKulanzquoteSecurityResolver extends BCiCommonSecurityResolver<BCnKulanzquoteSecurityAction> {
	/**
	 * Resolves permission level for Kulanquote
	 *
	 * @param aSessionBenutzer Session benutzer
	 * @return permission level for view anfrage anlass
	 */
	BCnPermissionLevel resolveKulanzquoteViewingPermissionLevel(BCiSessionBenutzer aSessionBenutzer);
}
