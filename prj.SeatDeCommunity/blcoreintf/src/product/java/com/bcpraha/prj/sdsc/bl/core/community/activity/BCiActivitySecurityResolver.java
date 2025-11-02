package com.bcpraha.prj.sdsc.bl.core.community.activity;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.core.common.BCiCommonSecurityResolver;
import com.bcpraha.prj.sdsc.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCiActivitySecurityResolver}
 * </p>
 * <p>
 * Description: Activity security resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 6.12.2016 13:18:55
 * @version $Rev$
 */
public interface BCiActivitySecurityResolver extends BCiCommonSecurityResolver<BCnActivitySecurityAction> {

	/**
	 * Resolves permission level for the activity list viewing
	 * 
	 * @param aSessionUser Session user
	 * @param aMemberId the identifier of the member (optional, the activities of the member)
	 * @return permission level for the activity list viewing
	 */
	BCnPermissionLevel resolveActivityListViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aMemberId);

}
