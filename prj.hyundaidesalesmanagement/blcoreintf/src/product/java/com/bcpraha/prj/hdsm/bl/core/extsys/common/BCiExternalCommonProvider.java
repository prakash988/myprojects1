package com.bcpraha.prj.hdsm.bl.core.extsys.common;

import com.bcpraha.common.common.BCiDocumentOTO;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.prj.hdsm.bl.common.extsys.BCnExternalSystemDataExportType;
import com.bcpraha.prj.hdsm.bl.common.system.BCnMandant;
import com.bcpraha.prj.hdsm.bl.core.session.BCiSessionBenutzer;

/**
 * <p>
 * Title: {@link BCiExternalCommonProvider}
 * </p>
 * <p>
 * Description: External common provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @date 8.3.2013 11:46:35
 * @version $Rev: 469 $
 */
public interface BCiExternalCommonProvider {

	/**
	 * Gets the identifier of the external system for the given mandant
	 * 
	 * @param aMandant Mandant
	 * @return the identifier of the external system
	 */
	Long getExternalSystemId(BCnMandant aMandant);

	/**
	 * @return supported data export types, empty array if there is none
	 */
	BCnExternalSystemDataExportType[] getSupportedDataExportTypes();

	/**
	 * Imports external data
	 * 
	 * @param aSessionUser session user
	 * @param aProcessTask process task
	 */
	void importExternalData(BCiSessionBenutzer aSessionUser, BCcProcessTask<Long> aProcessTask);

	/**
	 * Exports internal data
	 * 
	 * @param aSessionUser session user
	 * @param aDataExportType data export type
	 * @param aProcessTask process task
	 * @return data identifier
	 */
	BCiDocumentOTO exportInternalData(
			BCiSessionBenutzer aSessionUser,
			BCnExternalSystemDataExportType aDataExportType,
			BCcProcessTask<Long> aProcessTask);

}
