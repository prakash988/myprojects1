package com.bcpraha.prj.psafs.dal.dao.task;

import java.util.Date;
import java.util.List;
import java.util.Map;

import org.hibernate.LockMode;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.task.BCnTaskTrafficLight;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiRecordPositionInResultSetOTO;
import com.bcpraha.prj.psafs.bl.common.to.task.BCiTaskItemOTO;
import com.bcpraha.prj.psafs.dal.dao.common.BCiCommonDAO;
import com.bcpraha.prj.psafs.dal.eo.task.BCcTaskCategoryEO;
import com.bcpraha.prj.psafs.dal.eo.task.BCcTaskEO;
import com.bcpraha.prj.psafs.dal.eo.task.BCcTaskHistoryEO;

/**
 * <p>
 * Title: {@link BCiTaskDAO}
 * </p>
 * <p>
 * Description: Task DAO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @date 5.2.2013 11:30:06
 * @version $Rev$
 */
public interface BCiTaskDAO extends BCiCommonDAO {

	/**
	 * Gets task category
	 * 
	 * @param aTaskCategoryId Identifier of the task category
	 * @param aLockMode Lock mode
	 * @return task category
	 */
	BCcTaskCategoryEO getTaskCategory(BCcDataId aTaskCategoryId, LockMode aLockMode);

	/**
	 * Gets task category
	 * 
	 * @param aMandantId identifier of the manadant
	 * @param aTaskCategoryName name of the task category
	 * @return task category
	 */
	BCcTaskCategoryEO findTaskCategory(BCcDataId aMandantId, String aTaskCategoryName);

	/**
	 * Creates a new task category
	 * 
	 * @param aTaskCategoryEO task category EO
	 * @return created task category EO
	 */
	BCcTaskCategoryEO insertTaskCategory(BCcTaskCategoryEO aTaskCategoryEO);

	/**
	 * Deletes existing task category
	 * 
	 * @param aTaskCategoryEO Task category EO
	 */
	void deleteTaskCategory(BCcTaskCategoryEO aTaskCategoryEO);

	/**
	 * Gets list of task categories
	 * 
	 * @param aMandantId Identifier of mandant
	 * @return list of task categories
	 */
	List<BCcTaskCategoryEO> getTaskCategoryList(BCcDataId aMandantId);

	/**
	 * Resolves whether the task category is referenced or not
	 * 
	 * @param aTaskCategoryId Identifier of the task category
	 * @return <code>true</code> if the task category is referenced or not
	 */
	boolean resolveIsTaskCategoryUsed(BCcDataId aTaskCategoryId);

	/**
	 * Gets task
	 * 
	 * @param aTaskId Identifier of the task
	 * @param aLockMode Lock mode
	 * @return task
	 */
	BCcTaskEO getTask(BCcDataId aTaskId, LockMode aLockMode);

	/**
	 * Inserts new task
	 * 
	 * @param aTaskEO Task EO
	 * @param aTaskHistoryEO Task history EO
	 * @return reloaded task
	 */
	BCcTaskEO insertTask(BCcTaskEO aTaskEO, BCcTaskHistoryEO aTaskHistoryEO);

	/**
	 * Updates existing task
	 * 
	 * @param aTaskEO Task EO
	 * @param aTaskHistoryEO Task history EO
	 */
	void updateTask(BCcTaskEO aTaskEO, BCcTaskHistoryEO aTaskHistoryEO);

	/**
	 * Deletes existing task
	 * 
	 * @param aTaskEO Task EO
	 */
	void deleteTask(BCcTaskEO aTaskEO);

	/**
	 * Gets list of tasks
	 * 
	 * @param aMandantId Identifier of the mandant
	 * @param aResponsibleUserIds Array of responsible user identifications
	 * @return list of tasks
	 */
	List<BCcTaskEO> getTaskList(
			BCcDataId aMandantId,
			BCcDataId... aResponsibleUserIds);

	/**
	 * Gets loverdue task statistic
	 * 
	 * @param aReferenceDate The reference date
	 * @return map with number of overdue tasks for user and mandant 
	 */
	Map<BCcDataId, Map<BCnMandant, Integer>> getOverdueTaskStatisticMap(Date aReferenceDate);

	/**
	 * Gets the osition of the task in the result set
	 * 
	 * @param aMandantId Identifier of the mandant
	 * @param aDealerId Identifier of the dealer
	 * @param aTaskId Identifier of the task
	 * @param aDataFilter task data filter
	 * @return position of the task in the result set
	 */
	BCiRecordPositionInResultSetOTO getTaskPositionByFilter(
			BCcDataId aMandantId,
			BCcDataId aDealerId,
			BCcDataId aTaskId,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Get list of currently filtered tasks and total count of available tasks.
	 * 
	 * @param aMandantId Identifier of the mandant
	 * @param aDealerId Identifier of the dealer
	 * @param aDataFilter task data filter
	 * @return task data list
	 */
	BCiBaseDataListOTO<BCiTaskItemOTO> getTaskBrowseData(
			BCcDataId aMandantId,
			BCcDataId aDealerId,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Gets map containing number of tasks for each traffic light
	 * 
	 * @param aMandantId Identifier of the mandant
	 * @param aResponsibleUserId name of the responsible user
	 * @return map containing number of tasks for each traffic light
	 */
	Map<BCnTaskTrafficLight, Integer> getTaskOverviewMap(BCcDataId aMandantId, BCcDataId aResponsibleUserId);

}
