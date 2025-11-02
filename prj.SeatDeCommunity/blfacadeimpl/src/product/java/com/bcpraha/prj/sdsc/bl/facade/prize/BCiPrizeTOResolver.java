package com.bcpraha.prj.sdsc.bl.facade.prize;

import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.sdsc.bl.facade.to.prize.report.BCiProfitTaxationReportDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.system.BCiSystemNotificationOTO;

/**
 * <p>
 * Title: {@link BCiPrizeTOResolver}
 * </p>
 * <p>
 * Description: Prize TO Resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 5/15/2019 2:19 PM
 */
public interface BCiPrizeTOResolver {

	/**
	 * Resolve the profit taxation report data
	 *
	 * @param aSessionUser the session user
	 * @param aSalesmanId the identifier of the salesman
	 * @param aYear the year
	 * @return the profit taxation report data
	 */
	BCiProfitTaxationReportDataOTO resolveProfitTaxationReportData(
			BCiSessionUser aSessionUser,
			BCcDataId aSalesmanId,
			Integer aYear);

	/**
	 * Appends new prize winning notification
	 *
	 * @param aSessionUser the identifier of the session user
	 * @param aSystemNotificationList system notification list
	 */
	void appendPrizeNotification(BCiSessionUser aSessionUser, List<BCiSystemNotificationOTO> aSystemNotificationList);
}
