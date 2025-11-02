package com.bcpraha.prj.psafs.dal.dao.extsys;

import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.hibernate.LockMode;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.util.datatype.BCcDateRange;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemDataExportType;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemOperationState;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemOperationType;
import com.bcpraha.prj.psafs.bl.common.system.BCiMarketMandantCondition;
import com.bcpraha.prj.psafs.bl.common.to.admin.system.BCiExternalSystemConfigurationItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.extsys.BCiExternalSystemLogItemOTO;
import com.bcpraha.prj.psafs.dal.dao.common.BCiCommonDAO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemConfigurationEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemDataConfigurationEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogItemEO;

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
	 * @param aExternalSystemCode the external system code to search by
	 * @return found external system EO or null
	 */
	BCcExternalSystemEO getExternalSystem(String aExternalSystemCode);

	/**
	 * Gets external system configuration
	 *
	 * @param aExternalSystemId external system id
	 * @param aMarketMandantId market mandant id
	 * @return external system configuration
	 */
	BCcExternalSystemConfigurationEO findExternalSystemConfiguration(BCcDataId aExternalSystemId, BCcDataId aMarketMandantId);

	/**
	 * Gets external system configuration
	 *
	 * @param aExternalSystemConfigurationId external system configuration id
	 * @return external system configuration
	 */
	BCcExternalSystemConfigurationEO getExternalSystemConfiguration(BCcDataId aExternalSystemConfigurationId);

	/**
	 * Gets external system configuration list
	 *
	 * @param aExternalSystemId external system id
	 * @param aMarketId market id
	 * @param aMandantId mandant id
	 * @param aIsExportSupported is export supported
	 * @param aIsImportSupported is import supported
	 * @return external system configuration list
	 */
	List<BCcExternalSystemConfigurationEO> getExternalSystemConfigurationList(
			BCcDataId aExternalSystemId,
			BCcDataId aMarketId,
			BCcDataId aMandantId, Boolean aIsExportSupported,
			Boolean aIsImportSupported);

	/**
	 * Gets external system configuration list
	 *
	 * @param aMarketMandantCondition the market mandant condition
	 * @param aMarketId the market identifier
	 * @param aDataFilter the data filter
	 * @return external system configuration list
	 */
	List<BCiExternalSystemConfigurationItemOTO> getExternalSystemConfigurationItemList(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCcDataId aMarketId,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Gets count of external system configuration items
	 *
	 * @param aMarketMandantCondition the market mandant condition
	 * @param aMarketId the market identifier
	 * @param aDataFilter the data filter
	 * @return number of external system configuration items
	 */
	Long getExternalSystemConfigurationItemCount(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCcDataId aMarketId,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Inserts external system data configuration
	 *
	 * @param aExternalSystemDataConfigurationEO external system data configuration EO
	 * @return inserted system data configuration EO
	 */
	BCcExternalSystemDataConfigurationEO insertExternalSystemDataConfiguration(BCcExternalSystemDataConfigurationEO aExternalSystemDataConfigurationEO);


	/* External system log */

	/**
	 * Get list of currently filtered external system logs.
	 *
	 * @param aDataFilter Data filter
	 * @param aMarketMandantCondition the market mandant condition
	 * @return list of currently filtered external system logs
	 */
	List<BCiExternalSystemLogItemOTO> getExternalSystemLogItemList(
			BCiDataFilterITO<?> aDataFilter,
			BCiMarketMandantCondition aMarketMandantCondition);

	/**
	 * Get total count of available external system log items.
	 *
	 * @param aDataFilter Data filter
	 * @param aMarketMandantCondition the market mandant condition
	 * @return total count of available external system log items
	 */
	Long getExternalSystemLogItemCount(BCiDataFilterITO<?> aDataFilter, BCiMarketMandantCondition aMarketMandantCondition);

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
	 * Finds last external system log
	 *
	 * @param aExternalSystemId Identifier of the external system
	 * @param aOperationType External system operation type
	 * @param aDataExportType the data export type
	 * @param aExternalSystemOperationState operation state
	 * @return last external system log
	 */
	BCcExternalSystemLogEO findLastExternalSystemLog(
			BCcDataId aExternalSystemId,
			BCnExternalSystemOperationType aOperationType,
			BCnExternalSystemDataExportType aDataExportType,
			BCnExternalSystemOperationState aExternalSystemOperationState);

	/**
	 * Get list of external system logs.
	 *
	 * @param aExternalSystemId external system id
	 * @param aExternalSystemCode external system code
	 * @param aExternalSystemOperationType external system operation type
	 * @param aExternalSystemOperationStateCollection external system operation state collection
	 * @param aPerformedAtStartDate performedAt start date
	 * @param aPerformedAtEndDate performedAt end date
	 * @param aDocumentExist if a documentEO is/isn't present for each entity; <code>null</code> for either case
	 * @param aUnusedLogs unused logs
	 * @param aStartIndex start index
	 * @param aRecordCount record count
	 * @return list of external system logs
	 */
	List<BCcExternalSystemLogEO> getExternalSystemLogList(
			BCcDataId aExternalSystemId,
			String aExternalSystemCode,
			BCnExternalSystemOperationType aExternalSystemOperationType,
			Collection<BCnExternalSystemOperationState> aExternalSystemOperationStateCollection,
			Date aPerformedAtStartDate,
			Date aPerformedAtEndDate,
			Boolean aDocumentExist,
			Boolean aUnusedLogs,
			Integer aStartIndex,
			Integer aRecordCount);

	/**
	 * Gets external system log id list
	 *
	 * @param aExternalSystemCode external system id
	 * @param aExternalSystemOperationType external system operation type
	 * @param aExternalSystemOperationStateCollection external system operation state collection
	 * @param aPerformedAt performedAt
	 * @param aExternalSystemLogItemMarketMandantIdCollection market mandant id (log item exist for this market mandant)
	 * @return external system log id list
	 */
	List<BCcDataId> getExternalSystemLogIdList(
			String aExternalSystemCode,
			BCnExternalSystemOperationType aExternalSystemOperationType,
			Collection<BCnExternalSystemOperationState> aExternalSystemOperationStateCollection,
			BCcDateRange aPerformedAt,
			Collection<BCcDataId> aExternalSystemLogItemMarketMandantIdCollection);

	/**
	 * Gets external system log map
	 *
	 * @param aExternalSystemLogIdCollection external system log id collection
	 * @return external system log map
	 */
	Map<BCcDataId, Set<BCcDataId>> getExternalSystemLogMarketMandantMap(Collection<BCcDataId> aExternalSystemLogIdCollection);

	/**
	 * Gets external system log item
	 *
	 * @param aExternalSystemLogItemId the external system log id
	 * @param aLockMode lock mode
	 * @return external system log item
	 */
	BCcExternalSystemLogItemEO getExternalSystemLogItem(BCcDataId aExternalSystemLogItemId, LockMode aLockMode);

	/**
	 * Inserts external system log item EO
	 *
	 * @param aExternalSystemLogItemEO external system log item
	 * @return inserted log item
	 */
	BCcExternalSystemLogItemEO insertExternalSystemLogItem(BCcExternalSystemLogItemEO aExternalSystemLogItemEO);

	/**
	 * Finds external system log item
	 *
	 * @param aExternalSystemLogId log id
	 * @param aMarketMandantId market mandant id
	 * @param aDataContextCode data context code
	 * @return external system log item
	 */
	BCcExternalSystemLogItemEO findExternalSystemLogItem(BCcDataId aExternalSystemLogId, BCcDataId aMarketMandantId, String aDataContextCode);
}
