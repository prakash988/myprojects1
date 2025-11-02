package com.bcpraha.prj.sdbp.dal.dao.extsys;

import org.hibernate.LockMode;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdbp.bl.common.extsys.BCnExternalSystemType;
import com.bcpraha.prj.sdbp.dal.dao.common.BCiCommonDAO;
import com.bcpraha.prj.sdbp.dal.eo.extsys.BCcExternalSystemEO;
import com.bcpraha.prj.sdbp.dal.eo.extsys.BCcExternalSystemLogEO;

/**
 * <p>
 * Title: {@link BCiExternalSystemDAO}
 * </p>
 * <p>
 * Description: External system DAO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 07.04.2020 17:42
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
	 * Finds external system that is bound to the code provided
	 *
	 * @param aExternalSystemCode the code to search by
	 * @return found external system EO or null
	 */
	BCcExternalSystemEO findExternalSystem(String aExternalSystemCode);

	/**
	 * Gets external system according to the given type
	 *
	 * @param aExternalSystemType the type of external system
	 * @return found external system EO
	 */
	BCcExternalSystemEO getExternalSystem(BCnExternalSystemType aExternalSystemType);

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
}
