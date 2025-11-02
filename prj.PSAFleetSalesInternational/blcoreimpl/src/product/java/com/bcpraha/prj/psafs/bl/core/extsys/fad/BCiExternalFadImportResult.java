package com.bcpraha.prj.psafs.bl.core.extsys.fad;

import java.io.File;
import java.util.Set;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalImportResult;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalImportResultContext;

/**
 * <p>
 * Title: {@link BCiExternalFadImportResult}
 * </p>
 * <p>
 * Description: external fad import result
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 29.03.2023 13:07
 */
public interface BCiExternalFadImportResult extends BCiExternalImportResult<BCiExternalImportResultContext> {

	/**
	 * Resolves result context
	 *
	 * @param aMarketMandantId the market mandant id
	 * @return the result context
	 */
	BCiExternalImportResultContext resolveResultContext(BCcDataId aMarketMandantId);

	/**
	 * Gets file set to delete
	 *
	 * @return the file set to delete
	 */
	Set<File> getFileSetToDelete();
}
