package com.bcpraha.prj.psafs.bl.core.protocol.policy;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCiProtocolCommercialPolicyBackupProvider}
 * </p>
 * <p>
 * Description: Protocol commercial policy backup provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 15.07.2021 12:06
 */
public interface BCiProtocolCommercialPolicyBackupProvider {

	/**
	 * Imports external data
	 *
	 * @param aSessionUser session user
	 * @param aMarketMandantId market mandant id
	 * @param aDocumentId document id
	 * @param aProcessTask process task
	 */
	void importData(
			BCiSessionUser aSessionUser,
			BCcDataId aMarketMandantId,
			BCcDataId aDocumentId,
			BCcProcessTask<Void> aProcessTask);

	/**
	 * Exports internal data
	 *
	 * @param aSessionUser session user
	 * @param aMarketMandantId the market mandant id
	 * @param aProcessTask process task
	 * @return document id
	 */
	BCcDataId exportData(BCiSessionUser aSessionUser, BCcDataId aMarketMandantId, BCcProcessTask<BCcDataId> aProcessTask);

	/**
	 * @param aMarketMandantId the market mandant d
	 * @return data for export exist
	 */
	boolean resolveIsProtocolCommercialPolicyEmpty(BCcDataId aMarketMandantId);

}
