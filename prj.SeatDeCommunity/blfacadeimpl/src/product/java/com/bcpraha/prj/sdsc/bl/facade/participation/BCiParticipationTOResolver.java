package com.bcpraha.prj.sdsc.bl.facade.participation;

import com.bcpraha.prj.sdsc.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.sdsc.bl.facade.to.participation.report.BCiUserReportDataOTO;

/**
 * <p>
 * Title: {@link BCiParticipationTOResolver}
 * </p>
 * <p>
 * Description: Participation TO Resolver.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author sergio.kriz
 * @date 2/11/2019 3:53 PM
 */
public interface BCiParticipationTOResolver {

	/**
	 * Resolve the User List Report Data.
	 * @param aSessionUser session user.
	 * @return User list report data OTO.
	 */
	BCiUserReportDataOTO resolveUserListReportData(BCiSessionUser aSessionUser);

}
