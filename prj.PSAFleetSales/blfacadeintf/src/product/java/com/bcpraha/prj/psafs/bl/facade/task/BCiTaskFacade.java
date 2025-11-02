package com.bcpraha.prj.psafs.bl.facade.task;

import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import org.springframework.validation.annotation.Validated;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.ValidTO;
import com.bcpraha.common.common.filter.BCiAbstractFilterNode;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.prj.psafs.bl.common.grid.BCnTaskGridViewType;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiRecordPositionInResultSetOTO;
import com.bcpraha.prj.psafs.bl.facade.to.task.BCiChangedTaskITO;
import com.bcpraha.prj.psafs.bl.facade.to.task.BCiNewTaskITO;
import com.bcpraha.prj.psafs.bl.facade.to.task.BCiTaskBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.task.BCiTaskDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.task.BCiTaskOverviewOTO;

/**
 * <p>
 * Title: {@link BCiTaskFacade}
 * </p>
 * <p>
 * Description: Task facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @date 4.2.2013 11:14:50
 * @version $Rev$
 */
@Validated
public interface BCiTaskFacade {

	/**
	 * @param aDealerId Identifier of the dealer
	 * @param aTaskId task identifier
	 * @param aDataFilter data filter the task position is detected with respect to
	 * @return position description. If the given task does not match the defined filter, set
	 *         {@link BCiRecordPositionInResultSetOTO#getIsRecordFound()} to <code>false</code> and
	 *         values {@link BCiRecordPositionInResultSetOTO#getPage()} and
	 *         {@link BCiRecordPositionInResultSetOTO#getRowIndex()} to <code>-1</code>.
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiRecordPositionInResultSetOTO getTaskPositionByFilter(
			BCcDataId aDealerId,
			BCcDataId aTaskId,
			@Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Get list of currently filtered tasks and total count of available tasks. When the dealer is
	 * passed to the method, only the tasks for the dealer are filtered.
	 * 
	 * @param aDealerId Identifier of the dealer
	 * @param aDataFilter task data filter
	 * @return task data list
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiTaskBrowseViewOTO getTaskBrowseView(BCcDataId aDealerId, @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * @param aDealerId Identifier of the dealer
	 * @param aFilter data filter
	 * @return process identifier.
	 */
	@NotNull
	String getTaskBrowseExportAsyncProcess(
			BCcDataId aDealerId,
			@Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * @param aDealerId Identifier of the dealer
	 * @param aFilter data filter
	 * @return document ID identifying a stored document.
	 */
	@NotNull
	BCcDataId getTaskBrowseExport(BCcDataId aDealerId, @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * Modify filter according to given view type.
	 * 
	 * @param aViewType task view type
	 * @param aGridFilter grid filter to be modified
	 * @param aResponsibleUserName responsible user name for filter condition
	 * @return modified grid filter
	 */
	@NotNull
	BCiAbstractFilterNode modifyTaskFilter(@NotNull BCnTaskGridViewType aViewType, @NotNull BCiAbstractFilterNode aGridFilter, String aResponsibleUserName);

	/**
	 * Gets task overview for currently logged user
	 * 
	 * @param aResponsibleUserId Identifier of responsible user. If <code>null</code> is passed, the
	 *        currently logged user is used.
	 * @return task overview
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiTaskOverviewOTO getUserTaskOverview(BCcDataId aResponsibleUserId);

	/* Task detail and modification */

	/**
	 * Gets task detail
	 * 
	 * @param aTaskId Identifier of the task
	 * @return task detail
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiTaskDetailOTO getTaskDetail(@NotNull BCcDataId aTaskId);

	/**
	 * Gets task detail for new task. It is filled with default values
	 * 
	 * @param aDealerId Identifier of the preselected dealer
	 * @return task detail
	 */
	@NotNull
	@ValidTO
	BCiTaskDetailOTO getTaskDetailForNewTask(BCcDataId aDealerId);

	/**
	 * Creates new task
	 * 
	 * @param aNewTaskITO New task data
	 * @return Identifier of the new task
	 */
	@NotNull
	BCcDataId createTask(@NotNull @Valid @ValidTO BCiNewTaskITO aNewTaskITO);

	/**
	 * Modifies existing task
	 * 
	 * @param aChangedTaskITO Changed task data
	 */
	void modifyTask(@NotNull @Valid @ValidTO BCiChangedTaskITO aChangedTaskITO);

	/**
	 * Deletes existing task
	 * 
	 * @param aTaskId Identifier of the task
	 */
	void deleteTask(@NotNull BCcDataId aTaskId);

	/* Support */

	/**
	 * Gets list of available task categories
	 * 
	 * @return list of available task categories
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailableTaskCategoryList();

}
