package com.bcpraha.prj.psafs.bl.facade.to.task;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.task.BCnTaskState;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiChangedTaskITO}
 * </p>
 * <p>
 * Description: Changed task ITO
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
public interface BCiChangedTaskITO extends BCiInputDataObject, BCiVersionable {

	/**
	 * Gets task identifier
	 * 
	 * @return task identifier
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DTA_TASK_ENTITY.TASK_ID_NULLABLE)
	BCcDataId getTaskId();

	/**
	 * Gets identifier of the dealer
	 * 
	 * @return identifier of the dealer
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DTA_TASK_ENTITY.DEALER_ID_NULLABLE)
	BCcDataId getDealerId();

	/**
	 * Gets identifier of the task category
	 * 
	 * @return identifier of the task category
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DTA_TASK_ENTITY.TASK_CATEGORY_ID_NULLABLE)
	BCcDataId getTaskCategoryId();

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
	 * @return identifier of responsible user
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DTA_TASK_HISTORY_ENTITY.RESPONSIBLE_USER_ID_NULLABLE)
	BCcDataId getResponsibleUserId();

	/**
	 * @return task description
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DTA_TASK_ENTITY.DESCRIPTION_NULLABLE)
	String getDescription();

	/**
	 * @return comment text
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DTA_TASK_HISTORY_ENTITY.COMMENT_NULLABLE)
	String getComment();

	/**
	 * @return document identifier
	 */
	@Nullable(value = true)
	BCcDataId getDocumentId();

}
