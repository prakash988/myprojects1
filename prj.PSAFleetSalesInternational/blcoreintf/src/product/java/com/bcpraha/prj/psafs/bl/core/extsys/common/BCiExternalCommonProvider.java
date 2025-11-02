package com.bcpraha.prj.psafs.bl.core.extsys.common;

import java.util.Set;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemDataExportType;
import com.bcpraha.prj.psafs.bl.core.extsys.BCnExternalSystemNotificationType;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;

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
 * @version $Rev: 469 $
 * @date 8.3.2013 11:46:35
 */
public interface BCiExternalCommonProvider {

	/**
	 * Gets the identifier of the external system for the given mandant
	 *
	 * @return the identifier of the external system
	 */
	BCcDataId getExternalSystemId();

	/**
	 * @return supported data export types, empty array if there is none
	 */
	BCnExternalSystemDataExportType[] getSupportedDataExportTypes();

	/**
	 * Resolves whether the external system is supported for the market mandant
	 *
	 * @param aMarketMandantId the identifier of the market mandant
	 * @return true if the external system is supported
	 */
	boolean resolveIsExternalSystemSupported(BCcDataId aMarketMandantId);

	/**
	 * Imports external data
	 *
	 * @param aSessionUser session user
	 * @param aProcessTask process task
	 */
	void importExternalData(BCiSessionUser aSessionUser, BCcProcessTask<BCcDataId> aProcessTask);

	/**
	 * Exports internal data
	 *
	 * @param aSessionUser session user
	 * @param aMarketMandantId the market mandant id
	 */
	void exportInternalData(BCiSessionUser aSessionUser, BCcDataId aMarketMandantId);

	/**
	 * @return supported notification type set
	 */
	Set<BCnExternalSystemNotificationType> getSupportedNotificationTypeSet();

	/**
	 * Notifies external system
	 *
	 * @param aNotificationType notification type
	 * @param aDataId data id
	 */
	void notifyExternalSystem(BCnExternalSystemNotificationType aNotificationType, BCcDataId aDataId);

}
