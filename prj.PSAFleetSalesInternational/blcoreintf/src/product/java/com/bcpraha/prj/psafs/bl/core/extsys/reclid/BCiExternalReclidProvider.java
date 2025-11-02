package com.bcpraha.prj.psafs.bl.core.extsys.reclid;

import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalCommonProvider;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCiExternalReclidProvider}
 * </p>
 * <p>
 * Description: External RECLID provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 20.10.2020 10:14
 */
public interface BCiExternalReclidProvider extends BCiExternalCommonProvider {

	/**
	 * Imports external data
	 *
	 * @param aSessionUser session user
	 * @param aMarketMandantIdList market mandant id list
	 * @param aOnlyActiveOrApprovedProtocolsIncluded exclude expired protocols
	 * @param aProcessTask process task
	 */
	void scheduleInternalDataExport(
			BCiSessionUser aSessionUser,
			List<BCcDataId> aMarketMandantIdList,
			boolean aOnlyActiveOrApprovedProtocolsIncluded,
			BCcProcessTask<BCcDataId> aProcessTask);

	/**
	 * Exports internal optimized data
	 *
	 * @param aSessionUser session user
	 * @param aMarketMandantId the market mandant id
	 */
	void exportInternalOptimizedData(BCiSessionUser aSessionUser, BCcDataId aMarketMandantId);

}
