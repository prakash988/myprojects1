package com.bcpraha.prj.psafs.bl.core.extsys.fpc;

import java.util.Collection;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCiExternalFpcCommonAfterImportProvider}
 * </p>
 * <p>
 * Description: External FPC common after import provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 23.01.2023 10:30
 */
public interface BCiExternalFpcCommonAfterImportProvider {

	/**
	 * @param aConfiguration configuration
	 * @param aExternalSystemLogId external system log id
	 * @param aExternalSystemLogIdCollection external system log id collection
	 * @param aViolationCollector violation collector
	 */
	void processImportedData(
			BCiExternalFpcAfterImportConfiguration aConfiguration,
			BCcDataId aExternalSystemLogId,
			Collection<BCcDataId> aExternalSystemLogIdCollection,
			StringBuilder aViolationCollector);

}
