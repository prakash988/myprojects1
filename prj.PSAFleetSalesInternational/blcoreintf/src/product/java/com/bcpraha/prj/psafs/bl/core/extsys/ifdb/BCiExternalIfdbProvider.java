package com.bcpraha.prj.psafs.bl.core.extsys.ifdb;

import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalCommonProvider;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCiExternalIfdbProvider}
 * </p>
 * <p>
 * Description: External IFDB provider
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
public interface BCiExternalIfdbProvider extends BCiExternalCommonProvider {

	/**
	 * Imports external data
	 *
	 * @param aSessionUser session user
	 * @param aMarketMandantIdList market mandant id list
	 * @param aOnlyActiveOrApprovedProtocolsIncluded exclude expired protocols
	 * @param aExportFullCustomerHierarchy export full customer hierarchy
	 * @param aIncludeHistoricCustomerRelations include historic customer relations
	 * @param aProcessTask process task
	 */
	void scheduleInternalDataExport(
			BCiSessionUser aSessionUser,
			List<BCcDataId> aMarketMandantIdList,
			boolean aOnlyActiveOrApprovedProtocolsIncluded,
			boolean aExportFullCustomerHierarchy,
			boolean aIncludeHistoricCustomerRelations,
			BCcProcessTask<BCcDataId> aProcessTask);

	/**
	 * Resolve value for "is protocol accounting definition ds mandant code independent on citroen"
	 *
	 * @param aMarketId market id
	 * @return is protocol accounting definition ds mandant code independent on citroen
	 */
	boolean resolveIsIProtocolAccountingDefinitionDsMandantCodeIndependentOnCitroen(BCcDataId aMarketId);

	/**
	 * Resolve if "is protocol accounting definition ds mandant code independent on citroen" flag is configurable
	 *
	 * @param aMarketId market id
	 * @return flag is configurable
	 */
	boolean resolveIsProtocolAccountingDefinitionDsMandantCodeIndependentOnConfigurable(BCcDataId aMarketId);

	/**
	 * Update "is protocol accounting definition ds mandant code independent on citroen" flag
	 *
	 * @param aMarketId market id
	 * @param aIsIfdbProtocolAccountingDefinitionDsMandantCodeSharedWithCitroen is protocol accounting definition ds mandant code independent on citroen
	 * @return data change
	 */
	boolean updateIsProtocolAccountingDefinitionDsMandantCodeIndependentOnCitroen(
			BCcDataId aMarketId,
			boolean aIsIfdbProtocolAccountingDefinitionDsMandantCodeSharedWithCitroen);

}
