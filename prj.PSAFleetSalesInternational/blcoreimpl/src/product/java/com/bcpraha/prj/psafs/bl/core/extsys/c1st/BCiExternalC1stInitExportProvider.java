package com.bcpraha.prj.psafs.bl.core.extsys.c1st;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerCareType;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCiExternalC1stInitExportProvider}
 * </p>
 * <p>
 * Description: External C1st init export provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 07.10.2022 16:51
 */
public interface BCiExternalC1stInitExportProvider {

	/**
	 * Exports internal data
	 *
	 * @param aSessionUser session user
	 * @param aMarketId market id
	 * @param aCustomerCareType customer care type
	 * @param aOnlyActiveOrApprovedProtocols active or approved protocols
	 * @param aProcessTask process task
	 * @return document id
	 */
	BCcDataId exportInternalInitData(
			BCiSessionUser aSessionUser,
			BCcDataId aMarketId,
			BCnCustomerCareType aCustomerCareType,
			boolean aOnlyActiveOrApprovedProtocols,
			BCcProcessTask<?> aProcessTask);

}
