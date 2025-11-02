package com.bcpraha.prj.psafs.bl.core.extsys.pv;

import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCiDocumentOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemDataExportType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCcExternalCommonProvider;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCcExternalPvProvider}
 * </p>
 * <p>
 * Description: External PVv provider implementation
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Prakash Gangappa
 * @date 22-11-2023 11:49
 */
@Service
public class BCcExternalPvProvider extends BCcExternalCommonProvider implements BCiExternalPvProvider{
	/**
	 * Gets the external system code for the given mandant
	 *
	 * @param aMandant Mandant
	 * @return the external system code
	 */
	@Override
	protected String getExternalSystemCode(BCnMandant aMandant) {
		return null;
	}

	/**
	 * @return supported data export types, empty array if there is none
	 */
	@Override
	public BCnExternalSystemDataExportType[] getSupportedDataExportTypes() {
		return new BCnExternalSystemDataExportType[0];
	}

	/**
	 * Imports external data
	 *
	 * @param aSessionUser session user
	 * @param aProcessTask process task
	 */
	@Override
	public void importExternalData(BCiSessionUser aSessionUser, BCcProcessTask<BCcDataId> aProcessTask) {
		importData(aSessionUser, BCnMandant.PEUGEOT, aProcessTask);
	}

	/**
	 * Exports internal data
	 *
	 * @param aSessionUser session user
	 * @param aDataExportType data export type
	 * @param aProcessTask process task
	 * @return data identifier
	 */
	@Override
	public BCiDocumentOTO exportInternalData(
			BCiSessionUser aSessionUser,
			BCnExternalSystemDataExportType aDataExportType,
			BCcProcessTask<BCcDataId> aProcessTask) {
		return null;
	}

	private void importData(final BCiSessionUser aSessionUser, final BCnMandant aMandant, final BCcProcessTask<BCcDataId> aProcessTask) {
		//TODO:Implement Import data
	}

}
