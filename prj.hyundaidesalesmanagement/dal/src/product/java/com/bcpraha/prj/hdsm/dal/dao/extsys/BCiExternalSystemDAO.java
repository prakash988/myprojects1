package com.bcpraha.prj.hdsm.dal.dao.extsys;

import com.bcpraha.prj.hdsm.bl.common.extsys.BCnExternalSystemDataExportType;
import com.bcpraha.prj.hdsm.bl.common.extsys.BCnExternalSystemOperationType;
import com.bcpraha.prj.hdsm.dal.dao.common.BCiCommonDAO;
import com.bcpraha.prj.hdsm.dal.eo.extsys.BCcExternalSystemEO;
import com.bcpraha.prj.hdsm.dal.eo.extsys.BCcExternalSystemLogEO;

/**
 * <p>
 * Title: {@link BCiExternalSystemDAO}
 * </p>
 * <p>
 * Description: External system DAO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 1090 $
 * @date 26.3.2013 14:47:03
 */
public interface BCiExternalSystemDAO extends BCiCommonDAO {

	/* External system */

	/**
	 * Gets external system
	 *
	 * @param aExternalSystemId Identifier of the external system
	 * @return external system EO
	 */
	BCcExternalSystemEO getExternalSystem(Long aExternalSystemId);

	/**
	 * Gets external system that is bound to the code provided
	 *
	 * @param aMandantId mandant ID
	 * @param aCode the code to search by
	 * @return found external system EO or null
	 */
	BCcExternalSystemEO getExternalSystem(Long aMandantId, String aCode);

	/**
	 * Gets external system log
	 *
	 * @param aExternalSystemLogId ID of the log
	 * @return found EO
	 */
	BCcExternalSystemLogEO getExternalSystemLog(Long aExternalSystemLogId);

	/**
	 * Inserts external system log
	 *
	 * @param aExternalSystemLogEO a log to insert
	 * @return reloaded log
	 */
	BCcExternalSystemLogEO insertExternalSystemLog(BCcExternalSystemLogEO aExternalSystemLogEO);

	/**
	 * Deletes external system log
	 *
	 * @param aExternalSystemLogEO external system log
	 */
	void deleteExternalSystemLog(BCcExternalSystemLogEO aExternalSystemLogEO);

	/**
	 * Gets last external system log
	 *
	 * @param aExternalSystemId Identifier of the external system
	 * @param aOperationType External system operation type
	 * @param aDataExportType the data export type
	 * @return last external system log
	 */
	BCcExternalSystemLogEO getLastExternalSystemLog(
			Long aExternalSystemId,
			BCnExternalSystemOperationType aOperationType,
			BCnExternalSystemDataExportType aDataExportType);
}
