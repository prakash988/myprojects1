package com.bcpraha.prj.psafs.bl.core.extsys.essor;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemDataExportType;

/**
 * <p>
 * Title: {@link BCiExternalEssorExportContextHolder}
 * </p>
 * <p>
 * Description: External essor export context holder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 25.09.2019 14:20
 */
public interface BCiExternalEssorExportContextHolder {

	/**
	 * @return the mandantId
	 */
	BCcDataId getMandantId();

	/**
	 * @return the externalSystemLogId
	 */
	BCcDataId getExternalSystemLogId();

	/**
	 * @return the exportType
	 */
	BCnExternalSystemDataExportType getExportType();

}
