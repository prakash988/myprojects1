package com.bcpraha.prj.psafs.bl.facade.to.task;

import java.util.Date;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.task.BCnTaskState;
import com.bcpraha.prj.psafs.bl.common.task.BCnTaskTrafficLight;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiTaskInfoOTO}
 * </p>
 * <p>
 * Description: Task info OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @date 8.2.2013 9:11:31
 * @version $Rev$
 */
@PlTO
public interface BCiTaskInfoOTO extends BCiOutputDataObject {

	/**
	 * Gets task identifier
	 * 
	 * @return task identifier
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DTA_TASK_ENTITY.TASK_ID_NULLABLE)
	BCcDataId getTaskId();

	/**
	 * @return dealer identifier and name (number)
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DTA_TASK_ENTITY.DEALER_ID_NULLABLE)
	BCiKeyValueOTO<BCcDataId, String> getDealer();

	/**
	 * @return task category identifier and name
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DTA_TASK_ENTITY.TASK_CATEGORY_ID_NULLABLE)
	BCiKeyValueOTO<BCcDataId, String> getTaskCategory();

	/**
	 * @return date the task was created on
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DTA_TASK_ENTITY.TASK_CREATED_AT_NULLABLE)
	Date getTaskCreatedAt();

	/**
	 * @return name the task was created by
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DTA_TASK_ENTITY.TASK_CREATED_BY_NULLABLE)
	String getTaskCreatedByUserName();

	/**
	 * @return task description
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DTA_TASK_ENTITY.DESCRIPTION_NULLABLE)
	String getDescription();

	/* Last modified values */

	/**
	 * @return deadline date
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DTA_TASK_HISTORY_ENTITY.DEADLINE_NULLABLE)
	Date getDeadline();

	/**
	 * @return last saved task state
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DTA_TASK_HISTORY_ENTITY.STATE_NULLABLE)
	BCnTaskState getState();

	/**
	 * @return date the last task state was saved on
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DTA_TASK_HISTORY_ENTITY.STATE_CHANGED_AT_NULLABLE)
	Date getStateChangedAt();

	/**
	 * @return name of user the last task state was saved by
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DTA_TASK_HISTORY_ENTITY.STATE_CHANGED_BY_NULLABLE)
	String getStateChangedByUserName();

	/**
	 * @return id and name of responsible user
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DTA_TASK_HISTORY_ENTITY.RESPONSIBLE_USER_ID_NULLABLE)
	BCiKeyValueOTO<BCcDataId, String> getResponsibleUser();

	/**
	 * @return comment text
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DTA_TASK_HISTORY_ENTITY.COMMENT_NULLABLE)
	String getComment();

	/**
	 * @return task traffic light
	 */
	@Nullable(value = false)
	BCnTaskTrafficLight getTrafficLight();

	/**
	 * @return document descriptor
	 */
	@Nullable(value = true)
	BCiKeyValueOTO<BCcDataId, String> getDocument();

}
