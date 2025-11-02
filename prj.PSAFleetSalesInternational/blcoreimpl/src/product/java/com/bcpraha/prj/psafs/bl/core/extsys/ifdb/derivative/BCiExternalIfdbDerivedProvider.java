package com.bcpraha.prj.psafs.bl.core.extsys.ifdb.derivative;

import java.io.File;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalCommonProvider;
import com.bcpraha.prj.psafs.bl.core.extsys.ifdb.BCiExternalIfdbExportMetadata;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCiExternalIfdbDerivedProvider}
 * </p>
 * <p>
 * Description: External common ifdb derived provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 20.11.2020 16:59
 */
public interface BCiExternalIfdbDerivedProvider extends BCiExternalCommonProvider {

	/**
	 * Exports internal data
	 *
	 * @param aSessionUser session user
	 * @param aMarketMandantId the market mandant identifier
	 * @param aFileMap file map
	 */
	void exportInternalData(
			BCiSessionUser aSessionUser,
			BCcDataId aMarketMandantId,
			Map<BCiExternalIfdbExportMetadata, File> aFileMap);

}
