package com.bcpraha.prj.psafs.bl.core.extsys.essor;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemDataExportType;

/**
 * <p>
 * Title: {@link BCcExternalEssorExportContextHolder}
 * </p>
 * <p>
 * Description: Export context holder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 25.09.2019 14:27
 */
public class BCcExternalEssorExportContextHolder implements BCiExternalEssorExportContextHolder {

	private final BCcDataId mandantId;
	private final BCcDataId externalSystemLogId;
	private final BCnExternalSystemDataExportType exportType;

	/**
	 * @param aMandantId mandant id
	 * @param aExternalSystemLogId exteranl system log id
	 * @param aExportType export type
	 */
	public BCcExternalEssorExportContextHolder(
			BCcDataId aMandantId,
			BCcDataId aExternalSystemLogId,
			BCnExternalSystemDataExportType aExportType) {
		mandantId = aMandantId;
		externalSystemLogId = aExternalSystemLogId;
		exportType = aExportType;
	}

	/**
	 * @return the mandantId
	 */
	@Override
	public BCcDataId getMandantId() {
		return mandantId;
	}

	/**
	 * @return the externalSystemLogId
	 */
	@Override
	public BCcDataId getExternalSystemLogId() {
		return externalSystemLogId;
	}

	/**
	 * @return the exportType
	 */
	@Override
	public BCnExternalSystemDataExportType getExportType() {
		return exportType;
	}

}
