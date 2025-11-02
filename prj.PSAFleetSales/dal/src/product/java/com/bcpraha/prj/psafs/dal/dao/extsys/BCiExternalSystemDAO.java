package com.bcpraha.prj.psafs.dal.dao.extsys;

import java.util.List;

import org.hibernate.LockMode;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemDataExportType;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemOperationType;
import com.bcpraha.prj.psafs.bl.common.to.extsys.BCiExternalSystemLogItemOTO;
import com.bcpraha.prj.psafs.dal.dao.common.BCiCommonDAO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;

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
	BCcExternalSystemEO getExternalSystem(BCcDataId aExternalSystemId);

	/**
	 * Gets external system that is bound to the code provided
	 *
	 * @param aMandantId mandant ID
	 * @param aCode the code to search by
	 * @return found external system EO or null
	 */
	BCcExternalSystemEO getExternalSystem(BCcDataId aMandantId, String aCode);

	/* External system log */

	/**
	 * Get list of currently filtered external system logs .
	 *
	 * @param aExternalSystemId Identifier of the external system
	 * @param aOperationType External system operation type
	 * @param aDataFilter Data filter
	 * @return list of currently filtered external system logs
	 */
	List<BCiExternalSystemLogItemOTO> getExternalSystemLogItemList(
			BCcDataId aExternalSystemId,
			BCnExternalSystemOperationType aOperationType,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Get total count of available external system log items .
	 *
	 * @param aExternalSystemId Identifier of the external system
	 * @param aOperationType External system operation type
	 * @param aDataFilter Data filter
	 * @return total count of available external system log items
	 */
	Long getExternalSystemLogItemCount(
			BCcDataId aExternalSystemId,
			BCnExternalSystemOperationType aOperationType,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Gets external system log
	 *
	 * @param aExternalSystemLogId ID of the log
	 * @param aLockMode lock mode
	 * @return found EO
	 */
	BCcExternalSystemLogEO getExternalSystemLog(BCcDataId aExternalSystemLogId, LockMode aLockMode);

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
			BCcDataId aExternalSystemId,
			BCnExternalSystemOperationType aOperationType,
			BCnExternalSystemDataExportType aDataExportType);
}
